package vk;

import uk.q;
import xj.e0;
/* compiled from: Channels.kt */
/* loaded from: classes5.dex */
final /* synthetic */ class h {

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Channels.kt */
    @kotlin.coroutines.jvm.internal.f(c = "kotlinx.coroutines.flow.FlowKt__ChannelsKt", f = "Channels.kt", l = {32, 33}, m = "emitAllImpl$FlowKt__ChannelsKt")
    /* loaded from: classes5.dex */
    public static final class a<T> extends kotlin.coroutines.jvm.internal.d {

        /* renamed from: f  reason: collision with root package name */
        Object f53949f;

        /* renamed from: g  reason: collision with root package name */
        Object f53950g;

        /* renamed from: h  reason: collision with root package name */
        Object f53951h;

        /* renamed from: i  reason: collision with root package name */
        boolean f53952i;

        /* renamed from: j  reason: collision with root package name */
        /* synthetic */ Object f53953j;

        /* renamed from: k  reason: collision with root package name */
        int f53954k;

        a(bk.e<? super a> eVar) {
            super(eVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f53953j = obj;
            this.f53954k |= Integer.MIN_VALUE;
            return h.c(null, null, false, this);
        }
    }

    public static final <T> Object b(e<? super T> eVar, q<? extends T> qVar, bk.e<? super e0> eVar2) {
        Object f10;
        Object c10 = c(eVar, qVar, true, eVar2);
        f10 = ck.c.f();
        if (c10 == f10) {
            return c10;
        }
        return e0.f54843a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0024  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0070 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x007d A[Catch: all -> 0x009b, TRY_LEAVE, TryCatch #0 {all -> 0x009b, blocks: (B:13:0x0036, B:22:0x0060, B:26:0x0075, B:28:0x007d, B:18:0x0052, B:21:0x005c), top: B:41:0x0022 }] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0092  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:29:0x008f -> B:14:0x0039). Please submit an issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final <T> java.lang.Object c(vk.e<? super T> r6, uk.q<? extends T> r7, boolean r8, bk.e<? super xj.e0> r9) {
        /*
            boolean r0 = r9 instanceof vk.h.a
            if (r0 == 0) goto L13
            r0 = r9
            vk.h$a r0 = (vk.h.a) r0
            int r1 = r0.f53954k
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f53954k = r1
            goto L18
        L13:
            vk.h$a r0 = new vk.h$a
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.f53953j
            java.lang.Object r1 = ck.a.f()
            int r2 = r0.f53954k
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L56
            if (r2 == r4) goto L44
            if (r2 != r3) goto L3c
            boolean r8 = r0.f53952i
            java.lang.Object r6 = r0.f53951h
            uk.e r6 = (uk.e) r6
            java.lang.Object r7 = r0.f53950g
            uk.q r7 = (uk.q) r7
            java.lang.Object r2 = r0.f53949f
            vk.e r2 = (vk.e) r2
            xj.q.b(r9)     // Catch: java.lang.Throwable -> L9b
        L39:
            r9 = r6
            r6 = r2
            goto L60
        L3c:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L44:
            boolean r8 = r0.f53952i
            java.lang.Object r6 = r0.f53951h
            uk.e r6 = (uk.e) r6
            java.lang.Object r7 = r0.f53950g
            uk.q r7 = (uk.q) r7
            java.lang.Object r2 = r0.f53949f
            vk.e r2 = (vk.e) r2
            xj.q.b(r9)     // Catch: java.lang.Throwable -> L9b
            goto L75
        L56:
            xj.q.b(r9)
            vk.f.d(r6)
            uk.e r9 = r7.iterator()     // Catch: java.lang.Throwable -> L9b
        L60:
            r0.f53949f = r6     // Catch: java.lang.Throwable -> L9b
            r0.f53950g = r7     // Catch: java.lang.Throwable -> L9b
            r0.f53951h = r9     // Catch: java.lang.Throwable -> L9b
            r0.f53952i = r8     // Catch: java.lang.Throwable -> L9b
            r0.f53954k = r4     // Catch: java.lang.Throwable -> L9b
            java.lang.Object r2 = r9.b(r0)     // Catch: java.lang.Throwable -> L9b
            if (r2 != r1) goto L71
            return r1
        L71:
            r5 = r2
            r2 = r6
            r6 = r9
            r9 = r5
        L75:
            java.lang.Boolean r9 = (java.lang.Boolean) r9     // Catch: java.lang.Throwable -> L9b
            boolean r9 = r9.booleanValue()     // Catch: java.lang.Throwable -> L9b
            if (r9 == 0) goto L92
            java.lang.Object r9 = r6.next()     // Catch: java.lang.Throwable -> L9b
            r0.f53949f = r2     // Catch: java.lang.Throwable -> L9b
            r0.f53950g = r7     // Catch: java.lang.Throwable -> L9b
            r0.f53951h = r6     // Catch: java.lang.Throwable -> L9b
            r0.f53952i = r8     // Catch: java.lang.Throwable -> L9b
            r0.f53954k = r3     // Catch: java.lang.Throwable -> L9b
            java.lang.Object r9 = r2.b(r9, r0)     // Catch: java.lang.Throwable -> L9b
            if (r9 != r1) goto L39
            return r1
        L92:
            if (r8 == 0) goto L98
            r6 = 0
            uk.j.a(r7, r6)
        L98:
            xj.e0 r6 = xj.e0.f54843a
            return r6
        L9b:
            r6 = move-exception
            throw r6     // Catch: java.lang.Throwable -> L9d
        L9d:
            r9 = move-exception
            if (r8 == 0) goto La3
            uk.j.a(r7, r6)
        La3:
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: vk.h.c(vk.e, uk.q, boolean, bk.e):java.lang.Object");
    }
}
