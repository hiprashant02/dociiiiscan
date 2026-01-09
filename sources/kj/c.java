package kj;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.PointF;
import android.graphics.RectF;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import io.github.douglasjunior.androidSimpleTooltip.R$color;
import io.github.douglasjunior.androidSimpleTooltip.R$dimen;
import io.github.douglasjunior.androidSimpleTooltip.R$integer;
import io.github.douglasjunior.androidSimpleTooltip.R$style;
/* compiled from: SimpleTooltip.java */
/* loaded from: classes5.dex */
public class c implements PopupWindow.OnDismissListener {
    private static final String R = "c";
    private static final int S = R$style.simpletooltip_default;
    private static final int T = R$color.simpletooltip_background;
    private static final int U = R$color.simpletooltip_text;
    private static final int V = R$color.simpletooltip_arrow;
    private static final int W = R$dimen.simpletooltip_margin;
    private static final int X = R$dimen.simpletooltip_padding;
    private static final int Y = R$dimen.simpletooltip_animation_padding;
    private static final int Z = R$integer.simpletooltip_animation_duration;

    /* renamed from: a0  reason: collision with root package name */
    private static final int f47801a0 = R$dimen.simpletooltip_arrow_width;

    /* renamed from: b0  reason: collision with root package name */
    private static final int f47802b0 = R$dimen.simpletooltip_arrow_height;

    /* renamed from: c0  reason: collision with root package name */
    private static final int f47803c0 = R$dimen.simpletooltip_overlay_offset;
    private final float A;
    private final float B;
    private final long C;
    private final float D;
    private final float E;
    private final boolean F;
    private boolean G;
    private int H;
    private int I;
    private int J;
    private boolean K;
    private final View.OnTouchListener L;
    private final ViewTreeObserver.OnGlobalLayoutListener M;
    private final ViewTreeObserver.OnGlobalLayoutListener N;
    private final ViewTreeObserver.OnGlobalLayoutListener O;
    private final ViewTreeObserver.OnGlobalLayoutListener P;
    private final ViewTreeObserver.OnGlobalLayoutListener Q;

    /* renamed from: a  reason: collision with root package name */
    private final Context f47804a;

    /* renamed from: b  reason: collision with root package name */
    private k f47805b;

    /* renamed from: c  reason: collision with root package name */
    private PopupWindow f47806c;

    /* renamed from: d  reason: collision with root package name */
    private final int f47807d;

    /* renamed from: e  reason: collision with root package name */
    private final int f47808e;

    /* renamed from: f  reason: collision with root package name */
    private final boolean f47809f;

    /* renamed from: g  reason: collision with root package name */
    private final boolean f47810g;

    /* renamed from: h  reason: collision with root package name */
    private final boolean f47811h;

    /* renamed from: i  reason: collision with root package name */
    private final View f47812i;

    /* renamed from: j  reason: collision with root package name */
    private View f47813j;

    /* renamed from: k  reason: collision with root package name */
    private final int f47814k;

    /* renamed from: l  reason: collision with root package name */
    private final int f47815l;

    /* renamed from: m  reason: collision with root package name */
    private final CharSequence f47816m;

    /* renamed from: n  reason: collision with root package name */
    private final View f47817n;

    /* renamed from: o  reason: collision with root package name */
    private final boolean f47818o;

    /* renamed from: p  reason: collision with root package name */
    private final float f47819p;

    /* renamed from: q  reason: collision with root package name */
    private final boolean f47820q;

    /* renamed from: r  reason: collision with root package name */
    private final float f47821r;

    /* renamed from: s  reason: collision with root package name */
    private View f47822s;

    /* renamed from: t  reason: collision with root package name */
    private ViewGroup f47823t;

    /* renamed from: u  reason: collision with root package name */
    private final boolean f47824u;

    /* renamed from: v  reason: collision with root package name */
    private ImageView f47825v;

    /* renamed from: w  reason: collision with root package name */
    private final Drawable f47826w;

    /* renamed from: x  reason: collision with root package name */
    private final boolean f47827x;

    /* renamed from: y  reason: collision with root package name */
    private AnimatorSet f47828y;

