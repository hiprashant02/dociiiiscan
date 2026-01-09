package com.bytedance.sdk.openadsdk.kj;

import java.util.ArrayList;
import java.util.List;
/* loaded from: classes.dex */
public class tU {
    public static int LbE = 2;
    public static int QlQ = 3;
    public static int Ry = -1;
    public static int tU = 0;
    public static int zJ = 1;
    private int KN = Ry;
    private long ISU = 0;
    private long jC = 0;
    private final List<zJ> QM = new ArrayList();
    private long BOt = 0;

    public void LbE(long j10) {
        int i10 = this.KN;
        if (i10 != Ry && i10 == LbE) {
            this.KN = zJ;
            this.QM.add(new zJ(this.BOt, j10));
            this.BOt = 0L;
        }
    }

    public void Ry(long j10) {
        this.KN = tU;
        this.ISU = j10;
    }

    public void tU(long j10) {
        int i10;
        int i11 = this.KN;
        if (i11 != Ry && i11 != (i10 = QlQ)) {
            this.KN = i10;
            this.jC = j10;
        }
    }

    public void zJ(long j10) {
        int i10;
        int i11 = this.KN;
        if (i11 != Ry && i11 != (i10 = LbE) && i11 != QlQ) {
            this.KN = i10;
            this.BOt = j10;
        }
    }

    public long Ry(long j10, long j11) {
        long j12;
        long j13;
        long tU2;
        long j14 = this.jC;
        if (j14 == 0 || j10 <= j14) {
            int i10 = 0;
            for (zJ zJVar : this.QM) {
                if (zJVar.tU() > j10) {
                    if (j10 < zJVar.Ry()) {
                        j13 = i10;
                        tU2 = zJVar.tU() - zJVar.Ry();
                    } else {
                        j13 = i10;
                        tU2 = zJVar.tU() - j10;
                    }
                    i10 = (int) (j13 + tU2);
                }
            }
            long j15 = this.ISU;
            if (j15 < j10) {
                long j16 = this.BOt;
                if (j16 == 0) {
                    j16 = this.jC;
                    if (j16 == 0) {
                        j12 = j11 - j10;
                    }
                } else if (j16 <= j10) {
                    return 0L;
                }
                return (j16 - j10) - i10;
            }
            long j17 = this.BOt;
            if (j17 == 0) {
                j17 = this.jC;
                if (j17 == 0) {
                    j12 = j11 - j15;
                }
            } else if (j17 <= j15) {
                return 0L;
            }
            return (j17 - j15) - i10;
            return j12 - i10;
        }
        return 0L;
    }

    public int Ry() {
        return this.KN;
    }
}
