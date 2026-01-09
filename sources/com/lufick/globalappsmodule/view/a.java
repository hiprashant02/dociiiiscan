package com.lufick.globalappsmodule.view;

import android.content.Context;
import android.graphics.Color;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.StrikethroughSpan;
import android.util.Log;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import cg.c;
import cg.d;
import cg.e;
import com.android.billingclient.api.f;
import com.facebook.shimmer.ShimmerFrameLayout;
import com.google.android.material.card.MaterialCardView;
import com.lufick.globalappsmodule.R$color;
import com.lufick.globalappsmodule.R$id;
import com.lufick.globalappsmodule.R$layout;
import com.lufick.globalappsmodule.R$string;
import com.lufick.globalappsmodule.billing.ProductSKUType;
import com.microsoft.identity.common.java.authscheme.TokenAuthenticationScheme;
import com.microsoft.identity.common.java.cache.CacheKeyValueDelegate;
import com.mikepenz.community_material_typeface_library.CommunityMaterial;
import com.mikepenz.iconics.view.IconicsImageView;
import java.text.DecimalFormat;
import java.util.Iterator;
import java.util.List;
import sg.b;
import vf.b;
import wf.b0;
import wf.c0;
import wf.f0;
import xf.i;
/* compiled from: PremiumHomeView.java */
/* loaded from: classes4.dex */
public class a extends com.mikepenz.fastadapter.items.a<a, C0431a> {

    /* renamed from: a  reason: collision with root package name */
    i f30247a;

    /* renamed from: b  reason: collision with root package name */
    public f0 f30248b;

    /* renamed from: c  reason: collision with root package name */
    public f0 f30249c;

    /* renamed from: d  reason: collision with root package name */
    public f0 f30250d;

    /* renamed from: e  reason: collision with root package name */
    public boolean f30251e;

    /* renamed from: f  reason: collision with root package name */
    public String f30252f;

    public a(i iVar) {
        this.f30247a = iVar;
    }

    public static void f(TextView textView, c cVar) {
        if (textView != null && cVar != null) {
            try {
                int i10 = cVar.f8078d;
                if (i10 > 0) {
                    textView.setLineSpacing(i10, 1.0f);
                }
                int i11 = cVar.f8079e;
                if (i11 >= 10) {
                    textView.setTextSize(i11);
                }
                vf.c.m(textView, cVar.f8080f);
            } catch (Exception e10) {
                b.a(e10);
            }
        }
    }

