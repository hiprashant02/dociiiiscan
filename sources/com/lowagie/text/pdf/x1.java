package com.lowagie.text.pdf;

import java.util.ArrayList;
import java.util.Iterator;
/* compiled from: PdfLine.java */
/* loaded from: classes4.dex */
public class x1 {

    /* renamed from: a  reason: collision with root package name */
    protected ArrayList<u0> f30079a;

    /* renamed from: b  reason: collision with root package name */
    protected float f30080b;

    /* renamed from: c  reason: collision with root package name */
    protected float f30081c;

    /* renamed from: d  reason: collision with root package name */
    protected int f30082d;

    /* renamed from: e  reason: collision with root package name */
    protected float f30083e;

    /* renamed from: f  reason: collision with root package name */
    protected com.lowagie.text.f f30084f;

    /* renamed from: g  reason: collision with root package name */
    protected float f30085g;

    /* renamed from: h  reason: collision with root package name */
    protected boolean f30086h;

    /* renamed from: i  reason: collision with root package name */
    protected float f30087i;

    /* renamed from: j  reason: collision with root package name */
    protected boolean f30088j;

    /* JADX INFO: Access modifiers changed from: package-private */
    public x1(float f10, float f11, int i10, float f12) {
        this.f30084f = null;
        this.f30086h = false;
        this.f30088j = false;
        this.f30080b = f10;
        float f13 = f11 - f10;
        this.f30081c = f13;
        this.f30087i = f13;
        this.f30082d = i10;
        this.f30083e = f12;
        this.f30079a = new ArrayList<>();
    }

    private void c(u0 u0Var) {
        if (u0Var.f29989l && u0Var.q()) {
            float v02 = u0Var.g().v0() + u0Var.i() + u0Var.g().v();
            if (v02 > this.f30083e) {
                this.f30083e = v02;
            }
        }
        this.f30079a.add(u0Var);
    }

