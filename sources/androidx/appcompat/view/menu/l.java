package androidx.appcompat.view.menu;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.Display;
import android.view.View;
import android.view.WindowManager;
import android.widget.PopupWindow;
import androidx.appcompat.R$dimen;
import androidx.appcompat.view.menu.m;
import androidx.core.view.g1;
import androidx.core.view.x;
/* compiled from: MenuPopupHelper.java */
/* loaded from: classes.dex */
public class l {

    /* renamed from: a  reason: collision with root package name */
    private final Context f1233a;

    /* renamed from: b  reason: collision with root package name */
    private final g f1234b;

    /* renamed from: c  reason: collision with root package name */
    private final boolean f1235c;

    /* renamed from: d  reason: collision with root package name */
    private final int f1236d;

    /* renamed from: e  reason: collision with root package name */
    private final int f1237e;

    /* renamed from: f  reason: collision with root package name */
    private View f1238f;

    /* renamed from: g  reason: collision with root package name */
    private int f1239g;

    /* renamed from: h  reason: collision with root package name */
    private boolean f1240h;

    /* renamed from: i  reason: collision with root package name */
    private m.a f1241i;

    /* renamed from: j  reason: collision with root package name */
    private k f1242j;

    /* renamed from: k  reason: collision with root package name */
    private PopupWindow.OnDismissListener f1243k;

    /* renamed from: l  reason: collision with root package name */
    private final PopupWindow.OnDismissListener f1244l;

    /* compiled from: MenuPopupHelper.java */
    /* loaded from: classes.dex */
    class a implements PopupWindow.OnDismissListener {
        a() {
        }

        @Override // android.widget.PopupWindow.OnDismissListener
        public void onDismiss() {
            l.this.e();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: MenuPopupHelper.java */
    /* loaded from: classes.dex */
    public static class b {
        static void a(Display display, Point point) {
            display.getRealSize(point);
        }
    }

    public l(Context context, g gVar, View view, boolean z10, int i10) {
        this(context, gVar, view, z10, i10, 0);
    }

    private k a() {
        boolean z10;
        k qVar;
        Display defaultDisplay = ((WindowManager) this.f1233a.getSystemService("window")).getDefaultDisplay();
        Point point = new Point();
        b.a(defaultDisplay, point);
        if (Math.min(point.x, point.y) >= this.f1233a.getResources().getDimensionPixelSize(R$dimen.abc_cascading_menus_min_smallest_width)) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            qVar = new d(this.f1233a, this.f1238f, this.f1236d, this.f1237e, this.f1235c);
        } else {
            qVar = new q(this.f1233a, this.f1234b, this.f1238f, this.f1236d, this.f1237e, this.f1235c);
        }
        qVar.m(this.f1234b);
        qVar.w(this.f1244l);
        qVar.r(this.f1238f);
        qVar.e(this.f1241i);
        qVar.t(this.f1240h);
        qVar.u(this.f1239g);
        return qVar;
    }

    private void l(int i10, int i11, boolean z10, boolean z11) {
        k c10 = c();
        c10.x(z11);
        if (z10) {
            if ((x.b(this.f1239g, g1.B(this.f1238f)) & 7) == 5) {
                i10 -= this.f1238f.getWidth();
            }
            c10.v(i10);
            c10.y(i11);
            int i12 = (int) ((this.f1233a.getResources().getDisplayMetrics().density * 48.0f) / 2.0f);
            c10.s(new Rect(i10 - i12, i11 - i12, i10 + i12, i11 + i12));
        }
        c10.a();
    }

    public void b() {
        if (d()) {
            this.f1242j.dismiss();
        }
    }

    public k c() {
        if (this.f1242j == null) {
            this.f1242j = a();
        }
        return this.f1242j;
    }

    public boolean d() {
        k kVar = this.f1242j;
        if (kVar != null && kVar.b()) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void e() {
        this.f1242j = null;
        PopupWindow.OnDismissListener onDismissListener = this.f1243k;
        if (onDismissListener != null) {
            onDismissListener.onDismiss();
        }
    }

    public void f(View view) {
        this.f1238f = view;
    }

    public void g(boolean z10) {
        this.f1240h = z10;
        k kVar = this.f1242j;
        if (kVar != null) {
            kVar.t(z10);
        }
    }

    public void h(int i10) {
        this.f1239g = i10;
    }

    public void i(PopupWindow.OnDismissListener onDismissListener) {
        this.f1243k = onDismissListener;
    }

    public void j(m.a aVar) {
        this.f1241i = aVar;
        k kVar = this.f1242j;
        if (kVar != null) {
            kVar.e(aVar);
        }
    }

    public void k() {
        if (m()) {
            return;
        }
        throw new IllegalStateException("MenuPopupHelper cannot be used without an anchor");
    }

    public boolean m() {
        if (d()) {
            return true;
        }
        if (this.f1238f == null) {
            return false;
        }
        l(0, 0, false, false);
        return true;
    }

    public boolean n(int i10, int i11) {
        if (d()) {
            return true;
        }
        if (this.f1238f == null) {
            return false;
        }
        l(i10, i11, true, true);
        return true;
    }

    public l(Context context, g gVar, View view, boolean z10, int i10, int i11) {
        this.f1239g = 8388611;
        this.f1244l = new a();
        this.f1233a = context;
        this.f1234b = gVar;
        this.f1238f = view;
        this.f1235c = z10;
        this.f1236d = i10;
        this.f1237e = i11;
    }
}
