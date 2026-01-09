package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.util.AttributeSet;
import android.widget.ImageView;
import androidx.appcompat.R$styleable;
/* compiled from: AppCompatImageHelper.java */
/* loaded from: classes.dex */
public class p {

    /* renamed from: a  reason: collision with root package name */
    private final ImageView f1704a;

    /* renamed from: b  reason: collision with root package name */
    private n1 f1705b;

    /* renamed from: c  reason: collision with root package name */
    private n1 f1706c;

    /* renamed from: d  reason: collision with root package name */
    private n1 f1707d;

    /* renamed from: e  reason: collision with root package name */
    private int f1708e = 0;

    public p(ImageView imageView) {
        this.f1704a = imageView;
    }

    private boolean a(Drawable drawable) {
        if (this.f1707d == null) {
            this.f1707d = new n1();
        }
        n1 n1Var = this.f1707d;
        n1Var.a();
        ColorStateList a10 = androidx.core.widget.i.a(this.f1704a);
        if (a10 != null) {
            n1Var.f1699d = true;
            n1Var.f1696a = a10;
        }
        PorterDuff.Mode b10 = androidx.core.widget.i.b(this.f1704a);
        if (b10 != null) {
            n1Var.f1698c = true;
            n1Var.f1697b = b10;
        }
        if (!n1Var.f1699d && !n1Var.f1698c) {
            return false;
        }
        j.i(drawable, n1Var, this.f1704a.getDrawableState());
        return true;
    }

    private boolean l() {
        if (this.f1705b != null) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void b() {
        if (this.f1704a.getDrawable() != null) {
            this.f1704a.getDrawable().setLevel(this.f1708e);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void c() {
        Drawable drawable = this.f1704a.getDrawable();
        if (drawable != null) {
            q0.b(drawable);
        }
        if (drawable != null) {
            if (l() && a(drawable)) {
                return;
            }
            n1 n1Var = this.f1706c;
            if (n1Var != null) {
                j.i(drawable, n1Var, this.f1704a.getDrawableState());
                return;
            }
            n1 n1Var2 = this.f1705b;
            if (n1Var2 != null) {
                j.i(drawable, n1Var2, this.f1704a.getDrawableState());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ColorStateList d() {
        n1 n1Var = this.f1706c;
        if (n1Var != null) {
            return n1Var.f1696a;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public PorterDuff.Mode e() {
        n1 n1Var = this.f1706c;
        if (n1Var != null) {
            return n1Var.f1697b;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean f() {
        if (this.f1704a.getBackground() instanceof RippleDrawable) {
            return false;
        }
        return true;
    }

    public void g(AttributeSet attributeSet, int i10) {
        int n10;
        Context context = this.f1704a.getContext();
        int[] iArr = R$styleable.AppCompatImageView;
        p1 v10 = p1.v(context, attributeSet, iArr, i10, 0);
        ImageView imageView = this.f1704a;
        androidx.core.view.g1.n0(imageView, imageView.getContext(), iArr, attributeSet, v10.r(), i10, 0);
        try {
            Drawable drawable = this.f1704a.getDrawable();
            if (drawable == null && (n10 = v10.n(R$styleable.AppCompatImageView_srcCompat, -1)) != -1 && (drawable = g.a.b(this.f1704a.getContext(), n10)) != null) {
                this.f1704a.setImageDrawable(drawable);
            }
            if (drawable != null) {
                q0.b(drawable);
            }
            int i11 = R$styleable.AppCompatImageView_tint;
            if (v10.s(i11)) {
                androidx.core.widget.i.c(this.f1704a, v10.c(i11));
            }
            int i12 = R$styleable.AppCompatImageView_tintMode;
            if (v10.s(i12)) {
                androidx.core.widget.i.d(this.f1704a, q0.e(v10.k(i12, -1), null));
            }
        } finally {
            v10.w();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void h(Drawable drawable) {
        this.f1708e = drawable.getLevel();
    }

    public void i(int i10) {
        if (i10 != 0) {
            Drawable b10 = g.a.b(this.f1704a.getContext(), i10);
            if (b10 != null) {
                q0.b(b10);
            }
            this.f1704a.setImageDrawable(b10);
        } else {
            this.f1704a.setImageDrawable(null);
        }
        c();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void j(ColorStateList colorStateList) {
        if (this.f1706c == null) {
            this.f1706c = new n1();
        }
        n1 n1Var = this.f1706c;
        n1Var.f1696a = colorStateList;
        n1Var.f1699d = true;
        c();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void k(PorterDuff.Mode mode) {
        if (this.f1706c == null) {
            this.f1706c = new n1();
        }
        n1 n1Var = this.f1706c;
        n1Var.f1697b = mode;
        n1Var.f1698c = true;
        c();
    }
}
