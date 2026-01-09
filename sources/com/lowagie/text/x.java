package com.lowagie.text;

import java.util.ArrayList;
import java.util.List;
/* compiled from: List.java */
/* loaded from: classes4.dex */
public class x implements j {

    /* renamed from: a  reason: collision with root package name */
    protected List<j> f30196a;

    /* renamed from: b  reason: collision with root package name */
    protected boolean f30197b;

    /* renamed from: c  reason: collision with root package name */
    protected boolean f30198c;

    /* renamed from: d  reason: collision with root package name */
    protected boolean f30199d;

    /* renamed from: e  reason: collision with root package name */
    protected boolean f30200e;

    /* renamed from: f  reason: collision with root package name */
    protected boolean f30201f;

    /* renamed from: g  reason: collision with root package name */
    protected int f30202g;

    /* renamed from: h  reason: collision with root package name */
    protected f f30203h;

    /* renamed from: i  reason: collision with root package name */
    protected String f30204i;

    /* renamed from: j  reason: collision with root package name */
    protected String f30205j;

    /* renamed from: k  reason: collision with root package name */
    protected float f30206k;

    /* renamed from: l  reason: collision with root package name */
    protected float f30207l;

    /* renamed from: m  reason: collision with root package name */
    protected float f30208m;

    public x() {
        this(false, false);
    }

    public float a() {
        return this.f30206k;
    }

    @Override // com.lowagie.text.j
    public boolean d() {
        return true;
    }

    @Override // com.lowagie.text.j
    public boolean e(k kVar) {
        try {
            for (j jVar : this.f30196a) {
                kVar.f(jVar);
            }
            return true;
        } catch (DocumentException unused) {
            return false;
        }
    }

    public float f() {
        return this.f30207l;
    }

    @Override // com.lowagie.text.j
    public boolean g() {
        return true;
    }

    @Override // com.lowagie.text.j
    public ArrayList<j> h() {
        ArrayList<j> arrayList = new ArrayList<>();
        for (j jVar : this.f30196a) {
            arrayList.addAll(jVar.h());
        }
        return arrayList;
    }

    public List<j> i() {
        return this.f30196a;
    }

    public boolean j() {
        return this.f30201f;
    }

    public void k() {
        float f10 = 0.0f;
        for (j jVar : this.f30196a) {
            if (jVar instanceof y) {
                f10 = Math.max(f10, ((y) jVar).u());
            }
        }
        for (j jVar2 : this.f30196a) {
            if (jVar2 instanceof y) {
                ((y) jVar2).F(f10);
            }
        }
    }

    public void l(float f10) {
        this.f30206k = f10;
    }

    public void m(float f10) {
        this.f30207l = f10;
    }

    @Override // com.lowagie.text.j
    public int type() {
        return 14;
    }

    public x(boolean z10, boolean z11) {
        this.f30196a = new ArrayList();
        this.f30197b = false;
        this.f30198c = false;
        this.f30199d = false;
        this.f30200e = false;
        this.f30201f = false;
        this.f30202g = 1;
        this.f30203h = new f("- ");
        this.f30204i = "";
        this.f30205j = ". ";
        this.f30206k = 0.0f;
        this.f30207l = 0.0f;
        this.f30208m = 0.0f;
        this.f30197b = z10;
        this.f30198c = z11;
        this.f30200e = true;
        this.f30201f = true;
    }
}
