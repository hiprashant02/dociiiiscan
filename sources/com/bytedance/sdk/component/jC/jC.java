package com.bytedance.sdk.component.jC;
/* loaded from: classes.dex */
public abstract class jC implements Comparable<jC>, Runnable {
    private int Ry;
    private String tU;

    public jC(String str, int i10) {
        this.Ry = 0;
        this.Ry = i10 == 0 ? 5 : i10;
        this.tU = str;
    }

    public String getName() {
        return this.tU;
    }

    public int getPriority() {
        return this.Ry;
    }

    public void setPriority(int i10) {
        this.Ry = i10;
    }

    @Override // java.lang.Comparable
    public int compareTo(jC jCVar) {
        if (getPriority() < jCVar.getPriority()) {
            return 1;
        }
        return getPriority() >= jCVar.getPriority() ? -1 : 0;
    }

    public jC(String str) {
        this.Ry = 5;
        this.tU = str;
    }
}
