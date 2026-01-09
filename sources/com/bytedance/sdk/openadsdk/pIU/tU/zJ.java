package com.bytedance.sdk.openadsdk.pIU.tU;

import android.view.View;
import com.bytedance.sdk.openadsdk.core.model.vv;
import com.bytedance.sdk.openadsdk.pIU.tU.QlQ;
import java.lang.ref.WeakReference;
/* loaded from: classes.dex */
public class zJ extends tU {
    private int LbE;

    public zJ(Integer num, View view, vv vvVar, QlQ.Ry ry) {
        super(num, view, vvVar, 1000, ry);
        this.LbE = -1;
        tU(view);
    }

    @Override // com.bytedance.sdk.openadsdk.pIU.tU.tU
    public int KN() {
        return 100;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.bytedance.sdk.openadsdk.pIU.tU.tU
    public void LbE() {
        super.LbE();
    }

    @Override // com.bytedance.sdk.openadsdk.pIU.tU.tU
    protected void tU(int i10) {
    }

    @Override // com.bytedance.sdk.openadsdk.pIU.tU.tU
    protected boolean zJ() {
        WeakReference<View> weakReference = this.Ry;
        boolean z10 = false;
        if (weakReference == null || weakReference.get() == null) {
            return false;
        }
        View view = this.Ry.get();
        if (this.LbE == -1) {
            tU(view);
        }
        if (this.LbE == 1) {
            z10 = true;
        }
        return KN.Ry(view, z10, this.tU.him());
    }

    private void tU(View view) {
        if (view != null) {
            int width = view.getWidth();
            int height = view.getHeight();
            if (width <= 0 || height <= 0) {
                return;
            }
            this.LbE = width * height >= 242500 ? 1 : 0;
        }
    }
}
