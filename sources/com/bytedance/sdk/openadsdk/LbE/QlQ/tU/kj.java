package com.bytedance.sdk.openadsdk.LbE.QlQ.tU;

import c4.a;
import c4.c;
import com.bytedance.sdk.openadsdk.core.model.vv;
/* loaded from: classes.dex */
public class kj {
    private c LbE;
    private vv QlQ;
    private long Ry;
    private String tU;
    private int zJ;

    /* loaded from: classes.dex */
    public static class Ry {
        private int ISU;
        private int KN;
        private int QM;
        private int QlQ;
        private int jC;
        private a jOT;
        private long Ry = 0;
        private long tU = 0;
        private long zJ = 0;
        private boolean LbE = false;
        private boolean BOt = false;

        private void yN() {
            long j10 = this.zJ;
            if (j10 > 0) {
                long j11 = this.Ry;
                if (j11 > j10) {
                    long j12 = j11 % j10;
                    this.Ry = j12;
                    if (j12 == 0) {
                        this.Ry = j10;
                    }
                }
            }
        }

        public a AC() {
            return this.jOT;
        }

        public boolean BOt() {
            return this.BOt;
        }

        public int ISU() {
            return this.ISU;
        }

        public int KN() {
            long j10 = this.zJ;
            if (j10 <= 0) {
                return 0;
            }
            return Math.min((int) ((this.Ry * 100) / j10), 100);
        }

        public int LbE() {
            return this.QlQ;
        }

        public int QM() {
            return this.QM;
        }

        public int QlQ() {
            return this.KN;
        }

        public long Ry() {
            return this.Ry;
        }

        public int jC() {
            return this.jC;
        }

        public boolean jOT() {
            return this.LbE;
        }

        public long tU() {
            return this.tU;
        }

        public long zJ() {
            return this.zJ;
        }

        public void LbE(int i10) {
            this.QM = i10;
        }

        public void Ry(long j10) {
            this.Ry = j10;
            yN();
        }

        public void tU(long j10) {
            this.tU = j10;
        }

        public void zJ(long j10) {
            this.zJ = j10;
            yN();
        }

        public void tU(int i10) {
            this.KN = i10;
        }

        public void Ry(int i10) {
            this.QlQ = i10;
        }

        public void zJ(int i10) {
            this.ISU = i10;
        }

        public void Ry(boolean z10) {
            this.LbE = z10;
        }

        public void Ry(a aVar) {
            this.jOT = aVar;
        }
    }

    public kj(long j10, String str, int i10, c cVar, vv vvVar) {
        this.Ry = j10;
        this.tU = str;
        this.zJ = i10;
        this.LbE = cVar;
        this.QlQ = vvVar;
    }

    public c LbE() {
        return this.LbE;
    }

    public vv QlQ() {
        return this.QlQ;
    }

    public long Ry() {
        return this.Ry;
    }

    public String tU() {
        return this.tU;
    }

    public int zJ() {
        return this.zJ;
    }
}
