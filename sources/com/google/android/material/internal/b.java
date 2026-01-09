package com.google.android.material.internal;

import android.animation.TimeInterpolator;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.os.Build;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import androidx.core.view.g1;
import com.google.android.material.internal.n;
import com.vungle.ads.internal.protos.Sdk$SDKError;
import hb.a;
/* compiled from: CollapsingTextHelper.java */
/* loaded from: classes3.dex */
public final class b {

    /* renamed from: t0  reason: collision with root package name */
    private static final boolean f17435t0 = false;

    /* renamed from: u0  reason: collision with root package name */
    private static final Paint f17436u0 = null;
    private Typeface A;
    private Typeface B;
    private Typeface C;
    private hb.a D;
    private hb.a E;
    private CharSequence G;
    private CharSequence H;
    private boolean I;
    private boolean K;
    private Bitmap L;
    private Paint M;
    private float N;
    private float O;
    private float P;
    private float Q;
    private float R;
    private int S;
    private int[] T;
    private boolean U;
    private final TextPaint V;
    private final TextPaint W;
    private TimeInterpolator X;
    private TimeInterpolator Y;
    private float Z;

    /* renamed from: a  reason: collision with root package name */
    private final View f17437a;

    /* renamed from: a0  reason: collision with root package name */
    private float f17438a0;

    /* renamed from: b  reason: collision with root package name */
    private float f17439b;

    /* renamed from: b0  reason: collision with root package name */
    private float f17440b0;

    /* renamed from: c  reason: collision with root package name */
    private boolean f17441c;

    /* renamed from: c0  reason: collision with root package name */
    private ColorStateList f17442c0;

    /* renamed from: d  reason: collision with root package name */
    private float f17443d;

    /* renamed from: d0  reason: collision with root package name */
    private float f17444d0;

    /* renamed from: e  reason: collision with root package name */
    private float f17445e;

    /* renamed from: e0  reason: collision with root package name */
    private float f17446e0;

    /* renamed from: f  reason: collision with root package name */
    private int f17447f;

    /* renamed from: f0  reason: collision with root package name */
    private float f17448f0;

    /* renamed from: g  reason: collision with root package name */
    private final Rect f17449g;

    /* renamed from: g0  reason: collision with root package name */
    private ColorStateList f17450g0;

    /* renamed from: h  reason: collision with root package name */
    private final Rect f17451h;

    /* renamed from: h0  reason: collision with root package name */
    private float f17452h0;

    /* renamed from: i  reason: collision with root package name */
    private final RectF f17453i;

    /* renamed from: i0  reason: collision with root package name */
    private float f17454i0;

    /* renamed from: j0  reason: collision with root package name */
    private float f17456j0;

    /* renamed from: k0  reason: collision with root package name */
    private StaticLayout f17458k0;

    /* renamed from: l0  reason: collision with root package name */
    private float f17460l0;

    /* renamed from: m0  reason: collision with root package name */
    private float f17462m0;

    /* renamed from: n  reason: collision with root package name */
    private ColorStateList f17463n;

    /* renamed from: n0  reason: collision with root package name */
    private float f17464n0;

    /* renamed from: o  reason: collision with root package name */
    private ColorStateList f17465o;

    /* renamed from: o0  reason: collision with root package name */
    private CharSequence f17466o0;

    /* renamed from: p  reason: collision with root package name */
    private int f17467p;

    /* renamed from: q  reason: collision with root package name */
    private float f17469q;

    /* renamed from: r  reason: collision with root package name */
    private float f17471r;

    /* renamed from: s  reason: collision with root package name */
    private float f17473s;

    /* renamed from: t  reason: collision with root package name */
    private float f17475t;

    /* renamed from: u  reason: collision with root package name */
    private float f17476u;

    /* renamed from: v  reason: collision with root package name */
    private float f17477v;

    /* renamed from: w  reason: collision with root package name */
    private Typeface f17478w;

    /* renamed from: x  reason: collision with root package name */
    private Typeface f17479x;

    /* renamed from: y  reason: collision with root package name */
    private Typeface f17480y;

    /* renamed from: z  reason: collision with root package name */
    private Typeface f17481z;

    /* renamed from: j  reason: collision with root package name */
    private int f17455j = 16;

