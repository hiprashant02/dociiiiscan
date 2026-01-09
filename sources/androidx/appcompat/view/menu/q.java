package androidx.appcompat.view.menu;

import android.content.Context;
import android.content.res.Resources;
import android.os.Parcelable;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.ListView;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.appcompat.R$dimen;
import androidx.appcompat.R$layout;
import androidx.appcompat.view.menu.m;
import androidx.appcompat.widget.b1;
import androidx.core.view.g1;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: StandardMenuPopup.java */
/* loaded from: classes.dex */
public final class q extends k implements PopupWindow.OnDismissListener, View.OnKeyListener {

    /* renamed from: v  reason: collision with root package name */
    private static final int f1247v = R$layout.abc_popup_menu_item_layout;

    /* renamed from: b  reason: collision with root package name */
    private final Context f1248b;

    /* renamed from: c  reason: collision with root package name */
    private final g f1249c;

    /* renamed from: d  reason: collision with root package name */
    private final f f1250d;

    /* renamed from: e  reason: collision with root package name */
    private final boolean f1251e;

    /* renamed from: f  reason: collision with root package name */
    private final int f1252f;

    /* renamed from: g  reason: collision with root package name */
    private final int f1253g;

    /* renamed from: h  reason: collision with root package name */
    private final int f1254h;

    /* renamed from: i  reason: collision with root package name */
    final b1 f1255i;

    /* renamed from: l  reason: collision with root package name */
    private PopupWindow.OnDismissListener f1258l;

    /* renamed from: m  reason: collision with root package name */
    private View f1259m;

    /* renamed from: n  reason: collision with root package name */
    View f1260n;

    /* renamed from: o  reason: collision with root package name */
    private m.a f1261o;

    /* renamed from: p  reason: collision with root package name */
    ViewTreeObserver f1262p;

    /* renamed from: q  reason: collision with root package name */
    private boolean f1263q;

    /* renamed from: r  reason: collision with root package name */
    private boolean f1264r;

    /* renamed from: s  reason: collision with root package name */
    private int f1265s;

    /* renamed from: u  reason: collision with root package name */
    private boolean f1267u;

    /* renamed from: j  reason: collision with root package name */
    final ViewTreeObserver.OnGlobalLayoutListener f1256j = new a();

    /* renamed from: k  reason: collision with root package name */
    private final View.OnAttachStateChangeListener f1257k = new b();

    /* renamed from: t  reason: collision with root package name */
    private int f1266t = 0;

