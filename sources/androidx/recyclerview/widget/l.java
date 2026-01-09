package androidx.recyclerview.widget;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.util.Log;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.animation.Interpolator;
import androidx.core.view.g1;
import androidx.recyclerview.R$dimen;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;
/* compiled from: ItemTouchHelper.java */
/* loaded from: classes.dex */
public class l extends RecyclerView.n implements RecyclerView.q {
    private f A;
    private Rect C;
    private long D;

    /* renamed from: d  reason: collision with root package name */
    float f6439d;

    /* renamed from: e  reason: collision with root package name */
    float f6440e;

    /* renamed from: f  reason: collision with root package name */
    private float f6441f;

    /* renamed from: g  reason: collision with root package name */
    private float f6442g;

    /* renamed from: h  reason: collision with root package name */
    float f6443h;

    /* renamed from: i  reason: collision with root package name */
    float f6444i;

    /* renamed from: j  reason: collision with root package name */
    private float f6445j;

    /* renamed from: k  reason: collision with root package name */
    private float f6446k;

    /* renamed from: m  reason: collision with root package name */
    e f6448m;

    /* renamed from: o  reason: collision with root package name */
    int f6450o;

    /* renamed from: q  reason: collision with root package name */
    private int f6452q;

    /* renamed from: r  reason: collision with root package name */
    RecyclerView f6453r;

    /* renamed from: t  reason: collision with root package name */
    VelocityTracker f6455t;

    /* renamed from: u  reason: collision with root package name */
    private List<RecyclerView.e0> f6456u;

    /* renamed from: v  reason: collision with root package name */
    private List<Integer> f6457v;

    /* renamed from: z  reason: collision with root package name */
    androidx.core.view.w f6461z;

    /* renamed from: a  reason: collision with root package name */
    final List<View> f6436a = new ArrayList();

    /* renamed from: b  reason: collision with root package name */
    private final float[] f6437b = new float[2];

    /* renamed from: c  reason: collision with root package name */
    RecyclerView.e0 f6438c = null;

    /* renamed from: l  reason: collision with root package name */
    int f6447l = -1;

    /* renamed from: n  reason: collision with root package name */
    private int f6449n = 0;

    /* renamed from: p  reason: collision with root package name */
    List<g> f6451p = new ArrayList();

    /* renamed from: s  reason: collision with root package name */
    final Runnable f6454s = new a();

    /* renamed from: w  reason: collision with root package name */
    private RecyclerView.j f6458w = null;

    /* renamed from: x  reason: collision with root package name */
    View f6459x = null;

    /* renamed from: y  reason: collision with root package name */
    int f6460y = -1;
    private final RecyclerView.s B = new b();

