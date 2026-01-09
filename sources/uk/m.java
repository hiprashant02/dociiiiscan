package uk;

import com.ironsource.mediationsdk.utils.IronSourceConstants;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.channels.BufferOverflow;
import sk.c0;
import sk.g0;
import xj.e0;
import xj.p;
/* compiled from: Produce.kt */
/* loaded from: classes5.dex */
public final class m {

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Produce.kt */
    @kotlin.coroutines.jvm.internal.f(c = "kotlinx.coroutines.channels.ProduceKt", f = "Produce.kt", l = {IronSourceConstants.REWARDED_VIDEO_DAILY_CAPPED}, m = "awaitClose")
    /* loaded from: classes5.dex */
    public static final class a extends kotlin.coroutines.jvm.internal.d {

        /* renamed from: f  reason: collision with root package name */
        Object f53813f;

        /* renamed from: g  reason: collision with root package name */
        Object f53814g;

        /* renamed from: h  reason: collision with root package name */
        /* synthetic */ Object f53815h;

        /* renamed from: i  reason: collision with root package name */
        int f53816i;

        a(bk.e<? super a> eVar) {
            super(eVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f53815h = obj;
            this.f53816i |= Integer.MIN_VALUE;
            return m.a(null, null, this);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Produce.kt */
    /* loaded from: classes5.dex */
    public static final class b extends kotlin.jvm.internal.s implements jk.l<Throwable, e0> {

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ sk.m<e0> f53817e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        b(sk.m<? super e0> mVar) {
            super(1);
            this.f53817e = mVar;
        }

        public final void b(Throwable th2) {
            sk.m<e0> mVar = this.f53817e;
            p.a aVar = xj.p.f54856b;
            mVar.resumeWith(xj.p.b(e0.f54843a));
        }

        @Override // jk.l
        public /* bridge */ /* synthetic */ e0 invoke(Throwable th2) {
            b(th2);
            return e0.f54843a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0023  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x003c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object a(uk.o<?> r4, jk.a<xj.e0> r5, bk.e<? super xj.e0> r6) {
        /*
            boolean r0 = r6 instanceof uk.m.a
            if (r0 == 0) goto L13
            r0 = r6
            uk.m$a r0 = (uk.m.a) r0
            int r1 = r0.f53816i
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f53816i = r1
            goto L18
        L13:
            uk.m$a r0 = new uk.m$a
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.f53815h
            java.lang.Object r1 = ck.a.f()
            int r2 = r0.f53816i
            r3 = 1
            if (r2 == 0) goto L3c
            if (r2 != r3) goto L34
            java.lang.Object r4 = r0.f53814g
            r5 = r4
            jk.a r5 = (jk.a) r5
            java.lang.Object r4 = r0.f53813f
            uk.o r4 = (uk.o) r4
            xj.q.b(r6)     // Catch: java.lang.Throwable -> L32
            goto L7a
        L32:
            r4 = move-exception
            goto L80
        L34:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L3c:
            xj.q.b(r6)
            bk.i r6 = r0.getContext()
            sk.o1$b r2 = sk.o1.G2
            bk.i$b r6 = r6.c(r2)
            if (r6 != r4) goto L4d
            r6 = r3
            goto L4e
        L4d:
            r6 = 0
        L4e:
            if (r6 == 0) goto L84
            r0.f53813f = r4     // Catch: java.lang.Throwable -> L32
            r0.f53814g = r5     // Catch: java.lang.Throwable -> L32
            r0.f53816i = r3     // Catch: java.lang.Throwable -> L32
            sk.n r6 = new sk.n     // Catch: java.lang.Throwable -> L32
            bk.e r2 = ck.a.c(r0)     // Catch: java.lang.Throwable -> L32
            r6.<init>(r2, r3)     // Catch: java.lang.Throwable -> L32
            r6.C()     // Catch: java.lang.Throwable -> L32
            uk.m$b r2 = new uk.m$b     // Catch: java.lang.Throwable -> L32
            r2.<init>(r6)     // Catch: java.lang.Throwable -> L32
            r4.g(r2)     // Catch: java.lang.Throwable -> L32
            java.lang.Object r4 = r6.v()     // Catch: java.lang.Throwable -> L32
            java.lang.Object r6 = ck.a.f()     // Catch: java.lang.Throwable -> L32
            if (r4 != r6) goto L77
            kotlin.coroutines.jvm.internal.h.c(r0)     // Catch: java.lang.Throwable -> L32
        L77:
            if (r4 != r1) goto L7a
            return r1
        L7a:
            r5.invoke()
            xj.e0 r4 = xj.e0.f54843a
            return r4
        L80:
            r5.invoke()
            throw r4
        L84:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "awaitClose() can only be invoked from the producer context"
            java.lang.String r5 = r5.toString()
            r4.<init>(r5)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: uk.m.a(uk.o, jk.a, bk.e):java.lang.Object");
    }

    public static final <E> q<E> b(g0 g0Var, bk.i iVar, int i10, BufferOverflow bufferOverflow, CoroutineStart coroutineStart, jk.l<? super Throwable, e0> lVar, jk.p<? super o<? super E>, ? super bk.e<? super e0>, ? extends Object> pVar) {
        n nVar = new n(c0.e(g0Var, iVar), f.b(i10, bufferOverflow, null, 4, null));
        if (lVar != null) {
            nVar.c0(lVar);
        }
        nVar.P0(coroutineStart, nVar, pVar);
        return nVar;
    }

    public static /* synthetic */ q c(g0 g0Var, bk.i iVar, int i10, BufferOverflow bufferOverflow, CoroutineStart coroutineStart, jk.l lVar, jk.p pVar, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            iVar = bk.j.f7725a;
        }
        bk.i iVar2 = iVar;
        if ((i11 & 2) != 0) {
            i10 = 0;
        }
        int i12 = i10;
        if ((i11 & 4) != 0) {
            bufferOverflow = BufferOverflow.SUSPEND;
        }
        BufferOverflow bufferOverflow2 = bufferOverflow;
        if ((i11 & 8) != 0) {
            coroutineStart = CoroutineStart.DEFAULT;
        }
        CoroutineStart coroutineStart2 = coroutineStart;
        if ((i11 & 16) != 0) {
            lVar = null;
        }
        return b(g0Var, iVar2, i12, bufferOverflow2, coroutineStart2, lVar, pVar);
    }
}
