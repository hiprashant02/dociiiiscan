package lf;

import com.lowagie.text.pdf.w0;
import java.util.ArrayList;
import java.util.List;
import java.util.Stack;
/* compiled from: MetaState.java */
/* loaded from: classes4.dex */
public class g {

    /* renamed from: a  reason: collision with root package name */
    public Stack<g> f48496a;

    /* renamed from: b  reason: collision with root package name */
    public List<Object> f48497b;

    /* renamed from: c  reason: collision with root package name */
    public sj.c f48498c;

    /* renamed from: d  reason: collision with root package name */
    public f f48499d;

    /* renamed from: e  reason: collision with root package name */
    public b f48500e;

    /* renamed from: f  reason: collision with root package name */
    public d f48501f;

    /* renamed from: g  reason: collision with root package name */
    public sj.a f48502g;

    /* renamed from: h  reason: collision with root package name */
    public sj.a f48503h;

    /* renamed from: i  reason: collision with root package name */
    public int f48504i;

    /* renamed from: j  reason: collision with root package name */
    public int f48505j;

    /* renamed from: k  reason: collision with root package name */
    public int f48506k;

    /* renamed from: l  reason: collision with root package name */
    public int f48507l;

    /* renamed from: m  reason: collision with root package name */
    public int f48508m;

    /* renamed from: n  reason: collision with root package name */
    public int f48509n;

    /* renamed from: o  reason: collision with root package name */
    public int f48510o;

    /* renamed from: p  reason: collision with root package name */
    public int f48511p;

    /* renamed from: q  reason: collision with root package name */
    public float f48512q;

    /* renamed from: r  reason: collision with root package name */
    public float f48513r;

    public g() {
        this.f48502g = sj.a.f52490e;
        this.f48503h = sj.a.f52498m;
        this.f48504i = 2;
        this.f48505j = 1;
        this.f48506k = 1;
        this.f48496a = new Stack<>();
        this.f48497b = new ArrayList();
        this.f48498c = new sj.c(0, 0);
        this.f48499d = new f();
        this.f48500e = new b();
        this.f48501f = new d();
    }

    public void A(int i10) {
        this.f48509n = i10;
    }

    public void B(int i10) {
        this.f48505j = i10;
    }

    public void C(float f10) {
        this.f48512q = f10;
    }

    public void D(float f10) {
        this.f48513r = f10;
    }

    public void E(int i10) {
        this.f48507l = i10;
    }

    public float F(float f10) {
        double d10;
        if (this.f48513r < 0.0f) {
            f10 = -f10;
        }
        if (this.f48512q < 0.0f) {
            d10 = 3.141592653589793d - f10;
        } else {
            d10 = f10;
        }
        return (float) d10;
    }

    public float G(int i10) {
        return ((i10 - this.f48508m) * this.f48512q) / this.f48510o;
    }

    public float H(int i10) {
        return (1.0f - ((i10 - this.f48509n) / this.f48511p)) * this.f48513r;
    }

    public void a(e eVar) {
        for (int i10 = 0; i10 < this.f48497b.size(); i10++) {
            if (this.f48497b.get(i10) == null) {
                this.f48497b.set(i10, eVar);
                return;
            }
        }
        this.f48497b.add(eVar);
    }

    public void b(w0 w0Var) {
        int size = this.f48496a.size();
        while (true) {
            int i10 = size - 1;
            if (size > 0) {
                w0Var.h0();
                size = i10;
            } else {
                return;
            }
        }
    }

    public void c(int i10) {
        this.f48497b.set(i10, null);
    }

    public int d() {
        return this.f48504i;
    }

    public sj.a e() {
        return this.f48502g;
    }

    public b f() {
        return this.f48500e;
    }

    public d g() {
        return this.f48501f;
    }

    public f h() {
        return this.f48499d;
    }

    public sj.c i() {
        return this.f48498c;
    }

    public sj.a j() {
        return this.f48503h;
    }

    public boolean k() {
        if (this.f48506k == 0) {
            return true;
        }
        return false;
    }

    public int l() {
        return this.f48505j;
    }

