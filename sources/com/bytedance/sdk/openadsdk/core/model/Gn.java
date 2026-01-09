package com.bytedance.sdk.openadsdk.core.model;

import com.bytedance.sdk.openadsdk.utils.MSB;
/* loaded from: classes.dex */
public class Gn {
    private long BOt;
    private long ISU;
    private long KN;
    private long QM;
    private long QlQ;
    public boolean Ry;
    private long jC;
    private int jOT;
    public long tU;
    private MSB zJ = MSB.zJ();
    private MSB LbE = MSB.zJ();

    public long ISU() {
        return this.BOt;
    }

    public long KN() {
        return this.QM;
    }

    public long LbE() {
        return this.ISU;
    }

    public long QlQ() {
        return this.jC;
    }

    public void Ry(MSB msb, MSB msb2, int i10, MSB msb3) {
        this.QlQ = msb.Ry(this.zJ);
        this.KN = msb2.Ry(msb);
        this.ISU = i10;
        this.jC = msb3.Ry(msb2);
    }

    public int jC() {
        return this.jOT;
    }

    public void tU(MSB msb) {
        this.LbE = msb;
        this.QM = msb.Ry(this.zJ);
    }

    public long zJ() {
        return this.KN;
    }

    public long tU() {
        return this.QlQ;
    }

    public void Ry(MSB msb) {
        this.zJ = msb;
    }

    public MSB Ry() {
        return this.zJ;
    }

    public void Ry(long j10) {
        this.BOt = j10;
    }

    public void Ry(int i10) {
        this.jOT = i10;
    }
}
