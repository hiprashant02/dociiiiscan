package com.bytedance.sdk.openadsdk.core.model;
/* loaded from: classes.dex */
public class ACI {
    private long Ry = 10000;
    private long tU = 10000;
    private long zJ = 10;
    private long LbE = 20;
    private String QlQ = "";

    public long LbE() {
        return this.LbE;
    }

    public String QlQ() {
        return this.QlQ;
    }

    public long Ry() {
        return this.Ry;
    }

    public long tU() {
        return this.tU;
    }

    public long zJ() {
        return this.zJ;
    }

    public void LbE(long j10) {
        if (j10 < 0) {
            this.LbE = 20L;
        } else {
            this.LbE = j10;
        }
    }

    public void Ry(long j10) {
        if (j10 <= 0) {
            this.Ry = 10L;
        } else {
            this.Ry = j10;
        }
    }

    public void tU(long j10) {
        if (j10 < 0) {
            this.tU = 20L;
        } else {
            this.tU = j10;
        }
    }

    public void zJ(long j10) {
        if (j10 <= 0) {
            this.zJ = 10L;
        } else {
            this.zJ = j10;
        }
    }

    public void Ry(String str) {
        this.QlQ = str;
    }
}
