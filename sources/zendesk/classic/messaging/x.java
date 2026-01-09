package zendesk.classic.messaging;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.i0;
import java.util.List;
import zendesk.classic.messaging.d0;
import zendesk.classic.messaging.ui.w;
/* compiled from: MessagingViewModel.java */
/* loaded from: classes5.dex */
public class x extends i0 implements hp.i {

    /* renamed from: d  reason: collision with root package name */
    private final v f56641d;

    /* renamed from: e  reason: collision with root package name */
    private final androidx.lifecycle.r<zendesk.classic.messaging.ui.w> f56642e;

    /* renamed from: f  reason: collision with root package name */
    private final LiveData<d0.a.C0777a> f56643f;

    /* renamed from: g  reason: collision with root package name */
    private final androidx.lifecycle.r<DialogContent> f56644g;

    /* renamed from: h  reason: collision with root package name */
    private final androidx.lifecycle.r<Banner> f56645h;

    /* compiled from: MessagingViewModel.java */
    /* loaded from: classes5.dex */
    class a implements androidx.lifecycle.u<List<MessagingItem>> {
        a() {
        }

        @Override // androidx.lifecycle.u
        /* renamed from: b */
        public void a(List<MessagingItem> list) {
            x.this.f56642e.o(((zendesk.classic.messaging.ui.w) x.this.f56642e.f()).a().g(list).a());
        }
    }

    /* compiled from: MessagingViewModel.java */
    /* loaded from: classes5.dex */
    class b implements androidx.lifecycle.u<Boolean> {
        b() {
        }

        @Override // androidx.lifecycle.u
        /* renamed from: b */
        public void a(Boolean bool) {
            x.this.f56642e.o(((zendesk.classic.messaging.ui.w) x.this.f56642e.f()).a().e(bool.booleanValue()).a());
        }
    }

    /* compiled from: MessagingViewModel.java */
    /* loaded from: classes5.dex */
    class c implements androidx.lifecycle.u<hp.p> {
        c() {
        }

        @Override // androidx.lifecycle.u
        /* renamed from: b */
        public void a(hp.p pVar) {
            x.this.f56642e.o(((zendesk.classic.messaging.ui.w) x.this.f56642e.f()).a().h(new w.c(pVar.b(), pVar.a())).a());
        }
    }

    /* compiled from: MessagingViewModel.java */
    /* loaded from: classes5.dex */
    class d implements androidx.lifecycle.u<ConnectionState> {
        d() {
        }

        @Override // androidx.lifecycle.u
        /* renamed from: b */
        public void a(ConnectionState connectionState) {
            x.this.f56642e.o(((zendesk.classic.messaging.ui.w) x.this.f56642e.f()).a().d(connectionState).a());
        }
    }

    /* compiled from: MessagingViewModel.java */
    /* loaded from: classes5.dex */
    class e implements androidx.lifecycle.u<String> {
        e() {
        }

        @Override // androidx.lifecycle.u
        /* renamed from: b */
        public void a(String str) {
            x.this.f56642e.o(((zendesk.classic.messaging.ui.w) x.this.f56642e.f()).a().c(str).a());
        }
    }

    /* compiled from: MessagingViewModel.java */
    /* loaded from: classes5.dex */
    class f implements androidx.lifecycle.u<Integer> {
        f() {
        }

        @Override // androidx.lifecycle.u
        /* renamed from: b */
        public void a(Integer num) {
            x.this.f56642e.o(((zendesk.classic.messaging.ui.w) x.this.f56642e.f()).a().f(num.intValue()).a());
        }
    }

    /* compiled from: MessagingViewModel.java */
    /* loaded from: classes5.dex */
    class g implements androidx.lifecycle.u<hp.c> {
        g() {
        }

        @Override // androidx.lifecycle.u
        /* renamed from: b */
        public void a(hp.c cVar) {
            x.this.f56642e.o(((zendesk.classic.messaging.ui.w) x.this.f56642e.f()).a().b(cVar).a());
        }
    }

    /* compiled from: MessagingViewModel.java */
    /* loaded from: classes5.dex */
    class h implements androidx.lifecycle.u<Banner> {
        h() {
        }

        @Override // androidx.lifecycle.u
        /* renamed from: b */
        public void a(Banner banner) {
            x.this.f56645h.o(banner);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public x(v vVar) {
        this.f56641d = vVar;
        androidx.lifecycle.r<zendesk.classic.messaging.ui.w> rVar = new androidx.lifecycle.r<>();
        this.f56642e = rVar;
        this.f56643f = vVar.k();
        rVar.o(new w.b().e(true).a());
        androidx.lifecycle.r<Banner> rVar2 = new androidx.lifecycle.r<>();
        this.f56645h = rVar2;
        this.f56644g = new androidx.lifecycle.r<>();
        rVar.p(vVar.j(), new a());
        rVar.p(vVar.c(), new b());
        rVar.p(vVar.l(), new c());
        rVar.p(vVar.e(), new d());
        rVar.p(vVar.d(), new e());
        rVar.p(vVar.h(), new f());
        rVar.p(vVar.b(), new g());
        rVar2.p(vVar.g(), new h());
    }

    @Override // hp.i
    public void a(zendesk.classic.messaging.d dVar) {
        this.f56641d.a(dVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.lifecycle.i0
    public void e() {
        this.f56641d.p();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public a0<DialogContent> i() {
        return this.f56641d.f();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public a0<Banner> j() {
        return this.f56641d.g();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public LiveData<List<hp.j>> k() {
        return this.f56641d.i();
    }

    public LiveData<zendesk.classic.messaging.ui.w> l() {
        return this.f56642e;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public LiveData<d0.a.C0777a> m() {
        return this.f56643f;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void n() {
        this.f56641d.m();
    }
}
