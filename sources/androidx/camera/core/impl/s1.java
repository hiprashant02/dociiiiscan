package androidx.camera.core.impl;

import androidx.camera.core.impl.k1;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
/* compiled from: QuirkSettingsHolder.java */
/* loaded from: classes.dex */
public final class s1 {

    /* renamed from: b  reason: collision with root package name */
    public static final r1 f3039b = r1.b();

    /* renamed from: c  reason: collision with root package name */
    private static final s1 f3040c = new s1();

    /* renamed from: a  reason: collision with root package name */
    private final i1<r1> f3041a = i1.h(f3039b);

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: QuirkSettingsHolder.java */
    /* loaded from: classes.dex */
    public static class a<T> implements k1.a<T> {

        /* renamed from: a  reason: collision with root package name */
        private final androidx.core.util.a<T> f3042a;

        a(androidx.core.util.a<T> aVar) {
            this.f3042a = aVar;
        }

        @Override // androidx.camera.core.impl.k1.a
        public void a(T t10) {
            this.f3042a.accept(t10);
        }

        @Override // androidx.camera.core.impl.k1.a
        public void onError(Throwable th2) {
            androidx.camera.core.n1.d("ObserverToConsumerAdapter", "Unexpected error in Observable", th2);
        }
    }

    public static s1 b() {
        return f3040c;
    }

    public r1 a() {
        try {
            return this.f3041a.c().get();
        } catch (InterruptedException | ExecutionException e10) {
            throw new AssertionError("Unexpected error in QuirkSettings StateObservable", e10);
        }
    }

    public void c(Executor executor, androidx.core.util.a<r1> aVar) {
        this.f3041a.a(executor, new a(aVar));
    }

    public void d(r1 r1Var) {
        this.f3041a.g(r1Var);
    }
}
