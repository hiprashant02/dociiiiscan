package androidx.recyclerview.widget;

import androidx.recyclerview.widget.h;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
/* compiled from: AsyncDifferConfig.java */
/* loaded from: classes.dex */
public final class c<T> {

    /* renamed from: a  reason: collision with root package name */
    private final Executor f6287a;

    /* renamed from: b  reason: collision with root package name */
    private final Executor f6288b;

    /* renamed from: c  reason: collision with root package name */
    private final h.f<T> f6289c;

    /* compiled from: AsyncDifferConfig.java */
    /* loaded from: classes.dex */
    public static final class a<T> {

        /* renamed from: d  reason: collision with root package name */
        private static final Object f6290d = new Object();

        /* renamed from: e  reason: collision with root package name */
        private static Executor f6291e;

        /* renamed from: a  reason: collision with root package name */
        private Executor f6292a;

        /* renamed from: b  reason: collision with root package name */
        private Executor f6293b;

        /* renamed from: c  reason: collision with root package name */
        private final h.f<T> f6294c;

        public a(h.f<T> fVar) {
            this.f6294c = fVar;
        }

        public c<T> a() {
            if (this.f6293b == null) {
                synchronized (f6290d) {
                    if (f6291e == null) {
                        f6291e = Executors.newFixedThreadPool(2);
                    }
                }
                this.f6293b = f6291e;
            }
            return new c<>(this.f6292a, this.f6293b, this.f6294c);
        }
    }

    c(Executor executor, Executor executor2, h.f<T> fVar) {
        this.f6287a = executor;
        this.f6288b = executor2;
        this.f6289c = fVar;
    }

    public Executor a() {
        return this.f6288b;
    }

    public h.f<T> b() {
        return this.f6289c;
    }

    public Executor c() {
        return this.f6287a;
    }
}
