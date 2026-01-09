package com.lowagie.text;

import java.util.ArrayList;
/* compiled from: Rectangle.java */
/* loaded from: classes4.dex */
public class e0 implements j {

    /* renamed from: a  reason: collision with root package name */
    protected float f28862a;

    /* renamed from: b  reason: collision with root package name */
    protected float f28863b;

    /* renamed from: c  reason: collision with root package name */
    protected float f28864c;

    /* renamed from: d  reason: collision with root package name */
    protected float f28865d;

    /* renamed from: e  reason: collision with root package name */
    protected float f28866e;

    /* renamed from: f  reason: collision with root package name */
    protected int f28867f;

    /* renamed from: g  reason: collision with root package name */
    protected sj.a f28868g;

    /* renamed from: h  reason: collision with root package name */
    protected int f28869h;

    /* renamed from: i  reason: collision with root package name */
    protected boolean f28870i;

    /* renamed from: j  reason: collision with root package name */
    protected float f28871j;

    /* renamed from: k  reason: collision with root package name */
    protected float f28872k;

    /* renamed from: l  reason: collision with root package name */
    protected float f28873l;

    /* renamed from: m  reason: collision with root package name */
    protected float f28874m;

    /* renamed from: n  reason: collision with root package name */
    protected float f28875n;

    /* renamed from: o  reason: collision with root package name */
    protected sj.a f28876o;

    /* renamed from: p  reason: collision with root package name */
    protected sj.a f28877p;

    /* renamed from: q  reason: collision with root package name */
    protected sj.a f28878q;

    /* renamed from: r  reason: collision with root package name */
    protected sj.a f28879r;

    /* renamed from: s  reason: collision with root package name */
    protected sj.a f28880s;

    public e0(float f10, float f11, float f12, float f13) {
        this.f28867f = 0;
        this.f28868g = null;
        this.f28869h = -1;
        this.f28870i = false;
        this.f28871j = -1.0f;
        this.f28872k = -1.0f;
        this.f28873l = -1.0f;
        this.f28874m = -1.0f;
        this.f28875n = -1.0f;
        this.f28876o = null;
        this.f28877p = null;
        this.f28878q = null;
        this.f28879r = null;
        this.f28880s = null;
        this.f28862a = f10;
        this.f28863b = f11;
        this.f28864c = f12;
        this.f28865d = f13;
    }

    private float G(float f10, int i10) {
        if ((i10 & this.f28869h) != 0) {
            if (f10 == -1.0f) {
                return this.f28871j;
            }
            return f10;
        }
        return 0.0f;
    }

    public float A(float f10) {
        return this.f28862a + f10;
    }

    public float B() {
        return this.f28864c;
    }

    public float C(float f10) {
        return this.f28864c - f10;
    }

    public int D() {
        return this.f28867f;
    }

    public float E() {
        return this.f28865d;
    }

    public float F(float f10) {
        return this.f28865d - f10;
    }

    public float H() {
        return this.f28864c - this.f28862a;
    }

    public boolean I(int i10) {
        int i11 = this.f28869h;
        if (i11 == -1 || (i11 & i10) != i10) {
            return false;
        }
        return true;
    }

    public boolean J() {
        int i10 = this.f28869h;
        if (i10 == -1 || i10 == 0) {
            return false;
        }
        if (this.f28871j <= 0.0f && this.f28872k <= 0.0f && this.f28873l <= 0.0f && this.f28874m <= 0.0f && this.f28875n <= 0.0f) {
            return false;
        }
        return true;
    }

    public boolean K() {
        return this.f28870i;
    }

    public void L() {
        float f10 = this.f28862a;
        float f11 = this.f28864c;
        if (f10 > f11) {
            this.f28862a = f11;
            this.f28864c = f10;
        }
        float f12 = this.f28863b;
        float f13 = this.f28865d;
        if (f12 > f13) {
            this.f28863b = f13;
            this.f28865d = f12;
        }
    }

    public e0 M(float f10, float f11) {
        e0 e0Var = new e0(this);
        if (E() > f10) {
            e0Var.W(f10);
            e0Var.j(1);
        }
        if (w() < f11) {
            e0Var.S(f11);
            e0Var.j(2);
        }
        return e0Var;
    }

    public e0 N() {
        e0 e0Var = new e0(this.f28863b, this.f28862a, this.f28865d, this.f28864c);
        int i10 = this.f28867f + 90;
        e0Var.f28867f = i10;
        e0Var.f28867f = i10 % 360;
        return e0Var;
    }

    public void O(sj.a aVar) {
        this.f28868g = aVar;
    }

    public void P(int i10) {
        this.f28869h = i10;
    }

    public void Q(sj.a aVar) {
        this.f28876o = aVar;
    }

    public void R(float f10) {
        this.f28871j = f10;
    }

    public void S(float f10) {
        this.f28863b = f10;
    }

    public void T(float f10) {
        this.f28862a = f10;
    }

    public void U(float f10) {
        this.f28866e = f10;
    }

