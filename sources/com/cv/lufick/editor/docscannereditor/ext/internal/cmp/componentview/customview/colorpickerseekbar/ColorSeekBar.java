package com.cv.lufick.editor.docscannereditor.ext.internal.cmp.componentview.customview.colorpickerseekbar;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.cv.docscanner.R$styleable;
import com.cv.lufick.common.helper.w4;
import ih.c;
import java.util.ArrayList;
import java.util.List;
import org.opencv.android.LoaderCallbackInterface;
/* loaded from: classes2.dex */
public class ColorSeekBar extends View {
    private int A;
    private int B;
    private int C;
    private Rect D;
    private int E;
    private int F;
    private int G;
    private int H;
    private int I;
    private int J;
    private int K;
    private int L;
    private List<Integer> M;
    private int N;
    private boolean O;
    private boolean P;
    int Q;
    Paint R;
    int S;

    /* renamed from: a  reason: collision with root package name */
    private int f14524a;

    /* renamed from: b  reason: collision with root package name */
    private int[] f14525b;

    /* renamed from: c  reason: collision with root package name */
    private int f14526c;

    /* renamed from: d  reason: collision with root package name */
    private int f14527d;

    /* renamed from: e  reason: collision with root package name */
    private int f14528e;

    /* renamed from: f  reason: collision with root package name */
    private int f14529f;

    /* renamed from: g  reason: collision with root package name */
    private int f14530g;

    /* renamed from: h  reason: collision with root package name */
    private int f14531h;

    /* renamed from: i  reason: collision with root package name */
    private float f14532i;

    /* renamed from: j  reason: collision with root package name */
    private float f14533j;

    /* renamed from: k  reason: collision with root package name */
    private a f14534k;

    /* renamed from: l  reason: collision with root package name */
    private Context f14535l;

    /* renamed from: m  reason: collision with root package name */
    private boolean f14536m;

    /* renamed from: n  reason: collision with root package name */
    private boolean f14537n;

    /* renamed from: o  reason: collision with root package name */
    private boolean f14538o;

    /* renamed from: p  reason: collision with root package name */
    private boolean f14539p;

    /* renamed from: q  reason: collision with root package name */
    private Bitmap f14540q;

    /* renamed from: r  reason: collision with root package name */
    private Rect f14541r;

    /* renamed from: s  reason: collision with root package name */
    private int f14542s;

    /* renamed from: t  reason: collision with root package name */
    private float f14543t;

    /* renamed from: u  reason: collision with root package name */
    private int f14544u;

    /* renamed from: v  reason: collision with root package name */
    private LinearGradient f14545v;

    /* renamed from: w  reason: collision with root package name */
    private Paint f14546w;

    /* renamed from: x  reason: collision with root package name */
    private int f14547x;

    /* renamed from: y  reason: collision with root package name */
    private int f14548y;

    /* renamed from: z  reason: collision with root package name */
    private int f14549z;

    /* loaded from: classes2.dex */
    public interface a {
        void a(int i10, int i11, int i12);
    }

    /* loaded from: classes2.dex */
    public interface b {
    }

