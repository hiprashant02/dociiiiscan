package com.cv.docscanner.views;

import android.app.Activity;
import android.app.Dialog;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.cv.docscanner.R;
import com.cv.docscanner.activity.AppMainActivity;
import com.cv.lufick.common.helper.q3;
import com.cv.lufick.common.misc.g1;
/* compiled from: ExitDialog.java */
/* loaded from: classes2.dex */
public class c {

    /* renamed from: a  reason: collision with root package name */
    Dialog f12431a;

    /* renamed from: b  reason: collision with root package name */
    LinearLayout f12432b;

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void e(AppMainActivity appMainActivity, View view) {
        this.f12432b.removeAllViews();
        if (this.f12431a.isShowing()) {
            this.f12431a.dismiss();
        }
        appMainActivity.finish();
        this.f12432b = null;
        this.f12431a = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void f(View view) {
        this.f12432b.removeAllViews();
        to.c.d().p(new g1());
        if (this.f12431a.isShowing()) {
            this.f12431a.dismiss();
        }
        this.f12432b = null;
        this.f12431a = null;
    }

    public void c() {
        try {
            LinearLayout linearLayout = this.f12432b;
            if (linearLayout != null) {
                linearLayout.removeAllViews();
            }
            Dialog dialog = this.f12431a;
            if (dialog != null && dialog.isShowing()) {
                this.f12431a.dismiss();
            }
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }

    boolean d(Activity activity, r6.b bVar) {
        if (bVar != null) {
            try {
                if (activity.getResources().getConfiguration().orientation != bVar.f51812i) {
                    return false;
                }
                return true;
            } catch (Exception unused) {
                return true;
            }
        }
        return true;
    }

    public void g(final AppMainActivity appMainActivity) {
        try {
            c();
            View inflate = LayoutInflater.from(appMainActivity).inflate(R.layout.exit_dialog, (ViewGroup) null);
            Dialog dialog = new Dialog(appMainActivity, R.style.CustomAlertDialog);
            this.f12431a = dialog;
            dialog.setContentView(inflate);
            View findViewById = inflate.findViewById(R.id.native_ad_parent);
            View findViewById2 = inflate.findViewById(R.id.native_devider);
            this.f12432b = (LinearLayout) inflate.findViewById(R.id.native_ad_container);
            r6.b bVar = appMainActivity.gBannerHomeBackPress;
            if (bVar != null && bVar.f51811h && bVar.l() != null && d(appMainActivity, bVar)) {
                if (findViewById != null) {
                    findViewById.setVisibility(0);
                }
                if (findViewById2 != null) {
                    findViewById2.setVisibility(0);
                }
                this.f12432b.setVisibility(0);
                this.f12432b.removeAllViews();
                this.f12432b.addView(bVar.l());
            } else {
                this.f12432b.setVisibility(8);
                if (findViewById != null) {
                    findViewById.setVisibility(8);
                }
                if (findViewById2 != null) {
                    findViewById2.setVisibility(8);
                }
            }
            ((TextView) inflate.findViewById(R.id.exit_button)).setOnClickListener(new View.OnClickListener() { // from class: com.cv.docscanner.views.a
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    c.this.e(appMainActivity, view);
                }
            });
            ((TextView) inflate.findViewById(R.id.no_button)).setOnClickListener(new View.OnClickListener() { // from class: com.cv.docscanner.views.b
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    c.this.f(view);
                }
            });
            this.f12431a.setCancelable(false);
            this.f12431a.setCanceledOnTouchOutside(false);
            this.f12431a.show();
            Display defaultDisplay = appMainActivity.getWindowManager().getDefaultDisplay();
            DisplayMetrics displayMetrics = new DisplayMetrics();
            defaultDisplay.getMetrics(displayMetrics);
            WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
            layoutParams.copyFrom(this.f12431a.getWindow().getAttributes());
            layoutParams.width = displayMetrics.widthPixels - q3.c(16);
            this.f12431a.getWindow().setAttributes(layoutParams);
        } catch (Exception e10) {
            appMainActivity.finish();
            o6.a.h(e10);
        }
    }
}
