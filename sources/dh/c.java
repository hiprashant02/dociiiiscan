package dh;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.util.Log;
import android.view.View;
import com.microsoft.identity.common.java.cache.CacheKeyValueDelegate;
import org.opencv.android.LoaderCallbackInterface;
/* compiled from: IconicsDrawable.java */
/* loaded from: classes2.dex */
public class c extends Drawable {
    private String A;
    private ColorStateList B;
    private PorterDuff.Mode C;
    private ColorFilter D;
    private ColorFilter E;

    /* renamed from: a  reason: collision with root package name */
    protected Context f41470a;

    /* renamed from: b  reason: collision with root package name */
    private int f41471b;

    /* renamed from: c  reason: collision with root package name */
    private int f41472c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f41473d;

    /* renamed from: e  reason: collision with root package name */
    protected final b<TextPaint> f41474e;

    /* renamed from: f  reason: collision with root package name */
    protected final b<Paint> f41475f;

    /* renamed from: g  reason: collision with root package name */
    protected final b<Paint> f41476g;

    /* renamed from: h  reason: collision with root package name */
    private boolean f41477h;

    /* renamed from: i  reason: collision with root package name */
    protected final b<Paint> f41478i;

    /* renamed from: j  reason: collision with root package name */
    private boolean f41479j;

    /* renamed from: k  reason: collision with root package name */
    private int f41480k;

    /* renamed from: l  reason: collision with root package name */
    private int f41481l;

    /* renamed from: m  reason: collision with root package name */
    private final Rect f41482m;

    /* renamed from: n  reason: collision with root package name */
    private final RectF f41483n;

    /* renamed from: o  reason: collision with root package name */
    private final Path f41484o;

    /* renamed from: p  reason: collision with root package name */
    private int f41485p;

    /* renamed from: q  reason: collision with root package name */
    private int f41486q;

    /* renamed from: r  reason: collision with root package name */
    private int f41487r;

    /* renamed from: s  reason: collision with root package name */
    private int f41488s;

    /* renamed from: t  reason: collision with root package name */
    private int f41489t;

    /* renamed from: u  reason: collision with root package name */
    private int f41490u;

    /* renamed from: v  reason: collision with root package name */
    private float f41491v;

    /* renamed from: w  reason: collision with root package name */
    private float f41492w;

    /* renamed from: x  reason: collision with root package name */
    private float f41493x;

    /* renamed from: y  reason: collision with root package name */
    private int f41494y;

    /* renamed from: z  reason: collision with root package name */
    private hh.a f41495z;

    public c(Context context) {
        this.f41471b = -1;
        this.f41472c = -1;
        this.f41473d = false;
        b<TextPaint> i10 = new b(new TextPaint(1)).i(ColorStateList.valueOf(-16777216));
        this.f41474e = i10;
        this.f41475f = new b<>(new Paint(1));
        b<Paint> bVar = new b<>(new Paint(1));
        this.f41476g = bVar;
        b<Paint> bVar2 = new b<>(new Paint(1));
        this.f41478i = bVar2;
        this.f41480k = -1;
        this.f41481l = -1;
        this.f41482m = new Rect();
        this.f41483n = new RectF();
        this.f41484o = new Path();
        this.f41488s = 0;
        this.f41489t = 0;
        this.f41490u = LoaderCallbackInterface.INIT_FAILED;
        this.f41491v = 0.0f;
        this.f41492w = 0.0f;
        this.f41493x = 0.0f;
        this.f41494y = 0;
        this.C = PorterDuff.Mode.SRC_IN;
        this.f41470a = context.getApplicationContext();
        i10.f().setStyle(Paint.Style.FILL);
        i10.f().setTextAlign(Paint.Align.CENTER);
        i10.f().setUnderlineText(false);
        bVar.f().setStyle(Paint.Style.STROKE);
        bVar2.f().setStyle(Paint.Style.STROKE);
        w(' ');
    }

    private void C(Rect rect) {
        this.f41484o.offset(((rect.centerX() - (this.f41483n.width() / 2.0f)) - this.f41483n.left) + this.f41488s, ((rect.centerY() - (this.f41483n.height() / 2.0f)) - this.f41483n.top) + this.f41489t);
    }

