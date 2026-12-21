# N Performance Dash For KIA K7 Premiere

[English](#english) · [한국어/영어판 다운로드](https://github.com/disdong/N-Performance-Dash/releases/latest)

**원 제작자는 GITHUB의 L3V3L-Z3R0 님입니다. K7 프리미어(K7PE) 2020, 3.0 GDI 차종용으로 포팅한 버전입니다** 
**K7 프리미어(K7PE) 2020, 3.0 GDI 전용입니다.** 

제가 타는 2020년식 K7 프리미어 3.0 GDI의 한국형 GEN5W 네비게이션 시스템에 맞춰 만들었습니다.(해외 판매명은 CADENZA)

순정 내비 화면을 보조 계기판으로 쓸 수 있게 만든 앱입니다. 기어를 D에 두고 달려도 지금 몇 단이 물려 있는지 볼 수 있고, 냉각수와 엔진오일, 변속기 오일 온도를 한눈에 비교할 수 있습니다. 차를 SPORT 모드로 바꾸면 이 화면이 자동으로 열립니다.

**기존에 있던 N 액티브 사운드 스튜디오(N ASS)를 삭제하고, 흡기온도 모니터를 추가하였습니다.**

**1.0.44부터 상단 바에 배터리 충전 상태(%)와 시계(24시간제)가 표시됩니다.** 시계는 상단의 주행모드 글자 자리에 들어가고, 주행모드는 아래 스티어링 휠 칸에서 계속 볼 수 있습니다.

![배터리 충전상태와 시계 추가 화면](docs/themes/preview-1.0.44-header-max.png)
![v1.0.44 대시보드 화면](docs/themes/preview-1.0.44-EN.png)





[설치 방법](#설치) · [다른 테마 보기](#테마-바꾸기) · [다른 차종으로 옮기기](#다른-차종에서-쓰려면)

## 설치

같은 차종에서도 헤드유닛이나 펌웨어가 다르면 차량 데이터를 읽지 못할 수 있습니다. 설치 전에 아래 사양을 확인해 주세요. 영문판도 같은 한국형 차량용입니다.

준비사항 : NEMESIS 1.17.4(필수) 

| 항목 | 1.0.44 빌드 기준 |
| --- | --- |
| 차량 | 2020 K7 프리미어 3.0 GDI, 8단 자동 |
| 순정 내비게이션 | 한국형 Gen5W, 품번 `96560G8JA0` |
| 소프트웨어 | ` YGPE.KOR.S5W_M.V039.001.260902` |

릴리스의 **Assets**에서 KO(한국어) 또는 EN(영어) 파일을 선택하여 다운받으세요.

- **NEMESIS Manager로 설치할 때**는 ZIP파일의 압축을 풀어, 그대로 USB 최상위에 복사합니다. USB를 차량에 꼽으면 자동으로 설치 여부를 물어보게 됩니다. 
- **ADB로 설치할 때**는 ZIP을 풀고 압축을 푼 폴더에서 아래 명령을 실행합니다.

```sh
adb install -r app/N-Performance-Dash.apk
```

앱 목록에서 **N 퍼포먼스 대시**를 열면 됩니다. 공개판끼리는 다른 언어판을 덮어 설치해도 설정이 이어집니다. 예전 개인 개발판은 서명이 달라 덮어 설치할 수 없습니다.

## 화면에 표시되는 값

- **기어**는 실제 단수가 들어오면 ECO와 COMFORT에서 D1–D8, SPORT에서 S1–S8로 표시합니다. 수동 모드에서는 숫자만 표시합니다. D만 보인다면 아직 유효한 단수 값이 들어오지 않은 상태입니다.
- **RPM** 아래 표시등은 회전수가 올라가면서 하나씩 켜집니다. 4,500 rpm부터 색이 바뀌고 6,000 rpm에서 빨간색으로, 6,200 rpm부터는 SHIFT가 깜빡입니다.
- **온도와 전압**은 외기온, 변속기 오일, 냉각수, 엔진오일, 배터리 전압, 배터리 충전전류, 배터리 충전 상태(%), 흡기온도를 볼 수 있습니다. 상단 바 오른쪽에는 현재 시각(24시간제)이 나옵니다. 두 오일 온도는 단위와 정확도를 더 확인해야 해서 참고용으로 봐주세요.
- **THROTTLE**은 가속 페달을 밟은 정도입니다. **BRAKE**는 압력(bar)이고, 막대가 가득 차는 기준은 설정에서 바꿀 수 있습니다. 기본값은 164 bar입니다. 압력이 1 bar 이상이면 화면 속 차의 브레이크등이 켜집니다.
- **G 미터**에는 앞뒤와 좌우 가속도가 표시됩니다. 오른쪽에는 핸들을 돌리는 방향에 따라 휘는 가이드와 네 바퀴의 공기압(psi)이 나옵니다. 조향 가이드, G 값, 제동 압력은 참고용입니다.

**SPORT 자동 표시**는 처음에 켜져 있습니다. 차를 SPORT로 바꾸면 대시보드가 자동으로 열립니다. 내비 화면을 계속 보고 싶다면 오른쪽 위 설정에서 꺼두세요.

## 테마 바꾸기

**설정 → 테마**에서 고르면 다음에 앱을 열 때도 그대로 적용됩니다. 맨 위의 N 카본 외에 네 가지가 더 있습니다.
** 화면상의 차종명(IG Grandeur)은 포팅 이전의 화면입니다. 캡쳐하는방법을 몰라서 그냥 사용했는데, 실제로는 K7 Premiere 3.0 GDI로 나옵니다 **

### N 오리지널

짙은 청회색 바탕에 아이스 블루를 썼고, RPM은 반원 모양으로 이어집니다.

![N 오리지널](docs/themes/original-ko.png)

### 아크틱 화이트

다섯 가지 중 유일한 밝은 테마입니다. 흰색 패널에 짙은 숫자와 파란색 게이지를 배치했습니다.

![아크틱 화이트](docs/themes/arctic-ko.png)

### 블랙 퓨어

밤에 밝은 화면이 부담스러울 때 쓰기 좋습니다. 배경을 검게 두고 숫자와 게이지를 흰색으로 맞췄습니다.

![블랙 퓨어](docs/themes/pure-black-ko.png)

### N 블랙 아이스

블랙 퓨어와 같은 검은 배경에 퍼포먼스 블루를 넣었습니다. RPM은 N 카본처럼 칸이 하나씩 차오릅니다.

![N 블랙 아이스](docs/themes/black-ice-ko.png)

## 다른 차종에서 쓰려면

다른 차종에서 써보고 싶은 분은 이 저장소를 포크해서 이어가 주세요. 차량 신호를 읽는 부분과 빌드 방법은 [개발 가이드](docs/build.md)에 정리했습니다.

이 앱은 L3VEL-Z3R0님의 프로젝트로써, 저는 제 차량에 맞게 포팅만 진행하였습니다. 

---

## English

[Download (Korean and English builds)](https://github.com/disdong/N-Performance-Dash/releases/latest)

**The original app is by [L3V3L-Z3R0](https://github.com/L3V3L-Z3R0) on GitHub. This is a port for the Kia K7 Premier (K7PE) 2020, 3.0 GDI.**
**It works only on the K7 Premier (K7PE) 2020, 3.0 GDI.**

I made it for the Korean Gen5W navigation system in my own 2020 K7 Premier 3.0 GDI (sold outside Korea as the Kia Cadenza).

The app turns the factory navigation screen into a second instrument cluster. You can see which gear is engaged even when the shifter is in D, and compare coolant, engine oil and transmission oil temperatures at a glance. When you switch the car to SPORT mode, this screen opens automatically.

**The original N Active Sound Studio (N ASS) panel has been removed and replaced with an intake air temperature monitor.**

**From 1.0.44 the header shows the battery state of charge (%) and a 24-hour clock.** The clock takes the place of the drive mode text in the header; the drive mode is still shown in the steering wheel panel.

[Installation](#installation) · [Themes](#themes) · [Using it on another car](#using-it-on-another-car)

### Installation

Even on the same model, the app may not be able to read vehicle data if the head unit or firmware is different. Check the specs below before installing. The English build is also for the Korean-market car.

Requirement: NEMESIS 1.17.4 (required)

| Item | As of build 1.0.44 |
| --- | --- |
| Car | 2020 K7 Premier 3.0 GDI, 8-speed automatic |
| Factory navigation | Korean Gen5W, part number `96560G8JA0` |
| Software | ` YGPE.KOR.S5W_M.V039.001.260902` |

Download the KO (Korean) or EN (English) file from **Assets** on the release page.

- **To install with NEMESIS Manager**, unzip the ZIP file and copy its contents as they are to the top level (root) of a USB drive. When you plug the USB drive into the car, it asks whether to install the package.
- **To install with ADB**, unzip the ZIP and run the command below in the unzipped folder.

```sh
adb install -r app/N-Performance-Dash.apk
```

Open **N Performance Dash** from the app list. Public builds can be installed over each other in either language and keep their settings. Earlier private development builds have a different signature and cannot be installed over.

### What the screen shows

- **Gear** shows D1–D8 in ECO and COMFORT and S1–S8 in SPORT once the actual gear is reported. In manual mode it shows only the number. If you only see D, a valid gear value has not arrived yet.
- The lights under **RPM** come on one by one as engine speed rises. They change color from 4,500 rpm, turn red at 6,000 rpm, and SHIFT flashes from 6,200 rpm.
- **Temperatures and voltage** cover outside air, transmission oil, coolant, engine oil, battery voltage, battery charging current, battery state of charge (%) and intake air temperature. The current time (24-hour) is shown on the right of the header. Treat the two oil temperatures as a guide only, because their units and accuracy still need checking.
- **THROTTLE** is how far the accelerator pedal is pressed. **BRAKE** is pressure in bar; the value at which the bar fills up can be changed in Settings. The default is 164 bar. At 1 bar or more, the brake lights on the on-screen car come on.
- The **G meter** shows longitudinal and lateral acceleration. On the right, a guide bends with the steering direction, and the pressure of all four tires (psi) is shown. The steering guide, G values and brake pressure are for reference only.

**Auto-open in SPORT mode** is on by default. When you switch the car to SPORT, the dashboard opens automatically. If you want to keep the navigation screen in view, turn it off in Settings at the top right.

### Themes

Pick one in **Settings → Theme** and it stays applied the next time you open the app. Besides N Carbon at the top, there are four more.
**The car name in these screenshots (IG Grandeur) is from before the port. I didn't know how to capture new ones, so I used these; on the car it actually shows K7 Premier 3.0 GDI.**

#### N Original

A dark blue-grey background with ice blue, and an RPM gauge that runs in a half circle.

![N Original](docs/themes/original-en.png)

#### Arctic White

The only light theme of the five. White panels with dark numbers and blue gauges.

![Arctic White](docs/themes/arctic-en.png)

#### Pure Black

Good for night driving when a bright screen is too much. The background is black and the numbers and gauges are white.

![Pure Black](docs/themes/pure-black-en.png)

#### N Black Ice

The same black background as Pure Black, with performance blue. The RPM gauge fills one segment at a time, like N Carbon.

![N Black Ice](docs/themes/black-ice-en.png)

### Using it on another car

If you want to try it on another model, please fork this repository and carry it on from there. How the app reads vehicle signals and how to build it are covered in the [development guide](docs/build.md#english).

This app is L3V3L-Z3R0's project; I only ported it to my car.
