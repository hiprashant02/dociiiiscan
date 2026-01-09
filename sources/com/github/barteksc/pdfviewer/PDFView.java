package com.github.barteksc.pdfviewer;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PaintFlagsDrawFilter;
import android.graphics.PointF;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.AsyncTask;
import android.os.HandlerThread;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.Display;
import android.view.View;
import android.view.WindowManager;
import android.widget.RelativeLayout;
import com.github.barteksc.pdfviewer.exception.PageRenderingException;
import com.github.barteksc.pdfviewer.util.FitPolicy;
import com.github.barteksc.pdfviewer.util.SnapEdge;
import com.shockwave.pdfium.PdfDocument;
import com.shockwave.pdfium.PdfiumCore;
import com.shockwave.pdfium.util.Size;
import com.shockwave.pdfium.util.SizeF;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import org.opencv.android.LoaderCallbackInterface;
import s9.j;
/* loaded from: classes2.dex */
public class PDFView extends RelativeLayout {
    private static final String B0 = "PDFView";
    c A;
    int A0;
    public final HashMap<Integer, t9.c> B;
    boolean C;
    public PDocSelection D;
    private ScrollDir E;
    com.github.barteksc.pdfviewer.c F;
    private com.github.barteksc.pdfviewer.a G;
    public e H;
    h I;
    public int J;
    private float K;
    private float L;
    private float M;
    private boolean N;
    private State O;
    private d P;
    private HandlerThread Q;
    i R;
    private g S;
    s9.a T;
    private Paint U;
    private Paint V;
    private FitPolicy W;

    /* renamed from: a  reason: collision with root package name */
    PointF f16130a;

    /* renamed from: a0  reason: collision with root package name */
    private boolean f16131a0;

    /* renamed from: b  reason: collision with root package name */
    final float[] f16132b;

    /* renamed from: b0  reason: collision with root package name */
    private int f16133b0;

    /* renamed from: c  reason: collision with root package name */
    final float[] f16134c;

    /* renamed from: c0  reason: collision with root package name */
    private boolean f16135c0;

    /* renamed from: d  reason: collision with root package name */
    private f f16136d;

    /* renamed from: d0  reason: collision with root package name */
    private boolean f16137d0;

    /* renamed from: e  reason: collision with root package name */
    float f16138e;

    /* renamed from: e0  reason: collision with root package name */
    private boolean f16139e0;

    /* renamed from: f  reason: collision with root package name */
    float f16140f;

    /* renamed from: f0  reason: collision with root package name */
    private boolean f16141f0;

    /* renamed from: g  reason: collision with root package name */
    final RectF f16142g;

    /* renamed from: g0  reason: collision with root package name */
    private boolean f16143g0;

    /* renamed from: h  reason: collision with root package name */
    final RectF f16144h;

    /* renamed from: h0  reason: collision with root package name */
    public PdfiumCore f16145h0;

    /* renamed from: i  reason: collision with root package name */
    boolean f16146i;

    /* renamed from: i0  reason: collision with root package name */
    public u9.a f16147i0;

    /* renamed from: j  reason: collision with root package name */
    public boolean f16148j;

    /* renamed from: j0  reason: collision with root package name */
    private boolean f16149j0;

    /* renamed from: k  reason: collision with root package name */
    public boolean f16150k;

    /* renamed from: k0  reason: collision with root package name */
    private boolean f16151k0;

    /* renamed from: l  reason: collision with root package name */
    int f16152l;

    /* renamed from: l0  reason: collision with root package name */
    private boolean f16153l0;

    /* renamed from: m  reason: collision with root package name */
    int f16154m;

    /* renamed from: m0  reason: collision with root package name */
    private boolean f16155m0;

    /* renamed from: n  reason: collision with root package name */
    int f16156n;

    /* renamed from: n0  reason: collision with root package name */
    private boolean f16157n0;

    /* renamed from: o  reason: collision with root package name */
    int f16158o;

    /* renamed from: o0  reason: collision with root package name */
    private PaintFlagsDrawFilter f16159o0;

    /* renamed from: p  reason: collision with root package name */
    final Matrix f16160p;

    /* renamed from: p0  reason: collision with root package name */
    public View f16161p0;

    /* renamed from: q  reason: collision with root package name */
    Drawable f16162q;

    /* renamed from: q0  reason: collision with root package name */
    private int f16163q0;

    /* renamed from: r  reason: collision with root package name */
    Drawable f16164r;

    /* renamed from: r0  reason: collision with root package name */
    public Resources f16165r0;

    /* renamed from: s  reason: collision with root package name */
    private float f16166s;

    /* renamed from: s0  reason: collision with root package name */
    private int f16167s0;

    /* renamed from: t  reason: collision with root package name */
    private float f16168t;

    /* renamed from: t0  reason: collision with root package name */
    private int f16169t0;

    /* renamed from: u  reason: collision with root package name */
    private float f16170u;

    /* renamed from: u0  reason: collision with root package name */
    private boolean f16171u0;

    /* renamed from: v  reason: collision with root package name */
    private float f16172v;

    /* renamed from: v0  reason: collision with root package name */
    private boolean f16173v0;

    /* renamed from: w  reason: collision with root package name */
    public DisplayMetrics f16174w;

    /* renamed from: w0  reason: collision with root package name */
    private boolean f16175w0;

    /* renamed from: x  reason: collision with root package name */
    private double f16176x;

    /* renamed from: x0  reason: collision with root package name */
    private List<Integer> f16177x0;

    /* renamed from: y  reason: collision with root package name */
    private double f16178y;

    /* renamed from: y0  reason: collision with root package name */
    private boolean f16179y0;

    /* renamed from: z  reason: collision with root package name */
    float f16180z;

