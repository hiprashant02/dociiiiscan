package com.bytedance.sdk.component.tU.Ry.tU;
/* loaded from: classes.dex */
final class KN {
    static QlQ Ry;
    static long tU;

    private KN() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static QlQ Ry() {
        synchronized (KN.class) {
            QlQ qlQ = Ry;
            if (qlQ != null) {
                Ry = qlQ.KN;
                qlQ.KN = null;
                tU -= 8192;
                return qlQ;
            }
            return new QlQ();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void Ry(QlQ qlQ) {
        if (qlQ.KN == null && qlQ.ISU == null) {
            if (qlQ.LbE) {
                return;
            }
            synchronized (KN.class) {
                long j10 = tU;
                if (j10 + 8192 > 65536) {
                    return;
                }
                tU = j10 + 8192;
                qlQ.KN = Ry;
                qlQ.zJ = 0;
                qlQ.tU = 0;
                Ry = qlQ;
                return;
            }
        }
        throw new IllegalArgumentException();
    }
}
