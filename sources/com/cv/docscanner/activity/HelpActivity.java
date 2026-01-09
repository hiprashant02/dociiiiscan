package com.cv.docscanner.activity;

import android.app.Activity;
import android.content.Intent;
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
import r4.s;
import r4.t;
import sg.l;
import sg.m;
import u2.i;
import u2.o;
import xg.h;
/* loaded from: classes.dex */
public class HelpActivity extends com.cv.lufick.common.activity.b implements h, xg.d<com.cv.docscanner.views.d> {

    /* renamed from: a */
    Toolbar f11139a;

    /* renamed from: b */
    RecyclerView f11140b;

    /* renamed from: c */
    TextView f11141c;

    /* renamed from: d */
    SearchView f11142d;

    /* renamed from: e */
    Activity f11143e;

    /* renamed from: f */
    ArrayList<com.cv.docscanner.views.d> f11144f;

    /* renamed from: g */
    ug.a<com.cv.docscanner.views.d> f11145g;

    /* renamed from: h */
    Snackbar f11146h;

    /* renamed from: i */
    public String f11147i = "https://cvinfotech.zendesk.com/api/v2/help_center/en-us/sections/4405689040397-Doc-Scanner/articles.json";

    /* loaded from: classes.dex */
    public class a implements f.b<JSONObject> {

        /* renamed from: a */
        final /* synthetic */ MaterialDialog f11148a;

        a(MaterialDialog materialDialog) {
            HelpActivity.this = r1;
            this.f11148a = materialDialog;
        }

        @Override // com.android.volley.f.b
        /* renamed from: b */
        public void a(JSONObject jSONObject) {
            HelpActivity.this.R(jSONObject, this.f11148a);
        }
    }

    /* loaded from: classes.dex */
    public class b implements f.a {
        b() {
            HelpActivity.this = r1;
        }

        @Override // com.android.volley.f.a
        public void b(VolleyError volleyError) {
            o6.a.h(volleyError.getCause());
            Toast.makeText(HelpActivity.this.f11143e, volleyError.getMessage(), 0).show();
        }
    }

    /* loaded from: classes.dex */
    public class c extends i {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(int i10, String str, JSONObject jSONObject, f.b bVar, f.a aVar) {
            super(i10, str, jSONObject, bVar, aVar);
            HelpActivity.this = r7;
        }

        @Override // com.android.volley.Request
        public Map<String, String> n() {
            HashMap hashMap = new HashMap();
            hashMap.put("Content-Type", "application/json; charset=utf-8");
            return hashMap;
        }
    }

    /* loaded from: classes.dex */
    public class d extends xg.a<com.cv.docscanner.views.d> {
        d() {
            HelpActivity.this = r1;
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
            HelpActivity.this.b0(dVar.f12436a);
        }
    }

    /* loaded from: classes.dex */
    public class e implements m.a<com.cv.docscanner.views.d> {
        e() {
            HelpActivity.this = r1;
        }

        @Override // sg.m.a
        /* renamed from: b */
        public boolean a(com.cv.docscanner.views.d dVar, CharSequence charSequence) {
            return dVar.f12436a.title.toLowerCase().contains(charSequence.toString().toLowerCase());
        }
    }

    /* loaded from: classes.dex */
    public class f implements SearchView.m {
        f() {
            HelpActivity.this = r1;
        }

        @Override // androidx.appcompat.widget.SearchView.m
        public boolean onQueryTextChange(String str) {
            if (TextUtils.isEmpty(str)) {
                HelpActivity.this.X();
                return false;
            }
            HelpActivity.this.f11145g.F0(str);
            return false;
        }

        @Override // androidx.appcompat.widget.SearchView.m
        public boolean onQueryTextSubmit(String str) {
            if (TextUtils.isEmpty(str)) {
                HelpActivity.this.X();
                return false;
            }
            HelpActivity.this.f11145g.F0(str);
            return false;
        }
    }

    /* loaded from: classes.dex */
    public class g implements MenuItem.OnActionExpandListener {
        g() {
            HelpActivity.this = r1;
        }

        @Override // android.view.MenuItem.OnActionExpandListener
        public boolean onMenuItemActionCollapse(MenuItem menuItem) {
            HelpActivity.this.X();
            return true;
        }

        @Override // android.view.MenuItem.OnActionExpandListener
        public boolean onMenuItemActionExpand(MenuItem menuItem) {
            return true;
        }
    }

