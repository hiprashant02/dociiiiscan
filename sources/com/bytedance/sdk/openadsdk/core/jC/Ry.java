package com.bytedance.sdk.openadsdk.core.jC;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import com.bytedance.sdk.openadsdk.TTDislikeDialogAbstract;
import com.bytedance.sdk.openadsdk.activity.TTDelegateActivity;
import com.bytedance.sdk.openadsdk.core.Gn;
import com.bytedance.sdk.openadsdk.core.yN.tU.KN;
import com.bytedance.sdk.openadsdk.utils.uV;
import com.bytedance.sdk.openadsdk.utils.xD;
/* loaded from: classes.dex */
public abstract class Ry extends com.bytedance.sdk.openadsdk.core.QlQ.zJ {
    protected String AC;
    protected boolean BOt;
    protected int ISU;
    protected String KN;
    protected com.bytedance.sdk.openadsdk.zJ.zJ LbE;
    protected int QM;
    protected TTDislikeDialogAbstract QlQ;
    private com.bytedance.sdk.openadsdk.LbE.ISU Ry;
    protected int jC;
    protected boolean jOT;
    protected Context tU;
    protected com.bytedance.sdk.openadsdk.core.model.vv zJ;

    public Ry(Context context) {
        super(context);
        this.KN = "embeded_ad";
        this.BOt = true;
        this.jOT = true;
        setTag("tt_express_backup_fl_tag_26");
    }

    public void Ry() {
        TTDislikeDialogAbstract tTDislikeDialogAbstract = this.QlQ;
        if (tTDislikeDialogAbstract != null) {
            tTDislikeDialogAbstract.show();
            return;
        }
        com.bytedance.sdk.openadsdk.zJ.zJ zJVar = this.LbE;
        if (zJVar != null) {
            zJVar.Ry();
        } else {
            TTDelegateActivity.Ry(this.zJ, (String) null);
        }
    }

    protected abstract void Ry(View view, int i10, com.bytedance.sdk.openadsdk.core.model.fzd fzdVar);

    /* JADX INFO: Access modifiers changed from: protected */
    public String getDescription() {
        if (!TextUtils.isEmpty(this.zJ.ka())) {
            return this.zJ.ka();
        }
        if (!TextUtils.isEmpty(this.zJ.OgT())) {
            return this.zJ.OgT();
        }
        return "";
    }

    protected String getNameOrSource() {
        com.bytedance.sdk.openadsdk.core.model.vv vvVar = this.zJ;
        if (vvVar == null) {
            return "";
        }
        if (vvVar.XXD() != null && !TextUtils.isEmpty(this.zJ.XXD().tU())) {
            return this.zJ.XXD().tU();
        }
        if (TextUtils.isEmpty(this.zJ.Fyd())) {
            return "";
        }
        return this.zJ.Fyd();
    }

    public float getRealHeight() {
        return uV.LbE(this.tU, this.jC);
    }

    public float getRealWidth() {
        return uV.LbE(this.tU, this.ISU);
    }

