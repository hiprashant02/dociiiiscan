package com.bytedance.sdk.component.jC.zJ.Ry;

import android.text.TextUtils;
import com.bytedance.sdk.component.jC.zJ.tU;
/* loaded from: classes.dex */
public class Ry {
    private long KN;
    private long LbE;
    private long QlQ;
    private String Ry;
    private int tU = 0;
    private long zJ;

    public long KN() {
        return this.KN;
    }

    public long LbE() {
        return this.LbE;
    }

    public long QlQ() {
        return this.QlQ;
    }

    public String Ry() {
        return this.Ry;
    }

    public int tU() {
        return this.tU;
    }

    public String toString() {
        return this.Ry + " times=" + this.tU + ",waitMaxTime=" + this.QlQ + ",runMaxTime=" + this.KN + ",runTotalTime=" + this.LbE + ",waitTotalTime=" + this.zJ;
    }

    public long zJ() {
        return this.zJ;
    }

    public void Ry(tU tUVar) {
        synchronized (this) {
            if (TextUtils.isEmpty(this.Ry)) {
                this.Ry = tUVar.tU();
            }
            this.zJ += tUVar.KN();
            this.LbE += tUVar.ISU();
            this.QlQ = Math.max(this.QlQ, tUVar.KN());
            this.KN = Math.max(this.KN, tUVar.ISU());
            this.tU++;
        }
        tUVar.KN();
        tUVar.ISU();
        toString();
    }
}
