package com.bytedance.sdk.openadsdk.multipro.aidl.tU;

import com.bytedance.sdk.openadsdk.IAppOpenAdInteractionListener;
import com.bytedance.sdk.openadsdk.utils.qi;
/* loaded from: classes.dex */
public class Ry extends IAppOpenAdInteractionListener.Stub {
    private com.bytedance.sdk.openadsdk.Ry.LbE.tU Ry;

    public Ry(com.bytedance.sdk.openadsdk.Ry.LbE.tU tUVar) {
        this.Ry = tUVar;
    }

    @Override // com.bytedance.sdk.openadsdk.IAppOpenAdInteractionListener
    public void onAdClicked() {
        if (this.Ry == null) {
            return;
        }
        qi.Ry(new Runnable() { // from class: com.bytedance.sdk.openadsdk.multipro.aidl.tU.Ry.2
            @Override // java.lang.Runnable
            public void run() {
                if (Ry.this.Ry != null) {
                    Ry.this.Ry.onAdClicked();
                }
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.IAppOpenAdInteractionListener
    public void onAdShow() {
        if (this.Ry == null) {
            return;
        }
        qi.Ry(new Runnable() { // from class: com.bytedance.sdk.openadsdk.multipro.aidl.tU.Ry.1
            @Override // java.lang.Runnable
            public void run() {
                if (Ry.this.Ry != null) {
                    Ry.this.Ry.Ry();
                }
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.IAppOpenAdInteractionListener
    public void onAdSkip() {
        if (this.Ry == null) {
            return;
        }
        qi.Ry(new Runnable() { // from class: com.bytedance.sdk.openadsdk.multipro.aidl.tU.Ry.3
            @Override // java.lang.Runnable
            public void run() {
                if (Ry.this.Ry != null) {
                    Ry.this.Ry.tU();
                }
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.IAppOpenAdInteractionListener
    public void onAdTimeOver() {
        if (this.Ry == null) {
            return;
        }
        qi.Ry(new Runnable() { // from class: com.bytedance.sdk.openadsdk.multipro.aidl.tU.Ry.4
            @Override // java.lang.Runnable
            public void run() {
                if (Ry.this.Ry != null) {
                    Ry.this.Ry.zJ();
                }
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.IAppOpenAdInteractionListener
    public void onDestroy() {
        Ry();
    }

    private void Ry() {
        this.Ry = null;
    }
}
