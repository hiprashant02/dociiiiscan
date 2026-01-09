package e5;

import android.app.Activity;
import android.content.Intent;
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
import com.cv.docscanner.activity.FAQActivity;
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
/* compiled from: HelpFragment.java */
/* loaded from: classes2.dex */
public class h extends Fragment implements xg.h, xg.d<com.cv.docscanner.views.d> {

    /* renamed from: a */
    RecyclerView f41866a;

    /* renamed from: b */
    TextView f41867b;

    /* renamed from: c */
    Activity f41868c;

    /* renamed from: d */
    ArrayList<com.cv.docscanner.views.d> f41869d;

    /* renamed from: e */
    ug.a<com.cv.docscanner.views.d> f41870e;

    /* renamed from: f */
    Snackbar f41871f;

    /* renamed from: g */
    public String f41872g = "https://cvinfotech.zendesk.com/api/v2/help_center/en-us/sections/4405689040397-Doc-Scanner/articles.json";

    /* compiled from: HelpFragment.java */
    /* loaded from: classes2.dex */
    class a implements m.a<com.cv.docscanner.views.d> {
        a() {
            h.this = r1;
        }

        @Override // sg.m.a
        /* renamed from: b */
        public boolean a(com.cv.docscanner.views.d dVar, CharSequence charSequence) {
            return dVar.f12436a.title.toLowerCase().contains(charSequence.toString().toLowerCase());
        }
    }

    /* compiled from: HelpFragment.java */
    /* loaded from: classes2.dex */
    public class b extends u2.i {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(int i10, String str, JSONObject jSONObject, f.b bVar, f.a aVar) {
            super(i10, str, jSONObject, bVar, aVar);
            h.this = r7;
        }

        @Override // com.android.volley.Request
        public Map<String, String> n() {
            HashMap hashMap = new HashMap();
            hashMap.put("Content-Type", "application/json; charset=utf-8");
            return hashMap;
        }
    }

    /* compiled from: HelpFragment.java */
    /* loaded from: classes2.dex */
    public class c extends xg.a<com.cv.docscanner.views.d> {
        c() {
            h.this = r1;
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
            h.this.H(dVar.f12436a);
        }
    }

    /* compiled from: HelpFragment.java */
    /* loaded from: classes2.dex */
    public class d implements m.a<com.cv.docscanner.views.d> {
        d() {
            h.this = r1;
        }

        @Override // sg.m.a
        /* renamed from: b */
        public boolean a(com.cv.docscanner.views.d dVar, CharSequence charSequence) {
            return dVar.f12436a.title.toLowerCase().contains(charSequence.toString().toLowerCase());
        }
    }

    public /* synthetic */ void B(k3 k3Var, JSONObject jSONObject) {
        k3Var.e();
        u(jSONObject);
    }

    public /* synthetic */ void C(k3 k3Var, VolleyError volleyError) {
        k3Var.e();
        o6.a.h(volleyError.getCause());
        Toast.makeText(this.f41868c, volleyError.getMessage(), 0).show();
    }

    public /* synthetic */ void D(View view) {
        v();
    }

    private void F() {
        if (this.f41870e.getItemCount() > 0) {
            this.f41870e.E0();
        }
        this.f41870e.C0(this.f41869d);
        this.f41870e.q0(this);
        this.f41866a.setAdapter(this.f41870e);
        this.f41866a.setLayoutManager(new LinearLayoutManager(this.f41868c, 1, false));
        this.f41870e.n0(new c());
        this.f41870e.L0().b(new d());
        this.f41870e.L0().c(this);
    }

    private void G() {
        Snackbar r02 = Snackbar.o0(this.f41866a, q3.e(R.string.no_internet_connection), -2).r0(q3.e(R.string.retry), new g(this));
        this.f41871f = r02;
        r02.Y();
    }

    public void H(FAQModel fAQModel) {
        if (fAQModel != null) {
            Intent intent = new Intent(this.f41868c, HelpOrFAQWebViewActivity.class);
            intent.putExtra("WEB_VIEW_ACTIVITY_URL", fAQModel.html_url);
            startActivity(intent);
        }
    }

    private void u(JSONObject jSONObject) {
        if (jSONObject != null) {
            try {
                JSONArray jSONArray = jSONObject.getJSONArray("articles");
                if (jSONArray.length() > 0 && this.f41869d.size() > 0) {
                    this.f41869d.clear();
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
                    this.f41869d.add(new com.cv.docscanner.views.d(fAQModel));
                }
                F();
            } catch (Exception e10) {
                o6.a.h(e10);
            }
        }
    }

    private void v() {
        if (FAQActivity.X(this.f41868c)) {
            w();
            return;
        }
        Snackbar snackbar = this.f41871f;
        if (snackbar != null && snackbar.L()) {
            this.f41871f.y();
        }
        G();
    }

    private void w() {
        k3 j10 = new k3(this.f41868c).j();
        u2.o.a(this.f41868c).a(new b(0, this.f41872g, null, new e(this, j10), new f(this, j10)));
    }

    private void y(int i10) {
        if (i10 > 0) {
            this.f41866a.setVisibility(0);
            this.f41867b.setVisibility(8);
            return;
        }
        this.f41866a.setVisibility(8);
        this.f41867b.setVisibility(0);
    }

    private void z(View view) {
        this.f41868c = getActivity();
        this.f41866a = (RecyclerView) view.findViewById(R.id.help_recyclerview);
        this.f41867b = (TextView) view.findViewById(R.id.no_help_text_found_txt);
        this.f41869d = new ArrayList<>();
        this.f41870e = new ug.a<>();
    }

    public void E() {
        if (this.f41869d.size() > 0) {
            this.f41866a.setVisibility(0);
            this.f41867b.setVisibility(8);
            ug.a<com.cv.docscanner.views.d> aVar = this.f41870e;
            if (aVar != null) {
                aVar.E0();
                this.f41870e.C0(this.f41869d);
                this.f41870e.T();
            }
        }
    }

    @Override // xg.d
    public void g(CharSequence charSequence, List<com.cv.docscanner.views.d> list) {
        y(list.size());
    }

    @Override // xg.h
    public boolean k(View view, sg.c cVar, sg.l lVar, int i10) {
        if (lVar instanceof com.cv.docscanner.views.d) {
            H(((com.cv.docscanner.views.d) lVar).f12436a);
            return false;
        }
        return false;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View inflate = layoutInflater.inflate(R.layout.help_fragment_layout, (ViewGroup) null);
        z(inflate);
        v();
        this.f41870e.L0().b(new a());
        this.f41870e.L0().c(this);
        return inflate;
    }

    public void x(String str) {
        this.f41870e.F0(str);
    }

    @Override // xg.d
    public void A() {
    }
}
