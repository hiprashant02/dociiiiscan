package com.cv.docscanner.views.guide;

import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import android.widget.Toast;
import com.cv.docscanner.R;
import com.cv.lufick.common.helper.k2;
import com.cv.lufick.common.helper.q3;
import com.cv.lufick.common.helper.u4;
import com.mikepenz.community_material_typeface_library.CommunityMaterial;
import com.mikepenz.iconics.view.IconicsImageView;
/* compiled from: FacebookInfoLayout.java */
/* loaded from: classes2.dex */
public class l extends RelativeLayout {

    /* renamed from: a  reason: collision with root package name */
    Context f12522a;

    /* renamed from: b  reason: collision with root package name */
    u4 f12523b;

    /* renamed from: c  reason: collision with root package name */
    FrameLayout f12524c;

    /* renamed from: d  reason: collision with root package name */
    FrameLayout f12525d;

    /* renamed from: e  reason: collision with root package name */
    IconicsImageView f12526e;

    /* renamed from: f  reason: collision with root package name */
    IconicsImageView f12527f;

    /* renamed from: g  reason: collision with root package name */
    IconicsImageView f12528g;

    public l(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        try {
            this.f12522a = context;
            this.f12523b = com.cv.lufick.common.helper.c.d().f();
            View inflate = View.inflate(context, R.layout.facebook_info_layout, this);
            GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.BL_TR, new int[]{Color.parseColor("#405de6"), Color.parseColor("#5851db"), Color.parseColor("#833ab4"), Color.parseColor("#c13584"), Color.parseColor("#e1306c"), Color.parseColor("#fd1d1d")});
            gradientDrawable.setCornerRadius(q3.c(4));
            findViewById(R.id.container_bg_layout).setBackground(gradientDrawable);
            this.f12524c = (FrameLayout) inflate.findViewById(R.id.button_layout_facebook);
            this.f12525d = (FrameLayout) inflate.findViewById(R.id.button_layout_insta);
            this.f12526e = (IconicsImageView) inflate.findViewById(R.id.close_img);
            this.f12527f = (IconicsImageView) inflate.findViewById(R.id.fb_btn);
            this.f12528g = (IconicsImageView) inflate.findViewById(R.id.insta_btn);
            this.f12527f.setIcon(k2.n(CommunityMaterial.Icon2.cmd_facebook).k(q3.b(R.color.white)).e(R.color.facebook).L(62).F(30).h(0).f(q3.b(R.color.facebook)).D(2));
            this.f12528g.setIcon(k2.n(CommunityMaterial.Icon2.cmd_instagram).k(q3.b(R.color.white)).e(R.color.dark_orange_40).L(62).F(30).h(0).f(q3.b(R.color.dark_orange_40)));
            h();
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }

    public static String f() {
        return "CLOSE_FACEBOOK_INFO_COUNTER";
    }

    public static String g() {
        return "SHOW_FACEBOOK_INFO_COUNTER";
    }

    private void h() {
        this.f12526e.setOnClickListener(new View.OnClickListener() { // from class: com.cv.docscanner.views.guide.g
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                l.this.i(view);
            }
        });
        this.f12524c.setOnClickListener(new View.OnClickListener() { // from class: com.cv.docscanner.views.guide.h
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                l.this.j(view);
            }
        });
        this.f12527f.setOnClickListener(new View.OnClickListener() { // from class: com.cv.docscanner.views.guide.i
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                l.this.k(view);
            }
        });
        this.f12528g.setOnClickListener(new View.OnClickListener() { // from class: com.cv.docscanner.views.guide.j
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                l.this.l(view);
            }
        });
        this.f12525d.setOnClickListener(new View.OnClickListener() { // from class: com.cv.docscanner.views.guide.k
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                l.this.m(view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void i(View view) {
        setVisibility(8);
        this.f12523b.l(f(), this.f12523b.f(f(), 1) + 1);
        this.f12523b.l(g(), 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void j(View view) {
        o("https://www.facebook.com/lufick.documentscanner");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void k(View view) {
        o("https://www.facebook.com/lufick.documentscanner");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void l(View view) {
        o("https://www.instagram.com/doc_scanner/");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void m(View view) {
        o("https://www.instagram.com/doc_scanner/");
    }

    public static String n() {
        return "SHOW_FACEBOOK_INFO_NEVER_REMIND";
    }

    private void o(String str) {
        try {
            setVisibility(8);
            this.f12523b.k(n(), true);
            if (TextUtils.equals(str, "https://www.facebook.com/lufick.documentscanner")) {
                p(this.f12522a);
            } else {
                this.f12522a.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)));
            }
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }

    public static void p(Context context) {
        try {
            try {
                context.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("fb://page/105101381902719")));
            } catch (Exception e10) {
                Toast.makeText(context, o6.a.h(e10), 0).show();
            }
        } catch (Exception unused) {
            context.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("https://www.facebook.com/lufick.documentscanner")));
        }
    }

    public static boolean q(Context context) {
        try {
            u4 f10 = com.cv.lufick.common.helper.c.d().f();
            if (f10.d(n(), false)) {
                return false;
            }
            int f11 = f10.f(g(), 1) + 1;
            f10.l(g(), f11);
            if (f11 <= 9) {
                return false;
            }
            if (f10.f(f(), 1) > 3) {
                f10.k(n(), true);
                return false;
            } else if (sh.a.e(context) <= q3.c(500) || !r6.a.c()) {
                return false;
            } else {
                int f12 = f10.f("FACEBOOK_BANNER_VISIBLE_COUNT", 1);
                if (f12 >= 4) {
                    f10.k(n(), true);
                    return false;
                }
                f10.l("FACEBOOK_BANNER_VISIBLE_COUNT", f12 + 1);
                return true;
            }
        } catch (Exception e10) {
            o6.a.h(e10);
            return false;
        }
    }
}
