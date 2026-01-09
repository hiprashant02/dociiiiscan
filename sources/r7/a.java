package r7;

import android.graphics.Bitmap;
import android.opengl.GLES20;
import com.cv.lufick.editor.docscannereditor.ext.external.executor.platform.newscrt.scrt.GDLShapeScript;
import com.cv.lufick.editor.docscannereditor.ext.internal.cmp.cmpenum.BlendTextureEnum;
import com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.model.DocColorState;
import com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.model.enm.ColorOptionEnum;
import com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.n;
import to.l;
import u6.f;
import z6.c0;
import z6.e;
import z6.e0;
import z6.g;
import z6.i;
import z6.k;
import z6.m;
import z6.m0;
import z6.o0;
import z6.q0;
import z6.s0;
/* compiled from: DocColorProcess.java */
/* loaded from: classes2.dex */
public class a extends s7.a {
    private e A;
    private z6.a B;
    private q0 C;
    private o0 D;
    private y6.b E;
    private y6.b F;
    private y6.b G;
    private y6.b H;
    private c0 I;
    private e0 J;
    private s0 L;
    private m0 M;
    private i N;
    private g O;

    /* renamed from: t  reason: collision with root package name */
    private n f51818t;

    /* renamed from: u  reason: collision with root package name */
    private DocColorState f51819u;

    /* renamed from: v  reason: collision with root package name */
    private c7.d f51820v;

    /* renamed from: w  reason: collision with root package name */
    private GDLShapeScript f51821w;

    /* renamed from: x  reason: collision with root package name */
    private m f51822x;

    /* renamed from: y  reason: collision with root package name */
    private k f51823y;

    /* renamed from: z  reason: collision with root package name */
    private z6.c f51824z;
    public boolean K = false;
    public boolean P = false;

    private y6.b G(y6.b bVar, x6.a aVar, x6.a aVar2) {
        bVar.F();
        this.f51820v.j(this.D);
        this.D.q(aVar);
        this.D.r(aVar2);
        GLES20.glDrawArrays(5, 0, 4);
        this.f51820v.i();
        bVar.I();
        return bVar;
    }

    private y6.b I(y6.b bVar, x6.a aVar) {
        bVar.F();
        this.f51820v.j(this.J);
        this.J.q(aVar);
        this.J.r(1.0f / this.f51818t.A().width(), 1.0f / this.f51818t.A().height());
        this.J.s(this.f51819u.getIntensity());
        GLES20.glDrawArrays(5, 0, 4);
        this.f51820v.i();
        bVar.I();
        return bVar;
    }

    private y6.b J(y6.b bVar, x6.a aVar) {
        bVar.F();
        this.f51820v.j(this.f51821w);
        this.f51821w.q(aVar);
        GLES20.glDrawArrays(5, 0, 4);
        this.f51820v.i();
        bVar.I();
        return bVar;
    }

    private void K() {
        this.E = l().c(this.E, this.f52286e, this.f52287f);
        this.F = l().c(this.F, this.f52286e, this.f52287f);
        this.G = l().c(this.G, this.f52286e, this.f52287f);
    }

    private y6.b L(y6.b bVar, x6.a aVar) {
        bVar.F();
        this.f51820v.j(this.I);
        this.I.q(aVar);
        this.I.r(1.0f / aVar.n(), 1.0f / aVar.l());
        this.I.s(0.01f);
        GLES20.glDrawArrays(5, 0, 4);
        this.f51820v.i();
        bVar.I();
        return bVar;
    }

    public y6.b A(y6.b bVar, x6.a aVar, x6.a aVar2) {
        bVar.F();
        this.f51820v.j(this.B);
        this.B.q(aVar);
        this.B.r(aVar2);
        if (this.P) {
            this.B.s(1);
        } else {
            this.B.s(0);
        }
        GLES20.glDrawArrays(5, 0, 4);
        this.f51820v.i();
        bVar.I();
        return bVar;
    }

    public y6.b B(y6.b bVar, x6.a aVar) {
        bVar.F();
        this.f51820v.j(this.f51824z);
        this.f51824z.q(aVar);
        GLES20.glDrawArrays(5, 0, 4);
        this.f51820v.i();
        bVar.I();
        return bVar;
    }

    public y6.b C(y6.b bVar, x6.a aVar, float f10, float f11) {
        bVar.F();
        this.f51820v.j(this.A);
        this.A.q(aVar);
        this.A.s(f10);
        this.A.r(f11);
        GLES20.glDrawArrays(5, 0, 4);
        this.f51820v.i();
        bVar.I();
        return bVar;
    }

