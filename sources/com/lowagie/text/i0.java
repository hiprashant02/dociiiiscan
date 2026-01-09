package com.lowagie.text;

import com.lowagie.text.pdf.j2;
import com.lowagie.text.pdf.k2;
import com.lowagie.text.pdf.w0;
import java.util.ArrayList;
import java.util.List;
/* compiled from: SimpleCell.java */
/* loaded from: classes4.dex */
public class i0 extends e0 implements k2 {
    private float A;
    private float B;
    private float C;
    private float D;
    private int E;
    private int F;
    private int G;
    private boolean H;
    protected boolean I;
    protected boolean J;
    protected boolean K;

    /* renamed from: t  reason: collision with root package name */
    private List<j> f28931t;

    /* renamed from: u  reason: collision with root package name */
    private float f28932u;

    /* renamed from: v  reason: collision with root package name */
    private float f28933v;

    /* renamed from: w  reason: collision with root package name */
    private float f28934w;

    /* renamed from: x  reason: collision with root package name */
    private float f28935x;

    /* renamed from: y  reason: collision with root package name */
    private float f28936y;

    /* renamed from: z  reason: collision with root package name */
    private float f28937z;

    public i0(boolean z10) {
        super(0.0f, 0.0f, 0.0f, 0.0f);
        this.f28931t = new ArrayList();
        this.f28932u = 0.0f;
        this.f28933v = 0.0f;
        this.f28934w = Float.NaN;
        this.f28935x = Float.NaN;
        this.f28936y = Float.NaN;
        this.f28937z = Float.NaN;
        this.A = Float.NaN;
        this.B = Float.NaN;
        this.C = Float.NaN;
        this.D = Float.NaN;
        this.E = 1;
        this.F = -1;
        this.G = -1;
        this.I = false;
        this.J = false;
        this.H = z10;
        P(15);
    }

    @Override // com.lowagie.text.e0
    public float H() {
        return this.f28932u;
    }

    public j2 Y(i0 i0Var) {
        j2 j2Var = new j2();
        j2Var.P(0);
        i0 i0Var2 = new i0(false);
        i0Var2.n0(this.f28934w);
        i0Var2.o0(this.f28935x);
        i0Var2.p0(this.f28936y);
        i0Var2.m0(this.f28937z);
        i0Var2.i(i0Var);
        i0Var2.X(this);
        j2Var.t0(i0Var2);
        j2Var.x0(i0Var.F);
        j2Var.M0(i0Var.G);
        j2Var.J0(i0Var.I);
        j2Var.K0(i0Var.K);
        j2Var.L0(i0Var.J);
        j2Var.u0(this.E);
        int i10 = this.F;
        if (i10 != -1) {
            j2Var.x0(i10);
        }
        int i11 = this.G;
        if (i11 != -1) {
            j2Var.M0(i11);
        }
        boolean z10 = this.I;
        if (z10) {
            j2Var.J0(z10);
        }
        boolean z11 = this.K;
        if (z11) {
            j2Var.K0(z11);
        }
        boolean z12 = this.J;
        if (z12) {
            j2Var.L0(z12);
        }
        float f10 = this.f28934w;
        float f11 = 0.0f;
        if (Float.isNaN(f10)) {
            f10 = 0.0f;
        }
        float f12 = this.f28935x;
        if (Float.isNaN(f12)) {
            f12 = 0.0f;
        }
        float f13 = this.f28936y;
        if (Float.isNaN(f13)) {
            f13 = 0.0f;
        }
        float f14 = this.f28937z;
        if (Float.isNaN(f14)) {
            f14 = 0.0f;
        }
        float f15 = this.A;
        if (Float.isNaN(f15)) {
            f15 = 0.0f;
        }
        j2Var.D0(f15 + f10);
        float f16 = this.B;
        if (Float.isNaN(f16)) {
            f16 = 0.0f;
        }
        j2Var.E0(f16 + f12);
        float f17 = this.C;
        if (Float.isNaN(f17)) {
            f17 = 0.0f;
        }
        j2Var.F0(f17 + f13);
        float f18 = this.D;
        if (!Float.isNaN(f18)) {
            f11 = f18;
        }
        j2Var.C0(f11 + f14);
        for (j jVar : this.f28931t) {
            j2Var.Y(jVar);
        }
        return j2Var;
    }

    public int Z() {
        return this.E;
    }

    @Override // com.lowagie.text.pdf.k2
    public void a(j2 j2Var, e0 e0Var, w0[] w0VarArr) {
        float f10 = this.f28934w;
        float f11 = 0.0f;
        if (Float.isNaN(f10)) {
            f10 = 0.0f;
        }
        float f12 = this.f28935x;
        if (Float.isNaN(f12)) {
            f12 = 0.0f;
        }
        float f13 = this.f28936y;
        if (Float.isNaN(f13)) {
            f13 = 0.0f;
        }
        float f14 = this.f28937z;
        if (!Float.isNaN(f14)) {
            f11 = f14;
        }
        e0 e0Var2 = new e0(e0Var.A(f10), e0Var.x(f11), e0Var.C(f12), e0Var.F(f13));
        e0Var2.i(this);
        w0VarArr[1].a0(e0Var2);
        e0Var2.O(null);
        w0VarArr[2].a0(e0Var2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public List<j> a0() {
        return this.f28931t;
    }

    public float b0() {
        return this.f28937z;
    }

    public float c0() {
        return this.f28934w;
    }

    public float d0() {
        return this.f28935x;
    }

    public float e0() {
        return this.f28936y;
    }

    public float f0() {
        return this.f28933v;
    }

    public void g0(float f10) {
        if (Float.isNaN(this.B)) {
            j0(f10);
        }
        if (Float.isNaN(this.A)) {
            i0(f10);
        }
        if (Float.isNaN(this.C)) {
            k0(f10);
        }
        if (Float.isNaN(this.D)) {
            h0(f10);
        }
    }

    public void h0(float f10) {
        this.D = f10;
    }

    public void i0(float f10) {
        this.A = f10;
    }

    public void j0(float f10) {
        this.B = f10;
    }

    public void k0(float f10) {
        this.C = f10;
    }

    public void l0(float f10) {
        this.f28934w = f10;
        this.f28935x = f10;
        this.f28936y = f10;
        this.f28937z = f10;
    }

    public void m0(float f10) {
        this.f28937z = f10;
    }

    public void n0(float f10) {
        this.f28934w = f10;
    }

    public void o0(float f10) {
        this.f28935x = f10;
    }

    public void p0(float f10) {
        this.f28936y = f10;
    }

    @Override // com.lowagie.text.e0, com.lowagie.text.j
    public int type() {
        return 20;
    }
}
