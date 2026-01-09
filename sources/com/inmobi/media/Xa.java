package com.inmobi.media;
/* loaded from: classes4.dex */
public final class Xa extends Md {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Ya f22078a;

    public Xa(Ya ya2) {
        this.f22078a = ya2;
    }

    @Override // com.inmobi.media.Md
    public final boolean a() {
        return !kotlin.jvm.internal.r.b("Hidden", this.f22078a.getViewState());
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:47:? A[RETURN, SYNTHETIC] */
    @Override // com.inmobi.media.Md
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void a(com.inmobi.media.I9 r7, com.inmobi.media.Od r8) {
        /*
            r6 = this;
            java.lang.String r0 = "orientation"
            kotlin.jvm.internal.r.g(r7, r0)
            java.lang.String r1 = "finalInsets"
            kotlin.jvm.internal.r.g(r8, r1)
            com.inmobi.media.Ya r1 = r6.f22078a
            com.inmobi.media.f5 r2 = r1.f22137i
            if (r2 == 0) goto L1f
            java.lang.String r3 = com.inmobi.media.Ya.P0
            java.lang.String r4 = "TAG"
            java.lang.String r5 = "fireOnSafeAreaChanged "
            java.lang.String r4 = com.inmobi.media.Wa.a(r1, r3, r4, r5)
            com.inmobi.media.g5 r2 = (com.inmobi.media.C0894g5) r2
            r2.c(r3, r4)
        L1f:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "window.imraid.broadcastEvent('onSafeAreaChange', "
            r2.<init>(r3)
            java.lang.String r3 = "<this>"
            kotlin.jvm.internal.r.g(r8, r3)
            kotlin.jvm.internal.r.g(r7, r0)
            r3 = 0
            r8.getClass()     // Catch: java.lang.Exception -> L4c
            kotlin.jvm.internal.r.g(r7, r0)     // Catch: java.lang.Exception -> L4c
            java.util.concurrent.ConcurrentHashMap r4 = r8.f21796a     // Catch: java.lang.Exception -> L4c
            java.lang.Object r4 = r4.get(r7)     // Catch: java.lang.Exception -> L4c
            com.inmobi.media.Nd r4 = (com.inmobi.media.Nd) r4     // Catch: java.lang.Exception -> L4c
            if (r4 == 0) goto L4c
            org.json.JSONObject r4 = r4.a()     // Catch: java.lang.Exception -> L4c
            int r5 = com.inmobi.media.J9.a(r7)     // Catch: java.lang.Exception -> L4c
            r4.put(r0, r5)     // Catch: java.lang.Exception -> L4c
            goto L4d
        L4c:
            r4 = r3
        L4d:
            r2.append(r4)
            r4 = 41
            r2.append(r4)
            java.lang.String r2 = r2.toString()
            r1.b(r2)
            com.inmobi.media.Ya r1 = r6.f22078a
            r1.getClass()
            r8.getClass()
            kotlin.jvm.internal.r.g(r7, r0)
            java.util.concurrent.ConcurrentHashMap r8 = r8.f21796a
            java.lang.Object r7 = r8.get(r7)
            com.inmobi.media.Nd r7 = (com.inmobi.media.Nd) r7
            if (r7 != 0) goto L73
            goto Le1
        L73:
            int r8 = r7.f21774b
            if (r8 != 0) goto L7d
            int r8 = r7.f21775c
            if (r8 != 0) goto L7d
            goto Le1
        L7d:
            r1.setCloseAssetArea(r7)
            java.lang.String r7 = "renderView"
            kotlin.jvm.internal.r.g(r1, r7)
            com.inmobi.media.Nd r7 = r1.M0
            java.lang.String r8 = "insets"
            kotlin.jvm.internal.r.g(r7, r8)
            android.view.View r8 = r1.getRootView()
            r0 = 65531(0xfffb, float:9.1828E-41)
            android.view.View r8 = r8.findViewById(r0)
            boolean r2 = r8 instanceof com.inmobi.media.C1083t3
            if (r2 == 0) goto L9e
            com.inmobi.media.t3 r8 = (com.inmobi.media.C1083t3) r8
            goto L9f
        L9e:
            r8 = r3
        L9f:
            if (r8 != 0) goto La2
            goto Le1
        La2:
            android.view.View r1 = r1.getRootView()
            android.view.View r0 = r1.findViewById(r0)
            boolean r1 = r0 instanceof com.inmobi.media.C1083t3
            if (r1 == 0) goto Lb1
            com.inmobi.media.t3 r0 = (com.inmobi.media.C1083t3) r0
            goto Lb2
        Lb1:
            r0 = r3
        Lb2:
            if (r0 != 0) goto Lb5
            goto Le1
        Lb5:
            android.view.ViewGroup$LayoutParams r8 = r8.getLayoutParams()
            boolean r1 = r8 instanceof android.widget.RelativeLayout.LayoutParams
            if (r1 == 0) goto Lc0
            android.widget.RelativeLayout$LayoutParams r8 = (android.widget.RelativeLayout.LayoutParams) r8
            goto Lc1
        Lc0:
            r8 = r3
        Lc1:
            if (r8 != 0) goto Lc4
            goto Le1
        Lc4:
            android.view.ViewGroup$LayoutParams r0 = r0.getLayoutParams()
            boolean r1 = r0 instanceof android.widget.RelativeLayout.LayoutParams
            if (r1 == 0) goto Lcf
            r3 = r0
            android.widget.RelativeLayout$LayoutParams r3 = (android.widget.RelativeLayout.LayoutParams) r3
        Lcf:
            if (r3 != 0) goto Ld2
            goto Le1
        Ld2:
            int r0 = r7.f21774b
            int r1 = r7.f21775c
            r2 = 0
            r8.setMargins(r2, r0, r1, r2)
            int r8 = r7.f21774b
            int r7 = r7.f21775c
            r3.setMargins(r2, r8, r7, r2)
        Le1:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.Xa.a(com.inmobi.media.I9, com.inmobi.media.Od):void");
    }
}
