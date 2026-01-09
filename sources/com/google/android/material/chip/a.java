package com.google.android.material.chip;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.text.TextUtils;
import android.util.AttributeSet;
import com.google.android.material.R$styleable;
import com.google.android.material.internal.p;
import com.google.android.material.internal.s;
import com.google.android.material.internal.u;
import hb.c;
import hb.d;
import ib.b;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import kb.g;
import org.opencv.android.LoaderCallbackInterface;
import ta.h;
/* compiled from: ChipDrawable.java */
/* loaded from: classes3.dex */
public class a extends g implements Drawable.Callback, p.b {
    private static final int[] J0 = {16842910};
    private static final ShapeDrawable K0 = new ShapeDrawable(new OvalShape());
    private ColorStateList A;
    private PorterDuff.Mode A0;
    private float B;
    private int[] B0;
    private float C;
    private boolean C0;
    private ColorStateList D;
    private ColorStateList D0;
    private float E;
    private WeakReference<InterfaceC0329a> E0;
    private ColorStateList F;
    private TextUtils.TruncateAt F0;
    private CharSequence G;
    private boolean G0;
    private boolean H;
    private int H0;
    private Drawable I;
    private boolean I0;
    private ColorStateList J;
    private float K;
    private boolean L;
    private boolean M;
    private Drawable N;
    private Drawable O;
    private ColorStateList P;
    private float Q;
    private CharSequence R;
    private boolean S;
    private boolean T;
    private Drawable U;
    private ColorStateList V;
    private h W;
    private h X;
    private float Y;
    private float Z;

    /* renamed from: a0  reason: collision with root package name */
    private float f17113a0;

    /* renamed from: b0  reason: collision with root package name */
    private float f17114b0;

    /* renamed from: c0  reason: collision with root package name */
    private float f17115c0;

    /* renamed from: d0  reason: collision with root package name */
    private float f17116d0;

    /* renamed from: e0  reason: collision with root package name */
    private float f17117e0;

    /* renamed from: f0  reason: collision with root package name */
    private float f17118f0;

    /* renamed from: g0  reason: collision with root package name */
    private final Context f17119g0;

    /* renamed from: h0  reason: collision with root package name */
    private final Paint f17120h0;

    /* renamed from: i0  reason: collision with root package name */
    private final Paint f17121i0;

    /* renamed from: j0  reason: collision with root package name */
    private final Paint.FontMetrics f17122j0;

    /* renamed from: k0  reason: collision with root package name */
    private final RectF f17123k0;

    /* renamed from: l0  reason: collision with root package name */
    private final PointF f17124l0;

    /* renamed from: m0  reason: collision with root package name */
    private final Path f17125m0;

    /* renamed from: n0  reason: collision with root package name */
    private final p f17126n0;

    /* renamed from: o0  reason: collision with root package name */
    private int f17127o0;

    /* renamed from: p0  reason: collision with root package name */
    private int f17128p0;

    /* renamed from: q0  reason: collision with root package name */
    private int f17129q0;

    /* renamed from: r0  reason: collision with root package name */
    private int f17130r0;

    /* renamed from: s0  reason: collision with root package name */
    private int f17131s0;

    /* renamed from: t0  reason: collision with root package name */
    private int f17132t0;

    /* renamed from: u0  reason: collision with root package name */
    private boolean f17133u0;

    /* renamed from: v0  reason: collision with root package name */
    private int f17134v0;

    /* renamed from: w0  reason: collision with root package name */
    private int f17135w0;

    /* renamed from: x0  reason: collision with root package name */
    private ColorFilter f17136x0;

    /* renamed from: y0  reason: collision with root package name */
    private PorterDuffColorFilter f17137y0;

    /* renamed from: z  reason: collision with root package name */
    private ColorStateList f17138z;

    /* renamed from: z0  reason: collision with root package name */
    private ColorStateList f17139z0;

    /* compiled from: ChipDrawable.java */
    /* renamed from: com.google.android.material.chip.a$a  reason: collision with other inner class name */
    /* loaded from: classes3.dex */
    public interface InterfaceC0329a {
        void a();
    }

    private a(Context context, AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
        this.C = -1.0f;
        this.f17120h0 = new Paint(1);
        this.f17122j0 = new Paint.FontMetrics();
        this.f17123k0 = new RectF();
        this.f17124l0 = new PointF();
        this.f17125m0 = new Path();
        this.f17135w0 = LoaderCallbackInterface.INIT_FAILED;
        this.A0 = PorterDuff.Mode.SRC_IN;
        this.E0 = new WeakReference<>(null);
        Q(context);
        this.f17119g0 = context;
        p pVar = new p(this);
        this.f17126n0 = pVar;
        this.G = "";
        pVar.e().density = context.getResources().getDisplayMetrics().density;
        this.f17121i0 = null;
        int[] iArr = J0;
        setState(iArr);
        p2(iArr);
        this.G0 = true;
        if (b.f45143a) {
            K0.setTint(-1);
        }
    }

    private void A0(Canvas canvas, Rect rect) {
        if (R2()) {
            p0(rect, this.f17123k0);
            RectF rectF = this.f17123k0;
            float f10 = rectF.left;
            float f11 = rectF.top;
            canvas.translate(f10, f11);
            this.U.setBounds(0, 0, (int) this.f17123k0.width(), (int) this.f17123k0.height());
            this.U.draw(canvas);
            canvas.translate(-f10, -f11);
        }
    }

