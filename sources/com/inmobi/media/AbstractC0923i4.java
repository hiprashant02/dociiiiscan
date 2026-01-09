package com.inmobi.media;

import java.util.ArrayList;
/* renamed from: com.inmobi.media.i4  reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC0923i4 {

    /* renamed from: a  reason: collision with root package name */
    public static final xj.j f22565a;

    static {
        xj.j a10;
        a10 = xj.l.a(C0908h4.f22520a);
        f22565a = a10;
    }

    public static final void a(C0973l9 mRequest, C0893g4 listener, C0878f4 eventPayload, int i10, String str, int i11, long j10, Kc kc2, boolean z10) {
        kotlin.jvm.internal.r.g(mRequest, "$request");
        kotlin.jvm.internal.r.g(listener, "$listener");
        kotlin.jvm.internal.r.g(eventPayload, "$eventPayload");
        kotlin.jvm.internal.r.g(mRequest, "mRequest");
        C0988m9 b10 = mRequest.b();
        if (b10.b()) {
            boolean z11 = C1033p9.f22826a;
            C0928i9 c0928i9 = b10.f22720c;
            EnumC0833c4 enumC0833c4 = c0928i9 != null ? c0928i9.f22567a : null;
            if (C1033p9.f22826a && (enumC0833c4 == EnumC0833c4.f22321q || enumC0833c4 == EnumC0833c4.f22320p || enumC0833c4 == EnumC0833c4.f22319o || enumC0833c4 == EnumC0833c4.f22318n || enumC0833c4 == EnumC0833c4.f22322r)) {
                listener.a(eventPayload, false);
                return;
            } else if (i10 > 1) {
                kotlin.jvm.internal.r.f("i4", "TAG");
                b10.a();
                a(eventPayload, str, i11, i10 - 1, j10, kc2, listener, z10);
                return;
            } else {
                listener.a(eventPayload, true);
                return;
            }
        }
        listener.getClass();
        kotlin.jvm.internal.r.g(eventPayload, "eventPayload");
        String TAG = listener.f22478d;
        kotlin.jvm.internal.r.f(TAG, "TAG");
        listener.f22475a.a(eventPayload.f22446a);
        listener.f22475a.a(System.currentTimeMillis());
        if (listener.f22477c != null) {
            ArrayList eventIds = eventPayload.f22446a;
            kotlin.jvm.internal.r.g(eventIds, "eventIds");
            Integer num = AbstractC1006nc.f22775c;
            if (num != null && eventIds.contains(Integer.valueOf(num.intValue()))) {
                AbstractC1006nc.f22774b = 0;
                C0865e6 c0865e6 = AbstractC1006nc.f22773a;
                if (c0865e6 != null) {
                    C0865e6.a(c0865e6, "count", 0, false, 4, (Object) null);
                }
                AbstractC1006nc.f22775c = null;
            }
        }
        listener.f22479e.set(false);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x004a, code lost:
        r5 = yj.m0.i(xj.u.a("X-im-retry-count", java.lang.String.valueOf(r0)));
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void a(final com.inmobi.media.C0878f4 r15, final java.lang.String r16, final int r17, final int r18, final long r19, final com.inmobi.media.Kc r21, final com.inmobi.media.C0893g4 r22, final boolean r23) {
        /*
            r3 = r15
            r6 = r17
            r4 = r18
            java.lang.String r0 = "i4"
            java.lang.String r1 = "TAG"
            kotlin.jvm.internal.r.f(r0, r1)
            r2 = 0
            com.inmobi.media.c4 r5 = com.inmobi.media.C1033p9.a(r2)
            if (r5 != 0) goto La9
            boolean r5 = com.inmobi.media.Kb.m()
            if (r5 != 0) goto L1b
            goto La9
        L1b:
            com.inmobi.media.l9 r1 = new com.inmobi.media.l9
            java.lang.String r8 = "POST"
            r11 = 0
            r12 = 0
            r13 = 0
            r14 = 104(0x68, float:1.46E-43)
            r7 = r1
            r9 = r16
            r10 = r21
            r7.<init>(r8, r9, r10, r11, r12, r13, r14)
            java.lang.String r0 = r3.f22447b
            java.lang.String r5 = "payload"
            xj.o r0 = xj.u.a(r5, r0)
            r5 = 1
            xj.o[] r7 = new xj.o[r5]
            r7[r2] = r0
            java.util.HashMap r0 = yj.j0.i(r7)
            if (r0 == 0) goto L46
            java.util.HashMap r7 = r1.f22671k
            if (r7 == 0) goto L46
            r7.putAll(r0)
        L46:
            int r0 = r6 - r4
            if (r0 <= 0) goto L63
            java.lang.String r7 = java.lang.String.valueOf(r0)
            java.lang.String r8 = "X-im-retry-count"
            xj.o r7 = xj.u.a(r8, r7)
            xj.o[] r5 = new xj.o[r5]
            r5[r2] = r7
            java.util.HashMap r5 = yj.j0.i(r5)
            if (r5 == 0) goto L63
            java.util.HashMap r7 = r1.f22669i
            r7.putAll(r5)
        L63:
            r1.f22684x = r2
            r1.f22680t = r2
            r1.f22681u = r2
            if (r23 == 0) goto L78
            if (r4 == r6) goto L7d
            double r7 = (double) r0
            r9 = 4611686018427387904(0x4000000000000000, double:2.0)
            double r7 = java.lang.Math.pow(r9, r7)
            long r7 = (long) r7
            long r7 = r7 * r19
            goto L7f
        L78:
            if (r4 == r6) goto L7d
            r11 = r19
            goto L80
        L7d:
            r7 = 0
        L7f:
            r11 = r7
        L80:
            xj.j r0 = com.inmobi.media.AbstractC0923i4.f22565a
            java.lang.Object r0 = r0.getValue()
            java.lang.String r2 = "getValue(...)"
            kotlin.jvm.internal.r.f(r0, r2)
            r13 = r0
            java.util.concurrent.ScheduledExecutorService r13 = (java.util.concurrent.ScheduledExecutorService) r13
            af.y5 r14 = new af.y5
            r0 = r14
            r2 = r22
            r3 = r15
            r4 = r18
            r5 = r16
            r6 = r17
            r7 = r19
            r9 = r21
            r10 = r23
            r0.<init>()
            java.util.concurrent.TimeUnit r0 = java.util.concurrent.TimeUnit.SECONDS
            r13.schedule(r14, r11, r0)
            return
        La9:
            kotlin.jvm.internal.r.f(r0, r1)
            r0 = r22
            r0.a(r15, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.AbstractC0923i4.a(com.inmobi.media.f4, java.lang.String, int, int, long, com.inmobi.media.Kc, com.inmobi.media.g4, boolean):void");
    }
}
