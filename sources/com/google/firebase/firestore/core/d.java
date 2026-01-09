package com.google.firebase.firestore.core;

import android.app.Activity;
import android.app.Fragment;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
/* compiled from: ActivityScope.java */
/* loaded from: classes2.dex */
public class d {

    /* compiled from: ActivityScope.java */
    /* loaded from: classes2.dex */
    public static class b {

        /* renamed from: a */
        private final List<Runnable> f18690a;

        private b() {
            this.f18690a = new ArrayList();
        }

        synchronized void a(Runnable runnable) {
            this.f18690a.add(runnable);
        }

        void b() {
            for (Runnable runnable : this.f18690a) {
                if (runnable != null) {
                    runnable.run();
                }
            }
        }
    }

    /* compiled from: ActivityScope.java */
    /* loaded from: classes2.dex */
    public static class c extends Fragment {

        /* renamed from: a */
        b f18691a = new b();

        @Override // android.app.Fragment
        public void onStop() {
            b bVar;
            super.onStop();
            synchronized (this.f18691a) {
                bVar = this.f18691a;
                this.f18691a = new b();
            }
            bVar.b();
        }
    }

    /* compiled from: ActivityScope.java */
    /* renamed from: com.google.firebase.firestore.core.d$d */
    /* loaded from: classes2.dex */
    public static class C0360d extends androidx.fragment.app.Fragment {

        /* renamed from: a */
        b f18692a = new b();

        @Override // androidx.fragment.app.Fragment
        public void onStop() {
            b bVar;
            super.onStop();
            synchronized (this.f18692a) {
                bVar = this.f18692a;
                this.f18692a = new b();
            }
            bVar.b();
        }
    }

    public static com.google.firebase.firestore.l c(Activity activity, com.google.firebase.firestore.l lVar) {
        if (activity != null) {
            if (activity instanceof androidx.fragment.app.j) {
                Objects.requireNonNull(lVar);
                h((androidx.fragment.app.j) activity, new com.google.firebase.firestore.core.a(lVar));
            } else {
                Objects.requireNonNull(lVar);
                g(activity, new com.google.firebase.firestore.core.a(lVar));
            }
        }
        return lVar;
    }

    private static <T> T d(Class<T> cls, Object obj, String str) {
        if (obj == null) {
            return null;
        }
        try {
            return cls.cast(obj);
        } catch (ClassCastException unused) {
            throw new IllegalStateException("Fragment with tag '" + str + "' is a " + obj.getClass().getName() + " but should be a " + cls.getName());
        }
    }

    public static /* synthetic */ void e(Activity activity, Runnable runnable) {
        c cVar = (c) d(c.class, activity.getFragmentManager().findFragmentByTag("FirestoreOnStopObserverFragment"), "FirestoreOnStopObserverFragment");
        if (cVar == null || cVar.isRemoving()) {
            cVar = new c();
            activity.getFragmentManager().beginTransaction().add(cVar, "FirestoreOnStopObserverFragment").commitAllowingStateLoss();
            activity.getFragmentManager().executePendingTransactions();
        }
        cVar.f18691a.a(runnable);
    }

    public static /* synthetic */ void f(androidx.fragment.app.j jVar, Runnable runnable) {
        C0360d c0360d = (C0360d) d(C0360d.class, jVar.getSupportFragmentManager().k0("FirestoreOnStopObserverSupportFragment"), "FirestoreOnStopObserverSupportFragment");
        if (c0360d == null || c0360d.isRemoving()) {
            c0360d = new C0360d();
            jVar.getSupportFragmentManager().q().e(c0360d, "FirestoreOnStopObserverSupportFragment").j();
            jVar.getSupportFragmentManager().g0();
        }
        c0360d.f18692a.a(runnable);
    }

    private static void g(Activity activity, Runnable runnable) {
        xc.b.d(!(activity instanceof androidx.fragment.app.j), "onActivityStopCallOnce must be called with a *non*-FragmentActivity Activity.", new Object[0]);
        activity.runOnUiThread(new com.google.firebase.firestore.core.b(activity, runnable));
    }

    private static void h(androidx.fragment.app.j jVar, Runnable runnable) {
        jVar.runOnUiThread(new com.google.firebase.firestore.core.c(jVar, runnable));
    }
}
