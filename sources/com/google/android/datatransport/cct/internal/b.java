package com.google.android.datatransport.cct.internal;

import com.ironsource.b9;
import com.ironsource.ge;
import com.ironsource.mediationsdk.impressionData.ImpressionData;
import com.microsoft.identity.common.java.providers.oauth2.IDToken;
/* compiled from: AutoBatchedLogRequestEncoder.java */
/* loaded from: classes2.dex */
public final class b implements mc.a {

    /* renamed from: a  reason: collision with root package name */
    public static final mc.a f16478a = new b();

    /* compiled from: AutoBatchedLogRequestEncoder.java */
    /* loaded from: classes2.dex */
    private static final class a implements lc.c<com.google.android.datatransport.cct.internal.a> {

        /* renamed from: a  reason: collision with root package name */
        static final a f16479a = new a();

        /* renamed from: b  reason: collision with root package name */
        private static final lc.b f16480b = lc.b.d("sdkVersion");

        /* renamed from: c  reason: collision with root package name */
        private static final lc.b f16481c = lc.b.d(ge.B);

        /* renamed from: d  reason: collision with root package name */
        private static final lc.b f16482d = lc.b.d("hardware");

        /* renamed from: e  reason: collision with root package name */
        private static final lc.b f16483e = lc.b.d(b9.h.G);

        /* renamed from: f  reason: collision with root package name */
        private static final lc.b f16484f = lc.b.d("product");

        /* renamed from: g  reason: collision with root package name */
        private static final lc.b f16485g = lc.b.d("osBuild");

        /* renamed from: h  reason: collision with root package name */
        private static final lc.b f16486h = lc.b.d("manufacturer");

        /* renamed from: i  reason: collision with root package name */
        private static final lc.b f16487i = lc.b.d("fingerprint");

        /* renamed from: j  reason: collision with root package name */
        private static final lc.b f16488j = lc.b.d(IDToken.LOCALE);

        /* renamed from: k  reason: collision with root package name */
        private static final lc.b f16489k = lc.b.d(ImpressionData.IMPRESSION_DATA_KEY_COUNTRY);

        /* renamed from: l  reason: collision with root package name */
        private static final lc.b f16490l = lc.b.d("mccMnc");

        /* renamed from: m  reason: collision with root package name */
        private static final lc.b f16491m = lc.b.d("applicationBuild");

        private a() {
        }

        @Override // lc.c
        /* renamed from: a */
        public void encode(com.google.android.datatransport.cct.internal.a aVar, lc.d dVar) {
            dVar.add(f16480b, aVar.m());
            dVar.add(f16481c, aVar.j());
            dVar.add(f16482d, aVar.f());
            dVar.add(f16483e, aVar.d());
            dVar.add(f16484f, aVar.l());
            dVar.add(f16485g, aVar.k());
            dVar.add(f16486h, aVar.h());
            dVar.add(f16487i, aVar.e());
            dVar.add(f16488j, aVar.g());
            dVar.add(f16489k, aVar.c());
            dVar.add(f16490l, aVar.i());
            dVar.add(f16491m, aVar.b());
        }
    }

    /* compiled from: AutoBatchedLogRequestEncoder.java */
    /* renamed from: com.google.android.datatransport.cct.internal.b$b  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    private static final class C0319b implements lc.c<i> {

        /* renamed from: a  reason: collision with root package name */
        static final C0319b f16492a = new C0319b();

        /* renamed from: b  reason: collision with root package name */
        private static final lc.b f16493b = lc.b.d("logRequest");

        private C0319b() {
        }

