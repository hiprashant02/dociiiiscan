package com.bytedance.sdk.openadsdk.core.widget;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.bytedance.sdk.openadsdk.utils.uV;
/* loaded from: classes.dex */
public class jC extends com.bytedance.sdk.openadsdk.core.QlQ.ISU {
    private boolean ISU;
    private boolean KN;
    private com.bytedance.sdk.openadsdk.core.QlQ.jC LbE;
    private com.bytedance.sdk.openadsdk.core.QlQ.LbE QlQ;
    private FtF Ry;
    private com.bytedance.sdk.openadsdk.core.QlQ.jC tU;
    private QM zJ;

    public jC(Context context) {
        super(context);
        setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
        if (Ry()) {
            tU();
        }
    }

    protected boolean Ry() {
        return true;
    }

    public com.bytedance.sdk.openadsdk.core.QlQ.jC getDownloadButton() {
        return this.LbE;
    }

    public QM getLoadingProgressBar() {
        return this.zJ;
    }

    public void setProgress(int i10) {
        QM qm2 = this.zJ;
        if (qm2 != null) {
            qm2.setProgress(i10);
        }
    }

    public void tU() {
        if (this.KN) {
            return;
        }
        this.KN = true;
        Context context = getContext();
        setBackgroundColor(Color.parseColor("#2E2E2E"));
        LinearLayout linearLayout = new LinearLayout(context);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams.addRule(13);
        linearLayout.setLayoutParams(layoutParams);
        linearLayout.setGravity(17);
        linearLayout.setOrientation(1);
        FtF ftF = new FtF(context);
        this.Ry = ftF;
        ftF.setId(520093745);
        int zJ = uV.zJ(context, 64.0f);
        this.Ry.setLayoutParams(new RelativeLayout.LayoutParams(zJ, zJ));
        com.bytedance.sdk.openadsdk.core.QlQ.jC jCVar = new com.bytedance.sdk.openadsdk.core.QlQ.jC(context);
        this.tU = jCVar;
        jCVar.setId(520093746);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(uV.zJ(context, 219.0f), -2);
        layoutParams2.topMargin = uV.zJ(context, 16.0f);
        this.tU.setLayoutParams(layoutParams2);
        this.tU.setEllipsize(TextUtils.TruncateAt.END);
        this.tU.setGravity(17);
        this.tU.setMaxWidth(uV.zJ(context, 150.0f));
        this.tU.setMaxLines(2);
        this.tU.setTextColor(-1);
        this.tU.setTextSize(1, 16.0f);
        QM qm2 = new QM(context);
        this.zJ = qm2;
        qm2.setId(520093748);
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(uV.zJ(context, 219.0f), uV.zJ(context, 6.0f));
        layoutParams3.topMargin = uV.zJ(context, 24.0f);
        this.zJ.setLayoutParams(layoutParams3);
        this.LbE = new com.bytedance.sdk.openadsdk.core.QlQ.jC(context);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(uV.zJ(context, 138.0f), uV.zJ(context, 42.0f));
        layoutParams4.topMargin = uV.zJ(context, 48.0f);
        this.LbE.setLayoutParams(layoutParams4);
        this.LbE.setTextColor(-1);
        this.LbE.setTextSize(16.0f);
        this.LbE.setGravity(17);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setStroke(2, -1);
        gradientDrawable.setCornerRadius(layoutParams4.height / 2);
        this.LbE.setBackground(gradientDrawable);
        linearLayout.addView(this.Ry);
        linearLayout.addView(this.tU);
        linearLayout.addView(this.zJ);
        linearLayout.addView(this.LbE);
        Ry(context);
        addView(linearLayout);
        addView(this.QlQ);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:39:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void Ry(final com.bytedance.sdk.openadsdk.core.model.vv r9, int r10) {
        /*
            r8 = this;
            boolean r0 = r8.KN
            if (r0 == 0) goto Le0
            if (r9 == 0) goto Le0
            boolean r0 = r8.ISU
            if (r0 == 0) goto Lc
            goto Le0
        Lc:
            r0 = 1
            r8.ISU = r0
            boolean r1 = r9.FQj()
            r2 = 8
            if (r1 != 0) goto L4b
            com.bytedance.sdk.openadsdk.core.model.kj r3 = r9.FBi()
            if (r3 == 0) goto L4b
            com.bytedance.sdk.openadsdk.core.model.kj r3 = r9.FBi()
            java.lang.String r3 = r3.Ry()
            boolean r3 = android.text.TextUtils.isEmpty(r3)
            if (r3 != 0) goto L4b
            com.bytedance.sdk.openadsdk.core.model.kj r3 = r9.FBi()     // Catch: java.lang.Throwable -> L4b
            com.bytedance.sdk.component.QlQ.BOt r3 = com.bytedance.sdk.openadsdk.QM.LbE.Ry(r3)     // Catch: java.lang.Throwable -> L4b
            com.bytedance.sdk.openadsdk.QM.tU r4 = new com.bytedance.sdk.openadsdk.QM.tU     // Catch: java.lang.Throwable -> L4b
            com.bytedance.sdk.openadsdk.core.model.kj r5 = r9.FBi()     // Catch: java.lang.Throwable -> L4b
            java.lang.String r5 = r5.Ry()     // Catch: java.lang.Throwable -> L4b
            com.bytedance.sdk.openadsdk.utils.utO r6 = new com.bytedance.sdk.openadsdk.utils.utO     // Catch: java.lang.Throwable -> L4b
            com.bytedance.sdk.openadsdk.core.widget.FtF r7 = r8.Ry     // Catch: java.lang.Throwable -> L4b
            r6.<init>(r7)     // Catch: java.lang.Throwable -> L4b
            r4.<init>(r9, r5, r6)     // Catch: java.lang.Throwable -> L4b
            r3.Ry(r4)     // Catch: java.lang.Throwable -> L4b
            goto L50
        L4b:
            com.bytedance.sdk.openadsdk.core.widget.FtF r3 = r8.Ry
            r3.setVisibility(r2)
        L50:
            if (r1 == 0) goto L5a
            com.bytedance.sdk.openadsdk.core.QlQ.jC r1 = r8.tU
            java.lang.String r2 = "Loading"
            r1.setText(r2)
            goto L73
        L5a:
            java.lang.String r1 = r9.ka()
            boolean r1 = android.text.TextUtils.isEmpty(r1)
            if (r1 != 0) goto L6e
            com.bytedance.sdk.openadsdk.core.QlQ.jC r1 = r8.tU
            java.lang.String r2 = r9.ka()
            r1.setText(r2)
            goto L73
        L6e:
            com.bytedance.sdk.openadsdk.core.QlQ.jC r1 = r8.tU
            r1.setVisibility(r2)
        L73:
            com.bytedance.sdk.openadsdk.core.QlQ.jC r1 = r8.LbE
            if (r1 == 0) goto L7e
            java.lang.String r2 = r9.sI()
            r1.setText(r2)
        L7e:
            com.bytedance.sdk.openadsdk.core.QlQ.LbE r1 = r8.QlQ
            if (r1 == 0) goto Le0
            com.bytedance.sdk.openadsdk.core.widget.jC$1 r2 = new com.bytedance.sdk.openadsdk.core.widget.jC$1
            r2.<init>()
            r1.setOnClickListener(r2)
            com.bytedance.sdk.openadsdk.core.QlQ.LbE r9 = r8.QlQ
            android.view.ViewGroup$LayoutParams r9 = r9.getLayoutParams()
            android.view.ViewGroup$MarginLayoutParams r9 = (android.view.ViewGroup.MarginLayoutParams) r9
            r1 = 1103101952(0x41c00000, float:24.0)
            if (r10 != r0) goto Lb9
            android.content.Context r10 = r8.getContext()
            r0 = 1115684864(0x42800000, float:64.0)
            int r10 = com.bytedance.sdk.openadsdk.utils.uV.zJ(r10, r0)
            r9.width = r10
            android.content.Context r10 = r8.getContext()
            int r10 = com.bytedance.sdk.openadsdk.utils.uV.zJ(r10, r1)
            r9.height = r10
            android.content.Context r10 = r8.getContext()
            r0 = 1114636288(0x42700000, float:60.0)
            int r10 = com.bytedance.sdk.openadsdk.utils.uV.zJ(r10, r0)
            r9.bottomMargin = r10
            goto Ldb
        Lb9:
            android.content.Context r10 = r8.getContext()
            r0 = 1109655552(0x42240000, float:41.0)
            int r10 = com.bytedance.sdk.openadsdk.utils.uV.zJ(r10, r0)
            r9.width = r10
            android.content.Context r10 = r8.getContext()
            r0 = 1097859072(0x41700000, float:15.0)
            int r10 = com.bytedance.sdk.openadsdk.utils.uV.zJ(r10, r0)
            r9.height = r10
            android.content.Context r10 = r8.getContext()
            int r10 = com.bytedance.sdk.openadsdk.utils.uV.zJ(r10, r1)
            r9.bottomMargin = r10
        Ldb:
            com.bytedance.sdk.openadsdk.core.QlQ.LbE r10 = r8.QlQ
            r10.setLayoutParams(r9)
        Le0:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.widget.jC.Ry(com.bytedance.sdk.openadsdk.core.model.vv, int):void");
    }

    public void Ry(Context context) {
        com.bytedance.sdk.openadsdk.core.QlQ.LbE lbE = new com.bytedance.sdk.openadsdk.core.QlQ.LbE(context);
        this.QlQ = lbE;
        lbE.setImageDrawable(com.bytedance.sdk.component.utils.vv.zJ(context, "tt_ad_logo_big"));
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(uV.zJ(context, 64.0f), uV.zJ(context, 24.0f));
        layoutParams.bottomMargin = uV.zJ(context, 60.0f);
        layoutParams.addRule(14);
        layoutParams.addRule(12);
        this.QlQ.setLayoutParams(layoutParams);
    }
}
