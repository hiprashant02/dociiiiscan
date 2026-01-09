package com.bytedance.sdk.openadsdk.component.reward.top;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.bytedance.sdk.component.utils.vv;
import com.bytedance.sdk.openadsdk.core.FtF;
import com.bytedance.sdk.openadsdk.core.QlQ.LbE;
import com.bytedance.sdk.openadsdk.core.QlQ.QlQ;
import com.bytedance.sdk.openadsdk.core.QlQ.jC;
import com.bytedance.sdk.openadsdk.core.model.pIU;
import com.bytedance.sdk.openadsdk.core.settings.pjf;
import com.bytedance.sdk.openadsdk.core.widget.ISU;
import com.bytedance.sdk.openadsdk.utils.QM;
import com.bytedance.sdk.openadsdk.utils.uV;
/* loaded from: classes.dex */
public class TopLayoutDislike2 extends QlQ implements Ry<TopLayoutDislike2> {
    private boolean hasCutDown;
    private boolean hasShowClose;
    private boolean isVast;
    private LbE mCloseBtn;
    private View mImgDislike;
    private ImageView mImgSound;
    private boolean mIsSoundMute;
    private CharSequence mProgressStr;
    private ImageView mSkipIV;
    private TextView mTextViewCountDown;
    private tU mTopListener;
    private boolean shouldShowSkipTime;
    private int skipTime;
    private int videoDuration;

    public TopLayoutDislike2(Context context) {
        this(context, null);
    }

    private ImageView getCommonRingBGImageView() {
        LbE lbE = new LbE(getContext());
        int zJ = uV.zJ(getContext(), 5.0f);
        lbE.setPadding(zJ, zJ, zJ, zJ);
        lbE.setScaleType(ImageView.ScaleType.CENTER);
        lbE.setBackground(com.bytedance.sdk.openadsdk.core.widget.LbE.Ry());
        return lbE;
    }