    public y6.b D(y6.b bVar, x6.a aVar, float f10) {
        bVar.F();
        this.f51820v.j(this.O);
        this.O.q(f10);
        this.O.r(aVar);
        GLES20.glDrawArrays(5, 0, 4);
        this.f51820v.i();
        bVar.I();
        return bVar;
    }

    public y6.b E(y6.b bVar, x6.a aVar, float f10) {
        bVar.F();
        this.f51820v.j(this.N);
        this.N.q(f10);
        this.N.r(aVar);
        GLES20.glDrawArrays(5, 0, 4);
        this.f51820v.i();
        bVar.I();
        return bVar;
    }

    public y6.b F(y6.b bVar, x6.a aVar, float f10) {
        bVar.F();
        this.f51820v.j(this.M);
        this.M.q(f10);
        this.M.r(aVar);
        GLES20.glDrawArrays(5, 0, 4);
        this.f51820v.i();
        bVar.I();
        return bVar;
    }

    public y6.b H(y6.b bVar, x6.a aVar) {
        bVar.F();
        this.f51820v.j(this.C);
        this.C.q(aVar);
        GLES20.glDrawArrays(5, 0, 4);
        this.f51820v.i();
        bVar.I();
        return bVar;
    }

    public y6.b M(x6.a aVar) {
        y6.b F = F(this.E, aVar, this.f51819u.glslIntensity1 + 1.0f);
        this.E = F;
        return F;
    }

    public y6.b N(x6.a aVar) {
        y6.b T = T(this.E, L(this.G, aVar));
        this.E = T;
        return T;
    }

    public y6.b O(x6.a aVar) {
        y6.b R = R(this.E, B(this.G, I(this.E, aVar)));
        this.E = R;
        return R;
    }

    public y6.b P(x6.a aVar) {
        y6.b C;
        y6.b B = B(this.G, aVar);
        float intensity = this.f51819u.getIntensity();
        if (this.f52295n) {
            C = C((y6.b) aVar, C(this.E, B, intensity / this.f52286e, 0.0f), 0.0f, intensity / this.f52287f);
        } else {
            C = C(this.F, C(this.E, B, intensity / this.f52286e, 0.0f), 0.0f, intensity / this.f52287f);
        }
        A(this.E, C, B);
        return this.E;
    }

    public y6.b Q(x6.a aVar) {
        H(this.E, aVar);
        float intensity = this.f51819u.getIntensity();
        if (this.f52295n) {
            C(this.G, this.E, intensity / this.f52286e, 0.0f);
            C(this.F, this.G, 0.0f, intensity / this.f52287f);
        } else {
            C(this.G, this.E, intensity / this.f52286e, 0.0f);
            C(this.F, this.G, 0.0f, intensity / this.f52287f);
        }
        A(this.G, this.F, this.E);
        G(this.E, aVar, this.G);
        return this.E;
    }

    public y6.b R(y6.b bVar, x6.a aVar) {
        int identity = BlendTextureEnum.SCREEN.getIdentity();
        y6.b V = V(bVar, aVar, V(bVar, aVar, null, identity), identity);
        BlendTextureEnum blendTextureEnum = BlendTextureEnum.MULTIPLY;
        y6.b V2 = V(bVar, V, null, blendTextureEnum.getIdentity());
        V(bVar, V2, V(bVar, V2, V, blendTextureEnum.getIdentity()), blendTextureEnum.getIdentity());
        return bVar;
    }

    public y6.b S(x6.a aVar) {
        y6.b B = B(this.E, aVar);
        this.E = B;
        return B;
    }

    public y6.b T(y6.b bVar, x6.a aVar) {
        int identity = BlendTextureEnum.SCREEN.getIdentity();
        float intensity = this.f51819u.getIntensity();
        y6.b V = V(bVar, aVar, V(bVar, aVar, null, identity), identity);
        BlendTextureEnum blendTextureEnum = BlendTextureEnum.MULTIPLY;
        y6.b V2 = V(bVar, V, null, blendTextureEnum.getIdentity());
        y6.b V3 = V(bVar, V2, V(bVar, V2, V, blendTextureEnum.getIdentity()), blendTextureEnum.getIdentity());
        if (intensity > 1.0f) {
            V3 = V(bVar, V2, V3, blendTextureEnum.getIdentity());
        }
        if (intensity > 2.0f) {
            V3 = V(bVar, V2, V3, blendTextureEnum.getIdentity());
        }
        if (intensity > 3.0f) {
            V3 = V(bVar, V2, V3, blendTextureEnum.getIdentity());
        }
        if (intensity > 4.0f) {
            V3 = V(bVar, V2, V3, blendTextureEnum.getIdentity());
        }
        if (intensity > 5.0f) {
            V(bVar, V2, V3, blendTextureEnum.getIdentity());
        }
        return bVar;
    }

