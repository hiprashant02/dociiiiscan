package com.ortiz.touchview;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.ImageView;
import android.widget.OverScroller;
import androidx.appcompat.widget.AppCompatImageView;
import com.ironsource.b9;
import kotlin.jvm.internal.j;
import kotlin.jvm.internal.r;
/* compiled from: TouchImageView.kt */
/* loaded from: classes3.dex */
public class TouchImageView extends AppCompatImageView {
    public static final a L = new a(null);
    private int A;
    private int B;
    private int C;
    private float D;
    private float E;
    private float F;
    private float G;
    private ScaleGestureDetector H;
    private GestureDetector I;
    private GestureDetector.OnDoubleTapListener J;
    private View.OnTouchListener K;

    /* renamed from: a  reason: collision with root package name */
    private float f40405a;

    /* renamed from: b  reason: collision with root package name */
    private Matrix f40406b;

    /* renamed from: c  reason: collision with root package name */
    private Matrix f40407c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f40408d;

    /* renamed from: e  reason: collision with root package name */
    private boolean f40409e;

    /* renamed from: f  reason: collision with root package name */
    private boolean f40410f;

    /* renamed from: g  reason: collision with root package name */
    private FixedPixel f40411g;

    /* renamed from: h  reason: collision with root package name */
    private FixedPixel f40412h;

    /* renamed from: i  reason: collision with root package name */
    private boolean f40413i;

    /* renamed from: j  reason: collision with root package name */
    private ImageActionState f40414j;

    /* renamed from: k  reason: collision with root package name */
    private float f40415k;

    /* renamed from: l  reason: collision with root package name */
    private float f40416l;

    /* renamed from: m  reason: collision with root package name */
    private boolean f40417m;

    /* renamed from: n  reason: collision with root package name */
    private float f40418n;

    /* renamed from: o  reason: collision with root package name */
    private float f40419o;

    /* renamed from: p  reason: collision with root package name */
    private float f40420p;

    /* renamed from: q  reason: collision with root package name */
    private float f40421q;

    /* renamed from: r  reason: collision with root package name */
    private float[] f40422r;

    /* renamed from: s  reason: collision with root package name */
    private float f40423s;

    /* renamed from: t  reason: collision with root package name */
    private d f40424t;

    /* renamed from: u  reason: collision with root package name */
    private int f40425u;

    /* renamed from: v  reason: collision with root package name */
    private ImageView.ScaleType f40426v;

    /* renamed from: w  reason: collision with root package name */
    private boolean f40427w;

    /* renamed from: x  reason: collision with root package name */
    private boolean f40428x;

    /* renamed from: y  reason: collision with root package name */
    private xh.c f40429y;

    /* renamed from: z  reason: collision with root package name */
    private int f40430z;

    /* compiled from: TouchImageView.kt */
    /* loaded from: classes3.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(j jVar) {
            this();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: TouchImageView.kt */
    /* loaded from: classes3.dex */
    public final class b {

        /* renamed from: a  reason: collision with root package name */
        private OverScroller f40431a;

        public b(Context context) {
            this.f40431a = new OverScroller(context);
        }

        public final boolean a() {
            this.f40431a.computeScrollOffset();
            return this.f40431a.computeScrollOffset();
        }

        public final void b(int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
            this.f40431a.fling(i10, i11, i12, i13, i14, i15, i16, i17);
        }

        public final void c(boolean z10) {
            this.f40431a.forceFinished(z10);
        }

        public final int d() {
            return this.f40431a.getCurrX();
        }

        public final int e() {
            return this.f40431a.getCurrY();
        }

        public final boolean f() {
            return this.f40431a.isFinished();
        }
    }

    /* compiled from: TouchImageView.kt */
    /* loaded from: classes3.dex */
    private final class c implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        private final long f40433a;

        /* renamed from: b  reason: collision with root package name */
        private final float f40434b;

        /* renamed from: c  reason: collision with root package name */
        private final float f40435c;

        /* renamed from: d  reason: collision with root package name */
        private final float f40436d;

        /* renamed from: e  reason: collision with root package name */
        private final float f40437e;

        /* renamed from: f  reason: collision with root package name */
        private final boolean f40438f;

        /* renamed from: g  reason: collision with root package name */
        private final AccelerateDecelerateInterpolator f40439g = new AccelerateDecelerateInterpolator();

        /* renamed from: h  reason: collision with root package name */
        private final PointF f40440h;

