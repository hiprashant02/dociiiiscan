package dp;

import dp.c;
import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.concurrent.CompletableFuture;
import retrofit2.HttpException;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: CompletableFutureCallAdapterFactory.java */
/* loaded from: classes5.dex */
public final class e extends c.a {

    /* renamed from: a  reason: collision with root package name */
    static final c.a f41557a = new e();

    /* compiled from: CompletableFutureCallAdapterFactory.java */
    /* loaded from: classes5.dex */
    private static final class a<R> implements dp.c<R, CompletableFuture<R>> {

        /* renamed from: a  reason: collision with root package name */
        private final Type f41558a;

        /* JADX INFO: Access modifiers changed from: private */
        /* compiled from: CompletableFutureCallAdapterFactory.java */
        /* renamed from: dp.e$a$a  reason: collision with other inner class name */
        /* loaded from: classes5.dex */
        public class C0507a implements d<R> {

            /* renamed from: a  reason: collision with root package name */
            private final CompletableFuture<R> f41559a;

            public C0507a(CompletableFuture<R> completableFuture) {
                this.f41559a = completableFuture;
            }

            @Override // dp.d
            public void a(dp.b<R> bVar, x<R> xVar) {
                if (xVar.e()) {
                    this.f41559a.complete(xVar.a());
                } else {
                    this.f41559a.completeExceptionally(new HttpException(xVar));
                }
            }

            @Override // dp.d
            public void b(dp.b<R> bVar, Throwable th2) {
                this.f41559a.completeExceptionally(th2);
            }
        }

        a(Type type) {
            this.f41558a = type;
        }

        @Override // dp.c
        public Type a() {
            return this.f41558a;
        }

        @Override // dp.c
        /* renamed from: c */
        public CompletableFuture<R> b(dp.b<R> bVar) {
            b bVar2 = new b(bVar);
            bVar.f(new C0507a(bVar2));
            return bVar2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: CompletableFutureCallAdapterFactory.java */
    /* loaded from: classes5.dex */
    public static final class b<T> extends CompletableFuture<T> {

        /* renamed from: a  reason: collision with root package name */
        private final dp.b<?> f41561a;

        b(dp.b<?> bVar) {
            this.f41561a = bVar;
        }

        @Override // java.util.concurrent.CompletableFuture, java.util.concurrent.Future
        public boolean cancel(boolean z10) {
            if (z10) {
                this.f41561a.cancel();
            }
            return super.cancel(z10);
        }
    }

    /* compiled from: CompletableFutureCallAdapterFactory.java */
    /* loaded from: classes5.dex */
    private static final class c<R> implements dp.c<R, CompletableFuture<x<R>>> {

        /* renamed from: a  reason: collision with root package name */
        private final Type f41562a;

        /* JADX INFO: Access modifiers changed from: private */
        /* compiled from: CompletableFutureCallAdapterFactory.java */
        /* loaded from: classes5.dex */
        public class a implements d<R> {

            /* renamed from: a  reason: collision with root package name */
            private final CompletableFuture<x<R>> f41563a;

            public a(CompletableFuture<x<R>> completableFuture) {
                this.f41563a = completableFuture;
            }

            @Override // dp.d
            public void a(dp.b<R> bVar, x<R> xVar) {
                this.f41563a.complete(xVar);
            }

            @Override // dp.d
            public void b(dp.b<R> bVar, Throwable th2) {
                this.f41563a.completeExceptionally(th2);
            }
        }

        c(Type type) {
            this.f41562a = type;
        }

        @Override // dp.c
        public Type a() {
            return this.f41562a;
        }

        @Override // dp.c
        /* renamed from: c */
        public CompletableFuture<x<R>> b(dp.b<R> bVar) {
            b bVar2 = new b(bVar);
            bVar.f(new a(bVar2));
            return bVar2;
        }
    }

    e() {
    }

    @Override // dp.c.a
    public dp.c<?, ?> a(Type type, Annotation[] annotationArr, y yVar) {
        if (c.a.c(type) != CompletableFuture.class) {
            return null;
        }
        if (type instanceof ParameterizedType) {
            Type b10 = c.a.b(0, (ParameterizedType) type);
            if (c.a.c(b10) != x.class) {
                return new a(b10);
            }
            if (b10 instanceof ParameterizedType) {
                return new c(c.a.b(0, (ParameterizedType) b10));
            }
            throw new IllegalStateException("Response must be parameterized as Response<Foo> or Response<? extends Foo>");
        }
        throw new IllegalStateException("CompletableFuture return type must be parameterized as CompletableFuture<Foo> or CompletableFuture<? extends Foo>");
    }
}
