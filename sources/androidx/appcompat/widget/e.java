package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import androidx.appcompat.R$styleable;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: AppCompatBackgroundHelper.java */
/* loaded from: classes.dex */
public class e {

    /* renamed from: a  reason: collision with root package name */
    private final View f1562a;

    /* renamed from: d  reason: collision with root package name */
    private n1 f1565d;

    /* renamed from: e  reason: collision with root package name */
    private n1 f1566e;

    /* renamed from: f  reason: collision with root package name */
    private n1 f1567f;

    /* renamed from: c  reason: collision with root package name */
    private int f1564c = -1;

    /* renamed from: b  reason: collision with root package name */
    private final j f1563b = j.b();

    /* JADX INFO: Access modifiers changed from: package-private */
    public e(View view) {
        this.f1562a = view;
    }

    private boolean a(Drawable drawable) {
        if (this.f1567f == null) {
            this.f1567f = new n1();
        }
        n1 n1Var = this.f1567f;
        n1Var.a();
        ColorStateList s10 = androidx.core.view.g1.s(this.f1562a);
        if (s10 != null) {
            n1Var.f1699d = true;
            n1Var.f1696a = s10;
        }
        PorterDuff.Mode t10 = androidx.core.view.g1.t(this.f1562a);
        if (t10 != null) {
            n1Var.f1698c = true;
            n1Var.f1697b = t10;
        }
        if (!n1Var.f1699d && !n1Var.f1698c) {
            return false;
        }
        j.i(drawable, n1Var, this.f1562a.getDrawableState());
        return true;
    }

    private boolean k() {
        if (this.f1565d != null) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void b() {
        Drawable background = this.f1562a.getBackground();
        if (background != null) {
            if (k() && a(background)) {
                return;
            }
            n1 n1Var = this.f1566e;
            if (n1Var != null) {
                j.i(background, n1Var, this.f1562a.getDrawableState());
                return;
            }
            n1 n1Var2 = this.f1565d;
            if (n1Var2 != null) {
                j.i(background, n1Var2, this.f1562a.getDrawableState());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ColorStateList c() {
        n1 n1Var = this.f1566e;
        if (n1Var != null) {
            return n1Var.f1696a;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public PorterDuff.Mode d() {
        n1 n1Var = this.f1566e;
        if (n1Var != null) {
            return n1Var.f1697b;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void e(AttributeSet attributeSet, int i10) {
        Context context = this.f1562a.getContext();
        int[] iArr = R$styleable.ViewBackgroundHelper;
        p1 v10 = p1.v(context, attributeSet, iArr, i10, 0);
        View view = this.f1562a;
        androidx.core.view.g1.n0(view, view.getContext(), iArr, attributeSet, v10.r(), i10, 0);
        try {
            int i11 = R$styleable.ViewBackgroundHelper_android_background;
            if (v10.s(i11)) {
                this.f1564c = v10.n(i11, -1);
                ColorStateList f10 = this.f1563b.f(this.f1562a.getContext(), this.f1564c);
                if (f10 != null) {
                    h(f10);
                }
            }
            int i12 = R$styleable.ViewBackgroundHelper_backgroundTint;
            if (v10.s(i12)) {
                androidx.core.view.g1.u0(this.f1562a, v10.c(i12));
            }
            int i13 = R$styleable.ViewBackgroundHelper_backgroundTintMode;
            if (v10.s(i13)) {
                androidx.core.view.g1.v0(this.f1562a, q0.e(v10.k(i13, -1), null));
            }
        } finally {
            v10.w();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void f(Drawable drawable) {
        this.f1564c = -1;
        h(null);
        b();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void g(int i10) {
        ColorStateList colorStateList;
        this.f1564c = i10;
        j jVar = this.f1563b;
        if (jVar != null) {
            colorStateList = jVar.f(this.f1562a.getContext(), i10);
        } else {
            colorStateList = null;
        }
        h(colorStateList);
        b();
    }

    void h(ColorStateList colorStateList) {
        if (colorStateList != null) {
            if (this.f1565d == null) {
                this.f1565d = new n1();
            }
            n1 n1Var = this.f1565d;
            n1Var.f1696a = colorStateList;
            n1Var.f1699d = true;
        } else {
            this.f1565d = null;
        }
        b();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void i(ColorStateList colorStateList) {
        if (this.f1566e == null) {
            this.f1566e = new n1();
        }
        n1 n1Var = this.f1566e;
        n1Var.f1696a = colorStateList;
        n1Var.f1699d = true;
        b();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void j(PorterDuff.Mode mode) {
        if (this.f1566e == null) {
            this.f1566e = new n1();
        }
        n1 n1Var = this.f1566e;
        n1Var.f1697b = mode;
        n1Var.f1698c = true;
        b();
    }
}
