package com.bytedance.sdk.openadsdk.core.zJ;

import android.content.Context;
import android.graphics.Color;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.bytedance.sdk.openadsdk.TTDislikeDialogAbstract;
import com.bytedance.sdk.openadsdk.activity.TTDelegateActivity;
import com.bytedance.sdk.openadsdk.activity.TTWebsiteActivity;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdWrapperListener;
import com.bytedance.sdk.openadsdk.core.jC.ACI;
import com.bytedance.sdk.openadsdk.core.jC.FtF;
import com.bytedance.sdk.openadsdk.core.jC.jC;
import com.bytedance.sdk.openadsdk.core.jC.vv;
import com.bytedance.sdk.openadsdk.core.model.fzd;
import com.bytedance.sdk.openadsdk.core.model.kj;
import com.bytedance.sdk.openadsdk.core.widget.AC;
import com.bytedance.sdk.openadsdk.core.widget.PAGLogoView;
import com.bytedance.sdk.openadsdk.core.widget.pjf;
import com.bytedance.sdk.openadsdk.core.widget.yN;
import com.bytedance.sdk.openadsdk.core.yN.tU.KN;
import com.bytedance.sdk.openadsdk.utils.QM;
import com.bytedance.sdk.openadsdk.utils.uV;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.vungle.ads.internal.protos.Sdk$SDKError;
import java.util.List;
/* loaded from: classes.dex */
public class Ry extends com.bytedance.sdk.openadsdk.core.jC.Ry {
    public static FtF[] Ry = {new FtF(1, 6.4f, Sdk$SDKError.Reason.WEBVIEW_ERROR_VALUE, 50), new FtF(4, 1.2f, 300, IronSourceConstants.INTERSTITIAL_DAILY_CAPPED)};
    private vv fzd;

    /* renamed from: kj  reason: collision with root package name */
    private String f10966kj;
    private PAGBannerAdWrapperListener pjf;
    private C0254Ry yN;

    public Ry(Context context) {
        super(context);
        this.tU = context;
    }

    public void setAdInteractionListener(PAGBannerAdWrapperListener pAGBannerAdWrapperListener) {
        this.pjf = pAGBannerAdWrapperListener;
    }

    public void setClosedListenerKey(String str) {
        this.f10966kj = str;
    }