    /* renamed from: z  reason: collision with root package name */
    private final float f47829z;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SimpleTooltip.java */
    /* loaded from: classes5.dex */
    public class a implements View.OnTouchListener {
        a() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            int x10 = (int) motionEvent.getX();
            int y10 = (int) motionEvent.getY();
            if (!c.this.f47810g && motionEvent.getAction() == 0 && (x10 < 0 || x10 >= c.this.f47813j.getMeasuredWidth() || y10 < 0 || y10 >= c.this.f47813j.getMeasuredHeight())) {
                return true;
            }
            if (!c.this.f47810g && motionEvent.getAction() == 4) {
                return true;
            }
            if (motionEvent.getAction() == 0 && c.this.f47809f) {
                c.this.M();
                return true;
            }
            return false;
        }
    }

    /* compiled from: SimpleTooltip.java */
    /* loaded from: classes5.dex */
    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (c.this.f47823t.isShown()) {
                c.this.f47806c.showAtLocation(c.this.f47823t, 0, c.this.f47823t.getWidth(), c.this.f47823t.getHeight());
            } else {
                Log.e(c.R, "Tooltip cannot be shown, root view is invalid or has been closed.");
            }
        }
    }

    /* compiled from: SimpleTooltip.java */
    /* renamed from: kj.c$c  reason: collision with other inner class name */
    /* loaded from: classes5.dex */
    class View$OnTouchListenerC0613c implements View.OnTouchListener {
        View$OnTouchListenerC0613c() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            return c.this.f47811h;
        }
    }

    /* compiled from: SimpleTooltip.java */
    /* loaded from: classes5.dex */
    class d implements ViewTreeObserver.OnGlobalLayoutListener {
        d() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            PopupWindow popupWindow = c.this.f47806c;
            if (popupWindow != null && !c.this.G) {
                if (c.this.f47821r > 0.0f && c.this.f47812i.getWidth() > c.this.f47821r) {
                    kj.d.h(c.this.f47812i, c.this.f47821r);
                    popupWindow.update(-2, -2);
                    return;
                }
                kj.d.f(popupWindow.getContentView(), this);
                popupWindow.getContentView().getViewTreeObserver().addOnGlobalLayoutListener(c.this.N);
                PointF I = c.this.I();
                popupWindow.setClippingEnabled(true);
                popupWindow.update((int) I.x, (int) I.y, popupWindow.getWidth(), popupWindow.getHeight());
                popupWindow.getContentView().requestLayout();
                c.this.L();
            }
        }
    }

    /* compiled from: SimpleTooltip.java */
    /* loaded from: classes5.dex */
    class e implements ViewTreeObserver.OnGlobalLayoutListener {
        e() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            float f10;
            float f11;
            PopupWindow popupWindow = c.this.f47806c;
            if (popupWindow != null && !c.this.G) {
                kj.d.f(popupWindow.getContentView(), this);
                popupWindow.getContentView().getViewTreeObserver().addOnGlobalLayoutListener(c.this.P);
                popupWindow.getContentView().getViewTreeObserver().addOnGlobalLayoutListener(c.this.O);
                if (c.this.f47824u) {
                    RectF b10 = kj.d.b(c.this.f47817n);
                    RectF b11 = kj.d.b(c.this.f47813j);
                    int i10 = -1;
                    if (c.this.f47808e != 1 && c.this.f47808e != 3) {
                        f11 = c.this.f47813j.getPaddingTop() + kj.d.e(2.0f);
                        float height = ((b11.height() / 2.0f) - (c.this.f47825v.getHeight() / 2.0f)) - (b11.centerY() - b10.centerY());
                        if (height > f11) {
                            if (c.this.f47825v.getHeight() + height + f11 > b11.height()) {
                                f11 = (b11.height() - c.this.f47825v.getHeight()) - f11;
                            } else {
                                f11 = height;
                            }
                        }
                        float left = c.this.f47825v.getLeft();
                        if (c.this.f47808e != 2) {
                            i10 = 1;
                        }
                        f10 = left + i10;
                    } else {
                        float paddingLeft = c.this.f47813j.getPaddingLeft() + kj.d.e(2.0f);
                        float width = ((b11.width() / 2.0f) - (c.this.f47825v.getWidth() / 2.0f)) - (b11.centerX() - b10.centerX());
                        if (width > paddingLeft) {
                            if (c.this.f47825v.getWidth() + width + paddingLeft > b11.width()) {
                                f10 = (b11.width() - c.this.f47825v.getWidth()) - paddingLeft;
                            } else {
                                f10 = width;
                            }
                        } else {
                            f10 = paddingLeft;
                        }
                        float top = c.this.f47825v.getTop();
                        if (c.this.f47808e != 3) {
                            i10 = 1;
                        }
                        f11 = i10 + top;
                    }
                    kj.d.i(c.this.f47825v, (int) f10);
                    kj.d.j(c.this.f47825v, (int) f11);
                }
                popupWindow.getContentView().requestLayout();
            }
        }
    }

    /* compiled from: SimpleTooltip.java */
    /* loaded from: classes5.dex */
    class f implements ViewTreeObserver.OnGlobalLayoutListener {
        f() {
        }

        /*  JADX ERROR: JadxRuntimeException in pass: InlineMethods
            jadx.core.utils.exceptions.JadxRuntimeException: Failed to process method for inline: kj.c.u(kj.c, kj.c$l):kj.c$l
            	at jadx.core.dex.visitors.InlineMethods.processInvokeInsn(InlineMethods.java:76)
            	at jadx.core.dex.visitors.InlineMethods.visit(InlineMethods.java:51)
            Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.isRegister()" because "arg" is null
            	at jadx.core.dex.instructions.args.RegisterArg.sameRegAndSVar(RegisterArg.java:173)
            	at jadx.core.dex.instructions.args.InsnArg.isSameVar(InsnArg.java:269)
            	at jadx.core.dex.visitors.MarkMethodsForInline.isSyntheticAccessPattern(MarkMethodsForInline.java:118)
            	at jadx.core.dex.visitors.MarkMethodsForInline.inlineMth(MarkMethodsForInline.java:86)
            	at jadx.core.dex.visitors.MarkMethodsForInline.process(MarkMethodsForInline.java:53)
            	at jadx.core.dex.visitors.InlineMethods.processInvokeInsn(InlineMethods.java:65)
            	... 1 more
            */
        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            /*
                r2 = this;
                kj.c r0 = kj.c.this
                android.widget.PopupWindow r0 = kj.c.e(r0)
                if (r0 == 0) goto L2d
                kj.c r1 = kj.c.this
                boolean r1 = kj.c.h(r1)
                if (r1 == 0) goto L11
                goto L2d
            L11:
                android.view.View r0 = r0.getContentView()
                kj.d.f(r0, r2)
                kj.c r0 = kj.c.this
                kj.c.t(r0)
                kj.c r0 = kj.c.this
                r1 = 0
                kj.c.u(r0, r1)
                kj.c r0 = kj.c.this
                android.view.View r0 = kj.c.b(r0)
                r1 = 0
                r0.setVisibility(r1)
            L2d:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: kj.c.f.onGlobalLayout():void");
        }
    }

    /* compiled from: SimpleTooltip.java */
    /* loaded from: classes5.dex */
    class g implements ViewTreeObserver.OnGlobalLayoutListener {
        g() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            PopupWindow popupWindow = c.this.f47806c;
            if (popupWindow != null && !c.this.G) {
                kj.d.f(popupWindow.getContentView(), this);
                if (c.this.f47827x) {
                    c.this.Q();
                }
                popupWindow.getContentView().requestLayout();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SimpleTooltip.java */
    /* loaded from: classes5.dex */
    public class h extends AnimatorListenerAdapter {
        h() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (!c.this.G && c.this.O()) {
                animator.start();
            }
        }
    }

    /* compiled from: SimpleTooltip.java */
    /* loaded from: classes5.dex */
    class i implements ViewTreeObserver.OnGlobalLayoutListener {
        i() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (c.this.f47806c != null && !c.this.G && !c.this.f47823t.isShown()) {
                c.this.M();
            }
        }
    }

    /* compiled from: SimpleTooltip.java */
    /* loaded from: classes5.dex */
    public static class j {
        private float A;
        private boolean B;

        /* renamed from: a  reason: collision with root package name */
        private final Context f47839a;

        /* renamed from: e  reason: collision with root package name */
        private View f47843e;

        /* renamed from: h  reason: collision with root package name */
        private View f47846h;

        /* renamed from: n  reason: collision with root package name */
        private float f47852n;

        /* renamed from: p  reason: collision with root package name */
        private Drawable f47854p;

        /* renamed from: u  reason: collision with root package name */
        private k f47859u;

        /* renamed from: v  reason: collision with root package name */
        private long f47860v;

        /* renamed from: w  reason: collision with root package name */
        private int f47861w;

        /* renamed from: x  reason: collision with root package name */
        private int f47862x;

        /* renamed from: y  reason: collision with root package name */
        private int f47863y;

        /* renamed from: z  reason: collision with root package name */
        private float f47864z;

        /* renamed from: b  reason: collision with root package name */
        private boolean f47840b = true;

        /* renamed from: c  reason: collision with root package name */
        private boolean f47841c = true;

        /* renamed from: d  reason: collision with root package name */
        private boolean f47842d = false;

        /* renamed from: f  reason: collision with root package name */
        private int f47844f = 16908308;

        /* renamed from: g  reason: collision with root package name */
        private CharSequence f47845g = "";

        /* renamed from: i  reason: collision with root package name */
        private int f47847i = 4;

        /* renamed from: j  reason: collision with root package name */
        private int f47848j = 80;

        /* renamed from: k  reason: collision with root package name */
        private boolean f47849k = true;

        /* renamed from: l  reason: collision with root package name */
        private float f47850l = -1.0f;

        /* renamed from: m  reason: collision with root package name */
        private boolean f47851m = true;

        /* renamed from: o  reason: collision with root package name */
        private boolean f47853o = true;

        /* renamed from: q  reason: collision with root package name */
        private boolean f47855q = false;

        /* renamed from: r  reason: collision with root package name */
        private float f47856r = -1.0f;

        /* renamed from: s  reason: collision with root package name */
        private float f47857s = -1.0f;

        /* renamed from: t  reason: collision with root package name */
        private float f47858t = -1.0f;
        private int C = 0;
        private int D = -2;
        private int E = -2;
        private boolean F = false;
        private int G = 0;

        public j(Context context) {
            this.f47839a = context;
        }

        private void U() {
            if (this.f47839a != null) {
                if (this.f47846h != null) {
                    return;
                }
                throw new IllegalArgumentException("Anchor view not specified.");
            }
            throw new IllegalArgumentException("Context not specified.");
        }

        static /* synthetic */ l s(j jVar) {
            jVar.getClass();
            return null;
        }

        public j F(View view) {
            this.f47846h = view;
            return this;
        }

        public j G(boolean z10) {
            this.f47855q = z10;
            return this;
        }

        public j H(int i10) {
            this.f47863y = i10;
            return this;
        }

        public j I(int i10) {
            this.f47861w = i10;
            return this;
        }

        public c J() {
            U();
            if (this.f47861w == 0) {
                this.f47861w = kj.d.d(this.f47839a, c.T);
            }
            if (this.G == 0) {
                this.G = -16777216;
            }
            if (this.f47862x == 0) {
                this.f47862x = kj.d.d(this.f47839a, c.U);
            }
            if (this.f47843e == null) {
                TextView textView = new TextView(this.f47839a);
                kj.d.g(textView, c.S);
                textView.setBackgroundColor(this.f47861w);
                textView.setTextColor(this.f47862x);
                this.f47843e = textView;
            }
            if (this.f47863y == 0) {
                this.f47863y = kj.d.d(this.f47839a, c.V);
            }
            if (this.f47856r < 0.0f) {
                this.f47856r = this.f47839a.getResources().getDimension(c.W);
            }
            if (this.f47857s < 0.0f) {
                this.f47857s = this.f47839a.getResources().getDimension(c.X);
            }
            if (this.f47858t < 0.0f) {
                this.f47858t = this.f47839a.getResources().getDimension(c.Y);
            }
            if (this.f47860v == 0) {
                this.f47860v = this.f47839a.getResources().getInteger(c.Z);
            }
            if (this.f47853o) {
                if (this.f47847i == 4) {
                    this.f47847i = kj.d.k(this.f47848j);
                }
                if (this.f47854p == null) {
                    this.f47854p = new kj.a(this.f47863y, this.f47847i);
                }
                if (this.A == 0.0f) {
                    this.A = this.f47839a.getResources().getDimension(c.f47801a0);
                }
                if (this.f47864z == 0.0f) {
                    this.f47864z = this.f47839a.getResources().getDimension(c.f47802b0);
                }
            }
            int i10 = this.C;
            if (i10 < 0 || i10 > 1) {
                this.C = 0;
            }
            if (this.f47850l < 0.0f) {
                this.f47850l = this.f47839a.getResources().getDimension(c.f47803c0);
            }
            return new c(this, null);
        }

        public j K(int i10, int i11) {
            this.f47843e = ((LayoutInflater) this.f47839a.getSystemService("layout_inflater")).inflate(i10, (ViewGroup) null, false);
            this.f47844f = i11;
            return this;
        }

        public j L(boolean z10) {
            this.f47840b = z10;
            return this;
        }

        public j M(boolean z10) {
            this.f47841c = z10;
            return this;
        }

        public j N(int i10) {
            this.f47848j = i10;
            return this;
        }

        public j O(int i10) {
            this.C = i10;
            return this;
        }

        public j P(boolean z10) {
            this.F = z10;
            return this;
        }

        public j Q(boolean z10) {
            this.f47842d = z10;
            return this;
        }

        public j R(k kVar) {
            this.f47859u = kVar;
            return this;
        }

        public j S(CharSequence charSequence) {
            this.f47845g = charSequence;
            return this;
        }

        public j T(boolean z10) {
            this.f47849k = z10;
            return this;
        }
    }

    /* compiled from: SimpleTooltip.java */
    /* loaded from: classes5.dex */
    public interface k {
        void a(c cVar);
    }

    /* compiled from: SimpleTooltip.java */
    /* loaded from: classes5.dex */
    public interface l {
    }

    /* synthetic */ c(j jVar, a aVar) {
        this(jVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public PointF I() {
        PointF pointF = new PointF();
        RectF a10 = kj.d.a(this.f47817n);
        PointF pointF2 = new PointF(a10.centerX(), a10.centerY());
        int i10 = this.f47807d;
        if (i10 != 17) {
            if (i10 != 48) {
                if (i10 != 80) {
                    if (i10 != 8388611) {
                        if (i10 == 8388613) {
                            pointF.x = a10.right + this.f47829z;
                            pointF.y = pointF2.y - (this.f47806c.getContentView().getHeight() / 2.0f);
                        } else {
                            throw new IllegalArgumentException("Gravity must have be CENTER, START, END, TOP or BOTTOM.");
                        }
                    } else {
                        pointF.x = (a10.left - this.f47806c.getContentView().getWidth()) - this.f47829z;
                        pointF.y = pointF2.y - (this.f47806c.getContentView().getHeight() / 2.0f);
                    }
                } else {
                    pointF.x = pointF2.x - (this.f47806c.getContentView().getWidth() / 2.0f);
                    pointF.y = a10.bottom + this.f47829z;
                }
            } else {
                pointF.x = pointF2.x - (this.f47806c.getContentView().getWidth() / 2.0f);
                pointF.y = (a10.top - this.f47806c.getContentView().getHeight()) - this.f47829z;
            }
        } else {
            pointF.x = pointF2.x - (this.f47806c.getContentView().getWidth() / 2.0f);
            pointF.y = pointF2.y - (this.f47806c.getContentView().getHeight() / 2.0f);
        }
        return pointF;
    }

    private void J() {
        int i10;
        float f10;
        LinearLayout.LayoutParams layoutParams;
        View view = this.f47812i;
        if (view instanceof TextView) {
            ((TextView) view).setText(this.f47816m);
        } else {
            TextView textView = (TextView) view.findViewById(this.f47814k);
            if (textView != null) {
                textView.setText(this.f47816m);
            }
        }
        View view2 = this.f47812i;
        float f11 = this.A;
        view2.setPadding((int) f11, (int) f11, (int) f11, (int) f11);
        LinearLayout linearLayout = new LinearLayout(this.f47804a);
        linearLayout.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
        int i11 = this.f47808e;
        if (i11 != 0 && i11 != 2) {
            i10 = 1;
        } else {
            i10 = 0;
        }
        linearLayout.setOrientation(i10);
        if (this.f47827x) {
            f10 = this.B;
        } else {
            f10 = 0.0f;
        }
        int i12 = (int) f10;
        linearLayout.setPadding(i12, i12, i12, i12);
        if (this.f47824u) {
            ImageView imageView = new ImageView(this.f47804a);
            this.f47825v = imageView;
            imageView.setImageDrawable(this.f47826w);
            int i13 = this.f47808e;
            if (i13 != 1 && i13 != 3) {
                layoutParams = new LinearLayout.LayoutParams((int) this.E, (int) this.D, 0.0f);
            } else {
                layoutParams = new LinearLayout.LayoutParams((int) this.D, (int) this.E, 0.0f);
            }
            layoutParams.gravity = 17;
            this.f47825v.setLayoutParams(layoutParams);
            int i14 = this.f47808e;
            if (i14 != 3 && i14 != 2) {
                linearLayout.addView(this.f47825v);
                linearLayout.addView(this.f47812i);
            } else {
                linearLayout.addView(this.f47812i);
                linearLayout.addView(this.f47825v);
            }
        } else {
            linearLayout.addView(this.f47812i);
        }
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(this.I, this.J, 0.0f);
        layoutParams2.gravity = 17;
        this.f47812i.setLayoutParams(layoutParams2);
        this.f47813j = linearLayout;
        linearLayout.setVisibility(4);
        this.f47806c.setContentView(this.f47813j);
    }

    private void K() {
        PopupWindow popupWindow = new PopupWindow(this.f47804a, (AttributeSet) null, 16842870);
        this.f47806c = popupWindow;
        popupWindow.setOnDismissListener(this);
        this.f47806c.setWidth(this.I);
        this.f47806c.setHeight(this.J);
        this.f47806c.setBackgroundDrawable(new ColorDrawable(0));
        this.f47806c.setOutsideTouchable(true);
        this.f47806c.setTouchable(true);
        this.f47806c.setTouchInterceptor(new a());
        this.f47806c.setClippingEnabled(false);
        this.f47806c.setFocusable(this.F);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void L() {
        View bVar;
        if (this.K) {
            return;
        }
        if (this.f47818o) {
            bVar = new View(this.f47804a);
        } else {
            bVar = new kj.b(this.f47804a, this.f47817n, this.H, this.f47819p, this.f47815l);
        }
        this.f47822s = bVar;
        if (this.f47820q) {
            bVar.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        } else {
            bVar.setLayoutParams(new ViewGroup.LayoutParams(this.f47823t.getWidth(), this.f47823t.getHeight()));
        }
        this.f47822s.setOnTouchListener(this.L);
        this.f47823t.addView(this.f47822s);
    }

    private void N() {
        K();
        J();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Q() {
        String str;
        int i10 = this.f47807d;
        if (i10 != 48 && i10 != 80) {
            str = "translationX";
        } else {
            str = "translationY";
        }
        View view = this.f47813j;
        float f10 = this.B;
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, str, -f10, f10);
        ofFloat.setDuration(this.C);
        ofFloat.setInterpolator(new AccelerateDecelerateInterpolator());
        View view2 = this.f47813j;
        float f11 = this.B;
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(view2, str, f11, -f11);
        ofFloat2.setDuration(this.C);
        ofFloat2.setInterpolator(new AccelerateDecelerateInterpolator());
        AnimatorSet animatorSet = new AnimatorSet();
        this.f47828y = animatorSet;
        animatorSet.playSequentially(ofFloat, ofFloat2);
        this.f47828y.addListener(new h());
        this.f47828y.start();
    }

    private void R() {
        if (!this.G) {
            return;
        }
        throw new IllegalArgumentException("Tooltip has been dismissed.");
    }

    static /* synthetic */ View b(c cVar) {
        return cVar.f47813j;
    }

    static /* synthetic */ l t(c cVar) {
        cVar.getClass();
        return null;
    }

    /*  JADX ERROR: NullPointerException in pass: MarkMethodsForInline
        java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.isRegister()" because "arg" is null
        	at jadx.core.dex.instructions.args.RegisterArg.sameRegAndSVar(RegisterArg.java:173)
        	at jadx.core.dex.instructions.args.InsnArg.isSameVar(InsnArg.java:269)
        	at jadx.core.dex.visitors.MarkMethodsForInline.isSyntheticAccessPattern(MarkMethodsForInline.java:118)
        	at jadx.core.dex.visitors.MarkMethodsForInline.inlineMth(MarkMethodsForInline.java:86)
        	at jadx.core.dex.visitors.MarkMethodsForInline.process(MarkMethodsForInline.java:53)
        	at jadx.core.dex.visitors.MarkMethodsForInline.visit(MarkMethodsForInline.java:37)
        */
    static /* synthetic */ kj.c.l u(kj.c r0, kj.c.l r1) {
        /*
            r0.getClass()
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: kj.c.u(kj.c, kj.c$l):kj.c$l");
    }

    public void M() {
        if (this.G) {
            return;
        }
        this.G = true;
        PopupWindow popupWindow = this.f47806c;
        if (popupWindow != null) {
            popupWindow.dismiss();
        }
    }

    public boolean O() {
        PopupWindow popupWindow = this.f47806c;
        if (popupWindow != null && popupWindow.isShowing()) {
            return true;
        }
        return false;
    }

    public void P() {
        R();
        this.f47813j.getViewTreeObserver().addOnGlobalLayoutListener(this.M);
        this.f47813j.getViewTreeObserver().addOnGlobalLayoutListener(this.Q);
        this.f47823t.post(new b());
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public void onDismiss() {
        View view;
        this.G = true;
        AnimatorSet animatorSet = this.f47828y;
        if (animatorSet != null) {
            animatorSet.removeAllListeners();
            this.f47828y.end();
            this.f47828y.cancel();
            this.f47828y = null;
        }
        ViewGroup viewGroup = this.f47823t;
        if (viewGroup != null && (view = this.f47822s) != null) {
            viewGroup.removeView(view);
        }
        this.f47823t = null;
        this.f47822s = null;
        k kVar = this.f47805b;
        if (kVar != null) {
            kVar.a(this);
        }
        this.f47805b = null;
        kj.d.f(this.f47806c.getContentView(), this.M);
        kj.d.f(this.f47806c.getContentView(), this.N);
        kj.d.f(this.f47806c.getContentView(), this.O);
        kj.d.f(this.f47806c.getContentView(), this.P);
        kj.d.f(this.f47806c.getContentView(), this.Q);
        this.f47806c = null;
    }

    private c(j jVar) {
        this.G = false;
        this.L = new View$OnTouchListenerC0613c();
        this.M = new d();
        this.N = new e();
        this.O = new f();
        this.P = new g();
        this.Q = new i();
        this.f47804a = jVar.f47839a;
        this.f47807d = jVar.f47848j;
        this.f47815l = jVar.G;
        this.f47808e = jVar.f47847i;
        this.f47809f = jVar.f47840b;
        this.f47810g = jVar.f47841c;
        this.f47811h = jVar.f47842d;
        this.f47812i = jVar.f47843e;
        this.f47814k = jVar.f47844f;
        this.f47816m = jVar.f47845g;
        View view = jVar.f47846h;
        this.f47817n = view;
        this.f47818o = jVar.f47849k;
        this.f47819p = jVar.f47850l;
        this.f47820q = jVar.f47851m;
        this.f47821r = jVar.f47852n;
        this.f47824u = jVar.f47853o;
        this.D = jVar.A;
        this.E = jVar.f47864z;
        this.f47826w = jVar.f47854p;
        this.f47827x = jVar.f47855q;
        this.f47829z = jVar.f47856r;
        this.A = jVar.f47857s;
        this.B = jVar.f47858t;
        this.C = jVar.f47860v;
        this.f47805b = jVar.f47859u;
        j.s(jVar);
        this.F = jVar.B;
        this.f47823t = kj.d.c(view);
        this.H = jVar.C;
        this.K = jVar.F;
        this.I = jVar.D;
        this.J = jVar.E;
        N();
    }
}
