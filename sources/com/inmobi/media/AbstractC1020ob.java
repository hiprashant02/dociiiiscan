package com.inmobi.media;

import java.util.Collections;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import kotlin.NoWhenBranchMatchedException;
/* renamed from: com.inmobi.media.ob  reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC1020ob {

    /* renamed from: a  reason: collision with root package name */
    public static final Set f22806a;

    static {
        kotlin.jvm.internal.r.f(AbstractC1020ob.class.getSimpleName(), "getSimpleName(...)");
        Set newSetFromMap = Collections.newSetFromMap(new ConcurrentHashMap());
        kotlin.jvm.internal.r.f(newSetFromMap, "newSetFromMap(...)");
        f22806a = newSetFromMap;
    }

    public static void a(C0990mb c0990mb, long j10) {
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor;
        int ordinal = c0990mb.f22728f.ordinal();
        if (ordinal != 0) {
            if (ordinal == 1) {
                scheduledThreadPoolExecutor = (ScheduledThreadPoolExecutor) AbstractC0983m4.f22706b.getValue();
            } else {
                throw new NoWhenBranchMatchedException();
            }
        } else {
            scheduledThreadPoolExecutor = (ScheduledThreadPoolExecutor) AbstractC0983m4.f22707c.getValue();
        }
        scheduledThreadPoolExecutor.schedule(new RunnableC1035pb(c0990mb, C1005nb.f22772a), j10, TimeUnit.MILLISECONDS);
    }
}