    private boolean A1(int[] iArr, int[] iArr2) {
        int i10;
        int i11;
        boolean z10;
        boolean z11;
        int i12;
        int i13;
        int i14;
        boolean z12;
        boolean z13;
        int i15;
        boolean onStateChange = super.onStateChange(iArr);
        ColorStateList colorStateList = this.f17138z;
        if (colorStateList != null) {
            i10 = colorStateList.getColorForState(iArr, this.f17127o0);
        } else {
            i10 = 0;
        }
        int l10 = l(i10);
        boolean z14 = true;
        if (this.f17127o0 != l10) {
            this.f17127o0 = l10;
            onStateChange = true;
        }
        ColorStateList colorStateList2 = this.A;
        if (colorStateList2 != null) {
            i11 = colorStateList2.getColorForState(iArr, this.f17128p0);
        } else {
            i11 = 0;
        }
        int l11 = l(i11);
        if (this.f17128p0 != l11) {
            this.f17128p0 = l11;
            onStateChange = true;
        }
        int h10 = ab.a.h(l10, l11);
        if (this.f17129q0 != h10) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (x() == null) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (z10 | z11) {
            this.f17129q0 = h10;
            b0(ColorStateList.valueOf(h10));
            onStateChange = true;
        }
        ColorStateList colorStateList3 = this.D;
        if (colorStateList3 != null) {
            i12 = colorStateList3.getColorForState(iArr, this.f17130r0);
        } else {
            i12 = 0;
        }
        if (this.f17130r0 != i12) {
            this.f17130r0 = i12;
            onStateChange = true;
        }
        if (this.D0 != null && b.e(iArr)) {
            i13 = this.D0.getColorForState(iArr, this.f17131s0);
        } else {
            i13 = 0;
        }
        if (this.f17131s0 != i13) {
            this.f17131s0 = i13;
            if (this.C0) {
                onStateChange = true;
            }
        }
        if (this.f17126n0.d() != null && this.f17126n0.d().i() != null) {
            i14 = this.f17126n0.d().i().getColorForState(iArr, this.f17132t0);
        } else {
            i14 = 0;
        }
        if (this.f17132t0 != i14) {
            this.f17132t0 = i14;
            onStateChange = true;
        }
        if (r1(getState(), 16842912) && this.S) {
            z12 = true;
        } else {
            z12 = false;
        }
        if (this.f17133u0 != z12 && this.U != null) {
            float q02 = q0();
            this.f17133u0 = z12;
            if (q02 != q0()) {
                onStateChange = true;
                z13 = true;
            } else {
                z13 = false;
                onStateChange = true;
            }
        } else {
            z13 = false;
        }
        ColorStateList colorStateList4 = this.f17139z0;
        if (colorStateList4 != null) {
            i15 = colorStateList4.getColorForState(iArr, this.f17134v0);
        } else {
            i15 = 0;
        }
        if (this.f17134v0 != i15) {
            this.f17134v0 = i15;
            this.f17137y0 = cb.b.h(this, this.f17139z0, this.A0);
        } else {
            z14 = onStateChange;
        }
        if (w1(this.I)) {
            z14 |= this.I.setState(iArr);
        }
        if (w1(this.U)) {
            z14 |= this.U.setState(iArr);
        }
        if (w1(this.N)) {
            int[] iArr3 = new int[iArr.length + iArr2.length];
            System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
            System.arraycopy(iArr2, 0, iArr3, iArr.length, iArr2.length);
            z14 |= this.N.setState(iArr3);
        }
        if (b.f45143a && w1(this.O)) {
            z14 |= this.O.setState(iArr2);
        }
        if (z14) {
            invalidateSelf();
        }
        if (z13) {
            z1();
        }
        return z14;
    }

    private void B0(Canvas canvas, Rect rect) {
        if (!this.I0) {
            this.f17120h0.setColor(this.f17128p0);
            this.f17120h0.setStyle(Paint.Style.FILL);
            this.f17120h0.setColorFilter(p1());
            this.f17123k0.set(rect);
            canvas.drawRoundRect(this.f17123k0, M0(), M0(), this.f17120h0);
        }
    }

    private void C0(Canvas canvas, Rect rect) {
        if (S2()) {
            p0(rect, this.f17123k0);
            RectF rectF = this.f17123k0;
            float f10 = rectF.left;
            float f11 = rectF.top;
            canvas.translate(f10, f11);
            this.I.setBounds(0, 0, (int) this.f17123k0.width(), (int) this.f17123k0.height());
            this.I.draw(canvas);
            canvas.translate(-f10, -f11);
        }
    }

    private void D0(Canvas canvas, Rect rect) {
        if (this.E > 0.0f && !this.I0) {
            this.f17120h0.setColor(this.f17130r0);
            this.f17120h0.setStyle(Paint.Style.STROKE);
            if (!this.I0) {
                this.f17120h0.setColorFilter(p1());
            }
            RectF rectF = this.f17123k0;
            float f10 = this.E;
            rectF.set(rect.left + (f10 / 2.0f), rect.top + (f10 / 2.0f), rect.right - (f10 / 2.0f), rect.bottom - (f10 / 2.0f));
            float f11 = this.C - (this.E / 2.0f);
            canvas.drawRoundRect(this.f17123k0, f11, f11, this.f17120h0);
        }
    }

    private void E0(Canvas canvas, Rect rect) {
        if (!this.I0) {
            this.f17120h0.setColor(this.f17127o0);
            this.f17120h0.setStyle(Paint.Style.FILL);
            this.f17123k0.set(rect);
            canvas.drawRoundRect(this.f17123k0, M0(), M0(), this.f17120h0);
        }
    }