    public void V(float f10) {
        this.f28864c = f10;
    }

    public void W(float f10) {
        this.f28865d = f10;
    }

    public void X(e0 e0Var) {
        int i10 = e0Var.f28867f;
        if (i10 != 0) {
            this.f28867f = i10;
        }
        sj.a aVar = e0Var.f28868g;
        if (aVar != null) {
            this.f28868g = aVar;
        }
        int i11 = e0Var.f28869h;
        if (i11 != -1) {
            this.f28869h = i11;
        }
        if (this.f28870i) {
            this.f28870i = e0Var.f28870i;
        }
        float f10 = e0Var.f28871j;
        if (f10 != -1.0f) {
            this.f28871j = f10;
        }
        float f11 = e0Var.f28872k;
        if (f11 != -1.0f) {
            this.f28872k = f11;
        }
        float f12 = e0Var.f28873l;
        if (f12 != -1.0f) {
            this.f28873l = f12;
        }
        float f13 = e0Var.f28874m;
        if (f13 != -1.0f) {
            this.f28874m = f13;
        }
        float f14 = e0Var.f28875n;
        if (f14 != -1.0f) {
            this.f28875n = f14;
        }
        sj.a aVar2 = e0Var.f28876o;
        if (aVar2 != null) {
            this.f28876o = aVar2;
        }
        sj.a aVar3 = e0Var.f28877p;
        if (aVar3 != null) {
            this.f28877p = aVar3;
        }
        sj.a aVar4 = e0Var.f28878q;
        if (aVar4 != null) {
            this.f28878q = aVar4;
        }
        sj.a aVar5 = e0Var.f28879r;
        if (aVar5 != null) {
            this.f28879r = aVar5;
        }
        sj.a aVar6 = e0Var.f28880s;
        if (aVar6 != null) {
            this.f28880s = aVar6;
        }
    }

    @Override // com.lowagie.text.j
    public boolean d() {
        return true;
    }

    @Override // com.lowagie.text.j
    public boolean e(k kVar) {
        try {
            return kVar.f(this);
        } catch (DocumentException unused) {
            return false;
        }
    }

    @Override // com.lowagie.text.j
    public boolean g() {
        return false;
    }

    @Override // com.lowagie.text.j
    public ArrayList<j> h() {
        return new ArrayList<>();
    }

    public void i(e0 e0Var) {
        this.f28867f = e0Var.f28867f;
        this.f28868g = e0Var.f28868g;
        this.f28869h = e0Var.f28869h;
        this.f28870i = e0Var.f28870i;
        this.f28871j = e0Var.f28871j;
        this.f28872k = e0Var.f28872k;
        this.f28873l = e0Var.f28873l;
        this.f28874m = e0Var.f28874m;
        this.f28875n = e0Var.f28875n;
        this.f28876o = e0Var.f28876o;
        this.f28877p = e0Var.f28877p;
        this.f28878q = e0Var.f28878q;
        this.f28879r = e0Var.f28879r;
        this.f28880s = e0Var.f28880s;
    }

    public void j(int i10) {
        if (this.f28869h == -1) {
            this.f28869h = 0;
        }
        this.f28869h = (~i10) & this.f28869h;
    }

    public sj.a k() {
        return this.f28868g;
    }

    public int l() {
        return this.f28869h;
    }

    public sj.a m() {
        return this.f28876o;
    }

    public sj.a n() {
        sj.a aVar = this.f28880s;
        if (aVar == null) {
            return this.f28876o;
        }
        return aVar;
    }

    public sj.a o() {
        sj.a aVar = this.f28877p;
        if (aVar == null) {
            return this.f28876o;
        }
        return aVar;
    }

    public sj.a p() {
        sj.a aVar = this.f28878q;
        if (aVar == null) {
            return this.f28876o;
        }
        return aVar;
    }

    public sj.a q() {
        sj.a aVar = this.f28879r;
        if (aVar == null) {
            return this.f28876o;
        }
        return aVar;
    }

    public float r() {
        return this.f28871j;
    }

    public float s() {
        return G(this.f28875n, 2);
    }

    public float t() {
        return G(this.f28872k, 4);
    }

    public String toString() {
        return "Rectangle: " + H() + 'x' + y() + " (rot: " + this.f28867f + " degrees)";
    }

    @Override // com.lowagie.text.j
    public int type() {
        return 30;
    }

    public float u() {
        return G(this.f28873l, 8);
    }

    public float v() {
        return G(this.f28874m, 1);
    }

    public float w() {
        return this.f28863b;
    }

    public float x(float f10) {
        return this.f28863b + f10;
    }

    public float y() {
        return this.f28865d - this.f28863b;
    }

    public float z() {
        return this.f28862a;
    }

    public e0(float f10, float f11) {
        this(0.0f, 0.0f, f10, f11);
    }

    public e0(e0 e0Var) {
        this(e0Var.f28862a, e0Var.f28863b, e0Var.f28864c, e0Var.f28865d);
        i(e0Var);
    }
}
