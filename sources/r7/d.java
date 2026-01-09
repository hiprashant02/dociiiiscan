package r7;

import android.graphics.ColorMatrix;
import android.opengl.GLES20;
import com.cv.lufick.editor.docscannereditor.ext.external.executor.platform.newscrt.scrt.GDLShapeScript;
import to.l;
import u6.b;
import z6.k0;
/* compiled from: TuneProcess.java */
/* loaded from: classes2.dex */
public class d extends s7.a {
    private c7.d A;

    /* renamed from: t  reason: collision with root package name */
    private c7.d f51841t;

    /* renamed from: u  reason: collision with root package name */
    private k0 f51842u;

    /* renamed from: v  reason: collision with root package name */
    private y6.b f51843v;

    /* renamed from: w  reason: collision with root package name */
    private com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.c f51844w;

    /* renamed from: y  reason: collision with root package name */
    private y6.b f51846y;

    /* renamed from: z  reason: collision with root package name */
    private GDLShapeScript f51847z;
    private boolean B = false;

    /* renamed from: x  reason: collision with root package name */
    private ColorMatrix f51845x = new ColorMatrix();

    @Override // s7.a, d7.b
    public void c() {
        super.c();
        y6.b bVar = this.f51843v;
        if (bVar != null) {
            bVar.d();
        }
        y6.b bVar2 = this.f51846y;
        if (bVar2 != null) {
            bVar2.d();
        }
    }

    @Override // s7.a
    public void g(com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler.b bVar) {
        this.f51844w = (com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.c) bVar.e(com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.c.class);
    }

    @Override // s7.a
    public void h() {
        super.h();
    }

    @Override // s7.a
    protected void j() {
        this.B = false;
        float[] fArr = c7.d.f7958o;
        this.f51841t = new c7.d(fArr, true);
        this.f51842u = new k0();
        this.f51847z = new GDLShapeScript();
        this.A = new c7.d(fArr, true);
    }

    @l
    public void onMassageEvent(b.C0716b c0716b) {
    }

    @Override // s7.a
    public x6.a p(x6.a aVar) {
        if (!this.f51844w.hasNonDefaults()) {
            if (this.f51843v != null) {
                l().a(this.f51843v);
                this.f51843v = null;
            }
            return aVar;
        }
        if (o()) {
            y6.b c10 = l().c(this.f51843v, this.f52286e, this.f52287f);
            this.f51843v = c10;
            c10.F();
            this.f51841t.j(this.f51842u);
            this.f51842u.q(aVar);
            this.f51842u.v(this.f51844w.p());
            this.f51842u.r(this.f51844w.D());
            this.f51842u.s(this.f51844w.A());
            this.f51842u.w(w7.c.a(this.f51844w, this.f51845x));
            GLES20.glDrawArrays(5, 0, 4);
            this.f51841t.i();
            this.f51843v.I();
            if (this.f52295n) {
                aVar.d();
            }
            r();
        }
        y6.b bVar = this.f51843v;
        if (bVar != null) {
            return bVar;
        }
        return aVar;
    }

    @l(sticky = true)
    public void onMassageEvent(b.c cVar) {
        h();
    }
}
