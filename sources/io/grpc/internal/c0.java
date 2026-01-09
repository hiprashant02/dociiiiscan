package io.grpc.internal;

import io.grpc.internal.k;
import java.util.Random;
import java.util.concurrent.TimeUnit;
/* compiled from: ExponentialBackoffPolicy.java */
/* loaded from: classes5.dex */
public final class c0 implements k {

    /* renamed from: a  reason: collision with root package name */
    private Random f45658a = new Random();

    /* renamed from: b  reason: collision with root package name */
    private long f45659b = TimeUnit.SECONDS.toNanos(1);

    /* renamed from: c  reason: collision with root package name */
    private long f45660c = TimeUnit.MINUTES.toNanos(2);

    /* renamed from: d  reason: collision with root package name */
    private double f45661d = 1.6d;

    /* renamed from: e  reason: collision with root package name */
    private double f45662e = 0.2d;

    /* renamed from: f  reason: collision with root package name */
    private long f45663f = this.f45659b;

    /* compiled from: ExponentialBackoffPolicy.java */
    /* loaded from: classes5.dex */
    public static final class a implements k.a {
        @Override // io.grpc.internal.k.a
        public k get() {
            return new c0();
        }
    }

    private long b(double d10, double d11) {
        boolean z10;
        if (d11 >= d10) {
            z10 = true;
        } else {
            z10 = false;
        }
        com.google.common.base.o.d(z10);
        return (long) ((this.f45658a.nextDouble() * (d11 - d10)) + d10);
    }

    @Override // io.grpc.internal.k
    public long a() {
        long j10 = this.f45663f;
        double d10 = j10;
        this.f45663f = Math.min((long) (this.f45661d * d10), this.f45660c);
        double d11 = this.f45662e;
        return j10 + b((-d11) * d10, d11 * d10);
    }
}
