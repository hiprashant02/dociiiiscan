package com.jaredrummler.android.colorpicker;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ComposeShader;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import org.opencv.android.LoaderCallbackInterface;
/* loaded from: classes4.dex */
public class ColorPickerView extends View {
    private Rect A;
    private Rect B;
    private Rect C;
    private Rect D;
    private Point E;
    private com.jaredrummler.android.colorpicker.a F;
    private c G;

    /* renamed from: a  reason: collision with root package name */
    private int f28729a;

    /* renamed from: b  reason: collision with root package name */
    private int f28730b;

    /* renamed from: c  reason: collision with root package name */
    private int f28731c;

    /* renamed from: d  reason: collision with root package name */
    private int f28732d;

    /* renamed from: e  reason: collision with root package name */
    private int f28733e;

    /* renamed from: f  reason: collision with root package name */
    private int f28734f;

    /* renamed from: g  reason: collision with root package name */
    private Paint f28735g;

    /* renamed from: h  reason: collision with root package name */
    private Paint f28736h;

    /* renamed from: i  reason: collision with root package name */
    private Paint f28737i;

    /* renamed from: j  reason: collision with root package name */
    private Paint f28738j;

    /* renamed from: k  reason: collision with root package name */
    private Paint f28739k;

    /* renamed from: l  reason: collision with root package name */
    private Paint f28740l;

    /* renamed from: m  reason: collision with root package name */
    private Shader f28741m;

    /* renamed from: n  reason: collision with root package name */
    private Shader f28742n;

    /* renamed from: o  reason: collision with root package name */
    private Shader f28743o;

    /* renamed from: p  reason: collision with root package name */
    private b f28744p;

    /* renamed from: q  reason: collision with root package name */
    private b f28745q;

    /* renamed from: r  reason: collision with root package name */
    private int f28746r;

    /* renamed from: s  reason: collision with root package name */
    private float f28747s;

    /* renamed from: t  reason: collision with root package name */
    private float f28748t;

    /* renamed from: u  reason: collision with root package name */
    private float f28749u;

    /* renamed from: v  reason: collision with root package name */
    private boolean f28750v;

    /* renamed from: w  reason: collision with root package name */
    private String f28751w;

    /* renamed from: x  reason: collision with root package name */
    private int f28752x;

    /* renamed from: y  reason: collision with root package name */
    private int f28753y;

    /* renamed from: z  reason: collision with root package name */
    private int f28754z;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes4.dex */
    public class b {

        /* renamed from: a  reason: collision with root package name */
        public Canvas f28755a;

        /* renamed from: b  reason: collision with root package name */
        public Bitmap f28756b;

        /* renamed from: c  reason: collision with root package name */
        public float f28757c;

        private b() {
        }
    }

    /* loaded from: classes4.dex */
    public interface c {
        void f(int i10);
    }

    public ColorPickerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private Point a(int i10) {
        Rect rect = this.D;
        float width = rect.width();
        Point point = new Point();
        point.x = (int) ((width - ((i10 * width) / 255.0f)) + rect.left);
        point.y = rect.top;
        return point;
    }

