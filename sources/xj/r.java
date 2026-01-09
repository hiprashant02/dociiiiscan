package xj;

import java.io.Serializable;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
/* compiled from: LazyJVM.kt */
/* loaded from: classes5.dex */
final class r<T> implements j<T>, Serializable {

    /* renamed from: d  reason: collision with root package name */
    public static final a f54859d = new a(null);

    /* renamed from: e  reason: collision with root package name */
    private static final AtomicReferenceFieldUpdater<r<?>, Object> f54860e = AtomicReferenceFieldUpdater.newUpdater(r.class, Object.class, "b");

    /* renamed from: a  reason: collision with root package name */
    private volatile jk.a<? extends T> f54861a;

    /* renamed from: b  reason: collision with root package name */
    private volatile Object f54862b;

    /* renamed from: c  reason: collision with root package name */
    private final Object f54863c;

    /* compiled from: LazyJVM.kt */
    /* loaded from: classes5.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.j jVar) {
            this();
        }
    }

    public r(jk.a<? extends T> initializer) {
        kotlin.jvm.internal.r.g(initializer, "initializer");
        this.f54861a = initializer;
        b0 b0Var = b0.f54833a;
        this.f54862b = b0Var;
        this.f54863c = b0Var;
    }

    @Override // xj.j
    public T getValue() {
        T t10 = (T) this.f54862b;
        b0 b0Var = b0.f54833a;
        if (t10 != b0Var) {
            return t10;
        }
        jk.a<? extends T> aVar = this.f54861a;
        if (aVar != null) {
            T invoke = aVar.invoke();
            if (androidx.concurrent.futures.b.a(f54860e, this, b0Var, invoke)) {
                this.f54861a = null;
                return invoke;
            }
        }
        return (T) this.f54862b;
    }

    @Override // xj.j
    public boolean isInitialized() {
        if (this.f54862b != b0.f54833a) {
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
