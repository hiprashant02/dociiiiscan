package com.bytedance.adsdk.ugeno.Ry;

import android.text.TextUtils;
import android.util.Pair;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import com.bytedance.adsdk.ugeno.Ry.tU;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;
import org.json.JSONArray;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class zJ {
    public static tU.Ry LbE(String str) {
        JSONArray Ry;
        if (TextUtils.isEmpty(str) || (Ry = com.bytedance.adsdk.ugeno.ISU.tU.Ry(str, (JSONArray) null)) == null || Ry.length() != 2) {
            return null;
        }
        tU.Ry ry = new tU.Ry();
        ry.Ry = Ry.optString(0);
        ry.tU = Ry.optString(1);
        return ry;
    }

    public static int Ry(int i10) {
        if (i10 < 0) {
            return -1;
        }
        if (i10 == 0) {
            return 1;
        }
        return i10 - 1;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static Interpolator tU(String str) {
        char c10;
        switch (str.hashCode()) {
            case -1965072618:
                if (str.equals("ease_in")) {
                    c10 = 0;
                    break;
                }
                c10 = 65535;
                break;
            case -1102672091:
                if (str.equals("linear")) {
                    c10 = 3;
                    break;
                }
                c10 = 65535;
                break;
            case -787702915:
                if (str.equals("ease_out")) {
                    c10 = 2;
                    break;
                }
                c10 = 65535;
                break;
            case 1065009829:
                if (str.equals("ease_in_out")) {
                    c10 = 1;
                    break;
                }
                c10 = 65535;
                break;
            default:
                c10 = 65535;
                break;
        }
        if (c10 != 0) {
            if (c10 != 1) {
                if (c10 != 2) {
                    return new LinearInterpolator();
                }
                return new DecelerateInterpolator();
            }
            return new AccelerateDecelerateInterpolator();
        }
        return new AccelerateInterpolator();
    }

    public static float[] zJ(String str) {
        float[] fArr = {0.0f, 0.0f};
        JSONArray Ry = com.bytedance.adsdk.ugeno.ISU.tU.Ry(str, (JSONArray) null);
        if (Ry != null && Ry.length() == 2) {
            fArr[0] = (float) Ry.optDouble(0);
            fArr[1] = (float) Ry.optDouble(1);
        }
        return fArr;
    }

    public static tU Ry(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        tU tUVar = new tU();
        tUVar.tU(jSONObject.optLong("delay"));
        tUVar.Ry(jSONObject.optLong(IronSourceConstants.EVENTS_DURATION));
        tUVar.Ry(jSONObject.optInt("playCount", 1));
        tUVar.Ry(jSONObject.optString("playDirection"));
        tUVar.Ry(LbE(jSONObject.optString("transformOrigin")));
        tUVar.tU(jSONObject.optString("timingFunction", "linear"));
        tUVar.Ry(jSONObject.optJSONObject("effect"));
        tUVar.Ry(Ry(jSONObject.optJSONArray("keyframes")));
        return tUVar;
    }

    public static Map<String, TreeMap<Float, String>> Ry(JSONArray jSONArray) {
        if (jSONArray == null || jSONArray.length() <= 0) {
            return null;
        }
        HashMap hashMap = new HashMap();
        for (int i10 = 0; i10 < jSONArray.length(); i10++) {
            JSONObject optJSONObject = jSONArray.optJSONObject(i10);
            if (optJSONObject != null) {
                float optDouble = (float) optJSONObject.optDouble("offset");
                Iterator<String> keys = optJSONObject.keys();
                while (keys.hasNext()) {
                    String next = keys.next();
                    TreeMap treeMap = (TreeMap) hashMap.get(next);
                    if (!TextUtils.equals(next, "offset")) {
                        if (hashMap.containsKey(next) && treeMap != null) {
                            treeMap.put(Float.valueOf(optDouble), optJSONObject.optString(next));
                        } else {
                            TreeMap treeMap2 = new TreeMap();
                            new Pair(Float.valueOf(optDouble), optJSONObject.optString(next));
                            treeMap2.put(Float.valueOf(optDouble), optJSONObject.optString(next));
                            hashMap.put(next, treeMap2);
                        }
                    }
                }
            }
        }
        return hashMap;
    }

    public static int Ry(String str) {
        char c10;
        int hashCode = str.hashCode();
        if (hashCode != -1408024454) {
            if (hashCode == -1039745817 && str.equals("normal")) {
                c10 = 1;
            }
            c10 = 65535;
        } else {
            if (str.equals("alternate")) {
                c10 = 0;
            }
            c10 = 65535;
        }
        return c10 != 0 ? 1 : 2;
    }

    public static int Ry(String str, int i10) {
        int i11 = i10 / 2;
        if (TextUtils.isEmpty(str)) {
            return i11;
        }
        str.hashCode();
        char c10 = 65535;
        switch (str.hashCode()) {
            case -1383228885:
                if (str.equals("bottom")) {
                    c10 = 0;
                    break;
                }
                break;
            case -1364013995:
                if (str.equals("center")) {
                    c10 = 1;
                    break;
                }
                break;
            case 115029:
                if (str.equals("top")) {
                    c10 = 2;
                    break;
                }
                break;
            case 3317767:
                if (str.equals("left")) {
                    c10 = 3;
                    break;
                }
                break;
            case 108511772:
                if (str.equals("right")) {
                    c10 = 4;
                    break;
                }
                break;
        }
        switch (c10) {
            case 0:
            case 4:
                return i10;
            case 1:
                return i11;
            case 2:
            case 3:
                return 0;
            default:
                if (str.endsWith("%")) {
                    try {
                        return (int) ((i10 * Float.parseFloat(str.substring(0, str.length() - 1))) / 100.0f);
                    } catch (NumberFormatException unused) {
                        return i11;
                    }
                }
                try {
                    return Integer.parseInt(str);
                } catch (NumberFormatException unused2) {
                    return i11;
                }
        }
    }
}
