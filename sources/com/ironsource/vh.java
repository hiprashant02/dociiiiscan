package com.ironsource;

import android.view.View;
import com.ironsource.b9;
import com.ironsource.rh;
import org.json.JSONObject;
/* loaded from: classes4.dex */
public final class vh {

    /* renamed from: a */
    private rh f28101a;

    /* renamed from: b */
    private View f28102b;

    /* renamed from: c */
    private View f28103c;

    /* renamed from: d */
    private View f28104d;

    /* renamed from: e */
    private View f28105e;

    /* renamed from: f */
    private View f28106f;

    /* renamed from: g */
    private View f28107g;

    /* renamed from: h */
    private View f28108h;

    /* renamed from: i */
    private a f28109i;

    /* loaded from: classes4.dex */
    public interface a {
        void a(uv uvVar);

        void a(b bVar);
    }

    /* loaded from: classes4.dex */
    public enum b {
        Title(b9.h.D0),
        Advertiser(b9.h.F0),
        Body(b9.h.E0),
        Cta(b9.h.G0),
        Icon(b9.h.H0),
        Container("container"),
        PrivacyIcon(b9.h.J0);
        

        /* renamed from: a */
        private final String f28118a;

        b(String str) {
            this.f28118a = str;
        }

        public final String b() {
            return this.f28118a;
        }
    }

    /* loaded from: classes4.dex */
    public static final class c implements rh.a {
        c() {
            vh.this = r1;
        }

        @Override // com.ironsource.rh.a
        public void a(uv viewVisibilityParams) {
            kotlin.jvm.internal.r.g(viewVisibilityParams, "viewVisibilityParams");
            a n10 = vh.this.n();
            if (n10 != null) {
                n10.a(viewVisibilityParams);
            }
        }
    }

    public vh(rh containerView, View view, View view2, View view3, View view4, View view5, View view6, View privacyIconView) {
        kotlin.jvm.internal.r.g(containerView, "containerView");
        kotlin.jvm.internal.r.g(privacyIconView, "privacyIconView");
        this.f28101a = containerView;
        this.f28102b = view;
        this.f28103c = view2;
        this.f28104d = view3;
        this.f28105e = view4;
        this.f28106f = view5;
        this.f28107g = view6;
        this.f28108h = privacyIconView;
        r();
        s();
    }

    private final void r() {
        a(this, this.f28102b, b.Title);
        a(this, this.f28103c, b.Advertiser);
        a(this, this.f28105e, b.Body);
        a(this, this.f28107g, b.Cta);
        a(this, this.f28104d, b.Icon);
        a(this, this.f28101a, b.Container);
        a(this, this.f28108h, b.PrivacyIcon);
    }

    private final void s() {
        this.f28101a.setListener$mediationsdk_release(new c());
    }

    public final rh a() {
        return this.f28101a;
    }

    public final View c() {
        return this.f28103c;
    }

    public final View d() {
        return this.f28104d;
    }

