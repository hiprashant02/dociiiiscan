package androidx.lifecycle;

import androidx.lifecycle.Lifecycle;
/* compiled from: CompositeGeneratedAdaptersObserver.kt */
/* loaded from: classes.dex */
public final class CompositeGeneratedAdaptersObserver implements i {

    /* renamed from: a  reason: collision with root package name */
    private final e[] f5641a;

    public CompositeGeneratedAdaptersObserver(e[] generatedAdapters) {
        kotlin.jvm.internal.r.g(generatedAdapters, "generatedAdapters");
        this.f5641a = generatedAdapters;
    }

    @Override // androidx.lifecycle.i
    public void onStateChanged(l source, Lifecycle.Event event) {
        kotlin.jvm.internal.r.g(source, "source");
        kotlin.jvm.internal.r.g(event, "event");
        s sVar = new s();
        for (e eVar : this.f5641a) {
            eVar.a(source, event, false, sVar);
        }
        for (e eVar2 : this.f5641a) {
            eVar2.a(source, event, true, sVar);
        }
    }
}
