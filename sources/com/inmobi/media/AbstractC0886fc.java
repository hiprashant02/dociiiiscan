package com.inmobi.media;

import android.os.Handler;
/* renamed from: com.inmobi.media.fc  reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC0886fc {

    /* renamed from: a  reason: collision with root package name */
    public static final xj.j f22469a;

    static {
        xj.j a10;
        a10 = xj.l.a(C0871ec.f22437a);
        f22469a = a10;
    }

    public static final void a(Runnable runnable, long j10) {
        kotlin.jvm.internal.r.g(runnable, "runnable");
        ((Handler) f22469a.getValue()).postDelayed(runnable, j10);
    }

    public static final void a(Runnable runnable) {
        kotlin.jvm.internal.r.g(runnable, "runnable");
        ((Handler) f22469a.getValue()).post(runnable);
    }
}