    /* renamed from: z0  reason: collision with root package name */
    private b f16181z0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public enum ScrollDir {
        NONE,
        START,
        END
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public enum State {
        DEFAULT,
        LOADED,
        SHOWN,
        ERROR
    }

    /* loaded from: classes2.dex */
    public class b {

        /* renamed from: a  reason: collision with root package name */
        private final v9.a f16182a;

        /* renamed from: b  reason: collision with root package name */
        private int[] f16183b;

        /* renamed from: c  reason: collision with root package name */
        private boolean f16184c;

        /* renamed from: d  reason: collision with root package name */
        private boolean f16185d;

        /* renamed from: e  reason: collision with root package name */
        private s9.b f16186e;

        /* renamed from: f  reason: collision with root package name */
        private s9.b f16187f;

        /* renamed from: g  reason: collision with root package name */
        private s9.d f16188g;

        /* renamed from: h  reason: collision with root package name */
        private j f16189h;

        /* renamed from: i  reason: collision with root package name */
        private r9.b f16190i;

        /* renamed from: j  reason: collision with root package name */
        private int f16191j;

        /* renamed from: k  reason: collision with root package name */
        private boolean f16192k;

        /* renamed from: l  reason: collision with root package name */
        private boolean f16193l;

        /* renamed from: m  reason: collision with root package name */
        private String f16194m;

        /* renamed from: n  reason: collision with root package name */
        public u9.a f16195n;

        /* renamed from: o  reason: collision with root package name */
        private boolean f16196o;

        /* renamed from: p  reason: collision with root package name */
        private int f16197p;

        /* renamed from: q  reason: collision with root package name */
        private int f16198q;

        /* renamed from: r  reason: collision with root package name */
        private int f16199r;

        /* renamed from: s  reason: collision with root package name */
        private boolean f16200s;

        /* renamed from: t  reason: collision with root package name */
        private FitPolicy f16201t;

        /* renamed from: u  reason: collision with root package name */
        private boolean f16202u;

        /* renamed from: v  reason: collision with root package name */
        private boolean f16203v;

        /* renamed from: w  reason: collision with root package name */
        private boolean f16204w;

        /* renamed from: x  reason: collision with root package name */
        private boolean f16205x;

        /* renamed from: y  reason: collision with root package name */
        private View f16206y;

        public b a(int i10) {
            this.f16191j = i10;
            return this;
        }

        public b b(boolean z10) {
            this.f16193l = z10;
            return this;
        }

        public void c() {
            if (!PDFView.this.f16179y0) {
                PDFView.this.f16181z0 = this;
                return;
            }
            PDFView.this.i0();
            PDFView.this.T.p(this.f16188g);
            PDFView.this.T.o(null);
            PDFView.this.T.m(this.f16186e);
            PDFView.this.T.n(this.f16187f);
            PDFView.this.T.r(null);
            PDFView.this.T.t(null);
            PDFView.this.T.u(null);
            PDFView.this.T.v(this.f16189h);
            PDFView.this.T.q(null);
            PDFView.this.T.s(null);
            PDFView.this.T.l(this.f16190i);
            PDFView.this.setSwipeEnabled(this.f16184c);
            PDFView.this.setNightMode(this.f16205x);
            PDFView.this.w(this.f16185d);
            PDFView.this.setDefaultPage(this.f16191j);
            PDFView.this.setSwipeVertical(!this.f16192k);
            PDFView.this.u(this.f16193l);
            PDFView.this.v(this.f16196o);
            PDFView.this.setSpacing(this.f16197p);
            PDFView.this.setSpacingTop(this.f16198q);
            PDFView.this.setSpacingBottom(this.f16199r);
            PDFView pDFView = PDFView.this;
            if (!pDFView.C) {
                pDFView.setScrollHandle(this.f16195n);
            }
            PDFView.this.setAutoSpacing(this.f16200s);
            PDFView.this.setPageFitPolicy(this.f16201t);
            PDFView.this.setFitEachPage(this.f16202u);
            PDFView.this.setPageSnap(this.f16204w);
            PDFView.this.setPageFling(this.f16203v);
            PDFView.this.setOnScrollHideView(this.f16206y);
            int[] iArr = this.f16183b;
            if (iArr != null) {
                PDFView.this.V(this.f16182a, this.f16194m, iArr);
            } else {
                PDFView.this.U(this.f16182a, this.f16194m);
            }
        }

        public b d(s9.b bVar) {
            this.f16186e = bVar;
            return this;
        }

        public b e(s9.d dVar) {
            this.f16188g = dVar;
            return this;
        }

        public b f(j jVar) {
            this.f16189h = jVar;
            return this;
        }

        public b g(u9.a aVar) {
            this.f16195n = aVar;
            return this;
        }

        public b h(int i10) {
            this.f16197p = i10;
            return this;
        }

        private b(v9.a aVar) {
            this.f16183b = null;
            this.f16184c = true;
            this.f16185d = true;
            this.f16190i = new r9.a(PDFView.this);
            this.f16191j = 0;
            this.f16192k = false;
            this.f16193l = false;
            this.f16194m = null;
            this.f16195n = null;
            this.f16196o = true;
            this.f16197p = 0;
            this.f16198q = 0;
            this.f16199r = 0;
            this.f16200s = false;
            this.f16201t = FitPolicy.WIDTH;
            this.f16202u = false;
            this.f16203v = false;
            this.f16204w = false;
            this.f16205x = false;
            this.f16206y = null;
            this.f16182a = aVar;
        }
    }

    /* loaded from: classes2.dex */
    public interface c {
        void a(boolean z10);
    }

    public PDFView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f16130a = new PointF();
        this.f16132b = new float[8];
        this.f16134c = new float[8];
        this.f16142g = new RectF();
        this.f16144h = new RectF();
        this.f16152l = -1;
        this.f16160p = new Matrix();
        this.f16166s = 1.0f;
        this.f16168t = 1.75f;
        this.f16170u = 3.0f;
        this.f16176x = 1.0d;
        this.f16178y = 0.0d;
        this.f16180z = 1.0f;
        this.B = new HashMap<>();
        this.C = false;
        this.E = ScrollDir.NONE;
        this.K = 0.0f;
        this.L = 0.0f;
        this.M = 1.0f;
        this.N = true;
        this.O = State.DEFAULT;
        this.T = new s9.a();
        this.W = FitPolicy.WIDTH;
        this.f16131a0 = false;
        this.f16133b0 = 0;
        this.f16135c0 = true;
        this.f16137d0 = true;
        this.f16139e0 = true;
        this.f16141f0 = false;
        this.f16143g0 = true;
        this.f16149j0 = false;
        this.f16151k0 = false;
        this.f16153l0 = false;
        this.f16155m0 = false;
        this.f16157n0 = true;
        this.f16159o0 = new PaintFlagsDrawFilter(0, 3);
        this.f16161p0 = null;
        this.f16163q0 = 0;
        this.f16167s0 = 0;
        this.f16169t0 = 0;
        this.f16171u0 = true;
        this.f16173v0 = false;
        this.f16175w0 = true;
        this.f16177x0 = new ArrayList(10);
        this.f16179y0 = false;
        this.A0 = 0;
        this.Q = new HandlerThread("PDF renderer");
        if (isInEditMode()) {
            return;
        }
        this.F = new com.github.barteksc.pdfviewer.c();
        this.G = new com.github.barteksc.pdfviewer.a(this);
        this.H = new e(this, this.G);
        this.S = new g(this);
        this.U = new Paint();
        Paint paint = new Paint();
        this.V = paint;
        paint.setStyle(Paint.Style.STROKE);
        this.f16145h0 = new PdfiumCore(context);
        Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
        Resources resources = getResources();
        this.f16165r0 = resources;
        DisplayMetrics displayMetrics = resources.getDisplayMetrics();
        this.f16174w = displayMetrics;
        defaultDisplay.getMetrics(displayMetrics);
        G();
        setWillNotDraw(false);
    }

