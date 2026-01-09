package s7;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.opengl.GLES20;
import com.cv.lufick.editor.docscannereditor.ext.external.executor.platform.newscrt.scrt.GDLShapeScript;
import com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.l;
import com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.m;
import com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.n;
import java.util.List;
import java.util.Timer;
import java.util.TimerTask;
import u6.c;
import u6.d0;
import u6.g0;
import u6.j;
import u6.n;
import u6.o0;
/* compiled from: SurfaceProcess.java */
/* loaded from: classes2.dex */
public class e extends s7.a implements w7.a {
    private c7.d A;
    private GDLShapeScript B;
    private y6.b C;
    private c7.b D;
    private g7.b E;
    com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.e H;
    l I;
    Rect K;
    Rect L;

    /* renamed from: t  reason: collision with root package name */
    private n f52314t;

    /* renamed from: u  reason: collision with root package name */
    private m f52315u;

    /* renamed from: y  reason: collision with root package name */
    private c7.d f52319y;

    /* renamed from: z  reason: collision with root package name */
    private c7.d f52320z;
    boolean G = true;

    /* renamed from: v  reason: collision with root package name */
    private g7.c f52316v = g7.c.M();

    /* renamed from: w  reason: collision with root package name */
    private float[] f52317w = new float[8];

    /* renamed from: x  reason: collision with root package name */
    private float[] f52318x = {0.0f, 0.0f, 0.0f, 1.0f, 1.0f, 0.0f, 1.0f, 1.0f};
    protected boolean F = false;
    b J = new b();

