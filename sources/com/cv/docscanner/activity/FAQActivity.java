package com.cv.docscanner.activity;

import android.app.Activity;
import android.content.Intent;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.widget.SearchView;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.afollestad.materialdialogs.MaterialDialog;
import com.android.volley.VolleyError;
import com.android.volley.f;
import com.cv.docscanner.R;
import com.cv.docscanner.model.FAQModel;
import com.cv.docscanner.views.d;
import com.cv.lufick.common.helper.q3;
import com.cv.lufick.common.helper.w4;
import com.google.android.material.snackbar.Snackbar;
import com.ironsource.b9;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;
import r4.p;
import r4.q;
import r4.r;
import sg.l;
import sg.m;
import u2.i;
import u2.o;
import xg.h;
/* loaded from: classes.dex */
public class FAQActivity extends com.cv.lufick.common.activity.b implements h, xg.d<com.cv.docscanner.views.d> {

    /* renamed from: a */
    Toolbar f11125a;

    /* renamed from: b */
    RecyclerView f11126b;

    /* renamed from: c */
    TextView f11127c;

    /* renamed from: d */
    SearchView f11128d;

    /* renamed from: e */
    Activity f11129e;

    /* renamed from: f */
    ArrayList<com.cv.docscanner.views.d> f11130f;

    /* renamed from: g */
    ug.a<com.cv.docscanner.views.d> f11131g;

    /* renamed from: h */
    Snackbar f11132h;

    /* renamed from: i */
    public String f11133i = "https://cvinfotech.zendesk.com/api/v2/help_center/en-us/sections/115000437991-Doc-Scanner/articles.json";

    /* loaded from: classes.dex */
    public class a extends i {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(int i10, String str, JSONObject jSONObject, f.b bVar, f.a aVar) {
            super(i10, str, jSONObject, bVar, aVar);
            FAQActivity.this = r7;
        }

        @Override // com.android.volley.Request
        public Map<String, String> n() {
            HashMap hashMap = new HashMap();
            hashMap.put("Content-Type", "application/json; charset=utf-8");
            return hashMap;
        }
    }

    /* loaded from: classes.dex */
    public class b extends xg.a<com.cv.docscanner.views.d> {
        b() {
            FAQActivity.this = r1;
        }

        @Override // xg.a, xg.c
        public View a(RecyclerView.e0 e0Var) {
            if (e0Var instanceof d.a) {
                return ((d.a) e0Var).f12438c;
            }
            return null;
        }

        @Override // xg.a
        /* renamed from: d */
        public void c(View view, int i10, sg.b<com.cv.docscanner.views.d> bVar, com.cv.docscanner.views.d dVar) {
            FAQActivity.this.f0(dVar.f12436a);
        }
    }

    /* loaded from: classes.dex */
    public class c implements m.a<com.cv.docscanner.views.d> {
        c() {
            FAQActivity.this = r1;
        }

        @Override // sg.m.a
        /* renamed from: b */
        public boolean a(com.cv.docscanner.views.d dVar, CharSequence charSequence) {
            return dVar.f12436a.title.toLowerCase().contains(charSequence.toString().toLowerCase());
        }
    }

    /* loaded from: classes.dex */
    public class d implements SearchView.m {
        d() {
            FAQActivity.this = r1;
        }

        @Override // androidx.appcompat.widget.SearchView.m
        public boolean onQueryTextChange(String str) {
            if (TextUtils.isEmpty(str)) {
                FAQActivity.this.b0();
                return false;
            }
            FAQActivity.this.f11131g.F0(str);
            return false;
        }

        @Override // androidx.appcompat.widget.SearchView.m
        public boolean onQueryTextSubmit(String str) {
            if (TextUtils.isEmpty(str)) {
                FAQActivity.this.b0();
                return false;
            }
            FAQActivity.this.f11131g.F0(str);
            return false;
        }
    }

    /* loaded from: classes.dex */
    public class e implements MenuItem.OnActionExpandListener {
        e() {
            FAQActivity.this = r1;
        }

        @Override // android.view.MenuItem.OnActionExpandListener
        public boolean onMenuItemActionCollapse(MenuItem menuItem) {
            FAQActivity.this.b0();
            return true;
        }

        @Override // android.view.MenuItem.OnActionExpandListener
        public boolean onMenuItemActionExpand(MenuItem menuItem) {
            return true;
        }
    }

    /* renamed from: S */
    public void Y(JSONObject jSONObject, MaterialDialog materialDialog) {
        if (jSONObject != null) {
            try {
                JSONArray jSONArray = jSONObject.getJSONArray("articles");
                for (int i10 = 0; i10 < jSONArray.length(); i10++) {
                    FAQModel fAQModel = new FAQModel();
                    fAQModel.article_id = jSONArray.getJSONObject(i10).getString("id");
                    fAQModel.body = jSONArray.getJSONObject(i10).getString(b9.h.E0);
                    fAQModel.title = jSONArray.getJSONObject(i10).getString(b9.h.D0);
                    fAQModel.html_url = jSONArray.getJSONObject(i10).getString("html_url");
                    fAQModel.name = jSONArray.getJSONObject(i10).getString("name");
                    fAQModel.position = Integer.parseInt(jSONArray.getJSONObject(i10).getString(b9.h.L));
                    fAQModel.section_id = jSONArray.getJSONObject(i10).getString("section_id");
                    fAQModel.url = jSONArray.getJSONObject(i10).getString("url");
                    this.f11130f.add(new com.cv.docscanner.views.d(fAQModel));
                }
                w4.k(materialDialog);
                d0();
            } catch (Exception e10) {
                o6.a.h(e10);
            }
        }
    }

