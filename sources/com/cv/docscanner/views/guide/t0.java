package com.cv.docscanner.views.guide;

import android.content.Context;
import android.content.Intent;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.cv.docscanner.R;
import com.cv.docscanner.activity.CustomThemeActivity;
import com.cv.lufick.common.helper.q3;
import com.cv.lufick.common.helper.u4;
import com.google.android.material.card.MaterialCardView;
/* compiled from: ThemeInfoLayout.java */
/* loaded from: classes2.dex */
public class t0 extends RelativeLayout {

    /* renamed from: a  reason: collision with root package name */
    Context f12553a;

    /* renamed from: b  reason: collision with root package name */
    u4 f12554b;

    /* renamed from: c  reason: collision with root package name */
    View f12555c;

    /* renamed from: d  reason: collision with root package name */
    TextView f12556d;

    /* renamed from: e  reason: collision with root package name */
    MaterialCardView f12557e;

    public t0(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f12553a = context;
        this.f12554b = com.cv.lufick.common.helper.c.d().f();
        View inflate = View.inflate(context, R.layout.theme_layout, this);
        this.f12555c = inflate.findViewById(R.id.close_text);
        this.f12556d = (TextView) inflate.findViewById(R.id.theme_txt);
        this.f12557e = (MaterialCardView) inflate.findViewById(R.id.cardview);
        i();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void d(View view) {
        setVisibility(8);
        this.f12554b.k("Theme_NEVER_REMIND", true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void e(View view) {
        h();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void f(View view) {
        h();
    }

    public static boolean g(Context context) {
        try {
            u4 f10 = com.cv.lufick.common.helper.c.d().f();
            if (f10.d("Theme_NEVER_REMIND", false)) {
                return false;
            }
            int f11 = f10.f("ADD_THEME_COUNTER", 1) + 1;
            f10.l("ADD_THEME_COUNTER", f11);
            if (f11 <= 7 || sh.a.e(context) <= q3.c(500) || !r6.a.c()) {
                return false;
            }
            int f12 = f10.f("THEME_BANNER_VISIBLE_COUNT", 1);
            if (f12 >= 3) {
                f10.k("Theme_NEVER_REMIND", true);
                return false;
            }
            f10.l("THEME_BANNER_VISIBLE_COUNT", f12 + 1);
            return true;
        } catch (Exception e10) {
            o6.a.h(e10);
            return false;
        }
    }

    private void h() {
        setVisibility(8);
        this.f12554b.k("Theme_NEVER_REMIND", true);
        this.f12553a.startActivity(new Intent(this.f12553a, CustomThemeActivity.class));
    }

    private void i() {
        this.f12555c.setOnClickListener(new View.OnClickListener() { // from class: com.cv.docscanner.views.guide.q0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                t0.this.d(view);
            }
        });
        this.f12557e.setOnClickListener(new View.OnClickListener() { // from class: com.cv.docscanner.views.guide.r0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                t0.this.e(view);
            }
        });
        this.f12556d.setOnClickListener(new View.OnClickListener() { // from class: com.cv.docscanner.views.guide.s0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                t0.this.f(view);
            }
        });
    }
}
