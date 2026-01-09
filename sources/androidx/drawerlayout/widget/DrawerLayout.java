package androidx.drawerlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.WindowInsets;
import android.view.accessibility.AccessibilityEvent;
import androidx.core.view.accessibility.b0;
import androidx.core.view.accessibility.y;
import androidx.core.view.g1;
import androidx.core.view.t3;
import androidx.core.view.x;
import androidx.drawerlayout.R$attr;
import androidx.drawerlayout.R$dimen;
import androidx.drawerlayout.R$styleable;
import b1.c;
import com.google.api.client.googleapis.media.MediaHttpUploader;
import java.util.ArrayList;
import java.util.List;
/* loaded from: classes.dex */
public class DrawerLayout extends ViewGroup {
    private static final int[] L = {16843828};
    static final int[] M = {16842931};
    static final boolean N;
    private static final boolean O;
    private static boolean P;
    private CharSequence A;
    private Object B;
    private boolean C;
    private Drawable D;
    private Drawable E;
    private Drawable F;
    private Drawable G;
    private final ArrayList<View> H;
    private Rect I;
    private Matrix J;
    private final b0 K;

    /* renamed from: a  reason: collision with root package name */
    private final d f5103a;

    /* renamed from: b  reason: collision with root package name */
    private float f5104b;

    /* renamed from: c  reason: collision with root package name */
    private int f5105c;

    /* renamed from: d  reason: collision with root package name */
    private int f5106d;

    /* renamed from: e  reason: collision with root package name */
    private float f5107e;

    /* renamed from: f  reason: collision with root package name */
    private Paint f5108f;

    /* renamed from: g  reason: collision with root package name */
    private final b1.c f5109g;

    /* renamed from: h  reason: collision with root package name */
    private final b1.c f5110h;

    /* renamed from: i  reason: collision with root package name */
    private final i f5111i;

    /* renamed from: j  reason: collision with root package name */
    private final i f5112j;

    /* renamed from: k  reason: collision with root package name */
    private int f5113k;

    /* renamed from: l  reason: collision with root package name */
    private boolean f5114l;

    /* renamed from: m  reason: collision with root package name */
    private boolean f5115m;

    /* renamed from: n  reason: collision with root package name */
    private int f5116n;

    /* renamed from: o  reason: collision with root package name */
    private int f5117o;

    /* renamed from: p  reason: collision with root package name */
    private int f5118p;

    /* renamed from: q  reason: collision with root package name */
    private int f5119q;

    /* renamed from: r  reason: collision with root package name */
    private boolean f5120r;

    /* renamed from: s  reason: collision with root package name */
    private e f5121s;

    /* renamed from: t  reason: collision with root package name */
    private List<e> f5122t;

    /* renamed from: u  reason: collision with root package name */
    private float f5123u;

    /* renamed from: v  reason: collision with root package name */
    private float f5124v;

    /* renamed from: w  reason: collision with root package name */
    private Drawable f5125w;

    /* renamed from: x  reason: collision with root package name */
    private Drawable f5126x;

    /* renamed from: y  reason: collision with root package name */
    private Drawable f5127y;

    /* renamed from: z  reason: collision with root package name */
    private CharSequence f5128z;

    /* loaded from: classes.dex */
    class a implements b0 {
        a() {
        }

        @Override // androidx.core.view.accessibility.b0
        public boolean a(View view, b0.a aVar) {
            if (DrawerLayout.this.D(view) && DrawerLayout.this.r(view) != 2) {
                DrawerLayout.this.f(view);
                return true;
            }
            return false;
        }
    }

    /* loaded from: classes.dex */
    class b implements View.OnApplyWindowInsetsListener {
        b() {
        }

        @Override // android.view.View.OnApplyWindowInsetsListener
        public WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
            boolean z10;
            DrawerLayout drawerLayout = (DrawerLayout) view;
            if (windowInsets.getSystemWindowInsetTop() > 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            drawerLayout.S(windowInsets, z10);
            return windowInsets.consumeSystemWindowInsets();
        }
    }

    /* loaded from: classes.dex */
    class c extends androidx.core.view.a {

        /* renamed from: d  reason: collision with root package name */
        private final Rect f5131d = new Rect();

        c() {
        }

        private void n(y yVar, ViewGroup viewGroup) {
            int childCount = viewGroup.getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                View childAt = viewGroup.getChildAt(i10);
                if (DrawerLayout.A(childAt)) {
                    yVar.c(childAt);
                }
            }
        }

        private void o(y yVar, y yVar2) {
            Rect rect = this.f5131d;
            yVar2.n(rect);
            yVar.Y(rect);
            yVar.D0(yVar2.N());
            yVar.p0(yVar2.u());
            yVar.b0(yVar2.p());
            yVar.f0(yVar2.r());
            yVar.h0(yVar2.F());
            yVar.k0(yVar2.H());
            yVar.V(yVar2.B());
            yVar.w0(yVar2.L());
            yVar.a(yVar2.k());
        }

        @Override // androidx.core.view.a
        public boolean a(View view, AccessibilityEvent accessibilityEvent) {
            if (accessibilityEvent.getEventType() == 32) {
                List<CharSequence> text = accessibilityEvent.getText();
                View p10 = DrawerLayout.this.p();
                if (p10 != null) {
                    CharSequence s10 = DrawerLayout.this.s(DrawerLayout.this.t(p10));
                    if (s10 != null) {
                        text.add(s10);
                        return true;
                    }
                    return true;
                }
                return true;
            }
            return super.a(view, accessibilityEvent);
        }

        @Override // androidx.core.view.a
        public void f(View view, AccessibilityEvent accessibilityEvent) {
            super.f(view, accessibilityEvent);
            accessibilityEvent.setClassName("androidx.drawerlayout.widget.DrawerLayout");
        }

        @Override // androidx.core.view.a
        public void g(View view, y yVar) {
            if (DrawerLayout.N) {
                super.g(view, yVar);
            } else {
                y Q = y.Q(yVar);
                super.g(view, Q);
                yVar.y0(view);
                ViewParent H = g1.H(view);
                if (H instanceof View) {
                    yVar.r0((View) H);
                }
                o(yVar, Q);
                Q.S();
                n(yVar, (ViewGroup) view);
            }
            yVar.b0("androidx.drawerlayout.widget.DrawerLayout");
            yVar.j0(false);
            yVar.k0(false);
            yVar.T(y.a.f4815e);
            yVar.T(y.a.f4816f);
        }

