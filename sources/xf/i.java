package xf;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.StrikethroughSpan;
import android.util.DisplayMetrics;
import android.view.ContextThemeWrapper;
import android.view.MenuItem;
import android.view.View;
import android.widget.PopupMenu;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.android.billingclient.api.f;
import com.android.volley.VolleyError;
import com.android.volley.f;
import com.google.android.material.tabs.TabLayout;
import com.google.gson.Gson;
import com.ironsource.b9;
import com.lufick.globalappsmodule.R$id;
import com.lufick.globalappsmodule.R$layout;
import com.lufick.globalappsmodule.R$string;
import com.lufick.globalappsmodule.R$style;
import com.lufick.globalappsmodule.billing.ProductSKUType;
import com.lufick.globalappsmodule.exception.GlobalException;
import com.lufick.globalappsmodule.view.a;
import com.microsoft.identity.common.java.authscheme.TokenAuthenticationScheme;
import gg.a;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;
import wf.b0;
import wf.c0;
import wf.e0;
import wf.f0;
/* compiled from: AbstractSubActivity.java */
/* loaded from: classes4.dex */
public abstract class i extends com.lufick.globalappsmodule.theme.a implements wf.b {

    /* renamed from: p */
    public static String f54762p = "default-yearly-offer-tag";

    /* renamed from: q */
    public static String f54763q = "default-quarterly-offer-tag";

    /* renamed from: a */
    public m f54764a;

    /* renamed from: b */
    View f54765b;

    /* renamed from: c */
    View f54766c;

    /* renamed from: d */
    View f54767d;

    /* renamed from: e */
    View f54768e;

    /* renamed from: f */
    RecyclerView f54769f;

    /* renamed from: g */
    tg.a f54770g;

    /* renamed from: h */
    sg.b f54771h;

    /* renamed from: i */
    LinearLayoutManager f54772i;

    /* renamed from: m */
    com.lufick.globalappsmodule.view.a f54776m;

    /* renamed from: o */
    TabLayout f54778o;

    /* renamed from: j */
    boolean f54773j = false;

    /* renamed from: k */
    ArrayList<gg.a> f54774k = new ArrayList<>();

    /* renamed from: l */
    public String f54775l = "https://cvinfotech.zendesk.com/api/v2/help_center/en-us/sections/4407763974029-Doc-Scanner/articles.json";

    /* renamed from: n */
    private boolean f54777n = false;

