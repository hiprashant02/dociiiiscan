package com.google.android.material.floatingactionbutton;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.FloatEvaluator;
import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.animation.TypeEvaluator;
import android.animation.ValueAnimator;
import android.content.res.ColorStateList;
import android.graphics.Matrix;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.os.Build;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.core.view.g1;
import com.google.android.material.R$attr;
import com.google.android.material.R$integer;
import java.util.ArrayList;
import java.util.Iterator;
import kb.n;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: FloatingActionButtonImpl.java */
/* loaded from: classes3.dex */
public class b {
    static final TimeInterpolator D = ta.a.f52953c;
    private static final int E = R$attr.motionDurationLong2;
    private static final int F = R$attr.motionEasingEmphasizedInterpolator;
    private static final int G = R$attr.motionDurationMedium1;
    private static final int H = R$attr.motionEasingEmphasizedAccelerateInterpolator;
    static final int[] I = {16842919, 16842910};
    static final int[] J = {16843623, 16842908, 16842910};
    static final int[] K = {16842908, 16842910};
    static final int[] L = {16843623, 16842910};
    static final int[] M = {16842910};
    static final int[] N = new int[0];
    private ViewTreeObserver.OnPreDrawListener C;

    /* renamed from: a  reason: collision with root package name */
    kb.k f17333a;

    /* renamed from: b  reason: collision with root package name */
    kb.g f17334b;

    /* renamed from: c  reason: collision with root package name */
    Drawable f17335c;

    /* renamed from: d  reason: collision with root package name */
    com.google.android.material.floatingactionbutton.a f17336d;

    /* renamed from: e  reason: collision with root package name */
    Drawable f17337e;

    /* renamed from: f  reason: collision with root package name */
    boolean f17338f;

    /* renamed from: h  reason: collision with root package name */
    float f17340h;

    /* renamed from: i  reason: collision with root package name */
    float f17341i;

    /* renamed from: j  reason: collision with root package name */
    float f17342j;

    /* renamed from: k  reason: collision with root package name */
    int f17343k;

    /* renamed from: l  reason: collision with root package name */
    private final com.google.android.material.internal.m f17344l;

    /* renamed from: m  reason: collision with root package name */
    private Animator f17345m;

    /* renamed from: n  reason: collision with root package name */
    private ta.h f17346n;

    /* renamed from: o  reason: collision with root package name */
    private ta.h f17347o;

    /* renamed from: p  reason: collision with root package name */
    private float f17348p;

    /* renamed from: r  reason: collision with root package name */
    private int f17350r;

    /* renamed from: t  reason: collision with root package name */
    private ArrayList<Animator.AnimatorListener> f17352t;

    /* renamed from: u  reason: collision with root package name */
    private ArrayList<Animator.AnimatorListener> f17353u;

    /* renamed from: v  reason: collision with root package name */
    private ArrayList<j> f17354v;

    /* renamed from: w  reason: collision with root package name */
    final FloatingActionButton f17355w;

    /* renamed from: x  reason: collision with root package name */
    final jb.b f17356x;

    /* renamed from: g  reason: collision with root package name */
    boolean f17339g = true;

    /* renamed from: q  reason: collision with root package name */
    private float f17349q = 1.0f;

    /* renamed from: s  reason: collision with root package name */
    private int f17351s = 0;

    /* renamed from: y  reason: collision with root package name */
    private final Rect f17357y = new Rect();

    /* renamed from: z  reason: collision with root package name */
    private final RectF f17358z = new RectF();
    private final RectF A = new RectF();
    private final Matrix B = new Matrix();

    /* compiled from: FloatingActionButtonImpl.java */
    /* loaded from: classes3.dex */
    class a extends AnimatorListenerAdapter {

        /* renamed from: a  reason: collision with root package name */
        private boolean f17359a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ boolean f17360b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ k f17361c;

