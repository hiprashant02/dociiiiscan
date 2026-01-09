package io.grpc.internal;

import java.util.concurrent.atomic.AtomicLong;
import java.util.logging.Level;
import java.util.logging.Logger;
/* compiled from: AtomicBackoff.java */
/* loaded from: classes5.dex */
public final class h {

    /* renamed from: c  reason: collision with root package name */
    private static final Logger f45763c = Logger.getLogger(h.class.getName());

    /* renamed from: a  reason: collision with root package name */
    private final String f45764a;

    /* renamed from: b  reason: collision with root package name */
    private final AtomicLong f45765b;

    /* compiled from: AtomicBackoff.java */
    /* loaded from: classes5.dex */
    public final class b {

        /* renamed from: a  reason: collision with root package name */
        private final long f45766a;

        public void a() {
            long j10 = this.f45766a;
            long max = Math.max(2 * j10, j10);
            if (h.this.f45765b.compareAndSet(this.f45766a, max)) {
                h.f45763c.log(Level.WARNING, "Increased {0} to {1}", new Object[]{h.this.f45764a, Long.valueOf(max)});
            }
        }

        public long b() {
            return this.f45766a;
        }

        private b(long j10) {
            this.f45766a = j10;
        }
    }

    public h(String str, long j10) {
        boolean z10;
        AtomicLong atomicLong = new AtomicLong();
        this.f45765b = atomicLong;
        if (j10 > 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        com.google.common.base.o.e(z10, "value must be positive");
        this.f45764a = str;
        atomicLong.set(j10);
    }

    public b d() {
        return new b(this.f45765b.get());
    }
}
