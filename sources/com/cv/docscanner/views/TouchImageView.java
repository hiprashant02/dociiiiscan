package com.cv.docscanner.views;

import android.content.Context;
import android.content.res.Configuration;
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
/* loaded from: classes2.dex */
public class TouchImageView extends AppCompatImageView {
    private int A;
    private float B;
    private float C;
    private float D;
    private float E;
    private ScaleGestureDetector F;
    private GestureDetector G;
    private GestureDetector.OnDoubleTapListener H;
    private View.OnTouchListener I;

    /* renamed from: a  reason: collision with root package name */
    private float f12366a;

    /* renamed from: b  reason: collision with root package name */
    private Matrix f12367b;

    /* renamed from: c  reason: collision with root package name */
    private Matrix f12368c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f12369d;

    /* renamed from: e  reason: collision with root package name */
    private FixedPixel f12370e;

    /* renamed from: f  reason: collision with root package name */
    private FixedPixel f12371f;

    /* renamed from: g  reason: collision with root package name */
    private boolean f12372g;

    /* renamed from: h  reason: collision with root package name */
    private State f12373h;

    /* renamed from: i  reason: collision with root package name */
    private float f12374i;

    /* renamed from: j  reason: collision with root package name */
    private float f12375j;

    /* renamed from: k  reason: collision with root package name */
    private boolean f12376k;

    /* renamed from: l  reason: collision with root package name */
    private float f12377l;

    /* renamed from: m  reason: collision with root package name */
    private float f12378m;

    /* renamed from: n  reason: collision with root package name */
    private float f12379n;

    /* renamed from: o  reason: collision with root package name */
    private float f12380o;

    /* renamed from: p  reason: collision with root package name */
    private float[] f12381p;

    /* renamed from: q  reason: collision with root package name */
    private Context f12382q;

    /* renamed from: r  reason: collision with root package name */
    private d f12383r;

    /* renamed from: s  reason: collision with root package name */
    private int f12384s;

    /* renamed from: t  reason: collision with root package name */
    private ImageView.ScaleType f12385t;

    /* renamed from: u  reason: collision with root package name */
    private boolean f12386u;

    /* renamed from: v  reason: collision with root package name */
    private boolean f12387v;

    /* renamed from: w  reason: collision with root package name */
    private i f12388w;

    /* renamed from: x  reason: collision with root package name */
    private int f12389x;

    /* renamed from: y  reason: collision with root package name */
    private int f12390y;

    /* renamed from: z  reason: collision with root package name */
    private int f12391z;

