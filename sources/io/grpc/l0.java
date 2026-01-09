package io.grpc;

import io.grpc.k0;
import io.grpc.q0;
import java.util.Map;
/* compiled from: LoadBalancerProvider.java */
/* loaded from: classes5.dex */
public abstract class l0 extends k0.c {

    /* renamed from: a  reason: collision with root package name */
    private static final q0.c f46275a = q0.c.a(new a());

    /* compiled from: LoadBalancerProvider.java */
    /* loaded from: classes5.dex */
    private static final class a {
        a() {
        }

        public String toString() {
            return "service config is unused";
        }
    }

    public abstract String b();

    public abstract int c();

    public abstract boolean d();

    public q0.c e(Map<String, ?> map) {
        return f46275a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return super.hashCode();
    }

    public final String toString() {
        return com.google.common.base.i.c(this).d("policy", b()).b("priority", c()).e("available", d()).toString();
    }
}
