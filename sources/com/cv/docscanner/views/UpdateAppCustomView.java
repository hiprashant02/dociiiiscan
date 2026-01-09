package com.cv.docscanner.views;

import android.app.Activity;
import android.content.Context;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.RelativeLayout;
import androidx.cardview.widget.CardView;
import com.cv.docscanner.R;
import com.cv.docscanner.activity.AppMainActivity;
import com.cv.lufick.common.helper.u4;
import com.google.android.gms.tasks.OnSuccessListener;
import java.util.concurrent.TimeUnit;
/* loaded from: classes2.dex */
public class UpdateAppCustomView extends RelativeLayout {

    /* renamed from: a  reason: collision with root package name */
    public CardView f12418a;

    /* renamed from: b  reason: collision with root package name */
    u4 f12419b;

    /* renamed from: c  reason: collision with root package name */
    Button f12420c;

    /* renamed from: d  reason: collision with root package name */
    Button f12421d;

    /* renamed from: e  reason: collision with root package name */
    pb.a f12422e;

    /* renamed from: f  reason: collision with root package name */
    pb.b f12423f;

    /* loaded from: classes2.dex */
    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            UpdateAppCustomView.this.setVisibility(8);
            UpdateAppCustomView.this.f12419b.l("UPDATE_INTERVAL_DAY_KEY", 5);
            UpdateAppCustomView.this.f12419b.k("UPDATE_AVAILABLE_KEY", false);
        }
    }

    /* loaded from: classes2.dex */
    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            UpdateAppCustomView.this.d();
        }
    }

    public UpdateAppCustomView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private void b() {
        try {
            this.f12419b.n("LAST_UPDATE_CHECKED_DATE_KEY", System.currentTimeMillis());
            this.f12419b.l("UPDATE_INTERVAL_DAY_KEY", 2);
            pb.b a10 = pb.c.a(com.cv.lufick.common.helper.e0.l(this));
            this.f12423f = a10;
            a10.a().addOnSuccessListener(new OnSuccessListener() { // from class: com.cv.docscanner.views.j0
                @Override // com.google.android.gms.tasks.OnSuccessListener
                public final void onSuccess(Object obj) {
                    UpdateAppCustomView.this.c((pb.a) obj);
                }
            });
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c(pb.a aVar) {
        try {
            boolean z10 = false;
            if (aVar.d() == 2) {
                if (aVar.b(1)) {
                    this.f12422e = aVar;
                    setVisibility(0);
                    aVar.a();
                    z10 = true;
                }
            } else if (aVar.d() == 1) {
                Log.d("SFM", "Update Not Available");
            } else if (aVar.d() == 3) {
                Log.d("SFM", "developer trigger update in progress");
            } else if (aVar.d() == 0) {
                Log.d("SFM", "Unknow");
            }
            this.f12419b.k("UPDATE_AVAILABLE_KEY", z10);
        } catch (Exception e10) {
            Log.e("SFM", "Update app error", e10);
        }
    }

    public void d() {
        pb.b bVar;
        pb.a aVar;
        try {
            this.f12419b.k("UPDATE_AVAILABLE_KEY", false);
            Activity l10 = com.cv.lufick.common.helper.e0.l(this);
            if (l10 != null && (bVar = this.f12423f) != null && (aVar = this.f12422e) != null) {
                bVar.b(aVar, 1, l10, 13212);
                setVisibility(8);
            }
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (!(com.cv.lufick.common.helper.e0.l(this) instanceof AppMainActivity)) {
            return;
        }
        u4 f10 = com.cv.lufick.common.helper.c.d().f();
        this.f12419b = f10;
        if (f10.d("UPDATE_AVAILABLE_KEY", false)) {
            b();
            return;
        }
        long h10 = this.f12419b.h("LAST_UPDATE_CHECKED_DATE_KEY", 0L);
        if (TimeUnit.MILLISECONDS.toDays(System.currentTimeMillis() - h10) > this.f12419b.f("UPDATE_INTERVAL_DAY_KEY", 2)) {
            b();
        }
    }

    public UpdateAppCustomView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        setVisibility(8);
        if (com.cv.lufick.common.helper.c.d() != null && (com.cv.lufick.common.helper.e0.l(this) instanceof AppMainActivity)) {
            this.f12419b = com.cv.lufick.common.helper.c.d().f();
            View inflate = View.inflate(context, R.layout.update_app_layout, this);
            this.f12420c = (Button) inflate.findViewById(R.id.update);
            this.f12421d = (Button) inflate.findViewById(R.id.close);
            this.f12418a = (CardView) inflate.findViewById(R.id.card_view);
            this.f12421d.setOnClickListener(new a());
            this.f12420c.setOnClickListener(new b());
        }
    }
}
