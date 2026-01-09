package com.bytedance.sdk.openadsdk.core.QlQ;

import android.content.Context;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.widget.ImageView;
/* loaded from: classes.dex */
public class LbE extends ImageView {
    public LbE(Context context) {
        super(context);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.widget.ImageView, android.view.View
    public void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
    }

    @Override // android.view.View
    public void setLayoutParams(ViewGroup.LayoutParams layoutParams) {
        super.setLayoutParams(QM.Ry(this, layoutParams));
    }

    @Override // android.view.View
    public void setPadding(int i10, int i11, int i12, int i13) {
        super.setPaddingRelative(i10, i11, i12, i13);
    }

    public LbE(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public LbE(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
    }
}
