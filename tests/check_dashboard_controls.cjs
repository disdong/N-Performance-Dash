// Exercise the actual dashboard script against the element IDs in its HTML.
// Pass the assets directory to check a translated build or an extracted APK.
const assert = require("node:assert/strict");
const fs = require("node:fs");
const path = require("node:path");
const vm = require("node:vm");

const assets = process.argv[2] || path.join(__dirname, "..", "app", "assets");
const read = name => fs.readFileSync(path.join(assets, name), "utf8");
const nodes = new Map();

function element() {
  return {
    attributes: {},
    events: {},
    setAttribute(name, value) { this.attributes[name] = value; },
    addEventListener(name, handler) { this.events[name] = handler; },
    appendChild(child) { nodes.set(child.attributes.id, child); }
  };
}

const html = read("dashboard.html");
for (const match of html.matchAll(/\bid="([^"]+)"/g)) {
  nodes.set(match[1], element());
}
// The N Active Sound panel is gone; the intake air reading takes its place.
for (const id of ["soundPanel", "soundPowerButton", "soundSettingsButton"]) {
  assert.equal(nodes.has(id), false, id + " should be removed");
}
assert.ok(nodes.has("useIntake"), "intake reading element");

const document = {getElementById: id => nodes.get(id), createElementNS: element};
const window = {location: {href: ""}, setInterval() {}};
vm.runInNewContext(read("live.js"), {document, window}, {filename: "live.js"});

function click(id) {
  window.location.href = "";
  nodes.get(id).events.click();
  return window.location.href;
}
assert.equal(click("menuButton"), "nperf://settings");
assert.equal(window.NSound, undefined);

const live = window.K7PELive;
const intake = () => nodes.get("useIntake").textContent;
assert.equal(intake(), "—");

// v13 packet: 43 data fields (40 = intake, 41 = battery current, 42 = battery SOC), 16 leases (15 = intake).
function packet(epoch, intakeValue, intakeLease, leaseCount = 16, current = null, soc = null, voltageLease = 1200) {
  const d = new Array(43).fill(null);
  d[0] = 42; d[1] = 900; d[7] = "P"; d[8] = "자동"; d[13] = 0; d[37] = true; d[38] = "COMFORT"; d[39] = true;
  d[6] = 14.4; d[40] = intakeValue; d[41] = current; d[42] = soc;
  const l = new Array(leaseCount).fill(1200);
  l[14] = 1800; l[9] = voltageLease;
  if (leaseCount > 15) l[15] = intakeLease;
  return {v: 13, e: epoch, t: Date.now(), d, l};
}

assert.equal(live.render(packet(1, 30.75, 1200)), true);
assert.equal(intake(), "31");  // whole degrees: the source step is 0.75 C
assert.equal(nodes.get("useSpeed").textContent, "42");
assert.equal(live.render(packet(1, -12.75, 1200)), true);
assert.equal(intake(), "-13");
// A zero intake lease hides the reading without touching the others.
assert.equal(live.render(packet(1, 31, 0)), true);
assert.equal(intake(), "—");
assert.equal(nodes.get("useSpeed").textContent, "42");
// Out-of-range candidate is not shown.
assert.equal(live.render(packet(1, 200, 1200)), true);
assert.equal(intake(), "—");
// Battery current next to the voltage, sign kept, one decimal.
const amps = () => nodes.get("batteryCurrent").textContent;
assert.equal(live.render(packet(1, 31, 1200, 16, 7.06)), true);
assert.equal(nodes.get("voltage").textContent, "14.40");
assert.equal(amps(), "7.1");
assert.equal(live.render(packet(1, 31, 1200, 16, -3.24)), true);
assert.equal(amps(), "−3.2");
assert.equal(live.render(packet(1, 31, 1200, 16, null)), true);
assert.equal(amps(), "—");
// Battery SOC after the current, whole percent; it shares the voltage lease.
const soc = () => nodes.get("batterySoc").textContent;
assert.equal(soc(), "—");
assert.equal(live.render(packet(1, 31, 1200, 16, 7.06, 87)), true);
assert.equal(soc(), "87");
assert.equal(live.render(packet(1, 31, 1200, 16, 7.06, 140)), true);
assert.equal(soc(), "—");
assert.equal(live.render(packet(1, 31, 1200, 16, 7.06, 87, 0)), true);
assert.equal(soc(), "—");
assert.equal(nodes.get("voltage").textContent, "—");
// Old 42-field packets are rejected.
const short = packet(1, 31, 1200); short.d.pop();
assert.equal(live.render(short), false);
// The header clock replaces the drive mode text: 24-hour HH:MM from the head unit clock.
assert.match(nodes.get("clock").textContent, /^([01][0-9]|2[0-3]):[0-5][0-9]$/);
assert.ok(/id="driveModeLabel"[^>]*display="none"/.test(html), "drive mode text hidden in the header");
// COMFORT is shown in capitals like SPORT.
assert.equal(nodes.get("useSteeringMode").textContent, "COMFORT");
// Old 15-lease packets are rejected.
assert.equal(live.render(packet(1, 31, 1200, 15)), false);
live.clear();
assert.equal(intake(), "—");
console.log("Dashboard settings button and intake air reading passed.");
