package dp;

import dp.c;
import java.io.IOException;
import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Objects;
import java.util.concurrent.Executor;
import okhttp3.Request;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: DefaultCallAdapterFactory.java */
/* loaded from: classes5.dex */
public final class g extends c.a {

    /* renamed from: a */
    private final Executor f41565a;

    /* compiled from: DefaultCallAdapterFactory.java */
    /* loaded from: classes5.dex */
    class a implements c<Object, dp.b<?>> {

        /* renamed from: a */
        final /* synthetic */ Type f41566a;

        /* renamed from: b */
        final /* synthetic */ Executor f41567b;

        a(Type type, Executor executor) {
            g.this = r1;
            this.f41566a = type;
            this.f41567b = executor;
        }

        @Override // dp.c
        public Type a() {
            return this.f41566a;
        }

        @Override // dp.c
        /* renamed from: c */
        public dp.b<Object> b(dp.b<Object> bVar) {
            Executor executor = this.f41567b;
            if (executor != null) {
                return new b(executor, bVar);
            }
            return bVar;
        }
    }

    /* compiled from: DefaultCallAdapterFactory.java */
    /* loaded from: classes5.dex */
    public static final class b<T> implements dp.b<T> {

        /* renamed from: a */
        final Executor f41569a;

        /* renamed from: b */
        final dp.b<T> f41570b;

        /* compiled from: DefaultCallAdapterFactory.java */
        /* loaded from: classes5.dex */
        public class a implements d<T> {

            /* renamed from: a */
            final /* synthetic */ d f41571a;

            a(d dVar) {
                b.this = r1;
                this.f41571a = dVar;
            }

            public /* synthetic */ void e(d dVar, Throwable th2) {
                dVar.b(b.this, th2);
            }

            public /* synthetic */ void f(d dVar, x xVar) {
                if (b.this.f41570b.isCanceled()) {
                    dVar.b(b.this, new IOException("Canceled"));
                } else {
                    dVar.a(b.this, xVar);
                }
            }

            @Override // dp.d
            public void a(dp.b<T> bVar, x<T> xVar) {
                b.this.f41569a.execute(new h(this, this.f41571a, xVar));
            }

            @Override // dp.d
            public void b(dp.b<T> bVar, Throwable th2) {
                b.this.f41569a.execute(new i(this, this.f41571a, th2));
            }
        }

        b(Executor executor, dp.b<T> bVar) {
            this.f41569a = executor;
            this.f41570b = bVar;
        }

        @Override // dp.b
        public void cancel() {
            this.f41570b.cancel();
        }

        @Override // dp.b
        public x<T> execute() {
            return this.f41570b.execute();
        }

        @Override // dp.b
        public void f(d<T> dVar) {
            Objects.requireNonNull(dVar, "callback == null");
            this.f41570b.f(new a(dVar));
        }

        @Override // dp.b
        public boolean isCanceled() {
            return this.f41570b.isCanceled();
        }

        @Override // dp.b
        public Request request() {
            return this.f41570b.request();
        }

        @Override // dp.b
        /* renamed from: clone */
        public dp.b<T> m107clone() {
            return new b(this.f41569a, this.f41570b.clone());
        }
    }

    public g(Executor executor) {
        this.f41565a = executor;
    }

    @Override // dp.c.a
    public c<?, ?> a(Type type, Annotation[] annotationArr, y yVar) {
        Executor executor = null;
        if (c.a.c(type) != dp.b.class) {
            return null;
        }
        if (type instanceof ParameterizedType) {
            Type g10 = c0.g(0, (ParameterizedType) type);
            if (!c0.l(annotationArr, a0.class)) {
                executor = this.f41565a;
            }
            return new a(g10, executor);
        }
        throw new IllegalArgumentException("Call return type must be parameterized as Call<Foo> or Call<? extends Foo>");
    }
}
