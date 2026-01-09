package com.bytedance.sdk.openadsdk.zJ;

import android.content.Context;
import android.graphics.Color;
import android.view.View;
import com.bytedance.sdk.openadsdk.utils.uV;
/* loaded from: classes.dex */
public class jOT extends View {
    private final int Ry;

    public jOT(Context context) {
        this(context, Color.parseColor("#25000000"));
    }

    @Override // android.view.View
    protected void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        setMeasuredDimension(getMeasuredWidth(), this.Ry);
    }

    public jOT(Context context, int i10) {
        super(context);
        setBackgroundColor(i10);
        this.Ry = uV.zJ(getContext(), 0.66f);
    }
}
