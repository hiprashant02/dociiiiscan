package io.grpc.internal;

import com.google.common.base.VerifyException;
import com.ironsource.f4;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import io.grpc.Status;
import io.grpc.internal.s1;
import io.grpc.q0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.EnumSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.logging.Level;
import java.util.logging.Logger;
/* compiled from: ServiceConfigUtil.java */
/* loaded from: classes5.dex */
public final class x1 {

    /* compiled from: ServiceConfigUtil.java */
    /* loaded from: classes5.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        private final String f46159a;

        /* renamed from: b  reason: collision with root package name */
        private final Map<String, ?> f46160b;

        public a(String str, Map<String, ?> map) {
            this.f46159a = (String) com.google.common.base.o.o(str, "policyName");
            this.f46160b = (Map) com.google.common.base.o.o(map, "rawConfigValue");
        }

        public String a() {
            return this.f46159a;
        }

        public Map<String, ?> b() {
            return this.f46160b;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (!this.f46159a.equals(aVar.f46159a) || !this.f46160b.equals(aVar.f46160b)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return com.google.common.base.k.b(this.f46159a, this.f46160b);
        }

        public String toString() {
            return com.google.common.base.i.c(this).d("policyName", this.f46159a).d("rawConfigValue", this.f46160b).toString();
        }
    }

    /* compiled from: ServiceConfigUtil.java */
    /* loaded from: classes5.dex */
    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        final io.grpc.l0 f46161a;

        /* renamed from: b  reason: collision with root package name */
        final Object f46162b;

