package io.grpc.internal;

import io.grpc.MethodDescriptor;
import io.grpc.Status;
import io.grpc.a0;
import io.grpc.c;
import io.grpc.internal.s1;
import io.grpc.k0;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: ManagedChannelServiceConfig.java */
/* loaded from: classes5.dex */
public final class d1 {

    /* renamed from: a  reason: collision with root package name */
    private final b f45690a;

    /* renamed from: b  reason: collision with root package name */
    private final Map<String, b> f45691b;

    /* renamed from: c  reason: collision with root package name */
    private final Map<String, b> f45692c;

    /* renamed from: d  reason: collision with root package name */
    private final s1.c0 f45693d;

    /* renamed from: e  reason: collision with root package name */
    private final Object f45694e;

    /* renamed from: f  reason: collision with root package name */
    private final Map<String, ?> f45695f;

    /* compiled from: ManagedChannelServiceConfig.java */
    /* loaded from: classes5.dex */
    static final class b {

        /* renamed from: g  reason: collision with root package name */
        static final c.a<b> f45696g = c.a.b("io.grpc.internal.ManagedChannelServiceConfig.MethodInfo");

        /* renamed from: a  reason: collision with root package name */
        final Long f45697a;

        /* renamed from: b  reason: collision with root package name */
        final Boolean f45698b;

        /* renamed from: c  reason: collision with root package name */
        final Integer f45699c;

        /* renamed from: d  reason: collision with root package name */
        final Integer f45700d;

        /* renamed from: e  reason: collision with root package name */
        final t1 f45701e;

        /* renamed from: f  reason: collision with root package name */
        final p0 f45702f;

        b(Map<String, ?> map, boolean z10, int i10, int i11) {
            Map<String, ?> map2;
            t1 b10;
            Map<String, ?> map3;
            boolean z11;
            this.f45697a = x1.w(map);
            this.f45698b = x1.x(map);
            Integer l10 = x1.l(map);
            this.f45699c = l10;
            if (l10 != null) {
                if (l10.intValue() >= 0) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                com.google.common.base.o.j(z11, "maxInboundMessageSize %s exceeds bounds", l10);
            }
            Integer k10 = x1.k(map);
            this.f45700d = k10;
            if (k10 != null) {
                com.google.common.base.o.j(k10.intValue() >= 0, "maxOutboundMessageSize %s exceeds bounds", k10);
            }
            if (z10) {
                map2 = x1.r(map);
            } else {
                map2 = null;
            }
            if (map2 == null) {
                b10 = null;
            } else {
                b10 = b(map2, i10);
            }
            this.f45701e = b10;
            if (z10) {
                map3 = x1.d(map);
            } else {
                map3 = null;
            }
            this.f45702f = map3 != null ? a(map3, i11) : null;
        }

        private static p0 a(Map<String, ?> map, int i10) {
            boolean z10;
            int intValue = ((Integer) com.google.common.base.o.o(x1.h(map), "maxAttempts cannot be empty")).intValue();
            boolean z11 = true;
            if (intValue >= 2) {
                z10 = true;
            } else {
                z10 = false;
            }
            com.google.common.base.o.h(z10, "maxAttempts must be greater than 1: %s", intValue);
            int min = Math.min(intValue, i10);
            long longValue = ((Long) com.google.common.base.o.o(x1.c(map), "hedgingDelay cannot be empty")).longValue();
            if (longValue < 0) {
                z11 = false;
            }
            com.google.common.base.o.i(z11, "hedgingDelay must not be negative: %s", longValue);
            return new p0(min, longValue, x1.p(map));
        }

        private static t1 b(Map<String, ?> map, int i10) {
            boolean z10;
            boolean z11;
            boolean z12;
            boolean z13;
            boolean z14;
            int intValue = ((Integer) com.google.common.base.o.o(x1.i(map), "maxAttempts cannot be empty")).intValue();
            boolean z15 = true;
            if (intValue >= 2) {
                z10 = true;
            } else {
                z10 = false;
            }
            com.google.common.base.o.h(z10, "maxAttempts must be greater than 1: %s", intValue);
            int min = Math.min(intValue, i10);
            long longValue = ((Long) com.google.common.base.o.o(x1.e(map), "initialBackoff cannot be empty")).longValue();
            if (longValue > 0) {
                z11 = true;
            } else {
                z11 = false;
            }
            com.google.common.base.o.i(z11, "initialBackoffNanos must be greater than 0: %s", longValue);
            long longValue2 = ((Long) com.google.common.base.o.o(x1.j(map), "maxBackoff cannot be empty")).longValue();
            if (longValue2 > 0) {
                z12 = true;
            } else {
                z12 = false;
            }
            com.google.common.base.o.i(z12, "maxBackoff must be greater than 0: %s", longValue2);
            double doubleValue = ((Double) com.google.common.base.o.o(x1.a(map), "backoffMultiplier cannot be empty")).doubleValue();
            if (doubleValue > 0.0d) {
                z13 = true;
            } else {
                z13 = false;
            }
            com.google.common.base.o.j(z13, "backoffMultiplier must be greater than 0: %s", Double.valueOf(doubleValue));
            Long q10 = x1.q(map);
            if (q10 != null && q10.longValue() < 0) {
                z14 = false;
            } else {
                z14 = true;
            }
            com.google.common.base.o.j(z14, "perAttemptRecvTimeout cannot be negative: %s", q10);
            Set<Status.Code> s10 = x1.s(map);
            if (q10 == null && s10.isEmpty()) {
                z15 = false;
            }
            com.google.common.base.o.e(z15, "retryableStatusCodes cannot be empty without perAttemptRecvTimeout");
            return new t1(min, longValue, longValue2, doubleValue, q10, s10);
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            if (!com.google.common.base.k.a(this.f45697a, bVar.f45697a) || !com.google.common.base.k.a(this.f45698b, bVar.f45698b) || !com.google.common.base.k.a(this.f45699c, bVar.f45699c) || !com.google.common.base.k.a(this.f45700d, bVar.f45700d) || !com.google.common.base.k.a(this.f45701e, bVar.f45701e) || !com.google.common.base.k.a(this.f45702f, bVar.f45702f)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return com.google.common.base.k.b(this.f45697a, this.f45698b, this.f45699c, this.f45700d, this.f45701e, this.f45702f);
        }

        public String toString() {
            return com.google.common.base.i.c(this).d("timeoutNanos", this.f45697a).d("waitForReady", this.f45698b).d("maxInboundMessageSize", this.f45699c).d("maxOutboundMessageSize", this.f45700d).d("retryPolicy", this.f45701e).d("hedgingPolicy", this.f45702f).toString();
        }
    }

