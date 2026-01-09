package com.bytedance.sdk.openadsdk.fzd.Ry;

import android.os.Build;
import android.text.TextUtils;
import com.bytedance.JProtect;
import com.bytedance.sdk.component.utils.AC;
import com.bytedance.sdk.component.utils.kj;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.core.FtF;
import com.bytedance.sdk.openadsdk.core.QM;
import com.bytedance.sdk.openadsdk.fzd.Ry.LbE;
import com.bytedance.sdk.openadsdk.utils.xD;
import com.ironsource.b9;
import com.ironsource.da;
import com.ironsource.ge;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.microsoft.identity.common.java.AuthenticationConstants;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class LbE<T extends LbE> implements zJ {
    private String AC;
    private String BOt;
    private String ISU;
    private String QM;
    private String Ry;
    private String jOT;
    private String tU;
    private String zJ;
    private final String LbE = BuildConfig.VERSION_NAME;
    private long QlQ = System.currentTimeMillis() / 1000;
    private int KN = 0;
    private int jC = 0;

    @JProtect
    private JSONObject kj() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(ge.E, 1);
            jSONObject.put(ge.B, Build.MODEL);
            jSONObject.put("vendor", Build.MANUFACTURER);
            jSONObject.put(b9.h.V, xD.QlQ());
            jSONObject.put(ge.f24506c0, xD.zJ());
        } catch (Throwable unused) {
        }
        return jSONObject;
    }

    public static LbE<LbE> tU() {
        return new LbE<>();
    }

    public String AC() {
        return this.QM;
    }

    public String BOt() {
        return this.ISU;
    }

    public String ISU() {
        return TextUtils.isEmpty(BuildConfig.VERSION_NAME) ? "" : BuildConfig.VERSION_NAME;
    }

    public String KN() {
        return this.zJ;
    }

    public String LbE() {
        return this.jOT;
    }

    public int QM() {
        return this.KN;
    }

    public String QlQ() {
        return this.tU;
    }

    @Override // com.bytedance.sdk.openadsdk.fzd.Ry.zJ
    @JProtect
    public JSONObject Ry() {
        JSONObject jSONObject;
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("ad_sdk_version", ISU());
            jSONObject2.put("app_version", xD.ISU());
            jSONObject2.put(da.a.f23979d, jC());
            jSONObject2.put("conn_type", kj.tU(FtF.Ry()));
            jSONObject2.put("appid", TextUtils.isEmpty(QM.tU().LbE()) ? "" : QM.tU().LbE());
            jSONObject2.put("device_info", kj());
            if (!TextUtils.isEmpty(zJ())) {
                jSONObject2.put("type", zJ());
            }
            jSONObject2.put(AuthenticationConstants.OAuth2.ERROR_CODE, jOT());
            if (!TextUtils.isEmpty(AC())) {
                jSONObject2.put("error_msg", AC());
            }
            if (!TextUtils.isEmpty(QlQ())) {
                jSONObject2.put("rit", QlQ());
            }
            if (!TextUtils.isEmpty(KN())) {
                jSONObject2.put("creative_id", KN());
            }
            if (QM() > 0) {
                jSONObject2.put("adtype", QM());
            }
            if (!TextUtils.isEmpty(BOt())) {
                jSONObject2.put("req_id", BOt());
            }
            if (!TextUtils.isEmpty(yN())) {
                jSONObject2.put("extra", yN());
            }
            String LbE = LbE();
            if (TextUtils.isEmpty(LbE)) {
                jSONObject = new JSONObject();
            } else {
                try {
                    jSONObject = new JSONObject(LbE);
                } catch (Exception unused) {
                    jSONObject = null;
                }
            }
            if (jSONObject != null) {
                jSONObject.put("os_version_int", Build.VERSION.SDK_INT);
                jSONObject2.put("event_extra", jSONObject.toString());
            } else if (!TextUtils.isEmpty(LbE)) {
                jSONObject2.put("event_extra", LbE);
            }
            if (!TextUtils.isEmpty(fzd())) {
                jSONObject2.put(IronSourceConstants.EVENTS_DURATION, fzd());
            }
        } catch (Throwable th2) {
            AC.Ry("LogStatsBase", th2.getMessage());
        }
        return jSONObject2;
    }

    public String fzd() {
        return this.AC;
    }

    public long jC() {
        return this.QlQ;
    }

    public int jOT() {
        return this.jC;
    }

    public String yN() {
        return this.BOt;
    }

    public String zJ() {
        return this.Ry;
    }

    public T ISU(String str) {
        this.BOt = str;
        return pjf();
    }

    public T KN(String str) {
        this.QM = str;
        return pjf();
    }

    public T LbE(String str) {
        this.zJ = str;
        return pjf();
    }

    public T QlQ(String str) {
        this.ISU = str;
        return pjf();
    }

    public T jC(String str) {
        this.AC = str;
        return pjf();
    }

    public T tU(String str) {
        this.jOT = str;
        return pjf();
    }

    public T zJ(String str) {
        this.tU = str;
        return pjf();
    }

    public T tU(int i10) {
        this.jC = i10;
        return pjf();
    }

    private T pjf() {
        return this;
    }

    public T Ry(String str) {
        this.Ry = str;
        return pjf();
    }

    public T Ry(int i10) {
        this.KN = i10;
        return pjf();
    }
}
