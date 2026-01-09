package com.jaredrummler.android.colorpicker;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.widget.Toast;
import androidx.core.view.g1;
import com.ironsource.b9;
import java.util.Locale;
/* loaded from: classes4.dex */
public class ColorPanelView extends View {

    /* renamed from: a  reason: collision with root package name */
    private Drawable f28716a;

    /* renamed from: b  reason: collision with root package name */
    private Paint f28717b;

    /* renamed from: c  reason: collision with root package name */
    private Paint f28718c;

    /* renamed from: d  reason: collision with root package name */
    private Paint f28719d;

    /* renamed from: e  reason: collision with root package name */
    private Paint f28720e;

    /* renamed from: f  reason: collision with root package name */
    private Rect f28721f;

    /* renamed from: g  reason: collision with root package name */
    private Rect f28722g;

    /* renamed from: h  reason: collision with root package name */
    private RectF f28723h;

    /* renamed from: i  reason: collision with root package name */
    private boolean f28724i;

    /* renamed from: j  reason: collision with root package name */
    private int f28725j;

    /* renamed from: k  reason: collision with root package name */
    private int f28726k;

    /* renamed from: l  reason: collision with root package name */
    private int f28727l;

    /* renamed from: m  reason: collision with root package name */
    private int f28728m;

    public ColorPanelView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private void a(Context context, AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R$styleable.ColorPanelView);
        this.f28728m = obtainStyledAttributes.getInt(R$styleable.ColorPanelView_cpv_colorShape, 1);
        boolean z10 = obtainStyledAttributes.getBoolean(R$styleable.ColorPanelView_cpv_showOldColor, false);
        this.f28724i = z10;
        if (z10 && this.f28728m != 1) {
            throw new IllegalStateException("Color preview is only available in circle mode");
        }
        this.f28726k = obtainStyledAttributes.getColor(R$styleable.ColorPanelView_cpv_borderColor, -9539986);
        obtainStyledAttributes.recycle();
        if (this.f28726k == -9539986) {
            TypedArray obtainStyledAttributes2 = context.obtainStyledAttributes(new TypedValue().data, new int[]{16842808});
            this.f28726k = obtainStyledAttributes2.getColor(0, this.f28726k);
            obtainStyledAttributes2.recycle();
        }
        this.f28725j = d.a(context, 1.0f);
        Paint paint = new Paint();
        this.f28717b = paint;
        paint.setAntiAlias(true);
        Paint paint2 = new Paint();
        this.f28718c = paint2;
        paint2.setAntiAlias(true);
        if (this.f28724i) {
            this.f28720e = new Paint();
        }
        if (this.f28728m == 1) {
            Bitmap bitmap = ((BitmapDrawable) context.getResources().getDrawable(R$drawable.cpv_alpha)).getBitmap();
            Paint paint3 = new Paint();
            this.f28719d = paint3;
            paint3.setAntiAlias(true);
            Shader.TileMode tileMode = Shader.TileMode.REPEAT;
            this.f28719d.setShader(new BitmapShader(bitmap, tileMode, tileMode));
        }
    }

    private void b() {
        Rect rect = this.f28721f;
        int i10 = rect.left;
        int i11 = this.f28725j;
        this.f28723h = new RectF(i10 + i11, rect.top + i11, rect.right - i11, rect.bottom - i11);
    }

    private void c() {
        Rect rect = this.f28721f;
        int i10 = rect.left;
        int i11 = this.f28725j;
        this.f28722g = new Rect(i10 + i11, rect.top + i11, rect.right - i11, rect.bottom - i11);
        a aVar = new a(d.a(getContext(), 4.0f));
        this.f28716a = aVar;
        aVar.setBounds(Math.round(this.f28722g.left), Math.round(this.f28722g.top), Math.round(this.f28722g.right), Math.round(this.f28722g.bottom));
    }

    public void d() {
        int[] iArr = new int[2];
        Rect rect = new Rect();
        getLocationOnScreen(iArr);
        getWindowVisibleDisplayFrame(rect);
        Context context = getContext();
        int width = getWidth();
        int height = getHeight();
        int i10 = iArr[1] + (height / 2);
        int i11 = iArr[0] + (width / 2);
        if (g1.B(this) == 0) {
            i11 = context.getResources().getDisplayMetrics().widthPixels - i11;
        }
        StringBuilder sb2 = new StringBuilder("#");
        if (Color.alpha(this.f28727l) != 255) {
            sb2.append(Integer.toHexString(this.f28727l).toUpperCase(Locale.ENGLISH));
        } else {
            sb2.append(String.format("%06X", Integer.valueOf(16777215 & this.f28727l)).toUpperCase(Locale.ENGLISH));
        }
        Toast makeText = Toast.makeText(context, sb2.toString(), 0);
        if (i10 < rect.height()) {
            makeText.setGravity(8388661, i11, (iArr[1] + height) - rect.top);
        } else {
            makeText.setGravity(81, 0, height);
        }
        makeText.show();
    }

    public int getBorderColor() {
        return this.f28726k;
    }

    public int getColor() {
        return this.f28727l;
    }

    public int getShape() {
        return this.f28728m;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        this.f28717b.setColor(this.f28726k);
        this.f28718c.setColor(this.f28727l);
        int i10 = this.f28728m;
        if (i10 == 0) {
            if (this.f28725j > 0) {
                canvas.drawRect(this.f28721f, this.f28717b);
            }
            Drawable drawable = this.f28716a;
            if (drawable != null) {
                drawable.draw(canvas);
            }
            canvas.drawRect(this.f28722g, this.f28718c);
        } else if (i10 == 1) {
            int measuredWidth = getMeasuredWidth() / 2;
            if (this.f28725j > 0) {
                canvas.drawCircle(getMeasuredWidth() / 2, getMeasuredHeight() / 2, measuredWidth, this.f28717b);
            }
            if (Color.alpha(this.f28727l) < 255) {
                canvas.drawCircle(getMeasuredWidth() / 2, getMeasuredHeight() / 2, measuredWidth - this.f28725j, this.f28719d);
            }
            if (this.f28724i) {
                canvas.drawArc(this.f28723h, 90.0f, 180.0f, true, this.f28720e);
                canvas.drawArc(this.f28723h, 270.0f, 180.0f, true, this.f28718c);
                return;
            }
            canvas.drawCircle(getMeasuredWidth() / 2, getMeasuredHeight() / 2, measuredWidth - this.f28725j, this.f28718c);
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i10, int i11) {
        int i12 = this.f28728m;
        if (i12 == 0) {
            setMeasuredDimension(View.MeasureSpec.getSize(i10), View.MeasureSpec.getSize(i11));
        } else if (i12 == 1) {
            super.onMeasure(i10, i10);
            setMeasuredDimension(getMeasuredWidth(), getMeasuredWidth());
        } else {
            super.onMeasure(i10, i11);
        }
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (parcelable instanceof Bundle) {
            Bundle bundle = (Bundle) parcelable;
            this.f28727l = bundle.getInt(b9.h.S);
            parcelable = bundle.getParcelable("instanceState");
        }
        super.onRestoreInstanceState(parcelable);
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        Bundle bundle = new Bundle();
        bundle.putParcelable("instanceState", super.onSaveInstanceState());
        bundle.putInt(b9.h.S, this.f28727l);
        return bundle;
    }

    @Override // android.view.View
    protected void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        if (this.f28728m == 0 || this.f28724i) {
            Rect rect = new Rect();
            this.f28721f = rect;
            rect.left = getPaddingLeft();
            this.f28721f.right = i10 - getPaddingRight();
            this.f28721f.top = getPaddingTop();
            this.f28721f.bottom = i11 - getPaddingBottom();
            if (this.f28724i) {
                b();
            } else {
                c();
            }
        }
    }

    public void setBorderColor(int i10) {
        this.f28726k = i10;
        invalidate();
    }

    public void setColor(int i10) {
        this.f28727l = i10;
        invalidate();
    }

    public void setOriginalColor(int i10) {
        Paint paint = this.f28720e;
        if (paint != null) {
            paint.setColor(i10);
        }
    }

    public void setShape(int i10) {
        this.f28728m = i10;
        invalidate();
    }

    public ColorPanelView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f28723h = new RectF();
        this.f28726k = -9539986;
        this.f28727l = -16777216;
        a(context, attributeSet);
    }
}