    @Override // android.view.View
    public Object getTag() {
        return "tt_express_backup_fl_tag_26";
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public String getTitle() {
        if (this.zJ.XXD() != null && !TextUtils.isEmpty(this.zJ.XXD().tU())) {
            return this.zJ.XXD().tU();
        }
        if (!TextUtils.isEmpty(this.zJ.Fyd())) {
            return this.zJ.Fyd();
        }
        if (!TextUtils.isEmpty(this.zJ.ka())) {
            return this.zJ.ka();
        }
        return "";
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public com.bytedance.sdk.openadsdk.core.yN.tU.KN getVideoView() {
        com.bytedance.sdk.openadsdk.core.yN.tU.KN kn2;
        com.bytedance.sdk.openadsdk.core.model.vv vvVar = this.zJ;
        if (vvVar != null && this.tU != null) {
            if (com.bytedance.sdk.openadsdk.core.model.vv.QlQ(vvVar)) {
                try {
                    kn2 = new com.bytedance.sdk.openadsdk.core.yN.tU.KN(this.tU, this.zJ, this.KN, true, false, this.Ry);
                    kn2.setVideoCacheUrl(this.AC);
                    kn2.setControllerStatusCallBack(new KN.tU() { // from class: com.bytedance.sdk.openadsdk.core.jC.Ry.2
                        @Override // com.bytedance.sdk.openadsdk.core.yN.tU.KN.tU
                        public void Ry(boolean z10, long j10, long j11, long j12, boolean z11) {
                        }
                    });
                    kn2.setIsAutoPlay(this.BOt);
                    kn2.setIsQuiet(this.jOT);
                } catch (Throwable unused) {
                }
                if (!com.bytedance.sdk.openadsdk.core.model.vv.QlQ(this.zJ) && kn2 != null && kn2.Ry(0L, true, false)) {
                    return kn2;
                }
            }
            kn2 = null;
            if (!com.bytedance.sdk.openadsdk.core.model.vv.QlQ(this.zJ)) {
            }
        }
        return null;
    }

    public void setDislikeInner(Gn gn2) {
        if (gn2 instanceof com.bytedance.sdk.openadsdk.zJ.zJ) {
            this.LbE = (com.bytedance.sdk.openadsdk.zJ.zJ) gn2;
        }
    }

    public void setDislikeOuter(TTDislikeDialogAbstract tTDislikeDialogAbstract) {
        com.bytedance.sdk.openadsdk.core.model.vv vvVar;
        if (tTDislikeDialogAbstract != null && (vvVar = this.zJ) != null) {
            tTDislikeDialogAbstract.setMaterialMeta(vvVar.Cn(), this.zJ.SaP());
        }
        this.QlQ = tTDislikeDialogAbstract;
    }

    @Override // android.view.View
    public void setTag(Object obj) {
        super.setTag("tt_express_backup_fl_tag_26");
    }

    public Ry(Context context, String str) {
        super(context);
        this.KN = "embeded_ad";
        this.BOt = true;
        this.jOT = true;
        this.AC = str;
        setTag("tt_express_backup_fl_tag_26");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void Ry(View view, boolean z10) {
        com.bytedance.sdk.openadsdk.core.tU.tU tUVar;
        if (view == null) {
            return;
        }
        if (z10) {
            Context context = this.tU;
            com.bytedance.sdk.openadsdk.core.model.vv vvVar = this.zJ;
            String str = this.KN;
            tUVar = new com.bytedance.sdk.openadsdk.core.tU.Ry(context, vvVar, str, xD.Ry(str));
        } else {
            Context context2 = this.tU;
            com.bytedance.sdk.openadsdk.core.model.vv vvVar2 = this.zJ;
            String str2 = this.KN;
            tUVar = new com.bytedance.sdk.openadsdk.core.tU.tU(context2, vvVar2, str2, xD.Ry(str2));
        }
        view.setOnTouchListener(tUVar);
        view.setOnClickListener(tUVar);
        tUVar.Ry(new tU() { // from class: com.bytedance.sdk.openadsdk.core.jC.Ry.1
            @Override // com.bytedance.sdk.openadsdk.core.jC.tU
            public void Ry(View view2, int i10, com.bytedance.sdk.openadsdk.core.model.fzd fzdVar) {
                Ry.this.Ry(view2, i10, fzdVar);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void Ry(int i10) {
        this.jOT = com.bytedance.sdk.openadsdk.core.FtF.LbE().zJ(String.valueOf(this.QM));
        int tU = com.bytedance.sdk.openadsdk.core.FtF.LbE().tU(i10);
        if (3 == tU) {
            this.BOt = false;
            return;
        }
        int zJ = com.bytedance.sdk.component.utils.kj.zJ(com.bytedance.sdk.openadsdk.core.FtF.Ry());
        if (1 != tU || !xD.LbE(zJ)) {
            if (2 == tU) {
                if (xD.QlQ(zJ) || xD.LbE(zJ) || xD.KN(zJ)) {
                    this.BOt = true;
                    return;
                }
                return;
            } else if (5 != tU) {
                return;
            } else {
                if (!xD.LbE(zJ) && !xD.KN(zJ)) {
                    return;
                }
            }
        }
        this.BOt = true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void Ry(View view) {
        com.bytedance.sdk.openadsdk.core.model.vv vvVar = this.zJ;
        if (vvVar == null || vvVar.Jl() == null || view == null) {
            return;
        }
        boolean z10 = true;
        Ry(view, (this.zJ.utO() == 1 && this.BOt) ? false : false);
    }
}