        @Override // androidx.core.view.a
        public boolean i(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
            if (!DrawerLayout.N && !DrawerLayout.A(view)) {
                return false;
            }
            return super.i(viewGroup, view, accessibilityEvent);
        }
    }

    /* loaded from: classes.dex */
    static final class d extends androidx.core.view.a {
        d() {
        }

        @Override // androidx.core.view.a
        public void g(View view, y yVar) {
            super.g(view, yVar);
            if (!DrawerLayout.A(view)) {
                yVar.r0(null);
            }
        }
    }

    /* loaded from: classes.dex */
    public interface e {
        void a(View view);

        void b(View view);

        void c(View view, float f10);

        void d(int i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public class i extends c.AbstractC0113c {

        /* renamed from: a  reason: collision with root package name */
        private final int f5142a;

        /* renamed from: b  reason: collision with root package name */
        private b1.c f5143b;

        /* renamed from: c  reason: collision with root package name */
        private final Runnable f5144c = new a();

        /* loaded from: classes.dex */
        class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                i.this.o();
            }
        }

        i(int i10) {
            this.f5142a = i10;
        }

        private void n() {
            int i10 = 3;
            if (this.f5142a == 3) {
                i10 = 5;
            }
            View n10 = DrawerLayout.this.n(i10);
            if (n10 != null) {
                DrawerLayout.this.f(n10);
            }
        }

        @Override // b1.c.AbstractC0113c
        public int a(View view, int i10, int i11) {
            if (DrawerLayout.this.c(view, 3)) {
                return Math.max(-view.getWidth(), Math.min(i10, 0));
            }
            int width = DrawerLayout.this.getWidth();
            return Math.max(width - view.getWidth(), Math.min(i10, width));
        }

        @Override // b1.c.AbstractC0113c
        public int b(View view, int i10, int i11) {
            return view.getTop();
        }

        @Override // b1.c.AbstractC0113c
        public int d(View view) {
            if (DrawerLayout.this.E(view)) {
                return view.getWidth();
            }
            return 0;
        }

        @Override // b1.c.AbstractC0113c
        public void f(int i10, int i11) {
            View n10;
            if ((i10 & 1) == 1) {
                n10 = DrawerLayout.this.n(3);
            } else {
                n10 = DrawerLayout.this.n(5);
            }
            if (n10 != null && DrawerLayout.this.r(n10) == 0) {
                this.f5143b.b(n10, i11);
            }
        }

        @Override // b1.c.AbstractC0113c
        public boolean g(int i10) {
            return false;
        }

        @Override // b1.c.AbstractC0113c
        public void h(int i10, int i11) {
            DrawerLayout.this.postDelayed(this.f5144c, 160L);
        }

        @Override // b1.c.AbstractC0113c
        public void i(View view, int i10) {
            ((f) view.getLayoutParams()).f5135c = false;
            n();
        }

        @Override // b1.c.AbstractC0113c
        public void j(int i10) {
            DrawerLayout.this.X(i10, this.f5143b.v());
        }

        @Override // b1.c.AbstractC0113c
        public void k(View view, int i10, int i11, int i12, int i13) {
            float width;
            int i14;
            int width2 = view.getWidth();
            if (DrawerLayout.this.c(view, 3)) {
                width = i10 + width2;
            } else {
                width = DrawerLayout.this.getWidth() - i10;
            }
            float f10 = width / width2;
            DrawerLayout.this.U(view, f10);
            if (f10 == 0.0f) {
                i14 = 4;
            } else {
                i14 = 0;
            }
            view.setVisibility(i14);
            DrawerLayout.this.invalidate();
        }

        @Override // b1.c.AbstractC0113c
        public void l(View view, float f10, float f11) {
            int i10;
            float u10 = DrawerLayout.this.u(view);
            int width = view.getWidth();
            if (DrawerLayout.this.c(view, 3)) {
                int i11 = (f10 > 0.0f ? 1 : (f10 == 0.0f ? 0 : -1));
                if (i11 <= 0 && (i11 != 0 || u10 <= 0.5f)) {
                    i10 = -width;
                } else {
                    i10 = 0;
                }
            } else {
                int width2 = DrawerLayout.this.getWidth();
                if (f10 < 0.0f || (f10 == 0.0f && u10 > 0.5f)) {
                    width2 -= width;
                }
                i10 = width2;
            }
            this.f5143b.O(i10, view.getTop());
            DrawerLayout.this.invalidate();
        }

        @Override // b1.c.AbstractC0113c
        public boolean m(View view, int i10) {
            if (DrawerLayout.this.E(view) && DrawerLayout.this.c(view, this.f5142a) && DrawerLayout.this.r(view) == 0) {
                return true;
            }
            return false;
        }

        void o() {
            boolean z10;
            View n10;
            int width;
            int x10 = this.f5143b.x();
            int i10 = 0;
            if (this.f5142a == 3) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                n10 = DrawerLayout.this.n(3);
                if (n10 != null) {
                    i10 = -n10.getWidth();
                }
                width = i10 + x10;
            } else {
                n10 = DrawerLayout.this.n(5);
                width = DrawerLayout.this.getWidth() - x10;
            }
            if (n10 != null) {
                if (((z10 && n10.getLeft() < width) || (!z10 && n10.getLeft() > width)) && DrawerLayout.this.r(n10) == 0) {
                    this.f5143b.Q(n10, width, n10.getTop());
                    ((f) n10.getLayoutParams()).f5135c = true;
                    DrawerLayout.this.invalidate();
                    n();
                    DrawerLayout.this.b();
                }
            }
        }

        public void p() {
            DrawerLayout.this.removeCallbacks(this.f5144c);
        }

        public void q(b1.c cVar) {
            this.f5143b = cVar;
        }
    }

    static {
        boolean z10 = true;
        int i10 = Build.VERSION.SDK_INT;
        N = true;
        O = true;
        if (i10 < 29) {
            z10 = false;
        }
        P = z10;
    }

    public DrawerLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.drawerLayoutStyle);
    }

    static boolean A(View view) {
        if (g1.z(view) != 4 && g1.z(view) != 2) {
            return true;
        }
        return false;
    }

    private boolean H(float f10, float f11, View view) {
        if (this.I == null) {
            this.I = new Rect();
        }
        view.getHitRect(this.I);
        return this.I.contains((int) f10, (int) f11);
    }

    private void I(Drawable drawable, int i10) {
        if (drawable != null && androidx.core.graphics.drawable.a.h(drawable)) {
            androidx.core.graphics.drawable.a.m(drawable, i10);
        }
    }

    private Drawable P() {
        int B = g1.B(this);
        if (B == 0) {
            Drawable drawable = this.D;
            if (drawable != null) {
                I(drawable, B);
                return this.D;
            }
        } else {
            Drawable drawable2 = this.E;
            if (drawable2 != null) {
                I(drawable2, B);
                return this.E;
            }
        }
        return this.F;
    }

    private Drawable Q() {
        int B = g1.B(this);
        if (B == 0) {
            Drawable drawable = this.E;
            if (drawable != null) {
                I(drawable, B);
                return this.E;
            }
        } else {
            Drawable drawable2 = this.D;
            if (drawable2 != null) {
                I(drawable2, B);
                return this.D;
            }
        }
        return this.G;
    }

    private void R() {
        if (O) {
            return;
        }
        this.f5126x = P();
        this.f5127y = Q();
    }

    private void V(View view) {
        y.a aVar = y.a.f4835y;
        g1.j0(view, aVar.b());
        if (D(view) && r(view) != 2) {
            g1.l0(view, aVar, null, this.K);
        }
    }

    private void W(View view, boolean z10) {
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            if ((!z10 && !E(childAt)) || (z10 && childAt == view)) {
                g1.A0(childAt, 1);
            } else {
                g1.A0(childAt, 4);
            }
        }
    }

    private boolean m(MotionEvent motionEvent, View view) {
        if (!view.getMatrix().isIdentity()) {
            MotionEvent v10 = v(motionEvent, view);
            boolean dispatchGenericMotionEvent = view.dispatchGenericMotionEvent(v10);
            v10.recycle();
            return dispatchGenericMotionEvent;
        }
        float scrollX = getScrollX() - view.getLeft();
        float scrollY = getScrollY() - view.getTop();
        motionEvent.offsetLocation(scrollX, scrollY);
        boolean dispatchGenericMotionEvent2 = view.dispatchGenericMotionEvent(motionEvent);
        motionEvent.offsetLocation(-scrollX, -scrollY);
        return dispatchGenericMotionEvent2;
    }

    private MotionEvent v(MotionEvent motionEvent, View view) {
        MotionEvent obtain = MotionEvent.obtain(motionEvent);
        obtain.offsetLocation(getScrollX() - view.getLeft(), getScrollY() - view.getTop());
        Matrix matrix = view.getMatrix();
        if (!matrix.isIdentity()) {
            if (this.J == null) {
                this.J = new Matrix();
            }
            matrix.invert(this.J);
            obtain.transform(this.J);
        }
        return obtain;
    }

    static String w(int i10) {
        if ((i10 & 3) == 3) {
            return "LEFT";
        }
        if ((i10 & 5) == 5) {
            return "RIGHT";
        }
        return Integer.toHexString(i10);
    }

    private static boolean x(View view) {
        Drawable background = view.getBackground();
        if (background == null || background.getOpacity() != -1) {
            return false;
        }
        return true;
    }

    private boolean y() {
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            if (((f) getChildAt(i10).getLayoutParams()).f5135c) {
                return true;
            }
        }
        return false;
    }

    private boolean z() {
        if (p() != null) {
            return true;
        }
        return false;
    }

    boolean B(View view) {
        if (((f) view.getLayoutParams()).f5133a == 0) {
            return true;
        }
        return false;
    }

    public boolean C(int i10) {
        View n10 = n(i10);
        if (n10 != null) {
            return D(n10);
        }
        return false;
    }

    public boolean D(View view) {
        if (E(view)) {
            if ((((f) view.getLayoutParams()).f5136d & 1) == 1) {
                return true;
            }
            return false;
        }
        throw new IllegalArgumentException("View " + view + " is not a drawer");
    }

    boolean E(View view) {
        int b10 = x.b(((f) view.getLayoutParams()).f5133a, g1.B(view));
        if ((b10 & 3) != 0 || (b10 & 5) != 0) {
            return true;
        }
        return false;
    }

    public boolean F(int i10) {
        View n10 = n(i10);
        if (n10 != null) {
            return G(n10);
        }
        return false;
    }

    public boolean G(View view) {
        if (E(view)) {
            if (((f) view.getLayoutParams()).f5134b > 0.0f) {
                return true;
            }
            return false;
        }
        throw new IllegalArgumentException("View " + view + " is not a drawer");
    }

    void J(View view, float f10) {
        float u10 = u(view);
        float width = view.getWidth();
        int i10 = ((int) (width * f10)) - ((int) (u10 * width));
        if (!c(view, 3)) {
            i10 = -i10;
        }
        view.offsetLeftAndRight(i10);
        U(view, f10);
    }

    public void K(int i10) {
        L(i10, true);
    }

    public void L(int i10, boolean z10) {
        View n10 = n(i10);
        if (n10 != null) {
            N(n10, z10);
            return;
        }
        throw new IllegalArgumentException("No drawer view found with gravity " + w(i10));
    }

    public void M(View view) {
        N(view, true);
    }

    public void N(View view, boolean z10) {
        if (E(view)) {
            f fVar = (f) view.getLayoutParams();
            if (this.f5115m) {
                fVar.f5134b = 1.0f;
                fVar.f5136d = 1;
                W(view, true);
                V(view);
            } else if (z10) {
                fVar.f5136d |= 2;
                if (c(view, 3)) {
                    this.f5109g.Q(view, 0, view.getTop());
                } else {
                    this.f5110h.Q(view, getWidth() - view.getWidth(), view.getTop());
                }
            } else {
                J(view, 1.0f);
                X(0, view);
                view.setVisibility(0);
            }
            invalidate();
            return;
        }
        throw new IllegalArgumentException("View " + view + " is not a sliding drawer");
    }

    public void O(e eVar) {
        List<e> list;
        if (eVar == null || (list = this.f5122t) == null) {
            return;
        }
        list.remove(eVar);
    }

    public void S(Object obj, boolean z10) {
        boolean z11;
        this.B = obj;
        this.C = z10;
        if (!z10 && getBackground() == null) {
            z11 = true;
        } else {
            z11 = false;
        }
        setWillNotDraw(z11);
        requestLayout();
    }

    public void T(int i10, int i11) {
        View n10;
        b1.c cVar;
        int b10 = x.b(i11, g1.B(this));
        if (i11 != 3) {
            if (i11 != 5) {
                if (i11 != 8388611) {
                    if (i11 == 8388613) {
                        this.f5119q = i10;
                    }
                } else {
                    this.f5118p = i10;
                }
            } else {
                this.f5117o = i10;
            }
        } else {
            this.f5116n = i10;
        }
        if (i10 != 0) {
            if (b10 == 3) {
                cVar = this.f5109g;
            } else {
                cVar = this.f5110h;
            }
            cVar.a();
        }
        if (i10 != 1) {
            if (i10 == 2 && (n10 = n(b10)) != null) {
                M(n10);
                return;
            }
            return;
        }
        View n11 = n(b10);
        if (n11 != null) {
            f(n11);
        }
    }

    void U(View view, float f10) {
        f fVar = (f) view.getLayoutParams();
        if (f10 == fVar.f5134b) {
            return;
        }
        fVar.f5134b = f10;
        l(view, f10);
    }

    void X(int i10, View view) {
        int i11;
        int A = this.f5109g.A();
        int A2 = this.f5110h.A();
        if (A != 1 && A2 != 1) {
            i11 = 2;
            if (A != 2 && A2 != 2) {
                i11 = 0;
            }
        } else {
            i11 = 1;
        }
        if (view != null && i10 == 0) {
            float f10 = ((f) view.getLayoutParams()).f5134b;
            if (f10 == 0.0f) {
                j(view);
            } else if (f10 == 1.0f) {
                k(view);
            }
        }
        if (i11 != this.f5113k) {
            this.f5113k = i11;
            List<e> list = this.f5122t;
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    this.f5122t.get(size).d(i11);
                }
            }
        }
    }

    public void a(e eVar) {
        if (eVar == null) {
            return;
        }
        if (this.f5122t == null) {
            this.f5122t = new ArrayList();
        }
        this.f5122t.add(eVar);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void addFocusables(ArrayList<View> arrayList, int i10, int i11) {
        if (getDescendantFocusability() == 393216) {
            return;
        }
        int childCount = getChildCount();
        boolean z10 = false;
        for (int i12 = 0; i12 < childCount; i12++) {
            View childAt = getChildAt(i12);
            if (E(childAt)) {
                if (D(childAt)) {
                    childAt.addFocusables(arrayList, i10, i11);
                    z10 = true;
                }
            } else {
                this.H.add(childAt);
            }
        }
        if (!z10) {
            int size = this.H.size();
            for (int i13 = 0; i13 < size; i13++) {
                View view = this.H.get(i13);
                if (view.getVisibility() == 0) {
                    view.addFocusables(arrayList, i10, i11);
                }
            }
        }
        this.H.clear();
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i10, ViewGroup.LayoutParams layoutParams) {
        super.addView(view, i10, layoutParams);
        if (o() == null && !E(view)) {
            g1.A0(view, 1);
        } else {
            g1.A0(view, 4);
        }
        if (!N) {
            g1.p0(view, this.f5103a);
        }
    }

    void b() {
        if (!this.f5120r) {
            long uptimeMillis = SystemClock.uptimeMillis();
            MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
            int childCount = getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                getChildAt(i10).dispatchTouchEvent(obtain);
            }
            obtain.recycle();
            this.f5120r = true;
        }
    }

    boolean c(View view, int i10) {
        if ((t(view) & i10) == i10) {
            return true;
        }
        return false;
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if ((layoutParams instanceof f) && super.checkLayoutParams(layoutParams)) {
            return true;
        }
        return false;
    }

    @Override // android.view.View
    public void computeScroll() {
        int childCount = getChildCount();
        float f10 = 0.0f;
        for (int i10 = 0; i10 < childCount; i10++) {
            f10 = Math.max(f10, ((f) getChildAt(i10).getLayoutParams()).f5134b);
        }
        this.f5107e = f10;
        boolean m10 = this.f5109g.m(true);
        boolean m11 = this.f5110h.m(true);
        if (m10 || m11) {
            g1.g0(this);
        }
    }

    public void d(int i10) {
        e(i10, true);
    }

    @Override // android.view.View
    public boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
        if ((motionEvent.getSource() & 2) != 0 && motionEvent.getAction() != 10 && this.f5107e > 0.0f) {
            int childCount = getChildCount();
            if (childCount != 0) {
                float x10 = motionEvent.getX();
                float y10 = motionEvent.getY();
                for (int i10 = childCount - 1; i10 >= 0; i10--) {
                    View childAt = getChildAt(i10);
                    if (H(x10, y10, childAt) && !B(childAt) && m(motionEvent, childAt)) {
                        return true;
                    }
                }
                return false;
            }
            return false;
        }
        return super.dispatchGenericMotionEvent(motionEvent);
    }

    @Override // android.view.ViewGroup
    protected boolean drawChild(Canvas canvas, View view, long j10) {
        int i10;
        int height = getHeight();
        boolean B = B(view);
        int width = getWidth();
        int save = canvas.save();
        int i11 = 0;
        if (B) {
            int childCount = getChildCount();
            int i12 = 0;
            for (int i13 = 0; i13 < childCount; i13++) {
                View childAt = getChildAt(i13);
                if (childAt != view && childAt.getVisibility() == 0 && x(childAt) && E(childAt) && childAt.getHeight() >= height) {
                    if (c(childAt, 3)) {
                        int right = childAt.getRight();
                        if (right > i12) {
                            i12 = right;
                        }
                    } else {
                        int left = childAt.getLeft();
                        if (left < width) {
                            width = left;
                        }
                    }
                }
            }
            canvas.clipRect(i12, 0, width, getHeight());
            i11 = i12;
        }
        boolean drawChild = super.drawChild(canvas, view, j10);
        canvas.restoreToCount(save);
        float f10 = this.f5107e;
        if (f10 > 0.0f && B) {
            this.f5108f.setColor((this.f5106d & 16777215) | (((int) ((((-16777216) & i10) >>> 24) * f10)) << 24));
            canvas.drawRect(i11, 0.0f, width, getHeight(), this.f5108f);
        } else if (this.f5126x != null && c(view, 3)) {
            int intrinsicWidth = this.f5126x.getIntrinsicWidth();
            int right2 = view.getRight();
            float max = Math.max(0.0f, Math.min(right2 / this.f5109g.x(), 1.0f));
            this.f5126x.setBounds(right2, view.getTop(), intrinsicWidth + right2, view.getBottom());
            this.f5126x.setAlpha((int) (max * 255.0f));
            this.f5126x.draw(canvas);
        } else if (this.f5127y != null && c(view, 5)) {
            int intrinsicWidth2 = this.f5127y.getIntrinsicWidth();
            int left2 = view.getLeft();
            float max2 = Math.max(0.0f, Math.min((getWidth() - left2) / this.f5110h.x(), 1.0f));
            this.f5127y.setBounds(left2 - intrinsicWidth2, view.getTop(), left2, view.getBottom());
            this.f5127y.setAlpha((int) (max2 * 255.0f));
            this.f5127y.draw(canvas);
        }
        return drawChild;
    }

    public void e(int i10, boolean z10) {
        View n10 = n(i10);
        if (n10 != null) {
            g(n10, z10);
            return;
        }
        throw new IllegalArgumentException("No drawer view found with gravity " + w(i10));
    }

    public void f(View view) {
        g(view, true);
    }

    public void g(View view, boolean z10) {
        if (E(view)) {
            f fVar = (f) view.getLayoutParams();
            if (this.f5115m) {
                fVar.f5134b = 0.0f;
                fVar.f5136d = 0;
            } else if (z10) {
                fVar.f5136d |= 4;
                if (c(view, 3)) {
                    this.f5109g.Q(view, -view.getWidth(), view.getTop());
                } else {
                    this.f5110h.Q(view, getWidth(), view.getTop());
                }
            } else {
                J(view, 0.0f);
                X(0, view);
                view.setVisibility(4);
            }
            invalidate();
            return;
        }
        throw new IllegalArgumentException("View " + view + " is not a sliding drawer");
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new f(-1, -1);
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof f) {
            return new f((f) layoutParams);
        }
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            return new f((ViewGroup.MarginLayoutParams) layoutParams);
        }
        return new f(layoutParams);
    }

    public float getDrawerElevation() {
        if (O) {
            return this.f5104b;
        }
        return 0.0f;
    }

    public Drawable getStatusBarBackgroundDrawable() {
        return this.f5125w;
    }

    public void h() {
        i(false);
    }

    void i(boolean z10) {
        boolean Q;
        int childCount = getChildCount();
        boolean z11 = false;
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            f fVar = (f) childAt.getLayoutParams();
            if (E(childAt) && (!z10 || fVar.f5135c)) {
                int width = childAt.getWidth();
                if (c(childAt, 3)) {
                    Q = this.f5109g.Q(childAt, -width, childAt.getTop());
                } else {
                    Q = this.f5110h.Q(childAt, getWidth(), childAt.getTop());
                }
                z11 |= Q;
                fVar.f5135c = false;
            }
        }
        this.f5111i.p();
        this.f5112j.p();
        if (z11) {
            invalidate();
        }
    }

    void j(View view) {
        View rootView;
        f fVar = (f) view.getLayoutParams();
        if ((fVar.f5136d & 1) == 1) {
            fVar.f5136d = 0;
            List<e> list = this.f5122t;
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    this.f5122t.get(size).b(view);
                }
            }
            W(view, false);
            V(view);
            if (hasWindowFocus() && (rootView = getRootView()) != null) {
                rootView.sendAccessibilityEvent(32);
            }
        }
    }

    void k(View view) {
        f fVar = (f) view.getLayoutParams();
        if ((fVar.f5136d & 1) == 0) {
            fVar.f5136d = 1;
            List<e> list = this.f5122t;
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    this.f5122t.get(size).a(view);
                }
            }
            W(view, true);
            V(view);
            if (hasWindowFocus()) {
                sendAccessibilityEvent(32);
            }
        }
    }

    void l(View view, float f10) {
        List<e> list = this.f5122t;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                this.f5122t.get(size).c(view, f10);
            }
        }
    }

    View n(int i10) {
        int b10 = x.b(i10, g1.B(this)) & 7;
        int childCount = getChildCount();
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = getChildAt(i11);
            if ((t(childAt) & 7) == b10) {
                return childAt;
            }
        }
        return null;
    }

    View o() {
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            if ((((f) childAt.getLayoutParams()).f5136d & 1) == 1) {
                return childAt;
            }
        }
        return null;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f5115m = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f5115m = true;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        int i10;
        super.onDraw(canvas);
        if (this.C && this.f5125w != null) {
            Object obj = this.B;
            if (obj != null) {
                i10 = ((WindowInsets) obj).getSystemWindowInsetTop();
            } else {
                i10 = 0;
            }
            if (i10 > 0) {
                this.f5125w.setBounds(0, 0, getWidth(), i10);
                this.f5125w.draw(canvas);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x001b, code lost:
        if (r0 != 3) goto L7;
     */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean onInterceptTouchEvent(android.view.MotionEvent r7) {
        /*
            r6 = this;
            int r0 = r7.getActionMasked()
            b1.c r1 = r6.f5109g
            boolean r1 = r1.P(r7)
            b1.c r2 = r6.f5110h
            boolean r2 = r2.P(r7)
            r1 = r1 | r2
            r2 = 1
            r3 = 0
            if (r0 == 0) goto L38
            if (r0 == r2) goto L31
            r7 = 2
            r4 = 3
            if (r0 == r7) goto L1e
            if (r0 == r4) goto L31
            goto L36
        L1e:
            b1.c r7 = r6.f5109g
            boolean r7 = r7.d(r4)
            if (r7 == 0) goto L36
            androidx.drawerlayout.widget.DrawerLayout$i r7 = r6.f5111i
            r7.p()
            androidx.drawerlayout.widget.DrawerLayout$i r7 = r6.f5112j
            r7.p()
            goto L36
        L31:
            r6.i(r2)
            r6.f5120r = r3
        L36:
            r7 = r3
            goto L60
        L38:
            float r0 = r7.getX()
            float r7 = r7.getY()
            r6.f5123u = r0
            r6.f5124v = r7
            float r4 = r6.f5107e
            r5 = 0
            int r4 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1))
            if (r4 <= 0) goto L5d
            b1.c r4 = r6.f5109g
            int r0 = (int) r0
            int r7 = (int) r7
            android.view.View r7 = r4.t(r0, r7)
            if (r7 == 0) goto L5d
            boolean r7 = r6.B(r7)
            if (r7 == 0) goto L5d
            r7 = r2
            goto L5e
        L5d:
            r7 = r3
        L5e:
            r6.f5120r = r3
        L60:
            if (r1 != 0) goto L70
            if (r7 != 0) goto L70
            boolean r7 = r6.y()
            if (r7 != 0) goto L70
            boolean r7 = r6.f5120r
            if (r7 == 0) goto L6f
            goto L70
        L6f:
            r2 = r3
        L70:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.drawerlayout.widget.DrawerLayout.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i10, KeyEvent keyEvent) {
        if (i10 == 4 && z()) {
            keyEvent.startTracking();
            return true;
        }
        return super.onKeyDown(i10, keyEvent);
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i10, KeyEvent keyEvent) {
        if (i10 == 4) {
            View p10 = p();
            if (p10 != null && r(p10) == 0) {
                h();
            }
            if (p10 != null) {
                return true;
            }
            return false;
        }
        return super.onKeyUp(i10, keyEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        WindowInsets rootWindowInsets;
        int i14;
        float f10;
        int i15;
        boolean z11;
        int i16;
        boolean z12 = true;
        this.f5114l = true;
        int i17 = i12 - i10;
        int childCount = getChildCount();
        int i18 = 0;
        while (i18 < childCount) {
            View childAt = getChildAt(i18);
            if (childAt.getVisibility() != 8) {
                f fVar = (f) childAt.getLayoutParams();
                if (B(childAt)) {
                    int i19 = ((ViewGroup.MarginLayoutParams) fVar).leftMargin;
                    childAt.layout(i19, ((ViewGroup.MarginLayoutParams) fVar).topMargin, childAt.getMeasuredWidth() + i19, ((ViewGroup.MarginLayoutParams) fVar).topMargin + childAt.getMeasuredHeight());
                } else {
                    int measuredWidth = childAt.getMeasuredWidth();
                    int measuredHeight = childAt.getMeasuredHeight();
                    if (c(childAt, 3)) {
                        float f11 = measuredWidth;
                        i15 = (-measuredWidth) + ((int) (fVar.f5134b * f11));
                        f10 = (measuredWidth + i15) / f11;
                    } else {
                        float f12 = measuredWidth;
                        f10 = (i17 - i14) / f12;
                        i15 = i17 - ((int) (fVar.f5134b * f12));
                    }
                    if (f10 != fVar.f5134b) {
                        z11 = z12;
                    } else {
                        z11 = false;
                    }
                    int i20 = fVar.f5133a & 112;
                    if (i20 != 16) {
                        if (i20 != 80) {
                            int i21 = ((ViewGroup.MarginLayoutParams) fVar).topMargin;
                            childAt.layout(i15, i21, measuredWidth + i15, measuredHeight + i21);
                        } else {
                            int i22 = i13 - i11;
                            childAt.layout(i15, (i22 - ((ViewGroup.MarginLayoutParams) fVar).bottomMargin) - childAt.getMeasuredHeight(), measuredWidth + i15, i22 - ((ViewGroup.MarginLayoutParams) fVar).bottomMargin);
                        }
                    } else {
                        int i23 = i13 - i11;
                        int i24 = (i23 - measuredHeight) / 2;
                        int i25 = ((ViewGroup.MarginLayoutParams) fVar).topMargin;
                        if (i24 < i25) {
                            i24 = i25;
                        } else {
                            int i26 = i24 + measuredHeight;
                            int i27 = ((ViewGroup.MarginLayoutParams) fVar).bottomMargin;
                            if (i26 > i23 - i27) {
                                i24 = (i23 - i27) - measuredHeight;
                            }
                        }
                        childAt.layout(i15, i24, measuredWidth + i15, measuredHeight + i24);
                    }
                    if (z11) {
                        U(childAt, f10);
                    }
                    if (fVar.f5134b > 0.0f) {
                        i16 = 0;
                    } else {
                        i16 = 4;
                    }
                    if (childAt.getVisibility() != i16) {
                        childAt.setVisibility(i16);
                    }
                }
            }
            i18++;
            z12 = true;
        }
        if (P && (rootWindowInsets = getRootWindowInsets()) != null) {
            androidx.core.graphics.c h10 = t3.w(rootWindowInsets).h();
            b1.c cVar = this.f5109g;
            cVar.L(Math.max(cVar.w(), h10.f4631a));
            b1.c cVar2 = this.f5110h;
            cVar2.L(Math.max(cVar2.w(), h10.f4633c));
        }
        this.f5114l = false;
        this.f5115m = false;
    }

    @Override // android.view.View
    protected void onMeasure(int i10, int i11) {
        boolean z10;
        int t10;
        boolean z11;
        int mode = View.MeasureSpec.getMode(i10);
        int mode2 = View.MeasureSpec.getMode(i11);
        int size = View.MeasureSpec.getSize(i10);
        int size2 = View.MeasureSpec.getSize(i11);
        if (mode != 1073741824 || mode2 != 1073741824) {
            if (isInEditMode()) {
                if (mode == 0) {
                    size = 300;
                }
                if (mode2 == 0) {
                    size2 = 300;
                }
            } else {
                throw new IllegalArgumentException("DrawerLayout must be measured with MeasureSpec.EXACTLY.");
            }
        }
        setMeasuredDimension(size, size2);
        if (this.B != null && g1.y(this)) {
            z10 = true;
        } else {
            z10 = false;
        }
        int B = g1.B(this);
        int childCount = getChildCount();
        boolean z12 = false;
        boolean z13 = false;
        for (int i12 = 0; i12 < childCount; i12++) {
            View childAt = getChildAt(i12);
            if (childAt.getVisibility() != 8) {
                f fVar = (f) childAt.getLayoutParams();
                if (z10) {
                    int b10 = x.b(fVar.f5133a, B);
                    if (g1.y(childAt)) {
                        WindowInsets windowInsets = (WindowInsets) this.B;
                        if (b10 == 3) {
                            windowInsets = windowInsets.replaceSystemWindowInsets(windowInsets.getSystemWindowInsetLeft(), windowInsets.getSystemWindowInsetTop(), 0, windowInsets.getSystemWindowInsetBottom());
                        } else if (b10 == 5) {
                            windowInsets = windowInsets.replaceSystemWindowInsets(0, windowInsets.getSystemWindowInsetTop(), windowInsets.getSystemWindowInsetRight(), windowInsets.getSystemWindowInsetBottom());
                        }
                        childAt.dispatchApplyWindowInsets(windowInsets);
                    } else {
                        WindowInsets windowInsets2 = (WindowInsets) this.B;
                        if (b10 == 3) {
                            windowInsets2 = windowInsets2.replaceSystemWindowInsets(windowInsets2.getSystemWindowInsetLeft(), windowInsets2.getSystemWindowInsetTop(), 0, windowInsets2.getSystemWindowInsetBottom());
                        } else if (b10 == 5) {
                            windowInsets2 = windowInsets2.replaceSystemWindowInsets(0, windowInsets2.getSystemWindowInsetTop(), windowInsets2.getSystemWindowInsetRight(), windowInsets2.getSystemWindowInsetBottom());
                        }
                        ((ViewGroup.MarginLayoutParams) fVar).leftMargin = windowInsets2.getSystemWindowInsetLeft();
                        ((ViewGroup.MarginLayoutParams) fVar).topMargin = windowInsets2.getSystemWindowInsetTop();
                        ((ViewGroup.MarginLayoutParams) fVar).rightMargin = windowInsets2.getSystemWindowInsetRight();
                        ((ViewGroup.MarginLayoutParams) fVar).bottomMargin = windowInsets2.getSystemWindowInsetBottom();
                    }
                }
                if (B(childAt)) {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec((size - ((ViewGroup.MarginLayoutParams) fVar).leftMargin) - ((ViewGroup.MarginLayoutParams) fVar).rightMargin, 1073741824), View.MeasureSpec.makeMeasureSpec((size2 - ((ViewGroup.MarginLayoutParams) fVar).topMargin) - ((ViewGroup.MarginLayoutParams) fVar).bottomMargin, 1073741824));
                } else if (E(childAt)) {
                    if (O) {
                        float w10 = g1.w(childAt);
                        float f10 = this.f5104b;
                        if (w10 != f10) {
                            g1.x0(childAt, f10);
                        }
                    }
                    if ((t(childAt) & 7) == 3) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    if ((z11 && z12) || (!z11 && z13)) {
                        throw new IllegalStateException("Child drawer has absolute gravity " + w(t10) + " but this DrawerLayout already has a drawer view along that edge");
                    }
                    if (z11) {
                        z12 = true;
                    } else {
                        z13 = true;
                    }
                    childAt.measure(ViewGroup.getChildMeasureSpec(i10, this.f5105c + ((ViewGroup.MarginLayoutParams) fVar).leftMargin + ((ViewGroup.MarginLayoutParams) fVar).rightMargin, ((ViewGroup.MarginLayoutParams) fVar).width), ViewGroup.getChildMeasureSpec(i11, ((ViewGroup.MarginLayoutParams) fVar).topMargin + ((ViewGroup.MarginLayoutParams) fVar).bottomMargin, ((ViewGroup.MarginLayoutParams) fVar).height));
                } else {
                    throw new IllegalStateException("Child " + childAt + " at index " + i12 + " does not have a valid layout_gravity - must be Gravity.LEFT, Gravity.RIGHT or Gravity.NO_GRAVITY");
                }
            }
        }
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        View n10;
        if (!(parcelable instanceof g)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        g gVar = (g) parcelable;
        super.onRestoreInstanceState(gVar.a());
        int i10 = gVar.f5137c;
        if (i10 != 0 && (n10 = n(i10)) != null) {
            M(n10);
        }
        int i11 = gVar.f5138d;
        if (i11 != 3) {
            T(i11, 3);
        }
        int i12 = gVar.f5139e;
        if (i12 != 3) {
            T(i12, 5);
        }
        int i13 = gVar.f5140f;
        if (i13 != 3) {
            T(i13, 8388611);
        }
        int i14 = gVar.f5141g;
        if (i14 != 3) {
            T(i14, 8388613);
        }
    }

    @Override // android.view.View
    public void onRtlPropertiesChanged(int i10) {
        R();
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        boolean z10;
        g gVar = new g(super.onSaveInstanceState());
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            f fVar = (f) getChildAt(i10).getLayoutParams();
            int i11 = fVar.f5136d;
            boolean z11 = true;
            if (i11 == 1) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (i11 != 2) {
                z11 = false;
            }
            if (z10 || z11) {
                gVar.f5137c = fVar.f5133a;
                break;
            }
        }
        gVar.f5138d = this.f5116n;
        gVar.f5139e = this.f5117o;
        gVar.f5140f = this.f5118p;
        gVar.f5141g = this.f5119q;
        return gVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0058, code lost:
        if (r(r7) != 2) goto L19;
     */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean onTouchEvent(android.view.MotionEvent r7) {
        /*
            r6 = this;
            b1.c r0 = r6.f5109g
            r0.F(r7)
            b1.c r0 = r6.f5110h
            r0.F(r7)
            int r0 = r7.getAction()
            r0 = r0 & 255(0xff, float:3.57E-43)
            r1 = 0
            r2 = 1
            if (r0 == 0) goto L5f
            if (r0 == r2) goto L20
            r7 = 3
            if (r0 == r7) goto L1a
            goto L6d
        L1a:
            r6.i(r2)
            r6.f5120r = r1
            goto L6d
        L20:
            float r0 = r7.getX()
            float r7 = r7.getY()
            b1.c r3 = r6.f5109g
            int r4 = (int) r0
            int r5 = (int) r7
            android.view.View r3 = r3.t(r4, r5)
            if (r3 == 0) goto L5a
            boolean r3 = r6.B(r3)
            if (r3 == 0) goto L5a
            float r3 = r6.f5123u
            float r0 = r0 - r3
            float r3 = r6.f5124v
            float r7 = r7 - r3
            b1.c r3 = r6.f5109g
            int r3 = r3.z()
            float r0 = r0 * r0
            float r7 = r7 * r7
            float r0 = r0 + r7
            int r3 = r3 * r3
            float r7 = (float) r3
            int r7 = (r0 > r7 ? 1 : (r0 == r7 ? 0 : -1))
            if (r7 >= 0) goto L5a
            android.view.View r7 = r6.o()
            if (r7 == 0) goto L5a
            int r7 = r6.r(r7)
            r0 = 2
            if (r7 != r0) goto L5b
        L5a:
            r1 = r2
        L5b:
            r6.i(r1)
            goto L6d
        L5f:
            float r0 = r7.getX()
            float r7 = r7.getY()
            r6.f5123u = r0
            r6.f5124v = r7
            r6.f5120r = r1
        L6d:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.drawerlayout.widget.DrawerLayout.onTouchEvent(android.view.MotionEvent):boolean");
    }

    View p() {
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            if (E(childAt) && G(childAt)) {
                return childAt;
            }
        }
        return null;
    }

    public int q(int i10) {
        int i11;
        int i12;
        int i13;
        int i14;
        int B = g1.B(this);
        if (i10 != 3) {
            if (i10 != 5) {
                if (i10 != 8388611) {
                    if (i10 == 8388613) {
                        int i15 = this.f5119q;
                        if (i15 != 3) {
                            return i15;
                        }
                        if (B == 0) {
                            i14 = this.f5117o;
                        } else {
                            i14 = this.f5116n;
                        }
                        if (i14 != 3) {
                            return i14;
                        }
                        return 0;
                    }
                    return 0;
                }
                int i16 = this.f5118p;
                if (i16 != 3) {
                    return i16;
                }
                if (B == 0) {
                    i13 = this.f5116n;
                } else {
                    i13 = this.f5117o;
                }
                if (i13 != 3) {
                    return i13;
                }
                return 0;
            }
            int i17 = this.f5117o;
            if (i17 != 3) {
                return i17;
            }
            if (B == 0) {
                i12 = this.f5119q;
            } else {
                i12 = this.f5118p;
            }
            if (i12 != 3) {
                return i12;
            }
            return 0;
        }
        int i18 = this.f5116n;
        if (i18 != 3) {
            return i18;
        }
        if (B == 0) {
            i11 = this.f5118p;
        } else {
            i11 = this.f5119q;
        }
        if (i11 != 3) {
            return i11;
        }
        return 0;
    }

    public int r(View view) {
        if (E(view)) {
            return q(((f) view.getLayoutParams()).f5133a);
        }
        throw new IllegalArgumentException("View " + view + " is not a drawer");
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z10) {
        super.requestDisallowInterceptTouchEvent(z10);
        if (z10) {
            i(true);
        }
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        if (!this.f5114l) {
            super.requestLayout();
        }
    }

    public CharSequence s(int i10) {
        int b10 = x.b(i10, g1.B(this));
        if (b10 == 3) {
            return this.f5128z;
        }
        if (b10 == 5) {
            return this.A;
        }
        return null;
    }

    public void setDrawerElevation(float f10) {
        this.f5104b = f10;
        for (int i10 = 0; i10 < getChildCount(); i10++) {
            View childAt = getChildAt(i10);
            if (E(childAt)) {
                g1.x0(childAt, this.f5104b);
            }
        }
    }

    @Deprecated
    public void setDrawerListener(e eVar) {
        e eVar2 = this.f5121s;
        if (eVar2 != null) {
            O(eVar2);
        }
        if (eVar != null) {
            a(eVar);
        }
        this.f5121s = eVar;
    }

    public void setDrawerLockMode(int i10) {
        T(i10, 3);
        T(i10, 5);
    }

    public void setScrimColor(int i10) {
        this.f5106d = i10;
        invalidate();
    }

    public void setStatusBarBackground(Drawable drawable) {
        this.f5125w = drawable;
        invalidate();
    }

    public void setStatusBarBackgroundColor(int i10) {
        this.f5125w = new ColorDrawable(i10);
        invalidate();
    }

    int t(View view) {
        return x.b(((f) view.getLayoutParams()).f5133a, g1.B(this));
    }

    float u(View view) {
        return ((f) view.getLayoutParams()).f5134b;
    }

    public DrawerLayout(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f5103a = new d();
        this.f5106d = -1728053248;
        this.f5108f = new Paint();
        this.f5115m = true;
        this.f5116n = 3;
        this.f5117o = 3;
        this.f5118p = 3;
        this.f5119q = 3;
        this.D = null;
        this.E = null;
        this.F = null;
        this.G = null;
        this.K = new a();
        setDescendantFocusability(MediaHttpUploader.MINIMUM_CHUNK_SIZE);
        float f10 = getResources().getDisplayMetrics().density;
        this.f5105c = (int) ((64.0f * f10) + 0.5f);
        float f11 = f10 * 400.0f;
        i iVar = new i(3);
        this.f5111i = iVar;
        i iVar2 = new i(5);
        this.f5112j = iVar2;
        b1.c n10 = b1.c.n(this, 1.0f, iVar);
        this.f5109g = n10;
        n10.M(1);
        n10.N(f11);
        iVar.q(n10);
        b1.c n11 = b1.c.n(this, 1.0f, iVar2);
        this.f5110h = n11;
        n11.M(2);
        n11.N(f11);
        iVar2.q(n11);
        setFocusableInTouchMode(true);
        g1.A0(this, 1);
        g1.p0(this, new c());
        setMotionEventSplittingEnabled(false);
        if (g1.y(this)) {
            setOnApplyWindowInsetsListener(new b());
            setSystemUiVisibility(1280);
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(L);
            try {
                this.f5125w = obtainStyledAttributes.getDrawable(0);
            } finally {
                obtainStyledAttributes.recycle();
            }
        }
        TypedArray obtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, R$styleable.DrawerLayout, i10, 0);
        try {
            int i11 = R$styleable.DrawerLayout_elevation;
            if (obtainStyledAttributes2.hasValue(i11)) {
                this.f5104b = obtainStyledAttributes2.getDimension(i11, 0.0f);
            } else {
                this.f5104b = getResources().getDimension(R$dimen.def_drawer_elevation);
            }
            obtainStyledAttributes2.recycle();
            this.H = new ArrayList<>();
        } catch (Throwable th2) {
            obtainStyledAttributes2.recycle();
            throw th2;
        }
    }

    public void setStatusBarBackground(int i10) {
        this.f5125w = i10 != 0 ? androidx.core.content.b.getDrawable(getContext(), i10) : null;
        invalidate();
    }

    /* loaded from: classes.dex */
    public static class f extends ViewGroup.MarginLayoutParams {

        /* renamed from: a  reason: collision with root package name */
        public int f5133a;

        /* renamed from: b  reason: collision with root package name */
        float f5134b;

        /* renamed from: c  reason: collision with root package name */
        boolean f5135c;

        /* renamed from: d  reason: collision with root package name */
        int f5136d;

        public f(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f5133a = 0;
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, DrawerLayout.M);
            this.f5133a = obtainStyledAttributes.getInt(0, 0);
            obtainStyledAttributes.recycle();
        }

        public f(int i10, int i11) {
            super(i10, i11);
            this.f5133a = 0;
        }

        public f(f fVar) {
            super((ViewGroup.MarginLayoutParams) fVar);
            this.f5133a = 0;
            this.f5133a = fVar.f5133a;
        }

        public f(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f5133a = 0;
        }

        public f(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f5133a = 0;
        }
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new f(getContext(), attributeSet);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* loaded from: classes.dex */
    public static class g extends a1.a {
        public static final Parcelable.Creator<g> CREATOR = new a();

        /* renamed from: c  reason: collision with root package name */
        int f5137c;

        /* renamed from: d  reason: collision with root package name */
        int f5138d;

        /* renamed from: e  reason: collision with root package name */
        int f5139e;

        /* renamed from: f  reason: collision with root package name */
        int f5140f;

        /* renamed from: g  reason: collision with root package name */
        int f5141g;

        /* loaded from: classes.dex */
        class a implements Parcelable.ClassLoaderCreator<g> {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a */
            public g createFromParcel(Parcel parcel) {
                return new g(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* renamed from: b */
            public g createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new g(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: c */
            public g[] newArray(int i10) {
                return new g[i10];
            }
        }

        public g(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f5137c = 0;
            this.f5137c = parcel.readInt();
            this.f5138d = parcel.readInt();
            this.f5139e = parcel.readInt();
            this.f5140f = parcel.readInt();
            this.f5141g = parcel.readInt();
        }

        @Override // a1.a, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeInt(this.f5137c);
            parcel.writeInt(this.f5138d);
            parcel.writeInt(this.f5139e);
            parcel.writeInt(this.f5140f);
            parcel.writeInt(this.f5141g);
        }

        public g(Parcelable parcelable) {
            super(parcelable);
            this.f5137c = 0;
        }
    }

    /* loaded from: classes.dex */
    public static abstract class h implements e {
        @Override // androidx.drawerlayout.widget.DrawerLayout.e
        public void a(View view) {
        }

        @Override // androidx.drawerlayout.widget.DrawerLayout.e
        public void b(View view) {
        }

        @Override // androidx.drawerlayout.widget.DrawerLayout.e
        public void c(View view, float f10) {
        }
    }
}
