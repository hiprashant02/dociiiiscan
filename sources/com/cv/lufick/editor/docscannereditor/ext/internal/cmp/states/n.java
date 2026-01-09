package com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.graphics.Rect;
import com.cv.lufick.editor.docscannereditor.ext.internal.cmp.component.BlurComponent;
import com.cv.lufick.editor.docscannereditor.ext.internal.cmp.imghandler.srchandler.FileMimeType;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.util.HashSet;
import l7.i;
import m7.o;
import m7.p;
import org.greenrobot.eventbus.ThreadMode;
import u6.d0;
import u6.e0;
import u6.f0;
import u6.g0;
import u6.h0;
import u6.i0;
import u6.j0;
import u6.k0;
import u6.l0;
import u6.m0;
import u6.o0;
import u6.q;
import u6.y;
/* compiled from: VisibleStageState.java */
/* loaded from: classes2.dex */
public class n extends com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler.c {

    /* renamed from: b  reason: collision with root package name */
    private Rect f14723b;

    /* renamed from: g  reason: collision with root package name */
    private com.cv.lufick.editor.docscannereditor.ext.internal.cmp.cmpenum.staticenum.a f14728g;

    /* renamed from: s  reason: collision with root package name */
    private e f14740s;

    /* renamed from: a  reason: collision with root package name */
    private HashSet<com.cv.lufick.editor.docscannereditor.ext.internal.cmp.componentview.b> f14722a = new HashSet<>();

    /* renamed from: c  reason: collision with root package name */
    private g7.c f14724c = g7.c.M();

    /* renamed from: d  reason: collision with root package name */
    private g7.c f14725d = g7.c.M();

    /* renamed from: e  reason: collision with root package name */
    private boolean f14726e = false;

    /* renamed from: f  reason: collision with root package name */
    private boolean f14727f = false;

    /* renamed from: h  reason: collision with root package name */
    private g7.b f14729h = null;

    /* renamed from: i  reason: collision with root package name */
    private g7.b f14730i = new g7.b();

    /* renamed from: j  reason: collision with root package name */
    private g7.b f14731j = new g7.b();

    /* renamed from: k  reason: collision with root package name */
    private ValueAnimator f14732k = null;

    /* renamed from: l  reason: collision with root package name */
    public Rect f14733l = new Rect();

    /* renamed from: m  reason: collision with root package name */
    private Rect f14734m = new Rect();

    /* renamed from: n  reason: collision with root package name */
    private float f14735n = 1.0f;

    /* renamed from: o  reason: collision with root package name */
    private float f14736o = 0.0f;

    /* renamed from: p  reason: collision with root package name */
    private float f14737p = 1.15f;

    /* renamed from: q  reason: collision with root package name */
    private float f14738q = 1.1f;

    /* renamed from: r  reason: collision with root package name */
    private boolean f14739r = false;

    /* renamed from: t  reason: collision with root package name */
    private float f14741t = 30.0f;

    /* renamed from: u  reason: collision with root package name */
    private int f14742u = -1;

    /* renamed from: v  reason: collision with root package name */
    private g7.b f14743v = new g7.b();

    /* renamed from: w  reason: collision with root package name */
    private final float[] f14744w = new float[2];

    /* renamed from: x  reason: collision with root package name */
    private final float[] f14745x = new float[2];

    /* renamed from: y  reason: collision with root package name */
    private c f14746y = new c(this, null);

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: VisibleStageState.java */
    /* loaded from: classes2.dex */
    public class a implements ValueAnimator.AnimatorUpdateListener {
        a() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            n.this.Z((g7.b) valueAnimator.getAnimatedValue());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: VisibleStageState.java */
    /* loaded from: classes2.dex */
    public class b implements Runnable {

        /* compiled from: VisibleStageState.java */
        /* loaded from: classes2.dex */
        class a extends i.b {
            a() {
            }

