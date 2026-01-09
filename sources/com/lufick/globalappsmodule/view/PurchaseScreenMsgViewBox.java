package com.lufick.globalappsmodule.view;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import bg.f;
import cg.b;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.GlideException;
import com.bumptech.glide.request.g;
import com.google.android.material.card.MaterialCardView;
import com.lufick.globalappsmodule.R$id;
import com.lufick.globalappsmodule.R$layout;
import com.mikepenz.iconics.view.IconicsImageView;
import q3.h;
import vf.c;
/* loaded from: classes4.dex */
public class PurchaseScreenMsgViewBox extends LinearLayout {

    /* renamed from: a  reason: collision with root package name */
    private final Context f30231a;

    /* renamed from: b  reason: collision with root package name */
    TextView f30232b;

    /* renamed from: c  reason: collision with root package name */
    TextView f30233c;

    /* renamed from: d  reason: collision with root package name */
    TextView f30234d;

    /* renamed from: e  reason: collision with root package name */
    TextView f30235e;

    /* renamed from: f  reason: collision with root package name */
    View f30236f;

    /* renamed from: g  reason: collision with root package name */
    View f30237g;

    /* renamed from: h  reason: collision with root package name */
    View f30238h;

    /* renamed from: i  reason: collision with root package name */
    View f30239i;

    /* renamed from: j  reason: collision with root package name */
    IconicsImageView f30240j;

    /* renamed from: k  reason: collision with root package name */
    LinearLayout f30241k;

    /* renamed from: l  reason: collision with root package name */
    LinearLayout f30242l;

    /* renamed from: m  reason: collision with root package name */
    ImageView f30243m;

    /* renamed from: n  reason: collision with root package name */
    MaterialCardView f30244n;

    /* renamed from: o  reason: collision with root package name */
    View f30245o;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes4.dex */
    public class a implements g<Drawable> {
        a() {
        }

        @Override // com.bumptech.glide.request.g
        /* renamed from: a */
        public boolean b(Drawable drawable, Object obj, h<Drawable> hVar, DataSource dataSource, boolean z10) {
            return false;
        }

        @Override // com.bumptech.glide.request.g
        public boolean c(GlideException glideException, Object obj, h<Drawable> hVar, boolean z10) {
            PurchaseScreenMsgViewBox.this.f30243m.setVisibility(8);
            return false;
        }
    }