        @Override // lc.c
        /* renamed from: a */
        public void encode(i iVar, lc.d dVar) {
            dVar.add(f16493b, iVar.c());
        }
    }

    /* compiled from: AutoBatchedLogRequestEncoder.java */
    /* loaded from: classes2.dex */
    private static final class c implements lc.c<ClientInfo> {

        /* renamed from: a  reason: collision with root package name */
        static final c f16494a = new c();

        /* renamed from: b  reason: collision with root package name */
        private static final lc.b f16495b = lc.b.d("clientType");

        /* renamed from: c  reason: collision with root package name */
        private static final lc.b f16496c = lc.b.d("androidClientInfo");

        private c() {
        }

        @Override // lc.c
        /* renamed from: a */
        public void encode(ClientInfo clientInfo, lc.d dVar) {
            dVar.add(f16495b, clientInfo.c());
            dVar.add(f16496c, clientInfo.b());
        }
    }

    /* compiled from: AutoBatchedLogRequestEncoder.java */
    /* loaded from: classes2.dex */
    private static final class d implements lc.c<j> {

        /* renamed from: a  reason: collision with root package name */
        static final d f16497a = new d();

        /* renamed from: b  reason: collision with root package name */
        private static final lc.b f16498b = lc.b.d("eventTimeMs");

        /* renamed from: c  reason: collision with root package name */
        private static final lc.b f16499c = lc.b.d("eventCode");

        /* renamed from: d  reason: collision with root package name */
        private static final lc.b f16500d = lc.b.d("eventUptimeMs");

        /* renamed from: e  reason: collision with root package name */
        private static final lc.b f16501e = lc.b.d("sourceExtension");

        /* renamed from: f  reason: collision with root package name */
        private static final lc.b f16502f = lc.b.d("sourceExtensionJsonProto3");

        /* renamed from: g  reason: collision with root package name */
        private static final lc.b f16503g = lc.b.d("timezoneOffsetSeconds");

        /* renamed from: h  reason: collision with root package name */
        private static final lc.b f16504h = lc.b.d("networkConnectionInfo");

        private d() {
        }

        @Override // lc.c
        /* renamed from: a */
        public void encode(j jVar, lc.d dVar) {
            dVar.add(f16498b, jVar.c());
            dVar.add(f16499c, jVar.b());
            dVar.add(f16500d, jVar.d());
            dVar.add(f16501e, jVar.f());
            dVar.add(f16502f, jVar.g());
            dVar.add(f16503g, jVar.h());
            dVar.add(f16504h, jVar.e());
        }
    }

    /* compiled from: AutoBatchedLogRequestEncoder.java */
    /* loaded from: classes2.dex */
    private static final class e implements lc.c<k> {

        /* renamed from: a  reason: collision with root package name */
        static final e f16505a = new e();

        /* renamed from: b  reason: collision with root package name */
        private static final lc.b f16506b = lc.b.d("requestTimeMs");

        /* renamed from: c  reason: collision with root package name */
        private static final lc.b f16507c = lc.b.d("requestUptimeMs");

        /* renamed from: d  reason: collision with root package name */
        private static final lc.b f16508d = lc.b.d("clientInfo");

        /* renamed from: e  reason: collision with root package name */
        private static final lc.b f16509e = lc.b.d("logSource");

        /* renamed from: f  reason: collision with root package name */
        private static final lc.b f16510f = lc.b.d("logSourceName");

        /* renamed from: g  reason: collision with root package name */
        private static final lc.b f16511g = lc.b.d("logEvent");

        /* renamed from: h  reason: collision with root package name */
        private static final lc.b f16512h = lc.b.d("qosTier");

        private e() {
        }

        @Override // lc.c
        /* renamed from: a */
        public void encode(k kVar, lc.d dVar) {
            dVar.add(f16506b, kVar.g());
            dVar.add(f16507c, kVar.h());
            dVar.add(f16508d, kVar.b());
            dVar.add(f16509e, kVar.d());
            dVar.add(f16510f, kVar.e());
            dVar.add(f16511g, kVar.c());
            dVar.add(f16512h, kVar.f());
        }
    }

    /* compiled from: AutoBatchedLogRequestEncoder.java */
    /* loaded from: classes2.dex */
    private static final class f implements lc.c<NetworkConnectionInfo> {

        /* renamed from: a  reason: collision with root package name */
        static final f f16513a = new f();

        /* renamed from: b  reason: collision with root package name */
        private static final lc.b f16514b = lc.b.d("networkType");

        /* renamed from: c  reason: collision with root package name */
        private static final lc.b f16515c = lc.b.d("mobileSubtype");

        private f() {
        }

        @Override // lc.c
        /* renamed from: a */
        public void encode(NetworkConnectionInfo networkConnectionInfo, lc.d dVar) {
            dVar.add(f16514b, networkConnectionInfo.c());
            dVar.add(f16515c, networkConnectionInfo.b());
        }
    }

    private b() {
    }

    @Override // mc.a
    public void configure(mc.b<?> bVar) {
        C0319b c0319b = C0319b.f16492a;
        bVar.registerEncoder(i.class, c0319b);
        bVar.registerEncoder(com.google.android.datatransport.cct.internal.d.class, c0319b);
        e eVar = e.f16505a;
        bVar.registerEncoder(k.class, eVar);
        bVar.registerEncoder(g.class, eVar);
        c cVar = c.f16494a;
        bVar.registerEncoder(ClientInfo.class, cVar);
        bVar.registerEncoder(com.google.android.datatransport.cct.internal.e.class, cVar);
        a aVar = a.f16479a;
        bVar.registerEncoder(com.google.android.datatransport.cct.internal.a.class, aVar);
        bVar.registerEncoder(com.google.android.datatransport.cct.internal.c.class, aVar);
        d dVar = d.f16497a;
        bVar.registerEncoder(j.class, dVar);
        bVar.registerEncoder(com.google.android.datatransport.cct.internal.f.class, dVar);
        f fVar = f.f16513a;
        bVar.registerEncoder(NetworkConnectionInfo.class, fVar);
        bVar.registerEncoder(h.class, fVar);
    }
}