            @Override // l7.i.b, java.lang.Runnable
            public void run() {
                g7.c o10 = n.this.o(g7.c.I());
                n.this.j(o10, false);
                o10.N();
            }
        }

        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            n.this.getEventBus().p(new e0());
            l7.i.k(new a());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: VisibleStageState.java */
    /* loaded from: classes2.dex */
    public class c implements Animator.AnimatorListener {

        /* renamed from: a  reason: collision with root package name */
        boolean f14750a;

        /* renamed from: b  reason: collision with root package name */
        float f14751b;

        /* renamed from: c  reason: collision with root package name */
        float[] f14752c;

        /* renamed from: d  reason: collision with root package name */
        float[] f14753d;

        /* synthetic */ c(n nVar, a aVar) {
            this();
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f14750a = true;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (!this.f14750a) {
                n.this.Y(this.f14751b, this.f14752c, this.f14753d);
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            this.f14750a = false;
        }

        private c() {
            this.f14750a = false;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }
    }

    private float D() {
        com.cv.lufick.editor.docscannereditor.ext.internal.cmp.cmpenum.staticenum.a aVar = this.f14728g;
        if (aVar != com.cv.lufick.editor.docscannereditor.ext.internal.cmp.cmpenum.staticenum.a.f14100c && aVar != com.cv.lufick.editor.docscannereditor.ext.internal.cmp.cmpenum.staticenum.a.f14101d) {
            if (aVar == com.cv.lufick.editor.docscannereditor.ext.internal.cmp.cmpenum.staticenum.a.f14102e) {
                return this.f14738q;
            }
            return 1.0f;
        }
        return this.f14737p;
    }

    private Rect I() {
        this.f14734m.set(this.f14733l);
        int i10 = this.f14742u;
        if (i10 > 0) {
            this.f14734m.bottom = Math.min(this.f14733l.bottom, i10);
        }
        this.f14734m.offsetTo(0, 0);
        return this.f14734m;
    }

    public static Rect l(float f10, float f11, float f12, float f13) {
        Rect b10 = f7.b.b();
        g7.c m10 = m(f10, f11, f12, f13);
        m10.round(b10);
        m10.N();
        return b10;
    }

    private static g7.c m(float f10, float f11, float f12, float f13) {
        float f14;
        float f15 = f12 / f10;
        float f16 = f13 / f11;
        if (f15 != Double.POSITIVE_INFINITY || f16 != Double.POSITIVE_INFINITY) {
            if (f15 <= f16) {
                f11 = (f11 * f12) / f10;
                f10 = f12;
            } else {
                f10 = (f10 * f13) / f11;
                f11 = f13;
            }
        }
        float f17 = 0.0f;
        if (f10 == f12) {
            f14 = (f13 - f11) / 2.0f;
        } else if (f11 == f13) {
            f17 = (f12 - f10) / 2.0f;
            f14 = 0.0f;
        } else {
            f17 = (f12 - f10) / 2.0f;
            f14 = (f13 - f11) / 2.0f;
        }
        return g7.c.J(f17, f14, f10 + f17, f11 + f14);
    }

    public Rect A() {
        return this.f14723b;
    }

    public g7.c B() {
        return this.f14724c;
    }

    public float C() {
        return this.f14735n;
    }

    public int E() {
        return this.f14742u;
    }

    public g7.b F() {
        if (this.f14729h == null) {
            this.f14729h = new g7.b();
            R(this.f14740s);
        }
        return this.f14729h;
    }

    public HashSet<com.cv.lufick.editor.docscannereditor.ext.internal.cmp.componentview.b> G() {
        return this.f14722a;
    }

    public g7.c H(g7.b bVar, g7.c cVar) {
        return ((e) getStateModel(e.class)).j(cVar, bVar);
    }

    public void J() {
        if (!this.f14727f) {
            this.f14727f = true;
        }
    }

    public boolean K() {
        return this.f14739r;
    }

