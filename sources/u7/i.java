package u7;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.opengl.GLES20;
import android.util.DisplayMetrics;
import android.view.View;
import com.cv.lufick.common.helper.w4;
import com.cv.lufick.editor.docscannereditor.ext.external.executor.platform.newscrt.scrt.GDLShapeScript;
import com.cv.lufick.editor.docscannereditor.ext.internal.cmp.cmpenum.staticenum.CropAdjustEdge;
import com.cv.lufick.editor.docscannereditor.ext.internal.cmp.cmpmodel.StickerModel;
import com.cv.lufick.editor.docscannereditor.ext.internal.cmp.imghandler.srchandler.ImgInputSrc;
import l7.c;
import org.opencv.android.LoaderCallbackInterface;
import t7.f;
import to.l;
import u6.m;
/* compiled from: StickerSurface.java */
/* loaded from: classes2.dex */
public class i extends v7.a {

    /* renamed from: a0  reason: collision with root package name */
    public static float[] f53505a0 = {0.06666667f, 0.06666667f, 0.06666667f, 1.0f};

    /* renamed from: b0  reason: collision with root package name */
    private static int f53506b0 = -1711276033;

    /* renamed from: c0  reason: collision with root package name */
    private static int f53507c0 = -1;

    /* renamed from: d0  reason: collision with root package name */
    private static float f53508d0 = 2.0f;

    /* renamed from: e0  reason: collision with root package name */
    private static float f53509e0 = 2.0f;

    /* renamed from: f0  reason: collision with root package name */
    private static float f53510f0 = 14.0f;

    /* renamed from: g0  reason: collision with root package name */
    private static float f53511g0 = 14.0f;

    /* renamed from: h0  reason: collision with root package name */
    private static float f53512h0 = 16.0f;

    /* renamed from: i0  reason: collision with root package name */
    private static float f53513i0 = 16.0f;
    private int A;
    private int B;
    private long C;
    private long D;
    private long E;
    private Rect F;
    private Rect G;
    private DisplayMetrics H;
    private boolean I;
    private boolean J;
    private boolean K;
    private t7.f L;
    private Paint M;
    private Path N;
    private f.b O;
    private c7.a P;
    private y6.c Q;
    private c7.d R;
    private GDLShapeScript S;
    boolean T;
    private s7.b U;
    float[] V;
    float[] W;

    /* renamed from: q  reason: collision with root package name */
    private final g7.b f53514q;

    /* renamed from: r  reason: collision with root package name */
    private final g7.b f53515r;

    /* renamed from: s  reason: collision with root package name */
    private int f53516s;

    /* renamed from: t  reason: collision with root package name */
    private Paint f53517t;

    /* renamed from: u  reason: collision with root package name */
    private float f53518u;

    /* renamed from: v  reason: collision with root package name */
    private float f53519v;

    /* renamed from: w  reason: collision with root package name */
    private float f53520w;

    /* renamed from: x  reason: collision with root package name */
    private float f53521x;

    /* renamed from: y  reason: collision with root package name */
    private float f53522y;

    /* renamed from: z  reason: collision with root package name */
    private float f53523z;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: StickerSurface.java */
    /* loaded from: classes2.dex */
    public class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            i.this.L();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: StickerSurface.java */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class b {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f53525a;

