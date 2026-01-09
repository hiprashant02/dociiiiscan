package com.bytedance.sdk.openadsdk.component.jC;

import com.ironsource.b9;
/* loaded from: classes.dex */
public final class Ry {
    private float Ry;
    private long tU;

    public float Ry() {
        return this.Ry;
    }

    public long tU() {
        return this.tU;
    }

    public void Ry(float f10) {
        StringBuilder sb2 = new StringBuilder("setTotalTime() called with: time = [");
        sb2.append(f10);
        sb2.append(b9.i.f23668e);
        this.Ry = f10;
    }

    public void Ry(long j10) {
        this.tU = j10;
    }
}
