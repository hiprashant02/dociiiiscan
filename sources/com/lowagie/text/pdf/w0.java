package com.lowagie.text.pdf;

import com.ironsource.b9;
import com.ironsource.cc;
import com.lowagie.text.DocumentException;
import com.lowagie.text.exceptions.IllegalPdfSyntaxException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.opencv.android.LoaderCallbackInterface;
/* compiled from: PdfContentByte.java */
/* loaded from: classes4.dex */
public class w0 {

    /* renamed from: m  reason: collision with root package name */
    private static final float[] f30003m = {0.0f, 0.0f, 0.0f, 1.0f, 1.0f, 0.0f, 1.0f, 1.0f};

    /* renamed from: n  reason: collision with root package name */
    private static final Map<a2, String> f30004n;

    /* renamed from: b  reason: collision with root package name */
    protected q3 f30006b;

    /* renamed from: c  reason: collision with root package name */
    protected e1 f30007c;

    /* renamed from: i  reason: collision with root package name */
    protected List<Integer> f30013i;

    /* renamed from: a  reason: collision with root package name */
    protected e f30005a = new e();

    /* renamed from: d  reason: collision with root package name */
    protected a f30008d = new a();

    /* renamed from: e  reason: collision with root package name */
    protected List<a> f30009e = new ArrayList();

    /* renamed from: f  reason: collision with root package name */
    protected int f30010f = 10;

    /* renamed from: g  reason: collision with root package name */
    private int f30011g = 0;

    /* renamed from: h  reason: collision with root package name */
    private boolean f30012h = false;

    /* renamed from: j  reason: collision with root package name */
    private int f30014j = LoaderCallbackInterface.INIT_FAILED;

    /* renamed from: k  reason: collision with root package name */
    private int f30015k = LoaderCallbackInterface.INIT_FAILED;

    /* renamed from: l  reason: collision with root package name */
    private uj.e f30016l = null;

    static {
        HashMap hashMap = new HashMap();
        f30004n = hashMap;
        hashMap.put(a2.f29047e0, "/BPC ");
        hashMap.put(a2.M2, "/CS ");
        hashMap.put(a2.f29243u3, "/D ");
        hashMap.put(a2.f29255v3, "/DP ");
        hashMap.put(a2.N4, "/F ");
        hashMap.put(a2.Q5, "/H ");
        hashMap.put(a2.f29150m6, "/IM ");
        hashMap.put(a2.f29246u6, "/Intent ");
        hashMap.put(a2.f29258v6, "/I ");
        hashMap.put(a2.Ic, "/W ");
    }

    public w0(q3 q3Var) {
        if (q3Var != null) {
            this.f30006b = q3Var;
            this.f30007c = q3Var.e0();
        }
    }

