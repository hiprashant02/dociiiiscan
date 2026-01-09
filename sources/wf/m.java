package wf;

import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import com.afollestad.materialdialogs.MaterialDialog;
import com.android.billingclient.api.Purchase;
import com.android.billingclient.api.c;
import com.android.billingclient.api.f;
import com.android.billingclient.api.g;
import com.lufick.globalappsmodule.R$string;
import com.lufick.globalappsmodule.billing.ProductSKUType;
import com.lufick.globalappsmodule.exception.GlobalException;
import com.microsoft.identity.common.java.authscheme.TokenAuthenticationScheme;
import java.util.ArrayList;
import java.util.List;
import javax.mail.internet.HeaderTokenizer;
/* compiled from: BillingHelper.java */
/* loaded from: classes4.dex */
public class m implements s2.i {

    /* renamed from: h */
    public static final Object f54294h = new Object();

    /* renamed from: a */
    private com.android.billingclient.api.a f54295a;

    /* renamed from: b */
    private Context f54296b;

    /* renamed from: d */
    private yf.i f54298d;

    /* renamed from: e */
    private com.android.billingclient.api.f f54299e;

    /* renamed from: c */
    public boolean f54297c = false;

    /* renamed from: f */
    public boolean f54300f = true;

    /* renamed from: g */
    List<Purchase> f54301g = new ArrayList();

    /* compiled from: BillingHelper.java */
    /* loaded from: classes4.dex */
    public class a implements s2.c {

        /* renamed from: a */
        final /* synthetic */ yf.b f54302a;

        a(yf.b bVar) {
            m.this = r1;
            this.f54302a = bVar;
        }

        @Override // s2.c
        public void onBillingServiceDisconnected() {
            m mVar = m.this;
            mVar.f54297c = false;
            this.f54302a.b(new GlobalException(mVar.f54296b.getString(R$string.unable_to_connect_billing_server), false));
        }

        @Override // s2.c
        public void onBillingSetupFinished(com.android.billingclient.api.d dVar) {
            if (dVar == null) {
                return;
            }
            String a10 = dVar.a();
            int b10 = dVar.b();
            if (b10 == 0) {
                m.this.f54297c = true;
                this.f54302a.a();
                return;
            }
            m.this.f54297c = false;
            this.f54302a.b(m.A(b10, a10));
        }
    }

    /* compiled from: BillingHelper.java */
    /* loaded from: classes4.dex */
    public class b implements yf.b {

        /* renamed from: a */
        final /* synthetic */ yf.c f54304a;

        b(yf.c cVar) {
            m.this = r1;
            this.f54304a = cVar;
        }

        public /* synthetic */ void d(yf.c cVar) {
            m.this.C(cVar);
        }

        @Override // yf.b
        public void a() {
            this.f54304a.a();
        }

        @Override // yf.b
        public void b(GlobalException globalException) {
            vf.b.a(globalException);
            b0.y(m.this.f54296b, m.this.f54296b.getString(R$string.error), globalException.getMessage(), new n(this, this.f54304a));
        }
    }

    /* compiled from: BillingHelper.java */
    /* loaded from: classes4.dex */
    class c implements yf.a {
        c() {
            m.this = r1;
        }

        @Override // yf.a
        public void a(GlobalException globalException, Purchase purchase) {
            vf.b.a(globalException);
            m.this.f54298d.b(globalException);
        }

        @Override // yf.a
        public void b(Purchase purchase) {
            m.this.f54298d.a(purchase);
        }
    }

    /* compiled from: BillingHelper.java */
    /* loaded from: classes4.dex */
    public class d implements yf.b {

        /* renamed from: a */
        final /* synthetic */ ProductSKUType f54307a;

        /* renamed from: b */
        final /* synthetic */ List f54308b;

        /* renamed from: c */
        final /* synthetic */ yf.g f54309c;

        d(ProductSKUType productSKUType, List list, yf.g gVar) {
            m.this = r1;
            this.f54307a = productSKUType;
            this.f54308b = list;
            this.f54309c = gVar;
        }

