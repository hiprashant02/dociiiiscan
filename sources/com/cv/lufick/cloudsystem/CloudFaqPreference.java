package com.cv.lufick.cloudsystem;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.preference.Preference;
import androidx.preference.m;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.android.volley.VolleyError;
import com.android.volley.f;
import com.cv.docscanner.R;
import com.cv.lufick.cloudsystem.b;
import com.ironsource.b9;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;
import sg.l;
import u2.i;
import u2.o;
import z5.e;
import z5.g;
/* loaded from: classes2.dex */
public class CloudFaqPreference extends Preference {
    ArrayList<com.cv.lufick.cloudsystem.b> P;
    ug.a<com.cv.lufick.cloudsystem.b> Q;
    RecyclerView R;
    String S;

    /* loaded from: classes2.dex */
    public class a extends i {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(int i10, String str, JSONObject jSONObject, f.b bVar, f.a aVar) {
            super(i10, str, jSONObject, bVar, aVar);
            CloudFaqPreference.this = r7;
        }

        @Override // com.android.volley.Request
        public Map<String, String> n() {
            HashMap hashMap = new HashMap();
            hashMap.put("Content-Type", "application/json; charset=utf-8");
            return hashMap;
        }
    }

    /* loaded from: classes2.dex */
    public class b extends xg.a {
        b() {
            CloudFaqPreference.this = r1;
        }

        @Override // xg.a, xg.c
        public View a(RecyclerView.e0 e0Var) {
            if (e0Var instanceof b.a) {
                return ((b.a) e0Var).f13071h;
            }
            return null;
        }

        @Override // xg.a
        public void c(View view, int i10, sg.b bVar, l lVar) {
            e6.b bVar2 = ((com.cv.lufick.cloudsystem.b) lVar).f13064a;
            if (bVar2 != null) {
                bVar2.f41906b = !bVar2.f41906b;
                bVar.notifyItemChanged(i10);
            }
        }
    }

    public CloudFaqPreference(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.S = "https://cvinfotech.zendesk.com/api/v2/help_center/en-us/sections/17086025614745-Cloud-Sync-FAQ/articles.json";
    }

    /* renamed from: N0 */
    public void P0(JSONObject jSONObject) {
        if (jSONObject != null) {
            try {
                if (this.P == null) {
                    this.P = new ArrayList<>();
                }
                this.P.clear();
                JSONArray jSONArray = jSONObject.getJSONArray("articles");
                for (int i10 = 0; i10 < jSONArray.length(); i10++) {
                    e6.b bVar = new e6.b();
                    bVar.d(jSONArray.getJSONObject(i10).getString("id"));
                    bVar.c(jSONArray.getJSONObject(i10).getString(b9.h.E0));
                    bVar.e(jSONArray.getJSONObject(i10).getString(b9.h.D0));
                    this.P.add(new com.cv.lufick.cloudsystem.b(bVar));
                }
                this.Q.C0(this.P);
                this.Q.T();
            } catch (Exception unused) {
            }
        }
    }

    private void O0() {
        try {
            o.a(k()).a(new a(0, this.S, null, new z5.f(this), new g(this)));
        } catch (Exception e10) {
            vf.b.a(e10);
        }
    }

    public /* synthetic */ void Q0(VolleyError volleyError) {
        vf.b.a(volleyError);
        P0(null);
    }

    public /* synthetic */ boolean R0(View view, sg.c cVar, com.cv.lufick.cloudsystem.b bVar, int i10) {
        e6.b bVar2 = bVar.f13064a;
        if (bVar2 != null) {
            bVar2.f41906b = !bVar2.f41906b;
            this.Q.notifyItemChanged(i10);
            return false;
        }
        return false;
    }

    private void S0() {
        ug.a<com.cv.lufick.cloudsystem.b> aVar = new ug.a<>();
        this.Q = aVar;
        this.R.setAdapter(aVar);
        this.R.setLayoutManager(new LinearLayoutManager(k()));
        this.Q.q0(new e(this));
        this.Q.n0(new b());
    }

    @Override // androidx.preference.Preference
    public void S(m mVar) {
        this.R = (RecyclerView) mVar.c(R.id.cloud_faq_recycler_view);
        S0();
        O0();
        super.S(mVar);
    }

    public CloudFaqPreference(Context context) {
        super(context);
        this.S = "https://cvinfotech.zendesk.com/api/v2/help_center/en-us/sections/17086025614745-Cloud-Sync-FAQ/articles.json";
    }
}
