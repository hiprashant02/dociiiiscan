package com.bytedance.sdk.openadsdk.LbE.QlQ.tU;

import c4.a;
import com.microsoft.identity.common.java.AuthenticationConstants;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class fzd implements zJ {
    private final int LbE;
    private final String QlQ;
    private long Ry;
    private long tU;
    private final int zJ;

    public fzd(a aVar) {
        this.zJ = aVar.a();
        this.LbE = aVar.c();
        this.QlQ = aVar.d();
    }

    public void Ry(long j10) {
        this.Ry = j10;
    }

    public void tU(long j10) {
        this.tU = j10;
    }

    @Override // com.bytedance.sdk.openadsdk.LbE.QlQ.tU.zJ
    public void Ry(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        try {
            jSONObject.put("buffers_time", this.Ry);
            jSONObject.put("total_duration", this.tU);
            jSONObject.put(AuthenticationConstants.OAuth2.ERROR_CODE, this.zJ);
            jSONObject.put("extra_error_code", this.LbE);
            jSONObject.put("error_message", this.QlQ);
        } catch (Throwable th2) {
            com.bytedance.sdk.component.utils.AC.Ry("PlayErrorModel", th2.getMessage());
        }
    }
}
