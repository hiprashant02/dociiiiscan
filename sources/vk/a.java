package vk;

import jk.p;
import kotlinx.coroutines.channels.BufferOverflow;
import uk.o;
import xj.e0;
/* compiled from: Builders.kt */
/* loaded from: classes5.dex */
final class a<T> extends b<T> {

    /* renamed from: e  reason: collision with root package name */
    private final p<o<? super T>, bk.e<? super e0>, Object> f53934e;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Builders.kt */
    @kotlin.coroutines.jvm.internal.f(c = "kotlinx.coroutines.flow.CallbackFlowBuilder", f = "Builders.kt", l = {330}, m = "collectTo")
    /* renamed from: vk.a$a  reason: collision with other inner class name */
    /* loaded from: classes5.dex */
    public static final class C0730a extends kotlin.coroutines.jvm.internal.d {

        /* renamed from: f  reason: collision with root package name */
        Object f53935f;

        /* renamed from: g  reason: collision with root package name */
        /* synthetic */ Object f53936g;

        /* renamed from: h  reason: collision with root package name */
        final /* synthetic */ a<T> f53937h;

        /* renamed from: i  reason: collision with root package name */
        int f53938i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0730a(a<T> aVar, bk.e<? super C0730a> eVar) {
            super(eVar);
            this.f53937h = aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f53936g = obj;
            this.f53938i |= Integer.MIN_VALUE;
            return this.f53937h.d(null, this);
        }
    }

    public /* synthetic */ a(p pVar, bk.i iVar, int i10, BufferOverflow bufferOverflow, int i11, kotlin.jvm.internal.j jVar) {
        this(pVar, (i11 & 2) != 0 ? bk.j.f7725a : iVar, (i11 & 4) != 0 ? -2 : i10, (i11 & 8) != 0 ? BufferOverflow.SUSPEND : bufferOverflow);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0023  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x004c  */
    @Override // vk.b, wk.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object d(uk.o<? super T> r5, bk.e<? super xj.e0> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof vk.a.C0730a
            if (r0 == 0) goto L13
            r0 = r6
            vk.a$a r0 = (vk.a.C0730a) r0
            int r1 = r0.f53938i
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f53938i = r1
            goto L18
        L13:
            vk.a$a r0 = new vk.a$a
            r0.<init>(r4, r6)
        L18:
            java.lang.Object r6 = r0.f53936g
            java.lang.Object r1 = ck.a.f()
            int r2 = r0.f53938i
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            java.lang.Object r5 = r0.f53935f
            uk.o r5 = (uk.o) r5
            xj.q.b(r6)
            goto L43
        L2d:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L35:
            xj.q.b(r6)
            r0.f53935f = r5
            r0.f53938i = r3
            java.lang.Object r6 = super.d(r5, r0)
            if (r6 != r1) goto L43
            return r1
        L43:
            boolean r5 = r5.z()
            if (r5 == 0) goto L4c
            xj.e0 r5 = xj.e0.f54843a
            return r5
        L4c:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "'awaitClose { yourCallbackOrListener.cancel() }' should be used in the end of callbackFlow block.\nOtherwise, a callback/listener may leak in case of external cancellation.\nSee callbackFlow API documentation for the details."
            r5.<init>(r6)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: vk.a.d(uk.o, bk.e):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public a(p<? super o<? super T>, ? super bk.e<? super e0>, ? extends Object> pVar, bk.i iVar, int i10, BufferOverflow bufferOverflow) {
        super(pVar, iVar, i10, bufferOverflow);
        this.f53934e = pVar;
    }
}
