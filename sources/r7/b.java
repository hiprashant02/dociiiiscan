package r7;

import android.opengl.GLES20;
import com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.i;
import to.l;
import u6.i;
import z6.a0;
/* compiled from: FilterProcess.java */
/* loaded from: classes2.dex */
public class b extends s7.a {

    /* renamed from: t  reason: collision with root package name */
    private c7.d f51825t;

    /* renamed from: u  reason: collision with root package name */
    private a0 f51826u;

    /* renamed from: v  reason: collision with root package name */
    private y6.b f51827v;

    /* renamed from: w  reason: collision with root package name */
    private y6.c f51828w;

    /* renamed from: x  reason: collision with root package name */
    private q7.b f51829x = null;

    /* renamed from: y  reason: collision with root package name */
    private i f51830y;

    @Override // s7.a, d7.b
    public void c() {
        super.c();
        y6.b bVar = this.f51827v;
        if (bVar != null) {
            bVar.d();
        }
    }

    @Override // s7.a
    public void g(com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler.b bVar) {
        this.f51830y = (i) bVar.e(i.class);
    }

    @Override // s7.a
    public void h() {
        super.h();
    }

    @Override // s7.a
    protected void j() {
        this.f51825t = new c7.d(c7.d.f7958o, false);
        this.f51826u = new a0();
        y6.c cVar = new y6.c();
        this.f51828w = cVar;
        cVar.t(9728, 33071);
    }

    @l(sticky = true)
    public void onMassageEvent(i.a aVar) {
        h();
    }

    @Override // s7.a
    public x6.a p(x6.a aVar) {
        q7.b a10 = this.f51830y.a();
        q7.b bVar = this.f51829x;
        if (bVar == null || !bVar.equals(a10)) {
            if (a10 instanceof q7.c) {
                this.f51829x = a10;
                this.f51828w.A(((q7.c) a10).m());
                h();
            } else {
                this.f51829x = null;
            }
        }
        if (o()) {
            if (this.f51829x instanceof q7.c) {
                y6.b c10 = l().c(this.f51827v, this.f52286e, this.f52287f);
                this.f51827v = c10;
                q7.c cVar = (q7.c) this.f51829x;
                c10.F();
                this.f51826u.n(aVar.p());
                this.f51825t.j(this.f51826u);
                this.f51826u.t(cVar.p());
                this.f51826u.v(cVar.l());
                this.f51826u.r(cVar.z());
                this.f51826u.u(this.f51830y.getIntensity());
                this.f51826u.q(aVar);
                this.f51826u.s(this.f51828w);
                GLES20.glDrawArrays(5, 0, 4);
                this.f51825t.i();
                this.f51827v.I();
                if (this.f52295n) {
                    aVar.d();
                }
            }
            r();
        }
        if (this.f51829x != null) {
            return this.f51827v;
        }
        return aVar;
    }
}
