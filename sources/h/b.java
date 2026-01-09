package h;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import androidx.appcompat.R$attr;
import androidx.appcompat.R$style;
import androidx.appcompat.R$styleable;
/* compiled from: DrawerArrowDrawable.java */
/* loaded from: classes.dex */
public class b extends Drawable {

    /* renamed from: m  reason: collision with root package name */
    private static final float f44077m = (float) Math.toRadians(45.0d);

    /* renamed from: a  reason: collision with root package name */
    private final Paint f44078a;

    /* renamed from: b  reason: collision with root package name */
    private float f44079b;

    /* renamed from: c  reason: collision with root package name */
    private float f44080c;

    /* renamed from: d  reason: collision with root package name */
    private float f44081d;

    /* renamed from: e  reason: collision with root package name */
    private float f44082e;

    /* renamed from: f  reason: collision with root package name */
    private boolean f44083f;

    /* renamed from: g  reason: collision with root package name */
    private final Path f44084g;

    /* renamed from: h  reason: collision with root package name */
    private final int f44085h;

    /* renamed from: i  reason: collision with root package name */
    private boolean f44086i;

    /* renamed from: j  reason: collision with root package name */
    private float f44087j;

    /* renamed from: k  reason: collision with root package name */
    private float f44088k;

    /* renamed from: l  reason: collision with root package name */
    private int f44089l;

    public b(Context context) {
        Paint paint = new Paint();
        this.f44078a = paint;
        this.f44084g = new Path();
        this.f44086i = false;
        this.f44089l = 2;
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeJoin(Paint.Join.MITER);
        paint.setStrokeCap(Paint.Cap.BUTT);
        paint.setAntiAlias(true);
        TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(null, R$styleable.DrawerArrowToggle, R$attr.drawerArrowStyle, R$style.Base_Widget_AppCompat_DrawerArrowToggle);
        c(obtainStyledAttributes.getColor(R$styleable.DrawerArrowToggle_color, 0));
        b(obtainStyledAttributes.getDimension(R$styleable.DrawerArrowToggle_thickness, 0.0f));
        f(obtainStyledAttributes.getBoolean(R$styleable.DrawerArrowToggle_spinBars, true));
        d(Math.round(obtainStyledAttributes.getDimension(R$styleable.DrawerArrowToggle_gapBetweenBars, 0.0f)));
        this.f44085h = obtainStyledAttributes.getDimensionPixelSize(R$styleable.DrawerArrowToggle_drawableSize, 0);
        this.f44080c = Math.round(obtainStyledAttributes.getDimension(R$styleable.DrawerArrowToggle_barLength, 0.0f));
        this.f44079b = Math.round(obtainStyledAttributes.getDimension(R$styleable.DrawerArrowToggle_arrowHeadLength, 0.0f));
        this.f44081d = obtainStyledAttributes.getDimension(R$styleable.DrawerArrowToggle_arrowShaftLength, 0.0f);
        obtainStyledAttributes.recycle();
    }

    private static float a(float f10, float f11, float f12) {
        return f10 + ((f11 - f10) * f12);
    }

    public void b(float f10) {
        if (this.f44078a.getStrokeWidth() != f10) {
            this.f44078a.setStrokeWidth(f10);
            this.f44088k = (float) ((f10 / 2.0f) * Math.cos(f44077m));
            invalidateSelf();
        }
    }

    public void c(int i10) {
        if (i10 != this.f44078a.getColor()) {
            this.f44078a.setColor(i10);
            invalidateSelf();
        }
    }

    public void d(float f10) {
        if (f10 != this.f44082e) {
            this.f44082e = f10;
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        float f10;
        float f11;
        float f12;
        int i10;
        Rect bounds = getBounds();
        int i11 = this.f44089l;
        boolean z10 = false;
        if (i11 != 0 && (i11 == 1 || (i11 == 3 ? androidx.core.graphics.drawable.a.f(this) == 0 : androidx.core.graphics.drawable.a.f(this) == 1))) {
            z10 = true;
        }
        float f13 = this.f44079b;
        float a10 = a(this.f44080c, (float) Math.sqrt(f13 * f13 * 2.0f), this.f44087j);
        float a11 = a(this.f44080c, this.f44081d, this.f44087j);
        float round = Math.round(a(0.0f, this.f44088k, this.f44087j));
        float a12 = a(0.0f, f44077m, this.f44087j);
        if (z10) {
            f10 = 0.0f;
        } else {
            f10 = -180.0f;
        }
        if (z10) {
            f11 = 180.0f;
        } else {
            f11 = 0.0f;
        }
        float a13 = a(f10, f11, this.f44087j);
        double d10 = a10;
        double d11 = a12;
        boolean z11 = z10;
        float round2 = (float) Math.round(Math.cos(d11) * d10);
        float round3 = (float) Math.round(d10 * Math.sin(d11));
        this.f44084g.rewind();
        float a14 = a(this.f44082e + this.f44078a.getStrokeWidth(), -this.f44088k, this.f44087j);
        float f14 = (-a11) / 2.0f;
        this.f44084g.moveTo(f14 + round, 0.0f);
        this.f44084g.rLineTo(a11 - (round * 2.0f), 0.0f);
        this.f44084g.moveTo(f14, a14);
        this.f44084g.rLineTo(round2, round3);
        this.f44084g.moveTo(f14, -a14);
        this.f44084g.rLineTo(round2, -round3);
        this.f44084g.close();
        canvas.save();
        float strokeWidth = this.f44078a.getStrokeWidth();
        float height = bounds.height() - (3.0f * strokeWidth);
        canvas.translate(bounds.centerX(), ((((int) (height - (2.0f * f12))) / 4) * 2) + (strokeWidth * 1.5f) + this.f44082e);
        if (this.f44083f) {
            if (this.f44086i ^ z11) {
                i10 = -1;
            } else {
                i10 = 1;
            }
            canvas.rotate(a13 * i10);
        } else if (z11) {
            canvas.rotate(180.0f);
        }
        canvas.drawPath(this.f44084g, this.f44078a);
        canvas.restore();
    }

    public void e(float f10) {
        if (this.f44087j != f10) {
            this.f44087j = f10;
            invalidateSelf();
        }
    }

    public void f(boolean z10) {
        if (this.f44083f != z10) {
            this.f44083f = z10;
            invalidateSelf();
        }
    }

    public void g(boolean z10) {
        if (this.f44086i != z10) {
            this.f44086i = z10;
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.f44085h;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.f44085h;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i10) {
        if (i10 != this.f44078a.getAlpha()) {
            this.f44078a.setAlpha(i10);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f44078a.setColorFilter(colorFilter);
        invalidateSelf();
    }
}