    /* compiled from: ItemTouchHelper.java */
    /* loaded from: classes.dex */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            l lVar = l.this;
            if (lVar.f6438c != null && lVar.y()) {
                l lVar2 = l.this;
                RecyclerView.e0 e0Var = lVar2.f6438c;
                if (e0Var != null) {
                    lVar2.t(e0Var);
                }
                l lVar3 = l.this;
                lVar3.f6453r.removeCallbacks(lVar3.f6454s);
                g1.h0(l.this.f6453r, this);
            }
        }
    }

    /* compiled from: ItemTouchHelper.java */
    /* loaded from: classes.dex */
    class b implements RecyclerView.s {
        b() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.s
        public void a(RecyclerView recyclerView, MotionEvent motionEvent) {
            l.this.f6461z.a(motionEvent);
            VelocityTracker velocityTracker = l.this.f6455t;
            if (velocityTracker != null) {
                velocityTracker.addMovement(motionEvent);
            }
            if (l.this.f6447l == -1) {
                return;
            }
            int actionMasked = motionEvent.getActionMasked();
            int findPointerIndex = motionEvent.findPointerIndex(l.this.f6447l);
            if (findPointerIndex >= 0) {
                l.this.i(actionMasked, motionEvent, findPointerIndex);
            }
            l lVar = l.this;
            RecyclerView.e0 e0Var = lVar.f6438c;
            if (e0Var == null) {
                return;
            }
            int i10 = 0;
            if (actionMasked != 1) {
                if (actionMasked != 2) {
                    if (actionMasked != 3) {
                        if (actionMasked == 6) {
                            int actionIndex = motionEvent.getActionIndex();
                            int pointerId = motionEvent.getPointerId(actionIndex);
                            l lVar2 = l.this;
                            if (pointerId == lVar2.f6447l) {
                                if (actionIndex == 0) {
                                    i10 = 1;
                                }
                                lVar2.f6447l = motionEvent.getPointerId(i10);
                                l lVar3 = l.this;
                                lVar3.F(motionEvent, lVar3.f6450o, actionIndex);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    VelocityTracker velocityTracker2 = lVar.f6455t;
                    if (velocityTracker2 != null) {
                        velocityTracker2.clear();
                    }
                } else if (findPointerIndex >= 0) {
                    lVar.F(motionEvent, lVar.f6450o, findPointerIndex);
                    l.this.t(e0Var);
                    l lVar4 = l.this;
                    lVar4.f6453r.removeCallbacks(lVar4.f6454s);
                    l.this.f6454s.run();
                    l.this.f6453r.invalidate();
                    return;
                } else {
                    return;
                }
            }
            l.this.z(null, 0);
            l.this.f6447l = -1;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.s
        public boolean c(RecyclerView recyclerView, MotionEvent motionEvent) {
            int findPointerIndex;
            g m10;
            l.this.f6461z.a(motionEvent);
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked == 0) {
                l.this.f6447l = motionEvent.getPointerId(0);
                l.this.f6439d = motionEvent.getX();
                l.this.f6440e = motionEvent.getY();
                l.this.u();
                l lVar = l.this;
                if (lVar.f6438c == null && (m10 = lVar.m(motionEvent)) != null) {
                    l lVar2 = l.this;
                    lVar2.f6439d -= m10.f6484j;
                    lVar2.f6440e -= m10.f6485k;
                    lVar2.l(m10.f6479e, true);
                    if (l.this.f6436a.remove(m10.f6479e.itemView)) {
                        l lVar3 = l.this;
                        lVar3.f6448m.c(lVar3.f6453r, m10.f6479e);
                    }
                    l.this.z(m10.f6479e, m10.f6480f);
                    l lVar4 = l.this;
                    lVar4.F(motionEvent, lVar4.f6450o, 0);
                }
            } else if (actionMasked != 3 && actionMasked != 1) {
                int i10 = l.this.f6447l;
                if (i10 != -1 && (findPointerIndex = motionEvent.findPointerIndex(i10)) >= 0) {
                    l.this.i(actionMasked, motionEvent, findPointerIndex);
                }
            } else {
                l lVar5 = l.this;
                lVar5.f6447l = -1;
                lVar5.z(null, 0);
            }
            VelocityTracker velocityTracker = l.this.f6455t;
            if (velocityTracker != null) {
                velocityTracker.addMovement(motionEvent);
            }
            if (l.this.f6438c != null) {
                return true;
            }
            return false;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.s
        public void e(boolean z10) {
            if (!z10) {
                return;
            }
            l.this.z(null, 0);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ItemTouchHelper.java */
    /* loaded from: classes.dex */
    public class c extends g {

        /* renamed from: o  reason: collision with root package name */
        final /* synthetic */ int f6464o;

        /* renamed from: p  reason: collision with root package name */
        final /* synthetic */ RecyclerView.e0 f6465p;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(RecyclerView.e0 e0Var, int i10, int i11, float f10, float f11, float f12, float f13, int i12, RecyclerView.e0 e0Var2) {
            super(e0Var, i10, i11, f10, f11, f12, f13);
            this.f6464o = i12;
            this.f6465p = e0Var2;
        }

        @Override // androidx.recyclerview.widget.l.g, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
            if (this.f6486l) {
                return;
            }
            if (this.f6464o <= 0) {
                l lVar = l.this;
                lVar.f6448m.c(lVar.f6453r, this.f6465p);
            } else {
                l.this.f6436a.add(this.f6465p.itemView);
                this.f6483i = true;
                int i10 = this.f6464o;
                if (i10 > 0) {
                    l.this.v(this, i10);
                }
            }
            l lVar2 = l.this;
            View view = lVar2.f6459x;
            View view2 = this.f6465p.itemView;
            if (view == view2) {
                lVar2.x(view2);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ItemTouchHelper.java */
    /* loaded from: classes.dex */
    public class d implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ g f6467a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ int f6468b;

        d(g gVar, int i10) {
            this.f6467a = gVar;
            this.f6468b = i10;
        }

        @Override // java.lang.Runnable
        public void run() {
            RecyclerView recyclerView = l.this.f6453r;
            if (recyclerView != null && recyclerView.isAttachedToWindow()) {
                g gVar = this.f6467a;
                if (!gVar.f6486l && gVar.f6479e.getAbsoluteAdapterPosition() != -1) {
                    RecyclerView.l itemAnimator = l.this.f6453r.getItemAnimator();
                    if ((itemAnimator == null || !itemAnimator.isRunning(null)) && !l.this.r()) {
                        l.this.f6448m.B(this.f6467a.f6479e, this.f6468b);
                    } else {
                        l.this.f6453r.post(this);
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ItemTouchHelper.java */
    /* loaded from: classes.dex */
    public class f extends GestureDetector.SimpleOnGestureListener {

        /* renamed from: a  reason: collision with root package name */
        private boolean f6473a = true;

        f() {
        }

        void a() {
            this.f6473a = false;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onDown(MotionEvent motionEvent) {
            return true;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public void onLongPress(MotionEvent motionEvent) {
            View n10;
            RecyclerView.e0 k02;
            if (this.f6473a && (n10 = l.this.n(motionEvent)) != null && (k02 = l.this.f6453r.k0(n10)) != null) {
                l lVar = l.this;
                if (!lVar.f6448m.o(lVar.f6453r, k02)) {
                    return;
                }
                int pointerId = motionEvent.getPointerId(0);
                int i10 = l.this.f6447l;
                if (pointerId == i10) {
                    int findPointerIndex = motionEvent.findPointerIndex(i10);
                    float x10 = motionEvent.getX(findPointerIndex);
                    float y10 = motionEvent.getY(findPointerIndex);
                    l lVar2 = l.this;
                    lVar2.f6439d = x10;
                    lVar2.f6440e = y10;
                    lVar2.f6444i = 0.0f;
                    lVar2.f6443h = 0.0f;
                    if (lVar2.f6448m.r()) {
                        l.this.z(k02, 2);
                    }
                }
            }
        }
    }

    /* compiled from: ItemTouchHelper.java */
    /* loaded from: classes.dex */
    public static abstract class h extends e {

        /* renamed from: d  reason: collision with root package name */
        private int f6490d;

        /* renamed from: e  reason: collision with root package name */
        private int f6491e;

        public h(int i10, int i11) {
            this.f6490d = i11;
            this.f6491e = i10;
        }

        public int C(RecyclerView recyclerView, RecyclerView.e0 e0Var) {
            return this.f6491e;
        }

        public int D(RecyclerView recyclerView, RecyclerView.e0 e0Var) {
            return this.f6490d;
        }

        @Override // androidx.recyclerview.widget.l.e
        public int k(RecyclerView recyclerView, RecyclerView.e0 e0Var) {
            return e.t(C(recyclerView, e0Var), D(recyclerView, e0Var));
        }
    }

    /* compiled from: ItemTouchHelper.java */
    /* loaded from: classes.dex */
    public interface i {
        void e(View view, View view2, int i10, int i11);
    }

    public l(e eVar) {
        this.f6448m = eVar;
    }

    private void A() {
        this.f6452q = ViewConfiguration.get(this.f6453r.getContext()).getScaledTouchSlop();
        this.f6453r.h(this);
        this.f6453r.k(this.B);
        this.f6453r.j(this);
        C();
    }

    private void C() {
        this.A = new f();
        this.f6461z = new androidx.core.view.w(this.f6453r.getContext(), this.A);
    }

    private void D() {
        f fVar = this.A;
        if (fVar != null) {
            fVar.a();
            this.A = null;
        }
        if (this.f6461z != null) {
            this.f6461z = null;
        }
    }

    private int E(RecyclerView.e0 e0Var) {
        if (this.f6449n == 2) {
            return 0;
        }
        int k10 = this.f6448m.k(this.f6453r, e0Var);
        int d10 = (this.f6448m.d(k10, g1.B(this.f6453r)) & 65280) >> 8;
        if (d10 == 0) {
            return 0;
        }
        int i10 = (k10 & 65280) >> 8;
        if (Math.abs(this.f6443h) > Math.abs(this.f6444i)) {
            int h10 = h(e0Var, d10);
            if (h10 > 0) {
                if ((i10 & h10) == 0) {
                    return e.e(h10, g1.B(this.f6453r));
                }
                return h10;
            }
            int j10 = j(e0Var, d10);
            if (j10 > 0) {
                return j10;
            }
        } else {
            int j11 = j(e0Var, d10);
            if (j11 > 0) {
                return j11;
            }
            int h11 = h(e0Var, d10);
            if (h11 > 0) {
                if ((i10 & h11) == 0) {
                    return e.e(h11, g1.B(this.f6453r));
                }
                return h11;
            }
        }
        return 0;
    }

    private int h(RecyclerView.e0 e0Var, int i10) {
        int i11;
        if ((i10 & 12) != 0) {
            int i12 = 8;
            if (this.f6443h > 0.0f) {
                i11 = 8;
            } else {
                i11 = 4;
            }
            VelocityTracker velocityTracker = this.f6455t;
            if (velocityTracker != null && this.f6447l > -1) {
                velocityTracker.computeCurrentVelocity(1000, this.f6448m.n(this.f6442g));
                float xVelocity = this.f6455t.getXVelocity(this.f6447l);
                float yVelocity = this.f6455t.getYVelocity(this.f6447l);
                if (xVelocity <= 0.0f) {
                    i12 = 4;
                }
                float abs = Math.abs(xVelocity);
                if ((i12 & i10) != 0 && i11 == i12 && abs >= this.f6448m.l(this.f6441f) && abs > Math.abs(yVelocity)) {
                    return i12;
                }
            }
            float width = this.f6453r.getWidth() * this.f6448m.m(e0Var);
            if ((i10 & i11) != 0 && Math.abs(this.f6443h) > width) {
                return i11;
            }
            return 0;
        }
        return 0;
    }

    private int j(RecyclerView.e0 e0Var, int i10) {
        int i11;
        if ((i10 & 3) != 0) {
            int i12 = 2;
            if (this.f6444i > 0.0f) {
                i11 = 2;
            } else {
                i11 = 1;
            }
            VelocityTracker velocityTracker = this.f6455t;
            if (velocityTracker != null && this.f6447l > -1) {
                velocityTracker.computeCurrentVelocity(1000, this.f6448m.n(this.f6442g));
                float xVelocity = this.f6455t.getXVelocity(this.f6447l);
                float yVelocity = this.f6455t.getYVelocity(this.f6447l);
                if (yVelocity <= 0.0f) {
                    i12 = 1;
                }
                float abs = Math.abs(yVelocity);
                if ((i12 & i10) != 0 && i12 == i11 && abs >= this.f6448m.l(this.f6441f) && abs > Math.abs(xVelocity)) {
                    return i12;
                }
            }
            float height = this.f6453r.getHeight() * this.f6448m.m(e0Var);
            if ((i10 & i11) != 0 && Math.abs(this.f6444i) > height) {
                return i11;
            }
            return 0;
        }
        return 0;
    }

    private void k() {
        this.f6453r.h1(this);
        this.f6453r.j1(this.B);
        this.f6453r.i1(this);
        for (int size = this.f6451p.size() - 1; size >= 0; size--) {
            g gVar = this.f6451p.get(0);
            gVar.a();
            this.f6448m.c(this.f6453r, gVar.f6479e);
        }
        this.f6451p.clear();
        this.f6459x = null;
        this.f6460y = -1;
        w();
        D();
    }

    private List<RecyclerView.e0> o(RecyclerView.e0 e0Var) {
        RecyclerView.e0 e0Var2 = e0Var;
        List<RecyclerView.e0> list = this.f6456u;
        if (list == null) {
            this.f6456u = new ArrayList();
            this.f6457v = new ArrayList();
        } else {
            list.clear();
            this.f6457v.clear();
        }
        int h10 = this.f6448m.h();
        int round = Math.round(this.f6445j + this.f6443h) - h10;
        int round2 = Math.round(this.f6446k + this.f6444i) - h10;
        int i10 = h10 * 2;
        int width = e0Var2.itemView.getWidth() + round + i10;
        int height = e0Var2.itemView.getHeight() + round2 + i10;
        int i11 = (round + width) / 2;
        int i12 = (round2 + height) / 2;
        RecyclerView.o layoutManager = this.f6453r.getLayoutManager();
        int U = layoutManager.U();
        int i13 = 0;
        while (i13 < U) {
            View T = layoutManager.T(i13);
            if (T != e0Var2.itemView && T.getBottom() >= round2 && T.getTop() <= height && T.getRight() >= round && T.getLeft() <= width) {
                RecyclerView.e0 k02 = this.f6453r.k0(T);
                if (this.f6448m.a(this.f6453r, this.f6438c, k02)) {
                    int abs = Math.abs(i11 - ((T.getLeft() + T.getRight()) / 2));
                    int abs2 = Math.abs(i12 - ((T.getTop() + T.getBottom()) / 2));
                    int i14 = (abs * abs) + (abs2 * abs2);
                    int size = this.f6456u.size();
                    int i15 = 0;
                    for (int i16 = 0; i16 < size && i14 > this.f6457v.get(i16).intValue(); i16++) {
                        i15++;
                    }
                    this.f6456u.add(i15, k02);
                    this.f6457v.add(i15, Integer.valueOf(i14));
                }
            }
            i13++;
            e0Var2 = e0Var;
        }
        return this.f6456u;
    }

    private RecyclerView.e0 p(MotionEvent motionEvent) {
        View n10;
        RecyclerView.o layoutManager = this.f6453r.getLayoutManager();
        int i10 = this.f6447l;
        if (i10 == -1) {
            return null;
        }
        int findPointerIndex = motionEvent.findPointerIndex(i10);
        float abs = Math.abs(motionEvent.getX(findPointerIndex) - this.f6439d);
        float abs2 = Math.abs(motionEvent.getY(findPointerIndex) - this.f6440e);
        int i11 = this.f6452q;
        if (abs < i11 && abs2 < i11) {
            return null;
        }
        if (abs > abs2 && layoutManager.v()) {
            return null;
        }
        if ((abs2 > abs && layoutManager.w()) || (n10 = n(motionEvent)) == null) {
            return null;
        }
        return this.f6453r.k0(n10);
    }

    private void q(float[] fArr) {
        if ((this.f6450o & 12) != 0) {
            fArr[0] = (this.f6445j + this.f6443h) - this.f6438c.itemView.getLeft();
        } else {
            fArr[0] = this.f6438c.itemView.getTranslationX();
        }
        if ((this.f6450o & 3) != 0) {
            fArr[1] = (this.f6446k + this.f6444i) - this.f6438c.itemView.getTop();
        } else {
            fArr[1] = this.f6438c.itemView.getTranslationY();
        }
    }

    private static boolean s(View view, float f10, float f11, float f12, float f13) {
        if (f10 >= f12 && f10 <= f12 + view.getWidth() && f11 >= f13 && f11 <= f13 + view.getHeight()) {
            return true;
        }
        return false;
    }

    private void w() {
        VelocityTracker velocityTracker = this.f6455t;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f6455t = null;
        }
    }

    public void B(RecyclerView.e0 e0Var) {
        if (!this.f6448m.o(this.f6453r, e0Var)) {
            Log.e("ItemTouchHelper", "Start drag has been called but dragging is not enabled");
        } else if (e0Var.itemView.getParent() != this.f6453r) {
            Log.e("ItemTouchHelper", "Start drag has been called with a view holder which is not a child of the RecyclerView which is controlled by this ItemTouchHelper.");
        } else {
            u();
            this.f6444i = 0.0f;
            this.f6443h = 0.0f;
            z(e0Var, 2);
        }
    }

    void F(MotionEvent motionEvent, int i10, int i11) {
        float x10 = motionEvent.getX(i11);
        float y10 = motionEvent.getY(i11);
        float f10 = x10 - this.f6439d;
        this.f6443h = f10;
        this.f6444i = y10 - this.f6440e;
        if ((i10 & 4) == 0) {
            this.f6443h = Math.max(0.0f, f10);
        }
        if ((i10 & 8) == 0) {
            this.f6443h = Math.min(0.0f, this.f6443h);
        }
        if ((i10 & 1) == 0) {
            this.f6444i = Math.max(0.0f, this.f6444i);
        }
        if ((i10 & 2) == 0) {
            this.f6444i = Math.min(0.0f, this.f6444i);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.q
    public void b(View view) {
        x(view);
        RecyclerView.e0 k02 = this.f6453r.k0(view);
        if (k02 == null) {
            return;
        }
        RecyclerView.e0 e0Var = this.f6438c;
        if (e0Var != null && k02 == e0Var) {
            z(null, 0);
            return;
        }
        l(k02, false);
        if (this.f6436a.remove(k02.itemView)) {
            this.f6448m.c(this.f6453r, k02);
        }
    }

    public void g(RecyclerView recyclerView) {
        RecyclerView recyclerView2 = this.f6453r;
        if (recyclerView2 == recyclerView) {
            return;
        }
        if (recyclerView2 != null) {
            k();
        }
        this.f6453r = recyclerView;
        if (recyclerView != null) {
            Resources resources = recyclerView.getResources();
            this.f6441f = resources.getDimension(R$dimen.item_touch_helper_swipe_escape_velocity);
            this.f6442g = resources.getDimension(R$dimen.item_touch_helper_swipe_escape_max_velocity);
            A();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.a0 a0Var) {
        rect.setEmpty();
    }

    void i(int i10, MotionEvent motionEvent, int i11) {
        RecyclerView.e0 p10;
        int f10;
        if (this.f6438c != null || i10 != 2 || this.f6449n == 2 || !this.f6448m.q() || this.f6453r.getScrollState() == 1 || (p10 = p(motionEvent)) == null || (f10 = (this.f6448m.f(this.f6453r, p10) & 65280) >> 8) == 0) {
            return;
        }
        float x10 = motionEvent.getX(i11);
        float y10 = motionEvent.getY(i11);
        float f11 = x10 - this.f6439d;
        float f12 = y10 - this.f6440e;
        float abs = Math.abs(f11);
        float abs2 = Math.abs(f12);
        int i12 = this.f6452q;
        if (abs < i12 && abs2 < i12) {
            return;
        }
        if (abs > abs2) {
            if (f11 < 0.0f && (f10 & 4) == 0) {
                return;
            }
            if (f11 > 0.0f && (f10 & 8) == 0) {
                return;
            }
        } else if (f12 < 0.0f && (f10 & 1) == 0) {
            return;
        } else {
            if (f12 > 0.0f && (f10 & 2) == 0) {
                return;
            }
        }
        this.f6444i = 0.0f;
        this.f6443h = 0.0f;
        this.f6447l = motionEvent.getPointerId(0);
        z(p10, 1);
    }

    void l(RecyclerView.e0 e0Var, boolean z10) {
        for (int size = this.f6451p.size() - 1; size >= 0; size--) {
            g gVar = this.f6451p.get(size);
            if (gVar.f6479e == e0Var) {
                gVar.f6486l |= z10;
                if (!gVar.f6487m) {
                    gVar.a();
                }
                this.f6451p.remove(size);
                return;
            }
        }
    }

    g m(MotionEvent motionEvent) {
        if (this.f6451p.isEmpty()) {
            return null;
        }
        View n10 = n(motionEvent);
        for (int size = this.f6451p.size() - 1; size >= 0; size--) {
            g gVar = this.f6451p.get(size);
            if (gVar.f6479e.itemView == n10) {
                return gVar;
            }
        }
        return null;
    }

    View n(MotionEvent motionEvent) {
        float x10 = motionEvent.getX();
        float y10 = motionEvent.getY();
        RecyclerView.e0 e0Var = this.f6438c;
        if (e0Var != null) {
            View view = e0Var.itemView;
            if (s(view, x10, y10, this.f6445j + this.f6443h, this.f6446k + this.f6444i)) {
                return view;
            }
        }
        for (int size = this.f6451p.size() - 1; size >= 0; size--) {
            g gVar = this.f6451p.get(size);
            View view2 = gVar.f6479e.itemView;
            if (s(view2, x10, y10, gVar.f6484j, gVar.f6485k)) {
                return view2;
            }
        }
        return this.f6453r.V(x10, y10);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public void onDraw(Canvas canvas, RecyclerView recyclerView, RecyclerView.a0 a0Var) {
        float f10;
        float f11;
        this.f6460y = -1;
        if (this.f6438c != null) {
            q(this.f6437b);
            float[] fArr = this.f6437b;
            float f12 = fArr[0];
            f11 = fArr[1];
            f10 = f12;
        } else {
            f10 = 0.0f;
            f11 = 0.0f;
        }
        this.f6448m.w(canvas, recyclerView, this.f6438c, this.f6451p, this.f6449n, f10, f11);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public void onDrawOver(Canvas canvas, RecyclerView recyclerView, RecyclerView.a0 a0Var) {
        float f10;
        float f11;
        if (this.f6438c != null) {
            q(this.f6437b);
            float[] fArr = this.f6437b;
            float f12 = fArr[0];
            f11 = fArr[1];
            f10 = f12;
        } else {
            f10 = 0.0f;
            f11 = 0.0f;
        }
        this.f6448m.x(canvas, recyclerView, this.f6438c, this.f6451p, this.f6449n, f10, f11);
    }

    boolean r() {
        int size = this.f6451p.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (!this.f6451p.get(i10).f6487m) {
                return true;
            }
        }
        return false;
    }

    void t(RecyclerView.e0 e0Var) {
        if (this.f6453r.isLayoutRequested() || this.f6449n != 2) {
            return;
        }
        float j10 = this.f6448m.j(e0Var);
        int i10 = (int) (this.f6445j + this.f6443h);
        int i11 = (int) (this.f6446k + this.f6444i);
        if (Math.abs(i11 - e0Var.itemView.getTop()) < e0Var.itemView.getHeight() * j10 && Math.abs(i10 - e0Var.itemView.getLeft()) < e0Var.itemView.getWidth() * j10) {
            return;
        }
        List<RecyclerView.e0> o10 = o(e0Var);
        if (o10.size() == 0) {
            return;
        }
        RecyclerView.e0 b10 = this.f6448m.b(e0Var, o10, i10, i11);
        if (b10 == null) {
            this.f6456u.clear();
            this.f6457v.clear();
            return;
        }
        int absoluteAdapterPosition = b10.getAbsoluteAdapterPosition();
        int absoluteAdapterPosition2 = e0Var.getAbsoluteAdapterPosition();
        if (this.f6448m.y(this.f6453r, e0Var, b10)) {
            this.f6448m.z(this.f6453r, e0Var, absoluteAdapterPosition2, b10, absoluteAdapterPosition, i10, i11);
        }
    }

    void u() {
        VelocityTracker velocityTracker = this.f6455t;
        if (velocityTracker != null) {
            velocityTracker.recycle();
        }
        this.f6455t = VelocityTracker.obtain();
    }

    void v(g gVar, int i10) {
        this.f6453r.post(new d(gVar, i10));
    }

    void x(View view) {
        if (view == this.f6459x) {
            this.f6459x = null;
            if (this.f6458w != null) {
                this.f6453r.setChildDrawingOrderCallback(null);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x00c1, code lost:
        if (r1 > 0) goto L24;
     */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0100 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x010c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    boolean y() {
        /*
            Method dump skipped, instructions count: 277
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.l.y():boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0136  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    void z(androidx.recyclerview.widget.RecyclerView.e0 r24, int r25) {
        /*
            Method dump skipped, instructions count: 334
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.l.z(androidx.recyclerview.widget.RecyclerView$e0, int):void");
    }

    private void f() {
    }

    /* compiled from: ItemTouchHelper.java */
    /* loaded from: classes.dex */
    public static abstract class e {

        /* renamed from: b  reason: collision with root package name */
        private static final Interpolator f6470b = new a();

        /* renamed from: c  reason: collision with root package name */
        private static final Interpolator f6471c = new b();

        /* renamed from: a  reason: collision with root package name */
        private int f6472a = -1;

        /* compiled from: ItemTouchHelper.java */
        /* loaded from: classes.dex */
        class a implements Interpolator {
            a() {
            }

            @Override // android.animation.TimeInterpolator
            public float getInterpolation(float f10) {
                return f10 * f10 * f10 * f10 * f10;
            }
        }

        /* compiled from: ItemTouchHelper.java */
        /* loaded from: classes.dex */
        class b implements Interpolator {
            b() {
            }

            @Override // android.animation.TimeInterpolator
            public float getInterpolation(float f10) {
                float f11 = f10 - 1.0f;
                return (f11 * f11 * f11 * f11 * f11) + 1.0f;
            }
        }

        public static int e(int i10, int i11) {
            int i12;
            int i13 = i10 & 789516;
            if (i13 == 0) {
                return i10;
            }
            int i14 = i10 & (~i13);
            if (i11 == 0) {
                i12 = i13 << 2;
            } else {
                int i15 = i13 << 1;
                i14 |= (-789517) & i15;
                i12 = (i15 & 789516) << 2;
            }
            return i14 | i12;
        }

        private int i(RecyclerView recyclerView) {
            if (this.f6472a == -1) {
                this.f6472a = recyclerView.getResources().getDimensionPixelSize(R$dimen.item_touch_helper_max_drag_scroll_per_frame);
            }
            return this.f6472a;
        }

        public static int s(int i10, int i11) {
            return i11 << (i10 * 8);
        }

        public static int t(int i10, int i11) {
            int s10 = s(0, i11 | i10);
            return s(2, i10) | s(1, i11) | s10;
        }

        public void A(RecyclerView.e0 e0Var, int i10) {
            if (e0Var != null) {
                n.f6492a.b(e0Var.itemView);
            }
        }

        public abstract void B(RecyclerView.e0 e0Var, int i10);

        public boolean a(RecyclerView recyclerView, RecyclerView.e0 e0Var, RecyclerView.e0 e0Var2) {
            return true;
        }

        public RecyclerView.e0 b(RecyclerView.e0 e0Var, List<RecyclerView.e0> list, int i10, int i11) {
            int bottom;
            int abs;
            int top;
            int abs2;
            int left;
            int abs3;
            int right;
            int abs4;
            int width = i10 + e0Var.itemView.getWidth();
            int height = i11 + e0Var.itemView.getHeight();
            int left2 = i10 - e0Var.itemView.getLeft();
            int top2 = i11 - e0Var.itemView.getTop();
            int size = list.size();
            RecyclerView.e0 e0Var2 = null;
            int i12 = -1;
            for (int i13 = 0; i13 < size; i13++) {
                RecyclerView.e0 e0Var3 = list.get(i13);
                if (left2 > 0 && (right = e0Var3.itemView.getRight() - width) < 0 && e0Var3.itemView.getRight() > e0Var.itemView.getRight() && (abs4 = Math.abs(right)) > i12) {
                    e0Var2 = e0Var3;
                    i12 = abs4;
                }
                if (left2 < 0 && (left = e0Var3.itemView.getLeft() - i10) > 0 && e0Var3.itemView.getLeft() < e0Var.itemView.getLeft() && (abs3 = Math.abs(left)) > i12) {
                    e0Var2 = e0Var3;
                    i12 = abs3;
                }
                if (top2 < 0 && (top = e0Var3.itemView.getTop() - i11) > 0 && e0Var3.itemView.getTop() < e0Var.itemView.getTop() && (abs2 = Math.abs(top)) > i12) {
                    e0Var2 = e0Var3;
                    i12 = abs2;
                }
                if (top2 > 0 && (bottom = e0Var3.itemView.getBottom() - height) < 0 && e0Var3.itemView.getBottom() > e0Var.itemView.getBottom() && (abs = Math.abs(bottom)) > i12) {
                    e0Var2 = e0Var3;
                    i12 = abs;
                }
            }
            return e0Var2;
        }

        public void c(RecyclerView recyclerView, RecyclerView.e0 e0Var) {
            n.f6492a.a(e0Var.itemView);
        }

        public int d(int i10, int i11) {
            int i12;
            int i13 = i10 & 3158064;
            if (i13 == 0) {
                return i10;
            }
            int i14 = i10 & (~i13);
            if (i11 == 0) {
                i12 = i13 >> 2;
            } else {
                int i15 = i13 >> 1;
                i14 |= (-3158065) & i15;
                i12 = (i15 & 3158064) >> 2;
            }
            return i14 | i12;
        }

        final int f(RecyclerView recyclerView, RecyclerView.e0 e0Var) {
            return d(k(recyclerView, e0Var), g1.B(recyclerView));
        }

        public long g(RecyclerView recyclerView, int i10, float f10, float f11) {
            RecyclerView.l itemAnimator = recyclerView.getItemAnimator();
            if (itemAnimator == null) {
                if (i10 == 8) {
                    return 200L;
                }
                return 250L;
            } else if (i10 == 8) {
                return itemAnimator.getMoveDuration();
            } else {
                return itemAnimator.getRemoveDuration();
            }
        }

        public int h() {
            return 0;
        }

        public float j(RecyclerView.e0 e0Var) {
            return 0.5f;
        }

        public abstract int k(RecyclerView recyclerView, RecyclerView.e0 e0Var);

        public float m(RecyclerView.e0 e0Var) {
            return 0.5f;
        }

        boolean o(RecyclerView recyclerView, RecyclerView.e0 e0Var) {
            if ((f(recyclerView, e0Var) & 16711680) != 0) {
                return true;
            }
            return false;
        }

        public int p(RecyclerView recyclerView, int i10, int i11, int i12, long j10) {
            float f10 = 1.0f;
            int signum = (int) (((int) Math.signum(i11)) * i(recyclerView) * f6471c.getInterpolation(Math.min(1.0f, (Math.abs(i11) * 1.0f) / i10)));
            if (j10 <= 2000) {
                f10 = ((float) j10) / 2000.0f;
            }
            int interpolation = (int) (signum * f6470b.getInterpolation(f10));
            if (interpolation == 0) {
                if (i11 > 0) {
                    return 1;
                }
                return -1;
            }
            return interpolation;
        }

        public boolean q() {
            return true;
        }

        public abstract boolean r();

        public void u(Canvas canvas, RecyclerView recyclerView, RecyclerView.e0 e0Var, float f10, float f11, int i10, boolean z10) {
            n.f6492a.c(canvas, recyclerView, e0Var.itemView, f10, f11, i10, z10);
        }

        public void v(Canvas canvas, RecyclerView recyclerView, RecyclerView.e0 e0Var, float f10, float f11, int i10, boolean z10) {
            n.f6492a.d(canvas, recyclerView, e0Var.itemView, f10, f11, i10, z10);
        }

        void w(Canvas canvas, RecyclerView recyclerView, RecyclerView.e0 e0Var, List<g> list, int i10, float f10, float f11) {
            int size = list.size();
            for (int i11 = 0; i11 < size; i11++) {
                g gVar = list.get(i11);
                gVar.e();
                int save = canvas.save();
                u(canvas, recyclerView, gVar.f6479e, gVar.f6484j, gVar.f6485k, gVar.f6480f, false);
                canvas.restoreToCount(save);
            }
            if (e0Var != null) {
                int save2 = canvas.save();
                u(canvas, recyclerView, e0Var, f10, f11, i10, true);
                canvas.restoreToCount(save2);
            }
        }

        void x(Canvas canvas, RecyclerView recyclerView, RecyclerView.e0 e0Var, List<g> list, int i10, float f10, float f11) {
            int size = list.size();
            boolean z10 = false;
            for (int i11 = 0; i11 < size; i11++) {
                g gVar = list.get(i11);
                int save = canvas.save();
                v(canvas, recyclerView, gVar.f6479e, gVar.f6484j, gVar.f6485k, gVar.f6480f, false);
                canvas.restoreToCount(save);
            }
            if (e0Var != null) {
                int save2 = canvas.save();
                v(canvas, recyclerView, e0Var, f10, f11, i10, true);
                canvas.restoreToCount(save2);
            }
            for (int i12 = size - 1; i12 >= 0; i12--) {
                g gVar2 = list.get(i12);
                boolean z11 = gVar2.f6487m;
                if (z11 && !gVar2.f6483i) {
                    list.remove(i12);
                } else if (!z11) {
                    z10 = true;
                }
            }
            if (z10) {
                recyclerView.invalidate();
            }
        }

        public abstract boolean y(RecyclerView recyclerView, RecyclerView.e0 e0Var, RecyclerView.e0 e0Var2);

        public void z(RecyclerView recyclerView, RecyclerView.e0 e0Var, int i10, RecyclerView.e0 e0Var2, int i11, int i12, int i13) {
            RecyclerView.o layoutManager = recyclerView.getLayoutManager();
            if (layoutManager instanceof i) {
                ((i) layoutManager).e(e0Var.itemView, e0Var2.itemView, i12, i13);
                return;
            }
            if (layoutManager.v()) {
                if (layoutManager.b0(e0Var2.itemView) <= recyclerView.getPaddingLeft()) {
                    recyclerView.t1(i11);
                }
                if (layoutManager.e0(e0Var2.itemView) >= recyclerView.getWidth() - recyclerView.getPaddingRight()) {
                    recyclerView.t1(i11);
                }
            }
            if (layoutManager.w()) {
                if (layoutManager.f0(e0Var2.itemView) <= recyclerView.getPaddingTop()) {
                    recyclerView.t1(i11);
                }
                if (layoutManager.Z(e0Var2.itemView) >= recyclerView.getHeight() - recyclerView.getPaddingBottom()) {
                    recyclerView.t1(i11);
                }
            }
        }

        public float l(float f10) {
            return f10;
        }

        public float n(float f10) {
            return f10;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ItemTouchHelper.java */
    /* loaded from: classes.dex */
    public static class g implements Animator.AnimatorListener {

        /* renamed from: a  reason: collision with root package name */
        final float f6475a;

        /* renamed from: b  reason: collision with root package name */
        final float f6476b;

        /* renamed from: c  reason: collision with root package name */
        final float f6477c;

        /* renamed from: d  reason: collision with root package name */
        final float f6478d;

        /* renamed from: e  reason: collision with root package name */
        final RecyclerView.e0 f6479e;

        /* renamed from: f  reason: collision with root package name */
        final int f6480f;

        /* renamed from: g  reason: collision with root package name */
        final ValueAnimator f6481g;

        /* renamed from: h  reason: collision with root package name */
        final int f6482h;

        /* renamed from: i  reason: collision with root package name */
        boolean f6483i;

        /* renamed from: j  reason: collision with root package name */
        float f6484j;

        /* renamed from: k  reason: collision with root package name */
        float f6485k;

        /* renamed from: l  reason: collision with root package name */
        boolean f6486l = false;

        /* renamed from: m  reason: collision with root package name */
        boolean f6487m = false;

        /* renamed from: n  reason: collision with root package name */
        private float f6488n;

        /* compiled from: ItemTouchHelper.java */
        /* loaded from: classes.dex */
        class a implements ValueAnimator.AnimatorUpdateListener {
            a() {
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                g.this.c(valueAnimator.getAnimatedFraction());
            }
        }

        g(RecyclerView.e0 e0Var, int i10, int i11, float f10, float f11, float f12, float f13) {
            this.f6480f = i11;
            this.f6482h = i10;
            this.f6479e = e0Var;
            this.f6475a = f10;
            this.f6476b = f11;
            this.f6477c = f12;
            this.f6478d = f13;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.f6481g = ofFloat;
            ofFloat.addUpdateListener(new a());
            ofFloat.setTarget(e0Var.itemView);
            ofFloat.addListener(this);
            c(0.0f);
        }

        public void a() {
            this.f6481g.cancel();
        }

        public void b(long j10) {
            this.f6481g.setDuration(j10);
        }

        public void c(float f10) {
            this.f6488n = f10;
        }

        public void d() {
            this.f6479e.setIsRecyclable(false);
            this.f6481g.start();
        }

        public void e() {
            float f10 = this.f6475a;
            float f11 = this.f6477c;
            if (f10 == f11) {
                this.f6484j = this.f6479e.itemView.getTranslationX();
            } else {
                this.f6484j = f10 + (this.f6488n * (f11 - f10));
            }
            float f12 = this.f6476b;
            float f13 = this.f6478d;
            if (f12 == f13) {
                this.f6485k = this.f6479e.itemView.getTranslationY();
            } else {
                this.f6485k = f12 + (this.f6488n * (f13 - f12));
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            c(1.0f);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (!this.f6487m) {
                this.f6479e.setIsRecyclable(true);
            }
            this.f6487m = true;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.q
    public void d(View view) {
    }
}
