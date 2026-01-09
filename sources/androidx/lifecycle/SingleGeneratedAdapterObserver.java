package androidx.lifecycle;

import androidx.lifecycle.Lifecycle;
/* compiled from: SingleGeneratedAdapterObserver.kt */
/* loaded from: classes.dex */
public final class SingleGeneratedAdapterObserver implements i {

    /* renamed from: a  reason: collision with root package name */
    private final e f5696a;

    public SingleGeneratedAdapterObserver(e generatedAdapter) {
        kotlin.jvm.internal.r.g(generatedAdapter, "generatedAdapter");
        this.f5696a = generatedAdapter;
    }

    @Override // androidx.lifecycle.i
    public void onStateChanged(l source, Lifecycle.Event event) {
        kotlin.jvm.internal.r.g(source, "source");
        kotlin.jvm.internal.r.g(event, "event");
        this.f5696a.a(source, event, false, null);
        this.f5696a.a(source, event, true, null);
    }
}
