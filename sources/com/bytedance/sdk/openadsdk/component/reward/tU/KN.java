package com.bytedance.sdk.openadsdk.component.reward.tU;

import android.widget.FrameLayout;
import com.bytedance.sdk.component.adexpress.tU.fzd;
import com.bytedance.sdk.openadsdk.component.reward.Ry.QlQ;
import com.bytedance.sdk.openadsdk.core.iy;
import com.bytedance.sdk.openadsdk.core.model.ri;
import com.bytedance.sdk.openadsdk.core.model.vv;
import com.bytedance.sdk.openadsdk.utils.qi;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class KN extends tU implements com.bytedance.sdk.openadsdk.AC.KN {

    /* renamed from: kj  reason: collision with root package name */
    private final ri f10832kj;
    private boolean pjf;

    public KN(com.bytedance.sdk.openadsdk.component.reward.Ry.Ry ry) {
        super(ry);
        this.f10832kj = (ri) ry.tU;
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.tU.tU
    public boolean KN() {
        return true;
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.tU.tU
    public boolean QlQ() {
        return true;
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.tU.tU
    public void Ry(FrameLayout frameLayout) {
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.tU.tU
    protected boolean bi() {
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.tU.Ry
    public boolean tU() {
        return this.pjf;
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.tU.tU
    public void utO() {
        iy jsObject;
        if (this.Ry.f10823cm.isFinishing()) {
            return;
        }
        if (!this.Ry.utO.jC() && !this.pjf) {
            com.bytedance.sdk.openadsdk.component.reward.view.tU Ry = this.Ry.utO.Ry();
            if (Ry != null && (jsObject = Ry.getJsObject()) != null) {
                jsObject.Ry(this);
                return;
            }
            return;
        }
        super.utO();
        if (this.Ry.utO.jC()) {
            VgX();
            this.Ry.uV.tU();
        }
    }

    public static void Ry(vv vvVar, boolean z10, String str) {
        HashMap hashMap = new HashMap();
        hashMap.put("is_backup", Boolean.valueOf(z10));
        com.bytedance.sdk.openadsdk.LbE.zJ.Ry("choose_ad_start_show", vvVar, str, hashMap);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("req_id", vvVar.Vr());
            jSONObject.put("is_backup", z10);
        } catch (JSONException unused) {
        }
        com.bytedance.sdk.openadsdk.fzd.zJ.Ry().Ry("choose_ad_start_show", jSONObject);
    }

    public void tU(boolean z10) {
        if (this.pjf) {
            return;
        }
        HashMap hashMap = new HashMap();
        hashMap.put("has_focus", Boolean.valueOf(z10));
        com.bytedance.sdk.openadsdk.LbE.zJ.Ry("choose_ad_focus_changed", this.f10832kj, this.Ry.QlQ, hashMap);
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.tU.tU
    public void Ry(com.bytedance.sdk.openadsdk.component.reward.view.ISU isu) {
        if (LbE.Ry(this.f10832kj)) {
            LbE.Ry(this.f10832kj, isu, this.Ry);
        } else {
            super.Ry(isu);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.AC.KN
    public void Ry(int i10, long j10) {
        this.pjf = true;
        int i11 = i10 - 1;
        this.f10832kj.Fyd(i11);
        com.bytedance.sdk.openadsdk.LbE.zJ.Ry(this.f10832kj, this.Ry.QlQ, i10, j10);
        com.bytedance.sdk.openadsdk.component.reward.Ry.Ry(this.f10832kj.YTP(), i11, this.Ry.LbE);
        qi.Ry(new Runnable() { // from class: com.bytedance.sdk.openadsdk.component.reward.tU.KN.1
            @Override // java.lang.Runnable
            public void run() {
                KN.this.utO();
                KN kn2 = KN.this;
                com.bytedance.sdk.openadsdk.component.reward.Ry.Ry ry = kn2.Ry;
                if (ry.Jl) {
                    kn2.VgX();
                    KN.this.Ry.uV.tU();
                    return;
                }
                QlQ.Ry KN = ry.uV.KN();
                if (KN != null) {
                    KN.pjf();
                }
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.AC.KN
    public void Ry(fzd fzdVar) {
        this.Ry.utO.Ry().tU(fzdVar);
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.tU.tU
    public void ISU() {
    }
}
