package com.inmobi.media;

import com.iab.omid.library.inmobi.adsession.Partner;
/* loaded from: classes4.dex */
public final class H9 extends G9 {

    /* renamed from: b  reason: collision with root package name */
    public Partner f21540b;

    public H9() {
        String G;
        StringBuilder sb2 = new StringBuilder(dh.a.f41463a);
        G = kotlin.text.u.G("10.8.3", ".", "", false, 4, null);
        sb2.append(G);
        this.f21540b = Partner.createPartner("Inmobi", sb2.toString());
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x000c, code lost:
        if (r10 != null) goto L3;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void a(com.inmobi.commons.core.configs.AdConfig r10) {
        /*
            r9 = this;
            if (r10 == 0) goto Le
            com.inmobi.commons.core.configs.AdConfig$ViewabilityConfig r10 = r10.getViewability()     // Catch: java.lang.Exception -> L3c
            if (r10 == 0) goto Le
            com.inmobi.commons.core.configs.AdConfig$OmidConfig r10 = r10.getOmidConfig()     // Catch: java.lang.Exception -> L3c
            if (r10 != 0) goto L13
        Le:
            com.inmobi.commons.core.configs.AdConfig$OmidConfig r10 = new com.inmobi.commons.core.configs.AdConfig$OmidConfig     // Catch: java.lang.Exception -> L3c
            r10.<init>()     // Catch: java.lang.Exception -> L3c
        L13:
            java.lang.String r0 = r10.getPartnerKey()     // Catch: java.lang.Exception -> L3c
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L3c
            java.lang.String r2 = "a"
            r1.<init>(r2)     // Catch: java.lang.Exception -> L3c
            java.lang.String r3 = "10.8.3"
            java.lang.String r4 = "."
            java.lang.String r5 = ""
            r6 = 0
            r7 = 4
            r8 = 0
            java.lang.String r2 = kotlin.text.j.G(r3, r4, r5, r6, r7, r8)     // Catch: java.lang.Exception -> L3c
            r1.append(r2)     // Catch: java.lang.Exception -> L3c
            java.lang.String r1 = r1.toString()     // Catch: java.lang.Exception -> L3c
            com.iab.omid.library.inmobi.adsession.Partner r0 = com.iab.omid.library.inmobi.adsession.Partner.createPartner(r0, r1)     // Catch: java.lang.Exception -> L3c
            r9.f21540b = r0     // Catch: java.lang.Exception -> L3c
            com.inmobi.media.B9.a(r10)     // Catch: java.lang.Exception -> L3c
            goto L4a
        L3c:
            r10 = move-exception
            com.inmobi.media.w5 r0 = com.inmobi.media.C1127w5.f23075a
            java.lang.String r0 = "event"
            com.inmobi.media.d2 r10 = com.inmobi.media.AbstractC0834c5.a(r10, r0)
            com.inmobi.media.g6 r0 = com.inmobi.media.C1127w5.f23078d
            r0.a(r10)
        L4a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.H9.a(com.inmobi.commons.core.configs.AdConfig):void");
    }
}
