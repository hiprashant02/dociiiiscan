package xf;

import android.app.Activity;
import android.util.Log;
import android.view.View;
import com.android.billingclient.api.Purchase;
import com.lufick.globalappsmodule.billing.ProductSKUType;
import com.lufick.globalappsmodule.exception.GlobalException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import wf.b0;
import wf.f0;
/* compiled from: BillingActivityHandler.java */
/* loaded from: classes4.dex */
public class m {

    /* renamed from: a */
    Activity f54794a;

    /* renamed from: b */
    wf.a f54795b;

    /* renamed from: c */
    public wf.m f54796c;

    /* renamed from: d */
    public HashMap<String, f0> f54797d = new HashMap<>();

    /* compiled from: BillingActivityHandler.java */
    /* loaded from: classes4.dex */
    public class a implements yf.i {

        /* renamed from: a */
        final /* synthetic */ wf.a f54798a;

        a(wf.a aVar) {
            m.this = r1;
            this.f54798a = aVar;
        }

        public /* synthetic */ void g(GlobalException globalException, wf.a aVar) {
            b0.u(m.this.f54794a, globalException.getMessage());
            m.this.c(aVar.h());
        }

        public /* synthetic */ void h(GlobalException globalException) {
            b0.t(m.this.f54794a, globalException);
        }

        public /* synthetic */ void i(Purchase purchase, wf.a aVar) {
            if (purchase != null && purchase.b().size() > 0) {
                aVar.D(purchase.b().get(0), true);
            }
            aVar.v();
            m.this.c(aVar.h());
        }

        @Override // yf.i
        public void a(Purchase purchase) {
            m.this.f54794a.runOnUiThread(new k(this, purchase, this.f54798a));
        }

        @Override // yf.i
        public void b(GlobalException globalException) {
            try {
                if (m.this.f54794a.isDestroyed()) {
                    return;
                }
            } catch (Exception unused) {
            }
            m.this.f54794a.runOnUiThread(new l(this, globalException));
        }

        @Override // yf.i
        public void c(com.android.billingclient.api.f fVar, GlobalException globalException) {
            m.this.f54794a.runOnUiThread(new j(this, globalException, this.f54798a));
        }
    }

    /* compiled from: BillingActivityHandler.java */
    /* loaded from: classes4.dex */
    public class b implements yf.g {

        /* renamed from: a */
        final /* synthetic */ List f54800a;

        /* renamed from: b */
        final /* synthetic */ yf.g f54801b;

        /* renamed from: c */
        final /* synthetic */ ProductSKUType f54802c;

        b(List list, yf.g gVar, ProductSKUType productSKUType) {
            m.this = r1;
            this.f54800a = list;
            this.f54801b = gVar;
            this.f54802c = productSKUType;
        }

        public /* synthetic */ void f(List list, ProductSKUType productSKUType, yf.g gVar, View view) {
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                m.this.b((String) it2.next()).f54276c = false;
            }
            m.this.f54795b.o();
            m.this.d(list, productSKUType, gVar);
        }

        public /* synthetic */ void g(GlobalException globalException, List list, ProductSKUType productSKUType, yf.g gVar) {
            m.this.f54795b.o();
            b0.z(m.this.f54795b.c(), globalException.getMessage(), new o(this, list, productSKUType, gVar));
            if (gVar != null) {
                gVar.b(globalException);
            }
        }

        public /* synthetic */ void h(yf.g gVar, List list) {
            m.this.f54795b.o();
            if (gVar != null) {
                gVar.a(list);
            }
        }

        @Override // yf.g
        public void a(List<com.android.billingclient.api.f> list) {
            for (com.android.billingclient.api.f fVar : list) {
                m.this.b(fVar.b()).f54275b = fVar;
                m.this.b(fVar.b()).f54276c = false;
                Log.e("BILLING", "onQuerySuccess: " + fVar);
            }
            m.this.c(this.f54800a);
            m.this.f54794a.runOnUiThread(new p(this, this.f54801b, list));
        }

        @Override // yf.g
        public void b(GlobalException globalException) {
            vf.b.a(globalException);
            for (String str : this.f54800a) {
                m.this.b(str).f54276c = true;
            }
            m.this.f54794a.runOnUiThread(new n(this, globalException, this.f54800a, this.f54802c, this.f54801b));
        }
    }

    /* compiled from: BillingActivityHandler.java */
    /* loaded from: classes4.dex */
    public class c implements yf.e {

        /* renamed from: a */
        final /* synthetic */ List f54804a;

        c(List list) {
            m.this = r1;
            this.f54804a = list;
        }

        public /* synthetic */ void c(List list, yf.f fVar) {
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                String str = (String) it2.next();
                Purchase y10 = m.this.f54796c.y(fVar.f55202a, str);
                if (y10 != null && y10.b().size() > 0) {
                    m.this.f54795b.D(y10.b().get(0), true);
                } else {
                    m.this.f54795b.D(str, false);
                }
            }
            if (fVar.f55203b.size() > 0) {
                b0.x(m.this.f54794a);
            }
        }

        @Override // yf.e
        public void a(yf.f fVar) {
            m.this.f54794a.runOnUiThread(new q(this, this.f54804a, fVar));
        }

        @Override // yf.e
        public void onError(Exception exc) {
            vf.b.a(exc);
        }
    }

    public m(wf.a aVar) {
        this.f54794a = (Activity) aVar;
        this.f54795b = aVar;
        this.f54796c = new wf.m(this.f54794a, new a(aVar));
    }

    public void a() {
        wf.m mVar = this.f54796c;
        if (mVar != null) {
            mVar.v();
        }
    }

    public synchronized f0 b(String str) {
        if (this.f54797d.containsKey(str)) {
            return this.f54797d.get(str);
        }
        this.f54797d.put(str, new f0(str));
        return this.f54797d.get(str);
    }

    public void c(List<String> list) {
        this.f54796c.x(new c(list));
    }

    public void d(List<String> list, ProductSKUType productSKUType, yf.g gVar) {
        this.f54796c.N(list, productSKUType, new b(list, gVar, productSKUType));
    }
}