    /* compiled from: AbstractSubActivity.java */
    /* loaded from: classes4.dex */
    public class c extends RecyclerView.t {
        c() {
            i.this = r1;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.t
        public void a(RecyclerView recyclerView, int i10) {
            if (i10 == 1) {
                i.this.f54777n = true;
            } else if (i10 == 0) {
                int i11 = 0;
                i.this.f54777n = false;
                try {
                    int computeVerticalScrollOffset = i.this.f54769f.computeVerticalScrollOffset();
                    View view = i.this.f54768e;
                    if (view != null) {
                        if (computeVerticalScrollOffset != 0) {
                            i11 = 8;
                        }
                        view.setVisibility(i11);
                    }
                } catch (Exception e10) {
                    vf.b.a(e10);
                }
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.t
        public void b(RecyclerView recyclerView, int i10, int i11) {
            TabLayout.g gVar;
            try {
                if (i.this.f54777n) {
                    com.mikepenz.fastadapter.items.a aVar = (com.mikepenz.fastadapter.items.a) i.this.j0().get(i.this.f54772i.i2());
                    i iVar = i.this;
                    iVar.f54773j = true;
                    if (aVar instanceof com.lufick.globalappsmodule.view.a) {
                        gVar = iVar.f54778o.B(0);
                    } else if ((aVar instanceof bg.d) && TextUtils.equals(((bg.d) aVar).f7676c, "details")) {
                        gVar = i.this.f54778o.B(1);
                    } else if (aVar instanceof e0) {
                        gVar = i.this.f54778o.B(1);
                    } else if ((aVar instanceof bg.d) && TextUtils.equals(((bg.d) aVar).f7676c, "review")) {
                        gVar = i.this.f54778o.B(2);
                    } else if (aVar instanceof bg.j) {
                        gVar = i.this.f54778o.B(2);
                    } else if ((aVar instanceof bg.d) && TextUtils.equals(((bg.d) aVar).f7676c, "faq")) {
                        gVar = i.this.f54778o.B(3);
                    } else if (aVar instanceof gg.a) {
                        gVar = i.this.f54778o.B(3);
                    } else {
                        gVar = null;
                    }
                    if (gVar != null) {
                        gVar.l();
                    }
                }
            } catch (Exception e10) {
                vf.b.a(e10);
            }
        }
    }

    /* compiled from: AbstractSubActivity.java */
    /* loaded from: classes4.dex */
    public class d extends androidx.recyclerview.widget.p {

        /* renamed from: a */
        final /* synthetic */ int f54782a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(Context context, int i10) {
            super(context);
            i.this = r1;
            this.f54782a = i10;
        }

        @Override // androidx.recyclerview.widget.p
        public int calculateDyToMakeVisible(View view, int i10) {
            return super.calculateDyToMakeVisible(view, i10) - this.f54782a;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // androidx.recyclerview.widget.p
        public float calculateSpeedPerPixel(DisplayMetrics displayMetrics) {
            return super.calculateSpeedPerPixel(displayMetrics) * 2.0f;
        }

        @Override // androidx.recyclerview.widget.p
        protected int getVerticalSnapPreference() {
            return -1;
        }
    }

    /* compiled from: AbstractSubActivity.java */
    /* loaded from: classes4.dex */
    public class e extends u2.i {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(int i10, String str, JSONObject jSONObject, f.b bVar, f.a aVar) {
            super(i10, str, jSONObject, bVar, aVar);
            i.this = r7;
        }

        @Override // com.android.volley.Request
        public Map<String, String> n() {
            HashMap hashMap = new HashMap();
            hashMap.put("Content-Type", "application/json; charset=utf-8");
            return hashMap;
        }
    }

    /* compiled from: AbstractSubActivity.java */
    /* loaded from: classes4.dex */
    public class f extends xg.a {
        f() {
            i.this = r1;
        }

        @Override // xg.a, xg.c
        public View a(RecyclerView.e0 e0Var) {
            if (e0Var instanceof a.C0550a) {
                return ((a.C0550a) e0Var).f43788h;
            }
            if (e0Var instanceof a.C0431a) {
                return ((a.C0431a) e0Var).U;
            }
            return null;
        }

        @Override // xg.a
        public void c(View view, int i10, sg.b bVar, sg.l lVar) {
            if (lVar instanceof gg.a) {
                cg.a aVar = ((gg.a) lVar).f43781a;
                if (aVar != null) {
                    aVar.f8058d = !aVar.f8058d;
                    bVar.notifyItemChanged(i10);
                    if (aVar.f8058d && i10 >= bVar.getItemCount() - 2) {
                        i.this.I0(i10);
                    }
                }
            } else if (lVar instanceof com.lufick.globalappsmodule.view.a) {
                i.this.I0(i.this.d0());
                TabLayout.g B = i.this.f54778o.B(1);
                if (B != null) {
                    B.l();
                }
            }
        }
    }

    public /* synthetic */ void A0(View view) {
        try {
            J0(0, bg.f.b(300));
            this.f54768e.setVisibility(8);
        } catch (Exception e10) {
            vf.b.a(e10);
        }
    }

    public /* synthetic */ boolean B0(View view, sg.c cVar, sg.l lVar, int i10) {
        cg.a aVar;
        if ((lVar instanceof gg.a) && (aVar = ((gg.a) lVar).f43781a) != null) {
            aVar.f8058d = !aVar.f8058d;
            this.f54771h.notifyItemChanged(i10);
            if (aVar.f8058d && i10 >= this.f54771h.getItemCount() - 2) {
                I0(i10);
                return false;
            }
            return false;
        }
        return false;
    }

    public /* synthetic */ void C0() {
        f0 b10 = this.f54764a.b(n0());
        if (b10 != null && b10.f54275b != null) {
            com.lufick.globalappsmodule.view.a aVar = this.f54776m;
            aVar.f30248b = b10;
            aVar.f30251e = false;
            aVar.f30252f = null;
        } else {
            com.lufick.globalappsmodule.view.a aVar2 = this.f54776m;
            aVar2.f30251e = true;
            aVar2.f30252f = null;
        }
        if (b10.f54276c) {
            com.lufick.globalappsmodule.view.a aVar3 = this.f54776m;
            aVar3.f30251e = true;
            aVar3.f30252f = bg.f.c(R$string.error);
        }
        f0 b11 = this.f54764a.b(p0());
        if (b11 != null && b11.f54275b != null) {
            this.f54776m.f30249c = b11;
        }
        f0 b12 = this.f54764a.b(k0());
        if (b12 != null && b12.f54275b != null) {
            this.f54776m.f30250d = b12;
        }
        sg.b bVar = this.f54771h;
        if (bVar != null) {
            bVar.notifyDataSetChanged();
        }
    }

    private void G0() {
        this.f54772i = new LinearLayoutManager(this, 1, false);
        tg.a aVar = new tg.a();
        this.f54770g = aVar;
        sg.b l02 = sg.b.l0(aVar);
        this.f54771h = l02;
        this.f54769f.setAdapter(l02);
        this.f54769f.setLayoutManager(this.f54772i);
        this.f54770g.r(g0());
        this.f54771h.q0(new g(this));
        this.f54771h.n0(new f());
    }

    public void I0(int i10) {
        J0(i10, 0);
    }

    private void J0(int i10, int i11) {
        try {
            d dVar = new d(this, i11);
            dVar.setTargetPosition(i10);
            this.f54772i.S1(dVar);
        } catch (Exception e10) {
            vf.b.a(e10);
        }
    }

    public static void K0(Context context, String str) {
        String format;
        try {
            if (TextUtils.isEmpty(str)) {
                format = "https://play.google.com/store/account/subscriptions";
            } else {
                format = String.format("https://play.google.com/store/account/subscriptions?sku=%s&package=%s", str, context.getPackageName());
            }
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.setData(Uri.parse(format));
            context.startActivity(intent);
        } catch (Exception unused) {
        }
    }

    private void L0() {
        TabLayout tabLayout = (TabLayout) findViewById(R$id.details_reviews_tab);
        this.f54778o = tabLayout;
        tabLayout.h(new b());
        this.f54769f.l(new c());
    }

    /* renamed from: a0 */
    public void v0(JSONObject jSONObject) {
        if (jSONObject != null) {
            try {
                this.f54774k.clear();
                JSONArray jSONArray = jSONObject.getJSONArray("articles");
                for (int i10 = 0; i10 < jSONArray.length(); i10++) {
                    cg.a aVar = new cg.a();
                    aVar.f8055a = jSONArray.getJSONObject(i10).getString("id");
                    aVar.f8057c = jSONArray.getJSONObject(i10).getString(b9.h.E0);
                    aVar.f8056b = jSONArray.getJSONObject(i10).getString(b9.h.D0);
                    this.f54774k.add(new gg.a(aVar));
                }
                this.f54770g.r(e0());
            } catch (Exception unused) {
            }
        }
    }

    private void b0() {
        try {
            u2.o.a(this).a(new e(0, this.f54775l, null, new xf.a(this), new xf.b(this)));
        } catch (Exception e10) {
            vf.b.a(e10);
        }
    }

    public int c0() {
        try {
            List<com.mikepenz.fastadapter.items.a> j02 = j0();
            for (int i10 = 0; i10 <= j02.size(); i10++) {
                com.mikepenz.fastadapter.items.a aVar = j02.get(i10);
                if ((aVar instanceof bg.d) && TextUtils.equals(((bg.d) aVar).f7676c, "review")) {
                    return i10;
                }
            }
        } catch (Exception unused) {
        }
        return 0;
    }

    public int d0() {
        try {
            List<com.mikepenz.fastadapter.items.a> j02 = j0();
            for (int i10 = 0; i10 <= j02.size(); i10++) {
                com.mikepenz.fastadapter.items.a aVar = j02.get(i10);
                if ((aVar instanceof bg.d) && TextUtils.equals(((bg.d) aVar).f7676c, "details")) {
                    return i10;
                }
            }
        } catch (Exception unused) {
        }
        return 0;
    }

    public int f0() {
        try {
            List<com.mikepenz.fastadapter.items.a> j02 = j0();
            for (int i10 = 0; i10 <= j02.size(); i10++) {
                com.mikepenz.fastadapter.items.a aVar = j02.get(i10);
                if ((aVar instanceof bg.d) && TextUtils.equals(((bg.d) aVar).f7676c, "faq")) {
                    return i10;
                }
            }
        } catch (Exception unused) {
        }
        return j0().size();
    }

    private String h0(String str) {
        if (TextUtils.equals("P1W", str)) {
            return bg.f.c(R$string.one_week);
        }
        if (TextUtils.equals("P1M", str)) {
            return bg.f.c(R$string.one_month);
        }
        if (TextUtils.equals("P3M", str)) {
            return bg.f.c(R$string.three_months);
        }
        if (TextUtils.equals("P6M", str)) {
            return bg.f.c(R$string.six_months);
        }
        if (TextUtils.equals("P12M", str)) {
            return bg.f.c(R$string.twelve_months);
        }
        if (TextUtils.equals("P1Y", str)) {
            return bg.f.c(R$string.one_year);
        }
        return str;
    }

    public List<com.mikepenz.fastadapter.items.a> j0() {
        tg.a aVar = this.f54770g;
        if (aVar == null) {
            return new ArrayList();
        }
        return aVar.l();
    }

    private void q0() {
        this.f54766c = findViewById(R$id.close_btn);
        this.f54767d = findViewById(R$id.premium_more);
        this.f54768e = findViewById(R$id.scroll_more_btn);
        try {
            PopupMenu popupMenu = new PopupMenu(new ContextThemeWrapper(this, R$style.PopupMenu), this.f54767d);
            popupMenu.getMenu().add(0, 101, 0, bg.f.c(R$string.manage_subscription));
            popupMenu.setOnMenuItemClickListener(new xf.c(this));
            this.f54767d.setOnClickListener(new xf.d(popupMenu));
            this.f54766c.setOnClickListener(new xf.e(this));
        } catch (Exception e10) {
            vf.b.b("AbstractSubActivity menu issue" + e10.getMessage());
            vf.b.a(e10);
        }
        this.f54768e.setOnClickListener(new xf.f(this));
    }

    private void r0() {
        RecyclerView recyclerView = (RecyclerView) findViewById(R$id.features_list_view);
        this.f54769f = recyclerView;
        this.f54765b = recyclerView;
        this.f54776m = new com.lufick.globalappsmodule.view.a(this);
    }

    public /* synthetic */ void w0(VolleyError volleyError) {
        vf.b.a(volleyError);
        v0(null);
    }

    public /* synthetic */ boolean x0(MenuItem menuItem) {
        if (menuItem.getItemId() == 101) {
            K0(this.f54767d.getContext(), null);
            return false;
        }
        return false;
    }

    public /* synthetic */ void z0(View view) {
        finish();
    }

    public void D0(TextView textView, cg.f fVar, cg.c cVar) {
        String valueOf;
        String valueOf2 = String.valueOf(0);
        String str = null;
        try {
            if (fVar.f8104a.c().a().get(0).c() == 0) {
                String a10 = fVar.f8104a.c().a().get(0).a();
                if (a10.endsWith("D")) {
                    valueOf = a10.substring(a10.indexOf("P") + 1, a10.indexOf("D"));
                } else if (a10.endsWith("W")) {
                    valueOf = String.valueOf(Integer.valueOf(a10.substring(a10.indexOf("P") + 1, a10.indexOf("W"))).intValue() * 7);
                } else {
                    str = h0(a10) + " Free Trail";
                }
                valueOf2 = valueOf;
            }
        } catch (Exception unused) {
        }
        if (!TextUtils.isEmpty(str)) {
            textView.setText(str);
        } else if (!TextUtils.equals(valueOf2, String.valueOf(0)) && !TextUtils.isEmpty(valueOf2)) {
            textView.setText(valueOf2 + TokenAuthenticationScheme.SCHEME_DELIMITER + bg.f.c(R$string.days_free_trial));
        } else {
            textView.setText(bg.f.c(R$string.free_trial_not_available));
            cg.d dVar = fVar.f8105b;
            if (dVar != null) {
                if (!dVar.f8096m) {
                    textView.setVisibility(8);
                }
            } else if (cVar != null && !cVar.f8083i) {
                textView.setVisibility(8);
            }
        }
    }

    public void E0(TextView textView, f.e eVar) {
        String str;
        f.c next;
        Iterator<f.c> it2 = eVar.c().a().iterator();
        while (true) {
            if (it2.hasNext()) {
                if (it2.next().c() > 0) {
                    str = next.b() + "/" + h0(next.a());
                    break;
                }
            } else {
                str = "";
                break;
            }
        }
        textView.setText(str);
    }

    public void F0(TextView textView, TextView textView2, cg.f fVar) {
        String str;
        String str2;
        List<f.c> list;
        long j10;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        cg.d dVar = fVar.f8105b;
        if (dVar != null && !TextUtils.isEmpty(dVar.f8089f)) {
            spannableStringBuilder.append((CharSequence) "* ").append((CharSequence) fVar.f8105b.f8089f).append((CharSequence) "\n");
        }
        List<f.c> a10 = fVar.f8104a.c().a();
        long c10 = a10.get(a10.size() - 1).c();
        String b10 = a10.get(a10.size() - 1).b();
        cg.d dVar2 = fVar.f8105b;
        if (dVar2 != null && !TextUtils.isEmpty(dVar2.f8093j)) {
            str = fVar.f8105b.f8093j;
        } else {
            str = " for ";
        }
        cg.d dVar3 = fVar.f8105b;
        if (dVar3 != null && !TextUtils.isEmpty(dVar3.f8094k)) {
            str2 = fVar.f8105b.f8094k;
        } else {
            str2 = "";
        }
        int i10 = 0;
        boolean z10 = false;
        while (i10 < a10.size()) {
            f.c cVar = a10.get(i10);
            if (cVar.c() == 0) {
                list = a10;
                j10 = c10;
            } else {
                long c11 = cVar.c();
                String b11 = cVar.b();
                list = a10;
                if (c11 < c10) {
                    if (!z10) {
                        spannableStringBuilder.append((CharSequence) "* Pay ");
                    } else {
                        spannableStringBuilder.append((CharSequence) "* Then ");
                    }
                    j10 = c10;
                    spannableStringBuilder.append(b10, new StrikethroughSpan(), 33).append((CharSequence) TokenAuthenticationScheme.SCHEME_DELIMITER).append((CharSequence) b11).append((CharSequence) str).append((CharSequence) h0(cVar.a()));
                    cg.d dVar4 = fVar.f8105b;
                    if (dVar4 != null && !TextUtils.isEmpty(dVar4.f8085b)) {
                        spannableStringBuilder.append((CharSequence) fVar.f8105b.f8085b);
                    }
                    spannableStringBuilder.append((CharSequence) "\n");
                    cg.d dVar5 = fVar.f8105b;
                    if (dVar5 != null && !TextUtils.isEmpty(dVar5.f8095l) && textView2 != null) {
                        textView2.setText(fVar.f8105b.f8095l);
                        textView2.setVisibility(0);
                    }
                    z10 = true;
                } else {
                    j10 = c10;
                    if (z10) {
                        spannableStringBuilder.append((CharSequence) "* Then ").append((CharSequence) cVar.b()).append((CharSequence) str2).append((CharSequence) h0(cVar.a()));
                        cg.d dVar6 = fVar.f8105b;
                        if (dVar6 != null && !TextUtils.isEmpty(dVar6.f8091h)) {
                            spannableStringBuilder.append((CharSequence) fVar.f8105b.f8091h);
                        }
                        spannableStringBuilder.append((CharSequence) "\n");
                    }
                }
            }
            i10++;
            a10 = list;
            c10 = j10;
        }
        cg.d dVar7 = fVar.f8105b;
        if (dVar7 != null && !TextUtils.isEmpty(dVar7.f8090g)) {
            spannableStringBuilder.append((CharSequence) "* ").append((CharSequence) fVar.f8105b.f8090g).append((CharSequence) "\n");
        }
        c0.a(spannableStringBuilder);
        if (TextUtils.isEmpty(spannableStringBuilder)) {
            textView.setVisibility(8);
            return;
        }
        textView.setVisibility(0);
        textView.setText(spannableStringBuilder);
    }

    public abstract boolean H0();

    @Override // wf.a
    public View c() {
        return this.f54765b;
    }

    public ArrayList<com.mikepenz.fastadapter.items.a> e0() {
        ArrayList<com.mikepenz.fastadapter.items.a> arrayList = new ArrayList<>();
        arrayList.add(new bg.d("FAQ", null, "faq"));
        if (this.f54774k.size() == 0) {
            this.f54774k.add(new gg.a(null));
        }
        arrayList.addAll(this.f54774k);
        return arrayList;
    }

    public ArrayList<com.mikepenz.fastadapter.items.a> g0() {
        return new ArrayList<>();
    }

    public ArrayList<com.mikepenz.fastadapter.items.a> i0() {
        ArrayList<com.mikepenz.fastadapter.items.a> arrayList = new ArrayList<>();
        arrayList.add(this.f54776m);
        return arrayList;
    }

    public abstract String k0();

    public String l0() {
        return "{}";
    }

    public cg.e m0() {
        cg.e eVar;
        try {
            eVar = (cg.e) new Gson().o(l0(), cg.e.class);
        } catch (Throwable unused) {
            eVar = new cg.e();
        }
        if (eVar == null) {
            eVar = new cg.e();
        }
        cg.c cVar = eVar.f8097a;
        if (cVar != null && !TextUtils.isEmpty(cVar.f8075a)) {
            f54763q = eVar.f8097a.f8075a;
        }
        cg.c cVar2 = eVar.f8098b;
        if (cVar2 != null && !TextUtils.isEmpty(cVar2.f8075a)) {
            f54762p = eVar.f8098b.f8075a;
        }
        return eVar;
    }

    public abstract String n0();

    @Override // wf.a
    public void o() {
        runOnUiThread(new h(this));
    }

    public ArrayList<com.mikepenz.fastadapter.items.a> o0() {
        ArrayList<com.mikepenz.fastadapter.items.a> arrayList = new ArrayList<>();
        arrayList.add(new bg.d(bg.f.c(R$string.reviews), bg.f.c(R$string.source_reviews), "review"));
        ArrayList arrayList2 = new ArrayList();
        try {
            JSONArray jSONArray = new JSONObject(com.google.firebase.remoteconfig.a.j().l("DS_APP_CONFIGS")).getJSONArray("users_review");
            for (int i10 = 0; i10 < jSONArray.length(); i10++) {
                JSONObject jSONObject = jSONArray.getJSONObject(i10);
                arrayList2.add(new bg.j(jSONObject.getString("name"), jSONObject.getString("date"), jSONObject.getString("review"), jSONObject.getString("photo")));
            }
        } catch (Exception e10) {
            e10.printStackTrace();
        }
        arrayList.addAll(arrayList2);
        return arrayList;
    }

    @Override // com.lufick.globalappsmodule.theme.a, androidx.fragment.app.j, androidx.activity.ComponentActivity, androidx.core.app.h, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R$layout.subs_activity);
        this.f54764a = new m(this);
        r0();
        com.lufick.globalappsmodule.view.a aVar = this.f54776m;
        aVar.f30251e = true;
        aVar.f30252f = null;
        this.f54764a.d(t(), ProductSKUType.SUBSCRIPTION, new a());
        q0();
        L0();
        G0();
        b0();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.appcompat.app.d, androidx.fragment.app.j, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        m mVar = this.f54764a;
        if (mVar != null) {
            mVar.a();
        }
    }

    public abstract String p0();

    public boolean s0() {
        f0 b10 = this.f54764a.b(k0());
        if (b10.f54275b != null) {
            return b10.f54277d;
        }
        return false;
    }

    public abstract boolean t0();

    public abstract boolean u0();

    @Override // wf.a
    public void v() {
        b0.v(this, "Processed Successfully", "Thank you for purchasing the premium service. Your account has been activated.");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AbstractSubActivity.java */
    /* loaded from: classes4.dex */
    public class a implements yf.g {
        a() {
            i.this = r1;
        }

        @Override // yf.g
        public void a(List<com.android.billingclient.api.f> list) {
            i iVar = i.this;
            iVar.f54764a.d(iVar.a(), ProductSKUType.INAPP, null);
        }

        @Override // yf.g
        public void b(GlobalException globalException) {
        }
    }

    /* compiled from: AbstractSubActivity.java */
    /* loaded from: classes4.dex */
    public class b implements TabLayout.d {
        b() {
            i.this = r1;
        }

        @Override // com.google.android.material.tabs.TabLayout.c
        public void onTabSelected(TabLayout.g gVar) {
            try {
                if (!i.this.f54777n) {
                    if (gVar.g() == 0) {
                        i.this.f54769f.C1(0);
                    } else if (gVar.g() == 1) {
                        i.this.I0(i.this.d0());
                    } else if (gVar.g() == 2) {
                        i.this.I0(i.this.c0());
                    } else if (gVar.g() == 3) {
                        i.this.I0(i.this.f0());
                    }
                }
            } catch (Exception e10) {
                vf.b.a(e10);
            }
        }

        @Override // com.google.android.material.tabs.TabLayout.c
        public void onTabReselected(TabLayout.g gVar) {
        }

        @Override // com.google.android.material.tabs.TabLayout.c
        public void onTabUnselected(TabLayout.g gVar) {
        }
    }
}