        public b(io.grpc.l0 l0Var, Object obj) {
            this.f46161a = (io.grpc.l0) com.google.common.base.o.o(l0Var, IronSourceConstants.EVENTS_PROVIDER);
            this.f46162b = obj;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || b.class != obj.getClass()) {
                return false;
            }
            b bVar = (b) obj;
            if (com.google.common.base.k.a(this.f46161a, bVar.f46161a) && com.google.common.base.k.a(this.f46162b, bVar.f46162b)) {
                return true;
            }
            return false;
        }

        public int hashCode() {
            return com.google.common.base.k.b(this.f46161a, this.f46162b);
        }

        public String toString() {
            return com.google.common.base.i.c(this).d(IronSourceConstants.EVENTS_PROVIDER, this.f46161a).d("config", this.f46162b).toString();
        }
    }

    private x1() {
    }

    public static List<a> A(List<Map<String, ?>> list) {
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (Map<String, ?> map : list) {
            arrayList.add(z(map));
        }
        return Collections.unmodifiableList(arrayList);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Double a(Map<String, ?> map) {
        return x0.h(map, "backoffMultiplier");
    }

    public static Map<String, ?> b(Map<String, ?> map) {
        if (map == null) {
            return null;
        }
        return x0.j(map, "healthCheckConfig");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Long c(Map<String, ?> map) {
        return x0.l(map, "hedgingDelay");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Map<String, ?> d(Map<String, ?> map) {
        return x0.j(map, "hedgingPolicy");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Long e(Map<String, ?> map) {
        return x0.l(map, "initialBackoff");
    }

    private static Set<Status.Code> f(Map<String, ?> map, String str) {
        List<?> e10 = x0.e(map, str);
        if (e10 == null) {
            return null;
        }
        return u(e10);
    }

    public static List<Map<String, ?>> g(Map<String, ?> map) {
        String k10;
        ArrayList arrayList = new ArrayList();
        if (map.containsKey("loadBalancingConfig")) {
            arrayList.addAll(x0.f(map, "loadBalancingConfig"));
        }
        if (arrayList.isEmpty() && (k10 = x0.k(map, "loadBalancingPolicy")) != null) {
            arrayList.add(Collections.singletonMap(k10.toLowerCase(Locale.ROOT), Collections.emptyMap()));
        }
        return Collections.unmodifiableList(arrayList);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Integer h(Map<String, ?> map) {
        return x0.i(map, "maxAttempts");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Integer i(Map<String, ?> map) {
        return x0.i(map, "maxAttempts");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Long j(Map<String, ?> map) {
        return x0.l(map, "maxBackoff");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Integer k(Map<String, ?> map) {
        return x0.i(map, "maxRequestMessageBytes");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Integer l(Map<String, ?> map) {
        return x0.i(map, "maxResponseMessageBytes");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static List<Map<String, ?>> m(Map<String, ?> map) {
        return x0.f(map, "methodConfig");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static String n(Map<String, ?> map) {
        return x0.k(map, "method");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static List<Map<String, ?>> o(Map<String, ?> map) {
        return x0.f(map, "name");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Set<Status.Code> p(Map<String, ?> map) {
        Set<Status.Code> f10 = f(map, "nonFatalStatusCodes");
        if (f10 == null) {
            return Collections.unmodifiableSet(EnumSet.noneOf(Status.Code.class));
        }
        com.google.common.base.x.a(!f10.contains(Status.Code.OK), "%s must not contain OK", "nonFatalStatusCodes");
        return f10;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Long q(Map<String, ?> map) {
        return x0.l(map, "perAttemptRecvTimeout");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Map<String, ?> r(Map<String, ?> map) {
        return x0.j(map, "retryPolicy");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Set<Status.Code> s(Map<String, ?> map) {
        boolean z10;
        Set<Status.Code> f10 = f(map, "retryableStatusCodes");
        if (f10 != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        com.google.common.base.x.a(z10, "%s is required in retry policy", "retryableStatusCodes");
        com.google.common.base.x.a(true ^ f10.contains(Status.Code.OK), "%s must not contain OK", "retryableStatusCodes");
        return f10;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static String t(Map<String, ?> map) {
        return x0.k(map, "service");
    }

    private static Set<Status.Code> u(List<?> list) {
        Status.Code valueOf;
        boolean z10;
        EnumSet noneOf = EnumSet.noneOf(Status.Code.class);
        for (Object obj : list) {
            if (obj instanceof Double) {
                Double d10 = (Double) obj;
                int intValue = d10.intValue();
                boolean z11 = true;
                if (intValue == d10.doubleValue()) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                com.google.common.base.x.a(z10, "Status code %s is not integral", obj);
                valueOf = Status.h(intValue).m();
                if (valueOf.value() != d10.intValue()) {
                    z11 = false;
                }
                com.google.common.base.x.a(z11, "Status code %s is not valid", obj);
            } else if (obj instanceof String) {
                try {
                    valueOf = Status.Code.valueOf((String) obj);
                } catch (IllegalArgumentException e10) {
                    throw new VerifyException("Status code " + obj + " is not valid", e10);
                }
            } else {
                throw new VerifyException("Can not convert status code " + obj + " to Status.Code, because its type is " + obj.getClass());
            }
            noneOf.add(valueOf);
        }
        return Collections.unmodifiableSet(noneOf);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static s1.c0 v(Map<String, ?> map) {
        Map<String, ?> j10;
        boolean z10;
        if (map == null || (j10 = x0.j(map, "retryThrottling")) == null) {
            return null;
        }
        float floatValue = x0.h(j10, "maxTokens").floatValue();
        float floatValue2 = x0.h(j10, "tokenRatio").floatValue();
        boolean z11 = true;
        if (floatValue > 0.0f) {
            z10 = true;
        } else {
            z10 = false;
        }
        com.google.common.base.o.u(z10, "maxToken should be greater than zero");
        if (floatValue2 <= 0.0f) {
            z11 = false;
        }
        com.google.common.base.o.u(z11, "tokenRatio should be greater than zero");
        return new s1.c0(floatValue, floatValue2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Long w(Map<String, ?> map) {
        return x0.l(map, f4.f24321f);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Boolean x(Map<String, ?> map) {
        return x0.d(map, "waitForReady");
    }

    public static q0.c y(List<a> list, io.grpc.m0 m0Var) {
        ArrayList arrayList = new ArrayList();
        for (a aVar : list) {
            String a10 = aVar.a();
            io.grpc.l0 d10 = m0Var.d(a10);
            if (d10 == null) {
                arrayList.add(a10);
            } else {
                if (!arrayList.isEmpty()) {
                    Logger.getLogger(x1.class.getName()).log(Level.FINEST, "{0} specified by Service Config are not available", arrayList);
                }
                q0.c e10 = d10.e(aVar.b());
                if (e10.d() != null) {
                    return e10;
                }
                return q0.c.a(new b(d10, e10.c()));
            }
        }
        Status status = Status.f45241h;
        return q0.c.b(status.q("None of " + arrayList + " specified by Service Config are available."));
    }

    public static a z(Map<String, ?> map) {
        if (map.size() == 1) {
            String key = map.entrySet().iterator().next().getKey();
            return new a(key, x0.j(map, key));
        }
        throw new RuntimeException("There are " + map.size() + " fields in a LoadBalancingConfig object. Exactly one is expected. Config=" + map);
    }
}