        static {
            int[] iArr = new int[CropAdjustEdge.values().length];
            f53525a = iArr;
            try {
                iArr[CropAdjustEdge.T_L.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f53525a[CropAdjustEdge.T_R.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f53525a[CropAdjustEdge.B_R.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f53525a[CropAdjustEdge.B_L.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public i(Context context, t7.f fVar) {
        super(context);
        this.T = true;
        this.V = new float[8];
        this.W = new float[]{0.0f, 0.0f, 0.0f, 1.0f, 1.0f, 0.0f, 1.0f, 1.0f};
        F();
        this.f53514q = new g7.b();
        this.f53515r = new g7.b();
        this.f53516s = l7.i.c("StickerRenderer" + System.identityHashCode(this));
        this.f53518u = 1.0f;
        this.f53519v = 1.0f;
        this.f53520w = 0.0f;
        this.f53521x = 0.0f;
        this.f53522y = 1.0f;
        this.f53523z = 0.0f;
        this.C = -1L;
        this.D = -1L;
        this.E = Long.MAX_VALUE;
        this.F = new Rect();
        this.G = new Rect();
        this.I = false;
        this.J = false;
        this.K = false;
        this.M = new Paint();
        this.N = new Path();
        this.L = fVar;
        setWillDrawUi(true);
        E();
        this.U = new s7.b();
    }

    private void E() {
        this.H = getResources().getDisplayMetrics();
        Paint paint = new Paint();
        this.f53517t = paint;
        paint.setAlpha(LoaderCallbackInterface.INIT_FAILED);
        this.f53517t.setFilterBitmap(true);
        this.f53517t.setAntiAlias(true);
        DisplayMetrics displayMetrics = this.H;
        this.A = displayMetrics.widthPixels;
        this.B = displayMetrics.heightPixels;
        post(new a());
        u();
    }

    private void F() {
        f53507c0 = w4.P();
        f53510f0 = 18.0f;
        f53511g0 = 18.0f;
        f53512h0 = 18.0f;
        f53513i0 = 18.0f;
        f53509e0 = 3.0f;
        f53506b0 = w4.q0();
        f53508d0 = 5.0f;
    }

    private void H() {
        f7.a m10 = ((StickerModel) this.L.u0()).f().m();
        I(m10.f42536a, m10.f42537b, true);
    }

    private void I(int i10, int i11, boolean z10) {
        int min;
        try {
            this.I = true;
            ImgInputSrc f10 = ((StickerModel) this.L.u0()).f();
            int i12 = 1000;
            if (f10.o()) {
                min = 1000;
            } else {
                i12 = Math.min(i10, 1000);
                min = Math.min(i11, 1000);
            }
            Bitmap h10 = f10.h(i12, min);
            if (z10) {
                M(h10.getWidth(), h10.getHeight());
            }
            Bitmap N = N(h10);
            if (this.L.j() != 0.0f) {
                N = z7.f.h(N, this.L.j());
            }
            this.Q.A(N);
            N.recycle();
            L();
            u();
        } finally {
            try {
            } finally {
            }
        }
    }

    private void M(int i10, int i11) {
        this.G.set(0, 0, i10, i11);
        this.L.I(i10 / i11);
        u();
    }

    private g7.c getStickerDestinationRect() {
        return B(this.O);
    }

    private float w(float[] fArr, float[] fArr2) {
        float f10 = fArr[0] - fArr2[0];
        float f11 = fArr[1] - fArr2[1];
        return (float) Math.sqrt((f10 * f10) + (f11 * f11));
    }

    private void x(Canvas canvas, RectF rectF, g7.b bVar) {
        this.f53517t.setColor(f53506b0);
        this.f53517t.setStyle(Paint.Style.STROKE);
        this.f53517t.setStrokeWidth(this.f14161d * f53509e0);
        float e10 = bVar.e();
        float f10 = this.f14161d;
        float f11 = (f53512h0 * f10) / e10;
        float f12 = (f10 * f53513i0) / e10;
        float f13 = rectF.left;
        float f14 = rectF.top;
        float f15 = rectF.right;
        float f16 = rectF.bottom;
        float[] fArr = {f13 + f11, f14, f15 - f11, f14, f13, f14 + f12, f13, f16 - f12, f15, f14 + f12, f15, f16 - f12, f13 + f11, f16, f15 - f11, f16};
        bVar.mapPoints(fArr);
        this.f53517t.setAlpha(Math.round(this.f53518u * Color.alpha(-1711276033)));
        canvas.drawLines(fArr, this.f53517t);
    }

    private void y(Canvas canvas, g7.c cVar, g7.b bVar, CropAdjustEdge cropAdjustEdge) {
        this.f53517t.setColor(f53507c0);
        this.f53517t.setStyle(Paint.Style.STROKE);
        this.f53517t.setStrokeWidth(this.f14161d * f53508d0);
        float e10 = bVar.e();
        this.N.reset();
        int i10 = b.f53525a[cropAdjustEdge.ordinal()];
        if (i10 != 1) {
            if (i10 != 2) {
                if (i10 != 3) {
                    if (i10 == 4) {
                        this.N.moveTo(0.0f, (this.f14161d * (-f53511g0)) / e10);
                        this.N.lineTo(0.0f, 0.0f);
                        this.N.lineTo((this.f14161d * f53510f0) / e10, 0.0f);
                    } else {
                        throw new RuntimeException("EDGE unknown");
                    }
                } else {
                    this.N.moveTo(0.0f, (this.f14161d * (-f53511g0)) / e10);
                    this.N.lineTo(0.0f, 0.0f);
                    this.N.lineTo((this.f14161d * (-f53510f0)) / e10, 0.0f);
                }
            } else {
                this.N.moveTo(0.0f, (this.f14161d * f53511g0) / e10);
                this.N.lineTo(0.0f, 0.0f);
                this.N.lineTo((this.f14161d * (-f53510f0)) / e10, 0.0f);
            }
        } else {
            this.N.moveTo(0.0f, (this.f14161d * f53511g0) / e10);
            this.N.lineTo(0.0f, 0.0f);
            this.N.lineTo((this.f14161d * f53510f0) / e10, 0.0f);
        }
        float[] l10 = cVar.l(cropAdjustEdge);
        this.N.offset(l10[0], l10[1]);
        this.N.transform(bVar);
        this.f53517t.setAlpha(Math.round(this.f53518u * Color.alpha(-1)));
        canvas.drawPath(this.N, this.f53517t);
    }

    public boolean A() {
        this.f53515r.set(C(this.O));
        this.f53515r.postConcat(this.f53885f);
        B(this.O).m(this.V);
        this.f53515r.mapPoints(this.V);
        c7.d.m(this.V, this.f53887h.width(), this.f53887h.height());
        this.R.p(this.V, this.W);
        this.S.o();
        this.R.j(this.S);
        this.S.q(this.Q);
        GLES20.glDrawArrays(5, 0, 4);
        this.R.i();
        return true;
    }

    public g7.c B(f.b bVar) {
        g7.c g10 = g7.c.g(this.G.width(), this.G.height(), bVar.a(), bVar.a());
        g10.offset(-g10.centerX(), -g10.centerY());
        return g10;
    }

    public synchronized g7.b C(f.b bVar) {
        this.f53514q.reset();
        this.f53514q.postTranslate(bVar.c(), bVar.d());
        if (bVar.e()) {
            this.f53514q.postScale(-1.0f, 1.0f, bVar.c(), bVar.d());
        }
        this.f53514q.postRotate(bVar.b(), bVar.c(), bVar.d());
        return this.f53514q;
    }

    public CropAdjustEdge D(float[] fArr) {
        CropAdjustEdge[] cropAdjustEdgeArr;
        g7.c stickerDestinationRect = getStickerDestinationRect();
        stickerDestinationRect.a(this.f53886g.a().mapRadius(this.H.density * 10.0f));
        g7.b bVar = new g7.b();
        bVar.set(getStickerMatrix());
        bVar.postConcat(this.f53886g);
        bVar.a().mapPoints(fArr);
        float mapRadius = bVar.a().mapRadius(this.f14161d * 20.0f);
        CropAdjustEdge cropAdjustEdge = null;
        for (CropAdjustEdge cropAdjustEdge2 : CropAdjustEdge.EDGES) {
            float w10 = w(fArr, stickerDestinationRect.l(cropAdjustEdge2));
            if (w10 < mapRadius) {
                cropAdjustEdge = cropAdjustEdge2;
                mapRadius = w10;
            }
        }
        stickerDestinationRect.N();
        return cropAdjustEdge;
    }

    protected boolean G(l7.c cVar) {
        g7.c stickerDestinationRect = getStickerDestinationRect();
        stickerDestinationRect.a(this.f53886g.a().mapRadius(this.H.density * 10.0f));
        Matrix matrix = new Matrix();
        getStickerMatrix().invert(matrix);
        float[] g10 = cVar.g(0);
        matrix.mapPoints(g10);
        boolean contains = stickerDestinationRect.contains(g10[0], g10[1]);
        stickerDestinationRect.N();
        return contains;
    }

    protected void J() {
        if (this.T && !this.I && this.F.width() > 0 && this.F.height() > 0) {
            H();
        }
    }

    public void K() {
        this.C = -1L;
        this.T = true;
        u();
    }

    protected void L() {
        if (this.F.width() != 0 && !this.K) {
            this.K = true;
            if (!this.L.z()) {
                f.b bVar = this.O;
                g7.c I = g7.c.I();
                this.f14158a.H(this.f53886g, I);
                this.f53886g.a().i(I, true);
                float[] fArr = {I.centerX(), I.centerY()};
                this.f53886g.a().mapPoints(fArr);
                bVar.f(fArr[0], fArr[1], -this.f53886g.d(), (Math.min(I.width(), I.height()) * 0.5f) / this.f53886g.e());
                I.N();
                if (((com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.e) getStateHandler().g(com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.e.class)).D()) {
                    this.L.t();
                }
            }
            u();
        }
    }

    public Bitmap N(Bitmap bitmap) {
        Bitmap createBitmap = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        paint.setFilterBitmap(true);
        paint.setAlpha(this.L.l());
        int i10 = this.L.i();
        if (i10 != 0) {
            paint.setColorFilter(new PorterDuffColorFilter(i10, PorterDuff.Mode.SRC_IN));
        }
        canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint);
        bitmap.recycle();
        return createBitmap;
    }

    @Override // v7.a, v7.b
    public boolean b(l7.c cVar) {
        CropAdjustEdge cropAdjustEdge;
        boolean z10 = false;
        if (!this.L.q() || cVar.f() == 2) {
            return false;
        }
        f.b bVar = this.O;
        if (cVar.n()) {
            this.f53520w = bVar.c();
            this.f53521x = bVar.d();
            this.f53523z = bVar.b();
            this.f53522y = bVar.a();
            if (this.f53518u > 0.2d) {
                cropAdjustEdge = D(cVar.i().g(0));
            } else {
                cropAdjustEdge = null;
            }
            if (cropAdjustEdge != null) {
                z10 = true;
            }
            this.J = z10;
            if (z10) {
                cVar.v(this.f53520w, this.f53521x);
            }
        } else {
            if (this.J) {
                cVar.v(this.f53520w, this.f53521x);
            }
            c.a j10 = cVar.j();
            float f10 = this.f53520w + j10.f48336d;
            float f11 = this.f53521x + j10.f48337e;
            float f12 = this.f53523z + j10.f48335c;
            float f13 = this.f53522y * j10.f48338f;
            j10.c();
            Rect rect = this.f53887h;
            int i10 = rect.left;
            if (i10 > f10) {
                this.f53520w += i10 - f10;
                f10 = i10;
            }
            int i11 = rect.right;
            if (i11 < f10) {
                this.f53520w += i11 - f10;
                f10 = i11;
            }
            int i12 = rect.top;
            if (i12 > f11) {
                this.f53521x += i12 - f11;
                f11 = i12;
            }
            int i13 = rect.bottom;
            if (i13 < f11) {
                this.f53521x += i13 - f11;
                f11 = i13;
            }
            bVar.f(f10, f11, f12, f13);
        }
        u();
        return true;
    }

    @Override // v7.a, v7.b
    public boolean f(l7.c cVar) {
        return G(cVar);
    }

    protected void finalize() {
        y6.c cVar = this.Q;
        if (cVar != null) {
            cVar.d();
        }
        l7.i.i("StickerRenderer" + System.identityHashCode(this));
        super.finalize();
    }

    public Matrix getStickerMatrix() {
        return C(this.O);
    }

    @Override // v7.b
    public boolean h() {
        return false;
    }

    @Override // com.cv.lufick.editor.docscannereditor.ext.internal.cmp.componentview.abstractview.b, com.cv.lufick.editor.docscannereditor.ext.internal.cmp.componentview.b
    public void i(Canvas canvas) {
        if (this.L.q() && this.f53518u > 0.0f) {
            g7.c B = B(this.O);
            B.a(this.f53886g.a().mapRadius(this.H.density * 10.0f));
            B.f0(((this.f14161d * 14.0f) * 2.1f) / this.f53886g.e());
            this.f53515r.set(C(this.O));
            this.f53515r.postConcat(this.f53886g);
            x(canvas, B, this.f53515r);
            y(canvas, B, this.f53515r, CropAdjustEdge.T_L);
            y(canvas, B, this.f53515r, CropAdjustEdge.T_R);
            y(canvas, B, this.f53515r, CropAdjustEdge.B_R);
            y(canvas, B, this.f53515r, CropAdjustEdge.B_L);
            B.N();
        }
    }

    @Override // android.view.View
    public boolean isEnabled() {
        View view = (View) getParent();
        if (view != null && view.isEnabled() && super.isEnabled()) {
            return true;
        }
        return false;
    }

    @l(sticky = true)
    public void onMassageEvent(m.a aVar) {
        u();
    }

    @Override // v7.a
    public void r() {
        this.P = new c7.a();
        y6.c cVar = new y6.c();
        this.Q = cVar;
        cVar.t(9729, 33071);
        this.S = new GDLShapeScript();
        this.R = new c7.d(false);
    }

    @Override // v7.a, v7.b
    public void setImageRect(Rect rect) {
        this.F = rect;
        this.O = this.L.g(rect);
    }

    @Override // v7.a
    protected void t(x6.a aVar) {
        z7.d.I1(this.L.h());
        J();
        if (s()) {
            z();
        } else {
            A();
        }
        z7.d.J1(this.L.h());
    }

    @Override // v7.a
    public void u() {
        super.u();
    }

    public boolean z() {
        com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler.b stateHandler = getStateHandler();
        com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.e eVar = (com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.e) stateHandler.e(com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.e.class);
        com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.l lVar = (com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.l) stateHandler.e(com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.l.class);
        Rect b10 = this.U.b(lVar);
        Rect a10 = this.U.a(lVar, eVar);
        g7.b c10 = this.U.c(eVar, b10);
        Matrix matrix = new Matrix();
        c10.a().invert(matrix);
        matrix.postTranslate(-a10.left, -a10.top);
        f.b g10 = this.L.g(b10);
        g7.b bVar = new g7.b(C(g10));
        bVar.postConcat(matrix);
        B(g10).m(this.V);
        bVar.mapPoints(this.V);
        c7.d.m(this.V, a10.width(), a10.height());
        this.R.p(this.V, this.W);
        this.S.o();
        this.R.j(this.S);
        this.S.q(this.Q);
        GLES20.glDrawArrays(5, 0, 4);
        this.R.i();
        return true;
    }
}
