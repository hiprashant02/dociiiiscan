package com.bytedance.sdk.openadsdk.core.jC;

import com.bytedance.sdk.openadsdk.utils.qi;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class yN implements com.bytedance.adsdk.ugeno.core.kj, com.bytedance.sdk.component.adexpress.tU.QM {
    private final String LbE;
    private long QlQ;
    private final com.bytedance.sdk.openadsdk.LbE.LbE.QlQ Ry;
    private final String tU;
    private final com.bytedance.sdk.openadsdk.core.model.vv zJ;

    public yN(com.bytedance.sdk.openadsdk.LbE.LbE.QlQ qlQ, String str, com.bytedance.sdk.openadsdk.core.model.vv vvVar, String str2) {
        this.Ry = qlQ;
        this.tU = str;
        this.LbE = str2;
        this.zJ = vvVar;
    }

    @Override // com.bytedance.sdk.component.adexpress.tU.QM
    public void BOt() {
        this.Ry.tU();
    }

    @Override // com.bytedance.sdk.component.adexpress.tU.QM
    public void ISU() {
        this.Ry.Ry(true);
        this.Ry.yN();
        qi.tU(new com.bytedance.sdk.component.jC.jC("native_success") { // from class: com.bytedance.sdk.openadsdk.core.jC.yN.2
            @Override // java.lang.Runnable
            public void run() {
                com.bytedance.sdk.openadsdk.LbE.zJ.tU(yN.this.zJ, yN.this.tU, "dynamic_backup_render", (JSONObject) null);
            }
        }, 10);
    }

    @Override // com.bytedance.sdk.component.adexpress.tU.QM
    public void KN(int i10) {
        final String str;
        System.currentTimeMillis();
        if (i10 == 3) {
            this.Ry.ISU("dynamic_render2_success");
            str = "dynamic2_render";
        } else {
            this.Ry.ISU("dynamic_render_success");
            str = "dynamic_backup_native_render";
        }
        this.Ry.Ry(true);
        qi.tU(new com.bytedance.sdk.component.jC.jC("dynamic_success") { // from class: com.bytedance.sdk.openadsdk.core.jC.yN.1
            @Override // java.lang.Runnable
            public void run() {
                com.bytedance.sdk.openadsdk.LbE.zJ.tU(yN.this.zJ, yN.this.tU, str, (JSONObject) null);
            }
        }, 10);
    }

    @Override // com.bytedance.sdk.component.adexpress.tU.QM
    public void LbE() {
        this.Ry.Ry();
    }

    @Override // com.bytedance.sdk.component.adexpress.tU.QM
    public void QM() {
        this.Ry.kj();
    }

    @Override // com.bytedance.sdk.component.adexpress.tU.QM
    public void QlQ() {
        this.Ry.tU();
    }

    @Override // com.bytedance.sdk.component.adexpress.tU.QM
    public void jC() {
        this.Ry.fzd();
    }

    public void jOT() {
        this.Ry.jOT();
        this.Ry.AC();
    }

    @Override // com.bytedance.sdk.component.adexpress.tU.QM
    public void zJ(int i10) {
        if (i10 == 3) {
            this.Ry.LbE("dynamic_sub_analysis2_end");
        } else {
            this.Ry.LbE("dynamic_sub_analysis_end");
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.tU.QM
    public void LbE(int i10) {
        if (i10 == 3) {
            this.Ry.LbE("dynamic_sub_render2_start");
        } else {
            this.Ry.LbE("dynamic_sub_render_start");
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.tU.QM
    public void QlQ(int i10) {
        if (i10 == 3) {
            this.Ry.LbE("dynamic_sub_render2_end");
        } else {
            this.Ry.LbE("dynamic_sub_render_end");
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.tU.QM
    public void Ry(boolean z10) {
        this.Ry.Ry(z10 ? 1 : 0);
    }

    @Override // com.bytedance.sdk.component.adexpress.tU.QM
    public void tU(int i10) {
        if (i10 == 3) {
            this.Ry.LbE("dynamic_sub_analysis2_start");
        } else {
            this.Ry.LbE("dynamic_sub_analysis_start");
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.tU.QM
    public void Ry(int i10, String str) {
        this.Ry.Ry(i10, str);
        jOT.Ry("Web", i10, str, this.tU, this.LbE, this.zJ);
    }

    @Override // com.bytedance.adsdk.ugeno.core.kj
    public void zJ() {
        this.Ry.QlQ("ugen_sub_render_start");
    }

    @Override // com.bytedance.adsdk.ugeno.core.kj
    public void tU() {
        this.Ry.QlQ("ugen_sub_analysis_end");
    }

    @Override // com.bytedance.sdk.component.adexpress.tU.QM
    public void Ry(int i10) {
        this.QlQ = System.currentTimeMillis();
        if (i10 == 3) {
            this.Ry.zJ("dynamic_render2_start");
        } else {
            this.Ry.zJ("dynamic_render_start");
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.tU.QM
    public void KN() {
        this.Ry.zJ();
    }

    @Override // com.bytedance.sdk.component.adexpress.tU.QM
    public void Ry(int i10, int i11, String str, boolean z10) {
        if (!z10) {
            this.Ry.Ry(true);
        }
        if (i10 == 3) {
            this.Ry.tU(i11, "dynamic_render2_error");
        } else {
            this.Ry.tU(i11, "dynamic_render_error");
        }
        jOT.Ry("NDR", i11, str, this.tU, this.LbE, this.zJ);
    }

    @Override // com.bytedance.adsdk.ugeno.core.kj
    public void Ry() {
        this.Ry.QlQ("ugen_render_start");
        this.Ry.QlQ("ugen_sub_analysis_start");
    }

    @Override // com.bytedance.adsdk.ugeno.core.kj
    public void Ry(com.bytedance.adsdk.ugeno.core.fzd fzdVar) {
        if (fzdVar.Ry() == 0) {
            this.Ry.QlQ("ugen_sub_render_end");
            this.Ry.KN("ugen_render_success");
        } else {
            this.Ry.zJ(fzdVar.Ry(), "ugen_render_error");
            jOT.Ry("UGen", fzdVar.Ry(), fzdVar.tU(), this.tU, this.LbE, this.zJ);
        }
        this.Ry.Ry(true);
    }
}