    /* compiled from: SurfaceProcess.java */
    /* loaded from: classes2.dex */
    class a extends TimerTask {
        a() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            e.this.A();
        }
    }

    public void A() {
        com.cv.lufick.editor.docscannereditor.ext.internal.cmp.cmpenum.staticenum.a z10 = this.f52314t.z();
        if (z10 == com.cv.lufick.editor.docscannereditor.ext.internal.cmp.cmpenum.staticenum.a.f14100c || z10 == com.cv.lufick.editor.docscannereditor.ext.internal.cmp.cmpenum.staticenum.a.f14102e) {
            this.F = false;
        }
    }

    public void B() {
        com.cv.lufick.editor.docscannereditor.ext.internal.cmp.cmpenum.staticenum.a z10 = this.f52314t.z();
        if (z10 != com.cv.lufick.editor.docscannereditor.ext.internal.cmp.cmpenum.staticenum.a.f14100c && z10 != com.cv.lufick.editor.docscannereditor.ext.internal.cmp.cmpenum.staticenum.a.f14102e) {
            this.F = true;
        }
    }

    public Matrix C(Rect rect) {
        Matrix matrix = new Matrix();
        D().invert(matrix);
        matrix.postTranslate(-rect.left, -rect.top);
        return matrix;
    }

    public g7.b D() {
        g7.b bVar = new g7.b();
        bVar.postRotate(this.H.B(), this.L.centerX(), this.L.centerY());
        if (this.H.D()) {
            bVar.postScale(-1.0f, 1.0f, this.L.centerX(), this.L.centerY());
        }
        return bVar.a();
    }

    @Override // s7.a, d7.b
    public void c() {
        super.c();
        y6.b bVar = this.C;
        if (bVar != null) {
            bVar.d();
        }
    }

    @Override // s7.a
    public void g(com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler.b bVar) {
        this.f52314t = (n) bVar.g(n.class);
        this.f52315u = (m) bVar.e(m.class);
        this.H = (com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.e) bVar.e(com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.e.class);
        this.I = (l) bVar.e(l.class);
    }

    @Override // s7.a
    public void h() {
        super.h();
    }

    @Override // s7.a
    protected void j() {
        this.D = new c7.b();
        float[] fArr = c7.d.f7958o;
        this.f52319y = new c7.d(fArr, false);
        this.B = new GDLShapeScript();
        this.f52320z = new c7.d(fArr, true);
        this.A = new c7.d(new float[]{-1.0f, 1.0f, -1.0f, -1.0f, 1.0f, 1.0f, 1.0f, -1.0f}, new float[]{0.0f, 0.0f, 0.0f, 6.0f, 6.0f, 0.0f, 6.0f, 6.0f}, true);
        this.E = new g7.b();
        m(this.f52286e, this.f52287f);
    }

    @to.l(sticky = true)
    public void onMassageEvent(o0.e eVar) {
        h();
    }

    @Override // s7.a
    public x6.a p(x6.a aVar) {
        boolean z10;
        if (this.f52295n) {
            this.L = this.J.b(this.I);
            this.K = this.J.a(this.I, this.H);
            this.C = l().c(this.C, this.K.width(), this.K.height());
        } else {
            this.C = l().c(this.C, this.f52286e, this.f52287f);
        }
        if (this.f52295n) {
            this.E.set(C(this.K));
            this.f52319y = new c7.d(c7.d.f7958o, false);
            new g7.c(this.L).m(this.f52317w);
            this.E.mapPoints(this.f52317w);
            c7.d.m(this.f52317w, this.K.width(), this.K.height());
            this.f52319y.p(this.f52317w, this.f52318x);
        } else {
            this.E.set(this.f52314t.F());
            this.f52314t.B().m(this.f52317w);
            this.E.mapPoints(this.f52317w);
            c7.d.m(this.f52317w, this.f52286e, this.f52287f);
            this.f52319y.p(this.f52317w, this.f52318x);
        }
        this.C.F();
        if (this.F && !this.f52295n) {
            this.f52314t.H(this.E, this.f52316v);
            this.D.c(this.f52316v, this.f52286e, this.f52287f);
            this.D.b();
        }
        this.B.o();
        this.f52319y.j(this.B);
        this.B.q(aVar);
        GLES20.glDrawArrays(5, 0, 4);
        this.f52319y.i();
        if (!this.f52295n) {
            this.C.I();
        }
        if (this.f52295n) {
            this.C.I();
            aVar.d();
            GLES20.glEnable(3042);
            GLES20.glBlendFunc(1, 771);
            this.C.G(false);
        }
        if (!this.f52295n) {
            this.f52320z.j(this.B);
            this.B.q(this.C);
            GLES20.glDrawArrays(5, 0, 4);
            this.f52320z.i();
        }
        GLES20.glEnable(3042);
        GLES20.glBlendFunc(1, 771);
        if (!this.f52295n && n()) {
            this.D.a();
            this.C.I();
            return this.C;
        }
        List<m.e> p10 = this.f52315u.p();
        u7.e eVar = null;
        for (int i10 = 0; i10 < p10.size(); i10++) {
            try {
                m.e eVar2 = p10.get(i10);
                if (eVar2 != null) {
                    v7.b layer = eVar2.getLayer();
                    if ((layer instanceof v7.a) && (!layer.h() || this.F)) {
                        if (layer instanceof u7.e) {
                            eVar = (u7.e) layer;
                        } else {
                            ((v7.a) layer).q(this.C, this.f52295n, this.f52286e, this.f52287f, this.f52297p, this.f52298q);
                            GLES20.glBlendFunc(1, 771);
                        }
                    }
                }
            } catch (Exception unused) {
            }
        }
        if (eVar != null && !(z10 = this.f52295n)) {
            eVar.q(this.C, z10, this.f52286e, this.f52287f, this.f52297p, this.f52298q);
            GLES20.glBlendFunc(1, 771);
        }
        this.D.a();
        if (this.f52295n) {
            this.C.I();
        }
        return this.C;
    }

    @to.l(sticky = true)
    public void onMassageEvent(g0 g0Var) {
        h();
    }

    @to.l(sticky = true)
    public void onMassageEvent(c.a aVar) {
        h();
    }

    @to.l(sticky = true)
    public void onMassageEvent(c.b bVar) {
        h();
    }

    @to.l(sticky = true)
    public void onMassageEvent(c.C0717c c0717c) {
        h();
    }

    @to.l(sticky = true)
    public void onMassageEvent(n.b bVar) {
        h();
    }

    @to.l(sticky = true)
    public void onMassageEvent(j jVar) {
        h();
    }

    @to.l(sticky = true)
    public void onMassageEvent(d0 d0Var) {
        B();
        new Timer().schedule(new a(), 100L);
    }
}