    public y6.b U(x6.a aVar) {
        y6.b D = D(this.E, aVar, this.f51819u.intensity);
        this.E = D;
        y6.b E = E(this.G, D, this.f51819u.intensity2 + 1.0f);
        this.G = E;
        y6.b F = F(this.E, E, this.f51819u.intensity3 + 1.0f);
        this.E = F;
        return F;
    }

    public y6.b V(y6.b bVar, x6.a aVar, x6.a aVar2, int i10) {
        bVar.G(false);
        this.f51820v.j(this.f51823y);
        this.f51823y.q(aVar);
        this.f51823y.s(i10);
        if (aVar2 == null) {
            this.f51823y.r(aVar);
        } else {
            this.f51823y.r(aVar2);
        }
        this.f51823y.t(1.0f);
        GLES20.glDrawArrays(5, 0, 4);
        this.f51820v.i();
        bVar.I();
        this.G.F();
        this.f51820v.j(this.f51821w);
        this.f51821w.q(bVar);
        GLES20.glDrawArrays(5, 0, 4);
        this.f51820v.i();
        this.G.I();
        return this.G;
    }

    public void W(DocColorState docColorState) {
        this.f51819u = docColorState;
    }

    @Override // s7.a, d7.b
    public void c() {
        super.c();
        y6.b bVar = this.E;
        if (bVar != null) {
            bVar.d();
        }
        y6.b bVar2 = this.F;
        if (bVar2 != null) {
            bVar2.d();
        }
        y6.b bVar3 = this.G;
        if (bVar3 != null) {
            bVar3.d();
        }
    }

    @Override // s7.a
    public void g(com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler.b bVar) {
        this.f51818t = (n) bVar.g(n.class);
        if (!this.K) {
            this.f51819u = (DocColorState) bVar.e(DocColorState.class);
        }
    }

    @Override // s7.a
    public void h() {
        super.h();
    }

    @Override // s7.a
    public void j() {
        this.f51820v = new c7.d(c7.d.f7958o, false);
        this.f51821w = new GDLShapeScript();
        this.f51823y = new k();
        this.I = new c0();
        this.f51822x = new m();
        this.J = new e0();
        this.f51824z = new z6.c();
        this.A = new e();
        this.B = new z6.a();
        this.C = new q0();
        this.D = new o0();
        this.L = new s0();
        this.M = new m0();
        this.N = new i();
        this.O = new g();
    }

    @l(sticky = true)
    public void onMassageEvent(f.a aVar) {
        h();
    }

    @Override // s7.a
    public x6.a p(x6.a aVar) {
        if (aVar == null && this.K) {
            Bitmap p10 = com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.l.p();
            y6.c cVar = new y6.c();
            cVar.t(9729, 33071);
            cVar.A(p10);
            y6.b c10 = l().c(this.H, this.f52286e, this.f52287f);
            this.H = c10;
            c10.F();
            this.f51820v.j(this.f51821w);
            this.f51821w.q(cVar);
            GLES20.glDrawArrays(5, 0, 4);
            this.f51820v.i();
            this.H.I();
            cVar.d();
            aVar = this.H;
        }
        ColorOptionEnum currentMode = this.f51819u.getCurrentMode();
        if (currentMode == ColorOptionEnum.ORIGINAL) {
            return aVar;
        }
        if (o()) {
            K();
            if (currentMode == ColorOptionEnum.BW) {
                this.E = P(aVar);
            } else if (currentMode == ColorOptionEnum.BW1) {
                this.E = N(aVar);
            } else if (currentMode == ColorOptionEnum.BW2) {
                this.E = O(aVar);
            } else if (currentMode == ColorOptionEnum.COLOR1) {
                this.E = Q(aVar);
            } else if (currentMode == ColorOptionEnum.GRAY) {
                this.E = S(aVar);
            } else if (currentMode == ColorOptionEnum.NATIVE_COLOR_BRIGHTNESS_FILTER) {
                this.E = M(aVar);
            } else if (currentMode == ColorOptionEnum.SIMPLE_COLOR_FILTER) {
                this.E = U(aVar);
            } else {
                this.E = J(this.E, aVar);
            }
            if (this.f52295n) {
                aVar.d();
            }
            l().a(this.F);
            this.F = null;
            l().a(this.G);
            this.G = null;
            r();
        }
        return this.E;
    }
}
