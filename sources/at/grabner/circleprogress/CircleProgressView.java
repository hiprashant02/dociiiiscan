package at.grabner.circleprogress;

import android.animation.TimeInterpolator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PointF;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.SweepGradient;
import android.graphics.Typeface;
import android.os.Message;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;
import java.text.DecimalFormat;
/* loaded from: classes.dex */
public class CircleProgressView extends View {
    at.grabner.circleprogress.a A;
    private int A0;
    AnimationState B;
    private float B0;
    private int C;
    private float C0;
    private int D;
    private float D0;
    private int E;
    private boolean E0;
    private float F;
    private boolean F0;
    private float G;
    private int G0;
    private int H;
    private DecimalFormat H0;
    private BarStartEndLine I;
    private Typeface I0;
    private int J;
    private Typeface J0;
    private float K;
    private int L;
    private int M;
    private float N;
    private float O;
    private int P;
    private int Q;
    private int R;
    private int S;
    private int T;
    private int U;
    private int V;
    private boolean W;

    /* renamed from: a  reason: collision with root package name */
    private final int f7421a;

    /* renamed from: a0  reason: collision with root package name */
    private int[] f7422a0;

    /* renamed from: b  reason: collision with root package name */
    protected int f7423b;

    /* renamed from: b0  reason: collision with root package name */
    private Paint.Cap f7424b0;

    /* renamed from: c  reason: collision with root package name */
    protected int f7425c;

    /* renamed from: c0  reason: collision with root package name */
    private Paint.Cap f7426c0;

    /* renamed from: d  reason: collision with root package name */
    protected RectF f7427d;

    /* renamed from: d0  reason: collision with root package name */
    private Paint f7428d0;

    /* renamed from: e  reason: collision with root package name */
    protected RectF f7429e;

    /* renamed from: e0  reason: collision with root package name */
    private Paint f7430e0;

    /* renamed from: f  reason: collision with root package name */
    protected PointF f7431f;

    /* renamed from: f0  reason: collision with root package name */
    private Paint f7432f0;

    /* renamed from: g  reason: collision with root package name */
    protected RectF f7433g;

    /* renamed from: g0  reason: collision with root package name */
    private Paint f7434g0;

    /* renamed from: h  reason: collision with root package name */
    protected RectF f7435h;

    /* renamed from: h0  reason: collision with root package name */
    private Paint f7436h0;

    /* renamed from: i  reason: collision with root package name */
    protected RectF f7437i;

    /* renamed from: i0  reason: collision with root package name */
    private Paint f7438i0;

    /* renamed from: j  reason: collision with root package name */
    protected RectF f7439j;

    /* renamed from: j0  reason: collision with root package name */
    private Paint f7440j0;

    /* renamed from: k  reason: collision with root package name */
    protected RectF f7441k;

    /* renamed from: k0  reason: collision with root package name */
    private Paint f7442k0;

    /* renamed from: l  reason: collision with root package name */
    Direction f7443l;

    /* renamed from: l0  reason: collision with root package name */
    private Paint f7444l0;

    /* renamed from: m  reason: collision with root package name */
    float f7445m;

    /* renamed from: m0  reason: collision with root package name */
    private Paint f7446m0;

    /* renamed from: n  reason: collision with root package name */
    float f7447n;

    /* renamed from: n0  reason: collision with root package name */
    private String f7448n0;

    /* renamed from: o  reason: collision with root package name */
    float f7449o;

    /* renamed from: o0  reason: collision with root package name */
    private int f7450o0;

    /* renamed from: p  reason: collision with root package name */
    float f7451p;

    /* renamed from: p0  reason: collision with root package name */
    private String f7452p0;

    /* renamed from: q  reason: collision with root package name */
    float f7453q;

    /* renamed from: q0  reason: collision with root package name */
    private UnitPosition f7454q0;

    /* renamed from: r  reason: collision with root package name */
    float f7455r;

    /* renamed from: r0  reason: collision with root package name */
    private TextMode f7456r0;

    /* renamed from: s  reason: collision with root package name */
    float f7457s;

    /* renamed from: s0  reason: collision with root package name */
    private boolean f7458s0;

    /* renamed from: t  reason: collision with root package name */
    float f7459t;

    /* renamed from: t0  reason: collision with root package name */
    private boolean f7460t0;

    /* renamed from: u  reason: collision with root package name */
    float f7461u;

    /* renamed from: u0  reason: collision with root package name */
    private Bitmap f7462u0;

    /* renamed from: v  reason: collision with root package name */
    float f7463v;

    /* renamed from: v0  reason: collision with root package name */
    private Paint f7464v0;

    /* renamed from: w  reason: collision with root package name */
    boolean f7465w;

    /* renamed from: w0  reason: collision with root package name */
    private float f7466w0;

    /* renamed from: x  reason: collision with root package name */
    double f7467x;

    /* renamed from: x0  reason: collision with root package name */
    private boolean f7468x0;

    /* renamed from: y  reason: collision with root package name */
    int f7469y;

    /* renamed from: y0  reason: collision with root package name */
    private boolean f7470y0;

    /* renamed from: z  reason: collision with root package name */
    boolean f7471z;

    /* renamed from: z0  reason: collision with root package name */
    private boolean f7472z0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f7473a;

        /* renamed from: b  reason: collision with root package name */
        static final /* synthetic */ int[] f7474b;

