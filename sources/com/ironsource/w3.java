package com.ironsource;
/* loaded from: classes4.dex */
public final class w3 extends hp {

    /* renamed from: f  reason: collision with root package name */
    public static final a f28201f = new a(null);

    /* renamed from: g  reason: collision with root package name */
    private static final String f28202g = "AppLifecycleTrigger";

    /* renamed from: d  reason: collision with root package name */
    private final com.ironsource.lifecycle.b f28203d;

    /* renamed from: e  reason: collision with root package name */
    private final ok f28204e;

    /* loaded from: classes4.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.j jVar) {
            this();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w3(com.ironsource.lifecycle.b lifeCycleObserver) {
        super(false, 1, null);
        kotlin.jvm.internal.r.g(lifeCycleObserver, "lifeCycleObserver");
        this.f28203d = lifeCycleObserver;
        b bVar = new b();
        this.f28204e = bVar;
        lifeCycleObserver.a(bVar);
        a(lifeCycleObserver.e());
    }

    @Override // com.ironsource.hp
    public String b() {
        return f28202g;
    }

    public final void e() {
        this.f28203d.b(this.f28204e);
    }

    /* loaded from: classes4.dex */
    public static final class b implements ok {
        b() {
        }

        @Override // com.ironsource.ok
        public void a() {
            w3.this.a(false);
        }

        @Override // com.ironsource.ok
        public void d() {
            w3.this.a(true);
        }

        @Override // com.ironsource.ok
        public void b() {
        }

        @Override // com.ironsource.ok
        public void c() {
        }
    }
}
