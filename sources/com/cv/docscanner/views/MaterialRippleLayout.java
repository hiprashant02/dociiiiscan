package com.cv.docscanner.views;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Property;
import android.util.TypedValue;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import android.widget.AdapterView;
import android.widget.FrameLayout;
import com.cv.docscanner.R$styleable;
/* loaded from: classes2.dex */
public class MaterialRippleLayout extends FrameLayout {
    private Property<MaterialRippleLayout, Float> A;
    private Property<MaterialRippleLayout, Integer> B;

    /* renamed from: a  reason: collision with root package name */
    private final Paint f12317a;

    /* renamed from: b  reason: collision with root package name */
    private final Rect f12318b;

    /* renamed from: c  reason: collision with root package name */
    private int f12319c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f12320d;

    /* renamed from: e  reason: collision with root package name */
    private boolean f12321e;

    /* renamed from: f  reason: collision with root package name */
    private int f12322f;

    /* renamed from: g  reason: collision with root package name */
    private int f12323g;

    /* renamed from: h  reason: collision with root package name */
    private int f12324h;

    /* renamed from: i  reason: collision with root package name */
    private boolean f12325i;

    /* renamed from: j  reason: collision with root package name */
    private int f12326j;

    /* renamed from: k  reason: collision with root package name */
    private boolean f12327k;

    /* renamed from: l  reason: collision with root package name */
    private Drawable f12328l;

    /* renamed from: m  reason: collision with root package name */
    private boolean f12329m;

    /* renamed from: n  reason: collision with root package name */
    private float f12330n;

    /* renamed from: o  reason: collision with root package name */
    private AdapterView<?> f12331o;

    /* renamed from: p  reason: collision with root package name */
    private View f12332p;

    /* renamed from: q  reason: collision with root package name */
    private AnimatorSet f12333q;

    /* renamed from: r  reason: collision with root package name */
    private ObjectAnimator f12334r;

    /* renamed from: s  reason: collision with root package name */
    private Point f12335s;

    /* renamed from: t  reason: collision with root package name */
    private Point f12336t;

    /* renamed from: u  reason: collision with root package name */
    private boolean f12337u;

    /* renamed from: v  reason: collision with root package name */
    private boolean f12338v;

    /* renamed from: w  reason: collision with root package name */
    private int f12339w;

    /* renamed from: x  reason: collision with root package name */
    private GestureDetector f12340x;

    /* renamed from: y  reason: collision with root package name */
    private g f12341y;

    /* renamed from: z  reason: collision with root package name */
    private GestureDetector.SimpleOnGestureListener f12342z;