    protected void L(l lVar) {
        boolean z10;
        if (lVar.B() && this.f14733l.width() > 0 && this.f14733l.height() > 0) {
            if (lVar.C() == FileMimeType.PNG) {
                z10 = true;
            } else {
                z10 = false;
            }
            this.f14739r = z10;
            Rect l10 = l(lVar.o(), lVar.l(), this.f14733l.width(), this.f14733l.height());
            this.f14723b = l10;
            this.f14724c.set(l10);
            new Thread(new b()).start();
        }
    }

    public boolean M() {
        return this.f14726e;
    }

    public boolean N() {
        return this.f14726e;
    }

    public void P() {
        getEventBus().m(new j0());
    }

    public void Q() {
        getEventBus().m(new k0());
    }

    protected void R(e eVar) {
        g7.c h10 = eVar.h(g7.c.I());
        i(h10, D(), false);
        h10.N();
    }

    public void S(com.cv.lufick.editor.docscannereditor.ext.internal.cmp.cmpenum.staticenum.a aVar) {
        this.f14728g = aVar;
        getEventBus().p(new d0());
    }

    public void U(float f10) {
        float f11 = this.f14736o;
        float f12 = this.f14741t;
        this.f14736o = ((f11 * (f12 - 1.0f)) + f10) / f12;
    }

    public n W(int i10, int i11, int i12, int i13) {
        this.f14733l.set(i10, i11, i12 + i10, i13 + i11);
        getEventBus().p(new h0());
        return this;
    }

    public void X(int i10) {
        this.f14742u = i10;
        getEventBus().p(new i0());
    }

    public void Y(float f10, float[] fArr, float[] fArr2) {
        ValueAnimator valueAnimator = this.f14732k;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.f14735n = f10;
        this.f14729h.l(f10, this.f14740s.B(), this.f14740s.D(), fArr, fArr2);
        getEventBus().p(new l0());
    }

    public void Z(g7.b bVar) {
        this.f14729h = bVar;
        getEventBus().p(new l0());
    }

    public void a(int i10, int i11, float f10, float[] fArr, float[] fArr2) {
        ValueAnimator valueAnimator = this.f14732k;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.f14730i.set(this.f14729h);
        this.f14731j.reset();
        this.f14731j.l(f10, this.f14740s.B(), this.f14740s.D(), fArr, fArr2);
        ValueAnimator valueAnimator2 = this.f14732k;
        if (valueAnimator2 == null) {
            ValueAnimator ofObject = ValueAnimator.ofObject(g7.b.f43720g, this.f14730i, this.f14731j);
            this.f14732k = ofObject;
            ofObject.addUpdateListener(new a());
            this.f14732k.addListener(this.f14746y);
        } else {
            valueAnimator2.setObjectValues(this.f14730i, this.f14731j);
        }
        c cVar = this.f14746y;
        cVar.f14750a = false;
        cVar.f14751b = f10;
        cVar.f14752c = fArr;
        cVar.f14753d = fArr2;
        this.f14732k.setStartDelay(i10);
        this.f14732k.setDuration(i11);
        this.f14732k.start();
    }

    public void b0() {
        getEventBus().p(new m0());
    }

    public void callPreviewDirty() {
        getEventBus().p(new g0());
    }

    public void e() {
        this.f14726e = true;
        getEventBus().p(new f0());
    }

    public void g(com.cv.lufick.editor.docscannereditor.ext.internal.cmp.componentview.b bVar) {
        this.f14722a.remove(bVar);
    }

    public void h(com.cv.lufick.editor.docscannereditor.ext.internal.cmp.componentview.b bVar) {
        this.f14722a.add(bVar);
    }

