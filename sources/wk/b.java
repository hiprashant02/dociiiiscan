package wk;

import java.util.concurrent.atomic.AtomicInteger;
import jk.p;
import jk.q;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.l;
import sk.g0;
import uk.r;
import xj.e0;
/* compiled from: Combine.kt */
/* loaded from: classes5.dex */
public final class b {

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Combine.kt */
    @f(c = "kotlinx.coroutines.flow.internal.CombineKt$combineInternal$2", f = "Combine.kt", l = {51, 73, 76}, m = "invokeSuspend")
    /* loaded from: classes5.dex */
    public static final class a extends l implements p<g0, bk.e<? super e0>, Object> {

        /* renamed from: f  reason: collision with root package name */
        Object f54371f;

        /* renamed from: g  reason: collision with root package name */
        Object f54372g;

        /* renamed from: h  reason: collision with root package name */
        int f54373h;

        /* renamed from: i  reason: collision with root package name */
        int f54374i;

        /* renamed from: j  reason: collision with root package name */
        int f54375j;

        /* renamed from: k  reason: collision with root package name */
        private /* synthetic */ Object f54376k;

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ vk.d<T>[] f54377l;

        /* renamed from: m  reason: collision with root package name */
        final /* synthetic */ jk.a<T[]> f54378m;

        /* renamed from: n  reason: collision with root package name */
        final /* synthetic */ q<vk.e<? super R>, T[], bk.e<? super e0>, Object> f54379n;

        /* renamed from: o  reason: collision with root package name */
        final /* synthetic */ vk.e<R> f54380o;

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: Combine.kt */
        @f(c = "kotlinx.coroutines.flow.internal.CombineKt$combineInternal$2$1", f = "Combine.kt", l = {28}, m = "invokeSuspend")
        /* renamed from: wk.b$a$a  reason: collision with other inner class name */
        /* loaded from: classes5.dex */
        public static final class C0740a extends l implements p<g0, bk.e<? super e0>, Object> {

            /* renamed from: f  reason: collision with root package name */
            int f54381f;

            /* renamed from: g  reason: collision with root package name */
            final /* synthetic */ vk.d<T>[] f54382g;

            /* renamed from: h  reason: collision with root package name */
            final /* synthetic */ int f54383h;

            /* renamed from: i  reason: collision with root package name */
            final /* synthetic */ AtomicInteger f54384i;

            /* renamed from: j  reason: collision with root package name */
            final /* synthetic */ uk.c<yj.e0<Object>> f54385j;

            /* JADX INFO: Access modifiers changed from: package-private */
            /* compiled from: Combine.kt */
            /* renamed from: wk.b$a$a$a  reason: collision with other inner class name */
            /* loaded from: classes5.dex */
            public static final class C0741a<T> implements vk.e {

                /* renamed from: a  reason: collision with root package name */
                final /* synthetic */ uk.c<yj.e0<Object>> f54386a;

                /* renamed from: b  reason: collision with root package name */
                final /* synthetic */ int f54387b;

                /* JADX INFO: Access modifiers changed from: package-private */
                /* compiled from: Combine.kt */
                @f(c = "kotlinx.coroutines.flow.internal.CombineKt$combineInternal$2$1$1", f = "Combine.kt", l = {29, 30}, m = "emit")
                /* renamed from: wk.b$a$a$a$a  reason: collision with other inner class name */
                /* loaded from: classes5.dex */
                public static final class C0742a extends kotlin.coroutines.jvm.internal.d {

                    /* renamed from: f  reason: collision with root package name */
                    /* synthetic */ Object f54388f;

                    /* renamed from: g  reason: collision with root package name */
                    final /* synthetic */ C0741a<T> f54389g;

                    /* renamed from: h  reason: collision with root package name */
                    int f54390h;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    C0742a(C0741a<? super T> c0741a, bk.e<? super C0742a> eVar) {
                        super(eVar);
                        this.f54389g = c0741a;
                    }

                    @Override // kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.f54388f = obj;
                        this.f54390h |= Integer.MIN_VALUE;
                        return this.f54389g.b(null, this);
                    }
                }

                C0741a(uk.c<yj.e0<Object>> cVar, int i10) {
                    this.f54386a = cVar;
                    this.f54387b = i10;
                }