        public static /* synthetic */ void e(com.android.billingclient.api.d dVar, yf.g gVar, List list) {
            if (dVar == null) {
                gVar.b(new GlobalException("Error : SkuDetailsResponse is empty", true));
                return;
            }
            int b10 = dVar.b();
            String a10 = dVar.a();
            if (b10 == 0 && list != null && list.size() > 0) {
                Log.i("BillingHelper", "onSkuDetailsResponse: " + b10 + TokenAuthenticationScheme.SCHEME_DELIMITER + a10);
                gVar.a(list);
                return;
            }
            gVar.b(m.A(b10, a10));
        }

        public static /* synthetic */ void f(yf.g gVar, com.android.billingclient.api.d dVar, List list) {
            new Handler(Looper.getMainLooper()).post(new p(dVar, gVar, list));
        }

        @Override // yf.b
        public void a() {
            String str;
            if (this.f54307a == ProductSKUType.SUBSCRIPTION) {
                str = "subs";
            } else {
                str = "inapp";
            }
            ArrayList arrayList = new ArrayList();
            for (String str2 : this.f54308b) {
                arrayList.add(g.b.a().b(str2).c(str).a());
            }
            m.this.f54295a.g(com.android.billingclient.api.g.a().b(arrayList).a(), new o(this.f54309c));
        }

        @Override // yf.b
        public void b(GlobalException globalException) {
            this.f54309c.b(globalException);
        }
    }

    /* compiled from: BillingHelper.java */
    /* loaded from: classes4.dex */
    public class e implements yf.g {
        e() {
            m.this = r1;
        }

        @Override // yf.g
        public void a(List<com.android.billingclient.api.f> list) {
            if (list.size() > 0) {
                m.this.O(list.get(0));
            }
        }

        @Override // yf.g
        public void b(GlobalException globalException) {
            vf.b.a(globalException);
            b0.u(m.this.f54296b, globalException.getMessage());
        }
    }

    /* compiled from: BillingHelper.java */
    /* loaded from: classes4.dex */
    public class f implements yf.g {

        /* renamed from: a */
        final /* synthetic */ MaterialDialog f54312a;

        /* renamed from: b */
        final /* synthetic */ f.e f54313b;

        /* renamed from: c */
        final /* synthetic */ String f54314c;

        f(MaterialDialog materialDialog, f.e eVar, String str) {
            m.this = r1;
            this.f54312a = materialDialog;
            this.f54313b = eVar;
            this.f54314c = str;
        }

        @Override // yf.g
        public void a(List<com.android.billingclient.api.f> list) {
            vf.c.b(this.f54312a);
            if (list.size() > 0) {
                String b10 = this.f54313b.b();
                ArrayList arrayList = new ArrayList();
                arrayList.add(c.b.a().c(list.get(0)).b(b10).a());
                Purchase w10 = m.this.w();
                c.a b11 = com.android.billingclient.api.c.a().b(arrayList);
                if (w10 != null) {
                    if (w10.b().contains(this.f54314c)) {
                        return;
                    }
                    b11.c(c.C0145c.a().b(w10.d()).d(5).a());
                }
                m.this.f54295a.e((Activity) m.this.f54296b, b11.a());
            }
        }

        @Override // yf.g
        public void b(GlobalException globalException) {
            vf.c.b(this.f54312a);
            vf.b.a(globalException);
            b0.u(m.this.f54296b, globalException.getMessage());
        }
    }

    /* compiled from: BillingHelper.java */
    /* loaded from: classes4.dex */
    public class g implements yf.b {

        /* renamed from: a */
        final /* synthetic */ yf.e f54316a;

        g(yf.e eVar) {
            m.this = r1;
            this.f54316a = eVar;
        }

        public /* synthetic */ yf.f e() {
            yf.f fVar;
            synchronized (m.f54294h) {
                new ArrayList();
                List<Purchase> z10 = m.this.z();
                fVar = new yf.f();
                for (Purchase purchase : z10) {
                    m.this.s(purchase, fVar);
                }
            }
            return fVar;
        }

