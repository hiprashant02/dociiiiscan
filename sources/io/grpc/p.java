package io.grpc;

import io.grpc.Status;
import java.util.concurrent.TimeoutException;
/* compiled from: Contexts.java */
/* loaded from: classes5.dex */
public final class p {
    public static Status a(Context context) {
        com.google.common.base.o.o(context, "context must not be null");
        if (!context.h()) {
            return null;
        }
        Throwable c10 = context.c();
        if (c10 == null) {
            return Status.f45240g.q("io.grpc.Context was cancelled without error");
        }
        if (c10 instanceof TimeoutException) {
            return Status.f45243j.q(c10.getMessage()).p(c10);
        }
        Status k10 = Status.k(c10);
        if (Status.Code.UNKNOWN.equals(k10.m()) && k10.l() == c10) {
            return Status.f45240g.q("Context cancelled").p(c10);
        }
        return k10.p(c10);
    }
}
