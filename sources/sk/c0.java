package sk;

import bk.i;
/* compiled from: CoroutineContext.kt */
/* loaded from: classes5.dex */
public final class c0 {

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: CoroutineContext.kt */
    /* loaded from: classes5.dex */
    public static final class a extends kotlin.jvm.internal.s implements jk.p<bk.i, i.b, bk.i> {

        /* renamed from: e  reason: collision with root package name */
        public static final a f52522e = new a();

        a() {
            super(2);
        }

        @Override // jk.p
        /* renamed from: a */
        public final bk.i invoke(bk.i iVar, i.b bVar) {
            if (bVar instanceof b0) {
                return iVar.a0(((b0) bVar).s());
            }
            return iVar.a0(bVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: CoroutineContext.kt */
    /* loaded from: classes5.dex */
    public static final class b extends kotlin.jvm.internal.s implements jk.p<bk.i, i.b, bk.i> {

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ kotlin.jvm.internal.f0<bk.i> f52523e;

        /* renamed from: f  reason: collision with root package name */
        final /* synthetic */ boolean f52524f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(kotlin.jvm.internal.f0<bk.i> f0Var, boolean z10) {
            super(2);
            this.f52523e = f0Var;
            this.f52524f = z10;
        }

        /* JADX WARN: Type inference failed for: r2v2, types: [T, bk.i] */
        @Override // jk.p
        /* renamed from: a */
        public final bk.i invoke(bk.i iVar, i.b bVar) {
            if (!(bVar instanceof b0)) {
                return iVar.a0(bVar);
            }
            i.b c10 = this.f52523e.f48048a.c(bVar.getKey());
            if (c10 == null) {
                b0 b0Var = (b0) bVar;
                if (this.f52524f) {
                    b0Var = b0Var.s();
                }
                return iVar.a0(b0Var);
            }
            kotlin.jvm.internal.f0<bk.i> f0Var = this.f52523e;
            f0Var.f48048a = f0Var.f48048a.o0(bVar.getKey());
            return iVar.a0(((b0) bVar).y(c10));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: CoroutineContext.kt */
    /* loaded from: classes5.dex */
    public static final class c extends kotlin.jvm.internal.s implements jk.p<Boolean, i.b, Boolean> {

        /* renamed from: e  reason: collision with root package name */
        public static final c f52525e = new c();

        c() {
            super(2);
        }

        public final Boolean a(boolean z10, i.b bVar) {
            boolean z11;
            if (!z10 && !(bVar instanceof b0)) {
                z11 = false;
            } else {
                z11 = true;
            }
            return Boolean.valueOf(z11);
        }

        @Override // jk.p
        public /* bridge */ /* synthetic */ Boolean invoke(Boolean bool, i.b bVar) {
            return a(bool.booleanValue(), bVar);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v4, types: [T, java.lang.Object] */
    private static final bk.i a(bk.i iVar, bk.i iVar2, boolean z10) {
        boolean c10 = c(iVar);
        boolean c11 = c(iVar2);
        if (!c10 && !c11) {
            return iVar.a0(iVar2);
        }
        kotlin.jvm.internal.f0 f0Var = new kotlin.jvm.internal.f0();
        f0Var.f48048a = iVar2;
        bk.j jVar = bk.j.f7725a;
        bk.i iVar3 = (bk.i) iVar.t(jVar, new b(f0Var, z10));
        if (c11) {
            f0Var.f48048a = ((bk.i) f0Var.f48048a).t(jVar, a.f52522e);
        }
        return iVar3.a0((bk.i) f0Var.f48048a);
    }

    public static final String b(bk.i iVar) {
        return null;
    }

    private static final boolean c(bk.i iVar) {
        return ((Boolean) iVar.t(Boolean.FALSE, c.f52525e)).booleanValue();
    }

    public static final bk.i d(bk.i iVar, bk.i iVar2) {
        if (!c(iVar2)) {
            return iVar.a0(iVar2);
        }
        return a(iVar, iVar2, false);
    }

    public static final bk.i e(g0 g0Var, bk.i iVar) {
        bk.i a10 = a(g0Var.q(), iVar, true);
        if (a10 != u0.a() && a10.c(bk.f.V0) == null) {
            return a10.a0(u0.a());
        }
        return a10;
    }

    public static final l2<?> f(kotlin.coroutines.jvm.internal.e eVar) {
        while (!(eVar instanceof q0) && (eVar = eVar.getCallerFrame()) != null) {
            if (eVar instanceof l2) {
                return (l2) eVar;
            }
        }
        return null;
    }

    public static final l2<?> g(bk.e<?> eVar, bk.i iVar, Object obj) {
        boolean z10;
        if (!(eVar instanceof kotlin.coroutines.jvm.internal.e)) {
            return null;
        }
        if (iVar.c(m2.f52555a) != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (!z10) {
            return null;
        }
        l2<?> f10 = f((kotlin.coroutines.jvm.internal.e) eVar);
        if (f10 != null) {
            f10.R0(iVar, obj);
        }
        return f10;
    }
}