    /* loaded from: classes2.dex */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            MaterialRippleLayout.this.f12332p.setPressed(false);
        }
    }

    /* loaded from: classes2.dex */
    class b extends GestureDetector.SimpleOnGestureListener {
        b() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public void onLongPress(MotionEvent motionEvent) {
            MaterialRippleLayout.this.f12332p.performLongClick();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public class c extends AnimatorListenerAdapter {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Runnable f12345a;

        c(Runnable runnable) {
            this.f12345a = runnable;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (!MaterialRippleLayout.this.f12327k) {
                MaterialRippleLayout.this.setRadius(0.0f);
                MaterialRippleLayout materialRippleLayout = MaterialRippleLayout.this;
                materialRippleLayout.setRippleAlpha(Integer.valueOf(materialRippleLayout.f12324h));
            }
            if (this.f12345a != null && MaterialRippleLayout.this.f12325i) {
                this.f12345a.run();
            }
            MaterialRippleLayout.this.f12332p.setPressed(false);
        }
    }

    /* loaded from: classes2.dex */
    class d extends Property<MaterialRippleLayout, Float> {
        d(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* renamed from: a */
        public Float get(MaterialRippleLayout materialRippleLayout) {
            return Float.valueOf(materialRippleLayout.getRadius());
        }

        @Override // android.util.Property
        /* renamed from: b */
        public void set(MaterialRippleLayout materialRippleLayout, Float f10) {
            materialRippleLayout.setRadius(f10.floatValue());
        }
    }

    /* loaded from: classes2.dex */
    class e extends Property<MaterialRippleLayout, Integer> {
        e(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* renamed from: a */
        public Integer get(MaterialRippleLayout materialRippleLayout) {
            return Integer.valueOf(materialRippleLayout.getRippleAlpha());
        }

        @Override // android.util.Property
        /* renamed from: b */
        public void set(MaterialRippleLayout materialRippleLayout, Integer num) {
            materialRippleLayout.setRippleAlpha(num);
        }
    }

    /* loaded from: classes2.dex */
    private class f implements Runnable {
        private f() {
        }

        /* JADX WARN: Type inference failed for: r1v3, types: [android.widget.Adapter] */
        private void a(AdapterView<?> adapterView) {
            long j10;
            int positionForView = adapterView.getPositionForView(MaterialRippleLayout.this);
            if (adapterView.getAdapter() != null) {
                j10 = adapterView.getAdapter().getItemId(positionForView);
            } else {
                j10 = 0;
            }
            if (positionForView != -1) {
                adapterView.performItemClick(MaterialRippleLayout.this, positionForView, j10);
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            if (MaterialRippleLayout.this.getParent() instanceof AdapterView) {
                a((AdapterView) MaterialRippleLayout.this.getParent());
            } else if (MaterialRippleLayout.this.f12329m) {
                a(MaterialRippleLayout.this.r());
            } else {
                MaterialRippleLayout.this.f12332p.performClick();
            }
        }

        /* synthetic */ f(MaterialRippleLayout materialRippleLayout, a aVar) {
            this();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public final class g implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        private final MotionEvent f12350a;

        public g(MotionEvent motionEvent) {
            this.f12350a = motionEvent;
        }

        @Override // java.lang.Runnable
        public void run() {
            MaterialRippleLayout.this.f12338v = false;
            MaterialRippleLayout.this.f12332p.onTouchEvent(this.f12350a);
            MaterialRippleLayout.this.f12332p.setPressed(true);
            if (MaterialRippleLayout.this.f12321e) {
                MaterialRippleLayout.this.u();
            }
        }
    }

    public MaterialRippleLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private float getEndRadius() {
        float f10;
        float f11;
        int width = getWidth();
        int height = getHeight();
        int i10 = width / 2;
        int i11 = height / 2;
        Point point = this.f12335s;
        int i12 = point.x;
        if (i10 > i12) {
            f10 = width - i12;
        } else {
            f10 = i12;
        }
        int i13 = point.y;
        if (i11 > i13) {
            f11 = height - i13;
        } else {
            f11 = i13;
        }
        return ((float) Math.sqrt(Math.pow(f10, 2.0d) + Math.pow(f11, 2.0d))) * 1.2f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float getRadius() {
        return this.f12330n;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getRippleAlpha() {
        return this.f12317a.getAlpha();
    }

    private boolean n() {
        boolean z10;
        if (!this.f12329m) {
            return false;
        }
        int positionForView = r().getPositionForView(this);
        if (positionForView != this.f12339w) {
            z10 = true;
        } else {
            z10 = false;
        }
        this.f12339w = positionForView;
        if (z10) {
            p();
            o();
            this.f12332p.setPressed(false);
            setRadius(0.0f);
        }
        return z10;
    }

    private void o() {
        AnimatorSet animatorSet = this.f12333q;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.f12333q.removeAllListeners();
        }
        ObjectAnimator objectAnimator = this.f12334r;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
    }

    private void p() {
        g gVar = this.f12341y;
        if (gVar != null) {
            removeCallbacks(gVar);
            this.f12338v = false;
        }
    }

    private static float q(Resources resources, float f10) {
        return TypedValue.applyDimension(1, f10, resources.getDisplayMetrics());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public AdapterView<?> r() {
        AdapterView<?> adapterView = this.f12331o;
        if (adapterView != null) {
            return adapterView;
        }
        ViewParent parent = getParent();
        while (!(parent instanceof AdapterView)) {
            try {
                parent = parent.getParent();
            } catch (NullPointerException unused) {
                throw new RuntimeException("Could not find a parent AdapterView");
            }
        }
        AdapterView<?> adapterView2 = (AdapterView) parent;
        this.f12331o = adapterView2;
        return adapterView2;
    }

    private boolean s() {
        for (ViewParent parent = getParent(); parent != null && (parent instanceof ViewGroup); parent = parent.getParent()) {
            if (((ViewGroup) parent).shouldDelayChildPressedState()) {
                return true;
            }
        }
        return false;
    }

    private void setDefaultRippleAlpha(int i10) {
        this.f12324h = i10;
        this.f12317a.setAlpha(i10);
        invalidate();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setRadius(float f10) {
        this.f12330n = f10;
        invalidate();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setRippleAlpha(Integer num) {
        this.f12317a.setAlpha(num.intValue());
        invalidate();
    }

    private void setRippleBackground(int i10) {
        ColorDrawable colorDrawable = new ColorDrawable(i10);
        this.f12328l = colorDrawable;
        colorDrawable.setBounds(this.f12318b);
        invalidate();
    }

    private void setRippleColor(int i10) {
        this.f12319c = i10;
        this.f12317a.setColor(i10);
        this.f12317a.setAlpha(this.f12324h);
        invalidate();
    }

    private void setRippleDelayClick(boolean z10) {
        this.f12325i = z10;
    }

    private void setRippleDiameter(int i10) {
        this.f12322f = i10;
    }

    private void setRippleDuration(int i10) {
        this.f12323g = i10;
    }

    private void setRippleFadeDuration(int i10) {
        this.f12326j = i10;
    }

    private void setRippleHover(boolean z10) {
        this.f12321e = z10;
    }

    private void setRippleInAdapter(boolean z10) {
        this.f12329m = z10;
    }

    private void setRippleOverlay(boolean z10) {
        this.f12320d = z10;
    }

    private void setRipplePersistent(boolean z10) {
        this.f12327k = z10;
    }

    private void t() {
        if (this.f12329m) {
            this.f12339w = r().getPositionForView(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void u() {
        if (this.f12337u) {
            return;
        }
        ObjectAnimator objectAnimator = this.f12334r;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
        ObjectAnimator duration = ObjectAnimator.ofFloat(this, this.A, this.f12322f, (float) (Math.sqrt(Math.pow(getWidth(), 2.0d) + Math.pow(getHeight(), 2.0d)) * 1.2000000476837158d)).setDuration(2500L);
        this.f12334r = duration;
        duration.setInterpolator(new LinearInterpolator());
        this.f12334r.start();
    }

    private void v(Runnable runnable) {
        if (this.f12337u) {
            return;
        }
        float endRadius = getEndRadius();
        o();
        AnimatorSet animatorSet = new AnimatorSet();
        this.f12333q = animatorSet;
        animatorSet.addListener(new c(runnable));
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this, this.A, this.f12330n, endRadius);
        ofFloat.setDuration(this.f12323g);
        ofFloat.setInterpolator(new DecelerateInterpolator());
        ObjectAnimator ofInt = ObjectAnimator.ofInt(this, this.B, this.f12324h, 0);
        ofInt.setDuration(this.f12326j);
        ofInt.setInterpolator(new AccelerateInterpolator());
        ofInt.setStartDelay((this.f12323g - this.f12326j) - 50);
        if (this.f12327k) {
            this.f12333q.play(ofFloat);
        } else if (getRadius() > endRadius) {
            ofInt.setStartDelay(0L);
            this.f12333q.play(ofInt);
        } else {
            this.f12333q.playTogether(ofFloat, ofInt);
        }
        this.f12333q.start();
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i10, ViewGroup.LayoutParams layoutParams) {
        if (getChildCount() <= 0) {
            this.f12332p = view;
            super.addView(view, i10, layoutParams);
            return;
        }
        throw new IllegalStateException("MaterialRippleLayout can host only one child");
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        boolean n10 = n();
        if (this.f12320d) {
            if (!n10) {
                this.f12328l.draw(canvas);
            }
            super.draw(canvas);
            if (!n10) {
                Point point = this.f12335s;
                canvas.drawCircle(point.x, point.y, this.f12330n, this.f12317a);
                return;
            }
            return;
        }
        if (!n10) {
            this.f12328l.draw(canvas);
            Point point2 = this.f12335s;
            canvas.drawCircle(point2.x, point2.y, this.f12330n, this.f12317a);
        }
        super.draw(canvas);
    }

    public <T extends View> T getChildView() {
        return (T) this.f12332p;
    }

    @Override // android.view.View
    public boolean isInEditMode() {
        return true;
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return true;
    }

    @Override // android.view.View
    protected void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        this.f12318b.set(0, 0, i10, i11);
        this.f12328l.setBounds(this.f12318b);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean onTouchEvent = super.onTouchEvent(motionEvent);
        if (isEnabled() && this.f12332p.isEnabled()) {
            boolean contains = this.f12318b.contains((int) motionEvent.getX(), (int) motionEvent.getY());
            if (contains) {
                Point point = this.f12336t;
                Point point2 = this.f12335s;
                point.set(point2.x, point2.y);
                this.f12335s.set((int) motionEvent.getX(), (int) motionEvent.getY());
            }
            if (this.f12340x.onTouchEvent(motionEvent)) {
                return true;
            }
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked != 0) {
                if (actionMasked != 1) {
                    if (actionMasked != 2) {
                        if (actionMasked == 3) {
                            if (this.f12329m) {
                                Point point3 = this.f12335s;
                                Point point4 = this.f12336t;
                                point3.set(point4.x, point4.y);
                                this.f12336t = new Point();
                            }
                            this.f12332p.onTouchEvent(motionEvent);
                            if (this.f12321e) {
                                if (!this.f12338v) {
                                    v(null);
                                }
                            } else {
                                this.f12332p.setPressed(false);
                            }
                            p();
                        }
                    } else {
                        if (this.f12321e) {
                            if (contains && !this.f12337u) {
                                invalidate();
                            } else if (!contains) {
                                v(null);
                            }
                        }
                        if (!contains) {
                            p();
                            ObjectAnimator objectAnimator = this.f12334r;
                            if (objectAnimator != null) {
                                objectAnimator.cancel();
                            }
                            this.f12332p.onTouchEvent(motionEvent);
                            this.f12337u = true;
                        }
                    }
                } else {
                    Runnable fVar = new f(this, null);
                    if (this.f12338v) {
                        this.f12332p.setPressed(true);
                        postDelayed(new a(), ViewConfiguration.getPressedStateDuration());
                    }
                    if (contains) {
                        v(fVar);
                    } else if (!this.f12321e) {
                        setRadius(0.0f);
                    }
                    if (!this.f12325i && contains) {
                        fVar.run();
                    }
                    p();
                }
            } else {
                t();
                this.f12337u = false;
                if (s()) {
                    p();
                    this.f12338v = true;
                    g gVar = new g(motionEvent);
                    this.f12341y = gVar;
                    postDelayed(gVar, ViewConfiguration.getTapTimeout());
                } else {
                    this.f12332p.onTouchEvent(motionEvent);
                    this.f12332p.setPressed(true);
                    if (this.f12321e) {
                        u();
                    }
                }
            }
            return true;
        }
        return onTouchEvent;
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        View view = this.f12332p;
        if (view != null) {
            view.setOnClickListener(onClickListener);
            return;
        }
        throw new IllegalStateException("MaterialRippleLayout must have a child view to handle clicks");
    }

    public MaterialRippleLayout(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        Paint paint = new Paint(1);
        this.f12317a = paint;
        this.f12318b = new Rect();
        this.f12335s = new Point();
        this.f12336t = new Point();
        this.f12342z = new b();
        this.A = new d(Float.class, "radius");
        this.B = new e(Integer.class, "rippleAlpha");
        setWillNotDraw(false);
        this.f12340x = new GestureDetector(context, this.f12342z);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.MaterialRippleLayout);
        this.f12319c = obtainStyledAttributes.getColor(0, -16777216);
        this.f12322f = obtainStyledAttributes.getDimensionPixelSize(4, (int) q(getResources(), 35.0f));
        this.f12320d = obtainStyledAttributes.getBoolean(9, false);
        this.f12321e = obtainStyledAttributes.getBoolean(7, true);
        this.f12323g = obtainStyledAttributes.getInt(5, 350);
        this.f12324h = (int) (obtainStyledAttributes.getFloat(1, 0.2f) * 255.0f);
        this.f12325i = obtainStyledAttributes.getBoolean(3, true);
        this.f12326j = obtainStyledAttributes.getInteger(6, 75);
        this.f12328l = new ColorDrawable(obtainStyledAttributes.getColor(2, 0));
        this.f12327k = obtainStyledAttributes.getBoolean(10, false);
        this.f12329m = obtainStyledAttributes.getBoolean(8, false);
        obtainStyledAttributes.recycle();
        paint.setColor(this.f12319c);
        paint.setAlpha(this.f12324h);
    }
}