        public static /* synthetic */ Object f(yf.e eVar, m2.e eVar2) {
            if (!eVar2.m() && eVar2.j() != null) {
                eVar.a((yf.f) eVar2.j());
                return null;
            } else if (eVar2.i() != null) {
                eVar.onError(eVar2.i());
                return null;
            } else {
                return null;
            }
        }

        @Override // yf.b
        public void a() {
            m2.e.d(new q(this)).g(new r(this.f54316a), m2.e.f48664k);
        }

        @Override // yf.b
        public void b(GlobalException globalException) {
            this.f54316a.onError(globalException);
        }
    }

    /* compiled from: BillingHelper.java */
    /* loaded from: classes4.dex */
    public class h implements yf.e {

        /* renamed from: a */
        final /* synthetic */ String f54318a;

        /* renamed from: b */
        final /* synthetic */ yf.d f54319b;

        h(String str, yf.d dVar) {
            m.this = r1;
            this.f54318a = str;
            this.f54319b = dVar;
        }

        @Override // yf.e
        public void a(yf.f fVar) {
            Purchase y10 = m.this.y(fVar.f55202a, this.f54318a);
            if (y10 != null) {
                m.this.u(y10.d(), this.f54319b);
            } else {
                this.f54319b.onError(new GlobalException("Error : Unable to find purchase item info for consume", true));
            }
        }

        @Override // yf.e
        public void onError(Exception exc) {
            this.f54319b.onError(exc);
        }
    }

    public m(Context context, yf.i iVar) {
        this.f54296b = context;
        this.f54298d = iVar;
    }

    public static GlobalException A(int i10, String str) {
        boolean z10;
        String str2 = "Error code:" + i10 + " | " + str;
        vf.b.b(str2);
        String str3 = " \n" + str2;
        if (!vf.c.j()) {
            str3 = str3 + " \n" + vf.a.e(R$string.network_not_available);
            z10 = false;
        } else {
            z10 = true;
        }
        if (i10 != 12) {
            switch (i10) {
                case HeaderTokenizer.Token.COMMENT /* -3 */:
                    return new GlobalException("Error : " + str + str3, false);
                case -2:
                    return new GlobalException("Error : FEATURE_NOT_SUPPORTED", true);
                case -1:
                    return new GlobalException("Error : SERVICE_DISCONNECTED" + str3, z10);
                case 0:
                    return new GlobalException("Error : Unknown Error with response ok", true);
                case 1:
                    return new GlobalException("Purchase cancelled by user", false);
                case 2:
                    return new GlobalException("Error : SERVICE_UNAVAILABLE" + str3, z10);
                case 3:
                    return new GlobalException("Error : BILLING_UNAVAILABLE" + str3, false);
                case 4:
                    return new GlobalException("Error : ITEM_UNAVAILABLE" + str3, true);
                case 5:
                    return new GlobalException("Error : DEVELOPER_ERROR" + str3, true);
                case 6:
                    return new GlobalException("Error : UNKNOWN_ERROR" + str3, z10);
                case 7:
                    return new GlobalException.PurchaseItemAlreadyOwnedException("This item is already purchased, Please purchase another item.");
                case 8:
                    return new GlobalException("Error : ITEM_NOT_OWNED", true);
                default:
                    Log.wtf("BillingHelper", "onSkuDetailsResponse: " + i10 + TokenAuthenticationScheme.SCHEME_DELIMITER + str);
                    return new GlobalException("Error :" + i10 + TokenAuthenticationScheme.SCHEME_DELIMITER + str + str3, z10);
            }
        }
        return new GlobalException("Error : " + vf.a.e(R$string.network_not_available), false);
    }

    private synchronized void B(yf.b bVar) {
        try {
            if (this.f54295a == null) {
                this.f54295a = com.android.billingclient.api.a.f(this.f54296b).b().d(this).a();
            }
            if (this.f54297c) {
                bVar.a();
            } else {
                this.f54295a.i(new a(bVar));
            }
        } catch (Exception e10) {
            bVar.b(new GlobalException("Unknown Error", e10, true));
        }
    }

