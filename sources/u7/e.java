package u7;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.DisplayMetrics;
import com.cv.lufick.common.helper.w4;
import com.cv.lufick.editor.docscannereditor.ext.internal.cmp.cmpenum.staticenum.CropAdjustEdge;
import com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.d;
import java.io.File;
import l7.c;
import org.opencv.android.LoaderCallbackInterface;
/* compiled from: CopyPasteSurface.java */
/* loaded from: classes2.dex */
public class e extends v7.a {
    private static int L = w4.P();
    private static int M = w4.P();
    private static float N = 2.0f;
    private static float O = 2.0f + 2.0f;
    private static float P = 5.0f;
    private static float Q = 5.0f;
    private static float R = 5.0f;
    private static float S = 5.0f;
    private static float T = 20.0f;
    private boolean A;
    private boolean B;
    private com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.d C;
    private Path D;
    private d.b E;
    private z7.g F;
    boolean G;
    CropAdjustEdge H;
    boolean I;
    float J;
    float K;

    /* renamed from: q  reason: collision with root package name */
    private final g7.b f53487q;

    /* renamed from: r  reason: collision with root package name */
    private final g7.b f53488r;

    /* renamed from: s  reason: collision with root package name */
    private Paint f53489s;

    /* renamed from: t  reason: collision with root package name */
    private float f53490t;

    /* renamed from: u  reason: collision with root package name */
    private float f53491u;

    /* renamed from: v  reason: collision with root package name */
    private float f53492v;

    /* renamed from: w  reason: collision with root package name */
    private float f53493w;

    /* renamed from: x  reason: collision with root package name */
    private float f53494x;

    /* renamed from: y  reason: collision with root package name */
    private Rect f53495y;

    /* renamed from: z  reason: collision with root package name */
    private DisplayMetrics f53496z;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: CopyPasteSurface.java */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f53497a;

