package com.ironsource;

import android.os.Handler;
/* loaded from: classes4.dex */
public final class ut implements gp {

    /* renamed from: a  reason: collision with root package name */
    private final Handler f27990a;

    /* renamed from: b  reason: collision with root package name */
    private final long f27991b;

    /* renamed from: c  reason: collision with root package name */
    private long f27992c;

    /* renamed from: d  reason: collision with root package name */
    private long f27993d;

    /* renamed from: e  reason: collision with root package name */
    private long f27994e;

    /* renamed from: f  reason: collision with root package name */
    private final b f27995f;

    /* loaded from: classes4.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        private final long f27996a;

        /* renamed from: b  reason: collision with root package name */
        private final long f27997b;

        public a(long j10, long j11) {
            this.f27996a = j10;
            this.f27997b = j11;
        }

        public final long a() {
            return this.f27996a;
        }

        public final long b() {
            return this.f27997b;
        }

        public final long c() {
            return this.f27996a;
        }

        public final long d() {
            return this.f27997b;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (this.f27996a == aVar.f27996a && this.f27997b == aVar.f27997b) {
                return true;
            }
            return false;
        }

        public int hashCode() {
            return (Long.hashCode(this.f27996a) * 31) + Long.hashCode(this.f27997b);
        }

        public String toString() {
            return "Status(remainingTime=" + this.f27996a + ", timePassed=" + this.f27997b + ')';
        }

        public final a a(long j10, long j11) {
            return new a(j10, j11);
        }

        public static /* synthetic */ a a(a aVar, long j10, long j11, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                j10 = aVar.f27996a;
            }
            if ((i10 & 2) != 0) {
                j11 = aVar.f27997b;
            }
            return aVar.a(j10, j11);
        }
    }

    /* loaded from: classes4.dex */
    public static final class b extends ir {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Runnable f27998a;

        b(Runnable runnable) {
            this.f27998a = runnable;
        }

        @Override // com.ironsource.ir
        public void a() {
            this.f27998a.run();
        }
    }

    public ut(Handler handler, Runnable task, long j10) {
        kotlin.jvm.internal.r.g(handler, "handler");
        kotlin.jvm.internal.r.g(task, "task");
        this.f27990a = handler;
        this.f27991b = j10;
        this.f27995f = new b(task);
        this.f27994e = c();
        a();
    }

    private final long c() {
        return System.currentTimeMillis();
    }

    private final long d() {
        return this.f27991b - this.f27992c;
    }

    @Override // com.ironsource.gp
    public a a() {
        if (e()) {
            this.f27993d = c();
            this.f27994e = 0L;
            this.f27990a.postDelayed(this.f27995f, d());
        }
        return new a(d(), this.f27992c);
    }

    @Override // com.ironsource.gp
    public a b() {
        if (!e()) {
            long c10 = c();
            this.f27994e = c10;
            this.f27992c += c10 - this.f27993d;
            this.f27990a.removeCallbacks(this.f27995f);
        }
        return new a(d(), this.f27992c);
    }

    public final boolean e() {
        if (this.f27994e > 0) {
            return true;
        }
        return false;
    }
}
