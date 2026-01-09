package com.xw.repo;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Property;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import android.view.ViewPropertyAnimator;
import android.view.Window;
import android.view.WindowManager;
import android.view.animation.LinearInterpolator;
import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;
import com.xw.repo.bubbleseekbar.R$color;
import com.xw.repo.bubbleseekbar.R$styleable;
import java.math.BigDecimal;
/* loaded from: classes5.dex */
public class BubbleSeekBar extends View {
    private long A;
    private boolean B;
    private long C;
    private boolean D;
    private boolean E;
    private int F;
    private int G;
    private int H;
    private float I;
    private float J;
    private float K;
    private float L;
    private float M;
    private boolean N;
    private int O;
    private boolean P;
    private SparseArray<String> Q;
    private float R;
    private boolean S;
    private k T;
    private float U;
    private float V;
    private Paint W;

    /* renamed from: a  reason: collision with root package name */
    private float f41109a;

    /* renamed from: a0  reason: collision with root package name */
    private Rect f41110a0;

    /* renamed from: b  reason: collision with root package name */
    private float f41111b;

    /* renamed from: b0  reason: collision with root package name */
    private WindowManager f41112b0;

    /* renamed from: c  reason: collision with root package name */
    private float f41113c;

    /* renamed from: c0  reason: collision with root package name */
    private i f41114c0;

    /* renamed from: d  reason: collision with root package name */
    private boolean f41115d;

    /* renamed from: d0  reason: collision with root package name */
    private int f41116d0;

    /* renamed from: e  reason: collision with root package name */
    private int f41117e;

    /* renamed from: e0  reason: collision with root package name */
    private float f41118e0;

    /* renamed from: f  reason: collision with root package name */
    private int f41119f;

    /* renamed from: f0  reason: collision with root package name */
    private float f41120f0;

    /* renamed from: g  reason: collision with root package name */
    private int f41121g;

    /* renamed from: g0  reason: collision with root package name */
    private float f41122g0;

    /* renamed from: h  reason: collision with root package name */
    private int f41123h;

    /* renamed from: h0  reason: collision with root package name */
    private WindowManager.LayoutParams f41124h0;

    /* renamed from: i  reason: collision with root package name */
    private int f41125i;

    /* renamed from: i0  reason: collision with root package name */
    private int[] f41126i0;

    /* renamed from: j  reason: collision with root package name */
    private int f41127j;

    /* renamed from: j0  reason: collision with root package name */
    private boolean f41128j0;

    /* renamed from: k  reason: collision with root package name */
    private int f41129k;

    /* renamed from: k0  reason: collision with root package name */
    private float f41130k0;

    /* renamed from: l  reason: collision with root package name */
    private int f41131l;

    /* renamed from: l0  reason: collision with root package name */
    private com.xw.repo.a f41132l0;

    /* renamed from: m  reason: collision with root package name */
    private boolean f41133m;

    /* renamed from: m0  reason: collision with root package name */
    float f41134m0;

    /* renamed from: n  reason: collision with root package name */
    private boolean f41135n;

    /* renamed from: o  reason: collision with root package name */
    private boolean f41136o;

    /* renamed from: p  reason: collision with root package name */
    private int f41137p;

    /* renamed from: q  reason: collision with root package name */
    private int f41138q;

    /* renamed from: r  reason: collision with root package name */
    private int f41139r;

    /* renamed from: s  reason: collision with root package name */
    private int f41140s;

    /* renamed from: t  reason: collision with root package name */
    private boolean f41141t;

    /* renamed from: u  reason: collision with root package name */
    private int f41142u;

    /* renamed from: v  reason: collision with root package name */
    private int f41143v;

    /* renamed from: w  reason: collision with root package name */
    private boolean f41144w;

    /* renamed from: x  reason: collision with root package name */
    private boolean f41145x;

    /* renamed from: y  reason: collision with root package name */
    private boolean f41146y;

    /* renamed from: z  reason: collision with root package name */
    private boolean f41147z;

