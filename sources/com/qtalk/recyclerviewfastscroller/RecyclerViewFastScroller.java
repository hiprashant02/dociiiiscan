package com.qtalk.recyclerviewfastscroller;

import android.animation.Animator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.Keep;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import jk.p;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.r;
import kotlin.jvm.internal.s;
import sk.g0;
import sk.h0;
import sk.o1;
import sk.p0;
import sk.u0;
import xj.e0;
import xj.n;
import xj.o;
import xj.q;
import xj.t;
/* loaded from: classes3.dex */
public final class RecyclerViewFastScroller extends RelativeLayout {

    /* renamed from: y  reason: collision with root package name */
    public static final b f40618y = new b(null);

    /* renamed from: a  reason: collision with root package name */
    private int f40619a;

    /* renamed from: b  reason: collision with root package name */
    private boolean f40620b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f40621c;

    /* renamed from: d  reason: collision with root package name */
    public TextView f40622d;

    /* renamed from: e  reason: collision with root package name */
    private int f40623e;

    /* renamed from: f  reason: collision with root package name */
    private int f40624f;

    /* renamed from: g  reason: collision with root package name */
    private FastScrollDirection f40625g;

    /* renamed from: h  reason: collision with root package name */
    private int f40626h;

    /* renamed from: i  reason: collision with root package name */
    private int f40627i;

    /* renamed from: j  reason: collision with root package name */
    private int f40628j;

    /* renamed from: k  reason: collision with root package name */
    private PopupPosition f40629k;

    /* renamed from: l  reason: collision with root package name */
    private boolean f40630l;

    /* renamed from: m  reason: collision with root package name */
    private AppCompatImageView f40631m;

    /* renamed from: n  reason: collision with root package name */
    private LinearLayout f40632n;

    /* renamed from: o  reason: collision with root package name */
    private RecyclerView f40633o;

    /* renamed from: p  reason: collision with root package name */
    private Runnable f40634p;

    /* renamed from: q  reason: collision with root package name */
    private boolean f40635q;

    /* renamed from: r  reason: collision with root package name */
    private HandleStateListener f40636r;

    /* renamed from: s  reason: collision with root package name */
    private int f40637s;

    /* renamed from: t  reason: collision with root package name */
    private o1 f40638t;

    /* renamed from: u  reason: collision with root package name */
    private final TypedArray f40639u;

    /* renamed from: v  reason: collision with root package name */
    private final xj.j f40640v;

    /* renamed from: w  reason: collision with root package name */
    private final xj.j<d.a> f40641w;

    /* renamed from: x  reason: collision with root package name */
    private final l f40642x;

    /* loaded from: classes3.dex */
    public enum FastScrollDirection {
        HORIZONTAL(1),
        VERTICAL(0);
        
        public static final a Companion = new a(null);
        private final int value;

        /* loaded from: classes3.dex */
        public static final class a {
            private a() {
            }

            public /* synthetic */ a(kotlin.jvm.internal.j jVar) {
                this();
            }

            public final FastScrollDirection a(int i10) {
                FastScrollDirection[] values;
                for (FastScrollDirection fastScrollDirection : FastScrollDirection.values()) {
                    if (fastScrollDirection.getValue() == i10) {
                        return fastScrollDirection;
                    }
                }
                return c.f40650g.a();
            }
        }

        FastScrollDirection(int i10) {
            this.value = i10;
        }

        public final int getValue() {
            return this.value;
        }
    }

    @Keep
    /* loaded from: classes3.dex */
    public interface HandleStateListener {
        void onDragged(float f10, int i10);

        void onEngaged();

        void onReleased();
    }

    @Keep
    /* loaded from: classes3.dex */
    public interface OnPopupTextUpdate {
        CharSequence onChange(int i10);
    }

    @Keep
    /* loaded from: classes3.dex */
    public interface OnPopupViewUpdate {
        void onUpdate(int i10, TextView textView);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes3.dex */
    public enum PopupPosition {
        BEFORE_TRACK(0),
        AFTER_TRACK(1);
        
        public static final a Companion = new a(null);
        private final int value;

        /* loaded from: classes3.dex */
        public static final class a {
            private a() {
            }

            public /* synthetic */ a(kotlin.jvm.internal.j jVar) {
                this();
            }

            public final PopupPosition a(int i10) {
                PopupPosition[] values;
                for (PopupPosition popupPosition : PopupPosition.values()) {
                    if (popupPosition.getValue() == i10) {
                        return popupPosition;
                    }
                }
                return c.f40650g.e();
            }
        }

        PopupPosition(int i10) {
            this.value = i10;
        }

        public final int getValue() {
            return this.value;
        }
    }

