package com.bytedance.sdk.component.adexpress.LbE;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
/* loaded from: classes.dex */
public class LbE {
    public static void Ry(com.bytedance.sdk.component.jC.jC jCVar, int i10) {
        if (jCVar == null) {
            return;
        }
        com.bytedance.sdk.component.adexpress.Ry.Ry.zJ zJ = com.bytedance.sdk.component.adexpress.Ry.Ry.Ry.Ry().zJ();
        ExecutorService fzd = zJ != null ? zJ.fzd() : null;
        if (fzd != null) {
            jCVar.setPriority(i10);
            fzd.execute(jCVar);
            return;
        }
        com.bytedance.sdk.component.jC.KN.Ry(jCVar, i10);
    }

    public static void tU(com.bytedance.sdk.component.jC.jC jCVar, int i10) {
        ExecutorService executorService;
        if (jCVar == null) {
            return;
        }
        com.bytedance.sdk.component.adexpress.Ry.Ry.zJ zJ = com.bytedance.sdk.component.adexpress.Ry.Ry.Ry.Ry().zJ();
        if (zJ != null) {
            executorService = zJ.yN();
        } else {
            executorService = null;
        }
        if (executorService != null) {
            jCVar.setPriority(i10);
            executorService.execute(jCVar);
            return;
        }
        com.bytedance.sdk.component.jC.KN.Ry(jCVar);
    }

    public static ScheduledFuture Ry(Runnable runnable, long j10, TimeUnit timeUnit) {
        return com.bytedance.sdk.component.jC.KN.KN().schedule(runnable, j10, timeUnit);
    }
}