    /* loaded from: classes5.dex */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            BubbleSeekBar.this.requestLayout();
        }
    }

    /* loaded from: classes5.dex */
    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            BubbleSeekBar.this.f41128j0 = false;
            BubbleSeekBar.this.z();
        }
    }

    /* loaded from: classes5.dex */
    class c extends AnimatorListenerAdapter {
        c() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            BubbleSeekBar.this.N = false;
            BubbleSeekBar.this.invalidate();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            BubbleSeekBar.this.N = false;
            BubbleSeekBar.this.invalidate();
        }
    }

    /* loaded from: classes5.dex */
    class d implements Runnable {

        /* loaded from: classes5.dex */
        class a extends AnimatorListenerAdapter {
            a() {
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
                if (!BubbleSeekBar.this.B) {
                    BubbleSeekBar.this.H();
                }
                BubbleSeekBar.this.N = false;
                BubbleSeekBar.this.invalidate();
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                if (!BubbleSeekBar.this.B) {
                    BubbleSeekBar.this.H();
                }
                BubbleSeekBar.this.N = false;
                BubbleSeekBar.this.invalidate();
            }
        }

        d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            float f10;
            ViewPropertyAnimator animate = BubbleSeekBar.this.f41114c0.animate();
            if (BubbleSeekBar.this.B) {
                f10 = 1.0f;
            } else {
                f10 = 0.0f;
            }
            animate.alpha(f10).setDuration(BubbleSeekBar.this.A).setListener(new a()).start();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes5.dex */
    public class e implements ValueAnimator.AnimatorUpdateListener {
        e() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            String valueOf;
            BubbleSeekBar.this.K = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            BubbleSeekBar bubbleSeekBar = BubbleSeekBar.this;
            bubbleSeekBar.f41113c = bubbleSeekBar.C();
            if (BubbleSeekBar.this.D || BubbleSeekBar.this.f41114c0.getParent() == null) {
                BubbleSeekBar.this.N();
            } else {
                BubbleSeekBar bubbleSeekBar2 = BubbleSeekBar.this;
                bubbleSeekBar2.f41122g0 = bubbleSeekBar2.B();
                BubbleSeekBar.this.f41124h0.x = (int) (BubbleSeekBar.this.f41122g0 + 0.5f);
                BubbleSeekBar.this.f41112b0.updateViewLayout(BubbleSeekBar.this.f41114c0, BubbleSeekBar.this.f41124h0);
                i iVar = BubbleSeekBar.this.f41114c0;
                if (BubbleSeekBar.this.f41144w) {
                    valueOf = String.valueOf(BubbleSeekBar.this.getProgressFloat());
                } else {
                    valueOf = String.valueOf(BubbleSeekBar.this.getProgress());
                }
                iVar.a(valueOf);
            }
            BubbleSeekBar.this.invalidate();
            if (BubbleSeekBar.this.T != null) {
                k kVar = BubbleSeekBar.this.T;
                BubbleSeekBar bubbleSeekBar3 = BubbleSeekBar.this;
                kVar.a(bubbleSeekBar3, bubbleSeekBar3.getProgress(), BubbleSeekBar.this.getProgressFloat(), true);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes5.dex */
    public class f extends AnimatorListenerAdapter {
        f() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            if (!BubbleSeekBar.this.D && !BubbleSeekBar.this.B) {
                BubbleSeekBar.this.H();
            }
            BubbleSeekBar bubbleSeekBar = BubbleSeekBar.this;
            bubbleSeekBar.f41113c = bubbleSeekBar.C();
            BubbleSeekBar.this.N = false;
            BubbleSeekBar.this.f41128j0 = true;
            BubbleSeekBar.this.invalidate();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (!BubbleSeekBar.this.D && !BubbleSeekBar.this.B) {
                BubbleSeekBar.this.H();
            }
            BubbleSeekBar bubbleSeekBar = BubbleSeekBar.this;
            bubbleSeekBar.f41113c = bubbleSeekBar.C();
            BubbleSeekBar.this.N = false;
            BubbleSeekBar.this.f41128j0 = true;
            BubbleSeekBar.this.invalidate();
            if (BubbleSeekBar.this.T != null) {
                k kVar = BubbleSeekBar.this.T;
                BubbleSeekBar bubbleSeekBar2 = BubbleSeekBar.this;
                kVar.c(bubbleSeekBar2, bubbleSeekBar2.getProgress(), BubbleSeekBar.this.getProgressFloat(), true);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes5.dex */
    public class g extends AnimatorListenerAdapter {
        g() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            BubbleSeekBar.this.f41112b0.addView(BubbleSeekBar.this.f41114c0, BubbleSeekBar.this.f41124h0);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes5.dex */
    public class h implements Runnable {
        h() {
        }

        @Override // java.lang.Runnable
        public void run() {
            BubbleSeekBar.this.O();
            BubbleSeekBar.this.P = true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes5.dex */
    public class i extends View {

        /* renamed from: a  reason: collision with root package name */
        private Paint f41157a;

        /* renamed from: b  reason: collision with root package name */
        private Path f41158b;

        /* renamed from: c  reason: collision with root package name */
        private RectF f41159c;

        /* renamed from: d  reason: collision with root package name */
        private Rect f41160d;

        /* renamed from: e  reason: collision with root package name */
        private String f41161e;

        i(BubbleSeekBar bubbleSeekBar, Context context) {
            this(bubbleSeekBar, context, null);
        }

        void a(String str) {
            if (str != null && !this.f41161e.equals(str)) {
                this.f41161e = str;
                invalidate();
            }
        }

        @Override // android.view.View
        protected void onDraw(Canvas canvas) {
            super.onDraw(canvas);
            this.f41158b.reset();
            float measuredWidth = getMeasuredWidth() / 2.0f;
            float measuredHeight = getMeasuredHeight() - (BubbleSeekBar.this.f41116d0 / 3.0f);
            this.f41158b.moveTo(measuredWidth, measuredHeight);
            float measuredWidth2 = (float) ((getMeasuredWidth() / 2.0f) - ((Math.sqrt(3.0d) / 2.0d) * BubbleSeekBar.this.f41116d0));
            float f10 = BubbleSeekBar.this.f41116d0 * 1.5f;
            this.f41158b.quadTo(measuredWidth2 - com.xw.repo.b.a(2), f10 - com.xw.repo.b.a(2), measuredWidth2, f10);
            this.f41158b.arcTo(this.f41159c, 150.0f, 240.0f);
            this.f41158b.quadTo(((float) ((getMeasuredWidth() / 2.0f) + ((Math.sqrt(3.0d) / 2.0d) * BubbleSeekBar.this.f41116d0))) + com.xw.repo.b.a(2), f10 - com.xw.repo.b.a(2), measuredWidth, measuredHeight);
            this.f41158b.close();
            this.f41157a.setColor(BubbleSeekBar.this.F);
            canvas.drawPath(this.f41158b, this.f41157a);
            this.f41157a.setTextSize(BubbleSeekBar.this.G);
            this.f41157a.setColor(BubbleSeekBar.this.H);
            Paint paint = this.f41157a;
            String str = this.f41161e;
            paint.getTextBounds(str, 0, str.length(), this.f41160d);
            Paint.FontMetrics fontMetrics = this.f41157a.getFontMetrics();
            float f11 = fontMetrics.descent;
            canvas.drawText(this.f41161e, getMeasuredWidth() / 2.0f, (BubbleSeekBar.this.f41116d0 + ((f11 - fontMetrics.ascent) / 2.0f)) - f11, this.f41157a);
        }

        @Override // android.view.View
        protected void onMeasure(int i10, int i11) {
            super.onMeasure(i10, i11);
            setMeasuredDimension(BubbleSeekBar.this.f41116d0 * 3, BubbleSeekBar.this.f41116d0 * 3);
            this.f41159c.set((getMeasuredWidth() / 2.0f) - BubbleSeekBar.this.f41116d0, 0.0f, (getMeasuredWidth() / 2.0f) + BubbleSeekBar.this.f41116d0, BubbleSeekBar.this.f41116d0 * 2);
        }

        i(BubbleSeekBar bubbleSeekBar, Context context, AttributeSet attributeSet) {
            this(context, attributeSet, 0);
        }

        i(Context context, AttributeSet attributeSet, int i10) {
            super(context, attributeSet, i10);
            this.f41161e = "";
            Paint paint = new Paint();
            this.f41157a = paint;
            paint.setAntiAlias(true);
            this.f41157a.setTextAlign(Paint.Align.CENTER);
            this.f41158b = new Path();
            this.f41159c = new RectF();
            this.f41160d = new Rect();
        }
    }

    /* loaded from: classes5.dex */
    public interface j {
        SparseArray<String> a(int i10, SparseArray<String> sparseArray);
    }

    /* loaded from: classes5.dex */
    public interface k {
        void a(BubbleSeekBar bubbleSeekBar, int i10, float f10, boolean z10);

        void b(BubbleSeekBar bubbleSeekBar, int i10, float f10);

        void c(BubbleSeekBar bubbleSeekBar, int i10, float f10, boolean z10);
    }

    public BubbleSeekBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private float A(float f10) {
        float f11 = this.U;
        if (f10 <= f11) {
            return f11;
        }
        float f12 = this.V;
        if (f10 >= f12) {
            return f12;
        }
        float f13 = 0.0f;
        int i10 = 0;
        while (i10 <= this.f41131l) {
            float f14 = this.M;
            f13 = (i10 * f14) + this.U;
            if (f13 <= f10 && f10 - f13 <= f14) {
                break;
            }
            i10++;
        }
        float f15 = this.M;
        if (f10 - f13 <= f15 / 2.0f) {
            return f13;
        }
        return ((i10 + 1) * f15) + this.U;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float B() {
        if (this.E) {
            return this.f41118e0 - ((this.L * (this.f41113c - this.f41109a)) / this.I);
        }
        return this.f41118e0 + ((this.L * (this.f41113c - this.f41109a)) / this.I);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float C() {
        float f10;
        float f11;
        if (this.E) {
            f10 = ((this.V - this.K) * this.I) / this.L;
            f11 = this.f41109a;
        } else {
            f10 = ((this.K - this.U) * this.I) / this.L;
            f11 = this.f41109a;
        }
        return f10 + f11;
    }

    private void D() {
        String valueOf;
        String valueOf2;
        float f10;
        float f11;
        this.W.setTextSize(this.G);
        if (this.f41144w) {
            if (this.E) {
                f11 = this.f41111b;
            } else {
                f11 = this.f41109a;
            }
            valueOf = F(f11);
        } else if (this.E) {
            if (this.f41115d) {
                valueOf = F(this.f41111b);
            } else {
                valueOf = String.valueOf((int) this.f41111b);
            }
        } else if (this.f41115d) {
            valueOf = F(this.f41109a);
        } else {
            valueOf = String.valueOf((int) this.f41109a);
        }
        this.W.getTextBounds(valueOf, 0, valueOf.length(), this.f41110a0);
        int width = (this.f41110a0.width() + (this.O * 2)) >> 1;
        if (this.f41144w) {
            if (this.E) {
                f10 = this.f41109a;
            } else {
                f10 = this.f41111b;
            }
            valueOf2 = F(f10);
        } else if (this.E) {
            if (this.f41115d) {
                valueOf2 = F(this.f41109a);
            } else {
                valueOf2 = String.valueOf((int) this.f41109a);
            }
        } else if (this.f41115d) {
            valueOf2 = F(this.f41111b);
        } else {
            valueOf2 = String.valueOf((int) this.f41111b);
        }
        this.W.getTextBounds(valueOf2, 0, valueOf2.length(), this.f41110a0);
        int a10 = com.xw.repo.b.a(14);
        this.f41116d0 = a10;
        this.f41116d0 = Math.max(a10, Math.max(width, (this.f41110a0.width() + (this.O * 2)) >> 1)) + this.O;
    }

    private String F(float f10) {
        return String.valueOf(G(f10));
    }

    private float G(float f10) {
        return BigDecimal.valueOf(f10).setScale(1, 4).floatValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void H() {
        i iVar = this.f41114c0;
        if (iVar == null) {
            return;
        }
        iVar.setVisibility(8);
        if (this.f41114c0.getParent() != null) {
            this.f41112b0.removeViewImmediate(this.f41114c0);
        }
    }

    private void I() {
        int i10;
        if (this.f41109a == this.f41111b) {
            this.f41109a = 0.0f;
            this.f41111b = 100.0f;
        }
        float f10 = this.f41109a;
        float f11 = this.f41111b;
        if (f10 > f11) {
            this.f41111b = f10;
            this.f41109a = f11;
        }
        float f12 = this.f41113c;
        float f13 = this.f41109a;
        if (f12 < f13) {
            this.f41113c = f13;
        }
        float f14 = this.f41113c;
        float f15 = this.f41111b;
        if (f14 > f15) {
            this.f41113c = f15;
        }
        int i11 = this.f41119f;
        int i12 = this.f41117e;
        if (i11 < i12) {
            this.f41119f = i12 + com.xw.repo.b.a(2);
        }
        int i13 = this.f41121g;
        int i14 = this.f41119f;
        if (i13 <= i14) {
            this.f41121g = i14 + com.xw.repo.b.a(2);
        }
        int i15 = this.f41123h;
        int i16 = this.f41119f;
        if (i15 <= i16) {
            this.f41123h = i16 * 2;
        }
        if (this.f41131l <= 0) {
            this.f41131l = 10;
        }
        float f16 = this.f41111b - this.f41109a;
        this.I = f16;
        float f17 = f16 / this.f41131l;
        this.J = f17;
        if (f17 < 1.0f) {
            this.f41115d = true;
        }
        if (this.f41115d) {
            this.f41144w = true;
        }
        int i17 = this.f41139r;
        if (i17 != -1) {
            this.f41136o = true;
        }
        if (this.f41136o) {
            if (i17 == -1) {
                this.f41139r = 0;
            }
            if (this.f41139r == 2) {
                this.f41133m = true;
            }
        }
        if (this.f41140s < 1) {
            this.f41140s = 1;
        }
        J();
        if (this.f41146y) {
            this.f41147z = false;
            this.f41135n = false;
        }
        if (this.f41135n && !this.f41133m) {
            this.f41135n = false;
        }
        if (this.f41147z) {
            float f18 = this.f41109a;
            this.f41130k0 = f18;
            if (this.f41113c != f18) {
                this.f41130k0 = this.J;
            }
            this.f41133m = true;
            this.f41135n = true;
        }
        if (this.D) {
            this.B = false;
        }
        if (this.B) {
            setProgress(this.f41113c);
        }
        if (!this.f41115d && !this.f41147z && (!this.f41136o || this.f41139r != 2)) {
            i10 = this.f41142u;
        } else {
            i10 = this.f41137p;
        }
        this.f41142u = i10;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0059  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void J() {
        /*
            r8 = this;
            int r0 = r8.f41139r
            r1 = 0
            r2 = 1
            r3 = 2
            if (r0 != r3) goto L9
            r0 = r2
            goto La
        L9:
            r0 = r1
        La:
            int r4 = r8.f41140s
            if (r4 <= r2) goto L14
            int r4 = r8.f41131l
            int r4 = r4 % r3
            if (r4 != 0) goto L14
            goto L15
        L14:
            r2 = r1
        L15:
            int r3 = r8.f41131l
            if (r1 > r3) goto L71
            boolean r4 = r8.E
            if (r4 == 0) goto L25
            float r5 = r8.f41111b
            float r6 = r8.J
            float r7 = (float) r1
            float r6 = r6 * r7
            float r5 = r5 - r6
            goto L2c
        L25:
            float r5 = r8.f41109a
            float r6 = r8.J
            float r7 = (float) r1
            float r6 = r6 * r7
            float r5 = r5 + r6
        L2c:
            if (r0 == 0) goto L49
            if (r2 == 0) goto L4e
            int r3 = r8.f41140s
            int r3 = r1 % r3
            if (r3 != 0) goto L6e
            if (r4 == 0) goto L40
            float r3 = r8.f41111b
            float r4 = r8.J
            float r5 = (float) r1
            float r4 = r4 * r5
            float r3 = r3 - r4
            goto L47
        L40:
            float r3 = r8.f41109a
            float r4 = r8.J
            float r5 = (float) r1
            float r4 = r4 * r5
            float r3 = r3 + r4
        L47:
            r5 = r3
            goto L4e
        L49:
            if (r1 == 0) goto L4e
            if (r1 == r3) goto L4e
            goto L6e
        L4e:
            android.util.SparseArray<java.lang.String> r3 = r8.Q
            boolean r4 = r8.f41115d
            if (r4 == 0) goto L59
            java.lang.String r4 = r8.F(r5)
            goto L6b
        L59:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            int r5 = (int) r5
            r4.append(r5)
            java.lang.String r5 = ""
            r4.append(r5)
            java.lang.String r4 = r4.toString()
        L6b:
            r3.put(r1, r4)
        L6e:
            int r1 = r1 + 1
            goto L15
        L71:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xw.repo.BubbleSeekBar.J():void");
    }

    private boolean K(MotionEvent motionEvent) {
        float f10;
        if (!isEnabled()) {
            return false;
        }
        float f11 = (this.L / this.I) * (this.f41113c - this.f41109a);
        if (this.E) {
            f10 = this.V - f11;
        } else {
            f10 = this.U + f11;
        }
        float measuredHeight = getMeasuredHeight() / 2.0f;
        if (((motionEvent.getX() - f10) * (motionEvent.getX() - f10)) + ((motionEvent.getY() - measuredHeight) * (motionEvent.getY() - measuredHeight)) > (this.U + com.xw.repo.b.a(8)) * (this.U + com.xw.repo.b.a(8))) {
            return false;
        }
        return true;
    }

    private boolean L(MotionEvent motionEvent) {
        if (isEnabled() && motionEvent.getX() >= getPaddingLeft() && motionEvent.getX() <= getMeasuredWidth() - getPaddingRight() && motionEvent.getY() >= getPaddingTop() && motionEvent.getY() <= getMeasuredHeight() - getPaddingBottom()) {
            return true;
        }
        return false;
    }

    private void M() {
        Window window;
        getLocationInWindow(this.f41126i0);
        ViewParent parent = getParent();
        if (parent instanceof View) {
            View view = (View) parent;
            if (view.getMeasuredWidth() > 0) {
                int[] iArr = this.f41126i0;
                iArr[0] = iArr[0] % view.getMeasuredWidth();
            }
        }
        if (this.E) {
            this.f41118e0 = (this.f41126i0[0] + this.V) - (this.f41114c0.getMeasuredWidth() / 2.0f);
        } else {
            this.f41118e0 = (this.f41126i0[0] + this.U) - (this.f41114c0.getMeasuredWidth() / 2.0f);
        }
        this.f41122g0 = B();
        float measuredHeight = this.f41126i0[1] - this.f41114c0.getMeasuredHeight();
        this.f41120f0 = measuredHeight;
        this.f41120f0 = measuredHeight - com.xw.repo.b.a(24);
        if (com.xw.repo.b.b()) {
            this.f41120f0 -= com.xw.repo.b.a(4);
        }
        Context context = getContext();
        if ((context instanceof Activity) && (window = ((Activity) context).getWindow()) != null && (window.getAttributes().flags & 1024) != 0) {
            Resources system = Resources.getSystem();
            this.f41120f0 += system.getDimensionPixelSize(system.getIdentifier("status_bar_height", "dimen", "android"));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float N() {
        float f10 = this.f41113c;
        if (this.f41147z && this.S) {
            float f11 = this.J / 2.0f;
            if (this.f41145x) {
                if (f10 != this.f41109a && f10 != this.f41111b) {
                    for (int i10 = 0; i10 <= this.f41131l; i10++) {
                        float f12 = this.J;
                        float f13 = i10 * f12;
                        if (f13 < f10 && f13 + f12 >= f10) {
                            if (f11 + f13 > f10) {
                                return f13;
                            }
                            return f13 + f12;
                        }
                    }
                } else {
                    return f10;
                }
            }
            float f14 = this.f41130k0;
            if (f10 >= f14) {
                if (f10 >= f11 + f14) {
                    float f15 = f14 + this.J;
                    this.f41130k0 = f15;
                    return f15;
                }
                return f14;
            } else if (f10 >= f14 - f11) {
                return f14;
            } else {
                float f16 = f14 - this.J;
                this.f41130k0 = f16;
                return f16;
            }
        }
        return f10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void O() {
        long j10;
        String valueOf;
        i iVar = this.f41114c0;
        if (iVar != null && iVar.getParent() == null) {
            WindowManager.LayoutParams layoutParams = this.f41124h0;
            layoutParams.x = (int) (this.f41122g0 + 0.5f);
            layoutParams.y = (int) (this.f41120f0 + 0.5f);
            this.f41114c0.setAlpha(0.0f);
            this.f41114c0.setVisibility(0);
            ViewPropertyAnimator alpha = this.f41114c0.animate().alpha(1.0f);
            if (this.f41145x) {
                j10 = 0;
            } else {
                j10 = this.A;
            }
            alpha.setDuration(j10).setListener(new g()).start();
            i iVar2 = this.f41114c0;
            if (this.f41144w) {
                valueOf = String.valueOf(getProgressFloat());
            } else {
                valueOf = String.valueOf(getProgress());
            }
            iVar2.a(valueOf);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void z() {
        boolean z10;
        ValueAnimator valueAnimator;
        float f10 = 0.0f;
        float f11 = 0.0f;
        int i10 = 0;
        while (i10 <= this.f41131l) {
            float f12 = this.M;
            f11 = (i10 * f12) + this.U;
            float f13 = this.K;
            if (f11 <= f13 && f13 - f11 <= f12) {
                break;
            }
            i10++;
        }
        if (BigDecimal.valueOf(this.K).setScale(1, 4).floatValue() == f11) {
            z10 = true;
        } else {
            z10 = false;
        }
        AnimatorSet animatorSet = new AnimatorSet();
        if (!z10) {
            float f14 = this.K;
            float f15 = this.M;
            if (f14 - f11 <= f15 / 2.0f) {
                valueAnimator = ValueAnimator.ofFloat(f14, f11);
            } else {
                valueAnimator = ValueAnimator.ofFloat(f14, ((i10 + 1) * f15) + this.U);
            }
            valueAnimator.setInterpolator(new LinearInterpolator());
            valueAnimator.addUpdateListener(new e());
        } else {
            valueAnimator = null;
        }
        if (this.D) {
            if (!z10) {
                animatorSet.setDuration(this.A).playTogether(valueAnimator);
            }
        } else {
            i iVar = this.f41114c0;
            Property property = View.ALPHA;
            float[] fArr = new float[1];
            if (this.B) {
                f10 = 1.0f;
            }
            fArr[0] = f10;
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(iVar, property, fArr);
            if (z10) {
                animatorSet.setDuration(this.A).play(ofFloat);
            } else {
                animatorSet.setDuration(this.A).playTogether(valueAnimator, ofFloat);
            }
        }
        animatorSet.addListener(new f());
        animatorSet.start();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void E(com.xw.repo.a aVar) {
        this.f41109a = aVar.f41163a;
        this.f41111b = aVar.f41164b;
        this.f41113c = aVar.f41165c;
        this.f41115d = aVar.f41166d;
        this.f41117e = aVar.f41167e;
        this.f41119f = aVar.f41168f;
        this.f41121g = aVar.f41169g;
        this.f41123h = aVar.f41170h;
        this.f41125i = aVar.f41171i;
        this.f41127j = aVar.f41172j;
        this.f41129k = aVar.f41173k;
        this.f41131l = aVar.f41174l;
        this.f41133m = aVar.f41175m;
        this.f41135n = aVar.f41176n;
        this.f41136o = aVar.f41177o;
        this.f41137p = aVar.f41178p;
        this.f41138q = aVar.f41179q;
        this.f41139r = aVar.f41180r;
        this.f41140s = aVar.f41181s;
        this.f41141t = aVar.f41182t;
        this.f41142u = aVar.f41183u;
        this.f41143v = aVar.f41184v;
        this.f41144w = aVar.f41185w;
        this.A = aVar.f41186x;
        this.f41145x = aVar.f41187y;
        this.f41146y = aVar.f41188z;
        this.f41147z = aVar.A;
        this.F = aVar.B;
        this.G = aVar.C;
        this.H = aVar.D;
        this.B = aVar.E;
        this.C = aVar.F;
        this.D = aVar.G;
        this.E = aVar.H;
        I();
        D();
        k kVar = this.T;
        if (kVar != null) {
            kVar.a(this, getProgress(), getProgressFloat(), false);
            this.T.c(this, getProgress(), getProgressFloat(), false);
        }
        this.f41132l0 = null;
        requestLayout();
    }

    public com.xw.repo.a getConfigBuilder() {
        if (this.f41132l0 == null) {
            this.f41132l0 = new com.xw.repo.a(this);
        }
        com.xw.repo.a aVar = this.f41132l0;
        aVar.f41163a = this.f41109a;
        aVar.f41164b = this.f41111b;
        aVar.f41165c = this.f41113c;
        aVar.f41166d = this.f41115d;
        aVar.f41167e = this.f41117e;
        aVar.f41168f = this.f41119f;
        aVar.f41169g = this.f41121g;
        aVar.f41170h = this.f41123h;
        aVar.f41171i = this.f41125i;
        aVar.f41172j = this.f41127j;
        aVar.f41173k = this.f41129k;
        aVar.f41174l = this.f41131l;
        aVar.f41175m = this.f41133m;
        aVar.f41176n = this.f41135n;
        aVar.f41177o = this.f41136o;
        aVar.f41178p = this.f41137p;
        aVar.f41179q = this.f41138q;
        aVar.f41180r = this.f41139r;
        aVar.f41181s = this.f41140s;
        aVar.f41182t = this.f41141t;
        aVar.f41183u = this.f41142u;
        aVar.f41184v = this.f41143v;
        aVar.f41185w = this.f41144w;
        aVar.f41186x = this.A;
        aVar.f41187y = this.f41145x;
        aVar.f41188z = this.f41146y;
        aVar.A = this.f41147z;
        aVar.B = this.F;
        aVar.C = this.G;
        aVar.D = this.H;
        aVar.E = this.B;
        aVar.F = this.C;
        aVar.G = this.D;
        aVar.H = this.E;
        return aVar;
    }

    public float getMax() {
        return this.f41111b;
    }

    public float getMin() {
        return this.f41109a;
    }

    public k getOnProgressChangedListener() {
        return this.T;
    }

    public int getProgress() {
        return Math.round(N());
    }

    public float getProgressFloat() {
        return G(N());
    }

    @Override // android.view.View
    protected void onDetachedFromWindow() {
        H();
        super.onDetachedFromWindow();
    }

    /* JADX WARN: Code restructure failed: missing block: B:83:0x0245, code lost:
        if (r2 != r17.f41111b) goto L39;
     */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    protected void onDraw(android.graphics.Canvas r18) {
        /*
            Method dump skipped, instructions count: 728
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xw.repo.BubbleSeekBar.onDraw(android.graphics.Canvas):void");
    }

    @Override // android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        if (!this.D) {
            M();
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        int i12 = this.f41123h * 2;
        if (this.f41141t) {
            this.W.setTextSize(this.f41142u);
            this.W.getTextBounds("j", 0, 1, this.f41110a0);
            i12 += this.f41110a0.height();
        }
        if (this.f41136o && this.f41139r >= 1) {
            this.W.setTextSize(this.f41137p);
            this.W.getTextBounds("j", 0, 1, this.f41110a0);
            i12 = Math.max(i12, (this.f41123h * 2) + this.f41110a0.height());
        }
        setMeasuredDimension(View.resolveSize(com.xw.repo.b.a(SubsamplingScaleImageView.ORIENTATION_180), i10), i12 + (this.O * 2));
        this.U = getPaddingLeft() + this.f41123h;
        this.V = (getMeasuredWidth() - getPaddingRight()) - this.f41123h;
        if (this.f41136o) {
            this.W.setTextSize(this.f41137p);
            int i13 = this.f41139r;
            if (i13 == 0) {
                String str = this.Q.get(0);
                this.W.getTextBounds(str, 0, str.length(), this.f41110a0);
                this.U += this.f41110a0.width() + this.O;
                String str2 = this.Q.get(this.f41131l);
                this.W.getTextBounds(str2, 0, str2.length(), this.f41110a0);
                this.V -= this.f41110a0.width() + this.O;
            } else if (i13 >= 1) {
                String str3 = this.Q.get(0);
                this.W.getTextBounds(str3, 0, str3.length(), this.f41110a0);
                this.U = getPaddingLeft() + Math.max(this.f41123h, this.f41110a0.width() / 2.0f) + this.O;
                String str4 = this.Q.get(this.f41131l);
                this.W.getTextBounds(str4, 0, str4.length(), this.f41110a0);
                this.V = ((getMeasuredWidth() - getPaddingRight()) - Math.max(this.f41123h, this.f41110a0.width() / 2.0f)) - this.O;
            }
        } else if (this.f41141t && this.f41139r == -1) {
            this.W.setTextSize(this.f41142u);
            String str5 = this.Q.get(0);
            this.W.getTextBounds(str5, 0, str5.length(), this.f41110a0);
            this.U = getPaddingLeft() + Math.max(this.f41123h, this.f41110a0.width() / 2.0f) + this.O;
            String str6 = this.Q.get(this.f41131l);
            this.W.getTextBounds(str6, 0, str6.length(), this.f41110a0);
            this.V = ((getMeasuredWidth() - getPaddingRight()) - Math.max(this.f41123h, this.f41110a0.width() / 2.0f)) - this.O;
        }
        float f10 = this.V - this.U;
        this.L = f10;
        this.M = (f10 * 1.0f) / this.f41131l;
        if (!this.D) {
            this.f41114c0.measure(i10, i11);
        }
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        String valueOf;
        if (parcelable instanceof Bundle) {
            Bundle bundle = (Bundle) parcelable;
            this.f41113c = bundle.getFloat("progress");
            super.onRestoreInstanceState(bundle.getParcelable("save_instance"));
            i iVar = this.f41114c0;
            if (iVar != null) {
                if (this.f41144w) {
                    valueOf = String.valueOf(getProgressFloat());
                } else {
                    valueOf = String.valueOf(getProgress());
                }
                iVar.a(valueOf);
            }
            setProgress(this.f41113c);
            return;
        }
        super.onRestoreInstanceState(parcelable);
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        Bundle bundle = new Bundle();
        bundle.putParcelable("save_instance", super.onSaveInstanceState());
        bundle.putFloat("progress", this.f41113c);
        return bundle;
    }

    @Override // android.view.View
    protected void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        post(new a());
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x000e, code lost:
        if (r0 != 3) goto L8;
     */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004d  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean onTouchEvent(android.view.MotionEvent r6) {
        /*
            Method dump skipped, instructions count: 456
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xw.repo.BubbleSeekBar.onTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.view.View
    protected void onVisibilityChanged(View view, int i10) {
        if (!this.D && this.B) {
            if (i10 != 0) {
                H();
            } else if (this.P) {
                O();
            }
            super.onVisibilityChanged(view, i10);
        }
    }

    @Override // android.view.View
    public boolean performClick() {
        return super.performClick();
    }

    public void setBubbleColor(int i10) {
        if (this.F != i10) {
            this.F = i10;
            i iVar = this.f41114c0;
            if (iVar != null) {
                iVar.invalidate();
            }
        }
    }

    public void setCustomSectionTextArray(j jVar) {
        this.Q = jVar.a(this.f41131l, this.Q);
        for (int i10 = 0; i10 <= this.f41131l; i10++) {
            if (this.Q.get(i10) == null) {
                this.Q.put(i10, "");
            }
        }
        this.f41141t = false;
        requestLayout();
        invalidate();
    }

    public void setOnProgressChangedListener(k kVar) {
        this.T = kVar;
    }

    public void setProgress(float f10) {
        this.f41113c = f10;
        k kVar = this.T;
        if (kVar != null) {
            kVar.a(this, getProgress(), getProgressFloat(), false);
            this.T.c(this, getProgress(), getProgressFloat(), false);
        }
        if (!this.D) {
            this.f41122g0 = B();
        }
        if (this.B) {
            H();
            postDelayed(new h(), this.C);
        }
        if (this.f41147z) {
            this.S = false;
        }
        postInvalidate();
    }

    public void setSecondTrackColor(int i10) {
        if (this.f41127j != i10) {
            this.f41127j = i10;
            invalidate();
        }
    }

    public void setThumbColor(int i10) {
        if (this.f41129k != i10) {
            this.f41129k = i10;
            invalidate();
        }
    }

    public void setTrackColor(int i10) {
        if (this.f41125i != i10) {
            this.f41125i = i10;
            invalidate();
        }
    }

    public BubbleSeekBar(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f41139r = -1;
        this.Q = new SparseArray<>();
        this.f41126i0 = new int[2];
        this.f41128j0 = true;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.BubbleSeekBar, i10, 0);
        this.f41109a = obtainStyledAttributes.getFloat(R$styleable.BubbleSeekBar_bsb_min, 0.0f);
        this.f41111b = obtainStyledAttributes.getFloat(R$styleable.BubbleSeekBar_bsb_max, 100.0f);
        this.f41113c = obtainStyledAttributes.getFloat(R$styleable.BubbleSeekBar_bsb_progress, this.f41109a);
        this.f41115d = obtainStyledAttributes.getBoolean(R$styleable.BubbleSeekBar_bsb_is_float_type, false);
        int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(R$styleable.BubbleSeekBar_bsb_track_size, com.xw.repo.b.a(2));
        this.f41117e = dimensionPixelSize;
        int dimensionPixelSize2 = obtainStyledAttributes.getDimensionPixelSize(R$styleable.BubbleSeekBar_bsb_second_track_size, dimensionPixelSize + com.xw.repo.b.a(2));
        this.f41119f = dimensionPixelSize2;
        this.f41121g = obtainStyledAttributes.getDimensionPixelSize(R$styleable.BubbleSeekBar_bsb_thumb_radius, dimensionPixelSize2 + com.xw.repo.b.a(2));
        this.f41123h = obtainStyledAttributes.getDimensionPixelSize(R$styleable.BubbleSeekBar_bsb_thumb_radius_on_dragging, this.f41119f * 2);
        this.f41131l = obtainStyledAttributes.getInteger(R$styleable.BubbleSeekBar_bsb_section_count, 10);
        this.f41125i = obtainStyledAttributes.getColor(R$styleable.BubbleSeekBar_bsb_track_color, androidx.core.content.b.getColor(context, R$color.colorPrimary));
        int color = obtainStyledAttributes.getColor(R$styleable.BubbleSeekBar_bsb_second_track_color, androidx.core.content.b.getColor(context, R$color.colorAccent));
        this.f41127j = color;
        this.f41129k = obtainStyledAttributes.getColor(R$styleable.BubbleSeekBar_bsb_thumb_color, color);
        this.f41136o = obtainStyledAttributes.getBoolean(R$styleable.BubbleSeekBar_bsb_show_section_text, false);
        this.f41137p = obtainStyledAttributes.getDimensionPixelSize(R$styleable.BubbleSeekBar_bsb_section_text_size, com.xw.repo.b.c(14));
        this.f41138q = obtainStyledAttributes.getColor(R$styleable.BubbleSeekBar_bsb_section_text_color, this.f41125i);
        this.f41146y = obtainStyledAttributes.getBoolean(R$styleable.BubbleSeekBar_bsb_seek_step_section, false);
        this.f41147z = obtainStyledAttributes.getBoolean(R$styleable.BubbleSeekBar_bsb_seek_by_section, false);
        int integer = obtainStyledAttributes.getInteger(R$styleable.BubbleSeekBar_bsb_section_text_position, -1);
        if (integer == 0) {
            this.f41139r = 0;
        } else if (integer == 1) {
            this.f41139r = 1;
        } else if (integer == 2) {
            this.f41139r = 2;
        } else {
            this.f41139r = -1;
        }
        this.f41140s = obtainStyledAttributes.getInteger(R$styleable.BubbleSeekBar_bsb_section_text_interval, 1);
        this.f41141t = obtainStyledAttributes.getBoolean(R$styleable.BubbleSeekBar_bsb_show_thumb_text, false);
        this.f41142u = obtainStyledAttributes.getDimensionPixelSize(R$styleable.BubbleSeekBar_bsb_thumb_text_size, com.xw.repo.b.c(14));
        this.f41143v = obtainStyledAttributes.getColor(R$styleable.BubbleSeekBar_bsb_thumb_text_color, this.f41127j);
        this.F = obtainStyledAttributes.getColor(R$styleable.BubbleSeekBar_bsb_bubble_color, this.f41127j);
        this.G = obtainStyledAttributes.getDimensionPixelSize(R$styleable.BubbleSeekBar_bsb_bubble_text_size, com.xw.repo.b.c(14));
        this.H = obtainStyledAttributes.getColor(R$styleable.BubbleSeekBar_bsb_bubble_text_color, -1);
        this.f41133m = obtainStyledAttributes.getBoolean(R$styleable.BubbleSeekBar_bsb_show_section_mark, false);
        this.f41135n = obtainStyledAttributes.getBoolean(R$styleable.BubbleSeekBar_bsb_auto_adjust_section_mark, false);
        this.f41144w = obtainStyledAttributes.getBoolean(R$styleable.BubbleSeekBar_bsb_show_progress_in_float, false);
        int integer2 = obtainStyledAttributes.getInteger(R$styleable.BubbleSeekBar_bsb_anim_duration, -1);
        this.A = integer2 < 0 ? 200L : integer2;
        this.f41145x = obtainStyledAttributes.getBoolean(R$styleable.BubbleSeekBar_bsb_touch_to_seek, false);
        this.B = obtainStyledAttributes.getBoolean(R$styleable.BubbleSeekBar_bsb_always_show_bubble, false);
        int integer3 = obtainStyledAttributes.getInteger(R$styleable.BubbleSeekBar_bsb_always_show_bubble_delay, 0);
        this.C = integer3 < 0 ? 0L : integer3;
        this.D = obtainStyledAttributes.getBoolean(R$styleable.BubbleSeekBar_bsb_hide_bubble, false);
        this.E = obtainStyledAttributes.getBoolean(R$styleable.BubbleSeekBar_bsb_rtl, false);
        setEnabled(obtainStyledAttributes.getBoolean(R$styleable.BubbleSeekBar_android_enabled, isEnabled()));
        obtainStyledAttributes.recycle();
        Paint paint = new Paint();
        this.W = paint;
        paint.setAntiAlias(true);
        this.W.setStrokeCap(Paint.Cap.ROUND);
        this.W.setTextAlign(Paint.Align.CENTER);
        this.f41110a0 = new Rect();
        this.O = com.xw.repo.b.a(2);
        I();
        if (this.D) {
            return;
        }
        this.f41112b0 = (WindowManager) context.getSystemService("window");
        i iVar = new i(this, context);
        this.f41114c0 = iVar;
        iVar.a(this.f41144w ? String.valueOf(getProgressFloat()) : String.valueOf(getProgress()));
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        this.f41124h0 = layoutParams;
        layoutParams.gravity = 8388659;
        layoutParams.width = -2;
        layoutParams.height = -2;
        layoutParams.format = -3;
        layoutParams.flags = 524328;
        if (!com.xw.repo.b.b() && Build.VERSION.SDK_INT < 25) {
            this.f41124h0.type = 2005;
        } else {
            this.f41124h0.type = 2;
        }
        D();
    }

    /* loaded from: classes5.dex */
    public static abstract class l implements k {
        @Override // com.xw.repo.BubbleSeekBar.k
        public void a(BubbleSeekBar bubbleSeekBar, int i10, float f10, boolean z10) {
        }

        @Override // com.xw.repo.BubbleSeekBar.k
        public void c(BubbleSeekBar bubbleSeekBar, int i10, float f10, boolean z10) {
        }
    }
}
