package xk;

import java.util.Iterator;
import java.util.List;
import java.util.ServiceLoader;
import sk.z1;
/* compiled from: MainDispatchers.kt */
/* loaded from: classes5.dex */
public final class v {

    /* renamed from: a  reason: collision with root package name */
    public static final v f54945a;

    /* renamed from: b  reason: collision with root package name */
    private static final boolean f54946b;

    /* renamed from: c  reason: collision with root package name */
    public static final z1 f54947c;

    static {
        v vVar = new v();
        f54945a = vVar;
        f54946b = h0.f("kotlinx.coroutines.fast.service.loader", true);
        f54947c = vVar.a();
    }

    private v() {
    }

    private final z1 a() {
        qk.d c10;
        List<u> k10;
        Object next;
        z1 e10;
        try {
            if (!f54946b) {
                c10 = qk.j.c(ServiceLoader.load(u.class, u.class.getClassLoader()).iterator());
                k10 = qk.l.k(c10);
            } else {
                k10 = k.f54906a.c();
            }
            Iterator<T> it2 = k10.iterator();
            if (!it2.hasNext()) {
                next = null;
            } else {
                next = it2.next();
                if (it2.hasNext()) {
                    int c11 = ((u) next).c();
                    do {
                        Object next2 = it2.next();
                        int c12 = ((u) next2).c();
                        if (c11 < c12) {
                            next = next2;
                            c11 = c12;
                        }
                    } while (it2.hasNext());
                }
            }
            u uVar = (u) next;
            if (uVar == null || (e10 = w.e(uVar, k10)) == null) {
                return w.b(null, null, 3, null);
            }
            return e10;
        } catch (Throwable th2) {
            return w.b(th2, null, 2, null);
        }
    }
}
