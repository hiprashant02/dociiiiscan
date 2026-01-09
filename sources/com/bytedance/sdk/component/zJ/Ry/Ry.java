package com.bytedance.sdk.component.zJ.Ry;

import android.os.SystemClock;
/* loaded from: classes.dex */
public class Ry {
    long ISU;
    long KN;
    long LbE;
    long QlQ;
    long Ry = SystemClock.elapsedRealtime();
    long jC;
    long tU;
    long zJ;

    public long AC() {
        return this.jC;
    }

    public long BOt() {
        return this.ISU;
    }

    public long ISU() {
        return this.zJ;
    }

    public long KN() {
        return this.KN;
    }

    public long LbE() {
        return this.Ry;
    }

    public long QM() {
        return this.QlQ;
    }

    public void QlQ() {
        this.KN = SystemClock.elapsedRealtime();
    }

    public void Ry() {
        this.zJ = SystemClock.elapsedRealtime();
    }

    public long fzd() {
        return this.tU;
    }

    public long jC() {
        return this.LbE;
    }

    public void jOT() {
        this.ISU = SystemClock.elapsedRealtime();
    }

    public void kj() {
        this.tU = SystemClock.elapsedRealtime();
    }

    public void tU() {
        this.LbE = SystemClock.elapsedRealtime();
    }

    public String toString() {
        return "RequestHttpTime{requestBuildTs=" + this.Ry + ", asyncCallExecTs=" + this.tU + ", requestStartExecTs=" + this.zJ + ", requestConnectStartTs=" + this.LbE + ", requestConnectFinishTs=" + this.QlQ + ", reqCallServerStartTs=" + this.ISU + ", reqCallServerFinishTs=" + this.jC + '}';
    }

    public void yN() {
        this.jC = SystemClock.elapsedRealtime();
    }

    public void zJ() {
        this.QlQ = SystemClock.elapsedRealtime();
    }
}
