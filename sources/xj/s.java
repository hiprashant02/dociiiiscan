package xj;

import java.io.Serializable;
/* compiled from: LazyJVM.kt */
/* loaded from: classes5.dex */
final class s<T> implements j<T>, Serializable {

    /* renamed from: a  reason: collision with root package name */
    private jk.a<? extends T> f54864a;

    /* renamed from: b  reason: collision with root package name */
    private volatile Object f54865b;

    /* renamed from: c  reason: collision with root package name */
    private final Object f54866c;

    public s(jk.a<? extends T> initializer, Object obj) {
        kotlin.jvm.internal.r.g(initializer, "initializer");
        this.f54864a = initializer;
        this.f54865b = b0.f54833a;
        this.f54866c = obj == null ? this : obj;
    }

    @Override // xj.j
    public T getValue() {
        T t10;
        T t11 = (T) this.f54865b;
        b0 b0Var = b0.f54833a;
        if (t11 != b0Var) {
            return t11;
        }
        synchronized (this.f54866c) {
            t10 = (T) this.f54865b;
            if (t10 == b0Var) {
                jk.a<? extends T> aVar = this.f54864a;
                kotlin.jvm.internal.r.d(aVar);
                t10 = aVar.invoke();
                this.f54865b = t10;
                this.f54864a = null;
            }
        }
        return t10;
    }

    @Override // xj.j
    public boolean isInitialized() {
        if (this.f54865b != b0.f54833a) {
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

    public /* synthetic */ s(jk.a aVar, Object obj, int i10, kotlin.jvm.internal.j jVar) {
        this(aVar, (i10 & 2) != 0 ? null : obj);
    }
}