    public static /* synthetic */ void D(Purchase purchase, yf.a aVar, com.android.billingclient.api.d dVar) {
        int b10 = dVar.b();
        String a10 = dVar.a();
        if (b10 == 0) {
            Log.e("BillingHelper", "Acknowledge purchase Success- " + purchase);
            aVar.b(purchase);
            return;
        }
        Log.e("BillingHelper", "Acknowledge purchase Error- " + purchase);
        aVar.a(A(b10, a10), purchase);
    }

    public static /* synthetic */ void E(Purchase purchase, yf.f fVar, bg.g gVar, com.android.billingclient.api.d dVar) {
        int b10 = dVar.b();
        String a10 = dVar.a();
        if (b10 == 0) {
            Log.e("BillingHelper", "Acknowledge purchase Success- " + purchase);
            fVar.f55202a.add(purchase);
        } else {
            Log.e("BillingHelper", "Acknowledge purchase Error- " + purchase);
            vf.b.a(A(b10, a10));
        }
        gVar.a();
    }

    public static /* synthetic */ void F(com.android.billingclient.api.d dVar, yf.d dVar2) {
        int b10 = dVar.b();
        String a10 = dVar.a();
        if (b10 == 0) {
            dVar2.onSuccess();
        } else {
            dVar2.onError(A(b10, a10));
        }
    }

    public static /* synthetic */ void G(yf.d dVar, com.android.billingclient.api.d dVar2, String str) {
        new Handler(Looper.getMainLooper()).post(new l(dVar2, dVar));
    }

    public /* synthetic */ void H(String str, yf.d dVar) {
        try {
            this.f54295a.b(s2.d.b().b(str).a(), new k(dVar));
        } catch (Exception e10) {
            dVar.onError(e10);
        }
    }

    public static /* synthetic */ void I(List list, bg.g gVar, com.android.billingclient.api.d dVar, List list2) {
        if (list2.size() > 0) {
            list.addAll(list2);
        }
        gVar.a();
    }

    public /* synthetic */ void J(List list, bg.g gVar, com.android.billingclient.api.d dVar, List list2) {
        if (list2.size() > 0) {
            list.addAll(list2);
            this.f54301g.clear();
            this.f54301g.addAll(list2);
        }
        gVar.a();
    }

