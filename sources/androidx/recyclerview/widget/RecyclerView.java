package androidx.recyclerview.widget;

import android.animation.LayoutTransition;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.database.Observable;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.FocusFinder;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.animation.Interpolator;
import android.widget.EdgeEffect;
import android.widget.OverScroller;
import androidx.core.view.accessibility.y;
import androidx.core.view.g1;
import androidx.core.view.r2;
import androidx.core.view.u0;
import androidx.core.view.v0;
import androidx.core.view.w0;
import androidx.recyclerview.R$attr;
import androidx.recyclerview.R$dimen;
import androidx.recyclerview.R$styleable;
import androidx.recyclerview.widget.a;
import androidx.recyclerview.widget.a0;
import androidx.recyclerview.widget.b0;
import androidx.recyclerview.widget.f;
import androidx.recyclerview.widget.k;
import androidx.recyclerview.widget.w;
import com.google.api.client.googleapis.media.MediaHttpUploader;
import com.google.firebase.crashlytics.internal.metadata.UserMetadata;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.microsoft.identity.common.java.authscheme.TokenAuthenticationScheme;
import com.vungle.ads.internal.protos.Sdk$SDKError;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
/* loaded from: classes.dex */
public class RecyclerView extends ViewGroup implements v0 {
    private static final int[] D0 = {16843830};
    private static final float E0 = (float) (Math.log(0.78d) / Math.log(0.9d));
    static final boolean F0 = false;
    static final boolean G0 = true;
    static final boolean H0 = true;
    static final boolean I0 = true;
    private static final boolean J0 = false;
    private static final boolean K0 = false;
    private static final Class<?>[] L0;
    static final Interpolator M0;
    static final b0 N0;
    private boolean A;
    private int A0;
    private int B;
    private int B0;
    boolean C;
    private final b0.b C0;
    private final AccessibilityManager D;
    private List<q> E;
    boolean F;
    boolean G;
    private int H;
    private int I;
    private k J;
    private EdgeEffect K;
    private EdgeEffect L;
    private EdgeEffect M;
    private EdgeEffect N;
    l O;
    private int P;
    private int Q;
    private VelocityTracker R;
    private int S;
    private int T;
    private int U;
    private int V;
    private int W;

    /* renamed from: a  reason: collision with root package name */
    private final float f6082a;

    /* renamed from: a0  reason: collision with root package name */
    private r f6083a0;

    /* renamed from: b  reason: collision with root package name */
    private final x f6084b;

    /* renamed from: b0  reason: collision with root package name */
    private final int f6085b0;

    /* renamed from: c  reason: collision with root package name */
    final v f6086c;

    /* renamed from: c0  reason: collision with root package name */
    private final int f6087c0;

    /* renamed from: d  reason: collision with root package name */
    y f6088d;

    /* renamed from: d0  reason: collision with root package name */
    private float f6089d0;

    /* renamed from: e  reason: collision with root package name */
    androidx.recyclerview.widget.a f6090e;

    /* renamed from: e0  reason: collision with root package name */
    private float f6091e0;

    /* renamed from: f  reason: collision with root package name */
    androidx.recyclerview.widget.f f6092f;

    /* renamed from: f0  reason: collision with root package name */
    private boolean f6093f0;

    /* renamed from: g  reason: collision with root package name */
    final androidx.recyclerview.widget.b0 f6094g;

    /* renamed from: g0  reason: collision with root package name */
    final d0 f6095g0;

    /* renamed from: h  reason: collision with root package name */
    boolean f6096h;

    /* renamed from: h0  reason: collision with root package name */
    androidx.recyclerview.widget.k f6097h0;

    /* renamed from: i  reason: collision with root package name */
    final Runnable f6098i;

    /* renamed from: i0  reason: collision with root package name */
    k.b f6099i0;

    /* renamed from: j  reason: collision with root package name */
    final Rect f6100j;

    /* renamed from: j0  reason: collision with root package name */
    final a0 f6101j0;

    /* renamed from: k  reason: collision with root package name */
    private final Rect f6102k;

    /* renamed from: k0  reason: collision with root package name */
    private t f6103k0;

    /* renamed from: l  reason: collision with root package name */
    final RectF f6104l;

    /* renamed from: l0  reason: collision with root package name */
    private List<t> f6105l0;

    /* renamed from: m  reason: collision with root package name */
    Adapter f6106m;

    /* renamed from: m0  reason: collision with root package name */
    boolean f6107m0;

    /* renamed from: n  reason: collision with root package name */
    o f6108n;

    /* renamed from: n0  reason: collision with root package name */
    boolean f6109n0;

    /* renamed from: o  reason: collision with root package name */
    w f6110o;

    /* renamed from: o0  reason: collision with root package name */
    private l.b f6111o0;

    /* renamed from: p  reason: collision with root package name */
    final List<w> f6112p;

    /* renamed from: p0  reason: collision with root package name */
    boolean f6113p0;

    /* renamed from: q  reason: collision with root package name */
    final ArrayList<n> f6114q;

    /* renamed from: q0  reason: collision with root package name */
    androidx.recyclerview.widget.w f6115q0;

    /* renamed from: r  reason: collision with root package name */
    private final ArrayList<s> f6116r;

    /* renamed from: r0  reason: collision with root package name */
    private j f6117r0;

    /* renamed from: s  reason: collision with root package name */
    private s f6118s;

    /* renamed from: s0  reason: collision with root package name */
    private final int[] f6119s0;

    /* renamed from: t  reason: collision with root package name */
    boolean f6120t;

    /* renamed from: t0  reason: collision with root package name */
    private w0 f6121t0;

    /* renamed from: u  reason: collision with root package name */
    boolean f6122u;

    /* renamed from: u0  reason: collision with root package name */
    private final int[] f6123u0;

    /* renamed from: v  reason: collision with root package name */
    boolean f6124v;

    /* renamed from: v0  reason: collision with root package name */
    private final int[] f6125v0;

    /* renamed from: w  reason: collision with root package name */
    boolean f6126w;

    /* renamed from: w0  reason: collision with root package name */
    final int[] f6127w0;

    /* renamed from: x  reason: collision with root package name */
    private int f6128x;

    /* renamed from: x0  reason: collision with root package name */
    final List<e0> f6129x0;

    /* renamed from: y  reason: collision with root package name */
    boolean f6130y;

    /* renamed from: y0  reason: collision with root package name */
    private Runnable f6131y0;

    /* renamed from: z  reason: collision with root package name */
    boolean f6132z;

    /* renamed from: z0  reason: collision with root package name */
    private boolean f6133z0;

    /* loaded from: classes.dex */
    public static abstract class Adapter<VH extends e0> {
        private final h mObservable = new h();
        private boolean mHasStableIds = false;
        private StateRestorationPolicy mStateRestorationPolicy = StateRestorationPolicy.ALLOW;

        /* loaded from: classes.dex */
        public enum StateRestorationPolicy {
            ALLOW,
            PREVENT_WHEN_EMPTY,
            PREVENT
        }

        public final void bindViewHolder(VH vh2, int i10) {
            boolean z10;
            if (vh2.mBindingAdapter == null) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                vh2.mPosition = i10;
                if (hasStableIds()) {
                    vh2.mItemId = getItemId(i10);
                }
                vh2.setFlags(1, 519);
                androidx.core.os.p.a("RV OnBindView");
            }
            vh2.mBindingAdapter = this;
            onBindViewHolder(vh2, i10, vh2.getUnmodifiedPayloads());
            if (z10) {
                vh2.clearPayload();
                ViewGroup.LayoutParams layoutParams = vh2.itemView.getLayoutParams();
                if (layoutParams instanceof p) {
                    ((p) layoutParams).f6195c = true;
                }
                androidx.core.os.p.b();
            }
        }

        boolean canRestoreState() {
            int i10 = g.f6163a[this.mStateRestorationPolicy.ordinal()];
            if (i10 == 1) {
                return false;
            }
            if (i10 == 2 && getItemCount() <= 0) {
                return false;
            }
            return true;
        }

        public final VH createViewHolder(ViewGroup viewGroup, int i10) {
            try {
                androidx.core.os.p.a("RV CreateView");
                VH onCreateViewHolder = onCreateViewHolder(viewGroup, i10);
                if (onCreateViewHolder.itemView.getParent() == null) {
                    onCreateViewHolder.mItemViewType = i10;
                    return onCreateViewHolder;
                }
                throw new IllegalStateException("ViewHolder views must not be attached when created. Ensure that you are not passing 'true' to the attachToRoot parameter of LayoutInflater.inflate(..., boolean attachToRoot)");
            } finally {
                androidx.core.os.p.b();
            }
        }

        public int findRelativeAdapterPositionIn(Adapter<? extends e0> adapter, e0 e0Var, int i10) {
            if (adapter == this) {
                return i10;
            }
            return -1;
        }

        public abstract int getItemCount();

        public long getItemId(int i10) {
            return -1L;
        }

        public int getItemViewType(int i10) {
            return 0;
        }

        public final StateRestorationPolicy getStateRestorationPolicy() {
            return this.mStateRestorationPolicy;
        }

        public final boolean hasObservers() {
            return this.mObservable.a();
        }

        public final boolean hasStableIds() {
            return this.mHasStableIds;
        }

        public final void notifyDataSetChanged() {
            this.mObservable.b();
        }

        public final void notifyItemChanged(int i10) {
            this.mObservable.d(i10, 1);
        }

        public final void notifyItemInserted(int i10) {
            this.mObservable.f(i10, 1);
        }

        public final void notifyItemMoved(int i10, int i11) {
            this.mObservable.c(i10, i11);
        }

        public final void notifyItemRangeChanged(int i10, int i11) {
            this.mObservable.d(i10, i11);
        }

        public final void notifyItemRangeInserted(int i10, int i11) {
            this.mObservable.f(i10, i11);
        }

        public final void notifyItemRangeRemoved(int i10, int i11) {
            this.mObservable.g(i10, i11);
        }

        public final void notifyItemRemoved(int i10) {
            this.mObservable.g(i10, 1);
        }

        public abstract void onBindViewHolder(VH vh2, int i10);

        public void onBindViewHolder(VH vh2, int i10, List<Object> list) {
            onBindViewHolder(vh2, i10);
        }

        public abstract VH onCreateViewHolder(ViewGroup viewGroup, int i10);

        public boolean onFailedToRecycleView(VH vh2) {
            return false;
        }

        public void registerAdapterDataObserver(i iVar) {
            this.mObservable.registerObserver(iVar);
        }

        public void setHasStableIds(boolean z10) {
            if (!hasObservers()) {
                this.mHasStableIds = z10;
                return;
            }
            throw new IllegalStateException("Cannot change whether this adapter has stable IDs while the adapter has registered observers.");
        }

        public void setStateRestorationPolicy(StateRestorationPolicy stateRestorationPolicy) {
            this.mStateRestorationPolicy = stateRestorationPolicy;
            this.mObservable.h();
        }

        public void unregisterAdapterDataObserver(i iVar) {
            this.mObservable.unregisterObserver(iVar);
        }

        public final void notifyItemChanged(int i10, Object obj) {
            this.mObservable.e(i10, 1, obj);
        }

        public final void notifyItemRangeChanged(int i10, int i11, Object obj) {
            this.mObservable.e(i10, i11, obj);
        }

        public void onAttachedToRecyclerView(RecyclerView recyclerView) {
        }

        public void onDetachedFromRecyclerView(RecyclerView recyclerView) {
        }

        public void onViewAttachedToWindow(VH vh2) {
        }

        public void onViewDetachedFromWindow(VH vh2) {
        }

