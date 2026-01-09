package com.lowagie.text;

import java.util.ArrayList;
/* compiled from: Paragraph.java */
/* loaded from: classes4.dex */
public class c0 extends d0 {

    /* renamed from: d  reason: collision with root package name */
    protected int f28848d;

    /* renamed from: e  reason: collision with root package name */
    protected int f28849e;

    /* renamed from: f  reason: collision with root package name */
    protected float f28850f;

    /* renamed from: g  reason: collision with root package name */
    protected float f28851g;

    /* renamed from: h  reason: collision with root package name */
    protected float f28852h;

    /* renamed from: i  reason: collision with root package name */
    private float f28853i;

    /* renamed from: j  reason: collision with root package name */
    protected float f28854j;

    /* renamed from: k  reason: collision with root package name */
    protected float f28855k;

    /* renamed from: l  reason: collision with root package name */
    private float f28856l;

    /* renamed from: m  reason: collision with root package name */
    protected boolean f28857m;

    public c0() {
        this.f28848d = -1;
        this.f28849e = 0;
        this.f28850f = 0.0f;
        this.f28853i = 0.0f;
        this.f28856l = 0.0f;
        this.f28857m = false;
    }

    public float A() {
        return this.f28854j;
    }

    public float B() {
        float d10;
        l lVar = this.f28859b;
        if (lVar == null) {
            d10 = this.f28850f * 12.0f;
        } else {
            d10 = lVar.d(this.f28850f);
        }
        if (d10 > 0.0f && !p()) {
            return d10;
        }
        return o() + d10;
    }

    public void C(int i10) {
        this.f28848d = i10;
    }

    public void D(float f10) {
        this.f28856l = f10;
    }

    public void E(float f10) {
        this.f28853i = f10;
    }

    public void F(float f10) {
        this.f28851g = f10;
    }

    public void G(float f10) {
        this.f28852h = f10;
    }

    public void H(float f10) {
        this.f28858a = f10;
        this.f28850f = 0.0f;
    }

    public void I(float f10, float f11) {
        this.f28858a = f10;
        this.f28850f = f11;
    }

    public void J(int i10) {
        this.f28849e = i10;
    }

    public void K(float f10) {
        this.f28855k = f10;
    }

    public void L(float f10) {
        this.f28854j = f10;
    }

    public float M() {
        return this.f28855k;
    }

    public float N() {
        return A();
    }

    @Override // com.lowagie.text.d0, java.util.ArrayList, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    /* renamed from: i */
    public boolean add(j jVar) {
        if (jVar instanceof x) {
            x xVar = (x) jVar;
            xVar.l(xVar.a() + this.f28851g);
            xVar.m(this.f28852h);
            return super.add(xVar);
        } else if (jVar instanceof o) {
            super.k(jVar);
            return true;
        } else if (jVar instanceof c0) {
            super.add(jVar);
            ArrayList<j> h10 = h();
            if (!h10.isEmpty()) {
                super.add(new f("\n", ((f) h10.get(h10.size() - 1)).j()));
            } else {
                super.add(f.f28881d);
            }
            return true;
        } else {
            return super.add(jVar);
        }
    }

    public int r() {
        return this.f28848d;
    }

    public float s() {
        return this.f28856l;
    }

    public float t() {
        return this.f28853i;
    }

    @Override // com.lowagie.text.d0, com.lowagie.text.j
    public int type() {
        return 12;
    }

    public float u() {
        return this.f28851g;
    }

    public float v() {
        return this.f28852h;
    }

    public boolean w() {
        return this.f28857m;
    }

    public float x() {
        return this.f28850f;
    }

    public int y() {
        return this.f28849e;
    }

    public float z() {
        return this.f28855k;
    }

    public c0(float f10) {
        super(f10);
        this.f28848d = -1;
        this.f28849e = 0;
        this.f28850f = 0.0f;
        this.f28853i = 0.0f;
        this.f28856l = 0.0f;
        this.f28857m = false;
    }

    public c0(f fVar) {
        super(fVar);
        this.f28848d = -1;
        this.f28849e = 0;
        this.f28850f = 0.0f;
        this.f28853i = 0.0f;
        this.f28856l = 0.0f;
        this.f28857m = false;
    }

    public c0(String str) {
        super(str);
        this.f28848d = -1;
        this.f28849e = 0;
        this.f28850f = 0.0f;
        this.f28853i = 0.0f;
        this.f28856l = 0.0f;
        this.f28857m = false;
    }

    public c0(String str, l lVar) {
        super(str, lVar);
        this.f28848d = -1;
        this.f28849e = 0;
        this.f28850f = 0.0f;
        this.f28853i = 0.0f;
        this.f28856l = 0.0f;
        this.f28857m = false;
    }

    public c0(d0 d0Var) {
        super(d0Var);
        this.f28848d = -1;
        this.f28849e = 0;
        this.f28850f = 0.0f;
        this.f28853i = 0.0f;
        this.f28856l = 0.0f;
        this.f28857m = false;
        if (d0Var instanceof c0) {
            c0 c0Var = (c0) d0Var;
            C(c0Var.f28848d);
            I(d0Var.o(), c0Var.f28850f);
            F(c0Var.u());
            G(c0Var.v());
            E(c0Var.t());
            K(c0Var.M());
            L(c0Var.N());
            D(c0Var.s());
            J(c0Var.y());
        }
    }
}
