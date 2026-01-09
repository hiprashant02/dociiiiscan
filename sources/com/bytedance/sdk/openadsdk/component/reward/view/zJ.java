package com.bytedance.sdk.openadsdk.component.reward.view;

import android.animation.Keyframe;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.box.androidsdk.content.models.BoxItem;
import com.bytedance.sdk.openadsdk.core.model.vv;
import com.bytedance.sdk.openadsdk.core.widget.FtF;
import com.bytedance.sdk.openadsdk.core.widget.pjf;
import com.bytedance.sdk.openadsdk.utils.fzd;
import com.bytedance.sdk.openadsdk.utils.uV;
import com.bytedance.sdk.openadsdk.utils.xD;
import com.microsoft.identity.common.java.AuthenticationConstants;
import java.lang.ref.WeakReference;
import java.util.Locale;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class zJ extends com.bytedance.sdk.openadsdk.core.QlQ.QlQ {
    private com.bytedance.sdk.openadsdk.component.reward.Ry.Ry KN;
    private TextView LbE;
    private boolean QlQ;
    private pjf Ry;
    private TextView tU;
    private FtF zJ;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class Ry implements com.bytedance.sdk.component.QlQ.pjf<Bitmap> {
        private final WeakReference<ImageView> LbE;
        private final vv Ry;
        private final String tU;
        private final String zJ;

        public Ry(ImageView imageView, vv vvVar, String str, String str2) {
            this.LbE = new WeakReference<>(imageView);
            this.Ry = vvVar;
            this.tU = str;
            this.zJ = str2;
        }

        @Override // com.bytedance.sdk.component.QlQ.pjf
        public void Ry(com.bytedance.sdk.component.QlQ.jOT<Bitmap> jot) {
            if (jot == null || jot.tU() == null) {
                return;
            }
            ImageView imageView = this.LbE.get();
            if (imageView != null) {
                imageView.setImageBitmap(jot.tU());
            }
            com.bytedance.sdk.openadsdk.LbE.zJ.tU(this.Ry, this.zJ, "load_vast_icon_success", (JSONObject) null);
        }

        @Override // com.bytedance.sdk.component.QlQ.pjf
        public void Ry(int i10, String str, Throwable th2) {
            Ry(i10, str, this.tU);
        }

        private void Ry(final int i10, final String str, final String str2) {
            com.bytedance.sdk.openadsdk.LbE.zJ.Ry(new com.bytedance.sdk.component.jC.jC("load_vast_icon_fail") { // from class: com.bytedance.sdk.openadsdk.component.reward.view.zJ.Ry.1
                @Override // java.lang.Runnable
                public void run() {
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put(AuthenticationConstants.OAuth2.ERROR_CODE, i10);
                        jSONObject.put(BoxItem.FIELD_DESCRIPTION, i10 + ":" + str);
                        jSONObject.put("url", str2);
                    } catch (Throwable unused) {
                    }
                    com.bytedance.sdk.openadsdk.LbE.zJ.tU(Ry.this.Ry, Ry.this.zJ, "load_vast_icon_fail", jSONObject);
                }
            });
        }
    }

    public zJ(Context context) {
        super(context);
        setOrientation(1);
        setVisibility(8);
        setBackgroundColor(-1);
    }

    private void LbE() {
        setOrientation(0);
        setGravity(16);
        Context context = getContext();
        setPadding(uV.zJ(context, 16.0f), uV.zJ(context, 12.0f), uV.zJ(context, 16.0f), uV.zJ(context, 12.0f));
        FtF ftF = new FtF(context);
        this.zJ = ftF;
        ftF.setBackgroundColor(0);
        this.zJ.setId(fzd.tU);
        addView(this.zJ, new LinearLayout.LayoutParams(uV.zJ(context, 48.0f), uV.zJ(context, 48.0f)));
        com.bytedance.sdk.openadsdk.core.QlQ.QlQ qlQ = new com.bytedance.sdk.openadsdk.core.QlQ.QlQ(context);
        qlQ.setOrientation(1);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, -2);
        layoutParams.leftMargin = uV.zJ(context, 12.0f);
        layoutParams.weight = 1.0f;
        addView(qlQ, layoutParams);
        com.bytedance.sdk.openadsdk.core.QlQ.jC jCVar = new com.bytedance.sdk.openadsdk.core.QlQ.jC(context);
        this.LbE = jCVar;
        jCVar.setEllipsize(TextUtils.TruncateAt.END);
        this.LbE.setGravity(16);
        this.LbE.setSingleLine(true);
        this.LbE.setTextSize(2, 17.0f);
        this.LbE.setId(fzd.zJ);
        this.LbE.setTextColor(-16777216);
        qlQ.addView(this.LbE, new LinearLayout.LayoutParams(-1, -2));
        pjf pjfVar = new pjf(context);
        this.Ry = pjfVar;
        pjfVar.setId(fzd.QlQ);
        qlQ.addView(this.Ry, new LinearLayout.LayoutParams(-2, uV.zJ(context, 14.0f)));
        com.bytedance.sdk.openadsdk.core.QlQ.jC jCVar2 = new com.bytedance.sdk.openadsdk.core.QlQ.jC(context);
        this.tU = jCVar2;
        jCVar2.setGravity(17);
        this.tU.setEllipsize(TextUtils.TruncateAt.END);
        this.tU.setSingleLine(true);
        this.tU.setTextColor(-1);
        this.tU.setTextSize(2, 16.0f);
        this.tU.setId(520093705);
        this.tU.setBackground(Ry(context));
        this.tU.setText(this.KN.tU.sI());
        addView(this.tU, new LinearLayout.LayoutParams(uV.zJ(context, 164.0f), uV.zJ(context, 36.0f)));
    }

    private void QlQ() {
        Context context = getContext();
        setPadding(uV.zJ(context, 16.0f), uV.zJ(context, 16.0f), uV.zJ(context, 16.0f), uV.zJ(context, 24.0f));
        com.bytedance.sdk.openadsdk.core.QlQ.QlQ qlQ = new com.bytedance.sdk.openadsdk.core.QlQ.QlQ(context);
        qlQ.setOrientation(0);
        qlQ.setGravity(16);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.bottomMargin = uV.zJ(context, 12.0f);
        addView(qlQ, layoutParams);
        FtF ftF = new FtF(context);
        this.zJ = ftF;
        ftF.setBackgroundColor(0);
        this.zJ.setId(fzd.tU);
        qlQ.addView(this.zJ, new LinearLayout.LayoutParams(uV.zJ(context, 48.0f), uV.zJ(context, 48.0f)));
        com.bytedance.sdk.openadsdk.core.QlQ.QlQ qlQ2 = new com.bytedance.sdk.openadsdk.core.QlQ.QlQ(context);
        qlQ2.setOrientation(1);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams2.leftMargin = uV.zJ(context, 12.0f);
        qlQ.addView(qlQ2, layoutParams2);
        com.bytedance.sdk.openadsdk.core.QlQ.jC jCVar = new com.bytedance.sdk.openadsdk.core.QlQ.jC(context);
        this.LbE = jCVar;
        jCVar.setEllipsize(TextUtils.TruncateAt.END);
        this.LbE.setGravity(16);
        this.LbE.setSingleLine(true);
        this.LbE.setTextSize(2, 17.0f);
        this.LbE.setId(fzd.zJ);
        this.LbE.setTextColor(-16777216);
        qlQ2.addView(this.LbE, new LinearLayout.LayoutParams(-1, -2));
        pjf pjfVar = new pjf(context);
        this.Ry = pjfVar;
        pjfVar.setId(fzd.QlQ);
        qlQ2.addView(this.Ry, new LinearLayout.LayoutParams(-2, uV.zJ(context, 14.0f)));
        com.bytedance.sdk.openadsdk.core.QlQ.jC jCVar2 = new com.bytedance.sdk.openadsdk.core.QlQ.jC(context);
        this.tU = jCVar2;
        jCVar2.setGravity(17);
        this.tU.setEllipsize(TextUtils.TruncateAt.END);
        this.tU.setSingleLine(true);
        this.tU.setTextColor(-1);
        this.tU.setTextSize(2, 16.0f);
        this.tU.setId(520093705);
        this.tU.setBackground(Ry(context));
        this.tU.setText(this.KN.tU.sI());
        addView(this.tU, new LinearLayout.LayoutParams(-1, uV.zJ(context, 36.0f)));
    }

    private String getCnOrEnBtnText() {
        if (this.KN.tU.HVo() != 4) {
            return "View";
        }
        return "Install";
    }

    private void zJ() {
        String sI;
        this.QlQ = true;
        if (this.KN.FBi == 1) {
            QlQ();
        } else {
            LbE();
        }
        if (this.tU == null) {
            this.tU = (TextView) this.KN.MC.findViewById(520093705);
        }
        vv vvVar = this.KN.tU;
        TextView textView = this.tU;
        if (textView != null) {
            textView.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: com.bytedance.sdk.openadsdk.component.reward.view.zJ.1
                @Override // android.view.View.OnLayoutChangeListener
                public void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
                    int width = ((ViewGroup) zJ.this.tU.getParent()).getWidth();
                    if (width > 0) {
                        zJ.this.tU.setMaxWidth((int) (width * 0.45f));
                    }
                }
            });
            if (vvVar.OT()) {
                if (vvVar.Sp() != null && TextUtils.isEmpty(vvVar.Sp().KN())) {
                    uV.Ry((View) this.tU, 8);
                }
            } else {
                TextView textView2 = this.tU;
                if (vvVar.kV() == 3) {
                    sI = getButtonTextForNewStyleBar();
                } else {
                    sI = vvVar.sI();
                }
                textView2.setText(sI);
            }
        }
        if (this.zJ != null && vvVar.FBi() != null && !TextUtils.isEmpty(vvVar.FBi().Ry())) {
            String Ry2 = vvVar.FBi().Ry();
            if (vvVar.OT()) {
                com.bytedance.sdk.openadsdk.QM.LbE.Ry(vvVar.FBi()).zJ(2).Ry(new com.bytedance.sdk.openadsdk.QM.tU(vvVar, vvVar.FBi().Ry(), new Ry(this.zJ, vvVar, Ry2, this.KN.QlQ)));
                if (vvVar.Sp() != null && vvVar.Sp().tU() != null) {
                    vvVar.Sp().tU().tU(0L);
                }
            } else {
                com.bytedance.sdk.openadsdk.FtF.zJ.Ry().Ry(vvVar.FBi(), this.zJ, vvVar);
            }
        }
        TextView textView3 = this.LbE;
        if (textView3 != null) {
            textView3.setText(vvVar.ka());
        }
        pjf pjfVar = this.Ry;
        if (pjfVar != null) {
            uV.Ry((TextView) null, pjfVar, vvVar);
        }
        if (this.KN.FBi == 2 && vvVar.kV() == 1) {
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.tU.getLayoutParams();
            layoutParams.height = uV.zJ(this.KN.cD, 55.0f);
            layoutParams.topMargin = uV.zJ(this.KN.cD, 20.0f);
            this.tU.setLayoutParams(layoutParams);
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) getLayoutParams();
            layoutParams2.bottomMargin = uV.zJ(this.KN.cD, 12.0f);
            setLayoutParams(layoutParams2);
        }
        tU();
    }

    protected String getButtonTextForNewStyleBar() {
        boolean z10;
        String sI;
        String ISU = xD.ISU(this.KN.cD);
        if (ISU == null) {
            ISU = "";
        }
        try {
            z10 = ISU.equals(Locale.ENGLISH.getLanguage());
        } catch (Throwable unused) {
            z10 = false;
        }
        if (TextUtils.isEmpty(this.KN.tU.sI())) {
            sI = this.KN.tU.HVo() != 4 ? "View" : "Install";
        } else {
            sI = this.KN.tU.sI();
            if (sI != null && xD.KN(sI) && sI.length() > 2) {
                if (z10) {
                    sI = getCnOrEnBtnText();
                }
            } else if (sI != null && !xD.KN(sI) && sI.length() > 7 && z10) {
                sI = getCnOrEnBtnText();
            }
        }
        if (z10 && !xD.KN(sI)) {
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.tU.getLayoutParams();
            layoutParams.bottomMargin = uV.zJ(this.KN.cD, 4.0f);
            this.tU.setLayoutParams(layoutParams);
        }
        return sI;
    }

    @Override // android.view.View
    public void setVisibility(int i10) {
        super.setVisibility(i10);
        if (i10 == 0 && !this.QlQ) {
            zJ();
        }
    }

    public void Ry() {
        Keyframe ofFloat = Keyframe.ofFloat(0.0f, 0.0f);
        Keyframe ofFloat2 = Keyframe.ofFloat(0.65f, 1.0f);
        Keyframe ofFloat3 = Keyframe.ofFloat(0.765f, 0.9f);
        Keyframe ofFloat4 = Keyframe.ofFloat(0.88f, 1.0f);
        Keyframe ofFloat5 = Keyframe.ofFloat(0.95f, 0.95f);
        Keyframe ofFloat6 = Keyframe.ofFloat(1.0f, 1.0f);
        ObjectAnimator ofPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(this, PropertyValuesHolder.ofKeyframe("scaleX", ofFloat, ofFloat2, ofFloat3, ofFloat4, ofFloat5, ofFloat6), PropertyValuesHolder.ofKeyframe("scaleY", ofFloat, ofFloat2, ofFloat3, ofFloat4, ofFloat5, ofFloat6));
        ofPropertyValuesHolder.setDuration(1000L);
        ofPropertyValuesHolder.start();
    }

    public void tU() {
        com.bytedance.sdk.openadsdk.core.tU.QlQ QlQ = this.KN.f10822bi.QlQ();
        final com.bytedance.sdk.openadsdk.core.tU.tU LbE = this.KN.f10822bi.LbE();
        final vv vvVar = this.KN.tU;
        if (vvVar.qi() == null) {
            return;
        }
        if (vvVar.kV() != 5 && this.tU != null) {
            if (vvVar.qi().QlQ) {
                this.tU.setOnClickListener(QlQ);
                this.tU.setOnTouchListener(QlQ);
            } else {
                this.tU.setOnClickListener(LbE);
            }
        }
        if (vvVar.kV() == 5) {
            if (vvVar.qi().QlQ) {
                com.bytedance.sdk.openadsdk.core.tU.ISU isu = new com.bytedance.sdk.openadsdk.core.tU.ISU("VAST_ACTION_BUTTON", vvVar.Sp(), QlQ) { // from class: com.bytedance.sdk.openadsdk.component.reward.view.zJ.2
                };
                com.bytedance.sdk.openadsdk.core.tU.ISU isu2 = new com.bytedance.sdk.openadsdk.core.tU.ISU("VAST_ICON", vvVar.Sp(), QlQ) { // from class: com.bytedance.sdk.openadsdk.component.reward.view.zJ.3
                };
                TextView textView = this.tU;
                if (textView != null) {
                    textView.setOnClickListener(isu);
                    this.tU.setOnTouchListener(isu);
                }
                FtF ftF = this.zJ;
                if (ftF != null) {
                    ftF.setOnClickListener(isu2);
                    this.zJ.setOnTouchListener(isu2);
                }
                TextView textView2 = this.LbE;
                if (textView2 == null || TextUtils.isEmpty(textView2.getText())) {
                    return;
                }
                this.LbE.setOnClickListener(isu);
                this.LbE.setOnTouchListener(isu);
                return;
            }
            View.OnClickListener onClickListener = new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.component.reward.view.zJ.4
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    View.OnClickListener onClickListener2 = LbE;
                    if (onClickListener2 != null) {
                        onClickListener2.onClick(view);
                    }
                    if (view != null && "VAST_ICON".equals(view.getTag(570425345))) {
                        if (vvVar.Sp() != null && vvVar.Sp().tU() != null) {
                            vvVar.Sp().tU().Ry(zJ.this.KN.pIU.ISU());
                        }
                    } else if (vvVar.Sp() != null) {
                        vvVar.Sp().Ry().ISU(zJ.this.KN.pIU.ISU());
                    }
                }
            };
            TextView textView3 = this.tU;
            if (textView3 != null) {
                textView3.setOnClickListener(onClickListener);
            }
            TextView textView4 = this.LbE;
            if (textView4 != null && !TextUtils.isEmpty(textView4.getText())) {
                this.LbE.setOnClickListener(onClickListener);
            }
            FtF ftF2 = this.zJ;
            if (ftF2 != null) {
                ftF2.setTag(570425345, "VAST_ICON");
                this.zJ.setOnClickListener(LbE);
                return;
            }
            return;
        }
        this.tU.setOnClickListener(QlQ);
        this.LbE.setOnClickListener(QlQ);
        this.Ry.setOnClickListener(QlQ);
        this.zJ.setOnClickListener(QlQ);
    }

    public void Ry(com.bytedance.sdk.openadsdk.component.reward.Ry.Ry ry) {
        this.KN = ry;
        if (ry.tU.kV() == 1) {
            zJ();
        }
    }

    private static Drawable Ry(Context context) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(Color.parseColor("#1A73E8"));
        gradientDrawable.setCornerRadius(uV.zJ(context, 18.0f));
        return gradientDrawable;
    }
}