                /* JADX WARN: Removed duplicated region for block: B:10:0x0024  */
                /* JADX WARN: Removed duplicated region for block: B:16:0x0038  */
                /* JADX WARN: Removed duplicated region for block: B:21:0x0055 A[RETURN] */
                @Override // vk.e
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object b(T r7, bk.e<? super xj.e0> r8) {
                    /*
                        r6 = this;
                        boolean r0 = r8 instanceof wk.b.a.C0740a.C0741a.C0742a
                        if (r0 == 0) goto L13
                        r0 = r8
                        wk.b$a$a$a$a r0 = (wk.b.a.C0740a.C0741a.C0742a) r0
                        int r1 = r0.f54390h
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.f54390h = r1
                        goto L18
                    L13:
                        wk.b$a$a$a$a r0 = new wk.b$a$a$a$a
                        r0.<init>(r6, r8)
                    L18:
                        java.lang.Object r8 = r0.f54388f
                        java.lang.Object r1 = ck.a.f()
                        int r2 = r0.f54390h
                        r3 = 2
                        r4 = 1
                        if (r2 == 0) goto L38
                        if (r2 == r4) goto L34
                        if (r2 != r3) goto L2c
                        xj.q.b(r8)
                        goto L56
                    L2c:
                        java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                        java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                        r7.<init>(r8)
                        throw r7
                    L34:
                        xj.q.b(r8)
                        goto L4d
                    L38:
                        xj.q.b(r8)
                        uk.c<yj.e0<java.lang.Object>> r8 = r6.f54386a
                        yj.e0 r2 = new yj.e0
                        int r5 = r6.f54387b
                        r2.<init>(r5, r7)
                        r0.f54390h = r4
                        java.lang.Object r7 = r8.a(r2, r0)
                        if (r7 != r1) goto L4d
                        return r1
                    L4d:
                        r0.f54390h = r3
                        java.lang.Object r7 = sk.p2.a(r0)
                        if (r7 != r1) goto L56
                        return r1
                    L56:
                        xj.e0 r7 = xj.e0.f54843a
                        return r7
                    */
                    throw new UnsupportedOperationException("Method not decompiled: wk.b.a.C0740a.C0741a.b(java.lang.Object, bk.e):java.lang.Object");
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            C0740a(vk.d<? extends T>[] dVarArr, int i10, AtomicInteger atomicInteger, uk.c<yj.e0<Object>> cVar, bk.e<? super C0740a> eVar) {
                super(2, eVar);
                this.f54382g = dVarArr;
                this.f54383h = i10;
                this.f54384i = atomicInteger;
                this.f54385j = cVar;
            }

            @Override // jk.p
            /* renamed from: b */
            public final Object invoke(g0 g0Var, bk.e<? super e0> eVar) {
                return ((C0740a) create(g0Var, eVar)).invokeSuspend(e0.f54843a);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final bk.e<e0> create(Object obj, bk.e<?> eVar) {
                return new C0740a(this.f54382g, this.f54383h, this.f54384i, this.f54385j, eVar);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                Object f10;
                AtomicInteger atomicInteger;
                f10 = ck.c.f();
                int i10 = this.f54381f;
                try {
                    if (i10 != 0) {
                        if (i10 == 1) {
                            xj.q.b(obj);
                        } else {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                    } else {
                        xj.q.b(obj);
                        vk.d[] dVarArr = this.f54382g;
                        int i11 = this.f54383h;
                        vk.d dVar = dVarArr[i11];
                        C0741a c0741a = new C0741a(this.f54385j, i11);
                        this.f54381f = 1;
                        if (dVar.a(c0741a, this) == f10) {
                            return f10;
                        }
                    }
                    if (atomicInteger.decrementAndGet() == 0) {
                        r.a.a(this.f54385j, null, 1, null);
                    }
                    return e0.f54843a;
                } finally {
                    if (this.f54384i.decrementAndGet() == 0) {
                        r.a.a(this.f54385j, null, 1, null);
                    }
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        a(vk.d<? extends T>[] dVarArr, jk.a<T[]> aVar, q<? super vk.e<? super R>, ? super T[], ? super bk.e<? super e0>, ? extends Object> qVar, vk.e<? super R> eVar, bk.e<? super a> eVar2) {
            super(2, eVar2);
            this.f54377l = dVarArr;
            this.f54378m = aVar;
            this.f54379n = qVar;
            this.f54380o = eVar;
        }

        @Override // jk.p
        /* renamed from: b */
        public final Object invoke(g0 g0Var, bk.e<? super e0> eVar) {
            return ((a) create(g0Var, eVar)).invokeSuspend(e0.f54843a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final bk.e<e0> create(Object obj, bk.e<?> eVar) {
            a aVar = new a(this.f54377l, this.f54378m, this.f54379n, this.f54380o, eVar);
            aVar.f54376k = obj;
            return aVar;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:26:0x00e3  */
        /* JADX WARN: Removed duplicated region for block: B:28:0x00e6 A[LOOP:0: B:28:0x00e6->B:34:0x0109, LOOP_START, PHI: r6 r10 
          PHI: (r6v6 int) = (r6v5 int), (r6v7 int) binds: [B:25:0x00e1, B:34:0x0109] A[DONT_GENERATE, DONT_INLINE]
          PHI: (r10v8 yj.e0) = (r10v7 yj.e0), (r10v21 yj.e0) binds: [B:25:0x00e1, B:34:0x0109] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Type inference failed for: r15v0, types: [vk.d[], vk.d<T>[]] */
        /* JADX WARN: Type inference failed for: r2v12, types: [int] */
        /* JADX WARN: Type inference failed for: r2v7, types: [int] */
        /* JADX WARN: Type inference failed for: r2v9, types: [int] */
        /* JADX WARN: Type inference failed for: r6v0, types: [vk.d<T>[]] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:41:0x012e -> B:20:0x00c3). Please submit an issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:47:0x0161 -> B:45:0x015d). Please submit an issue!!! */
        @Override // kotlin.coroutines.jvm.internal.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r23) {
            /*
                Method dump skipped, instructions count: 357
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: wk.b.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public static final <R, T> Object a(vk.e<? super R> eVar, vk.d<? extends T>[] dVarArr, jk.a<T[]> aVar, q<? super vk.e<? super R>, ? super T[], ? super bk.e<? super e0>, ? extends Object> qVar, bk.e<? super e0> eVar2) {
        Object f10;
        Object a10 = d.a(new a(dVarArr, aVar, qVar, eVar, null), eVar2);
        f10 = ck.c.f();
        if (a10 == f10) {
            return a10;
        }
        return e0.f54843a;
    }
}
