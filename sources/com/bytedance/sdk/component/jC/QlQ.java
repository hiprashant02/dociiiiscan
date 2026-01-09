package com.bytedance.sdk.component.jC;
/* loaded from: classes.dex */
public class QlQ {
    private static BOt Ry = new BOt() { // from class: com.bytedance.sdk.component.jC.QlQ.1
        @Override // com.bytedance.sdk.component.jC.BOt
        public QM createThreadFactory(int i10, String str) {
            return new QM(i10, str);
        }
    };

    public static void Ry(BOt bOt) {
        Ry = bOt;
    }

    public static BOt Ry() {
        return Ry;
    }
}
