package androidx.appcompat.widget;

import android.text.TextUtils;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.accessibility.AccessibilityManager;
import androidx.core.view.r2;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: TooltipCompatHandler.java */
/* loaded from: classes.dex */
public class y1 implements View.OnLongClickListener, View.OnHoverListener, View.OnAttachStateChangeListener {

    /* renamed from: k  reason: collision with root package name */
    private static y1 f1827k;

    /* renamed from: l  reason: collision with root package name */
    private static y1 f1828l;

    /* renamed from: a  reason: collision with root package name */
    private final View f1829a;

    /* renamed from: b  reason: collision with root package name */
    private final CharSequence f1830b;

    /* renamed from: c  reason: collision with root package name */
    private final int f1831c;

    /* renamed from: d  reason: collision with root package name */
    private final Runnable f1832d = new Runnable() { // from class: androidx.appcompat.widget.w1
        @Override // java.lang.Runnable
        public final void run() {
            y1.this.e();
        }
    };

    /* renamed from: e  reason: collision with root package name */
    private final Runnable f1833e = new Runnable() { // from class: androidx.appcompat.widget.x1
        @Override // java.lang.Runnable
        public final void run() {
            y1.this.d();
        }
    };

    /* renamed from: f  reason: collision with root package name */
    private int f1834f;

    /* renamed from: g  reason: collision with root package name */
    private int f1835g;

    /* renamed from: h  reason: collision with root package name */
    private z1 f1836h;

    /* renamed from: i  reason: collision with root package name */
    private boolean f1837i;

    /* renamed from: j  reason: collision with root package name */
    private boolean f1838j;

    private y1(View view, CharSequence charSequence) {
        this.f1829a = view;
        this.f1830b = charSequence;
        this.f1831c = r2.c(ViewConfiguration.get(view.getContext()));
        c();
        view.setOnLongClickListener(this);
        view.setOnHoverListener(this);
    }

    private void b() {
        this.f1829a.removeCallbacks(this.f1832d);
    }

    private void c() {
        this.f1838j = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void e() {
        i(false);
    }

    private void f() {
        this.f1829a.postDelayed(this.f1832d, ViewConfiguration.getLongPressTimeout());
    }

    private static void g(y1 y1Var) {
        y1 y1Var2 = f1827k;
        if (y1Var2 != null) {
            y1Var2.b();
        }
        f1827k = y1Var;
        if (y1Var != null) {
            y1Var.f();
        }
    }

    public static void h(View view, CharSequence charSequence) {
        y1 y1Var = f1827k;
        if (y1Var != null && y1Var.f1829a == view) {
            g(null);
        }
        if (TextUtils.isEmpty(charSequence)) {
            y1 y1Var2 = f1828l;
            if (y1Var2 != null && y1Var2.f1829a == view) {
                y1Var2.d();
            }
            view.setOnLongClickListener(null);
            view.setLongClickable(false);
            view.setOnHoverListener(null);
            return;
        }
        new y1(view, charSequence);
    }

    private boolean j(MotionEvent motionEvent) {
        int x10 = (int) motionEvent.getX();
        int y10 = (int) motionEvent.getY();
        if (!this.f1838j && Math.abs(x10 - this.f1834f) <= this.f1831c && Math.abs(y10 - this.f1835g) <= this.f1831c) {
            return false;
        }
        this.f1834f = x10;
        this.f1835g = y10;
        this.f1838j = false;
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void d() {
        if (f1828l == this) {
            f1828l = null;
            z1 z1Var = this.f1836h;
            if (z1Var != null) {
                z1Var.c();
                this.f1836h = null;
                c();
                this.f1829a.removeOnAttachStateChangeListener(this);
            } else {
                Log.e("TooltipCompatHandler", "sActiveHandler.mPopup == null");
            }
        }
        if (f1827k == this) {
            g(null);
        }
        this.f1829a.removeCallbacks(this.f1833e);
    }

    void i(boolean z10) {
        long longPressTimeout;
        long j10;
        long j11;
        if (!androidx.core.view.g1.S(this.f1829a)) {
            return;
        }
        g(null);
        y1 y1Var = f1828l;
        if (y1Var != null) {
            y1Var.d();
        }
        f1828l = this;
        this.f1837i = z10;
        z1 z1Var = new z1(this.f1829a.getContext());
        this.f1836h = z1Var;
        z1Var.e(this.f1829a, this.f1834f, this.f1835g, this.f1837i, this.f1830b);
        this.f1829a.addOnAttachStateChangeListener(this);
        if (this.f1837i) {
            j11 = 2500;
        } else {
            if ((androidx.core.view.g1.L(this.f1829a) & 1) == 1) {
                longPressTimeout = ViewConfiguration.getLongPressTimeout();
                j10 = 3000;
            } else {
                longPressTimeout = ViewConfiguration.getLongPressTimeout();
                j10 = 15000;
            }
            j11 = j10 - longPressTimeout;
        }
        this.f1829a.removeCallbacks(this.f1833e);
        this.f1829a.postDelayed(this.f1833e, j11);
    }

    @Override // android.view.View.OnHoverListener
    public boolean onHover(View view, MotionEvent motionEvent) {
        if (this.f1836h != null && this.f1837i) {
            return false;
        }
        AccessibilityManager accessibilityManager = (AccessibilityManager) this.f1829a.getContext().getSystemService("accessibility");
        if (accessibilityManager.isEnabled() && accessibilityManager.isTouchExplorationEnabled()) {
            return false;
        }
        int action = motionEvent.getAction();
        if (action != 7) {
            if (action == 10) {
                c();
                d();
            }
        } else if (this.f1829a.isEnabled() && this.f1836h == null && j(motionEvent)) {
            g(this);
        }
        return false;
    }

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View view) {
        this.f1834f = view.getWidth() / 2;
        this.f1835g = view.getHeight() / 2;
        i(true);
        return true;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view) {
        d();
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view) {
    }
}
