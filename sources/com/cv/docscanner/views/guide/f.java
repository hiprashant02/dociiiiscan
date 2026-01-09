package com.cv.docscanner.views.guide;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import com.cv.docscanner.R;
import com.cv.docscanner.activity.AppMainActivity;
import com.cv.lufick.cloudsystem.sync.LocalBackupDBSync;
import com.cv.lufick.common.helper.u4;
/* compiled from: DLPRestoreInfoLayout.java */
/* loaded from: classes2.dex */
public class f extends LinearLayout {

    /* renamed from: a  reason: collision with root package name */
    public AppMainActivity f12497a;

    /* renamed from: b  reason: collision with root package name */
    View f12498b;

    /* renamed from: c  reason: collision with root package name */
    public CardView f12499c;

    /* renamed from: d  reason: collision with root package name */
    u4 f12500d;

    /* renamed from: e  reason: collision with root package name */
    TextView f12501e;

    /* renamed from: f  reason: collision with root package name */
    Context f12502f;

    public f(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        try {
            this.f12502f = context;
            this.f12500d = com.cv.lufick.common.helper.c.d().f();
            View inflate = View.inflate(context, R.layout.dlp_restore_info_layout, this);
            this.f12501e = (TextView) inflate.findViewById(R.id.restore_backup);
            this.f12498b = inflate.findViewById(R.id.close_text);
            this.f12499c = (CardView) inflate.findViewById(R.id.sub);
            this.f12501e.setOnClickListener(new View.OnClickListener() { // from class: com.cv.docscanner.views.guide.c
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    f.this.d(view);
                }
            });
            this.f12499c.setOnClickListener(new View.OnClickListener() { // from class: com.cv.docscanner.views.guide.d
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    f.this.e(view);
                }
            });
            this.f12498b.setOnClickListener(new View.OnClickListener() { // from class: com.cv.docscanner.views.guide.e
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    f.this.f(view);
                }
            });
            setVisibility(0);
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void d(View view) {
        setVisibility(8);
        h();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void e(View view) {
        setVisibility(8);
        h();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void f(View view) {
        setVisibility(8);
        com.cv.lufick.common.helper.c.d().f().n("DLP_LAST_CHECK_FOR_RESTORE", System.currentTimeMillis());
    }

    public static boolean g(AppMainActivity appMainActivity) {
        if (appMainActivity == null) {
            return false;
        }
        try {
            return appMainActivity.L.t();
        } catch (Exception e10) {
            o6.a.h(e10);
            return false;
        }
    }

    public void h() {
        AppMainActivity appMainActivity = this.f12497a;
        if (appMainActivity == null) {
            return;
        }
        this.f12497a.L.n0(appMainActivity.L.B(LocalBackupDBSync.DLPCallbackType.RESTORE));
    }
}
