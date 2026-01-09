package jl;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.View;
import me.dm7.barcodescanner.core.R$color;
import me.dm7.barcodescanner.core.R$integer;
import org.opencv.android.LoaderCallbackInterface;
/* compiled from: ViewFinderView.java */
/* loaded from: classes5.dex */
public class h extends View implements g {

    /* renamed from: m  reason: collision with root package name */
    private static final int[] f47261m = {0, 64, 128, 192, LoaderCallbackInterface.INIT_FAILED, 192, 128, 64};

    /* renamed from: a  reason: collision with root package name */
    private Rect f47262a;

    /* renamed from: b  reason: collision with root package name */
    private int f47263b;

    /* renamed from: c  reason: collision with root package name */
    private final int f47264c;

    /* renamed from: d  reason: collision with root package name */
    private final int f47265d;

    /* renamed from: e  reason: collision with root package name */
    private final int f47266e;

    /* renamed from: f  reason: collision with root package name */
    private final int f47267f;

    /* renamed from: g  reason: collision with root package name */
    private final int f47268g;

    /* renamed from: h  reason: collision with root package name */
    protected Paint f47269h;

    /* renamed from: i  reason: collision with root package name */
    protected Paint f47270i;

    /* renamed from: j  reason: collision with root package name */
    protected Paint f47271j;

    /* renamed from: k  reason: collision with root package name */
    protected int f47272k;

    /* renamed from: l  reason: collision with root package name */
    protected boolean f47273l;

    public h(Context context) {
        super(context);
        this.f47264c = getResources().getColor(R$color.viewfinder_laser);
        this.f47265d = getResources().getColor(R$color.viewfinder_mask);
        this.f47266e = getResources().getColor(R$color.viewfinder_border);
        this.f47267f = getResources().getInteger(R$integer.viewfinder_border_width);
        this.f47268g = getResources().getInteger(R$integer.viewfinder_border_length);
        e();
    }

    private void e() {
        Paint paint = new Paint();
        this.f47269h = paint;
        paint.setColor(this.f47264c);
        this.f47269h.setStyle(Paint.Style.FILL);
        Paint paint2 = new Paint();
        this.f47270i = paint2;
        paint2.setColor(this.f47265d);
        Paint paint3 = new Paint();
        this.f47271j = paint3;
        paint3.setColor(this.f47266e);
        this.f47271j.setStyle(Paint.Style.STROKE);
        this.f47271j.setStrokeWidth(this.f47267f);
        this.f47272k = this.f47268g;
    }

    @Override // jl.g
    public void a() {
        f();
        invalidate();
    }

    public void b(Canvas canvas) {
        Rect framingRect = getFramingRect();
        Paint paint = this.f47269h;
        int[] iArr = f47261m;
        paint.setAlpha(iArr[this.f47263b]);
        this.f47263b = (this.f47263b + 1) % iArr.length;
        int height = (framingRect.height() / 2) + framingRect.top;
        canvas.drawRect(framingRect.left + 2, height - 1, framingRect.right - 1, height + 2, this.f47269h);
        postInvalidateDelayed(80L, framingRect.left - 10, framingRect.top - 10, framingRect.right + 10, framingRect.bottom + 10);
    }

    public void c(Canvas canvas) {
        Rect framingRect = getFramingRect();
        int i10 = framingRect.left;
        int i11 = framingRect.top;
        canvas.drawLine(i10 - 1, i11 - 1, i10 - 1, (i11 - 1) + this.f47272k, this.f47271j);
        int i12 = framingRect.left;
        int i13 = framingRect.top;
        canvas.drawLine(i12 - 1, i13 - 1, (i12 - 1) + this.f47272k, i13 - 1, this.f47271j);
        int i14 = framingRect.left;
        int i15 = framingRect.bottom;
        canvas.drawLine(i14 - 1, i15 + 1, i14 - 1, (i15 + 1) - this.f47272k, this.f47271j);
        int i16 = framingRect.left;
        int i17 = framingRect.bottom;
        canvas.drawLine(i16 - 1, i17 + 1, (i16 - 1) + this.f47272k, i17 + 1, this.f47271j);
        int i18 = framingRect.right;
        int i19 = framingRect.top;
        canvas.drawLine(i18 + 1, i19 - 1, i18 + 1, (i19 - 1) + this.f47272k, this.f47271j);
        int i20 = framingRect.right;
        int i21 = framingRect.top;
        canvas.drawLine(i20 + 1, i21 - 1, (i20 + 1) - this.f47272k, i21 - 1, this.f47271j);
        int i22 = framingRect.right;
        int i23 = framingRect.bottom;
        canvas.drawLine(i22 + 1, i23 + 1, i22 + 1, (i23 + 1) - this.f47272k, this.f47271j);
        int i24 = framingRect.right;
        int i25 = framingRect.bottom;
        canvas.drawLine(i24 + 1, i25 + 1, (i24 + 1) - this.f47272k, i25 + 1, this.f47271j);
    }

    public void d(Canvas canvas) {
        int width = canvas.getWidth();
        int height = canvas.getHeight();
        Rect framingRect = getFramingRect();
        float f10 = width;
        canvas.drawRect(0.0f, 0.0f, f10, framingRect.top, this.f47270i);
        canvas.drawRect(0.0f, framingRect.top, framingRect.left, framingRect.bottom + 1, this.f47270i);
        canvas.drawRect(framingRect.right + 1, framingRect.top, f10, framingRect.bottom + 1, this.f47270i);
        canvas.drawRect(0.0f, framingRect.bottom + 1, f10, height, this.f47270i);
    }

    public synchronized void f() {
        int width;
        int i10;
        int width2;
        Point point = new Point(getWidth(), getHeight());
        int a10 = f.a(getContext());
        if (this.f47273l) {
            if (a10 != 1) {
                width2 = getHeight();
            } else {
                width2 = getWidth();
            }
            width = (int) (width2 * 0.625f);
            i10 = width;
        } else if (a10 != 1) {
            int height = (int) (getHeight() * 0.625f);
            i10 = height;
            width = (int) (height * 1.4f);
        } else {
            width = (int) (getWidth() * 0.75f);
            i10 = (int) (width * 0.75f);
        }
        if (width > getWidth()) {
            width = getWidth() - 50;
        }
        if (i10 > getHeight()) {
            i10 = getHeight() - 50;
        }
        int i11 = (point.x - width) / 2;
        int i12 = (point.y - i10) / 2;
        this.f47262a = new Rect(i11, i12, width + i11, i10 + i12);
    }

    @Override // jl.g
    public Rect getFramingRect() {
        return this.f47262a;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        if (getFramingRect() == null) {
            return;
        }
        d(canvas);
        c(canvas);
        b(canvas);
    }

    @Override // android.view.View
    protected void onSizeChanged(int i10, int i11, int i12, int i13) {
        f();
    }

    public void setBorderColor(int i10) {
        this.f47271j.setColor(i10);
    }

    public void setBorderLineLength(int i10) {
        this.f47272k = i10;
    }

    public void setBorderStrokeWidth(int i10) {
        this.f47271j.setStrokeWidth(i10);
    }

    public void setLaserColor(int i10) {
        this.f47269h.setColor(i10);
    }

    public void setMaskColor(int i10) {
        this.f47270i.setColor(i10);
    }

    public void setSquareViewFinder(boolean z10) {
        this.f47273l = z10;
    }
}
