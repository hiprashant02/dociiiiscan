package com.bytedance.adsdk.ugeno.yoga;
/* loaded from: classes.dex */
public class fzd extends YogaNodeJNIBase {
    public void AC() {
        long j10 = this.Ry;
        if (j10 != 0) {
            this.Ry = 0L;
            YogaNative.jni_YGNodeDeallocateJNI(j10);
        }
    }

    protected void finalize() {
        try {
            AC();
        } finally {
            super.finalize();
        }
    }
}