        /* renamed from: i  reason: collision with root package name */
        private final PointF f40441i;

        public c(float f10, float f11, float f12, boolean z10) {
            TouchImageView.this.setState(ImageActionState.ANIMATE_ZOOM);
            this.f40433a = System.currentTimeMillis();
            this.f40434b = TouchImageView.this.getCurrentZoom();
            this.f40435c = f10;
            this.f40438f = z10;
            PointF V = TouchImageView.this.V(f11, f12, false);
            float f13 = V.x;
            this.f40436d = f13;
            float f14 = V.y;
            this.f40437e = f14;
            this.f40440h = TouchImageView.this.U(f13, f14);
            this.f40441i = new PointF(TouchImageView.this.f40430z / 2, TouchImageView.this.A / 2);
        }

        private final double a(float f10) {
            float f11 = this.f40434b;
            return (f11 + (f10 * (this.f40435c - f11))) / TouchImageView.this.getCurrentZoom();
        }

        private final float b() {
            return this.f40439g.getInterpolation(Math.min(1.0f, ((float) (System.currentTimeMillis() - this.f40433a)) / 500.0f));
        }

        private final void c(float f10) {
            PointF pointF = this.f40440h;
            float f11 = pointF.x;
            PointF pointF2 = this.f40441i;
            float f12 = f11 + ((pointF2.x - f11) * f10);
            float f13 = pointF.y;
            float f14 = f13 + (f10 * (pointF2.y - f13));
            PointF U = TouchImageView.this.U(this.f40436d, this.f40437e);
            TouchImageView.this.f40406b.postTranslate(f12 - U.x, f14 - U.y);
        }

