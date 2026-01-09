package com.bytedance.sdk.component.adexpress.KN;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.Interpolator;
import android.view.animation.RotateAnimation;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class vv extends LinearLayout {
    private JSONObject AC;
    private int BOt;
    private Ry ISU;
    private TextView KN;
    private com.bytedance.sdk.component.utils.ri LbE;
    private int QM;
    private TextView QlQ;
    private TextView Ry;
    private LinearLayout jC;
    private int jOT;
    private TextView tU;
    private ImageView zJ;

    /* renamed from: com.bytedance.sdk.component.adexpress.KN.vv$1  reason: invalid class name */
    /* loaded from: classes.dex */
    class AnonymousClass1 implements Runnable {
        AnonymousClass1() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (vv.this.zJ != null) {
                final RotateAnimation rotateAnimation = new RotateAnimation(-14.0f, 14.0f, 1, 0.9f, 1, 0.9f);
                rotateAnimation.setInterpolator(new tU(null));
                rotateAnimation.setDuration(1000L);
                rotateAnimation.setAnimationListener(new Animation.AnimationListener() { // from class: com.bytedance.sdk.component.adexpress.KN.vv.1.1
                    @Override // android.view.animation.Animation.AnimationListener
                    public void onAnimationEnd(Animation animation) {
                        vv.this.postDelayed(new Runnable() { // from class: com.bytedance.sdk.component.adexpress.KN.vv.1.1.1
                            @Override // java.lang.Runnable
                            public void run() {
                                vv.this.zJ.startAnimation(rotateAnimation);
                            }
                        }, 250L);
                    }

                    @Override // android.view.animation.Animation.AnimationListener
                    public void onAnimationRepeat(Animation animation) {
                    }

                    @Override // android.view.animation.Animation.AnimationListener
                    public void onAnimationStart(Animation animation) {
                    }
                });
                vv.this.zJ.startAnimation(rotateAnimation);
            }
        }
    }

    /* loaded from: classes.dex */
    public interface Ry {
    }

    /* loaded from: classes.dex */
    private static class tU implements Interpolator {
        private tU() {
        }

        /* synthetic */ tU(AnonymousClass1 anonymousClass1) {
            this();
        }

        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f10) {
            if (f10 <= 0.25f) {
                return (f10 * (-2.0f)) + 0.5f;
            }
            if (f10 <= 0.5f) {
                return (f10 * 4.0f) - 1.0f;
            }
            if (f10 <= 0.75f) {
                return (f10 * (-4.0f)) + 3.0f;
            }
            return (f10 * 2.0f) - 1.5f;
        }
    }

    public vv(Context context, View view, int i10, int i11, int i12, JSONObject jSONObject) {
        super(context);
        this.QM = i10;
        this.BOt = i11;
        this.jOT = i12;
        this.AC = jSONObject;
        Ry(context, view);
    }

    public LinearLayout getShakeLayout() {
        return this.jC;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (isShown()) {
            if (this.LbE == null) {
                this.LbE = new com.bytedance.sdk.component.utils.ri(getContext().getApplicationContext(), 1);
            }
            new Object() { // from class: com.bytedance.sdk.component.adexpress.KN.vv.2
            };
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    public void setOnShakeViewListener(Ry ry) {
        this.ISU = ry;
    }

    public void setShakeText(String str) {
        if (TextUtils.isEmpty(str)) {
            this.QlQ.setVisibility(8);
            this.KN.setVisibility(8);
            return;
        }
        this.QlQ.setText(str);
    }

    protected void Ry(Context context, View view) {
        addView(view);
        this.jC = (LinearLayout) findViewById(2097610727);
        this.zJ = (ImageView) findViewById(2097610725);
        this.Ry = (TextView) findViewById(2097610724);
        this.tU = (TextView) findViewById(2097610726);
        this.QlQ = (TextView) findViewById(2097610723);
        this.KN = (TextView) findViewById(2097610728);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(1);
        gradientDrawable.setColor(Color.parseColor("#57000000"));
        this.jC.setBackground(gradientDrawable);
    }

    public void Ry() {
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this, "alpha", 0.0f, 1.0f);
        ofFloat.setDuration(300L);
        ofFloat.start();
        postDelayed(new AnonymousClass1(), 500L);
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z10) {
    }
}
