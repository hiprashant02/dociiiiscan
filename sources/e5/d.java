package e5;

import android.app.Activity;
import android.content.Intent;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.android.volley.VolleyError;
import com.android.volley.f;
import com.cv.docscanner.R;
import com.cv.docscanner.activity.HelpOrFAQWebViewActivity;
import com.cv.docscanner.model.FAQModel;
import com.cv.docscanner.views.d;
import com.cv.lufick.common.helper.k3;
import com.cv.lufick.common.helper.q3;
import com.google.android.material.snackbar.Snackbar;
import com.ironsource.b9;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;
import sg.m;
/* compiled from: FaqFragment.java */
/* loaded from: classes2.dex */
public class d extends Fragment implements xg.h, xg.d {

    /* renamed from: a */
    RecyclerView f41851a;

    /* renamed from: b */
    TextView f41852b;

    /* renamed from: c */
    Activity f41853c;

    /* renamed from: d */
    ArrayList<com.cv.docscanner.views.d> f41854d;

    /* renamed from: e */
    ug.a<com.cv.docscanner.views.d> f41855e;

    /* renamed from: f */
    Snackbar f41856f;

    /* renamed from: g */
    public String f41857g = "https://cvinfotech.zendesk.com/api/v2/help_center/en-us/sections/115000437991-Doc-Scanner/articles.json";

    /* compiled from: FaqFragment.java */
    /* loaded from: classes2.dex */
    class a implements m.a<com.cv.docscanner.views.d> {
        a() {
            d.this = r1;
        }

        @Override // sg.m.a
        /* renamed from: b */
        public boolean a(com.cv.docscanner.views.d dVar, CharSequence charSequence) {
            return dVar.f12436a.title.toLowerCase().contains(charSequence.toString().toLowerCase());
        }
    }

    /* compiled from: FaqFragment.java */
    /* loaded from: classes2.dex */
    public class b extends u2.i {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(int i10, String str, JSONObject jSONObject, f.b bVar, f.a aVar) {
            super(i10, str, jSONObject, bVar, aVar);
            d.this = r7;
        }

        @Override // com.android.volley.Request
        public Map<String, String> n() {
            HashMap hashMap = new HashMap();
            hashMap.put("Content-Type", "application/json; charset=utf-8");
            return hashMap;
        }
    }

    /* compiled from: FaqFragment.java */
    /* loaded from: classes2.dex */
    public class c extends xg.a<com.cv.docscanner.views.d> {
        c() {
            d.this = r1;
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
            d.this.I(dVar.f12436a);
        }
    }

    public static boolean B(Activity activity) {
        NetworkInfo activeNetworkInfo = ((ConnectivityManager) activity.getSystemService("connectivity")).getActiveNetworkInfo();
        if (activeNetworkInfo != null && activeNetworkInfo.isConnected()) {
            return true;
        }
        return false;
    }

    public /* synthetic */ void C(k3 k3Var, JSONObject jSONObject) {
        k3Var.e();
        u(jSONObject);
    }

    public /* synthetic */ void D(k3 k3Var, VolleyError volleyError) {
        k3Var.e();
        o6.a.h(volleyError.getCause());
        Toast.makeText(this.f41853c, volleyError.getMessage(), 0).show();
    }

    public /* synthetic */ void E(View view) {
        v();
    }

    private void G() {
        y(this.f41854d.size());
        this.f41855e.C0(this.f41854d);
        this.f41855e.q0(this);
        this.f41851a.setAdapter(this.f41855e);
        this.f41851a.setLayoutManager(new LinearLayoutManager(this.f41853c, 1, false));
        this.f41855e.n0(new c());
    }

    private void H() {
        Snackbar r02 = Snackbar.o0(this.f41851a, q3.e(R.string.no_internet_connection), -2).r0(q3.e(R.string.retry), new e5.a(this));
        this.f41856f = r02;
        r02.Y();
    }

    public void I(FAQModel fAQModel) {
        if (fAQModel != null) {
            Intent intent = new Intent(this.f41853c, HelpOrFAQWebViewActivity.class);
            intent.putExtra("WEB_VIEW_ACTIVITY_URL", fAQModel.html_url);
            startActivity(intent);
        }
    }

    private void u(JSONObject jSONObject) {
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
                    this.f41854d.add(new com.cv.docscanner.views.d(fAQModel));
                }
                G();
            } catch (Exception e10) {
                o6.a.h(e10);
            }
        }
    }

    private void v() {
        if (B(this.f41853c)) {
            w();
            return;
        }
        Snackbar snackbar = this.f41856f;
        if (snackbar != null && snackbar.L()) {
            this.f41856f.y();
        }
        H();
    }

    private void w() {
        k3 j10 = new k3(this.f41853c).j();
        u2.o.a(this.f41853c).a(new b(0, this.f41857g, null, new e5.b(this, j10), new e5.c(this, j10)));
    }

    private void y(int i10) {
        if (i10 > 0) {
            this.f41851a.setVisibility(0);
            this.f41852b.setVisibility(8);
            return;
        }
        this.f41851a.setVisibility(8);
        this.f41852b.setVisibility(0);
    }

    private void z(View view) {
        this.f41853c = getActivity();
        this.f41851a = (RecyclerView) view.findViewById(R.id.faq_recyclerview);
        this.f41852b = (TextView) view.findViewById(R.id.no_result_found_txt);
        this.f41854d = new ArrayList<>();
        this.f41855e = new ug.a<>();
    }

    public void F() {
        if (this.f41854d.size() > 0) {
            this.f41851a.setVisibility(0);
            this.f41852b.setVisibility(8);
            ug.a<com.cv.docscanner.views.d> aVar = this.f41855e;
            if (aVar != null) {
                aVar.E0();
                this.f41855e.C0(this.f41854d);
                this.f41855e.T();
            }
        }
    }

    @Override // xg.d
    public void g(CharSequence charSequence, List list) {
        if (list != null) {
            y(list.size());
        }
    }

    @Override // xg.h
    public boolean k(View view, sg.c cVar, sg.l lVar, int i10) {
        if (lVar instanceof com.cv.docscanner.views.d) {
            I(((com.cv.docscanner.views.d) lVar).f12436a);
            return false;
        }
        return false;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View inflate = layoutInflater.inflate(R.layout.faq_fragment_layout, (ViewGroup) null);
        z(inflate);
        v();
        this.f41855e.L0().b(new a());
        this.f41855e.L0().c(this);
        return inflate;
    }

    public void x(String str) {
        this.f41855e.F0(str);
    }

    @Override // xg.d
    public void A() {
    }
}