    private C0254Ry ISU() {
        int zJ = uV.zJ(this.tU, 38.0f);
        int zJ2 = (int) (uV.zJ(this.tU, 25.0f) / 5.0d);
        int zJ3 = uV.zJ(this.tU, 10.0f);
        int zJ4 = uV.zJ(this.tU, 2.0f);
        int zJ5 = uV.zJ(this.tU, 6.0f);
        int zJ6 = uV.zJ(this.tU, 8.0f);
        RelativeLayout relativeLayout = new RelativeLayout(this.tU);
        addView(relativeLayout, -1, -1);
        com.bytedance.sdk.openadsdk.core.widget.FtF ftF = new com.bytedance.sdk.openadsdk.core.widget.FtF(this.tU);
        ftF.setId(520093738);
        TextView textView = new TextView(this.tU);
        textView.setId(520093730);
        pjf pjfVar = new pjf(this.tU);
        pjfVar.setId(520093735);
        View pAGLogoView = new PAGLogoView(this.tU);
        pAGLogoView.setId(520093739);
        TextView textView2 = new TextView(this.tU);
        textView2.setId(520093703);
        C0254Ry c0254Ry = new C0254Ry(ftF, textView, pjfVar, pAGLogoView, textView2);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(zJ, zJ);
        layoutParams.addRule(15);
        layoutParams.addRule(9);
        layoutParams.addRule(20);
        layoutParams.setMarginStart(zJ5);
        layoutParams.setMargins(zJ5, 0, 0, 0);
        ftF.setLayoutParams(layoutParams);
        ftF.setBackgroundColor(-1);
        ftF.setScaleType(ImageView.ScaleType.FIT_XY);
        relativeLayout.addView(ftF);
        LinearLayout linearLayout = new LinearLayout(this.tU);
        linearLayout.setOrientation(1);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams2.addRule(15);
        layoutParams2.addRule(16, textView2.getId());
        layoutParams2.addRule(17, ftF.getId());
        layoutParams2.setMarginStart(zJ6);
        layoutParams2.setMarginEnd(zJ6);
        layoutParams2.addRule(0, textView2.getId());
        layoutParams2.addRule(1, ftF.getId());
        layoutParams2.setMargins(zJ6, 0, zJ6, 0);
        relativeLayout.addView(linearLayout, layoutParams2);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, -2);
        textView.setTextDirection(5);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setGravity(80);
        textView.setMaxLines(1);
        textView.setTextColor(Color.parseColor("#FF333333"));
        textView.setTextSize(12.0f);
        textView.setLayoutParams(layoutParams3);
        linearLayout.addView(textView);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams4.topMargin = zJ4;
        pjfVar.setLayoutParams(layoutParams4);
        linearLayout.addView(pjfVar);
        RelativeLayout.LayoutParams layoutParams5 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams5.addRule(20);
        layoutParams5.addRule(9);
        layoutParams5.addRule(12);
        pAGLogoView.setLayoutParams(layoutParams5);
        relativeLayout.addView(pAGLogoView);
        RelativeLayout.LayoutParams layoutParams6 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams6.addRule(11);
        layoutParams6.addRule(15);
        layoutParams6.setMarginEnd(zJ5);
        layoutParams6.addRule(21);
        layoutParams6.rightMargin = zJ5;
        textView2.setBackground(QM.Ry(this.tU, 12));
        textView2.setEllipsize(TextUtils.TruncateAt.END);
        textView2.setGravity(17);
        textView2.setMaxLines(1);
        textView2.setPadding(zJ3, zJ2, zJ3, zJ2);
        textView2.setText(com.bytedance.sdk.component.utils.vv.Ry(this.tU, "tt_video_download_apk"));
        textView2.setTextColor(Color.parseColor("#f0f0f0"));
        textView2.setTextSize(10.0f);
        textView2.setLayoutParams(layoutParams6);
        relativeLayout.addView(textView2);
        return c0254Ry;
    }

    private C0254Ry KN() {
        int zJ = uV.zJ(this.tU, 8.0f);
        yN yNVar = new yN(this.tU);
        yNVar.setId(520093736);
        yNVar.setScaleType(ImageView.ScaleType.FIT_CENTER);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 17;
        addView(yNVar, layoutParams);
        View pAGLogoView = new PAGLogoView(this.tU);
        pAGLogoView.setId(520093739);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-2, -2);
        layoutParams2.setMargins(zJ, zJ, 0, 0);
        layoutParams2.gravity = 8388659;
        pAGLogoView.setLayoutParams(layoutParams2);
        addView(pAGLogoView);
        return new C0254Ry(pAGLogoView, yNVar);
    }

    private void LbE() {
        C0254Ry KN = KN();
        this.yN = KN;
        View view = KN.KN;
        if (view != null) {
            view.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.zJ.Ry.2
                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    TTWebsiteActivity.Ry(((com.bytedance.sdk.openadsdk.core.jC.Ry) Ry.this).tU, ((com.bytedance.sdk.openadsdk.core.jC.Ry) Ry.this).zJ, ((com.bytedance.sdk.openadsdk.core.jC.Ry) Ry.this).KN);
                }
            });
        }
        yN yNVar = this.yN.Ry;
        if (yNVar != null) {
            List<kj> fEc = this.zJ.fEc();
            if (fEc != null && !fEc.isEmpty()) {
                com.bytedance.sdk.openadsdk.FtF.zJ.Ry().Ry(fEc.get(0), yNVar, this.zJ);
            }
            Ry((View) yNVar, true);
            yNVar.setTag(520093762, Boolean.TRUE);
        }
    }

    private C0254Ry QM() {
        int zJ = uV.zJ(this.tU, 8.0f);
        int zJ2 = uV.zJ(this.tU, 21.0f);
        RelativeLayout relativeLayout = new RelativeLayout(this.tU);
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
        relativeLayout.setPadding(zJ, zJ, zJ, zJ2);
        relativeLayout.setLayoutParams(layoutParams);
        addView(relativeLayout);
        LinearLayout linearLayout = new LinearLayout(this.tU);
        linearLayout.setId(520093737);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams2.addRule(12);
        linearLayout.setGravity(16);
        linearLayout.setOrientation(0);
        linearLayout.setLayoutParams(layoutParams2);
        relativeLayout.addView(linearLayout);
        com.bytedance.sdk.openadsdk.core.widget.FtF ftF = new com.bytedance.sdk.openadsdk.core.widget.FtF(this.tU);
        ftF.setId(520093738);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(uV.zJ(this.tU, 52.0f), uV.zJ(this.tU, 52.0f));
        ftF.setScaleType(ImageView.ScaleType.FIT_XY);
        ftF.setLayoutParams(layoutParams3);
        linearLayout.addView(ftF);
        LinearLayout linearLayout2 = new LinearLayout(this.tU);
        linearLayout2.setOrientation(1);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(0, -2);
        layoutParams4.weight = 1.0f;
        layoutParams4.leftMargin = zJ;
        layoutParams4.rightMargin = zJ;
        layoutParams4.setMarginStart(zJ);
        layoutParams4.setMarginEnd(zJ);
        linearLayout.addView(linearLayout2, layoutParams4);
        TextView textView = new TextView(this.tU);
        textView.setId(520093730);
        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(-1, -2);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setMaxLines(1);
        textView.setTextColor(Color.parseColor("#FF3E3E3E"));
        textView.setTextSize(12.0f);
        textView.setLayoutParams(layoutParams5);
        linearLayout2.addView(textView);
        pjf pjfVar = new pjf(this.tU);
        pjfVar.setId(520093735);
        LinearLayout.LayoutParams layoutParams6 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams6.topMargin = uV.zJ(this.tU, 4.0f);
        linearLayout2.addView(pjfVar, layoutParams6);
        TextView textView2 = new TextView(this.tU);
        textView2.setId(520093703);
        LinearLayout.LayoutParams layoutParams7 = new LinearLayout.LayoutParams(uV.zJ(this.tU, 76.0f), uV.zJ(this.tU, 36.0f));
        textView2.setBackground(QM.Ry(this.tU, 18));
        textView2.setEllipsize(TextUtils.TruncateAt.END);
        textView2.setMaxLines(1);
        textView2.setGravity(17);
        textView2.setText(com.bytedance.sdk.component.utils.vv.Ry(this.tU, "tt_video_download_apk"));
        textView2.setTextColor(-1);
        textView2.setTextSize(14.0f);
        textView2.setLayoutParams(layoutParams7);
        linearLayout.addView(textView2);
        FrameLayout frameLayout = new FrameLayout(this.tU);
        RelativeLayout.LayoutParams layoutParams8 = new RelativeLayout.LayoutParams(-1, -1);
        layoutParams8.addRule(2, linearLayout.getId());
        layoutParams8.bottomMargin = zJ2;
        frameLayout.setLayoutParams(layoutParams8);
        relativeLayout.addView(frameLayout);
        AC ac2 = new AC(this.tU);
        ac2.setId(520093736);
        FrameLayout.LayoutParams layoutParams9 = new FrameLayout.LayoutParams(-2, -1);
        layoutParams9.gravity = 17;
        ac2.setLayoutParams(layoutParams9);
        frameLayout.addView(ac2);
        View pAGLogoView = new PAGLogoView(this.tU);
        pAGLogoView.setId(520093739);
        RelativeLayout.LayoutParams layoutParams10 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams10.addRule(10);
        layoutParams10.addRule(9);
        layoutParams10.setMargins(zJ, zJ, 0, 0);
        pAGLogoView.setLayoutParams(layoutParams10);
        relativeLayout.addView(pAGLogoView);
        return new C0254Ry(ftF, pAGLogoView, textView2, textView, ac2, pjfVar, frameLayout);
    }

    private void QlQ() {
        TextView textView;
        com.bytedance.sdk.openadsdk.core.model.vv vvVar = this.zJ;
        if (vvVar != null) {
            int wJ = vvVar.wJ();
            float zJ = (this.jC * 1.0f) / uV.zJ(this.tU, 250.0f);
            if (this.zJ.Jl() == null) {
                C0254Ry jC = jC();
                this.yN = jC;
                yN yNVar = jC.Ry;
                ImageView imageView = jC.zJ;
                TextView textView2 = jC.tU;
                TextView textView3 = jC.ISU;
                ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
                if (layoutParams != null) {
                    layoutParams.width = (int) (uV.zJ(this.tU, 45.0f) * zJ);
                    layoutParams.height = (int) (uV.zJ(this.tU, 45.0f) * zJ);
                }
                textView2.setTextSize(2, uV.tU(this.tU, textView2.getTextSize()) * zJ);
                textView3.setTextSize(2, uV.tU(this.tU, textView3.getTextSize()) * zJ);
                View view = this.yN.KN;
                if (view != null) {
                    view.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.zJ.Ry.3
                        @Override // android.view.View.OnClickListener
                        public void onClick(View view2) {
                            TTWebsiteActivity.Ry(((com.bytedance.sdk.openadsdk.core.jC.Ry) Ry.this).tU, ((com.bytedance.sdk.openadsdk.core.jC.Ry) Ry.this).zJ, ((com.bytedance.sdk.openadsdk.core.jC.Ry) Ry.this).KN);
                        }
                    });
                }
                if (wJ == 33) {
                    yNVar.setRatio(1.0f);
                } else {
                    yNVar.setRatio(1.91f);
                }
                List<kj> fEc = this.zJ.fEc();
                if (fEc != null && !fEc.isEmpty()) {
                    com.bytedance.sdk.openadsdk.FtF.zJ.Ry().Ry(fEc.get(0), yNVar, this.zJ);
                    com.bytedance.sdk.openadsdk.FtF.zJ.Ry().Ry(fEc.get(0).Ry(), this.yN.QlQ);
                }
                if (this.zJ.FBi() == null || TextUtils.isEmpty(this.zJ.FBi().Ry())) {
                    textView = textView2;
                } else {
                    textView = textView2;
                    com.bytedance.sdk.openadsdk.FtF.zJ.Ry().Ry(this.zJ.FBi().Ry(), this.zJ.FBi().tU(), this.zJ.FBi().zJ(), imageView, this.zJ);
                }
                textView.setText(this.zJ.ka());
                if (!TextUtils.isEmpty(this.zJ.sI())) {
                    textView3.setText(this.zJ.sI());
                } else {
                    textView3.setVisibility(8);
                }
                uV.Ry((TextView) null, this.yN.LbE, this.zJ);
                Ry((View) yNVar, true);
                yNVar.setTag(520093762, Boolean.TRUE);
                Ry((View) this, true);
                Ry((View) textView3, true);
                return;
            }
            C0254Ry QM = QM();
            this.yN = QM;
            TextView textView4 = QM.tU;
            TextView textView5 = QM.ISU;
            AC ac2 = QM.jC;
            textView4.setTextSize(2, uV.tU(this.tU, textView4.getTextSize()) * zJ);
            textView5.setTextSize(2, uV.tU(this.tU, textView5.getTextSize()) * zJ);
            com.bytedance.sdk.openadsdk.FtF.zJ.Ry().Ry(this.zJ.Jl().c(), this.yN.QlQ);
            View view2 = this.yN.KN;
            if (view2 != null) {
                view2.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.zJ.Ry.4
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view3) {
                        TTWebsiteActivity.Ry(((com.bytedance.sdk.openadsdk.core.jC.Ry) Ry.this).tU, ((com.bytedance.sdk.openadsdk.core.jC.Ry) Ry.this).zJ, ((com.bytedance.sdk.openadsdk.core.jC.Ry) Ry.this).KN);
                    }
                });
            }
            if (wJ == 15) {
                ac2.setRatio(0.5625f);
            } else if (wJ == 5) {
                ac2.setRatio(1.7777778f);
            } else {
                ac2.setRatio(1.0f);
            }
            ac2.removeAllViews();
            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -1);
            com.bytedance.sdk.openadsdk.core.yN.tU.KN videoView = getVideoView();
            if (videoView != null) {
                vv vvVar2 = this.fzd;
                if (vvVar2 instanceof ACI) {
                    videoView.setVideoAdInteractionListener((ACI) vvVar2);
                }
                ac2.addView(videoView, layoutParams2);
                videoView.setAdCreativeClickListener(new KN.Ry() { // from class: com.bytedance.sdk.openadsdk.core.zJ.Ry.5
                    @Override // com.bytedance.sdk.openadsdk.core.yN.tU.KN.Ry
                    public void Ry(View view3, int i10) {
                        if (Ry.this.pjf != null) {
                            Ry.this.pjf.onAdClicked();
                        }
                    }
                });
                jC clickCreativeListener = this.fzd.getClickCreativeListener();
                if (clickCreativeListener != null) {
                    clickCreativeListener.Ry(videoView.getNativeVideoController());
                }
            }
            if (this.zJ.FBi() != null && !TextUtils.isEmpty(this.zJ.FBi().Ry())) {
                com.bytedance.sdk.openadsdk.FtF.zJ.Ry().Ry(this.zJ.FBi().Ry(), this.zJ.FBi().tU(), this.zJ.FBi().zJ(), this.yN.zJ, this.zJ);
            }
            textView4.setText(this.zJ.ka());
            uV.Ry((TextView) null, this.yN.LbE, this.zJ);
            if (!TextUtils.isEmpty(this.zJ.sI())) {
                textView5.setText(this.zJ.sI());
            } else {
                textView5.setVisibility(8);
            }
            Ry((View) videoView, true);
            if (videoView != null) {
                videoView.setTag(520093762, Boolean.TRUE);
            }
            Ry((View) this, true);
            Ry((View) textView5, true);
            Ry(ac2);
        }
    }

    private C0254Ry jC() {
        int zJ = uV.zJ(this.tU, 8.0f);
        int zJ2 = uV.zJ(this.tU, 21.0f);
        RelativeLayout relativeLayout = new RelativeLayout(this.tU);
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
        relativeLayout.setPadding(zJ, zJ, zJ, zJ2);
        relativeLayout.setLayoutParams(layoutParams);
        addView(relativeLayout);
        LinearLayout linearLayout = new LinearLayout(this.tU);
        linearLayout.setId(520093737);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams2.addRule(12);
        linearLayout.setGravity(16);
        linearLayout.setOrientation(0);
        linearLayout.setLayoutParams(layoutParams2);
        relativeLayout.addView(linearLayout);
        com.bytedance.sdk.openadsdk.core.widget.FtF ftF = new com.bytedance.sdk.openadsdk.core.widget.FtF(this.tU);
        ftF.setId(520093738);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(uV.zJ(this.tU, 52.0f), uV.zJ(this.tU, 52.0f));
        ftF.setScaleType(ImageView.ScaleType.FIT_XY);
        ftF.setLayoutParams(layoutParams3);
        linearLayout.addView(ftF);
        LinearLayout linearLayout2 = new LinearLayout(this.tU);
        linearLayout2.setOrientation(1);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(0, -2);
        layoutParams4.weight = 1.0f;
        layoutParams4.leftMargin = zJ;
        layoutParams4.rightMargin = zJ;
        layoutParams4.setMarginStart(zJ);
        layoutParams4.setMarginEnd(zJ);
        linearLayout.addView(linearLayout2, layoutParams4);
        TextView textView = new TextView(this.tU);
        textView.setId(520093730);
        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(-1, -2);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setMaxLines(1);
        textView.setTextColor(Color.parseColor("#FF3E3E3E"));
        textView.setTextSize(12.0f);
        textView.setLayoutParams(layoutParams5);
        linearLayout2.addView(textView);
        pjf pjfVar = new pjf(this.tU);
        pjfVar.setId(520093735);
        linearLayout2.addView(pjfVar, new LinearLayout.LayoutParams(-2, -2));
        TextView textView2 = new TextView(this.tU);
        textView2.setId(520093703);
        LinearLayout.LayoutParams layoutParams6 = new LinearLayout.LayoutParams(uV.zJ(this.tU, 76.0f), uV.zJ(this.tU, 36.0f));
        textView2.setBackground(QM.Ry(this.tU, 18));
        textView2.setEllipsize(TextUtils.TruncateAt.END);
        textView2.setMaxLines(1);
        textView2.setGravity(17);
        textView2.setText(com.bytedance.sdk.component.utils.vv.Ry(this.tU, "tt_video_download_apk"));
        textView2.setTextColor(-1);
        textView2.setTextSize(14.0f);
        textView2.setLayoutParams(layoutParams6);
        linearLayout.addView(textView2);
        FrameLayout frameLayout = new FrameLayout(this.tU);
        frameLayout.setLayoutDirection(3);
        RelativeLayout.LayoutParams layoutParams7 = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams7.addRule(2, linearLayout.getId());
        layoutParams7.bottomMargin = zJ2;
        frameLayout.setLayoutParams(layoutParams7);
        relativeLayout.addView(frameLayout);
        yN yNVar = new yN(this.tU);
        yNVar.setId(520093736);
        yNVar.setScaleType(ImageView.ScaleType.FIT_CENTER);
        FrameLayout.LayoutParams layoutParams8 = new FrameLayout.LayoutParams(-2, -1);
        layoutParams8.gravity = 17;
        frameLayout.addView(yNVar, layoutParams8);
        View pAGLogoView = new PAGLogoView(this.tU);
        pAGLogoView.setId(520093739);
        RelativeLayout.LayoutParams layoutParams9 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams9.addRule(10);
        layoutParams9.addRule(9);
        layoutParams9.setMargins(zJ, zJ, 0, 0);
        pAGLogoView.setLayoutParams(layoutParams9);
        relativeLayout.addView(pAGLogoView);
        return new C0254Ry(ftF, pAGLogoView, textView2, textView, yNVar, pjfVar, frameLayout);
    }

    private void tU() {
        FtF Ry2 = Ry(this.fzd.getExpectExpressWidth(), this.fzd.getExpectExpressHeight());
        if (this.fzd.getExpectExpressWidth() > 0 && this.fzd.getExpectExpressHeight() > 0) {
            this.ISU = uV.zJ(this.tU, this.fzd.getExpectExpressWidth());
            this.jC = uV.zJ(this.tU, this.fzd.getExpectExpressHeight());
        } else {
            int zJ = uV.zJ(this.tU);
            this.ISU = zJ;
            this.jC = Float.valueOf(zJ / Ry2.tU).intValue();
        }
        int i10 = this.ISU;
        if (i10 > 0 && i10 > uV.zJ(this.tU)) {
            float zJ2 = uV.zJ(this.tU) / this.ISU;
            this.ISU = uV.zJ(this.tU);
            this.jC = Float.valueOf(this.jC * zJ2).intValue();
        }
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new ViewGroup.LayoutParams(this.ISU, this.jC);
        }
        layoutParams.width = this.ISU;
        layoutParams.height = this.jC;
        if (layoutParams instanceof FrameLayout.LayoutParams) {
            ((FrameLayout.LayoutParams) layoutParams).gravity = 17;
        }
        setLayoutParams(layoutParams);
        com.bytedance.sdk.openadsdk.core.model.vv vvVar = this.zJ;
        if (vvVar != null) {
            int wJ = vvVar.wJ();
            if (wJ != 1010 && wJ != 1011 && wJ != 1012) {
                Ry(Ry2);
            } else {
                LbE();
            }
        }
    }

    private void zJ() {
        float zJ = (this.jC * 1.0f) / uV.zJ(this.tU, 50.0f);
        int i10 = this.ISU;
        if ((this.jC * 1.0f) / i10 > 0.21875f) {
            zJ = (i10 * 1.0f) / uV.zJ(this.tU, 320.0f);
        }
        C0254Ry ISU = ISU();
        this.yN = ISU;
        ImageView imageView = ISU.zJ;
        TextView textView = ISU.tU;
        pjf pjfVar = ISU.LbE;
        TextView textView2 = ISU.ISU;
        textView.setTextSize(2, uV.tU(this.tU, textView.getTextSize()) * zJ);
        textView2.setTextSize(2, uV.tU(this.tU, textView2.getTextSize()) * zJ);
        View view = this.yN.KN;
        if (view != null) {
            view.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.zJ.Ry.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    TTWebsiteActivity.Ry(((com.bytedance.sdk.openadsdk.core.jC.Ry) Ry.this).tU, ((com.bytedance.sdk.openadsdk.core.jC.Ry) Ry.this).zJ, ((com.bytedance.sdk.openadsdk.core.jC.Ry) Ry.this).KN);
                }
            });
        }
        ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.width = (int) (uV.zJ(this.tU, 38.0f) * zJ);
            layoutParams.height = (int) (uV.zJ(this.tU, 38.0f) * zJ);
        }
        if (this.zJ.FBi() != null && !TextUtils.isEmpty(this.zJ.FBi().Ry())) {
            com.bytedance.sdk.openadsdk.FtF.zJ.Ry().Ry(this.zJ.FBi().Ry(), this.zJ.FBi().tU(), this.zJ.FBi().zJ(), imageView, this.zJ);
        }
        textView.setText(this.zJ.ka());
        if (!TextUtils.isEmpty(this.zJ.sI())) {
            textView2.setText(this.zJ.sI());
        } else {
            textView2.setVisibility(8);
        }
        uV.Ry((TextView) null, pjfVar, this.zJ);
        Ry((View) imageView, true);
        imageView.setTag(520093762, Boolean.TRUE);
        Ry((View) this, true);
        Ry((View) textView2, true);
    }

    @Override // com.bytedance.sdk.openadsdk.core.jC.Ry
    protected void Ry(View view, int i10, fzd fzdVar) {
        vv vvVar = this.fzd;
        if (vvVar != null) {
            vvVar.Ry(view, i10, fzdVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void Ry(com.bytedance.sdk.openadsdk.core.model.vv vvVar, vv vvVar2, com.bytedance.sdk.openadsdk.ACI.Ry.Ry.KN kn2) {
        setBackgroundColor(-1);
        this.zJ = vvVar;
        this.fzd = vvVar2;
        this.KN = "banner_ad";
        vvVar2.addView(this, new ViewGroup.LayoutParams(-2, -2));
        tU();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.bytedance.sdk.openadsdk.core.zJ.Ry$Ry  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0254Ry {
        TextView ISU;
        View KN;
        pjf LbE;
        FrameLayout QlQ;
        public yN Ry;
        private AC jC;
        public TextView tU;
        ImageView zJ;

        C0254Ry(ImageView imageView, TextView textView, pjf pjfVar, View view, TextView textView2) {
            this.zJ = imageView;
            this.tU = textView;
            this.LbE = pjfVar;
            this.KN = view;
            this.ISU = textView2;
        }

        public C0254Ry(ImageView imageView, View view, TextView textView, TextView textView2, yN yNVar, pjf pjfVar, FrameLayout frameLayout) {
            this.zJ = imageView;
            this.KN = view;
            this.ISU = textView;
            this.tU = textView2;
            this.Ry = yNVar;
            this.LbE = pjfVar;
            this.QlQ = frameLayout;
        }

        public C0254Ry(ImageView imageView, View view, TextView textView, TextView textView2, AC ac2, pjf pjfVar, FrameLayout frameLayout) {
            this.zJ = imageView;
            this.KN = view;
            this.ISU = textView;
            this.tU = textView2;
            this.jC = ac2;
            this.LbE = pjfVar;
            this.QlQ = frameLayout;
        }

        public C0254Ry(View view, yN yNVar) {
            this.KN = view;
            this.Ry = yNVar;
        }
    }

    private void Ry(FtF ftF) {
        if (ftF.Ry == 1) {
            zJ();
        } else {
            QlQ();
        }
    }

    public static FtF Ry(int i10, int i11) {
        try {
            return ((double) i11) >= Math.floor((((double) i10) * 450.0d) / 600.0d) ? Ry[1] : Ry[0];
        } catch (Throwable unused) {
            return Ry[0];
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.jC.Ry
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
            TTDelegateActivity.Ry(this.zJ, this.f10966kj);
        }
    }
}
