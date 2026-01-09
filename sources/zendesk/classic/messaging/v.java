package zendesk.classic.messaging;

import android.content.res.Resources;
import androidx.lifecycle.LiveData;
import java.util.ArrayList;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import zendesk.classic.messaging.MessagingItem;
import zendesk.classic.messaging.c;
import zendesk.classic.messaging.d;
import zendesk.classic.messaging.d0;
import zendesk.classic.messaging.z;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: MessagingModel.java */
/* loaded from: classes5.dex */
public class v implements m, hp.i, c.InterfaceC0775c {

    /* renamed from: r  reason: collision with root package name */
    private static final hp.c f56611r;

    /* renamed from: s  reason: collision with root package name */
    private static final d0 f56612s;

    /* renamed from: t  reason: collision with root package name */
    private static final d0 f56613t;

    /* renamed from: a  reason: collision with root package name */
    private c f56614a;

    /* renamed from: b  reason: collision with root package name */
    private final List<c> f56615b;

    /* renamed from: c  reason: collision with root package name */
    private final Map<c, List<MessagingItem>> f56616c;

    /* renamed from: d  reason: collision with root package name */
    private final p f56617d;

    /* renamed from: e  reason: collision with root package name */
    private final hp.a f56618e;

    /* renamed from: f  reason: collision with root package name */
    private final androidx.lifecycle.t<List<MessagingItem>> f56619f;

    /* renamed from: g  reason: collision with root package name */
    private final androidx.lifecycle.t<List<hp.j>> f56620g;

    /* renamed from: h  reason: collision with root package name */
    private final androidx.lifecycle.t<hp.p> f56621h;

    /* renamed from: i  reason: collision with root package name */
    private final androidx.lifecycle.t<ConnectionState> f56622i;

    /* renamed from: j  reason: collision with root package name */
    private final androidx.lifecycle.t<String> f56623j;

    /* renamed from: k  reason: collision with root package name */
    private final androidx.lifecycle.t<Boolean> f56624k;

    /* renamed from: l  reason: collision with root package name */
    private final androidx.lifecycle.t<Integer> f56625l;

    /* renamed from: m  reason: collision with root package name */
    private final androidx.lifecycle.t<hp.c> f56626m;

    /* renamed from: n  reason: collision with root package name */
    private final a0<d0.a.C0777a> f56627n;

    /* renamed from: o  reason: collision with root package name */
    private final a0<Banner> f56628o;

    /* renamed from: p  reason: collision with root package name */
    private final a0<DialogContent> f56629p;

    /* renamed from: q  reason: collision with root package name */
    private final List<kp.a> f56630q;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: MessagingModel.java */
    /* loaded from: classes5.dex */
    public class a implements z.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ List f56631a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ List f56632b;

        a(List list, List list2) {
            this.f56631a = list;
            this.f56632b = list2;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: MessagingModel.java */
    /* loaded from: classes5.dex */
    public class b implements c.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ List f56634a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ z f56635b;

        b(List list, z zVar) {
            this.f56634a = list;
            this.f56635b = zVar;
        }
    }

