package t1;

import android.os.Bundle;
import androidx.lifecycle.Lifecycle;
import androidx.savedstate.Recreator;
import kotlin.jvm.internal.j;
import kotlin.jvm.internal.r;
/* compiled from: SavedStateRegistryController.kt */
/* loaded from: classes.dex */
public final class c {

    /* renamed from: d  reason: collision with root package name */
    public static final a f52783d = new a(null);

    /* renamed from: a  reason: collision with root package name */
    private final d f52784a;

    /* renamed from: b  reason: collision with root package name */
    private final b f52785b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f52786c;

    /* compiled from: SavedStateRegistryController.kt */
    /* loaded from: classes.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(j jVar) {
            this();
        }

        public final c a(d owner) {
            r.g(owner, "owner");
            return new c(owner, null);
        }
    }

    public /* synthetic */ c(d dVar, j jVar) {
        this(dVar);
    }

    public static final c a(d dVar) {
        return f52783d.a(dVar);
    }

    public final b b() {
        return this.f52785b;
    }

    public final void c() {
        boolean z10;
        Lifecycle lifecycle = this.f52784a.getLifecycle();
        r.f(lifecycle, "owner.lifecycle");
        if (lifecycle.b() == Lifecycle.State.INITIALIZED) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            lifecycle.a(new Recreator(this.f52784a));
            this.f52785b.e(lifecycle);
            this.f52786c = true;
            return;
        }
        throw new IllegalStateException("Restarter must be created only during owner's initialization stage".toString());
    }

    public final void d(Bundle bundle) {
        if (!this.f52786c) {
            c();
        }
        Lifecycle lifecycle = this.f52784a.getLifecycle();
        r.f(lifecycle, "owner.lifecycle");
        if (!lifecycle.b().isAtLeast(Lifecycle.State.STARTED)) {
            this.f52785b.f(bundle);
            return;
        }
        throw new IllegalStateException(("performRestore cannot be called when owner is " + lifecycle.b()).toString());
    }

    public final void e(Bundle outBundle) {
        r.g(outBundle, "outBundle");
        this.f52785b.g(outBundle);
    }

    private c(d dVar) {
        this.f52784a = dVar;
        this.f52785b = new b();
    }
}
