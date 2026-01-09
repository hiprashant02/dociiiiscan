package com.bytedance.sdk.openadsdk.component.QM;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.bytedance.sdk.component.utils.vv;
import com.bytedance.sdk.openadsdk.core.widget.FtF;
import com.bytedance.sdk.openadsdk.core.widget.PAGLogoView;
import com.bytedance.sdk.openadsdk.core.widget.pjf;
import com.bytedance.sdk.openadsdk.utils.QM;
import com.bytedance.sdk.openadsdk.utils.uV;
/* loaded from: classes.dex */
public class LbE extends zJ {
    private final com.bytedance.sdk.openadsdk.core.QlQ.QlQ FtF;
    private final pjf fzd;

    /* renamed from: kj  reason: collision with root package name */
    private final com.bytedance.sdk.openadsdk.core.QlQ.jC f10806kj;
    private final com.bytedance.sdk.openadsdk.core.QlQ.LbE pjf;
    private final com.bytedance.sdk.openadsdk.core.QlQ.zJ yN;

    public LbE(Context context) {
        super(context);
        setId(520093753);
        setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        setBackgroundColor(0);
        int zJ = uV.zJ(context, 8.0f);
        int zJ2 = uV.zJ(context, 9.0f);
        int zJ3 = uV.zJ(context, 10.0f);
        int zJ4 = uV.zJ(context, 40.0f);
        com.bytedance.sdk.openadsdk.core.widget.zJ zJVar = new com.bytedance.sdk.openadsdk.core.widget.zJ(context);
        this.AC = zJVar;
        zJVar.setPadding(zJ2, 0, zJ2, 0);
        this.AC.setScaleType(ImageView.ScaleType.FIT_CENTER);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(uV.zJ(context, 32.0f), uV.zJ(context, 14.0f));
        layoutParams.addRule(12);
        layoutParams.addRule(11);
        layoutParams.setMargins(0, 0, zJ3, zJ3);
        this.AC.setLayoutParams(layoutParams);
        com.bytedance.sdk.openadsdk.core.QlQ.zJ zJVar2 = new com.bytedance.sdk.openadsdk.core.QlQ.zJ(context);
        this.yN = zJVar2;
        zJVar2.setBackgroundColor(-1);
        zJVar2.setId(520093758);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, uV.zJ(context, 107.0f));
        layoutParams2.addRule(12);
        zJVar2.setLayoutParams(layoutParams2);
        com.bytedance.sdk.openadsdk.core.QlQ.QlQ qlQ = new com.bytedance.sdk.openadsdk.core.QlQ.QlQ(context);
        qlQ.setOrientation(0);
        qlQ.setGravity(16);
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-2, -2);
        layoutParams3.gravity = 17;
        qlQ.setLayoutParams(layoutParams3);
        zJVar2.addView(qlQ);
        FtF ftF = new FtF(context);
        this.KN = ftF;
        ftF.setId(520093759);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(zJ4, zJ4);
        layoutParams4.rightMargin = zJ;
        layoutParams4.setMarginEnd(zJ);
        this.KN.setLayoutParams(layoutParams4);
        com.bytedance.sdk.openadsdk.core.QlQ.jC jCVar = new com.bytedance.sdk.openadsdk.core.QlQ.jC(context);
        this.ISU = jCVar;
        jCVar.setId(520093761);
        this.ISU.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
        this.ISU.setEllipsize(TextUtils.TruncateAt.END);
        this.ISU.setMaxLines(2);
        this.ISU.setTextColor(Color.parseColor("#161823"));
        this.ISU.setTextSize(30.0f);
        qlQ.addView(this.KN);
        qlQ.addView(this.ISU);
        com.bytedance.sdk.openadsdk.core.QlQ.zJ zJVar3 = new com.bytedance.sdk.openadsdk.core.QlQ.zJ(context);
        RelativeLayout.LayoutParams layoutParams5 = new RelativeLayout.LayoutParams(-1, -1);
        layoutParams5.addRule(2, zJVar2.getId());
        layoutParams5.addRule(10);
        zJVar3.setLayoutParams(layoutParams5);
        com.bytedance.sdk.openadsdk.core.QlQ.LbE lbE = new com.bytedance.sdk.openadsdk.core.QlQ.LbE(context);
        this.Ry = lbE;
        lbE.setId(520093754);
        this.Ry.setScaleType(ImageView.ScaleType.CENTER_CROP);
        zJVar3.addView(this.Ry, new FrameLayout.LayoutParams(-1, -1));
        com.bytedance.sdk.openadsdk.core.QlQ.zJ zJVar4 = new com.bytedance.sdk.openadsdk.core.QlQ.zJ(context);
        this.tU = zJVar4;
        zJVar4.setId(520093755);
        FrameLayout.LayoutParams layoutParams6 = new FrameLayout.LayoutParams(-1, -1);
        layoutParams6.gravity = 17;
        zJVar3.addView(this.tU, layoutParams6);
        com.bytedance.sdk.openadsdk.core.QlQ.LbE lbE2 = new com.bytedance.sdk.openadsdk.core.QlQ.LbE(context);
        this.zJ = lbE2;
        lbE2.setId(520093756);
        zJVar3.addView(this.zJ, new FrameLayout.LayoutParams(-1, -1));
        com.bytedance.sdk.openadsdk.core.QlQ.jC jCVar2 = new com.bytedance.sdk.openadsdk.core.QlQ.jC(context);
        this.QlQ = jCVar2;
        jCVar2.setId(520093717);
        this.QlQ.setBackground(QM.Ry(context, Color.parseColor("#b3000000"), 24));
        this.QlQ.setEllipsize(TextUtils.TruncateAt.END);
        this.QlQ.setGravity(17);
        this.QlQ.setSingleLine(true);
        this.QlQ.setText(vv.Ry(context, "tt_video_download_apk"));
        this.QlQ.setTextColor(-1);
        this.QlQ.setTextSize(1, 16.0f);
        this.QlQ.setTag("open_ad_click_button_tag");
        FrameLayout.LayoutParams layoutParams7 = new FrameLayout.LayoutParams(uV.zJ(context, 236.0f), uV.zJ(context, 48.0f));
        layoutParams7.gravity = 81;
        layoutParams7.bottomMargin = uV.zJ(context, 32.0f);
        zJVar3.addView(this.QlQ, layoutParams7);
        com.bytedance.sdk.openadsdk.core.QlQ.QlQ qlQ2 = new com.bytedance.sdk.openadsdk.core.QlQ.QlQ(context);
        this.FtF = qlQ2;
        qlQ2.setOrientation(0);
        qlQ2.setGravity(16);
        qlQ2.setBackground(new Ry(context));
        qlQ2.setPadding(uV.zJ(context, 16.0f), uV.zJ(context, 8.0f), uV.zJ(context, 16.0f), uV.zJ(context, 8.0f));
        RelativeLayout.LayoutParams layoutParams8 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams8.addRule(10);
        layoutParams8.topMargin = uV.zJ(context, 90.0f);
        qlQ2.setLayoutParams(layoutParams8);
        FtF ftF2 = new FtF(context);
        this.pjf = ftF2;
        qlQ2.addView(ftF2, new LinearLayout.LayoutParams(uV.zJ(context, 36.0f), uV.zJ(context, 36.0f)));
        com.bytedance.sdk.openadsdk.core.QlQ.QlQ qlQ3 = new com.bytedance.sdk.openadsdk.core.QlQ.QlQ(context);
        qlQ3.setOrientation(1);
        LinearLayout.LayoutParams layoutParams9 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams9.leftMargin = uV.zJ(context, 8.0f);
        qlQ2.addView(qlQ3, layoutParams9);
        com.bytedance.sdk.openadsdk.core.QlQ.jC jCVar3 = new com.bytedance.sdk.openadsdk.core.QlQ.jC(context);
        this.f10806kj = jCVar3;
        jCVar3.setTextColor(-1);
        qlQ3.addView(jCVar3, new LinearLayout.LayoutParams(-2, -2));
        pjf pjfVar = new pjf(context, true);
        this.fzd = pjfVar;
        qlQ3.addView(pjfVar, new LinearLayout.LayoutParams(-2, -2));
        PAGLogoView pAGLogoView = new PAGLogoView(context);
        this.LbE = pAGLogoView;
        pAGLogoView.setId(520093757);
        FrameLayout.LayoutParams layoutParams10 = new FrameLayout.LayoutParams(-2, uV.zJ(context, 14.0f));
        layoutParams10.gravity = 83;
        zJVar3.addView(this.LbE, layoutParams10);
        addView(zJVar3);
        addView(this.AC);
        addView(zJVar2);
        addView(this.jC);
        addView(qlQ2);
    }

    @Override // com.bytedance.sdk.openadsdk.component.QM.zJ
    public com.bytedance.sdk.openadsdk.core.QlQ.LbE getAdIconView() {
        return this.pjf;
    }

    @Override // com.bytedance.sdk.openadsdk.component.QM.zJ
    public com.bytedance.sdk.openadsdk.core.QlQ.jC getAdTitleTextView() {
        return this.f10806kj;
    }

    @Override // com.bytedance.sdk.openadsdk.component.QM.zJ
    public com.bytedance.sdk.openadsdk.core.QlQ.QlQ getOverlayLayout() {
        return this.FtF;
    }

    @Override // com.bytedance.sdk.openadsdk.component.QM.zJ
    public pjf getScoreBar() {
        return this.fzd;
    }

    @Override // com.bytedance.sdk.openadsdk.component.QM.zJ
    public View getUserInfo() {
        return this.yN;
    }

    /* loaded from: classes.dex */
    private static final class Ry extends Drawable {
        private final boolean LbE;
        private final RectF Ry = new RectF();
        private final Paint tU = new Paint();
        private final Path zJ = new Path();
        private static final int QlQ = Color.parseColor("#b0000000");
        private static final int KN = Color.parseColor("#40000000");

        public Ry(Context context) {
            this.LbE = com.bytedance.sdk.component.adexpress.LbE.tU.Ry(context);
        }

        @Override // android.graphics.drawable.Drawable
        public void draw(Canvas canvas) {
            canvas.drawPath(this.zJ, this.tU);
        }

        @Override // android.graphics.drawable.Drawable
        public int getOpacity() {
            return -3;
        }

        @Override // android.graphics.drawable.Drawable
        protected void onBoundsChange(Rect rect) {
            float[] fArr;
            int i10;
            int i11;
            super.onBoundsChange(rect);
            this.Ry.set(rect);
            this.zJ.reset();
            int height = rect.height() / 2;
            Path path = this.zJ;
            RectF rectF = this.Ry;
            if (this.LbE) {
                float f10 = height;
                fArr = new float[]{f10, f10, 0.0f, 0.0f, 0.0f, 0.0f, f10, f10};
            } else {
                float f11 = height;
                fArr = new float[]{0.0f, 0.0f, f11, f11, f11, f11, 0.0f, 0.0f};
            }
            path.addRoundRect(rectF, fArr, Path.Direction.CW);
            float f12 = rect.right;
            int[] iArr = new int[2];
            boolean z10 = this.LbE;
            if (z10) {
                i10 = KN;
            } else {
                i10 = QlQ;
            }
            iArr[0] = i10;
            if (z10) {
                i11 = QlQ;
            } else {
                i11 = KN;
            }
            iArr[1] = i11;
            this.tU.setShader(new LinearGradient(0.0f, 0.0f, f12, 0.0f, iArr, (float[]) null, Shader.TileMode.CLAMP));
        }

        @Override // android.graphics.drawable.Drawable
        public void setAlpha(int i10) {
        }

        @Override // android.graphics.drawable.Drawable
        public void setColorFilter(ColorFilter colorFilter) {
        }
    }
}
