package zf;

import android.content.res.Configuration;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.android.billingclient.api.Purchase;
import com.lufick.globalappsmodule.R$color;
import com.lufick.globalappsmodule.R$id;
import com.lufick.globalappsmodule.R$layout;
import com.lufick.globalappsmodule.R$string;
import com.lufick.globalappsmodule.billing.ProductSKUType;
import com.lufick.globalappsmodule.exception.GlobalException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import sg.l;
import wf.b0;
import wf.f0;
import wf.m;
import yf.i;
/* compiled from: AbstractDonateActivity.java */
/* loaded from: classes4.dex */
public abstract class e extends com.lufick.globalappsmodule.theme.a {

    /* renamed from: a */
    Toolbar f56736a;

    /* renamed from: b */
    m f56737b;

    /* renamed from: c */
    private HashMap<String, f0> f56738c = new HashMap<>();

    /* renamed from: d */
    private ug.a f56739d;

    /* compiled from: AbstractDonateActivity.java */
    /* loaded from: classes4.dex */
    public class b implements yf.g {
        b() {
            e.this = r1;
        }

        public /* synthetic */ void e(View view) {
            for (String str : e.this.h()) {
                e.this.Q(str).f54276c = false;
            }
            e.this.o();
            e.this.T();
        }

        public /* synthetic */ void f(List list) {
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                com.android.billingclient.api.f fVar = (com.android.billingclient.api.f) it2.next();
                e.this.Q(fVar.b()).f54275b = fVar;
                e.this.Q(fVar.b()).f54276c = false;
            }
            e.this.o();
        }

        @Override // yf.g
        public void a(List<com.android.billingclient.api.f> list) {
            e.this.runOnUiThread(new g(this, list));
        }

        @Override // yf.g
        public void b(GlobalException globalException) {
            vf.b.a(globalException);
            for (String str : e.this.h()) {
                e.this.Q(str).f54276c = true;
            }
            e.this.o();
            b0.z(e.this.f56736a, globalException.getMessage(), new f(this));
        }
    }

    public /* synthetic */ boolean R(View view, sg.c cVar, l lVar, int i10) {
        if (lVar instanceof ag.a) {
            V((ag.a) lVar);
            return false;
        }
        return false;
    }

    public /* synthetic */ void S() {
        this.f56739d.T();
    }

    public /* synthetic */ void lambda$onCreate$0(View view) {
        finish();
    }

    public void O(Purchase purchase) {
        this.f56737b.u(purchase.d(), new c());
    }

    public int P(int i10) {
        switch (i10) {
            case 0:
                return bg.f.a(R$color.blue_grey_500);
            case 1:
                return bg.f.a(R$color.red_500);
            case 2:
                return bg.f.a(R$color.purple_500);
            case 3:
                return bg.f.a(R$color.blue_600);
            case 4:
                return bg.f.a(R$color.green_600);
            case 5:
                return bg.f.a(R$color.teal_500);
            case 6:
                return bg.f.a(R$color.md_amber_500);
            case 7:
                return bg.f.a(R$color.md_pink_600);
            default:
                return bg.f.a(R$color.blue_grey_500);
        }
    }

    public synchronized f0 Q(String str) {
        if (this.f56738c.containsKey(str)) {
            return this.f56738c.get(str);
        }
        this.f56738c.put(str, new f0(str));
        return this.f56738c.get(str);
    }

    public void T() {
        o();
        this.f56737b.N(h(), ProductSKUType.INAPP, new b());
    }

    public void U(String str) {
        Toolbar toolbar = this.f56736a;
        if (toolbar == null) {
            return;
        }
        toolbar.setTitle(str);
    }

    public void V(ag.a aVar) {
        com.android.billingclient.api.f fVar;
        f0 f0Var = aVar.f488a;
        if (f0Var != null && (fVar = f0Var.f54275b) != null) {
            this.f56737b.O(fVar);
        } else if (f0Var != null && !TextUtils.isEmpty(f0Var.f54274a)) {
            this.f56737b.P(aVar.f488a.f54274a, ProductSKUType.INAPP);
        }
    }

    public abstract List<String> h();

    public void o() {
        runOnUiThread(new zf.c(this));
    }

    @Override // com.lufick.globalappsmodule.theme.a, androidx.appcompat.app.d, androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
    }

    @Override // com.lufick.globalappsmodule.theme.a, androidx.fragment.app.j, androidx.activity.ComponentActivity, androidx.core.app.h, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R$layout.activity_donate);
        this.f56737b = new m(this, new a());
        Toolbar toolbar = (Toolbar) findViewById(R$id.toolbar);
        this.f56736a = toolbar;
        toolbar.setTitle("");
        setSupportActionBar(this.f56736a);
        U(bg.f.c(R$string.support_development));
        getSupportActionBar().s(true);
        this.f56736a.setNavigationOnClickListener(new zf.a(this));
        RecyclerView recyclerView = (RecyclerView) findViewById(R$id.donate_item_recycler_view);
        this.f56739d = new ug.a();
        int i10 = 0;
        for (String str : h()) {
            this.f56739d.D0(new ag.a(this, Q(str), P(i10)));
            i10++;
        }
        this.f56739d.q0(new zf.b(this));
        recyclerView.setLayoutManager(new LinearLayoutManager(this, 1, false));
        recyclerView.setAdapter(this.f56739d);
        T();
    }

    @Override // androidx.appcompat.app.d, androidx.fragment.app.j, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        m mVar = this.f56737b;
        if (mVar != null) {
            mVar.v();
        }
    }

    /* compiled from: AbstractDonateActivity.java */
    /* loaded from: classes4.dex */
    public class a implements i {
        a() {
            e.this = r1;
        }

        public /* synthetic */ void e(Purchase purchase) {
            e eVar = e.this;
            b0.v(eVar, eVar.getString(R$string.transaction_successful), e.this.getString(R$string.success_support_development_info));
            if (purchase != null && purchase.c() == 1) {
                for (String str : purchase.b()) {
                    vf.a.c().h(str, str);
                }
                e.this.O(purchase);
            }
            e.this.o();
        }

        @Override // yf.i
        public void a(Purchase purchase) {
            e.this.runOnUiThread(new d(this, purchase));
        }

        @Override // yf.i
        public void b(GlobalException globalException) {
            b0.t(e.this, globalException);
        }

        @Override // yf.i
        public void c(com.android.billingclient.api.f fVar, GlobalException globalException) {
            vf.a.c().h(fVar.b(), fVar.b());
            e.this.o();
            e.this.f56737b.t(fVar.b(), new C0793a());
        }

        /* compiled from: AbstractDonateActivity.java */
        /* renamed from: zf.e$a$a */
        /* loaded from: classes4.dex */
        class C0793a implements yf.d {
            C0793a() {
                a.this = r1;
            }

            @Override // yf.d
            public void onError(Exception exc) {
                vf.b.a(exc);
            }

            @Override // yf.d
            public void onSuccess() {
            }
        }
    }

    /* compiled from: AbstractDonateActivity.java */
    /* loaded from: classes4.dex */
    public class c implements yf.d {
        c() {
            e.this = r1;
        }

        @Override // yf.d
        public void onError(Exception exc) {
            vf.b.a(exc);
        }

        @Override // yf.d
        public void onSuccess() {
        }
    }
}