    public int a() {
        Iterator<u0> it2 = this.f30079a.iterator();
        int i10 = 0;
        while (it2.hasNext()) {
            i10 += it2.next().z();
        }
        return i10;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public u0 b(u0 u0Var) {
        boolean z10;
        if (u0Var == null || u0Var.toString().equals("")) {
            return null;
        }
        u0 C = u0Var.C(this.f30081c);
        if (!u0Var.r() && C != null) {
            z10 = false;
        } else {
            z10 = true;
        }
        this.f30086h = z10;
        if (u0Var.v()) {
            Object[] objArr = (Object[]) u0Var.e("TAB");
            float floatValue = ((Float) objArr[1]).floatValue();
            if (((Boolean) objArr[2]).booleanValue() && floatValue < this.f30087i - this.f30081c) {
                return u0Var;
            }
            this.f30081c = this.f30087i - floatValue;
            u0Var.b(this.f30080b);
            c(u0Var);
        } else if (u0Var.y() <= 0 && !u0Var.q()) {
            if (this.f30079a.size() < 1) {
                u0 G = C.G(this.f30081c);
                this.f30081c -= C.H();
                if (C.y() > 0) {
                    c(C);
                    return G;
                }
                if (G != null) {
                    c(G);
                }
                return null;
            }
            float f10 = this.f30081c;
            ArrayList<u0> arrayList = this.f30079a;
            this.f30081c = f10 + arrayList.get(arrayList.size() - 1).F();
        } else {
            if (C != null) {
                u0Var.F();
            }
            this.f30081c -= u0Var.H();
            c(u0Var);
        }
        return C;
    }

    public float d() {
        Iterator<u0> it2 = this.f30079a.iterator();
        float f10 = 0.0f;
        while (it2.hasNext()) {
            u0 next = it2.next();
            if (next.q()) {
                f10 = Math.max(f10, next.g().v0() + next.i());
            } else {
                l1 d10 = next.d();
                f10 = Math.max(f10, d10.b().t(1, d10.e()));
            }
        }
        return f10;
    }

    public u0 e(int i10) {
        if (i10 >= 0 && i10 < this.f30079a.size()) {
            return this.f30079a.get(i10);
        }
        return null;
    }

    public float f() {
        Iterator<u0> it2 = this.f30079a.iterator();
        float f10 = 0.0f;
        while (it2.hasNext()) {
            u0 next = it2.next();
            if (next.q()) {
                f10 = Math.min(f10, next.i());
            } else {
                l1 d10 = next.d();
                f10 = Math.min(f10, d10.b().t(3, d10.e()));
            }
        }
        return f10;
    }

    public int g() {
        int size = this.f30079a.size() - 1;
        while (size >= 0 && !this.f30079a.get(size).u()) {
            size--;
        }
        return size;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public float[] h() {
        Iterator<u0> it2 = this.f30079a.iterator();
        float f10 = 0.0f;
        float f11 = -10000.0f;
        while (it2.hasNext()) {
            u0 next = it2.next();
            if (!next.q()) {
                f10 = Math.max(next.d().e(), f10);
            } else {
                f11 = Math.max(next.g().v0() + next.i(), f11);
            }
        }
        return new float[]{f10, f11};
    }

    public float i() {
        return this.f30087i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int j() {
        Iterator<u0> it2 = this.f30079a.iterator();
        int i10 = 0;
        while (it2.hasNext()) {
            u0 next = it2.next();
            if (next.v()) {
                return 0;
            }
            if (next.p()) {
                i10++;
            }
        }
        return i10;
    }

    public boolean k() {
        int i10 = this.f30082d;
        if ((i10 == 3 || i10 == 8) && this.f30081c != 0.0f) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public float l() {
        return this.f30083e;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public float m() {
        if (this.f30088j) {
            int i10 = this.f30082d;
            if (i10 != 0) {
                if (i10 != 1) {
                    return this.f30080b;
                }
                return this.f30080b + (this.f30081c / 2.0f);
            }
            return this.f30080b + this.f30081c;
        }
        if (j() == 0) {
            int i11 = this.f30082d;
            if (i11 != 1) {
                if (i11 == 2) {
                    return this.f30080b + this.f30081c;
                }
            } else {
                return this.f30080b + (this.f30081c / 2.0f);
            }
        }
        return this.f30080b;
    }

    public boolean n() {
        if (this.f30086h && this.f30082d != 8) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean o() {
        return this.f30088j;
    }

    public Iterator p() {
        return this.f30079a.iterator();
    }

    public float q() {
        return this.f30085g;
    }

    public com.lowagie.text.f r() {
        return this.f30084f;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int s() {
        String x1Var = toString();
        int length = x1Var.length();
        int i10 = 0;
        for (int i11 = 0; i11 < length; i11++) {
            if (x1Var.charAt(i11) == ' ') {
                i10++;
            }
        }
        return i10;
    }

    public void t() {
        if (this.f30082d == 3) {
            this.f30082d = 0;
        }
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        Iterator<u0> it2 = this.f30079a.iterator();
        while (it2.hasNext()) {
            sb2.append(it2.next().toString());
        }
        return sb2.toString();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void u(float f10) {
        this.f30080b += f10;
        this.f30081c -= f10;
    }

    public void v(com.lowagie.text.y yVar) {
        this.f30084f = yVar.O();
        this.f30085g = yVar.u();
    }

    public int w() {
        return this.f30079a.size();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public float x() {
        return this.f30081c;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public x1(float f10, float f11, float f12, int i10, boolean z10, ArrayList<u0> arrayList, boolean z11) {
        this.f30084f = null;
        this.f30080b = f10;
        this.f30087i = f11;
        this.f30081c = f12;
        this.f30082d = i10;
        this.f30079a = arrayList;
        this.f30086h = z10;
        this.f30088j = z11;
    }
}
