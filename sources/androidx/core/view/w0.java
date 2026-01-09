package androidx.core.view;

import android.view.View;
import android.view.ViewParent;
/* compiled from: NestedScrollingChildHelper.java */
/* loaded from: classes.dex */
public class w0 {

    /* renamed from: a  reason: collision with root package name */
    private ViewParent f4975a;

    /* renamed from: b  reason: collision with root package name */
    private ViewParent f4976b;

    /* renamed from: c  reason: collision with root package name */
    private final View f4977c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f4978d;

    /* renamed from: e  reason: collision with root package name */
    private int[] f4979e;

    public w0(View view) {
        this.f4977c = view;
    }

    private boolean g(int i10, int i11, int i12, int i13, int[] iArr, int i14, int[] iArr2) {
        ViewParent h10;
        int i15;
        int i16;
        int[] iArr3;
        if (!l() || (h10 = h(i14)) == null) {
            return false;
        }
        if (i10 == 0 && i11 == 0 && i12 == 0 && i13 == 0) {
            if (iArr != null) {
                iArr[0] = 0;
                iArr[1] = 0;
            }
            return false;
        }
        if (iArr != null) {
            this.f4977c.getLocationInWindow(iArr);
            i15 = iArr[0];
            i16 = iArr[1];
        } else {
            i15 = 0;
            i16 = 0;
        }
        if (iArr2 == null) {
            int[] i17 = i();
            i17[0] = 0;
            i17[1] = 0;
            iArr3 = i17;
        } else {
            iArr3 = iArr2;
        }
        x2.d(h10, this.f4977c, i10, i11, i12, i13, i14, iArr3);
        if (iArr != null) {
            this.f4977c.getLocationInWindow(iArr);
            iArr[0] = iArr[0] - i15;
            iArr[1] = iArr[1] - i16;
        }
        return true;
    }

    private ViewParent h(int i10) {
        if (i10 != 0) {
            if (i10 != 1) {
                return null;
            }
            return this.f4976b;
        }
        return this.f4975a;
    }

    private int[] i() {
        if (this.f4979e == null) {
            this.f4979e = new int[2];
        }
        return this.f4979e;
    }

    private void n(int i10, ViewParent viewParent) {
        if (i10 != 0) {
            if (i10 == 1) {
                this.f4976b = viewParent;
                return;
            }
            return;
        }
        this.f4975a = viewParent;
    }

    public boolean a(float f10, float f11, boolean z10) {
        ViewParent h10;
        if (!l() || (h10 = h(0)) == null) {
            return false;
        }
        return x2.a(h10, this.f4977c, f10, f11, z10);
    }

    public boolean b(float f10, float f11) {
        ViewParent h10;
        if (!l() || (h10 = h(0)) == null) {
            return false;
        }
        return x2.b(h10, this.f4977c, f10, f11);
    }

    public boolean c(int i10, int i11, int[] iArr, int[] iArr2) {
        return d(i10, i11, iArr, iArr2, 0);
    }

    public boolean d(int i10, int i11, int[] iArr, int[] iArr2, int i12) {
        ViewParent h10;
        int i13;
        int i14;
        if (!l() || (h10 = h(i12)) == null) {
            return false;
        }
        if (i10 == 0 && i11 == 0) {
            if (iArr2 == null) {
                return false;
            }
            iArr2[0] = 0;
            iArr2[1] = 0;
            return false;
        }
        if (iArr2 != null) {
            this.f4977c.getLocationInWindow(iArr2);
            i13 = iArr2[0];
            i14 = iArr2[1];
        } else {
            i13 = 0;
            i14 = 0;
        }
        if (iArr == null) {
            iArr = i();
        }
        iArr[0] = 0;
        iArr[1] = 0;
        x2.c(h10, this.f4977c, i10, i11, iArr, i12);
        if (iArr2 != null) {
            this.f4977c.getLocationInWindow(iArr2);
            iArr2[0] = iArr2[0] - i13;
            iArr2[1] = iArr2[1] - i14;
        }
        if (iArr[0] == 0 && iArr[1] == 0) {
            return false;
        }
        return true;
    }

    public void e(int i10, int i11, int i12, int i13, int[] iArr, int i14, int[] iArr2) {
        g(i10, i11, i12, i13, iArr, i14, iArr2);
    }

    public boolean f(int i10, int i11, int i12, int i13, int[] iArr) {
        return g(i10, i11, i12, i13, iArr, 0, null);
    }

    public boolean j() {
        return k(0);
    }

    public boolean k(int i10) {
        if (h(i10) != null) {
            return true;
        }
        return false;
    }

    public boolean l() {
        return this.f4978d;
    }

    public void m(boolean z10) {
        if (this.f4978d) {
            g1.O0(this.f4977c);
        }
        this.f4978d = z10;
    }

    public boolean o(int i10) {
        return p(i10, 0);
    }

    public boolean p(int i10, int i11) {
        if (k(i11)) {
            return true;
        }
        if (l()) {
            View view = this.f4977c;
            for (ViewParent parent = this.f4977c.getParent(); parent != null; parent = parent.getParent()) {
                if (x2.f(parent, view, this.f4977c, i10, i11)) {
                    n(i11, parent);
                    x2.e(parent, view, this.f4977c, i10, i11);
                    return true;
                }
                if (parent instanceof View) {
                    view = (View) parent;
                }
            }
            return false;
        }
        return false;
    }

    public void q() {
        r(0);
    }

    public void r(int i10) {
        ViewParent h10 = h(i10);
        if (h10 != null) {
            x2.g(h10, this.f4977c, i10);
            n(i10, null);
        }
    }
}
