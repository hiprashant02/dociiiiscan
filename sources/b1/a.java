package b1;

import android.graphics.Rect;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import androidx.collection.i;
import androidx.core.view.accessibility.a0;
import androidx.core.view.accessibility.y;
import androidx.core.view.accessibility.z;
import androidx.core.view.g1;
import b1.b;
import com.facebook.spectrum.image.ImageSize;
import com.vungle.ads.internal.protos.Sdk$SDKError;
import java.util.ArrayList;
import java.util.List;
/* compiled from: ExploreByTouchHelper.java */
/* loaded from: classes.dex */
public abstract class a extends androidx.core.view.a {

    /* renamed from: n  reason: collision with root package name */
    private static final Rect f7486n = new Rect(Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE);

    /* renamed from: o  reason: collision with root package name */
    private static final b.a<y> f7487o = new C0111a();

    /* renamed from: p  reason: collision with root package name */
    private static final b.InterfaceC0112b<i<y>, y> f7488p = new b();

    /* renamed from: h  reason: collision with root package name */
    private final AccessibilityManager f7493h;

    /* renamed from: i  reason: collision with root package name */
    private final View f7494i;

    /* renamed from: j  reason: collision with root package name */
    private c f7495j;

    /* renamed from: d  reason: collision with root package name */
    private final Rect f7489d = new Rect();

    /* renamed from: e  reason: collision with root package name */
    private final Rect f7490e = new Rect();

    /* renamed from: f  reason: collision with root package name */
    private final Rect f7491f = new Rect();

    /* renamed from: g  reason: collision with root package name */
    private final int[] f7492g = new int[2];

    /* renamed from: k  reason: collision with root package name */
    int f7496k = Integer.MIN_VALUE;

    /* renamed from: l  reason: collision with root package name */
    int f7497l = Integer.MIN_VALUE;

    /* renamed from: m  reason: collision with root package name */
    private int f7498m = Integer.MIN_VALUE;