    /* compiled from: StandardMenuPopup.java */
    /* loaded from: classes.dex */
    class a implements ViewTreeObserver.OnGlobalLayoutListener {
        a() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (q.this.b() && !q.this.f1255i.B()) {
                View view = q.this.f1260n;
                if (view != null && view.isShown()) {
                    q.this.f1255i.a();
                } else {
                    q.this.dismiss();
                }
            }
        }
    }

    public q(Context context, g gVar, View view, int i10, int i11, boolean z10) {
        this.f1248b = context;
        this.f1249c = gVar;
        this.f1251e = z10;
        this.f1250d = new f(gVar, LayoutInflater.from(context), z10, f1247v);
        this.f1253g = i10;
        this.f1254h = i11;
        Resources resources = context.getResources();
        this.f1252f = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(R$dimen.abc_config_prefDialogWidth));
        this.f1259m = view;
        this.f1255i = new b1(context, null, i10, i11);
        gVar.c(this, context);
    }

    private boolean B() {
        View view;
        boolean z10;
        if (b()) {
            return true;
        }
        if (this.f1263q || (view = this.f1259m) == null) {
            return false;
        }
        this.f1260n = view;
        this.f1255i.K(this);
        this.f1255i.L(this);
        this.f1255i.J(true);
        View view2 = this.f1260n;
        if (this.f1262p == null) {
            z10 = true;
        } else {
            z10 = false;
        }
        ViewTreeObserver viewTreeObserver = view2.getViewTreeObserver();
        this.f1262p = viewTreeObserver;
        if (z10) {
            viewTreeObserver.addOnGlobalLayoutListener(this.f1256j);
        }
        view2.addOnAttachStateChangeListener(this.f1257k);
        this.f1255i.D(view2);
        this.f1255i.G(this.f1266t);
        if (!this.f1264r) {
            this.f1265s = k.q(this.f1250d, null, this.f1248b, this.f1252f);
            this.f1264r = true;
        }
        this.f1255i.F(this.f1265s);
        this.f1255i.I(2);
        this.f1255i.H(o());
        this.f1255i.a();
        ListView p10 = this.f1255i.p();
        p10.setOnKeyListener(this);
        if (this.f1267u && this.f1249c.z() != null) {
            FrameLayout frameLayout = (FrameLayout) LayoutInflater.from(this.f1248b).inflate(R$layout.abc_popup_menu_header_item_layout, (ViewGroup) p10, false);
            TextView textView = (TextView) frameLayout.findViewById(16908310);
            if (textView != null) {
                textView.setText(this.f1249c.z());
            }
            frameLayout.setEnabled(false);
            p10.addHeaderView(frameLayout, null, false);
        }
        this.f1255i.n(this.f1250d);
        this.f1255i.a();
        return true;
    }

    @Override // androidx.appcompat.view.menu.p
    public void a() {
        if (B()) {
            return;
        }
        throw new IllegalStateException("StandardMenuPopup cannot be used without an anchor");
    }

    @Override // androidx.appcompat.view.menu.p
    public boolean b() {
        if (!this.f1263q && this.f1255i.b()) {
            return true;
        }
        return false;
    }

    @Override // androidx.appcompat.view.menu.m
    public void c(g gVar, boolean z10) {
        if (gVar != this.f1249c) {
            return;
        }
        dismiss();
        m.a aVar = this.f1261o;
        if (aVar != null) {
            aVar.c(gVar, z10);
        }
    }

    @Override // androidx.appcompat.view.menu.p
    public void dismiss() {
        if (b()) {
            this.f1255i.dismiss();
        }
    }

    @Override // androidx.appcompat.view.menu.m
    public void e(m.a aVar) {
        this.f1261o = aVar;
    }

    @Override // androidx.appcompat.view.menu.m
    public boolean g(r rVar) {
        if (rVar.hasVisibleItems()) {
            l lVar = new l(this.f1248b, rVar, this.f1260n, this.f1251e, this.f1253g, this.f1254h);
            lVar.j(this.f1261o);
            lVar.g(k.z(rVar));
            lVar.i(this.f1258l);
            this.f1258l = null;
            this.f1249c.e(false);
            int d10 = this.f1255i.d();
            int m10 = this.f1255i.m();
            if ((Gravity.getAbsoluteGravity(this.f1266t, g1.B(this.f1259m)) & 7) == 5) {
                d10 += this.f1259m.getWidth();
            }
            if (lVar.n(d10, m10)) {
                m.a aVar = this.f1261o;
                if (aVar != null) {
                    aVar.d(rVar);
                    return true;
                }
                return true;
            }
        }
        return false;
    }

    @Override // androidx.appcompat.view.menu.m
    public Parcelable h() {
        return null;
    }

    @Override // androidx.appcompat.view.menu.m
    public void i(boolean z10) {
        this.f1264r = false;
        f fVar = this.f1250d;
        if (fVar != null) {
            fVar.notifyDataSetChanged();
        }
    }

    @Override // androidx.appcompat.view.menu.m
    public boolean j() {
        return false;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public void onDismiss() {
        this.f1263q = true;
        this.f1249c.close();
        ViewTreeObserver viewTreeObserver = this.f1262p;
        if (viewTreeObserver != null) {
            if (!viewTreeObserver.isAlive()) {
                this.f1262p = this.f1260n.getViewTreeObserver();
            }
            this.f1262p.removeGlobalOnLayoutListener(this.f1256j);
            this.f1262p = null;
        }
        this.f1260n.removeOnAttachStateChangeListener(this.f1257k);
        PopupWindow.OnDismissListener onDismissListener = this.f1258l;
        if (onDismissListener != null) {
            onDismissListener.onDismiss();
        }
    }

    @Override // android.view.View.OnKeyListener
    public boolean onKey(View view, int i10, KeyEvent keyEvent) {
        if (keyEvent.getAction() == 1 && i10 == 82) {
            dismiss();
            return true;
        }
        return false;
    }

    @Override // androidx.appcompat.view.menu.p
    public ListView p() {
        return this.f1255i.p();
    }

    @Override // androidx.appcompat.view.menu.k
    public void r(View view) {
        this.f1259m = view;
    }

    @Override // androidx.appcompat.view.menu.k
    public void t(boolean z10) {
        this.f1250d.d(z10);
    }

    @Override // androidx.appcompat.view.menu.k
    public void u(int i10) {
        this.f1266t = i10;
    }

    @Override // androidx.appcompat.view.menu.k
    public void v(int i10) {
        this.f1255i.f(i10);
    }

    @Override // androidx.appcompat.view.menu.k
    public void w(PopupWindow.OnDismissListener onDismissListener) {
        this.f1258l = onDismissListener;
    }

    @Override // androidx.appcompat.view.menu.k
    public void x(boolean z10) {
        this.f1267u = z10;
    }

    @Override // androidx.appcompat.view.menu.k
    public void y(int i10) {
        this.f1255i.j(i10);
    }

    /* compiled from: StandardMenuPopup.java */
    /* loaded from: classes.dex */
    class b implements View.OnAttachStateChangeListener {
        b() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            ViewTreeObserver viewTreeObserver = q.this.f1262p;
            if (viewTreeObserver != null) {
                if (!viewTreeObserver.isAlive()) {
                    q.this.f1262p = view.getViewTreeObserver();
                }
                q qVar = q.this;
                qVar.f1262p.removeGlobalOnLayoutListener(qVar.f1256j);
            }
            view.removeOnAttachStateChangeListener(this);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
        }
    }

    @Override // androidx.appcompat.view.menu.m
    public void f(Parcelable parcelable) {
    }

    @Override // androidx.appcompat.view.menu.k
    public void m(g gVar) {
    }
}