    private void T() {
        if (X(this.f11129e)) {
            U();
            return;
        }
        Snackbar snackbar = this.f11132h;
        if (snackbar != null && snackbar.L()) {
            this.f11132h.y();
        }
        e0();
    }

    private void U() {
        o.a(this.f11129e).a(new a(0, this.f11133i, null, new p(this, w4.C1(this.f11129e, q3.e(R.string.loading_with_dots))), new q(this)));
    }

    private void V(int i10) {
        if (i10 > 0) {
            this.f11126b.setVisibility(0);
            this.f11127c.setVisibility(8);
            return;
        }
        this.f11126b.setVisibility(8);
        this.f11127c.setVisibility(0);
    }

    private void W() {
        this.f11129e = this;
        this.f11125a = (Toolbar) findViewById(R.id.faq_toolbar);
        this.f11126b = (RecyclerView) findViewById(R.id.faq_recyclerview);
        this.f11127c = (TextView) findViewById(R.id.no_result_found_txt);
        this.f11130f = new ArrayList<>();
        this.f11131g = new ug.a<>();
    }

    public static boolean X(Activity activity) {
        NetworkInfo activeNetworkInfo = ((ConnectivityManager) activity.getSystemService("connectivity")).getActiveNetworkInfo();
        if (activeNetworkInfo != null && activeNetworkInfo.isConnected()) {
            return true;
        }
        return false;
    }

    public /* synthetic */ void Z(VolleyError volleyError) {
        o6.a.h(volleyError.getCause());
        Toast.makeText(this.f11129e, volleyError.getMessage(), 0).show();
    }

    public /* synthetic */ void a0(View view) {
        T();
    }

    public void b0() {
        V(this.f11130f.size());
        ug.a<com.cv.docscanner.views.d> aVar = this.f11131g;
        if (aVar != null) {
            aVar.E0();
            this.f11131g.C0(this.f11130f);
            this.f11131g.notifyDataSetChanged();
        }
    }

    private void c0(MenuItem menuItem) {
        this.f11128d.setOnQueryTextListener(new d());
        menuItem.setOnActionExpandListener(new e());
    }

    private void d0() {
        this.f11131g.C0(this.f11130f);
        this.f11131g.q0(this);
        this.f11126b.setAdapter(this.f11131g);
        this.f11126b.setLayoutManager(new LinearLayoutManager(this.f11129e, 1, false));
        this.f11131g.n0(new b());
        this.f11131g.L0().b(new c());
        this.f11131g.L0().c(this);
    }

    private void e0() {
        Snackbar r02 = Snackbar.o0(this.f11126b, q3.e(R.string.no_internet_connection), -2).r0(q3.e(R.string.retry), new r(this));
        this.f11132h = r02;
        r02.Y();
    }

    public void f0(FAQModel fAQModel) {
        if (fAQModel != null) {
            Intent intent = new Intent(this.f11129e, HelpOrFAQWebViewActivity.class);
            intent.putExtra("WEB_VIEW_ACTIVITY_URL", fAQModel.html_url);
            startActivity(intent);
        }
    }

    public /* synthetic */ void lambda$setToolbar$0(View view) {
        finish();
    }

    private void setToolbar() {
        this.f11125a.setTitle("");
        this.f11125a.setTitle(q3.e(R.string.faq));
        setSupportActionBar(this.f11125a);
        getSupportActionBar().s(true);
        this.f11125a.setNavigationOnClickListener(new r4.o(this));
    }

    @Override // xg.d
    public void g(CharSequence charSequence, List<com.cv.docscanner.views.d> list) {
        V(list.size());
    }

    @Override // xg.h
    public boolean k(View view, sg.c cVar, l lVar, int i10) {
        if (lVar instanceof com.cv.docscanner.views.d) {
            f0(((com.cv.docscanner.views.d) lVar).f12436a);
            return false;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.cv.lufick.common.activity.b, com.lufick.globalappsmodule.theme.a, androidx.fragment.app.j, androidx.activity.ComponentActivity, androidx.core.app.h, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_faq);
        W();
        setToolbar();
        T();
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        ih.b.b(getMenuInflater(), this, R.menu.search_refresh_menu, menu, true);
        MenuItem findItem = menu.findItem(R.id.action_search);
        this.f11128d = (SearchView) findItem.getActionView();
        c0(findItem);
        return super.onCreateOptionsMenu(menu);
    }

    @Override // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() == R.id.action_refresh) {
            T();
        }
        return super.onOptionsItemSelected(menuItem);
    }

    @Override // xg.d
    public void A() {
    }
}