    public ColorSeekBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f14524a = -1;
        this.f14525b = new int[]{-16777216, -6749953, -16776961, -16711936, -16711681, -65536, -65281, -39424, -256, -1, -16777216};
        this.f14536m = false;
        this.f14542s = 20;
        this.f14544u = 2;
        this.G = 5;
        this.K = 0;
        this.L = LoaderCallbackInterface.INIT_FAILED;
        this.M = new ArrayList();
        this.N = -1;
        this.O = false;
        this.P = true;
        h(context, attributeSet, 0, 0);
    }

    private void b() {
        if (this.B < 1) {
            return;
        }
        this.M.clear();
        for (int i10 = 0; i10 <= this.C; i10++) {
            this.M.add(Integer.valueOf(m(i10)));
        }
    }

    private int[] f(int i10) {
        int i11 = 0;
        if (isInEditMode()) {
            String[] stringArray = this.f14535l.getResources().getStringArray(i10);
            int[] iArr = new int[stringArray.length];
            while (i11 < stringArray.length) {
                iArr[i11] = Color.parseColor(stringArray[i11]);
                i11++;
            }
            return iArr;
        }
        TypedArray obtainTypedArray = this.f14535l.getResources().obtainTypedArray(i10);
        int[] iArr2 = new int[obtainTypedArray.length()];
        while (i11 < obtainTypedArray.length()) {
            iArr2[i11] = obtainTypedArray.getColor(i11, -16777216);
            i11++;
        }
        obtainTypedArray.recycle();
        return iArr2;
    }

    private void g() {
        int i10;
        this.Q = w4.P();
        Paint paint = new Paint();
        this.R = paint;
        paint.setColor(this.Q);
        this.R.setAntiAlias(true);
        this.R.setTextSize(50.0f);
        this.S = c.a(this.f14535l, 24.0f);
        float f10 = this.f14542s / 2;
        this.f14543t = f10;
        this.H = (int) f10;
        int height = (getHeight() - getPaddingBottom()) - this.H;
        int width = ((getWidth() - getPaddingRight()) - this.H) - getTextWidth();
        this.f14547x = getPaddingLeft() + this.H;
        if (this.f14537n) {
            i10 = height;
        } else {
            i10 = width;
        }
        this.f14548y = i10;
        this.f14549z = getPaddingTop() + this.H;
        if (this.f14537n) {
            height = width;
        }
        this.A = height;
        this.B = this.f14548y - this.f14547x;
        int i11 = this.f14547x;
        int i12 = this.f14549z;
        this.f14541r = new Rect(i11, i12, this.f14548y, this.f14544u + i12);
        this.f14545v = new LinearGradient(0.0f, 0.0f, this.f14541r.width(), 0.0f, this.f14525b, (float[]) null, Shader.TileMode.MIRROR);
        Paint paint2 = new Paint();
        this.f14546w = paint2;
        paint2.setShader(this.f14545v);
        this.f14546w.setAntiAlias(true);
        b();
        o();
    }

    private boolean i(Rect rect, float f10, float f11) {
        float f12 = this.f14543t;
        if (rect.left - f12 < f10 && f10 < rect.right + f12 && rect.top - f12 < f11 && f11 < rect.bottom + f12) {
            return true;
        }
        return false;
    }

    private int k(int i10, int i11, float f10) {
        return i10 + Math.round(f10 * (i11 - i10));
    }

    private int l(float f10) {
        float f11 = f10 / this.B;
        if (f11 <= 0.0d) {
            return this.f14525b[0];
        }
        if (f11 >= 1.0f) {
            int[] iArr = this.f14525b;
            return iArr[iArr.length - 1];
        }
        int[] iArr2 = this.f14525b;
        float length = f11 * (iArr2.length - 1);
        int i10 = (int) length;
        float f12 = length - i10;
        int i11 = iArr2[i10];
        this.f14526c = i11;
        this.f14527d = iArr2[i10 + 1];
        this.f14529f = k(Color.red(i11), Color.red(this.f14527d), f12);
        this.f14530g = k(Color.green(this.f14526c), Color.green(this.f14527d), f12);
        int k10 = k(Color.blue(this.f14526c), Color.blue(this.f14527d), f12);
        this.f14531h = k10;
        return Color.rgb(this.f14529f, this.f14530g, k10);
    }

    private int m(int i10) {
        return l((i10 / this.C) * this.B);
    }

    private void n() {
        setLayoutParams(getLayoutParams());
    }

    private void o() {
        this.f14528e = 255 - this.F;
    }

    protected void a(Context context, AttributeSet attributeSet, int i10, int i11) {
        this.f14535l = context;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.ColorSeekBar, i10, i11);
        int resourceId = obtainStyledAttributes.getResourceId(5, 0);
        this.C = obtainStyledAttributes.getInteger(7, 100);
        this.E = obtainStyledAttributes.getInteger(4, 0);
        this.F = obtainStyledAttributes.getInteger(0, this.K);
        this.f14537n = obtainStyledAttributes.getBoolean(6, false);
        this.f14536m = obtainStyledAttributes.getBoolean(8, false);
        this.f14524a = obtainStyledAttributes.getColor(3, 0);
        this.f14544u = (int) obtainStyledAttributes.getDimension(1, c(2.0f));
        this.f14542s = (int) obtainStyledAttributes.getDimension(9, c(30.0f));
        this.G = (int) obtainStyledAttributes.getDimension(2, c(5.0f));
        obtainStyledAttributes.recycle();
        if (resourceId != 0) {
            this.f14525b = f(resourceId);
        }
        setBackgroundColor(this.f14524a);
    }

    public int c(float f10) {
        return (int) ((f10 * this.f14535l.getResources().getDisplayMetrics().density) + 0.5f);
    }

    public void d(Canvas canvas) {
        canvas.drawText(String.valueOf(this.E), this.f14548y + this.S, this.f14549z + 20, this.R);
    }

    public int e(boolean z10) {
        if (this.E >= this.M.size()) {
            int m10 = m(this.E);
            if (z10) {
                return m10;
            }
            return Color.argb(getAlphaValue(), Color.red(m10), Color.green(m10), Color.blue(m10));
        }
        int intValue = this.M.get(this.E).intValue();
        if (z10) {
            return Color.argb(getAlphaValue(), Color.red(intValue), Color.green(intValue), Color.blue(intValue));
        }
        return intValue;
    }

    public int getAlphaBarPosition() {
        return this.F;
    }

    public int getAlphaMaxPosition() {
        return this.L;
    }

    public int getAlphaMinPosition() {
        return this.K;
    }

    public int getAlphaValue() {
        return this.f14528e;
    }

    public int getBarHeight() {
        return this.f14544u;
    }

    public int getBarMargin() {
        return this.G;
    }

    public int getColor() {
        return e(this.f14536m);
    }

    public int getColorBarPosition() {
        return this.E;
    }

    public float getColorBarValue() {
        return this.E;
    }

    public List<Integer> getColors() {
        return this.M;
    }

    public int getMaxValue() {
        return this.C;
    }

    public int getTextWidth() {
        return ((int) this.R.measureText("100")) + this.S;
    }

    public int getThumbHeight() {
        return this.f14542s;
    }

    protected void h(Context context, AttributeSet attributeSet, int i10, int i11) {
        a(context, attributeSet, i10, i11);
    }

    public boolean j() {
        return this.f14537n;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        if (this.f14537n) {
            canvas.rotate(-90.0f);
            canvas.translate(-getHeight(), 0.0f);
            canvas.scale(-1.0f, 1.0f, getHeight() / 2, getWidth() / 2);
        }
        d(canvas);
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        int e10 = e(false);
        int argb = Color.argb(this.L, Color.red(e10), Color.green(e10), Color.blue(e10));
        int argb2 = Color.argb(this.K, Color.red(e10), Color.green(e10), Color.blue(e10));
        paint.setColor(e10);
        int[] iArr = {argb, argb2};
        canvas.drawBitmap(this.f14540q, 0.0f, 0.0f, (Paint) null);
        canvas.drawRect(this.f14541r, this.f14546w);
        float f10 = ((this.E / this.C) * this.B) + this.f14547x;
        Rect rect = this.f14541r;
        float height = rect.top + (rect.height() / 2);
        canvas.drawCircle(f10, height, (this.f14544u / 2) + 5, paint);
        RadialGradient radialGradient = new RadialGradient(f10, height, this.f14543t, iArr, (float[]) null, Shader.TileMode.MIRROR);
        Paint paint2 = new Paint();
        paint2.setAntiAlias(true);
        paint2.setShader(radialGradient);
        canvas.drawCircle(f10, height, this.f14542s / 2, paint2);
        if (this.f14536m) {
            int i10 = (int) (this.f14542s + this.f14543t + this.f14544u + this.G);
            this.D = new Rect(this.f14547x, i10, this.f14548y, this.f14544u + i10);
            Paint paint3 = new Paint();
            paint3.setAntiAlias(true);
            paint3.setShader(new LinearGradient(0.0f, 0.0f, this.D.width(), 0.0f, iArr, (float[]) null, Shader.TileMode.MIRROR));
            canvas.drawRect(this.D, paint3);
            int i11 = this.F;
            int i12 = this.K;
            float f11 = (((i11 - i12) / (this.L - i12)) * this.B) + this.f14547x;
            Rect rect2 = this.D;
            float height2 = rect2.top + (rect2.height() / 2);
            canvas.drawCircle(f11, height2, (this.f14544u / 2) + 5, paint);
            RadialGradient radialGradient2 = new RadialGradient(f11, height2, this.f14543t, iArr, (float[]) null, Shader.TileMode.MIRROR);
            Paint paint4 = new Paint();
            paint4.setAntiAlias(true);
            paint4.setShader(radialGradient2);
            canvas.drawCircle(f11, height2, this.f14542s / 2, paint4);
        }
        if (this.P) {
            a aVar = this.f14534k;
            if (aVar != null) {
                aVar.a(this.E, this.F, getColor());
            }
            this.P = false;
        }
        super.onDraw(canvas);
    }

    @Override // android.view.View
    protected void onMeasure(int i10, int i11) {
        int i12;
        super.onMeasure(i10, i11);
        this.I = i10;
        this.J = i11;
        int mode = View.MeasureSpec.getMode(i10);
        int mode2 = View.MeasureSpec.getMode(i11);
        boolean z10 = this.f14536m;
        int i13 = this.f14544u;
        if (z10) {
            i13 *= 2;
        }
        if (z10) {
            i12 = this.f14542s * 2;
        } else {
            i12 = this.f14542s;
        }
        if (j()) {
            if (mode == Integer.MIN_VALUE || mode == 0) {
                int i14 = i12 + i13 + this.G;
                this.I = i14;
                setMeasuredDimension(i14, this.J);
            }
        } else if (mode2 == Integer.MIN_VALUE || mode2 == 0) {
            int i15 = i12 + i13 + this.G;
            this.J = i15;
            setMeasuredDimension(this.I, i15);
        }
    }

    @Override // android.view.View
    protected void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        if (this.f14537n) {
            this.f14540q = Bitmap.createBitmap(i11, i10, Bitmap.Config.ARGB_4444);
        } else {
            this.f14540q = Bitmap.createBitmap(i10, i11, Bitmap.Config.ARGB_4444);
        }
        this.f14540q.eraseColor(0);
        g();
        this.O = true;
        int i14 = this.N;
        if (i14 != -1) {
            setColor(i14);
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        float x10;
        float y10;
        if (this.f14537n) {
            x10 = motionEvent.getY();
        } else {
            x10 = motionEvent.getX();
        }
        this.f14532i = x10;
        if (this.f14537n) {
            y10 = motionEvent.getX();
        } else {
            y10 = motionEvent.getY();
        }
        this.f14533j = y10;
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action != 1) {
                if (action == 2) {
                    getParent().requestDisallowInterceptTouchEvent(true);
                    if (this.f14538o) {
                        float f10 = (this.f14532i - this.f14547x) / this.B;
                        int i10 = this.C;
                        int i11 = (int) (f10 * i10);
                        this.E = i11;
                        if (i11 < 0) {
                            this.E = 0;
                        }
                        if (this.E > i10) {
                            this.E = i10;
                        }
                    } else if (this.f14536m && this.f14539p) {
                        float f11 = (this.f14532i - this.f14547x) / this.B;
                        int i12 = this.L;
                        int i13 = this.K;
                        int i14 = (int) ((f11 * (i12 - i13)) + i13);
                        this.F = i14;
                        if (i14 < i13) {
                            this.F = i13;
                        } else if (i14 > i12) {
                            this.F = i12;
                        }
                        o();
                    }
                    a aVar = this.f14534k;
                    if (aVar != null && (this.f14539p || this.f14538o)) {
                        aVar.a(this.E, this.F, getColor());
                    }
                    invalidate();
                }
            } else {
                this.f14538o = false;
                this.f14539p = false;
            }
        } else if (i(this.f14541r, this.f14532i, this.f14533j)) {
            this.f14538o = true;
        } else if (this.f14536m && i(this.D, this.f14532i, this.f14533j)) {
            this.f14539p = true;
        }
        return true;
    }

    public void setAlphaBarPosition(int i10) {
        this.F = i10;
        o();
        invalidate();
    }

    public void setAlphaMaxPosition(int i10) {
        this.L = i10;
        if (i10 > 255) {
            this.L = LoaderCallbackInterface.INIT_FAILED;
        } else {
            int i11 = this.K;
            if (i10 <= i11) {
                this.L = i11 + 1;
            }
        }
        if (this.F > this.K) {
            this.F = this.L;
        }
        invalidate();
    }

    public void setAlphaMinPosition(int i10) {
        this.K = i10;
        int i11 = this.L;
        if (i10 >= i11) {
            this.K = i11 - 1;
        } else if (i10 < 0) {
            this.K = 0;
        }
        int i12 = this.F;
        int i13 = this.K;
        if (i12 < i13) {
            this.F = i13;
        }
        invalidate();
    }

    public void setBarHeight(float f10) {
        this.f14544u = c(f10);
        n();
        invalidate();
    }

    public void setBarHeightPx(int i10) {
        this.f14544u = i10;
        n();
        invalidate();
    }

    public void setBarMargin(float f10) {
        this.G = c(f10);
        n();
        invalidate();
    }

    public void setBarMarginPx(int i10) {
        this.G = i10;
        n();
        invalidate();
    }

    public void setColor(int i10) {
        int rgb = Color.rgb(Color.red(i10), Color.green(i10), Color.blue(i10));
        if (this.O) {
            setColorBarPosition(this.M.indexOf(Integer.valueOf(rgb)));
        } else {
            this.N = i10;
        }
    }

    public void setColorBarPosition(int i10) {
        this.E = i10;
        int i11 = this.C;
        if (i10 > i11) {
            i10 = i11;
        }
        this.E = i10;
        if (i10 < 0) {
            i10 = 0;
        }
        this.E = i10;
        invalidate();
        a aVar = this.f14534k;
        if (aVar != null) {
            aVar.a(this.E, this.F, getColor());
        }
    }

    public void setColorSeeds(int i10) {
        setColorSeeds(f(i10));
    }

    public void setMaxPosition(int i10) {
        this.C = i10;
        invalidate();
        b();
    }

    public void setOnColorChangeListener(a aVar) {
        this.f14534k = aVar;
    }

    public void setShowAlphaBar(boolean z10) {
        this.f14536m = z10;
        n();
        invalidate();
        a aVar = this.f14534k;
        if (aVar != null) {
            aVar.a(this.E, this.F, getColor());
        }
    }

    public void setThumbHeight(float f10) {
        int c10 = c(f10);
        this.f14542s = c10;
        this.f14543t = c10 / 2;
        n();
        invalidate();
    }

    public void setThumbHeightPx(int i10) {
        this.f14542s = i10;
        this.f14543t = i10 / 2;
        n();
        invalidate();
    }

    public void setColorSeeds(int[] iArr) {
        this.f14525b = iArr;
        g();
        invalidate();
        a aVar = this.f14534k;
        if (aVar != null) {
            aVar.a(this.E, this.F, getColor());
        }
    }

    public void setOnInitDoneListener(b bVar) {
    }
}