        public void onViewRecycled(VH vh2) {
        }
    }

    /* loaded from: classes.dex */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            RecyclerView recyclerView = RecyclerView.this;
            if (recyclerView.f6126w && !recyclerView.isLayoutRequested()) {
                RecyclerView recyclerView2 = RecyclerView.this;
                if (!recyclerView2.f6120t) {
                    recyclerView2.requestLayout();
                } else if (recyclerView2.f6132z) {
                    recyclerView2.f6130y = true;
                } else {
                    recyclerView2.y();
                }
            }
        }
    }

    /* loaded from: classes.dex */
    public static class a0 {

        /* renamed from: b  reason: collision with root package name */
        private SparseArray<Object> f6136b;

        /* renamed from: m  reason: collision with root package name */
        int f6147m;

        /* renamed from: n  reason: collision with root package name */
        long f6148n;

        /* renamed from: o  reason: collision with root package name */
        int f6149o;

        /* renamed from: p  reason: collision with root package name */
        int f6150p;

        /* renamed from: q  reason: collision with root package name */
        int f6151q;

        /* renamed from: a  reason: collision with root package name */
        int f6135a = -1;

        /* renamed from: c  reason: collision with root package name */
        int f6137c = 0;

        /* renamed from: d  reason: collision with root package name */
        int f6138d = 0;

        /* renamed from: e  reason: collision with root package name */
        int f6139e = 1;

        /* renamed from: f  reason: collision with root package name */
        int f6140f = 0;

        /* renamed from: g  reason: collision with root package name */
        boolean f6141g = false;

        /* renamed from: h  reason: collision with root package name */
        boolean f6142h = false;

        /* renamed from: i  reason: collision with root package name */
        boolean f6143i = false;

        /* renamed from: j  reason: collision with root package name */
        boolean f6144j = false;

        /* renamed from: k  reason: collision with root package name */
        boolean f6145k = false;

        /* renamed from: l  reason: collision with root package name */
        boolean f6146l = false;

        void a(int i10) {
            if ((this.f6139e & i10) != 0) {
                return;
            }
            throw new IllegalStateException("Layout state should be one of " + Integer.toBinaryString(i10) + " but it is " + Integer.toBinaryString(this.f6139e));
        }

        public int b() {
            if (this.f6142h) {
                return this.f6137c - this.f6138d;
            }
            return this.f6140f;
        }

        public int c() {
            return this.f6135a;
        }

        public boolean d() {
            if (this.f6135a != -1) {
                return true;
            }
            return false;
        }

        public boolean e() {
            return this.f6142h;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public void f(Adapter adapter) {
            this.f6139e = 1;
            this.f6140f = adapter.getItemCount();
            this.f6142h = false;
            this.f6143i = false;
            this.f6144j = false;
        }

        public boolean g() {
            return this.f6146l;
        }

        public String toString() {
            return "State{mTargetPosition=" + this.f6135a + ", mData=" + this.f6136b + ", mItemCount=" + this.f6140f + ", mIsMeasuring=" + this.f6144j + ", mPreviousLayoutItemCount=" + this.f6137c + ", mDeletedInvisibleItemCountSincePreviousLayout=" + this.f6138d + ", mStructureChanged=" + this.f6141g + ", mInPreLayout=" + this.f6142h + ", mRunSimpleAnimations=" + this.f6145k + ", mRunPredictiveAnimations=" + this.f6146l + '}';
        }
    }

    /* loaded from: classes.dex */
    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            l lVar = RecyclerView.this.O;
            if (lVar != null) {
                lVar.runPendingAnimations();
            }
            RecyclerView.this.f6113p0 = false;
        }
    }

    /* loaded from: classes.dex */
    static class b0 extends k {
        b0() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.k
        protected EdgeEffect a(RecyclerView recyclerView, int i10) {
            return new EdgeEffect(recyclerView.getContext());
        }
    }

    /* loaded from: classes.dex */
    class c implements Interpolator {
        c() {
        }

        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f10) {
            float f11 = f10 - 1.0f;
            return (f11 * f11 * f11 * f11 * f11) + 1.0f;
        }
    }

    /* loaded from: classes.dex */
    public static abstract class c0 {
    }

    /* loaded from: classes.dex */
    class d implements b0.b {
        d() {
        }

        @Override // androidx.recyclerview.widget.b0.b
        public void a(e0 e0Var, l.c cVar, l.c cVar2) {
            RecyclerView.this.m(e0Var, cVar, cVar2);
        }

        @Override // androidx.recyclerview.widget.b0.b
        public void b(e0 e0Var) {
            RecyclerView recyclerView = RecyclerView.this;
            recyclerView.f6108n.v1(e0Var.itemView, recyclerView.f6086c);
        }

        @Override // androidx.recyclerview.widget.b0.b
        public void c(e0 e0Var, l.c cVar, l.c cVar2) {
            RecyclerView.this.f6086c.O(e0Var);
            RecyclerView.this.o(e0Var, cVar, cVar2);
        }

        @Override // androidx.recyclerview.widget.b0.b
        public void d(e0 e0Var, l.c cVar, l.c cVar2) {
            e0Var.setIsRecyclable(false);
            RecyclerView recyclerView = RecyclerView.this;
            if (recyclerView.F) {
                if (recyclerView.O.animateChange(e0Var, e0Var, cVar, cVar2)) {
                    RecyclerView.this.V0();
                }
            } else if (recyclerView.O.animatePersistence(e0Var, cVar, cVar2)) {
                RecyclerView.this.V0();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class d0 implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        private int f6154a;

        /* renamed from: b  reason: collision with root package name */
        private int f6155b;

        /* renamed from: c  reason: collision with root package name */
        OverScroller f6156c;

        /* renamed from: d  reason: collision with root package name */
        Interpolator f6157d;

        /* renamed from: e  reason: collision with root package name */
        private boolean f6158e;

        /* renamed from: f  reason: collision with root package name */
        private boolean f6159f;

        d0() {
            Interpolator interpolator = RecyclerView.M0;
            this.f6157d = interpolator;
            this.f6158e = false;
            this.f6159f = false;
            this.f6156c = new OverScroller(RecyclerView.this.getContext(), interpolator);
        }

        private int a(int i10, int i11) {
            boolean z10;
            int height;
            int abs = Math.abs(i10);
            int abs2 = Math.abs(i11);
            if (abs > abs2) {
                z10 = true;
            } else {
                z10 = false;
            }
            RecyclerView recyclerView = RecyclerView.this;
            if (z10) {
                height = recyclerView.getWidth();
            } else {
                height = recyclerView.getHeight();
            }
            if (!z10) {
                abs = abs2;
            }
            return Math.min((int) (((abs / height) + 1.0f) * 300.0f), 2000);
        }

        private void c() {
            RecyclerView.this.removeCallbacks(this);
            g1.h0(RecyclerView.this, this);
        }

        public void b(int i10, int i11) {
            RecyclerView.this.setScrollState(2);
            this.f6155b = 0;
            this.f6154a = 0;
            Interpolator interpolator = this.f6157d;
            Interpolator interpolator2 = RecyclerView.M0;
            if (interpolator != interpolator2) {
                this.f6157d = interpolator2;
                this.f6156c = new OverScroller(RecyclerView.this.getContext(), interpolator2);
            }
            this.f6156c.fling(0, 0, i10, i11, Integer.MIN_VALUE, Integer.MAX_VALUE, Integer.MIN_VALUE, Integer.MAX_VALUE);
            d();
        }

        void d() {
            if (this.f6158e) {
                this.f6159f = true;
            } else {
                c();
            }
        }

        public void e(int i10, int i11, int i12, Interpolator interpolator) {
            if (i12 == Integer.MIN_VALUE) {
                i12 = a(i10, i11);
            }
            int i13 = i12;
            if (interpolator == null) {
                interpolator = RecyclerView.M0;
            }
            if (this.f6157d != interpolator) {
                this.f6157d = interpolator;
                this.f6156c = new OverScroller(RecyclerView.this.getContext(), interpolator);
            }
            this.f6155b = 0;
            this.f6154a = 0;
            RecyclerView.this.setScrollState(2);
            this.f6156c.startScroll(0, 0, i10, i11, i13);
            d();
        }

        public void f() {
            RecyclerView.this.removeCallbacks(this);
            this.f6156c.abortAnimation();
        }

        @Override // java.lang.Runnable
        public void run() {
            int i10;
            int i11;
            boolean z10;
            boolean z11;
            boolean z12;
            boolean z13;
            int i12;
            RecyclerView recyclerView = RecyclerView.this;
            if (recyclerView.f6108n == null) {
                f();
                return;
            }
            this.f6159f = false;
            this.f6158e = true;
            recyclerView.y();
            OverScroller overScroller = this.f6156c;
            if (overScroller.computeScrollOffset()) {
                int currX = overScroller.getCurrX();
                int currY = overScroller.getCurrY();
                int i13 = currX - this.f6154a;
                int i14 = currY - this.f6155b;
                this.f6154a = currX;
                this.f6155b = currY;
                int v10 = RecyclerView.this.v(i13);
                int x10 = RecyclerView.this.x(i14);
                RecyclerView recyclerView2 = RecyclerView.this;
                int[] iArr = recyclerView2.f6127w0;
                iArr[0] = 0;
                iArr[1] = 0;
                if (recyclerView2.J(v10, x10, iArr, null, 1)) {
                    int[] iArr2 = RecyclerView.this.f6127w0;
                    v10 -= iArr2[0];
                    x10 -= iArr2[1];
                }
                if (RecyclerView.this.getOverScrollMode() != 2) {
                    RecyclerView.this.u(v10, x10);
                }
                RecyclerView recyclerView3 = RecyclerView.this;
                if (recyclerView3.f6106m != null) {
                    int[] iArr3 = recyclerView3.f6127w0;
                    iArr3[0] = 0;
                    iArr3[1] = 0;
                    recyclerView3.s1(v10, x10, iArr3);
                    RecyclerView recyclerView4 = RecyclerView.this;
                    int[] iArr4 = recyclerView4.f6127w0;
                    i11 = iArr4[0];
                    i10 = iArr4[1];
                    v10 -= i11;
                    x10 -= i10;
                    z zVar = recyclerView4.f6108n.f6175g;
                    if (zVar != null && !zVar.isPendingInitialRun() && zVar.isRunning()) {
                        int b10 = RecyclerView.this.f6101j0.b();
                        if (b10 == 0) {
                            zVar.stop();
                        } else if (zVar.getTargetPosition() >= b10) {
                            zVar.setTargetPosition(b10 - 1);
                            zVar.onAnimation(i11, i10);
                        } else {
                            zVar.onAnimation(i11, i10);
                        }
                    }
                } else {
                    i10 = 0;
                    i11 = 0;
                }
                if (!RecyclerView.this.f6114q.isEmpty()) {
                    RecyclerView.this.invalidate();
                }
                RecyclerView recyclerView5 = RecyclerView.this;
                int[] iArr5 = recyclerView5.f6127w0;
                iArr5[0] = 0;
                iArr5[1] = 0;
                recyclerView5.K(i11, i10, v10, x10, null, 1, iArr5);
                RecyclerView recyclerView6 = RecyclerView.this;
                int[] iArr6 = recyclerView6.f6127w0;
                int i15 = v10 - iArr6[0];
                int i16 = x10 - iArr6[1];
                if (i11 != 0 || i10 != 0) {
                    recyclerView6.M(i11, i10);
                }
                if (!RecyclerView.this.awakenScrollBars()) {
                    RecyclerView.this.invalidate();
                }
                if (overScroller.getCurrX() == overScroller.getFinalX()) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (overScroller.getCurrY() == overScroller.getFinalY()) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                if (!overScroller.isFinished() && ((!z10 && i15 == 0) || (!z11 && i16 == 0))) {
                    z12 = false;
                } else {
                    z12 = true;
                }
                z zVar2 = RecyclerView.this.f6108n.f6175g;
                if (zVar2 != null && zVar2.isPendingInitialRun()) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                if (!z13 && z12) {
                    if (RecyclerView.this.getOverScrollMode() != 2) {
                        int currVelocity = (int) overScroller.getCurrVelocity();
                        if (i15 < 0) {
                            i12 = -currVelocity;
                        } else if (i15 > 0) {
                            i12 = currVelocity;
                        } else {
                            i12 = 0;
                        }
                        if (i16 < 0) {
                            currVelocity = -currVelocity;
                        } else if (i16 <= 0) {
                            currVelocity = 0;
                        }
                        RecyclerView.this.b(i12, currVelocity);
                    }
                    if (RecyclerView.I0) {
                        RecyclerView.this.f6099i0.b();
                    }
                } else {
                    d();
                    RecyclerView recyclerView7 = RecyclerView.this;
                    androidx.recyclerview.widget.k kVar = recyclerView7.f6097h0;
                    if (kVar != null) {
                        kVar.f(recyclerView7, i11, i10);
                    }
                }
            }
            z zVar3 = RecyclerView.this.f6108n.f6175g;
            if (zVar3 != null && zVar3.isPendingInitialRun()) {
                zVar3.onAnimation(0, 0);
            }
            this.f6158e = false;
            if (this.f6159f) {
                c();
                return;
            }
            RecyclerView.this.setScrollState(0);
            RecyclerView.this.H1(1);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class e implements f.b {
        e() {
        }

        @Override // androidx.recyclerview.widget.f.b
        public View a(int i10) {
            return RecyclerView.this.getChildAt(i10);
        }

        @Override // androidx.recyclerview.widget.f.b
        public void b(View view) {
            e0 l02 = RecyclerView.l0(view);
            if (l02 != null) {
                l02.onEnteredHiddenState(RecyclerView.this);
            }
        }

        @Override // androidx.recyclerview.widget.f.b
        public int c() {
            return RecyclerView.this.getChildCount();
        }

        @Override // androidx.recyclerview.widget.f.b
        public e0 d(View view) {
            return RecyclerView.l0(view);
        }

        @Override // androidx.recyclerview.widget.f.b
        public void e(int i10) {
            e0 l02;
            View a10 = a(i10);
            if (a10 != null && (l02 = RecyclerView.l0(a10)) != null) {
                if (l02.isTmpDetached() && !l02.shouldIgnore()) {
                    throw new IllegalArgumentException("called detach on an already detached child " + l02 + RecyclerView.this.T());
                }
                l02.addFlags(256);
            }
            RecyclerView.this.detachViewFromParent(i10);
        }

        @Override // androidx.recyclerview.widget.f.b
        public void f(View view, int i10) {
            RecyclerView.this.addView(view, i10);
            RecyclerView.this.C(view);
        }

        @Override // androidx.recyclerview.widget.f.b
        public void g() {
            int c10 = c();
            for (int i10 = 0; i10 < c10; i10++) {
                View a10 = a(i10);
                RecyclerView.this.D(a10);
                a10.clearAnimation();
            }
            RecyclerView.this.removeAllViews();
        }

        @Override // androidx.recyclerview.widget.f.b
        public int h(View view) {
            return RecyclerView.this.indexOfChild(view);
        }

        @Override // androidx.recyclerview.widget.f.b
        public void i(View view) {
            e0 l02 = RecyclerView.l0(view);
            if (l02 != null) {
                l02.onLeftHiddenState(RecyclerView.this);
            }
        }

        @Override // androidx.recyclerview.widget.f.b
        public void j(int i10) {
            View childAt = RecyclerView.this.getChildAt(i10);
            if (childAt != null) {
                RecyclerView.this.D(childAt);
                childAt.clearAnimation();
            }
            RecyclerView.this.removeViewAt(i10);
        }

        @Override // androidx.recyclerview.widget.f.b
        public void k(View view, int i10, ViewGroup.LayoutParams layoutParams) {
            e0 l02 = RecyclerView.l0(view);
            if (l02 != null) {
                if (!l02.isTmpDetached() && !l02.shouldIgnore()) {
                    throw new IllegalArgumentException("Called attach on a child which is not detached: " + l02 + RecyclerView.this.T());
                }
                l02.clearTmpDetachFlag();
            }
            RecyclerView.this.attachViewToParent(view, i10, layoutParams);
        }
    }

    /* loaded from: classes.dex */
    public static abstract class e0 {
        static final int FLAG_ADAPTER_FULLUPDATE = 1024;
        static final int FLAG_ADAPTER_POSITION_UNKNOWN = 512;
        static final int FLAG_APPEARED_IN_PRE_LAYOUT = 4096;
        static final int FLAG_BOUNCED_FROM_HIDDEN_LIST = 8192;
        static final int FLAG_BOUND = 1;
        static final int FLAG_IGNORE = 128;
        static final int FLAG_INVALID = 4;
        static final int FLAG_MOVED = 2048;
        static final int FLAG_NOT_RECYCLABLE = 16;
        static final int FLAG_REMOVED = 8;
        static final int FLAG_RETURNED_FROM_SCRAP = 32;
        static final int FLAG_TMP_DETACHED = 256;
        static final int FLAG_UPDATE = 2;
        private static final List<Object> FULLUPDATE_PAYLOADS = Collections.emptyList();
        static final int PENDING_ACCESSIBILITY_STATE_NOT_SET = -1;
        public final View itemView;
        Adapter<? extends e0> mBindingAdapter;
        int mFlags;
        WeakReference<RecyclerView> mNestedRecyclerView;
        RecyclerView mOwnerRecyclerView;
        int mPosition = -1;
        int mOldPosition = -1;
        long mItemId = -1;
        int mItemViewType = -1;
        int mPreLayoutPosition = -1;
        e0 mShadowedHolder = null;
        e0 mShadowingHolder = null;
        List<Object> mPayloads = null;
        List<Object> mUnmodifiedPayloads = null;
        private int mIsRecyclableCount = 0;
        v mScrapContainer = null;
        boolean mInChangeScrap = false;
        private int mWasImportantForAccessibilityBeforeHidden = 0;
        int mPendingAccessibilityState = -1;

        public e0(View view) {
            if (view != null) {
                this.itemView = view;
                return;
            }
            throw new IllegalArgumentException("itemView may not be null");
        }

        private void createPayloadsIfNeeded() {
            if (this.mPayloads == null) {
                ArrayList arrayList = new ArrayList();
                this.mPayloads = arrayList;
                this.mUnmodifiedPayloads = Collections.unmodifiableList(arrayList);
            }
        }

        void addChangePayload(Object obj) {
            if (obj == null) {
                addFlags(1024);
            } else if ((1024 & this.mFlags) == 0) {
                createPayloadsIfNeeded();
                this.mPayloads.add(obj);
            }
        }

        void addFlags(int i10) {
            this.mFlags = i10 | this.mFlags;
        }

        void clearOldPosition() {
            this.mOldPosition = -1;
            this.mPreLayoutPosition = -1;
        }

        void clearPayload() {
            List<Object> list = this.mPayloads;
            if (list != null) {
                list.clear();
            }
            this.mFlags &= -1025;
        }

        void clearReturnedFromScrapFlag() {
            this.mFlags &= -33;
        }

        void clearTmpDetachFlag() {
            this.mFlags &= -257;
        }

        boolean doesTransientStatePreventRecycling() {
            if ((this.mFlags & 16) == 0 && g1.Q(this.itemView)) {
                return true;
            }
            return false;
        }

        void flagRemovedAndOffsetPosition(int i10, int i11, boolean z10) {
            addFlags(8);
            offsetPosition(i11, z10);
            this.mPosition = i10;
        }

        public final int getAbsoluteAdapterPosition() {
            RecyclerView recyclerView = this.mOwnerRecyclerView;
            if (recyclerView == null) {
                return -1;
            }
            return recyclerView.g0(this);
        }

        @Deprecated
        public final int getAdapterPosition() {
            return getBindingAdapterPosition();
        }

        public final Adapter<? extends e0> getBindingAdapter() {
            return this.mBindingAdapter;
        }

        public final int getBindingAdapterPosition() {
            RecyclerView recyclerView;
            Adapter adapter;
            int g02;
            if (this.mBindingAdapter == null || (recyclerView = this.mOwnerRecyclerView) == null || (adapter = recyclerView.getAdapter()) == null || (g02 = this.mOwnerRecyclerView.g0(this)) == -1) {
                return -1;
            }
            return adapter.findRelativeAdapterPositionIn(this.mBindingAdapter, this, g02);
        }

        public final long getItemId() {
            return this.mItemId;
        }

        public final int getItemViewType() {
            return this.mItemViewType;
        }

        public final int getLayoutPosition() {
            int i10 = this.mPreLayoutPosition;
            if (i10 == -1) {
                return this.mPosition;
            }
            return i10;
        }

        public final int getOldPosition() {
            return this.mOldPosition;
        }

        @Deprecated
        public final int getPosition() {
            int i10 = this.mPreLayoutPosition;
            if (i10 == -1) {
                return this.mPosition;
            }
            return i10;
        }

        List<Object> getUnmodifiedPayloads() {
            if ((this.mFlags & 1024) == 0) {
                List<Object> list = this.mPayloads;
                if (list != null && list.size() != 0) {
                    return this.mUnmodifiedPayloads;
                }
                return FULLUPDATE_PAYLOADS;
            }
            return FULLUPDATE_PAYLOADS;
        }

        boolean hasAnyOfTheFlags(int i10) {
            if ((i10 & this.mFlags) != 0) {
                return true;
            }
            return false;
        }

        boolean isAdapterPositionUnknown() {
            if ((this.mFlags & 512) == 0 && !isInvalid()) {
                return false;
            }
            return true;
        }

        boolean isAttachedToTransitionOverlay() {
            if (this.itemView.getParent() != null && this.itemView.getParent() != this.mOwnerRecyclerView) {
                return true;
            }
            return false;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public boolean isBound() {
            if ((this.mFlags & 1) != 0) {
                return true;
            }
            return false;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public boolean isInvalid() {
            if ((this.mFlags & 4) != 0) {
                return true;
            }
            return false;
        }

        public final boolean isRecyclable() {
            if ((this.mFlags & 16) == 0 && !g1.Q(this.itemView)) {
                return true;
            }
            return false;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public boolean isRemoved() {
            if ((this.mFlags & 8) != 0) {
                return true;
            }
            return false;
        }

        boolean isScrap() {
            if (this.mScrapContainer != null) {
                return true;
            }
            return false;
        }

        boolean isTmpDetached() {
            if ((this.mFlags & 256) != 0) {
                return true;
            }
            return false;
        }

        boolean isUpdated() {
            if ((this.mFlags & 2) != 0) {
                return true;
            }
            return false;
        }

        boolean needsUpdate() {
            if ((this.mFlags & 2) != 0) {
                return true;
            }
            return false;
        }

        void offsetPosition(int i10, boolean z10) {
            if (this.mOldPosition == -1) {
                this.mOldPosition = this.mPosition;
            }
            if (this.mPreLayoutPosition == -1) {
                this.mPreLayoutPosition = this.mPosition;
            }
            if (z10) {
                this.mPreLayoutPosition += i10;
            }
            this.mPosition += i10;
            if (this.itemView.getLayoutParams() != null) {
                ((p) this.itemView.getLayoutParams()).f6195c = true;
            }
        }

        void onEnteredHiddenState(RecyclerView recyclerView) {
            int i10 = this.mPendingAccessibilityState;
            if (i10 != -1) {
                this.mWasImportantForAccessibilityBeforeHidden = i10;
            } else {
                this.mWasImportantForAccessibilityBeforeHidden = g1.z(this.itemView);
            }
            recyclerView.v1(this, 4);
        }

        void onLeftHiddenState(RecyclerView recyclerView) {
            recyclerView.v1(this, this.mWasImportantForAccessibilityBeforeHidden);
            this.mWasImportantForAccessibilityBeforeHidden = 0;
        }

        void resetInternal() {
            this.mFlags = 0;
            this.mPosition = -1;
            this.mOldPosition = -1;
            this.mItemId = -1L;
            this.mPreLayoutPosition = -1;
            this.mIsRecyclableCount = 0;
            this.mShadowedHolder = null;
            this.mShadowingHolder = null;
            clearPayload();
            this.mWasImportantForAccessibilityBeforeHidden = 0;
            this.mPendingAccessibilityState = -1;
            RecyclerView.s(this);
        }

        void saveOldPosition() {
            if (this.mOldPosition == -1) {
                this.mOldPosition = this.mPosition;
            }
        }

        void setFlags(int i10, int i11) {
            this.mFlags = (i10 & i11) | (this.mFlags & (~i11));
        }

        public final void setIsRecyclable(boolean z10) {
            int i10;
            int i11 = this.mIsRecyclableCount;
            if (z10) {
                i10 = i11 - 1;
            } else {
                i10 = i11 + 1;
            }
            this.mIsRecyclableCount = i10;
            if (i10 < 0) {
                this.mIsRecyclableCount = 0;
                Log.e("View", "isRecyclable decremented below 0: unmatched pair of setIsRecyable() calls for " + this);
            } else if (!z10 && i10 == 1) {
                this.mFlags |= 16;
            } else if (z10 && i10 == 0) {
                this.mFlags &= -17;
            }
        }

        void setScrapContainer(v vVar, boolean z10) {
            this.mScrapContainer = vVar;
            this.mInChangeScrap = z10;
        }

        boolean shouldBeKeptAsChild() {
            if ((this.mFlags & 16) != 0) {
                return true;
            }
            return false;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public boolean shouldIgnore() {
            if ((this.mFlags & 128) != 0) {
                return true;
            }
            return false;
        }

        void stopIgnoring() {
            this.mFlags &= -129;
        }

        public String toString() {
            String simpleName;
            String str;
            if (getClass().isAnonymousClass()) {
                simpleName = "ViewHolder";
            } else {
                simpleName = getClass().getSimpleName();
            }
            StringBuilder sb2 = new StringBuilder(simpleName + "{" + Integer.toHexString(hashCode()) + " position=" + this.mPosition + " id=" + this.mItemId + ", oldPos=" + this.mOldPosition + ", pLpos:" + this.mPreLayoutPosition);
            if (isScrap()) {
                sb2.append(" scrap ");
                if (this.mInChangeScrap) {
                    str = "[changeScrap]";
                } else {
                    str = "[attachedScrap]";
                }
                sb2.append(str);
            }
            if (isInvalid()) {
                sb2.append(" invalid");
            }
            if (!isBound()) {
                sb2.append(" unbound");
            }
            if (needsUpdate()) {
                sb2.append(" update");
            }
            if (isRemoved()) {
                sb2.append(" removed");
            }
            if (shouldIgnore()) {
                sb2.append(" ignored");
            }
            if (isTmpDetached()) {
                sb2.append(" tmpDetached");
            }
            if (!isRecyclable()) {
                sb2.append(" not recyclable(" + this.mIsRecyclableCount + ")");
            }
            if (isAdapterPositionUnknown()) {
                sb2.append(" undefined adapter position");
            }
            if (this.itemView.getParent() == null) {
                sb2.append(" no parent");
            }
            sb2.append("}");
            return sb2.toString();
        }

        void unScrap() {
            this.mScrapContainer.O(this);
        }

        boolean wasReturnedFromScrap() {
            if ((this.mFlags & 32) != 0) {
                return true;
            }
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class f implements a.InterfaceC0091a {
        f() {
        }

        @Override // androidx.recyclerview.widget.a.InterfaceC0091a
        public void a(int i10, int i11) {
            RecyclerView.this.L0(i10, i11);
            RecyclerView.this.f6107m0 = true;
        }

        @Override // androidx.recyclerview.widget.a.InterfaceC0091a
        public void b(a.b bVar) {
            i(bVar);
        }

        @Override // androidx.recyclerview.widget.a.InterfaceC0091a
        public void c(a.b bVar) {
            i(bVar);
        }

        @Override // androidx.recyclerview.widget.a.InterfaceC0091a
        public void d(int i10, int i11) {
            RecyclerView.this.M0(i10, i11, false);
            RecyclerView.this.f6107m0 = true;
        }

        @Override // androidx.recyclerview.widget.a.InterfaceC0091a
        public void e(int i10, int i11, Object obj) {
            RecyclerView.this.K1(i10, i11, obj);
            RecyclerView.this.f6109n0 = true;
        }

        @Override // androidx.recyclerview.widget.a.InterfaceC0091a
        public e0 f(int i10) {
            e0 e02 = RecyclerView.this.e0(i10, true);
            if (e02 == null || RecyclerView.this.f6092f.n(e02.itemView)) {
                return null;
            }
            return e02;
        }

        @Override // androidx.recyclerview.widget.a.InterfaceC0091a
        public void g(int i10, int i11) {
            RecyclerView.this.K0(i10, i11);
            RecyclerView.this.f6107m0 = true;
        }

        @Override // androidx.recyclerview.widget.a.InterfaceC0091a
        public void h(int i10, int i11) {
            RecyclerView.this.M0(i10, i11, true);
            RecyclerView recyclerView = RecyclerView.this;
            recyclerView.f6107m0 = true;
            recyclerView.f6101j0.f6138d += i11;
        }

        void i(a.b bVar) {
            int i10 = bVar.f6269a;
            if (i10 != 1) {
                if (i10 != 2) {
                    if (i10 != 4) {
                        if (i10 == 8) {
                            RecyclerView recyclerView = RecyclerView.this;
                            recyclerView.f6108n.b1(recyclerView, bVar.f6270b, bVar.f6272d, 1);
                            return;
                        }
                        return;
                    }
                    RecyclerView recyclerView2 = RecyclerView.this;
                    recyclerView2.f6108n.e1(recyclerView2, bVar.f6270b, bVar.f6272d, bVar.f6271c);
                    return;
                }
                RecyclerView recyclerView3 = RecyclerView.this;
                recyclerView3.f6108n.c1(recyclerView3, bVar.f6270b, bVar.f6272d);
                return;
            }
            RecyclerView recyclerView4 = RecyclerView.this;
            recyclerView4.f6108n.Z0(recyclerView4, bVar.f6270b, bVar.f6272d);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static /* synthetic */ class g {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f6163a;

        static {
            int[] iArr = new int[Adapter.StateRestorationPolicy.values().length];
            f6163a = iArr;
            try {
                iArr[Adapter.StateRestorationPolicy.PREVENT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f6163a[Adapter.StateRestorationPolicy.PREVENT_WHEN_EMPTY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class h extends Observable<i> {
        h() {
        }

        public boolean a() {
            return !((Observable) this).mObservers.isEmpty();
        }

        public void b() {
            for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
                ((i) ((Observable) this).mObservers.get(size)).a();
            }
        }

        public void c(int i10, int i11) {
            for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
                ((i) ((Observable) this).mObservers.get(size)).e(i10, i11, 1);
            }
        }

        public void d(int i10, int i11) {
            e(i10, i11, null);
        }

        public void e(int i10, int i11, Object obj) {
            for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
                ((i) ((Observable) this).mObservers.get(size)).c(i10, i11, obj);
            }
        }

        public void f(int i10, int i11) {
            for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
                ((i) ((Observable) this).mObservers.get(size)).d(i10, i11);
            }
        }

        public void g(int i10, int i11) {
            for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
                ((i) ((Observable) this).mObservers.get(size)).f(i10, i11);
            }
        }

        public void h() {
            for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
                ((i) ((Observable) this).mObservers.get(size)).g();
            }
        }
    }

    /* loaded from: classes.dex */
    public interface j {
        int a(int i10, int i11);
    }

    /* loaded from: classes.dex */
    public static class k {
        protected EdgeEffect a(RecyclerView recyclerView, int i10) {
            throw null;
        }
    }

    /* loaded from: classes.dex */
    public static abstract class l {
        public static final int FLAG_APPEARED_IN_PRE_LAYOUT = 4096;
        public static final int FLAG_CHANGED = 2;
        public static final int FLAG_INVALIDATED = 4;
        public static final int FLAG_MOVED = 2048;
        public static final int FLAG_REMOVED = 8;
        private b mListener = null;
        private ArrayList<a> mFinishedListeners = new ArrayList<>();
        private long mAddDuration = 120;
        private long mRemoveDuration = 120;
        private long mMoveDuration = 250;
        private long mChangeDuration = 250;

        /* loaded from: classes.dex */
        public interface a {
            void a();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* loaded from: classes.dex */
        public interface b {
            void a(e0 e0Var);
        }

        /* loaded from: classes.dex */
        public static class c {

            /* renamed from: a  reason: collision with root package name */
            public int f6164a;

            /* renamed from: b  reason: collision with root package name */
            public int f6165b;

            /* renamed from: c  reason: collision with root package name */
            public int f6166c;

            /* renamed from: d  reason: collision with root package name */
            public int f6167d;

            public c a(e0 e0Var) {
                return b(e0Var, 0);
            }

            public c b(e0 e0Var, int i10) {
                View view = e0Var.itemView;
                this.f6164a = view.getLeft();
                this.f6165b = view.getTop();
                this.f6166c = view.getRight();
                this.f6167d = view.getBottom();
                return this;
            }
        }

        static int buildAdapterChangeFlagsForAnimations(e0 e0Var) {
            int i10 = e0Var.mFlags & 14;
            if (e0Var.isInvalid()) {
                return 4;
            }
            if ((i10 & 4) == 0) {
                int oldPosition = e0Var.getOldPosition();
                int absoluteAdapterPosition = e0Var.getAbsoluteAdapterPosition();
                if (oldPosition != -1 && absoluteAdapterPosition != -1 && oldPosition != absoluteAdapterPosition) {
                    return i10 | 2048;
                }
                return i10;
            }
            return i10;
        }

        public abstract boolean animateAppearance(e0 e0Var, c cVar, c cVar2);

        public abstract boolean animateChange(e0 e0Var, e0 e0Var2, c cVar, c cVar2);

        public abstract boolean animateDisappearance(e0 e0Var, c cVar, c cVar2);

        public abstract boolean animatePersistence(e0 e0Var, c cVar, c cVar2);

        public boolean canReuseUpdatedViewHolder(e0 e0Var) {
            return true;
        }

        public final void dispatchAnimationFinished(e0 e0Var) {
            onAnimationFinished(e0Var);
            b bVar = this.mListener;
            if (bVar != null) {
                bVar.a(e0Var);
            }
        }

        public final void dispatchAnimationStarted(e0 e0Var) {
            onAnimationStarted(e0Var);
        }

        public final void dispatchAnimationsFinished() {
            int size = this.mFinishedListeners.size();
            for (int i10 = 0; i10 < size; i10++) {
                this.mFinishedListeners.get(i10).a();
            }
            this.mFinishedListeners.clear();
        }

        public abstract void endAnimation(e0 e0Var);

        public abstract void endAnimations();

        public long getAddDuration() {
            return this.mAddDuration;
        }

        public long getChangeDuration() {
            return this.mChangeDuration;
        }

        public long getMoveDuration() {
            return this.mMoveDuration;
        }

        public long getRemoveDuration() {
            return this.mRemoveDuration;
        }

        public abstract boolean isRunning();

        public final boolean isRunning(a aVar) {
            boolean isRunning = isRunning();
            if (aVar != null) {
                if (!isRunning) {
                    aVar.a();
                } else {
                    this.mFinishedListeners.add(aVar);
                }
            }
            return isRunning;
        }

        public c obtainHolderInfo() {
            return new c();
        }

        public c recordPostLayoutInformation(a0 a0Var, e0 e0Var) {
            return obtainHolderInfo().a(e0Var);
        }

        public c recordPreLayoutInformation(a0 a0Var, e0 e0Var, int i10, List<Object> list) {
            return obtainHolderInfo().a(e0Var);
        }

        public abstract void runPendingAnimations();

        public void setAddDuration(long j10) {
            this.mAddDuration = j10;
        }

        public void setChangeDuration(long j10) {
            this.mChangeDuration = j10;
        }

        void setListener(b bVar) {
            this.mListener = bVar;
        }

        public void setMoveDuration(long j10) {
            this.mMoveDuration = j10;
        }

        public void setRemoveDuration(long j10) {
            this.mRemoveDuration = j10;
        }

        public boolean canReuseUpdatedViewHolder(e0 e0Var, List<Object> list) {
            return canReuseUpdatedViewHolder(e0Var);
        }

        public void onAnimationFinished(e0 e0Var) {
        }

        public void onAnimationStarted(e0 e0Var) {
        }
    }

    /* loaded from: classes.dex */
    private class m implements l.b {
        m() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.l.b
        public void a(e0 e0Var) {
            e0Var.setIsRecyclable(true);
            if (e0Var.mShadowedHolder != null && e0Var.mShadowingHolder == null) {
                e0Var.mShadowedHolder = null;
            }
            e0Var.mShadowingHolder = null;
            if (!e0Var.shouldBeKeptAsChild() && !RecyclerView.this.g1(e0Var.itemView) && e0Var.isTmpDetached()) {
                RecyclerView.this.removeDetachedView(e0Var.itemView, false);
            }
        }
    }

    /* loaded from: classes.dex */
    public static abstract class n {
        @Deprecated
        public void getItemOffsets(Rect rect, int i10, RecyclerView recyclerView) {
            rect.set(0, 0, 0, 0);
        }

        @Deprecated
        public void onDraw(Canvas canvas, RecyclerView recyclerView) {
        }

        @Deprecated
        public void onDrawOver(Canvas canvas, RecyclerView recyclerView) {
        }

        public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, a0 a0Var) {
            getItemOffsets(rect, ((p) view.getLayoutParams()).a(), recyclerView);
        }

        public void onDraw(Canvas canvas, RecyclerView recyclerView, a0 a0Var) {
            onDraw(canvas, recyclerView);
        }

        public void onDrawOver(Canvas canvas, RecyclerView recyclerView, a0 a0Var) {
            onDrawOver(canvas, recyclerView);
        }
    }

    /* loaded from: classes.dex */
    public interface q {
        void b(View view);

        void d(View view);
    }

    /* loaded from: classes.dex */
    public static abstract class r {
        public abstract boolean a(int i10, int i11);
    }

    /* loaded from: classes.dex */
    public interface s {
        void a(RecyclerView recyclerView, MotionEvent motionEvent);

        boolean c(RecyclerView recyclerView, MotionEvent motionEvent);

        void e(boolean z10);
    }

    /* loaded from: classes.dex */
    public static class u {

        /* renamed from: a  reason: collision with root package name */
        SparseArray<a> f6197a = new SparseArray<>();

        /* renamed from: b  reason: collision with root package name */
        int f6198b = 0;

        /* renamed from: c  reason: collision with root package name */
        Set<Adapter<?>> f6199c = Collections.newSetFromMap(new IdentityHashMap());

        /* JADX INFO: Access modifiers changed from: package-private */
        /* loaded from: classes.dex */
        public static class a {

            /* renamed from: a  reason: collision with root package name */
            final ArrayList<e0> f6200a = new ArrayList<>();

            /* renamed from: b  reason: collision with root package name */
            int f6201b = 5;

            /* renamed from: c  reason: collision with root package name */
            long f6202c = 0;

            /* renamed from: d  reason: collision with root package name */
            long f6203d = 0;

            a() {
            }
        }

        private a i(int i10) {
            a aVar = this.f6197a.get(i10);
            if (aVar == null) {
                a aVar2 = new a();
                this.f6197a.put(i10, aVar2);
                return aVar2;
            }
            return aVar;
        }

        void a() {
            this.f6198b++;
        }

        void b(Adapter<?> adapter) {
            this.f6199c.add(adapter);
        }

        public void c() {
            for (int i10 = 0; i10 < this.f6197a.size(); i10++) {
                a valueAt = this.f6197a.valueAt(i10);
                Iterator<e0> it2 = valueAt.f6200a.iterator();
                while (it2.hasNext()) {
                    z0.a.a(it2.next().itemView);
                }
                valueAt.f6200a.clear();
            }
        }

        void d() {
            this.f6198b--;
        }

        void e(Adapter<?> adapter, boolean z10) {
            this.f6199c.remove(adapter);
            if (this.f6199c.size() == 0 && !z10) {
                for (int i10 = 0; i10 < this.f6197a.size(); i10++) {
                    SparseArray<a> sparseArray = this.f6197a;
                    ArrayList<e0> arrayList = sparseArray.get(sparseArray.keyAt(i10)).f6200a;
                    for (int i11 = 0; i11 < arrayList.size(); i11++) {
                        z0.a.a(arrayList.get(i11).itemView);
                    }
                }
            }
        }

        void f(int i10, long j10) {
            a i11 = i(i10);
            i11.f6203d = l(i11.f6203d, j10);
        }

        void g(int i10, long j10) {
            a i11 = i(i10);
            i11.f6202c = l(i11.f6202c, j10);
        }

        public e0 h(int i10) {
            a aVar = this.f6197a.get(i10);
            if (aVar != null && !aVar.f6200a.isEmpty()) {
                ArrayList<e0> arrayList = aVar.f6200a;
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    if (!arrayList.get(size).isAttachedToTransitionOverlay()) {
                        return arrayList.remove(size);
                    }
                }
                return null;
            }
            return null;
        }

        void j(Adapter<?> adapter, Adapter<?> adapter2, boolean z10) {
            if (adapter != null) {
                d();
            }
            if (!z10 && this.f6198b == 0) {
                c();
            }
            if (adapter2 != null) {
                a();
            }
        }

        public void k(e0 e0Var) {
            int itemViewType = e0Var.getItemViewType();
            ArrayList<e0> arrayList = i(itemViewType).f6200a;
            if (this.f6197a.get(itemViewType).f6201b <= arrayList.size()) {
                z0.a.a(e0Var.itemView);
                return;
            }
            e0Var.resetInternal();
            arrayList.add(e0Var);
        }

        long l(long j10, long j11) {
            if (j10 == 0) {
                return j11;
            }
            return ((j10 / 4) * 3) + (j11 / 4);
        }

        public void m(int i10, int i11) {
            a i12 = i(i10);
            i12.f6201b = i11;
            ArrayList<e0> arrayList = i12.f6200a;
            while (arrayList.size() > i11) {
                arrayList.remove(arrayList.size() - 1);
            }
        }

        boolean n(int i10, long j10, long j11) {
            long j12 = i(i10).f6203d;
            if (j12 != 0 && j10 + j12 >= j11) {
                return false;
            }
            return true;
        }

        boolean o(int i10, long j10, long j11) {
            long j12 = i(i10).f6202c;
            if (j12 != 0 && j10 + j12 >= j11) {
                return false;
            }
            return true;
        }
    }

    /* loaded from: classes.dex */
    public interface w {
        void a(e0 e0Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public class x extends i {
        x() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.i
        public void a() {
            RecyclerView.this.p(null);
            RecyclerView recyclerView = RecyclerView.this;
            recyclerView.f6101j0.f6141g = true;
            recyclerView.Y0(true);
            if (!RecyclerView.this.f6090e.p()) {
                RecyclerView.this.requestLayout();
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.i
        public void c(int i10, int i11, Object obj) {
            RecyclerView.this.p(null);
            if (RecyclerView.this.f6090e.r(i10, i11, obj)) {
                h();
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.i
        public void d(int i10, int i11) {
            RecyclerView.this.p(null);
            if (RecyclerView.this.f6090e.s(i10, i11)) {
                h();
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.i
        public void e(int i10, int i11, int i12) {
            RecyclerView.this.p(null);
            if (RecyclerView.this.f6090e.t(i10, i11, i12)) {
                h();
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.i
        public void f(int i10, int i11) {
            RecyclerView.this.p(null);
            if (RecyclerView.this.f6090e.u(i10, i11)) {
                h();
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.i
        public void g() {
            Adapter adapter;
            RecyclerView recyclerView = RecyclerView.this;
            if (recyclerView.f6088d != null && (adapter = recyclerView.f6106m) != null && adapter.canRestoreState()) {
                RecyclerView.this.requestLayout();
            }
        }

        void h() {
            if (RecyclerView.H0) {
                RecyclerView recyclerView = RecyclerView.this;
                if (recyclerView.f6122u && recyclerView.f6120t) {
                    g1.h0(recyclerView, recyclerView.f6098i);
                    return;
                }
            }
            RecyclerView recyclerView2 = RecyclerView.this;
            recyclerView2.C = true;
            recyclerView2.requestLayout();
        }
    }

    /* loaded from: classes.dex */
    public static abstract class z {
        private o mLayoutManager;
        private boolean mPendingInitialRun;
        private RecyclerView mRecyclerView;
        private boolean mRunning;
        private boolean mStarted;
        private View mTargetView;
        private int mTargetPosition = -1;
        private final a mRecyclingAction = new a(0, 0);

        /* loaded from: classes.dex */
        public static class a {

            /* renamed from: a  reason: collision with root package name */
            private int f6214a;

            /* renamed from: b  reason: collision with root package name */
            private int f6215b;

            /* renamed from: c  reason: collision with root package name */
            private int f6216c;

            /* renamed from: d  reason: collision with root package name */
            private int f6217d;

            /* renamed from: e  reason: collision with root package name */
            private Interpolator f6218e;

            /* renamed from: f  reason: collision with root package name */
            private boolean f6219f;

            /* renamed from: g  reason: collision with root package name */
            private int f6220g;

            public a(int i10, int i11) {
                this(i10, i11, Integer.MIN_VALUE, null);
            }

            private void e() {
                if (this.f6218e != null && this.f6216c < 1) {
                    throw new IllegalStateException("If you provide an interpolator, you must set a positive duration");
                }
                if (this.f6216c >= 1) {
                    return;
                }
                throw new IllegalStateException("Scroll duration must be a positive number");
            }

            boolean a() {
                if (this.f6217d >= 0) {
                    return true;
                }
                return false;
            }

            public void b(int i10) {
                this.f6217d = i10;
            }

            void c(RecyclerView recyclerView) {
                int i10 = this.f6217d;
                if (i10 >= 0) {
                    this.f6217d = -1;
                    recyclerView.E0(i10);
                    this.f6219f = false;
                } else if (this.f6219f) {
                    e();
                    recyclerView.f6095g0.e(this.f6214a, this.f6215b, this.f6216c, this.f6218e);
                    int i11 = this.f6220g + 1;
                    this.f6220g = i11;
                    if (i11 > 10) {
                        Log.e("RecyclerView", "Smooth Scroll action is being updated too frequently. Make sure you are not changing it unless necessary");
                    }
                    this.f6219f = false;
                } else {
                    this.f6220g = 0;
                }
            }

            public void d(int i10, int i11, int i12, Interpolator interpolator) {
                this.f6214a = i10;
                this.f6215b = i11;
                this.f6216c = i12;
                this.f6218e = interpolator;
                this.f6219f = true;
            }

            public a(int i10, int i11, int i12, Interpolator interpolator) {
                this.f6217d = -1;
                this.f6219f = false;
                this.f6220g = 0;
                this.f6214a = i10;
                this.f6215b = i11;
                this.f6216c = i12;
                this.f6218e = interpolator;
            }
        }

        /* loaded from: classes.dex */
        public interface b {
            PointF b(int i10);
        }

        public PointF computeScrollVectorForPosition(int i10) {
            o layoutManager = getLayoutManager();
            if (layoutManager instanceof b) {
                return ((b) layoutManager).b(i10);
            }
            Log.w("RecyclerView", "You should override computeScrollVectorForPosition when the LayoutManager does not implement " + b.class.getCanonicalName());
            return null;
        }

        public View findViewByPosition(int i10) {
            return this.mRecyclerView.f6108n.N(i10);
        }

        public int getChildCount() {
            return this.mRecyclerView.f6108n.U();
        }

        public int getChildPosition(View view) {
            return this.mRecyclerView.j0(view);
        }

        public o getLayoutManager() {
            return this.mLayoutManager;
        }

        public int getTargetPosition() {
            return this.mTargetPosition;
        }

        @Deprecated
        public void instantScrollToPosition(int i10) {
            this.mRecyclerView.t1(i10);
        }

        public boolean isPendingInitialRun() {
            return this.mPendingInitialRun;
        }

        public boolean isRunning() {
            return this.mRunning;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        public void normalize(PointF pointF) {
            float f10 = pointF.x;
            float f11 = pointF.y;
            float sqrt = (float) Math.sqrt((f10 * f10) + (f11 * f11));
            pointF.x /= sqrt;
            pointF.y /= sqrt;
        }

        void onAnimation(int i10, int i11) {
            PointF computeScrollVectorForPosition;
            RecyclerView recyclerView = this.mRecyclerView;
            if (this.mTargetPosition == -1 || recyclerView == null) {
                stop();
            }
            if (this.mPendingInitialRun && this.mTargetView == null && this.mLayoutManager != null && (computeScrollVectorForPosition = computeScrollVectorForPosition(this.mTargetPosition)) != null) {
                float f10 = computeScrollVectorForPosition.x;
                if (f10 != 0.0f || computeScrollVectorForPosition.y != 0.0f) {
                    recyclerView.s1((int) Math.signum(f10), (int) Math.signum(computeScrollVectorForPosition.y), null);
                }
            }
            this.mPendingInitialRun = false;
            View view = this.mTargetView;
            if (view != null) {
                if (getChildPosition(view) == this.mTargetPosition) {
                    onTargetFound(this.mTargetView, recyclerView.f6101j0, this.mRecyclingAction);
                    this.mRecyclingAction.c(recyclerView);
                    stop();
                } else {
                    Log.e("RecyclerView", "Passed over target position while smooth scrolling.");
                    this.mTargetView = null;
                }
            }
            if (this.mRunning) {
                onSeekTargetStep(i10, i11, recyclerView.f6101j0, this.mRecyclingAction);
                boolean a10 = this.mRecyclingAction.a();
                this.mRecyclingAction.c(recyclerView);
                if (a10 && this.mRunning) {
                    this.mPendingInitialRun = true;
                    recyclerView.f6095g0.d();
                }
            }
        }

        protected void onChildAttachedToWindow(View view) {
            if (getChildPosition(view) == getTargetPosition()) {
                this.mTargetView = view;
            }
        }

        protected abstract void onSeekTargetStep(int i10, int i11, a0 a0Var, a aVar);

        protected abstract void onStart();

        protected abstract void onStop();

        protected abstract void onTargetFound(View view, a0 a0Var, a aVar);

        public void setTargetPosition(int i10) {
            this.mTargetPosition = i10;
        }

        void start(RecyclerView recyclerView, o oVar) {
            recyclerView.f6095g0.f();
            if (this.mStarted) {
                Log.w("RecyclerView", "An instance of " + getClass().getSimpleName() + " was started more than once. Each instance of" + getClass().getSimpleName() + " is intended to only be used once. You should create a new instance for each use.");
            }
            this.mRecyclerView = recyclerView;
            this.mLayoutManager = oVar;
            int i10 = this.mTargetPosition;
            if (i10 != -1) {
                recyclerView.f6101j0.f6135a = i10;
                this.mRunning = true;
                this.mPendingInitialRun = true;
                this.mTargetView = findViewByPosition(getTargetPosition());
                onStart();
                this.mRecyclerView.f6095g0.d();
                this.mStarted = true;
                return;
            }
            throw new IllegalArgumentException("Invalid target position");
        }

        /* JADX INFO: Access modifiers changed from: protected */
        public final void stop() {
            if (!this.mRunning) {
                return;
            }
            this.mRunning = false;
            onStop();
            this.mRecyclerView.f6101j0.f6135a = -1;
            this.mTargetView = null;
            this.mTargetPosition = -1;
            this.mPendingInitialRun = false;
            this.mLayoutManager.n1(this);
            this.mLayoutManager = null;
            this.mRecyclerView = null;
        }
    }

    static {
        Class<?> cls = Integer.TYPE;
        L0 = new Class[]{Context.class, AttributeSet.class, cls, cls};
        M0 = new c();
        N0 = new b0();
    }

    public RecyclerView(Context context) {
        this(context, null);
    }

    private boolean B(int i10, int i11) {
        Z(this.f6119s0);
        int[] iArr = this.f6119s0;
        if (iArr[0] == i10 && iArr[1] == i11) {
            return false;
        }
        return true;
    }

    private boolean D0(View view, View view2, int i10) {
        int i11;
        int i12;
        if (view2 == null || view2 == this || view2 == view || W(view2) == null) {
            return false;
        }
        if (view == null || W(view) == null) {
            return true;
        }
        this.f6100j.set(0, 0, view.getWidth(), view.getHeight());
        this.f6102k.set(0, 0, view2.getWidth(), view2.getHeight());
        offsetDescendantRectToMyCoords(view, this.f6100j);
        offsetDescendantRectToMyCoords(view2, this.f6102k);
        char c10 = 65535;
        if (this.f6108n.k0() == 1) {
            i11 = -1;
        } else {
            i11 = 1;
        }
        Rect rect = this.f6100j;
        int i13 = rect.left;
        Rect rect2 = this.f6102k;
        int i14 = rect2.left;
        if ((i13 < i14 || rect.right <= i14) && rect.right < rect2.right) {
            i12 = 1;
        } else {
            int i15 = rect.right;
            int i16 = rect2.right;
            if ((i15 > i16 || i13 >= i16) && i13 > i14) {
                i12 = -1;
            } else {
                i12 = 0;
            }
        }
        int i17 = rect.top;
        int i18 = rect2.top;
        if ((i17 < i18 || rect.bottom <= i18) && rect.bottom < rect2.bottom) {
            c10 = 1;
        } else {
            int i19 = rect.bottom;
            int i20 = rect2.bottom;
            if ((i19 <= i20 && i17 < i20) || i17 <= i18) {
                c10 = 0;
            }
        }
        if (i10 != 1) {
            if (i10 != 2) {
                if (i10 != 17) {
                    if (i10 != 33) {
                        if (i10 != 66) {
                            if (i10 == 130) {
                                if (c10 <= 0) {
                                    return false;
                                }
                                return true;
                            }
                            throw new IllegalArgumentException("Invalid direction: " + i10 + T());
                        } else if (i12 <= 0) {
                            return false;
                        } else {
                            return true;
                        }
                    } else if (c10 >= 0) {
                        return false;
                    } else {
                        return true;
                    }
                } else if (i12 >= 0) {
                    return false;
                } else {
                    return true;
                }
            } else if (c10 <= 0 && (c10 != 0 || i12 * i11 <= 0)) {
                return false;
            } else {
                return true;
            }
        } else if (c10 >= 0 && (c10 != 0 || i12 * i11 >= 0)) {
            return false;
        } else {
            return true;
        }
    }

    private void E() {
        int i10 = this.B;
        this.B = 0;
        if (i10 != 0 && B0()) {
            AccessibilityEvent obtain = AccessibilityEvent.obtain();
            obtain.setEventType(2048);
            androidx.core.view.accessibility.b.b(obtain, i10);
            sendAccessibilityEventUnchecked(obtain);
        }
    }

    private boolean F1(MotionEvent motionEvent) {
        boolean z10;
        EdgeEffect edgeEffect = this.K;
        if (edgeEffect != null && androidx.core.widget.d.b(edgeEffect) != 0.0f && !canScrollHorizontally(-1)) {
            androidx.core.widget.d.d(this.K, 0.0f, 1.0f - (motionEvent.getY() / getHeight()));
            z10 = true;
        } else {
            z10 = false;
        }
        EdgeEffect edgeEffect2 = this.M;
        if (edgeEffect2 != null && androidx.core.widget.d.b(edgeEffect2) != 0.0f && !canScrollHorizontally(1)) {
            androidx.core.widget.d.d(this.M, 0.0f, motionEvent.getY() / getHeight());
            z10 = true;
        }
        EdgeEffect edgeEffect3 = this.L;
        if (edgeEffect3 != null && androidx.core.widget.d.b(edgeEffect3) != 0.0f && !canScrollVertically(-1)) {
            androidx.core.widget.d.d(this.L, 0.0f, motionEvent.getX() / getWidth());
            z10 = true;
        }
        EdgeEffect edgeEffect4 = this.N;
        if (edgeEffect4 != null && androidx.core.widget.d.b(edgeEffect4) != 0.0f && !canScrollVertically(1)) {
            androidx.core.widget.d.d(this.N, 0.0f, 1.0f - (motionEvent.getX() / getWidth()));
            return true;
        }
        return z10;
    }

    private void G() {
        boolean z10 = true;
        this.f6101j0.a(1);
        U(this.f6101j0);
        this.f6101j0.f6144j = false;
        D1();
        this.f6094g.f();
        P0();
        X0();
        p1();
        a0 a0Var = this.f6101j0;
        a0Var.f6143i = (a0Var.f6145k && this.f6109n0) ? false : false;
        this.f6109n0 = false;
        this.f6107m0 = false;
        a0Var.f6142h = a0Var.f6146l;
        a0Var.f6140f = this.f6106m.getItemCount();
        Z(this.f6119s0);
        if (this.f6101j0.f6145k) {
            int g10 = this.f6092f.g();
            for (int i10 = 0; i10 < g10; i10++) {
                e0 l02 = l0(this.f6092f.f(i10));
                if (!l02.shouldIgnore() && (!l02.isInvalid() || this.f6106m.hasStableIds())) {
                    this.f6094g.e(l02, this.O.recordPreLayoutInformation(this.f6101j0, l02, l.buildAdapterChangeFlagsForAnimations(l02), l02.getUnmodifiedPayloads()));
                    if (this.f6101j0.f6143i && l02.isUpdated() && !l02.isRemoved() && !l02.shouldIgnore() && !l02.isInvalid()) {
                        this.f6094g.c(h0(l02), l02);
                    }
                }
            }
        }
        if (this.f6101j0.f6146l) {
            q1();
            a0 a0Var2 = this.f6101j0;
            boolean z11 = a0Var2.f6141g;
            a0Var2.f6141g = false;
            this.f6108n.f1(this.f6086c, a0Var2);
            this.f6101j0.f6141g = z11;
            for (int i11 = 0; i11 < this.f6092f.g(); i11++) {
                e0 l03 = l0(this.f6092f.f(i11));
                if (!l03.shouldIgnore() && !this.f6094g.i(l03)) {
                    int buildAdapterChangeFlagsForAnimations = l.buildAdapterChangeFlagsForAnimations(l03);
                    boolean hasAnyOfTheFlags = l03.hasAnyOfTheFlags(UserMetadata.MAX_INTERNAL_KEY_SIZE);
                    if (!hasAnyOfTheFlags) {
                        buildAdapterChangeFlagsForAnimations |= 4096;
                    }
                    l.c recordPreLayoutInformation = this.O.recordPreLayoutInformation(this.f6101j0, l03, buildAdapterChangeFlagsForAnimations, l03.getUnmodifiedPayloads());
                    if (hasAnyOfTheFlags) {
                        a1(l03, recordPreLayoutInformation);
                    } else {
                        this.f6094g.a(l03, recordPreLayoutInformation);
                    }
                }
            }
            t();
        } else {
            t();
        }
        Q0();
        G1(false);
        this.f6101j0.f6139e = 2;
    }

    private void H() {
        boolean z10;
        D1();
        P0();
        this.f6101j0.a(6);
        this.f6090e.j();
        this.f6101j0.f6140f = this.f6106m.getItemCount();
        this.f6101j0.f6138d = 0;
        if (this.f6088d != null && this.f6106m.canRestoreState()) {
            Parcelable parcelable = this.f6088d.f6213c;
            if (parcelable != null) {
                this.f6108n.k1(parcelable);
            }
            this.f6088d = null;
        }
        a0 a0Var = this.f6101j0;
        a0Var.f6142h = false;
        this.f6108n.f1(this.f6086c, a0Var);
        a0 a0Var2 = this.f6101j0;
        a0Var2.f6141g = false;
        if (a0Var2.f6145k && this.O != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        a0Var2.f6145k = z10;
        a0Var2.f6139e = 4;
        Q0();
        G1(false);
    }

    private void H0(int i10, int i11, MotionEvent motionEvent, int i12) {
        int i13;
        float y10;
        float x10;
        int i14;
        int i15;
        int i16;
        o oVar = this.f6108n;
        if (oVar == null) {
            Log.e("RecyclerView", "Cannot scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
        } else if (this.f6132z) {
        } else {
            int[] iArr = this.f6127w0;
            int i17 = 0;
            iArr[0] = 0;
            iArr[1] = 0;
            boolean v10 = oVar.v();
            boolean w10 = this.f6108n.w();
            if (w10) {
                i13 = v10 | 2;
            } else {
                i13 = v10;
            }
            if (motionEvent == null) {
                y10 = getHeight() / 2.0f;
            } else {
                y10 = motionEvent.getY();
            }
            if (motionEvent == null) {
                x10 = getWidth() / 2.0f;
            } else {
                x10 = motionEvent.getX();
            }
            int d12 = i10 - d1(i10, y10);
            int e12 = i11 - e1(i11, x10);
            E1(i13, i12);
            if (v10 != 0) {
                i14 = d12;
            } else {
                i14 = 0;
            }
            if (w10) {
                i15 = e12;
            } else {
                i15 = 0;
            }
            if (J(i14, i15, this.f6127w0, this.f6123u0, i12)) {
                int[] iArr2 = this.f6127w0;
                d12 -= iArr2[0];
                e12 -= iArr2[1];
            }
            if (v10 != 0) {
                i16 = d12;
            } else {
                i16 = 0;
            }
            if (w10) {
                i17 = e12;
            }
            r1(i16, i17, motionEvent, i12);
            androidx.recyclerview.widget.k kVar = this.f6097h0;
            if (kVar != null && (d12 != 0 || e12 != 0)) {
                kVar.f(this, d12, e12);
            }
            H1(i12);
        }
    }

    private void I() {
        this.f6101j0.a(4);
        D1();
        P0();
        a0 a0Var = this.f6101j0;
        a0Var.f6139e = 1;
        if (a0Var.f6145k) {
            for (int g10 = this.f6092f.g() - 1; g10 >= 0; g10--) {
                e0 l02 = l0(this.f6092f.f(g10));
                if (!l02.shouldIgnore()) {
                    long h02 = h0(l02);
                    l.c recordPostLayoutInformation = this.O.recordPostLayoutInformation(this.f6101j0, l02);
                    e0 g11 = this.f6094g.g(h02);
                    if (g11 != null && !g11.shouldIgnore()) {
                        boolean h10 = this.f6094g.h(g11);
                        boolean h11 = this.f6094g.h(l02);
                        if (h10 && g11 == l02) {
                            this.f6094g.d(l02, recordPostLayoutInformation);
                        } else {
                            l.c n10 = this.f6094g.n(g11);
                            this.f6094g.d(l02, recordPostLayoutInformation);
                            l.c m10 = this.f6094g.m(l02);
                            if (n10 == null) {
                                s0(h02, l02, g11);
                            } else {
                                n(g11, l02, n10, m10, h10, h11);
                            }
                        }
                    } else {
                        this.f6094g.d(l02, recordPostLayoutInformation);
                    }
                }
            }
            this.f6094g.o(this.C0);
        }
        this.f6108n.u1(this.f6086c);
        a0 a0Var2 = this.f6101j0;
        a0Var2.f6137c = a0Var2.f6140f;
        this.F = false;
        this.G = false;
        a0Var2.f6145k = false;
        a0Var2.f6146l = false;
        this.f6108n.f6176h = false;
        ArrayList<e0> arrayList = this.f6086c.f6205b;
        if (arrayList != null) {
            arrayList.clear();
        }
        o oVar = this.f6108n;
        if (oVar.f6182n) {
            oVar.f6181m = 0;
            oVar.f6182n = false;
            this.f6086c.P();
        }
        this.f6108n.g1(this.f6101j0);
        Q0();
        G1(false);
        this.f6094g.f();
        int[] iArr = this.f6119s0;
        if (B(iArr[0], iArr[1])) {
            M(0, 0);
        }
        b1();
        n1();
    }

    private void J1() {
        this.f6095g0.f();
        o oVar = this.f6108n;
        if (oVar != null) {
            oVar.T1();
        }
    }

    private boolean O(MotionEvent motionEvent) {
        s sVar = this.f6118s;
        if (sVar == null) {
            if (motionEvent.getAction() == 0) {
                return false;
            }
            return Y(motionEvent);
        }
        sVar.a(this, motionEvent);
        int action = motionEvent.getAction();
        if (action == 3 || action == 1) {
            this.f6118s = null;
        }
        return true;
    }

    private void S0(MotionEvent motionEvent) {
        int i10;
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.Q) {
            if (actionIndex == 0) {
                i10 = 1;
            } else {
                i10 = 0;
            }
            this.Q = motionEvent.getPointerId(i10);
            int x10 = (int) (motionEvent.getX(i10) + 0.5f);
            this.U = x10;
            this.S = x10;
            int y10 = (int) (motionEvent.getY(i10) + 0.5f);
            this.V = y10;
            this.T = y10;
        }
    }

    private boolean W0() {
        if (this.O != null && this.f6108n.U1()) {
            return true;
        }
        return false;
    }

    private void X0() {
        boolean z10;
        boolean z11;
        boolean z12;
        if (this.F) {
            this.f6090e.y();
            if (this.G) {
                this.f6108n.a1(this);
            }
        }
        if (W0()) {
            this.f6090e.w();
        } else {
            this.f6090e.j();
        }
        boolean z13 = false;
        if (!this.f6107m0 && !this.f6109n0) {
            z10 = false;
        } else {
            z10 = true;
        }
        a0 a0Var = this.f6101j0;
        if (this.f6126w && this.O != null && (((z12 = this.F) || z10 || this.f6108n.f6176h) && (!z12 || this.f6106m.hasStableIds()))) {
            z11 = true;
        } else {
            z11 = false;
        }
        a0Var.f6145k = z11;
        a0 a0Var2 = this.f6101j0;
        if (a0Var2.f6145k && z10 && !this.F && W0()) {
            z13 = true;
        }
        a0Var2.f6146l = z13;
    }

    private boolean Y(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        int size = this.f6116r.size();
        for (int i10 = 0; i10 < size; i10++) {
            s sVar = this.f6116r.get(i10);
            if (sVar.c(this, motionEvent) && action != 3) {
                this.f6118s = sVar;
                return true;
            }
        }
        return false;
    }

    private void Z(int[] iArr) {
        int g10 = this.f6092f.g();
        if (g10 == 0) {
            iArr[0] = -1;
            iArr[1] = -1;
            return;
        }
        int i10 = Integer.MAX_VALUE;
        int i11 = Integer.MIN_VALUE;
        for (int i12 = 0; i12 < g10; i12++) {
            e0 l02 = l0(this.f6092f.f(i12));
            if (!l02.shouldIgnore()) {
                int layoutPosition = l02.getLayoutPosition();
                if (layoutPosition < i10) {
                    i10 = layoutPosition;
                }
                if (layoutPosition > i11) {
                    i11 = layoutPosition;
                }
            }
        }
        iArr[0] = i10;
        iArr[1] = i11;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0056  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void Z0(float r7, float r8, float r9, float r10) {
        /*
            r6 = this;
            r0 = 0
            int r1 = (r8 > r0 ? 1 : (r8 == r0 ? 0 : -1))
            r2 = 1065353216(0x3f800000, float:1.0)
            r3 = 1
            if (r1 >= 0) goto L21
            r6.Q()
            android.widget.EdgeEffect r1 = r6.K
            float r4 = -r8
            int r5 = r6.getWidth()
            float r5 = (float) r5
            float r4 = r4 / r5
            int r5 = r6.getHeight()
            float r5 = (float) r5
            float r9 = r9 / r5
            float r9 = r2 - r9
            androidx.core.widget.d.d(r1, r4, r9)
        L1f:
            r9 = r3
            goto L3c
        L21:
            int r1 = (r8 > r0 ? 1 : (r8 == r0 ? 0 : -1))
            if (r1 <= 0) goto L3b
            r6.R()
            android.widget.EdgeEffect r1 = r6.M
            int r4 = r6.getWidth()
            float r4 = (float) r4
            float r4 = r8 / r4
            int r5 = r6.getHeight()
            float r5 = (float) r5
            float r9 = r9 / r5
            androidx.core.widget.d.d(r1, r4, r9)
            goto L1f
        L3b:
            r9 = 0
        L3c:
            int r1 = (r10 > r0 ? 1 : (r10 == r0 ? 0 : -1))
            if (r1 >= 0) goto L56
            r6.S()
            android.widget.EdgeEffect r9 = r6.L
            float r1 = -r10
            int r2 = r6.getHeight()
            float r2 = (float) r2
            float r1 = r1 / r2
            int r2 = r6.getWidth()
            float r2 = (float) r2
            float r7 = r7 / r2
            androidx.core.widget.d.d(r9, r1, r7)
            goto L72
        L56:
            int r1 = (r10 > r0 ? 1 : (r10 == r0 ? 0 : -1))
            if (r1 <= 0) goto L71
            r6.P()
            android.widget.EdgeEffect r9 = r6.N
            int r1 = r6.getHeight()
            float r1 = (float) r1
            float r1 = r10 / r1
            int r4 = r6.getWidth()
            float r4 = (float) r4
            float r7 = r7 / r4
            float r2 = r2 - r7
            androidx.core.widget.d.d(r9, r1, r2)
            goto L72
        L71:
            r3 = r9
        L72:
            if (r3 != 0) goto L7c
            int r7 = (r8 > r0 ? 1 : (r8 == r0 ? 0 : -1))
            if (r7 != 0) goto L7c
            int r7 = (r10 > r0 ? 1 : (r10 == r0 ? 0 : -1))
            if (r7 == 0) goto L7f
        L7c:
            androidx.core.view.g1.g0(r6)
        L7f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.Z0(float, float, float, float):void");
    }

    static RecyclerView a0(View view) {
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        if (view instanceof RecyclerView) {
            return (RecyclerView) view;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            RecyclerView a02 = a0(viewGroup.getChildAt(i10));
            if (a02 != null) {
                return a02;
            }
        }
        return null;
    }

    private View b0() {
        e0 c02;
        a0 a0Var = this.f6101j0;
        int i10 = a0Var.f6147m;
        if (i10 == -1) {
            i10 = 0;
        }
        int b10 = a0Var.b();
        for (int i11 = i10; i11 < b10; i11++) {
            e0 c03 = c0(i11);
            if (c03 == null) {
                break;
            } else if (c03.itemView.hasFocusable()) {
                return c03.itemView;
            }
        }
        int min = Math.min(b10, i10);
        while (true) {
            min--;
            if (min < 0 || (c02 = c0(min)) == null) {
                return null;
            }
            if (c02.itemView.hasFocusable()) {
                return c02.itemView;
            }
        }
    }

    private void b1() {
        e0 e0Var;
        View findViewById;
        if (this.f6093f0 && this.f6106m != null && hasFocus() && getDescendantFocusability() != 393216) {
            if (getDescendantFocusability() != 131072 || !isFocused()) {
                if (!isFocused()) {
                    View focusedChild = getFocusedChild();
                    if (K0 && (focusedChild.getParent() == null || !focusedChild.hasFocus())) {
                        if (this.f6092f.g() == 0) {
                            requestFocus();
                            return;
                        }
                    } else if (!this.f6092f.n(focusedChild)) {
                        return;
                    }
                }
                View view = null;
                if (this.f6101j0.f6148n != -1 && this.f6106m.hasStableIds()) {
                    e0Var = d0(this.f6101j0.f6148n);
                } else {
                    e0Var = null;
                }
                if (e0Var != null && !this.f6092f.n(e0Var.itemView) && e0Var.itemView.hasFocusable()) {
                    view = e0Var.itemView;
                } else if (this.f6092f.g() > 0) {
                    view = b0();
                }
                if (view != null) {
                    int i10 = this.f6101j0.f6149o;
                    if (i10 != -1 && (findViewById = view.findViewById(i10)) != null && findViewById.isFocusable()) {
                        view = findViewById;
                    }
                    view.requestFocus();
                }
            }
        }
    }

    private void c1() {
        boolean z10;
        EdgeEffect edgeEffect = this.K;
        if (edgeEffect != null) {
            edgeEffect.onRelease();
            z10 = this.K.isFinished();
        } else {
            z10 = false;
        }
        EdgeEffect edgeEffect2 = this.L;
        if (edgeEffect2 != null) {
            edgeEffect2.onRelease();
            z10 |= this.L.isFinished();
        }
        EdgeEffect edgeEffect3 = this.M;
        if (edgeEffect3 != null) {
            edgeEffect3.onRelease();
            z10 |= this.M.isFinished();
        }
        EdgeEffect edgeEffect4 = this.N;
        if (edgeEffect4 != null) {
            edgeEffect4.onRelease();
            z10 |= this.N.isFinished();
        }
        if (z10) {
            g1.g0(this);
        }
    }

    private int d1(int i10, float f10) {
        float height = f10 / getHeight();
        float width = i10 / getWidth();
        EdgeEffect edgeEffect = this.K;
        float f11 = 0.0f;
        if (edgeEffect != null && androidx.core.widget.d.b(edgeEffect) != 0.0f) {
            if (canScrollHorizontally(-1)) {
                this.K.onRelease();
            } else {
                float f12 = -androidx.core.widget.d.d(this.K, -width, 1.0f - height);
                if (androidx.core.widget.d.b(this.K) == 0.0f) {
                    this.K.onRelease();
                }
                f11 = f12;
            }
            invalidate();
        } else {
            EdgeEffect edgeEffect2 = this.M;
            if (edgeEffect2 != null && androidx.core.widget.d.b(edgeEffect2) != 0.0f) {
                if (canScrollHorizontally(1)) {
                    this.M.onRelease();
                } else {
                    float d10 = androidx.core.widget.d.d(this.M, width, height);
                    if (androidx.core.widget.d.b(this.M) == 0.0f) {
                        this.M.onRelease();
                    }
                    f11 = d10;
                }
                invalidate();
            }
        }
        return Math.round(f11 * getWidth());
    }

    private int e1(int i10, float f10) {
        float width = f10 / getWidth();
        float height = i10 / getHeight();
        EdgeEffect edgeEffect = this.L;
        float f11 = 0.0f;
        if (edgeEffect != null && androidx.core.widget.d.b(edgeEffect) != 0.0f) {
            if (canScrollVertically(-1)) {
                this.L.onRelease();
            } else {
                float f12 = -androidx.core.widget.d.d(this.L, -height, width);
                if (androidx.core.widget.d.b(this.L) == 0.0f) {
                    this.L.onRelease();
                }
                f11 = f12;
            }
            invalidate();
        } else {
            EdgeEffect edgeEffect2 = this.N;
            if (edgeEffect2 != null && androidx.core.widget.d.b(edgeEffect2) != 0.0f) {
                if (canScrollVertically(1)) {
                    this.N.onRelease();
                } else {
                    float d10 = androidx.core.widget.d.d(this.N, height, 1.0f - width);
                    if (androidx.core.widget.d.b(this.N) == 0.0f) {
                        this.N.onRelease();
                    }
                    f11 = d10;
                }
                invalidate();
            }
        }
        return Math.round(f11 * getHeight());
    }

    private void g(e0 e0Var) {
        boolean z10;
        View view = e0Var.itemView;
        if (view.getParent() == this) {
            z10 = true;
        } else {
            z10 = false;
        }
        this.f6086c.O(k0(view));
        if (e0Var.isTmpDetached()) {
            this.f6092f.c(view, -1, view.getLayoutParams(), true);
        } else if (!z10) {
            this.f6092f.b(view, true);
        } else {
            this.f6092f.k(view);
        }
    }

    private w0 getScrollingChildHelper() {
        if (this.f6121t0 == null) {
            this.f6121t0 = new w0(this);
        }
        return this.f6121t0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static e0 l0(View view) {
        if (view == null) {
            return null;
        }
        return ((p) view.getLayoutParams()).f6193a;
    }

    private void m1(View view, View view2) {
        View view3;
        boolean z10;
        if (view2 != null) {
            view3 = view2;
        } else {
            view3 = view;
        }
        this.f6100j.set(0, 0, view3.getWidth(), view3.getHeight());
        ViewGroup.LayoutParams layoutParams = view3.getLayoutParams();
        if (layoutParams instanceof p) {
            p pVar = (p) layoutParams;
            if (!pVar.f6195c) {
                Rect rect = pVar.f6194b;
                Rect rect2 = this.f6100j;
                rect2.left -= rect.left;
                rect2.right += rect.right;
                rect2.top -= rect.top;
                rect2.bottom += rect.bottom;
            }
        }
        if (view2 != null) {
            offsetDescendantRectToMyCoords(view2, this.f6100j);
            offsetRectIntoDescendantCoords(view, this.f6100j);
        }
        o oVar = this.f6108n;
        Rect rect3 = this.f6100j;
        boolean z11 = !this.f6126w;
        if (view2 == null) {
            z10 = true;
        } else {
            z10 = false;
        }
        oVar.B1(this, view, rect3, z11, z10);
    }

    private void n(e0 e0Var, e0 e0Var2, l.c cVar, l.c cVar2, boolean z10, boolean z11) {
        e0Var.setIsRecyclable(false);
        if (z10) {
            g(e0Var);
        }
        if (e0Var != e0Var2) {
            if (z11) {
                g(e0Var2);
            }
            e0Var.mShadowedHolder = e0Var2;
            g(e0Var);
            this.f6086c.O(e0Var);
            e0Var2.setIsRecyclable(false);
            e0Var2.mShadowingHolder = e0Var;
        }
        if (this.O.animateChange(e0Var, e0Var2, cVar, cVar2)) {
            V0();
        }
    }

    static void n0(View view, Rect rect) {
        p pVar = (p) view.getLayoutParams();
        Rect rect2 = pVar.f6194b;
        rect.set((view.getLeft() - rect2.left) - ((ViewGroup.MarginLayoutParams) pVar).leftMargin, (view.getTop() - rect2.top) - ((ViewGroup.MarginLayoutParams) pVar).topMargin, view.getRight() + rect2.right + ((ViewGroup.MarginLayoutParams) pVar).rightMargin, view.getBottom() + rect2.bottom + ((ViewGroup.MarginLayoutParams) pVar).bottomMargin);
    }

    private void n1() {
        a0 a0Var = this.f6101j0;
        a0Var.f6148n = -1L;
        a0Var.f6147m = -1;
        a0Var.f6149o = -1;
    }

    private int o0(View view) {
        int id2 = view.getId();
        while (!view.isFocused() && (view instanceof ViewGroup) && view.hasFocus()) {
            view = ((ViewGroup) view).getFocusedChild();
            if (view.getId() != -1) {
                id2 = view.getId();
            }
        }
        return id2;
    }

    private void o1() {
        VelocityTracker velocityTracker = this.R;
        if (velocityTracker != null) {
            velocityTracker.clear();
        }
        H1(0);
        c1();
    }

    private String p0(Context context, String str) {
        if (str.charAt(0) == '.') {
            return context.getPackageName() + str;
        } else if (str.contains(".")) {
            return str;
        } else {
            return RecyclerView.class.getPackage().getName() + '.' + str;
        }
    }

    private void p1() {
        View view;
        long j10;
        int absoluteAdapterPosition;
        e0 e0Var = null;
        if (this.f6093f0 && hasFocus() && this.f6106m != null) {
            view = getFocusedChild();
        } else {
            view = null;
        }
        if (view != null) {
            e0Var = X(view);
        }
        if (e0Var == null) {
            n1();
            return;
        }
        a0 a0Var = this.f6101j0;
        if (this.f6106m.hasStableIds()) {
            j10 = e0Var.getItemId();
        } else {
            j10 = -1;
        }
        a0Var.f6148n = j10;
        a0 a0Var2 = this.f6101j0;
        if (this.F) {
            absoluteAdapterPosition = -1;
        } else if (e0Var.isRemoved()) {
            absoluteAdapterPosition = e0Var.mOldPosition;
        } else {
            absoluteAdapterPosition = e0Var.getAbsoluteAdapterPosition();
        }
        a0Var2.f6147m = absoluteAdapterPosition;
        this.f6101j0.f6149o = o0(e0Var.itemView);
    }

    private void r() {
        o1();
        setScrollState(0);
    }

    private float r0(int i10) {
        double log = Math.log((Math.abs(i10) * 0.35f) / (this.f6082a * 0.015f));
        float f10 = E0;
        return (float) (this.f6082a * 0.015f * Math.exp((f10 / (f10 - 1.0d)) * log));
    }

    static void s(e0 e0Var) {
        WeakReference<RecyclerView> weakReference = e0Var.mNestedRecyclerView;
        if (weakReference != null) {
            RecyclerView recyclerView = weakReference.get();
            while (recyclerView != null) {
                if (recyclerView == e0Var.itemView) {
                    return;
                }
                ViewParent parent = recyclerView.getParent();
                if (parent instanceof View) {
                    recyclerView = (View) parent;
                } else {
                    recyclerView = null;
                }
            }
            e0Var.mNestedRecyclerView = null;
        }
    }

    private void s0(long j10, e0 e0Var, e0 e0Var2) {
        int g10 = this.f6092f.g();
        for (int i10 = 0; i10 < g10; i10++) {
            e0 l02 = l0(this.f6092f.f(i10));
            if (l02 != e0Var && h0(l02) == j10) {
                Adapter adapter = this.f6106m;
                if (adapter != null && adapter.hasStableIds()) {
                    throw new IllegalStateException("Two different ViewHolders have the same stable ID. Stable IDs in your adapter MUST BE unique and SHOULD NOT change.\n ViewHolder 1:" + l02 + " \n View Holder 2:" + e0Var + T());
                }
                throw new IllegalStateException("Two different ViewHolders have the same change ID. This might happen due to inconsistent Adapter update events or if the LayoutManager lays out the same View multiple times.\n ViewHolder 1:" + l02 + " \n View Holder 2:" + e0Var + T());
            }
        }
        Log.e("RecyclerView", "Problem while matching changed view holders with the newones. The pre-layout information for the change holder " + e0Var2 + " cannot be found but it is necessary for " + e0Var + T());
    }

    private boolean u0() {
        int g10 = this.f6092f.g();
        for (int i10 = 0; i10 < g10; i10++) {
            e0 l02 = l0(this.f6092f.f(i10));
            if (l02 != null && !l02.shouldIgnore() && l02.isUpdated()) {
                return true;
            }
        }
        return false;
    }

    private void u1(Adapter<?> adapter, boolean z10, boolean z11) {
        Adapter adapter2 = this.f6106m;
        if (adapter2 != null) {
            adapter2.unregisterAdapterDataObserver(this.f6084b);
            this.f6106m.onDetachedFromRecyclerView(this);
        }
        if (!z10 || z11) {
            f1();
        }
        this.f6090e.y();
        Adapter<?> adapter3 = this.f6106m;
        this.f6106m = adapter;
        if (adapter != null) {
            adapter.registerAdapterDataObserver(this.f6084b);
            adapter.onAttachedToRecyclerView(this);
        }
        o oVar = this.f6108n;
        if (oVar != null) {
            oVar.M0(adapter3, this.f6106m);
        }
        this.f6086c.y(adapter3, this.f6106m, z10);
        this.f6101j0.f6141g = true;
    }

    private int w(int i10, EdgeEffect edgeEffect, EdgeEffect edgeEffect2, int i11) {
        if (i10 > 0 && edgeEffect != null && androidx.core.widget.d.b(edgeEffect) != 0.0f) {
            int round = Math.round(((-i11) / 4.0f) * androidx.core.widget.d.d(edgeEffect, ((-i10) * 4.0f) / i11, 0.5f));
            if (round != i10) {
                edgeEffect.finish();
            }
            return i10 - round;
        } else if (i10 < 0 && edgeEffect2 != null && androidx.core.widget.d.b(edgeEffect2) != 0.0f) {
            float f10 = i11;
            int round2 = Math.round((f10 / 4.0f) * androidx.core.widget.d.d(edgeEffect2, (i10 * 4.0f) / f10, 0.5f));
            if (round2 != i10) {
                edgeEffect2.finish();
            }
            return i10 - round2;
        } else {
            return i10;
        }
    }

    private void w0() {
        if (g1.A(this) == 0) {
            g1.B0(this, 8);
        }
    }

    private boolean w1(EdgeEffect edgeEffect, int i10, int i11) {
        if (i10 > 0) {
            return true;
        }
        if (r0(-i10) < androidx.core.widget.d.b(edgeEffect) * i11) {
            return true;
        }
        return false;
    }

    private void x0() {
        this.f6092f = new androidx.recyclerview.widget.f(new e());
    }

    private void z(Context context, String str, AttributeSet attributeSet, int i10, int i11) {
        ClassLoader classLoader;
        Constructor constructor;
        Object[] objArr;
        if (str != null) {
            String trim = str.trim();
            if (!trim.isEmpty()) {
                String p02 = p0(context, trim);
                try {
                    if (isInEditMode()) {
                        classLoader = getClass().getClassLoader();
                    } else {
                        classLoader = context.getClassLoader();
                    }
                    Class<? extends U> asSubclass = Class.forName(p02, false, classLoader).asSubclass(o.class);
                    try {
                        constructor = asSubclass.getConstructor(L0);
                        objArr = new Object[]{context, attributeSet, Integer.valueOf(i10), Integer.valueOf(i11)};
                    } catch (NoSuchMethodException e10) {
                        try {
                            constructor = asSubclass.getConstructor(new Class[0]);
                            objArr = null;
                        } catch (NoSuchMethodException e11) {
                            e11.initCause(e10);
                            throw new IllegalStateException(attributeSet.getPositionDescription() + ": Error creating LayoutManager " + p02, e11);
                        }
                    }
                    constructor.setAccessible(true);
                    setLayoutManager((o) constructor.newInstance(objArr));
                } catch (ClassCastException e12) {
                    throw new IllegalStateException(attributeSet.getPositionDescription() + ": Class is not a LayoutManager " + p02, e12);
                } catch (ClassNotFoundException e13) {
                    throw new IllegalStateException(attributeSet.getPositionDescription() + ": Unable to find LayoutManager " + p02, e13);
                } catch (IllegalAccessException e14) {
                    throw new IllegalStateException(attributeSet.getPositionDescription() + ": Cannot access non-public constructor " + p02, e14);
                } catch (InstantiationException e15) {
                    throw new IllegalStateException(attributeSet.getPositionDescription() + ": Could not instantiate the LayoutManager: " + p02, e15);
                } catch (InvocationTargetException e16) {
                    throw new IllegalStateException(attributeSet.getPositionDescription() + ": Could not instantiate the LayoutManager: " + p02, e16);
                }
            }
        }
    }

    void A(int i10, int i11) {
        setMeasuredDimension(o.y(i10, getPaddingLeft() + getPaddingRight(), g1.D(this)), o.y(i11, getPaddingTop() + getPaddingBottom(), g1.C(this)));
    }

    public void A0() {
        if (this.f6114q.size() == 0) {
            return;
        }
        o oVar = this.f6108n;
        if (oVar != null) {
            oVar.r("Cannot invalidate item decorations during a scroll or layout");
        }
        F0();
        requestLayout();
    }

    public void A1(int i10, int i11, Interpolator interpolator, int i12) {
        B1(i10, i11, interpolator, i12, false);
    }

    boolean B0() {
        AccessibilityManager accessibilityManager = this.D;
        if (accessibilityManager != null && accessibilityManager.isEnabled()) {
            return true;
        }
        return false;
    }

    void B1(int i10, int i11, Interpolator interpolator, int i12, boolean z10) {
        boolean z11;
        o oVar = this.f6108n;
        if (oVar == null) {
            Log.e("RecyclerView", "Cannot smooth scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
        } else if (this.f6132z) {
        } else {
            int i13 = 0;
            if (!oVar.v()) {
                i10 = 0;
            }
            if (!this.f6108n.w()) {
                i11 = 0;
            }
            if (i10 != 0 || i11 != 0) {
                if (i12 != Integer.MIN_VALUE && i12 <= 0) {
                    z11 = false;
                } else {
                    z11 = true;
                }
                if (z11) {
                    if (z10) {
                        if (i10 != 0) {
                            i13 = 1;
                        }
                        if (i11 != 0) {
                            i13 |= 2;
                        }
                        E1(i13, 1);
                    }
                    this.f6095g0.e(i10, i11, i12, interpolator);
                    return;
                }
                scrollBy(i10, i11);
            }
        }
    }

    void C(View view) {
        e0 l02 = l0(view);
        N0(view);
        Adapter adapter = this.f6106m;
        if (adapter != null && l02 != null) {
            adapter.onViewAttachedToWindow(l02);
        }
        List<q> list = this.E;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                this.E.get(size).d(view);
            }
        }
    }

    public boolean C0() {
        if (this.H > 0) {
            return true;
        }
        return false;
    }

    public void C1(int i10) {
        if (this.f6132z) {
            return;
        }
        o oVar = this.f6108n;
        if (oVar == null) {
            Log.e("RecyclerView", "Cannot smooth scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
        } else {
            oVar.R1(this, this.f6101j0, i10);
        }
    }

    void D(View view) {
        e0 l02 = l0(view);
        O0(view);
        Adapter adapter = this.f6106m;
        if (adapter != null && l02 != null) {
            adapter.onViewDetachedFromWindow(l02);
        }
        List<q> list = this.E;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                this.E.get(size).b(view);
            }
        }
    }

    void D1() {
        int i10 = this.f6128x + 1;
        this.f6128x = i10;
        if (i10 == 1 && !this.f6132z) {
            this.f6130y = false;
        }
    }

    void E0(int i10) {
        if (this.f6108n == null) {
            return;
        }
        setScrollState(2);
        this.f6108n.G1(i10);
        awakenScrollBars();
    }

    public boolean E1(int i10, int i11) {
        return getScrollingChildHelper().p(i10, i11);
    }

    void F() {
        boolean z10;
        if (this.f6106m == null) {
            Log.w("RecyclerView", "No adapter attached; skipping layout");
        } else if (this.f6108n == null) {
            Log.e("RecyclerView", "No layout manager attached; skipping layout");
        } else {
            this.f6101j0.f6144j = false;
            if (this.f6133z0 && (this.A0 != getWidth() || this.B0 != getHeight())) {
                z10 = true;
            } else {
                z10 = false;
            }
            this.A0 = 0;
            this.B0 = 0;
            this.f6133z0 = false;
            if (this.f6101j0.f6139e == 1) {
                G();
                this.f6108n.I1(this);
                H();
            } else if (!this.f6090e.q() && !z10 && this.f6108n.v0() == getWidth() && this.f6108n.h0() == getHeight()) {
                this.f6108n.I1(this);
            } else {
                this.f6108n.I1(this);
                H();
            }
            I();
        }
    }

    void F0() {
        int j10 = this.f6092f.j();
        for (int i10 = 0; i10 < j10; i10++) {
            ((p) this.f6092f.i(i10).getLayoutParams()).f6195c = true;
        }
        this.f6086c.s();
    }

    void G0() {
        int j10 = this.f6092f.j();
        for (int i10 = 0; i10 < j10; i10++) {
            e0 l02 = l0(this.f6092f.i(i10));
            if (l02 != null && !l02.shouldIgnore()) {
                l02.addFlags(6);
            }
        }
        F0();
        this.f6086c.t();
    }

    void G1(boolean z10) {
        if (this.f6128x < 1) {
            this.f6128x = 1;
        }
        if (!z10 && !this.f6132z) {
            this.f6130y = false;
        }
        if (this.f6128x == 1) {
            if (z10 && this.f6130y && !this.f6132z && this.f6108n != null && this.f6106m != null) {
                F();
            }
            if (!this.f6132z) {
                this.f6130y = false;
            }
        }
        this.f6128x--;
    }

    public void H1(int i10) {
        getScrollingChildHelper().r(i10);
    }

    public void I0(int i10) {
        int g10 = this.f6092f.g();
        for (int i11 = 0; i11 < g10; i11++) {
            this.f6092f.f(i11).offsetLeftAndRight(i10);
        }
    }

    public void I1() {
        setScrollState(0);
        J1();
    }

    public boolean J(int i10, int i11, int[] iArr, int[] iArr2, int i12) {
        return getScrollingChildHelper().d(i10, i11, iArr, iArr2, i12);
    }

    public void J0(int i10) {
        int g10 = this.f6092f.g();
        for (int i11 = 0; i11 < g10; i11++) {
            this.f6092f.f(i11).offsetTopAndBottom(i10);
        }
    }

    public final void K(int i10, int i11, int i12, int i13, int[] iArr, int i14, int[] iArr2) {
        getScrollingChildHelper().e(i10, i11, i12, i13, iArr, i14, iArr2);
    }

    void K0(int i10, int i11) {
        int j10 = this.f6092f.j();
        for (int i12 = 0; i12 < j10; i12++) {
            e0 l02 = l0(this.f6092f.i(i12));
            if (l02 != null && !l02.shouldIgnore() && l02.mPosition >= i10) {
                l02.offsetPosition(i11, false);
                this.f6101j0.f6141g = true;
            }
        }
        this.f6086c.v(i10, i11);
        requestLayout();
    }

    void K1(int i10, int i11, Object obj) {
        int i12;
        int j10 = this.f6092f.j();
        int i13 = i10 + i11;
        for (int i14 = 0; i14 < j10; i14++) {
            View i15 = this.f6092f.i(i14);
            e0 l02 = l0(i15);
            if (l02 != null && !l02.shouldIgnore() && (i12 = l02.mPosition) >= i10 && i12 < i13) {
                l02.addFlags(2);
                l02.addChangePayload(obj);
                ((p) i15.getLayoutParams()).f6195c = true;
            }
        }
        this.f6086c.R(i10, i11);
    }

    void L(int i10) {
        o oVar = this.f6108n;
        if (oVar != null) {
            oVar.m1(i10);
        }
        T0(i10);
        t tVar = this.f6103k0;
        if (tVar != null) {
            tVar.a(this, i10);
        }
        List<t> list = this.f6105l0;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                this.f6105l0.get(size).a(this, i10);
            }
        }
    }

    void L0(int i10, int i11) {
        int i12;
        int i13;
        int i14;
        int i15;
        int j10 = this.f6092f.j();
        if (i10 < i11) {
            i14 = -1;
            i13 = i10;
            i12 = i11;
        } else {
            i12 = i10;
            i13 = i11;
            i14 = 1;
        }
        for (int i16 = 0; i16 < j10; i16++) {
            e0 l02 = l0(this.f6092f.i(i16));
            if (l02 != null && (i15 = l02.mPosition) >= i13 && i15 <= i12) {
                if (i15 == i10) {
                    l02.offsetPosition(i11 - i10, false);
                } else {
                    l02.offsetPosition(i14, false);
                }
                this.f6101j0.f6141g = true;
            }
        }
        this.f6086c.w(i10, i11);
        requestLayout();
    }

    void M(int i10, int i11) {
        this.I++;
        int scrollX = getScrollX();
        int scrollY = getScrollY();
        onScrollChanged(scrollX, scrollY, scrollX - i10, scrollY - i11);
        U0(i10, i11);
        t tVar = this.f6103k0;
        if (tVar != null) {
            tVar.b(this, i10, i11);
        }
        List<t> list = this.f6105l0;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                this.f6105l0.get(size).b(this, i10, i11);
            }
        }
        this.I--;
    }

    void M0(int i10, int i11, boolean z10) {
        int i12 = i10 + i11;
        int j10 = this.f6092f.j();
        for (int i13 = 0; i13 < j10; i13++) {
            e0 l02 = l0(this.f6092f.i(i13));
            if (l02 != null && !l02.shouldIgnore()) {
                int i14 = l02.mPosition;
                if (i14 >= i12) {
                    l02.offsetPosition(-i11, z10);
                    this.f6101j0.f6141g = true;
                } else if (i14 >= i10) {
                    l02.flagRemovedAndOffsetPosition(i10 - 1, -i11, z10);
                    this.f6101j0.f6141g = true;
                }
            }
        }
        this.f6086c.x(i10, i11, z10);
        requestLayout();
    }

    void N() {
        int i10;
        for (int size = this.f6129x0.size() - 1; size >= 0; size--) {
            e0 e0Var = this.f6129x0.get(size);
            if (e0Var.itemView.getParent() == this && !e0Var.shouldIgnore() && (i10 = e0Var.mPendingAccessibilityState) != -1) {
                g1.A0(e0Var.itemView, i10);
                e0Var.mPendingAccessibilityState = -1;
            }
        }
        this.f6129x0.clear();
    }

    void P() {
        if (this.N != null) {
            return;
        }
        EdgeEffect a10 = this.J.a(this, 3);
        this.N = a10;
        if (this.f6096h) {
            a10.setSize((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom());
        } else {
            a10.setSize(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void P0() {
        this.H++;
    }

    void Q() {
        if (this.K != null) {
            return;
        }
        EdgeEffect a10 = this.J.a(this, 0);
        this.K = a10;
        if (this.f6096h) {
            a10.setSize((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom(), (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight());
        } else {
            a10.setSize(getMeasuredHeight(), getMeasuredWidth());
        }
    }

    void Q0() {
        R0(true);
    }

    void R() {
        if (this.M != null) {
            return;
        }
        EdgeEffect a10 = this.J.a(this, 2);
        this.M = a10;
        if (this.f6096h) {
            a10.setSize((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom(), (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight());
        } else {
            a10.setSize(getMeasuredHeight(), getMeasuredWidth());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void R0(boolean z10) {
        int i10 = this.H - 1;
        this.H = i10;
        if (i10 < 1) {
            this.H = 0;
            if (z10) {
                E();
                N();
            }
        }
    }

    void S() {
        if (this.L != null) {
            return;
        }
        EdgeEffect a10 = this.J.a(this, 1);
        this.L = a10;
        if (this.f6096h) {
            a10.setSize((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom());
        } else {
            a10.setSize(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    String T() {
        return TokenAuthenticationScheme.SCHEME_DELIMITER + super.toString() + ", adapter:" + this.f6106m + ", layout:" + this.f6108n + ", context:" + getContext();
    }

    final void U(a0 a0Var) {
        if (getScrollState() == 2) {
            OverScroller overScroller = this.f6095g0.f6156c;
            a0Var.f6150p = overScroller.getFinalX() - overScroller.getCurrX();
            a0Var.f6151q = overScroller.getFinalY() - overScroller.getCurrY();
            return;
        }
        a0Var.f6150p = 0;
        a0Var.f6151q = 0;
    }

    public View V(float f10, float f11) {
        for (int g10 = this.f6092f.g() - 1; g10 >= 0; g10--) {
            View f12 = this.f6092f.f(g10);
            float translationX = f12.getTranslationX();
            float translationY = f12.getTranslationY();
            if (f10 >= f12.getLeft() + translationX && f10 <= f12.getRight() + translationX && f11 >= f12.getTop() + translationY && f11 <= f12.getBottom() + translationY) {
                return f12;
            }
        }
        return null;
    }

    void V0() {
        if (!this.f6113p0 && this.f6120t) {
            g1.h0(this, this.f6131y0);
            this.f6113p0 = true;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:?, code lost:
        return r3;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public android.view.View W(android.view.View r3) {
        /*
            r2 = this;
            android.view.ViewParent r0 = r3.getParent()
        L4:
            if (r0 == 0) goto L14
            if (r0 == r2) goto L14
            boolean r1 = r0 instanceof android.view.View
            if (r1 == 0) goto L14
            r3 = r0
            android.view.View r3 = (android.view.View) r3
            android.view.ViewParent r0 = r3.getParent()
            goto L4
        L14:
            if (r0 != r2) goto L17
            goto L18
        L17:
            r3 = 0
        L18:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.W(android.view.View):android.view.View");
    }

    public e0 X(View view) {
        View W = W(view);
        if (W == null) {
            return null;
        }
        return k0(W);
    }

    void Y0(boolean z10) {
        this.G = z10 | this.G;
        this.F = true;
        G0();
    }

    void a1(e0 e0Var, l.c cVar) {
        e0Var.setFlags(0, UserMetadata.MAX_INTERNAL_KEY_SIZE);
        if (this.f6101j0.f6143i && e0Var.isUpdated() && !e0Var.isRemoved() && !e0Var.shouldIgnore()) {
            this.f6094g.c(h0(e0Var), e0Var);
        }
        this.f6094g.e(e0Var, cVar);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void addFocusables(ArrayList<View> arrayList, int i10, int i11) {
        o oVar = this.f6108n;
        if (oVar == null || !oVar.N0(this, arrayList, i10, i11)) {
            super.addFocusables(arrayList, i10, i11);
        }
    }

    void b(int i10, int i11) {
        if (i10 < 0) {
            Q();
            if (this.K.isFinished()) {
                this.K.onAbsorb(-i10);
            }
        } else if (i10 > 0) {
            R();
            if (this.M.isFinished()) {
                this.M.onAbsorb(i10);
            }
        }
        if (i11 < 0) {
            S();
            if (this.L.isFinished()) {
                this.L.onAbsorb(-i11);
            }
        } else if (i11 > 0) {
            P();
            if (this.N.isFinished()) {
                this.N.onAbsorb(i11);
            }
        }
        if (i10 != 0 || i11 != 0) {
            g1.g0(this);
        }
    }

    public e0 c0(int i10) {
        e0 e0Var = null;
        if (this.F) {
            return null;
        }
        int j10 = this.f6092f.j();
        for (int i11 = 0; i11 < j10; i11++) {
            e0 l02 = l0(this.f6092f.i(i11));
            if (l02 != null && !l02.isRemoved() && g0(l02) == i10) {
                if (this.f6092f.n(l02.itemView)) {
                    e0Var = l02;
                } else {
                    return l02;
                }
            }
        }
        return e0Var;
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if ((layoutParams instanceof p) && this.f6108n.x((p) layoutParams)) {
            return true;
        }
        return false;
    }

    @Override // android.view.View
    public int computeHorizontalScrollExtent() {
        o oVar = this.f6108n;
        if (oVar == null || !oVar.v()) {
            return 0;
        }
        return this.f6108n.B(this.f6101j0);
    }

    @Override // android.view.View
    public int computeHorizontalScrollOffset() {
        o oVar = this.f6108n;
        if (oVar == null || !oVar.v()) {
            return 0;
        }
        return this.f6108n.C(this.f6101j0);
    }

    @Override // android.view.View
    public int computeHorizontalScrollRange() {
        o oVar = this.f6108n;
        if (oVar == null || !oVar.v()) {
            return 0;
        }
        return this.f6108n.D(this.f6101j0);
    }

    @Override // android.view.View
    public int computeVerticalScrollExtent() {
        o oVar = this.f6108n;
        if (oVar == null || !oVar.w()) {
            return 0;
        }
        return this.f6108n.E(this.f6101j0);
    }

    @Override // android.view.View
    public int computeVerticalScrollOffset() {
        o oVar = this.f6108n;
        if (oVar == null || !oVar.w()) {
            return 0;
        }
        return this.f6108n.F(this.f6101j0);
    }

    @Override // android.view.View
    public int computeVerticalScrollRange() {
        o oVar = this.f6108n;
        if (oVar == null || !oVar.w()) {
            return 0;
        }
        return this.f6108n.G(this.f6101j0);
    }

    public e0 d0(long j10) {
        Adapter adapter = this.f6106m;
        e0 e0Var = null;
        if (adapter != null && adapter.hasStableIds()) {
            int j11 = this.f6092f.j();
            for (int i10 = 0; i10 < j11; i10++) {
                e0 l02 = l0(this.f6092f.i(i10));
                if (l02 != null && !l02.isRemoved() && l02.getItemId() == j10) {
                    if (this.f6092f.n(l02.itemView)) {
                        e0Var = l02;
                    } else {
                        return l02;
                    }
                }
            }
        }
        return e0Var;
    }

    @Override // android.view.View
    public boolean dispatchNestedFling(float f10, float f11, boolean z10) {
        return getScrollingChildHelper().a(f10, f11, z10);
    }

    @Override // android.view.View
    public boolean dispatchNestedPreFling(float f10, float f11) {
        return getScrollingChildHelper().b(f10, f11);
    }

    @Override // android.view.View
    public boolean dispatchNestedPreScroll(int i10, int i11, int[] iArr, int[] iArr2) {
        return getScrollingChildHelper().c(i10, i11, iArr, iArr2);
    }

    @Override // android.view.View
    public boolean dispatchNestedScroll(int i10, int i11, int i12, int i13, int[] iArr) {
        return getScrollingChildHelper().f(i10, i11, i12, i13, iArr);
    }

    @Override // android.view.View
    public boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        onPopulateAccessibilityEvent(accessibilityEvent);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchRestoreInstanceState(SparseArray<Parcelable> sparseArray) {
        dispatchThawSelfOnly(sparseArray);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchSaveInstanceState(SparseArray<Parcelable> sparseArray) {
        dispatchFreezeSelfOnly(sparseArray);
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        boolean z10;
        int i10;
        boolean z11;
        boolean z12;
        int i11;
        super.draw(canvas);
        int size = this.f6114q.size();
        boolean z13 = false;
        for (int i12 = 0; i12 < size; i12++) {
            this.f6114q.get(i12).onDrawOver(canvas, this, this.f6101j0);
        }
        EdgeEffect edgeEffect = this.K;
        boolean z14 = true;
        if (edgeEffect != null && !edgeEffect.isFinished()) {
            int save = canvas.save();
            if (this.f6096h) {
                i11 = getPaddingBottom();
            } else {
                i11 = 0;
            }
            canvas.rotate(270.0f);
            canvas.translate((-getHeight()) + i11, 0.0f);
            EdgeEffect edgeEffect2 = this.K;
            if (edgeEffect2 != null && edgeEffect2.draw(canvas)) {
                z10 = true;
            } else {
                z10 = false;
            }
            canvas.restoreToCount(save);
        } else {
            z10 = false;
        }
        EdgeEffect edgeEffect3 = this.L;
        if (edgeEffect3 != null && !edgeEffect3.isFinished()) {
            int save2 = canvas.save();
            if (this.f6096h) {
                canvas.translate(getPaddingLeft(), getPaddingTop());
            }
            EdgeEffect edgeEffect4 = this.L;
            if (edgeEffect4 != null && edgeEffect4.draw(canvas)) {
                z12 = true;
            } else {
                z12 = false;
            }
            z10 |= z12;
            canvas.restoreToCount(save2);
        }
        EdgeEffect edgeEffect5 = this.M;
        if (edgeEffect5 != null && !edgeEffect5.isFinished()) {
            int save3 = canvas.save();
            int width = getWidth();
            if (this.f6096h) {
                i10 = getPaddingTop();
            } else {
                i10 = 0;
            }
            canvas.rotate(90.0f);
            canvas.translate(i10, -width);
            EdgeEffect edgeEffect6 = this.M;
            if (edgeEffect6 != null && edgeEffect6.draw(canvas)) {
                z11 = true;
            } else {
                z11 = false;
            }
            z10 |= z11;
            canvas.restoreToCount(save3);
        }
        EdgeEffect edgeEffect7 = this.N;
        if (edgeEffect7 != null && !edgeEffect7.isFinished()) {
            int save4 = canvas.save();
            canvas.rotate(180.0f);
            if (this.f6096h) {
                canvas.translate((-getWidth()) + getPaddingRight(), (-getHeight()) + getPaddingBottom());
            } else {
                canvas.translate(-getWidth(), -getHeight());
            }
            EdgeEffect edgeEffect8 = this.N;
            if (edgeEffect8 != null && edgeEffect8.draw(canvas)) {
                z13 = true;
            }
            z10 |= z13;
            canvas.restoreToCount(save4);
        }
        if (z10 || this.O == null || this.f6114q.size() <= 0 || !this.O.isRunning()) {
            z14 = z10;
        }
        if (z14) {
            g1.g0(this);
        }
    }

    @Override // android.view.ViewGroup
    public boolean drawChild(Canvas canvas, View view, long j10) {
        return super.drawChild(canvas, view, j10);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0036 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    androidx.recyclerview.widget.RecyclerView.e0 e0(int r6, boolean r7) {
        /*
            r5 = this;
            androidx.recyclerview.widget.f r0 = r5.f6092f
            int r0 = r0.j()
            r1 = 0
            r2 = 0
        L8:
            if (r2 >= r0) goto L3a
            androidx.recyclerview.widget.f r3 = r5.f6092f
            android.view.View r3 = r3.i(r2)
            androidx.recyclerview.widget.RecyclerView$e0 r3 = l0(r3)
            if (r3 == 0) goto L37
            boolean r4 = r3.isRemoved()
            if (r4 != 0) goto L37
            if (r7 == 0) goto L23
            int r4 = r3.mPosition
            if (r4 == r6) goto L2a
            goto L37
        L23:
            int r4 = r3.getLayoutPosition()
            if (r4 == r6) goto L2a
            goto L37
        L2a:
            androidx.recyclerview.widget.f r1 = r5.f6092f
            android.view.View r4 = r3.itemView
            boolean r1 = r1.n(r4)
            if (r1 == 0) goto L36
            r1 = r3
            goto L37
        L36:
            return r3
        L37:
            int r2 = r2 + 1
            goto L8
        L3a:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.e0(int, boolean):androidx.recyclerview.widget.RecyclerView$e0");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:41:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00c0 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00e0 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00f0  */
    /* JADX WARN: Type inference failed for: r0v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r0v6 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean f0(int r8, int r9) {
        /*
            Method dump skipped, instructions count: 300
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.f0(int, int):boolean");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void f1() {
        l lVar = this.O;
        if (lVar != null) {
            lVar.endAnimations();
        }
        o oVar = this.f6108n;
        if (oVar != null) {
            oVar.t1(this.f6086c);
            this.f6108n.u1(this.f6086c);
        }
        this.f6086c.c();
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public View focusSearch(View view, int i10) {
        boolean z10;
        View view2;
        boolean z11;
        boolean z12;
        boolean z13;
        int i11;
        int i12;
        View Y0 = this.f6108n.Y0(view, i10);
        if (Y0 != null) {
            return Y0;
        }
        boolean z14 = true;
        if (this.f6106m != null && this.f6108n != null && !C0() && !this.f6132z) {
            z10 = true;
        } else {
            z10 = false;
        }
        FocusFinder focusFinder = FocusFinder.getInstance();
        if (z10 && (i10 == 2 || i10 == 1)) {
            if (this.f6108n.w()) {
                if (i10 == 2) {
                    i12 = Sdk$SDKError.Reason.MRAID_DOWNLOAD_JS_ERROR_VALUE;
                } else {
                    i12 = 33;
                }
                if (focusFinder.findNextFocus(this, view, i12) == null) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                if (J0) {
                    i10 = i12;
                }
            } else {
                z11 = false;
            }
            if (!z11 && this.f6108n.v()) {
                if (this.f6108n.k0() == 1) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                if (i10 == 2) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                if (z12 ^ z13) {
                    i11 = 66;
                } else {
                    i11 = 17;
                }
                if (focusFinder.findNextFocus(this, view, i11) != null) {
                    z14 = false;
                }
                if (J0) {
                    i10 = i11;
                }
                z11 = z14;
            }
            if (z11) {
                y();
                if (W(view) == null) {
                    return null;
                }
                D1();
                this.f6108n.R0(view, i10, this.f6086c, this.f6101j0);
                G1(false);
            }
            view2 = focusFinder.findNextFocus(this, view, i10);
        } else {
            View findNextFocus = focusFinder.findNextFocus(this, view, i10);
            if (findNextFocus == null && z10) {
                y();
                if (W(view) == null) {
                    return null;
                }
                D1();
                view2 = this.f6108n.R0(view, i10, this.f6086c, this.f6101j0);
                G1(false);
            } else {
                view2 = findNextFocus;
            }
        }
        if (view2 != null && !view2.hasFocusable()) {
            if (getFocusedChild() == null) {
                return super.focusSearch(view, i10);
            }
            m1(view2, null);
            return view;
        } else if (!D0(view, view2, i10)) {
            return super.focusSearch(view, i10);
        } else {
            return view2;
        }
    }

    int g0(e0 e0Var) {
        if (!e0Var.hasAnyOfTheFlags(IronSourceError.ERROR_PLACEMENT_CAPPED) && e0Var.isBound()) {
            return this.f6090e.e(e0Var.mPosition);
        }
        return -1;
    }

    boolean g1(View view) {
        D1();
        boolean r10 = this.f6092f.r(view);
        if (r10) {
            e0 l02 = l0(view);
            this.f6086c.O(l02);
            this.f6086c.H(l02);
        }
        G1(!r10);
        return r10;
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateDefaultLayoutParams() {
        o oVar = this.f6108n;
        if (oVar != null) {
            return oVar.O();
        }
        throw new IllegalStateException("RecyclerView has no LayoutManager" + T());
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        o oVar = this.f6108n;
        if (oVar != null) {
            return oVar.P(getContext(), attributeSet);
        }
        throw new IllegalStateException("RecyclerView has no LayoutManager" + T());
    }

    @Override // android.view.ViewGroup, android.view.View
    public CharSequence getAccessibilityClassName() {
        return "androidx.recyclerview.widget.RecyclerView";
    }

    public Adapter getAdapter() {
        return this.f6106m;
    }

    @Override // android.view.View
    public int getBaseline() {
        o oVar = this.f6108n;
        if (oVar != null) {
            return oVar.R();
        }
        return super.getBaseline();
    }

    @Override // android.view.ViewGroup
    protected int getChildDrawingOrder(int i10, int i11) {
        j jVar = this.f6117r0;
        if (jVar == null) {
            return super.getChildDrawingOrder(i10, i11);
        }
        return jVar.a(i10, i11);
    }

    @Override // android.view.ViewGroup
    public boolean getClipToPadding() {
        return this.f6096h;
    }

    public androidx.recyclerview.widget.w getCompatAccessibilityDelegate() {
        return this.f6115q0;
    }

    public k getEdgeEffectFactory() {
        return this.J;
    }

    public l getItemAnimator() {
        return this.O;
    }

    public int getItemDecorationCount() {
        return this.f6114q.size();
    }

    public o getLayoutManager() {
        return this.f6108n;
    }

    public int getMaxFlingVelocity() {
        return this.f6087c0;
    }

    public int getMinFlingVelocity() {
        return this.f6085b0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public long getNanoTime() {
        if (I0) {
            return System.nanoTime();
        }
        return 0L;
    }

    public r getOnFlingListener() {
        return this.f6083a0;
    }

    public boolean getPreserveFocusAfterLayout() {
        return this.f6093f0;
    }

    public u getRecycledViewPool() {
        return this.f6086c.i();
    }

    public int getScrollState() {
        return this.P;
    }

    public void h(n nVar) {
        i(nVar, -1);
    }

    long h0(e0 e0Var) {
        if (this.f6106m.hasStableIds()) {
            return e0Var.getItemId();
        }
        return e0Var.mPosition;
    }

    public void h1(n nVar) {
        boolean z10;
        o oVar = this.f6108n;
        if (oVar != null) {
            oVar.r("Cannot remove item decoration during a scroll  or layout");
        }
        this.f6114q.remove(nVar);
        if (this.f6114q.isEmpty()) {
            if (getOverScrollMode() == 2) {
                z10 = true;
            } else {
                z10 = false;
            }
            setWillNotDraw(z10);
        }
        F0();
        requestLayout();
    }

    @Override // android.view.View
    public boolean hasNestedScrollingParent() {
        return getScrollingChildHelper().j();
    }

    public void i(n nVar, int i10) {
        o oVar = this.f6108n;
        if (oVar != null) {
            oVar.r("Cannot add item decoration during a scroll  or layout");
        }
        if (this.f6114q.isEmpty()) {
            setWillNotDraw(false);
        }
        if (i10 < 0) {
            this.f6114q.add(nVar);
        } else {
            this.f6114q.add(i10, nVar);
        }
        F0();
        requestLayout();
    }

    public int i0(View view) {
        e0 l02 = l0(view);
        if (l02 != null) {
            return l02.getAbsoluteAdapterPosition();
        }
        return -1;
    }

    public void i1(q qVar) {
        List<q> list = this.E;
        if (list == null) {
            return;
        }
        list.remove(qVar);
    }

    @Override // android.view.View
    public boolean isAttachedToWindow() {
        return this.f6120t;
    }

    @Override // android.view.ViewGroup
    public final boolean isLayoutSuppressed() {
        return this.f6132z;
    }

    @Override // android.view.View
    public boolean isNestedScrollingEnabled() {
        return getScrollingChildHelper().l();
    }

    public void j(q qVar) {
        if (this.E == null) {
            this.E = new ArrayList();
        }
        this.E.add(qVar);
    }

    public int j0(View view) {
        e0 l02 = l0(view);
        if (l02 != null) {
            return l02.getLayoutPosition();
        }
        return -1;
    }

    public void j1(s sVar) {
        this.f6116r.remove(sVar);
        if (this.f6118s == sVar) {
            this.f6118s = null;
        }
    }

    public void k(s sVar) {
        this.f6116r.add(sVar);
    }

    public e0 k0(View view) {
        ViewParent parent = view.getParent();
        if (parent != null && parent != this) {
            throw new IllegalArgumentException("View " + view + " is not a direct child of " + this);
        }
        return l0(view);
    }

    public void k1(t tVar) {
        List<t> list = this.f6105l0;
        if (list != null) {
            list.remove(tVar);
        }
    }

    public void l(t tVar) {
        if (this.f6105l0 == null) {
            this.f6105l0 = new ArrayList();
        }
        this.f6105l0.add(tVar);
    }

    void l1() {
        e0 e0Var;
        int g10 = this.f6092f.g();
        for (int i10 = 0; i10 < g10; i10++) {
            View f10 = this.f6092f.f(i10);
            e0 k02 = k0(f10);
            if (k02 != null && (e0Var = k02.mShadowingHolder) != null) {
                View view = e0Var.itemView;
                int left = f10.getLeft();
                int top = f10.getTop();
                if (left != view.getLeft() || top != view.getTop()) {
                    view.layout(left, top, view.getWidth() + left, view.getHeight() + top);
                }
            }
        }
    }

    void m(e0 e0Var, l.c cVar, l.c cVar2) {
        e0Var.setIsRecyclable(false);
        if (this.O.animateAppearance(e0Var, cVar, cVar2)) {
            V0();
        }
    }

    public void m0(View view, Rect rect) {
        n0(view, rect);
    }

    void o(e0 e0Var, l.c cVar, l.c cVar2) {
        g(e0Var);
        e0Var.setIsRecyclable(false);
        if (this.O.animateDisappearance(e0Var, cVar, cVar2)) {
            V0();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0050, code lost:
        if (r1 >= 30.0f) goto L17;
     */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    protected void onAttachedToWindow() {
        /*
            r5 = this;
            super.onAttachedToWindow()
            r0 = 0
            r5.H = r0
            r1 = 1
            r5.f6120t = r1
            boolean r2 = r5.f6126w
            if (r2 == 0) goto L14
            boolean r2 = r5.isLayoutRequested()
            if (r2 != 0) goto L14
            goto L15
        L14:
            r1 = r0
        L15:
            r5.f6126w = r1
            androidx.recyclerview.widget.RecyclerView$v r1 = r5.f6086c
            r1.z()
            androidx.recyclerview.widget.RecyclerView$o r1 = r5.f6108n
            if (r1 == 0) goto L23
            r1.K(r5)
        L23:
            r5.f6113p0 = r0
            boolean r0 = androidx.recyclerview.widget.RecyclerView.I0
            if (r0 == 0) goto L66
            java.lang.ThreadLocal<androidx.recyclerview.widget.k> r0 = androidx.recyclerview.widget.k.f6421e
            java.lang.Object r1 = r0.get()
            androidx.recyclerview.widget.k r1 = (androidx.recyclerview.widget.k) r1
            r5.f6097h0 = r1
            if (r1 != 0) goto L61
            androidx.recyclerview.widget.k r1 = new androidx.recyclerview.widget.k
            r1.<init>()
            r5.f6097h0 = r1
            android.view.Display r1 = androidx.core.view.g1.v(r5)
            boolean r2 = r5.isInEditMode()
            if (r2 != 0) goto L53
            if (r1 == 0) goto L53
            float r1 = r1.getRefreshRate()
            r2 = 1106247680(0x41f00000, float:30.0)
            int r2 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r2 < 0) goto L53
            goto L55
        L53:
            r1 = 1114636288(0x42700000, float:60.0)
        L55:
            androidx.recyclerview.widget.k r2 = r5.f6097h0
            r3 = 1315859240(0x4e6e6b28, float:1.0E9)
            float r3 = r3 / r1
            long r3 = (long) r3
            r2.f6425c = r3
            r0.set(r2)
        L61:
            androidx.recyclerview.widget.k r0 = r5.f6097h0
            r0.a(r5)
        L66:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.onAttachedToWindow():void");
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        androidx.recyclerview.widget.k kVar;
        super.onDetachedFromWindow();
        l lVar = this.O;
        if (lVar != null) {
            lVar.endAnimations();
        }
        I1();
        this.f6120t = false;
        o oVar = this.f6108n;
        if (oVar != null) {
            oVar.L(this, this.f6086c);
        }
        this.f6129x0.clear();
        removeCallbacks(this.f6131y0);
        this.f6094g.j();
        this.f6086c.A();
        z0.a.b(this);
        if (I0 && (kVar = this.f6097h0) != null) {
            kVar.j(this);
            this.f6097h0 = null;
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int size = this.f6114q.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.f6114q.get(i10).onDraw(canvas, this, this.f6101j0);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0068  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean onGenericMotionEvent(android.view.MotionEvent r6) {
        /*
            r5 = this;
            androidx.recyclerview.widget.RecyclerView$o r0 = r5.f6108n
            r1 = 0
            if (r0 != 0) goto L6
            return r1
        L6:
            boolean r0 = r5.f6132z
            if (r0 == 0) goto Lb
            return r1
        Lb:
            int r0 = r6.getAction()
            r2 = 8
            if (r0 != r2) goto L78
            int r0 = r6.getSource()
            r0 = r0 & 2
            r2 = 0
            if (r0 == 0) goto L3e
            androidx.recyclerview.widget.RecyclerView$o r0 = r5.f6108n
            boolean r0 = r0.w()
            if (r0 == 0) goto L2c
            r0 = 9
            float r0 = r6.getAxisValue(r0)
            float r0 = -r0
            goto L2d
        L2c:
            r0 = r2
        L2d:
            androidx.recyclerview.widget.RecyclerView$o r3 = r5.f6108n
            boolean r3 = r3.v()
            if (r3 == 0) goto L3c
            r3 = 10
            float r3 = r6.getAxisValue(r3)
            goto L64
        L3c:
            r3 = r2
            goto L64
        L3e:
            int r0 = r6.getSource()
            r3 = 4194304(0x400000, float:5.877472E-39)
            r0 = r0 & r3
            if (r0 == 0) goto L62
            r0 = 26
            float r0 = r6.getAxisValue(r0)
            androidx.recyclerview.widget.RecyclerView$o r3 = r5.f6108n
            boolean r3 = r3.w()
            if (r3 == 0) goto L57
            float r0 = -r0
            goto L3c
        L57:
            androidx.recyclerview.widget.RecyclerView$o r3 = r5.f6108n
            boolean r3 = r3.v()
            if (r3 == 0) goto L62
            r3 = r0
            r0 = r2
            goto L64
        L62:
            r0 = r2
            r3 = r0
        L64:
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 != 0) goto L6c
            int r2 = (r3 > r2 ? 1 : (r3 == r2 ? 0 : -1))
            if (r2 == 0) goto L78
        L6c:
            float r2 = r5.f6089d0
            float r3 = r3 * r2
            int r2 = (int) r3
            float r3 = r5.f6091e0
            float r0 = r0 * r3
            int r0 = (int) r0
            r3 = 1
            r5.H0(r2, r0, r6, r3)
        L78:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.onGenericMotionEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z10;
        if (this.f6132z) {
            return false;
        }
        this.f6118s = null;
        if (Y(motionEvent)) {
            r();
            return true;
        }
        o oVar = this.f6108n;
        if (oVar == null) {
            return false;
        }
        boolean v10 = oVar.v();
        boolean w10 = this.f6108n.w();
        if (this.R == null) {
            this.R = VelocityTracker.obtain();
        }
        this.R.addMovement(motionEvent);
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        if (actionMasked != 0) {
            if (actionMasked != 1) {
                if (actionMasked != 2) {
                    if (actionMasked != 3) {
                        if (actionMasked != 5) {
                            if (actionMasked == 6) {
                                S0(motionEvent);
                            }
                        } else {
                            this.Q = motionEvent.getPointerId(actionIndex);
                            int x10 = (int) (motionEvent.getX(actionIndex) + 0.5f);
                            this.U = x10;
                            this.S = x10;
                            int y10 = (int) (motionEvent.getY(actionIndex) + 0.5f);
                            this.V = y10;
                            this.T = y10;
                        }
                    } else {
                        r();
                    }
                } else {
                    int findPointerIndex = motionEvent.findPointerIndex(this.Q);
                    if (findPointerIndex < 0) {
                        Log.e("RecyclerView", "Error processing scroll; pointer index for id " + this.Q + " not found. Did any MotionEvents get skipped?");
                        return false;
                    }
                    int x11 = (int) (motionEvent.getX(findPointerIndex) + 0.5f);
                    int y11 = (int) (motionEvent.getY(findPointerIndex) + 0.5f);
                    if (this.P != 1) {
                        int i10 = x11 - this.S;
                        int i11 = y11 - this.T;
                        if (v10 && Math.abs(i10) > this.W) {
                            this.U = x11;
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        if (w10 && Math.abs(i11) > this.W) {
                            this.V = y11;
                            z10 = true;
                        }
                        if (z10) {
                            setScrollState(1);
                        }
                    }
                }
            } else {
                this.R.clear();
                H1(0);
            }
        } else {
            if (this.A) {
                this.A = false;
            }
            this.Q = motionEvent.getPointerId(0);
            int x12 = (int) (motionEvent.getX() + 0.5f);
            this.U = x12;
            this.S = x12;
            int y12 = (int) (motionEvent.getY() + 0.5f);
            this.V = y12;
            this.T = y12;
            if (F1(motionEvent) || this.P == 2) {
                getParent().requestDisallowInterceptTouchEvent(true);
                setScrollState(1);
                H1(1);
            }
            int[] iArr = this.f6125v0;
            iArr[1] = 0;
            iArr[0] = 0;
            int i12 = v10;
            if (w10) {
                i12 = (v10 ? 1 : 0) | 2;
            }
            E1(i12, 0);
        }
        if (this.P != 1) {
            return false;
        }
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        androidx.core.os.p.a("RV OnLayout");
        F();
        androidx.core.os.p.b();
        this.f6126w = true;
    }

    @Override // android.view.View
    protected void onMeasure(int i10, int i11) {
        o oVar = this.f6108n;
        if (oVar == null) {
            A(i10, i11);
            return;
        }
        boolean z10 = false;
        if (oVar.z0()) {
            int mode = View.MeasureSpec.getMode(i10);
            int mode2 = View.MeasureSpec.getMode(i11);
            this.f6108n.h1(this.f6086c, this.f6101j0, i10, i11);
            if (mode == 1073741824 && mode2 == 1073741824) {
                z10 = true;
            }
            this.f6133z0 = z10;
            if (!z10 && this.f6106m != null) {
                if (this.f6101j0.f6139e == 1) {
                    G();
                }
                this.f6108n.J1(i10, i11);
                this.f6101j0.f6144j = true;
                H();
                this.f6108n.M1(i10, i11);
                if (this.f6108n.P1()) {
                    this.f6108n.J1(View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 1073741824));
                    this.f6101j0.f6144j = true;
                    H();
                    this.f6108n.M1(i10, i11);
                }
                this.A0 = getMeasuredWidth();
                this.B0 = getMeasuredHeight();
            }
        } else if (this.f6122u) {
            this.f6108n.h1(this.f6086c, this.f6101j0, i10, i11);
        } else {
            if (this.C) {
                D1();
                P0();
                X0();
                Q0();
                a0 a0Var = this.f6101j0;
                if (a0Var.f6146l) {
                    a0Var.f6142h = true;
                } else {
                    this.f6090e.j();
                    this.f6101j0.f6142h = false;
                }
                this.C = false;
                G1(false);
            } else if (this.f6101j0.f6146l) {
                setMeasuredDimension(getMeasuredWidth(), getMeasuredHeight());
                return;
            }
            Adapter adapter = this.f6106m;
            if (adapter != null) {
                this.f6101j0.f6140f = adapter.getItemCount();
            } else {
                this.f6101j0.f6140f = 0;
            }
            D1();
            this.f6108n.h1(this.f6086c, this.f6101j0, i10, i11);
            G1(false);
            this.f6101j0.f6142h = false;
        }
    }

    @Override // android.view.ViewGroup
    protected boolean onRequestFocusInDescendants(int i10, Rect rect) {
        if (C0()) {
            return false;
        }
        return super.onRequestFocusInDescendants(i10, rect);
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof y)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        y yVar = (y) parcelable;
        this.f6088d = yVar;
        super.onRestoreInstanceState(yVar.a());
        requestLayout();
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        y yVar = new y(super.onSaveInstanceState());
        y yVar2 = this.f6088d;
        if (yVar2 != null) {
            yVar.e(yVar2);
        } else {
            o oVar = this.f6108n;
            if (oVar != null) {
                yVar.f6213c = oVar.l1();
            } else {
                yVar.f6213c = null;
            }
        }
        return yVar;
    }

    @Override // android.view.View
    protected void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        if (i10 != i12 || i11 != i13) {
            z0();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00f8  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean onTouchEvent(android.view.MotionEvent r18) {
        /*
            Method dump skipped, instructions count: 499
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.onTouchEvent(android.view.MotionEvent):boolean");
    }

    void p(String str) {
        if (C0()) {
            if (str == null) {
                throw new IllegalStateException("Cannot call this method while RecyclerView is computing a layout or scrolling" + T());
            }
            throw new IllegalStateException(str);
        } else if (this.I > 0) {
            Log.w("RecyclerView", "Cannot call this method in a scroll callback. Scroll callbacks mightbe run during a measure & layout pass where you cannot change theRecyclerView data. Any method call that might change the structureof the RecyclerView or the adapter contents should be postponed tothe next frame.", new IllegalStateException("" + T()));
        }
    }

    boolean q(e0 e0Var) {
        l lVar = this.O;
        if (lVar != null && !lVar.canReuseUpdatedViewHolder(e0Var, e0Var.getUnmodifiedPayloads())) {
            return false;
        }
        return true;
    }

    Rect q0(View view) {
        p pVar = (p) view.getLayoutParams();
        if (!pVar.f6195c) {
            return pVar.f6194b;
        }
        if (this.f6101j0.e() && (pVar.e() || pVar.g())) {
            return pVar.f6194b;
        }
        Rect rect = pVar.f6194b;
        rect.set(0, 0, 0, 0);
        int size = this.f6114q.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.f6100j.set(0, 0, 0, 0);
            this.f6114q.get(i10).getItemOffsets(this.f6100j, view, this, this.f6101j0);
            int i11 = rect.left;
            Rect rect2 = this.f6100j;
            rect.left = i11 + rect2.left;
            rect.top += rect2.top;
            rect.right += rect2.right;
            rect.bottom += rect2.bottom;
        }
        pVar.f6195c = false;
        return rect;
    }

    void q1() {
        int j10 = this.f6092f.j();
        for (int i10 = 0; i10 < j10; i10++) {
            e0 l02 = l0(this.f6092f.i(i10));
            if (!l02.shouldIgnore()) {
                l02.saveOldPosition();
            }
        }
    }

    boolean r1(int i10, int i11, MotionEvent motionEvent, int i12) {
        int i13;
        int i14;
        int i15;
        int i16;
        boolean z10;
        y();
        if (this.f6106m != null) {
            int[] iArr = this.f6127w0;
            iArr[0] = 0;
            iArr[1] = 0;
            s1(i10, i11, iArr);
            int[] iArr2 = this.f6127w0;
            int i17 = iArr2[0];
            int i18 = iArr2[1];
            i13 = i18;
            i14 = i17;
            i15 = i10 - i17;
            i16 = i11 - i18;
        } else {
            i13 = 0;
            i14 = 0;
            i15 = 0;
            i16 = 0;
        }
        if (!this.f6114q.isEmpty()) {
            invalidate();
        }
        int[] iArr3 = this.f6127w0;
        iArr3[0] = 0;
        iArr3[1] = 0;
        K(i14, i13, i15, i16, this.f6123u0, i12, iArr3);
        int[] iArr4 = this.f6127w0;
        int i19 = iArr4[0];
        int i20 = i15 - i19;
        int i21 = iArr4[1];
        int i22 = i16 - i21;
        if (i19 == 0 && i21 == 0) {
            z10 = false;
        } else {
            z10 = true;
        }
        int i23 = this.U;
        int[] iArr5 = this.f6123u0;
        int i24 = iArr5[0];
        this.U = i23 - i24;
        int i25 = this.V;
        int i26 = iArr5[1];
        this.V = i25 - i26;
        int[] iArr6 = this.f6125v0;
        iArr6[0] = iArr6[0] + i24;
        iArr6[1] = iArr6[1] + i26;
        if (getOverScrollMode() != 2) {
            if (motionEvent != null && !u0.b(motionEvent, 8194)) {
                Z0(motionEvent.getX(), i20, motionEvent.getY(), i22);
            }
            u(i10, i11);
        }
        if (i14 != 0 || i13 != 0) {
            M(i14, i13);
        }
        if (!awakenScrollBars()) {
            invalidate();
        }
        if (z10 || i14 != 0 || i13 != 0) {
            return true;
        }
        return false;
    }

    @Override // android.view.ViewGroup
    protected void removeDetachedView(View view, boolean z10) {
        e0 l02 = l0(view);
        if (l02 != null) {
            if (l02.isTmpDetached()) {
                l02.clearTmpDetachFlag();
            } else if (!l02.shouldIgnore()) {
                throw new IllegalArgumentException("Called removeDetachedView with a view which is not flagged as tmp detached." + l02 + T());
            }
        }
        view.clearAnimation();
        D(view);
        super.removeDetachedView(view, z10);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestChildFocus(View view, View view2) {
        if (!this.f6108n.j1(this, this.f6101j0, view, view2) && view2 != null) {
            m1(view, view2);
        }
        super.requestChildFocus(view, view2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z10) {
        return this.f6108n.A1(this, view, rect, z10);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z10) {
        int size = this.f6116r.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.f6116r.get(i10).e(z10);
        }
        super.requestDisallowInterceptTouchEvent(z10);
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        if (this.f6128x == 0 && !this.f6132z) {
            super.requestLayout();
        } else {
            this.f6130y = true;
        }
    }

    void s1(int i10, int i11, int[] iArr) {
        int i12;
        int i13;
        D1();
        P0();
        androidx.core.os.p.a("RV Scroll");
        U(this.f6101j0);
        if (i10 != 0) {
            i12 = this.f6108n.F1(i10, this.f6086c, this.f6101j0);
        } else {
            i12 = 0;
        }
        if (i11 != 0) {
            i13 = this.f6108n.H1(i11, this.f6086c, this.f6101j0);
        } else {
            i13 = 0;
        }
        androidx.core.os.p.b();
        l1();
        Q0();
        G1(false);
        if (iArr != null) {
            iArr[0] = i12;
            iArr[1] = i13;
        }
    }

    @Override // android.view.View
    public void scrollBy(int i10, int i11) {
        o oVar = this.f6108n;
        if (oVar == null) {
            Log.e("RecyclerView", "Cannot scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
        } else if (this.f6132z) {
        } else {
            boolean v10 = oVar.v();
            boolean w10 = this.f6108n.w();
            if (v10 || w10) {
                if (!v10) {
                    i10 = 0;
                }
                if (!w10) {
                    i11 = 0;
                }
                r1(i10, i11, null, 0);
            }
        }
    }

    @Override // android.view.View
    public void scrollTo(int i10, int i11) {
        Log.w("RecyclerView", "RecyclerView does not support scrolling to an absolute position. Use scrollToPosition instead");
    }

    @Override // android.view.View, android.view.accessibility.AccessibilityEventSource
    public void sendAccessibilityEventUnchecked(AccessibilityEvent accessibilityEvent) {
        if (x1(accessibilityEvent)) {
            return;
        }
        super.sendAccessibilityEventUnchecked(accessibilityEvent);
    }

    public void setAccessibilityDelegateCompat(androidx.recyclerview.widget.w wVar) {
        this.f6115q0 = wVar;
        g1.p0(this, wVar);
    }

    public void setAdapter(Adapter adapter) {
        setLayoutFrozen(false);
        u1(adapter, false, true);
        Y0(false);
        requestLayout();
    }

    public void setChildDrawingOrderCallback(j jVar) {
        boolean z10;
        if (jVar == this.f6117r0) {
            return;
        }
        this.f6117r0 = jVar;
        if (jVar != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        setChildrenDrawingOrderEnabled(z10);
    }

    @Override // android.view.ViewGroup
    public void setClipToPadding(boolean z10) {
        if (z10 != this.f6096h) {
            z0();
        }
        this.f6096h = z10;
        super.setClipToPadding(z10);
        if (this.f6126w) {
            requestLayout();
        }
    }

    public void setEdgeEffectFactory(k kVar) {
        androidx.core.util.i.g(kVar);
        this.J = kVar;
        z0();
    }

    public void setHasFixedSize(boolean z10) {
        this.f6122u = z10;
    }

    public void setItemAnimator(l lVar) {
        l lVar2 = this.O;
        if (lVar2 != null) {
            lVar2.endAnimations();
            this.O.setListener(null);
        }
        this.O = lVar;
        if (lVar != null) {
            lVar.setListener(this.f6111o0);
        }
    }

    public void setItemViewCacheSize(int i10) {
        this.f6086c.L(i10);
    }

    @Deprecated
    public void setLayoutFrozen(boolean z10) {
        suppressLayout(z10);
    }

    public void setLayoutManager(o oVar) {
        if (oVar == this.f6108n) {
            return;
        }
        I1();
        if (this.f6108n != null) {
            l lVar = this.O;
            if (lVar != null) {
                lVar.endAnimations();
            }
            this.f6108n.t1(this.f6086c);
            this.f6108n.u1(this.f6086c);
            this.f6086c.c();
            if (this.f6120t) {
                this.f6108n.L(this, this.f6086c);
            }
            this.f6108n.N1(null);
            this.f6108n = null;
        } else {
            this.f6086c.c();
        }
        this.f6092f.o();
        this.f6108n = oVar;
        if (oVar != null) {
            if (oVar.f6170b == null) {
                oVar.N1(this);
                if (this.f6120t) {
                    this.f6108n.K(this);
                }
            } else {
                throw new IllegalArgumentException("LayoutManager " + oVar + " is already attached to a RecyclerView:" + oVar.f6170b.T());
            }
        }
        this.f6086c.P();
        requestLayout();
    }

    @Override // android.view.ViewGroup
    @Deprecated
    public void setLayoutTransition(LayoutTransition layoutTransition) {
        if (layoutTransition == null) {
            super.setLayoutTransition(null);
            return;
        }
        throw new IllegalArgumentException("Providing a LayoutTransition into RecyclerView is not supported. Please use setItemAnimator() instead for animating changes to the items in this RecyclerView");
    }

    @Override // android.view.View
    public void setNestedScrollingEnabled(boolean z10) {
        getScrollingChildHelper().m(z10);
    }

    public void setOnFlingListener(r rVar) {
        this.f6083a0 = rVar;
    }

    @Deprecated
    public void setOnScrollListener(t tVar) {
        this.f6103k0 = tVar;
    }

    public void setPreserveFocusAfterLayout(boolean z10) {
        this.f6093f0 = z10;
    }

    public void setRecycledViewPool(u uVar) {
        this.f6086c.J(uVar);
    }

    @Deprecated
    public void setRecyclerListener(w wVar) {
        this.f6110o = wVar;
    }

    void setScrollState(int i10) {
        if (i10 == this.P) {
            return;
        }
        this.P = i10;
        if (i10 != 2) {
            J1();
        }
        L(i10);
    }

    public void setScrollingTouchSlop(int i10) {
        ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
        if (i10 != 0) {
            if (i10 != 1) {
                Log.w("RecyclerView", "setScrollingTouchSlop(): bad argument constant " + i10 + "; using default value");
            } else {
                this.W = viewConfiguration.getScaledPagingTouchSlop();
                return;
            }
        }
        this.W = viewConfiguration.getScaledTouchSlop();
    }

    public void setViewCacheExtension(c0 c0Var) {
        this.f6086c.K(c0Var);
    }

    @Override // android.view.View
    public boolean startNestedScroll(int i10) {
        return getScrollingChildHelper().o(i10);
    }

    @Override // android.view.View
    public void stopNestedScroll() {
        getScrollingChildHelper().q();
    }

    @Override // android.view.ViewGroup
    public final void suppressLayout(boolean z10) {
        if (z10 != this.f6132z) {
            p("Do not suppressLayout in layout or scroll");
            if (!z10) {
                this.f6132z = false;
                if (this.f6130y && this.f6108n != null && this.f6106m != null) {
                    requestLayout();
                }
                this.f6130y = false;
                return;
            }
            long uptimeMillis = SystemClock.uptimeMillis();
            onTouchEvent(MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0));
            this.f6132z = true;
            this.A = true;
            I1();
        }
    }

    void t() {
        int j10 = this.f6092f.j();
        for (int i10 = 0; i10 < j10; i10++) {
            e0 l02 = l0(this.f6092f.i(i10));
            if (!l02.shouldIgnore()) {
                l02.clearOldPosition();
            }
        }
        this.f6086c.d();
    }

    public boolean t0() {
        if (this.f6126w && !this.F && !this.f6090e.p()) {
            return false;
        }
        return true;
    }

    public void t1(int i10) {
        if (this.f6132z) {
            return;
        }
        I1();
        o oVar = this.f6108n;
        if (oVar == null) {
            Log.e("RecyclerView", "Cannot scroll to position a LayoutManager set. Call setLayoutManager with a non-null argument.");
            return;
        }
        oVar.G1(i10);
        awakenScrollBars();
    }

    void u(int i10, int i11) {
        boolean z10;
        EdgeEffect edgeEffect = this.K;
        if (edgeEffect != null && !edgeEffect.isFinished() && i10 > 0) {
            this.K.onRelease();
            z10 = this.K.isFinished();
        } else {
            z10 = false;
        }
        EdgeEffect edgeEffect2 = this.M;
        if (edgeEffect2 != null && !edgeEffect2.isFinished() && i10 < 0) {
            this.M.onRelease();
            z10 |= this.M.isFinished();
        }
        EdgeEffect edgeEffect3 = this.L;
        if (edgeEffect3 != null && !edgeEffect3.isFinished() && i11 > 0) {
            this.L.onRelease();
            z10 |= this.L.isFinished();
        }
        EdgeEffect edgeEffect4 = this.N;
        if (edgeEffect4 != null && !edgeEffect4.isFinished() && i11 < 0) {
            this.N.onRelease();
            z10 |= this.N.isFinished();
        }
        if (z10) {
            g1.g0(this);
        }
    }

    int v(int i10) {
        return w(i10, this.K, this.M, getWidth());
    }

    void v0() {
        this.f6090e = new androidx.recyclerview.widget.a(new f());
    }

    boolean v1(e0 e0Var, int i10) {
        if (C0()) {
            e0Var.mPendingAccessibilityState = i10;
            this.f6129x0.add(e0Var);
            return false;
        }
        g1.A0(e0Var.itemView, i10);
        return true;
    }

    int x(int i10) {
        return w(i10, this.L, this.N, getHeight());
    }

    boolean x1(AccessibilityEvent accessibilityEvent) {
        int i10;
        int i11 = 0;
        if (!C0()) {
            return false;
        }
        if (accessibilityEvent != null) {
            i10 = androidx.core.view.accessibility.b.a(accessibilityEvent);
        } else {
            i10 = 0;
        }
        if (i10 != 0) {
            i11 = i10;
        }
        this.B |= i11;
        return true;
    }

    void y() {
        if (this.f6126w && !this.F) {
            if (!this.f6090e.p()) {
                return;
            }
            if (this.f6090e.o(4) && !this.f6090e.o(11)) {
                androidx.core.os.p.a("RV PartialInvalidate");
                D1();
                P0();
                this.f6090e.w();
                if (!this.f6130y) {
                    if (u0()) {
                        F();
                    } else {
                        this.f6090e.i();
                    }
                }
                G1(true);
                Q0();
                androidx.core.os.p.b();
                return;
            } else if (this.f6090e.p()) {
                androidx.core.os.p.a("RV FullInvalidate");
                F();
                androidx.core.os.p.b();
                return;
            } else {
                return;
            }
        }
        androidx.core.os.p.a("RV FullInvalidate");
        F();
        androidx.core.os.p.b();
    }

    void y0(StateListDrawable stateListDrawable, Drawable drawable, StateListDrawable stateListDrawable2, Drawable drawable2) {
        if (stateListDrawable != null && drawable != null && stateListDrawable2 != null && drawable2 != null) {
            Resources resources = getContext().getResources();
            new androidx.recyclerview.widget.j(this, stateListDrawable, drawable, stateListDrawable2, drawable2, resources.getDimensionPixelSize(R$dimen.fastscroll_default_thickness), resources.getDimensionPixelSize(R$dimen.fastscroll_minimum_range), resources.getDimensionPixelOffset(R$dimen.fastscroll_margin));
            return;
        }
        throw new IllegalArgumentException("Trying to set fast scroller without both required drawables." + T());
    }

    public void y1(int i10, int i11) {
        z1(i10, i11, null);
    }

    void z0() {
        this.N = null;
        this.L = null;
        this.M = null;
        this.K = null;
    }

    public void z1(int i10, int i11, Interpolator interpolator) {
        A1(i10, i11, interpolator, Integer.MIN_VALUE);
    }

    public RecyclerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.recyclerViewStyle);
    }

    /* loaded from: classes.dex */
    public static class y extends a1.a {
        public static final Parcelable.Creator<y> CREATOR = new a();

        /* renamed from: c  reason: collision with root package name */
        Parcelable f6213c;

        /* loaded from: classes.dex */
        class a implements Parcelable.ClassLoaderCreator<y> {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a */
            public y createFromParcel(Parcel parcel) {
                return new y(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* renamed from: b */
            public y createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new y(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: c */
            public y[] newArray(int i10) {
                return new y[i10];
            }
        }

        y(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f6213c = parcel.readParcelable(classLoader == null ? o.class.getClassLoader() : classLoader);
        }

        void e(y yVar) {
            this.f6213c = yVar.f6213c;
        }

        @Override // a1.a, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeParcelable(this.f6213c, 0);
        }

        y(Parcelable parcelable) {
            super(parcelable);
        }
    }

    public RecyclerView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f6084b = new x();
        this.f6086c = new v();
        this.f6094g = new androidx.recyclerview.widget.b0();
        this.f6098i = new a();
        this.f6100j = new Rect();
        this.f6102k = new Rect();
        this.f6104l = new RectF();
        this.f6112p = new ArrayList();
        this.f6114q = new ArrayList<>();
        this.f6116r = new ArrayList<>();
        this.f6128x = 0;
        this.F = false;
        this.G = false;
        this.H = 0;
        this.I = 0;
        this.J = N0;
        this.O = new androidx.recyclerview.widget.g();
        this.P = 0;
        this.Q = -1;
        this.f6089d0 = Float.MIN_VALUE;
        this.f6091e0 = Float.MIN_VALUE;
        this.f6093f0 = true;
        this.f6095g0 = new d0();
        this.f6099i0 = I0 ? new k.b() : null;
        this.f6101j0 = new a0();
        this.f6107m0 = false;
        this.f6109n0 = false;
        this.f6111o0 = new m();
        this.f6113p0 = false;
        this.f6119s0 = new int[2];
        this.f6123u0 = new int[2];
        this.f6125v0 = new int[2];
        this.f6127w0 = new int[2];
        this.f6129x0 = new ArrayList();
        this.f6131y0 = new b();
        this.A0 = 0;
        this.B0 = 0;
        this.C0 = new d();
        setScrollContainer(true);
        setFocusableInTouchMode(true);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.W = viewConfiguration.getScaledTouchSlop();
        this.f6089d0 = r2.b(viewConfiguration, context);
        this.f6091e0 = r2.d(viewConfiguration, context);
        this.f6085b0 = viewConfiguration.getScaledMinimumFlingVelocity();
        this.f6087c0 = viewConfiguration.getScaledMaximumFlingVelocity();
        this.f6082a = context.getResources().getDisplayMetrics().density * 160.0f * 386.0878f * 0.84f;
        setWillNotDraw(getOverScrollMode() == 2);
        this.O.setListener(this.f6111o0);
        v0();
        x0();
        w0();
        if (g1.z(this) == 0) {
            g1.A0(this, 1);
        }
        this.D = (AccessibilityManager) getContext().getSystemService("accessibility");
        setAccessibilityDelegateCompat(new androidx.recyclerview.widget.w(this));
        int[] iArr = R$styleable.RecyclerView;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, i10, 0);
        g1.n0(this, context, iArr, attributeSet, obtainStyledAttributes, i10, 0);
        String string = obtainStyledAttributes.getString(R$styleable.RecyclerView_layoutManager);
        if (obtainStyledAttributes.getInt(R$styleable.RecyclerView_android_descendantFocusability, -1) == -1) {
            setDescendantFocusability(MediaHttpUploader.MINIMUM_CHUNK_SIZE);
        }
        this.f6096h = obtainStyledAttributes.getBoolean(R$styleable.RecyclerView_android_clipToPadding, true);
        boolean z10 = obtainStyledAttributes.getBoolean(R$styleable.RecyclerView_fastScrollEnabled, false);
        this.f6124v = z10;
        if (z10) {
            y0((StateListDrawable) obtainStyledAttributes.getDrawable(R$styleable.RecyclerView_fastScrollVerticalThumbDrawable), obtainStyledAttributes.getDrawable(R$styleable.RecyclerView_fastScrollVerticalTrackDrawable), (StateListDrawable) obtainStyledAttributes.getDrawable(R$styleable.RecyclerView_fastScrollHorizontalThumbDrawable), obtainStyledAttributes.getDrawable(R$styleable.RecyclerView_fastScrollHorizontalTrackDrawable));
        }
        obtainStyledAttributes.recycle();
        z(context, string, attributeSet, i10, 0);
        int[] iArr2 = D0;
        TypedArray obtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, iArr2, i10, 0);
        g1.n0(this, context, iArr2, attributeSet, obtainStyledAttributes2, i10, 0);
        boolean z11 = obtainStyledAttributes2.getBoolean(0, true);
        obtainStyledAttributes2.recycle();
        setNestedScrollingEnabled(z11);
        z0.a.d(this, true);
    }

    /* loaded from: classes.dex */
    public static class p extends ViewGroup.MarginLayoutParams {

        /* renamed from: a  reason: collision with root package name */
        e0 f6193a;

        /* renamed from: b  reason: collision with root package name */
        final Rect f6194b;

        /* renamed from: c  reason: collision with root package name */
        boolean f6195c;

        /* renamed from: d  reason: collision with root package name */
        boolean f6196d;

        public p(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f6194b = new Rect();
            this.f6195c = true;
            this.f6196d = false;
        }

        public int a() {
            return this.f6193a.getLayoutPosition();
        }

        public boolean e() {
            return this.f6193a.isUpdated();
        }

        public boolean f() {
            return this.f6193a.isRemoved();
        }

        public boolean g() {
            return this.f6193a.isInvalid();
        }

        public p(int i10, int i11) {
            super(i10, i11);
            this.f6194b = new Rect();
            this.f6195c = true;
            this.f6196d = false;
        }

        public p(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f6194b = new Rect();
            this.f6195c = true;
            this.f6196d = false;
        }

        public p(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f6194b = new Rect();
            this.f6195c = true;
            this.f6196d = false;
        }

        public p(p pVar) {
            super((ViewGroup.LayoutParams) pVar);
            this.f6194b = new Rect();
            this.f6195c = true;
            this.f6196d = false;
        }
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        o oVar = this.f6108n;
        if (oVar != null) {
            return oVar.Q(layoutParams);
        }
        throw new IllegalStateException("RecyclerView has no LayoutManager" + T());
    }

    /* loaded from: classes.dex */
    public static abstract class i {
        public void c(int i10, int i11, Object obj) {
            b(i10, i11);
        }

        public void a() {
        }

        public void g() {
        }

        public void b(int i10, int i11) {
        }

        public void d(int i10, int i11) {
        }

        public void f(int i10, int i11) {
        }

        public void e(int i10, int i11, int i12) {
        }
    }

    /* loaded from: classes.dex */
    public static abstract class o {

        /* renamed from: a  reason: collision with root package name */
        androidx.recyclerview.widget.f f6169a;

        /* renamed from: b  reason: collision with root package name */
        RecyclerView f6170b;

        /* renamed from: c  reason: collision with root package name */
        private final a0.b f6171c;

        /* renamed from: d  reason: collision with root package name */
        private final a0.b f6172d;

        /* renamed from: e  reason: collision with root package name */
        androidx.recyclerview.widget.a0 f6173e;

        /* renamed from: f  reason: collision with root package name */
        androidx.recyclerview.widget.a0 f6174f;

        /* renamed from: g  reason: collision with root package name */
        z f6175g;

        /* renamed from: h  reason: collision with root package name */
        boolean f6176h;

        /* renamed from: i  reason: collision with root package name */
        boolean f6177i;

        /* renamed from: j  reason: collision with root package name */
        boolean f6178j;

        /* renamed from: k  reason: collision with root package name */
        private boolean f6179k;

        /* renamed from: l  reason: collision with root package name */
        private boolean f6180l;

        /* renamed from: m  reason: collision with root package name */
        int f6181m;

        /* renamed from: n  reason: collision with root package name */
        boolean f6182n;

        /* renamed from: o  reason: collision with root package name */
        private int f6183o;

        /* renamed from: p  reason: collision with root package name */
        private int f6184p;

        /* renamed from: q  reason: collision with root package name */
        private int f6185q;

        /* renamed from: r  reason: collision with root package name */
        private int f6186r;

        /* loaded from: classes.dex */
        class a implements a0.b {
            a() {
            }

            @Override // androidx.recyclerview.widget.a0.b
            public View a(int i10) {
                return o.this.T(i10);
            }

            @Override // androidx.recyclerview.widget.a0.b
            public int b(View view) {
                return o.this.b0(view) - ((ViewGroup.MarginLayoutParams) ((p) view.getLayoutParams())).leftMargin;
            }

            @Override // androidx.recyclerview.widget.a0.b
            public int c() {
                return o.this.getPaddingLeft();
            }

            @Override // androidx.recyclerview.widget.a0.b
            public int d() {
                return o.this.v0() - o.this.getPaddingRight();
            }

            @Override // androidx.recyclerview.widget.a0.b
            public int e(View view) {
                return o.this.e0(view) + ((ViewGroup.MarginLayoutParams) ((p) view.getLayoutParams())).rightMargin;
            }
        }

        /* loaded from: classes.dex */
        class b implements a0.b {
            b() {
            }

            @Override // androidx.recyclerview.widget.a0.b
            public View a(int i10) {
                return o.this.T(i10);
            }

            @Override // androidx.recyclerview.widget.a0.b
            public int b(View view) {
                return o.this.f0(view) - ((ViewGroup.MarginLayoutParams) ((p) view.getLayoutParams())).topMargin;
            }

            @Override // androidx.recyclerview.widget.a0.b
            public int c() {
                return o.this.getPaddingTop();
            }

            @Override // androidx.recyclerview.widget.a0.b
            public int d() {
                return o.this.h0() - o.this.getPaddingBottom();
            }

            @Override // androidx.recyclerview.widget.a0.b
            public int e(View view) {
                return o.this.Z(view) + ((ViewGroup.MarginLayoutParams) ((p) view.getLayoutParams())).bottomMargin;
            }
        }

        /* loaded from: classes.dex */
        public interface c {
            void a(int i10, int i11);
        }

        /* loaded from: classes.dex */
        public static class d {

            /* renamed from: a  reason: collision with root package name */
            public int f6189a;

            /* renamed from: b  reason: collision with root package name */
            public int f6190b;

            /* renamed from: c  reason: collision with root package name */
            public boolean f6191c;

            /* renamed from: d  reason: collision with root package name */
            public boolean f6192d;
        }

        public o() {
            a aVar = new a();
            this.f6171c = aVar;
            b bVar = new b();
            this.f6172d = bVar;
            this.f6173e = new androidx.recyclerview.widget.a0(aVar);
            this.f6174f = new androidx.recyclerview.widget.a0(bVar);
            this.f6176h = false;
            this.f6177i = false;
            this.f6178j = false;
            this.f6179k = true;
            this.f6180l = true;
        }

        private boolean A0(RecyclerView recyclerView, int i10, int i11) {
            View focusedChild = recyclerView.getFocusedChild();
            if (focusedChild == null) {
                return false;
            }
            int paddingLeft = getPaddingLeft();
            int paddingTop = getPaddingTop();
            int v02 = v0() - getPaddingRight();
            int h02 = h0() - getPaddingBottom();
            Rect rect = this.f6170b.f6100j;
            a0(focusedChild, rect);
            if (rect.left - i10 >= v02 || rect.right - i10 <= paddingLeft || rect.top - i11 >= h02 || rect.bottom - i11 <= paddingTop) {
                return false;
            }
            return true;
        }

        private static boolean E0(int i10, int i11, int i12) {
            int mode = View.MeasureSpec.getMode(i11);
            int size = View.MeasureSpec.getSize(i11);
            if (i12 > 0 && i10 != i12) {
                return false;
            }
            if (mode != Integer.MIN_VALUE) {
                if (mode == 0) {
                    return true;
                }
                if (mode != 1073741824 || size != i10) {
                    return false;
                }
                return true;
            } else if (size < i10) {
                return false;
            } else {
                return true;
            }
        }

        private void E1(v vVar, int i10, View view) {
            e0 l02 = RecyclerView.l0(view);
            if (l02.shouldIgnore()) {
                return;
            }
            if (l02.isInvalid() && !l02.isRemoved() && !this.f6170b.f6106m.hasStableIds()) {
                z1(i10);
                vVar.H(l02);
                return;
            }
            I(i10);
            vVar.I(view);
            this.f6170b.f6094g.k(l02);
        }

        private void J(int i10, View view) {
            this.f6169a.d(i10);
        }

        /* JADX WARN: Code restructure failed: missing block: B:9:0x0017, code lost:
            if (r5 == 1073741824) goto L8;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public static int V(int r4, int r5, int r6, int r7, boolean r8) {
            /*
                int r4 = r4 - r6
                r6 = 0
                int r4 = java.lang.Math.max(r6, r4)
                r0 = -2
                r1 = -1
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = 1073741824(0x40000000, float:2.0)
                if (r8 == 0) goto L1a
                if (r7 < 0) goto L11
                goto L1c
            L11:
                if (r7 != r1) goto L2f
                if (r5 == r2) goto L20
                if (r5 == 0) goto L2f
                if (r5 == r3) goto L20
                goto L2f
            L1a:
                if (r7 < 0) goto L1e
            L1c:
                r5 = r3
                goto L31
            L1e:
                if (r7 != r1) goto L22
            L20:
                r7 = r4
                goto L31
            L22:
                if (r7 != r0) goto L2f
                if (r5 == r2) goto L2c
                if (r5 != r3) goto L29
                goto L2c
            L29:
                r7 = r4
                r5 = r6
                goto L31
            L2c:
                r7 = r4
                r5 = r2
                goto L31
            L2f:
                r5 = r6
                r7 = r5
            L31:
                int r4 = android.view.View.MeasureSpec.makeMeasureSpec(r7, r5)
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.o.V(int, int, int, int, boolean):int");
        }

        private int[] W(View view, Rect rect) {
            int[] iArr = new int[2];
            int paddingLeft = getPaddingLeft();
            int paddingTop = getPaddingTop();
            int v02 = v0() - getPaddingRight();
            int h02 = h0() - getPaddingBottom();
            int left = (view.getLeft() + rect.left) - view.getScrollX();
            int top = (view.getTop() + rect.top) - view.getScrollY();
            int width = rect.width() + left;
            int height = rect.height() + top;
            int i10 = left - paddingLeft;
            int min = Math.min(0, i10);
            int i11 = top - paddingTop;
            int min2 = Math.min(0, i11);
            int i12 = width - v02;
            int max = Math.max(0, i12);
            int max2 = Math.max(0, height - h02);
            if (k0() == 1) {
                if (max == 0) {
                    max = Math.max(min, i12);
                }
            } else {
                if (min == 0) {
                    min = Math.min(i10, max);
                }
                max = min;
            }
            if (min2 == 0) {
                min2 = Math.min(i11, max2);
            }
            iArr[0] = max;
            iArr[1] = min2;
            return iArr;
        }

        public static d p0(Context context, AttributeSet attributeSet, int i10, int i11) {
            d dVar = new d();
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.RecyclerView, i10, i11);
            dVar.f6189a = obtainStyledAttributes.getInt(R$styleable.RecyclerView_android_orientation, 1);
            dVar.f6190b = obtainStyledAttributes.getInt(R$styleable.RecyclerView_spanCount, 1);
            dVar.f6191c = obtainStyledAttributes.getBoolean(R$styleable.RecyclerView_reverseLayout, false);
            dVar.f6192d = obtainStyledAttributes.getBoolean(R$styleable.RecyclerView_stackFromEnd, false);
            obtainStyledAttributes.recycle();
            return dVar;
        }

        private void q(View view, int i10, boolean z10) {
            e0 l02 = RecyclerView.l0(view);
            if (!z10 && !l02.isRemoved()) {
                this.f6170b.f6094g.p(l02);
            } else {
                this.f6170b.f6094g.b(l02);
            }
            p pVar = (p) view.getLayoutParams();
            if (!l02.wasReturnedFromScrap() && !l02.isScrap()) {
                if (view.getParent() == this.f6170b) {
                    int m10 = this.f6169a.m(view);
                    if (i10 == -1) {
                        i10 = this.f6169a.g();
                    }
                    if (m10 != -1) {
                        if (m10 != i10) {
                            this.f6170b.f6108n.J0(m10, i10);
                        }
                    } else {
                        throw new IllegalStateException("Added View has RecyclerView as parent but view is not a real child. Unfiltered index:" + this.f6170b.indexOfChild(view) + this.f6170b.T());
                    }
                } else {
                    this.f6169a.a(view, i10, false);
                    pVar.f6195c = true;
                    z zVar = this.f6175g;
                    if (zVar != null && zVar.isRunning()) {
                        this.f6175g.onChildAttachedToWindow(view);
                    }
                }
            } else {
                if (l02.isScrap()) {
                    l02.unScrap();
                } else {
                    l02.clearReturnedFromScrapFlag();
                }
                this.f6169a.c(view, i10, view.getLayoutParams(), false);
            }
            if (pVar.f6196d) {
                l02.itemView.invalidate();
                pVar.f6196d = false;
            }
        }

        public static int y(int i10, int i11, int i12) {
            int mode = View.MeasureSpec.getMode(i10);
            int size = View.MeasureSpec.getSize(i10);
            if (mode != Integer.MIN_VALUE) {
                if (mode != 1073741824) {
                    return Math.max(i11, i12);
                }
                return size;
            }
            return Math.min(size, Math.max(i11, i12));
        }

        public boolean A1(RecyclerView recyclerView, View view, Rect rect, boolean z10) {
            return B1(recyclerView, view, rect, z10, false);
        }

        public int B(a0 a0Var) {
            return 0;
        }

        public final boolean B0() {
            return this.f6180l;
        }

        public boolean B1(RecyclerView recyclerView, View view, Rect rect, boolean z10, boolean z11) {
            int[] W = W(view, rect);
            int i10 = W[0];
            int i11 = W[1];
            if ((z11 && !A0(recyclerView, i10, i11)) || (i10 == 0 && i11 == 0)) {
                return false;
            }
            if (z10) {
                recyclerView.scrollBy(i10, i11);
            } else {
                recyclerView.y1(i10, i11);
            }
            return true;
        }

        public int C(a0 a0Var) {
            return 0;
        }

        public boolean C0(v vVar, a0 a0Var) {
            return false;
        }

        public void C1() {
            RecyclerView recyclerView = this.f6170b;
            if (recyclerView != null) {
                recyclerView.requestLayout();
            }
        }

        public int D(a0 a0Var) {
            return 0;
        }

        public boolean D0() {
            return this.f6179k;
        }

        public void D1() {
            this.f6176h = true;
        }

        public int E(a0 a0Var) {
            return 0;
        }

        public int F(a0 a0Var) {
            return 0;
        }

        public boolean F0() {
            z zVar = this.f6175g;
            if (zVar != null && zVar.isRunning()) {
                return true;
            }
            return false;
        }

        public int F1(int i10, v vVar, a0 a0Var) {
            return 0;
        }

        public int G(a0 a0Var) {
            return 0;
        }

        public boolean G0(View view, boolean z10, boolean z11) {
            boolean z12;
            if (this.f6173e.b(view, 24579) && this.f6174f.b(view, 24579)) {
                z12 = true;
            } else {
                z12 = false;
            }
            if (z10) {
                return z12;
            }
            return !z12;
        }

        public void H(v vVar) {
            for (int U = U() - 1; U >= 0; U--) {
                E1(vVar, U, T(U));
            }
        }

        public void H0(View view, int i10, int i11, int i12, int i13) {
            p pVar = (p) view.getLayoutParams();
            Rect rect = pVar.f6194b;
            view.layout(i10 + rect.left + ((ViewGroup.MarginLayoutParams) pVar).leftMargin, i11 + rect.top + ((ViewGroup.MarginLayoutParams) pVar).topMargin, (i12 - rect.right) - ((ViewGroup.MarginLayoutParams) pVar).rightMargin, (i13 - rect.bottom) - ((ViewGroup.MarginLayoutParams) pVar).bottomMargin);
        }

        public int H1(int i10, v vVar, a0 a0Var) {
            return 0;
        }

        public void I(int i10) {
            J(i10, T(i10));
        }

        public void I0(View view, int i10, int i11) {
            p pVar = (p) view.getLayoutParams();
            Rect q02 = this.f6170b.q0(view);
            int i12 = i10 + q02.left + q02.right;
            int i13 = i11 + q02.top + q02.bottom;
            int V = V(v0(), w0(), getPaddingLeft() + getPaddingRight() + ((ViewGroup.MarginLayoutParams) pVar).leftMargin + ((ViewGroup.MarginLayoutParams) pVar).rightMargin + i12, ((ViewGroup.MarginLayoutParams) pVar).width, v());
            int V2 = V(h0(), i0(), getPaddingTop() + getPaddingBottom() + ((ViewGroup.MarginLayoutParams) pVar).topMargin + ((ViewGroup.MarginLayoutParams) pVar).bottomMargin + i13, ((ViewGroup.MarginLayoutParams) pVar).height, w());
            if (O1(view, V, V2, pVar)) {
                view.measure(V, V2);
            }
        }

        void I1(RecyclerView recyclerView) {
            J1(View.MeasureSpec.makeMeasureSpec(recyclerView.getWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(recyclerView.getHeight(), 1073741824));
        }

        public void J0(int i10, int i11) {
            View T = T(i10);
            if (T != null) {
                I(i10);
                s(T, i11);
                return;
            }
            throw new IllegalArgumentException("Cannot move a child from non-existing index:" + i10 + this.f6170b.toString());
        }

        void J1(int i10, int i11) {
            this.f6185q = View.MeasureSpec.getSize(i10);
            int mode = View.MeasureSpec.getMode(i10);
            this.f6183o = mode;
            if (mode == 0 && !RecyclerView.G0) {
                this.f6185q = 0;
            }
            this.f6186r = View.MeasureSpec.getSize(i11);
            int mode2 = View.MeasureSpec.getMode(i11);
            this.f6184p = mode2;
            if (mode2 == 0 && !RecyclerView.G0) {
                this.f6186r = 0;
            }
        }

        void K(RecyclerView recyclerView) {
            this.f6177i = true;
            O0(recyclerView);
        }

        public void K0(int i10) {
            RecyclerView recyclerView = this.f6170b;
            if (recyclerView != null) {
                recyclerView.I0(i10);
            }
        }

        public void K1(int i10, int i11) {
            this.f6170b.setMeasuredDimension(i10, i11);
        }

        void L(RecyclerView recyclerView, v vVar) {
            this.f6177i = false;
            Q0(recyclerView, vVar);
        }

        public void L0(int i10) {
            RecyclerView recyclerView = this.f6170b;
            if (recyclerView != null) {
                recyclerView.J0(i10);
            }
        }

        public void L1(Rect rect, int i10, int i11) {
            K1(y(i10, rect.width() + getPaddingLeft() + getPaddingRight(), n0()), y(i11, rect.height() + getPaddingTop() + getPaddingBottom(), m0()));
        }

        public View M(View view) {
            View W;
            RecyclerView recyclerView = this.f6170b;
            if (recyclerView == null || (W = recyclerView.W(view)) == null || this.f6169a.n(W)) {
                return null;
            }
            return W;
        }

        void M1(int i10, int i11) {
            int U = U();
            if (U == 0) {
                this.f6170b.A(i10, i11);
                return;
            }
            int i12 = Integer.MIN_VALUE;
            int i13 = Integer.MAX_VALUE;
            int i14 = Integer.MIN_VALUE;
            int i15 = Integer.MAX_VALUE;
            for (int i16 = 0; i16 < U; i16++) {
                View T = T(i16);
                Rect rect = this.f6170b.f6100j;
                a0(T, rect);
                int i17 = rect.left;
                if (i17 < i15) {
                    i15 = i17;
                }
                int i18 = rect.right;
                if (i18 > i12) {
                    i12 = i18;
                }
                int i19 = rect.top;
                if (i19 < i13) {
                    i13 = i19;
                }
                int i20 = rect.bottom;
                if (i20 > i14) {
                    i14 = i20;
                }
            }
            this.f6170b.f6100j.set(i15, i13, i12, i14);
            L1(this.f6170b.f6100j, i10, i11);
        }

        public View N(int i10) {
            int U = U();
            for (int i11 = 0; i11 < U; i11++) {
                View T = T(i11);
                e0 l02 = RecyclerView.l0(T);
                if (l02 != null && l02.getLayoutPosition() == i10 && !l02.shouldIgnore() && (this.f6170b.f6101j0.e() || !l02.isRemoved())) {
                    return T;
                }
            }
            return null;
        }

        public boolean N0(RecyclerView recyclerView, ArrayList<View> arrayList, int i10, int i11) {
            return false;
        }

        void N1(RecyclerView recyclerView) {
            if (recyclerView == null) {
                this.f6170b = null;
                this.f6169a = null;
                this.f6185q = 0;
                this.f6186r = 0;
            } else {
                this.f6170b = recyclerView;
                this.f6169a = recyclerView.f6092f;
                this.f6185q = recyclerView.getWidth();
                this.f6186r = recyclerView.getHeight();
            }
            this.f6183o = 1073741824;
            this.f6184p = 1073741824;
        }

        public abstract p O();

        /* JADX INFO: Access modifiers changed from: package-private */
        public boolean O1(View view, int i10, int i11, p pVar) {
            if (!view.isLayoutRequested() && this.f6179k && E0(view.getWidth(), i10, ((ViewGroup.MarginLayoutParams) pVar).width) && E0(view.getHeight(), i11, ((ViewGroup.MarginLayoutParams) pVar).height)) {
                return false;
            }
            return true;
        }

        public p P(Context context, AttributeSet attributeSet) {
            return new p(context, attributeSet);
        }

        boolean P1() {
            return false;
        }

        public p Q(ViewGroup.LayoutParams layoutParams) {
            if (layoutParams instanceof p) {
                return new p((p) layoutParams);
            }
            if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                return new p((ViewGroup.MarginLayoutParams) layoutParams);
            }
            return new p(layoutParams);
        }

        public void Q0(RecyclerView recyclerView, v vVar) {
            P0(recyclerView);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public boolean Q1(View view, int i10, int i11, p pVar) {
            if (this.f6179k && E0(view.getMeasuredWidth(), i10, ((ViewGroup.MarginLayoutParams) pVar).width) && E0(view.getMeasuredHeight(), i11, ((ViewGroup.MarginLayoutParams) pVar).height)) {
                return false;
            }
            return true;
        }

        public int R() {
            return -1;
        }

        public View R0(View view, int i10, v vVar, a0 a0Var) {
            return null;
        }

        public void R1(RecyclerView recyclerView, a0 a0Var, int i10) {
            Log.e("RecyclerView", "You must override smoothScrollToPosition to support smooth scrolling");
        }

        public int S(View view) {
            return ((p) view.getLayoutParams()).f6194b.bottom;
        }

        public void S0(AccessibilityEvent accessibilityEvent) {
            RecyclerView recyclerView = this.f6170b;
            T0(recyclerView.f6086c, recyclerView.f6101j0, accessibilityEvent);
        }

        public void S1(z zVar) {
            z zVar2 = this.f6175g;
            if (zVar2 != null && zVar != zVar2 && zVar2.isRunning()) {
                this.f6175g.stop();
            }
            this.f6175g = zVar;
            zVar.start(this.f6170b, this);
        }

        public View T(int i10) {
            androidx.recyclerview.widget.f fVar = this.f6169a;
            if (fVar != null) {
                return fVar.f(i10);
            }
            return null;
        }

        public void T0(v vVar, a0 a0Var, AccessibilityEvent accessibilityEvent) {
            RecyclerView recyclerView = this.f6170b;
            if (recyclerView != null && accessibilityEvent != null) {
                boolean z10 = true;
                if (!recyclerView.canScrollVertically(1) && !this.f6170b.canScrollVertically(-1) && !this.f6170b.canScrollHorizontally(-1) && !this.f6170b.canScrollHorizontally(1)) {
                    z10 = false;
                }
                accessibilityEvent.setScrollable(z10);
                Adapter adapter = this.f6170b.f6106m;
                if (adapter != null) {
                    accessibilityEvent.setItemCount(adapter.getItemCount());
                }
            }
        }

        void T1() {
            z zVar = this.f6175g;
            if (zVar != null) {
                zVar.stop();
            }
        }

        public int U() {
            androidx.recyclerview.widget.f fVar = this.f6169a;
            if (fVar != null) {
                return fVar.g();
            }
            return 0;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public void U0(androidx.core.view.accessibility.y yVar) {
            RecyclerView recyclerView = this.f6170b;
            V0(recyclerView.f6086c, recyclerView.f6101j0, yVar);
        }

        public boolean U1() {
            return false;
        }

        public void V0(v vVar, a0 a0Var, androidx.core.view.accessibility.y yVar) {
            if (this.f6170b.canScrollVertically(-1) || this.f6170b.canScrollHorizontally(-1)) {
                yVar.a(UserMetadata.MAX_INTERNAL_KEY_SIZE);
                yVar.v0(true);
            }
            if (this.f6170b.canScrollVertically(1) || this.f6170b.canScrollHorizontally(1)) {
                yVar.a(4096);
                yVar.v0(true);
            }
            yVar.d0(y.b.a(r0(vVar, a0Var), Y(vVar, a0Var), C0(vVar, a0Var), s0(vVar, a0Var)));
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public void W0(View view, androidx.core.view.accessibility.y yVar) {
            e0 l02 = RecyclerView.l0(view);
            if (l02 != null && !l02.isRemoved() && !this.f6169a.n(l02.itemView)) {
                RecyclerView recyclerView = this.f6170b;
                X0(recyclerView.f6086c, recyclerView.f6101j0, view, yVar);
            }
        }

        public boolean X() {
            RecyclerView recyclerView = this.f6170b;
            if (recyclerView != null && recyclerView.f6096h) {
                return true;
            }
            return false;
        }

        public int Y(v vVar, a0 a0Var) {
            return -1;
        }

        public View Y0(View view, int i10) {
            return null;
        }

        public int Z(View view) {
            return view.getBottom() + S(view);
        }

        public void a0(View view, Rect rect) {
            RecyclerView.n0(view, rect);
        }

        public int b0(View view) {
            return view.getLeft() - l0(view);
        }

        public int c0(View view) {
            Rect rect = ((p) view.getLayoutParams()).f6194b;
            return view.getMeasuredHeight() + rect.top + rect.bottom;
        }

        public int d0(View view) {
            Rect rect = ((p) view.getLayoutParams()).f6194b;
            return view.getMeasuredWidth() + rect.left + rect.right;
        }

        public int e0(View view) {
            return view.getRight() + q0(view);
        }

        public void e1(RecyclerView recyclerView, int i10, int i11, Object obj) {
            d1(recyclerView, i10, i11);
        }

        public int f0(View view) {
            return view.getTop() - t0(view);
        }

        public void f1(v vVar, a0 a0Var) {
            Log.e("RecyclerView", "You must override onLayoutChildren(Recycler recycler, State state) ");
        }

        public View g0() {
            View focusedChild;
            RecyclerView recyclerView = this.f6170b;
            if (recyclerView == null || (focusedChild = recyclerView.getFocusedChild()) == null || this.f6169a.n(focusedChild)) {
                return null;
            }
            return focusedChild;
        }

        public int getPaddingBottom() {
            RecyclerView recyclerView = this.f6170b;
            if (recyclerView != null) {
                return recyclerView.getPaddingBottom();
            }
            return 0;
        }

        public int getPaddingEnd() {
            RecyclerView recyclerView = this.f6170b;
            if (recyclerView != null) {
                return g1.F(recyclerView);
            }
            return 0;
        }

        public int getPaddingLeft() {
            RecyclerView recyclerView = this.f6170b;
            if (recyclerView != null) {
                return recyclerView.getPaddingLeft();
            }
            return 0;
        }

        public int getPaddingRight() {
            RecyclerView recyclerView = this.f6170b;
            if (recyclerView != null) {
                return recyclerView.getPaddingRight();
            }
            return 0;
        }

        public int getPaddingStart() {
            RecyclerView recyclerView = this.f6170b;
            if (recyclerView != null) {
                return g1.G(recyclerView);
            }
            return 0;
        }

        public int getPaddingTop() {
            RecyclerView recyclerView = this.f6170b;
            if (recyclerView != null) {
                return recyclerView.getPaddingTop();
            }
            return 0;
        }

        public int h0() {
            return this.f6186r;
        }

        public void h1(v vVar, a0 a0Var, int i10, int i11) {
            this.f6170b.A(i10, i11);
        }

        public int i0() {
            return this.f6184p;
        }

        @Deprecated
        public boolean i1(RecyclerView recyclerView, View view, View view2) {
            if (!F0() && !recyclerView.C0()) {
                return false;
            }
            return true;
        }

        public int j0() {
            Adapter adapter;
            RecyclerView recyclerView = this.f6170b;
            if (recyclerView != null) {
                adapter = recyclerView.getAdapter();
            } else {
                adapter = null;
            }
            if (adapter != null) {
                return adapter.getItemCount();
            }
            return 0;
        }

        public boolean j1(RecyclerView recyclerView, a0 a0Var, View view, View view2) {
            return i1(recyclerView, view, view2);
        }

        public int k0() {
            return g1.B(this.f6170b);
        }

        public int l0(View view) {
            return ((p) view.getLayoutParams()).f6194b.left;
        }

        public Parcelable l1() {
            return null;
        }

        public void m(View view) {
            n(view, -1);
        }

        public int m0() {
            return g1.C(this.f6170b);
        }

        public void n(View view, int i10) {
            q(view, i10, true);
        }

        public int n0() {
            return g1.D(this.f6170b);
        }

        void n1(z zVar) {
            if (this.f6175g == zVar) {
                this.f6175g = null;
            }
        }

        public void o(View view) {
            p(view, -1);
        }

        public int o0(View view) {
            return ((p) view.getLayoutParams()).a();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public boolean o1(int i10, Bundle bundle) {
            RecyclerView recyclerView = this.f6170b;
            return p1(recyclerView.f6086c, recyclerView.f6101j0, i10, bundle);
        }

        public void p(View view, int i10) {
            q(view, i10, false);
        }

        public boolean p1(v vVar, a0 a0Var, int i10, Bundle bundle) {
            int i11;
            int paddingLeft;
            int i12;
            int i13;
            if (this.f6170b == null) {
                return false;
            }
            int h02 = h0();
            int v02 = v0();
            Rect rect = new Rect();
            if (this.f6170b.getMatrix().isIdentity() && this.f6170b.getGlobalVisibleRect(rect)) {
                h02 = rect.height();
                v02 = rect.width();
            }
            if (i10 != 4096) {
                if (i10 != 8192) {
                    i13 = 0;
                    i12 = 0;
                } else {
                    if (this.f6170b.canScrollVertically(-1)) {
                        i11 = -((h02 - getPaddingTop()) - getPaddingBottom());
                    } else {
                        i11 = 0;
                    }
                    if (this.f6170b.canScrollHorizontally(-1)) {
                        paddingLeft = -((v02 - getPaddingLeft()) - getPaddingRight());
                        i12 = i11;
                        i13 = paddingLeft;
                    }
                    i12 = i11;
                    i13 = 0;
                }
            } else {
                if (this.f6170b.canScrollVertically(1)) {
                    i11 = (h02 - getPaddingTop()) - getPaddingBottom();
                } else {
                    i11 = 0;
                }
                if (this.f6170b.canScrollHorizontally(1)) {
                    paddingLeft = (v02 - getPaddingLeft()) - getPaddingRight();
                    i12 = i11;
                    i13 = paddingLeft;
                }
                i12 = i11;
                i13 = 0;
            }
            if (i12 == 0 && i13 == 0) {
                return false;
            }
            this.f6170b.B1(i13, i12, null, Integer.MIN_VALUE, true);
            return true;
        }

        public int q0(View view) {
            return ((p) view.getLayoutParams()).f6194b.right;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public boolean q1(View view, int i10, Bundle bundle) {
            RecyclerView recyclerView = this.f6170b;
            return r1(recyclerView.f6086c, recyclerView.f6101j0, view, i10, bundle);
        }

        public void r(String str) {
            RecyclerView recyclerView = this.f6170b;
            if (recyclerView != null) {
                recyclerView.p(str);
            }
        }

        public int r0(v vVar, a0 a0Var) {
            return -1;
        }

        public boolean r1(v vVar, a0 a0Var, View view, int i10, Bundle bundle) {
            return false;
        }

        public void s(View view, int i10) {
            t(view, i10, (p) view.getLayoutParams());
        }

        public int s0(v vVar, a0 a0Var) {
            return 0;
        }

        public void s1() {
            for (int U = U() - 1; U >= 0; U--) {
                this.f6169a.q(U);
            }
        }

        public void t(View view, int i10, p pVar) {
            e0 l02 = RecyclerView.l0(view);
            if (l02.isRemoved()) {
                this.f6170b.f6094g.b(l02);
            } else {
                this.f6170b.f6094g.p(l02);
            }
            this.f6169a.c(view, i10, pVar, l02.isRemoved());
        }

        public int t0(View view) {
            return ((p) view.getLayoutParams()).f6194b.top;
        }

        public void t1(v vVar) {
            for (int U = U() - 1; U >= 0; U--) {
                if (!RecyclerView.l0(T(U)).shouldIgnore()) {
                    w1(U, vVar);
                }
            }
        }

        public void u(View view, Rect rect) {
            RecyclerView recyclerView = this.f6170b;
            if (recyclerView == null) {
                rect.set(0, 0, 0, 0);
            } else {
                rect.set(recyclerView.q0(view));
            }
        }

        public void u0(View view, boolean z10, Rect rect) {
            Matrix matrix;
            if (z10) {
                Rect rect2 = ((p) view.getLayoutParams()).f6194b;
                rect.set(-rect2.left, -rect2.top, view.getWidth() + rect2.right, view.getHeight() + rect2.bottom);
            } else {
                rect.set(0, 0, view.getWidth(), view.getHeight());
            }
            if (this.f6170b != null && (matrix = view.getMatrix()) != null && !matrix.isIdentity()) {
                RectF rectF = this.f6170b.f6104l;
                rectF.set(rect);
                matrix.mapRect(rectF);
                rect.set((int) Math.floor(rectF.left), (int) Math.floor(rectF.top), (int) Math.ceil(rectF.right), (int) Math.ceil(rectF.bottom));
            }
            rect.offset(view.getLeft(), view.getTop());
        }

        void u1(v vVar) {
            int j10 = vVar.j();
            for (int i10 = j10 - 1; i10 >= 0; i10--) {
                View n10 = vVar.n(i10);
                e0 l02 = RecyclerView.l0(n10);
                if (!l02.shouldIgnore()) {
                    l02.setIsRecyclable(false);
                    if (l02.isTmpDetached()) {
                        this.f6170b.removeDetachedView(n10, false);
                    }
                    l lVar = this.f6170b.O;
                    if (lVar != null) {
                        lVar.endAnimation(l02);
                    }
                    l02.setIsRecyclable(true);
                    vVar.D(n10);
                }
            }
            vVar.e();
            if (j10 > 0) {
                this.f6170b.invalidate();
            }
        }

        public boolean v() {
            return false;
        }

        public int v0() {
            return this.f6185q;
        }

        public void v1(View view, v vVar) {
            y1(view);
            vVar.G(view);
        }

        public boolean w() {
            return false;
        }

        public int w0() {
            return this.f6183o;
        }

        public void w1(int i10, v vVar) {
            View T = T(i10);
            z1(i10);
            vVar.G(T);
        }

        public boolean x(p pVar) {
            if (pVar != null) {
                return true;
            }
            return false;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public boolean x0() {
            int U = U();
            for (int i10 = 0; i10 < U; i10++) {
                ViewGroup.LayoutParams layoutParams = T(i10).getLayoutParams();
                if (layoutParams.width < 0 && layoutParams.height < 0) {
                    return true;
                }
            }
            return false;
        }

        public boolean x1(Runnable runnable) {
            RecyclerView recyclerView = this.f6170b;
            if (recyclerView != null) {
                return recyclerView.removeCallbacks(runnable);
            }
            return false;
        }

        public boolean y0() {
            return this.f6177i;
        }

        public void y1(View view) {
            this.f6169a.p(view);
        }

        public boolean z0() {
            return this.f6178j;
        }

        public void z1(int i10) {
            if (T(i10) != null) {
                this.f6169a.q(i10);
            }
        }

        public void G1(int i10) {
        }

        public void O0(RecyclerView recyclerView) {
        }

        @Deprecated
        public void P0(RecyclerView recyclerView) {
        }

        public void a1(RecyclerView recyclerView) {
        }

        public void g1(a0 a0Var) {
        }

        public void k1(Parcelable parcelable) {
        }

        public void m1(int i10) {
        }

        public void A(int i10, c cVar) {
        }

        public void M0(Adapter adapter, Adapter adapter2) {
        }

        public void Z0(RecyclerView recyclerView, int i10, int i11) {
        }

        public void c1(RecyclerView recyclerView, int i10, int i11) {
        }

        public void d1(RecyclerView recyclerView, int i10, int i11) {
        }

        public void X0(v vVar, a0 a0Var, View view, androidx.core.view.accessibility.y yVar) {
        }

        public void b1(RecyclerView recyclerView, int i10, int i11, int i12) {
        }

        public void z(int i10, int i11, a0 a0Var, c cVar) {
        }
    }

    /* loaded from: classes.dex */
    public final class v {

        /* renamed from: a  reason: collision with root package name */
        final ArrayList<e0> f6204a;

        /* renamed from: b  reason: collision with root package name */
        ArrayList<e0> f6205b;

        /* renamed from: c  reason: collision with root package name */
        final ArrayList<e0> f6206c;

        /* renamed from: d  reason: collision with root package name */
        private final List<e0> f6207d;

        /* renamed from: e  reason: collision with root package name */
        private int f6208e;

        /* renamed from: f  reason: collision with root package name */
        int f6209f;

        /* renamed from: g  reason: collision with root package name */
        u f6210g;

        public v() {
            ArrayList<e0> arrayList = new ArrayList<>();
            this.f6204a = arrayList;
            this.f6205b = null;
            this.f6206c = new ArrayList<>();
            this.f6207d = Collections.unmodifiableList(arrayList);
            this.f6208e = 2;
            this.f6209f = 2;
        }

        private void B(Adapter<?> adapter) {
            C(adapter, false);
        }

        private void C(Adapter<?> adapter, boolean z10) {
            u uVar = this.f6210g;
            if (uVar != null) {
                uVar.e(adapter, z10);
            }
        }

        private boolean M(e0 e0Var, int i10, int i11, long j10) {
            e0Var.mBindingAdapter = null;
            e0Var.mOwnerRecyclerView = RecyclerView.this;
            int itemViewType = e0Var.getItemViewType();
            long nanoTime = RecyclerView.this.getNanoTime();
            if (j10 != Long.MAX_VALUE && !this.f6210g.n(itemViewType, nanoTime, j10)) {
                return false;
            }
            RecyclerView.this.f6106m.bindViewHolder(e0Var, i10);
            this.f6210g.f(e0Var.getItemViewType(), RecyclerView.this.getNanoTime() - nanoTime);
            b(e0Var);
            if (RecyclerView.this.f6101j0.e()) {
                e0Var.mPreLayoutPosition = i11;
                return true;
            }
            return true;
        }

        private void b(e0 e0Var) {
            if (RecyclerView.this.B0()) {
                View view = e0Var.itemView;
                if (g1.z(view) == 0) {
                    g1.A0(view, 1);
                }
                androidx.recyclerview.widget.w wVar = RecyclerView.this.f6115q0;
                if (wVar == null) {
                    return;
                }
                androidx.core.view.a n10 = wVar.n();
                if (n10 instanceof w.a) {
                    ((w.a) n10).o(view);
                }
                g1.p0(view, n10);
            }
        }

        private void q(ViewGroup viewGroup, boolean z10) {
            for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                View childAt = viewGroup.getChildAt(childCount);
                if (childAt instanceof ViewGroup) {
                    q((ViewGroup) childAt, true);
                }
            }
            if (!z10) {
                return;
            }
            if (viewGroup.getVisibility() == 4) {
                viewGroup.setVisibility(0);
                viewGroup.setVisibility(4);
                return;
            }
            int visibility = viewGroup.getVisibility();
            viewGroup.setVisibility(4);
            viewGroup.setVisibility(visibility);
        }

        private void r(e0 e0Var) {
            View view = e0Var.itemView;
            if (view instanceof ViewGroup) {
                q((ViewGroup) view, false);
            }
        }

        private void u() {
            if (this.f6210g != null) {
                RecyclerView recyclerView = RecyclerView.this;
                if (recyclerView.f6106m != null && recyclerView.isAttachedToWindow()) {
                    this.f6210g.b(RecyclerView.this.f6106m);
                }
            }
        }

        void A() {
            for (int i10 = 0; i10 < this.f6206c.size(); i10++) {
                z0.a.a(this.f6206c.get(i10).itemView);
            }
            B(RecyclerView.this.f6106m);
        }

        void D(View view) {
            e0 l02 = RecyclerView.l0(view);
            l02.mScrapContainer = null;
            l02.mInChangeScrap = false;
            l02.clearReturnedFromScrapFlag();
            H(l02);
        }

        void E() {
            for (int size = this.f6206c.size() - 1; size >= 0; size--) {
                F(size);
            }
            this.f6206c.clear();
            if (RecyclerView.I0) {
                RecyclerView.this.f6099i0.b();
            }
        }

        void F(int i10) {
            a(this.f6206c.get(i10), true);
            this.f6206c.remove(i10);
        }

        public void G(View view) {
            e0 l02 = RecyclerView.l0(view);
            if (l02.isTmpDetached()) {
                RecyclerView.this.removeDetachedView(view, false);
            }
            if (l02.isScrap()) {
                l02.unScrap();
            } else if (l02.wasReturnedFromScrap()) {
                l02.clearReturnedFromScrapFlag();
            }
            H(l02);
            if (RecyclerView.this.O != null && !l02.isRecyclable()) {
                RecyclerView.this.O.endAnimation(l02);
            }
        }

        void H(e0 e0Var) {
            boolean z10;
            boolean z11;
            boolean z12 = false;
            boolean z13 = true;
            if (!e0Var.isScrap() && e0Var.itemView.getParent() == null) {
                if (!e0Var.isTmpDetached()) {
                    if (!e0Var.shouldIgnore()) {
                        boolean doesTransientStatePreventRecycling = e0Var.doesTransientStatePreventRecycling();
                        Adapter adapter = RecyclerView.this.f6106m;
                        if (adapter != null && doesTransientStatePreventRecycling && adapter.onFailedToRecycleView(e0Var)) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        if (!z10 && !e0Var.isRecyclable()) {
                            z13 = false;
                        } else {
                            if (this.f6209f > 0 && !e0Var.hasAnyOfTheFlags(IronSourceError.ERROR_CAPPED_PER_SESSION)) {
                                int size = this.f6206c.size();
                                if (size >= this.f6209f && size > 0) {
                                    F(0);
                                    size--;
                                }
                                if (RecyclerView.I0 && size > 0 && !RecyclerView.this.f6099i0.d(e0Var.mPosition)) {
                                    int i10 = size - 1;
                                    while (i10 >= 0) {
                                        if (!RecyclerView.this.f6099i0.d(this.f6206c.get(i10).mPosition)) {
                                            break;
                                        }
                                        i10--;
                                    }
                                    size = i10 + 1;
                                }
                                this.f6206c.add(size, e0Var);
                                z11 = true;
                            } else {
                                z11 = false;
                            }
                            if (!z11) {
                                a(e0Var, true);
                            } else {
                                z13 = false;
                            }
                            z12 = z11;
                        }
                        RecyclerView.this.f6094g.q(e0Var);
                        if (!z12 && !z13 && doesTransientStatePreventRecycling) {
                            z0.a.a(e0Var.itemView);
                            e0Var.mBindingAdapter = null;
                            e0Var.mOwnerRecyclerView = null;
                            return;
                        }
                        return;
                    }
                    throw new IllegalArgumentException("Trying to recycle an ignored view holder. You should first call stopIgnoringView(view) before calling recycle." + RecyclerView.this.T());
                }
                throw new IllegalArgumentException("Tmp detached view should be removed from RecyclerView before it can be recycled: " + e0Var + RecyclerView.this.T());
            }
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Scrapped or attached views may not be recycled. isScrap:");
            sb2.append(e0Var.isScrap());
            sb2.append(" isAttached:");
            if (e0Var.itemView.getParent() != null) {
                z12 = true;
            }
            sb2.append(z12);
            sb2.append(RecyclerView.this.T());
            throw new IllegalArgumentException(sb2.toString());
        }

        void I(View view) {
            e0 l02 = RecyclerView.l0(view);
            if (!l02.hasAnyOfTheFlags(12) && l02.isUpdated() && !RecyclerView.this.q(l02)) {
                if (this.f6205b == null) {
                    this.f6205b = new ArrayList<>();
                }
                l02.setScrapContainer(this, true);
                this.f6205b.add(l02);
            } else if (l02.isInvalid() && !l02.isRemoved() && !RecyclerView.this.f6106m.hasStableIds()) {
                throw new IllegalArgumentException("Called scrap view with an invalid view. Invalid views cannot be reused from scrap, they should rebound from recycler pool." + RecyclerView.this.T());
            } else {
                l02.setScrapContainer(this, false);
                this.f6204a.add(l02);
            }
        }

        void J(u uVar) {
            B(RecyclerView.this.f6106m);
            u uVar2 = this.f6210g;
            if (uVar2 != null) {
                uVar2.d();
            }
            this.f6210g = uVar;
            if (uVar != null && RecyclerView.this.getAdapter() != null) {
                this.f6210g.a();
            }
            u();
        }

        public void L(int i10) {
            this.f6208e = i10;
            P();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* JADX WARN: Removed duplicated region for block: B:18:0x0037  */
        /* JADX WARN: Removed duplicated region for block: B:27:0x005c  */
        /* JADX WARN: Removed duplicated region for block: B:29:0x005f  */
        /* JADX WARN: Removed duplicated region for block: B:62:0x0130  */
        /* JADX WARN: Removed duplicated region for block: B:68:0x014d  */
        /* JADX WARN: Removed duplicated region for block: B:71:0x0170  */
        /* JADX WARN: Removed duplicated region for block: B:76:0x017f  */
        /* JADX WARN: Removed duplicated region for block: B:85:0x01a9  */
        /* JADX WARN: Removed duplicated region for block: B:86:0x01b7  */
        /* JADX WARN: Removed duplicated region for block: B:92:0x01d3 A[ADDED_TO_REGION] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public androidx.recyclerview.widget.RecyclerView.e0 N(int r17, boolean r18, long r19) {
            /*
                Method dump skipped, instructions count: 530
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.v.N(int, boolean, long):androidx.recyclerview.widget.RecyclerView$e0");
        }

        void O(e0 e0Var) {
            if (e0Var.mInChangeScrap) {
                this.f6205b.remove(e0Var);
            } else {
                this.f6204a.remove(e0Var);
            }
            e0Var.mScrapContainer = null;
            e0Var.mInChangeScrap = false;
            e0Var.clearReturnedFromScrapFlag();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public void P() {
            int i10;
            o oVar = RecyclerView.this.f6108n;
            if (oVar != null) {
                i10 = oVar.f6181m;
            } else {
                i10 = 0;
            }
            this.f6209f = this.f6208e + i10;
            for (int size = this.f6206c.size() - 1; size >= 0 && this.f6206c.size() > this.f6209f; size--) {
                F(size);
            }
        }

        boolean Q(e0 e0Var) {
            if (e0Var.isRemoved()) {
                return RecyclerView.this.f6101j0.e();
            }
            int i10 = e0Var.mPosition;
            if (i10 >= 0 && i10 < RecyclerView.this.f6106m.getItemCount()) {
                if (!RecyclerView.this.f6101j0.e() && RecyclerView.this.f6106m.getItemViewType(e0Var.mPosition) != e0Var.getItemViewType()) {
                    return false;
                }
                if (RecyclerView.this.f6106m.hasStableIds() && e0Var.getItemId() != RecyclerView.this.f6106m.getItemId(e0Var.mPosition)) {
                    return false;
                }
                return true;
            }
            throw new IndexOutOfBoundsException("Inconsistency detected. Invalid view holder adapter position" + e0Var + RecyclerView.this.T());
        }

        void R(int i10, int i11) {
            int i12;
            int i13 = i11 + i10;
            for (int size = this.f6206c.size() - 1; size >= 0; size--) {
                e0 e0Var = this.f6206c.get(size);
                if (e0Var != null && (i12 = e0Var.mPosition) >= i10 && i12 < i13) {
                    e0Var.addFlags(2);
                    F(size);
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public void a(e0 e0Var, boolean z10) {
            androidx.core.view.a aVar;
            RecyclerView.s(e0Var);
            View view = e0Var.itemView;
            androidx.recyclerview.widget.w wVar = RecyclerView.this.f6115q0;
            if (wVar != null) {
                androidx.core.view.a n10 = wVar.n();
                if (n10 instanceof w.a) {
                    aVar = ((w.a) n10).n(view);
                } else {
                    aVar = null;
                }
                g1.p0(view, aVar);
            }
            if (z10) {
                g(e0Var);
            }
            e0Var.mBindingAdapter = null;
            e0Var.mOwnerRecyclerView = null;
            i().k(e0Var);
        }

        public void c() {
            this.f6204a.clear();
            E();
        }

        void d() {
            int size = this.f6206c.size();
            for (int i10 = 0; i10 < size; i10++) {
                this.f6206c.get(i10).clearOldPosition();
            }
            int size2 = this.f6204a.size();
            for (int i11 = 0; i11 < size2; i11++) {
                this.f6204a.get(i11).clearOldPosition();
            }
            ArrayList<e0> arrayList = this.f6205b;
            if (arrayList != null) {
                int size3 = arrayList.size();
                for (int i12 = 0; i12 < size3; i12++) {
                    this.f6205b.get(i12).clearOldPosition();
                }
            }
        }

        void e() {
            this.f6204a.clear();
            ArrayList<e0> arrayList = this.f6205b;
            if (arrayList != null) {
                arrayList.clear();
            }
        }

        public int f(int i10) {
            if (i10 >= 0 && i10 < RecyclerView.this.f6101j0.b()) {
                if (!RecyclerView.this.f6101j0.e()) {
                    return i10;
                }
                return RecyclerView.this.f6090e.m(i10);
            }
            throw new IndexOutOfBoundsException("invalid position " + i10 + ". State item count is " + RecyclerView.this.f6101j0.b() + RecyclerView.this.T());
        }

        void g(e0 e0Var) {
            w wVar = RecyclerView.this.f6110o;
            if (wVar != null) {
                wVar.a(e0Var);
            }
            int size = RecyclerView.this.f6112p.size();
            for (int i10 = 0; i10 < size; i10++) {
                RecyclerView.this.f6112p.get(i10).a(e0Var);
            }
            Adapter adapter = RecyclerView.this.f6106m;
            if (adapter != null) {
                adapter.onViewRecycled(e0Var);
            }
            RecyclerView recyclerView = RecyclerView.this;
            if (recyclerView.f6101j0 != null) {
                recyclerView.f6094g.q(e0Var);
            }
        }

        e0 h(int i10) {
            int size;
            int m10;
            ArrayList<e0> arrayList = this.f6205b;
            if (arrayList != null && (size = arrayList.size()) != 0) {
                for (int i11 = 0; i11 < size; i11++) {
                    e0 e0Var = this.f6205b.get(i11);
                    if (!e0Var.wasReturnedFromScrap() && e0Var.getLayoutPosition() == i10) {
                        e0Var.addFlags(32);
                        return e0Var;
                    }
                }
                if (RecyclerView.this.f6106m.hasStableIds() && (m10 = RecyclerView.this.f6090e.m(i10)) > 0 && m10 < RecyclerView.this.f6106m.getItemCount()) {
                    long itemId = RecyclerView.this.f6106m.getItemId(m10);
                    for (int i12 = 0; i12 < size; i12++) {
                        e0 e0Var2 = this.f6205b.get(i12);
                        if (!e0Var2.wasReturnedFromScrap() && e0Var2.getItemId() == itemId) {
                            e0Var2.addFlags(32);
                            return e0Var2;
                        }
                    }
                }
            }
            return null;
        }

        u i() {
            if (this.f6210g == null) {
                this.f6210g = new u();
                u();
            }
            return this.f6210g;
        }

        int j() {
            return this.f6204a.size();
        }

        public List<e0> k() {
            return this.f6207d;
        }

        e0 l(long j10, int i10, boolean z10) {
            for (int size = this.f6204a.size() - 1; size >= 0; size--) {
                e0 e0Var = this.f6204a.get(size);
                if (e0Var.getItemId() == j10 && !e0Var.wasReturnedFromScrap()) {
                    if (i10 == e0Var.getItemViewType()) {
                        e0Var.addFlags(32);
                        if (e0Var.isRemoved() && !RecyclerView.this.f6101j0.e()) {
                            e0Var.setFlags(2, 14);
                        }
                        return e0Var;
                    } else if (!z10) {
                        this.f6204a.remove(size);
                        RecyclerView.this.removeDetachedView(e0Var.itemView, false);
                        D(e0Var.itemView);
                    }
                }
            }
            int size2 = this.f6206c.size();
            while (true) {
                size2--;
                if (size2 < 0) {
                    return null;
                }
                e0 e0Var2 = this.f6206c.get(size2);
                if (e0Var2.getItemId() == j10 && !e0Var2.isAttachedToTransitionOverlay()) {
                    if (i10 == e0Var2.getItemViewType()) {
                        if (!z10) {
                            this.f6206c.remove(size2);
                        }
                        return e0Var2;
                    } else if (!z10) {
                        F(size2);
                        return null;
                    }
                }
            }
        }

        e0 m(int i10, boolean z10) {
            View e10;
            int size = this.f6204a.size();
            for (int i11 = 0; i11 < size; i11++) {
                e0 e0Var = this.f6204a.get(i11);
                if (!e0Var.wasReturnedFromScrap() && e0Var.getLayoutPosition() == i10 && !e0Var.isInvalid() && (RecyclerView.this.f6101j0.f6142h || !e0Var.isRemoved())) {
                    e0Var.addFlags(32);
                    return e0Var;
                }
            }
            if (!z10 && (e10 = RecyclerView.this.f6092f.e(i10)) != null) {
                e0 l02 = RecyclerView.l0(e10);
                RecyclerView.this.f6092f.s(e10);
                int m10 = RecyclerView.this.f6092f.m(e10);
                if (m10 != -1) {
                    RecyclerView.this.f6092f.d(m10);
                    I(e10);
                    l02.addFlags(8224);
                    return l02;
                }
                throw new IllegalStateException("layout index should not be -1 after unhiding a view:" + l02 + RecyclerView.this.T());
            }
            int size2 = this.f6206c.size();
            for (int i12 = 0; i12 < size2; i12++) {
                e0 e0Var2 = this.f6206c.get(i12);
                if (!e0Var2.isInvalid() && e0Var2.getLayoutPosition() == i10 && !e0Var2.isAttachedToTransitionOverlay()) {
                    if (!z10) {
                        this.f6206c.remove(i12);
                    }
                    return e0Var2;
                }
            }
            return null;
        }

        View n(int i10) {
            return this.f6204a.get(i10).itemView;
        }

        public View o(int i10) {
            return p(i10, false);
        }

        View p(int i10, boolean z10) {
            return N(i10, z10, Long.MAX_VALUE).itemView;
        }

        void s() {
            int size = this.f6206c.size();
            for (int i10 = 0; i10 < size; i10++) {
                p pVar = (p) this.f6206c.get(i10).itemView.getLayoutParams();
                if (pVar != null) {
                    pVar.f6195c = true;
                }
            }
        }

        void t() {
            int size = this.f6206c.size();
            for (int i10 = 0; i10 < size; i10++) {
                e0 e0Var = this.f6206c.get(i10);
                if (e0Var != null) {
                    e0Var.addFlags(6);
                    e0Var.addChangePayload(null);
                }
            }
            Adapter adapter = RecyclerView.this.f6106m;
            if (adapter == null || !adapter.hasStableIds()) {
                E();
            }
        }

        void v(int i10, int i11) {
            int size = this.f6206c.size();
            for (int i12 = 0; i12 < size; i12++) {
                e0 e0Var = this.f6206c.get(i12);
                if (e0Var != null && e0Var.mPosition >= i10) {
                    e0Var.offsetPosition(i11, false);
                }
            }
        }

        void w(int i10, int i11) {
            int i12;
            int i13;
            int i14;
            int i15;
            if (i10 < i11) {
                i12 = -1;
                i14 = i10;
                i13 = i11;
            } else {
                i12 = 1;
                i13 = i10;
                i14 = i11;
            }
            int size = this.f6206c.size();
            for (int i16 = 0; i16 < size; i16++) {
                e0 e0Var = this.f6206c.get(i16);
                if (e0Var != null && (i15 = e0Var.mPosition) >= i14 && i15 <= i13) {
                    if (i15 == i10) {
                        e0Var.offsetPosition(i11 - i10, false);
                    } else {
                        e0Var.offsetPosition(i12, false);
                    }
                }
            }
        }

        void x(int i10, int i11, boolean z10) {
            int i12 = i10 + i11;
            for (int size = this.f6206c.size() - 1; size >= 0; size--) {
                e0 e0Var = this.f6206c.get(size);
                if (e0Var != null) {
                    int i13 = e0Var.mPosition;
                    if (i13 >= i12) {
                        e0Var.offsetPosition(-i11, z10);
                    } else if (i13 >= i10) {
                        e0Var.addFlags(8);
                        F(size);
                    }
                }
            }
        }

        void y(Adapter<?> adapter, Adapter<?> adapter2, boolean z10) {
            c();
            C(adapter, true);
            i().j(adapter, adapter2, z10);
            u();
        }

        void z() {
            u();
        }

        void K(c0 c0Var) {
        }
    }

    public void N0(View view) {
    }

    public void O0(View view) {
    }

    public void T0(int i10) {
    }

    /* loaded from: classes.dex */
    public static abstract class t {
        public void a(RecyclerView recyclerView, int i10) {
        }

        public void b(RecyclerView recyclerView, int i10, int i11) {
        }
    }

    public void U0(int i10, int i11) {
    }
}
