package com.ironsource.sdk.controller;

import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.ironsource.b9;
import com.ironsource.nm;
import com.ironsource.o9;
import com.ironsource.of;
import com.ironsource.sdk.controller.v;
import com.ironsource.to;
import com.ironsource.u5;
/* loaded from: classes4.dex */
public class h extends FrameLayout implements to {

    /* renamed from: a  reason: collision with root package name */
    private Context f27277a;

    /* renamed from: b  reason: collision with root package name */
    private v f27278b;

    /* renamed from: c  reason: collision with root package name */
    private final of f27279c;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes4.dex */
    public class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ViewGroup windowDecorViewGroup = h.this.getWindowDecorViewGroup();
            if (windowDecorViewGroup != null) {
                windowDecorViewGroup.addView(h.this);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes4.dex */
    public class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ViewGroup windowDecorViewGroup = h.this.getWindowDecorViewGroup();
            if (windowDecorViewGroup != null) {
                windowDecorViewGroup.removeView(h.this);
            }
        }
    }

    public h(Context context) {
        super(context);
        this.f27279c = nm.S().f();
        this.f27277a = context;
        setClickable(true);
    }

    private void b() {
        ((Activity) this.f27277a).runOnUiThread(new b());
    }

    private int getNavigationBarPadding() {
        Activity activity = (Activity) this.f27277a;
        try {
            Rect rect = new Rect();
            activity.getWindow().getDecorView().getDrawingRect(rect);
            Rect rect2 = new Rect();
            activity.getWindow().getDecorView().getWindowVisibleDisplayFrame(rect2);
            if (this.f27279c.H(activity) == 1) {
                int i10 = rect.bottom - rect2.bottom;
                if (i10 <= 0) {
                    return 0;
                }
                return i10;
            }
            int i11 = rect.right - rect2.right;
            if (i11 <= 0) {
                return 0;
            }
            return i11;
        } catch (Exception e10) {
            o9.d().a(e10);
            return 0;
        }
    }

    private int getStatusBarHeight() {
        int identifier;
        try {
            Context context = this.f27277a;
            if (context != null && (identifier = context.getResources().getIdentifier("status_bar_height", "dimen", "android")) > 0) {
                return this.f27277a.getResources().getDimensionPixelSize(identifier);
            }
        } catch (Exception e10) {
            o9.d().a(e10);
        }
        return 0;
    }

    private int getStatusBarPadding() {
        boolean z10;
        int statusBarHeight;
        if ((((Activity) this.f27277a).getWindow().getAttributes().flags & 1024) != 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10 || (statusBarHeight = getStatusBarHeight()) <= 0) {
            return 0;
        }
        return statusBarHeight;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public ViewGroup getWindowDecorViewGroup() {
        Activity activity = (Activity) this.f27277a;
        if (activity != null) {
            return (ViewGroup) activity.getWindow().getDecorView();
        }
        return null;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f27278b.F();
        this.f27278b.a(true, b9.h.Z);
    }

    @Override // com.ironsource.to
    public boolean onBackButtonPressed() {
        return u5.a().a((Activity) this.f27277a);
    }

    @Override // com.ironsource.to
    public void onCloseRequested() {
        b();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f27278b.B();
        this.f27278b.a(false, b9.h.Z);
        v vVar = this.f27278b;
        if (vVar != null) {
            vVar.a(v.u.Gone);
            this.f27278b.C();
            this.f27278b.D();
        }
        removeAllViews();
    }

    private void a() {
        ((Activity) this.f27277a).runOnUiThread(new a());
    }

    private void a(int i10, int i11) {
        try {
            Context context = this.f27277a;
            if (context != null) {
                int H = this.f27279c.H(context);
                if (H == 1) {
                    setPadding(0, i10, 0, i11);
                } else if (H == 2) {
                    setPadding(0, i10, i11, 0);
                }
            }
        } catch (Exception e10) {
            o9.d().a(e10);
        }
    }

    public void a(v vVar) {
        this.f27278b = vVar;
        vVar.a(this);
        this.f27278b.E();
        this.f27277a = this.f27278b.q();
        a(getStatusBarPadding(), getNavigationBarPadding());
        a();
    }

    @Override // com.ironsource.to
    public void onOrientationChanged(String str, int i10) {
    }
}
