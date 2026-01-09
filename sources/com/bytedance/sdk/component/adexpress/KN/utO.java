package com.bytedance.sdk.component.adexpress.KN;

import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
/* loaded from: classes.dex */
public class utO extends LinearLayout {
    private com.bytedance.sdk.component.adexpress.dynamic.LbE.BOt ISU;
    private com.bytedance.adsdk.tU.KN KN;
    private Ry LbE;
    private LinearLayout QlQ;
    private TextView Ry;
    private com.bytedance.sdk.component.utils.ri tU;
    private TextView zJ;

    /* loaded from: classes.dex */
    public interface Ry {
    }

    public utO(Context context, View view, com.bytedance.sdk.component.adexpress.dynamic.LbE.BOt bOt) {
        super(context);
        this.ISU = bOt;
        Ry(context, view);
    }

    public TextView getTopTextView() {
        return this.Ry;
    }

    public LinearLayout getWriggleLayout() {
        return this.QlQ;
    }

    public View getWriggleProgressIv() {
        return this.KN;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (isShown()) {
            if (this.tU == null) {
                this.tU = new com.bytedance.sdk.component.utils.ri(getContext().getApplicationContext(), 2);
            }
            new Object() { // from class: com.bytedance.sdk.component.adexpress.KN.utO.2
            };
            com.bytedance.sdk.component.adexpress.dynamic.LbE.BOt bOt = this.ISU;
            if (bOt != null) {
                bOt.zJ();
                this.ISU.QlQ();
                this.ISU.KN();
                this.ISU.jC();
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        try {
            com.bytedance.adsdk.tU.KN kn2 = this.KN;
            if (kn2 != null) {
                kn2.QlQ();
            }
        } catch (Exception unused) {
        }
    }

    public void setOnShakeViewListener(Ry ry) {
        this.LbE = ry;
    }

    public void setShakeText(String str) {
        this.zJ.setText(str);
    }

    private void Ry(Context context, View view) {
        setClipChildren(false);
        addView(view);
        this.QlQ = (LinearLayout) findViewById(2097610722);
        this.Ry = (TextView) findViewById(2097610719);
        this.zJ = (TextView) findViewById(2097610718);
        com.bytedance.adsdk.tU.KN kn2 = (com.bytedance.adsdk.tU.KN) findViewById(2097610706);
        this.KN = kn2;
        kn2.setAnimation("lottie_json/twist_multi_angle.json");
        this.KN.setImageAssetsFolder("images/");
        this.KN.Ry(true);
    }

    public void Ry() {
        postDelayed(new Runnable() { // from class: com.bytedance.sdk.component.adexpress.KN.utO.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    utO.this.KN.Ry();
                } catch (Throwable unused) {
                }
            }
        }, 500L);
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z10) {
    }
}
