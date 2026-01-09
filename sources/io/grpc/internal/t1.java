package io.grpc.internal;

import io.grpc.Status;
import java.util.Set;
import javax.annotation.concurrent.Immutable;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: RetryPolicy.java */
@Immutable
/* loaded from: classes5.dex */
public final class t1 {

    /* renamed from: a  reason: collision with root package name */
    final int f46071a;

    /* renamed from: b  reason: collision with root package name */
    final long f46072b;

    /* renamed from: c  reason: collision with root package name */
    final long f46073c;

    /* renamed from: d  reason: collision with root package name */
    final double f46074d;

    /* renamed from: e  reason: collision with root package name */
    final Long f46075e;

    /* renamed from: f  reason: collision with root package name */
    final Set<Status.Code> f46076f;

    /* JADX INFO: Access modifiers changed from: package-private */
    public t1(int i10, long j10, long j11, double d10, Long l10, Set<Status.Code> set) {
        this.f46071a = i10;
        this.f46072b = j10;
        this.f46073c = j11;
        this.f46074d = d10;
        this.f46075e = l10;
        this.f46076f = com.google.common.collect.l.m(set);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof t1)) {
            return false;
        }
        t1 t1Var = (t1) obj;
        if (this.f46071a != t1Var.f46071a || this.f46072b != t1Var.f46072b || this.f46073c != t1Var.f46073c || Double.compare(this.f46074d, t1Var.f46074d) != 0 || !com.google.common.base.k.a(this.f46075e, t1Var.f46075e) || !com.google.common.base.k.a(this.f46076f, t1Var.f46076f)) {
            return false;
        }
        return true;
    }

    public int hashCode() {
        return com.google.common.base.k.b(Integer.valueOf(this.f46071a), Long.valueOf(this.f46072b), Long.valueOf(this.f46073c), Double.valueOf(this.f46074d), this.f46075e, this.f46076f);
    }

    public String toString() {
        return com.google.common.base.i.c(this).b("maxAttempts", this.f46071a).c("initialBackoffNanos", this.f46072b).c("maxBackoffNanos", this.f46073c).a("backoffMultiplier", this.f46074d).d("perAttemptRecvTimeoutNanos", this.f46075e).d("retryableStatusCodes", this.f46076f).toString();
    }
}