    public void R(JSONObject jSONObject, MaterialDialog materialDialog) {
        if (jSONObject != null) {
            try {
                JSONArray jSONArray = jSONObject.getJSONArray("articles");
                if (jSONArray.length() > 0 && this.f11144f.size() > 0) {
                    this.f11144f.clear();
                }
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
                    this.f11144f.add(new com.cv.docscanner.views.d(fAQModel));
                }
                Z();
                w4.k(materialDialog);
            } catch (Exception e10) {
                o6.a.h(e10);
            }
        }
    }

    private void S() {
        if (FAQActivity.X(this.f11143e)) {
            T();
            return;
        }
        Snackbar snackbar = this.f11146h;
        if (snackbar != null && snackbar.L()) {
            this.f11146h.y();
        }
        a0();
    }

    private void T() {
        o.a(this.f11143e).a(new c(0, this.f11147i, null, new a(w4.C1(this.f11143e, q3.e(R.string.loading_with_dots))), new b()));
    }

    private void U(int i10) {
        if (i10 > 0) {
            this.f11140b.setVisibility(0);
            this.f11141c.setVisibility(8);
            return;
        }
        this.f11140b.setVisibility(8);
        this.f11141c.setVisibility(0);
    }

    private void V() {
        this.f11143e = this;
        this.f11139a = (Toolbar) findViewById(R.id.help_toolbar);
        this.f11140b = (RecyclerView) findViewById(R.id.help_recyclerview);
        this.f11141c = (TextView) findViewById(R.id.no_help_text_found_txt);
        this.f11144f = new ArrayList<>();
        this.f11145g = new ug.a<>();
    }

    public /* synthetic */ void W(View view) {
        S();
    }

    public void X() {
        U(this.f11144f.size());
        ug.a<com.cv.docscanner.views.d> aVar = this.f11145g;
        if (aVar != null) {
            aVar.E0();
            this.f11145g.C0(this.f11144f);
            this.f11145g.notifyDataSetChanged();
        }
    }

    private void Y(MenuItem menuItem) {
        this.f11142d.setOnQueryTextListener(new f());
        menuItem.setOnActionExpandListener(new g());
    }

    private void Z() {
        if (this.f11145g.getItemCount() > 0) {
            this.f11145g.E0();
        }
        this.f11145g.C0(this.f11144f);
        this.f11145g.q0(this);
        this.f11140b.setAdapter(this.f11145g);
        this.f11140b.setLayoutManager(new LinearLayoutManager(this.f11143e, 1, false));
        this.f11145g.n0(new d());
        this.f11145g.L0().b(new e());
        this.f11145g.L0().c(this);
    }

    private void a0() {
        Snackbar r02 = Snackbar.o0(this.f11140b, q3.e(R.string.no_internet_connection), -2).r0(q3.e(R.string.retry), new s(this));
        this.f11146h = r02;
        r02.Y();
    }

    public void b0(FAQModel fAQModel) {
        if (fAQModel != null) {
            Intent intent = new Intent(this.f11143e, HelpOrFAQWebViewActivity.class);
            intent.putExtra("WEB_VIEW_ACTIVITY_URL", fAQModel.html_url);
            startActivity(intent);
        }
    }

    public /* synthetic */ void lambda$setToolbar$0(View view) {
        finish();
    }

    private void setToolbar() {
        this.f11139a.setTitle("");
        this.f11139a.setTitle(q3.e(R.string.help));
        setSupportActionBar(this.f11139a);
        getSupportActionBar().s(true);
        this.f11139a.setNavigationOnClickListener(new t(this));
    }

    @Override // xg.d
    public void g(CharSequence charSequence, List<com.cv.docscanner.views.d> list) {
        U(list.size());
    }

    @Override // xg.h
    public boolean k(View view, sg.c cVar, l lVar, int i10) {
        if (lVar instanceof com.cv.docscanner.views.d) {
            b0(((com.cv.docscanner.views.d) lVar).f12436a);
            return false;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.cv.lufick.common.activity.b, com.lufick.globalappsmodule.theme.a, androidx.fragment.app.j, androidx.activity.ComponentActivity, androidx.core.app.h, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_help);
        V();
        setToolbar();
        S();
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        ih.b.b(getMenuInflater(), this, R.menu.search_refresh_menu, menu, true);
        MenuItem findItem = menu.findItem(R.id.action_search);
        this.f11142d = (SearchView) findItem.getActionView();
        Y(findItem);
        return super.onCreateOptionsMenu(menu);
    }

    @Override // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() == R.id.action_refresh) {
            S();
        }
        return super.onOptionsItemSelected(menuItem);
    }

    @Override // xg.d
    public void A() {
    }
}
