package androidx.lifecycle;

import androidx.lifecycle.Lifecycle;
/* compiled from: SavedStateHandleSupport.kt */
/* loaded from: classes.dex */
public final class SavedStateHandleAttacher implements i {

    /* renamed from: a  reason: collision with root package name */
    private final d0 f5692a;

    public SavedStateHandleAttacher(d0 provider) {
        kotlin.jvm.internal.r.g(provider, "provider");
        this.f5692a = provider;
    }

    @Override // androidx.lifecycle.i
    public void onStateChanged(l source, Lifecycle.Event event) {
        boolean z10;
        kotlin.jvm.internal.r.g(source, "source");
        kotlin.jvm.internal.r.g(event, "event");
        if (event == Lifecycle.Event.ON_CREATE) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            source.getLifecycle().d(this);
            this.f5692a.c();
            return;
        }
        throw new IllegalStateException(("Next event must be ON_CREATE, it was " + event).toString());
    }
}
