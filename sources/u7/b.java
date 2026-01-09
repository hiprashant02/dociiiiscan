package u7;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.opengl.GLES20;
import android.widget.Toast;
import com.cv.docscanner.R;
import com.cv.lufick.common.helper.q0;
import com.cv.lufick.common.helper.q3;
import com.cv.lufick.common.helper.r2;
import com.cv.lufick.common.helper.w4;
import com.cv.lufick.editor.docscannereditor.ext.external.executor.platform.newscrt.scrt.GDLShapeScript;
import com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.l;
import com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.m;
import com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.model.BrushState;
import com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.n;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import e7.b;
/* compiled from: AbstractDrawSurface.java */
/* loaded from: classes2.dex */
public abstract class b extends v7.a implements b.InterfaceC0516b {

    /* renamed from: a0 */
    private static Matrix f53445a0 = new Matrix();

    /* renamed from: b0 */
    static int[] f53446b0;
    private int A;
    private boolean B;
    private int C;
    private float[] D;
    float[] E;
    private p7.a F;
    protected boolean G;
    protected boolean H;
    private c7.b I;
    private c7.b J;
    s7.b K;
    public com.cv.lufick.editor.docscannereditor.ext.internal.cmp.surface.e L;
    private Paint M;
    private Paint N;
    private Paint O;
    private Paint P;
    public float Q;
    public float R;
    int S;
    int T;
    int U;
    float V;
    boolean W;

    /* renamed from: q */
    protected e7.b f53447q;

    /* renamed from: r */
    private BrushState f53448r;

    /* renamed from: s */
    private g7.c f53449s;

    /* renamed from: t */
    l7.g f53450t;

    /* renamed from: u */
    private l7.g f53451u;

    /* renamed from: v */
    private GDLShapeScript f53452v;

    /* renamed from: w */
    private y6.b f53453w;

    /* renamed from: x */
    private l f53454x;

    /* renamed from: y */
    private c7.d f53455y;

    /* renamed from: z */
    private float f53456z;

    public b(Context context, BrushState brushState) {
        super(context);
        this.S = IronSourceConstants.REWARDED_VIDEO_DAILY_CAPPED;
        this.T = 16;
        this.U = 2;
        this.W = true;
        this.f53447q = null;
        this.f53449s = g7.c.I();
        this.f53456z = 0.0f;
        this.A = 0;
        this.B = false;
        this.C = 0;
        this.D = new float[8];
        this.E = new float[2];
        this.G = false;
        this.H = false;
        this.f53448r = brushState;
        this.f53454x = (l) brushState.getSettingsModel(l.class);
        this.f53447q = brushState.getPainting();
        setPivotX(0.0f);
        setPivotY(0.0f);
        D();
        this.K = new s7.b();
    }

    public static int[] B(com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler.b bVar, int i10, int i11, int i12, int i13) {
        f53446b0 = null;
        try {
            m mVar = (m) bVar.e(m.class);
            if (mVar.o() != null) {
                x7.a aVar = new x7.a();
                mVar.o().a(new a(i10, i11, i12, i13, aVar));
                aVar.b();
            }
        } catch (Throwable th2) {
            o6.a.h(th2);
        }
        if (f53446b0 == null) {
            f53446b0 = new int[]{0, 0, 0};
        }
        return f53446b0;
    }

    private boolean C() {
        if (q0.a() > this.f53887h.width() * this.f53887h.height() * 4 * 4) {
            return true;
        }
        return false;
    }

    public static /* synthetic */ void G(int i10, int i11, int i12, int i13, x7.a aVar) {
        try {
            f53446b0 = y6.b.B(i10, i11, i12, i13);
            aVar.a();
        } catch (Throwable th2) {
            o6.a.h(th2);
        }
    }

    private void L() {
        g7.c I = g7.c.I();
        this.J.c(this.f14158a.H(this.f53885f, I), this.f53887h.width(), this.f53887h.height());
        I.N();
    }

    public void A() {
        F();
        g7.c.n(this.f53449s, this.D);
        this.f53885f.mapPoints(this.D);
        c7.d.m(this.D, this.f53887h.width(), this.f53887h.height());
        this.f53455y.p(this.D, c7.d.f7957n);
        L();
        this.J.b();
        this.f53455y.j(this.f53452v);
        this.f53452v.q(this.f53453w);
        GLES20.glDrawArrays(5, 0, 4);
        this.f53455y.i();
        this.J.a();
    }

