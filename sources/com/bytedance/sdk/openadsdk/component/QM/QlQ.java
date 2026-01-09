package com.bytedance.sdk.openadsdk.component.QM;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.bytedance.sdk.openadsdk.core.jC.QlQ;
import com.bytedance.sdk.openadsdk.core.model.vv;
import com.bytedance.sdk.openadsdk.core.widget.PAGLogoView;
import com.bytedance.sdk.openadsdk.core.widget.pjf;
import com.bytedance.sdk.openadsdk.utils.uV;
/* loaded from: classes.dex */
public class QlQ extends zJ {
    Ry yN;

    /* loaded from: classes.dex */
    public interface Ry {
        void Ry(View view, int i10);
    }

    public QlQ(Context context, vv vvVar) {
        super(context);
        Ry(context, vvVar);
    }

    private void Ry(Context context, vv vvVar) {
        com.bytedance.sdk.openadsdk.core.jC.QlQ qlQ = new com.bytedance.sdk.openadsdk.core.jC.QlQ(context);
        com.bytedance.sdk.openadsdk.core.jC.LbE.Ry().zJ(qlQ);
        qlQ.Ry(vvVar, new QlQ.tU() { // from class: com.bytedance.sdk.openadsdk.component.QM.QlQ.1
            @Override // com.bytedance.sdk.openadsdk.core.jC.QlQ.tU
            public void Ry(int i10, int i11) {
            }

            @Override // com.bytedance.sdk.openadsdk.core.jC.QlQ.tU
            public View tU() {
                return QlQ.this;
            }

            @Override // com.bytedance.sdk.openadsdk.core.jC.QlQ.tU
            public View Ry() {
                ISU isu = QlQ.this.jC;
                if (isu != null) {
                    return isu.getTopDislike();
                }
                return null;
            }

            @Override // com.bytedance.sdk.openadsdk.core.jC.QlQ.tU
            public void Ry(View view, int i10) {
                Ry ry = QlQ.this.yN;
                if (ry != null) {
                    ry.Ry(view, i10);
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.jC.QlQ.tU
            public void e_() {
            }
        }, "open_ad");
        addView(qlQ, new ViewGroup.LayoutParams(-1, -1));
        qlQ.pjf();
        int zJ = uV.zJ(context, 9.0f);
        int zJ2 = uV.zJ(context, 10.0f);
        this.LbE = new PAGLogoView(context);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, uV.zJ(context, 14.0f));
        layoutParams.leftMargin = zJ2;
        layoutParams.bottomMargin = zJ2;
        layoutParams.addRule(12);
        layoutParams.addRule(9);
        addView(this.LbE, layoutParams);
        com.bytedance.sdk.openadsdk.core.widget.zJ zJVar = new com.bytedance.sdk.openadsdk.core.widget.zJ(context);
        this.AC = zJVar;
        zJVar.setPadding(zJ, 0, zJ, 0);
        this.AC.setScaleType(ImageView.ScaleType.FIT_CENTER);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(uV.zJ(context, 32.0f), uV.zJ(context, 14.0f));
        layoutParams2.addRule(12);
        layoutParams2.addRule(11);
        layoutParams2.setMargins(0, 0, zJ2, zJ2);
        addView(this.AC, layoutParams2);
        View view = this.jC;
        if (view != null) {
            addView(view);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.QM.zJ
    public com.bytedance.sdk.openadsdk.core.QlQ.LbE getAdIconView() {
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.component.QM.zJ
    public com.bytedance.sdk.openadsdk.core.QlQ.jC getAdTitleTextView() {
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.component.QM.zJ
    public pjf getScoreBar() {
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.component.QM.zJ
    public View getUserInfo() {
        return null;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.yN = null;
    }

    public void setRenderListener(Ry ry) {
        this.yN = ry;
    }
}
