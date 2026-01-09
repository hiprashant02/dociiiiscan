package androidx.fragment.app;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.w;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: FragmentLifecycleCallbacksDispatcher.java */
/* loaded from: classes.dex */
public class q {

    /* renamed from: a  reason: collision with root package name */
    private final CopyOnWriteArrayList<a> f5561a = new CopyOnWriteArrayList<>();

    /* renamed from: b  reason: collision with root package name */
    private final w f5562b;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: FragmentLifecycleCallbacksDispatcher.java */
    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        final w.k f5563a;

        /* renamed from: b  reason: collision with root package name */
        final boolean f5564b;

        a(w.k kVar, boolean z10) {
            this.f5563a = kVar;
            this.f5564b = z10;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public q(w wVar) {
        this.f5562b = wVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(Fragment fragment, Bundle bundle, boolean z10) {
        Fragment A0 = this.f5562b.A0();
        if (A0 != null) {
            A0.getParentFragmentManager().z0().a(fragment, bundle, true);
        }
        Iterator<a> it2 = this.f5561a.iterator();
        while (it2.hasNext()) {
            a next = it2.next();
            if (!z10 || next.f5564b) {
                next.f5563a.a(this.f5562b, fragment, bundle);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void b(Fragment fragment, boolean z10) {
        Context f10 = this.f5562b.x0().f();
        Fragment A0 = this.f5562b.A0();
        if (A0 != null) {
            A0.getParentFragmentManager().z0().b(fragment, true);
        }
        Iterator<a> it2 = this.f5561a.iterator();
        while (it2.hasNext()) {
            a next = it2.next();
            if (!z10 || next.f5564b) {
                next.f5563a.b(this.f5562b, fragment, f10);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void c(Fragment fragment, Bundle bundle, boolean z10) {
        Fragment A0 = this.f5562b.A0();
        if (A0 != null) {
            A0.getParentFragmentManager().z0().c(fragment, bundle, true);
        }
        Iterator<a> it2 = this.f5561a.iterator();
        while (it2.hasNext()) {
            a next = it2.next();
            if (!z10 || next.f5564b) {
                next.f5563a.c(this.f5562b, fragment, bundle);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void d(Fragment fragment, boolean z10) {
        Fragment A0 = this.f5562b.A0();
        if (A0 != null) {
            A0.getParentFragmentManager().z0().d(fragment, true);
        }
        Iterator<a> it2 = this.f5561a.iterator();
        while (it2.hasNext()) {
            a next = it2.next();
            if (!z10 || next.f5564b) {
                next.f5563a.d(this.f5562b, fragment);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void e(Fragment fragment, boolean z10) {
        Fragment A0 = this.f5562b.A0();
        if (A0 != null) {
            A0.getParentFragmentManager().z0().e(fragment, true);
        }
        Iterator<a> it2 = this.f5561a.iterator();
        while (it2.hasNext()) {
            a next = it2.next();
            if (!z10 || next.f5564b) {
                next.f5563a.e(this.f5562b, fragment);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void f(Fragment fragment, boolean z10) {
        Fragment A0 = this.f5562b.A0();
        if (A0 != null) {
            A0.getParentFragmentManager().z0().f(fragment, true);
        }
        Iterator<a> it2 = this.f5561a.iterator();
        while (it2.hasNext()) {
            a next = it2.next();
            if (!z10 || next.f5564b) {
                next.f5563a.f(this.f5562b, fragment);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void g(Fragment fragment, boolean z10) {
        Context f10 = this.f5562b.x0().f();
        Fragment A0 = this.f5562b.A0();
        if (A0 != null) {
            A0.getParentFragmentManager().z0().g(fragment, true);
        }
        Iterator<a> it2 = this.f5561a.iterator();
        while (it2.hasNext()) {
            a next = it2.next();
            if (!z10 || next.f5564b) {
                next.f5563a.g(this.f5562b, fragment, f10);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void h(Fragment fragment, Bundle bundle, boolean z10) {
        Fragment A0 = this.f5562b.A0();
        if (A0 != null) {
            A0.getParentFragmentManager().z0().h(fragment, bundle, true);
        }
        Iterator<a> it2 = this.f5561a.iterator();
        while (it2.hasNext()) {
            a next = it2.next();
            if (!z10 || next.f5564b) {
                next.f5563a.h(this.f5562b, fragment, bundle);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void i(Fragment fragment, boolean z10) {
        Fragment A0 = this.f5562b.A0();
        if (A0 != null) {
            A0.getParentFragmentManager().z0().i(fragment, true);
        }
        Iterator<a> it2 = this.f5561a.iterator();
        while (it2.hasNext()) {
            a next = it2.next();
            if (!z10 || next.f5564b) {
                next.f5563a.i(this.f5562b, fragment);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void j(Fragment fragment, Bundle bundle, boolean z10) {
        Fragment A0 = this.f5562b.A0();
        if (A0 != null) {
            A0.getParentFragmentManager().z0().j(fragment, bundle, true);
        }
        Iterator<a> it2 = this.f5561a.iterator();
        while (it2.hasNext()) {
            a next = it2.next();
            if (!z10 || next.f5564b) {
                next.f5563a.j(this.f5562b, fragment, bundle);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void k(Fragment fragment, boolean z10) {
        Fragment A0 = this.f5562b.A0();
        if (A0 != null) {
            A0.getParentFragmentManager().z0().k(fragment, true);
        }
        Iterator<a> it2 = this.f5561a.iterator();
        while (it2.hasNext()) {
            a next = it2.next();
            if (!z10 || next.f5564b) {
                next.f5563a.k(this.f5562b, fragment);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void l(Fragment fragment, boolean z10) {
        Fragment A0 = this.f5562b.A0();
        if (A0 != null) {
            A0.getParentFragmentManager().z0().l(fragment, true);
        }
        Iterator<a> it2 = this.f5561a.iterator();
        while (it2.hasNext()) {
            a next = it2.next();
            if (!z10 || next.f5564b) {
                next.f5563a.l(this.f5562b, fragment);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void m(Fragment fragment, View view, Bundle bundle, boolean z10) {
        Fragment A0 = this.f5562b.A0();
        if (A0 != null) {
            A0.getParentFragmentManager().z0().m(fragment, view, bundle, true);
        }
        Iterator<a> it2 = this.f5561a.iterator();
        while (it2.hasNext()) {
            a next = it2.next();
            if (!z10 || next.f5564b) {
                next.f5563a.m(this.f5562b, fragment, view, bundle);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void n(Fragment fragment, boolean z10) {
        Fragment A0 = this.f5562b.A0();
        if (A0 != null) {
            A0.getParentFragmentManager().z0().n(fragment, true);
        }
        Iterator<a> it2 = this.f5561a.iterator();
        while (it2.hasNext()) {
            a next = it2.next();
            if (!z10 || next.f5564b) {
                next.f5563a.n(this.f5562b, fragment);
            }
        }
    }

    public void o(w.k kVar, boolean z10) {
        this.f5561a.add(new a(kVar, z10));
    }

    public void p(w.k kVar) {
        synchronized (this.f5561a) {
            int size = this.f5561a.size();
            int i10 = 0;
            while (true) {
                if (i10 >= size) {
                    break;
                } else if (this.f5561a.get(i10).f5563a == kVar) {
                    this.f5561a.remove(i10);
                    break;
                } else {
                    i10++;
                }
            }
        }
    }
}
