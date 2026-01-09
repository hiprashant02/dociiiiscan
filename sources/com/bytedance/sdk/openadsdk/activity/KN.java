package com.bytedance.sdk.openadsdk.activity;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import com.bytedance.sdk.component.jC.jC;
import com.bytedance.sdk.component.utils.AC;
import com.bytedance.sdk.openadsdk.IListenerManager;
import com.bytedance.sdk.openadsdk.activity.tU;
import com.bytedance.sdk.openadsdk.component.reward.Ry.jOT;
import com.bytedance.sdk.openadsdk.core.model.vv;
import com.bytedance.sdk.openadsdk.utils.qi;
/* loaded from: classes.dex */
public abstract class KN {
    protected com.bytedance.sdk.openadsdk.AC.QlQ AC = new com.bytedance.sdk.openadsdk.AC.QlQ() { // from class: com.bytedance.sdk.openadsdk.activity.KN.1
        @Override // com.bytedance.sdk.openadsdk.AC.QlQ
        public void Ry() {
            KN.this.fzd();
        }
    };
    public boolean BOt;
    public int QM;
    private final tU Ry;
    protected final vv jC;
    protected IListenerManager jOT;

    public KN(tU tUVar, vv vvVar, int i10) {
        this.Ry = tUVar;
        this.jC = vvVar;
        this.QM = i10;
    }

    public Activity Gn() {
        return this.Ry.zJ();
    }

    public abstract View Ry();

    public void Ry(Activity activity) {
    }

    public void VgX() {
        if (com.bytedance.sdk.openadsdk.multipro.tU.zJ()) {
            Ry("onAdClose");
        } else {
            this.Ry.AC();
        }
    }

    protected abstract boolean a_();

    public abstract String b_();

    /* JADX INFO: Access modifiers changed from: protected */
    public void bi() {
        if (this.Ry.pjf()) {
            return;
        }
        if (com.bytedance.sdk.openadsdk.multipro.tU.zJ()) {
            Ry("onAdShow");
        } else {
            this.Ry.yN();
        }
        this.Ry.FtF();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void iy() {
        if (com.bytedance.sdk.openadsdk.multipro.tU.zJ()) {
            Ry("onAdVideoBarClick");
        } else {
            this.Ry.jOT();
        }
    }

    public abstract com.bytedance.sdk.openadsdk.component.reward.Ry.Ry kp();

    public tU qv() {
        return this.Ry;
    }

    protected abstract String ri();

    public void tU(Activity activity) {
    }

    public abstract void tU(boolean z10);

    /* JADX INFO: Access modifiers changed from: protected */
    public void utO() {
        if (this.jC != null) {
            com.bytedance.sdk.openadsdk.KN.tU.Ry().Ry("videoForceBreak", this.jC);
        }
        this.Ry.Ry(this);
    }

    public abstract boolean vv();

    public void zJ(Activity activity) {
    }

    private void tU(final String str) {
        qi.zJ(new jC("FullScreen_executeMultiProcessCallback") { // from class: com.bytedance.sdk.openadsdk.activity.KN.3
            @Override // java.lang.Runnable
            public void run() {
                try {
                    KN.this.zJ(1).executeFullVideoCallback(KN.this.ri(), str);
                } catch (Throwable th2) {
                    AC.Ry("Scene", "fullscreen_interstitial_ad", "executeFullVideoCallback execute throw Exception : ", th2);
                }
            }
        }, 5);
    }

    public void Ry(Activity activity, Bundle bundle) {
    }

    protected final IListenerManager zJ(int i10) {
        if (this.jOT == null) {
            this.jOT = IListenerManager.Stub.asInterface(com.bytedance.sdk.openadsdk.multipro.aidl.Ry.Ry().Ry(i10));
        }
        return this.jOT;
    }

    public void Ry(Activity activity, tU.QlQ qlQ) {
    }

    public void Ry(KN kn2, KN kn3, tU.QlQ qlQ) {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void Ry(boolean z10, boolean z11, boolean z12, int i10) {
        this.Ry.Ry(this, z10, z11, z12, i10);
    }

    protected void Ry(String str) {
        if (a_()) {
            Ry(str, false, 0, "", 0, "");
        } else {
            tU(str);
        }
    }

    private void Ry(final String str, final boolean z10, final int i10, final String str2, final int i11, final String str3) {
        qi.zJ(new jC("Reward_executeMultiProcessCallback") { // from class: com.bytedance.sdk.openadsdk.activity.KN.2
            @Override // java.lang.Runnable
            public void run() {
                try {
                    KN.this.zJ(0).executeRewardVideoCallback(KN.this.ri(), str, z10, i10, str2, i11, str3);
                } catch (Throwable th2) {
                    AC.Ry("Scene", "rewarded_video", "executeRewardVideoCallback execute throw Exception : ", th2);
                }
            }
        }, 5);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void Ry(boolean z10, int i10, String str, int i11, String str2) {
        if (this.Ry.fzd()) {
            return;
        }
        if (com.bytedance.sdk.openadsdk.multipro.tU.zJ()) {
            Ry("onRewardVerify", z10, i10, str, i11, str2);
            this.Ry.kj();
        } else {
            this.Ry.Ry(this, z10, i10, str, i11, str2);
        }
        jOT.Ry(this.jC, z10);
    }

    public void FtF() {
    }

    public void fzd() {
    }

    public void kj() {
    }

    public void LbE(Activity activity) {
    }

    public void QlQ(Activity activity) {
    }
}
