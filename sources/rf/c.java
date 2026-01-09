package rf;

import com.lowagie.text.pdf.a2;
import com.lowagie.text.pdf.d1;
/* compiled from: PdfViewerPreferencesImp.java */
/* loaded from: classes4.dex */
public class c {

    /* renamed from: c  reason: collision with root package name */
    public static final a2[] f51893c = {a2.Z5, a2.Y5, a2.f29002a6, a2.Y4, a2.G0, a2.O3, a2.R7, a2.N3, a2.f29288xc, a2.f29300yc, a2.f29093h9, a2.f29105i9, a2.f29129k9, a2.f29000a4, a2.V8, a2.f29117j9, a2.U7};

    /* renamed from: d  reason: collision with root package name */
    public static final a2[] f51894d = {a2.f29108ic, a2.f29132kc, a2.f29180oc, a2.f29120jc};

    /* renamed from: e  reason: collision with root package name */
    public static final a2[] f51895e = {a2.K6, a2.f29285x9};

    /* renamed from: f  reason: collision with root package name */
    public static final a2[] f51896f = {a2.f29199q7, a2.f29111j3, a2.f29122k0, a2.Lb, a2.I};

    /* renamed from: g  reason: collision with root package name */
    public static final a2[] f51897g = {a2.G, a2.Q7};

    /* renamed from: h  reason: collision with root package name */
    public static final a2[] f51898h = {a2.f29274wa, a2.f29012b4, a2.f29024c4};

    /* renamed from: a  reason: collision with root package name */
    private int f51899a = 0;

    /* renamed from: b  reason: collision with root package name */
    private d1 f51900b = new d1();

    public void a(d1 d1Var) {
        a2 a2Var = a2.B8;
        d1Var.G(a2Var);
        int i10 = this.f51899a;
        if ((i10 & 1) != 0) {
            d1Var.D(a2Var, a2.f29286xa);
        } else if ((i10 & 2) != 0) {
            d1Var.D(a2Var, a2.f29116j8);
        } else if ((i10 & 4) != 0) {
            d1Var.D(a2Var, a2.Ob);
        } else if ((i10 & 8) != 0) {
            d1Var.D(a2Var, a2.Pb);
        } else if ((i10 & 16) != 0) {
            d1Var.D(a2Var, a2.Qb);
        } else if ((i10 & 32) != 0) {
            d1Var.D(a2Var, a2.Rb);
        }
        a2 a2Var2 = a2.C8;
        d1Var.G(a2Var2);
        int i11 = this.f51899a;
        if ((i11 & 64) != 0) {
            d1Var.D(a2Var2, a2.f29108ic);
        } else if ((i11 & 128) != 0) {
            d1Var.D(a2Var2, a2.f29132kc);
        } else if ((i11 & 256) != 0) {
            d1Var.D(a2Var2, a2.f29180oc);
        } else if ((i11 & 512) != 0) {
            d1Var.D(a2Var2, a2.f29245u5);
        } else if ((i11 & 1024) != 0) {
            d1Var.D(a2Var2, a2.f29120jc);
        } else if ((i11 & 2048) != 0) {
            d1Var.D(a2Var2, a2.f29096hc);
        }
        a2 a2Var3 = a2.f29312zc;
        d1Var.G(a2Var3);
        if (this.f51900b.H() > 0) {
            d1Var.D(a2Var3, this.f51900b);
        }
    }
}
