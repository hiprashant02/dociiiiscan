package androidx.fragment.app;

import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Bundle;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.j0;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: FragmentViewLifecycleOwner.java */
/* loaded from: classes.dex */
public class j0 implements androidx.lifecycle.f, t1.d, androidx.lifecycle.m0 {

    /* renamed from: a  reason: collision with root package name */
    private final Fragment f5537a;

    /* renamed from: b  reason: collision with root package name */
    private final androidx.lifecycle.l0 f5538b;

    /* renamed from: c  reason: collision with root package name */
    private j0.b f5539c;

    /* renamed from: d  reason: collision with root package name */
    private androidx.lifecycle.n f5540d = null;

    /* renamed from: e  reason: collision with root package name */
    private t1.c f5541e = null;

    /* JADX INFO: Access modifiers changed from: package-private */
    public j0(Fragment fragment, androidx.lifecycle.l0 l0Var) {
        this.f5537a = fragment;
        this.f5538b = l0Var;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(Lifecycle.Event event) {
        this.f5540d.i(event);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void b() {
        if (this.f5540d == null) {
            this.f5540d = new androidx.lifecycle.n(this);
            t1.c a10 = t1.c.a(this);
            this.f5541e = a10;
            a10.c();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean c() {
        if (this.f5540d != null) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void d(Bundle bundle) {
        this.f5541e.d(bundle);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void e(Bundle bundle) {
        this.f5541e.e(bundle);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void f(Lifecycle.State state) {
        this.f5540d.o(state);
    }

    @Override // androidx.lifecycle.f
    public i1.a getDefaultViewModelCreationExtras() {
        Application application;
        Context applicationContext = this.f5537a.requireContext().getApplicationContext();
        while (true) {
            if (applicationContext instanceof ContextWrapper) {
                if (applicationContext instanceof Application) {
                    application = (Application) applicationContext;
                    break;
                }
                applicationContext = ((ContextWrapper) applicationContext).getBaseContext();
            } else {
                application = null;
                break;
            }
        }
        i1.d dVar = new i1.d();
        if (application != null) {
            dVar.c(j0.a.f5749h, application);
        }
        dVar.c(androidx.lifecycle.c0.f5716a, this.f5537a);
        dVar.c(androidx.lifecycle.c0.f5717b, this);
        if (this.f5537a.getArguments() != null) {
            dVar.c(androidx.lifecycle.c0.f5718c, this.f5537a.getArguments());
        }
        return dVar;
    }

    @Override // androidx.lifecycle.f
    public j0.b getDefaultViewModelProviderFactory() {
        Application application;
        j0.b defaultViewModelProviderFactory = this.f5537a.getDefaultViewModelProviderFactory();
        if (!defaultViewModelProviderFactory.equals(this.f5537a.mDefaultFactory)) {
            this.f5539c = defaultViewModelProviderFactory;
            return defaultViewModelProviderFactory;
        }
        if (this.f5539c == null) {
            Context applicationContext = this.f5537a.requireContext().getApplicationContext();
            while (true) {
                if (applicationContext instanceof ContextWrapper) {
                    if (applicationContext instanceof Application) {
                        application = (Application) applicationContext;
                        break;
                    }
                    applicationContext = ((ContextWrapper) applicationContext).getBaseContext();
                } else {
                    application = null;
                    break;
                }
            }
            Fragment fragment = this.f5537a;
            this.f5539c = new androidx.lifecycle.f0(application, fragment, fragment.getArguments());
        }
        return this.f5539c;
    }

    @Override // androidx.lifecycle.l
    public Lifecycle getLifecycle() {
        b();
        return this.f5540d;
    }

    @Override // t1.d
    public t1.b getSavedStateRegistry() {
        b();
        return this.f5541e.b();
    }

    @Override // androidx.lifecycle.m0
    public androidx.lifecycle.l0 getViewModelStore() {
        b();
        return this.f5538b;
    }
}
