package com.bytedance.sdk.openadsdk.QM;

import android.os.SystemClock;
import android.text.TextUtils;
import com.bytedance.sdk.component.QlQ.jOT;
import com.bytedance.sdk.component.QlQ.pjf;
import com.bytedance.sdk.openadsdk.core.model.vv;
import com.bytedance.sdk.openadsdk.utils.xD;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.microsoft.identity.common.java.AuthenticationConstants;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class tU<T> implements pjf<T> {
    private final vv LbE;
    private final long Ry = SystemClock.elapsedRealtime();
    private final String tU;
    private final pjf<T> zJ;

    public tU(vv vvVar, String str, pjf<T> pjfVar) {
        this.zJ = pjfVar;
        this.LbE = vvVar;
        this.tU = str;
    }

    @Override // com.bytedance.sdk.component.QlQ.pjf
    public void Ry(jOT<T> jot) {
        pjf<T> pjfVar = this.zJ;
        if (pjfVar != null) {
            pjfVar.Ry(jot);
        }
        if (this.LbE != null) {
            final long elapsedRealtime = SystemClock.elapsedRealtime() - this.Ry;
            final int ISU = jot.ISU() / 1024;
            final int i10 = jot.KN() ? 1 : 0;
            com.bytedance.sdk.openadsdk.fzd.zJ.Ry("load_image_success", false, new com.bytedance.sdk.openadsdk.fzd.tU() { // from class: com.bytedance.sdk.openadsdk.QM.tU.1
                @Override // com.bytedance.sdk.openadsdk.fzd.tU
                public com.bytedance.sdk.openadsdk.fzd.Ry.zJ getLogStats() {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put(IronSourceConstants.EVENTS_DURATION, elapsedRealtime);
                    jSONObject.put("url", tU.this.tU);
                    jSONObject.put("preload_size", ISU);
                    jSONObject.put("local_cache", i10);
                    jSONObject.put("image_mode", tU.this.LbE.wJ());
                    return com.bytedance.sdk.openadsdk.fzd.Ry.LbE.tU().Ry("load_image_success").Ry(tU.this.LbE.him()).tU(jSONObject.toString());
                }
            });
        }
    }

    @Override // com.bytedance.sdk.component.QlQ.pjf
    public void Ry(final int i10, final String str, Throwable th2) {
        pjf<T> pjfVar = this.zJ;
        if (pjfVar != null) {
            pjfVar.Ry(i10, str, th2);
        }
        vv vvVar = this.LbE;
        if (vvVar == null || TextUtils.isEmpty(xD.Ry(vvVar))) {
            return;
        }
        final long elapsedRealtime = SystemClock.elapsedRealtime() - this.Ry;
        com.bytedance.sdk.openadsdk.fzd.zJ.Ry("load_image_error", false, new com.bytedance.sdk.openadsdk.fzd.tU() { // from class: com.bytedance.sdk.openadsdk.QM.tU.2
            @Override // com.bytedance.sdk.openadsdk.fzd.tU
            public com.bytedance.sdk.openadsdk.fzd.Ry.zJ getLogStats() {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(IronSourceConstants.EVENTS_DURATION, elapsedRealtime);
                jSONObject.put("url", tU.this.tU);
                jSONObject.put(AuthenticationConstants.OAuth2.ERROR_CODE, i10);
                jSONObject.put("error_message", str);
                jSONObject.put("image_mode", tU.this.LbE.wJ());
                return com.bytedance.sdk.openadsdk.fzd.Ry.LbE.tU().Ry("load_image_error").Ry(tU.this.LbE.him()).tU(jSONObject.toString());
            }
        });
    }
}