    static long g(long j10, int i10) {
        if (i10 == 0) {
            return 0L;
        }
        return (j10 * 100) / (100 - i10);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int h(String str, int i10) {
        try {
            return Color.parseColor(str);
        } catch (Throwable unused) {
            return i10;
        }
    }

    public static hh.a i(String str, Context context) {
        try {
            return dh.a.a(context, str.substring(0, 3)).a(str.replace(CacheKeyValueDelegate.CACHE_VALUE_SEPARATOR, "_"));
        } catch (Exception unused) {
            String str2 = dh.a.f41463a;
            Log.e(str2, "Wrong icon name: " + str);
            return CommunityMaterial.Icon.cmd_check_decagram;
        }
    }

    @Override // sg.l
    public int getLayoutRes() {
        return R$layout.inflate_premium_home_view_layout;
    }

    @Override // sg.l
    public int getType() {
        return R$id.parent_premium_home_layout;
    }

    @Override // com.mikepenz.fastadapter.items.a
    /* renamed from: j */
    public C0431a getViewHolder(View view) {
        return new C0431a(view);
    }

    /* compiled from: PremiumHomeView.java */
    /* renamed from: com.lufick.globalappsmodule.view.a$a  reason: collision with other inner class name */
    /* loaded from: classes4.dex */
    public static class C0431a extends b.f<a> {
        public TextView A;
        public MaterialCardView B;
        public MaterialCardView C;
        public MaterialCardView D;
        public ShimmerFrameLayout E;
        public TextView F;
        IconicsImageView G;
        IconicsImageView H;
        IconicsImageView I;
        public View J;
        TextView K;
        TextView L;
        TextView M;
        TextView N;
        TextView O;
        TextView P;
        TextView Q;
        TextView R;
        TextView S;
        TextView T;
        public LinearLayout U;
        public LinearLayout V;
        public LinearLayout W;
        public LinearLayout X;
        public PurchaseScreenMsgViewBox Y;
        public PurchaseScreenMsgViewBox Z;

        /* renamed from: a0  reason: collision with root package name */
        public LinearLayout f30253a0;

        /* renamed from: b  reason: collision with root package name */
        public View f30254b;

        /* renamed from: b0  reason: collision with root package name */
        public LinearLayout f30255b0;

        /* renamed from: c  reason: collision with root package name */
        public View f30256c;

        /* renamed from: d  reason: collision with root package name */
        public View f30257d;

        /* renamed from: e  reason: collision with root package name */
        public View f30258e;

        /* renamed from: f  reason: collision with root package name */
        public View f30259f;

        /* renamed from: g  reason: collision with root package name */
        public View f30260g;

        /* renamed from: h  reason: collision with root package name */
        public View f30261h;

        /* renamed from: i  reason: collision with root package name */
        public View f30262i;

        /* renamed from: j  reason: collision with root package name */
        public View f30263j;

        /* renamed from: k  reason: collision with root package name */
        public TextView f30264k;

        /* renamed from: l  reason: collision with root package name */
        public TextView f30265l;

        /* renamed from: m  reason: collision with root package name */
        public TextView f30266m;

        /* renamed from: n  reason: collision with root package name */
        public TextView f30267n;

        /* renamed from: o  reason: collision with root package name */
        public TextView f30268o;

        /* renamed from: p  reason: collision with root package name */
        public TextView f30269p;

        /* renamed from: q  reason: collision with root package name */
        public TextView f30270q;

        /* renamed from: r  reason: collision with root package name */
        public TextView f30271r;

        /* renamed from: s  reason: collision with root package name */
        public TextView f30272s;

        /* renamed from: t  reason: collision with root package name */
        public TextView f30273t;

        /* renamed from: u  reason: collision with root package name */
        public TextView f30274u;

        /* renamed from: v  reason: collision with root package name */
        public TextView f30275v;

        /* renamed from: w  reason: collision with root package name */
        public TextView f30276w;

        /* renamed from: x  reason: collision with root package name */
        public TextView f30277x;

        /* renamed from: y  reason: collision with root package name */
        public TextView f30278y;

        /* renamed from: z  reason: collision with root package name */
        public TextView f30279z;

        public C0431a(View view) {
            super(view);
            this.f30254b = view.findViewById(R$id.loading_layout_monthly);
            this.f30256c = view.findViewById(R$id.loading_layout_yearly);
            this.f30257d = view.findViewById(R$id.loading_layout_permantly);
            this.f30258e = view.findViewById(R$id.btn_content_layout_monthly);
            this.f30259f = view.findViewById(R$id.btn_content_layout_yearly);
            this.f30260g = view.findViewById(R$id.btn_content_layout_permantly);
            this.f30264k = (TextView) view.findViewById(R$id.monthly_amount_text);
            this.f30266m = (TextView) view.findViewById(R$id.monthly_free_trail);
            this.f30269p = (TextView) view.findViewById(R$id.quarterly_desc);
            this.f30275v = (TextView) view.findViewById(R$id.yearly_desc);
            this.f30276w = (TextView) view.findViewById(R$id.lifetime_desc);
            this.f30261h = view.findViewById(R$id.quarterly_offer_tag);
            this.f30262i = view.findViewById(R$id.yearly_offer_tag);
            this.f30263j = view.findViewById(R$id.lifetime_access_purchased);
            this.f30268o = (TextView) view.findViewById(R$id.monthly_subscribed);
            this.f30270q = (TextView) view.findViewById(R$id.yearly_amount_text);
            this.f30272s = (TextView) view.findViewById(R$id.yearly_subscribed);
            this.f30273t = (TextView) view.findViewById(R$id.yearly_free_trail);
            this.f30277x = (TextView) view.findViewById(R$id.lifetime_amount_text);
            this.f30278y = (TextView) view.findViewById(R$id.lifetime_free_trail);
            this.f30279z = (TextView) view.findViewById(R$id.click_to_upgrade_text);
            this.A = (TextView) view.findViewById(R$id.yearly_discount);
            this.J = view.findViewById(R$id.yearly_discount_container);
            this.B = (MaterialCardView) view.findViewById(R$id.quarterly_btn);
            this.C = (MaterialCardView) view.findViewById(R$id.yearly_btn);
            this.D = (MaterialCardView) view.findViewById(R$id.lifetime_purchase_btn);
            this.F = (TextView) view.findViewById(R$id.lifetime_purchase_extra_info);
            this.G = (IconicsImageView) view.findViewById(R$id.lifetime_purchase_extra_info_icon);
            this.I = (IconicsImageView) view.findViewById(R$id.yearly_offer_icon);
            this.H = (IconicsImageView) view.findViewById(R$id.quarterly_offer_icon);
            this.K = (TextView) view.findViewById(R$id.loading_text_monthly);
            this.L = (TextView) view.findViewById(R$id.loading_text_yearly);
            this.M = (TextView) view.findViewById(R$id.loading_text_permantly);
            this.U = (LinearLayout) view.findViewById(R$id.read_more_layout);
            this.V = (LinearLayout) view.findViewById(R$id.subscribed_monthly_view);
            this.W = (LinearLayout) view.findViewById(R$id.subscribed_yearly_view);
            this.X = (LinearLayout) view.findViewById(R$id.subscribed_lifetime_view);
            this.N = (TextView) view.findViewById(R$id.manage_subscription_text);
            this.O = (TextView) view.findViewById(R$id.terms_condition_text);
            this.Q = (TextView) view.findViewById(R$id.terms_condition_for_lifetime_plan);
            this.P = (TextView) view.findViewById(R$id.terms_condition_for_sub_plan);
            this.Y = (PurchaseScreenMsgViewBox) view.findViewById(R$id.offer_msg_box_one);
            this.Z = (PurchaseScreenMsgViewBox) view.findViewById(R$id.offer_msg_box_two);
            this.f30253a0 = (LinearLayout) view.findViewById(R$id.premium_missing_layout_one);
            this.f30255b0 = (LinearLayout) view.findViewById(R$id.premium_missing_layout_two);
            this.R = (TextView) view.findViewById(R$id.monthly_offer_text);
            this.S = (TextView) view.findViewById(R$id.yearly_offer_text);
            this.f30267n = (TextView) view.findViewById(R$id.monthly_footer_text);
            this.f30265l = (TextView) view.findViewById(R$id.main_price_helper_monthly);
            this.f30274u = (TextView) view.findViewById(R$id.yearly_footer_text);
            this.f30271r = (TextView) view.findViewById(R$id.main_price_helper_yearly);
            this.E = (ShimmerFrameLayout) view.findViewById(R$id.subscription_msg);
            this.T = (TextView) view.findViewById(R$id.subscription_type_msg);
            this.f30279z.setVisibility(8);
            this.f30263j.setVisibility(8);
        }

        private void A(a aVar, i iVar, e eVar, f fVar) {
            f.e eVar2;
            if (aVar.f30249c.f54277d) {
                this.W.setVisibility(0);
                this.f30279z.setVisibility(8);
                this.J.setVisibility(8);
            } else {
                this.W.setVisibility(8);
            }
            c cVar = eVar.f8098b;
            cg.f j10 = j(iVar, fVar, cVar, i.f54762p, cVar.f8076b);
            if (j10 != null && (eVar2 = j10.f8104a) != null) {
                iVar.E0(this.f30270q, eVar2);
                iVar.F0(this.f30275v, this.f30271r, j10);
                a.f(this.f30275v, eVar.f8098b);
                iVar.D0(this.f30273t, j10, eVar.f8098b);
                q(this.f30274u, eVar.f8098b);
                d dVar = j10.f8105b;
                if (dVar != null && !TextUtils.isEmpty(dVar.f8088e)) {
                    this.I.setIcon(new dh.c(vf.a.a()).v(a.i(j10.f8105b.f8088e, vf.a.a())).m(R$color.white));
                    this.f30262i.setVisibility(0);
                    this.S.setText(j10.f8105b.f8088e);
                } else {
                    this.f30262i.setVisibility(8);
                }
                this.C.setOnClickListener(new gg.d(iVar, j10));
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ void n(i iVar, cg.f fVar, View view) {
            if (iVar.s0()) {
                b0.u(iVar, iVar.getString(R$string.you_have_to_life_time_purchaes));
            } else {
                iVar.f54764a.f54796c.Q(iVar.n0(), fVar.f8104a);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ void o(i iVar, View view) {
            iVar.f54764a.f54796c.P(iVar.k0(), ProductSKUType.INAPP);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ void p(i iVar, cg.f fVar, View view) {
            if (iVar.s0()) {
                b0.u(iVar, iVar.getString(R$string.you_have_to_life_time_purchaes));
            } else {
                iVar.f54764a.f54796c.Q(iVar.p0(), fVar.f8104a);
            }
        }

        private void r(a aVar, long j10, i iVar, e eVar) {
            f fVar;
            f fVar2;
            y(aVar, iVar);
            f0 f0Var = aVar.f30248b;
            if (f0Var != null && (fVar2 = f0Var.f54275b) != null) {
                x(aVar, iVar, eVar, fVar2);
            }
            f0 f0Var2 = aVar.f30249c;
            if (f0Var2 != null && (fVar = f0Var2.f54275b) != null) {
                A(aVar, iVar, eVar, fVar);
            }
            f0 f0Var3 = aVar.f30250d;
            if (f0Var3 != null && f0Var3.f54275b != null) {
                z(aVar, iVar, eVar.f8099c);
            }
        }

        private void s(e eVar) {
            if (!TextUtils.isEmpty(eVar.f8102f)) {
                this.P.setVisibility(0);
                this.P.setText(eVar.f8102f);
            }
            if (!TextUtils.isEmpty(eVar.f8103g)) {
                this.Q.setVisibility(0);
                this.Q.setText(eVar.f8103g);
            }
        }

        private void t(boolean z10, String str) {
            try {
                if (z10) {
                    this.f30254b.setVisibility(0);
                    this.f30256c.setVisibility(0);
                    this.f30257d.setVisibility(0);
                    this.f30258e.setVisibility(4);
                    this.f30259f.setVisibility(4);
                    this.f30260g.setVisibility(4);
                } else {
                    this.f30254b.setVisibility(8);
                    this.f30256c.setVisibility(8);
                    this.f30257d.setVisibility(8);
                    this.f30258e.setVisibility(0);
                    this.f30259f.setVisibility(0);
                    this.f30260g.setVisibility(0);
                }
                if (TextUtils.isEmpty(str)) {
                    str = bg.f.c(R$string.loading);
                }
                TextView textView = this.K;
                if (textView != null) {
                    textView.setText(str);
                }
                TextView textView2 = this.L;
                if (textView2 != null) {
                    textView2.setText(str);
                }
                TextView textView3 = this.M;
                if (textView3 != null) {
                    textView3.setText(str);
                }
            } catch (Exception e10) {
                vf.b.a(e10);
            }
        }

        private void x(a aVar, i iVar, e eVar, f fVar) {
            f.e eVar2;
            if (aVar.f30248b.f54277d) {
                this.V.setVisibility(0);
                this.f30279z.setVisibility(0);
            } else {
                this.V.setVisibility(8);
                this.f30279z.setVisibility(8);
            }
            c cVar = eVar.f8097a;
            cg.f j10 = j(iVar, fVar, cVar, i.f54763q, cVar.f8076b);
            if (j10 != null && (eVar2 = j10.f8104a) != null) {
                iVar.E0(this.f30264k, eVar2);
                iVar.F0(this.f30269p, this.f30265l, j10);
                a.f(this.f30269p, eVar.f8097a);
                iVar.D0(this.f30266m, j10, eVar.f8097a);
                q(this.f30267n, eVar.f8097a);
                d dVar = j10.f8105b;
                if (dVar != null && !TextUtils.isEmpty(dVar.f8088e)) {
                    this.H.setIcon(new dh.c(vf.a.a()).v(a.i(j10.f8105b.f8088e, vf.a.a())).m(R$color.white));
                    this.f30261h.setVisibility(0);
                    this.R.setText(j10.f8105b.f8088e);
                } else {
                    this.f30261h.setVisibility(8);
                }
                this.B.setOnClickListener(new gg.e(iVar, j10));
            }
        }

        private void y(a aVar, i iVar) {
            f0 f0Var;
            f0 f0Var2;
            f0 f0Var3 = aVar.f30248b;
            if ((f0Var3 != null && f0Var3.f54275b != null && f0Var3.f54277d) || (((f0Var = aVar.f30249c) != null && f0Var.f54275b != null && f0Var.f54277d) || ((f0Var2 = aVar.f30250d) != null && f0Var2.f54275b != null && f0Var2.f54277d))) {
                this.E.setVisibility(0);
                this.T.setText(iVar.getString(R$string.you_have_an_active_premium_plan));
                return;
            }
            this.E.setVisibility(8);
        }

        @Override // sg.b.f
        /* renamed from: h */
        public void bindView(a aVar, List<Object> list) {
            try {
                this.J.setVisibility(8);
                i iVar = aVar.f30247a;
                e m02 = iVar.m0();
                t(aVar.f30251e, aVar.f30252f);
                f0 f0Var = aVar.f30248b;
                if (f0Var != null && f0Var.f54276c) {
                    t(aVar.f30251e, aVar.f30252f);
                }
                v(aVar);
                r(aVar, 0L, iVar, m02);
                this.N.setOnClickListener(new gg.b(iVar));
                this.O.setOnClickListener(new gg.c(iVar));
                s(m02);
                w(m02);
            } catch (Throwable th2) {
                vf.b.a(th2);
            }
        }

        boolean i(i iVar, String[] strArr) {
            if (strArr == null) {
                return true;
            }
            try {
                if (strArr.length <= 0) {
                    return true;
                }
                boolean z10 = true;
                for (String str : strArr) {
                    if (str.equals("quarterly")) {
                        z10 = !iVar.t0();
                        if (!z10) {
                            break;
                        }
                    } else {
                        if (str.equals("yearly") && !(!iVar.u0())) {
                            break;
                        }
                    }
                }
                return z10;
            } catch (Exception e10) {
                vf.b.a(e10);
                return true;
            }
        }

        cg.f j(i iVar, f fVar, c cVar, String str, String[] strArr) {
            cg.f fVar2 = new cg.f();
            if (fVar.d() != null && fVar.d().size() > 0) {
                if (!i(iVar, strArr)) {
                    fVar2.f8104a = fVar.d().get(fVar.d().size() - 1);
                    return fVar2;
                }
                for (f.e eVar : fVar.d()) {
                    if (eVar.a() != null && !eVar.a().isEmpty()) {
                        Iterator<String> it2 = eVar.a().iterator();
                        while (true) {
                            if (!it2.hasNext()) {
                                break;
                            }
                            String next = it2.next();
                            if (TextUtils.equals(next, str)) {
                                fVar2.f8104a = eVar;
                                fVar2.f8105b = k(next, cVar);
                                break;
                            }
                        }
                        if (fVar2.f8104a != null) {
                            break;
                        }
                    }
                }
                if (fVar2.f8104a == null) {
                    fVar2.f8104a = fVar.d().get(fVar.d().size() - 1);
                }
            }
            return fVar2;
        }

        d k(String str, c cVar) {
            try {
                d[] dVarArr = cVar.f8077c;
                if (dVarArr == null || dVarArr.length <= 0) {
                    return null;
                }
                for (d dVar : dVarArr) {
                    if (TextUtils.equals(str, dVar.f8086c)) {
                        return dVar;
                    }
                }
                return null;
            } catch (Exception unused) {
                return null;
            }
        }

        void q(TextView textView, c cVar) {
            if (textView != null && cVar != null) {
                try {
                    if (!TextUtils.isEmpty(cVar.f8081g)) {
                        textView.setText(cVar.f8081g);
                        vf.c.m(textView, cVar.f8082h);
                        textView.setVisibility(0);
                    }
                } catch (Exception unused) {
                }
            }
        }

        void v(a aVar) {
            int i10;
            boolean H0 = aVar.f30247a.H0();
            int i11 = 0;
            if (H0) {
                i10 = 0;
            } else {
                i10 = 8;
            }
            if (H0) {
                i11 = 8;
            }
            LinearLayout linearLayout = this.f30255b0;
            if (linearLayout != null) {
                linearLayout.setVisibility(i11);
            }
            LinearLayout linearLayout2 = this.f30253a0;
            if (linearLayout2 != null) {
                linearLayout2.setVisibility(i10);
            }
        }

        void w(e eVar) {
            cg.b bVar;
            cg.b bVar2;
            PurchaseScreenMsgViewBox purchaseScreenMsgViewBox = this.Y;
            if (purchaseScreenMsgViewBox != null && (bVar2 = eVar.f8100d) != null) {
                purchaseScreenMsgViewBox.b(bVar2);
            }
            PurchaseScreenMsgViewBox purchaseScreenMsgViewBox2 = this.Z;
            if (purchaseScreenMsgViewBox2 != null && (bVar = eVar.f8101e) != null) {
                purchaseScreenMsgViewBox2.b(bVar);
            }
        }

        public void z(a aVar, i iVar, c cVar) {
            d dVar;
            long j10;
            Character ch2;
            String str = "";
            try {
                f0 f0Var = aVar.f30250d;
                if (f0Var != null) {
                    String b10 = f0Var.b();
                    long a10 = f0Var.a();
                    boolean z10 = f0Var.f54277d;
                    boolean z11 = f0Var.f54276c;
                    this.f30263j.setVisibility(8);
                    try {
                        d[] dVarArr = cVar.f8077c;
                        if (dVarArr != null && dVarArr.length > 0) {
                            for (d dVar2 : dVarArr) {
                                if (TextUtils.equals(dVar2.f8086c, "life-time-subscription")) {
                                    dVar = dVar2;
                                    break;
                                }
                            }
                        }
                    } catch (Exception unused) {
                    }
                    dVar = null;
                    if (dVar == null) {
                        dVar = new d();
                    }
                    try {
                        j10 = a.g(a10, dVar.f8084a);
                        if (j10 > 0) {
                            try {
                                DecimalFormat decimalFormat = new DecimalFormat("0.00");
                                StringBuilder sb2 = new StringBuilder();
                                if (!dVar.f8092i) {
                                    ch2 = "";
                                } else {
                                    ch2 = Character.valueOf(b10.charAt(0));
                                }
                                sb2.append(ch2);
                                sb2.append(decimalFormat.format(j10 / 1000000));
                                str = sb2.toString();
                            } catch (Exception unused2) {
                            }
                        }
                    } catch (Exception unused3) {
                        j10 = 0;
                    }
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    if (!TextUtils.isEmpty(dVar.f8089f)) {
                        spannableStringBuilder.append((CharSequence) "* ").append((CharSequence) dVar.f8089f).append((CharSequence) ".\n");
                    }
                    if (dVar.f8084a > 0 && j10 > 0 && !TextUtils.isEmpty(str)) {
                        spannableStringBuilder.append((CharSequence) "* Pay ").append(str, new StrikethroughSpan(), 33).append((CharSequence) TokenAuthenticationScheme.SCHEME_DELIMITER).append((CharSequence) b10).append((CharSequence) " for life time access").append((CharSequence) dVar.f8085b).append((CharSequence) "\n");
                    }
                    if (!TextUtils.isEmpty(dVar.f8090g)) {
                        spannableStringBuilder.append((CharSequence) "* ").append((CharSequence) dVar.f8090g).append((CharSequence) ".\n");
                    }
                    c0.a(spannableStringBuilder);
                    if (TextUtils.isEmpty(spannableStringBuilder)) {
                        this.f30276w.setVisibility(8);
                    } else {
                        this.f30276w.setVisibility(0);
                        this.f30276w.setText(spannableStringBuilder);
                    }
                    a.f(this.f30276w, cVar);
                    if (z10) {
                        if (TextUtils.isEmpty(b10)) {
                            this.f30277x.setText("Purchased");
                        } else {
                            this.f30277x.setText(b10);
                        }
                        this.f30278y.setVisibility(0);
                        this.f30278y.setText(bg.f.c(R$string.you_have_to_life_time_purchaes));
                        this.X.setVisibility(0);
                    } else if (!TextUtils.isEmpty(b10)) {
                        this.X.setVisibility(8);
                        this.f30277x.setText(b10 + "/" + bg.f.c(R$string.lifetime_text));
                        this.f30278y.setVisibility(0);
                        this.f30278y.setText(bg.f.c(R$string.life_time_premium_access));
                        q(this.f30278y, cVar);
                    } else if (z11) {
                        this.f30278y.setVisibility(8);
                        this.f30277x.setText(bg.f.c(R$string.error));
                    } else {
                        this.f30278y.setVisibility(8);
                        this.f30277x.setText(bg.f.c(R$string.loading));
                    }
                    if (!TextUtils.isEmpty(dVar.f8088e)) {
                        hh.a i10 = a.i(dVar.f8087d, vf.a.a());
                        this.F.setText(dVar.f8088e);
                        this.G.setIcon(new dh.c(vf.a.a()).v(i10).m(R$color.white));
                        this.f30263j.setVisibility(0);
                    } else {
                        this.f30263j.setVisibility(8);
                    }
                    this.D.setOnClickListener(new gg.f(iVar));
                }
            } catch (Exception e10) {
                vf.b.a(e10);
            }
        }

        @Override // sg.b.f
        /* renamed from: u */
        public void unbindView(a aVar) {
        }
    }
}
