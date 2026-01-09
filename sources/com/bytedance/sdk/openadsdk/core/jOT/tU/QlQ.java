package com.bytedance.sdk.openadsdk.core.jOT.tU;

import android.content.Context;
import android.widget.FrameLayout;
import com.bytedance.sdk.openadsdk.core.widget.PAGLogoView;
/* loaded from: classes.dex */
public class QlQ extends com.bytedance.adsdk.ugeno.tU.zJ<FrameLayout> {
    public QlQ(Context context) {
        super(context);
    }

    @Override // com.bytedance.adsdk.ugeno.tU.zJ
    /* renamed from: Ry */
    public FrameLayout LbE() {
        FrameLayout frameLayout = new FrameLayout(this.QlQ);
        frameLayout.addView(new PAGLogoView(this.QlQ));
        return frameLayout;
    }

    @Override // com.bytedance.adsdk.ugeno.tU.zJ
    public void tU() {
        super.tU();
    }
}