    public void D() {
        setWillNotDraw(true);
    }

    public void E() {
        Paint paint = new Paint(1);
        this.M = paint;
        paint.setStyle(Paint.Style.STROKE);
        this.M.setColor(this.f53448r.getBrushColor());
        this.M.setStrokeWidth(rh.b.b(this.T).a(com.cv.lufick.common.helper.c.d()));
        Paint paint2 = new Paint(1);
        this.N = paint2;
        paint2.setStyle(Paint.Style.STROKE);
        this.N.setColor(q3.b(R.color.grey_500));
        this.N.setStrokeWidth(rh.b.b(this.U).a(com.cv.lufick.common.helper.c.d()));
        Paint paint3 = new Paint(1);
        this.O = paint3;
        paint3.setStyle(Paint.Style.STROKE);
        this.O.setColor(q3.b(R.color.grey_500));
        this.O.setStrokeWidth(rh.b.b(this.U).a(com.cv.lufick.common.helper.c.d()));
        Paint paint4 = new Paint(1);
        this.P = paint4;
        paint4.setColor(com.lufick.globalappsmodule.theme.b.f30219c);
        this.P.setStyle(Paint.Style.FILL);
        this.P.setStrokeWidth(rh.b.b(3).a(com.cv.lufick.common.helper.c.d()));
        this.V = rh.b.b(8).a(com.cv.lufick.common.helper.c.d());
    }

    public void F() {
        this.f53453w = getTexturePool().c(this.f53453w, g7.c.f(this.f53454x.o()), g7.c.f(this.f53454x.l()));
    }

    protected void H(int i10) {
        com.cv.lufick.editor.docscannereditor.ext.internal.cmp.surface.e eVar = this.L;
        if (eVar != null) {
            eVar.a(i10);
        }
    }

    public void I() {
        r2.k("GDLDraw", "Completed");
        u();
    }

    public void J() {
        b.c i10 = this.f53447q.i();
        if (i10.size() == 0) {
            return;
        }
        F();
        this.I.b();
        if (this.B) {
            this.f53456z = 0.0f;
            this.A = 0;
            this.f53453w.G(true);
            this.f53453w.I();
            this.B = false;
        }
        while (this.A < i10.size()) {
            if (this.W) {
                this.f53453w.G(true);
                this.W = false;
            } else {
                this.f53453w.G(false);
            }
            this.F.h(i10.get(this.A), this.f53451u);
            this.f53456z = this.F.b(f53445a0, this.f53456z);
            this.f53453w.I();
            if (this.A < i10.size() - 1) {
                this.f53456z = 0.0f;
                this.A++;
            } else {
                return;
            }
        }
    }

    public void K(float f10, float f11, l7.c cVar) {
        float[] fArr = {f10, f11};
        int[] B = B(getStateHandler(), (int) fArr[0], Math.min(this.f53887h.height(), Math.max(this.f53887h.height() - ((int) fArr[1]), 0)), this.f53887h.width(), this.f53887h.height());
        this.f53448r.setBrushColor(Color.rgb(B[0], B[1], B[2]));
        if (cVar.o()) {
            H(this.f53448r.getBrushColor());
        }
    }

    @Override // e7.b.InterfaceC0516b
    public void a(e7.b bVar) {
        r2.k("GDLDraw", "changed");
        b.c i10 = bVar.i();
        i10.a();
        int size = i10.size();
        i10.c();
        if (size <= this.A) {
            this.B = true;
        }
        u();
    }

    @Override // e7.b.InterfaceC0516b
    public void e(e7.b bVar, e7.a aVar) {
        r2.k("GDLDraw", "create");
        u();
    }

    public boolean equals(Object obj) {
        if (obj != null && getClass() == obj.getClass()) {
            return true;
        }
        return false;
    }

    @Override // v7.b
    public boolean h() {
        return false;
    }

