package vk;

import jk.p;
import kotlin.jvm.internal.f0;
import xj.e0;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: Distinct.kt */
/* loaded from: classes5.dex */
public final class c<T> implements d<T> {

    /* renamed from: a  reason: collision with root package name */
    private final d<T> f53940a;

    /* renamed from: b  reason: collision with root package name */
    public final jk.l<T, Object> f53941b;

    /* renamed from: c  reason: collision with root package name */
    public final p<Object, Object, Boolean> f53942c;

    /* compiled from: Distinct.kt */
    /* loaded from: classes5.dex */
    static final class a<T> implements e {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ c<T> f53943a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ f0<Object> f53944b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ e<T> f53945c;

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: Distinct.kt */
        @kotlin.coroutines.jvm.internal.f(c = "kotlinx.coroutines.flow.DistinctFlowImpl$collect$2", f = "Distinct.kt", l = {73}, m = "emit")
        /* renamed from: vk.c$a$a  reason: collision with other inner class name */
        /* loaded from: classes5.dex */
        public static final class C0731a extends kotlin.coroutines.jvm.internal.d {

            /* renamed from: f  reason: collision with root package name */
            /* synthetic */ Object f53946f;

            /* renamed from: g  reason: collision with root package name */
            final /* synthetic */ a<T> f53947g;

            /* renamed from: h  reason: collision with root package name */
            int f53948h;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            C0731a(a<? super T> aVar, bk.e<? super C0731a> eVar) {
                super(eVar);
                this.f53947g = aVar;
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                this.f53946f = obj;
                this.f53948h |= Integer.MIN_VALUE;
                return this.f53947g.b(null, this);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        a(c<T> cVar, f0<Object> f0Var, e<? super T> eVar) {
            this.f53943a = cVar;
            this.f53944b = f0Var;
            this.f53945c = eVar;
        }

        /* JADX WARN: Removed duplicated region for block: B:10:0x0023  */
        /* JADX WARN: Removed duplicated region for block: B:14:0x0031  */
        @Override // vk.e
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object b(T r6, bk.e<? super xj.e0> r7) {
            /*
                r5 = this;
                boolean r0 = r7 instanceof vk.c.a.C0731a
                if (r0 == 0) goto L13
                r0 = r7
                vk.c$a$a r0 = (vk.c.a.C0731a) r0
                int r1 = r0.f53948h
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.f53948h = r1
                goto L18
            L13:
                vk.c$a$a r0 = new vk.c$a$a
                r0.<init>(r5, r7)
            L18:
                java.lang.Object r7 = r0.f53946f
                java.lang.Object r1 = ck.a.f()
                int r2 = r0.f53948h
                r3 = 1
                if (r2 == 0) goto L31
                if (r2 != r3) goto L29
                xj.q.b(r7)
                goto L67
            L29:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L31:
                xj.q.b(r7)
                vk.c<T> r7 = r5.f53943a
                jk.l<T, java.lang.Object> r7 = r7.f53941b
                java.lang.Object r7 = r7.invoke(r6)
                kotlin.jvm.internal.f0<java.lang.Object> r2 = r5.f53944b
                T r2 = r2.f48048a
                xk.g0 r4 = wk.e.f54391a
                if (r2 == r4) goto L58
                vk.c<T> r4 = r5.f53943a
                jk.p<java.lang.Object, java.lang.Object, java.lang.Boolean> r4 = r4.f53942c
                java.lang.Object r2 = r4.invoke(r2, r7)
                java.lang.Boolean r2 = (java.lang.Boolean) r2
                boolean r2 = r2.booleanValue()
                if (r2 != 0) goto L55
                goto L58
            L55:
                xj.e0 r6 = xj.e0.f54843a
                return r6
            L58:
                kotlin.jvm.internal.f0<java.lang.Object> r2 = r5.f53944b
                r2.f48048a = r7
                vk.e<T> r7 = r5.f53945c
                r0.f53948h = r3
                java.lang.Object r6 = r7.b(r6, r0)
                if (r6 != r1) goto L67
                return r1
            L67:
                xj.e0 r6 = xj.e0.f54843a
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: vk.c.a.b(java.lang.Object, bk.e):java.lang.Object");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public c(d<? extends T> dVar, jk.l<? super T, ? extends Object> lVar, p<Object, Object, Boolean> pVar) {
        this.f53940a = dVar;
        this.f53941b = lVar;
        this.f53942c = pVar;
    }

    @Override // vk.d
    public Object a(e<? super T> eVar, bk.e<? super e0> eVar2) {
        Object f10;
        f0 f0Var = new f0();
        f0Var.f48048a = (T) wk.e.f54391a;
        Object a10 = this.f53940a.a(new a(this, f0Var, eVar), eVar2);
        f10 = ck.c.f();
        if (a10 == f10) {
            return a10;
        }
        return e0.f54843a;
    }
}
