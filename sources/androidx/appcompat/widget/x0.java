package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.database.DataSetObserver;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Handler;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.PopupWindow;
import androidx.appcompat.R$attr;
import androidx.appcompat.R$styleable;
import java.lang.reflect.Method;
/* compiled from: ListPopupWindow.java */
/* loaded from: classes.dex */
public class x0 implements androidx.appcompat.view.menu.p {
    private static Method G;
    private static Method H;
    private Runnable A;
    final Handler B;
    private final Rect C;
    private Rect D;
    private boolean E;
    PopupWindow F;

    /* renamed from: a  reason: collision with root package name */
    private Context f1793a;

    /* renamed from: b  reason: collision with root package name */
    private ListAdapter f1794b;

    /* renamed from: c  reason: collision with root package name */
    s0 f1795c;

    /* renamed from: d  reason: collision with root package name */
    private int f1796d;

    /* renamed from: e  reason: collision with root package name */
    private int f1797e;

    /* renamed from: f  reason: collision with root package name */
    private int f1798f;

    /* renamed from: g  reason: collision with root package name */
    private int f1799g;

    /* renamed from: h  reason: collision with root package name */
    private int f1800h;

    /* renamed from: i  reason: collision with root package name */
    private boolean f1801i;

    /* renamed from: j  reason: collision with root package name */
    private boolean f1802j;

    /* renamed from: k  reason: collision with root package name */
    private boolean f1803k;

    /* renamed from: l  reason: collision with root package name */
    private int f1804l;

    /* renamed from: m  reason: collision with root package name */
    private boolean f1805m;

    /* renamed from: n  reason: collision with root package name */
    private boolean f1806n;

    /* renamed from: o  reason: collision with root package name */
    int f1807o;

    /* renamed from: p  reason: collision with root package name */
    private View f1808p;

    /* renamed from: q  reason: collision with root package name */
    private int f1809q;

    /* renamed from: r  reason: collision with root package name */
    private DataSetObserver f1810r;

    /* renamed from: s  reason: collision with root package name */
    private View f1811s;

    /* renamed from: t  reason: collision with root package name */
    private Drawable f1812t;

    /* renamed from: u  reason: collision with root package name */
    private AdapterView.OnItemClickListener f1813u;

    /* renamed from: v  reason: collision with root package name */
    private AdapterView.OnItemSelectedListener f1814v;

    /* renamed from: w  reason: collision with root package name */
    final i f1815w;

    /* renamed from: x  reason: collision with root package name */
    private final h f1816x;

    /* renamed from: y  reason: collision with root package name */
    private final g f1817y;

