package com.cv.lufick.common.helper;

import android.app.Activity;
import com.cv.docscanner.R;
import com.cv.lufick.common.db.CVDatabaseHandler;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
/* compiled from: ProtectionHelper.java */
/* loaded from: classes2.dex */
public class m3 {

    /* renamed from: a  reason: collision with root package name */
    public static HashMap<Long, Boolean> f13518a = new HashMap<>();

    /* renamed from: b  reason: collision with root package name */
    public static HashMap<Long, a> f13519b;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ProtectionHelper.java */
    /* loaded from: classes2.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        long f13520a;

        /* renamed from: b  reason: collision with root package name */
        boolean f13521b;

        a() {
        }
    }

    public static Long a(long j10) {
        try {
            System.currentTimeMillis();
            if (!n6.e.f() || j10 == 0) {
                return null;
            }
            if (f13519b == null) {
                d();
            }
            a aVar = f13519b.get(Long.valueOf(j10));
            if (aVar == null) {
                return null;
            }
            if (aVar.f13521b) {
                return Long.valueOf(j10);
            }
            if (aVar.f13520a == 0) {
                return null;
            }
            while (aVar != null) {
                long j11 = aVar.f13520a;
                aVar = f13519b.get(Long.valueOf(j11));
                if (aVar != null && aVar.f13521b) {
                    return Long.valueOf(j11);
                }
                if (aVar != null && aVar.f13520a == 0) {
                    return null;
                }
            }
            return null;
        } catch (Exception e10) {
            o6.a.h(e10);
            return null;
        }
    }

    public static com.cv.lufick.common.model.e b(com.cv.lufick.common.model.e eVar) {
        if (eVar == null) {
            return null;
        }
        if (i(eVar)) {
            if (f(eVar.i())) {
                return null;
            }
            return eVar;
        } else if (eVar.o() == 0) {
            return null;
        } else {
            return b(CVDatabaseHandler.c2().F1(eVar.o()));
        }
    }

    public static void c() {
        f13518a.clear();
        n6.e.a();
    }

    public static synchronized void d() {
        synchronized (m3.class) {
            f13519b = new HashMap<>();
            Iterator<com.cv.lufick.common.model.e> it2 = CVDatabaseHandler.c2().T0(new n6.a(-1L, 0)).iterator();
            while (it2.hasNext()) {
                com.cv.lufick.common.model.e next = it2.next();
                a aVar = new a();
                aVar.f13520a = next.o();
                aVar.f13521b = next.e();
                f13519b.put(Long.valueOf(next.i()), aVar);
            }
        }
    }

    public static String e(q2 q2Var) {
        if (q2Var.e()) {
            if (n6.e.f()) {
                return q3.e(R.string.unlock_text);
            }
            return q3.e(R.string.lock);
        }
        return q3.e(R.string.lock);
    }

    public static boolean f(long j10) {
        if (f13518a.get(Long.valueOf(j10)) != null && f13518a.get(Long.valueOf(j10)).booleanValue()) {
            return true;
        }
        return false;
    }

    private static boolean g(com.cv.lufick.common.model.q qVar) {
        if (m(qVar)) {
            return true;
        }
        if (qVar.g() != 0 && b(CVDatabaseHandler.c2().F1(qVar.g())) != null) {
            return true;
        }
        return false;
    }

    public static boolean h(q2 q2Var) {
        if (q2Var == null) {
            return false;
        }
        if (m(q2Var)) {
            return true;
        }
        if (q2Var instanceof com.cv.lufick.common.model.p) {
            com.cv.lufick.common.model.q S1 = CVDatabaseHandler.c2().S1(((com.cv.lufick.common.model.p) q2Var).z());
            if (S1 == null) {
                return false;
            }
            return g(S1);
        } else if (q2Var instanceof com.cv.lufick.common.model.q) {
            return g((com.cv.lufick.common.model.q) q2Var);
        } else {
            if (!(q2Var instanceof com.cv.lufick.common.model.e) || b((com.cv.lufick.common.model.e) q2Var) == null) {
                return false;
            }
            return true;
        }
    }

    public static boolean i(q2 q2Var) {
        if (q2Var.e() && n6.e.f()) {
            return true;
        }
        return false;
    }

    public static boolean j(ArrayList<com.cv.lufick.common.model.q> arrayList) {
        Iterator<com.cv.lufick.common.model.q> it2 = arrayList.iterator();
        while (it2.hasNext()) {
            if (i(it2.next())) {
                return true;
            }
        }
        return false;
    }

    public static boolean k(ArrayList<? extends q2> arrayList) {
        Iterator<? extends q2> it2 = arrayList.iterator();
        while (it2.hasNext()) {
            q2 next = it2.next();
            if (n6.e.f() && h(next) && !f(next.a())) {
                return true;
            }
        }
        return false;
    }

    public static com.cv.lufick.common.model.e l(Activity activity, ArrayList<com.cv.lufick.common.model.q> arrayList) {
        com.cv.lufick.common.model.q qVar;
        Iterator<com.cv.lufick.common.model.q> it2 = arrayList.iterator();
        com.cv.lufick.common.model.e eVar = null;
        while (it2.hasNext()) {
            com.cv.lufick.common.model.q next = it2.next();
            if (next instanceof com.cv.lufick.common.model.p) {
                qVar = com.cv.lufick.common.model.q.p(activity, ((com.cv.lufick.common.model.p) next).z());
            } else {
                qVar = next;
            }
            eVar = b(g5.r0.j0(qVar));
            if (eVar != null) {
                break;
            }
        }
        return eVar;
    }

    private static boolean m(q2 q2Var) {
        if (q2Var.e() && n6.e.f()) {
            return true;
        }
        return false;
    }

    public static void n(ArrayList<? extends q2> arrayList) {
        Iterator<? extends q2> it2 = arrayList.iterator();
        while (it2.hasNext()) {
            f13518a.put(Long.valueOf(it2.next().a()), Boolean.TRUE);
        }
    }
}