    static void I(byte[] bArr, e eVar) {
        eVar.u(40);
        for (int i10 : bArr) {
            if (i10 != 12) {
                if (i10 != 13) {
                    if (i10 != 40 && i10 != 41 && i10 != 92) {
                        switch (i10) {
                            case 8:
                                eVar.q("\\b");
                                continue;
                            case 9:
                                eVar.q("\\t");
                                continue;
                            case 10:
                                eVar.q("\\n");
                                continue;
                            default:
                                eVar.u(i10);
                                continue;
                        }
                    } else {
                        eVar.u(92).u(i10);
                    }
                } else {
                    eVar.q("\\r");
                }
            } else {
                eVar.q("\\f");
            }
        }
        eVar.q(")");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static byte[] J(byte[] bArr) {
        e eVar = new e();
        I(bArr, eVar);
        return eVar.V();
    }

    private void X0(String str) {
        r rVar = this.f30008d.f30017a;
        if (rVar != null) {
            I(rVar.a(str, P().v()), this.f30005a);
            return;
        }
        throw new NullPointerException(p003if.a.a("font.and.size.must.be.set.before.writing.any.text"));
    }

    private void a(float f10, float f11, float f12, float f13) {
        if (f10 < 0.0f) {
            f10 = 0.0f;
        } else if (f10 > 1.0f) {
            f10 = 1.0f;
        }
        if (f11 < 0.0f) {
            f11 = 0.0f;
        } else if (f11 > 1.0f) {
            f11 = 1.0f;
        }
        if (f12 < 0.0f) {
            f12 = 0.0f;
        } else if (f12 > 1.0f) {
            f12 = 1.0f;
        }
        if (f13 < 0.0f) {
            f13 = 0.0f;
        } else if (f13 > 1.0f) {
            f13 = 1.0f;
        }
        this.f30005a.f(f10).c(' ').f(f11).c(' ').f(f12).c(' ').f(f13);
    }

    private void b(float f10, float f11, float f12) {
        rf.d.a(this.f30006b, 3, null);
        if (f10 < 0.0f) {
            f10 = 0.0f;
        } else if (f10 > 1.0f) {
            f10 = 1.0f;
        }
        if (f11 < 0.0f) {
            f11 = 0.0f;
        } else if (f11 > 1.0f) {
            f11 = 1.0f;
        }
        if (f12 < 0.0f) {
            f12 = 0.0f;
        } else if (f12 > 1.0f) {
            f12 = 1.0f;
        }
        this.f30005a.f(f10).c(' ').f(f11).c(' ').f(f12);
    }

    private void c(int i10, int i11, int i12) {
        b((i10 & LoaderCallbackInterface.INIT_FAILED) / 255.0f, (i11 & LoaderCallbackInterface.INIT_FAILED) / 255.0f, (i12 & LoaderCallbackInterface.INIT_FAILED) / 255.0f);
    }

    private void k0(p pVar) {
        if (this.f30014j != pVar.b()) {
            p1 p1Var = new p1();
            p1Var.I(pVar.b() / 255.0f);
            v0(p1Var);
            this.f30014j = pVar.b();
        }
        a aVar = this.f30008d;
        if (aVar != null) {
            aVar.f30026j = pVar;
        }
    }

    private void l0(p pVar) {
        if (this.f30015k != pVar.b()) {
            p1 p1Var = new p1();
            p1Var.J(pVar.b() / 255.0f);
            v0(p1Var);
            this.f30015k = pVar.b();
        }
        a aVar = this.f30008d;
        if (aVar != null) {
            aVar.f30027k = pVar;
        }
    }

    private void n(f2 f2Var) {
        this.f30005a.q("/OC ").r(O().g((a2) this.f30006b.y(f2Var, f2Var.b())[0], f2Var.b()).d()).q(" BDC").u(this.f30010f);
    }

    public static List<float[]> p(float f10, float f11, float f12, float f13, float f14, float f15) {
        float f16;
        float f17;
        float f18;
        float f19;
        int ceil;
        float f20;
        if (f10 > f12) {
            f17 = f10;
            f16 = f12;
        } else {
            f16 = f10;
            f17 = f12;
        }
        if (f13 > f11) {
            f19 = f11;
            f18 = f13;
        } else {
            f18 = f11;
            f19 = f13;
        }
        if (Math.abs(f15) <= 90.0f) {
            f20 = f15;
            ceil = 1;
        } else {
            ceil = (int) Math.ceil(Math.abs(f15) / 90.0f);
            f20 = f15 / ceil;
        }
        float f21 = (f16 + f17) / 2.0f;
        float f22 = (f18 + f19) / 2.0f;
        float f23 = (f17 - f16) / 2.0f;
        float f24 = (f19 - f18) / 2.0f;
        double d10 = 3.141592653589793d;
        double d11 = (float) ((f20 * 3.141592653589793d) / 360.0d);
        float abs = (float) Math.abs(((1.0d - Math.cos(d11)) * 1.3333333333333333d) / Math.sin(d11));
        ArrayList arrayList = new ArrayList();
        int i10 = 0;
        while (i10 < ceil) {
            float f25 = (float) (((f14 + (i10 * f20)) * d10) / 180.0d);
            i10++;
            double d12 = f25;
            float f26 = f22;
            float cos = (float) Math.cos(d12);
            double d13 = (float) (((f14 + (i10 * f20)) * d10) / 180.0d);
            float f27 = f21;
            float cos2 = (float) Math.cos(d13);
            float sin = (float) Math.sin(d12);
            float sin2 = (float) Math.sin(d13);
            if (f20 > 0.0f) {
                arrayList.add(new float[]{f27 + (f23 * cos), f26 - (f24 * sin), f27 + ((cos - (abs * sin)) * f23), f26 - ((sin + (cos * abs)) * f24), f27 + (((abs * sin2) + cos2) * f23), f26 - ((sin2 - (abs * cos2)) * f24), f27 + (cos2 * f23), f26 - (sin2 * f24)});
            } else {
                arrayList.add(new float[]{f27 + (f23 * cos), f26 - (f24 * sin), f27 + ((cos + (abs * sin)) * f23), f26 - ((sin - (cos * abs)) * f24), f27 + ((cos2 - (abs * sin2)) * f23), f26 - (((abs * cos2) + sin2) * f24), f27 + (cos2 * f23), f26 - (sin2 * f24)});
            }
            f22 = f26;
            f21 = f27;
            d10 = 3.141592653589793d;
        }
        return arrayList;
    }

    private boolean x(sj.a aVar, sj.a aVar2) {
        if (aVar == null && aVar2 == null) {
            return true;
        }
        if (aVar != null && aVar2 != null) {
            if (aVar instanceof p) {
                return aVar.equals(aVar2);
            }
            return aVar2.equals(aVar);
        }
        return false;
    }

    public t2 A(float f10, float f11, float f12, float f13) {
        r();
        if (f12 != 0.0f && f13 != 0.0f) {
            t2 t2Var = new t2(this.f30006b);
            t2Var.s1(f10);
            t2Var.q1(f11);
            t2Var.z1(f12);
            t2Var.A1(f13);
            this.f30006b.w(t2Var);
            return t2Var;
        }
        throw new RuntimeException(p003if.a.a("xstep.or.ystep.can.not.be.zero"));
    }

    public void A0(float f10) {
        this.f30005a.q("[] ").f(f10).q(" d").u(this.f30010f);
    }

    public m3 B(float f10, float f11) {
        return C(f10, f11, null);
    }

    public void B0(float f10, float f11) {
        this.f30005a.q(b9.i.f23666d).f(f10).q("] ").f(f11).q(" d").u(this.f30010f);
    }

    m3 C(float f10, float f11, a2 a2Var) {
        r();
        m3 m3Var = new m3(this.f30006b);
        m3Var.s1(f10);
        m3Var.q1(f11);
        this.f30006b.q(m3Var, a2Var);
        return m3Var;
    }

    public void C0(float f10, float f11, float f12) {
        this.f30005a.q(b9.i.f23666d).f(f10).c(' ').f(f11).q("] ").f(f12).q(" d").u(this.f30010f);
    }

    public void D(float f10, float f11, float f12, float f13, float f14, float f15) {
        this.f30005a.f(f10).c(' ').f(f11).c(' ').f(f12).c(' ').f(f13).c(' ').f(f14).c(' ').f(f15).q(" c").u(this.f30010f);
    }

    public void D0(int i10) {
        if (i10 >= 0 && i10 <= 2) {
            this.f30005a.k(i10).q(" j").u(this.f30010f);
        }
    }

    public void E() {
        List<Integer> list;
        List<Integer> list2;
        List<Integer> list3 = this.f30013i;
        if (list3 != null && !list3.isEmpty()) {
            int intValue = this.f30013i.get(list.size() - 1).intValue();
            this.f30013i.remove(list2.size() - 1);
            while (true) {
                int i10 = intValue - 1;
                if (intValue > 0) {
                    this.f30005a.q("EMC").u(this.f30010f);
                    intValue = i10;
                } else {
                    return;
                }
            }
        } else {
            throw new IllegalPdfSyntaxException(p003if.a.a("unbalanced.layer.operators"));
        }
    }

    public void E0(float f10) {
        this.f30005a.f(f10).q(" w").u(this.f30010f);
    }

    public void F() {
        if (this.f30012h) {
            this.f30012h = false;
            this.f30005a.q("ET").u(this.f30010f);
            return;
        }
        throw new IllegalPdfSyntaxException(p003if.a.a("unbalanced.begin.end.text.operators"));
    }

    public void F0(String str) {
        this.f30005a.q(str);
    }

    public void G() {
        this.f30005a.q("W*").u(this.f30010f);
    }

    public void G0(t2 t2Var) {
        if (t2Var.y1()) {
            H0(t2Var, t2Var.u1());
            return;
        }
        r();
        k0(new k0(t2Var));
        this.f30005a.r(a2.M8.d()).q(" cs ").r(O().f(this.f30006b.w(t2Var), t2Var.k1()).d()).q(" scn").u(this.f30010f);
    }

    public void H() {
        this.f30005a.q("f*").u(this.f30010f);
    }

    public void H0(t2 t2Var, sj.a aVar) {
        if (p.h(aVar) == 3) {
            I0(t2Var, aVar, ((w3) aVar).l());
        } else {
            I0(t2Var, aVar, 0.0f);
        }
    }

    public void I0(t2 t2Var, sj.a aVar, float f10) {
        r();
        if (t2Var.y1()) {
            k0(new s3(aVar.f(), aVar.d(), aVar.c(), aVar.b()));
            j0 O = O();
            a2 f11 = O.f(this.f30006b.w(t2Var), t2Var.k1());
            k x10 = this.f30006b.x(aVar);
            this.f30005a.r(O.a(x10.a(), x10.b()).d()).q(" cs").u(this.f30010f);
            Y(aVar, f10);
            this.f30005a.c(' ').r(f11.d()).q(" scn").u(this.f30010f);
            return;
        }
        throw new RuntimeException(p003if.a.a("an.uncolored.pattern.was.expected"));
    }

    public void J0(t2 t2Var) {
        if (t2Var.y1()) {
            K0(t2Var, t2Var.u1());
            return;
        }
        r();
        l0(new k0(t2Var));
        this.f30005a.r(a2.M8.d()).q(" CS ").r(O().f(this.f30006b.w(t2Var), t2Var.k1()).d()).q(" SCN").u(this.f30010f);
    }

    public void K() {
        this.f30005a.q("f").u(this.f30010f);
    }

    public void K0(t2 t2Var, sj.a aVar) {
        if (p.h(aVar) == 3) {
            L0(t2Var, aVar, ((w3) aVar).l());
        } else {
            L0(t2Var, aVar, 0.0f);
        }
    }

    public float L() {
        return this.f30008d.f30024h;
    }

    public void L0(t2 t2Var, sj.a aVar, float f10) {
        r();
        if (t2Var.y1()) {
            l0(new k0(t2Var));
            j0 O = O();
            a2 f11 = O.f(this.f30006b.w(t2Var), t2Var.k1());
            k x10 = this.f30006b.x(aVar);
            this.f30005a.r(O.a(x10.a(), x10.b()).d()).q(" CS").u(this.f30010f);
            Y(aVar, f10);
            this.f30005a.c(' ').r(f11.d()).q(" SCN").u(this.f30010f);
            return;
        }
        throw new RuntimeException(p003if.a.a("an.uncolored.pattern.was.expected"));
    }

    public w0 M() {
        return new w0(this.f30006b);
    }

    public void M0(int i10, int i11, int i12, int i13) {
        k0(new s3(i10, i11, i12, i13));
        c(i10, i11, i12);
        this.f30005a.q(" rg").u(this.f30010f);
    }

    public e N() {
        return this.f30005a;
    }

    public void N0(int i10, int i11, int i12, int i13) {
        l0(new s3(i10, i11, i12, i13));
        c(i10, i11, i12);
        this.f30005a.q(" RG").u(this.f30010f);
    }

    j0 O() {
        return this.f30007c.E1();
    }

    public void O0(c3 c3Var) {
        r();
        k0(new u3(c3Var));
        this.f30006b.A(c3Var);
        j0 O = O();
        this.f30005a.r(a2.M8.d()).q(" cs ").r(O.f(c3Var.K(), c3Var.L()).d()).q(" scn").u(this.f30010f);
        k J = c3Var.J();
        if (J != null) {
            O.a(J.a(), J.b());
        }
    }

    public e1 P() {
        return this.f30007c;
    }

    public void P0(c3 c3Var) {
        r();
        l0(new u3(c3Var));
        this.f30006b.A(c3Var);
        j0 O = O();
        this.f30005a.r(a2.M8.d()).q(" CS ").r(O.f(c3Var.K(), c3Var.L()).d()).q(" SCN").u(this.f30010f);
        k J = c3Var.J();
        if (J != null) {
            O.a(J.a(), J.b());
        }
    }

    public q3 Q() {
        return this.f30006b;
    }

    public void Q0(float f10, float f11) {
        R0(1.0f, 0.0f, 0.0f, 1.0f, f10, f11);
    }

    public float R() {
        return this.f30008d.f30020d;
    }

    public void R0(float f10, float f11, float f12, float f13, float f14, float f15) {
        a aVar = this.f30008d;
        aVar.f30020d = f14;
        aVar.f30021e = f15;
        this.f30005a.f(f10).c(' ').f(f11).u(32).f(f12).u(32).f(f13).u(32).f(f14).u(32).f(f15).q(" Tm").u(this.f30010f);
    }

    public float S() {
        return this.f30008d.f30021e;
    }

    public void S0(int i10) {
        this.f30005a.k(i10).q(" Tr").u(this.f30010f);
    }

    public void T(float f10, float f11) {
        this.f30005a.f(f10).c(' ').f(f11).q(" l").u(this.f30010f);
    }

    public void T0(float f10) {
        this.f30005a.f(f10).q(" Ts").u(this.f30010f);
    }

    public void U(float f10, float f11) {
        uj.e eVar = this.f30016l;
        if (eVar != null) {
            f10 = (float) (f10 + eVar.a());
            f11 = (float) (f11 + this.f30016l.b());
            this.f30016l = null;
        }
        V(f10, f11);
    }

    public void U0(float f10) {
        a aVar = this.f30008d;
        if (aVar != null) {
            aVar.f30025i = f10;
        }
        this.f30005a.f(f10).q(" Tw").u(this.f30010f);
    }

    void V(float f10, float f11) {
        a aVar = this.f30008d;
        aVar.f30020d += f10;
        aVar.f30021e += f11;
        this.f30005a.f(f10).c(' ').f(f11).q(" Td").u(this.f30010f);
    }

    public void V0(n3 n3Var) {
        Object next;
        if (this.f30008d.f30017a != null) {
            this.f30005a.q(b9.i.f23666d);
            Iterator it2 = n3Var.c().iterator();
            while (true) {
                boolean z10 = false;
                while (it2.hasNext()) {
                    next = it2.next();
                    if (next instanceof String) {
                        break;
                    }
                    if (z10) {
                        this.f30005a.c(' ');
                    } else {
                        z10 = true;
                    }
                    this.f30005a.f(((Float) next).floatValue());
                }
                this.f30005a.q("]TJ").u(this.f30010f);
                return;
                X0((String) next);
            }
        } else {
            throw new NullPointerException(p003if.a.a("font.and.size.must.be.set.before.writing.any.text"));
        }
    }

    public void W(float f10, float f11) {
        this.f30005a.f(f10).c(' ').f(f11).q(" m").u(this.f30010f);
    }

    public void W0(String str) {
        r rVar = this.f30008d.f30017a;
        if (rVar != null) {
            c c10 = rVar.c();
            if (z.e(c10)) {
                uj.e d10 = z.d(this, c10, this.f30008d.f30019c, str);
                uj.e eVar = this.f30016l;
                if (eVar == null) {
                    this.f30016l = d10;
                    return;
                } else {
                    eVar.c(eVar.a() + d10.a(), this.f30016l.b() + d10.b());
                    return;
                }
            }
            Y0(str);
            return;
        }
        throw new NullPointerException(p003if.a.a("font.and.size.must.be.set.before.writing.any.text"));
    }

    public void X() {
        this.f30005a.q(cc.f23844q).u(this.f30010f);
    }

    void Y(sj.a aVar, float f10) {
        rf.d.a(this.f30006b, 1, aVar);
        int h10 = p.h(aVar);
        if (h10 != 0) {
            if (h10 != 1) {
                if (h10 != 2) {
                    if (h10 == 3) {
                        this.f30005a.f(f10);
                        return;
                    }
                    throw new RuntimeException(p003if.a.a("invalid.color.type"));
                }
                i iVar = (i) aVar;
                this.f30005a.f(iVar.l()).c(' ').f(iVar.m());
                this.f30005a.c(' ').f(iVar.n()).c(' ').f(iVar.k());
                return;
            }
            this.f30005a.f(((v) aVar).k());
            return;
        }
        this.f30005a.f(aVar.f() / 255.0f);
        this.f30005a.c(' ');
        this.f30005a.f(aVar.d() / 255.0f);
        this.f30005a.c(' ');
        this.f30005a.f(aVar.c() / 255.0f);
    }

    public void Y0(String str) {
        X0(str);
        this.f30005a.q("Tj").u(this.f30010f);
    }

    public void Z(float f10, float f11, float f12, float f13) {
        this.f30005a.f(f10).c(' ').f(f11).c(' ').f(f12).c(' ').f(f13).q(" re").u(this.f30010f);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int Z0() {
        return this.f30005a.T();
    }

    public void a0(com.lowagie.text.e0 e0Var) {
        float z10 = e0Var.z();
        float w10 = e0Var.w();
        float B = e0Var.B();
        float E = e0Var.E();
        sj.a k10 = e0Var.k();
        if (k10 != null) {
            m0();
            r0(k10);
            Z(z10, w10, B - z10, E - w10);
            K();
            h0();
        }
        if (!e0Var.J()) {
            return;
        }
        if (e0Var.K()) {
            d1(e0Var);
            return;
        }
        if (e0Var.r() != -1.0f) {
            E0(e0Var.r());
        }
        sj.a m10 = e0Var.m();
        if (m10 != null) {
            t0(m10);
        }
        if (e0Var.I(15)) {
            Z(z10, w10, B - z10, E - w10);
        } else {
            if (e0Var.I(8)) {
                W(B, w10);
                T(B, E);
            }
            if (e0Var.I(4)) {
                W(z10, w10);
                T(z10, E);
            }
            if (e0Var.I(2)) {
                W(z10, w10);
                T(B, w10);
            }
            if (e0Var.I(1)) {
                W(z10, E);
                T(B, E);
            }
        }
        a1();
        if (m10 != null) {
            g0();
        }
    }

    public void a1() {
        this.f30005a.q("S").u(this.f30010f);
    }

    public void b0() {
        c0(true);
    }

    public byte[] b1(q3 q3Var) {
        j0();
        return this.f30005a.V();
    }

    public void c0(boolean z10) {
        this.f30005a.reset();
        if (z10) {
            j0();
        }
        this.f30008d = new a();
    }

    public void c1(uj.a aVar) {
        double[] dArr = new double[6];
        aVar.a(dArr);
        this.f30005a.d(dArr[0]).c(' ').d(dArr[1]).c(' ').d(dArr[2]).c(' ');
        this.f30005a.d(dArr[3]).c(' ').d(dArr[4]).c(' ').d(dArr[5]).q(" cm").u(this.f30010f);
    }

    public void d(w0 w0Var) {
        q3 q3Var = w0Var.f30006b;
        if (q3Var != null && this.f30006b != q3Var) {
            throw new RuntimeException(p003if.a.a("inconsistent.writers.are.you.mixing.two.documents"));
        }
        this.f30005a.n(w0Var.f30005a);
    }

    public void d0() {
        k0(v.G);
        this.f30005a.q("0 g").u(this.f30010f);
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x0128  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void d1(com.lowagie.text.e0 r25) {
        /*
            Method dump skipped, instructions count: 410
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lowagie.text.pdf.w0.d1(com.lowagie.text.e0):void");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void e(n0 n0Var) {
        this.f30006b.n(n0Var);
    }

    public void e0() {
        l0(v.G);
        this.f30005a.q("0 G").u(this.f30010f);
    }

    public void f(com.lowagie.text.o oVar) {
        i(oVar, false);
    }

    public void f0() {
        d0();
    }

    public void g(com.lowagie.text.o oVar, float f10, float f11, float f12, float f13, float f14, float f15) {
        h(oVar, f10, f11, f12, f13, f14, f15, false);
    }

    public void g0() {
        e0();
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x0143 A[Catch: Exception -> 0x0283, TryCatch #0 {Exception -> 0x0283, blocks: (B:3:0x0010, B:5:0x0016, B:6:0x001d, B:8:0x0026, B:53:0x01dc, B:55:0x01e2, B:57:0x020d, B:59:0x0213, B:60:0x0216, B:63:0x021d, B:64:0x0223, B:66:0x0228, B:67:0x0241, B:69:0x024c, B:70:0x0269, B:73:0x027f, B:10:0x0054, B:12:0x0097, B:14:0x00aa, B:16:0x00b3, B:17:0x00c8, B:18:0x00d0, B:20:0x00d6, B:23:0x00eb, B:25:0x00f8, B:27:0x00fe, B:29:0x0108, B:31:0x0117, B:33:0x0122, B:35:0x012d, B:42:0x0143, B:44:0x0149, B:46:0x014f, B:47:0x0167, B:48:0x0179, B:49:0x0196, B:51:0x01a4, B:52:0x01b3), top: B:78:0x0010 }] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x01e2 A[Catch: Exception -> 0x0283, TryCatch #0 {Exception -> 0x0283, blocks: (B:3:0x0010, B:5:0x0016, B:6:0x001d, B:8:0x0026, B:53:0x01dc, B:55:0x01e2, B:57:0x020d, B:59:0x0213, B:60:0x0216, B:63:0x021d, B:64:0x0223, B:66:0x0228, B:67:0x0241, B:69:0x024c, B:70:0x0269, B:73:0x027f, B:10:0x0054, B:12:0x0097, B:14:0x00aa, B:16:0x00b3, B:17:0x00c8, B:18:0x00d0, B:20:0x00d6, B:23:0x00eb, B:25:0x00f8, B:27:0x00fe, B:29:0x0108, B:31:0x0117, B:33:0x0122, B:35:0x012d, B:42:0x0143, B:44:0x0149, B:46:0x014f, B:47:0x0167, B:48:0x0179, B:49:0x0196, B:51:0x01a4, B:52:0x01b3), top: B:78:0x0010 }] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x020b  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0213 A[Catch: Exception -> 0x0283, TryCatch #0 {Exception -> 0x0283, blocks: (B:3:0x0010, B:5:0x0016, B:6:0x001d, B:8:0x0026, B:53:0x01dc, B:55:0x01e2, B:57:0x020d, B:59:0x0213, B:60:0x0216, B:63:0x021d, B:64:0x0223, B:66:0x0228, B:67:0x0241, B:69:0x024c, B:70:0x0269, B:73:0x027f, B:10:0x0054, B:12:0x0097, B:14:0x00aa, B:16:0x00b3, B:17:0x00c8, B:18:0x00d0, B:20:0x00d6, B:23:0x00eb, B:25:0x00f8, B:27:0x00fe, B:29:0x0108, B:31:0x0117, B:33:0x0122, B:35:0x012d, B:42:0x0143, B:44:0x0149, B:46:0x014f, B:47:0x0167, B:48:0x0179, B:49:0x0196, B:51:0x01a4, B:52:0x01b3), top: B:78:0x0010 }] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x021c A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x021d A[Catch: Exception -> 0x0283, TryCatch #0 {Exception -> 0x0283, blocks: (B:3:0x0010, B:5:0x0016, B:6:0x001d, B:8:0x0026, B:53:0x01dc, B:55:0x01e2, B:57:0x020d, B:59:0x0213, B:60:0x0216, B:63:0x021d, B:64:0x0223, B:66:0x0228, B:67:0x0241, B:69:0x024c, B:70:0x0269, B:73:0x027f, B:10:0x0054, B:12:0x0097, B:14:0x00aa, B:16:0x00b3, B:17:0x00c8, B:18:0x00d0, B:20:0x00d6, B:23:0x00eb, B:25:0x00f8, B:27:0x00fe, B:29:0x0108, B:31:0x0117, B:33:0x0122, B:35:0x012d, B:42:0x0143, B:44:0x0149, B:46:0x014f, B:47:0x0167, B:48:0x0179, B:49:0x0196, B:51:0x01a4, B:52:0x01b3), top: B:78:0x0010 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void h(com.lowagie.text.o r19, float r20, float r21, float r22, float r23, float r24, float r25, boolean r26) {
        /*
            Method dump skipped, instructions count: 650
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lowagie.text.pdf.w0.h(com.lowagie.text.o, float, float, float, float, float, float, boolean):void");
    }

    public void h0() {
        this.f30005a.q("Q").u(this.f30010f);
        int size = this.f30009e.size() - 1;
        if (size >= 0) {
            if (this.f30009e.get(size) != null) {
                this.f30008d.b(this.f30009e.get(size));
            }
            this.f30009e.remove(size);
            return;
        }
        throw new IllegalPdfSyntaxException(p003if.a.a("unbalanced.save.restore.state.operators"));
    }

    public void i(com.lowagie.text.o oVar, boolean z10) {
        if (oVar.F0()) {
            float[] Q0 = oVar.Q0();
            Q0[4] = oVar.Y() - Q0[4];
            float Z = oVar.Z() - Q0[5];
            Q0[5] = Z;
            h(oVar, Q0[0], Q0[1], Q0[2], Q0[3], Q0[4], Z, z10);
            return;
        }
        throw new DocumentException(p003if.a.a("the.image.must.have.absolute.positioning"));
    }

    public void i0(float f10, float f11, float f12, float f13, float f14) {
        float f15;
        float f16;
        float f17;
        float f18;
        float f19 = f12;
        if (f19 < 0.0f) {
            float f20 = f10 + f19;
            f19 = -f19;
            f15 = f20;
        } else {
            f15 = f10;
        }
        if (f13 < 0.0f) {
            f17 = -f13;
            f16 = f11 + f13;
        } else {
            f16 = f11;
            f17 = f13;
        }
        if (f14 < 0.0f) {
            f18 = -f14;
        } else {
            f18 = f14;
        }
        float f21 = f15 + f18;
        W(f21, f16);
        float f22 = f15 + f19;
        float f23 = f22 - f18;
        T(f23, f16);
        float f24 = f18 * 0.4477f;
        float f25 = f22 - f24;
        float f26 = f16 + f24;
        float f27 = f16 + f18;
        D(f25, f16, f22, f26, f22, f27);
        float f28 = f17 + f16;
        float f29 = f28 - f18;
        T(f22, f29);
        float f30 = f28 - f24;
        D(f22, f30, f25, f28, f23, f28);
        T(f21, f28);
        float f31 = f15 + f24;
        D(f31, f28, f15, f30, f15, f29);
        T(f15, f27);
        D(f15, f26, f31, f16, f21, f16);
    }

    public void j(m3 m3Var, float f10, float f11) {
        k(m3Var, 1.0f, 0.0f, 0.0f, 1.0f, f10, f11);
    }

    public void j0() {
        if (this.f30011g == 0) {
            if (!this.f30012h) {
                List<Integer> list = this.f30013i;
                if (list != null && !list.isEmpty()) {
                    throw new IllegalPdfSyntaxException(p003if.a.a("unbalanced.layer.operators"));
                }
                if (this.f30009e.isEmpty()) {
                    return;
                }
                throw new IllegalPdfSyntaxException(p003if.a.a("unbalanced.save.restore.state.operators"));
            }
            throw new IllegalPdfSyntaxException(p003if.a.a("unbalanced.begin.end.text.operators"));
        }
        throw new IllegalPdfSyntaxException(p003if.a.a("unbalanced.marked.content.operators"));
    }

    public void k(m3 m3Var, float f10, float f11, float f12, float f13, float f14, float f15) {
        r();
        q(m3Var);
        a2 h10 = O().h(this.f30006b.q(m3Var, null), m3Var.k1());
        this.f30005a.q("q ");
        this.f30005a.f(f10).c(' ');
        this.f30005a.f(f11).c(' ');
        this.f30005a.f(f12).c(' ');
        this.f30005a.f(f13).c(' ');
        this.f30005a.f(f14).c(' ');
        this.f30005a.f(f15).q(" cm ");
        this.f30005a.r(h10.d()).q(" Do Q").u(this.f30010f);
    }

    public void l(float f10, float f11, float f12, float f13, float f14, float f15) {
        List<float[]> p10 = p(f10, f11, f12, f13, f14, f15);
        if (p10.isEmpty()) {
            return;
        }
        float[] fArr = p10.get(0);
        W(fArr[0], fArr[1]);
        for (float[] fArr2 : p10) {
            D(fArr2[2], fArr2[3], fArr2[4], fArr2[5], fArr2[6], fArr2[7]);
        }
    }

    public void m(f2 f2Var) {
        if ((f2Var instanceof v1) && ((v1) f2Var).K() != null) {
            throw new IllegalArgumentException(p003if.a.a("a.title.is.not.a.layer"));
        }
        if (this.f30013i == null) {
            this.f30013i = new ArrayList();
        }
        if (f2Var instanceof w1) {
            this.f30013i.add(1);
            n(f2Var);
            return;
        }
        int i10 = 0;
        for (v1 v1Var = (v1) f2Var; v1Var != null; v1Var = v1Var.J()) {
            if (v1Var.K() == null) {
                n(v1Var);
                i10++;
            }
        }
        this.f30013i.add(Integer.valueOf(i10));
    }

    public void m0() {
        this.f30005a.q("q").u(this.f30010f);
        a aVar = this.f30008d;
        if (aVar != null) {
            this.f30009e.add(new a(aVar));
        }
    }

    public void n0(float f10, float f11, float f12, float f13, float f14) {
        k0(new i(f10, f11, f12, f13, f14));
        a(f10, f11, f12, f13);
        this.f30005a.q(" k").u(this.f30010f);
    }

    public void o() {
        if (!this.f30012h) {
            this.f30012h = true;
            a aVar = this.f30008d;
            aVar.f30020d = 0.0f;
            aVar.f30021e = 0.0f;
            this.f30016l = null;
            this.f30005a.q("BT").u(this.f30010f);
            return;
        }
        throw new IllegalPdfSyntaxException(p003if.a.a("unbalanced.begin.end.text.operators"));
    }

    public void o0(float f10, float f11, float f12, float f13, float f14) {
        l0(new i(f10, f11, f12, f13, f14));
        a(f10, f11, f12, f13);
        this.f30005a.q(" K").u(this.f30010f);
    }

    public void p0(float f10) {
        a aVar = this.f30008d;
        if (aVar != null) {
            aVar.f30024h = f10;
        }
        this.f30005a.f(f10).q(" Tc").u(this.f30010f);
    }

    void q(m3 m3Var) {
        if (m3Var.o1() != 3) {
            return;
        }
        throw new RuntimeException(p003if.a.a("invalid.use.of.a.pattern.a.template.was.expected"));
    }

    public void q0(e3 e3Var, float f10) {
        r();
        k0(new w3(e3Var, f10));
        this.f30008d.f30018b = this.f30006b.t(e3Var);
        this.f30005a.r(O().a(this.f30008d.f30018b.a(), this.f30008d.f30018b.b()).d()).q(" cs ").f(f10).q(" scn").u(this.f30010f);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void r() {
        if (this.f30006b != null) {
            return;
        }
        throw new NullPointerException(p003if.a.a("the.writer.in.pdfcontentbyte.is.null"));
    }

    public void r0(sj.a aVar) {
        rf.d.a(this.f30006b, 1, aVar);
        int h10 = p.h(aVar);
        if (h10 != 1) {
            if (h10 != 2) {
                if (h10 != 3) {
                    if (h10 != 4) {
                        if (h10 != 5) {
                            M0(aVar.f(), aVar.d(), aVar.c(), aVar.b());
                            return;
                        } else {
                            O0(((u3) aVar).k());
                            return;
                        }
                    }
                    G0(((k0) aVar).k());
                    return;
                }
                w3 w3Var = (w3) aVar;
                q0(w3Var.k(), w3Var.l());
                return;
            }
            i iVar = (i) aVar;
            n0(iVar.l(), iVar.m(), iVar.n(), iVar.k(), iVar.b() / 255.0f);
            return;
        }
        x0(((v) aVar).k(), aVar.b() / 255.0f);
    }

    public void s() {
        this.f30005a.q("W").u(this.f30010f);
    }

    public void s0(e3 e3Var, float f10) {
        r();
        l0(new w3(e3Var, f10));
        this.f30008d.f30018b = this.f30006b.t(e3Var);
        this.f30005a.r(O().a(this.f30008d.f30018b.a(), this.f30008d.f30018b.b()).d()).q(" CS ").f(f10).q(" SCN").u(this.f30010f);
    }

    public void t() {
        this.f30005a.q("h").u(this.f30010f);
    }

    public void t0(sj.a aVar) {
        rf.d.a(this.f30006b, 1, aVar);
        int h10 = p.h(aVar);
        if (h10 != 1) {
            if (h10 != 2) {
                if (h10 != 3) {
                    if (h10 != 4) {
                        if (h10 != 5) {
                            N0(aVar.f(), aVar.d(), aVar.c(), aVar.b());
                            return;
                        } else {
                            P0(((u3) aVar).k());
                            return;
                        }
                    }
                    J0(((k0) aVar).k());
                    return;
                }
                w3 w3Var = (w3) aVar;
                s0(w3Var.k(), w3Var.l());
                return;
            }
            i iVar = (i) aVar;
            o0(iVar.l(), iVar.m(), iVar.n(), iVar.k(), iVar.b());
            return;
        }
        v vVar = (v) aVar;
        y0(vVar.k(), vVar.b());
    }

    public String toString() {
        return this.f30005a.toString();
    }

    public void u() {
        this.f30005a.q("b*").u(this.f30010f);
    }

    public void u0(c cVar, float f10) {
        r();
        if (f10 < 1.0E-4f && f10 > -1.0E-4f) {
            throw new IllegalArgumentException(p003if.a.c("font.size.too.small.1", String.valueOf(f10)));
        }
        a aVar = this.f30008d;
        aVar.f30019c = f10;
        aVar.f30017a = this.f30006b.u(cVar);
        this.f30005a.r(O().e(this.f30008d.f30017a.d(), this.f30008d.f30017a.e()).d()).c(' ').f(f10).q(" Tf").u(this.f30010f);
    }

    public void v() {
        this.f30005a.q("b").u(this.f30010f);
    }

    public void v0(p1 p1Var) {
        q3 q3Var = this.f30006b;
        if (q3Var == null) {
            return;
        }
        h2[] v10 = q3Var.v(p1Var);
        a2 d10 = O().d((a2) v10[0], (u1) v10[1]);
        a aVar = this.f30008d;
        if (aVar != null) {
            aVar.f30028l = p1Var;
        }
        this.f30005a.r(d10.d()).q(" gs").u(this.f30010f);
    }

    public void w() {
        this.f30005a.q("s").u(this.f30010f);
    }

    public void w0(float f10) {
        x0(f10, 1.0f);
    }

    public void x0(float f10, float f11) {
        k0(new v(f10, f11));
        this.f30005a.f(f10).q(" g").u(this.f30010f);
    }

    public void y(float f10, float f11, float f12, float f13, float f14, float f15) {
        this.f30005a.f(f10).c(' ').f(f11).c(' ').f(f12).c(' ');
        this.f30005a.f(f13).c(' ').f(f14).c(' ').f(f15).q(" cm").u(this.f30010f);
    }

    public void y0(float f10, float f11) {
        l0(new v(f10, f11));
        this.f30005a.f(f10).q(" G").u(this.f30010f);
    }

    public t2 z(float f10, float f11) {
        return A(f10, f11, f10, f11);
    }

    public void z0(int i10) {
        if (i10 >= 0 && i10 <= 2) {
            this.f30005a.k(i10).q(" J").u(this.f30010f);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: PdfContentByte.java */
    /* loaded from: classes4.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        r f30017a;

        /* renamed from: b  reason: collision with root package name */
        k f30018b;

        /* renamed from: c  reason: collision with root package name */
        float f30019c;

        /* renamed from: d  reason: collision with root package name */
        protected float f30020d = 0.0f;

        /* renamed from: e  reason: collision with root package name */
        protected float f30021e = 0.0f;

        /* renamed from: f  reason: collision with root package name */
        protected float f30022f = 0.0f;

        /* renamed from: g  reason: collision with root package name */
        protected float f30023g = 100.0f;

        /* renamed from: h  reason: collision with root package name */
        protected float f30024h = 0.0f;

        /* renamed from: i  reason: collision with root package name */
        protected float f30025i = 0.0f;

        /* renamed from: j  reason: collision with root package name */
        protected p f30026j;

        /* renamed from: k  reason: collision with root package name */
        protected p f30027k;

        /* renamed from: l  reason: collision with root package name */
        protected h2 f30028l;

        a() {
            v vVar = v.G;
            this.f30026j = vVar;
            this.f30027k = vVar;
            this.f30028l = null;
        }

        void a(a aVar) {
            this.f30017a = aVar.f30017a;
            this.f30018b = aVar.f30018b;
            this.f30019c = aVar.f30019c;
            this.f30020d = aVar.f30020d;
            this.f30021e = aVar.f30021e;
            this.f30022f = aVar.f30022f;
            this.f30023g = aVar.f30023g;
            this.f30024h = aVar.f30024h;
            this.f30025i = aVar.f30025i;
            this.f30026j = aVar.f30026j;
            this.f30027k = aVar.f30027k;
            this.f30028l = aVar.f30028l;
        }

        void b(a aVar) {
            a(aVar);
        }

        a(a aVar) {
            v vVar = v.G;
            this.f30026j = vVar;
            this.f30027k = vVar;
            this.f30028l = null;
            a(aVar);
        }
    }
}