    private void b(Context context) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(new TypedValue().data, new int[]{16842808});
        if (this.f28753y == -9539986) {
            this.f28753y = obtainStyledAttributes.getColor(0, -9539986);
        }
        if (this.f28752x == -4342339) {
            this.f28752x = obtainStyledAttributes.getColor(0, -4342339);
        }
        obtainStyledAttributes.recycle();
    }

    private void c(Canvas canvas) {
        Rect rect;
        if (this.f28750v && (rect = this.D) != null && this.F != null) {
            this.f28740l.setColor(this.f28753y);
            canvas.drawRect(rect.left - 1, rect.top - 1, rect.right + 1, rect.bottom + 1, this.f28740l);
            this.F.draw(canvas);
            float[] fArr = {this.f28747s, this.f28748t, this.f28749u};
            int HSVToColor = Color.HSVToColor(fArr);
            int HSVToColor2 = Color.HSVToColor(0, fArr);
            float f10 = rect.left;
            int i10 = rect.top;
            LinearGradient linearGradient = new LinearGradient(f10, i10, rect.right, i10, HSVToColor, HSVToColor2, Shader.TileMode.CLAMP);
            this.f28743o = linearGradient;
            this.f28737i.setShader(linearGradient);
            canvas.drawRect(rect, this.f28737i);
            String str = this.f28751w;
            if (str != null && !str.equals("")) {
                canvas.drawText(this.f28751w, rect.centerX(), rect.centerY() + d.a(getContext(), 4.0f), this.f28738j);
            }
            Point a10 = a(this.f28746r);
            RectF rectF = new RectF();
            int i11 = a10.x;
            int i12 = this.f28734f;
            rectF.left = i11 - (i12 / 2);
            rectF.right = i11 + (i12 / 2);
            int i13 = rect.top;
            int i14 = this.f28733e;
            rectF.top = i13 - i14;
            rectF.bottom = rect.bottom + i14;
            canvas.drawRoundRect(rectF, 2.0f, 2.0f, this.f28739k);
        }
    }

    private void d(Canvas canvas) {
        b bVar;
        Rect rect = this.C;
        this.f28740l.setColor(this.f28753y);
        canvas.drawRect(rect.left - 1, rect.top - 1, rect.right + 1, rect.bottom + 1, this.f28740l);
        if (this.f28745q == null) {
            b bVar2 = new b();
            this.f28745q = bVar2;
            bVar2.f28756b = Bitmap.createBitmap(rect.width(), rect.height(), Bitmap.Config.ARGB_8888);
            this.f28745q.f28755a = new Canvas(this.f28745q.f28756b);
            int height = (int) (rect.height() + 0.5f);
            int[] iArr = new int[height];
            float f10 = 360.0f;
            for (int i10 = 0; i10 < height; i10++) {
                iArr[i10] = Color.HSVToColor(new float[]{f10, 1.0f, 1.0f});
                f10 -= 360.0f / height;
            }
            Paint paint = new Paint();
            paint.setStrokeWidth(0.0f);
            for (int i11 = 0; i11 < height; i11++) {
                paint.setColor(iArr[i11]);
                float f11 = i11;
                this.f28745q.f28755a.drawLine(0.0f, f11, bVar.f28756b.getWidth(), f11, paint);
            }
        }
        canvas.drawBitmap(this.f28745q.f28756b, (Rect) null, rect, (Paint) null);
        Point f12 = f(this.f28747s);
        RectF rectF = new RectF();
        int i12 = rect.left;
        int i13 = this.f28733e;
        rectF.left = i12 - i13;
        rectF.right = rect.right + i13;
        int i14 = f12.y;
        int i15 = this.f28734f;
        rectF.top = i14 - (i15 / 2);
        rectF.bottom = i14 + (i15 / 2);
        canvas.drawRoundRect(rectF, 2.0f, 2.0f, this.f28739k);
    }

    private void e(Canvas canvas) {
        b bVar;
        Rect rect = this.B;
        this.f28740l.setColor(this.f28753y);
        Rect rect2 = this.A;
        canvas.drawRect(rect2.left, rect2.top, rect.right + 1, rect.bottom + 1, this.f28740l);
        if (this.f28741m == null) {
            int i10 = rect.left;
            this.f28741m = new LinearGradient(i10, rect.top, i10, rect.bottom, -1, -16777216, Shader.TileMode.CLAMP);
        }
        b bVar2 = this.f28744p;
        if (bVar2 == null || bVar2.f28757c != this.f28747s) {
            if (bVar2 == null) {
                this.f28744p = new b();
            }
            b bVar3 = this.f28744p;
            if (bVar3.f28756b == null) {
                bVar3.f28756b = Bitmap.createBitmap(rect.width(), rect.height(), Bitmap.Config.ARGB_8888);
            }
            b bVar4 = this.f28744p;
            if (bVar4.f28755a == null) {
                bVar4.f28755a = new Canvas(this.f28744p.f28756b);
            }
            int HSVToColor = Color.HSVToColor(new float[]{this.f28747s, 1.0f, 1.0f});
            float f10 = rect.left;
            int i11 = rect.top;
            this.f28742n = new LinearGradient(f10, i11, rect.right, i11, -1, HSVToColor, Shader.TileMode.CLAMP);
            this.f28735g.setShader(new ComposeShader(this.f28741m, this.f28742n, PorterDuff.Mode.MULTIPLY));
            this.f28744p.f28755a.drawRect(0.0f, 0.0f, bVar.f28756b.getWidth(), this.f28744p.f28756b.getHeight(), this.f28735g);
            this.f28744p.f28757c = this.f28747s;
        }
        canvas.drawBitmap(this.f28744p.f28756b, (Rect) null, rect, (Paint) null);
        Point m10 = m(this.f28748t, this.f28749u);
        this.f28736h.setColor(-16777216);
        canvas.drawCircle(m10.x, m10.y, this.f28732d - d.a(getContext(), 1.0f), this.f28736h);
        this.f28736h.setColor(-2236963);
        canvas.drawCircle(m10.x, m10.y, this.f28732d, this.f28736h);
    }

    private Point f(float f10) {
        Rect rect = this.C;
        float height = rect.height();
        Point point = new Point();
        point.y = (int) ((height - ((f10 * height) / 360.0f)) + rect.top);
        point.x = rect.left;
        return point;
    }

    private void g(Context context, AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R$styleable.ColorPickerView);
        this.f28750v = obtainStyledAttributes.getBoolean(R$styleable.ColorPickerView_cpv_alphaChannelVisible, false);
        this.f28751w = obtainStyledAttributes.getString(R$styleable.ColorPickerView_cpv_alphaChannelText);
        this.f28752x = obtainStyledAttributes.getColor(R$styleable.ColorPickerView_cpv_sliderColor, -4342339);
        this.f28753y = obtainStyledAttributes.getColor(R$styleable.ColorPickerView_cpv_borderColor, -9539986);
        obtainStyledAttributes.recycle();
        b(context);
        this.f28729a = d.a(getContext(), 30.0f);
        this.f28730b = d.a(getContext(), 20.0f);
        this.f28731c = d.a(getContext(), 10.0f);
        this.f28732d = d.a(getContext(), 5.0f);
        this.f28734f = d.a(getContext(), 4.0f);
        this.f28733e = d.a(getContext(), 2.0f);
        this.f28754z = getResources().getDimensionPixelSize(R$dimen.cpv_required_padding);
        h();
        setFocusable(true);
        setFocusableInTouchMode(true);
    }

    private int getPreferredHeight() {
        int a10 = d.a(getContext(), 200.0f);
        if (this.f28750v) {
            return a10 + this.f28731c + this.f28730b;
        }
        return a10;
    }

    private int getPreferredWidth() {
        return d.a(getContext(), 200.0f) + this.f28729a + this.f28731c;
    }

    private void h() {
        this.f28735g = new Paint();
        this.f28736h = new Paint();
        this.f28739k = new Paint();
        this.f28737i = new Paint();
        this.f28738j = new Paint();
        this.f28740l = new Paint();
        this.f28736h.setStyle(Paint.Style.STROKE);
        this.f28736h.setStrokeWidth(d.a(getContext(), 2.0f));
        this.f28736h.setAntiAlias(true);
        this.f28739k.setColor(this.f28752x);
        this.f28739k.setStyle(Paint.Style.STROKE);
        this.f28739k.setStrokeWidth(d.a(getContext(), 2.0f));
        this.f28739k.setAntiAlias(true);
        this.f28738j.setColor(-14935012);
        this.f28738j.setTextSize(d.a(getContext(), 14.0f));
        this.f28738j.setAntiAlias(true);
        this.f28738j.setTextAlign(Paint.Align.CENTER);
        this.f28738j.setFakeBoldText(true);
    }

    private boolean i(MotionEvent motionEvent) {
        Point point = this.E;
        if (point == null) {
            return false;
        }
        int i10 = point.x;
        int i11 = point.y;
        if (this.C.contains(i10, i11)) {
            this.f28747s = k(motionEvent.getY());
        } else if (this.B.contains(i10, i11)) {
            float[] l10 = l(motionEvent.getX(), motionEvent.getY());
            this.f28748t = l10[0];
            this.f28749u = l10[1];
        } else {
            Rect rect = this.D;
            if (rect == null || !rect.contains(i10, i11)) {
                return false;
            }
            this.f28746r = j((int) motionEvent.getX());
        }
        return true;
    }

    private int j(int i10) {
        int i11;
        Rect rect = this.D;
        int width = rect.width();
        int i12 = rect.left;
        if (i10 < i12) {
            i11 = 0;
        } else if (i10 > rect.right) {
            i11 = width;
        } else {
            i11 = i10 - i12;
        }
        return 255 - ((i11 * LoaderCallbackInterface.INIT_FAILED) / width);
    }

    private float k(float f10) {
        float f11;
        Rect rect = this.C;
        float height = rect.height();
        int i10 = rect.top;
        if (f10 < i10) {
            f11 = 0.0f;
        } else if (f10 > rect.bottom) {
            f11 = height;
        } else {
            f11 = f10 - i10;
        }
        return 360.0f - ((f11 * 360.0f) / height);
    }

    private float[] l(float f10, float f11) {
        float f12;
        Rect rect = this.B;
        float[] fArr = new float[2];
        float width = rect.width();
        float height = rect.height();
        int i10 = rect.left;
        float f13 = 0.0f;
        if (f10 < i10) {
            f12 = 0.0f;
        } else if (f10 > rect.right) {
            f12 = width;
        } else {
            f12 = f10 - i10;
        }
        int i11 = rect.top;
        if (f11 >= i11) {
            if (f11 > rect.bottom) {
                f13 = height;
            } else {
                f13 = f11 - i11;
            }
        }
        fArr[0] = (1.0f / width) * f12;
        fArr[1] = 1.0f - ((1.0f / height) * f13);
        return fArr;
    }

    private Point m(float f10, float f11) {
        Rect rect = this.B;
        Point point = new Point();
        point.x = (int) ((f10 * rect.width()) + rect.left);
        point.y = (int) (((1.0f - f11) * rect.height()) + rect.top);
        return point;
    }

    private void o() {
        if (!this.f28750v) {
            return;
        }
        Rect rect = this.A;
        int i10 = rect.bottom;
        this.D = new Rect(rect.left + 1, (i10 - this.f28730b) + 1, rect.right - 1, i10 - 1);
        com.jaredrummler.android.colorpicker.a aVar = new com.jaredrummler.android.colorpicker.a(d.a(getContext(), 4.0f));
        this.F = aVar;
        aVar.setBounds(Math.round(this.D.left), Math.round(this.D.top), Math.round(this.D.right), Math.round(this.D.bottom));
    }

    private void p() {
        int i10;
        Rect rect = this.A;
        int i11 = rect.right;
        int i12 = (i11 - this.f28729a) + 1;
        int i13 = rect.top + 1;
        int i14 = rect.bottom - 1;
        if (this.f28750v) {
            i10 = this.f28731c + this.f28730b;
        } else {
            i10 = 0;
        }
        this.C = new Rect(i12, i13, i11 - 1, i14 - i10);
    }

    private void q() {
        Rect rect = this.A;
        int i10 = rect.left + 1;
        int i11 = rect.top + 1;
        int i12 = rect.bottom - 1;
        int i13 = this.f28731c;
        int i14 = ((rect.right - 1) - i13) - this.f28729a;
        if (this.f28750v) {
            i12 -= this.f28730b + i13;
        }
        this.B = new Rect(i10, i11, i14, i12);
    }

    public String getAlphaSliderText() {
        return this.f28751w;
    }

    public int getBorderColor() {
        return this.f28753y;
    }

    public int getColor() {
        return Color.HSVToColor(this.f28746r, new float[]{this.f28747s, this.f28748t, this.f28749u});
    }

    @Override // android.view.View
    public int getPaddingBottom() {
        return Math.max(super.getPaddingBottom(), this.f28754z);
    }

    @Override // android.view.View
    public int getPaddingLeft() {
        return Math.max(super.getPaddingLeft(), this.f28754z);
    }

    @Override // android.view.View
    public int getPaddingRight() {
        return Math.max(super.getPaddingRight(), this.f28754z);
    }

    @Override // android.view.View
    public int getPaddingTop() {
        return Math.max(super.getPaddingTop(), this.f28754z);
    }

    public int getSliderTrackerColor() {
        return this.f28752x;
    }

    public void n(int i10, boolean z10) {
        c cVar;
        int alpha = Color.alpha(i10);
        float[] fArr = new float[3];
        Color.RGBToHSV(Color.red(i10), Color.green(i10), Color.blue(i10), fArr);
        this.f28746r = alpha;
        float f10 = fArr[0];
        this.f28747s = f10;
        float f11 = fArr[1];
        this.f28748t = f11;
        float f12 = fArr[2];
        this.f28749u = f12;
        if (z10 && (cVar = this.G) != null) {
            cVar.f(Color.HSVToColor(alpha, new float[]{f10, f11, f12}));
        }
        invalidate();
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        if (this.A.width() > 0 && this.A.height() > 0) {
            e(canvas);
            d(canvas);
            c(canvas);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0058, code lost:
        if (r0 != false) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0087, code lost:
        if (r1 > r6) goto L15;
     */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    protected void onMeasure(int r6, int r7) {
        /*
            r5 = this;
            int r0 = android.view.View.MeasureSpec.getMode(r6)
            int r1 = android.view.View.MeasureSpec.getMode(r7)
            int r6 = android.view.View.MeasureSpec.getSize(r6)
            int r2 = r5.getPaddingLeft()
            int r6 = r6 - r2
            int r2 = r5.getPaddingRight()
            int r6 = r6 - r2
            int r7 = android.view.View.MeasureSpec.getSize(r7)
            int r2 = r5.getPaddingBottom()
            int r7 = r7 - r2
            int r2 = r5.getPaddingTop()
            int r7 = r7 - r2
            r2 = 1073741824(0x40000000, float:2.0)
            if (r0 == r2) goto L5c
            if (r1 != r2) goto L2b
            goto L5c
        L2b:
            int r0 = r5.f28731c
            int r1 = r7 + r0
            int r2 = r5.f28729a
            int r1 = r1 + r2
            int r3 = r6 - r0
            int r3 = r3 - r2
            boolean r2 = r5.f28750v
            if (r2 == 0) goto L40
            int r2 = r5.f28730b
            int r4 = r0 + r2
            int r1 = r1 - r4
            int r0 = r0 + r2
            int r3 = r3 + r0
        L40:
            r0 = 1
            r2 = 0
            if (r1 > r6) goto L46
            r4 = r0
            goto L47
        L46:
            r4 = r2
        L47:
            if (r3 > r7) goto L4a
            goto L4b
        L4a:
            r0 = r2
        L4b:
            if (r4 == 0) goto L50
            if (r0 == 0) goto L50
            goto L5a
        L50:
            if (r0 != 0) goto L56
            if (r4 == 0) goto L56
        L54:
            r6 = r1
            goto L89
        L56:
            if (r4 != 0) goto L89
            if (r0 == 0) goto L89
        L5a:
            r7 = r3
            goto L89
        L5c:
            if (r0 != r2) goto L74
            if (r1 == r2) goto L74
            int r0 = r5.f28731c
            int r1 = r6 - r0
            int r2 = r5.f28729a
            int r1 = r1 - r2
            boolean r2 = r5.f28750v
            if (r2 == 0) goto L6f
            int r2 = r5.f28730b
            int r0 = r0 + r2
            int r1 = r1 + r0
        L6f:
            if (r1 <= r7) goto L72
            goto L89
        L72:
            r7 = r1
            goto L89
        L74:
            if (r1 != r2) goto L89
            if (r0 == r2) goto L89
            int r0 = r5.f28731c
            int r1 = r7 + r0
            int r2 = r5.f28729a
            int r1 = r1 + r2
            boolean r2 = r5.f28750v
            if (r2 == 0) goto L87
            int r2 = r5.f28730b
            int r0 = r0 + r2
            int r1 = r1 - r0
        L87:
            if (r1 <= r6) goto L54
        L89:
            int r0 = r5.getPaddingLeft()
            int r6 = r6 + r0
            int r0 = r5.getPaddingRight()
            int r6 = r6 + r0
            int r0 = r5.getPaddingTop()
            int r7 = r7 + r0
            int r0 = r5.getPaddingBottom()
            int r7 = r7 + r0
            r5.setMeasuredDimension(r6, r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.jaredrummler.android.colorpicker.ColorPickerView.onMeasure(int, int):void");
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (parcelable instanceof Bundle) {
            Bundle bundle = (Bundle) parcelable;
            this.f28746r = bundle.getInt("alpha");
            this.f28747s = bundle.getFloat("hue");
            this.f28748t = bundle.getFloat("sat");
            this.f28749u = bundle.getFloat("val");
            this.f28750v = bundle.getBoolean("show_alpha");
            this.f28751w = bundle.getString("alpha_text");
            parcelable = bundle.getParcelable("instanceState");
        }
        super.onRestoreInstanceState(parcelable);
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        Bundle bundle = new Bundle();
        bundle.putParcelable("instanceState", super.onSaveInstanceState());
        bundle.putInt("alpha", this.f28746r);
        bundle.putFloat("hue", this.f28747s);
        bundle.putFloat("sat", this.f28748t);
        bundle.putFloat("val", this.f28749u);
        bundle.putBoolean("show_alpha", this.f28750v);
        bundle.putString("alpha_text", this.f28751w);
        return bundle;
    }

    @Override // android.view.View
    protected void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        Rect rect = new Rect();
        this.A = rect;
        rect.left = getPaddingLeft();
        this.A.right = i10 - getPaddingRight();
        this.A.top = getPaddingTop();
        this.A.bottom = i11 - getPaddingBottom();
        this.f28741m = null;
        this.f28742n = null;
        this.f28743o = null;
        this.f28744p = null;
        this.f28745q = null;
        q();
        p();
        o();
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean i10;
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action != 1) {
                if (action != 2) {
                    i10 = false;
                } else {
                    i10 = i(motionEvent);
                }
            } else {
                this.E = null;
                i10 = i(motionEvent);
            }
        } else {
            this.E = new Point((int) motionEvent.getX(), (int) motionEvent.getY());
            i10 = i(motionEvent);
        }
        if (i10) {
            c cVar = this.G;
            if (cVar != null) {
                cVar.f(Color.HSVToColor(this.f28746r, new float[]{this.f28747s, this.f28748t, this.f28749u}));
            }
            invalidate();
            return true;
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setAlphaSliderText(int i10) {
        setAlphaSliderText(getContext().getString(i10));
    }

    public void setAlphaSliderVisible(boolean z10) {
        if (this.f28750v != z10) {
            this.f28750v = z10;
            this.f28741m = null;
            this.f28742n = null;
            this.f28743o = null;
            this.f28745q = null;
            this.f28744p = null;
            requestLayout();
        }
    }

    public void setBorderColor(int i10) {
        this.f28753y = i10;
        invalidate();
    }

    public void setColor(int i10) {
        n(i10, false);
    }

    public void setOnColorChangedListener(c cVar) {
        this.G = cVar;
    }

    public void setSliderTrackerColor(int i10) {
        this.f28752x = i10;
        this.f28739k.setColor(i10);
        invalidate();
    }

    public ColorPickerView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f28746r = LoaderCallbackInterface.INIT_FAILED;
        this.f28747s = 360.0f;
        this.f28748t = 0.0f;
        this.f28749u = 0.0f;
        this.f28750v = false;
        this.f28751w = null;
        this.f28752x = -4342339;
        this.f28753y = -9539986;
        this.E = null;
        g(context, attributeSet);
    }

    public void setAlphaSliderText(String str) {
        this.f28751w = str;
        invalidate();
    }
}