    private void F(ArrayList<t9.d> arrayList, int i10, int i11, int i12) {
        int countRects;
        long longValue = this.I.f16302a.mNativeTextPtr.get(Integer.valueOf(i12)).longValue();
        long longValue2 = this.I.f16302a.mNativePagesPtr.get(Integer.valueOf(i12)).longValue();
        SizeF n10 = this.I.n(i12);
        if (i10 >= 0 && i11 > 0 && (countRects = this.f16145h0.countRects(longValue, i10, i11)) > 0) {
            RectF[] rectFArr = new RectF[countRects];
            int i13 = 0;
            while (i13 < countRects) {
                RectF rectF = new RectF();
                int i14 = i13;
                RectF[] rectFArr2 = rectFArr;
                this.f16145h0.getRect(longValue2, 0, 0, (int) n10.getWidth(), (int) n10.getHeight(), longValue, rectF, i14);
                rectFArr2[i14] = rectF;
                i13 = i14 + 1;
                rectFArr = rectFArr2;
                countRects = countRects;
                longValue = longValue;
            }
            arrayList.add(new t9.d(i10, i11, (RectF[]) Arrays.asList(rectFArr).toArray(new RectF[0])));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void U(v9.a aVar, String str) {
        V(aVar, str, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void V(v9.a aVar, String str, int[] iArr) {
        if (this.N) {
            this.N = false;
            d dVar = new d(aVar, str, iArr, this, this.f16145h0);
            this.P = dVar;
            dVar.executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new Void[0]);
            return;
        }
        throw new IllegalStateException("Don't call load on a PDF View without recycling it first.");
    }

    private void s(Canvas canvas, t9.b bVar) {
        float m10;
        float B02;
        int i10;
        RectF c10 = bVar.c();
        Bitmap d10 = bVar.d();
        if (d10.isRecycled()) {
            return;
        }
        SizeF n10 = this.I.n(bVar.b());
        if (this.f16135c0) {
            B02 = this.I.m(bVar.b(), this.M);
            m10 = B0(this.I.h() - n10.getWidth()) / 2.0f;
        } else {
            m10 = this.I.m(bVar.b(), this.M);
            B02 = B0(this.I.f() - n10.getHeight()) / 2.0f;
        }
        canvas.translate(m10, B02);
        Rect rect = new Rect(0, 0, d10.getWidth(), d10.getHeight());
        float B03 = B0(c10.left * n10.getWidth());
        float B04 = B0(c10.top * n10.getHeight());
        RectF rectF = new RectF((int) B03, (int) B04, (int) (B03 + B0(c10.width() * n10.getWidth())), (int) (B04 + B0(c10.height() * n10.getHeight())));
        float f10 = this.K + m10;
        float f11 = this.L + B02;
        if (rectF.left + f10 < getWidth() && f10 + rectF.right > 0.0f && rectF.top + f11 < getHeight() && f11 + rectF.bottom > 0.0f) {
            canvas.drawBitmap(d10, rect, rectF, this.U);
            if (w9.a.f54163a) {
                Paint paint = this.V;
                if (bVar.b() % 2 == 0) {
                    i10 = -65536;
                } else {
                    i10 = -16776961;
                }
                paint.setColor(i10);
                canvas.drawRect(rectF, this.V);
            }
            canvas.translate(-m10, -B02);
            return;
        }
        canvas.translate(-m10, -B02);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setAutoSpacing(boolean z10) {
        this.f16173v0 = z10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setDefaultPage(int i10) {
        this.f16133b0 = i10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setFitEachPage(boolean z10) {
        this.f16131a0 = z10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setOnScrollHideView(View view) {
        this.f16161p0 = view;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setPageFitPolicy(FitPolicy fitPolicy) {
        this.W = fitPolicy;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setScrollHandle(u9.a aVar) {
        this.f16147i0 = aVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setSpacing(int i10) {
        this.f16163q0 = w9.d.a(getContext(), i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setSpacingBottom(int i10) {
        this.f16169t0 = w9.d.a(getContext(), i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setSpacingTop(int i10) {
        this.f16167s0 = w9.d.a(getContext(), i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setSwipeVertical(boolean z10) {
        this.f16135c0 = z10;
    }

    private void t(Canvas canvas, int i10, s9.b bVar) {
        float f10;
        if (bVar != null) {
            float f11 = 0.0f;
            if (this.f16135c0) {
                f10 = this.I.m(i10, this.M);
            } else {
                f11 = this.I.m(i10, this.M);
                f10 = 0.0f;
            }
            canvas.translate(f11, f10);
            SizeF n10 = this.I.n(i10);
            bVar.a(canvas, B0(n10.getWidth()), B0(n10.getHeight()), i10);
            canvas.translate(-f11, -f10);
        }
    }

    private float x0(float f10) {
        return f10 * getZoom();
    }

    private float y0(float f10) {
        return f10 * getZoom();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public SnapEdge A(int i10) {
        float f10;
        int width;
        if (this.f16143g0 && i10 >= 0) {
            if (this.f16135c0) {
                f10 = this.L;
            } else {
                f10 = this.K;
            }
            float f11 = -this.I.m(i10, this.M);
            if (this.f16135c0) {
                width = getHeight();
            } else {
                width = getWidth();
            }
            float k10 = this.I.k(i10, this.M);
            float f12 = width;
            if (f12 >= k10) {
                return SnapEdge.CENTER;
            }
            if (f10 >= f11) {
                return SnapEdge.START;
            }
            if (f11 - k10 > f10 - f12) {
                return SnapEdge.END;
            }
            return SnapEdge.NONE;
        }
        return SnapEdge.NONE;
    }

    public void A0() {
        this.G.m();
    }

    public b B(File file) {
        return new b(new v9.b(file));
    }

    public float B0(float f10) {
        return f10 * this.M;
    }

    public void C(t9.c cVar) {
        int i10 = cVar.f52945b;
        if (i10 == -1) {
            i10 = this.J;
        }
        long n10 = this.H.n(i10);
        if (cVar.f52947d == null && n10 != -1) {
            ArrayList<t9.d> arrayList = new ArrayList<>();
            cVar.f52947d = arrayList;
            long b10 = this.f16136d.b();
            if (b10 != 0) {
                PdfiumCore pdfiumCore = this.f16145h0;
                Objects.requireNonNull(this.f16136d);
                long findTextPageStart = pdfiumCore.findTextPageStart(n10, b10, 0, cVar.f52946c);
                if (findTextPageStart != 0) {
                    while (this.f16145h0.findTextPageNext(findTextPageStart)) {
                        F(arrayList, this.f16145h0.getFindIdx(findTextPageStart), this.f16145h0.getFindLength(findTextPageStart), i10);
                    }
                    this.f16145h0.findTextPageEnd(findTextPageStart);
                }
            }
        }
    }

    public void C0(boolean z10) {
        this.f16151k0 = z10;
    }

    public void D(RectF rectF, int i10) {
        float f10 = (-getCurrentXOffset()) + this.H.f16251a;
        float f11 = (-getCurrentYOffset()) + this.H.f16252b;
        h hVar = this.I;
        if (P()) {
            f10 = f11;
        }
        int j10 = hVar.j(f10, getZoom());
        long longValue = this.I.f16302a.mNativePagesPtr.get(Integer.valueOf(j10)).longValue();
        SizeF n10 = this.I.n(j10);
        this.f16145h0.getMixedLooseCharPos(longValue, 0, getLateralOffset(), (int) n10.getWidth(), (int) n10.getHeight(), rectF, this.H.i().longValue(), i10, true);
    }

    public void D0(float f10, PointF pointF) {
        E0(this.M * f10, pointF);
    }

    public void E(RectF rectF, int i10) {
        float f10 = (-getCurrentXOffset()) + this.H.f16251a;
        float f11 = (-getCurrentYOffset()) + this.H.f16252b;
        h hVar = this.I;
        if (P()) {
            f10 = f11;
        }
        int j10 = hVar.j(f10, getZoom());
        long longValue = this.I.f16302a.mNativePagesPtr.get(Integer.valueOf(j10)).longValue();
        SizeF n10 = this.I.n(j10);
        this.f16145h0.getCharPos(longValue, 0, 0, (int) n10.getWidth(), (int) n10.getHeight(), rectF, this.H.i().longValue(), i10, true);
    }

    public void E0(float f10, PointF pointF) {
        float f11 = f10 / this.M;
        F0(f10);
        float f12 = pointF.x;
        float f13 = pointF.y;
        b0((this.K * f11) + (f12 - (f12 * f11)), (this.L * f11) + (f13 - (f11 * f13)));
    }

    public void F0(float f10) {
        this.M = f10;
    }

    void G() {
        this.f16162q = getResources().getDrawable(R$drawable.abc_text_select_handle_left_mtrl_dark);
        this.f16164r = getResources().getDrawable(R$drawable.abc_text_select_handle_right_mtrl_dark);
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(-1439655170, PorterDuff.Mode.SRC_IN);
        this.f16162q.setColorFilter(porterDuffColorFilter);
        this.f16164r.setColorFilter(porterDuffColorFilter);
        this.f16162q.setAlpha(LoaderCallbackInterface.INIT_FAILED);
        this.f16164r.setAlpha(LoaderCallbackInterface.INIT_FAILED);
        this.f16172v = 1.6f;
    }

    public void G0(float f10) {
        this.G.k(getWidth() / 2, getHeight() / 2, this.M, f10);
    }

    public boolean H() {
        return this.f16153l0;
    }

    public void H0(float f10, float f11, float f12) {
        this.G.k(f10, f11, this.M, f12);
    }

    public boolean I() {
        return this.f16173v0;
    }

    public boolean J() {
        return this.f16151k0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean K() {
        return this.f16139e0;
    }

    public boolean L() {
        return this.f16131a0;
    }

    public boolean M(long j10) {
        long j11 = this.H.f16266p;
        if (j11 != 0 && j10 != j11) {
            return true;
        }
        return false;
    }

    public boolean N() {
        return this.f16175w0;
    }

    public boolean O() {
        if (this.f16137d0 && !this.f16150k) {
            return true;
        }
        return false;
    }

    public boolean P() {
        return this.f16135c0;
    }

    public boolean Q() {
        if (this.M != this.f16166s) {
            return true;
        }
        return false;
    }

    public void R(int i10) {
        S(i10, false);
    }

    public void S(int i10, boolean z10) {
        float f10;
        h hVar = this.I;
        if (hVar == null) {
            return;
        }
        int a10 = hVar.a(i10);
        if (a10 == 0) {
            f10 = 0.0f;
        } else {
            f10 = -this.I.m(a10, this.M);
        }
        if (a10 == 0 && this.f16171u0) {
            this.f16171u0 = false;
            f10 += this.f16167s0;
        }
        if (!this.C) {
            if (this.f16135c0) {
                if (z10) {
                    this.G.j(this.L, f10);
                } else {
                    b0(this.K, this.L);
                }
            } else if (z10) {
                this.G.i(this.K, f10);
            } else {
                b0(this.K, this.L);
            }
        }
        r0(a10);
    }

    public void T(int i10) {
        float f10;
        h hVar = this.I;
        if (hVar == null) {
            return;
        }
        int a10 = hVar.a(i10);
        if (a10 == 0) {
            f10 = 0.0f;
        } else {
            f10 = -this.I.m(a10, this.M);
        }
        if (a10 == 0 && this.f16171u0) {
            this.f16171u0 = false;
            f10 += this.f16167s0;
        }
        if (this.f16135c0) {
            b0(this.K, f10);
        } else {
            b0(f10, this.L);
        }
        r0(a10);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void W(h hVar) {
        this.O = State.LOADED;
        this.I = hVar;
        if (this.Q == null) {
            this.Q = new HandlerThread("PDF renderer");
        }
        if (!this.Q.isAlive()) {
            this.Q.start();
        }
        i iVar = new i(this.Q.getLooper(), this);
        this.R = iVar;
        iVar.e();
        u9.a aVar = this.f16147i0;
        if (aVar != null && !this.C) {
            aVar.setupLayout(this);
            this.f16149j0 = true;
        }
        this.H.e();
        this.T.b(hVar.p());
        S(this.f16133b0, false);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void X(Throwable th2) {
        this.O = State.ERROR;
        this.T.k();
        i0();
        invalidate();
        Log.e(B0, "load pdf error", th2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void Y() {
        float f10;
        int i10;
        if (this.I.p() == 0) {
            return;
        }
        int[] iArr = new int[2];
        this.f16147i0.getCurrentView().getLocationOnScreen(iArr);
        if (this.f16135c0) {
            f10 = this.L;
            i10 = iArr[1];
        } else {
            f10 = this.K;
            i10 = iArr[0];
        }
        int j10 = this.I.j(-(f10 - i10), this.M);
        if (j10 >= 0 && j10 <= this.I.p() - 1 && j10 != getCurrentPage()) {
            r0(j10);
        } else {
            Z();
        }
    }

    public void Z() {
        i iVar;
        if (this.I != null && (iVar = this.R) != null) {
            iVar.removeMessages(1);
            this.F.i();
            this.S.f();
            if (!this.C) {
                j0();
            }
            k0();
            if (this.C) {
                setRefresh(false);
            }
        }
    }

    public void a0(float f10, float f11) {
        b0(this.K + f10, this.L + f11);
    }

    public void b0(float f10, float f11) {
        c0(f10, f11, true);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00f8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void c0(float r6, float r7, boolean r8) {
        /*
            Method dump skipped, instructions count: 299
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.github.barteksc.pdfviewer.PDFView.c0(float, float, boolean):void");
    }

    @Override // android.view.View
    public boolean canScrollHorizontally(int i10) {
        h hVar = this.I;
        if (hVar == null) {
            return true;
        }
        if (this.f16135c0) {
            if (i10 < 0 && this.K < 0.0f) {
                return true;
            }
            if (i10 > 0 && this.K + B0(hVar.h()) > getWidth()) {
                return true;
            }
            return false;
        } else if (i10 < 0 && this.K < 0.0f) {
            return true;
        } else {
            if (i10 > 0 && this.K + hVar.e(this.M) > getWidth()) {
                return true;
            }
            return false;
        }
    }

    @Override // android.view.View
    public boolean canScrollVertically(int i10) {
        h hVar = this.I;
        if (hVar == null) {
            return true;
        }
        if (this.f16135c0) {
            if (i10 < 0 && this.L < 0.0f) {
                return true;
            }
            if (i10 > 0 && this.L + hVar.e(this.M) > getHeight()) {
                return true;
            }
            return false;
        } else if (i10 < 0 && this.L < 0.0f) {
            return true;
        } else {
            if (i10 > 0 && this.L + B0(hVar.f()) > getHeight()) {
                return true;
            }
            return false;
        }
    }

    @Override // android.view.View
    public void computeScroll() {
        super.computeScroll();
        if (isInEditMode()) {
            return;
        }
        this.G.d();
    }

    public void d0(f fVar, ArrayList<t9.c> arrayList, t9.c cVar, int i10) {
        this.B.put(Integer.valueOf(i10), cVar);
    }

    public void e0(t9.b bVar) {
        if (this.O == State.LOADED) {
            this.O = State.SHOWN;
            this.T.g(this.I.p());
        }
        if (bVar.e()) {
            this.F.c(bVar);
        } else {
            this.F.b(bVar);
        }
        j0();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void f0(PageRenderingException pageRenderingException) {
        if (!this.T.e(pageRenderingException.a(), pageRenderingException.getCause())) {
            String str = B0;
            Log.e(str, "Cannot open page " + pageRenderingException.a(), pageRenderingException.getCause());
        }
    }

    public boolean g0() {
        float f10 = -this.I.m(this.J, this.M);
        float k10 = f10 - this.I.k(this.J, this.M);
        if (P()) {
            float f11 = this.L;
            if (f10 > f11 && k10 < f11 - getHeight()) {
                return true;
            }
            return false;
        }
        float f12 = this.K;
        if (f10 > f12 && k10 < f12 - getWidth()) {
            return true;
        }
        return false;
    }

    public int getCurrentPage() {
        return this.J;
    }

    public float getCurrentXOffset() {
        return this.K;
    }

    public float getCurrentYOffset() {
        return this.L;
    }

    public PdfDocument.Meta getDocumentMeta() {
        h hVar = this.I;
        if (hVar == null) {
            return null;
        }
        return hVar.i();
    }

    public int getLateralOffset() {
        return 0;
    }

    public float getMaxZoom() {
        return this.f16170u;
    }

    public float getMidZoom() {
        return this.f16168t;
    }

    public float getMinZoom() {
        return this.f16166s;
    }

    public int getPageCount() {
        h hVar = this.I;
        if (hVar == null) {
            return 0;
        }
        return hVar.p();
    }

    public FitPolicy getPageFitPolicy() {
        return this.W;
    }

    public float getPositionOffset() {
        float f10;
        float e10;
        int width;
        if (this.f16135c0) {
            f10 = -this.L;
            e10 = this.I.e(this.M);
            width = getHeight();
        } else {
            f10 = -this.K;
            e10 = this.I.e(this.M);
            width = getWidth();
        }
        return w9.b.c(f10 / (e10 - width), 0.0f, 1.0f);
    }

    public boolean getRefresh() {
        return this.C;
    }

    public int getScreenHeight() {
        DisplayMetrics displayMetrics = this.f16174w;
        if (displayMetrics != null) {
            return displayMetrics.heightPixels;
        }
        return 0;
    }

    public int getScreenWidth() {
        DisplayMetrics displayMetrics = this.f16174w;
        if (displayMetrics != null) {
            return displayMetrics.widthPixels;
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public u9.a getScrollHandle() {
        return this.f16147i0;
    }

    public String getSelection() {
        int i10;
        int length;
        if (this.D != null) {
            try {
                if (this.f16146i) {
                    int i11 = this.f16154m - this.f16152l;
                    if (i11 == 0) {
                        this.H.m();
                        int i12 = this.f16158o;
                        if (i12 > this.H.f16263m.length()) {
                            i12 = this.H.f16263m.length();
                        }
                        return this.H.f16263m.substring(this.f16156n, i12);
                    }
                    StringBuilder sb2 = new StringBuilder();
                    int i13 = 0;
                    for (int i14 = 0; i14 <= i11; i14++) {
                        this.H.m();
                        int length2 = this.H.f16263m.length();
                        if (i14 == 0) {
                            length2 -= this.f16156n;
                        } else if (i14 == i11) {
                            length2 = this.f16158o;
                        }
                        i13 += length2;
                    }
                    sb2.ensureCapacity(i13 + 64);
                    for (int i15 = 0; i15 <= i11; i15++) {
                        String str = this.H.f16263m;
                        if (i15 == 0) {
                            i10 = this.f16156n;
                        } else {
                            i10 = 0;
                        }
                        if (i15 == i11) {
                            length = this.f16158o;
                        } else {
                            length = str.length();
                        }
                        sb2.append(str.substring(i10, length));
                    }
                    return sb2.toString();
                }
                return null;
            } catch (Exception e10) {
                Log.e("get Selection Exception", "Exception", e10);
                throw e10;
            }
        }
        return null;
    }

    public int getSpacingBottomPx() {
        return this.f16169t0;
    }

    public int getSpacingPx() {
        return this.f16163q0;
    }

    public int getSpacingTopPx() {
        return this.f16167s0;
    }

    public List<PdfDocument.Bookmark> getTableOfContents() {
        h hVar = this.I;
        if (hVar == null) {
            return Collections.emptyList();
        }
        return hVar.d();
    }

    public float getZoom() {
        return this.M;
    }

    public void h0() {
        h hVar;
        int y10;
        SnapEdge A;
        if (!this.f16143g0 || (hVar = this.I) == null || hVar.p() == 0 || (A = A((y10 = y(this.K, this.L)))) == SnapEdge.NONE) {
            return;
        }
        float s02 = s0(y10, A);
        if (this.f16135c0) {
            this.G.j(this.L, -s02);
        } else {
            this.G.i(this.K, -s02);
        }
    }

    public void i0() {
        this.f16181z0 = null;
        this.G.l();
        this.H.c();
        i iVar = this.R;
        if (iVar != null) {
            iVar.f();
            this.R.removeMessages(1);
        }
        d dVar = this.P;
        if (dVar != null) {
            dVar.cancel(true);
        }
        this.F.j();
        u9.a aVar = this.f16147i0;
        if (aVar != null && this.f16149j0 && !this.C) {
            aVar.c();
            this.f16147i0 = null;
            this.f16149j0 = false;
        }
        h hVar = this.I;
        if (hVar != null) {
            hVar.b();
            this.I = null;
        }
        this.R = null;
        this.N = true;
        this.T = new s9.a();
        this.O = State.DEFAULT;
    }

    void j0() {
        invalidate();
    }

    public void k0() {
        PDocSelection pDocSelection = this.D;
        if (pDocSelection != null) {
            pDocSelection.invalidate();
        }
    }

    public void l0() {
        G0(this.f16166s);
    }

    public void m0(String str) {
        this.B.clear();
        setIsSearching(true);
        if (this.f16136d != null) {
            p();
        }
        f fVar = new f(this, str);
        this.f16136d = fVar;
        fVar.c();
    }

    public String n0() {
        if (this.D != null) {
            try {
                if (this.H != null) {
                    int currentPage = getCurrentPage();
                    this.f16152l = currentPage;
                    this.f16154m = currentPage;
                    this.f16156n = 0;
                    this.f16158o = this.H.f16263m.length();
                    this.f16146i = true;
                    this.D.c();
                    return getSelection();
                }
                return null;
            } catch (Exception e10) {
                Log.e("Select All Exception", "Exception", e10);
                throw e10;
            }
        }
        return null;
    }

    public void o() {
        c cVar = this.A;
        if (cVar != null) {
            cVar.a(false);
        }
        this.H.f16266p = 0L;
        this.f16146i = false;
        k0();
    }

    public void o0(float[] fArr, float f10, float f11, float f12, float f13, float f14, float f15, float f16, float f17) {
        fArr[0] = f10;
        fArr[1] = f11;
        fArr[2] = f12;
        fArr[3] = f13;
        fArr[4] = f14;
        fArr[5] = f15;
        fArr[6] = f16;
        fArr[7] = f17;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        i0();
        HandlerThread handlerThread = this.Q;
        if (handlerThread != null) {
            handlerThread.quitSafely();
            this.Q = null;
        }
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        int i10;
        if (isInEditMode()) {
            return;
        }
        if (this.f16157n0) {
            canvas.setDrawFilter(this.f16159o0);
        }
        Drawable background = getBackground();
        if (background == null) {
            if (this.f16141f0) {
                i10 = -16777216;
            } else {
                i10 = -1;
            }
            canvas.drawColor(i10);
        } else {
            background.draw(canvas);
        }
        if (this.N || this.O != State.SHOWN) {
            return;
        }
        float f10 = this.K;
        float f11 = this.L;
        canvas.translate(f10, f11);
        for (t9.b bVar : this.F.g()) {
            s(canvas, bVar);
        }
        for (t9.b bVar2 : this.F.f()) {
            s(canvas, bVar2);
            if (this.T.j() != null && !this.f16177x0.contains(Integer.valueOf(bVar2.b()))) {
                this.f16177x0.add(Integer.valueOf(bVar2.b()));
            }
        }
        for (Integer num : this.f16177x0) {
            t(canvas, num.intValue(), this.T.j());
        }
        this.f16177x0.clear();
        t(canvas, this.J, this.T.i());
        canvas.translate(-f10, -f11);
    }

    @Override // android.view.View
    protected void onSizeChanged(int i10, int i11, int i12, int i13) {
        float e10;
        float f10;
        this.f16179y0 = true;
        b bVar = this.f16181z0;
        if (bVar != null) {
            bVar.c();
        }
        if (!isInEditMode() && this.O == State.SHOWN) {
            float f11 = (-this.K) + (i12 * 0.5f);
            float f12 = (-this.L) + (i13 * 0.5f);
            if (this.f16135c0) {
                e10 = f11 / this.I.h();
                f10 = this.I.e(this.M);
            } else {
                e10 = f11 / this.I.e(this.M);
                f10 = this.I.f();
            }
            float f13 = f12 / f10;
            this.G.l();
            this.I.y(new Size(i10, i11));
            if (this.f16135c0) {
                this.K = ((-e10) * this.I.h()) + (i10 * 0.5f);
                this.L = ((-f13) * this.I.e(this.M)) + (i11 * 0.5f);
            } else {
                this.K = ((-e10) * this.I.e(this.M)) + (i10 * 0.5f);
                this.L = ((-f13) * this.I.f()) + (i11 * 0.5f);
            }
            b0(this.K, this.L);
            Y();
        }
    }

    public void p() {
        f fVar = this.f16136d;
        if (fVar != null) {
            fVar.a();
        }
        this.f16136d = null;
    }

    public void p0(float f10, boolean z10) {
        if (this.f16135c0) {
            c0(this.K, ((-this.I.e(this.M)) + getHeight()) * f10, z10);
        } else {
            c0(((-this.I.e(this.M)) + getWidth()) * f10, this.L, z10);
        }
        Y();
    }

    public boolean q() {
        return this.f16155m0;
    }

    public void q0(int i10, int i11, int i12) {
        this.f16152l = i10;
        this.f16154m = i10;
        this.f16156n = i11;
        this.f16158o = i12;
        this.f16146i = true;
        this.D.c();
    }

    public boolean r() {
        float e10 = this.I.e(1.0f);
        if (this.f16135c0) {
            if (e10 < getHeight()) {
                return true;
            }
            return false;
        } else if (e10 < getWidth()) {
            return true;
        } else {
            return false;
        }
    }

    void r0(int i10) {
        if (this.N) {
            return;
        }
        this.J = this.I.a(i10);
        Z();
        if (this.f16147i0 != null && !r()) {
            this.f16147i0.setPageNum(this.J + 1);
        }
        this.T.d(this.J, this.I.p());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public float s0(int i10, SnapEdge snapEdge) {
        int width;
        float f10;
        float m10 = this.I.m(i10, this.M);
        if (this.f16135c0) {
            width = getHeight();
        } else {
            width = getWidth();
        }
        float f11 = width;
        float k10 = this.I.k(i10, this.M);
        if (snapEdge == SnapEdge.CENTER) {
            f10 = m10 - (f11 / 2.0f);
            k10 /= 2.0f;
        } else if (snapEdge == SnapEdge.END) {
            f10 = m10 - f11;
        } else {
            return m10;
        }
        return f10 + k10;
    }

    public void setCurrentXOffset(float f10) {
        this.K = f10;
    }

    public void setCurrentYOffset(float f10) {
        this.L = f10;
    }

    public void setIsSearching(boolean z10) {
        this.f16148j = z10;
        k0();
    }

    public void setMaxZoom(float f10) {
        this.f16170u = f10;
    }

    public void setMidZoom(float f10) {
        this.f16168t = f10;
    }

    public void setMinZoom(float f10) {
        this.f16166s = f10;
    }

    public void setNightMode(boolean z10) {
        this.f16141f0 = z10;
        if (z10) {
            this.U.setColorFilter(new ColorMatrixColorFilter(new ColorMatrix(new float[]{-1.0f, 0.0f, 0.0f, 0.0f, 255.0f, 0.0f, -1.0f, 0.0f, 0.0f, 255.0f, 0.0f, 0.0f, -1.0f, 0.0f, 255.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f})));
            return;
        }
        this.U.setColorFilter(null);
    }

    public void setOnSelection(c cVar) {
        this.A = cVar;
    }

    public void setPageFling(boolean z10) {
        this.f16175w0 = z10;
    }

    public void setPageSnap(boolean z10) {
        this.f16143g0 = z10;
    }

    public void setPositionOffset(float f10) {
        p0(f10, true);
    }

    public void setRefresh(boolean z10) {
        this.C = z10;
    }

    public void setSelectionPaintView(PDocSelection pDocSelection) {
        this.D = pDocSelection;
        pDocSelection.f16209b = this;
        pDocSelection.c();
        pDocSelection.f16210c = w9.d.a(getContext(), (int) pDocSelection.f16210c) * this.f16180z;
        pDocSelection.f16211d = w9.d.a(getContext(), (int) pDocSelection.f16211d) * this.f16180z;
        pDocSelection.f16212e = pDocSelection.f16210c / 4.0f;
    }

    public void setSwipeEnabled(boolean z10) {
        this.f16137d0 = z10;
    }

    public final PointF t0(float f10, float f11, PointF pointF) {
        pointF.set(x0(f10), y0(f11));
        return pointF;
    }

    public void u(boolean z10) {
        this.f16153l0 = z10;
    }

    public final PointF u0(PointF pointF, PointF pointF2) {
        return t0(pointF.x, pointF.y, pointF2);
    }

    public void v(boolean z10) {
        this.f16157n0 = z10;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void v0(RectF rectF, RectF rectF2) {
        int i10;
        float f10 = (-getCurrentXOffset()) + this.H.f16251a;
        e eVar = this.H;
        float f11 = (-getCurrentYOffset()) + eVar.f16252b;
        PdfDocument pdfDocument = this.I.f16302a;
        if (pdfDocument != null && pdfDocument.mNativeTextPtr.containsValue(Long.valueOf(eVar.f16266p))) {
            i10 = -1;
            for (Map.Entry<Integer, Long> entry : this.I.f16302a.mNativeTextPtr.entrySet()) {
                if (entry.getValue().longValue() == this.H.f16266p) {
                    i10 = entry.getKey().intValue();
                }
            }
        } else {
            i10 = -1;
        }
        h hVar = this.I;
        if (P()) {
            f10 = f11;
        }
        int j10 = hVar.j(f10, getZoom());
        if (i10 == -1) {
            i10 = j10;
        }
        Log.e("page", i10 + "");
        float r10 = (float) ((int) this.I.r(i10, getZoom()));
        float m10 = (float) ((int) this.I.m(i10, getZoom()));
        rectF2.set((rectF.left * getZoom()) + r10 + this.K, (rectF.top * getZoom()) + m10 + this.L, (rectF.right * getZoom()) + r10 + this.K, (rectF.bottom * getZoom()) + m10 + this.L);
    }

    void w(boolean z10) {
        this.f16139e0 = z10;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void w0(RectF rectF, RectF rectF2, int i10) {
        float r10 = (int) this.I.r(i10, getZoom());
        float m10 = (int) this.I.m(i10, getZoom());
        rectF2.set((rectF.left * getZoom()) + r10 + this.K, (rectF.top * getZoom()) + m10 + this.L, (rectF.right * getZoom()) + r10 + this.K, (rectF.bottom * getZoom()) + m10 + this.L);
    }

    public void x(ArrayList<t9.c> arrayList) {
        this.D.invalidate();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int y(float f10, float f11) {
        int width;
        boolean z10 = this.f16135c0;
        if (z10) {
            f10 = f11;
        }
        if (z10) {
            width = getHeight();
        } else {
            width = getWidth();
        }
        float f12 = width;
        if (f10 > -1.0f) {
            return 0;
        }
        if (f10 < (-this.I.e(this.M)) + f12 + 1.0f) {
            return this.I.p() - 1;
        }
        return this.I.j(-(f10 - (f12 / 2.0f)), this.M);
    }

    public t9.c z(String str, int i10, int i11) {
        int findTextPage;
        long longValue = this.H.j(i10).longValue();
        if (longValue == -1 || (findTextPage = this.f16145h0.findTextPage(longValue, str, i11)) == -1) {
            return null;
        }
        return new t9.c(i10, findTextPage);
    }

    public void z0(ArrayList<t9.c> arrayList, String str, int i10) {
    }
}
