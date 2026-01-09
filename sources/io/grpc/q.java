package io.grpc;

import java.util.Arrays;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
/* compiled from: Deadline.java */
/* loaded from: classes5.dex */
public final class q implements Comparable<q> {

    /* renamed from: d  reason: collision with root package name */
    private static final b f46513d = new b();

    /* renamed from: e  reason: collision with root package name */
    private static final long f46514e;

    /* renamed from: f  reason: collision with root package name */
    private static final long f46515f;

    /* renamed from: g  reason: collision with root package name */
    private static final long f46516g;

    /* renamed from: a  reason: collision with root package name */
    private final c f46517a;

    /* renamed from: b  reason: collision with root package name */
    private final long f46518b;

    /* renamed from: c  reason: collision with root package name */
    private volatile boolean f46519c;

    /* compiled from: Deadline.java */
    /* loaded from: classes5.dex */
    private static class b extends c {
        private b() {
        }

        @Override // io.grpc.q.c
        public long a() {
            return System.nanoTime();
        }
    }

    /* compiled from: Deadline.java */
    /* loaded from: classes5.dex */
    public static abstract class c {
        public abstract long a();
    }

    static {
        long nanos = TimeUnit.DAYS.toNanos(36500L);
        f46514e = nanos;
        f46515f = -nanos;
        f46516g = TimeUnit.SECONDS.toNanos(1L);
    }

    private q(c cVar, long j10, boolean z10) {
        this(cVar, cVar.a(), j10, z10);
    }

    public static q a(long j10, TimeUnit timeUnit) {
        return b(j10, timeUnit, f46513d);
    }

    public static q b(long j10, TimeUnit timeUnit, c cVar) {
        c(timeUnit, "units");
        return new q(cVar, timeUnit.toNanos(j10), true);
    }

    private static <T> T c(T t10, Object obj) {
        if (t10 != null) {
            return t10;
        }
        throw new NullPointerException(String.valueOf(obj));
    }

    private void d(q qVar) {
        if (this.f46517a == qVar.f46517a) {
            return;
        }
        throw new AssertionError("Tickers (" + this.f46517a + " and " + qVar.f46517a + ") don't match. Custom Ticker should only be used in tests!");
    }

    @Override // java.lang.Comparable
    /* renamed from: e */
    public int compareTo(q qVar) {
        d(qVar);
        int i10 = ((this.f46518b - qVar.f46518b) > 0L ? 1 : ((this.f46518b - qVar.f46518b) == 0L ? 0 : -1));
        if (i10 < 0) {
            return -1;
        }
        if (i10 > 0) {
            return 1;
        }
        return 0;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof q)) {
            return false;
        }
        q qVar = (q) obj;
        c cVar = this.f46517a;
        if (cVar != null ? cVar != qVar.f46517a : qVar.f46517a != null) {
            return false;
        }
        if (this.f46518b == qVar.f46518b) {
            return true;
        }
        return false;
    }

    public boolean f(q qVar) {
        d(qVar);
        if (this.f46518b - qVar.f46518b < 0) {
            return true;
        }
        return false;
    }

    public boolean g() {
        if (!this.f46519c) {
            if (this.f46518b - this.f46517a.a() <= 0) {
                this.f46519c = true;
            } else {
                return false;
            }
        }
        return true;
    }

    public q h(q qVar) {
        d(qVar);
        if (f(qVar)) {
            return this;
        }
        return qVar;
    }

    public int hashCode() {
        return Arrays.asList(this.f46517a, Long.valueOf(this.f46518b)).hashCode();
    }

    public long i(TimeUnit timeUnit) {
        long a10 = this.f46517a.a();
        if (!this.f46519c && this.f46518b - a10 <= 0) {
            this.f46519c = true;
        }
        return timeUnit.convert(this.f46518b - a10, TimeUnit.NANOSECONDS);
    }

    public String toString() {
        long i10 = i(TimeUnit.NANOSECONDS);
        long abs = Math.abs(i10);
        long j10 = f46516g;
        long j11 = abs / j10;
        long abs2 = Math.abs(i10) % j10;
        StringBuilder sb2 = new StringBuilder();
        if (i10 < 0) {
            sb2.append('-');
        }
        sb2.append(j11);
        if (abs2 > 0) {
            sb2.append(String.format(Locale.US, ".%09d", Long.valueOf(abs2)));
        }
        sb2.append("s from now");
        if (this.f46517a != f46513d) {
            sb2.append(" (ticker=" + this.f46517a + ")");
        }
        return sb2.toString();
    }

    private q(c cVar, long j10, long j11, boolean z10) {
        this.f46517a = cVar;
        long min = Math.min(f46514e, Math.max(f46515f, j11));
        this.f46518b = j10 + min;
        this.f46519c = z10 && min <= 0;
    }
}
