package com.bytedance.sdk.openadsdk.core;

import android.app.Application;
import android.content.Context;
import com.bytedance.sdk.openadsdk.ApmHelper;
/* loaded from: classes.dex */
public class kj {
    private final com.bytedance.sdk.openadsdk.utils.Ry Ry = new com.bytedance.sdk.openadsdk.utils.Ry();
    private boolean tU;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class Ry {
        private static final kj Ry = new kj();
    }

    public static kj Ry() {
        return Ry.Ry;
    }

    public boolean LbE() {
        return this.Ry.Ry();
    }

    public com.bytedance.sdk.openadsdk.utils.Ry QlQ() {
        return this.Ry;
    }

    public void tU() {
        try {
            Context Ry2 = FtF.Ry();
            if (Ry2 instanceof Application) {
                ((Application) Ry2).registerActivityLifecycleCallbacks(this.Ry);
                this.tU = true;
            } else if (Ry2 != null && Ry2.getApplicationContext() != null) {
                ((Application) Ry2.getApplicationContext()).registerActivityLifecycleCallbacks(this.Ry);
                this.tU = true;
            }
        } catch (Throwable th2) {
            ApmHelper.reportCustomError("registerActivityLifecycleError", "registerActivityLifecycle", th2);
        }
    }

    public boolean zJ() {
        return this.tU;
    }

    public boolean Ry(boolean z10) {
        return this.Ry.Ry(z10);
    }
}
