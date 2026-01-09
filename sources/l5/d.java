package l5;

import android.content.Context;
import com.android.billingclient.api.Purchase;
import com.cv.lufick.common.helper.w4;
import com.google.firebase.messaging.FirebaseMessaging;
import com.lufick.globalappsmodule.exception.GlobalException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import wf.b0;
import wf.m;
import yf.e;
import yf.f;
import yf.i;
/* compiled from: PurchaseRestoreHelper.java */
/* loaded from: classes2.dex */
public class d {

    /* renamed from: a  reason: collision with root package name */
    private Context f48256a;

    /* renamed from: b  reason: collision with root package name */
    private m f48257b;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: PurchaseRestoreHelper.java */
    /* loaded from: classes2.dex */
    public class b implements e {
        b() {
        }

        @Override // yf.e
        public void a(f fVar) {
            try {
                d dVar = d.this;
                dVar.e(dVar.f48257b, fVar.f55202a, true);
            } catch (Exception e10) {
                o6.a.h(e10);
            }
        }

        @Override // yf.e
        public void onError(Exception exc) {
            w4.s(exc.getMessage(), "BILLING_UNAVAILABLE");
            w4.s(exc.getMessage(), "Unable to connect billing server");
            o6.a.h(exc);
            d.this.f48257b.v();
        }
    }

    /* compiled from: PurchaseRestoreHelper.java */
    /* loaded from: classes2.dex */
    public static class c {
    }

    public d(Context context) {
        this.f48256a = context;
        m mVar = new m(context, new a());
        this.f48257b = mVar;
        mVar.f54300f = false;
    }

    private static List<String> d() {
        ArrayList arrayList = new ArrayList();
        arrayList.add("com.cv.docscanner.quarterly_11_11_20");
        arrayList.add("com.cv.docscanner.yearly_11_11_20");
        arrayList.add("com.cv.large_amount");
        arrayList.add("com.cv.proversion");
        arrayList.add("com.cv.docscanner.premium_theme");
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e(m mVar, List<Purchase> list, boolean z10) {
        boolean z11;
        if (mVar == null) {
            return;
        }
        boolean b10 = l5.c.b();
        boolean a10 = l5.c.a();
        m5.a aVar = new m5.a();
        if (aVar.b()) {
            z11 = aVar.c();
        } else {
            z11 = false;
        }
        if (z10) {
            com.cv.lufick.common.helper.c.d().f().k("com.cv.docscanner.quarterly_11_11_20", false);
            com.cv.lufick.common.helper.c.d().f().k("com.cv.docscanner.yearly_11_11_20", false);
        }
        HashMap hashMap = new HashMap();
        String str = "";
        for (String str2 : d()) {
            Purchase y10 = mVar.y(list, str2);
            if (y10 != null) {
                hashMap.put(str2, y10.a());
                if (y10.b().contains("com.cv.large_amount")) {
                    com.cv.lufick.common.helper.c.d().f().k("IS_DONATED", true);
                    com.cv.lufick.common.helper.c.d().f().k("com.cv.large_amount", true);
                    w4.p1();
                } else if (y10.b().contains("com.cv.proversion")) {
                    com.cv.lufick.common.helper.c.d().f().k("com.cv.proversion", true);
                    w4.p1();
                    vf.a.c().g(com.lufick.globalappsmodule.theme.a.VIP_PAID_THEME_CHECK, true);
                } else if (y10.b().contains("com.cv.docscanner.premium_theme")) {
                    com.cv.lufick.common.helper.c.d().f().k(com.lufick.globalappsmodule.theme.a.PREMIUM_THEME_PAID_CHECK, true);
                } else if (y10.b().contains("com.cv.docscanner.quarterly_11_11_20")) {
                    com.cv.lufick.common.helper.c.d().f().k("com.cv.docscanner.quarterly_11_11_20", true);
                    if (!y10.g() && y10.b().size() > 0) {
                        str = y10.b().get(0);
                    }
                } else if (y10.b().contains("com.cv.docscanner.yearly_11_11_20")) {
                    com.cv.lufick.common.helper.c.d().f().k("com.cv.docscanner.yearly_11_11_20", true);
                    if (!y10.g() && y10.b().size() > 0) {
                        str = y10.b().get(0);
                    }
                }
            }
        }
        if (!hashMap.isEmpty()) {
            aVar.a(hashMap);
        }
        com.cv.lufick.common.helper.c.d().f().o("SUBSCRIPTION_AUTO_RENEW_CANCELLED_STATE_KEY", str);
        boolean b11 = l5.c.b();
        if (b10 != b11 && b11) {
            to.c.d().p(new c());
        }
        if (a10) {
            if (l5.c.a()) {
                com.cv.lufick.common.helper.c.d().f().k("SUBSCRIPTION_DISABLED_STATE_KEY", false);
            } else {
                com.cv.lufick.common.helper.c.d().f().k("SUBSCRIPTION_DISABLED_STATE_KEY", true);
            }
        }
        try {
            if (w4.W0(com.cv.lufick.common.helper.c.d())) {
                FirebaseMessaging.m().F("pro");
            } else {
                FirebaseMessaging.m().F("free");
            }
        } catch (Exception unused) {
        }
        vf.d.f53907a = l5.c.b();
        if (aVar.b()) {
            boolean c10 = aVar.c();
            if (z11 && !c10) {
                aVar.e();
            }
            aVar.f();
        }
    }

    public void c() {
        m mVar = this.f48257b;
        if (mVar != null) {
            mVar.v();
        }
    }

    public void f() {
        try {
            this.f48257b.x(new b());
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }

    public void g() {
        b0.s(this.f48256a);
    }

    /* compiled from: PurchaseRestoreHelper.java */
    /* loaded from: classes2.dex */
    class a implements i {
        a() {
        }

        @Override // yf.i
        public void a(Purchase purchase) {
        }

        @Override // yf.i
        public void b(GlobalException globalException) {
        }

        @Override // yf.i
        public void c(com.android.billingclient.api.f fVar, GlobalException globalException) {
        }
    }
}
