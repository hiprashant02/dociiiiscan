package androidx.lifecycle;

import android.os.Bundle;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.j0;
import i1.a;
import t1.b;
/* compiled from: SavedStateHandleSupport.kt */
/* loaded from: classes.dex */
public final class c0 {

    /* renamed from: a  reason: collision with root package name */
    public static final a.b<t1.d> f5716a = new b();

    /* renamed from: b  reason: collision with root package name */
    public static final a.b<m0> f5717b = new c();

    /* renamed from: c  reason: collision with root package name */
    public static final a.b<Bundle> f5718c = new a();

    /* compiled from: SavedStateHandleSupport.kt */
    /* loaded from: classes.dex */
    public static final class a implements a.b<Bundle> {
        a() {
        }
    }

    /* compiled from: SavedStateHandleSupport.kt */
    /* loaded from: classes.dex */
    public static final class b implements a.b<t1.d> {
        b() {
        }
    }

    /* compiled from: SavedStateHandleSupport.kt */
    /* loaded from: classes.dex */
    public static final class c implements a.b<m0> {
        c() {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SavedStateHandleSupport.kt */
    /* loaded from: classes.dex */
    public static final class d extends kotlin.jvm.internal.s implements jk.l<i1.a, e0> {

        /* renamed from: e  reason: collision with root package name */
        public static final d f5719e = new d();

        d() {
            super(1);
        }

        @Override // jk.l
        /* renamed from: a */
        public final e0 invoke(i1.a initializer) {
            kotlin.jvm.internal.r.g(initializer, "$this$initializer");
            return new e0();
        }
    }

    public static final b0 a(i1.a aVar) {
        kotlin.jvm.internal.r.g(aVar, "<this>");
        t1.d dVar = (t1.d) aVar.a(f5716a);
        if (dVar != null) {
            m0 m0Var = (m0) aVar.a(f5717b);
            if (m0Var != null) {
                Bundle bundle = (Bundle) aVar.a(f5718c);
                String str = (String) aVar.a(j0.c.f5756d);
                if (str != null) {
                    return b(dVar, m0Var, str, bundle);
                }
                throw new IllegalArgumentException("CreationExtras must have a value by `VIEW_MODEL_KEY`");
            }
            throw new IllegalArgumentException("CreationExtras must have a value by `VIEW_MODEL_STORE_OWNER_KEY`");
        }
        throw new IllegalArgumentException("CreationExtras must have a value by `SAVED_STATE_REGISTRY_OWNER_KEY`");
    }

    private static final b0 b(t1.d dVar, m0 m0Var, String str, Bundle bundle) {
        d0 d10 = d(dVar);
        e0 e10 = e(m0Var);
        b0 b0Var = e10.g().get(str);
        if (b0Var == null) {
            b0 a10 = b0.f5709f.a(d10.a(str), bundle);
            e10.g().put(str, a10);
            return a10;
        }
        return b0Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final <T extends t1.d & m0> void c(T t10) {
        boolean z10;
        kotlin.jvm.internal.r.g(t10, "<this>");
        Lifecycle.State b10 = t10.getLifecycle().b();
        if (b10 != Lifecycle.State.INITIALIZED && b10 != Lifecycle.State.CREATED) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (z10) {
            if (t10.getSavedStateRegistry().c("androidx.lifecycle.internal.SavedStateHandlesProvider") == null) {
                d0 d0Var = new d0(t10.getSavedStateRegistry(), t10);
                t10.getSavedStateRegistry().h("androidx.lifecycle.internal.SavedStateHandlesProvider", d0Var);
                t10.getLifecycle().a(new SavedStateHandleAttacher(d0Var));
                return;
            }
            return;
        }
        throw new IllegalArgumentException("Failed requirement.".toString());
    }

    public static final d0 d(t1.d dVar) {
        d0 d0Var;
        kotlin.jvm.internal.r.g(dVar, "<this>");
        b.c c10 = dVar.getSavedStateRegistry().c("androidx.lifecycle.internal.SavedStateHandlesProvider");
        if (c10 instanceof d0) {
            d0Var = (d0) c10;
        } else {
            d0Var = null;
        }
        if (d0Var != null) {
            return d0Var;
        }
        throw new IllegalStateException("enableSavedStateHandles() wasn't called prior to createSavedStateHandle() call");
    }

    public static final e0 e(m0 m0Var) {
        kotlin.jvm.internal.r.g(m0Var, "<this>");
        i1.c cVar = new i1.c();
        cVar.a(kotlin.jvm.internal.g0.b(e0.class), d.f5719e);
        return (e0) new j0(m0Var, cVar.b()).b("androidx.lifecycle.internal.SavedStateHandlesVM", e0.class);
    }
}
