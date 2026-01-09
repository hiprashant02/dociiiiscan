package com.bytedance.sdk.openadsdk.LbE.QlQ.tU;

import com.microsoft.identity.common.java.AuthenticationConstants;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class BOt implements zJ {
    private String KN;
    private int LbE;
    private String QlQ;
    private String Ry;
    private long tU;
    private long zJ;

    public void Ry(String str) {
        this.Ry = str;
    }

    public void tU(long j10) {
        this.zJ = j10;
    }

    public void zJ(String str) {
        this.KN = str;
    }

    public void Ry(long j10) {
        this.tU = j10;
    }

    public void tU(String str) {
        this.QlQ = str;
    }

    public void Ry(int i10) {
        this.LbE = i10;
    }

    @Override // com.bytedance.sdk.openadsdk.LbE.QlQ.tU.zJ
    public void Ry(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        try {
            jSONObject.put("preload_url", this.Ry);
            jSONObject.put("preload_size", this.tU);
            jSONObject.put("load_time", this.zJ);
            jSONObject.put(AuthenticationConstants.OAuth2.ERROR_CODE, this.LbE);
            jSONObject.put("error_message", this.QlQ);
            jSONObject.put("error_message_server", this.KN);
        } catch (Throwable th2) {
            com.bytedance.sdk.component.utils.AC.Ry("LoadVideoErrorModel", th2.getMessage());
        }
    }
}