        @Override // java.lang.Runnable
        public void run() {
            if (TouchImageView.this.getDrawable() == null) {
                TouchImageView.this.setState(ImageActionState.NONE);
                return;
            }
            float b10 = b();
            TouchImageView.this.Q(a(b10), this.f40436d, this.f40437e, this.f40438f);
            c(b10);
            TouchImageView.this.D();
            TouchImageView touchImageView = TouchImageView.this;
            touchImageView.setImageMatrix(touchImageView.f40406b);
            TouchImageView.r(TouchImageView.this);
            if (b10 < 1.0f) {
                TouchImageView.this.B(this);
            } else {
                TouchImageView.this.setState(ImageActionState.NONE);
            }
        }
    }

    /* compiled from: TouchImageView.kt */
    /* loaded from: classes3.dex */
    private final class d implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        private b f40443a;

        /* renamed from: b  reason: collision with root package name */
        private int f40444b;

        /* renamed from: c  reason: collision with root package name */
        private int f40445c;

        public d(int i10, int i11) {
            int i12;
            int i13;
            int i14;
            int i15;
            TouchImageView.this.setState(ImageActionState.FLING);
            this.f40443a = new b(TouchImageView.this.getContext());
            TouchImageView.this.f40406b.getValues(TouchImageView.this.f40422r);
            int i16 = (int) TouchImageView.this.f40422r[2];
            int i17 = (int) TouchImageView.this.f40422r[5];
            if (TouchImageView.this.f40410f && TouchImageView.this.N(TouchImageView.this.getDrawable())) {
                i16 -= (int) TouchImageView.this.getImageWidth();
            }
            if (TouchImageView.this.getImageWidth() > TouchImageView.this.f40430z) {
                i12 = TouchImageView.this.f40430z - ((int) TouchImageView.this.getImageWidth());
                i13 = 0;
            } else {
                i12 = i16;
                i13 = i12;
            }
            if (TouchImageView.this.getImageHeight() > TouchImageView.this.A) {
                i14 = TouchImageView.this.A - ((int) TouchImageView.this.getImageHeight());
                i15 = 0;
            } else {
                i14 = i17;
                i15 = i14;
            }
            this.f40443a.b(i16, i17, i10, i11, i12, i13, i14, i15);
            this.f40444b = i16;
            this.f40445c = i17;
        }

        public final void a() {
            TouchImageView.this.setState(ImageActionState.NONE);
            this.f40443a.c(true);
        }

        @Override // java.lang.Runnable
        public void run() {
            TouchImageView.r(TouchImageView.this);
            if (!this.f40443a.f() && this.f40443a.a()) {
                int d10 = this.f40443a.d();
                int e10 = this.f40443a.e();
                int i10 = d10 - this.f40444b;
                int i11 = e10 - this.f40445c;
                this.f40444b = d10;
                this.f40445c = e10;
                TouchImageView.this.f40406b.postTranslate(i10, i11);
                TouchImageView.this.E();
                TouchImageView touchImageView = TouchImageView.this;
                touchImageView.setImageMatrix(touchImageView.f40406b);
                TouchImageView.this.B(this);
            }
        }
    }

    /* compiled from: TouchImageView.kt */
    /* loaded from: classes3.dex */
    private final class e extends GestureDetector.SimpleOnGestureListener {
        public e() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onDoubleTap(MotionEvent e10) {
            boolean z10;
            boolean z11;
            float doubleTapScale;
            r.g(e10, "e");
            boolean z12 = false;
            if (TouchImageView.this.K()) {
                GestureDetector.OnDoubleTapListener onDoubleTapListener = TouchImageView.this.J;
                if (onDoubleTapListener != null) {
                    z10 = onDoubleTapListener.onDoubleTap(e10);
                } else {
                    z10 = false;
                }
                if (TouchImageView.this.f40414j == ImageActionState.NONE) {
                    if (TouchImageView.this.getDoubleTapScale() == 0.0f) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    if (z11) {
                        doubleTapScale = TouchImageView.this.f40419o;
                    } else {
                        doubleTapScale = TouchImageView.this.getDoubleTapScale();
                    }
                    if (TouchImageView.this.getCurrentZoom() == TouchImageView.this.f40416l) {
                        z12 = true;
                    }
                    if (!z12) {
                        doubleTapScale = TouchImageView.this.f40416l;
                    }
                    TouchImageView.this.B(new c(doubleTapScale, e10.getX(), e10.getY(), false));
                    return true;
                }
                return z10;
            }
            return false;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onDoubleTapEvent(MotionEvent e10) {
            r.g(e10, "e");
            GestureDetector.OnDoubleTapListener onDoubleTapListener = TouchImageView.this.J;
            if (onDoubleTapListener != null) {
                return onDoubleTapListener.onDoubleTapEvent(e10);
            }
            return false;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onFling(MotionEvent e12, MotionEvent e22, float f10, float f11) {
            r.g(e12, "e1");
            r.g(e22, "e2");
            d dVar = TouchImageView.this.f40424t;
            if (dVar != null) {
                dVar.a();
            }
            TouchImageView touchImageView = TouchImageView.this;
            d dVar2 = new d((int) f10, (int) f11);
            TouchImageView.this.B(dVar2);
            touchImageView.f40424t = dVar2;
            return super.onFling(e12, e22, f10, f11);
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public void onLongPress(MotionEvent e10) {
            r.g(e10, "e");
            TouchImageView.this.performLongClick();
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onSingleTapConfirmed(MotionEvent e10) {
            r.g(e10, "e");
            GestureDetector.OnDoubleTapListener onDoubleTapListener = TouchImageView.this.J;
            if (onDoubleTapListener != null) {
                return onDoubleTapListener.onSingleTapConfirmed(e10);
            }
            return TouchImageView.this.performClick();
        }
    }

    /* compiled from: TouchImageView.kt */
    /* loaded from: classes3.dex */
    private final class f implements View.OnTouchListener {

        /* renamed from: a  reason: collision with root package name */
        private final PointF f40448a = new PointF();

        public f() {
        }

        /* JADX WARN: Code restructure failed: missing block: B:21:0x006d, code lost:
            if (r1 != 6) goto L15;
         */
        @Override // android.view.View.OnTouchListener
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public boolean onTouch(android.view.View r8, android.view.MotionEvent r9) {
            /*
                Method dump skipped, instructions count: 252
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ortiz.touchview.TouchImageView.f.onTouch(android.view.View, android.view.MotionEvent):boolean");
        }
    }

    /* compiled from: TouchImageView.kt */
    /* loaded from: classes3.dex */
    private final class g extends ScaleGestureDetector.SimpleOnScaleGestureListener {
        public g() {
        }

        @Override // android.view.ScaleGestureDetector.SimpleOnScaleGestureListener, android.view.ScaleGestureDetector.OnScaleGestureListener
        public boolean onScale(ScaleGestureDetector detector) {
            r.g(detector, "detector");
            TouchImageView.this.Q(detector.getScaleFactor(), detector.getFocusX(), detector.getFocusY(), TouchImageView.this.J());
            TouchImageView.r(TouchImageView.this);
            return true;
        }

        @Override // android.view.ScaleGestureDetector.SimpleOnScaleGestureListener, android.view.ScaleGestureDetector.OnScaleGestureListener
        public boolean onScaleBegin(ScaleGestureDetector detector) {
            r.g(detector, "detector");
            TouchImageView.this.setState(ImageActionState.ZOOM);
            return true;
        }

        @Override // android.view.ScaleGestureDetector.SimpleOnScaleGestureListener, android.view.ScaleGestureDetector.OnScaleGestureListener
        public void onScaleEnd(ScaleGestureDetector detector) {
            r.g(detector, "detector");
            super.onScaleEnd(detector);
            TouchImageView.this.setState(ImageActionState.NONE);
            float currentZoom = TouchImageView.this.getCurrentZoom();
            boolean z10 = true;
            if (TouchImageView.this.getCurrentZoom() > TouchImageView.this.f40419o) {
                currentZoom = TouchImageView.this.f40419o;
            } else if (TouchImageView.this.getCurrentZoom() < TouchImageView.this.f40416l) {
                currentZoom = TouchImageView.this.f40416l;
            } else {
                z10 = false;
            }
            float f10 = currentZoom;
            if (z10) {
                TouchImageView touchImageView = TouchImageView.this;
                TouchImageView.this.B(new c(f10, touchImageView.f40430z / 2, TouchImageView.this.A / 2, TouchImageView.this.J()));
            }
        }
    }

    /* compiled from: TouchImageView.kt */
    /* loaded from: classes3.dex */
    public /* synthetic */ class h {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f40451a;

        static {
            int[] iArr = new int[ImageView.ScaleType.values().length];
            try {
                iArr[ImageView.ScaleType.CENTER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ImageView.ScaleType.CENTER_CROP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ImageView.ScaleType.CENTER_INSIDE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[ImageView.ScaleType.FIT_CENTER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[ImageView.ScaleType.FIT_START.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[ImageView.ScaleType.FIT_END.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[ImageView.ScaleType.FIT_XY.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            f40451a = iArr;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TouchImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        r.g(context, "context");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void B(Runnable runnable) {
        postOnAnimation(runnable);
    }

    /* JADX WARN: Code restructure failed: missing block: B:68:0x0108, code lost:
        if (r4 != false) goto L65;
     */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00ff  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void C() {
        /*
            Method dump skipped, instructions count: 378
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ortiz.touchview.TouchImageView.C():void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void D() {
        E();
        this.f40406b.getValues(this.f40422r);
        float imageWidth = getImageWidth();
        int i10 = this.f40430z;
        if (imageWidth < i10) {
            float imageWidth2 = (i10 - getImageWidth()) / 2;
            if (this.f40410f && N(getDrawable())) {
                imageWidth2 += getImageWidth();
            }
            this.f40422r[2] = imageWidth2;
        }
        float imageHeight = getImageHeight();
        int i11 = this.A;
        if (imageHeight < i11) {
            this.f40422r[5] = (i11 - getImageHeight()) / 2;
        }
        this.f40406b.setValues(this.f40422r);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void E() {
        float f10;
        this.f40406b.getValues(this.f40422r);
        float[] fArr = this.f40422r;
        float f11 = fArr[2];
        float f12 = fArr[5];
        if (this.f40410f && N(getDrawable())) {
            f10 = getImageWidth();
        } else {
            f10 = 0.0f;
        }
        this.f40406b.postTranslate(I(f11, this.f40430z, getImageWidth(), f10), I(f12, this.A, getImageHeight(), 0.0f));
    }

    private final int F(Drawable drawable) {
        if (N(drawable) && this.f40410f) {
            r.d(drawable);
            return drawable.getIntrinsicWidth();
        }
        r.d(drawable);
        return drawable.getIntrinsicHeight();
    }

    private final int G(Drawable drawable) {
        if (N(drawable) && this.f40410f) {
            r.d(drawable);
            return drawable.getIntrinsicHeight();
        }
        r.d(drawable);
        return drawable.getIntrinsicWidth();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final float H(float f10, float f11, float f12) {
        if (f12 <= f11) {
            return 0.0f;
        }
        return f10;
    }

    private final float I(float f10, float f11, float f12, float f13) {
        float f14;
        if (f12 <= f11) {
            f14 = (f11 + f13) - f12;
        } else {
            f13 = (f11 + f13) - f12;
            f14 = f13;
        }
        if (f10 < f13) {
            return (-f10) + f13;
        }
        if (f10 > f14) {
            return (-f10) + f14;
        }
        return 0.0f;
    }

    private final float M(float f10, float f11, float f12, int i10, int i11, int i12, FixedPixel fixedPixel) {
        float f13 = i11;
        float f14 = 0.5f;
        if (f12 < f13) {
            return (f13 - (i12 * this.f40422r[0])) * 0.5f;
        }
        if (f10 > 0.0f) {
            return -((f12 - f13) * 0.5f);
        }
        if (fixedPixel == FixedPixel.BOTTOM_RIGHT) {
            f14 = 1.0f;
        } else if (fixedPixel == FixedPixel.TOP_LEFT) {
            f14 = 0.0f;
        }
        return -(((((-f10) + (i10 * f14)) / f11) * f12) - (f13 * f14));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean N(Drawable drawable) {
        boolean z10;
        boolean z11;
        if (this.f40430z > this.A) {
            z10 = true;
        } else {
            z10 = false;
        }
        r.d(drawable);
        if (drawable.getIntrinsicWidth() > drawable.getIntrinsicHeight()) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (z10 != z11) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Q(double d10, float f10, float f11, boolean z10) {
        float f12;
        float f13;
        double d11;
        if (z10) {
            f12 = this.f40420p;
            f13 = this.f40421q;
        } else {
            f12 = this.f40416l;
            f13 = this.f40419o;
        }
        float f14 = this.f40405a;
        float f15 = ((float) d10) * f14;
        this.f40405a = f15;
        if (f15 > f13) {
            this.f40405a = f13;
            d11 = f13;
        } else {
            if (f15 < f12) {
                this.f40405a = f12;
                d11 = f12;
            }
            float f16 = (float) d10;
            this.f40406b.postScale(f16, f16, f10, f11);
            D();
        }
        d10 = d11 / f14;
        float f162 = (float) d10;
        this.f40406b.postScale(f162, f162, f10, f11);
        D();
    }

    private final int R(int i10, int i11, int i12) {
        if (i10 != Integer.MIN_VALUE) {
            if (i10 == 0) {
                return i12;
            }
            return i11;
        }
        return Math.min(i12, i11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final float getImageHeight() {
        return this.E * this.f40405a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final float getImageWidth() {
        return this.D * this.f40405a;
    }

    public static final /* synthetic */ xh.a q(TouchImageView touchImageView) {
        touchImageView.getClass();
        return null;
    }

    public static final /* synthetic */ xh.b r(TouchImageView touchImageView) {
        touchImageView.getClass();
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setState(ImageActionState imageActionState) {
        this.f40414j = imageActionState;
    }

    public final boolean J() {
        return this.f40409e;
    }

    public final boolean K() {
        return this.f40408d;
    }

    public final boolean L() {
        boolean z10;
        if (this.f40405a == 1.0f) {
            z10 = true;
        } else {
            z10 = false;
        }
        return !z10;
    }

    public final void O() {
        this.f40405a = 1.0f;
        C();
    }

    public final void P() {
        if (this.A != 0 && this.f40430z != 0) {
            this.f40406b.getValues(this.f40422r);
            this.f40407c.setValues(this.f40422r);
            this.G = this.E;
            this.F = this.D;
            this.C = this.A;
            this.B = this.f40430z;
        }
    }

    public final void S(float f10, float f11, float f12) {
        T(f10, f11, f12, this.f40426v);
    }

    public final void T(float f10, float f11, float f12, ImageView.ScaleType scaleType) {
        boolean z10;
        if (!this.f40428x) {
            this.f40429y = new xh.c(f10, f11, f12, scaleType);
            return;
        }
        if (this.f40415k == -1.0f) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            setMinZoom(-1.0f);
            float f13 = this.f40405a;
            float f14 = this.f40416l;
            if (f13 < f14) {
                this.f40405a = f14;
            }
        }
        if (scaleType != this.f40426v) {
            r.d(scaleType);
            setScaleType(scaleType);
        }
        O();
        Q(f10, this.f40430z / 2.0f, this.A / 2.0f, this.f40409e);
        this.f40406b.getValues(this.f40422r);
        this.f40422r[2] = -((f11 * getImageWidth()) - (this.f40430z * 0.5f));
        this.f40422r[5] = -((f12 * getImageHeight()) - (this.A * 0.5f));
        this.f40406b.setValues(this.f40422r);
        E();
        P();
        setImageMatrix(this.f40406b);
    }

    protected final PointF U(float f10, float f11) {
        this.f40406b.getValues(this.f40422r);
        return new PointF(this.f40422r[2] + (getImageWidth() * (f10 / getDrawable().getIntrinsicWidth())), this.f40422r[5] + (getImageHeight() * (f11 / getDrawable().getIntrinsicHeight())));
    }

    protected final PointF V(float f10, float f11, boolean z10) {
        this.f40406b.getValues(this.f40422r);
        float intrinsicWidth = getDrawable().getIntrinsicWidth();
        float intrinsicHeight = getDrawable().getIntrinsicHeight();
        float[] fArr = this.f40422r;
        float f12 = fArr[2];
        float f13 = fArr[5];
        float imageWidth = ((f10 - f12) * intrinsicWidth) / getImageWidth();
        float imageHeight = ((f11 - f13) * intrinsicHeight) / getImageHeight();
        if (z10) {
            imageWidth = Math.min(Math.max(imageWidth, 0.0f), intrinsicWidth);
            imageHeight = Math.min(Math.max(imageHeight, 0.0f), intrinsicHeight);
        }
        return new PointF(imageWidth, imageHeight);
    }

    @Override // android.view.View
    public boolean canScrollHorizontally(int i10) {
        this.f40406b.getValues(this.f40422r);
        float f10 = this.f40422r[2];
        if (getImageWidth() < this.f40430z) {
            return false;
        }
        if (f10 >= -1.0f && i10 < 0) {
            return false;
        }
        if (Math.abs(f10) + this.f40430z + 1 >= getImageWidth() && i10 > 0) {
            return false;
        }
        return true;
    }

    @Override // android.view.View
    public boolean canScrollVertically(int i10) {
        this.f40406b.getValues(this.f40422r);
        float f10 = this.f40422r[5];
        if (getImageHeight() < this.A) {
            return false;
        }
        if (f10 >= -1.0f && i10 < 0) {
            return false;
        }
        if (Math.abs(f10) + this.A + 1 >= getImageHeight() && i10 > 0) {
            return false;
        }
        return true;
    }

    public final float getCurrentZoom() {
        return this.f40405a;
    }

    public final float getDoubleTapScale() {
        return this.f40423s;
    }

    public final float getMaxZoom() {
        return this.f40419o;
    }

    public final float getMinZoom() {
        return this.f40416l;
    }

    public final FixedPixel getOrientationChangeFixedPixel() {
        return this.f40411g;
    }

    @Override // android.widget.ImageView
    public ImageView.ScaleType getScaleType() {
        ImageView.ScaleType scaleType = this.f40426v;
        r.d(scaleType);
        return scaleType;
    }

    public final PointF getScrollPosition() {
        Drawable drawable = getDrawable();
        if (drawable == null) {
            return new PointF(0.5f, 0.5f);
        }
        int G = G(drawable);
        int F = F(drawable);
        PointF V = V(this.f40430z / 2.0f, this.A / 2.0f, true);
        V.x /= G;
        V.y /= F;
        return V;
    }

    public final FixedPixel getViewSizeChangeFixedPixel() {
        return this.f40412h;
    }

    public final RectF getZoomedRect() {
        if (this.f40426v != ImageView.ScaleType.FIT_XY) {
            PointF V = V(0.0f, 0.0f, true);
            PointF V2 = V(this.f40430z, this.A, true);
            float G = G(getDrawable());
            float F = F(getDrawable());
            return new RectF(V.x / G, V.y / F, V2.x / G, V2.y / F);
        }
        throw new UnsupportedOperationException("getZoomedRect() not supported with FIT_XY");
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration newConfig) {
        r.g(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        int i10 = getResources().getConfiguration().orientation;
        if (i10 != this.f40425u) {
            this.f40413i = true;
            this.f40425u = i10;
        }
        P();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.widget.ImageView, android.view.View
    public void onDraw(Canvas canvas) {
        r.g(canvas, "canvas");
        this.f40428x = true;
        this.f40427w = true;
        xh.c cVar = this.f40429y;
        if (cVar != null) {
            r.d(cVar);
            float c10 = cVar.c();
            xh.c cVar2 = this.f40429y;
            r.d(cVar2);
            float a10 = cVar2.a();
            xh.c cVar3 = this.f40429y;
            r.d(cVar3);
            float b10 = cVar3.b();
            xh.c cVar4 = this.f40429y;
            r.d(cVar4);
            T(c10, a10, b10, cVar4.d());
            this.f40429y = null;
        }
        super.onDraw(canvas);
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onMeasure(int i10, int i11) {
        Drawable drawable = getDrawable();
        if (drawable != null && drawable.getIntrinsicWidth() != 0 && drawable.getIntrinsicHeight() != 0) {
            int G = G(drawable);
            int F = F(drawable);
            int size = View.MeasureSpec.getSize(i10);
            int mode = View.MeasureSpec.getMode(i10);
            int size2 = View.MeasureSpec.getSize(i11);
            int mode2 = View.MeasureSpec.getMode(i11);
            int R = R(mode, size, G);
            int R2 = R(mode2, size2, F);
            if (!this.f40413i) {
                P();
            }
            setMeasuredDimension((R - getPaddingLeft()) - getPaddingRight(), (R2 - getPaddingTop()) - getPaddingBottom());
            return;
        }
        setMeasuredDimension(0, 0);
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable state) {
        r.g(state, "state");
        if (state instanceof Bundle) {
            Bundle bundle = (Bundle) state;
            this.f40405a = bundle.getFloat("saveScale");
            float[] floatArray = bundle.getFloatArray("matrix");
            r.d(floatArray);
            this.f40422r = floatArray;
            this.f40407c.setValues(floatArray);
            this.G = bundle.getFloat("matchViewHeight");
            this.F = bundle.getFloat("matchViewWidth");
            this.C = bundle.getInt("viewHeight");
            this.B = bundle.getInt("viewWidth");
            this.f40427w = bundle.getBoolean("imageRendered");
            this.f40412h = (FixedPixel) bundle.getSerializable("viewSizeChangeFixedPixel");
            this.f40411g = (FixedPixel) bundle.getSerializable("orientationChangeFixedPixel");
            if (this.f40425u != bundle.getInt(b9.h.f23634n)) {
                this.f40413i = true;
            }
            super.onRestoreInstanceState(bundle.getParcelable("instanceState"));
            return;
        }
        super.onRestoreInstanceState(state);
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        Bundle bundle = new Bundle();
        bundle.putParcelable("instanceState", super.onSaveInstanceState());
        bundle.putInt(b9.h.f23634n, this.f40425u);
        bundle.putFloat("saveScale", this.f40405a);
        bundle.putFloat("matchViewHeight", this.E);
        bundle.putFloat("matchViewWidth", this.D);
        bundle.putInt("viewWidth", this.f40430z);
        bundle.putInt("viewHeight", this.A);
        this.f40406b.getValues(this.f40422r);
        bundle.putFloatArray("matrix", this.f40422r);
        bundle.putBoolean("imageRendered", this.f40427w);
        bundle.putSerializable("viewSizeChangeFixedPixel", this.f40412h);
        bundle.putSerializable("orientationChangeFixedPixel", this.f40411g);
        return bundle;
    }

    @Override // android.view.View
    protected void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        this.f40430z = i10;
        this.A = i11;
        C();
    }

    public final void setDoubleTapScale(float f10) {
        this.f40423s = f10;
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        this.f40427w = false;
        super.setImageBitmap(bitmap);
        P();
        C();
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        this.f40427w = false;
        super.setImageDrawable(drawable);
        P();
        C();
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageResource(int i10) {
        this.f40427w = false;
        super.setImageResource(i10);
        P();
        C();
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageURI(Uri uri) {
        this.f40427w = false;
        super.setImageURI(uri);
        P();
        C();
    }

    public final void setMaxZoom(float f10) {
        this.f40419o = f10;
        this.f40421q = f10 * 1.25f;
        this.f40417m = false;
    }

    public final void setMaxZoomRatio(float f10) {
        this.f40418n = f10;
        float f11 = this.f40416l * f10;
        this.f40419o = f11;
        this.f40421q = f11 * 1.25f;
        this.f40417m = true;
    }

    public final void setMinZoom(float f10) {
        boolean z10;
        float min;
        this.f40415k = f10;
        if (f10 == -1.0f) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            ImageView.ScaleType scaleType = this.f40426v;
            if (scaleType != ImageView.ScaleType.CENTER && scaleType != ImageView.ScaleType.CENTER_CROP) {
                this.f40416l = 1.0f;
            } else {
                Drawable drawable = getDrawable();
                int G = G(drawable);
                int F = F(drawable);
                if (drawable != null && G > 0 && F > 0) {
                    float f11 = this.f40430z / G;
                    float f12 = this.A / F;
                    if (this.f40426v == ImageView.ScaleType.CENTER) {
                        min = Math.min(f11, f12);
                    } else {
                        min = Math.min(f11, f12) / Math.max(f11, f12);
                    }
                    this.f40416l = min;
                }
            }
        } else {
            this.f40416l = f10;
        }
        if (this.f40417m) {
            setMaxZoomRatio(this.f40418n);
        }
        this.f40420p = this.f40416l * 0.75f;
    }

    public final void setOnDoubleTapListener(GestureDetector.OnDoubleTapListener onDoubleTapListener) {
        r.g(onDoubleTapListener, "onDoubleTapListener");
        this.J = onDoubleTapListener;
    }

    public final void setOnTouchCoordinatesListener(xh.a onTouchCoordinatesListener) {
        r.g(onTouchCoordinatesListener, "onTouchCoordinatesListener");
    }

    public final void setOnTouchImageViewListener(xh.b onTouchImageViewListener) {
        r.g(onTouchImageViewListener, "onTouchImageViewListener");
    }

    @Override // android.view.View
    public void setOnTouchListener(View.OnTouchListener onTouchListener) {
        this.K = onTouchListener;
    }

    public final void setOrientationChangeFixedPixel(FixedPixel fixedPixel) {
        this.f40411g = fixedPixel;
    }

    public final void setRotateImageToFitScreen(boolean z10) {
        this.f40410f = z10;
    }

    @Override // android.widget.ImageView
    public void setScaleType(ImageView.ScaleType type) {
        r.g(type, "type");
        ImageView.ScaleType scaleType = ImageView.ScaleType.MATRIX;
        if (type == scaleType) {
            super.setScaleType(scaleType);
            return;
        }
        this.f40426v = type;
        if (this.f40428x) {
            setZoom(this);
        }
    }

    public final void setSuperZoomEnabled(boolean z10) {
        this.f40409e = z10;
    }

    public final void setViewSizeChangeFixedPixel(FixedPixel fixedPixel) {
        this.f40412h = fixedPixel;
    }

    public final void setZoom(float f10) {
        S(f10, 0.5f, 0.5f);
    }

    public final void setZoomEnabled(boolean z10) {
        this.f40408d = z10;
    }

    public /* synthetic */ TouchImageView(Context context, AttributeSet attributeSet, int i10, int i11, j jVar) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    public final void setZoom(TouchImageView imageSource) {
        r.g(imageSource, "imageSource");
        PointF scrollPosition = imageSource.getScrollPosition();
        T(imageSource.f40405a, scrollPosition.x, scrollPosition.y, imageSource.getScaleType());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TouchImageView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        r.g(context, "context");
        this.f40409e = true;
        FixedPixel fixedPixel = FixedPixel.CENTER;
        this.f40411g = fixedPixel;
        this.f40412h = fixedPixel;
        super.setClickable(true);
        this.f40425u = getResources().getConfiguration().orientation;
        this.H = new ScaleGestureDetector(context, new g());
        this.I = new GestureDetector(context, new e());
        this.f40406b = new Matrix();
        this.f40407c = new Matrix();
        this.f40422r = new float[9];
        this.f40405a = 1.0f;
        if (this.f40426v == null) {
            this.f40426v = ImageView.ScaleType.FIT_CENTER;
        }
        this.f40416l = 1.0f;
        this.f40419o = 3.0f;
        this.f40420p = 1.0f * 0.75f;
        this.f40421q = 3.0f * 1.25f;
        setImageMatrix(this.f40406b);
        setScaleType(ImageView.ScaleType.MATRIX);
        setState(ImageActionState.NONE);
        this.f40428x = false;
        super.setOnTouchListener(new f());
        TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R$styleable.TouchImageView, i10, 0);
        r.f(obtainStyledAttributes, "context.theme.obtainStyl…chImageView, defStyle, 0)");
        try {
            if (!isInEditMode()) {
                this.f40408d = obtainStyledAttributes.getBoolean(R$styleable.TouchImageView_zoom_enabled, true);
            }
        } finally {
            obtainStyledAttributes.recycle();
        }
    }
}
