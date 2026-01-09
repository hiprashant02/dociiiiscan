package com.bytedance.sdk.component.KN.Ry;
/* loaded from: classes.dex */
public class Ry {
    private int AC;
    private boolean BOt;
    private com.bytedance.sdk.component.KN.Ry.LbE.tU.Ry ISU;
    private com.bytedance.sdk.component.KN.Ry.LbE.tU.Ry KN;
    private com.bytedance.sdk.component.KN.Ry.LbE.tU.Ry LbE;
    private QlQ QM;
    private com.bytedance.sdk.component.KN.Ry.LbE.tU.Ry QlQ;
    private com.bytedance.sdk.component.KN.Ry.Ry.QlQ Ry;
    private boolean jC;
    private int jOT;
    private com.bytedance.sdk.component.KN.Ry.tU.zJ tU;
    private long yN;
    private com.bytedance.sdk.component.KN.Ry.LbE.tU.Ry zJ;

    /* renamed from: com.bytedance.sdk.component.KN.Ry.Ry$Ry  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0192Ry {
        private long AC;
        private QlQ ISU;
        private boolean KN;
        private com.bytedance.sdk.component.KN.Ry.LbE.tU.Ry LbE;
        private boolean QM;
        private com.bytedance.sdk.component.KN.Ry.LbE.tU.Ry QlQ;
        private com.bytedance.sdk.component.KN.Ry.tU.zJ Ry;
        private com.bytedance.sdk.component.KN.Ry.Ry.QlQ jC;
        private com.bytedance.sdk.component.KN.Ry.LbE.tU.Ry tU;
        private com.bytedance.sdk.component.KN.Ry.LbE.tU.Ry zJ;
        private int BOt = 5000;
        private int jOT = 10;

        public C0192Ry Ry(long j10) {
            this.AC = j10;
            return this;
        }

        public C0192Ry tU(com.bytedance.sdk.component.KN.Ry.LbE.tU.Ry ry) {
            this.zJ = ry;
            return this;
        }

        public C0192Ry zJ(com.bytedance.sdk.component.KN.Ry.LbE.tU.Ry ry) {
            this.LbE = ry;
            return this;
        }

        public C0192Ry Ry(com.bytedance.sdk.component.KN.Ry.Ry.QlQ qlQ) {
            this.jC = qlQ;
            return this;
        }

        public C0192Ry tU(int i10) {
            this.jOT = i10;
            return this;
        }

        public C0192Ry Ry(QlQ qlQ) {
            this.ISU = qlQ;
            return this;
        }

        public C0192Ry Ry(boolean z10) {
            this.KN = z10;
            return this;
        }

        public C0192Ry Ry(com.bytedance.sdk.component.KN.Ry.LbE.tU.Ry ry) {
            this.tU = ry;
            return this;
        }

        public C0192Ry Ry(com.bytedance.sdk.component.KN.Ry.tU.zJ zJVar) {
            this.Ry = zJVar;
            return this;
        }

        public C0192Ry Ry(int i10) {
            this.BOt = i10;
            return this;
        }

        public Ry Ry() {
            Ry ry = new Ry();
            ry.tU = this.Ry;
            ry.zJ = this.tU;
            ry.LbE = this.zJ;
            ry.QlQ = this.LbE;
            ry.KN = this.QlQ;
            ry.jC = this.KN;
            ry.QM = this.ISU;
            ry.Ry = this.jC;
            ry.BOt = this.QM;
            ry.AC = this.jOT;
            ry.jOT = this.BOt;
            ry.yN = this.AC;
            return ry;
        }
    }

    public int AC() {
        return this.jOT;
    }

    public com.bytedance.sdk.component.KN.Ry.tU.zJ BOt() {
        return this.tU;
    }

    public com.bytedance.sdk.component.KN.Ry.LbE.tU.Ry ISU() {
        return this.zJ;
    }

    public com.bytedance.sdk.component.KN.Ry.LbE.tU.Ry KN() {
        return this.ISU;
    }

    public com.bytedance.sdk.component.KN.Ry.LbE.tU.Ry QM() {
        return this.QlQ;
    }

    public long QlQ() {
        return this.yN;
    }

    public com.bytedance.sdk.component.KN.Ry.LbE.tU.Ry jC() {
        return this.LbE;
    }

    public boolean jOT() {
        return this.jC;
    }

    public int yN() {
        return this.AC;
    }

    private Ry() {
        this.jOT = 200;
        this.AC = 10;
    }

    public QlQ LbE() {
        return this.QM;
    }

    public boolean zJ() {
        return this.BOt;
    }

    public com.bytedance.sdk.component.KN.Ry.LbE.tU.Ry tU() {
        return this.KN;
    }

    public com.bytedance.sdk.component.KN.Ry.Ry.QlQ Ry() {
        return this.Ry;
    }
}
