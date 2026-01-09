package com.cv.docscanner.views.guide;

import android.content.Context;
import android.content.Intent;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import com.cv.docscanner.R;
import com.cv.docscanner.proApp.InAppActivity;
import com.cv.lufick.common.helper.q3;
import com.cv.lufick.common.helper.u4;
import java.util.concurrent.TimeUnit;
/* compiled from: PremiumInfoLayout.java */
/* loaded from: classes2.dex */
public class a0 extends LinearLayout {

    /* renamed from: a  reason: collision with root package name */
    View f12478a;

    /* renamed from: b  reason: collision with root package name */
    public CardView f12479b;

    /* renamed from: c  reason: collision with root package name */
    u4 f12480c;

    /* renamed from: d  reason: collision with root package name */
    TextView f12481d;

    /* renamed from: e  reason: collision with root package name */
    TextView f12482e;

    /* renamed from: f  reason: collision with root package name */
    Context f12483f;

    public a0(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        try {
            this.f12483f = context;
            this.f12480c = com.cv.lufick.common.helper.c.d().f();
            View inflate = View.inflate(context, R.layout.donation, this);
            this.f12481d = (TextView) inflate.findViewById(R.id.buy_now);
            this.f12478a = inflate.findViewById(R.id.close_text);
            this.f12479b = (CardView) inflate.findViewById(R.id.sub);
            TextView textView = (TextView) inflate.findViewById(R.id.primium_never_remind);
            this.f12482e = textView;
            textView.setVisibility(8);
            j();
            setVisibility(0);
            if (getLayoutTransition() != null) {
                getLayoutTransition().enableTransitionType(3);
            }
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void e(View view) {
        k();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void f(View view) {
        k();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void g(View view) {
        setVisibility(8);
        this.f12480c.l("ADD_PRIMIUM_COUNTER", 1);
        this.f12480c.l("PRIMIUM_CLOSE_COUNTER", this.f12480c.e("PRIMIUM_CLOSE_COUNTER") + 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void h(View view) {
        this.f12480c.k("PRIMIUM_NEVER_REMIND_V2", true);
        this.f12480c.n("PREMIUM_NEVER_REMIND_DATE", System.currentTimeMillis());
        setVisibility(8);
    }

    public static boolean i(Context context) {
        try {
            if (l5.c.b()) {
                return false;
            }
            u4 f10 = com.cv.lufick.common.helper.c.d().f();
            if (f10.d("PRIMIUM_NEVER_REMIND_V2", false)) {
                long h10 = f10.h("PREMIUM_NEVER_REMIND_DATE", System.currentTimeMillis());
                if (TimeUnit.MILLISECONDS.toDays(System.currentTimeMillis() - h10) >= 30) {
                    f10.k("PRIMIUM_NEVER_REMIND_V2", false);
                }
                return false;
            }
            f10.l("ADD_PRIMIUM_COUNTER", f10.f("ADD_PRIMIUM_COUNTER", 1) + 1);
            if (f10.e("ADD_PRIMIUM_COUNTER") < 9 || sh.a.e(context) <= q3.c(500) || !r6.a.c()) {
                return false;
            }
            int f11 = f10.f("PREMIUM_BANNER_SHOW_COUNT", 1);
            if (f11 >= 3) {
                f10.l("ADD_PRIMIUM_COUNTER", 1);
                f10.l("PREMIUM_BANNER_SHOW_COUNT", 1);
                return false;
            }
            f10.l("PREMIUM_BANNER_SHOW_COUNT", f11 + 1);
            return true;
        } catch (Exception e10) {
            o6.a.h(e10);
            return false;
        }
    }

    private void k() {
        getContext().startActivity(new Intent(getContext(), InAppActivity.class));
        this.f12480c.l("ADD_PRIMIUM_COUNTER", 1);
        setVisibility(8);
    }

    void j() {
        this.f12481d.setOnClickListener(new View.OnClickListener() { // from class: com.cv.docscanner.views.guide.w
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                a0.this.e(view);
            }
        });
        this.f12479b.setOnClickListener(new View.OnClickListener() { // from class: com.cv.docscanner.views.guide.x
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                a0.this.f(view);
            }
        });
        this.f12478a.setOnClickListener(new View.OnClickListener() { // from class: com.cv.docscanner.views.guide.y
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                a0.this.g(view);
            }
        });
        this.f12482e.setOnClickListener(new View.OnClickListener() { // from class: com.cv.docscanner.views.guide.z
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                a0.this.h(view);
            }
        });
        if (this.f12480c.e("PRIMIUM_CLOSE_COUNTER") > 1) {
            this.f12482e.setVisibility(0);
        }
    }
}
