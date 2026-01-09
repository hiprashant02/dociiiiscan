package com.bytedance.adsdk.tU.zJ;

import com.bytedance.adsdk.tU.fzd;
import com.bytedance.component.sdk.annotation.RestrictTo;
@RestrictTo({RestrictTo.Scope.LIBRARY})
/* loaded from: classes.dex */
public class QlQ {
    private static final QlQ Ry = new QlQ();
    private final fzd<String, com.bytedance.adsdk.tU.ISU> tU = new fzd<>(20);

    QlQ() {
    }

    public static QlQ Ry() {
        return Ry;
    }

    public com.bytedance.adsdk.tU.ISU Ry(String str) {
        if (str == null) {
            return null;
        }
        return this.tU.Ry((fzd<String, com.bytedance.adsdk.tU.ISU>) str);
    }

    public void Ry(String str, com.bytedance.adsdk.tU.ISU isu) {
        if (str == null) {
            return;
        }
        this.tU.Ry(str, isu);
    }
}
