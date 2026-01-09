package com.cv.docscanner.views.guide;

import android.app.Activity;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import com.cv.docscanner.R;
import com.cv.docscanner.activity.AppMainActivity;
import com.cv.lufick.common.helper.u4;
/* compiled from: SubscriptionDisabledInfoLayout.java */
/* loaded from: classes2.dex */
public class k0 extends LinearLayout {

    /* renamed from: a  reason: collision with root package name */
    View f12517a;

    /* renamed from: b  reason: collision with root package name */
    public CardView f12518b;

    /* renamed from: c  reason: collision with root package name */
    u4 f12519c;

    /* renamed from: d  reason: collision with root package name */
    TextView f12520d;

    /* renamed from: e  reason: collision with root package name */
    Context f12521e;

    public k0(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        try {
            this.f12521e = context;
            this.f12519c = com.cv.lufick.common.helper.c.d().f();
            View inflate = View.inflate(context, R.layout.sub_disabled_info_layout, this);
            this.f12520d = (TextView) inflate.findViewById(R.id.manage_subscription);
            this.f12517a = inflate.findViewById(R.id.close_text);
            this.f12518b = (CardView) inflate.findViewById(R.id.sub);
            this.f12520d.setOnClickListener(new View.OnClickListener() { // from class: com.cv.docscanner.views.guide.h0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    k0.this.d(view);
                }
            });
            this.f12518b.setOnClickListener(new View.OnClickListener() { // from class: com.cv.docscanner.views.guide.i0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    k0.this.e(view);
                }
            });
            this.f12517a.setOnClickListener(new View.OnClickListener() { // from class: com.cv.docscanner.views.guide.j0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    k0.this.f(view);
                }
            });
            setVisibility(0);
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void d(View view) {
        xf.i.K0(this.f12521e, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void e(View view) {
        xf.i.K0(this.f12521e, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void f(View view) {
        l5.d dVar;
        setVisibility(8);
        this.f12519c.k("SUBSCRIPTION_DISABLED_STATE_KEY", false);
        Activity l10 = com.cv.lufick.common.helper.e0.l(this);
        if ((l10 instanceof AppMainActivity) && (dVar = ((AppMainActivity) l10).f11089p) != null) {
            dVar.f();
        }
    }

    public static boolean g() {
        try {
            if (l5.c.b()) {
                return false;
            }
            return com.cv.lufick.common.helper.c.d().f().c("SUBSCRIPTION_DISABLED_STATE_KEY");
        } catch (Exception e10) {
            o6.a.h(e10);
            return false;
        }
    }
}