    private void T(Rect rect) {
        int i10 = this.f41485p;
        if (i10 >= 0 && i10 * 2 <= rect.width() && this.f41485p * 2 <= rect.height()) {
            Rect rect2 = this.f41482m;
            int i11 = rect.left;
            int i12 = this.f41485p;
            rect2.set(i11 + i12, rect.top + i12, rect.right - i12, rect.bottom - i12);
        }
    }

    private void U(Rect rect) {
        int i10;
        String valueOf;
        float height = rect.height();
        if (this.f41473d) {
            i10 = 1;
        } else {
            i10 = 2;
        }
        float f10 = height * i10;
        this.f41474e.f().setTextSize(f10);
        hh.a aVar = this.f41495z;
        if (aVar != null) {
            valueOf = String.valueOf(aVar.getCharacter());
        } else {
            valueOf = String.valueOf(this.A);
        }
        this.f41474e.f().getTextPath(valueOf, 0, valueOf.length(), 0.0f, rect.height(), this.f41484o);
        this.f41484o.computeBounds(this.f41483n, true);
        if (!this.f41473d) {
            float width = this.f41482m.width() / this.f41483n.width();
            float height2 = this.f41482m.height() / this.f41483n.height();
            if (width >= height2) {
                width = height2;
            }
            this.f41474e.f().setTextSize(f10 * width);
            this.f41474e.f().getTextPath(valueOf, 0, valueOf.length(), 0.0f, rect.height(), this.f41484o);
            this.f41484o.computeBounds(this.f41483n, true);
        }
    }

    private void V() {
        ColorStateList colorStateList = this.B;
        if (colorStateList == null) {
            this.D = null;
        } else {
            this.D = new PorterDuffColorFilter(colorStateList.getColorForState(getState(), 0), this.C);
        }
    }

    private <T extends c> T r(T t10) {
        t10.l(this.f41474e.e()).N(this.f41471b).O(this.f41472c).y(this.f41488s).z(this.f41489t).E(this.f41485p).S(this.f41474e.f().getTypeface()).d(this.f41475f.e()).H(this.f41480k).I(this.f41481l).o(this.f41476g.e()).q(this.f41486q).t(this.f41477h).g(this.f41478i.e()).i(this.f41487r).s(this.f41479j).K(this.f41491v, this.f41492w, this.f41493x, this.f41494y).b(this.f41490u);
        hh.a aVar = this.f41495z;
        if (aVar != null) {
            t10.v(aVar);
        } else {
            String str = this.A;
            if (str != null) {
                t10.A(str);
            }
        }
        return t10;
    }

    public c A(String str) {
        return B(str, null);
    }

    public c B(String str, Typeface typeface) {
        this.A = str;
        this.f41495z = null;
        TextPaint f10 = this.f41474e.f();
        if (typeface == null) {
            typeface = Typeface.DEFAULT;
        }
        f10.setTypeface(typeface);
        invalidateSelf();
        return this;
    }

    public c D(int i10) {
        return E(ih.c.a(this.f41470a, i10));
    }

    public c E(int i10) {
        if (this.f41485p != i10) {
            this.f41485p = i10;
            if (this.f41477h) {
                this.f41485p = i10 + this.f41486q;
            }
            if (this.f41479j) {
                this.f41485p += this.f41487r;
            }
            invalidateSelf();
        }
        return this;
    }

    public c F(int i10) {
        return G(ih.c.a(this.f41470a, i10));
    }

    public c G(int i10) {
        this.f41481l = i10;
        this.f41480k = i10;
        invalidateSelf();
        return this;
    }

    public c H(int i10) {
        this.f41480k = i10;
        invalidateSelf();
        return this;
    }

    public c I(int i10) {
        this.f41481l = i10;
        invalidateSelf();
        return this;
    }

    public c J(float f10, float f11, float f12, int i10) {
        return K(ih.c.a(this.f41470a, f10), ih.c.a(this.f41470a, f11), ih.c.a(this.f41470a, f12), i10);
    }

    public c K(float f10, float f11, float f12, int i10) {
        this.f41491v = f10;
        this.f41492w = f11;
        this.f41493x = f12;
        this.f41494y = i10;
        this.f41474e.f().setShadowLayer(f10, f11, f12, i10);
        invalidateSelf();
        return this;
    }

    public c L(int i10) {
        return M(ih.c.a(this.f41470a, i10));
    }

