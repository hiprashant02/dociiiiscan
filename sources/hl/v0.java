package hl;

import el.j;
/* compiled from: TreeJsonEncoder.kt */
/* loaded from: classes5.dex */
public final class v0 {

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: TreeJsonEncoder.kt */
    /* loaded from: classes5.dex */
    public static final class a extends kotlin.jvm.internal.s implements jk.l<kotlinx.serialization.json.h, xj.e0> {

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ kotlin.jvm.internal.f0<kotlinx.serialization.json.h> f44640e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(kotlin.jvm.internal.f0<kotlinx.serialization.json.h> f0Var) {
            super(1);
            this.f44640e = f0Var;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final void a(kotlinx.serialization.json.h it2) {
            kotlin.jvm.internal.r.g(it2, "it");
            this.f44640e.f48048a = it2;
        }

        @Override // jk.l
        public /* bridge */ /* synthetic */ xj.e0 invoke(kotlinx.serialization.json.h hVar) {
            a(hVar);
            return xj.e0.f54843a;
        }
    }

    public static final /* synthetic */ boolean a(el.f fVar) {
        return b(fVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean b(el.f fVar) {
        if (!(fVar.d() instanceof el.e) && fVar.d() != j.b.f42177a) {
            return false;
        }
        return true;
    }

    public static final <T> kotlinx.serialization.json.h c(kotlinx.serialization.json.a aVar, T t10, cl.i<? super T> serializer) {
        kotlin.jvm.internal.r.g(aVar, "<this>");
        kotlin.jvm.internal.r.g(serializer, "serializer");
        kotlin.jvm.internal.f0 f0Var = new kotlin.jvm.internal.f0();
        new g0(aVar, new a(f0Var)).B(serializer, t10);
        T t11 = f0Var.f48048a;
        if (t11 == null) {
            kotlin.jvm.internal.r.x("result");
            return null;
        }
        return (kotlinx.serialization.json.h) t11;
    }
}
