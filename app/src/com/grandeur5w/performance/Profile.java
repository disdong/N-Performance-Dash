package com.grandeur5w.performance;

import android.os.Build;
import java.lang.reflect.Method;
import com.grandeur5w.systemcompat.FrameworkStateVerifier;
import com.grandeur5w.systemcompat.FrameworkApprovals;
import java.util.LinkedHashMap;
import java.util.Map;
import org.json.JSONObject;

/** Exact observed build guard, checked before any service lookup. */
final class Profile {
    static Map<String, String> expected() {
        Map<String, String> p = new LinkedHashMap<String, String>();
        p.put("ro.build.fingerprint", "hyundai/wp_daudioplus_hyundai_kr/wp_daudioplus_hyundai_kr:4.4.2/KVT49L/eng.vmadmin.20260902.183132:user/dev-keys");
        p.put("ro.product.name", "wp_daudioplus_igpe21_kr");
        p.put("ro.build.version.incremental", "eng.vmadmin.20260902.183132");
        p.put("ro.build.version.release", "4.4.2");
        p.put("ro.hardware", "tcc897x");
        return p;
    }
    /** YG (K7 Premier) V039 head unit, from the user's HscanRecorder log of 2026-12-18.
     * Only these values are known; fingerprint, product name and hardware are recorded, not required. */
    static Map<String, String> expectedYgpe() {
        Map<String, String> p = new LinkedHashMap<String, String>();
        p.put("ro.build.version.incremental", "eng.vmadmin.20260902.183213");
        p.put("ro.build.version.release", "4.4.2");
        return p;
    }
    static final String[] RECORDED = {"ro.build.fingerprint", "ro.product.name", "ro.build.version.incremental", "ro.build.version.release", "ro.hardware"};
    static final String IGPE21 = "IGPE21", YGPE = "YGPE";
    final JSONObject observation = new JSONObject();
    boolean matches;
    /** Which reference build matched, or null. */
    String variant;

    Profile() {
        matches = false;
        try {
            Method get = Class.forName("android.os.SystemProperties").getMethod("get", String.class);
            Map<String, String> actual = new LinkedHashMap<String, String>();
            for (String key : RECORDED) {
                String value = String.valueOf(get.invoke(null, key));
                actual.put(key, value);
                observation.put(key, value);
            }
            observation.put("sdk", Build.VERSION.SDK_INT);
            boolean sdk = Build.VERSION.SDK_INT == 19;
            if (sdk && all(expected(), actual)) variant = IGPE21;
            else if (sdk && all(expectedYgpe(), actual)) variant = YGPE;
            matches = variant != null;
            observation.put("variant", variant == null ? JSONObject.NULL : variant);
        } catch (Exception e) {
            matches = false; variant = null;
            try { observation.put("read_error", e.getClass().getSimpleName()); } catch (Exception ignored) { }
        }
    }

    private static boolean all(Map<String, String> wanted, Map<String, String> actual) {
        for (Map.Entry<String, String> p : wanted.entrySet()) if (!p.getValue().equals(actual.get(p.getKey()))) return false;
        return true;
    }
    boolean ygpe() { return YGPE.equals(variant); }

    JSONObject verifyFramework() {
        JSONObject result=new JSONObject(),observed=new JSONObject(),diagnostics=new JSONObject();
        // YG framework files are not pinned yet: they are hashed and logged so a later build can pin them.
        FrameworkStateVerifier.Result verified=ygpe()?FrameworkStateVerifier.observe(FrameworkApprovals.MANIFEST):FrameworkStateVerifier.verify(matches,FrameworkApprovals.MANIFEST);
        try {
            for(Map.Entry<String,String> item:verified.observedSha256.entrySet())observed.put(item.getKey(),item.getValue());
            for(Map.Entry<String,String> item:verified.diagnostics.entrySet())diagnostics.put(item.getKey(),item.getValue());
            result.put("ok",verified.ok);result.put("variant",variant==null?JSONObject.NULL:variant);result.put("observed_sha256",observed);
            result.put("framework_state",verified.state);result.put("diagnostics",diagnostics);
        }catch(Exception failure){
            try{result.put("ok",false);result.put("read_error",failure.getClass().getSimpleName());}catch(Exception ignored){}
        }
        return result;
    }
}