    /* renamed from: z  reason: collision with root package name */
    private final e f1818z;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ListPopupWindow.java */
    /* loaded from: classes.dex */
    public class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            View t10 = x0.this.t();
            if (t10 != null && t10.getWindowToken() != null) {
                x0.this.a();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ListPopupWindow.java */
    /* loaded from: classes.dex */
    public static class c {
        static int a(PopupWindow popupWindow, View view, int i10, boolean z10) {
            return popupWindow.getMaxAvailableHeight(view, i10, z10);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ListPopupWindow.java */
    /* loaded from: classes.dex */
    public static class d {
        static void a(PopupWindow popupWindow, Rect rect) {
            popupWindow.setEpicenterBounds(rect);
        }

        static void b(PopupWindow popupWindow, boolean z10) {
            popupWindow.setIsClippedToScreen(z10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ListPopupWindow.java */
    /* loaded from: classes.dex */
    public class e implements Runnable {
        e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            x0.this.r();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ListPopupWindow.java */
    /* loaded from: classes.dex */
    public class f extends DataSetObserver {
        f() {
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            if (x0.this.b()) {
                x0.this.a();
            }
        }

        @Override // android.database.DataSetObserver
        public void onInvalidated() {
            x0.this.dismiss();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ListPopupWindow.java */
    /* loaded from: classes.dex */
    public class h implements View.OnTouchListener {
        h() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            PopupWindow popupWindow;
            int action = motionEvent.getAction();
            int x10 = (int) motionEvent.getX();
            int y10 = (int) motionEvent.getY();
            if (action == 0 && (popupWindow = x0.this.F) != null && popupWindow.isShowing() && x10 >= 0 && x10 < x0.this.F.getWidth() && y10 >= 0 && y10 < x0.this.F.getHeight()) {
                x0 x0Var = x0.this;
                x0Var.B.postDelayed(x0Var.f1815w, 250L);
                return false;
            } else if (action == 1) {
                x0 x0Var2 = x0.this;
                x0Var2.B.removeCallbacks(x0Var2.f1815w);
                return false;
            } else {
                return false;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ListPopupWindow.java */
    /* loaded from: classes.dex */
    public class i implements Runnable {
        i() {
        }

        @Override // java.lang.Runnable
        public void run() {
            s0 s0Var = x0.this.f1795c;
            if (s0Var != null && androidx.core.view.g1.S(s0Var) && x0.this.f1795c.getCount() > x0.this.f1795c.getChildCount()) {
                int childCount = x0.this.f1795c.getChildCount();
                x0 x0Var = x0.this;
                if (childCount <= x0Var.f1807o) {
                    x0Var.F.setInputMethodMode(2);
                    x0.this.a();
                }
            }
        }
    }

    static {
        if (Build.VERSION.SDK_INT <= 28) {
            try {
                G = PopupWindow.class.getDeclaredMethod("setClipToScreenEnabled", Boolean.TYPE);
            } catch (NoSuchMethodException unused) {
                Log.i("ListPopupWindow", "Could not find method setClipToScreenEnabled() on PopupWindow. Oh well.");
            }
            try {
                H = PopupWindow.class.getDeclaredMethod("setEpicenterBounds", Rect.class);
            } catch (NoSuchMethodException unused2) {
                Log.i("ListPopupWindow", "Could not find method setEpicenterBounds(Rect) on PopupWindow. Oh well.");
            }
        }
    }

    public x0(Context context) {
        this(context, null, R$attr.listPopupWindowStyle);
    }

    private void C() {
        View view = this.f1808p;
        if (view != null) {
            ViewParent parent = view.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(this.f1808p);
            }
        }
    }

    private void O(boolean z10) {
        if (Build.VERSION.SDK_INT <= 28) {
            Method method = G;
            if (method != null) {
                try {
                    method.invoke(this.F, Boolean.valueOf(z10));
                    return;
                } catch (Exception unused) {
                    Log.i("ListPopupWindow", "Could not call setClipToScreenEnabled() on PopupWindow. Oh well.");
                    return;
                }
            }
            return;
        }
        d.b(this.F, z10);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private int q() {
        int i10;
        int i11;
        int makeMeasureSpec;
        int i12;
        boolean z10 = true;
        if (this.f1795c == null) {
            Context context = this.f1793a;
            this.A = new a();
            s0 s10 = s(context, !this.E);
            this.f1795c = s10;
            Drawable drawable = this.f1812t;
            if (drawable != null) {
                s10.setSelector(drawable);
            }
            this.f1795c.setAdapter(this.f1794b);
            this.f1795c.setOnItemClickListener(this.f1813u);
            this.f1795c.setFocusable(true);
            this.f1795c.setFocusableInTouchMode(true);
            this.f1795c.setOnItemSelectedListener(new b());
            this.f1795c.setOnScrollListener(this.f1817y);
            AdapterView.OnItemSelectedListener onItemSelectedListener = this.f1814v;
            if (onItemSelectedListener != null) {
                this.f1795c.setOnItemSelectedListener(onItemSelectedListener);
            }
            s0 s0Var = this.f1795c;
            View view = this.f1808p;
            if (view != null) {
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(1);
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, 0, 1.0f);
                int i13 = this.f1809q;
                if (i13 != 0) {
                    if (i13 != 1) {
                        Log.e("ListPopupWindow", "Invalid hint position " + this.f1809q);
                    } else {
                        linearLayout.addView(s0Var, layoutParams);
                        linearLayout.addView(view);
                    }
                } else {
                    linearLayout.addView(view);
                    linearLayout.addView(s0Var, layoutParams);
                }
                int i14 = this.f1797e;
                if (i14 >= 0) {
                    i12 = Integer.MIN_VALUE;
                } else {
                    i14 = 0;
                    i12 = 0;
                }
                view.measure(View.MeasureSpec.makeMeasureSpec(i14, i12), 0);
                LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) view.getLayoutParams();
                i10 = view.getMeasuredHeight() + layoutParams2.topMargin + layoutParams2.bottomMargin;
                s0Var = linearLayout;
            } else {
                i10 = 0;
            }
            this.F.setContentView(s0Var);
        } else {
            ViewGroup viewGroup = (ViewGroup) this.F.getContentView();
            View view2 = this.f1808p;
            if (view2 != null) {
                LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) view2.getLayoutParams();
                i10 = view2.getMeasuredHeight() + layoutParams3.topMargin + layoutParams3.bottomMargin;
            } else {
                i10 = 0;
            }
        }
        Drawable background = this.F.getBackground();
        if (background != null) {
            background.getPadding(this.C);
            Rect rect = this.C;
            int i15 = rect.top;
            i11 = rect.bottom + i15;
            if (!this.f1801i) {
                this.f1799g = -i15;
            }
        } else {
            this.C.setEmpty();
            i11 = 0;
        }
        if (this.F.getInputMethodMode() != 2) {
            z10 = false;
        }
        int u10 = u(t(), this.f1799g, z10);
        if (!this.f1805m && this.f1796d != -1) {
            int i16 = this.f1797e;
            if (i16 != -2) {
                if (i16 != -1) {
                    makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i16, 1073741824);
                } else {
                    int i17 = this.f1793a.getResources().getDisplayMetrics().widthPixels;
                    Rect rect2 = this.C;
                    makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i17 - (rect2.left + rect2.right), 1073741824);
                }
            } else {
                int i18 = this.f1793a.getResources().getDisplayMetrics().widthPixels;
                Rect rect3 = this.C;
                makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i18 - (rect3.left + rect3.right), Integer.MIN_VALUE);
            }
            int d10 = this.f1795c.d(makeMeasureSpec, 0, -1, u10 - i10, -1);
            if (d10 > 0) {
                i10 += i11 + this.f1795c.getPaddingTop() + this.f1795c.getPaddingBottom();
            }
            return d10 + i10;
        }
        return u10 + i11;
    }

    private int u(View view, int i10, boolean z10) {
        return c.a(this.F, view, i10, z10);
    }

    public boolean A() {
        if (this.F.getInputMethodMode() == 2) {
            return true;
        }
        return false;
    }

    public boolean B() {
        return this.E;
    }

    public void D(View view) {
        this.f1811s = view;
    }

    public void E(int i10) {
        this.F.setAnimationStyle(i10);
    }

    public void F(int i10) {
        Drawable background = this.F.getBackground();
        if (background != null) {
            background.getPadding(this.C);
            Rect rect = this.C;
            this.f1797e = rect.left + rect.right + i10;
            return;
        }
        R(i10);
    }

    public void G(int i10) {
        this.f1804l = i10;
    }

    public void H(Rect rect) {
        Rect rect2;
        if (rect != null) {
            rect2 = new Rect(rect);
        } else {
            rect2 = null;
        }
        this.D = rect2;
    }

    public void I(int i10) {
        this.F.setInputMethodMode(i10);
    }

    public void J(boolean z10) {
        this.E = z10;
        this.F.setFocusable(z10);
    }

    public void K(PopupWindow.OnDismissListener onDismissListener) {
        this.F.setOnDismissListener(onDismissListener);
    }

    public void L(AdapterView.OnItemClickListener onItemClickListener) {
        this.f1813u = onItemClickListener;
    }

    public void M(AdapterView.OnItemSelectedListener onItemSelectedListener) {
        this.f1814v = onItemSelectedListener;
    }

    public void N(boolean z10) {
        this.f1803k = true;
        this.f1802j = z10;
    }

    public void P(int i10) {
        this.f1809q = i10;
    }

    public void Q(int i10) {
        s0 s0Var = this.f1795c;
        if (b() && s0Var != null) {
            s0Var.setListSelectionHidden(false);
            s0Var.setSelection(i10);
            if (s0Var.getChoiceMode() != 0) {
                s0Var.setItemChecked(i10, true);
            }
        }
    }

    public void R(int i10) {
        this.f1797e = i10;
    }

    @Override // androidx.appcompat.view.menu.p
    public void a() {
        boolean z10;
        int i10;
        int i11;
        int i12;
        int i13;
        int q10 = q();
        boolean A = A();
        androidx.core.widget.l.b(this.F, this.f1800h);
        boolean z11 = true;
        if (this.F.isShowing()) {
            if (!androidx.core.view.g1.S(t())) {
                return;
            }
            int i14 = this.f1797e;
            if (i14 == -1) {
                i14 = -1;
            } else if (i14 == -2) {
                i14 = t().getWidth();
            }
            int i15 = this.f1796d;
            if (i15 == -1) {
                if (!A) {
                    q10 = -1;
                }
                if (A) {
                    PopupWindow popupWindow = this.F;
                    if (this.f1797e == -1) {
                        i13 = -1;
                    } else {
                        i13 = 0;
                    }
                    popupWindow.setWidth(i13);
                    this.F.setHeight(0);
                } else {
                    PopupWindow popupWindow2 = this.F;
                    if (this.f1797e == -1) {
                        i12 = -1;
                    } else {
                        i12 = 0;
                    }
                    popupWindow2.setWidth(i12);
                    this.F.setHeight(-1);
                }
            } else if (i15 != -2) {
                q10 = i15;
            }
            PopupWindow popupWindow3 = this.F;
            if (this.f1806n || this.f1805m) {
                z11 = false;
            }
            popupWindow3.setOutsideTouchable(z11);
            PopupWindow popupWindow4 = this.F;
            View t10 = t();
            int i16 = this.f1798f;
            int i17 = this.f1799g;
            if (i14 < 0) {
                i10 = -1;
            } else {
                i10 = i14;
            }
            if (q10 < 0) {
                i11 = -1;
            } else {
                i11 = q10;
            }
            popupWindow4.update(t10, i16, i17, i10, i11);
            return;
        }
        int i18 = this.f1797e;
        if (i18 == -1) {
            i18 = -1;
        } else if (i18 == -2) {
            i18 = t().getWidth();
        }
        int i19 = this.f1796d;
        if (i19 == -1) {
            q10 = -1;
        } else if (i19 != -2) {
            q10 = i19;
        }
        this.F.setWidth(i18);
        this.F.setHeight(q10);
        O(true);
        PopupWindow popupWindow5 = this.F;
        if (!this.f1806n && !this.f1805m) {
            z10 = true;
        } else {
            z10 = false;
        }
        popupWindow5.setOutsideTouchable(z10);
        this.F.setTouchInterceptor(this.f1816x);
        if (this.f1803k) {
            androidx.core.widget.l.a(this.F, this.f1802j);
        }
        if (Build.VERSION.SDK_INT <= 28) {
            Method method = H;
            if (method != null) {
                try {
                    method.invoke(this.F, this.D);
                } catch (Exception e10) {
                    Log.e("ListPopupWindow", "Could not invoke setEpicenterBounds on PopupWindow", e10);
                }
            }
        } else {
            d.a(this.F, this.D);
        }
        androidx.core.widget.l.c(this.F, t(), this.f1798f, this.f1799g, this.f1804l);
        this.f1795c.setSelection(-1);
        if (!this.E || this.f1795c.isInTouchMode()) {
            r();
        }
        if (!this.E) {
            this.B.post(this.f1818z);
        }
    }

    @Override // androidx.appcompat.view.menu.p
    public boolean b() {
        return this.F.isShowing();
    }

    public void c(Drawable drawable) {
        this.F.setBackgroundDrawable(drawable);
    }

    public int d() {
        return this.f1798f;
    }

    @Override // androidx.appcompat.view.menu.p
    public void dismiss() {
        this.F.dismiss();
        C();
        this.F.setContentView(null);
        this.f1795c = null;
        this.B.removeCallbacks(this.f1815w);
    }

    public void f(int i10) {
        this.f1798f = i10;
    }

    public Drawable h() {
        return this.F.getBackground();
    }

    public void j(int i10) {
        this.f1799g = i10;
        this.f1801i = true;
    }

    public int m() {
        if (!this.f1801i) {
            return 0;
        }
        return this.f1799g;
    }

    public void n(ListAdapter listAdapter) {
        DataSetObserver dataSetObserver = this.f1810r;
        if (dataSetObserver == null) {
            this.f1810r = new f();
        } else {
            ListAdapter listAdapter2 = this.f1794b;
            if (listAdapter2 != null) {
                listAdapter2.unregisterDataSetObserver(dataSetObserver);
            }
        }
        this.f1794b = listAdapter;
        if (listAdapter != null) {
            listAdapter.registerDataSetObserver(this.f1810r);
        }
        s0 s0Var = this.f1795c;
        if (s0Var != null) {
            s0Var.setAdapter(this.f1794b);
        }
    }

    @Override // androidx.appcompat.view.menu.p
    public ListView p() {
        return this.f1795c;
    }

    public void r() {
        s0 s0Var = this.f1795c;
        if (s0Var != null) {
            s0Var.setListSelectionHidden(true);
            s0Var.requestLayout();
        }
    }

    s0 s(Context context, boolean z10) {
        return new s0(context, z10);
    }

    public View t() {
        return this.f1811s;
    }

    public Object v() {
        if (!b()) {
            return null;
        }
        return this.f1795c.getSelectedItem();
    }

    public long w() {
        if (!b()) {
            return Long.MIN_VALUE;
        }
        return this.f1795c.getSelectedItemId();
    }

    public int x() {
        if (!b()) {
            return -1;
        }
        return this.f1795c.getSelectedItemPosition();
    }

    public View y() {
        if (!b()) {
            return null;
        }
        return this.f1795c.getSelectedView();
    }

    public int z() {
        return this.f1797e;
    }

    public x0(Context context, AttributeSet attributeSet, int i10) {
        this(context, attributeSet, i10, 0);
    }

    public x0(Context context, AttributeSet attributeSet, int i10, int i11) {
        this.f1796d = -2;
        this.f1797e = -2;
        this.f1800h = 1002;
        this.f1804l = 0;
        this.f1805m = false;
        this.f1806n = false;
        this.f1807o = Integer.MAX_VALUE;
        this.f1809q = 0;
        this.f1815w = new i();
        this.f1816x = new h();
        this.f1817y = new g();
        this.f1818z = new e();
        this.C = new Rect();
        this.f1793a = context;
        this.B = new Handler(context.getMainLooper());
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.ListPopupWindow, i10, i11);
        this.f1798f = obtainStyledAttributes.getDimensionPixelOffset(R$styleable.ListPopupWindow_android_dropDownHorizontalOffset, 0);
        int dimensionPixelOffset = obtainStyledAttributes.getDimensionPixelOffset(R$styleable.ListPopupWindow_android_dropDownVerticalOffset, 0);
        this.f1799g = dimensionPixelOffset;
        if (dimensionPixelOffset != 0) {
            this.f1801i = true;
        }
        obtainStyledAttributes.recycle();
        r rVar = new r(context, attributeSet, i10, i11);
        this.F = rVar;
        rVar.setInputMethodMode(1);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ListPopupWindow.java */
    /* loaded from: classes.dex */
    public class b implements AdapterView.OnItemSelectedListener {
        b() {
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onItemSelected(AdapterView<?> adapterView, View view, int i10, long j10) {
            s0 s0Var;
            if (i10 != -1 && (s0Var = x0.this.f1795c) != null) {
                s0Var.setListSelectionHidden(false);
            }
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onNothingSelected(AdapterView<?> adapterView) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ListPopupWindow.java */
    /* loaded from: classes.dex */
    public class g implements AbsListView.OnScrollListener {
        g() {
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScrollStateChanged(AbsListView absListView, int i10) {
            if (i10 == 1 && !x0.this.A() && x0.this.F.getContentView() != null) {
                x0 x0Var = x0.this;
                x0Var.B.removeCallbacks(x0Var.f1815w);
                x0.this.f1815w.run();
            }
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScroll(AbsListView absListView, int i10, int i11, int i12) {
        }
    }
}