    /* renamed from: k  reason: collision with root package name */
    private int f17457k = 16;

    /* renamed from: l  reason: collision with root package name */
    private float f17459l = 15.0f;

    /* renamed from: m  reason: collision with root package name */
    private float f17461m = 15.0f;
    private TextUtils.TruncateAt F = TextUtils.TruncateAt.END;
    private boolean J = true;

    /* renamed from: p0  reason: collision with root package name */
    private int f17468p0 = 1;

    /* renamed from: q0  reason: collision with root package name */
    private float f17470q0 = 0.0f;

    /* renamed from: r0  reason: collision with root package name */
    private float f17472r0 = 1.0f;

    /* renamed from: s0  reason: collision with root package name */
    private int f17474s0 = n.f17506n;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: CollapsingTextHelper.java */
    /* loaded from: classes3.dex */
    public class a implements a.InterfaceC0564a {
        a() {
        }

        @Override // hb.a.InterfaceC0564a
        public void a(Typeface typeface) {
            b.this.T(typeface);
        }
    }

    public b(View view) {
        this.f17437a = view;
        TextPaint textPaint = new TextPaint((int) Sdk$SDKError.Reason.EMPTY_TPAT_ERROR_VALUE);
        this.V = textPaint;
        this.W = new TextPaint(textPaint);
        this.f17451h = new Rect();
        this.f17449g = new Rect();
        this.f17453i = new RectF();
        this.f17445e = e();
        H(view.getContext().getResources().getConfiguration());
    }

    private void A(TextPaint textPaint) {
        textPaint.setTextSize(this.f17459l);
        textPaint.setTypeface(this.f17481z);
        textPaint.setLetterSpacing(this.f17454i0);
    }

    private void B(float f10) {
        Rect rect;
        if (this.f17441c) {
            RectF rectF = this.f17453i;
            if (f10 < this.f17445e) {
                rect = this.f17449g;
            } else {
                rect = this.f17451h;
            }
            rectF.set(rect);
            return;
        }
        this.f17453i.left = G(this.f17449g.left, this.f17451h.left, f10, this.X);
        this.f17453i.top = G(this.f17469q, this.f17471r, f10, this.X);
        this.f17453i.right = G(this.f17449g.right, this.f17451h.right, f10, this.X);
        this.f17453i.bottom = G(this.f17449g.bottom, this.f17451h.bottom, f10, this.X);
    }

    private static boolean C(float f10, float f11) {
        if (Math.abs(f10 - f11) < 1.0E-5f) {
            return true;
        }
        return false;
    }

    private boolean D() {
        if (g1.B(this.f17437a) == 1) {
            return true;
        }
        return false;
    }

    private boolean F(CharSequence charSequence, boolean z10) {
        androidx.core.text.t tVar;
        if (z10) {
            tVar = androidx.core.text.u.f4775d;
        } else {
            tVar = androidx.core.text.u.f4774c;
        }
        return tVar.a(charSequence, 0, charSequence.length());
    }

    private static float G(float f10, float f11, float f12, TimeInterpolator timeInterpolator) {
        if (timeInterpolator != null) {
            f12 = timeInterpolator.getInterpolation(f12);
        }
        return ta.a.a(f10, f11, f12);
    }

    private float I(TextPaint textPaint, CharSequence charSequence) {
        return textPaint.measureText(charSequence, 0, charSequence.length());
    }

    private static boolean L(Rect rect, int i10, int i11, int i12, int i13) {
        if (rect.left == i10 && rect.top == i11 && rect.right == i12 && rect.bottom == i13) {
            return true;
        }
        return false;
    }

    private void Q(float f10) {
        this.f17462m0 = f10;
        g1.g0(this.f17437a);
    }

    private boolean U(Typeface typeface) {
        hb.a aVar = this.E;
        if (aVar != null) {
            aVar.c();
        }
        if (this.f17480y != typeface) {
            this.f17480y = typeface;
            Typeface b10 = hb.i.b(this.f17437a.getContext().getResources().getConfiguration(), typeface);
            this.f17479x = b10;
            if (b10 == null) {
                b10 = this.f17480y;
            }
            this.f17478w = b10;
            return true;
        }
        return false;
    }

