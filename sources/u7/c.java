package u7;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.opengl.GLES20;
import android.view.View;
import com.cv.lufick.common.helper.k2;
import com.cv.lufick.common.helper.w4;
import com.cv.lufick.editor.docscannereditor.ext.external.executor.platform.newscrt.scrt.GDLShapeScript;
import com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.l;
import com.mikepenz.community_material_typeface_library.CommunityMaterial;
import u6.c;
import z6.o;
import z6.q;
import z6.s;
import z6.u;
/* compiled from: BlendSurface.java */
/* loaded from: classes2.dex */
public class c extends v7.a {
    private u A;
    private s B;
    private o C;
    private q D;
    s7.b E;
    com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.e F;
    l G;
    private GDLShapeScript H;
    private c7.d I;
    private y6.b J;

    /* renamed from: q  reason: collision with root package name */
    private float[] f53457q;

    /* renamed from: r  reason: collision with root package name */
    private float[] f53458r;

    /* renamed from: s  reason: collision with root package name */
    private float[] f53459s;

    /* renamed from: t  reason: collision with root package name */
    private g7.c f53460t;

    /* renamed from: u  reason: collision with root package name */
    private Rect f53461u;

    /* renamed from: v  reason: collision with root package name */
    private boolean f53462v;

    /* renamed from: w  reason: collision with root package name */
    private com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.a f53463w;

    /* renamed from: x  reason: collision with root package name */
    private d7.c f53464x;

    /* renamed from: y  reason: collision with root package name */
    private y6.c f53465y;

    /* renamed from: z  reason: collision with root package name */
    private y6.c f53466z;

    public c(Context context, com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.a aVar) {
        super(context);
        this.f53457q = new float[]{0.0f, 0.0f, 0.0f, 1.0f, 1.0f, 0.0f, 1.0f, 1.0f};
        this.f53458r = new float[8];
        this.f53459s = new float[8];
        this.f53460t = g7.c.M();
        this.f53461u = new Rect();
        this.f53462v = false;
        this.f53463w = aVar;
        setWillDrawUi(false);
        this.E = new s7.b();
    }

    public static boolean w(int i10, int i11, int i12) {
        if (i10 >= i11 && i10 <= i12) {
            return true;
        }
        return false;
    }

    private Bitmap y(i7.d dVar, float f10, float f11) {
        int[] r12;
        Bitmap bitmap;
        try {
            int i10 = (int) w4.r1((int) f10, (int) f11, 1200, 1200)[0];
            bitmap = (Bitmap) com.bumptech.glide.b.u(getContext()).c().O0(Integer.valueOf(dVar.g())).c().c0(i10, r3).o(k2.b(CommunityMaterial.Icon2.cmd_image_broken)).U0(i10, r3).get();
        } catch (Exception e10) {
            o6.a.h(e10);
            bitmap = null;
        }
        if (bitmap == null) {
            return z7.d.H1(CommunityMaterial.Icon2.cmd_image_broken_variant, 500, 200, -7829368);
        }
        return bitmap;
    }

    private void z() {
        i7.d e10 = this.f53463w.e();
        if (!i7.d.f44909f.equals(e10)) {
            g7.c h10 = this.F.h(g7.c.I());
            Bitmap y10 = y(e10, h10.width(), h10.height());
            h10.N();
            this.f53465y.A(y10);
            this.f53461u.set(0, 0, y10.getWidth(), y10.getHeight());
            Rect rect = this.f53461u;
            rect.offsetTo(-rect.centerX(), -this.f53461u.centerY());
            this.f53462v = true;
            u();
        }
    }

    public void A(x6.a aVar, y6.c cVar) {
        int identity = this.f53463w.a().getIdentity();
        if (w(identity, 1, 6)) {
            if (this.A == null) {
                this.A = new u();
            }
            this.f53464x.j(this.A);
            this.A.q(aVar);
            this.A.s(this.f53463w.a().getIdentity());
            this.A.r(cVar);
            this.A.t(this.f53463w.getIntensity());
        } else if (w(identity, 7, 12)) {
            if (this.B == null) {
                this.B = new s();
            }
            this.f53464x.j(this.B);
            this.B.q(aVar);
            this.B.s(this.f53463w.a().getIdentity());
            this.B.r(cVar);
            this.B.t(this.f53463w.getIntensity());
        } else if (w(identity, 13, 18)) {
            if (this.C == null) {
                this.C = new o();
            }
            this.f53464x.j(this.C);
            this.C.q(aVar);
            this.C.s(this.f53463w.a().getIdentity());
            this.C.r(cVar);
            this.C.t(this.f53463w.getIntensity());
        } else {
            if (this.D == null) {
                this.D = new q();
            }
            this.f53464x.j(this.D);
            this.D.q(aVar);
            this.D.s(this.f53463w.a().getIdentity());
            this.D.r(cVar);
            this.D.t(this.f53463w.getIntensity());
        }
    }

    @Override // v7.a, v7.b
    public boolean b(l7.c cVar) {
        return false;
    }

