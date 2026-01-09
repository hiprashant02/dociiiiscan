package androidx.viewpager2.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.Gravity;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.core.view.accessibility.b0;
import androidx.core.view.accessibility.y;
import androidx.core.view.g1;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.v;
import androidx.viewpager2.R$styleable;
import com.google.firebase.crashlytics.internal.metadata.UserMetadata;
/* loaded from: classes.dex */
public final class ViewPager2 extends ViewGroup {

    /* renamed from: u  reason: collision with root package name */
    static boolean f6864u = true;

    /* renamed from: a  reason: collision with root package name */
    private final Rect f6865a;

    /* renamed from: b  reason: collision with root package name */
    private final Rect f6866b;

    /* renamed from: c  reason: collision with root package name */
    private androidx.viewpager2.widget.b f6867c;

    /* renamed from: d  reason: collision with root package name */
    int f6868d;

    /* renamed from: e  reason: collision with root package name */
    boolean f6869e;

    /* renamed from: f  reason: collision with root package name */
    private RecyclerView.i f6870f;

    /* renamed from: g  reason: collision with root package name */
    private LinearLayoutManager f6871g;

    /* renamed from: h  reason: collision with root package name */
    private int f6872h;

    /* renamed from: i  reason: collision with root package name */
    private Parcelable f6873i;

    /* renamed from: j  reason: collision with root package name */
    RecyclerView f6874j;

    /* renamed from: k  reason: collision with root package name */
    private v f6875k;

    /* renamed from: l  reason: collision with root package name */
    androidx.viewpager2.widget.e f6876l;

    /* renamed from: m  reason: collision with root package name */
    private androidx.viewpager2.widget.b f6877m;

    /* renamed from: n  reason: collision with root package name */
    private androidx.viewpager2.widget.c f6878n;

    /* renamed from: o  reason: collision with root package name */
    private androidx.viewpager2.widget.d f6879o;

    /* renamed from: p  reason: collision with root package name */
    private RecyclerView.l f6880p;

    /* renamed from: q  reason: collision with root package name */
    private boolean f6881q;

    /* renamed from: r  reason: collision with root package name */
    private boolean f6882r;

    /* renamed from: s  reason: collision with root package name */
    private int f6883s;

    /* renamed from: t  reason: collision with root package name */
    e f6884t;

    /* loaded from: classes.dex */
    class a extends g {
        a() {
            super(null);
        }