    private void Y(float f10) {
        this.f17464n0 = f10;
        g1.g0(this.f17437a);
    }

    private static int a(int i10, int i11, float f10) {
        float f11 = 1.0f - f10;
        return Color.argb(Math.round((Color.alpha(i10) * f11) + (Color.alpha(i11) * f10)), Math.round((Color.red(i10) * f11) + (Color.red(i11) * f10)), Math.round((Color.green(i10) * f11) + (Color.green(i11) * f10)), Math.round((Color.blue(i10) * f11) + (Color.blue(i11) * f10)));
    }

    private void b(boolean z10) {
        float f10;
        int i10;
        StaticLayout staticLayout;
        i(1.0f, z10);
        CharSequence charSequence = this.H;
        if (charSequence != null && (staticLayout = this.f17458k0) != null) {
            this.f17466o0 = TextUtils.ellipsize(charSequence, this.V, staticLayout.getWidth(), this.F);
        }
        CharSequence charSequence2 = this.f17466o0;
        float f11 = 0.0f;
        if (charSequence2 != null) {
            this.f17460l0 = I(this.V, charSequence2);
        } else {
            this.f17460l0 = 0.0f;
        }
        int b10 = androidx.core.view.x.b(this.f17457k, this.I ? 1 : 0);
        int i11 = b10 & 112;
        if (i11 != 48) {
            if (i11 != 80) {
                this.f17471r = this.f17451h.centerY() - ((this.V.descent() - this.V.ascent()) / 2.0f);
            } else {
                this.f17471r = this.f17451h.bottom + this.V.ascent();
            }
        } else {
            this.f17471r = this.f17451h.top;
        }
        int i12 = b10 & 8388615;
        if (i12 != 1) {
            if (i12 != 5) {
                this.f17475t = this.f17451h.left;
            } else {
                this.f17475t = this.f17451h.right - this.f17460l0;
            }
        } else {
            this.f17475t = this.f17451h.centerX() - (this.f17460l0 / 2.0f);
        }
        i(0.0f, z10);
        StaticLayout staticLayout2 = this.f17458k0;
        if (staticLayout2 != null) {
            f10 = staticLayout2.getHeight();
        } else {
            f10 = 0.0f;
        }
        StaticLayout staticLayout3 = this.f17458k0;
        if (staticLayout3 != null && this.f17468p0 > 1) {
            f11 = staticLayout3.getWidth();
        } else {
            CharSequence charSequence3 = this.H;
            if (charSequence3 != null) {
                f11 = I(this.V, charSequence3);
            }
        }
        StaticLayout staticLayout4 = this.f17458k0;
        if (staticLayout4 != null) {
            i10 = staticLayout4.getLineCount();
        } else {
            i10 = 0;
        }
        this.f17467p = i10;
        int b11 = androidx.core.view.x.b(this.f17455j, this.I ? 1 : 0);
        int i13 = b11 & 112;
        if (i13 != 48) {
            if (i13 != 80) {
                this.f17469q = this.f17449g.centerY() - (f10 / 2.0f);
            } else {
                this.f17469q = (this.f17449g.bottom - f10) + this.V.descent();
            }
        } else {
            this.f17469q = this.f17449g.top;
        }
        int i14 = b11 & 8388615;
        if (i14 != 1) {
            if (i14 != 5) {
                this.f17473s = this.f17449g.left;
            } else {
                this.f17473s = this.f17449g.right - f11;
            }
        } else {
            this.f17473s = this.f17449g.centerX() - (f11 / 2.0f);
        }
        j();
        d0(this.f17439b);
    }

    private boolean b0(Typeface typeface) {
        hb.a aVar = this.D;
        if (aVar != null) {
            aVar.c();
        }
        if (this.B != typeface) {
            this.B = typeface;
            Typeface b10 = hb.i.b(this.f17437a.getContext().getResources().getConfiguration(), typeface);
            this.A = b10;
            if (b10 == null) {
                b10 = this.B;
            }
            this.f17481z = b10;
            return true;
        }
        return false;
    }

    private void c() {
        g(this.f17439b);
    }

