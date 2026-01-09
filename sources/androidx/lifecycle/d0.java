package androidx.lifecycle;

import android.os.Bundle;
import java.util.Map;
import t1.b;
/* compiled from: SavedStateHandleSupport.kt */
/* loaded from: classes.dex */
public final class d0 implements b.c {

    /* renamed from: a  reason: collision with root package name */
    private final t1.b f5720a;

    /* renamed from: b  reason: collision with root package name */
    private boolean f5721b;

    /* renamed from: c  reason: collision with root package name */
    private Bundle f5722c;

    /* renamed from: d  reason: collision with root package name */
    private final xj.j f5723d;

    /* compiled from: SavedStateHandleSupport.kt */
    /* loaded from: classes.dex */
    static final class a extends kotlin.jvm.internal.s implements jk.a<e0> {

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ m0 f5724e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(m0 m0Var) {
            super(0);
            this.f5724e = m0Var;
        }

        @Override // jk.a
        /* renamed from: b */
        public final e0 invoke() {
            return c0.e(this.f5724e);
        }
    }

    public d0(t1.b savedStateRegistry, m0 viewModelStoreOwner) {
        xj.j a10;
        kotlin.jvm.internal.r.g(savedStateRegistry, "savedStateRegistry");
        kotlin.jvm.internal.r.g(viewModelStoreOwner, "viewModelStoreOwner");
        this.f5720a = savedStateRegistry;
        a10 = xj.l.a(new a(viewModelStoreOwner));
        this.f5723d = a10;
    }

    private final e0 b() {
        return (e0) this.f5723d.getValue();
    }

    public final Bundle a(String key) {
        Bundle bundle;
        kotlin.jvm.internal.r.g(key, "key");
        c();
        Bundle bundle2 = this.f5722c;
        if (bundle2 != null) {
            bundle = bundle2.getBundle(key);
        } else {
            bundle = null;
        }
        Bundle bundle3 = this.f5722c;
        if (bundle3 != null) {
            bundle3.remove(key);
        }
        Bundle bundle4 = this.f5722c;
        boolean z10 = false;
        if (bundle4 != null && bundle4.isEmpty()) {
            z10 = true;
        }
        if (z10) {
            this.f5722c = null;
        }
        return bundle;
    }

    public final void c() {
        if (!this.f5721b) {
            this.f5722c = this.f5720a.b("androidx.lifecycle.internal.SavedStateHandlesProvider");
            this.f5721b = true;
            b();
        }
    }

    @Override // t1.b.c
    public Bundle saveState() {
        Bundle bundle = new Bundle();
        Bundle bundle2 = this.f5722c;
        if (bundle2 != null) {
            bundle.putAll(bundle2);
        }
        for (Map.Entry<String, b0> entry : b().g().entrySet()) {
            String key = entry.getKey();
            Bundle saveState = entry.getValue().c().saveState();
            if (!kotlin.jvm.internal.r.b(saveState, Bundle.EMPTY)) {
                bundle.putBundle(key, saveState);
            }
        }
        this.f5721b = false;
        return bundle;
    }
}