    @Override // e7.b.InterfaceC0516b
    public void j(e7.b bVar) {
        u();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.cv.lufick.editor.docscannereditor.ext.internal.cmp.componentview.abstractview.b
    public void k(com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler.b bVar) {
        super.k(bVar);
        this.f14158a = (n) bVar.g(n.class);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.cv.lufick.editor.docscannereditor.ext.internal.cmp.componentview.abstractview.b, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f53447q.e(this);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.cv.lufick.editor.docscannereditor.ext.internal.cmp.componentview.abstractview.b, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f53447q.j(this);
    }

    @Override // v7.a
    public void r() {
        this.I = new c7.b();
        this.J = new c7.b();
        this.f53452v = new GDLShapeScript();
        float[] fArr = {0.0f, 0.0f, 0.0f, 1.0f, 1.0f, 0.0f, 1.0f, 1.0f};
        c7.d.m(fArr, 1.0f, 1.0f);
        f53445a0.setPolyToPoly(new float[]{0.0f, 0.0f, 0.0f, 1.0f, 1.0f, 0.0f, 1.0f, 1.0f}, 0, fArr, 0, 4);
        p7.a aVar = new p7.a();
        this.F = aVar;
        aVar.i();
        this.f53455y = new c7.d(false);
        this.G = true;
        this.Q = this.f53887h.centerX();
        this.R = this.f53887h.centerY();
    }

    @Override // v7.a, v7.b
    public void setImageRect(Rect rect) {
        int f10 = g7.c.f(this.f53454x.o());
        int f11 = g7.c.f(this.f53454x.l());
        this.f53450t = new l7.g(rect);
        this.f53451u = new l7.g(new Rect(0, 0, f10, f11));
        this.f53449s.set(rect);
    }

    public void x(Canvas canvas) {
        BrushState brushState = this.f53448r;
        if (!brushState.autoPickColor) {
            return;
        }
        try {
            this.M.setColor(brushState.getBrushColor());
            canvas.drawCircle(this.Q, this.R, this.S, this.M);
            float f10 = this.Q;
            float f11 = this.R;
            int i10 = this.S;
            int i11 = this.T;
            int i12 = this.U;
            canvas.drawCircle(f10, f11, i10 + i11 + (i12 * i12), this.N);
            float f12 = this.Q;
            float f13 = this.R;
            int i13 = this.S;
            int i14 = this.T;
            int i15 = this.U;
            canvas.drawCircle(f12, f13, i13 - (i14 + (i15 * i15)), this.O);
            float f14 = this.Q;
            float f15 = this.R;
            float f16 = this.V;
            canvas.drawLine(f14, f15 - f16, f14, f15 + f16, this.P);
            float f17 = this.Q;
            float f18 = this.V;
            float f19 = this.R;
            canvas.drawLine(f17 - f18, f19, f17 + f18, f19, this.P);
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }

    public void y() {
        com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler.b stateHandler = getStateHandler();
        com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.e eVar = (com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.e) stateHandler.e(com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.e.class);
        l lVar = (l) stateHandler.e(l.class);
        Rect b10 = this.K.b(lVar);
        Rect a10 = this.K.a(lVar, eVar);
        g7.b c10 = this.K.c(eVar, b10);
        g7.b bVar = new g7.b();
        c10.a().invert(bVar);
        bVar.postTranslate(-a10.left, -a10.top);
        g7.c.n(new g7.c(b10), this.D);
        bVar.mapPoints(this.D);
        c7.d.m(this.D, a10.width(), a10.height());
        this.f53455y.p(this.D, c7.d.f7957n);
        this.f53455y.j(this.f53452v);
        this.f53452v.q(this.f53453w);
        GLES20.glDrawArrays(5, 0, 4);
        this.f53455y.i();
    }

    public void z(l7.c cVar) {
        if (cVar.f() == 1) {
            if (cVar.n()) {
                if (!C()) {
                    if (!this.H) {
                        Toast.makeText(getContext(), (int) R.string.draw_please_wait, 0).show();
                        this.H = true;
                        return;
                    }
                    return;
                }
                this.H = false;
                this.f53447q.m(this.f53448r.getBrush());
            }
            if (!this.H) {
                float[] a10 = this.f53450t.a(cVar.h(0, this.E));
                try {
                    this.f53447q.g(a10);
                } catch (Exception e10) {
                    if (w4.s(e10.getMessage(), "call strtPntChnk, before")) {
                        this.f53447q.m(this.f53448r.getBrush());
                        this.f53447q.g(a10);
                    } else {
                        o6.a.h(e10);
                    }
                }
                if (cVar.e() == 1 && this.f53447q.h()) {
                    I();
                }
                u();
            }
        }
    }
}