    public /* synthetic */ void K(String str, ProductSKUType productSKUType) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(str);
        N(arrayList, productSKUType, new e());
    }

    public /* synthetic */ void L(com.android.billingclient.api.f fVar) {
        this.f54299e = fVar;
        ArrayList arrayList = new ArrayList();
        arrayList.add(c.b.a().c(fVar).a());
        com.android.billingclient.api.c a10 = com.android.billingclient.api.c.a().b(arrayList).a();
        Context context = this.f54296b;
        if (context instanceof Activity) {
            this.f54295a.e((Activity) context, a10);
        }
    }

    public /* synthetic */ void M(String str, f.e eVar) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(str);
        N(arrayList, ProductSKUType.SUBSCRIPTION, new f(vf.c.n((Activity) this.f54296b), eVar, str));
    }

    public void s(Purchase purchase, yf.f fVar) {
        if (purchase.c() == 1) {
            if (!purchase.f()) {
                Log.e("BillingHelper", "Start Acknowledge purchase - " + purchase);
                try {
                    s2.a a10 = s2.a.b().b(purchase.d()).a();
                    bg.g gVar = new bg.g();
                    this.f54295a.a(a10, new j(purchase, fVar, gVar));
                    gVar.b();
                    return;
                } catch (Exception e10) {
                    vf.b.a(e10);
                    return;
                }
            }
            fVar.f55202a.add(purchase);
        } else if (purchase.c() == 2) {
            fVar.f55203b.add(purchase);
        }
    }

    public Purchase w() {
        if (this.f54301g.size() > 0) {
            return this.f54301g.get(0);
        }
        return null;
    }

    public List<Purchase> z() {
        ArrayList arrayList = new ArrayList();
        bg.g gVar = new bg.g();
        this.f54295a.h(s2.j.a().b("inapp").a(), new wf.f(arrayList, gVar));
        gVar.b();
        bg.g gVar2 = new bg.g();
        this.f54295a.h(s2.j.a().b("subs").a(), new wf.g(this, arrayList, gVar2));
        gVar2.b();
        return arrayList;
    }

    public void C(yf.c cVar) {
        B(new b(cVar));
    }

    public void N(List<String> list, ProductSKUType productSKUType, yf.g gVar) {
        B(new d(productSKUType, list, gVar));
    }

    public void O(com.android.billingclient.api.f fVar) {
        C(new wf.e(this, fVar));
    }

    public void P(String str, ProductSKUType productSKUType) {
        C(new wf.d(this, str, productSKUType));
    }

    public void Q(String str, f.e eVar) {
        if (!(this.f54296b instanceof Activity)) {
            return;
        }
        C(new wf.h(this, str, eVar));
    }

    @Override // s2.i
    public void a(com.android.billingclient.api.d dVar, List<Purchase> list) {
        yf.i iVar;
        if (!this.f54300f || !(this.f54296b instanceof Activity)) {
            return;
        }
        if (dVar == null) {
            GlobalException globalException = new GlobalException("Purchase Error : Unknown Error", true);
            vf.b.a(globalException);
            this.f54298d.b(globalException);
            return;
        }
        int b10 = dVar.b();
        String a10 = dVar.a();
        if (b10 == 0) {
            if (list != null && list.size() > 0) {
                for (Purchase purchase : list) {
                    r(purchase, new c());
                }
                return;
            }
            this.f54298d.a(null);
            return;
        }
        GlobalException A = A(b10, a10);
        if (A instanceof GlobalException.PurchaseItemAlreadyOwnedException) {
            com.android.billingclient.api.f fVar = this.f54299e;
            if (fVar != null && (iVar = this.f54298d) != null) {
                iVar.c(fVar, A);
                return;
            }
            return;
        }
        vf.b.a(A);
        this.f54298d.b(A);
    }

    public void r(Purchase purchase, yf.a aVar) {
        if (this.f54295a == null) {
            return;
        }
        if (purchase.c() == 1) {
            if (!purchase.f()) {
                Log.e("BillingHelper", "Start Acknowledge purchase - " + purchase);
                try {
                    this.f54295a.a(s2.a.b().b(purchase.d()).a(), new wf.c(purchase, aVar));
                    return;
                } catch (Exception e10) {
                    aVar.a(new GlobalException("Unknown Error", e10, true), purchase);
                    return;
                }
            }
            aVar.b(purchase);
        } else if (purchase.c() == 2) {
            Log.e("BillingHelper", "We got a pending purchase - " + purchase);
            aVar.a(new GlobalException.PendingPurchaseException(this.f54296b.getString(R$string.pending_transaction), this.f54296b.getString(R$string.your_purchase_is_in_pending_state)), purchase);
        }
    }

    public void t(String str, yf.d dVar) {
        x(new h(str, dVar));
    }

    public void u(String str, yf.d dVar) {
        C(new i(this, str, dVar));
    }

    public void v() {
        if (this.f54295a == null) {
            return;
        }
        try {
            Log.d("BillingHelper", "ON_DESTROY");
            if (this.f54295a.d()) {
                Log.d("BillingHelper", "BillingClient can only be used once -- closing connection");
                this.f54295a.c();
                this.f54295a = null;
                this.f54297c = false;
            }
        } catch (Exception e10) {
            vf.b.a(e10);
        }
    }

    public void x(yf.e eVar) {
        B(new g(eVar));
    }

    public Purchase y(List<Purchase> list, String str) {
        for (Purchase purchase : list) {
            if (purchase.b().contains(str)) {
                return purchase;
            }
        }
        return null;
    }
}
