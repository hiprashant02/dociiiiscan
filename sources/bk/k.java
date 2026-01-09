package bk;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.internal.r;
import xj.p;
/* compiled from: SafeContinuationJvm.kt */
/* loaded from: classes5.dex */
public final class k<T> implements e<T>, kotlin.coroutines.jvm.internal.e {

    /* renamed from: b  reason: collision with root package name */
    private static final a f7726b = new a(null);

    /* renamed from: c  reason: collision with root package name */
    private static final AtomicReferenceFieldUpdater<k<?>, Object> f7727c = AtomicReferenceFieldUpdater.newUpdater(k.class, Object.class, "result");

    /* renamed from: a  reason: collision with root package name */
    private final e<T> f7728a;
    private volatile Object result;

    /* compiled from: SafeContinuationJvm.kt */
    /* loaded from: classes5.dex */
    private static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.j jVar) {
            this();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public k(e<? super T> delegate, Object obj) {
        r.g(delegate, "delegate");
        this.f7728a = delegate;
        this.result = obj;
    }

    public final Object a() {
        Object f10;
        Object f11;
        Object f12;
        Object obj = this.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.UNDECIDED;
        if (obj == coroutineSingletons) {
            AtomicReferenceFieldUpdater<k<?>, Object> atomicReferenceFieldUpdater = f7727c;
            f11 = ck.c.f();
            if (androidx.concurrent.futures.b.a(atomicReferenceFieldUpdater, this, coroutineSingletons, f11)) {
                f12 = ck.c.f();
                return f12;
            }
            obj = this.result;
        }
        if (obj == CoroutineSingletons.RESUMED) {
            f10 = ck.c.f();
            return f10;
        } else if (!(obj instanceof p.b)) {
            return obj;
        } else {
            throw ((p.b) obj).f54858a;
        }
    }

    @Override // kotlin.coroutines.jvm.internal.e
    public kotlin.coroutines.jvm.internal.e getCallerFrame() {
        e<T> eVar = this.f7728a;
        if (eVar instanceof kotlin.coroutines.jvm.internal.e) {
            return (kotlin.coroutines.jvm.internal.e) eVar;
        }
        return null;
    }

    @Override // bk.e
    public i getContext() {
        return this.f7728a.getContext();
    }

    @Override // bk.e
    public void resumeWith(Object obj) {
        Object f10;
        Object f11;
        while (true) {
            Object obj2 = this.result;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.UNDECIDED;
            if (obj2 != coroutineSingletons) {
                f10 = ck.c.f();
                if (obj2 == f10) {
                    AtomicReferenceFieldUpdater<k<?>, Object> atomicReferenceFieldUpdater = f7727c;
                    f11 = ck.c.f();
                    if (androidx.concurrent.futures.b.a(atomicReferenceFieldUpdater, this, f11, CoroutineSingletons.RESUMED)) {
                        this.f7728a.resumeWith(obj);
                        return;
                    }
                } else {
                    throw new IllegalStateException("Already resumed");
                }
            } else if (androidx.concurrent.futures.b.a(f7727c, this, coroutineSingletons, obj)) {
                return;
            }
        }
    }

    public String toString() {
        return "SafeContinuation for " + this.f7728a;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public k(e<? super T> delegate) {
        this(delegate, CoroutineSingletons.UNDECIDED);
        r.g(delegate, "delegate");
    }
}
