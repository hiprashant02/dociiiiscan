package com.bytedance.sdk.component.tU.Ry.tU;

import java.util.Arrays;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class ISU extends LbE {
    final transient byte[][] ISU;
    final transient int[] jC;

    /* JADX INFO: Access modifiers changed from: package-private */
    public ISU(Ry ry, int i10) {
        super(null);
        QM.Ry(ry.tU, 0L, i10);
        QlQ qlQ = ry.Ry;
        int i11 = 0;
        int i12 = 0;
        int i13 = 0;
        while (i12 < i10) {
            int i14 = qlQ.zJ;
            int i15 = qlQ.tU;
            if (i14 != i15) {
                i12 += i14 - i15;
                i13++;
                qlQ = qlQ.KN;
            } else {
                throw new AssertionError("s.limit == s.pos");
            }
        }
        this.ISU = new byte[i13];
        this.jC = new int[i13 * 2];
        QlQ qlQ2 = ry.Ry;
        int i16 = 0;
        while (i11 < i10) {
            byte[][] bArr = this.ISU;
            bArr[i16] = qlQ2.Ry;
            int i17 = qlQ2.zJ;
            int i18 = qlQ2.tU;
            i11 += i17 - i18;
            if (i11 > i10) {
                i11 = i10;
            }
            int[] iArr = this.jC;
            iArr[i16] = i11;
            iArr[bArr.length + i16] = i18;
            qlQ2.LbE = true;
            i16++;
            qlQ2 = qlQ2.KN;
        }
    }

    private LbE QlQ() {
        return new LbE(LbE());
    }

    @Override // com.bytedance.sdk.component.tU.Ry.tU.LbE
    public byte[] LbE() {
        int[] iArr = this.jC;
        byte[][] bArr = this.ISU;
        byte[] bArr2 = new byte[iArr[bArr.length - 1]];
        int length = bArr.length;
        int i10 = 0;
        int i11 = 0;
        while (i10 < length) {
            int[] iArr2 = this.jC;
            int i12 = iArr2[length + i10];
            int i13 = iArr2[i10];
            System.arraycopy(this.ISU[i10], i12, bArr2, i11, i13 - i11);
            i10++;
            i11 = i13;
        }
        return bArr2;
    }

    @Override // com.bytedance.sdk.component.tU.Ry.tU.LbE
    public String Ry() {
        return QlQ().Ry();
    }

    @Override // com.bytedance.sdk.component.tU.Ry.tU.LbE
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof LbE) {
            LbE lbE = (LbE) obj;
            if (lbE.zJ() == zJ() && Ry(0, lbE, 0, zJ())) {
                return true;
            }
        }
        return false;
    }

    @Override // com.bytedance.sdk.component.tU.Ry.tU.LbE
    public int hashCode() {
        int i10 = this.QlQ;
        if (i10 != 0) {
            return i10;
        }
        int length = this.ISU.length;
        int i11 = 0;
        int i12 = 1;
        int i13 = 0;
        while (i11 < length) {
            byte[] bArr = this.ISU[i11];
            int[] iArr = this.jC;
            int i14 = iArr[length + i11];
            int i15 = iArr[i11];
            int i16 = (i15 - i13) + i14;
            while (i14 < i16) {
                i12 = (i12 * 31) + bArr[i14];
                i14++;
            }
            i11++;
            i13 = i15;
        }
        this.QlQ = i12;
        return i12;
    }

    @Override // com.bytedance.sdk.component.tU.Ry.tU.LbE
    public String tU() {
        return QlQ().tU();
    }

    @Override // com.bytedance.sdk.component.tU.Ry.tU.LbE
    public String toString() {
        return QlQ().toString();
    }

    @Override // com.bytedance.sdk.component.tU.Ry.tU.LbE
    public int zJ() {
        return this.jC[this.ISU.length - 1];
    }

    private int tU(int i10) {
        int binarySearch = Arrays.binarySearch(this.jC, 0, this.ISU.length, i10 + 1);
        return binarySearch >= 0 ? binarySearch : ~binarySearch;
    }

    @Override // com.bytedance.sdk.component.tU.Ry.tU.LbE
    public LbE Ry(int i10, int i11) {
        return QlQ().Ry(i10, i11);
    }

    @Override // com.bytedance.sdk.component.tU.Ry.tU.LbE
    public byte Ry(int i10) {
        QM.Ry(this.jC[this.ISU.length - 1], i10, 1L);
        int tU = tU(i10);
        int i11 = tU == 0 ? 0 : this.jC[tU - 1];
        int[] iArr = this.jC;
        byte[][] bArr = this.ISU;
        return bArr[tU][(i10 - i11) + iArr[bArr.length + tU]];
    }

    @Override // com.bytedance.sdk.component.tU.Ry.tU.LbE
    public boolean Ry(int i10, LbE lbE, int i11, int i12) {
        if (i10 < 0 || i10 > zJ() - i12) {
            return false;
        }
        int tU = tU(i10);
        while (i12 > 0) {
            int i13 = tU == 0 ? 0 : this.jC[tU - 1];
            int min = Math.min(i12, ((this.jC[tU] - i13) + i13) - i10);
            int[] iArr = this.jC;
            byte[][] bArr = this.ISU;
            if (!lbE.Ry(i11, bArr[tU], (i10 - i13) + iArr[bArr.length + tU], min)) {
                return false;
            }
            i10 += min;
            i11 += min;
            i12 -= min;
            tU++;
        }
        return true;
    }

    @Override // com.bytedance.sdk.component.tU.Ry.tU.LbE
    public boolean Ry(int i10, byte[] bArr, int i11, int i12) {
        if (i10 < 0 || i10 > zJ() - i12 || i11 < 0 || i11 > bArr.length - i12) {
            return false;
        }
        int tU = tU(i10);
        while (i12 > 0) {
            int i13 = tU == 0 ? 0 : this.jC[tU - 1];
            int min = Math.min(i12, ((this.jC[tU] - i13) + i13) - i10);
            int[] iArr = this.jC;
            byte[][] bArr2 = this.ISU;
            if (!QM.Ry(bArr2[tU], (i10 - i13) + iArr[bArr2.length + tU], bArr, i11, min)) {
                return false;
            }
            i10 += min;
            i11 += min;
            i12 -= min;
            tU++;
        }
        return true;
    }
}