    /* loaded from: classes3.dex */
    public static final class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            RecyclerViewFastScroller recyclerViewFastScroller = RecyclerViewFastScroller.this;
            recyclerViewFastScroller.x(recyclerViewFastScroller.getPopupTextView(), false);
        }
    }

    /* loaded from: classes3.dex */
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(kotlin.jvm.internal.j jVar) {
            this();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes3.dex */
    public static final class c {

        /* renamed from: a  reason: collision with root package name */
        private static final int f40644a;

        /* renamed from: b  reason: collision with root package name */
        private static final int f40645b;

        /* renamed from: c  reason: collision with root package name */
        private static final int f40646c;

        /* renamed from: d  reason: collision with root package name */
        private static final int f40647d;

        /* renamed from: e  reason: collision with root package name */
        private static final PopupPosition f40648e;

        /* renamed from: f  reason: collision with root package name */
        private static final FastScrollDirection f40649f;

        /* renamed from: g  reason: collision with root package name */
        public static final c f40650g = new c();

        static {
            int i10 = R$drawable.custom_bg_primary;
            f40644a = i10;
            f40645b = i10;
            f40646c = R$dimen.default_handle_size;
            f40647d = R$style.FastScrollerTextAppearance;
            f40648e = PopupPosition.BEFORE_TRACK;
            f40649f = FastScrollDirection.VERTICAL;
        }

        private c() {
        }

        public final FastScrollDirection a() {
            return f40649f;
        }

        public final int b() {
            return f40645b;
        }

        public final int c() {
            return f40646c;
        }

        public final int d() {
            return f40644a;
        }

        public final PopupPosition e() {
            return f40648e;
        }

        public final int f() {
            return f40647d;
        }
    }

    /* loaded from: classes3.dex */
    static final class d extends s implements jk.a<a> {

        /* loaded from: classes3.dex */
        public static final class a extends RecyclerView.i {
            a() {
            }

            @Override // androidx.recyclerview.widget.RecyclerView.i
            public void a() {
                super.a();
                RecyclerViewFastScroller.this.f40637s = 0;
            }

            @Override // androidx.recyclerview.widget.RecyclerView.i
            public void f(int i10, int i11) {
                super.f(i10, i11);
                RecyclerViewFastScroller.this.f40637s = 0;
            }
        }

        d() {
            super(0);
        }

        @Override // jk.a
        /* renamed from: b */
        public final a invoke() {
            return new a();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes3.dex */
    public static final class e implements Runnable {
        e() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            int i10 = com.qtalk.recyclerviewfastscroller.a.f40677j[RecyclerViewFastScroller.this.getFastScrollDirection().ordinal()];
            if (i10 != 1) {
                if (i10 == 2) {
                    RecyclerViewFastScroller.d(RecyclerViewFastScroller.this).setX(0.0f);
                    RecyclerViewFastScroller.this.getPopupTextView().setX(RecyclerViewFastScroller.k(RecyclerViewFastScroller.this).getX() - RecyclerViewFastScroller.this.getPopupTextView().getWidth());
                }
            } else {
                RecyclerViewFastScroller.d(RecyclerViewFastScroller.this).setY(0.0f);
                RecyclerViewFastScroller.this.getPopupTextView().setY(RecyclerViewFastScroller.k(RecyclerViewFastScroller.this).getY() - RecyclerViewFastScroller.this.getPopupTextView().getHeight());
            }
            RecyclerViewFastScroller.this.f40642x.b(RecyclerViewFastScroller.i(RecyclerViewFastScroller.this), 0, 0);
        }
    }

    /* loaded from: classes3.dex */
    static final class h extends s implements jk.a<a> {

        /* loaded from: classes3.dex */
        public static final class a extends RecyclerView.n {
            a() {
            }

            @Override // androidx.recyclerview.widget.RecyclerView.n
            public void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.a0 state) {
                int i10;
                int i11;
                View view2;
                r.g(outRect, "outRect");
                r.g(view, "view");
                r.g(parent, "parent");
                r.g(state, "state");
                super.getItemOffsets(outRect, view, parent, state);
                int i02 = parent.i0(view);
                RecyclerView.Adapter adapter = parent.getAdapter();
                if (adapter != null) {
                    i10 = adapter.getItemCount();
                } else {
                    i10 = -1;
                }
                if (i02 == i10) {
                    RecyclerView.o layoutManager = RecyclerViewFastScroller.i(RecyclerViewFastScroller.this).getLayoutManager();
                    if (layoutManager != null) {
                        int i22 = ((LinearLayoutManager) layoutManager).i2();
                        if (i22 != -1) {
                            RecyclerView.e0 c02 = parent.c0(i22);
                            if (c02 != null && (view2 = c02.itemView) != null) {
                                i11 = view2.getHeight();
                            } else {
                                i11 = 0;
                            }
                            outRect.bottom = i11;
                            return;
                        }
                        return;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
                }
            }
        }

        h() {
            super(0);
        }

        @Override // jk.a
        /* renamed from: b */
        public final a invoke() {
            return new a();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes3.dex */
    public static final class i implements Runnable {
        i() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            RecyclerViewFastScroller.d(RecyclerViewFastScroller.this).setScaleX(1.0f);
            RecyclerViewFastScroller.d(RecyclerViewFastScroller.this).setScaleY(1.0f);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @kotlin.coroutines.jvm.internal.f(c = "com.qtalk.recyclerviewfastscroller.RecyclerViewFastScroller$moveHandle$2", f = "RecyclerViewFastScroller.kt", l = {643}, m = "invokeSuspend")
    /* loaded from: classes3.dex */
    public static final class j extends kotlin.coroutines.jvm.internal.l implements p<g0, bk.e<? super e0>, Object> {

        /* renamed from: f  reason: collision with root package name */
        private g0 f40661f;

        /* renamed from: g  reason: collision with root package name */
        Object f40662g;

        /* renamed from: h  reason: collision with root package name */
        int f40663h;

        j(bk.e eVar) {
            super(2, eVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final bk.e<e0> create(Object obj, bk.e<?> completion) {
            r.g(completion, "completion");
            j jVar = new j(completion);
            jVar.f40661f = (g0) obj;
            return jVar;
        }

        @Override // jk.p
        public final Object invoke(g0 g0Var, bk.e<? super e0> eVar) {
            return ((j) create(g0Var, eVar)).invokeSuspend(e0.f54843a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object f10;
            f10 = ck.c.f();
            int i10 = this.f40663h;
            if (i10 != 0) {
                if (i10 == 1) {
                    g0 g0Var = (g0) this.f40662g;
                    q.b(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                q.b(obj);
                this.f40662g = this.f40661f;
                this.f40663h = 1;
                if (p0.a(RecyclerViewFastScroller.this.getHandleVisibilityDuration(), this) == f10) {
                    return f10;
                }
            }
            RecyclerViewFastScroller recyclerViewFastScroller = RecyclerViewFastScroller.this;
            recyclerViewFastScroller.x(RecyclerViewFastScroller.d(recyclerViewFastScroller), false);
            return e0.f54843a;
        }
    }

    /* loaded from: classes3.dex */
    static final class k implements Runnable {

        /* loaded from: classes3.dex */
        static final class a implements View.OnTouchListener {
            a() {
            }

            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                float rawX;
                HandleStateListener handleStateListener;
                float x10;
                int[] iArr = new int[2];
                RecyclerViewFastScroller.k(RecyclerViewFastScroller.this).getLocationInWindow(iArr);
                int i10 = 0;
                o oVar = new o(Integer.valueOf(iArr[0]), Integer.valueOf(iArr[1]));
                int intValue = ((Number) oVar.a()).intValue();
                int intValue2 = ((Number) oVar.b()).intValue();
                r.f(motionEvent, "motionEvent");
                int action = motionEvent.getAction() & motionEvent.getActionMasked();
                RecyclerViewFastScroller recyclerViewFastScroller = RecyclerViewFastScroller.this;
                recyclerViewFastScroller.H("Touch Action: " + action);
                if (action != 0) {
                    if (action != 1) {
                        if (action != 2) {
                            if (action != 3) {
                                return false;
                            }
                        }
                    }
                    RecyclerViewFastScroller.this.f40635q = false;
                    if (RecyclerViewFastScroller.this.E()) {
                        HandleStateListener handleStateListener2 = RecyclerViewFastScroller.this.f40636r;
                        if (handleStateListener2 != null) {
                            handleStateListener2.onReleased();
                        }
                        RecyclerViewFastScroller.this.getHandler().postDelayed(RecyclerViewFastScroller.this.f40634p, 200L);
                    }
                    return RecyclerViewFastScroller.super.onTouchEvent(motionEvent);
                }
                RecyclerViewFastScroller.this.requestDisallowInterceptTouchEvent(true);
                if (motionEvent.getAction() == 0) {
                    if (!RecyclerViewFastScroller.this.f40641w.isInitialized()) {
                        RecyclerViewFastScroller.this.M();
                    }
                    RecyclerViewFastScroller.this.f40635q = true;
                    if (RecyclerViewFastScroller.this.E()) {
                        HandleStateListener handleStateListener3 = RecyclerViewFastScroller.this.f40636r;
                        if (handleStateListener3 != null) {
                            handleStateListener3.onEngaged();
                        }
                        RecyclerViewFastScroller recyclerViewFastScroller2 = RecyclerViewFastScroller.this;
                        RecyclerViewFastScroller.y(recyclerViewFastScroller2, recyclerViewFastScroller2.getPopupTextView(), false, 1, null);
                    }
                }
                float handleLength = RecyclerViewFastScroller.this.getHandleLength() / 2;
                int i11 = com.qtalk.recyclerviewfastscroller.a.f40671d[RecyclerViewFastScroller.this.getFastScrollDirection().ordinal()];
                if (i11 != 1) {
                    if (i11 == 2) {
                        rawX = (motionEvent.getRawY() - intValue2) - handleLength;
                    } else {
                        throw new NoWhenBranchMatchedException();
                    }
                } else {
                    rawX = (motionEvent.getRawX() - intValue) - handleLength;
                }
                if (RecyclerViewFastScroller.this.E()) {
                    RecyclerViewFastScroller.this.I(rawX);
                    RecyclerViewFastScroller recyclerViewFastScroller3 = RecyclerViewFastScroller.this;
                    int z10 = recyclerViewFastScroller3.z(RecyclerViewFastScroller.i(recyclerViewFastScroller3), rawX);
                    if (motionEvent.getAction() == 2 && (handleStateListener = RecyclerViewFastScroller.this.f40636r) != null) {
                        int i12 = com.qtalk.recyclerviewfastscroller.a.f40672e[RecyclerViewFastScroller.this.getFastScrollDirection().ordinal()];
                        if (i12 != 1) {
                            if (i12 == 2) {
                                x10 = RecyclerViewFastScroller.d(RecyclerViewFastScroller.this).getY();
                            } else {
                                throw new NoWhenBranchMatchedException();
                            }
                        } else {
                            x10 = RecyclerViewFastScroller.d(RecyclerViewFastScroller.this).getX();
                        }
                        handleStateListener.onDragged(x10, z10);
                    }
                    RecyclerViewFastScroller recyclerViewFastScroller4 = RecyclerViewFastScroller.this;
                    RecyclerView.Adapter adapter = RecyclerViewFastScroller.i(recyclerViewFastScroller4).getAdapter();
                    if (adapter != null) {
                        i10 = adapter.getItemCount();
                    }
                    recyclerViewFastScroller4.Q(Math.min(i10 - 1, z10));
                } else {
                    RecyclerView.o layoutManager = RecyclerViewFastScroller.i(RecyclerViewFastScroller.this).getLayoutManager();
                    if (layoutManager != null) {
                        int w22 = ((LinearLayoutManager) layoutManager).w2();
                        if (w22 != 0) {
                            if (w22 == 1) {
                                RecyclerViewFastScroller.i(RecyclerViewFastScroller.this).scrollBy(0, (int) rawX);
                            }
                        } else {
                            RecyclerViewFastScroller.i(RecyclerViewFastScroller.this).scrollBy((int) rawX, 0);
                        }
                    } else {
                        throw new NullPointerException("null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
                    }
                }
                return true;
            }
        }

        k() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            a aVar = new a();
            RecyclerViewFastScroller.d(RecyclerViewFastScroller.this).setOnTouchListener(aVar);
            RecyclerViewFastScroller.k(RecyclerViewFastScroller.this).setOnTouchListener(aVar);
        }
    }

    /* loaded from: classes3.dex */
    public static final class l extends RecyclerView.t {
        l() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.t
        public void b(RecyclerView recyclerView, int i10, int i11) {
            t tVar;
            r.g(recyclerView, "recyclerView");
            super.b(recyclerView, i10, i11);
            if (RecyclerViewFastScroller.this.f40635q && RecyclerViewFastScroller.this.E()) {
                return;
            }
            RecyclerView.o layoutManager = recyclerView.getLayoutManager();
            if (layoutManager != null) {
                int w22 = ((LinearLayoutManager) layoutManager).w2();
                if (w22 != 0) {
                    if (w22 == 1) {
                        tVar = new t(Integer.valueOf(recyclerView.computeVerticalScrollRange()), Integer.valueOf(recyclerView.computeVerticalScrollExtent()), Integer.valueOf(recyclerView.computeVerticalScrollOffset()));
                    } else {
                        throw new IllegalStateException("The orientation of the LinearLayoutManager should be horizontal or vertical".toString());
                    }
                } else {
                    tVar = new t(Integer.valueOf(recyclerView.computeHorizontalScrollRange()), Integer.valueOf(recyclerView.computeHorizontalScrollExtent()), Integer.valueOf(recyclerView.computeHorizontalScrollOffset()));
                }
                int intValue = ((Number) tVar.a()).intValue();
                int intValue2 = ((Number) tVar.b()).intValue();
                int intValue3 = ((Number) tVar.c()).intValue();
                if (intValue2 < intValue) {
                    RecyclerViewFastScroller recyclerViewFastScroller = RecyclerViewFastScroller.this;
                    RecyclerViewFastScroller.y(recyclerViewFastScroller, RecyclerViewFastScroller.d(recyclerViewFastScroller), false, 1, null);
                    RecyclerViewFastScroller.d(RecyclerViewFastScroller.this).setEnabled(true);
                    RecyclerViewFastScroller.k(RecyclerViewFastScroller.this).setEnabled(true);
                    float f10 = intValue3;
                    float f11 = intValue;
                    RecyclerViewFastScroller.this.I((RecyclerViewFastScroller.this.getTrackLength() - RecyclerViewFastScroller.this.getHandleLength()) * ((((intValue2 * f10) / f11) + f10) / f11));
                    return;
                }
                RecyclerViewFastScroller recyclerViewFastScroller2 = RecyclerViewFastScroller.this;
                recyclerViewFastScroller2.x(RecyclerViewFastScroller.d(recyclerViewFastScroller2), false);
                RecyclerViewFastScroller.k(RecyclerViewFastScroller.this).setEnabled(false);
                RecyclerViewFastScroller.d(RecyclerViewFastScroller.this).setEnabled(false);
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
        }
    }

    public RecyclerViewFastScroller(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
    }

    private final void B() {
        setNestedScrollingEnabled(true);
    }

    private final int C(LinearLayoutManager linearLayoutManager) {
        boolean z10;
        int i22;
        int l22;
        Integer valueOf = Integer.valueOf(linearLayoutManager.e2());
        boolean z11 = true;
        if (valueOf.intValue() != -1) {
            z10 = true;
        } else {
            z10 = false;
        }
        Integer num = null;
        if (!z10) {
            valueOf = null;
        }
        if (valueOf != null) {
            i22 = valueOf.intValue();
        } else {
            i22 = linearLayoutManager.i2();
        }
        Integer valueOf2 = Integer.valueOf(linearLayoutManager.j2());
        if (valueOf2.intValue() == -1) {
            z11 = false;
        }
        if (z11) {
            num = valueOf2;
        }
        if (num != null) {
            l22 = num.intValue();
        } else {
            l22 = linearLayoutManager.l2();
        }
        if (i22 == -1 || l22 == -1) {
            return -1;
        }
        return l22 - i22;
    }

    private final void D() {
        if (this.f40630l) {
            O();
        }
        M();
        RecyclerView recyclerView = this.f40633o;
        if (recyclerView == null) {
            r.x("recyclerView");
        }
        recyclerView.l(this.f40642x);
    }

    private final int F(int i10) {
        Context context = getContext();
        r.f(context, "context");
        return context.getResources().getDimensionPixelSize(i10);
    }

    private final Drawable G(int i10) {
        TypedArray typedArray = this.f40639u;
        if (typedArray != null) {
            return typedArray.getDrawable(i10);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void I(float f10) {
        o1 d10;
        post(new i());
        if (this.f40628j > 0) {
            o1 o1Var = this.f40638t;
            if (o1Var != null) {
                o1.a.a(o1Var, null, 1, null);
            }
            d10 = sk.i.d(h0.a(u0.c()), null, null, new j(null), 3, null);
            this.f40638t = d10;
        }
        AppCompatImageView appCompatImageView = this.f40631m;
        if (appCompatImageView == null) {
            r.x("handleImageView");
        }
        J(appCompatImageView, f10);
        TextView textView = this.f40622d;
        if (textView == null) {
            r.x("popupTextView");
        }
        J(textView, f10 - getPopupLength());
    }

    private final void J(View view, float f10) {
        int i10 = com.qtalk.recyclerviewfastscroller.a.f40679l[this.f40625g.ordinal()];
        if (i10 != 1) {
            if (i10 == 2) {
                view.setY(Math.min(Math.max(f10, 0.0f), getTrackLength() - view.getHeight()));
                return;
            }
            return;
        }
        view.setX(Math.min(Math.max(f10, 0.0f), getTrackLength() - view.getWidth()));
    }

    private final void K(int i10) {
        if (i10 == -1) {
            AppCompatImageView appCompatImageView = this.f40631m;
            if (appCompatImageView == null) {
                r.x("handleImageView");
            }
            appCompatImageView.setLayoutParams(new LinearLayout.LayoutParams(this.f40626h, this.f40627i));
            return;
        }
        throw new n("An operation is not implemented: @shahsurajk dynamic sizing of handle");
    }

    static /* synthetic */ void L(RecyclerViewFastScroller recyclerViewFastScroller, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = -1;
        }
        recyclerViewFastScroller.K(i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void M() {
        RecyclerView recyclerView = this.f40633o;
        if (recyclerView == null) {
            r.x("recyclerView");
        }
        RecyclerView.Adapter adapter = recyclerView.getAdapter();
        if (adapter != null) {
            adapter.registerAdapterDataObserver(this.f40641w.getValue());
        }
    }

    private final void N(RecyclerView recyclerView, int i10) {
        RecyclerView.o layoutManager = recyclerView.getLayoutManager();
        if (layoutManager instanceof LinearLayoutManager) {
            ((LinearLayoutManager) layoutManager).K2(i10, 0);
        } else if (layoutManager instanceof RecyclerView.o) {
            layoutManager.G1(i10);
        }
    }

    private final void O() {
        RecyclerView recyclerView = this.f40633o;
        if (recyclerView == null) {
            r.x("recyclerView");
        }
        recyclerView.h(getEmptySpaceItemDecoration());
    }

    private final void P() {
        LinearLayout linearLayout = this.f40632n;
        if (linearLayout == null) {
            r.x("trackView");
        }
        ViewGroup.LayoutParams layoutParams = linearLayout.getLayoutParams();
        if (layoutParams != null) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            int i10 = com.qtalk.recyclerviewfastscroller.a.f40678k[this.f40625g.ordinal()];
            if (i10 != 1) {
                if (i10 == 2) {
                    marginLayoutParams.setMargins(0, this.f40623e, 0, this.f40624f);
                    return;
                }
                return;
            }
            marginLayoutParams.setMarginStart(this.f40623e);
            marginLayoutParams.setMarginEnd(this.f40624f);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Q(int i10) {
        int i11;
        RecyclerView recyclerView = this.f40633o;
        if (recyclerView == null) {
            r.x("recyclerView");
        }
        RecyclerView.Adapter adapter = recyclerView.getAdapter();
        if (adapter != null) {
            i11 = adapter.getItemCount();
        } else {
            i11 = 1;
        }
        if (i10 >= 0 && i11 > i10) {
            RecyclerView recyclerView2 = this.f40633o;
            if (recyclerView2 == null) {
                r.x("recyclerView");
            }
            RecyclerView.Adapter adapter2 = recyclerView2.getAdapter();
            if (adapter2 != null) {
                if (adapter2 instanceof OnPopupTextUpdate) {
                    TextView textView = this.f40622d;
                    if (textView == null) {
                        r.x("popupTextView");
                    }
                    textView.setText(((OnPopupTextUpdate) adapter2).onChange(i10).toString());
                    return;
                } else if (adapter2 instanceof OnPopupViewUpdate) {
                    OnPopupViewUpdate onPopupViewUpdate = (OnPopupViewUpdate) adapter2;
                    TextView textView2 = this.f40622d;
                    if (textView2 == null) {
                        r.x("popupTextView");
                    }
                    onPopupViewUpdate.onUpdate(i10, textView2);
                    return;
                } else {
                    TextView textView3 = this.f40622d;
                    if (textView3 == null) {
                        r.x("popupTextView");
                    }
                    textView3.setVisibility(8);
                    return;
                }
            }
            throw new IllegalAccessException("No adapter found, if you have an adapter then try placing if before calling the attachFastScrollerToRecyclerView() method");
        }
    }

    public static final /* synthetic */ AppCompatImageView d(RecyclerViewFastScroller recyclerViewFastScroller) {
        AppCompatImageView appCompatImageView = recyclerViewFastScroller.f40631m;
        if (appCompatImageView == null) {
            r.x("handleImageView");
        }
        return appCompatImageView;
    }

    private final h.a getEmptySpaceItemDecoration() {
        return (h.a) this.f40640v.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final float getHandleLength() {
        int width;
        int i10 = com.qtalk.recyclerviewfastscroller.a.f40669b[this.f40625g.ordinal()];
        if (i10 != 1) {
            if (i10 == 2) {
                AppCompatImageView appCompatImageView = this.f40631m;
                if (appCompatImageView == null) {
                    r.x("handleImageView");
                }
                width = appCompatImageView.getHeight();
            } else {
                throw new NoWhenBranchMatchedException();
            }
        } else {
            AppCompatImageView appCompatImageView2 = this.f40631m;
            if (appCompatImageView2 == null) {
                r.x("handleImageView");
            }
            width = appCompatImageView2.getWidth();
        }
        return width;
    }

    private final float getPopupLength() {
        int width;
        int i10 = com.qtalk.recyclerviewfastscroller.a.f40670c[this.f40625g.ordinal()];
        if (i10 != 1) {
            if (i10 == 2) {
                TextView textView = this.f40622d;
                if (textView == null) {
                    r.x("popupTextView");
                }
                width = textView.getHeight();
            } else {
                throw new NoWhenBranchMatchedException();
            }
        } else {
            TextView textView2 = this.f40622d;
            if (textView2 == null) {
                r.x("popupTextView");
            }
            width = textView2.getWidth();
        }
        return width;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final float getTrackLength() {
        int height;
        int i10 = com.qtalk.recyclerviewfastscroller.a.f40668a[this.f40625g.ordinal()];
        if (i10 != 1) {
            if (i10 == 2) {
                LinearLayout linearLayout = this.f40632n;
                if (linearLayout == null) {
                    r.x("trackView");
                }
                height = linearLayout.getWidth();
            } else {
                throw new NoWhenBranchMatchedException();
            }
        } else {
            LinearLayout linearLayout2 = this.f40632n;
            if (linearLayout2 == null) {
                r.x("trackView");
            }
            height = linearLayout2.getHeight();
        }
        return height;
    }

    public static final /* synthetic */ RecyclerView i(RecyclerViewFastScroller recyclerViewFastScroller) {
        RecyclerView recyclerView = recyclerViewFastScroller.f40633o;
        if (recyclerView == null) {
            r.x("recyclerView");
        }
        return recyclerView;
    }

    public static final /* synthetic */ LinearLayout k(RecyclerViewFastScroller recyclerViewFastScroller) {
        LinearLayout linearLayout = recyclerViewFastScroller.f40632n;
        if (linearLayout == null) {
            r.x("trackView");
        }
        return linearLayout;
    }

    private final void t() {
        View.inflate(getContext(), R$layout.fastscroller_popup, this);
        View findViewById = findViewById(R$id.fastScrollPopupTV);
        r.f(findViewById, "findViewById(R.id.fastScrollPopupTV)");
        this.f40622d = (TextView) findViewById;
    }

    private final void u() {
        View.inflate(getContext(), R$layout.fastscroller_track_thumb, this);
        View findViewById = findViewById(R$id.thumbIV);
        r.f(findViewById, "findViewById(R.id.thumbIV)");
        this.f40631m = (AppCompatImageView) findViewById;
        View findViewById2 = findViewById(R$id.trackView);
        r.f(findViewById2, "findViewById(R.id.trackView)");
        this.f40632n = (LinearLayout) findViewById2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x002a, code lost:
        if (r1 == null) goto L10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0030, code lost:
        if (r1 == null) goto L10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0046, code lost:
        if (r1 == null) goto L10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x004b, code lost:
        if (r1 == null) goto L10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x004d, code lost:
        kotlin.jvm.internal.r.x("trackView");
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0052, code lost:
        r0.addRule(r2, r1.getId());
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void v() {
        /*
            r5 = this;
            android.widget.RelativeLayout$LayoutParams r0 = new android.widget.RelativeLayout$LayoutParams
            r1 = -2
            r0.<init>(r1, r1)
            com.qtalk.recyclerviewfastscroller.RecyclerViewFastScroller$PopupPosition r1 = r5.f40629k
            int[] r2 = com.qtalk.recyclerviewfastscroller.a.f40675h
            int r1 = r1.ordinal()
            r1 = r2[r1]
            r2 = 2
            r3 = 1
            if (r1 == r3) goto L33
            if (r1 == r2) goto L17
            goto L59
        L17:
            com.qtalk.recyclerviewfastscroller.RecyclerViewFastScroller$FastScrollDirection r1 = r5.f40625g
            int[] r4 = com.qtalk.recyclerviewfastscroller.a.f40674g
            int r1 = r1.ordinal()
            r1 = r4[r1]
            if (r1 == r3) goto L2d
            if (r1 == r2) goto L26
            goto L59
        L26:
            android.widget.LinearLayout r1 = r5.f40632n
            r2 = 17
            if (r1 != 0) goto L52
            goto L4d
        L2d:
            android.widget.LinearLayout r1 = r5.f40632n
            r2 = 3
            if (r1 != 0) goto L52
            goto L4d
        L33:
            com.qtalk.recyclerviewfastscroller.RecyclerViewFastScroller$FastScrollDirection r1 = r5.f40625g
            int[] r4 = com.qtalk.recyclerviewfastscroller.a.f40673f
            int r1 = r1.ordinal()
            r1 = r4[r1]
            if (r1 == r3) goto L49
            if (r1 == r2) goto L42
            goto L59
        L42:
            android.widget.LinearLayout r1 = r5.f40632n
            r2 = 16
            if (r1 != 0) goto L52
            goto L4d
        L49:
            android.widget.LinearLayout r1 = r5.f40632n
            if (r1 != 0) goto L52
        L4d:
            java.lang.String r3 = "trackView"
            kotlin.jvm.internal.r.x(r3)
        L52:
            int r1 = r1.getId()
            r0.addRule(r2, r1)
        L59:
            android.widget.TextView r1 = r5.f40622d
            if (r1 != 0) goto L62
            java.lang.String r2 = "popupTextView"
            kotlin.jvm.internal.r.x(r2)
        L62:
            r1.setLayoutParams(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.qtalk.recyclerviewfastscroller.RecyclerViewFastScroller.v():void");
    }

    private final void w() {
        LinearLayout linearLayout;
        RelativeLayout.LayoutParams layoutParams;
        int i10;
        int dimensionPixelOffset = getResources().getDimensionPixelOffset(R$dimen.default_handle_padding);
        int i11 = com.qtalk.recyclerviewfastscroller.a.f40676i[this.f40625g.ordinal()];
        if (i11 != 1) {
            if (i11 == 2) {
                AppCompatImageView appCompatImageView = this.f40631m;
                if (appCompatImageView == null) {
                    r.x("handleImageView");
                }
                appCompatImageView.setPadding(dimensionPixelOffset, 0, dimensionPixelOffset, 0);
                TextView textView = this.f40622d;
                if (textView == null) {
                    r.x("popupTextView");
                }
                RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -2);
                layoutParams2.addRule(19, R$id.trackView);
                textView.setLayoutParams(layoutParams2);
                linearLayout = this.f40632n;
                if (linearLayout == null) {
                    r.x("trackView");
                }
                layoutParams = new RelativeLayout.LayoutParams(-2, -1);
                i10 = 21;
            }
            post(new e());
        }
        AppCompatImageView appCompatImageView2 = this.f40631m;
        if (appCompatImageView2 == null) {
            r.x("handleImageView");
        }
        appCompatImageView2.setPadding(0, dimensionPixelOffset, 0, dimensionPixelOffset);
        TextView textView2 = this.f40622d;
        if (textView2 == null) {
            r.x("popupTextView");
        }
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams3.addRule(8, R$id.trackView);
        textView2.setLayoutParams(layoutParams3);
        linearLayout = this.f40632n;
        if (linearLayout == null) {
            r.x("trackView");
        }
        layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        i10 = 12;
        layoutParams.addRule(i10);
        linearLayout.setLayoutParams(layoutParams);
        post(new e());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void x(View view, boolean z10) {
        float f10;
        if (z10) {
            f10 = 1.0f;
        } else {
            f10 = 0.0f;
        }
        ViewPropertyAnimator duration = view.animate().scaleX(f10).setDuration(100L);
        r.f(duration, "this.animate().scaleX(sc…faults.animationDuration)");
        duration.setListener(new f(view, f10));
        ViewPropertyAnimator duration2 = view.animate().scaleY(f10).setDuration(100L);
        r.f(duration2, "this.animate().scaleY(sc…faults.animationDuration)");
        duration2.setListener(new g(view, f10));
    }

    static /* synthetic */ void y(RecyclerViewFastScroller recyclerViewFastScroller, View view, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = true;
        }
        recyclerViewFastScroller.x(view, z10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int z(RecyclerView recyclerView, float f10) {
        int i10;
        int b10;
        int b11;
        int b12;
        RecyclerView.o layoutManager = recyclerView.getLayoutManager();
        RecyclerView.Adapter adapter = recyclerView.getAdapter();
        int i11 = 0;
        if (adapter != null) {
            i10 = adapter.getItemCount();
        } else {
            i10 = 0;
        }
        float trackLength = f10 / (getTrackLength() - getHandleLength());
        if (!(layoutManager instanceof LinearLayoutManager)) {
            b10 = lk.c.b(trackLength * i10);
            N(recyclerView, b10);
            return b10;
        }
        LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager;
        int C = C(linearLayoutManager);
        if (C == -1) {
            return -1;
        }
        this.f40637s = Math.max(this.f40637s, C);
        if (linearLayoutManager.x2()) {
            b12 = lk.c.b(trackLength * (i10 - C));
            b11 = i10 - b12;
        } else {
            b11 = lk.c.b(trackLength * (i10 - C));
        }
        int min = Math.min(i10, Math.max(0, b11));
        RecyclerView.Adapter adapter2 = recyclerView.getAdapter();
        if (adapter2 != null) {
            i11 = adapter2.getItemCount();
        }
        N(recyclerView, Math.min(i11 - (this.f40637s + 1), min));
        return min;
    }

    public final void A() {
        if (this.f40641w.isInitialized()) {
            RecyclerView recyclerView = this.f40633o;
            if (recyclerView == null) {
                r.x("recyclerView");
            }
            RecyclerView.Adapter adapter = recyclerView.getAdapter();
            if (adapter != null) {
                adapter.unregisterAdapterDataObserver(this.f40641w.getValue());
            }
        }
        AppCompatImageView appCompatImageView = this.f40631m;
        if (appCompatImageView == null) {
            r.x("handleImageView");
        }
        appCompatImageView.setOnTouchListener(null);
        TextView textView = this.f40622d;
        if (textView == null) {
            r.x("popupTextView");
        }
        textView.setOnTouchListener(null);
        RecyclerView recyclerView2 = this.f40633o;
        if (recyclerView2 == null) {
            r.x("recyclerView");
        }
        recyclerView2.k1(this.f40642x);
        if (this.f40630l) {
            RecyclerView recyclerView3 = this.f40633o;
            if (recyclerView3 == null) {
                r.x("recyclerView");
            }
            recyclerView3.h1(getEmptySpaceItemDecoration());
        }
    }

    public final boolean E() {
        return this.f40621c;
    }

    @Keep
    public final void attachFastScrollerToRecyclerView(RecyclerView recyclerView) {
        r.g(recyclerView, "recyclerView");
        this.f40633o = recyclerView;
        D();
    }

    public final FastScrollDirection getFastScrollDirection() {
        return this.f40625g;
    }

    public final Drawable getHandleDrawable() {
        AppCompatImageView appCompatImageView = this.f40631m;
        if (appCompatImageView == null) {
            r.x("handleImageView");
        }
        return appCompatImageView.getDrawable();
    }

    public final int getHandleHeight() {
        return this.f40627i;
    }

    public final int getHandleVisibilityDuration() {
        return this.f40628j;
    }

    public final int getHandleWidth() {
        return this.f40626h;
    }

    public final Drawable getPopupDrawable() {
        TextView textView = this.f40622d;
        if (textView == null) {
            r.x("popupTextView");
        }
        return textView.getBackground();
    }

    public final TextView getPopupTextView() {
        TextView textView = this.f40622d;
        if (textView == null) {
            r.x("popupTextView");
        }
        return textView;
    }

    public final int getTextStyle() {
        return this.f40619a;
    }

    public final Drawable getTrackDrawable() {
        LinearLayout linearLayout = this.f40632n;
        if (linearLayout == null) {
            r.x("trackView");
        }
        return linearLayout.getBackground();
    }

    public final int getTrackMarginEnd() {
        return this.f40624f;
    }

    public final int getTrackMarginStart() {
        return this.f40623e;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        A();
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        if (getChildCount() > 2) {
            int childCount = getChildCount();
            for (int i10 = 2; i10 < childCount; i10++) {
                View childAt = getChildAt(i10);
                if (childAt instanceof RecyclerView) {
                    removeView(childAt);
                    addView(childAt, 0);
                    attachFastScrollerToRecyclerView((RecyclerView) childAt);
                }
            }
        }
        post(new k());
    }

    public final void setFastScrollDirection(FastScrollDirection value) {
        r.g(value, "value");
        this.f40625g = value;
        w();
    }

    public final void setFastScrollEnabled(boolean z10) {
        this.f40621c = z10;
    }

    public final void setHandleDrawable(Drawable drawable) {
        AppCompatImageView appCompatImageView = this.f40631m;
        if (appCompatImageView == null) {
            r.x("handleImageView");
        }
        if (drawable != null) {
            appCompatImageView.setImageDrawable(drawable);
            return;
        }
        throw new IllegalArgumentException("No drawable found for the given ID".toString());
    }

    public final void setHandleHeight(int i10) {
        this.f40627i = i10;
        L(this, 0, 1, null);
    }

    public final void setHandleStateListener(HandleStateListener handleStateListener) {
        r.g(handleStateListener, "handleStateListener");
        this.f40636r = handleStateListener;
    }

    public final void setHandleVisibilityDuration(int i10) {
        this.f40628j = i10;
    }

    public final void setHandleWidth(int i10) {
        this.f40626h = i10;
        L(this, 0, 1, null);
    }

    public final void setPopupDrawable(Drawable drawable) {
        TextView textView = this.f40622d;
        if (textView == null) {
            r.x("popupTextView");
        }
        textView.setBackground(drawable);
    }

    public final void setPopupTextView(TextView textView) {
        r.g(textView, "<set-?>");
        this.f40622d = textView;
    }

    public final void setTextStyle(int i10) {
        TextView textView = this.f40622d;
        if (textView == null) {
            r.x("popupTextView");
        }
        androidx.core.widget.n.o(textView, i10);
    }

    public final void setTrackDrawable(Drawable drawable) {
        LinearLayout linearLayout = this.f40632n;
        if (linearLayout == null) {
            r.x("trackView");
        }
        linearLayout.setBackground(drawable);
    }

    public final void setTrackMarginEnd(int i10) {
        this.f40624f = i10;
        P();
    }

    public final void setTrackMarginStart(int i10) {
        this.f40623e = i10;
        P();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecyclerViewFastScroller(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        xj.j a10;
        xj.j<d.a> a11;
        r.g(context, "context");
        c cVar = c.f40650g;
        this.f40619a = cVar.f();
        this.f40621c = true;
        this.f40625g = cVar.a();
        this.f40626h = -2;
        this.f40627i = -2;
        this.f40628j = -1;
        this.f40629k = cVar.e();
        this.f40630l = true;
        TypedArray obtainStyledAttributes = attributeSet != null ? context.getTheme().obtainStyledAttributes(attributeSet, R$styleable.RecyclerViewFastScroller, 0, 0) : null;
        this.f40639u = obtainStyledAttributes;
        t();
        u();
        if (obtainStyledAttributes != null) {
            int i11 = R$styleable.RecyclerViewFastScroller_popupPosition;
            if (obtainStyledAttributes.hasValue(i11)) {
                this.f40629k = PopupPosition.Companion.a(obtainStyledAttributes.getInt(i11, cVar.e().getValue()));
            }
            int i12 = R$styleable.RecyclerViewFastScroller_fastScrollDirection;
            if (obtainStyledAttributes.hasValue(i12)) {
                setFastScrollDirection(FastScrollDirection.Companion.a(obtainStyledAttributes.getInt(i12, cVar.a().getValue())));
            }
            this.f40620b = obtainStyledAttributes.getBoolean(R$styleable.RecyclerViewFastScroller_handleHasFixedSize, false);
            this.f40621c = obtainStyledAttributes.getBoolean(R$styleable.RecyclerViewFastScroller_fastScrollEnabled, true);
            this.f40630l = obtainStyledAttributes.getBoolean(R$styleable.RecyclerViewFastScroller_addLastItemPadding, true);
            LinearLayout linearLayout = this.f40632n;
            if (linearLayout == null) {
                r.x("trackView");
            }
            linearLayout.setBackground(obtainStyledAttributes.getDrawable(R$styleable.RecyclerViewFastScroller_trackDrawable));
            if (obtainStyledAttributes.getBoolean(R$styleable.RecyclerViewFastScroller_supportSwipeToRefresh, false)) {
                B();
            }
            w();
            v();
            TextView textView = this.f40622d;
            if (textView == null) {
                r.x("popupTextView");
            }
            int i13 = R$styleable.RecyclerViewFastScroller_popupDrawable;
            textView.setBackground(obtainStyledAttributes.hasValue(i13) ? G(i13) : androidx.core.content.b.getDrawable(context, cVar.d()));
            Drawable G = G(R$styleable.RecyclerViewFastScroller_handleDrawable);
            setHandleDrawable(G == null ? androidx.core.content.b.getDrawable(context, cVar.b()) : G);
            this.f40628j = obtainStyledAttributes.getInt(R$styleable.RecyclerViewFastScroller_handleVisibilityDuration, 0);
            setHandleHeight(obtainStyledAttributes.getDimensionPixelSize(R$styleable.RecyclerViewFastScroller_handleHeight, F(cVar.c())));
            setHandleWidth(obtainStyledAttributes.getDimensionPixelSize(R$styleable.RecyclerViewFastScroller_handleWidth, F(cVar.c())));
            setTrackMarginStart(obtainStyledAttributes.getDimensionPixelSize(R$styleable.RecyclerViewFastScroller_trackMarginStart, 0));
            setTrackMarginEnd(obtainStyledAttributes.getDimensionPixelSize(R$styleable.RecyclerViewFastScroller_trackMarginEnd, 0));
            TextView textView2 = this.f40622d;
            if (textView2 == null) {
                r.x("popupTextView");
            }
            androidx.core.widget.n.o(textView2, obtainStyledAttributes.getResourceId(R$styleable.RecyclerViewFastScroller_popupTextStyle, cVar.f()));
            obtainStyledAttributes.recycle();
        }
        this.f40634p = new a();
        a10 = xj.l.a(new h());
        this.f40640v = a10;
        a11 = xj.l.a(new d());
        this.f40641w = a11;
        this.f40642x = new l();
    }

    public /* synthetic */ RecyclerViewFastScroller(Context context, AttributeSet attributeSet, int i10, int i11, kotlin.jvm.internal.j jVar) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    /* loaded from: classes3.dex */
    public static final class f implements Animator.AnimatorListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ View f40654a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ float f40655b;

        public f(View view, float f10) {
            this.f40654a = view;
            this.f40655b = f10;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            ViewPropertyAnimator scaleX = this.f40654a.animate().scaleX(this.f40655b);
            r.f(scaleX, "this.animate().scaleX(scaleFactor)");
            scaleX.setDuration(100L);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
        }
    }

    /* loaded from: classes3.dex */
    public static final class g implements Animator.AnimatorListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ View f40656a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ float f40657b;

        public g(View view, float f10) {
            this.f40656a = view;
            this.f40657b = f10;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            ViewPropertyAnimator scaleY = this.f40656a.animate().scaleY(this.f40657b);
            r.f(scaleY, "this.animate().scaleY(scaleFactor)");
            scaleY.setDuration(100L);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void H(String str) {
    }
}