    private void F0(Canvas canvas, Rect rect) {
        if (T2()) {
            s0(rect, this.f17123k0);
            RectF rectF = this.f17123k0;
            float f10 = rectF.left;
            float f11 = rectF.top;
            canvas.translate(f10, f11);
            this.N.setBounds(0, 0, (int) this.f17123k0.width(), (int) this.f17123k0.height());
            if (b.f45143a) {
                this.O.setBounds(this.N.getBounds());
                this.O.jumpToCurrentState();
                this.O.draw(canvas);
            } else {
                this.N.draw(canvas);
            }
            canvas.translate(-f10, -f11);
        }
    }

    private void G0(Canvas canvas, Rect rect) {
        this.f17120h0.setColor(this.f17131s0);
        this.f17120h0.setStyle(Paint.Style.FILL);
        this.f17123k0.set(rect);
        if (!this.I0) {
            canvas.drawRoundRect(this.f17123k0, M0(), M0(), this.f17120h0);
            return;
        }
        h(new RectF(rect), this.f17125m0);
        super.p(canvas, this.f17120h0, this.f17125m0, u());
    }

    private void H0(Canvas canvas, Rect rect) {
        Paint paint = this.f17121i0;
        if (paint != null) {
            paint.setColor(androidx.core.graphics.a.k(-16777216, 127));
            canvas.drawRect(rect, this.f17121i0);
            if (S2() || R2()) {
                p0(rect, this.f17123k0);
                canvas.drawRect(this.f17123k0, this.f17121i0);
            }
            if (this.G != null) {
                canvas.drawLine(rect.left, rect.exactCenterY(), rect.right, rect.exactCenterY(), this.f17121i0);
            }
            if (T2()) {
                s0(rect, this.f17123k0);
                canvas.drawRect(this.f17123k0, this.f17121i0);
            }
            this.f17121i0.setColor(androidx.core.graphics.a.k(-65536, 127));
            r0(rect, this.f17123k0);
            canvas.drawRect(this.f17123k0, this.f17121i0);
            this.f17121i0.setColor(androidx.core.graphics.a.k(-16711936, 127));
            t0(rect, this.f17123k0);
            canvas.drawRect(this.f17123k0, this.f17121i0);
        }
    }