    static {
        hp.c cVar = new hp.c(0L, false);
        f56611r = cVar;
        f56612s = new d0.e.d("", Boolean.TRUE, cVar, 131073);
        f56613t = new d0.b(new hp.j[0]);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public v(Resources resources, List<c> list, o oVar, p pVar) {
        this.f56615b = new ArrayList(list.size());
        for (c cVar : list) {
            if (cVar != null) {
                this.f56615b.add(cVar);
            }
        }
        this.f56617d = pVar;
        this.f56630q = oVar.getConfigurations();
        this.f56618e = oVar.a(resources);
        this.f56616c = new LinkedHashMap();
        this.f56619f = new androidx.lifecycle.t<>();
        this.f56620g = new androidx.lifecycle.t<>();
        this.f56621h = new androidx.lifecycle.t<>();
        this.f56622i = new androidx.lifecycle.t<>();
        this.f56623j = new androidx.lifecycle.t<>();
        this.f56625l = new androidx.lifecycle.t<>();
        this.f56624k = new androidx.lifecycle.t<>();
        this.f56626m = new androidx.lifecycle.t<>();
        this.f56627n = new a0<>();
        this.f56628o = new a0<>();
        this.f56629p = new a0<>();
    }

    private void n(c cVar) {
        c cVar2 = this.f56614a;
        if (cVar2 != null && cVar2 != cVar) {
            q(cVar2);
        }
        this.f56614a = cVar;
        cVar.b(this);
        r(f56612s);
        r(f56613t);
        cVar.c(this);
    }

    private void o(List<c> list) {
        if (bj.a.g(list)) {
            return;
        }
        if (list.size() == 1) {
            n(list.get(0));
            return;
        }
        ArrayList arrayList = new ArrayList();
        z zVar = new z(new a(arrayList, list));
        zVar.a(list.size());
        for (c cVar : list) {
            cVar.d(new b(arrayList, zVar));
        }
    }

    private void q(c cVar) {
        cVar.stop();
        cVar.e(this);
    }

    @Override // hp.i
    public void a(d dVar) {
        this.f56617d.a(dVar);
        if (dVar.b().equals("transfer_option_clicked")) {
            d.g gVar = (d.g) dVar;
            for (c cVar : this.f56615b) {
                if (gVar.c().b().equals(cVar.getId())) {
                    n(cVar);
                    return;
                }
            }
            return;
        }
        c cVar2 = this.f56614a;
        if (cVar2 != null) {
            cVar2.a(dVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public androidx.lifecycle.t<hp.c> b() {
        return this.f56626m;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public androidx.lifecycle.t<Boolean> c() {
        return this.f56624k;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public androidx.lifecycle.t<String> d() {
        return this.f56623j;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public LiveData<ConnectionState> e() {
        return this.f56622i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public a0<DialogContent> f() {
        return this.f56629p;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public a0<Banner> g() {
        return this.f56628o;
    }

    public androidx.lifecycle.t<Integer> h() {
        return this.f56625l;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public LiveData<List<hp.j>> i() {
        return this.f56620g;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public LiveData<List<MessagingItem>> j() {
        return this.f56619f;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public a0<d0.a.C0777a> k() {
        return this.f56627n;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public LiveData<hp.p> l() {
        return this.f56621h;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void m() {
        r(d0.e.d.f(false));
        o(this.f56615b);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void p() {
        c cVar = this.f56614a;
        if (cVar != null) {
            cVar.stop();
            this.f56614a.e(this);
        }
    }

    public void r(d0 d0Var) {
        boolean z10;
        String a10 = d0Var.a();
        a10.hashCode();
        char c10 = 65535;
        switch (a10.hashCode()) {
            case -1524638175:
                if (a10.equals("update_input_field_state")) {
                    c10 = 0;
                    break;
                }
                break;
            case -358781964:
                if (a10.equals("apply_messaging_items")) {
                    c10 = 1;
                    break;
                }
                break;
            case 35633838:
                if (a10.equals("show_banner")) {
                    c10 = 2;
                    break;
                }
                break;
            case 64608020:
                if (a10.equals("hide_typing")) {
                    c10 = 3;
                    break;
                }
                break;
            case 99891402:
                if (a10.equals("show_dialog")) {
                    c10 = 4;
                    break;
                }
                break;
            case 381787729:
                if (a10.equals("apply_menu_items")) {
                    c10 = 5;
                    break;
                }
                break;
            case 573178105:
                if (a10.equals("show_typing")) {
                    c10 = 6;
                    break;
                }
                break;
            case 1766276262:
                if (a10.equals("update_connection_state")) {
                    c10 = 7;
                    break;
                }
                break;
            case 1862666772:
                if (a10.equals("navigation")) {
                    c10 = '\b';
                    break;
                }
                break;
        }
        switch (c10) {
            case 0:
                d0.e.d dVar = (d0.e.d) d0Var;
                String c11 = dVar.c();
                if (c11 != null) {
                    this.f56623j.m(c11);
                }
                Boolean e10 = dVar.e();
                if (e10 != null) {
                    this.f56624k.m(e10);
                }
                hp.c b10 = dVar.b();
                if (b10 != null) {
                    this.f56626m.m(b10);
                }
                Integer d10 = dVar.d();
                if (d10 != null) {
                    this.f56625l.m(d10);
                    return;
                } else {
                    this.f56625l.m(131073);
                    return;
                }
            case 1:
                this.f56616c.put(this.f56614a, ((d0.e.a) d0Var).b());
                ArrayList arrayList = new ArrayList();
                for (Map.Entry<c, List<MessagingItem>> entry : this.f56616c.entrySet()) {
                    for (MessagingItem messagingItem : entry.getValue()) {
                        if (messagingItem instanceof MessagingItem.m) {
                            Date a11 = messagingItem.a();
                            String b11 = messagingItem.b();
                            MessagingItem.m mVar = (MessagingItem.m) messagingItem;
                            hp.a c12 = mVar.c();
                            String e11 = mVar.e();
                            List<c.b> d11 = mVar.d();
                            if (this.f56614a != null && entry.getKey().equals(this.f56614a)) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            messagingItem = new MessagingItem.m(a11, b11, c12, e11, d11, z10);
                        }
                        arrayList.add(messagingItem);
                    }
                }
                this.f56619f.m(arrayList);
                this.f56617d.b(arrayList);
                return;
            case 2:
                this.f56628o.m(((d0.c) d0Var).b());
                return;
            case 3:
                this.f56621h.m(new hp.p(false));
                return;
            case 4:
                this.f56629p.m(((d0.d) d0Var).b());
                return;
            case 5:
                this.f56620g.m(((d0.b) d0Var).b());
                return;
            case 6:
                this.f56621h.m(new hp.p(true, ((d0.e.b) d0Var).b()));
                return;
            case 7:
                this.f56622i.m(((d0.e.c) d0Var).b());
                return;
            case '\b':
                this.f56627n.m((d0.a.C0777a) d0Var);
                return;
            default:
                return;
        }
    }
}
