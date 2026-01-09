package dh;

import android.content.res.ColorStateList;
import android.graphics.Paint;
/* compiled from: IconicsBrush.java */
/* loaded from: classes2.dex */
public class b<T extends Paint> {

    /* renamed from: a  reason: collision with root package name */
    private ColorStateList f41467a;

    /* renamed from: b  reason: collision with root package name */
    private final T f41468b;

    /* renamed from: c  reason: collision with root package name */
    private int[] f41469c;

    public b(T t10) {
        this.f41468b = t10;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean a(int[] iArr) {
        this.f41469c = iArr;
        int c10 = c();
        int color = this.f41468b.getColor();
        this.f41468b.setColor(c10);
        if (this.f41468b.getColor() != color) {
            return true;
        }
        return false;
    }

    public int b() {
        return this.f41468b.getAlpha();
    }

    int c() {
        ColorStateList colorStateList = this.f41467a;
        if (colorStateList != null) {
            return d(colorStateList.getDefaultColor());
        }
        return 0;
    }

    int d(int i10) {
        ColorStateList colorStateList = this.f41467a;
        if (colorStateList != null) {
            return colorStateList.getColorForState(this.f41469c, i10);
        }
        return i10;
    }

    public ColorStateList e() {
        return this.f41467a;
    }

    public T f() {
        return this.f41468b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean g() {
        ColorStateList colorStateList = this.f41467a;
        if (colorStateList != null && colorStateList.isStateful()) {
            return true;
        }
        return false;
    }

    public void h(int i10) {
        if (this.f41468b.getAlpha() != i10) {
            this.f41468b.setAlpha(i10);
        }
    }

    public b<T> i(ColorStateList colorStateList) {
        this.f41467a = colorStateList;
        return this;
    }
}
