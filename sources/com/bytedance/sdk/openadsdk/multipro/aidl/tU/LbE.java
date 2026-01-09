package com.bytedance.sdk.openadsdk.multipro.aidl.tU;

import com.bytedance.sdk.openadsdk.IRewardAdInteractionListener;
import com.bytedance.sdk.openadsdk.utils.qi;
/* loaded from: classes.dex */
public class LbE extends IRewardAdInteractionListener.Stub {
    private com.bytedance.sdk.openadsdk.Ry.QlQ.Ry Ry;

    public LbE(com.bytedance.sdk.openadsdk.Ry.QlQ.Ry ry) {
        this.Ry = ry;
    }

    @Override // com.bytedance.sdk.openadsdk.IRewardAdInteractionListener
    public void onAdClose() {
        if (this.Ry == null) {
            return;
        }
        qi.Ry(new Runnable() { // from class: com.bytedance.sdk.openadsdk.multipro.aidl.tU.LbE.3
            @Override // java.lang.Runnable
            public void run() {
                if (LbE.this.Ry != null) {
                    LbE.this.Ry.tU();
                }
                LbE.this.Ry();
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.IRewardAdInteractionListener
    public void onAdShow() {
        if (this.Ry == null) {
            return;
        }
        qi.Ry(new Runnable() { // from class: com.bytedance.sdk.openadsdk.multipro.aidl.tU.LbE.1
            @Override // java.lang.Runnable
            public void run() {
                if (LbE.this.Ry != null) {
                    LbE.this.Ry.Ry();
                }
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.IRewardAdInteractionListener
    public void onAdVideoBarClick() {
        if (this.Ry == null) {
            return;
        }
        qi.Ry(new Runnable() { // from class: com.bytedance.sdk.openadsdk.multipro.aidl.tU.LbE.2
            @Override // java.lang.Runnable
            public void run() {
                if (LbE.this.Ry != null) {
                    LbE.this.Ry.onAdClicked();
                }
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.IRewardAdInteractionListener
    public void onRewardVerify(final boolean z10, final int i10, final String str, final int i11, final String str2) {
        if (this.Ry == null) {
            return;
        }
        qi.Ry(new Runnable() { // from class: com.bytedance.sdk.openadsdk.multipro.aidl.tU.LbE.4
            @Override // java.lang.Runnable
            public void run() {
                if (LbE.this.Ry != null) {
                    LbE.this.Ry.Ry(z10, i10, str, i11, str2);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Ry() {
        this.Ry = null;
    }

    @Override // com.bytedance.sdk.openadsdk.IRewardAdInteractionListener
    public void onDestroy() {
    }
}
