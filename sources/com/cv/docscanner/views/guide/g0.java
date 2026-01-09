package com.cv.docscanner.views.guide;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import com.cv.docscanner.R;
import com.cv.lufick.common.helper.u4;
import java.util.concurrent.TimeUnit;
/* compiled from: SubCancelledAutoRenewInfoLayout.java */
/* loaded from: classes2.dex */
public class g0 extends LinearLayout {

    /* renamed from: a  reason: collision with root package name */
    View f12505a;

    /* renamed from: b  reason: collision with root package name */
    public CardView f12506b;

    /* renamed from: c  reason: collision with root package name */
    u4 f12507c;

    /* renamed from: d  reason: collision with root package name */
    TextView f12508d;

    /* renamed from: e  reason: collision with root package name */
    Context f12509e;

    public g0(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        try {
            this.f12509e = context;
            this.f12507c = com.cv.lufick.common.helper.c.d().f();
            View inflate = View.inflate(context, R.layout.sub_can_autorenew_info_layout, this);
            this.f12508d = (TextView) inflate.findViewById(R.id.manage_subscription);
            this.f12505a = inflate.findViewById(R.id.close_text);
            this.f12506b = (CardView) inflate.findViewById(R.id.sub);
            this.f12508d.setOnClickListener(new View.OnClickListener() { // from class: com.cv.docscanner.views.guide.d0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    g0.this.d(view);
                }
            });
            this.f12506b.setOnClickListener(new View.OnClickListener() { // from class: com.cv.docscanner.views.guide.e0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    g0.this.e(view);
                }
            });
            this.f12505a.setOnClickListener(new View.OnClickListener() { // from class: com.cv.docscanner.views.guide.f0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    g0.this.f(view);
                }
            });
            setVisibility(0);
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void d(View view) {
        xf.i.K0(this.f12509e, this.f12507c.i("SUBSCRIPTION_AUTO_RENEW_CANCELLED_STATE_KEY"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void e(View view) {
        xf.i.K0(this.f12509e, this.f12507c.i("SUBSCRIPTION_AUTO_RENEW_CANCELLED_STATE_KEY"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void f(View view) {
        setVisibility(8);
        this.f12507c.k("SUB_AUTO_RENEW_DISABLED_NEVER_REMIND", true);
        this.f12507c.n("SUB_AUTO_RENEW_DISABLED_NEVER_REMIND_DATE", System.currentTimeMillis());
        this.f12507c.o("SUBSCRIPTION_AUTO_RENEW_CANCELLED_STATE_KEY", "");
    }

    public static boolean g() {
        try {
            u4 f10 = com.cv.lufick.common.helper.c.d().f();
            if (f10.d("SUB_AUTO_RENEW_DISABLED_NEVER_REMIND", false)) {
                if (TimeUnit.MILLISECONDS.toDays(System.currentTimeMillis() - f10.h("SUB_AUTO_RENEW_DISABLED_NEVER_REMIND_DATE", System.currentTimeMillis())) >= 30) {
                    f10.k("SUB_AUTO_RENEW_DISABLED_NEVER_REMIND", false);
                }
                return false;
            } else if (TextUtils.isEmpty(f10.i("SUBSCRIPTION_AUTO_RENEW_CANCELLED_STATE_KEY"))) {
                return false;
            } else {
                return true;
            }
        } catch (Exception e10) {
            o6.a.h(e10);
            return false;
        }
    }
}