    private float d(float f10) {
        float f11 = this.f17445e;
        if (f10 <= f11) {
            return ta.a.b(1.0f, 0.0f, this.f17443d, f11, f10);
        }
        return ta.a.b(0.0f, 1.0f, f11, 1.0f, f10);
    }

    private void d0(float f10) {
        boolean z10;
        h(f10);
        if (f17435t0 && this.N != 1.0f) {
            z10 = true;
        } else {
            z10 = false;
        }
        this.K = z10;
        if (z10) {
            n();
        }
        g1.g0(this.f17437a);
    }

    private float e() {
        float f10 = this.f17443d;
        return f10 + ((1.0f - f10) * 0.5f);
    }

    private boolean f(CharSequence charSequence) {
        boolean D = D();
        if (this.J) {
            return F(charSequence, D);
        }
        return D;
    }

    private void g(float f10) {
        float f11;
        B(f10);
        if (this.f17441c) {
            if (f10 < this.f17445e) {
                this.f17476u = this.f17473s;
                this.f17477v = this.f17469q;
                d0(0.0f);
                f11 = 0.0f;
            } else {
                this.f17476u = this.f17475t;
                this.f17477v = this.f17471r - Math.max(0, this.f17447f);
                d0(1.0f);
                f11 = 1.0f;
            }
        } else {
            this.f17476u = G(this.f17473s, this.f17475t, f10, this.X);
            this.f17477v = G(this.f17469q, this.f17471r, f10, this.X);
            d0(f10);
            f11 = f10;
        }
        TimeInterpolator timeInterpolator = ta.a.f52952b;
        Q(1.0f - G(0.0f, 1.0f, 1.0f - f10, timeInterpolator));
        Y(G(1.0f, 0.0f, f10, timeInterpolator));
        if (this.f17465o != this.f17463n) {
            this.V.setColor(a(v(), t(), f11));
        } else {
            this.V.setColor(t());
        }
        float f12 = this.f17452h0;
        float f13 = this.f17454i0;
        if (f12 != f13) {
            this.V.setLetterSpacing(G(f13, f12, f10, timeInterpolator));
        } else {
            this.V.setLetterSpacing(f12);
        }
        this.P = G(this.f17444d0, this.Z, f10, null);
        this.Q = G(this.f17446e0, this.f17438a0, f10, null);
        this.R = G(this.f17448f0, this.f17440b0, f10, null);
        int a10 = a(u(this.f17450g0), u(this.f17442c0), f10);
        this.S = a10;
        this.V.setShadowLayer(this.P, this.Q, this.R, a10);
        if (this.f17441c) {
            this.V.setAlpha((int) (d(f10) * this.V.getAlpha()));
        }
        g1.g0(this.f17437a);
    }

    private void h(float f10) {
        i(f10, false);
    }

    private void i(float f10, boolean z10) {
        float f11;
        float f12;
        Typeface typeface;
        boolean z11;
        boolean z12;
        boolean z13;
        StaticLayout staticLayout;
        boolean z14;
        boolean z15;
        if (this.G == null) {
            return;
        }
        float width = this.f17451h.width();
        float width2 = this.f17449g.width();
        if (C(f10, 1.0f)) {
            f11 = this.f17461m;
            f12 = this.f17452h0;
            this.N = 1.0f;
            typeface = this.f17478w;
        } else {
            float f13 = this.f17459l;
            float f14 = this.f17454i0;
            Typeface typeface2 = this.f17481z;
            if (C(f10, 0.0f)) {
                this.N = 1.0f;
            } else {
                this.N = G(this.f17459l, this.f17461m, f10, this.Y) / this.f17459l;
            }
            float f15 = this.f17461m / this.f17459l;
            float f16 = width2 * f15;
            if (z10 || f16 <= width) {
                width = width2;
            } else {
                width = Math.min(width / f15, width2);
            }
            f11 = f13;
            f12 = f14;
            typeface = typeface2;
        }
        int i10 = 1;
        boolean z16 = false;
        if (width > 0.0f) {
            if (this.O != f11) {
                z11 = true;
            } else {
                z11 = false;
            }
            if (this.f17456j0 != f12) {
                z12 = true;
            } else {
                z12 = false;
            }
            if (this.C != typeface) {
                z13 = true;
            } else {
                z13 = false;
            }
            if (this.f17458k0 != null && width != staticLayout.getWidth()) {
                z14 = true;
            } else {
                z14 = false;
            }
            if (!z11 && !z12 && !z14 && !z13 && !this.U) {
                z15 = false;
            } else {
                z15 = true;
            }
            this.O = f11;
            this.f17456j0 = f12;
            this.C = typeface;
            this.U = false;
            TextPaint textPaint = this.V;
            if (this.N != 1.0f) {
                z16 = true;
            }
            textPaint.setLinearText(z16);
            z16 = z15;
        }
        if (this.H == null || z16) {
            this.V.setTextSize(this.O);
            this.V.setTypeface(this.C);
            this.V.setLetterSpacing(this.f17456j0);
            this.I = f(this.G);
            if (j0()) {
                i10 = this.f17468p0;
            }
            StaticLayout k10 = k(i10, width, this.I);
            this.f17458k0 = k10;
            this.H = k10.getText();
        }
    }

