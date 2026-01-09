package com.inmobi.media;

import java.util.ArrayList;
/* loaded from: classes4.dex */
public final class B5 extends kotlin.jvm.internal.s implements jk.l {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ArrayList f21326a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public B5(C5 c52, ArrayList arrayList) {
        super(1);
        this.f21326a = arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0086  */
    @Override // jk.l
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invoke(java.lang.Object r5) {
        /*
            r4 = this;
            com.inmobi.media.z6 r5 = (com.inmobi.media.C1170z6) r5
            java.lang.String r0 = "dbData"
            kotlin.jvm.internal.r.g(r5, r0)
            java.util.concurrent.CopyOnWriteArrayList r0 = com.inmobi.media.K6.f21617a
            java.lang.String r0 = r5.f23156a
            java.lang.String r1 = "fileName"
            kotlin.jvm.internal.r.g(r0, r1)
            r1 = 0
            java.util.concurrent.CopyOnWriteArrayList r2 = com.inmobi.media.K6.f21617a     // Catch: java.lang.Exception -> L36
            java.util.Iterator r2 = r2.iterator()     // Catch: java.lang.Exception -> L36
        L17:
            boolean r3 = r2.hasNext()     // Catch: java.lang.Exception -> L36
            if (r3 == 0) goto L44
            java.lang.Object r3 = r2.next()     // Catch: java.lang.Exception -> L36
            java.lang.ref.WeakReference r3 = (java.lang.ref.WeakReference) r3     // Catch: java.lang.Exception -> L36
            java.lang.Object r3 = r3.get()     // Catch: java.lang.Exception -> L36
            com.inmobi.media.Ca r3 = (com.inmobi.media.Ca) r3     // Catch: java.lang.Exception -> L36
            if (r3 == 0) goto L2e
            java.lang.String r3 = r3.f21369j     // Catch: java.lang.Exception -> L36
            goto L2f
        L2e:
            r3 = r1
        L2f:
            boolean r3 = kotlin.jvm.internal.r.b(r3, r0)     // Catch: java.lang.Exception -> L36
            if (r3 == 0) goto L17
            goto L8b
        L36:
            r0 = move-exception
            com.inmobi.media.w5 r2 = com.inmobi.media.C1127w5.f23075a
            java.lang.String r2 = "event"
            com.inmobi.media.d2 r0 = com.inmobi.media.AbstractC0834c5.a(r0, r2)
            com.inmobi.media.g6 r2 = com.inmobi.media.C1127w5.f23078d
            r2.a(r0)
        L44:
            java.lang.String r0 = r5.f23156a
            java.lang.String r2 = "filePath"
            kotlin.jvm.internal.r.g(r0, r2)
            java.io.File r2 = new java.io.File
            r2.<init>(r0)
            boolean r0 = r2.exists()
            if (r0 == 0) goto L63
            boolean r0 = r2.isFile()
            if (r0 != 0) goto L5d
            goto L63
        L5d:
            r0 = 1
            java.lang.String r0 = hk.d.d(r2, r1, r0, r1)     // Catch: java.lang.Exception -> L63
            goto L64
        L63:
            r0 = r1
        L64:
            if (r0 == 0) goto L84
            org.json.JSONObject r1 = new org.json.JSONObject
            r1.<init>(r0)
            java.lang.String r0 = "vitals"
            org.json.JSONObject r0 = r1.getJSONObject(r0)
            java.lang.String r2 = "log"
            org.json.JSONArray r1 = r1.getJSONArray(r2)
            com.inmobi.media.D5 r2 = new com.inmobi.media.D5
            kotlin.jvm.internal.r.d(r0)
            kotlin.jvm.internal.r.d(r1)
            r2.<init>(r0, r1, r5)
            r1 = r2
        L84:
            if (r1 == 0) goto L8b
            java.util.ArrayList r5 = r4.f21326a
            r5.add(r1)
        L8b:
            xj.e0 r5 = xj.e0.f54843a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.B5.invoke(java.lang.Object):java.lang.Object");
    }
}