    private void I0(Canvas canvas, Rect rect) {
        boolean z10;
        if (this.G != null) {
            Paint.Align x02 = x0(rect, this.f17124l0);
            v0(rect, this.f17123k0);
            if (this.f17126n0.d() != null) {
                this.f17126n0.e().drawableState = getState();
                this.f17126n0.j(this.f17119g0);
            }
            this.f17126n0.e().setTextAlign(x02);
            int i10 = 0;
            if (Math.round(this.f17126n0.f(l1().toString())) > Math.round(this.f17123k0.width())) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                i10 = canvas.save();
                canvas.clipRect(this.f17123k0);
            }
            CharSequence charSequence = this.G;
            if (z10 && this.F0 != null) {
                charSequence = TextUtils.ellipsize(charSequence, this.f17126n0.e(), this.f17123k0.width(), this.F0);
            }
            CharSequence charSequence2 = charSequence;
            int length = charSequence2.length();
            PointF pointF = this.f17124l0;
            canvas.drawText(charSequence2, 0, length, pointF.x, pointF.y, this.f17126n0.e());
            if (z10) {
                canvas.restoreToCount(i10);
            }
        }
    }

    private boolean R2() {
        if (this.T && this.U != null && this.f17133u0) {
            return true;
        }
        return false;
    }

    private boolean S2() {
        if (this.H && this.I != null) {
            return true;
        }
        return false;
    }

    private boolean T2() {
        if (this.M && this.N != null) {
            return true;
        }
        return false;
    }

    private void U2(Drawable drawable) {
        if (drawable != null) {
            drawable.setCallback(null);
        }
    }

    private void V2() {
        ColorStateList colorStateList;
        if (this.C0) {
            colorStateList = b.d(this.F);
        } else {
            colorStateList = null;
        }
        this.D0 = colorStateList;
    }

    private void W2() {
        this.O = new RippleDrawable(b.d(j1()), this.N, K0);
    }

    private float d1() {
        Drawable drawable;
        if (this.f17133u0) {
            drawable = this.U;
        } else {
            drawable = this.I;
        }
        float f10 = this.K;
        if (f10 <= 0.0f && drawable != null) {
            f10 = (float) Math.ceil(u.b(this.f17119g0, 24));
            if (drawable.getIntrinsicHeight() <= f10) {
                return drawable.getIntrinsicHeight();
            }
        }
        return f10;
    }

    private float e1() {
        Drawable drawable;
        if (this.f17133u0) {
            drawable = this.U;
        } else {
            drawable = this.I;
        }
        float f10 = this.K;
        if (f10 <= 0.0f && drawable != null) {
            return drawable.getIntrinsicWidth();
        }
        return f10;
    }

    private void f2(ColorStateList colorStateList) {
        if (this.f17138z != colorStateList) {
            this.f17138z = colorStateList;
            onStateChange(getState());
        }
    }

    private void o0(Drawable drawable) {
        if (drawable == null) {
            return;
        }
        drawable.setCallback(this);
        androidx.core.graphics.drawable.a.m(drawable, androidx.core.graphics.drawable.a.f(this));
        drawable.setLevel(getLevel());
        drawable.setVisible(isVisible(), false);
        if (drawable == this.N) {
            if (drawable.isStateful()) {
                drawable.setState(a1());
            }
            androidx.core.graphics.drawable.a.o(drawable, this.P);
            return;
        }
        Drawable drawable2 = this.I;
        if (drawable == drawable2 && this.L) {
            androidx.core.graphics.drawable.a.o(drawable2, this.J);
        }
        if (drawable.isStateful()) {
            drawable.setState(getState());
        }
    }

    private void p0(Rect rect, RectF rectF) {
        rectF.setEmpty();
        if (S2() || R2()) {
            float f10 = this.Y + this.Z;
            float e12 = e1();
            if (androidx.core.graphics.drawable.a.f(this) == 0) {
                float f11 = rect.left + f10;
                rectF.left = f11;
                rectF.right = f11 + e12;
            } else {
                float f12 = rect.right - f10;
                rectF.right = f12;
                rectF.left = f12 - e12;
            }
            float d12 = d1();
            float exactCenterY = rect.exactCenterY() - (d12 / 2.0f);
            rectF.top = exactCenterY;
            rectF.bottom = exactCenterY + d12;
        }
    }

    private ColorFilter p1() {
        ColorFilter colorFilter = this.f17136x0;
        if (colorFilter == null) {
            return this.f17137y0;
        }
        return colorFilter;
    }

    private void r0(Rect rect, RectF rectF) {
        rectF.set(rect);
        if (T2()) {
            float f10 = this.f17118f0 + this.f17117e0 + this.Q + this.f17116d0 + this.f17115c0;
            if (androidx.core.graphics.drawable.a.f(this) == 0) {
                rectF.right = rect.right - f10;
            } else {
                rectF.left = rect.left + f10;
            }
        }
    }

    private static boolean r1(int[] iArr, int i10) {
        if (iArr == null) {
            return false;
        }
        for (int i11 : iArr) {
            if (i11 == i10) {
                return true;
            }
        }
        return false;
    }

    private void s0(Rect rect, RectF rectF) {
        rectF.setEmpty();
        if (T2()) {
            float f10 = this.f17118f0 + this.f17117e0;
            if (androidx.core.graphics.drawable.a.f(this) == 0) {
                float f11 = rect.right - f10;
                rectF.right = f11;
                rectF.left = f11 - this.Q;
            } else {
                float f12 = rect.left + f10;
                rectF.left = f12;
                rectF.right = f12 + this.Q;
            }
            float exactCenterY = rect.exactCenterY();
            float f13 = this.Q;
            float f14 = exactCenterY - (f13 / 2.0f);
            rectF.top = f14;
            rectF.bottom = f14 + f13;
        }
    }

    private void t0(Rect rect, RectF rectF) {
        rectF.setEmpty();
        if (T2()) {
            float f10 = this.f17118f0 + this.f17117e0 + this.Q + this.f17116d0 + this.f17115c0;
            if (androidx.core.graphics.drawable.a.f(this) == 0) {
                float f11 = rect.right;
                rectF.right = f11;
                rectF.left = f11 - f10;
            } else {
                int i10 = rect.left;
                rectF.left = i10;
                rectF.right = i10 + f10;
            }
            rectF.top = rect.top;
            rectF.bottom = rect.bottom;
        }
    }

    private void v0(Rect rect, RectF rectF) {
        rectF.setEmpty();
        if (this.G != null) {
            float q02 = this.Y + q0() + this.f17114b0;
            float u02 = this.f17118f0 + u0() + this.f17115c0;
            if (androidx.core.graphics.drawable.a.f(this) == 0) {
                rectF.left = rect.left + q02;
                rectF.right = rect.right - u02;
            } else {
                rectF.left = rect.left + u02;
                rectF.right = rect.right - q02;
            }
            rectF.top = rect.top;
            rectF.bottom = rect.bottom;
        }
    }

    private static boolean v1(ColorStateList colorStateList) {
        if (colorStateList != null && colorStateList.isStateful()) {
            return true;
        }
        return false;
    }

    private float w0() {
        this.f17126n0.e().getFontMetrics(this.f17122j0);
        Paint.FontMetrics fontMetrics = this.f17122j0;
        return (fontMetrics.descent + fontMetrics.ascent) / 2.0f;
    }

    private static boolean w1(Drawable drawable) {
        if (drawable != null && drawable.isStateful()) {
            return true;
        }
        return false;
    }

    private static boolean x1(d dVar) {
        if (dVar != null && dVar.i() != null && dVar.i().isStateful()) {
            return true;
        }
        return false;
    }

    private boolean y0() {
        if (this.T && this.U != null && this.S) {
            return true;
        }
        return false;
    }

    private void y1(AttributeSet attributeSet, int i10, int i11) {
        TypedArray i12 = s.i(this.f17119g0, attributeSet, R$styleable.Chip, i10, i11, new int[0]);
        this.I0 = i12.hasValue(R$styleable.Chip_shapeAppearance);
        f2(c.a(this.f17119g0, i12, R$styleable.Chip_chipSurfaceColor));
        J1(c.a(this.f17119g0, i12, R$styleable.Chip_chipBackgroundColor));
        X1(i12.getDimension(R$styleable.Chip_chipMinHeight, 0.0f));
        int i13 = R$styleable.Chip_chipCornerRadius;
        if (i12.hasValue(i13)) {
            L1(i12.getDimension(i13, 0.0f));
        }
        b2(c.a(this.f17119g0, i12, R$styleable.Chip_chipStrokeColor));
        d2(i12.getDimension(R$styleable.Chip_chipStrokeWidth, 0.0f));
        C2(c.a(this.f17119g0, i12, R$styleable.Chip_rippleColor));
        H2(i12.getText(R$styleable.Chip_android_text));
        d g10 = c.g(this.f17119g0, i12, R$styleable.Chip_android_textAppearance);
        g10.l(i12.getDimension(R$styleable.Chip_android_textSize, g10.j()));
        I2(g10);
        int i14 = i12.getInt(R$styleable.Chip_android_ellipsize, 0);
        if (i14 != 1) {
            if (i14 != 2) {
                if (i14 == 3) {
                    u2(TextUtils.TruncateAt.END);
                }
            } else {
                u2(TextUtils.TruncateAt.MIDDLE);
            }
        } else {
            u2(TextUtils.TruncateAt.START);
        }
        W1(i12.getBoolean(R$styleable.Chip_chipIconVisible, false));
        if (attributeSet != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "chipIconEnabled") != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "chipIconVisible") == null) {
            W1(i12.getBoolean(R$styleable.Chip_chipIconEnabled, false));
        }
        P1(c.e(this.f17119g0, i12, R$styleable.Chip_chipIcon));
        int i15 = R$styleable.Chip_chipIconTint;
        if (i12.hasValue(i15)) {
            T1(c.a(this.f17119g0, i12, i15));
        }
        R1(i12.getDimension(R$styleable.Chip_chipIconSize, -1.0f));
        s2(i12.getBoolean(R$styleable.Chip_closeIconVisible, false));
        if (attributeSet != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "closeIconEnabled") != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "closeIconVisible") == null) {
            s2(i12.getBoolean(R$styleable.Chip_closeIconEnabled, false));
        }
        g2(c.e(this.f17119g0, i12, R$styleable.Chip_closeIcon));
        q2(c.a(this.f17119g0, i12, R$styleable.Chip_closeIconTint));
        l2(i12.getDimension(R$styleable.Chip_closeIconSize, 0.0f));
        B1(i12.getBoolean(R$styleable.Chip_android_checkable, false));
        I1(i12.getBoolean(R$styleable.Chip_checkedIconVisible, false));
        if (attributeSet != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "checkedIconEnabled") != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "checkedIconVisible") == null) {
            I1(i12.getBoolean(R$styleable.Chip_checkedIconEnabled, false));
        }
        D1(c.e(this.f17119g0, i12, R$styleable.Chip_checkedIcon));
        int i16 = R$styleable.Chip_checkedIconTint;
        if (i12.hasValue(i16)) {
            F1(c.a(this.f17119g0, i12, i16));
        }
        F2(h.b(this.f17119g0, i12, R$styleable.Chip_showMotionSpec));
        v2(h.b(this.f17119g0, i12, R$styleable.Chip_hideMotionSpec));
        Z1(i12.getDimension(R$styleable.Chip_chipStartPadding, 0.0f));
        z2(i12.getDimension(R$styleable.Chip_iconStartPadding, 0.0f));
        x2(i12.getDimension(R$styleable.Chip_iconEndPadding, 0.0f));
        N2(i12.getDimension(R$styleable.Chip_textStartPadding, 0.0f));
        K2(i12.getDimension(R$styleable.Chip_textEndPadding, 0.0f));
        n2(i12.getDimension(R$styleable.Chip_closeIconStartPadding, 0.0f));
        i2(i12.getDimension(R$styleable.Chip_closeIconEndPadding, 0.0f));
        N1(i12.getDimension(R$styleable.Chip_chipEndPadding, 0.0f));
        B2(i12.getDimensionPixelSize(R$styleable.Chip_android_maxWidth, Integer.MAX_VALUE));
        i12.recycle();
    }

    public static a z0(Context context, AttributeSet attributeSet, int i10, int i11) {
        a aVar = new a(context, attributeSet, i10, i11);
        aVar.y1(attributeSet, i10, i11);
        return aVar;
    }

    public void A2(int i10) {
        z2(this.f17119g0.getResources().getDimension(i10));
    }

    public void B1(boolean z10) {
        if (this.S != z10) {
            this.S = z10;
            float q02 = q0();
            if (!z10 && this.f17133u0) {
                this.f17133u0 = false;
            }
            float q03 = q0();
            invalidateSelf();
            if (q02 != q03) {
                z1();
            }
        }
    }

    public void B2(int i10) {
        this.H0 = i10;
    }

    public void C1(int i10) {
        B1(this.f17119g0.getResources().getBoolean(i10));
    }

    public void C2(ColorStateList colorStateList) {
        if (this.F != colorStateList) {
            this.F = colorStateList;
            V2();
            onStateChange(getState());
        }
    }

    public void D1(Drawable drawable) {
        if (this.U != drawable) {
            float q02 = q0();
            this.U = drawable;
            float q03 = q0();
            U2(this.U);
            o0(this.U);
            invalidateSelf();
            if (q02 != q03) {
                z1();
            }
        }
    }

    public void D2(int i10) {
        C2(g.a.a(this.f17119g0, i10));
    }

    public void E1(int i10) {
        D1(g.a.b(this.f17119g0, i10));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void E2(boolean z10) {
        this.G0 = z10;
    }

    public void F1(ColorStateList colorStateList) {
        if (this.V != colorStateList) {
            this.V = colorStateList;
            if (y0()) {
                androidx.core.graphics.drawable.a.o(this.U, colorStateList);
            }
            onStateChange(getState());
        }
    }

    public void F2(h hVar) {
        this.W = hVar;
    }

    public void G1(int i10) {
        F1(g.a.a(this.f17119g0, i10));
    }

    public void G2(int i10) {
        F2(h.c(this.f17119g0, i10));
    }

    public void H1(int i10) {
        I1(this.f17119g0.getResources().getBoolean(i10));
    }

    public void H2(CharSequence charSequence) {
        if (charSequence == null) {
            charSequence = "";
        }
        if (!TextUtils.equals(this.G, charSequence)) {
            this.G = charSequence;
            this.f17126n0.i(true);
            invalidateSelf();
            z1();
        }
    }

    public void I1(boolean z10) {
        boolean z11;
        if (this.T != z10) {
            boolean R2 = R2();
            this.T = z10;
            boolean R22 = R2();
            if (R2 != R22) {
                z11 = true;
            } else {
                z11 = false;
            }
            if (z11) {
                if (R22) {
                    o0(this.U);
                } else {
                    U2(this.U);
                }
                invalidateSelf();
                z1();
            }
        }
    }

    public void I2(d dVar) {
        this.f17126n0.h(dVar, this.f17119g0);
    }

    public Drawable J0() {
        return this.U;
    }

    public void J1(ColorStateList colorStateList) {
        if (this.A != colorStateList) {
            this.A = colorStateList;
            onStateChange(getState());
        }
    }

    public void J2(int i10) {
        I2(new d(this.f17119g0, i10));
    }

    public ColorStateList K0() {
        return this.V;
    }

    public void K1(int i10) {
        J1(g.a.a(this.f17119g0, i10));
    }

    public void K2(float f10) {
        if (this.f17115c0 != f10) {
            this.f17115c0 = f10;
            invalidateSelf();
            z1();
        }
    }

    public ColorStateList L0() {
        return this.A;
    }

    @Deprecated
    public void L1(float f10) {
        if (this.C != f10) {
            this.C = f10;
            setShapeAppearanceModel(E().w(f10));
        }
    }

    public void L2(int i10) {
        K2(this.f17119g0.getResources().getDimension(i10));
    }

    public float M0() {
        if (this.I0) {
            return J();
        }
        return this.C;
    }

    @Deprecated
    public void M1(int i10) {
        L1(this.f17119g0.getResources().getDimension(i10));
    }

    public void M2(float f10) {
        d m12 = m1();
        if (m12 != null) {
            m12.l(f10);
            this.f17126n0.e().setTextSize(f10);
            a();
        }
    }

    public float N0() {
        return this.f17118f0;
    }

    public void N1(float f10) {
        if (this.f17118f0 != f10) {
            this.f17118f0 = f10;
            invalidateSelf();
            z1();
        }
    }

    public void N2(float f10) {
        if (this.f17114b0 != f10) {
            this.f17114b0 = f10;
            invalidateSelf();
            z1();
        }
    }

    public Drawable O0() {
        Drawable drawable = this.I;
        if (drawable != null) {
            return androidx.core.graphics.drawable.a.q(drawable);
        }
        return null;
    }

    public void O1(int i10) {
        N1(this.f17119g0.getResources().getDimension(i10));
    }

    public void O2(int i10) {
        N2(this.f17119g0.getResources().getDimension(i10));
    }

    public float P0() {
        return this.K;
    }

    public void P1(Drawable drawable) {
        Drawable drawable2;
        Drawable O0 = O0();
        if (O0 != drawable) {
            float q02 = q0();
            if (drawable != null) {
                drawable2 = androidx.core.graphics.drawable.a.r(drawable).mutate();
            } else {
                drawable2 = null;
            }
            this.I = drawable2;
            float q03 = q0();
            U2(O0);
            if (S2()) {
                o0(this.I);
            }
            invalidateSelf();
            if (q02 != q03) {
                z1();
            }
        }
    }

    public void P2(boolean z10) {
        if (this.C0 != z10) {
            this.C0 = z10;
            V2();
            onStateChange(getState());
        }
    }

    public ColorStateList Q0() {
        return this.J;
    }

    public void Q1(int i10) {
        P1(g.a.b(this.f17119g0, i10));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean Q2() {
        return this.G0;
    }

    public float R0() {
        return this.B;
    }

    public void R1(float f10) {
        if (this.K != f10) {
            float q02 = q0();
            this.K = f10;
            float q03 = q0();
            invalidateSelf();
            if (q02 != q03) {
                z1();
            }
        }
    }

    public float S0() {
        return this.Y;
    }

    public void S1(int i10) {
        R1(this.f17119g0.getResources().getDimension(i10));
    }

    public ColorStateList T0() {
        return this.D;
    }

    public void T1(ColorStateList colorStateList) {
        this.L = true;
        if (this.J != colorStateList) {
            this.J = colorStateList;
            if (S2()) {
                androidx.core.graphics.drawable.a.o(this.I, colorStateList);
            }
            onStateChange(getState());
        }
    }

    public float U0() {
        return this.E;
    }

    public void U1(int i10) {
        T1(g.a.a(this.f17119g0, i10));
    }

    public Drawable V0() {
        Drawable drawable = this.N;
        if (drawable != null) {
            return androidx.core.graphics.drawable.a.q(drawable);
        }
        return null;
    }

    public void V1(int i10) {
        W1(this.f17119g0.getResources().getBoolean(i10));
    }

    public CharSequence W0() {
        return this.R;
    }

    public void W1(boolean z10) {
        boolean z11;
        if (this.H != z10) {
            boolean S2 = S2();
            this.H = z10;
            boolean S22 = S2();
            if (S2 != S22) {
                z11 = true;
            } else {
                z11 = false;
            }
            if (z11) {
                if (S22) {
                    o0(this.I);
                } else {
                    U2(this.I);
                }
                invalidateSelf();
                z1();
            }
        }
    }

    public float X0() {
        return this.f17117e0;
    }

    public void X1(float f10) {
        if (this.B != f10) {
            this.B = f10;
            invalidateSelf();
            z1();
        }
    }

    public float Y0() {
        return this.Q;
    }

    public void Y1(int i10) {
        X1(this.f17119g0.getResources().getDimension(i10));
    }

    public float Z0() {
        return this.f17116d0;
    }

    public void Z1(float f10) {
        if (this.Y != f10) {
            this.Y = f10;
            invalidateSelf();
            z1();
        }
    }

    @Override // com.google.android.material.internal.p.b
    public void a() {
        z1();
        invalidateSelf();
    }

    public int[] a1() {
        return this.B0;
    }

    public void a2(int i10) {
        Z1(this.f17119g0.getResources().getDimension(i10));
    }

    public ColorStateList b1() {
        return this.P;
    }

    public void b2(ColorStateList colorStateList) {
        if (this.D != colorStateList) {
            this.D = colorStateList;
            if (this.I0) {
                j0(colorStateList);
            }
            onStateChange(getState());
        }
    }

    public void c1(RectF rectF) {
        t0(getBounds(), rectF);
    }

    public void c2(int i10) {
        b2(g.a.a(this.f17119g0, i10));
    }

    public void d2(float f10) {
        if (this.E != f10) {
            this.E = f10;
            this.f17120h0.setStrokeWidth(f10);
            if (this.I0) {
                super.k0(f10);
            }
            invalidateSelf();
        }
    }

    @Override // kb.g, android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        int i10;
        Rect bounds = getBounds();
        if (!bounds.isEmpty() && getAlpha() != 0) {
            int i11 = this.f17135w0;
            if (i11 < 255) {
                i10 = va.a.a(canvas, bounds.left, bounds.top, bounds.right, bounds.bottom, i11);
            } else {
                i10 = 0;
            }
            E0(canvas, bounds);
            B0(canvas, bounds);
            if (this.I0) {
                super.draw(canvas);
            }
            D0(canvas, bounds);
            G0(canvas, bounds);
            C0(canvas, bounds);
            A0(canvas, bounds);
            if (this.G0) {
                I0(canvas, bounds);
            }
            F0(canvas, bounds);
            H0(canvas, bounds);
            if (this.f17135w0 < 255) {
                canvas.restoreToCount(i10);
            }
        }
    }

    public void e2(int i10) {
        d2(this.f17119g0.getResources().getDimension(i10));
    }

    public TextUtils.TruncateAt f1() {
        return this.F0;
    }

    public h g1() {
        return this.X;
    }

    public void g2(Drawable drawable) {
        Drawable drawable2;
        Drawable V0 = V0();
        if (V0 != drawable) {
            float u02 = u0();
            if (drawable != null) {
                drawable2 = androidx.core.graphics.drawable.a.r(drawable).mutate();
            } else {
                drawable2 = null;
            }
            this.N = drawable2;
            if (b.f45143a) {
                W2();
            }
            float u03 = u0();
            U2(V0);
            if (T2()) {
                o0(this.N);
            }
            invalidateSelf();
            if (u02 != u03) {
                z1();
            }
        }
    }

    @Override // kb.g, android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f17135w0;
    }

    @Override // android.graphics.drawable.Drawable
    public ColorFilter getColorFilter() {
        return this.f17136x0;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return (int) this.B;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return Math.min(Math.round(this.Y + q0() + this.f17114b0 + this.f17126n0.f(l1().toString()) + this.f17115c0 + u0() + this.f17118f0), this.H0);
    }

    @Override // kb.g, android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // kb.g, android.graphics.drawable.Drawable
    public void getOutline(Outline outline) {
        if (this.I0) {
            super.getOutline(outline);
            return;
        }
        Rect bounds = getBounds();
        if (!bounds.isEmpty()) {
            outline.setRoundRect(bounds, this.C);
        } else {
            outline.setRoundRect(0, 0, getIntrinsicWidth(), getIntrinsicHeight(), this.C);
        }
        outline.setAlpha(getAlpha() / 255.0f);
    }

    public float h1() {
        return this.f17113a0;
    }

    public void h2(CharSequence charSequence) {
        if (this.R != charSequence) {
            this.R = androidx.core.text.a.c().h(charSequence);
            invalidateSelf();
        }
    }

    public float i1() {
        return this.Z;
    }

    public void i2(float f10) {
        if (this.f17117e0 != f10) {
            this.f17117e0 = f10;
            invalidateSelf();
            if (T2()) {
                z1();
            }
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(Drawable drawable) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.invalidateDrawable(this);
        }
    }

    @Override // kb.g, android.graphics.drawable.Drawable
    public boolean isStateful() {
        if (!v1(this.f17138z) && !v1(this.A) && !v1(this.D) && ((!this.C0 || !v1(this.D0)) && !x1(this.f17126n0.d()) && !y0() && !w1(this.I) && !w1(this.U) && !v1(this.f17139z0))) {
            return false;
        }
        return true;
    }

    public ColorStateList j1() {
        return this.F;
    }

    public void j2(int i10) {
        i2(this.f17119g0.getResources().getDimension(i10));
    }

    public h k1() {
        return this.W;
    }

    public void k2(int i10) {
        g2(g.a.b(this.f17119g0, i10));
    }

    public CharSequence l1() {
        return this.G;
    }

    public void l2(float f10) {
        if (this.Q != f10) {
            this.Q = f10;
            invalidateSelf();
            if (T2()) {
                z1();
            }
        }
    }

    public d m1() {
        return this.f17126n0.d();
    }

    public void m2(int i10) {
        l2(this.f17119g0.getResources().getDimension(i10));
    }

    public float n1() {
        return this.f17115c0;
    }

    public void n2(float f10) {
        if (this.f17116d0 != f10) {
            this.f17116d0 = f10;
            invalidateSelf();
            if (T2()) {
                z1();
            }
        }
    }

    public float o1() {
        return this.f17114b0;
    }

    public void o2(int i10) {
        n2(this.f17119g0.getResources().getDimension(i10));
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onLayoutDirectionChanged(int i10) {
        boolean onLayoutDirectionChanged = super.onLayoutDirectionChanged(i10);
        if (S2()) {
            onLayoutDirectionChanged |= androidx.core.graphics.drawable.a.m(this.I, i10);
        }
        if (R2()) {
            onLayoutDirectionChanged |= androidx.core.graphics.drawable.a.m(this.U, i10);
        }
        if (T2()) {
            onLayoutDirectionChanged |= androidx.core.graphics.drawable.a.m(this.N, i10);
        }
        if (onLayoutDirectionChanged) {
            invalidateSelf();
            return true;
        }
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onLevelChange(int i10) {
        boolean onLevelChange = super.onLevelChange(i10);
        if (S2()) {
            onLevelChange |= this.I.setLevel(i10);
        }
        if (R2()) {
            onLevelChange |= this.U.setLevel(i10);
        }
        if (T2()) {
            onLevelChange |= this.N.setLevel(i10);
        }
        if (onLevelChange) {
            invalidateSelf();
        }
        return onLevelChange;
    }

    @Override // kb.g, android.graphics.drawable.Drawable, com.google.android.material.internal.p.b
    public boolean onStateChange(int[] iArr) {
        if (this.I0) {
            super.onStateChange(iArr);
        }
        return A1(iArr, a1());
    }

    public boolean p2(int[] iArr) {
        if (!Arrays.equals(this.B0, iArr)) {
            this.B0 = iArr;
            if (T2()) {
                return A1(getState(), iArr);
            }
            return false;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public float q0() {
        if (!S2() && !R2()) {
            return 0.0f;
        }
        return this.Z + e1() + this.f17113a0;
    }

    public boolean q1() {
        return this.C0;
    }

    public void q2(ColorStateList colorStateList) {
        if (this.P != colorStateList) {
            this.P = colorStateList;
            if (T2()) {
                androidx.core.graphics.drawable.a.o(this.N, colorStateList);
            }
            onStateChange(getState());
        }
    }

    public void r2(int i10) {
        q2(g.a.a(this.f17119g0, i10));
    }

    public boolean s1() {
        return this.S;
    }

    public void s2(boolean z10) {
        boolean z11;
        if (this.M != z10) {
            boolean T2 = T2();
            this.M = z10;
            boolean T22 = T2();
            if (T2 != T22) {
                z11 = true;
            } else {
                z11 = false;
            }
            if (z11) {
                if (T22) {
                    o0(this.N);
                } else {
                    U2(this.N);
                }
                invalidateSelf();
                z1();
            }
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void scheduleDrawable(Drawable drawable, Runnable runnable, long j10) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.scheduleDrawable(this, runnable, j10);
        }
    }

    @Override // kb.g, android.graphics.drawable.Drawable
    public void setAlpha(int i10) {
        if (this.f17135w0 != i10) {
            this.f17135w0 = i10;
            invalidateSelf();
        }
    }

    @Override // kb.g, android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        if (this.f17136x0 != colorFilter) {
            this.f17136x0 = colorFilter;
            invalidateSelf();
        }
    }

    @Override // kb.g, android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        if (this.f17139z0 != colorStateList) {
            this.f17139z0 = colorStateList;
            onStateChange(getState());
        }
    }

    @Override // kb.g, android.graphics.drawable.Drawable
    public void setTintMode(PorterDuff.Mode mode) {
        if (this.A0 != mode) {
            this.A0 = mode;
            this.f17137y0 = cb.b.h(this, this.f17139z0, mode);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z10, boolean z11) {
        boolean visible = super.setVisible(z10, z11);
        if (S2()) {
            visible |= this.I.setVisible(z10, z11);
        }
        if (R2()) {
            visible |= this.U.setVisible(z10, z11);
        }
        if (T2()) {
            visible |= this.N.setVisible(z10, z11);
        }
        if (visible) {
            invalidateSelf();
        }
        return visible;
    }

    public boolean t1() {
        return w1(this.N);
    }

    public void t2(InterfaceC0329a interfaceC0329a) {
        this.E0 = new WeakReference<>(interfaceC0329a);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public float u0() {
        if (T2()) {
            return this.f17116d0 + this.Q + this.f17117e0;
        }
        return 0.0f;
    }

    public boolean u1() {
        return this.M;
    }

    public void u2(TextUtils.TruncateAt truncateAt) {
        this.F0 = truncateAt;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.unscheduleDrawable(this, runnable);
        }
    }

    public void v2(h hVar) {
        this.X = hVar;
    }

    public void w2(int i10) {
        v2(h.c(this.f17119g0, i10));
    }

    Paint.Align x0(Rect rect, PointF pointF) {
        pointF.set(0.0f, 0.0f);
        Paint.Align align = Paint.Align.LEFT;
        if (this.G != null) {
            float q02 = this.Y + q0() + this.f17114b0;
            if (androidx.core.graphics.drawable.a.f(this) == 0) {
                pointF.x = rect.left + q02;
                align = Paint.Align.LEFT;
            } else {
                pointF.x = rect.right - q02;
                align = Paint.Align.RIGHT;
            }
            pointF.y = rect.centerY() - w0();
        }
        return align;
    }

    public void x2(float f10) {
        if (this.f17113a0 != f10) {
            float q02 = q0();
            this.f17113a0 = f10;
            float q03 = q0();
            invalidateSelf();
            if (q02 != q03) {
                z1();
            }
        }
    }

    public void y2(int i10) {
        x2(this.f17119g0.getResources().getDimension(i10));
    }

    protected void z1() {
        InterfaceC0329a interfaceC0329a = this.E0.get();
        if (interfaceC0329a != null) {
            interfaceC0329a.a();
        }
    }

    public void z2(float f10) {
        if (this.Z != f10) {
            float q02 = q0();
            this.Z = f10;
            float q03 = q0();
            invalidateSelf();
            if (q02 != q03) {
                z1();
            }
        }
    }
}
