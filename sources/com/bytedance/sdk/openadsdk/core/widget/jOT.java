package com.bytedance.sdk.openadsdk.core.widget;

import android.content.Context;
import android.os.SystemClock;
/* loaded from: classes.dex */
public class jOT extends jC {
    private long Ry;
    private long tU;

    public jOT(Context context) {
        super(context);
        setVisibility(8);
        setClickable(true);
    }

    public boolean LbE() {
        if (this.Ry > 0 && this.tU > 0) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.core.widget.jC
    protected boolean Ry() {
        return false;
    }

    public long getDisplayDuration() {
        if (this.Ry == 0) {
            return 0L;
        }
        if (this.tU == 0) {
            this.tU = SystemClock.elapsedRealtime();
        }
        return this.tU - this.Ry;
    }

    public void tU(com.bytedance.sdk.openadsdk.core.model.vv vvVar, int i10) {
        if (isShown()) {
            return;
        }
        tU();
        setVisibility(0);
        this.Ry = SystemClock.elapsedRealtime();
        Ry(vvVar, i10);
    }

    public void zJ() {
        setVisibility(8);
        if (this.Ry != 0) {
            this.tU = SystemClock.elapsedRealtime();
        }
    }
}