    public void i(g7.c cVar, float f10, boolean z10) {
        this.f14743v.reset();
        this.f14743v.setRotate(this.f14740s.B());
        Rect I = I();
        float max = Math.max(Math.min(I.width() / (cVar.width() * f10), I.height() / (cVar.height() * f10)), 0.1f);
        this.f14744w[0] = cVar.centerX();
        this.f14744w[1] = cVar.centerY();
        this.f14745x[0] = I.centerX();
        this.f14745x[1] = I.centerY();
        if (z10) {
            a(IronSourceConstants.REWARDED_VIDEO_DAILY_CAPPED, 200, max, this.f14744w, this.f14745x);
        } else {
            Y(max, this.f14744w, this.f14745x);
        }
    }

    public void j(g7.c cVar, boolean z10) {
        i(cVar, D(), z10);
    }

    public g7.c o(g7.c cVar) {
        return ((e) getStateModel(e.class)).h(cVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler.c
    public void onBind(com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler.b bVar) {
        super.onBind(bVar);
        this.f14740s = (e) bVar.e(e.class);
    }

    @to.l(sticky = true, threadMode = ThreadMode.MAIN)
    public void onMassageEvent(o0.f fVar) {
        R((e) getStateModel(e.class));
    }

    @to.l(sticky = true, threadMode = ThreadMode.MAIN)
    public void onToolChange(y yVar) {
        Class<?> cls = yVar.f53439a.e().getClass();
        if (m7.m.class.isAssignableFrom(cls)) {
            S(com.cv.lufick.editor.docscannereditor.ext.internal.cmp.cmpenum.staticenum.a.f14108k);
        } else if (m7.e.class.isAssignableFrom(cls)) {
            S(com.cv.lufick.editor.docscannereditor.ext.internal.cmp.cmpenum.staticenum.a.f14100c);
        } else if (m7.g.class.isAssignableFrom(cls)) {
            S(com.cv.lufick.editor.docscannereditor.ext.internal.cmp.cmpenum.staticenum.a.f14101d);
        } else if (BlurComponent.class.isAssignableFrom(cls)) {
            S(com.cv.lufick.editor.docscannereditor.ext.internal.cmp.cmpenum.staticenum.a.f14107j);
        } else if (m7.b.class.isAssignableFrom(cls)) {
            S(com.cv.lufick.editor.docscannereditor.ext.internal.cmp.cmpenum.staticenum.a.f14103f);
        } else if (m7.i.class.isAssignableFrom(cls)) {
            S(com.cv.lufick.editor.docscannereditor.ext.internal.cmp.cmpenum.staticenum.a.f14104g);
        } else if (m7.j.class.isAssignableFrom(cls)) {
            S(com.cv.lufick.editor.docscannereditor.ext.internal.cmp.cmpenum.staticenum.a.f14105h);
        } else if (m7.l.class.isAssignableFrom(cls)) {
            S(com.cv.lufick.editor.docscannereditor.ext.internal.cmp.cmpenum.staticenum.a.f14106i);
        } else if (m7.d.class.isAssignableFrom(cls)) {
            S(com.cv.lufick.editor.docscannereditor.ext.internal.cmp.cmpenum.staticenum.a.f14109l);
        } else if (o.class.isAssignableFrom(cls) || p.class.isAssignableFrom(cls)) {
            S(com.cv.lufick.editor.docscannereditor.ext.internal.cmp.cmpenum.staticenum.a.f14110m);
        }
    }

    public float p() {
        return this.f14737p;
    }

    public com.cv.lufick.editor.docscannereditor.ext.internal.cmp.cmpenum.staticenum.a z() {
        return this.f14728g;
    }

    @to.l(sticky = true, threadMode = ThreadMode.MAIN)
    public void onMassageEvent(o0.d dVar) {
        R((e) getStateModel(e.class));
    }

    @to.l(sticky = true)
    public void onMassageEvent(q qVar) {
        L((l) getStateModel(l.class));
    }

    @to.l(sticky = true)
    public void onMassageEvent(h0 h0Var) {
        L((l) getStateModel(l.class));
    }

    public void O() {
    }
}