    private void j() {
        Bitmap bitmap = this.L;
        if (bitmap != null) {
            bitmap.recycle();
            this.L = null;
        }
    }

    private boolean j0() {
        if (this.f17468p0 > 1 && ((!this.I || this.f17441c) && !this.K)) {
            return true;
        }
        return false;
    }

    private StaticLayout k(int i10, float f10, boolean z10) {
        Layout.Alignment y10;
        StaticLayout staticLayout = null;
        try {
            if (i10 == 1) {
                y10 = Layout.Alignment.ALIGN_NORMAL;
            } else {
                y10 = y();
            }
            staticLayout = n.b(this.G, this.V, (int) f10).d(this.F).g(z10).c(y10).f(false).i(i10).h(this.f17470q0, this.f17472r0).e(this.f17474s0).j(null).a();
        } catch (n.a e10) {
            Log.e("CollapsingTextHelper", e10.getCause().getMessage(), e10);
        }
        return (StaticLayout) androidx.core.util.i.g(staticLayout);
    }

    private void m(Canvas canvas, float f10, float f11) {
        int alpha = this.V.getAlpha();
        canvas.translate(f10, f11);
        if (!this.f17441c) {
            this.V.setAlpha((int) (this.f17464n0 * alpha));
            if (Build.VERSION.SDK_INT >= 31) {
                TextPaint textPaint = this.V;
                textPaint.setShadowLayer(this.P, this.Q, this.R, ab.a.a(this.S, textPaint.getAlpha()));
            }
            this.f17458k0.draw(canvas);
        }
        if (!this.f17441c) {
            this.V.setAlpha((int) (this.f17462m0 * alpha));
        }
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 31) {
            TextPaint textPaint2 = this.V;
            textPaint2.setShadowLayer(this.P, this.Q, this.R, ab.a.a(this.S, textPaint2.getAlpha()));
        }
        int lineBaseline = this.f17458k0.getLineBaseline(0);
        CharSequence charSequence = this.f17466o0;
        float f12 = lineBaseline;
        canvas.drawText(charSequence, 0, charSequence.length(), 0.0f, f12, this.V);
        if (i10 >= 31) {
            this.V.setShadowLayer(this.P, this.Q, this.R, this.S);
        }
        if (!this.f17441c) {
            String trim = this.f17466o0.toString().trim();
            if (trim.endsWith("…")) {
                trim = trim.substring(0, trim.length() - 1);
            }
            String str = trim;
            this.V.setAlpha(alpha);
            canvas.drawText(str, 0, Math.min(this.f17458k0.getLineEnd(0), str.length()), 0.0f, f12, (Paint) this.V);
        }
    }

    private void n() {
        if (this.L == null && !this.f17449g.isEmpty() && !TextUtils.isEmpty(this.H)) {
            g(0.0f);
            int width = this.f17458k0.getWidth();
            int height = this.f17458k0.getHeight();
            if (width > 0 && height > 0) {
                this.L = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
                this.f17458k0.draw(new Canvas(this.L));
                if (this.M == null) {
                    this.M = new Paint(3);
                }
            }
        }
    }

    private float r(int i10, int i11) {
        if (i11 != 17 && (i11 & 7) != 1) {
            if ((i11 & 8388613) != 8388613 && (i11 & 5) != 5) {
                if (this.I) {
                    return this.f17451h.right - this.f17460l0;
                }
                return this.f17451h.left;
            } else if (this.I) {
                return this.f17451h.left;
            } else {
                return this.f17451h.right - this.f17460l0;
            }
        }
        return (i10 / 2.0f) - (this.f17460l0 / 2.0f);
    }

    private float s(RectF rectF, int i10, int i11) {
        if (i11 != 17 && (i11 & 7) != 1) {
            if ((i11 & 8388613) != 8388613 && (i11 & 5) != 5) {
                if (this.I) {
                    return this.f17451h.right;
                }
                return rectF.left + this.f17460l0;
            } else if (this.I) {
                return rectF.left + this.f17460l0;
            } else {
                return this.f17451h.right;
            }
        }
        return (i10 / 2.0f) + (this.f17460l0 / 2.0f);
    }

    private int u(ColorStateList colorStateList) {
        if (colorStateList == null) {
            return 0;
        }
        int[] iArr = this.T;
        if (iArr != null) {
            return colorStateList.getColorForState(iArr, 0);
        }
        return colorStateList.getDefaultColor();
    }

    private int v() {
        return u(this.f17463n);
    }

    private Layout.Alignment y() {
        int b10 = androidx.core.view.x.b(this.f17455j, this.I ? 1 : 0) & 7;
        if (b10 != 1) {
            if (b10 != 5) {
                if (this.I) {
                    return Layout.Alignment.ALIGN_OPPOSITE;
                }
                return Layout.Alignment.ALIGN_NORMAL;
            } else if (this.I) {
                return Layout.Alignment.ALIGN_NORMAL;
            } else {
                return Layout.Alignment.ALIGN_OPPOSITE;
            }
        }
        return Layout.Alignment.ALIGN_CENTER;
    }

    private void z(TextPaint textPaint) {
        textPaint.setTextSize(this.f17461m);
        textPaint.setTypeface(this.f17478w);
        textPaint.setLetterSpacing(this.f17452h0);
    }

    public final boolean E() {
        ColorStateList colorStateList;
        ColorStateList colorStateList2 = this.f17465o;
        if ((colorStateList2 != null && colorStateList2.isStateful()) || ((colorStateList = this.f17463n) != null && colorStateList.isStateful())) {
            return true;
        }
        return false;
    }

    public void H(Configuration configuration) {
        if (Build.VERSION.SDK_INT >= 31) {
            Typeface typeface = this.f17480y;
            if (typeface != null) {
                this.f17479x = hb.i.b(configuration, typeface);
            }
            Typeface typeface2 = this.B;
            if (typeface2 != null) {
                this.A = hb.i.b(configuration, typeface2);
            }
            Typeface typeface3 = this.f17479x;
            if (typeface3 == null) {
                typeface3 = this.f17480y;
            }
            this.f17478w = typeface3;
            Typeface typeface4 = this.A;
            if (typeface4 == null) {
                typeface4 = this.B;
            }
            this.f17481z = typeface4;
            K(true);
        }
    }

    public void J() {
        K(false);
    }

    public void K(boolean z10) {
        if ((this.f17437a.getHeight() > 0 && this.f17437a.getWidth() > 0) || z10) {
            b(z10);
            c();
        }
    }

    public void M(ColorStateList colorStateList) {
        if (this.f17465o != colorStateList || this.f17463n != colorStateList) {
            this.f17465o = colorStateList;
            this.f17463n = colorStateList;
            J();
        }
    }

    public void N(int i10, int i11, int i12, int i13) {
        if (!L(this.f17451h, i10, i11, i12, i13)) {
            this.f17451h.set(i10, i11, i12, i13);
            this.U = true;
        }
    }

    public void O(Rect rect) {
        N(rect.left, rect.top, rect.right, rect.bottom);
    }

    public void P(int i10) {
        hb.d dVar = new hb.d(this.f17437a.getContext(), i10);
        if (dVar.i() != null) {
            this.f17465o = dVar.i();
        }
        if (dVar.j() != 0.0f) {
            this.f17461m = dVar.j();
        }
        ColorStateList colorStateList = dVar.f44375c;
        if (colorStateList != null) {
            this.f17442c0 = colorStateList;
        }
        this.f17438a0 = dVar.f44380h;
        this.f17440b0 = dVar.f44381i;
        this.Z = dVar.f44382j;
        this.f17452h0 = dVar.f44384l;
        hb.a aVar = this.E;
        if (aVar != null) {
            aVar.c();
        }
        this.E = new hb.a(new a(), dVar.e());
        dVar.h(this.f17437a.getContext(), this.E);
        J();
    }

    public void R(ColorStateList colorStateList) {
        if (this.f17465o != colorStateList) {
            this.f17465o = colorStateList;
            J();
        }
    }

    public void S(int i10) {
        if (this.f17457k != i10) {
            this.f17457k = i10;
            J();
        }
    }

    public void T(Typeface typeface) {
        if (U(typeface)) {
            J();
        }
    }

    public void V(int i10, int i11, int i12, int i13) {
        if (!L(this.f17449g, i10, i11, i12, i13)) {
            this.f17449g.set(i10, i11, i12, i13);
            this.U = true;
        }
    }

    public void W(Rect rect) {
        V(rect.left, rect.top, rect.right, rect.bottom);
    }

    public void X(float f10) {
        if (this.f17454i0 != f10) {
            this.f17454i0 = f10;
            J();
        }
    }

    public void Z(int i10) {
        if (this.f17455j != i10) {
            this.f17455j = i10;
            J();
        }
    }

    public void a0(float f10) {
        if (this.f17459l != f10) {
            this.f17459l = f10;
            J();
        }
    }

    public void c0(float f10) {
        float a10 = w0.a.a(f10, 0.0f, 1.0f);
        if (a10 != this.f17439b) {
            this.f17439b = a10;
            c();
        }
    }

    public void e0(TimeInterpolator timeInterpolator) {
        this.X = timeInterpolator;
        J();
    }

    public final boolean f0(int[] iArr) {
        this.T = iArr;
        if (E()) {
            J();
            return true;
        }
        return false;
    }

    public void g0(CharSequence charSequence) {
        if (charSequence == null || !TextUtils.equals(this.G, charSequence)) {
            this.G = charSequence;
            this.H = null;
            j();
            J();
        }
    }

    public void h0(TimeInterpolator timeInterpolator) {
        this.Y = timeInterpolator;
        J();
    }

    public void i0(Typeface typeface) {
        boolean U = U(typeface);
        boolean b02 = b0(typeface);
        if (U || b02) {
            J();
        }
    }

    public void l(Canvas canvas) {
        boolean z10;
        int save = canvas.save();
        if (this.H != null && this.f17453i.width() > 0.0f && this.f17453i.height() > 0.0f) {
            this.V.setTextSize(this.O);
            float f10 = this.f17476u;
            float f11 = this.f17477v;
            if (this.K && this.L != null) {
                z10 = true;
            } else {
                z10 = false;
            }
            float f12 = this.N;
            if (f12 != 1.0f && !this.f17441c) {
                canvas.scale(f12, f12, f10, f11);
            }
            if (z10) {
                canvas.drawBitmap(this.L, f10, f11, this.M);
                canvas.restoreToCount(save);
                return;
            }
            if (j0() && (!this.f17441c || this.f17439b > this.f17445e)) {
                m(canvas, this.f17476u - this.f17458k0.getLineStart(0), f11);
            } else {
                canvas.translate(f10, f11);
                this.f17458k0.draw(canvas);
            }
            canvas.restoreToCount(save);
        }
    }

    public void o(RectF rectF, int i10, int i11) {
        this.I = f(this.G);
        rectF.left = Math.max(r(i10, i11), this.f17451h.left);
        rectF.top = this.f17451h.top;
        rectF.right = Math.min(s(rectF, i10, i11), this.f17451h.right);
        rectF.bottom = this.f17451h.top + q();
    }

    public ColorStateList p() {
        return this.f17465o;
    }

    public float q() {
        z(this.W);
        return -this.W.ascent();
    }

    public int t() {
        return u(this.f17465o);
    }

    public float w() {
        A(this.W);
        return -this.W.ascent();
    }

    public float x() {
        return this.f17439b;
    }
}
