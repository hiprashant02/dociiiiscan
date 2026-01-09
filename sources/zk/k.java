package zk;

import java.util.concurrent.TimeUnit;
import xk.h0;
import xk.j0;
/* compiled from: Tasks.kt */
/* loaded from: classes5.dex */
public final class k {

    /* renamed from: a  reason: collision with root package name */
    public static final String f56819a = h0.e("kotlinx.coroutines.scheduler.default.name", "DefaultDispatcher");

    /* renamed from: b  reason: collision with root package name */
    public static final long f56820b;

    /* renamed from: c  reason: collision with root package name */
    public static final int f56821c;

    /* renamed from: d  reason: collision with root package name */
    public static final int f56822d;

    /* renamed from: e  reason: collision with root package name */
    public static final long f56823e;

    /* renamed from: f  reason: collision with root package name */
    public static f f56824f;

    /* renamed from: g  reason: collision with root package name */
    public static final h f56825g;

    /* renamed from: h  reason: collision with root package name */
    public static final h f56826h;

    static {
        long f10;
        int b10;
        int e10;
        int e11;
        long f11;
        f10 = j0.f("kotlinx.coroutines.scheduler.resolution.ns", 100000L, 0L, 0L, 12, null);
        f56820b = f10;
        b10 = ok.g.b(h0.a(), 2);
        e10 = j0.e("kotlinx.coroutines.scheduler.core.pool.size", b10, 1, 0, 8, null);
        f56821c = e10;
        e11 = j0.e("kotlinx.coroutines.scheduler.max.pool.size", 2097150, 0, 2097150, 4, null);
        f56822d = e11;
        TimeUnit timeUnit = TimeUnit.SECONDS;
        f11 = j0.f("kotlinx.coroutines.scheduler.keep.alive.sec", 60L, 0L, 0L, 12, null);
        f56823e = timeUnit.toNanos(f11);
        f56824f = d.f56809a;
        f56825g = new i(0);
        f56826h = new i(1);
    }
}