    public final View e() {
        return this.f28105e;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vh)) {
            return false;
        }
        vh vhVar = (vh) obj;
        if (kotlin.jvm.internal.r.b(this.f28101a, vhVar.f28101a) && kotlin.jvm.internal.r.b(this.f28102b, vhVar.f28102b) && kotlin.jvm.internal.r.b(this.f28103c, vhVar.f28103c) && kotlin.jvm.internal.r.b(this.f28104d, vhVar.f28104d) && kotlin.jvm.internal.r.b(this.f28105e, vhVar.f28105e) && kotlin.jvm.internal.r.b(this.f28106f, vhVar.f28106f) && kotlin.jvm.internal.r.b(this.f28107g, vhVar.f28107g) && kotlin.jvm.internal.r.b(this.f28108h, vhVar.f28108h)) {
            return true;
        }
        return false;
    }

    public final View f() {
        return this.f28106f;
    }

    public final View g() {
        return this.f28107g;
    }

    public final View h() {
        return this.f28108h;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3;
        int hashCode4;
        int hashCode5;
        int hashCode6 = this.f28101a.hashCode() * 31;
        View view = this.f28102b;
        int i10 = 0;
        if (view == null) {
            hashCode = 0;
        } else {
            hashCode = view.hashCode();
        }
        int i11 = (hashCode6 + hashCode) * 31;
        View view2 = this.f28103c;
        if (view2 == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = view2.hashCode();
        }
        int i12 = (i11 + hashCode2) * 31;
        View view3 = this.f28104d;
        if (view3 == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = view3.hashCode();
        }
        int i13 = (i12 + hashCode3) * 31;
        View view4 = this.f28105e;
        if (view4 == null) {
            hashCode4 = 0;
        } else {
            hashCode4 = view4.hashCode();
        }
        int i14 = (i13 + hashCode4) * 31;
        View view5 = this.f28106f;
        if (view5 == null) {
            hashCode5 = 0;
        } else {
            hashCode5 = view5.hashCode();
        }
        int i15 = (i14 + hashCode5) * 31;
        View view6 = this.f28107g;
        if (view6 != null) {
            i10 = view6.hashCode();
        }
        return ((i15 + i10) * 31) + this.f28108h.hashCode();
    }

    public final View i() {
        return this.f28103c;
    }

    public final View j() {
        return this.f28105e;
    }

    public final rh k() {
        return this.f28101a;
    }

    public final View l() {
        return this.f28107g;
    }

    public final View m() {
        return this.f28104d;
    }

    public final a n() {
        return this.f28109i;
    }

    public final View o() {
        return this.f28106f;
    }

    public final View p() {
        return this.f28108h;
    }

    public final View q() {
        return this.f28102b;
    }

    public final JSONObject t() {
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        JSONObject jSONObject = new JSONObject();
        boolean z15 = true;
        if (this.f28102b != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        JSONObject put = jSONObject.put(b9.h.D0, z10);
        if (this.f28103c != null) {
            z11 = true;
        } else {
            z11 = false;
        }
        JSONObject put2 = put.put(b9.h.F0, z11);
        if (this.f28105e != null) {
            z12 = true;
        } else {
            z12 = false;
        }
        JSONObject put3 = put2.put(b9.h.E0, z12);
        if (this.f28107g != null) {
            z13 = true;
        } else {
            z13 = false;
        }
        JSONObject put4 = put3.put(b9.h.G0, z13);
        if (this.f28106f != null) {
            z14 = true;
        } else {
            z14 = false;
        }
        JSONObject put5 = put4.put(b9.h.I0, z14);
        if (this.f28104d == null) {
            z15 = false;
        }
        JSONObject put6 = put5.put(b9.h.H0, z15);
        kotlin.jvm.internal.r.f(put6, "JSONObject()\n        .pu…\"icon\", iconView != null)");
        return put6;
    }

    public String toString() {
        return "ISNNativeAdViewHolder(containerView=" + this.f28101a + ", titleView=" + this.f28102b + ", advertiserView=" + this.f28103c + ", iconView=" + this.f28104d + ", bodyView=" + this.f28105e + ", mediaView=" + this.f28106f + ", ctaView=" + this.f28107g + ", privacyIconView=" + this.f28108h + ')';
    }

    public /* synthetic */ vh(rh rhVar, View view, View view2, View view3, View view4, View view5, View view6, View view7, int i10, kotlin.jvm.internal.j jVar) {
        this(rhVar, (i10 & 2) != 0 ? null : view, (i10 & 4) != 0 ? null : view2, (i10 & 8) != 0 ? null : view3, (i10 & 16) != 0 ? null : view4, (i10 & 32) != 0 ? null : view5, (i10 & 64) != 0 ? null : view6, view7);
    }

    public final vh a(rh containerView, View view, View view2, View view3, View view4, View view5, View view6, View privacyIconView) {
        kotlin.jvm.internal.r.g(containerView, "containerView");
        kotlin.jvm.internal.r.g(privacyIconView, "privacyIconView");
        return new vh(containerView, view, view2, view3, view4, view5, view6, privacyIconView);
    }

    public final View b() {
        return this.f28102b;
    }

    public final void c(View view) {
        this.f28107g = view;
    }

    public final void d(View view) {
        this.f28104d = view;
    }

    public final void e(View view) {
        this.f28106f = view;
    }

    public final void f(View view) {
        kotlin.jvm.internal.r.g(view, "<set-?>");
        this.f28108h = view;
    }

    public final void g(View view) {
        this.f28102b = view;
    }

    public final void b(View view) {
        this.f28105e = view;
    }

    public final void a(View view) {
        this.f28103c = view;
    }

    public final void a(rh rhVar) {
        kotlin.jvm.internal.r.g(rhVar, "<set-?>");
        this.f28101a = rhVar;
    }

    public final void a(a aVar) {
        this.f28109i = aVar;
    }

    private static final void a(vh vhVar, View view, b bVar) {
        if (view != null) {
            view.setOnClickListener(new c10(vhVar, bVar));
        }
    }

    public static final void a(vh this$0, b viewName, View view) {
        kotlin.jvm.internal.r.g(this$0, "this$0");
        kotlin.jvm.internal.r.g(viewName, "$viewName");
        a aVar = this$0.f28109i;
        if (aVar != null) {
            aVar.a(viewName);
        }
    }
}
