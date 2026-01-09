package io.grpc;

import io.grpc.internal.l1;
import io.grpc.w0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
/* compiled from: LoadBalancerRegistry.java */
/* loaded from: classes5.dex */
public final class m0 {

    /* renamed from: d  reason: collision with root package name */
    private static m0 f46277d;

    /* renamed from: a  reason: collision with root package name */
    private final LinkedHashSet<l0> f46279a = new LinkedHashSet<>();

    /* renamed from: b  reason: collision with root package name */
    private final LinkedHashMap<String, l0> f46280b = new LinkedHashMap<>();

    /* renamed from: c  reason: collision with root package name */
    private static final Logger f46276c = Logger.getLogger(m0.class.getName());

    /* renamed from: e  reason: collision with root package name */
    private static final Iterable<Class<?>> f46278e = c();

    /* compiled from: LoadBalancerRegistry.java */
    /* loaded from: classes5.dex */
    private static final class a implements w0.b<l0> {
        a() {
        }

        @Override // io.grpc.w0.b
        /* renamed from: c */
        public int b(l0 l0Var) {
            return l0Var.c();
        }

        @Override // io.grpc.w0.b
        /* renamed from: d */
        public boolean a(l0 l0Var) {
            return l0Var.d();
        }
    }

    private synchronized void a(l0 l0Var) {
        com.google.common.base.o.e(l0Var.d(), "isAvailable() returned false");
        this.f46279a.add(l0Var);
    }

    public static synchronized m0 b() {
        m0 m0Var;
        synchronized (m0.class) {
            if (f46277d == null) {
                List<l0> e10 = w0.e(l0.class, f46278e, l0.class.getClassLoader(), new a());
                f46277d = new m0();
                for (l0 l0Var : e10) {
                    Logger logger = f46276c;
                    logger.fine("Service loader found " + l0Var);
                    if (l0Var.d()) {
                        f46277d.a(l0Var);
                    }
                }
                f46277d.e();
            }
            m0Var = f46277d;
        }
        return m0Var;
    }

    static List<Class<?>> c() {
        ArrayList arrayList = new ArrayList();
        try {
            int i10 = l1.f45827b;
            arrayList.add(l1.class);
        } catch (ClassNotFoundException e10) {
            f46276c.log(Level.WARNING, "Unable to find pick-first LoadBalancer", (Throwable) e10);
        }
        try {
            int i11 = pj.b.f50341b;
            arrayList.add(pj.b.class);
        } catch (ClassNotFoundException e11) {
            f46276c.log(Level.FINE, "Unable to find round-robin LoadBalancer", (Throwable) e11);
        }
        return Collections.unmodifiableList(arrayList);
    }

    private synchronized void e() {
        this.f46280b.clear();
        Iterator<l0> it2 = this.f46279a.iterator();
        while (it2.hasNext()) {
            l0 next = it2.next();
            String b10 = next.b();
            l0 l0Var = this.f46280b.get(b10);
            if (l0Var == null || l0Var.c() < next.c()) {
                this.f46280b.put(b10, next);
            }
        }
    }

    public synchronized l0 d(String str) {
        return this.f46280b.get(com.google.common.base.o.o(str, "policy"));
    }
}
