package com.bytedance.sdk.component.tU.Ry;
/* loaded from: classes.dex */
public class fzd {
    public Ry KN;
    public String LbE;
    public byte[] QlQ;
    public QM zJ;

    /* loaded from: classes.dex */
    public enum Ry {
        STRING_TYPE,
        BYTE_ARRAY_TYPE
    }

    public fzd() {
    }

    public String Ry() {
        return this.LbE;
    }

    public fzd(QM qm2, String str, Ry ry) {
        this.zJ = qm2;
        this.LbE = str;
        this.KN = ry;
    }

    public static fzd Ry(QM qm2, String str) {
        return new fzd(qm2, str, Ry.STRING_TYPE);
    }

    public static fzd Ry(QM qm2, byte[] bArr) {
        return new fzd(qm2, bArr, Ry.BYTE_ARRAY_TYPE);
    }

    public fzd(QM qm2, byte[] bArr, Ry ry) {
        this.zJ = qm2;
        this.QlQ = bArr;
        this.KN = ry;
    }
}
