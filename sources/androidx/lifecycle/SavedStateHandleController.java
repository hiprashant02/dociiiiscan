package androidx.lifecycle;

import androidx.lifecycle.Lifecycle;
/* compiled from: SavedStateHandleController.kt */
/* loaded from: classes.dex */
public final class SavedStateHandleController implements i {

    /* renamed from: a  reason: collision with root package name */
    private final String f5693a;

    /* renamed from: b  reason: collision with root package name */
    private final b0 f5694b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f5695c;

    public SavedStateHandleController(String key, b0 handle) {
        kotlin.jvm.internal.r.g(key, "key");
        kotlin.jvm.internal.r.g(handle, "handle");
        this.f5693a = key;
        this.f5694b = handle;
    }

    public final void b(t1.b registry, Lifecycle lifecycle) {
        kotlin.jvm.internal.r.g(registry, "registry");
        kotlin.jvm.internal.r.g(lifecycle, "lifecycle");
        if (!this.f5695c) {
            this.f5695c = true;
            lifecycle.a(this);
            registry.h(this.f5693a, this.f5694b.c());
            return;
        }
        throw new IllegalStateException("Already attached to lifecycleOwner".toString());
    }

    public final b0 c() {
        return this.f5694b;
    }

    public final boolean e() {
        return this.f5695c;
    }

    @Override // androidx.lifecycle.i
    public void onStateChanged(l source, Lifecycle.Event event) {
        kotlin.jvm.internal.r.g(source, "source");
        kotlin.jvm.internal.r.g(event, "event");
        if (event == Lifecycle.Event.ON_DESTROY) {
            this.f5695c = false;
            source.getLifecycle().d(this);
        }
    }
}