    public c M(int i10) {
        this.f41472c = i10;
        this.f41471b = i10;
        setBounds(0, 0, i10, i10);
        invalidateSelf();
        return this;
    }

    public c N(int i10) {
        this.f41471b = i10;
        setBounds(0, 0, i10, this.f41472c);
        invalidateSelf();
        return this;
    }

    public c O(int i10) {
        this.f41472c = i10;
        setBounds(0, 0, this.f41471b, i10);
        invalidateSelf();
        return this;
    }

    public c P(Paint.Style style) {
        this.f41474e.f().setStyle(style);
        invalidateSelf();
        return this;
    }

    public eh.a Q() {
        return (eh.a) r(new eh.a(this.f41470a));
    }

    public Bitmap R() {
        if (this.f41471b == -1 || this.f41472c == -1) {
            a();
        }
        Bitmap createBitmap = Bitmap.createBitmap(getIntrinsicWidth(), getIntrinsicHeight(), Bitmap.Config.ARGB_8888);
        P(Paint.Style.FILL);
        Canvas canvas = new Canvas(createBitmap);
        setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
        draw(canvas);
        return createBitmap;
    }

    public c S(Typeface typeface) {
        this.f41474e.f().setTypeface(typeface);
        invalidateSelf();
        return this;
    }

    public c a() {
        return L(24).D(1);
    }

    public c b(int i10) {
        setAlpha(i10);
        return this;
    }

    public c c(int i10) {
        return d(ColorStateList.valueOf(i10));
    }

    @Override // android.graphics.drawable.Drawable
    public void clearColorFilter() {
        this.E = null;
        invalidateSelf();
    }

    public c d(ColorStateList colorStateList) {
        boolean z10;
        if (colorStateList != null) {
            boolean z11 = true;
            if (this.f41480k == -1) {
                this.f41480k = 0;
                z10 = true;
            } else {
                z10 = false;
            }
            if (this.f41481l == -1) {
                this.f41481l = 0;
                z10 = true;
            }
            this.f41475f.i(colorStateList);
            if (!this.f41475f.a(getState())) {
                z11 = z10;
            }
            if (z11) {
                invalidateSelf();
            }
        }
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        if (this.f41495z == null && this.A == null) {
            return;
        }
        Rect bounds = getBounds();
        T(bounds);
        U(bounds);
        C(bounds);
        if (this.f41481l > -1 && this.f41480k > -1) {
            if (this.f41479j) {
                float f10 = this.f41487r / 2.0f;
                RectF rectF = new RectF(f10, f10, bounds.width() - f10, bounds.height() - f10);
                canvas.drawRoundRect(rectF, this.f41480k, this.f41481l, this.f41475f.f());
                canvas.drawRoundRect(rectF, this.f41480k, this.f41481l, this.f41478i.f());
            } else {
                canvas.drawRoundRect(new RectF(0.0f, 0.0f, bounds.width(), bounds.height()), this.f41480k, this.f41481l, this.f41475f.f());
            }
        }
        try {
            this.f41484o.close();
        } catch (Exception unused) {
        }
        if (this.f41477h) {
            canvas.drawPath(this.f41484o, this.f41476g.f());
        }
        TextPaint f11 = this.f41474e.f();
        ColorFilter colorFilter = this.E;
        if (colorFilter == null) {
            colorFilter = this.D;
        }
        f11.setColorFilter(colorFilter);
        canvas.drawPath(this.f41484o, this.f41474e.f());
    }

    public c e(int i10) {
        return c(androidx.core.content.b.getColor(this.f41470a, i10));
    }

    public c f(int i10) {
        return g(ColorStateList.valueOf(i10));
    }

    public c g(ColorStateList colorStateList) {
        if (colorStateList != null) {
            this.f41478i.i(colorStateList);
            if (this.f41478i.a(getState())) {
                invalidateSelf();
            }
        }
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f41490u;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.f41472c;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.f41471b;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        if (this.D != null || this.f41474e.f().getColorFilter() != null) {
            return -3;
        }
        int alpha = getAlpha();
        if (alpha != 0) {
            if (alpha != 255) {
                return -3;
            }
            return -1;
        }
        return -2;
    }

    public c h(int i10) {
        return i(ih.c.a(this.f41470a, i10));
    }