    /* compiled from: ExploreByTouchHelper.java */
    /* renamed from: b1.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    class C0111a implements b.a<y> {
        C0111a() {
        }

        @Override // b1.b.a
        /* renamed from: b */
        public void a(y yVar, Rect rect) {
            yVar.m(rect);
        }
    }

    /* compiled from: ExploreByTouchHelper.java */
    /* loaded from: classes.dex */
    class b implements b.InterfaceC0112b<i<y>, y> {
        b() {
        }

        @Override // b1.b.InterfaceC0112b
        /* renamed from: c */
        public y a(i<y> iVar, int i10) {
            return iVar.l(i10);
        }

        @Override // b1.b.InterfaceC0112b
        /* renamed from: d */
        public int b(i<y> iVar) {
            return iVar.k();
        }
    }

    /* compiled from: ExploreByTouchHelper.java */
    /* loaded from: classes.dex */
    private class c extends z {
        c() {
        }

        @Override // androidx.core.view.accessibility.z
        public y b(int i10) {
            return y.Q(a.this.H(i10));
        }

        @Override // androidx.core.view.accessibility.z
        public y d(int i10) {
            int i11;
            if (i10 == 2) {
                i11 = a.this.f7496k;
            } else {
                i11 = a.this.f7497l;
            }
            if (i11 == Integer.MIN_VALUE) {
                return null;
            }
            return b(i11);
        }

        @Override // androidx.core.view.accessibility.z
        public boolean f(int i10, int i11, Bundle bundle) {
            return a.this.P(i10, i11, bundle);
        }
    }

    public a(View view) {
        if (view != null) {
            this.f7494i = view;
            this.f7493h = (AccessibilityManager) view.getContext().getSystemService("accessibility");
            view.setFocusable(true);
            if (g1.z(view) == 0) {
                g1.A0(view, 1);
                return;
            }
            return;
        }
        throw new IllegalArgumentException("View may not be null");
    }

    private static Rect D(View view, int i10, Rect rect) {
        int width = view.getWidth();
        int height = view.getHeight();
        if (i10 != 17) {
            if (i10 != 33) {
                if (i10 != 66) {
                    if (i10 == 130) {
                        rect.set(0, -1, width, -1);
                    } else {
                        throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                    }
                } else {
                    rect.set(-1, 0, -1, height);
                }
            } else {
                rect.set(0, height, width, height);
            }
        } else {
            rect.set(width, 0, width, height);
        }
        return rect;
    }

    private boolean E(Rect rect) {
        if (rect == null || rect.isEmpty() || this.f7494i.getWindowVisibility() != 0) {
            return false;
        }
        ViewParent parent = this.f7494i.getParent();
        while (parent instanceof View) {
            View view = (View) parent;
            if (view.getAlpha() <= 0.0f || view.getVisibility() != 0) {
                return false;
            }
            parent = view.getParent();
        }
        if (parent == null) {
            return false;
        }
        return true;
    }

    private static int F(int i10) {
        if (i10 != 19) {
            if (i10 != 21) {
                if (i10 != 22) {
                    return Sdk$SDKError.Reason.MRAID_DOWNLOAD_JS_ERROR_VALUE;
                }
                return 66;
            }
            return 17;
        }
        return 33;
    }

    private boolean G(int i10, Rect rect) {
        y e10;
        boolean z10;
        y yVar;
        i<y> y10 = y();
        int i11 = this.f7497l;
        int i12 = Integer.MIN_VALUE;
        if (i11 == Integer.MIN_VALUE) {
            e10 = null;
        } else {
            e10 = y10.e(i11);
        }
        y yVar2 = e10;
        if (i10 != 1 && i10 != 2) {
            if (i10 != 17 && i10 != 33 && i10 != 66 && i10 != 130) {
                throw new IllegalArgumentException("direction must be one of {FOCUS_FORWARD, FOCUS_BACKWARD, FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
            }
            Rect rect2 = new Rect();
            int i13 = this.f7497l;
            if (i13 != Integer.MIN_VALUE) {
                z(i13, rect2);
            } else if (rect != null) {
                rect2.set(rect);
            } else {
                D(this.f7494i, i10, rect2);
            }
            yVar = (y) b1.b.c(y10, f7488p, f7487o, yVar2, rect2, i10);
        } else {
            if (g1.B(this.f7494i) == 1) {
                z10 = true;
            } else {
                z10 = false;
            }
            yVar = (y) b1.b.d(y10, f7488p, f7487o, yVar2, i10, z10, false);
        }
        if (yVar != null) {
            i12 = y10.i(y10.h(yVar));
        }
        return T(i12);
    }

    private boolean Q(int i10, int i11, Bundle bundle) {
        if (i11 != 1) {
            if (i11 != 2) {
                if (i11 != 64) {
                    if (i11 != 128) {
                        return J(i10, i11, bundle);
                    }
                    return n(i10);
                }
                return S(i10);
            }
            return o(i10);
        }
        return T(i10);
    }

    private boolean R(int i10, Bundle bundle) {
        return g1.e0(this.f7494i, i10, bundle);
    }

    private boolean S(int i10) {
        int i11;
        if (!this.f7493h.isEnabled() || !this.f7493h.isTouchExplorationEnabled() || (i11 = this.f7496k) == i10) {
            return false;
        }
        if (i11 != Integer.MIN_VALUE) {
            n(i11);
        }
        this.f7496k = i10;
        this.f7494i.invalidate();
        U(i10, 32768);
        return true;
    }

    private void V(int i10) {
        int i11 = this.f7498m;
        if (i11 == i10) {
            return;
        }
        this.f7498m = i10;
        U(i10, 128);
        U(i11, 256);
    }

    private boolean n(int i10) {
        if (this.f7496k == i10) {
            this.f7496k = Integer.MIN_VALUE;
            this.f7494i.invalidate();
            U(i10, ImageSize.MAX_IMAGE_SIDE_DIMENSION);
            return true;
        }
        return false;
    }

    private boolean p() {
        int i10 = this.f7497l;
        if (i10 != Integer.MIN_VALUE && J(i10, 16, null)) {
            return true;
        }
        return false;
    }

    private AccessibilityEvent q(int i10, int i11) {
        if (i10 != -1) {
            return r(i10, i11);
        }
        return s(i11);
    }

    private AccessibilityEvent r(int i10, int i11) {
        AccessibilityEvent obtain = AccessibilityEvent.obtain(i11);
        y H = H(i10);
        obtain.getText().add(H.w());
        obtain.setContentDescription(H.r());
        obtain.setScrollable(H.K());
        obtain.setPassword(H.J());
        obtain.setEnabled(H.F());
        obtain.setChecked(H.D());
        L(i10, obtain);
        if (obtain.getText().isEmpty() && obtain.getContentDescription() == null) {
            throw new RuntimeException("Callbacks must add text or a content description in populateEventForVirtualViewId()");
        }
        obtain.setClassName(H.p());
        a0.c(obtain, this.f7494i, i10);
        obtain.setPackageName(this.f7494i.getContext().getPackageName());
        return obtain;
    }

    private AccessibilityEvent s(int i10) {
        AccessibilityEvent obtain = AccessibilityEvent.obtain(i10);
        this.f7494i.onInitializeAccessibilityEvent(obtain);
        return obtain;
    }

    private y t(int i10) {
        boolean z10;
        y O = y.O();
        O.h0(true);
        O.j0(true);
        O.b0("android.view.View");
        Rect rect = f7486n;
        O.X(rect);
        O.Y(rect);
        O.r0(this.f7494i);
        N(i10, O);
        if (O.w() == null && O.r() == null) {
            throw new RuntimeException("Callbacks must add text or a content description in populateNodeForVirtualViewId()");
        }
        O.m(this.f7490e);
        if (!this.f7490e.equals(rect)) {
            int k10 = O.k();
            if ((k10 & 64) == 0) {
                if ((k10 & 128) == 0) {
                    O.p0(this.f7494i.getContext().getPackageName());
                    O.z0(this.f7494i, i10);
                    if (this.f7496k == i10) {
                        O.V(true);
                        O.a(128);
                    } else {
                        O.V(false);
                        O.a(64);
                    }
                    if (this.f7497l == i10) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if (z10) {
                        O.a(2);
                    } else if (O.G()) {
                        O.a(1);
                    }
                    O.k0(z10);
                    this.f7494i.getLocationOnScreen(this.f7492g);
                    O.n(this.f7489d);
                    if (this.f7489d.equals(rect)) {
                        O.m(this.f7489d);
                        if (O.f4813b != -1) {
                            y O2 = y.O();
                            for (int i11 = O.f4813b; i11 != -1; i11 = O2.f4813b) {
                                O2.s0(this.f7494i, -1);
                                O2.X(f7486n);
                                N(i11, O2);
                                O2.m(this.f7490e);
                                Rect rect2 = this.f7489d;
                                Rect rect3 = this.f7490e;
                                rect2.offset(rect3.left, rect3.top);
                            }
                            O2.S();
                        }
                        this.f7489d.offset(this.f7492g[0] - this.f7494i.getScrollX(), this.f7492g[1] - this.f7494i.getScrollY());
                    }
                    if (this.f7494i.getLocalVisibleRect(this.f7491f)) {
                        this.f7491f.offset(this.f7492g[0] - this.f7494i.getScrollX(), this.f7492g[1] - this.f7494i.getScrollY());
                        if (this.f7489d.intersect(this.f7491f)) {
                            O.Y(this.f7489d);
                            if (E(this.f7489d)) {
                                O.D0(true);
                            }
                        }
                    }
                    return O;
                }
                throw new RuntimeException("Callbacks must not add ACTION_CLEAR_ACCESSIBILITY_FOCUS in populateNodeForVirtualViewId()");
            }
            throw new RuntimeException("Callbacks must not add ACTION_ACCESSIBILITY_FOCUS in populateNodeForVirtualViewId()");
        }
        throw new RuntimeException("Callbacks must set parent bounds in populateNodeForVirtualViewId()");
    }

    private y u() {
        y P = y.P(this.f7494i);
        g1.c0(this.f7494i, P);
        ArrayList arrayList = new ArrayList();
        C(arrayList);
        if (P.o() > 0 && arrayList.size() > 0) {
            throw new RuntimeException("Views cannot have both real and virtual children");
        }
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            P.d(this.f7494i, ((Integer) arrayList.get(i10)).intValue());
        }
        return P;
    }

    private i<y> y() {
        ArrayList arrayList = new ArrayList();
        C(arrayList);
        i<y> iVar = new i<>();
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            iVar.j(arrayList.get(i10).intValue(), t(arrayList.get(i10).intValue()));
        }
        return iVar;
    }

    private void z(int i10, Rect rect) {
        H(i10).m(rect);
    }

    public final int A() {
        return this.f7497l;
    }

    protected abstract int B(float f10, float f11);

    protected abstract void C(List<Integer> list);

    y H(int i10) {
        if (i10 == -1) {
            return u();
        }
        return t(i10);
    }

    public final void I(boolean z10, int i10, Rect rect) {
        int i11 = this.f7497l;
        if (i11 != Integer.MIN_VALUE) {
            o(i11);
        }
        if (z10) {
            G(i10, rect);
        }
    }

    protected abstract boolean J(int i10, int i11, Bundle bundle);

    protected abstract void M(y yVar);

    protected abstract void N(int i10, y yVar);

    protected abstract void O(int i10, boolean z10);

    boolean P(int i10, int i11, Bundle bundle) {
        if (i10 != -1) {
            return Q(i10, i11, bundle);
        }
        return R(i11, bundle);
    }

    public final boolean T(int i10) {
        int i11;
        if ((!this.f7494i.isFocused() && !this.f7494i.requestFocus()) || (i11 = this.f7497l) == i10) {
            return false;
        }
        if (i11 != Integer.MIN_VALUE) {
            o(i11);
        }
        if (i10 == Integer.MIN_VALUE) {
            return false;
        }
        this.f7497l = i10;
        O(i10, true);
        U(i10, 8);
        return true;
    }

    public final boolean U(int i10, int i11) {
        ViewParent parent;
        if (i10 == Integer.MIN_VALUE || !this.f7493h.isEnabled() || (parent = this.f7494i.getParent()) == null) {
            return false;
        }
        return parent.requestSendAccessibilityEvent(this.f7494i, q(i10, i11));
    }

    @Override // androidx.core.view.a
    public z b(View view) {
        if (this.f7495j == null) {
            this.f7495j = new c();
        }
        return this.f7495j;
    }

    @Override // androidx.core.view.a
    public void f(View view, AccessibilityEvent accessibilityEvent) {
        super.f(view, accessibilityEvent);
        K(accessibilityEvent);
    }

    @Override // androidx.core.view.a
    public void g(View view, y yVar) {
        super.g(view, yVar);
        M(yVar);
    }

    public final boolean o(int i10) {
        if (this.f7497l != i10) {
            return false;
        }
        this.f7497l = Integer.MIN_VALUE;
        O(i10, false);
        U(i10, 8);
        return true;
    }

    public final boolean v(MotionEvent motionEvent) {
        if (!this.f7493h.isEnabled() || !this.f7493h.isTouchExplorationEnabled()) {
            return false;
        }
        int action = motionEvent.getAction();
        if (action != 7 && action != 9) {
            if (action != 10 || this.f7498m == Integer.MIN_VALUE) {
                return false;
            }
            V(Integer.MIN_VALUE);
            return true;
        }
        int B = B(motionEvent.getX(), motionEvent.getY());
        V(B);
        if (B == Integer.MIN_VALUE) {
            return false;
        }
        return true;
    }

    public final boolean w(KeyEvent keyEvent) {
        int i10 = 0;
        if (keyEvent.getAction() == 1) {
            return false;
        }
        int keyCode = keyEvent.getKeyCode();
        if (keyCode != 61) {
            if (keyCode != 66) {
                switch (keyCode) {
                    case 19:
                    case 20:
                    case 21:
                    case 22:
                        if (!keyEvent.hasNoModifiers()) {
                            return false;
                        }
                        int F = F(keyCode);
                        int repeatCount = keyEvent.getRepeatCount() + 1;
                        boolean z10 = false;
                        while (i10 < repeatCount && G(F, null)) {
                            i10++;
                            z10 = true;
                        }
                        return z10;
                    case 23:
                        break;
                    default:
                        return false;
                }
            }
            if (!keyEvent.hasNoModifiers() || keyEvent.getRepeatCount() != 0) {
                return false;
            }
            p();
            return true;
        } else if (keyEvent.hasNoModifiers()) {
            return G(2, null);
        } else {
            if (!keyEvent.hasModifiers(1)) {
                return false;
            }
            return G(1, null);
        }
    }

    public final int x() {
        return this.f7496k;
    }

    protected void K(AccessibilityEvent accessibilityEvent) {
    }

    protected void L(int i10, AccessibilityEvent accessibilityEvent) {
    }
}
