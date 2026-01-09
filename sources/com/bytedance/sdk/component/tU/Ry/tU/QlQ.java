package com.bytedance.sdk.component.tU.Ry.tU;

import com.google.firebase.crashlytics.internal.metadata.UserMetadata;
/* loaded from: classes.dex */
final class QlQ {
    QlQ ISU;
    QlQ KN;
    boolean LbE;
    boolean QlQ;
    final byte[] Ry;
    int tU;
    int zJ;

    /* JADX INFO: Access modifiers changed from: package-private */
    public QlQ() {
        this.Ry = new byte[UserMetadata.MAX_INTERNAL_KEY_SIZE];
        this.QlQ = true;
        this.LbE = false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final QlQ Ry() {
        this.LbE = true;
        return new QlQ(this.Ry, this.tU, this.zJ, true, false);
    }

    public final QlQ tU() {
        QlQ qlQ;
        QlQ qlQ2 = this.KN;
        if (qlQ2 != this) {
            qlQ = qlQ2;
        } else {
            qlQ = null;
        }
        QlQ qlQ3 = this.ISU;
        if (qlQ3 != null) {
            qlQ3.KN = qlQ2;
        }
        QlQ qlQ4 = this.KN;
        if (qlQ4 != null) {
            qlQ4.ISU = qlQ3;
        }
        this.KN = null;
        this.ISU = null;
        return qlQ;
    }

    public final QlQ Ry(QlQ qlQ) {
        qlQ.ISU = this;
        qlQ.KN = this.KN;
        this.KN.ISU = qlQ;
        this.KN = qlQ;
        return qlQ;
    }

    QlQ(byte[] bArr, int i10, int i11, boolean z10, boolean z11) {
        this.Ry = bArr;
        this.tU = i10;
        this.zJ = i11;
        this.LbE = z10;
        this.QlQ = z11;
    }
}
