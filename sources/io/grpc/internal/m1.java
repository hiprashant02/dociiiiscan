package io.grpc.internal;

import com.ironsource.b9;
import io.grpc.MethodDescriptor;
import io.grpc.k0;
/* compiled from: PickSubchannelArgsImpl.java */
/* loaded from: classes5.dex */
public final class m1 extends k0.f {

    /* renamed from: a  reason: collision with root package name */
    private final io.grpc.c f45835a;

    /* renamed from: b  reason: collision with root package name */
    private final io.grpc.p0 f45836b;

    /* renamed from: c  reason: collision with root package name */
    private final MethodDescriptor<?, ?> f45837c;

    public m1(MethodDescriptor<?, ?> methodDescriptor, io.grpc.p0 p0Var, io.grpc.c cVar) {
        this.f45837c = (MethodDescriptor) com.google.common.base.o.o(methodDescriptor, "method");
        this.f45836b = (io.grpc.p0) com.google.common.base.o.o(p0Var, "headers");
        this.f45835a = (io.grpc.c) com.google.common.base.o.o(cVar, "callOptions");
    }

    @Override // io.grpc.k0.f
    public io.grpc.c a() {
        return this.f45835a;
    }

    @Override // io.grpc.k0.f
    public io.grpc.p0 b() {
        return this.f45836b;
    }

    @Override // io.grpc.k0.f
    public MethodDescriptor<?, ?> c() {
        return this.f45837c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || m1.class != obj.getClass()) {
            return false;
        }
        m1 m1Var = (m1) obj;
        if (com.google.common.base.k.a(this.f45835a, m1Var.f45835a) && com.google.common.base.k.a(this.f45836b, m1Var.f45836b) && com.google.common.base.k.a(this.f45837c, m1Var.f45837c)) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return com.google.common.base.k.b(this.f45835a, this.f45836b, this.f45837c);
    }

    public final String toString() {
        return "[method=" + this.f45837c + " headers=" + this.f45836b + " callOptions=" + this.f45835a + b9.i.f23668e;
    }
}
