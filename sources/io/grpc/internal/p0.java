package io.grpc.internal;

import io.grpc.Status;
import java.util.Set;
import javax.annotation.concurrent.Immutable;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: HedgingPolicy.java */
@Immutable
/* loaded from: classes5.dex */
public final class p0 {

    /* renamed from: a  reason: collision with root package name */
    final int f45902a;

    /* renamed from: b  reason: collision with root package name */
    final long f45903b;

    /* renamed from: c  reason: collision with root package name */
    final Set<Status.Code> f45904c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public p0(int i10, long j10, Set<Status.Code> set) {
        this.f45902a = i10;
        this.f45903b = j10;
        this.f45904c = com.google.common.collect.l.m(set);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || p0.class != obj.getClass()) {
            return false;
        }
        p0 p0Var = (p0) obj;
        if (this.f45902a == p0Var.f45902a && this.f45903b == p0Var.f45903b && com.google.common.base.k.a(this.f45904c, p0Var.f45904c)) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return com.google.common.base.k.b(Integer.valueOf(this.f45902a), Long.valueOf(this.f45903b), this.f45904c);
    }

    public String toString() {
        return com.google.common.base.i.c(this).b("maxAttempts", this.f45902a).c("hedgingDelayNanos", this.f45903b).d("nonFatalStatusCodes", this.f45904c).toString();
    }
}
