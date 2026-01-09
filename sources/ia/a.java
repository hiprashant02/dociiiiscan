package ia;

import com.google.android.datatransport.runtime.firebase.transport.LogEventDropped;
/* compiled from: AutoProtoEncoderDoNotUseEncoder.java */
/* loaded from: classes2.dex */
public final class a implements mc.a {

    /* renamed from: a  reason: collision with root package name */
    public static final mc.a f45052a = new a();

    /* compiled from: AutoProtoEncoderDoNotUseEncoder.java */
    /* renamed from: ia.a$a  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    private static final class C0576a implements lc.c<ka.a> {

        /* renamed from: a  reason: collision with root package name */
        static final C0576a f45053a = new C0576a();

        /* renamed from: b  reason: collision with root package name */
        private static final lc.b f45054b = lc.b.a("window").b(com.google.firebase.encoders.proto.a.b().c(1).a()).a();

        /* renamed from: c  reason: collision with root package name */
        private static final lc.b f45055c = lc.b.a("logSourceMetrics").b(com.google.firebase.encoders.proto.a.b().c(2).a()).a();

        /* renamed from: d  reason: collision with root package name */
        private static final lc.b f45056d = lc.b.a("globalMetrics").b(com.google.firebase.encoders.proto.a.b().c(3).a()).a();

        /* renamed from: e  reason: collision with root package name */
        private static final lc.b f45057e = lc.b.a("appNamespace").b(com.google.firebase.encoders.proto.a.b().c(4).a()).a();

        private C0576a() {
        }

        @Override // lc.c
        /* renamed from: a */
        public void encode(ka.a aVar, lc.d dVar) {
            dVar.add(f45054b, aVar.d());
            dVar.add(f45055c, aVar.c());
            dVar.add(f45056d, aVar.b());
            dVar.add(f45057e, aVar.a());
        }
    }

    /* compiled from: AutoProtoEncoderDoNotUseEncoder.java */
    /* loaded from: classes2.dex */
    private static final class b implements lc.c<ka.b> {

        /* renamed from: a  reason: collision with root package name */
        static final b f45058a = new b();

        /* renamed from: b  reason: collision with root package name */
        private static final lc.b f45059b = lc.b.a("storageMetrics").b(com.google.firebase.encoders.proto.a.b().c(1).a()).a();

        private b() {
        }

        @Override // lc.c
        /* renamed from: a */
        public void encode(ka.b bVar, lc.d dVar) {
            dVar.add(f45059b, bVar.a());
        }
    }

    /* compiled from: AutoProtoEncoderDoNotUseEncoder.java */
    /* loaded from: classes2.dex */
    private static final class c implements lc.c<LogEventDropped> {

        /* renamed from: a  reason: collision with root package name */
        static final c f45060a = new c();

        /* renamed from: b  reason: collision with root package name */
        private static final lc.b f45061b = lc.b.a("eventsDroppedCount").b(com.google.firebase.encoders.proto.a.b().c(1).a()).a();

        /* renamed from: c  reason: collision with root package name */
        private static final lc.b f45062c = lc.b.a("reason").b(com.google.firebase.encoders.proto.a.b().c(3).a()).a();

        private c() {
        }

        @Override // lc.c
        /* renamed from: a */
        public void encode(LogEventDropped logEventDropped, lc.d dVar) {
            dVar.add(f45061b, logEventDropped.a());
            dVar.add(f45062c, logEventDropped.b());
        }
    }

    /* compiled from: AutoProtoEncoderDoNotUseEncoder.java */
    /* loaded from: classes2.dex */
    private static final class d implements lc.c<ka.c> {

        /* renamed from: a  reason: collision with root package name */
        static final d f45063a = new d();

        /* renamed from: b  reason: collision with root package name */
        private static final lc.b f45064b = lc.b.a("logSource").b(com.google.firebase.encoders.proto.a.b().c(1).a()).a();

        /* renamed from: c  reason: collision with root package name */
        private static final lc.b f45065c = lc.b.a("logEventDropped").b(com.google.firebase.encoders.proto.a.b().c(2).a()).a();

        private d() {
        }

        @Override // lc.c
        /* renamed from: a */
        public void encode(ka.c cVar, lc.d dVar) {
            dVar.add(f45064b, cVar.b());
            dVar.add(f45065c, cVar.a());
        }
    }

    /* compiled from: AutoProtoEncoderDoNotUseEncoder.java */
    /* loaded from: classes2.dex */
    private static final class e implements lc.c<l> {

        /* renamed from: a  reason: collision with root package name */
        static final e f45066a = new e();

        /* renamed from: b  reason: collision with root package name */
        private static final lc.b f45067b = lc.b.d("clientMetrics");

        private e() {
        }

        @Override // lc.c
        /* renamed from: a */
        public void encode(l lVar, lc.d dVar) {
            dVar.add(f45067b, lVar.b());
        }
    }

    /* compiled from: AutoProtoEncoderDoNotUseEncoder.java */
    /* loaded from: classes2.dex */
    private static final class f implements lc.c<ka.d> {

        /* renamed from: a  reason: collision with root package name */
        static final f f45068a = new f();

        /* renamed from: b  reason: collision with root package name */
        private static final lc.b f45069b = lc.b.a("currentCacheSizeBytes").b(com.google.firebase.encoders.proto.a.b().c(1).a()).a();

        /* renamed from: c  reason: collision with root package name */
        private static final lc.b f45070c = lc.b.a("maxCacheSizeBytes").b(com.google.firebase.encoders.proto.a.b().c(2).a()).a();

        private f() {
        }

        @Override // lc.c
        /* renamed from: a */
        public void encode(ka.d dVar, lc.d dVar2) {
            dVar2.add(f45069b, dVar.a());
            dVar2.add(f45070c, dVar.b());
        }
    }

    /* compiled from: AutoProtoEncoderDoNotUseEncoder.java */
    /* loaded from: classes2.dex */
    private static final class g implements lc.c<ka.e> {

        /* renamed from: a  reason: collision with root package name */
        static final g f45071a = new g();

        /* renamed from: b  reason: collision with root package name */
        private static final lc.b f45072b = lc.b.a("startMs").b(com.google.firebase.encoders.proto.a.b().c(1).a()).a();

        /* renamed from: c  reason: collision with root package name */
        private static final lc.b f45073c = lc.b.a("endMs").b(com.google.firebase.encoders.proto.a.b().c(2).a()).a();

        private g() {
        }

        @Override // lc.c
        /* renamed from: a */
        public void encode(ka.e eVar, lc.d dVar) {
            dVar.add(f45072b, eVar.b());
            dVar.add(f45073c, eVar.a());
        }
    }

    private a() {
    }

    @Override // mc.a
    public void configure(mc.b<?> bVar) {
        bVar.registerEncoder(l.class, e.f45066a);
        bVar.registerEncoder(ka.a.class, C0576a.f45053a);
        bVar.registerEncoder(ka.e.class, g.f45071a);
        bVar.registerEncoder(ka.c.class, d.f45063a);
        bVar.registerEncoder(LogEventDropped.class, c.f45060a);
        bVar.registerEncoder(ka.b.class, b.f45058a);
        bVar.registerEncoder(ka.d.class, f.f45068a);
    }
}