        static {
            int[] iArr = new int[CropAdjustEdge.values().length];
            f53497a = iArr;
            try {
                iArr[CropAdjustEdge.T_L.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f53497a[CropAdjustEdge.T_R.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f53497a[CropAdjustEdge.B_R.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f53497a[CropAdjustEdge.B_L.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f53497a[CropAdjustEdge.T.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f53497a[CropAdjustEdge.B.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f53497a[CropAdjustEdge.L.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f53497a[CropAdjustEdge.R.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
        }
    }

    public e(Context context, com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.d dVar) {
        super(context);
        this.G = false;
        this.H = null;
        this.I = false;
        this.J = 0.0f;
        this.K = 0.0f;
        this.f53487q = new g7.b();
        this.f53488r = new g7.b();
        this.f53490t = 1.0f;
        this.f53491u = 0.0f;
        this.f53492v = 0.0f;
        this.f53493w = 1.0f;
        this.f53494x = 0.0f;
        this.f53495y = new Rect();
        this.A = false;
        this.B = false;
        this.D = new Path();
        this.C = dVar;
        setWillDrawUi(true);
        E();
    }

    private void E() {
        this.f53496z = getResources().getDisplayMetrics();
        Paint paint = new Paint();
        this.f53489s = paint;
        paint.setAlpha(LoaderCallbackInterface.INIT_FAILED);
        this.f53489s.setFilterBitmap(true);
        this.f53489s.setAntiAlias(true);
    }

    private g7.c getStickerDestinationRect() {
        return B(this.E);
    }

    private float x(float[] fArr, float[] fArr2) {
        float f10 = fArr[0] - fArr2[0];
        float f11 = fArr[1] - fArr2[1];
        return (float) Math.sqrt((f10 * f10) + (f11 * f11));
    }

    private void y(Canvas canvas, RectF rectF, g7.b bVar) {
        this.f53489s.setColor(L);
        this.f53489s.setStyle(Paint.Style.STROKE);
        this.f53489s.setStrokeWidth(this.f14161d * N);
        float e10 = bVar.e();
        float f10 = this.f14161d;
        float f11 = (R * f10) / e10;
        float f12 = (f10 * S) / e10;
        float f13 = rectF.left;
        float f14 = rectF.top;
        float f15 = rectF.right;
        float f16 = rectF.bottom;
        float[] fArr = {f13 + f11, f14, f15 - f11, f14, f13, f14 + f12, f13, f16 - f12, f15, f14 + f12, f15, f16 - f12, f13 + f11, f16, f15 - f11, f16};
        bVar.mapPoints(fArr);
        this.f53489s.setAlpha(Math.round(this.f53490t * Color.alpha(-1711276033)));
        canvas.drawLines(fArr, this.f53489s);
    }

    private void z(Canvas canvas, g7.c cVar, g7.b bVar, CropAdjustEdge cropAdjustEdge) {
        this.f53489s.setColor(M);
        this.f53489s.setStyle(Paint.Style.STROKE);
        this.f53489s.setStrokeWidth(this.f14161d * O);
        float e10 = bVar.e();
        this.D.reset();
        switch (a.f53497a[cropAdjustEdge.ordinal()]) {
            case 1:
                this.D.moveTo(0.0f, (this.f14161d * Q) / e10);
                this.D.lineTo(0.0f, 0.0f);
                this.D.lineTo((this.f14161d * P) / e10, 0.0f);
                break;
            case 2:
                this.D.moveTo(0.0f, (this.f14161d * Q) / e10);
                this.D.lineTo(0.0f, 0.0f);
                this.D.lineTo((this.f14161d * (-P)) / e10, 0.0f);
                break;
            case 3:
                this.D.moveTo(0.0f, (this.f14161d * (-Q)) / e10);
                this.D.lineTo(0.0f, 0.0f);
                this.D.lineTo((this.f14161d * (-P)) / e10, 0.0f);
                break;
            case 4:
                this.D.moveTo(0.0f, (this.f14161d * (-Q)) / e10);
                this.D.lineTo(0.0f, 0.0f);
                this.D.lineTo((this.f14161d * P) / e10, 0.0f);
                break;
            case 5:
                this.D.moveTo(((-this.f14161d) * P) / e10, 0.0f);
                this.D.lineTo((this.f14161d * P) / e10, 0.0f);
                break;
            case 6:
                this.D.moveTo(((-this.f14161d) * P) / e10, 0.0f);
                this.D.lineTo((this.f14161d * P) / e10, 0.0f);
                break;
            case 7:
                this.D.moveTo(0.0f, ((-this.f14161d) * P) / e10);
                this.D.lineTo(0.0f, (this.f14161d * P) / e10);
                break;
            case 8:
                this.D.moveTo(0.0f, ((-this.f14161d) * P) / e10);
                this.D.lineTo(0.0f, (this.f14161d * P) / e10);
                break;
            default:
                throw new RuntimeException("EDGE unknown");
        }
        float[] l10 = cVar.l(cropAdjustEdge);
        this.D.offset(l10[0], l10[1]);
        this.D.transform(bVar);
        this.f53489s.setAlpha(Math.round(this.f53490t * Color.alpha(-1)));
        canvas.drawPath(this.D, this.f53489s);
    }

    public Bitmap A(Bitmap bitmap) {
        Matrix matrix = new Matrix();
        matrix.setScale(-1.0f, 1.0f);
        matrix.preRotate(180.0f);
        Bitmap createBitmap = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, false);
        bitmap.recycle();
        return createBitmap;
    }

    public g7.c B(d.b bVar) {
        g7.c I = g7.c.I();
        I.set(0.0f, 0.0f, bVar.i(), bVar.c());
        bVar.e();
        bVar.d();
        I.offset((-I.p()) / 2.0f, (-I.j()) / 2.0f);
        return I;
    }

    public g7.b C(d.b bVar) {
        this.f53487q.reset();
        this.f53487q.postTranslate(bVar.g(), bVar.h());
        this.f53487q.postRotate(bVar.f(), bVar.g(), bVar.h());
        return this.f53487q;
    }

    public CropAdjustEdge D(float[] fArr) {
        CropAdjustEdge[] cropAdjustEdgeArr;
        g7.c stickerDestinationRect = getStickerDestinationRect();
        g7.b bVar = new g7.b();
        bVar.set(getStickerMatrix());
        bVar.postConcat(this.f53886g);
        bVar.a().mapPoints(fArr);
        float mapRadius = bVar.a().mapRadius(T * this.f14161d);
        CropAdjustEdge cropAdjustEdge = null;
        for (CropAdjustEdge cropAdjustEdge2 : CropAdjustEdge.EDGES_AND_SIDES) {
            float x10 = x(fArr, stickerDestinationRect.l(cropAdjustEdge2));
            if (x10 < mapRadius) {
                cropAdjustEdge = cropAdjustEdge2;
                mapRadius = x10;
            }
        }
        stickerDestinationRect.N();
        return cropAdjustEdge;
    }

    public void F() {
        this.B = false;
        this.C.f14624i = false;
        G();
    }

    protected void G() {
        if (this.f53495y.width() != 0 && !this.B) {
            this.B = true;
            if (!this.C.f14624i) {
                d.b bVar = this.E;
                g7.c I = g7.c.I();
                this.f14158a.H(this.f53886g, I);
                this.f53886g.a().i(I, true);
                float[] fArr = {I.centerX(), I.centerY()};
                this.f53886g.a().mapPoints(fArr);
                bVar.j(fArr[0], fArr[1], -this.f53886g.d(), (Math.min(I.width(), I.height()) * 0.5f) / this.f53886g.e());
                I.N();
            }
            u();
        }
    }

    @Override // v7.a, v7.b
    public boolean b(l7.c cVar) {
        float f10;
        float f11;
        CropAdjustEdge cropAdjustEdge;
        boolean z10;
        boolean z11 = false;
        if (this.C.isMoveMode() || cVar.f() == 2 || !this.C.q()) {
            return false;
        }
        d.b bVar = this.E;
        if (cVar.n()) {
            if (this.f53490t > 0.2d) {
                cropAdjustEdge = D(cVar.i().g(0));
            } else {
                cropAdjustEdge = null;
            }
            this.H = cropAdjustEdge;
            if (cropAdjustEdge != CropAdjustEdge.L && cropAdjustEdge != CropAdjustEdge.R && cropAdjustEdge != CropAdjustEdge.T && cropAdjustEdge != CropAdjustEdge.B) {
                z10 = false;
            } else {
                z10 = true;
            }
            this.I = z10;
            if (z10) {
                this.f53491u = bVar.g();
                this.f53492v = bVar.h();
                this.f53494x = bVar.f();
                this.J = bVar.i();
                this.K = bVar.c();
                this.A = false;
            } else {
                this.f53491u = bVar.g();
                this.f53492v = bVar.h();
                this.f53494x = bVar.f();
                this.f53493w = bVar.e();
                if (this.H != null) {
                    z11 = true;
                }
                this.A = z11;
            }
            if (this.A) {
                cVar.v(this.f53491u, this.f53492v);
            }
        } else {
            if (this.A) {
                cVar.v(this.f53491u, this.f53492v);
            }
            if (this.I) {
                c.a j10 = cVar.j();
                float[] fArr = {this.f53491u, this.f53492v};
                g7.b bVar2 = (g7.b) getStickerMatrix();
                bVar2.a().mapPoints(fArr);
                float[] fArr2 = {j10.f48336d, j10.f48337e};
                j10.c();
                CropAdjustEdge cropAdjustEdge2 = this.H;
                if (cropAdjustEdge2 == CropAdjustEdge.L) {
                    float f12 = this.J;
                    f10 = f12 - fArr2[0];
                    fArr[0] = fArr[0] + ((f12 - f10) / 2.0f);
                } else if (cropAdjustEdge2 == CropAdjustEdge.R) {
                    float f13 = this.J;
                    f10 = fArr2[0] + f13;
                    fArr[0] = fArr[0] - ((f13 - f10) / 2.0f);
                } else {
                    f10 = this.J;
                }
                if (cropAdjustEdge2 == CropAdjustEdge.T) {
                    float f14 = this.K;
                    f11 = f14 - fArr2[1];
                    fArr[1] = fArr[1] + ((f14 - f11) / 2.0f);
                } else if (cropAdjustEdge2 == CropAdjustEdge.B) {
                    float f15 = this.K;
                    f11 = fArr2[1] + f15;
                    fArr[1] = fArr[1] - ((f15 - f11) / 2.0f);
                } else {
                    f11 = this.K;
                }
                float d10 = (f10 * this.E.d()) / this.E.e();
                float d11 = (f11 * this.E.d()) / this.E.e();
                bVar2.mapPoints(fArr);
                d.b bVar3 = this.E;
                bVar3.k(fArr[0], fArr[1], bVar3.f(), this.E.e(), d10, d11);
            } else {
                c.a j11 = cVar.j();
                float f16 = this.f53491u + j11.f48336d;
                float f17 = this.f53492v + j11.f48337e;
                float f18 = this.f53493w * j11.f48338f;
                j11.c();
                Rect rect = this.f53887h;
                int i10 = rect.left;
                if (i10 > f16) {
                    this.f53491u += i10 - f16;
                    f16 = i10;
                }
                int i11 = rect.right;
                if (i11 < f16) {
                    this.f53491u += i11 - f16;
                    f16 = i11;
                }
                int i12 = rect.top;
                if (i12 > f17) {
                    this.f53492v += i12 - f17;
                    f17 = i12;
                }
                int i13 = rect.bottom;
                if (i13 < f17) {
                    this.f53492v += i13 - f17;
                    f17 = i13;
                }
                bVar.j(f16, f17, 0.0f, f18);
            }
        }
        u();
        return true;
    }

    @Override // v7.a, v7.b
    public boolean f(l7.c cVar) {
        return false;
    }

    protected void finalize() {
        l7.i.i("CopyPasteSurface" + System.identityHashCode(this));
        super.finalize();
    }

    public Matrix getStickerMatrix() {
        return C(this.E);
    }

    @Override // v7.b
    public boolean h() {
        return false;
    }

    @Override // com.cv.lufick.editor.docscannereditor.ext.internal.cmp.componentview.abstractview.b, com.cv.lufick.editor.docscannereditor.ext.internal.cmp.componentview.b
    public void i(Canvas canvas) {
        if (this.C.q() && this.f53490t > 0.0f) {
            g7.c B = B(this.E);
            this.f53488r.set(C(this.E));
            this.f53488r.postConcat(this.f53886g);
            y(canvas, B, this.f53488r);
            z(canvas, B, this.f53488r, CropAdjustEdge.T_L);
            z(canvas, B, this.f53488r, CropAdjustEdge.T_R);
            z(canvas, B, this.f53488r, CropAdjustEdge.B_R);
            z(canvas, B, this.f53488r, CropAdjustEdge.B_L);
            z(canvas, B, this.f53488r, CropAdjustEdge.T);
            z(canvas, B, this.f53488r, CropAdjustEdge.B);
            z(canvas, B, this.f53488r, CropAdjustEdge.R);
            z(canvas, B, this.f53488r, CropAdjustEdge.L);
            B.N();
        }
    }

    @Override // v7.a, v7.b
    public void setImageRect(Rect rect) {
        this.f53495y = rect;
        this.E = this.C.e(rect);
    }

    @Override // v7.a
    protected void t(x6.a aVar) {
        if (this.C.q() && !s() && this.G) {
            this.G = false;
            try {
                g7.c B = B(this.E);
                this.f53488r.set(C(this.E));
                this.f53488r.postConcat(this.f53886g);
                this.f53488r.mapRect(B);
                y6.b bVar = (y6.b) aVar;
                float min = Math.min(bVar.n(), Math.max(B.o(), 0.0f));
                float min2 = Math.min(bVar.n(), Math.max(B.p(), 0.0f));
                float min3 = Math.min(bVar.l(), Math.max(B.B(), 0.0f));
                float min4 = Math.min(bVar.l(), Math.max(B.j(), 0.0f));
                float f10 = min4 - min3;
                Bitmap A = A(y6.b.C((int) min, (int) Math.min(bVar.l(), Math.max(bVar.l() - min4, 0.0f)), (int) (min2 - min), (int) f10, bVar.n(), bVar.l()));
                File file = new File(w4.S(getContext()) + "/copy_texture" + System.currentTimeMillis() + ".jpg");
                w4.s1(A, file.getPath());
                this.F.a(file);
                A.recycle();
            } catch (Throwable th2) {
                o6.a.h(th2);
            }
        }
    }

    @Override // v7.a
    public void u() {
        super.u();
    }

    public void w(z7.g gVar) {
        this.F = gVar;
        this.G = true;
        u();
    }

    @Override // v7.a
    public void r() {
    }
}
