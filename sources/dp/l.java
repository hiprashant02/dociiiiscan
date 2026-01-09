package dp;

import java.lang.reflect.Method;
import kotlin.KotlinNullPointerException;
import retrofit2.HttpException;
import xj.e0;
import xj.p;
/* compiled from: KotlinExtensions.kt */
/* loaded from: classes5.dex */
public final class l {

    /* compiled from: KotlinExtensions.kt */
    /* loaded from: classes5.dex */
    static final class a extends kotlin.jvm.internal.s implements jk.l<Throwable, e0> {

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ dp.b f41588e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(dp.b bVar) {
            super(1);
            this.f41588e = bVar;
        }

        public final void b(Throwable th2) {
            this.f41588e.cancel();
        }

        @Override // jk.l
        public /* bridge */ /* synthetic */ e0 invoke(Throwable th2) {
            b(th2);
            return e0.f54843a;
        }
    }

    /* compiled from: KotlinExtensions.kt */
    /* loaded from: classes5.dex */
    static final class b extends kotlin.jvm.internal.s implements jk.l<Throwable, e0> {

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ dp.b f41589e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(dp.b bVar) {
            super(1);
            this.f41589e = bVar;
        }

        public final void b(Throwable th2) {
            this.f41589e.cancel();
        }

        @Override // jk.l
        public /* bridge */ /* synthetic */ e0 invoke(Throwable th2) {
            b(th2);
            return e0.f54843a;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: KotlinExtensions.kt */
    /* loaded from: classes5.dex */
    public static final class c<T> implements dp.d<T> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ sk.m f41590a;

        c(sk.m mVar) {
            this.f41590a = mVar;
        }

        @Override // dp.d
        public void a(dp.b<T> call, x<T> response) {
            kotlin.jvm.internal.r.h(call, "call");
            kotlin.jvm.internal.r.h(response, "response");
            if (response.e()) {
                T a10 = response.a();
                if (a10 == null) {
                    Object tag = call.request().tag(k.class);
                    if (tag == null) {
                        kotlin.jvm.internal.r.r();
                    }
                    kotlin.jvm.internal.r.c(tag, "call.request().tag(Invocation::class.java)!!");
                    Method method = ((k) tag).a();
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("Response from ");
                    kotlin.jvm.internal.r.c(method, "method");
                    Class<?> declaringClass = method.getDeclaringClass();
                    kotlin.jvm.internal.r.c(declaringClass, "method.declaringClass");
                    sb2.append(declaringClass.getName());
                    sb2.append('.');
                    sb2.append(method.getName());
                    sb2.append(" was null but response body type was declared as non-null");
                    KotlinNullPointerException kotlinNullPointerException = new KotlinNullPointerException(sb2.toString());
                    sk.m mVar = this.f41590a;
                    p.a aVar = xj.p.f54856b;
                    mVar.resumeWith(xj.p.b(xj.q.a(kotlinNullPointerException)));
                    return;
                }
                this.f41590a.resumeWith(xj.p.b(a10));
                return;
            }
            sk.m mVar2 = this.f41590a;
            HttpException httpException = new HttpException(response);
            p.a aVar2 = xj.p.f54856b;
            mVar2.resumeWith(xj.p.b(xj.q.a(httpException)));
        }

        @Override // dp.d
        public void b(dp.b<T> call, Throwable t10) {
            kotlin.jvm.internal.r.h(call, "call");
            kotlin.jvm.internal.r.h(t10, "t");
            sk.m mVar = this.f41590a;
            p.a aVar = xj.p.f54856b;
            mVar.resumeWith(xj.p.b(xj.q.a(t10)));
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: KotlinExtensions.kt */
    /* loaded from: classes5.dex */
    public static final class d<T> implements dp.d<T> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ sk.m f41591a;

        d(sk.m mVar) {
            this.f41591a = mVar;
        }

        @Override // dp.d
        public void a(dp.b<T> call, x<T> response) {
            kotlin.jvm.internal.r.h(call, "call");
            kotlin.jvm.internal.r.h(response, "response");
            if (response.e()) {
                this.f41591a.resumeWith(xj.p.b(response.a()));
                return;
            }
            sk.m mVar = this.f41591a;
            HttpException httpException = new HttpException(response);
            p.a aVar = xj.p.f54856b;
            mVar.resumeWith(xj.p.b(xj.q.a(httpException)));
        }

        @Override // dp.d
        public void b(dp.b<T> call, Throwable t10) {
            kotlin.jvm.internal.r.h(call, "call");
            kotlin.jvm.internal.r.h(t10, "t");
            sk.m mVar = this.f41591a;
            p.a aVar = xj.p.f54856b;
            mVar.resumeWith(xj.p.b(xj.q.a(t10)));
        }
    }

    /* compiled from: KotlinExtensions.kt */
    /* loaded from: classes5.dex */
    static final class e extends kotlin.jvm.internal.s implements jk.l<Throwable, e0> {

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ dp.b f41592e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(dp.b bVar) {
            super(1);
            this.f41592e = bVar;
        }

        public final void b(Throwable th2) {
            this.f41592e.cancel();
        }

        @Override // jk.l
        public /* bridge */ /* synthetic */ e0 invoke(Throwable th2) {
            b(th2);
            return e0.f54843a;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: KotlinExtensions.kt */
    /* loaded from: classes5.dex */
    public static final class f<T> implements dp.d<T> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ sk.m f41593a;

        f(sk.m mVar) {
            this.f41593a = mVar;
        }

        @Override // dp.d
        public void a(dp.b<T> call, x<T> response) {
            kotlin.jvm.internal.r.h(call, "call");
            kotlin.jvm.internal.r.h(response, "response");
            this.f41593a.resumeWith(xj.p.b(response));
        }

        @Override // dp.d
        public void b(dp.b<T> call, Throwable t10) {
            kotlin.jvm.internal.r.h(call, "call");
            kotlin.jvm.internal.r.h(t10, "t");
            sk.m mVar = this.f41593a;
            p.a aVar = xj.p.f54856b;
            mVar.resumeWith(xj.p.b(xj.q.a(t10)));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: KotlinExtensions.kt */
    /* loaded from: classes5.dex */
    public static final class g implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ bk.e f41594a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Exception f41595b;

        g(bk.e eVar, Exception exc) {
            this.f41594a = eVar;
            this.f41595b = exc;
        }

        @Override // java.lang.Runnable
        public final void run() {
            bk.e c10;
            c10 = ck.b.c(this.f41594a);
            Exception exc = this.f41595b;
            p.a aVar = xj.p.f54856b;
            c10.resumeWith(xj.p.b(xj.q.a(exc)));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: KotlinExtensions.kt */
    @kotlin.coroutines.jvm.internal.f(c = "retrofit2.KotlinExtensions", f = "KotlinExtensions.kt", l = {113}, m = "suspendAndThrow")
    /* loaded from: classes5.dex */
    public static final class h extends kotlin.coroutines.jvm.internal.d {

        /* renamed from: f  reason: collision with root package name */
        /* synthetic */ Object f41596f;

        /* renamed from: g  reason: collision with root package name */
        int f41597g;

        /* renamed from: h  reason: collision with root package name */
        Object f41598h;

        h(bk.e eVar) {
            super(eVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f41596f = obj;
            this.f41597g |= Integer.MIN_VALUE;
            return l.d(null, this);
        }
    }

    public static final <T> Object a(dp.b<T> bVar, bk.e<? super T> eVar) {
        bk.e c10;
        Object f10;
        c10 = ck.b.c(eVar);
        sk.n nVar = new sk.n(c10, 1);
        nVar.l(new a(bVar));
        bVar.f(new c(nVar));
        Object v10 = nVar.v();
        f10 = ck.c.f();
        if (v10 == f10) {
            kotlin.coroutines.jvm.internal.h.c(eVar);
        }
        return v10;
    }

    public static final <T> Object b(dp.b<T> bVar, bk.e<? super T> eVar) {
        bk.e c10;
        Object f10;
        c10 = ck.b.c(eVar);
        sk.n nVar = new sk.n(c10, 1);
        nVar.l(new b(bVar));
        bVar.f(new d(nVar));
        Object v10 = nVar.v();
        f10 = ck.c.f();
        if (v10 == f10) {
            kotlin.coroutines.jvm.internal.h.c(eVar);
        }
        return v10;
    }

    public static final <T> Object c(dp.b<T> bVar, bk.e<? super x<T>> eVar) {
        bk.e c10;
        Object f10;
        c10 = ck.b.c(eVar);
        sk.n nVar = new sk.n(c10, 1);
        nVar.l(new e(bVar));
        bVar.f(new f(nVar));
        Object v10 = nVar.v();
        f10 = ck.c.f();
        if (v10 == f10) {
            kotlin.coroutines.jvm.internal.h.c(eVar);
        }
        return v10;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0023  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0035  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object d(java.lang.Exception r4, bk.e<?> r5) {
        /*
            boolean r0 = r5 instanceof dp.l.h
            if (r0 == 0) goto L13
            r0 = r5
            dp.l$h r0 = (dp.l.h) r0
            int r1 = r0.f41597g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f41597g = r1
            goto L18
        L13:
            dp.l$h r0 = new dp.l$h
            r0.<init>(r5)
        L18:
            java.lang.Object r5 = r0.f41596f
            java.lang.Object r1 = ck.a.f()
            int r2 = r0.f41597g
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            java.lang.Object r4 = r0.f41598h
            java.lang.Exception r4 = (java.lang.Exception) r4
            xj.q.b(r5)
            goto L5c
        L2d:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L35:
            xj.q.b(r5)
            r0.f41598h = r4
            r0.f41597g = r3
            sk.d0 r5 = sk.u0.a()
            bk.i r2 = r0.getContext()
            dp.l$g r3 = new dp.l$g
            r3.<init>(r0, r4)
            r5.s0(r2, r3)
            java.lang.Object r4 = ck.a.f()
            java.lang.Object r5 = ck.a.f()
            if (r4 != r5) goto L59
            kotlin.coroutines.jvm.internal.h.c(r0)
        L59:
            if (r4 != r1) goto L5c
            return r1
        L5c:
            xj.e0 r4 = xj.e0.f54843a
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: dp.l.d(java.lang.Exception, bk.e):java.lang.Object");
    }
}
