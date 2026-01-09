package xj;

import java.io.Serializable;
/* compiled from: Lazy.kt */
/* loaded from: classes5.dex */
public final class f0<T> implements j<T>, Serializable {

    /* renamed from: a  reason: collision with root package name */
    private jk.a<? extends T> f54844a;

    /* renamed from: b  reason: collision with root package name */
    private Object f54845b;

    public f0(jk.a<? extends T> initializer) {
        kotlin.jvm.internal.r.g(initializer, "initializer");
        this.f54844a = initializer;
        this.f54845b = b0.f54833a;
    }

    @Override // xj.j
    public T getValue() {
        if (this.f54845b == b0.f54833a) {
            jk.a<? extends T> aVar = this.f54844a;
            kotlin.jvm.internal.r.d(aVar);
            this.f54845b = aVar.invoke();
            this.f54844a = null;
        }
        return (T) this.f54845b;
    }

    @Override // xj.j
    public boolean isInitialized() {
        if (this.f54845b != b0.f54833a) {
            return true;
        }
        return false;
    }

    public String toString() {
        if (isInitialized()) {
            return String.valueOf(getValue());
        }
        return "Lazy value not initialized yet.";
    }
}