    public int m() {
        return this.f48507l;
    }

    public void n(int i10, w0 w0Var) {
        int max;
        if (i10 < 0) {
            max = Math.min(-i10, this.f48496a.size());
        } else {
            max = Math.max(this.f48496a.size() - i10, 0);
        }
        if (max == 0) {
            return;
        }
        g gVar = null;
        while (true) {
            int i11 = max - 1;
            if (max != 0) {
                w0Var.h0();
                gVar = this.f48496a.pop();
                max = i11;
            } else {
                y(gVar);
                return;
            }
        }
    }

    public void o(w0 w0Var) {
        w0Var.m0();
        this.f48496a.push(new g(this));
    }

    public void p(int i10, w0 w0Var) {
        e eVar = (e) this.f48497b.get(i10);
        if (eVar == null) {
            return;
        }
        int a10 = eVar.a();
        if (a10 != 1) {
            if (a10 != 2) {
                if (a10 == 3) {
                    this.f48501f = (d) eVar;
                    return;
                }
                return;
            }
            b bVar = (b) eVar;
            this.f48500e = bVar;
            int c10 = bVar.c();
            if (c10 == 0) {
                w0Var.r0(this.f48500e.b());
                return;
            } else if (c10 == 2) {
                w0Var.r0(this.f48502g);
                return;
            } else {
                return;
            }
        }
        f fVar = (f) eVar;
        this.f48499d = fVar;
        int d10 = fVar.d();
        if (d10 != 5) {
            w0Var.t0(this.f48499d.b());
            w0Var.E0(Math.abs((this.f48499d.c() * this.f48512q) / this.f48510o));
            if (d10 != 1) {
                if (d10 != 2) {
                    if (d10 != 3) {
                        if (d10 != 4) {
                            w0Var.A0(0.0f);
                            return;
                        } else {
                            w0Var.F0("[9 3 3 3 3 3]0 d\n");
                            return;
                        }
                    }
                    w0Var.F0("[9 6 3 6]0 d\n");
                    return;
                }
                w0Var.B0(3.0f, 0.0f);
                return;
            }
            w0Var.C0(18.0f, 6.0f, 0.0f);
        }
    }

    public void q(int i10) {
        this.f48504i = i10;
    }

    public void r(sj.a aVar) {
        this.f48502g = aVar;
    }

    public void s(sj.c cVar) {
        this.f48498c = cVar;
    }

    public void t(sj.a aVar) {
        this.f48503h = aVar;
    }

    public void u(int i10) {
        this.f48510o = i10;
    }

    public void v(int i10) {
        this.f48511p = i10;
    }

    public void w(w0 w0Var) {
        if (this.f48506k == 0) {
            this.f48506k = 1;
            w0Var.D0(1);
        }
    }

    public void x(w0 w0Var) {
        if (this.f48506k != 0) {
            this.f48506k = 0;
            w0Var.D0(0);
        }
    }

    public void y(g gVar) {
        this.f48496a = gVar.f48496a;
        this.f48497b = gVar.f48497b;
        this.f48498c = gVar.f48498c;
        this.f48499d = gVar.f48499d;
        this.f48500e = gVar.f48500e;
        this.f48501f = gVar.f48501f;
        this.f48502g = gVar.f48502g;
        this.f48503h = gVar.f48503h;
        this.f48504i = gVar.f48504i;
        this.f48505j = gVar.f48505j;
        this.f48507l = gVar.f48507l;
        this.f48506k = gVar.f48506k;
        this.f48508m = gVar.f48508m;
        this.f48509n = gVar.f48509n;
        this.f48510o = gVar.f48510o;
        this.f48511p = gVar.f48511p;
        this.f48512q = gVar.f48512q;
        this.f48513r = gVar.f48513r;
    }

    public void z(int i10) {
        this.f48508m = i10;
    }

    public g(g gVar) {
        this.f48502g = sj.a.f52490e;
        this.f48503h = sj.a.f52498m;
        this.f48504i = 2;
        this.f48505j = 1;
        this.f48506k = 1;
        y(gVar);
    }
}
