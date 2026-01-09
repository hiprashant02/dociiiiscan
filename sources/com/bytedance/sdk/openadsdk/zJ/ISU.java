package com.bytedance.sdk.openadsdk.zJ;

import android.content.Context;
import android.graphics.Color;
import android.widget.LinearLayout;
import com.bytedance.sdk.openadsdk.FilterWord;
import com.bytedance.sdk.openadsdk.utils.uV;
/* loaded from: classes.dex */
public class ISU extends LinearLayout {
    private final FilterWord Ry;
    private jC tU;
    private final BOt zJ;

    public ISU(Context context, FilterWord filterWord, BOt bOt) {
        super(context);
        setOrientation(1);
        this.Ry = filterWord;
        this.zJ = bOt;
        Ry();
    }

    private void Ry() {
        zJ();
        tU();
    }

    private void tU() {
        this.tU = new jC(getContext(), this.zJ);
        new LinearLayout.LayoutParams(-1, -2);
        this.tU.Ry(this.Ry.getOptions());
        addView(this.tU);
    }

    private void zJ() {
        int i10;
        String name = this.Ry.getName();
        com.bytedance.sdk.openadsdk.core.QlQ.jC jCVar = new com.bytedance.sdk.openadsdk.core.QlQ.jC(getContext());
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.bottomMargin = uV.zJ(getContext(), 12.0f);
        layoutParams.gravity = 17;
        jCVar.setGravity(17);
        jCVar.setText(name);
        jCVar.setTextColor(Color.argb(85, 22, 24, 35));
        if (this.zJ.QM()) {
            i10 = 14;
        } else {
            i10 = 10;
        }
        jCVar.setTextSize(i10);
        addView(jCVar, layoutParams);
    }
}