        static {
            int[] iArr = new int[TextMode.values().length];
            f7474b = iArr;
            try {
                iArr[TextMode.TEXT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f7474b[TextMode.PERCENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f7474b[TextMode.VALUE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            int[] iArr2 = new int[UnitPosition.values().length];
            f7473a = iArr2;
            try {
                iArr2[UnitPosition.TOP.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f7473a[UnitPosition.BOTTOM.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f7473a[UnitPosition.LEFT_TOP.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f7473a[UnitPosition.RIGHT_TOP.ordinal()] = 4;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f7473a[UnitPosition.LEFT_BOTTOM.ordinal()] = 5;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f7473a[UnitPosition.RIGHT_BOTTOM.ordinal()] = 6;
            } catch (NoSuchFieldError unused9) {
            }
        }
    }

    /* loaded from: classes.dex */
    public interface b {
    }

    public CircleProgressView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f7421a = -16738680;
        this.f7423b = 0;
        this.f7425c = 0;
        this.f7427d = new RectF();
        this.f7429e = new RectF();
        this.f7433g = new RectF();
        this.f7435h = new RectF();
        this.f7437i = new RectF();
        this.f7439j = new RectF();
        this.f7441k = new RectF();
        this.f7443l = Direction.CW;
        this.f7445m = 0.0f;
        this.f7447n = 0.0f;
        this.f7449o = 0.0f;
        this.f7451p = 100.0f;
        this.f7453q = 0.0f;
        this.f7455r = -1.0f;
        this.f7457s = 0.0f;
        this.f7459t = 42.0f;
        this.f7461u = 0.0f;
        this.f7463v = 2.8f;
        this.f7465w = false;
        this.f7467x = 900.0d;
        this.f7469y = 10;
        this.A = new at.grabner.circleprogress.a(this);
        this.B = AnimationState.IDLE;
        this.C = 40;
        this.D = 40;
        this.E = SubsamplingScaleImageView.ORIENTATION_270;
        this.F = 1.0f;
        this.G = 1.0f;
        this.H = 0;
        this.I = BarStartEndLine.NONE;
        this.J = -1442840576;
        this.K = 10.0f;
        this.L = 10;
        this.M = 10;
        this.N = 1.0f;
        this.O = 1.0f;
        this.P = -1442840576;
        this.Q = -1442840576;
        this.R = -16738680;
        this.S = 0;
        this.T = -1434201911;
        this.U = -16777216;
        this.V = -16777216;
        this.W = false;
        this.f7422a0 = new int[]{-16738680};
        Paint.Cap cap = Paint.Cap.BUTT;
        this.f7424b0 = cap;
        this.f7426c0 = cap;
        this.f7428d0 = new Paint();
        this.f7432f0 = new Paint();
        this.f7434g0 = new Paint();
        this.f7436h0 = new Paint();
        this.f7438i0 = new Paint();
        this.f7440j0 = new Paint();
        this.f7442k0 = new Paint();
        this.f7444l0 = new Paint();
        this.f7446m0 = new Paint();
        this.f7448n0 = "";
        this.f7452p0 = "";
        this.f7454q0 = UnitPosition.RIGHT_TOP;
        this.f7456r0 = TextMode.PERCENT;
        this.f7460t0 = false;
        this.f7466w0 = 1.0f;
        this.f7468x0 = false;
        this.f7470y0 = false;
        this.f7472z0 = false;
        this.A0 = 18;
        this.B0 = 0.9f;
        float f10 = 360 / 18;
        this.C0 = f10;
        this.D0 = f10 * 0.9f;
        this.E0 = false;
        this.F0 = false;
        this.H0 = new DecimalFormat("0");
        n(context.obtainStyledAttributes(attributeSet, R$styleable.CircleProgressView));
        if (!isInEditMode()) {
            setLayerType(2, null);
        }
        Paint paint = new Paint(1);
        this.f7464v0 = paint;
        paint.setFilterBitmap(false);
        this.f7464v0.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
        B();
        if (this.f7465w) {
            F();
        }
    }

    private void A() {
        this.f7444l0.setColor(this.P);
        this.f7444l0.setAntiAlias(true);
        this.f7444l0.setStyle(Paint.Style.STROKE);
        this.f7444l0.setStrokeWidth(this.F);
    }

    private void C() {
        this.f7438i0.setColor(this.T);
        this.f7438i0.setAntiAlias(true);
        this.f7438i0.setStyle(Paint.Style.STROKE);
        this.f7438i0.setStrokeWidth(this.D);
    }

    private void D() {
        this.f7440j0.setSubpixelText(true);
        this.f7440j0.setLinearText(true);
        this.f7440j0.setTypeface(Typeface.MONOSPACE);
        this.f7440j0.setColor(this.U);
        this.f7440j0.setStyle(Paint.Style.FILL);
        this.f7440j0.setAntiAlias(true);
        this.f7440j0.setTextSize(this.M);
        Typeface typeface = this.I0;
        if (typeface != null) {
            this.f7440j0.setTypeface(typeface);
        } else {
            this.f7440j0.setTypeface(Typeface.MONOSPACE);
        }
    }

    private void E() {
        this.f7442k0.setStyle(Paint.Style.FILL);
        this.f7442k0.setAntiAlias(true);
        Typeface typeface = this.J0;
        if (typeface != null) {
            this.f7442k0.setTypeface(typeface);
        }
    }

    private void I() {
        this.f7450o0 = -1;
        this.f7433g = j(this.f7427d);
        invalidate();
    }

    public static double a(PointF pointF, PointF pointF2) {
        double degrees = Math.toDegrees(Math.atan2(pointF2.y - pointF.y, pointF2.x - pointF.x));
        if (degrees < 0.0d) {
            return degrees + 360.0d;
        }
        return degrees;
    }

    private RectF b(String str, Paint paint, RectF rectF) {
        Rect rect = new Rect();
        paint.getTextBounds(str, 0, str.length(), rect);
        float width = rect.left + rect.width();
        float height = rect.bottom + (rect.height() * 0.93f);
        RectF rectF2 = new RectF();
        rectF2.left = rectF.left + ((rectF.width() - width) / 2.0f);
        float height2 = rectF.top + ((rectF.height() - height) / 2.0f);
        rectF2.top = height2;
        rectF2.right = rectF2.left + width;
        rectF2.bottom = height2 + height;
        return rectF2;
    }

    private int c(double d10) {
        int[] iArr = this.f7422a0;
        int i10 = 0;
        if (iArr.length > 1) {
            double maxValue = (1.0f / getMaxValue()) * d10;
            int floor = (int) Math.floor((this.f7422a0.length - 1) * maxValue);
            int i11 = floor + 1;
            if (floor < 0) {
                i11 = 1;
            } else {
                int[] iArr2 = this.f7422a0;
                if (i11 >= iArr2.length) {
                    floor = iArr2.length - 2;
                    i11 = iArr2.length - 1;
                }
                i10 = floor;
            }
            int[] iArr3 = this.f7422a0;
            return c.a(iArr3[i10], iArr3[i11], (float) (1.0d - (((iArr3.length - 1) * maxValue) % 1.0d)));
        } else if (iArr.length == 1) {
            return iArr[0];
        } else {
            return -16777216;
        }
    }

    private static float d(String str, Paint paint, RectF rectF) {
        Matrix matrix = new Matrix();
        Rect rect = new Rect();
        String replace = str.replace('1', '0');
        paint.getTextBounds(replace, 0, replace.length(), rect);
        matrix.setRectToRect(new RectF(rect), rectF, Matrix.ScaleToFit.CENTER);
        float[] fArr = new float[9];
        matrix.getValues(fArr);
        return paint.getTextSize() * fArr[0];
    }

    private void e(Canvas canvas, float f10) {
        float f11;
        if (this.f7443l == Direction.CW) {
            f11 = this.E;
        } else {
            f11 = this.E - f10;
        }
        if (!this.f7472z0) {
            if (this.f7424b0 != Paint.Cap.BUTT && f10 > 0.0f && this.f7422a0.length > 1) {
                if (f10 > 180.0f) {
                    float f12 = f10 / 2.0f;
                    float f13 = f11;
                    canvas.drawArc(this.f7427d, f13, f12, false, this.f7428d0);
                    canvas.drawArc(this.f7427d, f13, 1.0f, false, this.f7430e0);
                    canvas.drawArc(this.f7427d, f11 + f12, f12, false, this.f7428d0);
                    return;
                }
                float f14 = f11;
                canvas.drawArc(this.f7427d, f14, f10, false, this.f7428d0);
                canvas.drawArc(this.f7427d, f14, 1.0f, false, this.f7430e0);
                return;
            }
            canvas.drawArc(this.f7427d, f11, f10, false, this.f7428d0);
            return;
        }
        f(canvas, this.f7427d, f11, f10, false, this.f7428d0);
    }

    private void f(Canvas canvas, RectF rectF, float f10, float f11, boolean z10, Paint paint) {
        float f12 = 0.0f;
        while (f12 < f11) {
            canvas.drawArc(rectF, f10 + f12, Math.min(this.D0, f11 - f12), z10, paint);
            f12 += this.C0;
        }
    }

    private void g(Canvas canvas) {
        float f10;
        float f11;
        if (this.f7457s < 0.0f) {
            this.f7457s = 1.0f;
        }
        if (this.f7443l == Direction.CW) {
            f10 = this.E + this.f7461u;
            f11 = this.f7457s;
        } else {
            f10 = this.E;
            f11 = this.f7461u;
        }
        canvas.drawArc(this.f7427d, f10 - f11, this.f7457s, false, this.f7432f0);
    }

    private void h(Canvas canvas, float f10) {
        float f11;
        if (f10 == 0.0f) {
            return;
        }
        if (this.f7443l == Direction.CW) {
            f11 = this.E;
        } else {
            f11 = this.E - f10;
        }
        float f12 = this.K;
        float f13 = f11 - (f12 / 2.0f);
        BarStartEndLine barStartEndLine = this.I;
        if (barStartEndLine == BarStartEndLine.START || barStartEndLine == BarStartEndLine.BOTH) {
            canvas.drawArc(this.f7427d, f13, f12, false, this.f7434g0);
        }
        BarStartEndLine barStartEndLine2 = this.I;
        if (barStartEndLine2 == BarStartEndLine.END || barStartEndLine2 == BarStartEndLine.BOTH) {
            canvas.drawArc(this.f7427d, f13 + f10, this.K, false, this.f7434g0);
        }
    }

    private void i(Canvas canvas) {
        float f10;
        float f11;
        float f12;
        String format;
        int i10 = a.f7473a[this.f7454q0.ordinal()];
        boolean z10 = true;
        if (i10 != 1 && i10 != 2) {
            f10 = this.f7466w0;
            f11 = 0.55f * f10;
            f12 = 0.3f;
        } else {
            f10 = this.f7466w0;
            f11 = 0.25f * f10;
            f12 = 0.4f;
        }
        float f13 = f10 * f12;
        float width = (this.f7433g.width() * 0.05f) / 2.0f;
        float width2 = f13 * this.f7433g.width();
        float height = (this.f7433g.height() * 0.025f) / 2.0f;
        float height2 = f11 * this.f7433g.height();
        if (this.W) {
            this.f7440j0.setColor(c(this.f7445m));
        }
        int i11 = a.f7474b[this.f7456r0.ordinal()];
        if (i11 != 2) {
            if (i11 != 3) {
                format = this.f7448n0;
                if (format == null) {
                    format = "";
                }
            } else {
                format = this.H0.format(this.f7445m);
            }
        } else {
            format = this.H0.format((100.0f / this.f7451p) * this.f7445m);
        }
        if (this.f7450o0 != format.length()) {
            int length = format.length();
            this.f7450o0 = length;
            if (length == 1) {
                this.f7433g = j(this.f7427d);
                RectF rectF = this.f7433g;
                float width3 = rectF.left + (rectF.width() * 0.1f);
                RectF rectF2 = this.f7433g;
                this.f7433g = new RectF(width3, rectF2.top, rectF2.right - (rectF2.width() * 0.1f), this.f7433g.bottom);
            } else {
                this.f7433g = j(this.f7427d);
            }
            if (this.f7458s0) {
                p(width, width2, height, height2, format);
            } else {
                setTextSizeAndTextBoundsWithFixedTextSize(format);
            }
        } else {
            z10 = false;
        }
        canvas.drawText(format, this.f7435h.left - (this.f7440j0.getTextSize() * 0.02f), this.f7435h.bottom, this.f7440j0);
        if (this.f7460t0) {
            if (this.W) {
                this.f7442k0.setColor(c(this.f7445m));
            }
            if (z10) {
                if (this.f7458s0) {
                    q(width, width2, height, height2);
                } else {
                    r(width * 2.0f, height * 2.0f);
                }
            }
            canvas.drawText(this.f7452p0, this.f7437i.left - (this.f7442k0.getTextSize() * 0.02f), this.f7437i.bottom, this.f7442k0);
        }
    }

    private RectF j(RectF rectF) {
        float f10;
        float f11;
        float width = (rectF.width() - ((float) (((((rectF.width() - Math.max(this.C, this.D)) - this.F) - this.G) / 2.0d) * Math.sqrt(2.0d)))) / 2.0f;
        if (l()) {
            switch (a.f7473a[this.f7454q0.ordinal()]) {
                case 1:
                case 2:
                    f10 = 1.1f;
                    f11 = 0.88f;
                    break;
                case 3:
                case 4:
                case 5:
                case 6:
                    f10 = 0.77f;
                    f11 = 1.33f;
                    break;
            }
            float f12 = f10 * width;
            float f13 = width * f11;
            return new RectF(rectF.left + f12, rectF.top + f13, rectF.right - f12, rectF.bottom - f13);
        }
        f10 = 1.0f;
        f11 = 1.0f;
        float f122 = f10 * width;
        float f132 = width * f11;
        return new RectF(rectF.left + f122, rectF.top + f132, rectF.right - f122, rectF.bottom - f132);
    }

    private float k(PointF pointF) {
        float f10;
        long round = Math.round(a(this.f7431f, pointF));
        if (this.f7443l == Direction.CW) {
            f10 = (float) (round - this.E);
        } else {
            f10 = (float) (this.E - round);
        }
        return m(f10);
    }

    private static float m(float f10) {
        return ((f10 % 360.0f) + 360.0f) % 360.0f;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x018e  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x019f  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x01b0  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x01c1  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x01eb  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x02c9  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x02fe A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0318 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x02e4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void n(android.content.res.TypedArray r11) {
        /*
            Method dump skipped, instructions count: 820
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: at.grabner.circleprogress.CircleProgressView.n(android.content.res.TypedArray):void");
    }

    private void p(float f10, float f11, float f12, float f13, String str) {
        RectF rectF = this.f7433g;
        if (this.f7460t0) {
            int i10 = a.f7473a[this.f7454q0.ordinal()];
            if (i10 != 1) {
                if (i10 != 2) {
                    if (i10 != 3 && i10 != 5) {
                        RectF rectF2 = this.f7433g;
                        rectF = new RectF(rectF2.left, rectF2.top, (rectF2.right - f11) - f10, rectF2.bottom);
                    } else {
                        RectF rectF3 = this.f7433g;
                        rectF = new RectF(rectF3.left + f11 + f10, rectF3.top, rectF3.right, rectF3.bottom);
                    }
                } else {
                    RectF rectF4 = this.f7433g;
                    rectF = new RectF(rectF4.left, rectF4.top, rectF4.right, (rectF4.bottom - f13) - f12);
                }
            } else {
                RectF rectF5 = this.f7433g;
                rectF = new RectF(rectF5.left, rectF5.top + f13 + f12, rectF5.right, rectF5.bottom);
            }
        }
        Paint paint = this.f7440j0;
        paint.setTextSize(d(str, paint, rectF) * this.N);
        this.f7435h = b(str, this.f7440j0, rectF);
    }

    private void q(float f10, float f11, float f12, float f13) {
        int[] iArr = a.f7473a;
        int i10 = iArr[this.f7454q0.ordinal()];
        if (i10 != 1) {
            if (i10 != 2) {
                if (i10 != 3 && i10 != 5) {
                    RectF rectF = this.f7433g;
                    float f14 = rectF.right;
                    float f15 = (f14 - f11) + f10;
                    float f16 = rectF.top;
                    this.f7437i = new RectF(f15, f16, f14, f13 + f16);
                } else {
                    RectF rectF2 = this.f7433g;
                    float f17 = rectF2.left;
                    float f18 = rectF2.top;
                    this.f7437i = new RectF(f17, f18, (f11 + f17) - f10, f13 + f18);
                }
            } else {
                RectF rectF3 = this.f7433g;
                float f19 = rectF3.left;
                float f20 = rectF3.bottom;
                this.f7437i = new RectF(f19, (f20 - f13) + f12, rectF3.right, f20);
            }
        } else {
            RectF rectF4 = this.f7433g;
            float f21 = rectF4.left;
            float f22 = rectF4.top;
            this.f7437i = new RectF(f21, f22, rectF4.right, (f13 + f22) - f12);
        }
        Paint paint = this.f7442k0;
        paint.setTextSize(d(this.f7452p0, paint, this.f7437i) * this.O);
        this.f7437i = b(this.f7452p0, this.f7442k0, this.f7437i);
        int i11 = iArr[this.f7454q0.ordinal()];
        if (i11 != 3 && i11 != 4) {
            if (i11 == 5 || i11 == 6) {
                float f23 = this.f7435h.bottom;
                RectF rectF5 = this.f7437i;
                rectF5.offset(0.0f, f23 - rectF5.bottom);
                return;
            }
            return;
        }
        float f24 = this.f7435h.top;
        RectF rectF6 = this.f7437i;
        rectF6.offset(0.0f, f24 - rectF6.top);
    }

    private void r(float f10, float f11) {
        this.f7442k0.setTextSize(this.L);
        this.f7437i = b(this.f7452p0, this.f7442k0, this.f7433g);
        int[] iArr = a.f7473a;
        int i10 = iArr[this.f7454q0.ordinal()];
        if (i10 != 1) {
            if (i10 != 2) {
                if (i10 != 3 && i10 != 5) {
                    RectF rectF = this.f7437i;
                    rectF.offsetTo(this.f7435h.right + f10, rectF.top);
                } else {
                    RectF rectF2 = this.f7437i;
                    rectF2.offsetTo((this.f7435h.left - f10) - rectF2.width(), this.f7437i.top);
                }
            } else {
                RectF rectF3 = this.f7437i;
                rectF3.offsetTo(rectF3.left, this.f7435h.bottom + f11);
            }
        } else {
            RectF rectF4 = this.f7437i;
            rectF4.offsetTo(rectF4.left, (this.f7435h.top - f11) - rectF4.height());
        }
        int i11 = iArr[this.f7454q0.ordinal()];
        if (i11 != 3 && i11 != 4) {
            if (i11 == 5 || i11 == 6) {
                float f12 = this.f7435h.bottom;
                RectF rectF5 = this.f7437i;
                rectF5.offset(0.0f, f12 - rectF5.bottom);
                return;
            }
            return;
        }
        float f13 = this.f7435h.top;
        RectF rectF6 = this.f7437i;
        rectF6.offset(0.0f, f13 - rectF6.top);
    }

    private void setSpin(boolean z10) {
        this.f7465w = z10;
    }

    private void setTextSizeAndTextBoundsWithFixedTextSize(String str) {
        this.f7440j0.setTextSize(this.M);
        this.f7435h = b(str, this.f7440j0, this.f7427d);
    }

    private void u() {
        this.f7436h0.setColor(this.S);
        this.f7436h0.setAntiAlias(true);
        this.f7436h0.setStyle(Paint.Style.FILL);
    }

    private void v() {
        int[] iArr = this.f7422a0;
        if (iArr.length > 1) {
            this.f7428d0.setShader(new SweepGradient(this.f7427d.centerX(), this.f7427d.centerY(), this.f7422a0, (float[]) null));
            Matrix matrix = new Matrix();
            this.f7428d0.getShader().getLocalMatrix(matrix);
            matrix.postTranslate(-this.f7427d.centerX(), -this.f7427d.centerY());
            matrix.postRotate(this.E);
            matrix.postTranslate(this.f7427d.centerX(), this.f7427d.centerY());
            this.f7428d0.getShader().setLocalMatrix(matrix);
            this.f7428d0.setColor(this.f7422a0[0]);
        } else if (iArr.length == 1) {
            this.f7428d0.setColor(iArr[0]);
            this.f7428d0.setShader(null);
        } else {
            this.f7428d0.setColor(-16738680);
            this.f7428d0.setShader(null);
        }
        this.f7428d0.setAntiAlias(true);
        this.f7428d0.setStrokeCap(this.f7424b0);
        this.f7428d0.setStyle(Paint.Style.STROKE);
        this.f7428d0.setStrokeWidth(this.C);
        if (this.f7424b0 != Paint.Cap.BUTT) {
            Paint paint = new Paint(this.f7428d0);
            this.f7430e0 = paint;
            paint.setShader(null);
            this.f7430e0.setColor(this.f7422a0[0]);
        }
    }

    private void w() {
        this.f7432f0.setAntiAlias(true);
        this.f7432f0.setStrokeCap(this.f7426c0);
        this.f7432f0.setStyle(Paint.Style.STROKE);
        this.f7432f0.setStrokeWidth(this.C);
        this.f7432f0.setColor(this.R);
    }

    private void x() {
        this.f7434g0.setColor(this.J);
        this.f7434g0.setAntiAlias(true);
        this.f7434g0.setStyle(Paint.Style.STROKE);
        this.f7434g0.setStrokeWidth(this.H);
    }

    private void y() {
        float f10;
        int min = Math.min(this.f7425c, this.f7423b);
        int i10 = this.f7425c - min;
        int i11 = (this.f7423b - min) / 2;
        float paddingTop = getPaddingTop() + i11;
        float paddingBottom = getPaddingBottom() + i11;
        int i12 = i10 / 2;
        float paddingLeft = getPaddingLeft() + i12;
        float paddingRight = getPaddingRight() + i12;
        int width = getWidth();
        int height = getHeight();
        int i13 = this.C;
        int i14 = this.D;
        float f11 = this.F;
        if (i13 / 2.0f > (i14 / 2.0f) + f11) {
            f10 = i13 / 2.0f;
        } else {
            f10 = (i14 / 2.0f) + f11;
        }
        float f12 = width - paddingRight;
        float f13 = height - paddingBottom;
        this.f7427d = new RectF(paddingLeft + f10, paddingTop + f10, f12 - f10, f13 - f10);
        int i15 = this.C;
        this.f7429e = new RectF(paddingLeft + i15, paddingTop + i15, f12 - i15, f13 - i15);
        this.f7433g = j(this.f7427d);
        RectF rectF = this.f7427d;
        float f14 = rectF.left;
        int i16 = this.D;
        float f15 = this.G;
        this.f7441k = new RectF(f14 + (i16 / 2.0f) + (f15 / 2.0f), rectF.top + (i16 / 2.0f) + (f15 / 2.0f), (rectF.right - (i16 / 2.0f)) - (f15 / 2.0f), (rectF.bottom - (i16 / 2.0f)) - (f15 / 2.0f));
        RectF rectF2 = this.f7427d;
        float f16 = rectF2.left;
        int i17 = this.D;
        float f17 = this.F;
        this.f7439j = new RectF((f16 - (i17 / 2.0f)) - (f17 / 2.0f), (rectF2.top - (i17 / 2.0f)) - (f17 / 2.0f), rectF2.right + (i17 / 2.0f) + (f17 / 2.0f), rectF2.bottom + (i17 / 2.0f) + (f17 / 2.0f));
        this.f7431f = new PointF(this.f7427d.centerX(), this.f7427d.centerY());
    }

    private void z() {
        this.f7446m0.setColor(this.Q);
        this.f7446m0.setAntiAlias(true);
        this.f7446m0.setStyle(Paint.Style.STROKE);
        this.f7446m0.setStrokeWidth(this.G);
    }

    public void B() {
        v();
        w();
        A();
        z();
        E();
        D();
        u();
        C();
        x();
    }

    public void F() {
        setSpin(true);
        this.A.sendEmptyMessage(AnimationMsg.START_SPINNING.ordinal());
    }

    public void G() {
        setSpin(false);
        this.A.sendEmptyMessage(AnimationMsg.STOP_SPINNING.ordinal());
    }

    public int[] getBarColors() {
        return this.f7422a0;
    }

    public BarStartEndLine getBarStartEndLine() {
        return this.I;
    }

    public Paint.Cap getBarStrokeCap() {
        return this.f7424b0;
    }

    public int getBarWidth() {
        return this.C;
    }

    public int getBlockCount() {
        return this.A0;
    }

    public float getBlockScale() {
        return this.B0;
    }

    public float getCurrentValue() {
        return this.f7445m;
    }

    public DecimalFormat getDecimalFormat() {
        return this.H0;
    }

    public int getDelayMillis() {
        return this.f7469y;
    }

    public int getFillColor() {
        return this.f7436h0.getColor();
    }

    public int getInnerContourColor() {
        return this.Q;
    }

    public float getInnerContourSize() {
        return this.G;
    }

    public float getMaxValue() {
        return this.f7451p;
    }

    public float getMaxValueAllowed() {
        return this.f7455r;
    }

    public float getMinValueAllowed() {
        return this.f7453q;
    }

    public int getOuterContourColor() {
        return this.P;
    }

    public float getOuterContourSize() {
        return this.F;
    }

    public float getRelativeUniteSize() {
        return this.f7466w0;
    }

    public int getRimColor() {
        return this.T;
    }

    public Shader getRimShader() {
        return this.f7438i0.getShader();
    }

    public int getRimWidth() {
        return this.D;
    }

    public boolean getRoundToBlock() {
        return this.E0;
    }

    public boolean getRoundToWholeNumber() {
        return this.F0;
    }

    public float getSpinSpeed() {
        return this.f7463v;
    }

    public Paint.Cap getSpinnerStrokeCap() {
        return this.f7426c0;
    }

    public int getStartAngle() {
        return this.E;
    }

    public float getTextScale() {
        return this.N;
    }

    public int getTextSize() {
        return this.M;
    }

    public String getUnit() {
        return this.f7452p0;
    }

    public float getUnitScale() {
        return this.O;
    }

    public int getUnitSize() {
        return this.L;
    }

    public boolean l() {
        return this.f7460t0;
    }

    public void o(int i10, BarStartEndLine barStartEndLine, int i11, float f10) {
        this.H = i10;
        this.I = barStartEndLine;
        this.J = i11;
        this.K = f10;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        float f10 = (360.0f / this.f7451p) * this.f7445m;
        if (this.S != 0) {
            canvas.drawArc(this.f7429e, 360.0f, 360.0f, false, this.f7436h0);
        }
        if (this.D > 0) {
            if (!this.f7472z0) {
                canvas.drawArc(this.f7427d, 360.0f, 360.0f, false, this.f7438i0);
            } else {
                f(canvas, this.f7427d, this.E, 360.0f, false, this.f7438i0);
            }
        }
        if (this.F > 0.0f) {
            canvas.drawArc(this.f7439j, 360.0f, 360.0f, false, this.f7444l0);
        }
        if (this.G > 0.0f) {
            canvas.drawArc(this.f7441k, 360.0f, 360.0f, false, this.f7446m0);
        }
        AnimationState animationState = this.B;
        if (animationState != AnimationState.SPINNING && animationState != AnimationState.END_SPINNING) {
            if (animationState == AnimationState.END_SPINNING_START_ANIMATING) {
                g(canvas);
                if (this.f7471z) {
                    e(canvas, f10);
                    i(canvas);
                } else if (this.f7470y0) {
                    i(canvas);
                }
            } else {
                e(canvas, f10);
                i(canvas);
            }
        } else {
            g(canvas);
            if (this.f7470y0) {
                i(canvas);
            }
        }
        Bitmap bitmap = this.f7462u0;
        if (bitmap != null) {
            canvas.drawBitmap(bitmap, 0.0f, 0.0f, this.f7464v0);
        }
        if (this.H > 0 && this.I != BarStartEndLine.NONE) {
            h(canvas, f10);
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        int paddingLeft = (measuredWidth - getPaddingLeft()) - getPaddingRight();
        int paddingTop = (measuredHeight - getPaddingTop()) - getPaddingBottom();
        if (paddingLeft > paddingTop) {
            paddingLeft = paddingTop;
        }
        setMeasuredDimension(getPaddingLeft() + paddingLeft + getPaddingRight(), paddingLeft + getPaddingTop() + getPaddingBottom());
    }

    @Override // android.view.View
    protected void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        this.f7425c = i10;
        this.f7423b = i11;
        y();
        v();
        Bitmap bitmap = this.f7462u0;
        if (bitmap != null) {
            this.f7462u0 = Bitmap.createScaledBitmap(bitmap, getWidth(), getHeight(), false);
        }
        invalidate();
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.f7468x0) {
            return super.onTouchEvent(motionEvent);
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 0 && actionMasked != 1) {
            if (actionMasked != 2) {
                if (actionMasked != 3) {
                    return super.onTouchEvent(motionEvent);
                }
                this.G0 = 0;
                return false;
            }
            int i10 = this.G0 + 1;
            this.G0 = i10;
            if (i10 <= 5) {
                return false;
            }
            setValue((this.f7451p / 360.0f) * k(new PointF(motionEvent.getX(), motionEvent.getY())));
            return true;
        }
        this.G0 = 0;
        t((this.f7451p / 360.0f) * k(new PointF(motionEvent.getX(), motionEvent.getY())), 800L);
        return true;
    }

    public void s(float f10, float f11, long j10) {
        float f12;
        if (this.f7472z0 && this.E0) {
            f11 = Math.round(f11 / f12) * (this.f7451p / this.A0);
        } else if (this.F0) {
            f11 = Math.round(f11);
        }
        float max = Math.max(this.f7453q, f11);
        float f13 = this.f7455r;
        if (f13 >= 0.0f) {
            max = Math.min(f13, max);
        }
        this.f7467x = j10;
        Message message = new Message();
        message.what = AnimationMsg.SET_VALUE_ANIMATED.ordinal();
        message.obj = new float[]{f10, max};
        this.A.sendMessage(message);
        H(max);
    }

    public void setAutoTextSize(boolean z10) {
        this.f7458s0 = z10;
    }

    public void setBarColor(int... iArr) {
        this.f7422a0 = iArr;
        v();
    }

    public void setBarStrokeCap(Paint.Cap cap) {
        this.f7424b0 = cap;
        this.f7428d0.setStrokeCap(cap);
        if (this.f7424b0 != Paint.Cap.BUTT) {
            Paint paint = new Paint(this.f7428d0);
            this.f7430e0 = paint;
            paint.setShader(null);
            this.f7430e0.setColor(this.f7422a0[0]);
        }
    }

    public void setBarWidth(int i10) {
        this.C = i10;
        float f10 = i10;
        this.f7428d0.setStrokeWidth(f10);
        this.f7432f0.setStrokeWidth(f10);
    }

    public void setBlockCount(int i10) {
        if (i10 > 1) {
            this.f7472z0 = true;
            this.A0 = i10;
            float f10 = 360.0f / i10;
            this.C0 = f10;
            this.D0 = f10 * this.B0;
            return;
        }
        this.f7472z0 = false;
    }

    public void setBlockScale(float f10) {
        if (f10 >= 0.0f && f10 <= 1.0f) {
            this.B0 = f10;
            this.D0 = this.C0 * f10;
        }
    }

    public void setClippingBitmap(Bitmap bitmap) {
        if (getWidth() > 0 && getHeight() > 0) {
            this.f7462u0 = Bitmap.createScaledBitmap(bitmap, getWidth(), getHeight(), false);
        } else {
            this.f7462u0 = bitmap;
        }
        if (this.f7462u0 == null) {
            setLayerType(2, null);
        } else {
            setLayerType(1, null);
        }
    }

    public void setDecimalFormat(DecimalFormat decimalFormat) {
        if (decimalFormat != null) {
            this.H0 = decimalFormat;
            return;
        }
        throw new IllegalArgumentException("decimalFormat must not be null!");
    }

    public void setDelayMillis(int i10) {
        this.f7469y = i10;
    }

    public void setDirection(Direction direction) {
        this.f7443l = direction;
    }

    public void setFillCircleColor(int i10) {
        this.S = i10;
        this.f7436h0.setColor(i10);
    }

    public void setInnerContourColor(int i10) {
        this.Q = i10;
        this.f7446m0.setColor(i10);
    }

    public void setInnerContourSize(float f10) {
        this.G = f10;
        this.f7446m0.setStrokeWidth(f10);
    }

    public void setLengthChangeInterpolator(TimeInterpolator timeInterpolator) {
        this.A.g(timeInterpolator);
    }

    public void setMaxValue(float f10) {
        this.f7451p = f10;
    }

    public void setMaxValueAllowed(float f10) {
        this.f7455r = f10;
    }

    public void setMinValueAllowed(float f10) {
        this.f7453q = f10;
    }

    public void setOuterContourColor(int i10) {
        this.P = i10;
        this.f7444l0.setColor(i10);
    }

    public void setOuterContourSize(float f10) {
        this.F = f10;
        this.f7444l0.setStrokeWidth(f10);
    }

    public void setRimColor(int i10) {
        this.T = i10;
        this.f7438i0.setColor(i10);
    }

    public void setRimShader(Shader shader) {
        this.f7438i0.setShader(shader);
    }

    public void setRimWidth(int i10) {
        this.D = i10;
        this.f7438i0.setStrokeWidth(i10);
    }

    public void setRoundToBlock(boolean z10) {
        this.E0 = z10;
    }

    public void setRoundToWholeNumber(boolean z10) {
        this.F0 = z10;
    }

    public void setSeekModeEnabled(boolean z10) {
        this.f7468x0 = z10;
    }

    public void setShowBlock(boolean z10) {
        this.f7472z0 = z10;
    }

    public void setShowTextWhileSpinning(boolean z10) {
        this.f7470y0 = z10;
    }

    public void setSpinBarColor(int i10) {
        this.R = i10;
        this.f7432f0.setColor(i10);
    }

    public void setSpinSpeed(float f10) {
        this.f7463v = f10;
    }

    public void setSpinnerStrokeCap(Paint.Cap cap) {
        this.f7426c0 = cap;
        this.f7432f0.setStrokeCap(cap);
    }

    public void setSpinningBarLength(float f10) {
        this.f7459t = f10;
        this.f7457s = f10;
    }

    public void setStartAngle(int i10) {
        this.E = (int) m(i10);
    }

    public void setText(String str) {
        if (str == null) {
            str = "";
        }
        this.f7448n0 = str;
        invalidate();
    }

    public void setTextColor(int i10) {
        this.U = i10;
        this.f7440j0.setColor(i10);
    }

    public void setTextColorAuto(boolean z10) {
        this.W = z10;
    }

    public void setTextMode(TextMode textMode) {
        this.f7456r0 = textMode;
    }

    public void setTextScale(float f10) {
        this.N = f10;
    }

    public void setTextSize(int i10) {
        this.f7440j0.setTextSize(i10);
        this.M = i10;
        this.f7458s0 = false;
    }

    public void setTextTypeface(Typeface typeface) {
        this.f7440j0.setTypeface(typeface);
    }

    public void setUnit(String str) {
        if (str == null) {
            this.f7452p0 = "";
        } else {
            this.f7452p0 = str;
        }
        invalidate();
    }

    public void setUnitColor(int i10) {
        this.V = i10;
        this.f7442k0.setColor(i10);
        this.W = false;
    }

    public void setUnitPosition(UnitPosition unitPosition) {
        this.f7454q0 = unitPosition;
        I();
    }

    public void setUnitScale(float f10) {
        this.O = f10;
    }

    public void setUnitSize(int i10) {
        this.L = i10;
        this.f7442k0.setTextSize(i10);
    }

    public void setUnitTextTypeface(Typeface typeface) {
        this.f7442k0.setTypeface(typeface);
    }

    public void setUnitToTextScale(float f10) {
        this.f7466w0 = f10;
        I();
    }

    public void setUnitVisible(boolean z10) {
        if (z10 != this.f7460t0) {
            this.f7460t0 = z10;
            I();
        }
    }

    public void setValue(float f10) {
        float f11;
        if (this.f7472z0 && this.E0) {
            f10 = Math.round(f10 / f11) * (this.f7451p / this.A0);
        } else if (this.F0) {
            f10 = Math.round(f10);
        }
        float max = Math.max(this.f7453q, f10);
        float f12 = this.f7455r;
        if (f12 >= 0.0f) {
            max = Math.min(f12, max);
        }
        Message message = new Message();
        message.what = AnimationMsg.SET_VALUE.ordinal();
        message.obj = new float[]{max, max};
        this.A.sendMessage(message);
        H(max);
    }

    public void setValueAnimated(float f10) {
        t(f10, 1200L);
    }

    public void setValueInterpolator(TimeInterpolator timeInterpolator) {
        this.A.i(timeInterpolator);
    }

    public void t(float f10, long j10) {
        s(this.f7445m, f10, j10);
    }

    private void H(float f10) {
    }

    public void setOnAnimationStateChangedListener(at.grabner.circleprogress.b bVar) {
    }

    public void setOnProgressChangedListener(b bVar) {
    }
}