    /* loaded from: classes2.dex */
    public enum FixedPixel {
        CENTER,
        TOP_LEFT,
        BOTTOM_RIGHT
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public enum State {
        NONE,
        DRAG,
        ZOOM,
        FLING,
        ANIMATE_ZOOM
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f12392a;

        static {
            int[] iArr = new int[ImageView.ScaleType.values().length];
            f12392a = iArr;
            try {
                iArr[ImageView.ScaleType.CENTER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f12392a[ImageView.ScaleType.CENTER_CROP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f12392a[ImageView.ScaleType.CENTER_INSIDE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f12392a[ImageView.ScaleType.FIT_CENTER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f12392a[ImageView.ScaleType.FIT_START.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f12392a[ImageView.ScaleType.FIT_END.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f12392a[ImageView.ScaleType.FIT_XY.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public class b {

        /* renamed from: a  reason: collision with root package name */
        OverScroller f12393a;

        b(Context context) {
            this.f12393a = new OverScroller(context);
        }

        boolean a() {
            this.f12393a.computeScrollOffset();
            return this.f12393a.computeScrollOffset();
        }

        void b(int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
            this.f12393a.fling(i10, i11, i12, i13, i14, i15, i16, i17);
        }

        void c(boolean z10) {
            this.f12393a.forceFinished(z10);
        }

        int d() {
            return this.f12393a.getCurrX();
        }

        int e() {
            return this.f12393a.getCurrY();
        }

        public boolean f() {
            return this.f12393a.isFinished();
        }
    }

    /* loaded from: classes2.dex */
    private class c implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        private long f12395a;

        /* renamed from: b  reason: collision with root package name */
        private float f12396b;

        /* renamed from: c  reason: collision with root package name */
        private float f12397c;

        /* renamed from: d  reason: collision with root package name */
        private float f12398d;

        /* renamed from: e  reason: collision with root package name */
        private float f12399e;

        /* renamed from: f  reason: collision with root package name */
        private boolean f12400f;

        /* renamed from: g  reason: collision with root package name */
        private AccelerateDecelerateInterpolator f12401g = new AccelerateDecelerateInterpolator();

        /* renamed from: h  reason: collision with root package name */
        private PointF f12402h;

        /* renamed from: i  reason: collision with root package name */
        private PointF f12403i;

        c(float f10, float f11, float f12, boolean z10) {
            TouchImageView.this.setState(State.ANIMATE_ZOOM);
            this.f12395a = System.currentTimeMillis();
            this.f12396b = TouchImageView.this.f12366a;
            this.f12397c = f10;
            this.f12400f = z10;
            PointF T = TouchImageView.this.T(f11, f12, false);
            float f13 = T.x;
            this.f12398d = f13;
            float f14 = T.y;
            this.f12399e = f14;
            this.f12402h = TouchImageView.this.S(f13, f14);
            this.f12403i = new PointF(TouchImageView.this.f12389x / 2, TouchImageView.this.f12390y / 2);
        }

        private double a(float f10) {
            float f11 = this.f12396b;
            return (f11 + (f10 * (this.f12397c - f11))) / TouchImageView.this.f12366a;
        }

        private float b() {
            return this.f12401g.getInterpolation(Math.min(1.0f, ((float) (System.currentTimeMillis() - this.f12395a)) / 500.0f));
        }

        private void c(float f10) {
            PointF pointF = this.f12402h;
            float f11 = pointF.x;
            PointF pointF2 = this.f12403i;
            float f12 = f11 + ((pointF2.x - f11) * f10);
            float f13 = pointF.y;
            float f14 = f13 + (f10 * (pointF2.y - f13));
            PointF S = TouchImageView.this.S(this.f12398d, this.f12399e);
            TouchImageView.this.f12367b.postTranslate(f12 - S.x, f14 - S.y);
        }

        @Override // java.lang.Runnable
        public void run() {
            if (TouchImageView.this.getDrawable() == null) {
                TouchImageView.this.setState(State.NONE);
                return;
            }
            float b10 = b();
            TouchImageView.this.O(a(b10), this.f12398d, this.f12399e, this.f12400f);
            c(b10);
            TouchImageView.this.F();
            TouchImageView touchImageView = TouchImageView.this;
            touchImageView.setImageMatrix(touchImageView.f12367b);
            TouchImageView.n(TouchImageView.this);
            if (b10 < 1.0f) {
                TouchImageView.this.C(this);
            } else {
                TouchImageView.this.setState(State.NONE);
            }
        }
    }

    /* loaded from: classes2.dex */
    private class d implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        b f12405a;

        /* renamed from: b  reason: collision with root package name */
        int f12406b;

        /* renamed from: c  reason: collision with root package name */
        int f12407c;

        d(int i10, int i11) {
            int i12;
            int i13;
            int i14;
            int i15;
            TouchImageView.this.setState(State.FLING);
            this.f12405a = new b(TouchImageView.this.f12382q);
            TouchImageView.this.f12367b.getValues(TouchImageView.this.f12381p);
            int i16 = (int) TouchImageView.this.f12381p[2];
            int i17 = (int) TouchImageView.this.f12381p[5];
            if (TouchImageView.this.getImageWidth() > TouchImageView.this.f12389x) {
                i12 = TouchImageView.this.f12389x - ((int) TouchImageView.this.getImageWidth());
                i13 = 0;
            } else {
                i12 = i16;
                i13 = i12;
            }
            if (TouchImageView.this.getImageHeight() > TouchImageView.this.f12390y) {
                i14 = TouchImageView.this.f12390y - ((int) TouchImageView.this.getImageHeight());
                i15 = 0;
            } else {
                i14 = i17;
                i15 = i14;
            }
            this.f12405a.b(i16, i17, i10, i11, i12, i13, i14, i15);
            this.f12406b = i16;
            this.f12407c = i17;
        }

        public void a() {
            if (this.f12405a != null) {
                TouchImageView.this.setState(State.NONE);
                this.f12405a.c(true);
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            TouchImageView.n(TouchImageView.this);
            if (this.f12405a.f()) {
                this.f12405a = null;
            } else if (this.f12405a.a()) {
                int d10 = this.f12405a.d();
                int e10 = this.f12405a.e();
                int i10 = d10 - this.f12406b;
                int i11 = e10 - this.f12407c;
                this.f12406b = d10;
                this.f12407c = e10;
                TouchImageView.this.f12367b.postTranslate(i10, i11);
                TouchImageView.this.G();
                TouchImageView touchImageView = TouchImageView.this;
                touchImageView.setImageMatrix(touchImageView.f12367b);
                TouchImageView.this.C(this);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public class e extends GestureDetector.SimpleOnGestureListener {
        private e() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onDoubleTap(MotionEvent motionEvent) {
            boolean z10 = false;
            if (!TouchImageView.this.J()) {
                return false;
            }
            if (TouchImageView.this.H != null) {
                z10 = TouchImageView.this.H.onDoubleTap(motionEvent);
            }
            if (TouchImageView.this.f12373h == State.NONE) {
                TouchImageView.this.C(new c(TouchImageView.this.f12366a == TouchImageView.this.f12375j ? TouchImageView.this.f12378m : TouchImageView.this.f12375j, motionEvent.getX(), motionEvent.getY(), false));
                return true;
            }
            return z10;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onDoubleTapEvent(MotionEvent motionEvent) {
            if (TouchImageView.this.H != null) {
                return TouchImageView.this.H.onDoubleTapEvent(motionEvent);
            }
            return false;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f10, float f11) {
            if (TouchImageView.this.f12383r != null) {
                TouchImageView.this.f12383r.a();
            }
            TouchImageView touchImageView = TouchImageView.this;
            touchImageView.f12383r = new d((int) f10, (int) f11);
            TouchImageView touchImageView2 = TouchImageView.this;
            touchImageView2.C(touchImageView2.f12383r);
            return super.onFling(motionEvent, motionEvent2, f10, f11);
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public void onLongPress(MotionEvent motionEvent) {
            TouchImageView.this.performLongClick();
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onSingleTapConfirmed(MotionEvent motionEvent) {
            if (TouchImageView.this.H != null) {
                return TouchImageView.this.H.onSingleTapConfirmed(motionEvent);
            }
            return TouchImageView.this.performClick();
        }

        /* synthetic */ e(TouchImageView touchImageView, a aVar) {
            this();
        }
    }

    /* loaded from: classes2.dex */
    public interface f {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public class h extends ScaleGestureDetector.SimpleOnScaleGestureListener {
        private h() {
        }

        @Override // android.view.ScaleGestureDetector.SimpleOnScaleGestureListener, android.view.ScaleGestureDetector.OnScaleGestureListener
        public boolean onScale(ScaleGestureDetector scaleGestureDetector) {
            TouchImageView.this.O(scaleGestureDetector.getScaleFactor(), scaleGestureDetector.getFocusX(), scaleGestureDetector.getFocusY(), true);
            TouchImageView.n(TouchImageView.this);
            return true;
        }

        @Override // android.view.ScaleGestureDetector.SimpleOnScaleGestureListener, android.view.ScaleGestureDetector.OnScaleGestureListener
        public boolean onScaleBegin(ScaleGestureDetector scaleGestureDetector) {
            TouchImageView.this.setState(State.ZOOM);
            return true;
        }

        @Override // android.view.ScaleGestureDetector.SimpleOnScaleGestureListener, android.view.ScaleGestureDetector.OnScaleGestureListener
        public void onScaleEnd(ScaleGestureDetector scaleGestureDetector) {
            super.onScaleEnd(scaleGestureDetector);
            TouchImageView.this.setState(State.NONE);
            float f10 = TouchImageView.this.f12366a;
            boolean z10 = true;
            if (TouchImageView.this.f12366a > TouchImageView.this.f12378m) {
                f10 = TouchImageView.this.f12378m;
            } else if (TouchImageView.this.f12366a < TouchImageView.this.f12375j) {
                f10 = TouchImageView.this.f12375j;
            } else {
                z10 = false;
            }
            float f11 = f10;
            if (z10) {
                TouchImageView touchImageView = TouchImageView.this;
                TouchImageView.this.C(new c(f11, touchImageView.f12389x / 2, TouchImageView.this.f12390y / 2, true));
            }
        }

        /* synthetic */ h(TouchImageView touchImageView, a aVar) {
            this();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public class i {

        /* renamed from: a  reason: collision with root package name */
        float f12413a;

        /* renamed from: b  reason: collision with root package name */
        float f12414b;

        /* renamed from: c  reason: collision with root package name */
        float f12415c;

        /* renamed from: d  reason: collision with root package name */
        ImageView.ScaleType f12416d;

        i(float f10, float f11, float f12, ImageView.ScaleType scaleType) {
            this.f12413a = f10;
            this.f12414b = f11;
            this.f12415c = f12;
            this.f12416d = scaleType;
        }
    }

    public TouchImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void C(Runnable runnable) {
        postOnAnimation(runnable);
    }

    private void D(Context context, AttributeSet attributeSet, int i10) {
        this.f12382q = context;
        super.setClickable(true);
        this.f12384s = getResources().getConfiguration().orientation;
        this.F = new ScaleGestureDetector(context, new h(this, null));
        this.G = new GestureDetector(context, new e(this, null));
        this.f12367b = new Matrix();
        this.f12368c = new Matrix();
        this.f12381p = new float[9];
        this.f12366a = 1.0f;
        if (this.f12385t == null) {
            this.f12385t = ImageView.ScaleType.FIT_CENTER;
        }
        this.f12375j = 1.0f;
        this.f12378m = 3.0f;
        this.f12379n = 1.0f * 0.75f;
        this.f12380o = 3.0f * 1.25f;
        setImageMatrix(this.f12367b);
        setScaleType(ImageView.ScaleType.MATRIX);
        setState(State.NONE);
        this.f12387v = false;
        super.setOnTouchListener(new g(this, null));
        setZoomEnabled(true);
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00c7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void E() {
        /*
            Method dump skipped, instructions count: 320
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cv.docscanner.views.TouchImageView.E():void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void F() {
        G();
        this.f12367b.getValues(this.f12381p);
        float imageWidth = getImageWidth();
        int i10 = this.f12389x;
        if (imageWidth < i10) {
            this.f12381p[2] = (i10 - getImageWidth()) / 2.0f;
        }
        float imageHeight = getImageHeight();
        int i11 = this.f12390y;
        if (imageHeight < i11) {
            this.f12381p[5] = (i11 - getImageHeight()) / 2.0f;
        }
        this.f12367b.setValues(this.f12381p);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void G() {
        this.f12367b.getValues(this.f12381p);
        float[] fArr = this.f12381p;
        float f10 = fArr[2];
        float f11 = fArr[5];
        float I = I(f10, this.f12389x, getImageWidth());
        float I2 = I(f11, this.f12390y, getImageHeight());
        if (I != 0.0f || I2 != 0.0f) {
            this.f12367b.postTranslate(I, I2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float H(float f10, float f11, float f12) {
        if (f12 <= f11) {
            return 0.0f;
        }
        return f10;
    }

    private float I(float f10, float f11, float f12) {
        float f13;
        float f14;
        if (f12 <= f11) {
            f14 = f11 - f12;
            f13 = 0.0f;
        } else {
            f13 = f11 - f12;
            f14 = 0.0f;
        }
        if (f10 < f13) {
            return (-f10) + f13;
        }
        if (f10 <= f14) {
            return 0.0f;
        }
        return (-f10) + f14;
    }

    private float L(float f10, float f11, float f12, int i10, int i11, int i12, FixedPixel fixedPixel) {
        float f13 = i11;
        float f14 = 0.5f;
        if (f12 < f13) {
            return (f13 - (i12 * this.f12381p[0])) * 0.5f;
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
    public void O(double d10, float f10, float f11, boolean z10) {
        float f12;
        float f13;
        if (z10) {
            f12 = this.f12379n;
            f13 = this.f12380o;
        } else {
            f12 = this.f12375j;
            f13 = this.f12378m;
        }
        float f14 = this.f12366a;
        float f15 = (float) (f14 * d10);
        this.f12366a = f15;
        if (f15 > f13) {
            this.f12366a = f13;
            d10 = f13 / f14;
        } else if (f15 < f12) {
            this.f12366a = f12;
            d10 = f12 / f14;
        }
        float f16 = (float) d10;
        this.f12367b.postScale(f16, f16, f10, f11);
        F();
    }

    private int P(int i10, int i11, int i12) {
        if (i10 != Integer.MIN_VALUE) {
            if (i10 == 0) {
                return i12;
            }
            return i11;
        }
        return Math.min(i12, i11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public PointF S(float f10, float f11) {
        this.f12367b.getValues(this.f12381p);
        return new PointF(this.f12381p[2] + (getImageWidth() * (f10 / getDrawable().getIntrinsicWidth())), this.f12381p[5] + (getImageHeight() * (f11 / getDrawable().getIntrinsicHeight())));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public PointF T(float f10, float f11, boolean z10) {
        this.f12367b.getValues(this.f12381p);
        float intrinsicWidth = getDrawable().getIntrinsicWidth();
        float intrinsicHeight = getDrawable().getIntrinsicHeight();
        float[] fArr = this.f12381p;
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

    /* JADX INFO: Access modifiers changed from: private */
    public float getImageHeight() {
        return this.C * this.f12366a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float getImageWidth() {
        return this.B * this.f12366a;
    }

    static /* synthetic */ f n(TouchImageView touchImageView) {
        touchImageView.getClass();
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setState(State state) {
        this.f12373h = state;
    }

    public boolean J() {
        return this.f12369d;
    }

    public boolean K() {
        if (this.f12366a != 1.0f) {
            return true;
        }
        return false;
    }

    public void M() {
        this.f12366a = 1.0f;
        E();
    }

    public void N() {
        Matrix matrix = this.f12367b;
        if (matrix != null && this.f12390y != 0 && this.f12389x != 0) {
            matrix.getValues(this.f12381p);
            this.f12368c.setValues(this.f12381p);
            this.E = this.C;
            this.D = this.B;
            this.A = this.f12390y;
            this.f12391z = this.f12389x;
        }
    }

    public void Q(float f10, float f11, float f12) {
        R(f10, f11, f12, this.f12385t);
    }

    public void R(float f10, float f11, float f12, ImageView.ScaleType scaleType) {
        if (!this.f12387v) {
            this.f12388w = new i(f10, f11, f12, scaleType);
            return;
        }
        if (this.f12374i == -1.0f) {
            setMinZoom(-1.0f);
            float f13 = this.f12366a;
            float f14 = this.f12375j;
            if (f13 < f14) {
                this.f12366a = f14;
            }
        }
        if (scaleType != this.f12385t) {
            setScaleType(scaleType);
        }
        M();
        O(f10, this.f12389x / 2, this.f12390y / 2, true);
        this.f12367b.getValues(this.f12381p);
        this.f12381p[2] = -((f11 * getImageWidth()) - (this.f12389x * 0.5f));
        this.f12381p[5] = -((f12 * getImageHeight()) - (this.f12390y * 0.5f));
        this.f12367b.setValues(this.f12381p);
        G();
        setImageMatrix(this.f12367b);
    }

    @Override // android.view.View
    public boolean canScrollHorizontally(int i10) {
        this.f12367b.getValues(this.f12381p);
        float f10 = this.f12381p[2];
        if (getImageWidth() < this.f12389x) {
            return false;
        }
        if (f10 >= -1.0f && i10 < 0) {
            return false;
        }
        if (Math.abs(f10) + this.f12389x + 1.0f >= getImageWidth() && i10 > 0) {
            return false;
        }
        return true;
    }

    @Override // android.view.View
    public boolean canScrollVertically(int i10) {
        this.f12367b.getValues(this.f12381p);
        float f10 = this.f12381p[5];
        if (getImageHeight() < this.f12390y) {
            return false;
        }
        if (f10 >= -1.0f && i10 < 0) {
            return false;
        }
        if (Math.abs(f10) + this.f12390y + 1.0f >= getImageHeight() && i10 > 0) {
            return false;
        }
        return true;
    }

    public float getCurrentZoom() {
        return this.f12366a;
    }

    public float getMaxZoom() {
        return this.f12378m;
    }

    public float getMinZoom() {
        return this.f12375j;
    }

    public FixedPixel getOrientationChangeFixedPixel() {
        return this.f12370e;
    }

    @Override // android.widget.ImageView
    public ImageView.ScaleType getScaleType() {
        return this.f12385t;
    }

    public PointF getScrollPosition() {
        Drawable drawable = getDrawable();
        if (drawable == null) {
            return null;
        }
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int intrinsicHeight = drawable.getIntrinsicHeight();
        PointF T = T(this.f12389x / 2, this.f12390y / 2, true);
        T.x /= intrinsicWidth;
        T.y /= intrinsicHeight;
        return T;
    }

    public FixedPixel getViewSizeChangeFixedPixel() {
        return this.f12371f;
    }

    public RectF getZoomedRect() {
        if (this.f12385t != ImageView.ScaleType.FIT_XY) {
            PointF T = T(0.0f, 0.0f, true);
            PointF T2 = T(this.f12389x, this.f12390y, true);
            float intrinsicWidth = getDrawable().getIntrinsicWidth();
            float intrinsicHeight = getDrawable().getIntrinsicHeight();
            return new RectF(T.x / intrinsicWidth, T.y / intrinsicHeight, T2.x / intrinsicWidth, T2.y / intrinsicHeight);
        }
        throw new UnsupportedOperationException("getZoomedRect() not supported with FIT_XY");
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        int i10 = getResources().getConfiguration().orientation;
        if (i10 != this.f12384s) {
            this.f12372g = true;
            this.f12384s = i10;
        }
        N();
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onDraw(Canvas canvas) {
        this.f12387v = true;
        this.f12386u = true;
        i iVar = this.f12388w;
        if (iVar != null) {
            R(iVar.f12413a, iVar.f12414b, iVar.f12415c, iVar.f12416d);
            this.f12388w = null;
        }
        super.onDraw(canvas);
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onMeasure(int i10, int i11) {
        Drawable drawable = getDrawable();
        if (drawable != null && drawable.getIntrinsicWidth() != 0 && drawable.getIntrinsicHeight() != 0) {
            int intrinsicWidth = drawable.getIntrinsicWidth();
            int intrinsicHeight = drawable.getIntrinsicHeight();
            int size = View.MeasureSpec.getSize(i10);
            int mode = View.MeasureSpec.getMode(i10);
            int size2 = View.MeasureSpec.getSize(i11);
            int mode2 = View.MeasureSpec.getMode(i11);
            int P = P(mode, size, intrinsicWidth);
            int P2 = P(mode2, size2, intrinsicHeight);
            if (!this.f12372g) {
                N();
            }
            setMeasuredDimension((P - getPaddingLeft()) - getPaddingRight(), (P2 - getPaddingTop()) - getPaddingBottom());
            return;
        }
        setMeasuredDimension(0, 0);
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (parcelable instanceof Bundle) {
            Bundle bundle = (Bundle) parcelable;
            this.f12366a = bundle.getFloat("saveScale");
            float[] floatArray = bundle.getFloatArray("matrix");
            this.f12381p = floatArray;
            this.f12368c.setValues(floatArray);
            this.E = bundle.getFloat("matchViewHeight");
            this.D = bundle.getFloat("matchViewWidth");
            this.A = bundle.getInt("viewHeight");
            this.f12391z = bundle.getInt("viewWidth");
            this.f12386u = bundle.getBoolean("imageRendered");
            this.f12371f = (FixedPixel) bundle.getSerializable("viewSizeChangeFixedPixel");
            this.f12370e = (FixedPixel) bundle.getSerializable("orientationChangeFixedPixel");
            if (this.f12384s != bundle.getInt(b9.h.f23634n)) {
                this.f12372g = true;
            }
            super.onRestoreInstanceState(bundle.getParcelable("instanceState"));
            return;
        }
        super.onRestoreInstanceState(parcelable);
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        Bundle bundle = new Bundle();
        bundle.putParcelable("instanceState", super.onSaveInstanceState());
        bundle.putInt(b9.h.f23634n, this.f12384s);
        bundle.putFloat("saveScale", this.f12366a);
        bundle.putFloat("matchViewHeight", this.C);
        bundle.putFloat("matchViewWidth", this.B);
        bundle.putInt("viewWidth", this.f12389x);
        bundle.putInt("viewHeight", this.f12390y);
        this.f12367b.getValues(this.f12381p);
        bundle.putFloatArray("matrix", this.f12381p);
        bundle.putBoolean("imageRendered", this.f12386u);
        bundle.putSerializable("viewSizeChangeFixedPixel", this.f12371f);
        bundle.putSerializable("orientationChangeFixedPixel", this.f12370e);
        return bundle;
    }

    @Override // android.view.View
    protected void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        this.f12389x = i10;
        this.f12390y = i11;
        E();
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        this.f12386u = false;
        super.setImageBitmap(bitmap);
        N();
        E();
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        this.f12386u = false;
        super.setImageDrawable(drawable);
        N();
        E();
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageResource(int i10) {
        this.f12386u = false;
        super.setImageResource(i10);
        N();
        E();
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageURI(Uri uri) {
        this.f12386u = false;
        super.setImageURI(uri);
        N();
        E();
    }

    public void setMaxZoom(float f10) {
        this.f12378m = f10;
        this.f12380o = f10 * 1.25f;
        this.f12376k = false;
    }

    public void setMaxZoomRatio(float f10) {
        this.f12377l = f10;
        float f11 = this.f12375j * f10;
        this.f12378m = f11;
        this.f12380o = f11 * 1.25f;
        this.f12376k = true;
    }

    public void setMinZoom(float f10) {
        this.f12374i = f10;
        if (f10 == -1.0f) {
            ImageView.ScaleType scaleType = this.f12385t;
            if (scaleType != ImageView.ScaleType.CENTER && scaleType != ImageView.ScaleType.CENTER_CROP) {
                this.f12375j = 1.0f;
            } else {
                Drawable drawable = getDrawable();
                int intrinsicWidth = drawable.getIntrinsicWidth();
                int intrinsicHeight = drawable.getIntrinsicHeight();
                if (intrinsicWidth > 0 && intrinsicHeight > 0) {
                    float f11 = this.f12389x / intrinsicWidth;
                    float f12 = this.f12390y / intrinsicHeight;
                    if (this.f12385t == ImageView.ScaleType.CENTER) {
                        this.f12375j = Math.min(f11, f12);
                    } else {
                        this.f12375j = Math.min(f11, f12) / Math.max(f11, f12);
                    }
                }
            }
        } else {
            this.f12375j = f10;
        }
        if (this.f12376k) {
            setMaxZoomRatio(this.f12377l);
        }
        this.f12379n = this.f12375j * 0.75f;
    }

    public void setOnDoubleTapListener(GestureDetector.OnDoubleTapListener onDoubleTapListener) {
        this.H = onDoubleTapListener;
    }

    @Override // android.view.View
    public void setOnTouchListener(View.OnTouchListener onTouchListener) {
        this.I = onTouchListener;
    }

    public void setOrientationChangeFixedPixel(FixedPixel fixedPixel) {
        this.f12370e = fixedPixel;
    }

    @Override // android.widget.ImageView
    public void setScaleType(ImageView.ScaleType scaleType) {
        ImageView.ScaleType scaleType2 = ImageView.ScaleType.MATRIX;
        if (scaleType == scaleType2) {
            super.setScaleType(scaleType2);
            return;
        }
        this.f12385t = scaleType;
        if (this.f12387v) {
            setZoom(this);
        }
    }

    public void setViewSizeChangeFixedPixel(FixedPixel fixedPixel) {
        this.f12371f = fixedPixel;
    }

    public void setZoom(float f10) {
        Q(f10, 0.5f, 0.5f);
    }

    public void setZoomEnabled(boolean z10) {
        this.f12369d = z10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public class g implements View.OnTouchListener {

        /* renamed from: a  reason: collision with root package name */
        private PointF f12410a;

        private g() {
            this.f12410a = new PointF();
        }

        /* JADX WARN: Code restructure failed: missing block: B:18:0x005b, code lost:
            if (r1 != 6) goto L12;
         */
        @Override // android.view.View.OnTouchListener
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public boolean onTouch(android.view.View r8, android.view.MotionEvent r9) {
            /*
                r7 = this;
                com.cv.docscanner.views.TouchImageView r0 = com.cv.docscanner.views.TouchImageView.this
                android.graphics.drawable.Drawable r0 = r0.getDrawable()
                if (r0 != 0) goto L11
                com.cv.docscanner.views.TouchImageView r8 = com.cv.docscanner.views.TouchImageView.this
                com.cv.docscanner.views.TouchImageView$State r9 = com.cv.docscanner.views.TouchImageView.State.NONE
                com.cv.docscanner.views.TouchImageView.c(r8, r9)
                r8 = 0
                return r8
            L11:
                com.cv.docscanner.views.TouchImageView r0 = com.cv.docscanner.views.TouchImageView.this
                android.view.ScaleGestureDetector r0 = com.cv.docscanner.views.TouchImageView.d(r0)
                r0.onTouchEvent(r9)
                com.cv.docscanner.views.TouchImageView r0 = com.cv.docscanner.views.TouchImageView.this
                android.view.GestureDetector r0 = com.cv.docscanner.views.TouchImageView.e(r0)
                r0.onTouchEvent(r9)
                android.graphics.PointF r0 = new android.graphics.PointF
                float r1 = r9.getX()
                float r2 = r9.getY()
                r0.<init>(r1, r2)
                com.cv.docscanner.views.TouchImageView r1 = com.cv.docscanner.views.TouchImageView.this
                com.cv.docscanner.views.TouchImageView$State r1 = com.cv.docscanner.views.TouchImageView.y(r1)
                com.cv.docscanner.views.TouchImageView$State r2 = com.cv.docscanner.views.TouchImageView.State.NONE
                r3 = 1
                if (r1 == r2) goto L4f
                com.cv.docscanner.views.TouchImageView r1 = com.cv.docscanner.views.TouchImageView.this
                com.cv.docscanner.views.TouchImageView$State r1 = com.cv.docscanner.views.TouchImageView.y(r1)
                com.cv.docscanner.views.TouchImageView$State r4 = com.cv.docscanner.views.TouchImageView.State.DRAG
                if (r1 == r4) goto L4f
                com.cv.docscanner.views.TouchImageView r1 = com.cv.docscanner.views.TouchImageView.this
                com.cv.docscanner.views.TouchImageView$State r1 = com.cv.docscanner.views.TouchImageView.y(r1)
                com.cv.docscanner.views.TouchImageView$State r4 = com.cv.docscanner.views.TouchImageView.State.FLING
                if (r1 != r4) goto Ld1
            L4f:
                int r1 = r9.getAction()
                if (r1 == 0) goto Lb4
                if (r1 == r3) goto Lae
                r4 = 2
                if (r1 == r4) goto L5e
                r0 = 6
                if (r1 == r0) goto Lae
                goto Ld1
            L5e:
                com.cv.docscanner.views.TouchImageView r1 = com.cv.docscanner.views.TouchImageView.this
                com.cv.docscanner.views.TouchImageView$State r1 = com.cv.docscanner.views.TouchImageView.y(r1)
                com.cv.docscanner.views.TouchImageView$State r2 = com.cv.docscanner.views.TouchImageView.State.DRAG
                if (r1 != r2) goto Ld1
                float r1 = r0.x
                android.graphics.PointF r2 = r7.f12410a
                float r4 = r2.x
                float r1 = r1 - r4
                float r4 = r0.y
                float r2 = r2.y
                float r4 = r4 - r2
                com.cv.docscanner.views.TouchImageView r2 = com.cv.docscanner.views.TouchImageView.this
                int r5 = com.cv.docscanner.views.TouchImageView.f(r2)
                float r5 = (float) r5
                com.cv.docscanner.views.TouchImageView r6 = com.cv.docscanner.views.TouchImageView.this
                float r6 = com.cv.docscanner.views.TouchImageView.g(r6)
                float r1 = com.cv.docscanner.views.TouchImageView.h(r2, r1, r5, r6)
                com.cv.docscanner.views.TouchImageView r2 = com.cv.docscanner.views.TouchImageView.this
                int r5 = com.cv.docscanner.views.TouchImageView.i(r2)
                float r5 = (float) r5
                com.cv.docscanner.views.TouchImageView r6 = com.cv.docscanner.views.TouchImageView.this
                float r6 = com.cv.docscanner.views.TouchImageView.j(r6)
                float r2 = com.cv.docscanner.views.TouchImageView.h(r2, r4, r5, r6)
                com.cv.docscanner.views.TouchImageView r4 = com.cv.docscanner.views.TouchImageView.this
                android.graphics.Matrix r4 = com.cv.docscanner.views.TouchImageView.k(r4)
                r4.postTranslate(r1, r2)
                com.cv.docscanner.views.TouchImageView r1 = com.cv.docscanner.views.TouchImageView.this
                com.cv.docscanner.views.TouchImageView.l(r1)
                android.graphics.PointF r1 = r7.f12410a
                float r2 = r0.x
                float r0 = r0.y
                r1.set(r2, r0)
                goto Ld1
            Lae:
                com.cv.docscanner.views.TouchImageView r0 = com.cv.docscanner.views.TouchImageView.this
                com.cv.docscanner.views.TouchImageView.c(r0, r2)
                goto Ld1
            Lb4:
                android.graphics.PointF r1 = r7.f12410a
                r1.set(r0)
                com.cv.docscanner.views.TouchImageView r0 = com.cv.docscanner.views.TouchImageView.this
                com.cv.docscanner.views.TouchImageView$d r0 = com.cv.docscanner.views.TouchImageView.v(r0)
                if (r0 == 0) goto Lca
                com.cv.docscanner.views.TouchImageView r0 = com.cv.docscanner.views.TouchImageView.this
                com.cv.docscanner.views.TouchImageView$d r0 = com.cv.docscanner.views.TouchImageView.v(r0)
                r0.a()
            Lca:
                com.cv.docscanner.views.TouchImageView r0 = com.cv.docscanner.views.TouchImageView.this
                com.cv.docscanner.views.TouchImageView$State r1 = com.cv.docscanner.views.TouchImageView.State.DRAG
                com.cv.docscanner.views.TouchImageView.c(r0, r1)
            Ld1:
                com.cv.docscanner.views.TouchImageView r0 = com.cv.docscanner.views.TouchImageView.this
                android.graphics.Matrix r1 = com.cv.docscanner.views.TouchImageView.k(r0)
                r0.setImageMatrix(r1)
                com.cv.docscanner.views.TouchImageView r0 = com.cv.docscanner.views.TouchImageView.this
                android.view.View$OnTouchListener r0 = com.cv.docscanner.views.TouchImageView.m(r0)
                if (r0 == 0) goto Leb
                com.cv.docscanner.views.TouchImageView r0 = com.cv.docscanner.views.TouchImageView.this
                android.view.View$OnTouchListener r0 = com.cv.docscanner.views.TouchImageView.m(r0)
                r0.onTouch(r8, r9)
            Leb:
                com.cv.docscanner.views.TouchImageView r8 = com.cv.docscanner.views.TouchImageView.this
                com.cv.docscanner.views.TouchImageView.n(r8)
                return r3
            */
            throw new UnsupportedOperationException("Method not decompiled: com.cv.docscanner.views.TouchImageView.g.onTouch(android.view.View, android.view.MotionEvent):boolean");
        }

        /* synthetic */ g(TouchImageView touchImageView, a aVar) {
            this();
        }
    }

    public TouchImageView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        FixedPixel fixedPixel = FixedPixel.CENTER;
        this.f12370e = fixedPixel;
        this.f12371f = fixedPixel;
        this.f12372g = false;
        this.f12376k = false;
        this.H = null;
        this.I = null;
        D(context, attributeSet, i10);
    }

    public void setZoom(TouchImageView touchImageView) {
        PointF scrollPosition = touchImageView.getScrollPosition();
        R(touchImageView.getCurrentZoom(), scrollPosition.x, scrollPosition.y, touchImageView.getScaleType());
    }

    public void setOnTouchImageViewListener(f fVar) {
    }
}