        a(boolean z10, k kVar) {
            this.f17360b = z10;
            this.f17361c = kVar;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f17359a = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            int i10;
            b.this.f17351s = 0;
            b.this.f17345m = null;
            if (!this.f17359a) {
                FloatingActionButton floatingActionButton = b.this.f17355w;
                boolean z10 = this.f17360b;
                if (z10) {
                    i10 = 8;
                } else {
                    i10 = 4;
                }
                floatingActionButton.a(i10, z10);
                k kVar = this.f17361c;
                if (kVar != null) {
                    kVar.b();
                }
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            b.this.f17355w.a(0, this.f17360b);
            b.this.f17351s = 1;
            b.this.f17345m = animator;
            this.f17359a = false;
        }
    }

    /* compiled from: FloatingActionButtonImpl.java */
    /* renamed from: com.google.android.material.floatingactionbutton.b$b  reason: collision with other inner class name */
    /* loaded from: classes3.dex */
    class C0332b extends AnimatorListenerAdapter {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ boolean f17363a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ k f17364b;

        C0332b(boolean z10, k kVar) {
            this.f17363a = z10;
            this.f17364b = kVar;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            b.this.f17351s = 0;
            b.this.f17345m = null;
            k kVar = this.f17364b;
            if (kVar != null) {
                kVar.a();
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            b.this.f17355w.a(0, this.f17363a);
            b.this.f17351s = 2;
            b.this.f17345m = animator;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: FloatingActionButtonImpl.java */
    /* loaded from: classes3.dex */
    public class c extends ta.g {
        c() {
        }

        @Override // android.animation.TypeEvaluator
        /* renamed from: a */
        public Matrix evaluate(float f10, Matrix matrix, Matrix matrix2) {
            b.this.f17349q = f10;
            return super.a(f10, matrix, matrix2);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: FloatingActionButtonImpl.java */
    /* loaded from: classes3.dex */
    public class d implements ValueAnimator.AnimatorUpdateListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ float f17367a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ float f17368b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ float f17369c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ float f17370d;

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ float f17371e;

        /* renamed from: f  reason: collision with root package name */
        final /* synthetic */ float f17372f;

        /* renamed from: g  reason: collision with root package name */
        final /* synthetic */ float f17373g;

        /* renamed from: h  reason: collision with root package name */
        final /* synthetic */ Matrix f17374h;

        d(float f10, float f11, float f12, float f13, float f14, float f15, float f16, Matrix matrix) {
            this.f17367a = f10;
            this.f17368b = f11;
            this.f17369c = f12;
            this.f17370d = f13;
            this.f17371e = f14;
            this.f17372f = f15;
            this.f17373g = f16;
            this.f17374h = matrix;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            b.this.f17355w.setAlpha(ta.a.b(this.f17367a, this.f17368b, 0.0f, 0.2f, floatValue));
            b.this.f17355w.setScaleX(ta.a.a(this.f17369c, this.f17370d, floatValue));
            b.this.f17355w.setScaleY(ta.a.a(this.f17371e, this.f17370d, floatValue));
            b.this.f17349q = ta.a.a(this.f17372f, this.f17373g, floatValue);
            b.this.h(ta.a.a(this.f17372f, this.f17373g, floatValue), this.f17374h);
            b.this.f17355w.setImageMatrix(this.f17374h);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: FloatingActionButtonImpl.java */
    /* loaded from: classes3.dex */
    public class e implements TypeEvaluator<Float> {

        /* renamed from: a  reason: collision with root package name */
        FloatEvaluator f17376a = new FloatEvaluator();

        e() {
        }

        @Override // android.animation.TypeEvaluator
        /* renamed from: a */
        public Float evaluate(float f10, Float f11, Float f12) {
            float floatValue = this.f17376a.evaluate(f10, (Number) f11, (Number) f12).floatValue();
            if (floatValue < 0.1f) {
                floatValue = 0.0f;
            }
            return Float.valueOf(floatValue);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: FloatingActionButtonImpl.java */
    /* loaded from: classes3.dex */
    public class f implements ViewTreeObserver.OnPreDrawListener {
        f() {
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            b.this.G();
            return true;
        }
    }

    /* compiled from: FloatingActionButtonImpl.java */
    /* loaded from: classes3.dex */
    private class g extends m {
        g() {
            super(b.this, null);
        }

        @Override // com.google.android.material.floatingactionbutton.b.m
        protected float a() {
            return 0.0f;
        }
    }

    /* compiled from: FloatingActionButtonImpl.java */
    /* loaded from: classes3.dex */
    private class h extends m {
        h() {
            super(b.this, null);
        }

        @Override // com.google.android.material.floatingactionbutton.b.m
        protected float a() {
            b bVar = b.this;
            return bVar.f17340h + bVar.f17341i;
        }
    }

    /* compiled from: FloatingActionButtonImpl.java */
    /* loaded from: classes3.dex */
    private class i extends m {
        i() {
            super(b.this, null);
        }

        @Override // com.google.android.material.floatingactionbutton.b.m
        protected float a() {
            b bVar = b.this;
            return bVar.f17340h + bVar.f17342j;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: FloatingActionButtonImpl.java */
    /* loaded from: classes3.dex */
    public interface j {
        void a();

        void b();
    }

    /* compiled from: FloatingActionButtonImpl.java */
    /* loaded from: classes3.dex */
    interface k {
        void a();

        void b();
    }

    /* compiled from: FloatingActionButtonImpl.java */
    /* loaded from: classes3.dex */
    private class l extends m {
        l() {
            super(b.this, null);
        }

        @Override // com.google.android.material.floatingactionbutton.b.m
        protected float a() {
            return b.this.f17340h;
        }
    }

    /* compiled from: FloatingActionButtonImpl.java */
    /* loaded from: classes3.dex */
    private abstract class m extends AnimatorListenerAdapter implements ValueAnimator.AnimatorUpdateListener {

        /* renamed from: a  reason: collision with root package name */
        private boolean f17383a;

        /* renamed from: b  reason: collision with root package name */
        private float f17384b;

        /* renamed from: c  reason: collision with root package name */
        private float f17385c;

        private m() {
        }

        protected abstract float a();

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            b.this.f0((int) this.f17385c);
            this.f17383a = false;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            float w10;
            if (!this.f17383a) {
                kb.g gVar = b.this.f17334b;
                if (gVar == null) {
                    w10 = 0.0f;
                } else {
                    w10 = gVar.w();
                }
                this.f17384b = w10;
                this.f17385c = a();
                this.f17383a = true;
            }
            b bVar = b.this;
            float f10 = this.f17384b;
            bVar.f0((int) (f10 + ((this.f17385c - f10) * valueAnimator.getAnimatedFraction())));
        }

        /* synthetic */ m(b bVar, a aVar) {
            this();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public b(FloatingActionButton floatingActionButton, jb.b bVar) {
        this.f17355w = floatingActionButton;
        this.f17356x = bVar;
        com.google.android.material.internal.m mVar = new com.google.android.material.internal.m();
        this.f17344l = mVar;
        mVar.a(I, k(new i()));
        mVar.a(J, k(new h()));
        mVar.a(K, k(new h()));
        mVar.a(L, k(new h()));
        mVar.a(M, k(new l()));
        mVar.a(N, k(new g()));
        this.f17348p = floatingActionButton.getRotation();
    }

    private boolean Z() {
        if (g1.T(this.f17355w) && !this.f17355w.isInEditMode()) {
            return true;
        }
        return false;
    }

    private void g0(ObjectAnimator objectAnimator) {
        if (Build.VERSION.SDK_INT != 26) {
            return;
        }
        objectAnimator.setEvaluator(new e());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h(float f10, Matrix matrix) {
        matrix.reset();
        Drawable drawable = this.f17355w.getDrawable();
        if (drawable != null && this.f17350r != 0) {
            RectF rectF = this.f17358z;
            RectF rectF2 = this.A;
            rectF.set(0.0f, 0.0f, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
            int i10 = this.f17350r;
            rectF2.set(0.0f, 0.0f, i10, i10);
            matrix.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.CENTER);
            int i11 = this.f17350r;
            matrix.postScale(f10, f10, i11 / 2.0f, i11 / 2.0f);
        }
    }

    private AnimatorSet i(ta.h hVar, float f10, float f11, float f12) {
        ArrayList arrayList = new ArrayList();
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this.f17355w, View.ALPHA, f10);
        hVar.e("opacity").a(ofFloat);
        arrayList.add(ofFloat);
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this.f17355w, View.SCALE_X, f11);
        hVar.e("scale").a(ofFloat2);
        g0(ofFloat2);
        arrayList.add(ofFloat2);
        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(this.f17355w, View.SCALE_Y, f11);
        hVar.e("scale").a(ofFloat3);
        g0(ofFloat3);
        arrayList.add(ofFloat3);
        h(f12, this.B);
        ObjectAnimator ofObject = ObjectAnimator.ofObject(this.f17355w, new ta.f(), new c(), new Matrix(this.B));
        hVar.e("iconScale").a(ofObject);
        arrayList.add(ofObject);
        AnimatorSet animatorSet = new AnimatorSet();
        ta.b.a(animatorSet, arrayList);
        return animatorSet;
    }

    private AnimatorSet j(float f10, float f11, float f12, int i10, int i11) {
        AnimatorSet animatorSet = new AnimatorSet();
        ArrayList arrayList = new ArrayList();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.addUpdateListener(new d(this.f17355w.getAlpha(), f10, this.f17355w.getScaleX(), f11, this.f17355w.getScaleY(), this.f17349q, f12, new Matrix(this.B)));
        arrayList.add(ofFloat);
        ta.b.a(animatorSet, arrayList);
        animatorSet.setDuration(gb.a.f(this.f17355w.getContext(), i10, this.f17355w.getContext().getResources().getInteger(R$integer.material_motion_duration_long_1)));
        animatorSet.setInterpolator(gb.a.g(this.f17355w.getContext(), i11, ta.a.f52952b));
        return animatorSet;
    }

    private ValueAnimator k(m mVar) {
        ValueAnimator valueAnimator = new ValueAnimator();
        valueAnimator.setInterpolator(D);
        valueAnimator.setDuration(100L);
        valueAnimator.addListener(mVar);
        valueAnimator.addUpdateListener(mVar);
        valueAnimator.setFloatValues(0.0f, 1.0f);
        return valueAnimator;
    }

    private ViewTreeObserver.OnPreDrawListener q() {
        if (this.C == null) {
            this.C = new f();
        }
        return this.C;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void A() {
        kb.g gVar = this.f17334b;
        if (gVar != null) {
            kb.h.f(this.f17355w, gVar);
        }
        if (J()) {
            this.f17355w.getViewTreeObserver().addOnPreDrawListener(q());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void B() {
        throw null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void C() {
        ViewTreeObserver viewTreeObserver = this.f17355w.getViewTreeObserver();
        ViewTreeObserver.OnPreDrawListener onPreDrawListener = this.C;
        if (onPreDrawListener != null) {
            viewTreeObserver.removeOnPreDrawListener(onPreDrawListener);
            this.C = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void D(int[] iArr) {
        throw null;
    }

    void E(float f10, float f11, float f12) {
        throw null;
    }

    void F(Rect rect) {
        androidx.core.util.i.h(this.f17337e, "Didn't initialize content background");
        if (Y()) {
            this.f17356x.c(new InsetDrawable(this.f17337e, rect.left, rect.top, rect.right, rect.bottom));
            return;
        }
        this.f17356x.c(this.f17337e);
    }

    void G() {
        float rotation = this.f17355w.getRotation();
        if (this.f17348p != rotation) {
            this.f17348p = rotation;
            c0();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void H() {
        ArrayList<j> arrayList = this.f17354v;
        if (arrayList != null) {
            Iterator<j> it2 = arrayList.iterator();
            while (it2.hasNext()) {
                it2.next().b();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void I() {
        ArrayList<j> arrayList = this.f17354v;
        if (arrayList != null) {
            Iterator<j> it2 = arrayList.iterator();
            while (it2.hasNext()) {
                it2.next().a();
            }
        }
    }

    boolean J() {
        throw null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void K(ColorStateList colorStateList) {
        kb.g gVar = this.f17334b;
        if (gVar != null) {
            gVar.setTintList(colorStateList);
        }
        com.google.android.material.floatingactionbutton.a aVar = this.f17336d;
        if (aVar != null) {
            aVar.c(colorStateList);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void L(PorterDuff.Mode mode) {
        kb.g gVar = this.f17334b;
        if (gVar != null) {
            gVar.setTintMode(mode);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void M(float f10) {
        if (this.f17340h != f10) {
            this.f17340h = f10;
            E(f10, this.f17341i, this.f17342j);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void N(boolean z10) {
        this.f17338f = z10;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void O(ta.h hVar) {
        this.f17347o = hVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void P(float f10) {
        if (this.f17341i != f10) {
            this.f17341i = f10;
            E(this.f17340h, f10, this.f17342j);
        }
    }

    final void Q(float f10) {
        this.f17349q = f10;
        Matrix matrix = this.B;
        h(f10, matrix);
        this.f17355w.setImageMatrix(matrix);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void R(int i10) {
        if (this.f17350r != i10) {
            this.f17350r = i10;
            d0();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void S(int i10) {
        this.f17343k = i10;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void T(float f10) {
        if (this.f17342j != f10) {
            this.f17342j = f10;
            E(this.f17340h, this.f17341i, f10);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void U(ColorStateList colorStateList) {
        Drawable drawable = this.f17335c;
        if (drawable != null) {
            androidx.core.graphics.drawable.a.o(drawable, ib.b.d(colorStateList));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void V(boolean z10) {
        this.f17339g = z10;
        e0();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void W(kb.k kVar) {
        this.f17333a = kVar;
        kb.g gVar = this.f17334b;
        if (gVar != null) {
            gVar.setShapeAppearanceModel(kVar);
        }
        Drawable drawable = this.f17335c;
        if (drawable instanceof n) {
            ((n) drawable).setShapeAppearanceModel(kVar);
        }
        com.google.android.material.floatingactionbutton.a aVar = this.f17336d;
        if (aVar != null) {
            aVar.f(kVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void X(ta.h hVar) {
        this.f17346n = hVar;
    }

    boolean Y() {
        throw null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final boolean a0() {
        if (this.f17338f && this.f17355w.getSizeDimension() < this.f17343k) {
            return false;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void b0(k kVar, boolean z10) {
        boolean z11;
        AnimatorSet j10;
        float f10;
        float f11;
        if (y()) {
            return;
        }
        Animator animator = this.f17345m;
        if (animator != null) {
            animator.cancel();
        }
        if (this.f17346n == null) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (Z()) {
            if (this.f17355w.getVisibility() != 0) {
                float f12 = 0.0f;
                this.f17355w.setAlpha(0.0f);
                FloatingActionButton floatingActionButton = this.f17355w;
                if (z11) {
                    f10 = 0.4f;
                } else {
                    f10 = 0.0f;
                }
                floatingActionButton.setScaleY(f10);
                FloatingActionButton floatingActionButton2 = this.f17355w;
                if (z11) {
                    f11 = 0.4f;
                } else {
                    f11 = 0.0f;
                }
                floatingActionButton2.setScaleX(f11);
                if (z11) {
                    f12 = 0.4f;
                }
                Q(f12);
            }
            ta.h hVar = this.f17346n;
            if (hVar != null) {
                j10 = i(hVar, 1.0f, 1.0f, 1.0f);
            } else {
                j10 = j(1.0f, 1.0f, 1.0f, E, F);
            }
            j10.addListener(new C0332b(z10, kVar));
            ArrayList<Animator.AnimatorListener> arrayList = this.f17352t;
            if (arrayList != null) {
                Iterator<Animator.AnimatorListener> it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    j10.addListener(it2.next());
                }
            }
            j10.start();
            return;
        }
        this.f17355w.a(0, z10);
        this.f17355w.setAlpha(1.0f);
        this.f17355w.setScaleY(1.0f);
        this.f17355w.setScaleX(1.0f);
        Q(1.0f);
        if (kVar != null) {
            kVar.a();
        }
    }

    void c0() {
        throw null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void d0() {
        Q(this.f17349q);
    }

    public void e(Animator.AnimatorListener animatorListener) {
        if (this.f17353u == null) {
            this.f17353u = new ArrayList<>();
        }
        this.f17353u.add(animatorListener);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void e0() {
        Rect rect = this.f17357y;
        r(rect);
        F(rect);
        this.f17356x.a(rect.left, rect.top, rect.right, rect.bottom);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void f(Animator.AnimatorListener animatorListener) {
        if (this.f17352t == null) {
            this.f17352t = new ArrayList<>();
        }
        this.f17352t.add(animatorListener);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void f0(float f10) {
        kb.g gVar = this.f17334b;
        if (gVar != null) {
            gVar.a0(f10);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void g(j jVar) {
        if (this.f17354v == null) {
            this.f17354v = new ArrayList<>();
        }
        this.f17354v.add(jVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final Drawable l() {
        return this.f17337e;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public float m() {
        throw null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean n() {
        return this.f17338f;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final ta.h o() {
        return this.f17347o;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public float p() {
        return this.f17341i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void r(Rect rect) {
        int i10;
        float f10;
        if (this.f17338f) {
            i10 = (this.f17343k - this.f17355w.getSizeDimension()) / 2;
        } else {
            i10 = 0;
        }
        if (this.f17339g) {
            f10 = m() + this.f17342j;
        } else {
            f10 = 0.0f;
        }
        int max = Math.max(i10, (int) Math.ceil(f10));
        int max2 = Math.max(i10, (int) Math.ceil(f10 * 1.5f));
        rect.set(max, max2, max, max2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public float s() {
        return this.f17342j;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final kb.k t() {
        return this.f17333a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final ta.h u() {
        return this.f17346n;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void v(k kVar, boolean z10) {
        int i10;
        AnimatorSet j10;
        if (x()) {
            return;
        }
        Animator animator = this.f17345m;
        if (animator != null) {
            animator.cancel();
        }
        if (Z()) {
            ta.h hVar = this.f17347o;
            if (hVar != null) {
                j10 = i(hVar, 0.0f, 0.0f, 0.0f);
            } else {
                j10 = j(0.0f, 0.4f, 0.4f, G, H);
            }
            j10.addListener(new a(z10, kVar));
            ArrayList<Animator.AnimatorListener> arrayList = this.f17353u;
            if (arrayList != null) {
                Iterator<Animator.AnimatorListener> it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    j10.addListener(it2.next());
                }
            }
            j10.start();
            return;
        }
        FloatingActionButton floatingActionButton = this.f17355w;
        if (z10) {
            i10 = 8;
        } else {
            i10 = 4;
        }
        floatingActionButton.a(i10, z10);
        if (kVar != null) {
            kVar.b();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void w(ColorStateList colorStateList, PorterDuff.Mode mode, ColorStateList colorStateList2, int i10) {
        throw null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean x() {
        if (this.f17355w.getVisibility() == 0) {
            if (this.f17351s != 1) {
                return false;
            }
            return true;
        } else if (this.f17351s == 2) {
            return false;
        } else {
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean y() {
        if (this.f17355w.getVisibility() != 0) {
            if (this.f17351s != 2) {
                return false;
            }
            return true;
        } else if (this.f17351s == 1) {
            return false;
        } else {
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void z() {
        throw null;
    }
}
