package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.GradientDrawable;
/* loaded from: classes.dex */
public class ACI extends KN {
    public tU Ry;

    public ACI(Context context, DynamicRootView dynamicRootView, com.bytedance.sdk.component.adexpress.dynamic.LbE.jC jCVar) {
        super(context, dynamicRootView, jCVar);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.KN, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.MSB
    public boolean QM() {
        return super.QM();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.QlQ
    public tU Ry(Bitmap bitmap) {
        Ry ry = new Ry(bitmap, this.Ry);
        this.Ry = ry;
        return ry;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.QlQ
    protected GradientDrawable getDrawable() {
        tU tUVar = new tU();
        this.Ry = tUVar;
        return tUVar;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.QlQ
    public GradientDrawable Ry(GradientDrawable.Orientation orientation, int[] iArr) {
        tU tUVar = new tU(orientation, iArr);
        this.Ry = tUVar;
        return tUVar;
    }
}