    /* compiled from: ManagedChannelServiceConfig.java */
    /* loaded from: classes5.dex */
    static final class c extends io.grpc.a0 {

        /* renamed from: b  reason: collision with root package name */
        final d1 f45703b;

        @Override // io.grpc.a0
        public a0.b a(k0.f fVar) {
            return a0.b.d().b(this.f45703b).a();
        }

        private c(d1 d1Var) {
            this.f45703b = d1Var;
        }
    }

    d1(b bVar, Map<String, b> map, Map<String, b> map2, s1.c0 c0Var, Object obj, Map<String, ?> map3) {
        Map<String, ?> map4;
        this.f45690a = bVar;
        this.f45691b = Collections.unmodifiableMap(new HashMap(map));
        this.f45692c = Collections.unmodifiableMap(new HashMap(map2));
        this.f45693d = c0Var;
        this.f45694e = obj;
        if (map3 != null) {
            map4 = Collections.unmodifiableMap(new HashMap(map3));
        } else {
            map4 = null;
        }
        this.f45695f = map4;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static d1 a() {
        return new d1(null, new HashMap(), new HashMap(), null, null, null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static d1 b(Map<String, ?> map, boolean z10, int i10, int i11, Object obj) {
        s1.c0 c0Var;
        if (z10) {
            c0Var = x1.v(map);
        } else {
            c0Var = null;
        }
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = new HashMap();
        Map<String, ?> b10 = x1.b(map);
        List<Map<String, ?>> m10 = x1.m(map);
        if (m10 == null) {
            return new d1(null, hashMap, hashMap2, c0Var, obj, b10);
        }
        b bVar = null;
        for (Map<String, ?> map2 : m10) {
            b bVar2 = new b(map2, z10, i10, i11);
            List<Map<String, ?>> o10 = x1.o(map2);
            if (o10 != null && !o10.isEmpty()) {
                for (Map<String, ?> map3 : o10) {
                    String t10 = x1.t(map3);
                    String n10 = x1.n(map3);
                    boolean z11 = true;
                    if (com.google.common.base.t.a(t10)) {
                        com.google.common.base.o.j(com.google.common.base.t.a(n10), "missing service name for method %s", n10);
                        if (bVar != null) {
                            z11 = false;
                        }
                        com.google.common.base.o.j(z11, "Duplicate default method config in service config %s", map);
                        bVar = bVar2;
                    } else if (com.google.common.base.t.a(n10)) {
                        com.google.common.base.o.j(!hashMap2.containsKey(t10), "Duplicate service %s", t10);
                        hashMap2.put(t10, bVar2);
                    } else {
                        String b11 = MethodDescriptor.b(t10, n10);
                        com.google.common.base.o.j(!hashMap.containsKey(b11), "Duplicate method name %s", b11);
                        hashMap.put(b11, bVar2);
                    }
                }
            }
        }
        return new d1(bVar, hashMap, hashMap2, c0Var, obj, b10);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public io.grpc.a0 c() {
        if (this.f45692c.isEmpty() && this.f45691b.isEmpty() && this.f45690a == null) {
            return null;
        }
        return new c();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Map<String, ?> d() {
        return this.f45695f;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Object e() {
        return this.f45694e;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || d1.class != obj.getClass()) {
            return false;
        }
        d1 d1Var = (d1) obj;
        if (com.google.common.base.k.a(this.f45690a, d1Var.f45690a) && com.google.common.base.k.a(this.f45691b, d1Var.f45691b) && com.google.common.base.k.a(this.f45692c, d1Var.f45692c) && com.google.common.base.k.a(this.f45693d, d1Var.f45693d) && com.google.common.base.k.a(this.f45694e, d1Var.f45694e)) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public b f(MethodDescriptor<?, ?> methodDescriptor) {
        b bVar = this.f45691b.get(methodDescriptor.c());
        if (bVar == null) {
            bVar = this.f45692c.get(methodDescriptor.d());
        }
        if (bVar == null) {
            return this.f45690a;
        }
        return bVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public s1.c0 g() {
        return this.f45693d;
    }

    public int hashCode() {
        return com.google.common.base.k.b(this.f45690a, this.f45691b, this.f45692c, this.f45693d, this.f45694e);
    }

    public String toString() {
        return com.google.common.base.i.c(this).d("defaultMethodConfig", this.f45690a).d("serviceMethodMap", this.f45691b).d("serviceMap", this.f45692c).d("retryThrottling", this.f45693d).d("loadBalancingConfig", this.f45694e).toString();
    }
}
