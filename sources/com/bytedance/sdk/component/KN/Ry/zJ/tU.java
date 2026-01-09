package com.bytedance.sdk.component.KN.Ry.zJ;

import com.bytedance.sdk.component.KN.Ry.QlQ;
import com.bytedance.sdk.component.KN.Ry.jC;
import java.util.concurrent.atomic.AtomicLong;
/* loaded from: classes.dex */
public class tU {
    public static void Ry(AtomicLong atomicLong, int i10) {
        QlQ pjf = jC.ISU().pjf();
        if (pjf != null && pjf.ISU() && atomicLong != null) {
            atomicLong.getAndAdd(i10);
        }
    }
}