    private void initListener() {
        View view = this.mImgDislike;
        if (view != null) {
            view.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.component.reward.top.TopLayoutDislike2.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    if (TopLayoutDislike2.this.mTopListener != null) {
                        TopLayoutDislike2.this.mTopListener.zJ(view2);
                    }
                }
            });
        }
        ImageView imageView = this.mImgSound;
        if (imageView != null) {
            imageView.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.component.reward.top.TopLayoutDislike2.2
                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    Drawable Ry;
                    TopLayoutDislike2 topLayoutDislike2 = TopLayoutDislike2.this;
                    topLayoutDislike2.mIsSoundMute = !topLayoutDislike2.mIsSoundMute;
                    if (TopLayoutDislike2.this.mSkipIV != null) {
                        if (TopLayoutDislike2.this.mIsSoundMute) {
                            Ry = vv.zJ(TopLayoutDislike2.this.getContext(), "tt_reward_full_mute");
                        } else {
                            Ry = vv.zJ(TopLayoutDislike2.this.getContext(), "tt_reward_full_unmute");
                        }
                    } else if (TopLayoutDislike2.this.mIsSoundMute) {
                        Ry = QM.Ry(TopLayoutDislike2.this.getContext(), "tt_mute_wrapper");
                    } else {
                        Ry = QM.Ry(TopLayoutDislike2.this.getContext(), "tt_unmute_wrapper");
                    }
                    TopLayoutDislike2.this.mImgSound.setImageDrawable(Ry);
                    if (TopLayoutDislike2.this.mImgSound.getDrawable() != null) {
                        TopLayoutDislike2.this.mImgSound.getDrawable().setAutoMirrored(true);
                    }
                    if (TopLayoutDislike2.this.mTopListener != null) {
                        TopLayoutDislike2.this.mTopListener.tU(view2);
                    }
                }
            });
        }
        ImageView imageView2 = this.mSkipIV;
        if (imageView2 != null) {
            imageView2.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.component.reward.top.TopLayoutDislike2.3
                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    if (TopLayoutDislike2.this.mTopListener != null) {
                        TopLayoutDislike2.this.mTopListener.Ry(view2);
                    }
                }
            });
        } else {
            TextView textView = this.mTextViewCountDown;
            if (textView != null) {
                textView.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.component.reward.top.TopLayoutDislike2.4
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view2) {
                        if (TopLayoutDislike2.this.mTopListener != null) {
                            TopLayoutDislike2.this.mTopListener.Ry(view2);
                        }
                    }
                });
            }
        }
        LbE lbE = this.mCloseBtn;
        if (lbE != null) {
            lbE.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.component.reward.top.TopLayoutDislike2.5
                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    if (TopLayoutDislike2.this.mTopListener != null) {
                        TopLayoutDislike2.this.mTopListener.LbE(view2);
                    }
                }
            });
        }
    }

    private void initView() {
        int zJ = uV.zJ(getContext(), 16.0f);
        int zJ2 = uV.zJ(getContext(), 20.0f);
        int zJ3 = uV.zJ(getContext(), 28.0f);
        this.mImgSound = getCommonRingBGImageView();
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(zJ3, zJ3);
        layoutParams.leftMargin = zJ;
        layoutParams.topMargin = zJ2;
        this.mImgSound.setLayoutParams(layoutParams);
        ImageView commonRingBGImageView = getCommonRingBGImageView();
        this.mImgDislike = commonRingBGImageView;
        commonRingBGImageView.setId(520093713);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(zJ3, zJ3);
        layoutParams2.topMargin = zJ2;
        layoutParams2.leftMargin = zJ;
        this.mImgDislike.setLayoutParams(layoutParams2);
        View view = new View(getContext());
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(0, 0);
        layoutParams3.weight = 1.0f;
        view.setLayoutParams(layoutParams3);
        jC jCVar = new jC(getContext());
        this.mTextViewCountDown = jCVar;
        jCVar.setBackground(com.bytedance.sdk.openadsdk.core.widget.LbE.tU());
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-2, uV.zJ(getContext(), 28.0f));
        layoutParams4.topMargin = uV.zJ(getContext(), 20.0f);
        int zJ4 = uV.zJ(getContext(), 16.0f);
        layoutParams2.rightMargin = zJ4;
        layoutParams4.rightMargin = zJ4;
        int zJ5 = uV.zJ(getContext(), 12.0f);
        uV.zJ(getContext(), 5.0f);
        this.mTextViewCountDown.setPadding(zJ5, 0, zJ5, 0);
        this.mTextViewCountDown.setLayoutParams(layoutParams4);
        this.mTextViewCountDown.setGravity(17);
        this.mTextViewCountDown.setTextColor(-1);
        this.mTextViewCountDown.setTextSize(14.0f);
        this.mTextViewCountDown.setVisibility(8);
        ImageView commonRingBGImageView2 = getCommonRingBGImageView();
        this.mSkipIV = commonRingBGImageView2;
        commonRingBGImageView2.setId(520093714);
        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(zJ3, zJ3);
        layoutParams5.topMargin = zJ2;
        layoutParams5.rightMargin = zJ;
        this.mSkipIV.setLayoutParams(layoutParams5);
        this.mSkipIV.setScaleType(ImageView.ScaleType.CENTER_CROP);
        LbE tU = ISU.tU(getContext());
        this.mCloseBtn = tU;
        tU.setId(520093708);
        FrameLayout.LayoutParams layoutParams6 = new FrameLayout.LayoutParams(-2, -2);
        layoutParams6.gravity = 8388661;
        layoutParams6.topMargin = uV.zJ(getContext(), 20.0f);
        layoutParams6.rightMargin = uV.zJ(getContext(), 24.0f);
        this.mCloseBtn.setLayoutParams(layoutParams6);
        this.mCloseBtn.setContentDescription(vv.Ry(getContext(), "tt_ad_close_text"));
        this.mCloseBtn.setVisibility(8);
        addView(this.mImgSound);
        addView(this.mImgDislike);
        addView(view);
        addView(this.mTextViewCountDown);
        addView(this.mSkipIV);
        addView(this.mCloseBtn);
    }

    private void updateTime(boolean z10) {
        if (this.hasShowClose) {
            return;
        }
        if (this.shouldShowSkipTime) {
            this.mSkipIV.setVisibility(8);
            this.mTextViewCountDown.setVisibility(0);
        } else if (z10) {
            this.mTextViewCountDown.setVisibility(0);
            this.mSkipIV.setVisibility(8);
        } else {
            this.mTextViewCountDown.setVisibility(8);
            this.mSkipIV.setVisibility(0);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.Ry
    public void clickSkip() {
        ImageView imageView = this.mSkipIV;
        if (imageView != null) {
            imageView.performClick();
        }
        TextView textView = this.mTextViewCountDown;
        if (textView != null) {
            textView.performClick();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.Ry
    public void clickSound() {
        ImageView imageView = this.mImgSound;
        if (imageView != null) {
            imageView.performClick();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.Ry
    public View getCloseButton() {
        return this.mCloseBtn;
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.Ry
    public void setListener(tU tUVar) {
        this.mTopListener = tUVar;
    }

    public void setShouldShowSkipTime(boolean z10) {
        this.shouldShowSkipTime = z10;
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.Ry
    public void setShowDislike(boolean z10) {
        int i10;
        View view = this.mImgDislike;
        if (view != null && !this.isVast) {
            if (z10) {
                i10 = 0;
            } else {
                i10 = 8;
            }
            view.setVisibility(i10);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.Ry
    public void setShowSkip(boolean z10) {
        int i10;
        TextView textView = this.mTextViewCountDown;
        if (textView == null) {
            return;
        }
        if (!z10) {
            textView.setText("");
        }
        if (this.mSkipIV.getVisibility() == 4) {
            return;
        }
        this.hasShowClose = !z10;
        ImageView imageView = this.mSkipIV;
        int i11 = 0;
        if (z10 && this.hasCutDown) {
            i10 = 0;
        } else {
            i10 = 8;
        }
        imageView.setVisibility(i10);
        boolean z11 = z10 & (!TextUtils.isEmpty(this.mTextViewCountDown.getText()));
        TextView textView2 = this.mTextViewCountDown;
        if (!z11) {
            i11 = 8;
        }
        textView2.setVisibility(i11);
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.Ry
    public void setShowSound(boolean z10) {
        int i10;
        ImageView imageView = this.mImgSound;
        if (imageView != null) {
            if (z10) {
                i10 = 0;
            } else {
                i10 = 8;
            }
            imageView.setVisibility(i10);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.Ry
    public void setSkipEnable(boolean z10) {
        ImageView imageView = this.mSkipIV;
        if (imageView != null) {
            imageView.setEnabled(z10);
            this.mSkipIV.setClickable(z10);
            return;
        }
        TextView textView = this.mTextViewCountDown;
        if (textView != null) {
            textView.setEnabled(z10);
            this.mTextViewCountDown.setClickable(z10);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.Ry
    public void setSkipInvisiable() {
        this.mTextViewCountDown.setWidth(20);
        this.mTextViewCountDown.setVisibility(4);
        this.mSkipIV.setVisibility(4);
        this.hasShowClose = true;
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.Ry
    public void setSkipText(CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            return;
        }
        this.mTextViewCountDown.setText(charSequence);
        if (this.mTextViewCountDown.getVisibility() != 0) {
            this.mTextViewCountDown.setVisibility(0);
        }
        ImageView imageView = this.mSkipIV;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.Ry
    public void setSoundMute(boolean z10) {
        Drawable Ry;
        this.mIsSoundMute = z10;
        if (this.mSkipIV != null) {
            if (z10) {
                Ry = vv.zJ(getContext(), "tt_reward_full_mute");
            } else {
                Ry = vv.zJ(getContext(), "tt_reward_full_unmute");
            }
        } else if (z10) {
            Ry = QM.Ry(getContext(), "tt_mute_wrapper");
        } else {
            Ry = QM.Ry(getContext(), "tt_unmute_wrapper");
        }
        this.mImgSound.setImageDrawable(Ry);
        if (this.mImgSound.getDrawable() != null) {
            this.mImgSound.getDrawable().setAutoMirrored(true);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.Ry
    public void setTime(CharSequence charSequence, CharSequence charSequence2) {
        int parseInt;
        if (!TextUtils.isEmpty(charSequence)) {
            this.mProgressStr = charSequence;
        }
        if (this.mSkipIV == null) {
            return;
        }
        this.hasCutDown = true;
        if (this.shouldShowSkipTime) {
            TextView textView = this.mTextViewCountDown;
            textView.setText(((Object) this.mProgressStr) + "s");
            updateTime(false);
            return;
        }
        String str = (String) this.mProgressStr;
        try {
            int i10 = this.skipTime;
            if (i10 == 0) {
                parseInt = Integer.parseInt(str);
            } else {
                parseInt = i10 - (this.videoDuration - Integer.parseInt(str));
            }
            if (parseInt > 0) {
                if (this.skipTime == 0) {
                    updateTime(false);
                    return;
                }
                TextView textView2 = this.mTextViewCountDown;
                textView2.setText(parseInt + "s");
                updateTime(true);
                return;
            }
            TextView textView3 = this.mTextViewCountDown;
            textView3.setText(((Object) this.mProgressStr) + "s");
            updateTime(false);
        } catch (Exception unused) {
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.Ry
    public void showCloseButton() {
        setSkipInvisiable();
        this.mSkipIV.setVisibility(8);
        this.mCloseBtn.setVisibility(0);
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.Ry
    public void showCountDownText() {
        this.mTextViewCountDown.setVisibility(0);
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.Ry
    public void showSkipButton() {
        ImageView imageView = this.mSkipIV;
        if (imageView != null) {
            imageView.setVisibility(0);
        }
        this.mTextViewCountDown.setVisibility(8);
    }

    public TopLayoutDislike2(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public TopLayoutDislike2 load(com.bytedance.sdk.openadsdk.core.model.vv vvVar) {
        initView();
        this.mImgDislike.setVisibility(0);
        ((ImageView) this.mImgDislike).setImageResource(vv.LbE(FtF.Ry(), "tt_reward_full_feedback"));
        if (pjf.vIB().fzd(String.valueOf(vvVar.UMT())) && vvVar.ACI() != 5 && vvVar.ACI() != 6) {
            this.mSkipIV.setImageResource(vv.LbE(FtF.Ry(), "tt_skip_btn"));
        } else {
            this.mSkipIV.setImageResource(vv.LbE(FtF.Ry(), "tt_close_btn"));
        }
        if (this.mSkipIV.getDrawable() != null) {
            this.mSkipIV.getDrawable().setAutoMirrored(true);
        }
        this.mSkipIV.setVisibility(8);
        this.videoDuration = vvVar.Jl() == null ? 0 : ((int) vvVar.Jl().h()) * vvVar.Jl().D();
        if (com.bytedance.sdk.openadsdk.core.model.FtF.LbE(vvVar) && vvVar.BOt() != null) {
            this.videoDuration = (int) vvVar.BOt().tU();
        } else if (com.bytedance.sdk.openadsdk.core.model.FtF.QlQ(vvVar) && vvVar.BOt() != null) {
            this.videoDuration = (int) vvVar.BOt().LbE();
        }
        if (this.videoDuration <= 0) {
            this.videoDuration = 10;
        }
        if (vvVar.mKs() == 8 && vvVar.MSB() != null) {
            this.skipTime = FtF.LbE().vv(vvVar.MSB().getCodeId());
        } else {
            this.skipTime = FtF.LbE().BOt(vvVar.MSB().getCodeId());
        }
        if (pIU.zJ(vvVar)) {
            this.skipTime = FtF.LbE().Ry(String.valueOf(vvVar.UMT()), vvVar.LqB());
            this.videoDuration = vvVar.ib();
        }
        int i10 = this.skipTime;
        this.shouldShowSkipTime = i10 == -1 || i10 >= this.videoDuration;
        if (vvVar.OT()) {
            this.mImgDislike.setVisibility(8);
            this.isVast = true;
        }
        this.mTextViewCountDown.setVisibility(4);
        this.mTextViewCountDown.setText("");
        this.mTextViewCountDown.setEnabled(false);
        this.mTextViewCountDown.setClickable(false);
        initListener();
        return this;
    }

    public TopLayoutDislike2(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.mProgressStr = "";
        setOrientation(0);
    }

    public void clickDislike() {
    }
}
