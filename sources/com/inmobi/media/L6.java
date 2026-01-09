package com.inmobi.media;

import com.inmobi.media.A6;
import com.inmobi.media.L6;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.Semaphore;
import java.util.concurrent.TimeUnit;
import xj.p;
/* loaded from: classes4.dex */
public abstract class L6 {
    public static void a(final A6 dao, final long j10, final int i10) {
        kotlin.jvm.internal.r.g(dao, "dao");
        if (M6.f21711d.getAndSet(true)) {
            return;
        }
        Runnable runnable = new Runnable() { // from class: af.x0
            @Override // java.lang.Runnable
            public final void run() {
                L6.b(A6.this, j10, i10);
            }
        };
        ScheduledExecutorService scheduledExecutorService = Xc.f22080a;
        kotlin.jvm.internal.r.g(runnable, "runnable");
        Xc.f22080a.schedule(runnable, 10000L, TimeUnit.MILLISECONDS);
    }

    public static final void b(A6 dao, long j10, int i10) {
        kotlin.jvm.internal.r.g(dao, "$dao");
        dao.getClass();
        for (C1170z6 c1170z6 : R1.a(dao, "id NOT IN (SELECT id FROM ( SELECT id FROM logs_v2 WHERE saveTimestamp > " + j10 + " ORDER BY saveTimestamp DESC LIMIT " + i10 + ") AS foo);", null, null, null, null, null, 62)) {
            if (c1170z6 != null) {
                N6.a(c1170z6.f23156a);
                dao.a(c1170z6);
            }
        }
        M6.f21711d.set(false);
    }

    public static Object a(jk.a run) {
        Semaphore semaphore;
        kotlin.jvm.internal.r.g(run, "run");
        try {
            p.a aVar = xj.p.f54856b;
            try {
                semaphore = M6.f21710c;
                semaphore.acquire();
                run.invoke();
            } catch (Exception e10) {
                C1127w5 c1127w5 = C1127w5.f23075a;
                C0846d2 event = new C0846d2(e10);
                kotlin.jvm.internal.r.g(event, "event");
                C1127w5.f23078d.a(event);
                semaphore = M6.f21710c;
            }
            semaphore.release();
            return xj.p.b(xj.e0.f54843a);
        } catch (Throwable th2) {
            p.a aVar2 = xj.p.f54856b;
            return xj.p.b(xj.q.a(th2));
        }
    }
}
