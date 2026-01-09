package com.bytedance.sdk.component.tU.Ry;
/* loaded from: classes.dex */
public final class KN {
    private final String[] Ry;

    public KN(String[] strArr) {
        this.Ry = strArr;
    }

    public int Ry() {
        return this.Ry.length / 2;
    }

    public String tU(int i10) {
        return this.Ry[(i10 * 2) + 1];
    }

    public String Ry(int i10) {
        return this.Ry[i10 * 2];
    }
}
