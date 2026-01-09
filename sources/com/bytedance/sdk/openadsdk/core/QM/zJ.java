package com.bytedance.sdk.openadsdk.core.QM;

import android.text.TextUtils;
import android.view.MotionEvent;
import com.box.androidsdk.content.models.BoxError;
import com.bytedance.sdk.component.utils.AC;
import com.bytedance.sdk.component.utils.QlQ;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.bytedance.sdk.openadsdk.core.FtF;
import com.bytedance.sdk.openadsdk.core.model.vv;
import com.ironsource.io;
import com.pgl.ssdk.ces.out.PglSSManager;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class zJ {
    private static boolean Ry = false;

    public static String KN() {
        if (FtF.LbE().Fyd()) {
            return tU.tU().LbE();
        }
        return null;
    }

    public static long LbE() {
        if (FtF.LbE().Fyd()) {
            return tU.tU().KN();
        }
        return 0L;
    }

    public static int QlQ() {
        if (FtF.LbE().Fyd()) {
            return tU.tU().ISU();
        }
        return 6;
    }

    public static void Ry() {
        if (!Ry && FtF.LbE().Fyd()) {
            tU.tU();
            Ry = tU.tU().zJ();
        }
    }

    public static void tU(String str) {
        if (TextUtils.isEmpty(str) || !FtF.LbE().Fyd()) {
            return;
        }
        tU.tU().tU(str);
    }

    public static String zJ() {
        if (FtF.LbE().Fyd()) {
            return tU.tU().QlQ();
        }
        return "";
    }

    public static void tU() {
        if (FtF.LbE().Fyd()) {
            tU.tU().Ry();
        }
    }

    public static void Ry(String str) {
        if (TextUtils.isEmpty(str) && FtF.LbE().Fyd()) {
            tU.tU().Ry(str);
        }
    }

    public static void Ry(vv vvVar, String str) {
        long j10;
        long j11;
        long j12;
        Object obj;
        if (FtF.LbE().Fyd()) {
            HashMap hashMap = new HashMap();
            hashMap.put("ad_sdk_version", BuildConfig.VERSION_NAME);
            hashMap.put("au_show", str);
            if (vvVar != null) {
                String Vr = vvVar.Vr();
                String str2 = "-1";
                if (!TextUtils.isEmpty(Vr)) {
                    hashMap.put(BoxError.FIELD_REQUEST_ID, Vr);
                } else {
                    hashMap.put(BoxError.FIELD_REQUEST_ID, "-1");
                }
                try {
                    long j13 = -1;
                    if (vvVar.mPR() != null) {
                        j10 = vvVar.mPR().optLong("ad_id", -1L);
                        j11 = vvVar.mPR().optLong("rit", -1L);
                        j12 = vvVar.mPR().optLong("ad_slot_type", -1L);
                        str2 = vvVar.mPR().optString("ad_type", "-1");
                    } else {
                        j10 = -1;
                        j11 = -1;
                        j12 = -1;
                    }
                    hashMap.put("ad_id", Long.valueOf(j10));
                    hashMap.put("rit", Long.valueOf(j11));
                    hashMap.put("ad_slot_type", Long.valueOf(j12));
                    hashMap.put("ad_type", str2);
                    Map<String, Object> Cps = vvVar.Cps();
                    if (Cps != null && (obj = Cps.get(TTAdConstant.SDK_BIDDING_TYPE)) != null) {
                        j13 = Long.parseLong(obj.toString());
                    }
                    hashMap.put(TTAdConstant.SDK_BIDDING_TYPE, Long.valueOf(j13));
                    tU.tU().Ry(PglSSManager.REPORT_SCENE_ADSHOW, hashMap);
                } catch (Throwable unused) {
                }
            }
        }
    }

    public static Map<String, String> Ry(String str, String str2) {
        if (FtF.LbE().Fyd()) {
            return tU.tU().Ry(str, str2 != null ? str2.getBytes() : new byte[0]);
        }
        return new HashMap();
    }

    public static void Ry(MotionEvent motionEvent) {
        if (FtF.LbE().Fyd()) {
            tU.tU().Ry(motionEvent);
        }
    }

    public static void Ry(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        try {
            if (FtF.LbE().Fyd()) {
                Ry();
                if (QlQ() == 0) {
                    jSONObject.put("sec_did", tU.tU().LbE());
                    String Ry2 = QlQ.Ry(jSONObject.toString());
                    Map<String, String> Ry3 = tU.tU().Ry("https://api16-access-sg.pangle.io/api/ad/union/sdk/get_ads/?aid=1371&device_platform=android&version_code=4250", Ry2 != null ? Ry2.getBytes() : new byte[0]);
                    if (Ry3 != null && Ry3.size() > 0) {
                        for (String str : Ry3.keySet()) {
                            jSONObject.put(str, Ry3.get(str));
                        }
                        jSONObject.put("url", "https://api16-access-sg.pangle.io/api/ad/union/sdk/get_ads/?aid=1371&device_platform=android&version_code=4250");
                        jSONObject.put("pangle_m", Ry2);
                    } else {
                        jSONObject.put("pglx", "8");
                    }
                    jSONObject.put("ec", tU.tU().KN());
                    return;
                }
                jSONObject.put("pglx", String.valueOf(QlQ()));
                return;
            }
            jSONObject.put("pglx", "6");
        } catch (Throwable th2) {
            AC.Ry("SecSdkHelperUtil", th2.getMessage());
            try {
                jSONObject.put("pglx", io.f24811e);
            } catch (JSONException unused) {
            }
        }
    }
}
