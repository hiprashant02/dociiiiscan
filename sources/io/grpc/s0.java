package io.grpc;

import io.grpc.q0;
import io.grpc.w0;
import java.net.URI;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;
/* compiled from: NameResolverRegistry.java */
/* loaded from: classes5.dex */
public final class s0 {

    /* renamed from: e  reason: collision with root package name */
    private static final Logger f46550e = Logger.getLogger(s0.class.getName());

    /* renamed from: f  reason: collision with root package name */
    private static s0 f46551f;

    /* renamed from: a  reason: collision with root package name */
    private final q0.d f46552a = new b();

    /* renamed from: b  reason: collision with root package name */
    private String f46553b = "unknown";

    /* renamed from: c  reason: collision with root package name */
    private final LinkedHashSet<r0> f46554c = new LinkedHashSet<>();

    /* renamed from: d  reason: collision with root package name */
    private com.google.common.collect.k<String, r0> f46555d = com.google.common.collect.k.j();

    /* compiled from: NameResolverRegistry.java */
    /* loaded from: classes5.dex */
    private final class b extends q0.d {
        private b() {
        }

        @Override // io.grpc.q0.d
        public String a() {
            String str;
            synchronized (s0.this) {
                str = s0.this.f46553b;
            }
            return str;
        }

        @Override // io.grpc.q0.d
        public q0 b(URI uri, q0.b bVar) {
            r0 r0Var = s0.this.f().get(uri.getScheme());
            if (r0Var == null) {
                return null;
            }
            return r0Var.b(uri, bVar);
        }
    }

    /* compiled from: NameResolverRegistry.java */
    /* loaded from: classes5.dex */
    private static final class c implements w0.b<r0> {
        private c() {
        }

        @Override // io.grpc.w0.b
        /* renamed from: c */
        public int b(r0 r0Var) {
            return r0Var.e();
        }

        @Override // io.grpc.w0.b
        /* renamed from: d */
        public boolean a(r0 r0Var) {
            return r0Var.d();
        }
    }

    private synchronized void b(r0 r0Var) {
        com.google.common.base.o.e(r0Var.d(), "isAvailable() returned false");
        this.f46554c.add(r0Var);
    }

    public static synchronized s0 d() {
        s0 s0Var;
        synchronized (s0.class) {
            if (f46551f == null) {
                List<r0> e10 = w0.e(r0.class, e(), r0.class.getClassLoader(), new c());
                if (e10.isEmpty()) {
                    f46550e.warning("No NameResolverProviders found via ServiceLoader, including for DNS. This is probably due to a broken build. If using ProGuard, check your configuration");
                }
                f46551f = new s0();
                for (r0 r0Var : e10) {
                    Logger logger = f46550e;
                    logger.fine("Service loader found " + r0Var);
                    if (r0Var.d()) {
                        f46551f.b(r0Var);
                    }
                }
                f46551f.g();
            }
            s0Var = f46551f;
        }
        return s0Var;
    }

    static List<Class<?>> e() {
        ArrayList arrayList = new ArrayList();
        try {
            arrayList.add(io.grpc.internal.b0.class);
        } catch (ClassNotFoundException e10) {
            f46550e.log(Level.FINE, "Unable to find DNS NameResolver", (Throwable) e10);
        }
        return Collections.unmodifiableList(arrayList);
    }

    private synchronized void g() {
        HashMap hashMap = new HashMap();
        String str = "unknown";
        Iterator<r0> it2 = this.f46554c.iterator();
        int i10 = Integer.MIN_VALUE;
        while (it2.hasNext()) {
            r0 next = it2.next();
            String c10 = next.c();
            r0 r0Var = (r0) hashMap.get(c10);
            if (r0Var == null || r0Var.e() < next.e()) {
                hashMap.put(c10, next);
            }
            if (i10 < next.e()) {
                i10 = next.e();
                str = next.c();
            }
        }
        this.f46555d = com.google.common.collect.k.b(hashMap);
        this.f46553b = str;
    }

    public q0.d c() {
        return this.f46552a;
    }

    synchronized Map<String, r0> f() {
        return this.f46555d;
    }
}
