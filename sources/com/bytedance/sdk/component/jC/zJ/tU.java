package com.bytedance.sdk.component.jC.zJ;
/* loaded from: classes.dex */
public abstract class tU implements Comparable<tU>, Runnable {
    private long KN;
    private long LbE;
    private long QlQ;
    private int Ry;
    private String tU;
    private Runnable zJ;

    public tU(String str) {
        this.Ry = 5;
        this.tU = str;
    }

    public long ISU() {
        return this.KN - this.QlQ;
    }

    public long KN() {
        return this.QlQ - this.LbE;
    }

    public long LbE() {
        return this.QlQ;
    }

    public long QlQ() {
        return this.KN;
    }

    public void Ry(int i10) {
        this.Ry = i10;
    }

    public Runnable jC() {
        return this.zJ;
    }

    public String tU() {
        return this.tU;
    }

    public long zJ() {
        return this.LbE;
    }

    public int Ry() {
        return this.Ry;
    }

    public void tU(long j10) {
        this.QlQ = j10;
    }

    public void zJ(long j10) {
        this.KN = j10;
    }

    @Override // java.lang.Comparable
    /* renamed from: Ry */
    public int compareTo(tU tUVar) {
        if (Ry() < tUVar.Ry()) {
            return 1;
        }
        return Ry() >= tUVar.Ry() ? -1 : 0;
    }

    public tU(int i10, String str) {
        this.Ry = i10;
        this.tU = str;
    }

    public void Ry(long j10) {
        this.LbE = j10;
    }

    public tU(String str, Runnable runnable) {
        this.Ry = 5;
        this.tU = str;
        this.zJ = runnable;
    }
}
