package xk;

import bk.i;
import sk.i2;
/* compiled from: ThreadContext.kt */
/* loaded from: classes5.dex */
public final class k0 {

    /* renamed from: a  reason: collision with root package name */
    public static final g0 f54907a = new g0("NO_THREAD_ELEMENTS");

    /* renamed from: b  reason: collision with root package name */
    private static final jk.p<Object, i.b, Object> f54908b = a.f54911e;

    /* renamed from: c  reason: collision with root package name */
    private static final jk.p<i2<?>, i.b, i2<?>> f54909c = b.f54912e;

    /* renamed from: d  reason: collision with root package name */
    private static final jk.p<o0, i.b, o0> f54910d = c.f54913e;

    /* compiled from: ThreadContext.kt */
    /* loaded from: classes5.dex */
    static final class a extends kotlin.jvm.internal.s implements jk.p<Object, i.b, Object> {

        /* renamed from: e  reason: collision with root package name */
        public static final a f54911e = new a();

        a() {
            super(2);
        }

        @Override // jk.p
        /* renamed from: a */
        public final Object invoke(Object obj, i.b bVar) {
            Integer num;
            int i10;
            if (bVar instanceof i2) {
                if (obj instanceof Integer) {
                    num = (Integer) obj;
                } else {
                    num = null;
                }
                if (num != null) {
                    i10 = num.intValue();
                } else {
                    i10 = 1;
                }
                if (i10 != 0) {
                    return Integer.valueOf(i10 + 1);
                }
                return bVar;
            }
            return obj;
        }
    }

    /* compiled from: ThreadContext.kt */
    /* loaded from: classes5.dex */
    static final class b extends kotlin.jvm.internal.s implements jk.p<i2<?>, i.b, i2<?>> {

        /* renamed from: e  reason: collision with root package name */
        public static final b f54912e = new b();

        b() {
            super(2);
        }

        @Override // jk.p
        /* renamed from: a */
        public final i2<?> invoke(i2<?> i2Var, i.b bVar) {
            if (i2Var != null) {
                return i2Var;
            }
            if (bVar instanceof i2) {
                return (i2) bVar;
            }
            return null;
        }
    }

    /* compiled from: ThreadContext.kt */
    /* loaded from: classes5.dex */
    static final class c extends kotlin.jvm.internal.s implements jk.p<o0, i.b, o0> {

        /* renamed from: e  reason: collision with root package name */
        public static final c f54913e = new c();

        c() {
            super(2);
        }

        @Override // jk.p
        /* renamed from: a */
        public final o0 invoke(o0 o0Var, i.b bVar) {
            if (bVar instanceof i2) {
                i2<?> i2Var = (i2) bVar;
                o0Var.a(i2Var, i2Var.i0(o0Var.f54925a));
            }
            return o0Var;
        }
    }

    public static final void a(bk.i iVar, Object obj) {
        if (obj == f54907a) {
            return;
        }
        if (obj instanceof o0) {
            ((o0) obj).b(iVar);
            return;
        }
        Object t10 = iVar.t(null, f54909c);
        kotlin.jvm.internal.r.e(t10, "null cannot be cast to non-null type kotlinx.coroutines.ThreadContextElement<kotlin.Any?>");
        ((i2) t10).v(iVar, obj);
    }

    public static final Object b(bk.i iVar) {
        Object t10 = iVar.t(0, f54908b);
        kotlin.jvm.internal.r.d(t10);
        return t10;
    }

    public static final Object c(bk.i iVar, Object obj) {
        if (obj == null) {
            obj = b(iVar);
        }
        if (obj == 0) {
            return f54907a;
        }
        if (obj instanceof Integer) {
            return iVar.t(new o0(iVar, ((Number) obj).intValue()), f54910d);
        }
        kotlin.jvm.internal.r.e(obj, "null cannot be cast to non-null type kotlinx.coroutines.ThreadContextElement<kotlin.Any?>");
        return ((i2) obj).i0(iVar);
    }
}
