package com.bytedance.sdk.openadsdk.multipro.aidl.tU;

import com.bytedance.sdk.openadsdk.IFullScreenVideoAdInteractionListener;
import com.bytedance.sdk.openadsdk.utils.qi;
/* loaded from: classes.dex */
public class zJ extends IFullScreenVideoAdInteractionListener.Stub {
    private com.bytedance.sdk.openadsdk.Ry.zJ.tU Ry;

    public zJ(com.bytedance.sdk.openadsdk.Ry.zJ.tU tUVar) {
        this.Ry = tUVar;
    }

    @Override // com.bytedance.sdk.openadsdk.IFullScreenVideoAdInteractionListener
    public void onAdClose() {
        if (this.Ry == null) {
            return;
        }
        qi.Ry(new Runnable() { // from class: com.bytedance.sdk.openadsdk.multipro.aidl.tU.zJ.3
            @Override // java.lang.Runnable
            public void run() {
                if (zJ.this.Ry != null) {
                    zJ.this.Ry.tU();
                }
                zJ.this.Ry();
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.IFullScreenVideoAdInteractionListener
    public void onAdShow() {
        if (this.Ry == null) {
            return;
        }
        qi.Ry(new Runnable() { // from class: com.bytedance.sdk.openadsdk.multipro.aidl.tU.zJ.1
            @Override // java.lang.Runnable
            public void run() {
                if (zJ.this.Ry != null) {
                    zJ.this.Ry.Ry();
                }
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.IFullScreenVideoAdInteractionListener
    public void onAdVideoBarClick() {
        if (this.Ry == null) {
            return;
        }
        qi.Ry(new Runnable() { // from class: com.bytedance.sdk.openadsdk.multipro.aidl.tU.zJ.2
            @Override // java.lang.Runnable
            public void run() {
                if (zJ.this.Ry != null) {
                    zJ.this.Ry.onAdClicked();
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Ry() {
        this.Ry = null;
    }

    @Override // com.bytedance.sdk.openadsdk.IFullScreenVideoAdInteractionListener
    public void onDestroy() {
    }
}