    @Override // v7.a, v7.b
    public boolean f(l7.c cVar) {
        return false;
    }

    public g7.c getVisibleImageRegionGl() {
        return this.f14158a.H(this.f53885f, g7.c.I());
    }

    public g7.c getVisibleImageRegionUi() {
        return this.f14158a.H(this.f53886g, g7.c.I());
    }

    @Override // v7.b
    public boolean h() {
        return true;
    }

    @Override // com.cv.lufick.editor.docscannereditor.ext.internal.cmp.componentview.abstractview.b, com.cv.lufick.editor.docscannereditor.ext.internal.cmp.componentview.b
    public void i(Canvas canvas) {
        super.i(canvas);
    }

    @Override // android.view.View
    public boolean isEnabled() {
        View view = (View) getParent();
        if (view != null && view.isEnabled() && super.isEnabled()) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.cv.lufick.editor.docscannereditor.ext.internal.cmp.componentview.abstractview.b
    public void k(com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler.b bVar) {
        super.k(bVar);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(ObjectAnimator.ofFloat(this, "alpha", 0.0f, 1.0f), ObjectAnimator.ofFloat(this, "scaleX", 0.0f, 1.0f), ObjectAnimator.ofFloat(this, "scaleY", 0.0f, 1.0f));
        animatorSet.start();
        this.F = (com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.e) bVar.e(com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.e.class);
        this.G = (l) bVar.e(l.class);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.cv.lufick.editor.docscannereditor.ext.internal.cmp.componentview.abstractview.b
    public void l(com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler.b bVar) {
        super.l(bVar);
    }

    @to.l(sticky = true)
    public void onMassageEvent(c.a aVar) {
        this.f53462v = false;
        u();
    }

    @Override // v7.a
    public void r() {
        this.f53464x = new d7.c(c7.d.f7958o, false);
        y6.c cVar = new y6.c();
        this.f53465y = cVar;
        cVar.t(9729, 33071);
        y6.c cVar2 = new y6.c();
        this.f53466z = cVar2;
        cVar2.t(9729, 33071);
        this.H = new GDLShapeScript();
        this.I = new c7.d(false);
    }

    @Override // v7.a
    protected void t(x6.a aVar) {
        if (!this.f53462v) {
            z();
        }
        if (s()) {
            if (!i7.d.f44909f.equals(this.f53463w.e())) {
                x(aVar);
            }
        } else if (!i7.d.f44909f.equals(this.f53463w.e())) {
            g7.c visibleImageRegionGl = getVisibleImageRegionGl();
            this.f53460t.U(visibleImageRegionGl);
            visibleImageRegionGl.N();
            this.f53460t.m(this.f53459s);
            System.arraycopy(this.f53459s, 0, this.f53458r, 0, 8);
            c7.d.k(this.f53459s, this.f53887h.width(), this.f53887h.height());
            c7.d.m(this.f53458r, this.f53887h.width(), this.f53887h.height());
            this.f53464x.m(this.f53458r, this.f53457q, this.f53459s);
            A(aVar, this.f53465y);
            GLES20.glDrawArrays(5, 0, 4);
            this.f53464x.i();
        }
    }

    @Override // v7.a
    public void u() {
        super.u();
    }

    public void x(x6.a aVar) {
        Rect a10 = this.E.a(this.G, this.F);
        y6.b bVar = (y6.b) aVar;
        bVar.I();
        Bitmap y10 = y(this.f53463w.e(), a10.width(), a10.height());
        Rect rect = new Rect();
        rect.set(0, 0, y10.getWidth(), y10.getHeight());
        rect.offsetTo(-rect.centerX(), -rect.centerY());
        this.f53466z.A(y10);
        y6.b c10 = getTexturePool().c(this.J, a10.width(), a10.height());
        this.J = c10;
        c10.F();
        g7.c cVar = new g7.c(a10);
        cVar.offsetTo(-rect.centerX(), -rect.centerY());
        cVar.m(this.f53459s);
        cVar.N();
        System.arraycopy(this.f53459s, 0, this.f53458r, 0, 8);
        c7.d.k(this.f53459s, a10.width(), a10.height());
        c7.d.m(this.f53458r, a10.width(), a10.height());
        this.f53464x.m(this.f53458r, this.f53457q, this.f53459s);
        A(aVar, this.f53466z);
        GLES20.glDrawArrays(5, 0, 4);
        this.f53464x.i();
        this.J.I();
        bVar.G(true);
        this.I.j(this.H);
        this.H.q(this.J);
        GLES20.glDrawArrays(5, 0, 4);
        this.I.i();
        if (s()) {
            getTexturePool().a(this.J);
            this.J = null;
            bVar.G(false);
        }
    }

    @to.l(sticky = true)
    public void onMassageEvent(c.C0717c c0717c) {
        u();
    }

    @to.l(sticky = true)
    public void onMassageEvent(c.b bVar) {
        u();
    }

    @Override // v7.a, v7.b
    public void setImageRect(Rect rect) {
    }
}