        @Override // androidx.viewpager2.widget.ViewPager2.g, androidx.recyclerview.widget.RecyclerView.i
        public void a() {
            ViewPager2 viewPager2 = ViewPager2.this;
            viewPager2.f6869e = true;
            viewPager2.f6876l.l();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class b extends i {
        b() {
        }

        @Override // androidx.viewpager2.widget.ViewPager2.i
        public void onPageScrollStateChanged(int i10) {
            if (i10 == 0) {
                ViewPager2.this.o();
            }
        }

        @Override // androidx.viewpager2.widget.ViewPager2.i
        public void onPageSelected(int i10) {
            ViewPager2 viewPager2 = ViewPager2.this;
            if (viewPager2.f6868d != i10) {
                viewPager2.f6868d = i10;
                viewPager2.f6884t.q();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class c extends i {
        c() {
        }

        @Override // androidx.viewpager2.widget.ViewPager2.i
        public void onPageSelected(int i10) {
            ViewPager2.this.clearFocus();
            if (ViewPager2.this.hasFocus()) {
                ViewPager2.this.f6874j.requestFocus(2);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public abstract class e {
        private e() {
        }

        boolean a() {
            return false;
        }

        boolean b(int i10) {
            return false;
        }

        boolean c(int i10, Bundle bundle) {
            return false;
        }

        boolean d() {
            return false;
        }

        String g() {
            throw new IllegalStateException("Not implemented.");
        }

        boolean k(int i10) {
            throw new IllegalStateException("Not implemented.");
        }

        boolean l(int i10, Bundle bundle) {
            throw new IllegalStateException("Not implemented.");
        }

        CharSequence n() {
            throw new IllegalStateException("Not implemented.");
        }

        /* synthetic */ e(ViewPager2 viewPager2, a aVar) {
            this();
        }

        void m() {
        }

        void p() {
        }

        void q() {
        }

        void r() {
        }

        void s() {
        }

        void e(RecyclerView.Adapter<?> adapter) {
        }

        void f(RecyclerView.Adapter<?> adapter) {
        }

        void i(AccessibilityNodeInfo accessibilityNodeInfo) {
        }

        void j(y yVar) {
        }

        void o(AccessibilityEvent accessibilityEvent) {
        }

        void h(androidx.viewpager2.widget.b bVar, RecyclerView recyclerView) {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class f extends e {
        f() {
            super(ViewPager2.this, null);
        }

        @Override // androidx.viewpager2.widget.ViewPager2.e
        public boolean b(int i10) {
            if ((i10 == 8192 || i10 == 4096) && !ViewPager2.this.e()) {
                return true;
            }
            return false;
        }

        @Override // androidx.viewpager2.widget.ViewPager2.e
        public boolean d() {
            return true;
        }

        @Override // androidx.viewpager2.widget.ViewPager2.e
        public void j(y yVar) {
            if (!ViewPager2.this.e()) {
                yVar.T(y.a.f4828r);
                yVar.T(y.a.f4827q);
                yVar.v0(false);
            }
        }

        @Override // androidx.viewpager2.widget.ViewPager2.e
        public boolean k(int i10) {
            if (b(i10)) {
                return false;
            }
            throw new IllegalStateException();
        }

        @Override // androidx.viewpager2.widget.ViewPager2.e
        public CharSequence n() {
            if (d()) {
                return "androidx.viewpager.widget.ViewPager";
            }
            throw new IllegalStateException();
        }
    }

    /* loaded from: classes.dex */
    private static abstract class g extends RecyclerView.i {
        private g() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.i
        public abstract void a();

        @Override // androidx.recyclerview.widget.RecyclerView.i
        public final void b(int i10, int i11) {
            a();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.i
        public final void c(int i10, int i11, Object obj) {
            a();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.i
        public final void d(int i10, int i11) {
            a();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.i
        public final void e(int i10, int i11, int i12) {
            a();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.i
        public final void f(int i10, int i11) {
            a();
        }

        /* synthetic */ g(a aVar) {
            this();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public class h extends LinearLayoutManager {
        h(Context context) {
            super(context);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.o
        public boolean B1(RecyclerView recyclerView, View view, Rect rect, boolean z10, boolean z11) {
            return false;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.o
        public void V0(RecyclerView.v vVar, RecyclerView.a0 a0Var, y yVar) {
            super.V0(vVar, a0Var, yVar);
            ViewPager2.this.f6884t.j(yVar);
        }

        @Override // androidx.recyclerview.widget.LinearLayoutManager
        protected void V1(RecyclerView.a0 a0Var, int[] iArr) {
            int offscreenPageLimit = ViewPager2.this.getOffscreenPageLimit();
            if (offscreenPageLimit == -1) {
                super.V1(a0Var, iArr);
                return;
            }
            int pageSize = ViewPager2.this.getPageSize() * offscreenPageLimit;
            iArr[0] = pageSize;
            iArr[1] = pageSize;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.o
        public boolean p1(RecyclerView.v vVar, RecyclerView.a0 a0Var, int i10, Bundle bundle) {
            if (ViewPager2.this.f6884t.b(i10)) {
                return ViewPager2.this.f6884t.k(i10);
            }
            return super.p1(vVar, a0Var, i10, bundle);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class j extends e {

        /* renamed from: b  reason: collision with root package name */
        private final b0 f6891b;

        /* renamed from: c  reason: collision with root package name */
        private final b0 f6892c;

        /* renamed from: d  reason: collision with root package name */
        private RecyclerView.i f6893d;

        /* loaded from: classes.dex */
        class a implements b0 {
            a() {
            }

            @Override // androidx.core.view.accessibility.b0
            public boolean a(View view, b0.a aVar) {
                j.this.v(((ViewPager2) view).getCurrentItem() + 1);
                return true;
            }
        }

        /* loaded from: classes.dex */
        class b implements b0 {
            b() {
            }

            @Override // androidx.core.view.accessibility.b0
            public boolean a(View view, b0.a aVar) {
                j.this.v(((ViewPager2) view).getCurrentItem() - 1);
                return true;
            }
        }

        /* loaded from: classes.dex */
        class c extends g {
            c() {
                super(null);
            }

            @Override // androidx.viewpager2.widget.ViewPager2.g, androidx.recyclerview.widget.RecyclerView.i
            public void a() {
                j.this.w();
            }
        }

        j() {
            super(ViewPager2.this, null);
            this.f6891b = new a();
            this.f6892c = new b();
        }

        private void t(AccessibilityNodeInfo accessibilityNodeInfo) {
            int i10;
            int i11;
            if (ViewPager2.this.getAdapter() != null) {
                if (ViewPager2.this.getOrientation() == 1) {
                    i10 = ViewPager2.this.getAdapter().getItemCount();
                    i11 = 0;
                } else {
                    i11 = ViewPager2.this.getAdapter().getItemCount();
                    i10 = 0;
                }
            } else {
                i10 = 0;
                i11 = 0;
            }
            y.F0(accessibilityNodeInfo).d0(y.b.a(i10, i11, false, 0));
        }

        private void u(AccessibilityNodeInfo accessibilityNodeInfo) {
            int itemCount;
            RecyclerView.Adapter adapter = ViewPager2.this.getAdapter();
            if (adapter != null && (itemCount = adapter.getItemCount()) != 0 && ViewPager2.this.e()) {
                if (ViewPager2.this.f6868d > 0) {
                    accessibilityNodeInfo.addAction(UserMetadata.MAX_INTERNAL_KEY_SIZE);
                }
                if (ViewPager2.this.f6868d < itemCount - 1) {
                    accessibilityNodeInfo.addAction(4096);
                }
                accessibilityNodeInfo.setScrollable(true);
            }
        }

        @Override // androidx.viewpager2.widget.ViewPager2.e
        public boolean a() {
            return true;
        }

        @Override // androidx.viewpager2.widget.ViewPager2.e
        public boolean c(int i10, Bundle bundle) {
            if (i10 != 8192 && i10 != 4096) {
                return false;
            }
            return true;
        }

        @Override // androidx.viewpager2.widget.ViewPager2.e
        public void e(RecyclerView.Adapter<?> adapter) {
            w();
            if (adapter != null) {
                adapter.registerAdapterDataObserver(this.f6893d);
            }
        }

        @Override // androidx.viewpager2.widget.ViewPager2.e
        public void f(RecyclerView.Adapter<?> adapter) {
            if (adapter != null) {
                adapter.unregisterAdapterDataObserver(this.f6893d);
            }
        }

        @Override // androidx.viewpager2.widget.ViewPager2.e
        public String g() {
            if (a()) {
                return "androidx.viewpager.widget.ViewPager";
            }
            throw new IllegalStateException();
        }

        @Override // androidx.viewpager2.widget.ViewPager2.e
        public void h(androidx.viewpager2.widget.b bVar, RecyclerView recyclerView) {
            g1.A0(recyclerView, 2);
            this.f6893d = new c();
            if (g1.z(ViewPager2.this) == 0) {
                g1.A0(ViewPager2.this, 1);
            }
        }

        @Override // androidx.viewpager2.widget.ViewPager2.e
        public void i(AccessibilityNodeInfo accessibilityNodeInfo) {
            t(accessibilityNodeInfo);
            u(accessibilityNodeInfo);
        }

        @Override // androidx.viewpager2.widget.ViewPager2.e
        public boolean l(int i10, Bundle bundle) {
            int currentItem;
            if (c(i10, bundle)) {
                if (i10 == 8192) {
                    currentItem = ViewPager2.this.getCurrentItem() - 1;
                } else {
                    currentItem = ViewPager2.this.getCurrentItem() + 1;
                }
                v(currentItem);
                return true;
            }
            throw new IllegalStateException();
        }

        @Override // androidx.viewpager2.widget.ViewPager2.e
        public void m() {
            w();
        }

        @Override // androidx.viewpager2.widget.ViewPager2.e
        public void o(AccessibilityEvent accessibilityEvent) {
            accessibilityEvent.setSource(ViewPager2.this);
            accessibilityEvent.setClassName(g());
        }

        @Override // androidx.viewpager2.widget.ViewPager2.e
        public void p() {
            w();
        }

        @Override // androidx.viewpager2.widget.ViewPager2.e
        public void q() {
            w();
        }

        @Override // androidx.viewpager2.widget.ViewPager2.e
        public void r() {
            w();
        }

        @Override // androidx.viewpager2.widget.ViewPager2.e
        public void s() {
            w();
        }

        void v(int i10) {
            if (ViewPager2.this.e()) {
                ViewPager2.this.k(i10, true);
            }
        }

        void w() {
            int itemCount;
            int i10;
            ViewPager2 viewPager2 = ViewPager2.this;
            int i11 = 16908360;
            g1.j0(viewPager2, 16908360);
            g1.j0(viewPager2, 16908361);
            g1.j0(viewPager2, 16908358);
            g1.j0(viewPager2, 16908359);
            if (ViewPager2.this.getAdapter() == null || (itemCount = ViewPager2.this.getAdapter().getItemCount()) == 0 || !ViewPager2.this.e()) {
                return;
            }
            if (ViewPager2.this.getOrientation() == 0) {
                boolean d10 = ViewPager2.this.d();
                if (d10) {
                    i10 = 16908360;
                } else {
                    i10 = 16908361;
                }
                if (d10) {
                    i11 = 16908361;
                }
                if (ViewPager2.this.f6868d < itemCount - 1) {
                    g1.l0(viewPager2, new y.a(i10, null), null, this.f6891b);
                }
                if (ViewPager2.this.f6868d > 0) {
                    g1.l0(viewPager2, new y.a(i11, null), null, this.f6892c);
                    return;
                }
                return;
            }
            if (ViewPager2.this.f6868d < itemCount - 1) {
                g1.l0(viewPager2, new y.a(16908359, null), null, this.f6891b);
            }
            if (ViewPager2.this.f6868d > 0) {
                g1.l0(viewPager2, new y.a(16908358, null), null, this.f6892c);
            }
        }
    }

    /* loaded from: classes.dex */
    public interface k {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public class l extends v {
        l() {
        }

        @Override // androidx.recyclerview.widget.v, androidx.recyclerview.widget.z
        public View h(RecyclerView.o oVar) {
            if (ViewPager2.this.c()) {
                return null;
            }
            return super.h(oVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public class m extends RecyclerView {
        m(Context context) {
            super(context);
        }

        @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
        public CharSequence getAccessibilityClassName() {
            if (ViewPager2.this.f6884t.d()) {
                return ViewPager2.this.f6884t.n();
            }
            return super.getAccessibilityClassName();
        }

        @Override // android.view.View
        public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
            super.onInitializeAccessibilityEvent(accessibilityEvent);
            accessibilityEvent.setFromIndex(ViewPager2.this.f6868d);
            accessibilityEvent.setToIndex(ViewPager2.this.f6868d);
            ViewPager2.this.f6884t.o(accessibilityEvent);
        }

        @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
        public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
            if (ViewPager2.this.e() && super.onInterceptTouchEvent(motionEvent)) {
                return true;
            }
            return false;
        }

        @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
        public boolean onTouchEvent(MotionEvent motionEvent) {
            if (ViewPager2.this.e() && super.onTouchEvent(motionEvent)) {
                return true;
            }
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class o implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        private final int f6902a;

        /* renamed from: b  reason: collision with root package name */
        private final RecyclerView f6903b;

        o(int i10, RecyclerView recyclerView) {
            this.f6902a = i10;
            this.f6903b = recyclerView;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f6903b.C1(this.f6902a);
        }
    }

    public ViewPager2(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f6865a = new Rect();
        this.f6866b = new Rect();
        this.f6867c = new androidx.viewpager2.widget.b(3);
        this.f6869e = false;
        this.f6870f = new a();
        this.f6872h = -1;
        this.f6880p = null;
        this.f6881q = false;
        this.f6882r = true;
        this.f6883s = -1;
        b(context, attributeSet);
    }

    private RecyclerView.q a() {
        return new d();
    }

    private void b(Context context, AttributeSet attributeSet) {
        e fVar;
        if (f6864u) {
            fVar = new j();
        } else {
            fVar = new f();
        }
        this.f6884t = fVar;
        m mVar = new m(context);
        this.f6874j = mVar;
        mVar.setId(g1.k());
        this.f6874j.setDescendantFocusability(131072);
        h hVar = new h(context);
        this.f6871g = hVar;
        this.f6874j.setLayoutManager(hVar);
        this.f6874j.setScrollingTouchSlop(1);
        l(context, attributeSet);
        this.f6874j.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        this.f6874j.j(a());
        androidx.viewpager2.widget.e eVar = new androidx.viewpager2.widget.e(this);
        this.f6876l = eVar;
        this.f6878n = new androidx.viewpager2.widget.c(this, eVar, this.f6874j);
        l lVar = new l();
        this.f6875k = lVar;
        lVar.b(this.f6874j);
        this.f6874j.l(this.f6876l);
        androidx.viewpager2.widget.b bVar = new androidx.viewpager2.widget.b(3);
        this.f6877m = bVar;
        this.f6876l.o(bVar);
        b bVar2 = new b();
        c cVar = new c();
        this.f6877m.a(bVar2);
        this.f6877m.a(cVar);
        this.f6884t.h(this.f6877m, this.f6874j);
        this.f6877m.a(this.f6867c);
        androidx.viewpager2.widget.d dVar = new androidx.viewpager2.widget.d(this.f6871g);
        this.f6879o = dVar;
        this.f6877m.a(dVar);
        RecyclerView recyclerView = this.f6874j;
        attachViewToParent(recyclerView, 0, recyclerView.getLayoutParams());
    }

    private void f(RecyclerView.Adapter<?> adapter) {
        if (adapter != null) {
            adapter.registerAdapterDataObserver(this.f6870f);
        }
    }

    private void i() {
        RecyclerView.Adapter adapter;
        if (this.f6872h == -1 || (adapter = getAdapter()) == null) {
            return;
        }
        Parcelable parcelable = this.f6873i;
        if (parcelable != null) {
            if (adapter instanceof androidx.viewpager2.adapter.b) {
                ((androidx.viewpager2.adapter.b) adapter).restoreState(parcelable);
            }
            this.f6873i = null;
        }
        int max = Math.max(0, Math.min(this.f6872h, adapter.getItemCount() - 1));
        this.f6868d = max;
        this.f6872h = -1;
        this.f6874j.t1(max);
        this.f6884t.m();
    }

    private void l(Context context, AttributeSet attributeSet) {
        int[] iArr = R$styleable.ViewPager2;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr);
        if (Build.VERSION.SDK_INT >= 29) {
            saveAttributeDataForStyleable(context, iArr, attributeSet, obtainStyledAttributes, 0, 0);
        }
        try {
            setOrientation(obtainStyledAttributes.getInt(R$styleable.ViewPager2_android_orientation, 0));
        } finally {
            obtainStyledAttributes.recycle();
        }
    }

    private void m(RecyclerView.Adapter<?> adapter) {
        if (adapter != null) {
            adapter.unregisterAdapterDataObserver(this.f6870f);
        }
    }

    public boolean c() {
        return this.f6878n.a();
    }

    @Override // android.view.View
    public boolean canScrollHorizontally(int i10) {
        return this.f6874j.canScrollHorizontally(i10);
    }

    @Override // android.view.View
    public boolean canScrollVertically(int i10) {
        return this.f6874j.canScrollVertically(i10);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean d() {
        if (this.f6871g.k0() == 1) {
            return true;
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchRestoreInstanceState(SparseArray<Parcelable> sparseArray) {
        Parcelable parcelable = sparseArray.get(getId());
        if (parcelable instanceof n) {
            int i10 = ((n) parcelable).f6899a;
            sparseArray.put(this.f6874j.getId(), sparseArray.get(i10));
            sparseArray.remove(i10);
        }
        super.dispatchRestoreInstanceState(sparseArray);
        i();
    }

    public boolean e() {
        return this.f6882r;
    }

    public void g(i iVar) {
        this.f6867c.a(iVar);
    }

    @Override // android.view.ViewGroup, android.view.View
    public CharSequence getAccessibilityClassName() {
        if (this.f6884t.a()) {
            return this.f6884t.g();
        }
        return super.getAccessibilityClassName();
    }

    public RecyclerView.Adapter getAdapter() {
        return this.f6874j.getAdapter();
    }

    public int getCurrentItem() {
        return this.f6868d;
    }

    public int getItemDecorationCount() {
        return this.f6874j.getItemDecorationCount();
    }

    public int getOffscreenPageLimit() {
        return this.f6883s;
    }

    public int getOrientation() {
        return this.f6871g.w2();
    }

    int getPageSize() {
        int height;
        int paddingBottom;
        RecyclerView recyclerView = this.f6874j;
        if (getOrientation() == 0) {
            height = recyclerView.getWidth() - recyclerView.getPaddingLeft();
            paddingBottom = recyclerView.getPaddingRight();
        } else {
            height = recyclerView.getHeight() - recyclerView.getPaddingTop();
            paddingBottom = recyclerView.getPaddingBottom();
        }
        return height - paddingBottom;
    }

    public int getScrollState() {
        return this.f6876l.h();
    }

    public void h() {
        this.f6879o.a();
    }

    public void j(int i10, boolean z10) {
        if (!c()) {
            k(i10, z10);
            return;
        }
        throw new IllegalStateException("Cannot change current item when ViewPager2 is fake dragging");
    }

    void k(int i10, boolean z10) {
        int i11;
        RecyclerView.Adapter adapter = getAdapter();
        if (adapter == null) {
            if (this.f6872h != -1) {
                this.f6872h = Math.max(i10, 0);
            }
        } else if (adapter.getItemCount() <= 0) {
        } else {
            int min = Math.min(Math.max(i10, 0), adapter.getItemCount() - 1);
            if (min == this.f6868d && this.f6876l.j()) {
                return;
            }
            int i12 = this.f6868d;
            if (min == i12 && z10) {
                return;
            }
            double d10 = i12;
            this.f6868d = min;
            this.f6884t.q();
            if (!this.f6876l.j()) {
                d10 = this.f6876l.g();
            }
            this.f6876l.m(min, z10);
            if (!z10) {
                this.f6874j.t1(min);
                return;
            }
            double d11 = min;
            if (Math.abs(d11 - d10) > 3.0d) {
                RecyclerView recyclerView = this.f6874j;
                if (d11 > d10) {
                    i11 = min - 3;
                } else {
                    i11 = min + 3;
                }
                recyclerView.t1(i11);
                RecyclerView recyclerView2 = this.f6874j;
                recyclerView2.post(new o(min, recyclerView2));
                return;
            }
            this.f6874j.C1(min);
        }
    }

    public void n(i iVar) {
        this.f6867c.b(iVar);
    }

    void o() {
        v vVar = this.f6875k;
        if (vVar != null) {
            View h10 = vVar.h(this.f6871g);
            if (h10 == null) {
                return;
            }
            int o02 = this.f6871g.o0(h10);
            if (o02 != this.f6868d && getScrollState() == 0) {
                this.f6877m.onPageSelected(o02);
            }
            this.f6869e = false;
            return;
        }
        throw new IllegalStateException("Design assumption violated.");
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        this.f6884t.i(accessibilityNodeInfo);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        int measuredWidth = this.f6874j.getMeasuredWidth();
        int measuredHeight = this.f6874j.getMeasuredHeight();
        this.f6865a.left = getPaddingLeft();
        this.f6865a.right = (i12 - i10) - getPaddingRight();
        this.f6865a.top = getPaddingTop();
        this.f6865a.bottom = (i13 - i11) - getPaddingBottom();
        Gravity.apply(8388659, measuredWidth, measuredHeight, this.f6865a, this.f6866b);
        RecyclerView recyclerView = this.f6874j;
        Rect rect = this.f6866b;
        recyclerView.layout(rect.left, rect.top, rect.right, rect.bottom);
        if (this.f6869e) {
            o();
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i10, int i11) {
        measureChild(this.f6874j, i10, i11);
        int measuredWidth = this.f6874j.getMeasuredWidth();
        int measuredHeight = this.f6874j.getMeasuredHeight();
        int measuredState = this.f6874j.getMeasuredState();
        int paddingLeft = measuredWidth + getPaddingLeft() + getPaddingRight();
        int paddingTop = measuredHeight + getPaddingTop() + getPaddingBottom();
        setMeasuredDimension(View.resolveSizeAndState(Math.max(paddingLeft, getSuggestedMinimumWidth()), i10, measuredState), View.resolveSizeAndState(Math.max(paddingTop, getSuggestedMinimumHeight()), i11, measuredState << 16));
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof n)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        n nVar = (n) parcelable;
        super.onRestoreInstanceState(nVar.getSuperState());
        this.f6872h = nVar.f6900b;
        this.f6873i = nVar.f6901c;
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        n nVar = new n(super.onSaveInstanceState());
        nVar.f6899a = this.f6874j.getId();
        int i10 = this.f6872h;
        if (i10 == -1) {
            i10 = this.f6868d;
        }
        nVar.f6900b = i10;
        Parcelable parcelable = this.f6873i;
        if (parcelable != null) {
            nVar.f6901c = parcelable;
        } else {
            RecyclerView.Adapter adapter = this.f6874j.getAdapter();
            if (adapter instanceof androidx.viewpager2.adapter.b) {
                nVar.f6901c = ((androidx.viewpager2.adapter.b) adapter).saveState();
            }
        }
        return nVar;
    }

    @Override // android.view.ViewGroup
    public void onViewAdded(View view) {
        throw new IllegalStateException(ViewPager2.class.getSimpleName() + " does not support direct child views");
    }

    @Override // android.view.View
    public boolean performAccessibilityAction(int i10, Bundle bundle) {
        if (this.f6884t.c(i10, bundle)) {
            return this.f6884t.l(i10, bundle);
        }
        return super.performAccessibilityAction(i10, bundle);
    }

    public void setAdapter(RecyclerView.Adapter adapter) {
        RecyclerView.Adapter adapter2 = this.f6874j.getAdapter();
        this.f6884t.f(adapter2);
        m(adapter2);
        this.f6874j.setAdapter(adapter);
        this.f6868d = 0;
        i();
        this.f6884t.e(adapter);
        f(adapter);
    }

    public void setCurrentItem(int i10) {
        j(i10, true);
    }

    @Override // android.view.View
    public void setLayoutDirection(int i10) {
        super.setLayoutDirection(i10);
        this.f6884t.p();
    }

    public void setOffscreenPageLimit(int i10) {
        if (i10 < 1 && i10 != -1) {
            throw new IllegalArgumentException("Offscreen page limit must be OFFSCREEN_PAGE_LIMIT_DEFAULT or a number > 0");
        }
        this.f6883s = i10;
        this.f6874j.requestLayout();
    }

    public void setOrientation(int i10) {
        this.f6871g.L2(i10);
        this.f6884t.r();
    }

    public void setPageTransformer(k kVar) {
        if (kVar != null) {
            if (!this.f6881q) {
                this.f6880p = this.f6874j.getItemAnimator();
                this.f6881q = true;
            }
            this.f6874j.setItemAnimator(null);
        } else if (this.f6881q) {
            this.f6874j.setItemAnimator(this.f6880p);
            this.f6880p = null;
            this.f6881q = false;
        }
        this.f6879o.a();
        if (kVar == null) {
            return;
        }
        this.f6879o.b(kVar);
        h();
    }

    public void setUserInputEnabled(boolean z10) {
        this.f6882r = z10;
        this.f6884t.s();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class n extends View.BaseSavedState {
        public static final Parcelable.Creator<n> CREATOR = new a();

        /* renamed from: a  reason: collision with root package name */
        int f6899a;

        /* renamed from: b  reason: collision with root package name */
        int f6900b;

        /* renamed from: c  reason: collision with root package name */
        Parcelable f6901c;

        /* loaded from: classes.dex */
        static class a implements Parcelable.ClassLoaderCreator<n> {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a */
            public n createFromParcel(Parcel parcel) {
                return createFromParcel(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* renamed from: b */
            public n createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new n(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: c */
            public n[] newArray(int i10) {
                return new n[i10];
            }
        }

        n(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            a(parcel, classLoader);
        }

        private void a(Parcel parcel, ClassLoader classLoader) {
            this.f6899a = parcel.readInt();
            this.f6900b = parcel.readInt();
            this.f6901c = parcel.readParcelable(classLoader);
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeInt(this.f6899a);
            parcel.writeInt(this.f6900b);
            parcel.writeParcelable(this.f6901c, i10);
        }

        n(Parcelable parcelable) {
            super(parcelable);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class d implements RecyclerView.q {
        d() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.q
        public void d(View view) {
            RecyclerView.p pVar = (RecyclerView.p) view.getLayoutParams();
            if (((ViewGroup.MarginLayoutParams) pVar).width == -1 && ((ViewGroup.MarginLayoutParams) pVar).height == -1) {
                return;
            }
            throw new IllegalStateException("Pages must fill the whole ViewPager2 (use match_parent)");
        }

        @Override // androidx.recyclerview.widget.RecyclerView.q
        public void b(View view) {
        }
    }

    /* loaded from: classes.dex */
    public static abstract class i {
        public void onPageScrollStateChanged(int i10) {
        }

        public void onPageSelected(int i10) {
        }

        public void onPageScrolled(int i10, float f10, int i11) {
        }
    }
}
