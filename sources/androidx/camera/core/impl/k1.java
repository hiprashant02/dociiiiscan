package androidx.camera.core.impl;

import java.util.concurrent.Executor;
/* compiled from: Observable.java */
/* loaded from: classes.dex */
public interface k1<T> {

    /* compiled from: Observable.java */
    /* loaded from: classes.dex */
    public interface a<T> {
        void a(T t10);

        void onError(Throwable th2);
    }

    void a(Executor executor, a<? super T> aVar);

    void b(a<? super T> aVar);
}
