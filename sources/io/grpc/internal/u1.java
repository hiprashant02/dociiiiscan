package io.grpc.internal;

import io.grpc.Status;
import io.grpc.q0;
import java.util.Map;
/* compiled from: ScParser.java */
/* loaded from: classes5.dex */
public final class u1 extends q0.h {

    /* renamed from: a  reason: collision with root package name */
    private final boolean f46134a;

    /* renamed from: b  reason: collision with root package name */
    private final int f46135b;

    /* renamed from: c  reason: collision with root package name */
    private final int f46136c;

    /* renamed from: d  reason: collision with root package name */
    private final j f46137d;

    public u1(boolean z10, int i10, int i11, j jVar) {
        this.f46134a = z10;
        this.f46135b = i10;
        this.f46136c = i11;
        this.f46137d = (j) com.google.common.base.o.o(jVar, "autoLoadBalancerFactory");
    }

    @Override // io.grpc.q0.h
    public q0.c a(Map<String, ?> map) {
        Object c10;
        try {
            q0.c f10 = this.f46137d.f(map);
            if (f10 == null) {
                c10 = null;
            } else if (f10.d() != null) {
                return q0.c.b(f10.d());
            } else {
                c10 = f10.c();
            }
            return q0.c.a(d1.b(map, this.f46134a, this.f46135b, this.f46136c, c10));
        } catch (RuntimeException e10) {
            return q0.c.b(Status.f45241h.q("failed to parse service config").p(e10));
        }
    }
}