    public PurchaseScreenMsgViewBox(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private void a() {
        View inflate = View.inflate(this.f30231a, R$layout.purchase_screen_msg_box, this);
        this.f30245o = inflate;
        this.f30232b = (TextView) inflate.findViewById(R$id.msg_title);
        this.f30233c = (TextView) inflate.findViewById(R$id.msg_title_two);
        this.f30234d = (TextView) inflate.findViewById(R$id.msg_subtitle);
        this.f30236f = inflate.findViewById(R$id.viewLeft1);
        this.f30237g = inflate.findViewById(R$id.viewLeft2);
        this.f30238h = inflate.findViewById(R$id.viewRight1);
        this.f30239i = inflate.findViewById(R$id.viewRight2);
        this.f30235e = (TextView) inflate.findViewById(R$id.msg_terms_con);
        this.f30240j = (IconicsImageView) inflate.findViewById(R$id.msg_icon);
        this.f30241k = (LinearLayout) inflate.findViewById(R$id.msg_title_section);
        this.f30243m = (ImageView) inflate.findViewById(R$id.msg_back_image);
        this.f30244n = (MaterialCardView) inflate.findViewById(R$id.offer_msg_layout);
        this.f30242l = (LinearLayout) inflate.findViewById(R$id.bg_color_layout);
    }

    private void setBackgroundGradient(b bVar) {
        GradientDrawable.Orientation valueOf;
        try {
            int[] iArr = new int[bVar.f8072n.length];
            int i10 = 0;
            while (true) {
                String[] strArr = bVar.f8072n;
                if (i10 >= strArr.length) {
                    break;
                }
                iArr[i10] = com.lufick.globalappsmodule.view.a.h(strArr[i10], -1);
                i10++;
            }
            GradientDrawable.Orientation orientation = GradientDrawable.Orientation.LEFT_RIGHT;
            try {
                valueOf = GradientDrawable.Orientation.valueOf(bVar.f8073o);
            } catch (Exception e10) {
                e10.printStackTrace();
            }
            GradientDrawable gradientDrawable = new GradientDrawable(valueOf, iArr);
            gradientDrawable.setCornerRadius(0.0f);
            LinearLayout linearLayout = this.f30242l;
            if (linearLayout != null) {
                linearLayout.setBackground(gradientDrawable);
            }
        } catch (Exception unused) {
        }
    }

    private void setBackgroundInfo(b bVar) {
        String[] strArr;
        int i10;
        try {
            MaterialCardView materialCardView = this.f30244n;
            if (materialCardView != null && (i10 = bVar.f8074p) > 0) {
                materialCardView.setRadius(f.b(i10));
            }
            LinearLayout linearLayout = this.f30242l;
            if (linearLayout != null && (strArr = bVar.f8072n) != null && strArr.length > 0) {
                if (strArr.length == 1) {
                    linearLayout.setBackgroundColor(com.lufick.globalappsmodule.view.a.h(strArr[0], -1));
                } else {
                    setBackgroundGradient(bVar);
                }
            }
        } catch (Exception e10) {
            vf.b.a(e10);
        }
    }

    public void b(b bVar) {
        try {
            if (bVar.f8069k) {
                setVisibility(0);
                if (bVar.f8070l) {
                    if (vf.a.c().d("SHOW_ALL_SERVER_BANNER", false)) {
                        setVisibility(0);
                    } else {
                        setVisibility(8);
                        return;
                    }
                }
                c.m(this.f30245o, bVar.f8071m);
                if (!TextUtils.isEmpty(bVar.f8061c)) {
                    this.f30234d.setTextColor(com.lufick.globalappsmodule.view.a.h(bVar.f8065g, -16777216));
                    this.f30234d.setText(bVar.f8061c);
                }
                if (!TextUtils.isEmpty(bVar.f8062d)) {
                    this.f30235e.setVisibility(0);
                    this.f30235e.setTextColor(com.lufick.globalappsmodule.view.a.h(bVar.f8065g, -1));
                    this.f30235e.setText(bVar.f8062d);
                } else {
                    this.f30235e.setVisibility(8);
                }
                this.f30240j.setIcon(new dh.c(getContext()).v(com.lufick.globalappsmodule.view.a.i(bVar.f8059a, getContext())).k(com.lufick.globalappsmodule.view.a.h(bVar.f8063e, -16777216)));
                setBackgroundInfo(bVar);
                if (TextUtils.equals(bVar.f8067i, "LEFT")) {
                    this.f30233c.setVisibility(8);
                    this.f30232b.setVisibility(0);
                    if (TextUtils.equals(bVar.f8068j, "LEFT")) {
                        this.f30236f.setVisibility(8);
                        this.f30237g.setVisibility(8);
                        this.f30238h.setVisibility(8);
                        this.f30239i.setVisibility(0);
                    } else if (TextUtils.equals(bVar.f8068j, "RIGHT")) {
                        this.f30236f.setVisibility(0);
                        this.f30237g.setVisibility(8);
                        this.f30238h.setVisibility(8);
                        this.f30239i.setVisibility(8);
                    } else if (TextUtils.equals(bVar.f8068j, "SPACE_BETWEEN")) {
                        this.f30236f.setVisibility(8);
                        this.f30237g.setVisibility(8);
                        this.f30238h.setVisibility(0);
                        this.f30239i.setVisibility(8);
                    } else if (TextUtils.equals(bVar.f8068j, "CENTER")) {
                        this.f30236f.setVisibility(0);
                        this.f30237g.setVisibility(8);
                        this.f30238h.setVisibility(8);
                        this.f30239i.setVisibility(0);
                    }
                } else if (TextUtils.equals(bVar.f8067i, "RIGHT")) {
                    this.f30232b.setVisibility(8);
                    this.f30233c.setVisibility(0);
                    if (TextUtils.equals(bVar.f8068j, "LEFT")) {
                        this.f30236f.setVisibility(8);
                        this.f30237g.setVisibility(8);
                        this.f30238h.setVisibility(8);
                        this.f30239i.setVisibility(0);
                    } else if (TextUtils.equals(bVar.f8068j, "RIGHT")) {
                        this.f30236f.setVisibility(0);
                        this.f30237g.setVisibility(8);
                        this.f30238h.setVisibility(8);
                        this.f30239i.setVisibility(8);
                    } else if (TextUtils.equals(bVar.f8068j, "SPACE_BETWEEN")) {
                        this.f30236f.setVisibility(8);
                        this.f30237g.setVisibility(0);
                        this.f30238h.setVisibility(8);
                        this.f30239i.setVisibility(8);
                    } else if (TextUtils.equals(bVar.f8068j, "CENTER")) {
                        this.f30236f.setVisibility(0);
                        this.f30237g.setVisibility(8);
                        this.f30238h.setVisibility(8);
                        this.f30239i.setVisibility(0);
                    }
                }
                if (TextUtils.isEmpty(bVar.f8060b)) {
                    this.f30232b.setVisibility(8);
                    this.f30233c.setVisibility(8);
                }
                if (TextUtils.isEmpty(bVar.f8059a) && TextUtils.isEmpty(bVar.f8060b)) {
                    this.f30241k.setVisibility(8);
                } else {
                    this.f30241k.setVisibility(0);
                }
                if (!TextUtils.isEmpty(bVar.f8066h)) {
                    this.f30243m.setVisibility(0);
                    com.bumptech.glide.b.u(getContext()).u(bVar.f8066h).K0(new a()).I0(this.f30243m);
                } else {
                    this.f30243m.setVisibility(8);
                }
                if (!TextUtils.isEmpty(bVar.f8060b)) {
                    this.f30232b.setTextColor(com.lufick.globalappsmodule.view.a.h(bVar.f8065g, -16777216));
                    this.f30232b.setText(bVar.f8060b);
                    this.f30233c.setTextColor(com.lufick.globalappsmodule.view.a.h(bVar.f8064f, -16777216));
                    this.f30233c.setText(bVar.f8060b);
                    return;
                }
                this.f30232b.setVisibility(8);
                this.f30233c.setVisibility(8);
                return;
            }
            setVisibility(8);
        } catch (Throwable th2) {
            setVisibility(8);
            vf.b.a(th2);
        }
    }

    public PurchaseScreenMsgViewBox(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f30231a = context;
        a();
    }
}