    public c i(int i10) {
        this.f41487r = i10;
        this.f41478i.f().setStrokeWidth(i10);
        s(true);
        invalidateSelf();
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        ColorStateList colorStateList;
        if (!this.f41474e.g() && !this.f41476g.g() && !this.f41475f.g() && !this.f41478i.g() && ((colorStateList = this.B) == null || !colorStateList.isStateful())) {
            return false;
        }
        return true;
    }

    /* renamed from: j */
    public c clone() {
        return r(new c(this.f41470a));
    }

    public c k(int i10) {
        return l(ColorStateList.valueOf(i10));
    }

    public c l(ColorStateList colorStateList) {
        if (colorStateList != null) {
            this.f41474e.i(colorStateList);
            if (this.f41474e.a(getState())) {
                invalidateSelf();
            }
        }
        return this;
    }

    public c m(int i10) {
        return k(androidx.core.content.b.getColor(this.f41470a, i10));
    }

    public c n(int i10) {
        return o(ColorStateList.valueOf(i10));
    }

    public c o(ColorStateList colorStateList) {
        if (colorStateList != null) {
            this.f41476g.i(colorStateList);
            if (this.f41476g.a(getState())) {
                invalidateSelf();
            }
        }
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        C(rect);
        try {
            this.f41484o.close();
        } catch (Exception unused) {
        }
        super.onBoundsChange(rect);
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onStateChange(int[] iArr) {
        boolean a10 = this.f41478i.a(iArr) | this.f41474e.a(iArr) | this.f41476g.a(iArr) | this.f41475f.a(iArr);
        if (this.B != null) {
            V();
            return true;
        }
        return a10;
    }

    public c p(int i10) {
        return q(ih.c.a(this.f41470a, i10));
    }

    public c q(int i10) {
        this.f41486q = i10;
        this.f41476g.f().setStrokeWidth(i10);
        t(true);
        invalidateSelf();
        return this;
    }

    public c s(boolean z10) {
        int i10;
        if (this.f41479j != z10) {
            this.f41479j = z10;
            int i11 = this.f41485p;
            if (z10) {
                i10 = 1;
            } else {
                i10 = -1;
            }
            this.f41485p = i11 + (i10 * this.f41487r * 2);
            invalidateSelf();
        }
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i10) {
        this.f41474e.h(i10);
        this.f41476g.h(i10);
        this.f41475f.h(i10);
        this.f41478i.h(i10);
        this.f41490u = i10;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.E = colorFilter;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setState(int[] iArr) {
        ColorStateList colorStateList;
        if (!super.setState(iArr) && !this.f41474e.g() && !this.f41476g.g() && !this.f41475f.g() && !this.f41478i.g() && ((colorStateList = this.B) == null || !colorStateList.isStateful())) {
            return false;
        }
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        this.B = colorStateList;
        V();
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintMode(PorterDuff.Mode mode) {
        this.C = mode;
        V();
        invalidateSelf();
    }

    public c t(boolean z10) {
        int i10;
        if (this.f41477h != z10) {
            this.f41477h = z10;
            int i11 = this.f41485p;
            if (z10) {
                i10 = 1;
            } else {
                i10 = -1;
            }
            this.f41485p = i11 + (i10 * this.f41486q);
            invalidateSelf();
        }
        return this;
    }

    public c u(View view) {
        view.setLayerType(1, null);
        return this;
    }

    public c v(hh.a aVar) {
        this.f41495z = aVar;
        this.A = null;
        this.f41474e.f().setTypeface(aVar.getTypeface().c(this.f41470a));
        invalidateSelf();
        return this;
    }

    public c w(Character ch2) {
        return B(ch2.toString(), null);
    }

    public c x(String str) {
        try {
            hh.b a10 = a.a(this.f41470a, str.substring(0, 3));
            str = str.replace(CacheKeyValueDelegate.CACHE_VALUE_SEPARATOR, "_");
            v(a10.a(str));
        } catch (Exception unused) {
            String str2 = a.f41463a;
            Log.e(str2, "Wrong icon name: " + str);
        }
        return this;
    }

    public c y(int i10) {
        this.f41488s = i10;
        invalidateSelf();
        return this;
    }

    public c z(int i10) {
        this.f41489t = i10;
        invalidateSelf();
        return this;
    }

    public c(Context context, hh.a aVar) {
        this(context);
        v(aVar);
    }
}
