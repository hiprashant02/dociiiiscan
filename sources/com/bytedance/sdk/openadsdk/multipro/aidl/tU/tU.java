package com.bytedance.sdk.openadsdk.multipro.aidl.tU;

import com.bytedance.sdk.openadsdk.IDislikeClosedListener;
import com.bytedance.sdk.openadsdk.core.zJ.LbE;
import com.bytedance.sdk.openadsdk.utils.qi;
import com.bytedance.sdk.openadsdk.zJ.BOt;
/* loaded from: classes.dex */
public class tU extends IDislikeClosedListener.Stub {
    private final LbE.Ry Ry;
    private final String tU;

    public tU(String str, LbE.Ry ry) {
        this.tU = str;
        this.Ry = ry;
    }

    @Override // com.bytedance.sdk.openadsdk.IDislikeClosedListener
    public void onItemClickClosed() {
        qi.Ry(new Runnable() { // from class: com.bytedance.sdk.openadsdk.multipro.aidl.tU.tU.1
            @Override // java.lang.Runnable
            public void run() {
                if (tU.this.Ry != null) {
                    tU.this.Ry.Ry();
                    BOt.Ry(6, tU.this.tU);
                }
            }
        });
    }
}
