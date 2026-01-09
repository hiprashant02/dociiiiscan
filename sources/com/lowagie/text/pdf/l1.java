package com.lowagie.text.pdf;

import com.lowagie.text.ExceptionConverter;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PdfFont.java */
/* loaded from: classes4.dex */
public class l1 implements Comparable {

    /* renamed from: a  reason: collision with root package name */
    private c f29743a;

    /* renamed from: b  reason: collision with root package name */
    private float f29744b;

    /* renamed from: c  reason: collision with root package name */
    protected com.lowagie.text.o f29745c;

    /* renamed from: d  reason: collision with root package name */
    protected float f29746d = 1.0f;

    /* JADX INFO: Access modifiers changed from: package-private */
    public l1(c cVar, float f10) {
        this.f29744b = f10;
        this.f29743a = cVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static l1 a() {
        try {
            return new l1(c.e("Helvetica", "Cp1252", false), 12.0f);
        } catch (Exception e10) {
            throw new ExceptionConverter(e10);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public c b() {
        return this.f29743a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void c(float f10) {
        this.f29746d = f10;
    }

    @Override // java.lang.Comparable
    public int compareTo(Object obj) {
        if (this.f29745c != null) {
            return 0;
        }
        if (obj == null) {
            return -1;
        }
        try {
            l1 l1Var = (l1) obj;
            if (this.f29743a != l1Var.f29743a) {
                return 1;
            }
            if (e() == l1Var.e()) {
                return 0;
            }
            return 2;
        } catch (ClassCastException unused) {
            return -2;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void d(com.lowagie.text.o oVar) {
        this.f29745c = oVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public float e() {
        com.lowagie.text.o oVar = this.f29745c;
        if (oVar == null) {
            return this.f29744b;
        }
        return oVar.v0();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public float f() {
        return g(32);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public float g(int i10) {
        com.lowagie.text.o oVar = this.f29745c;
        if (oVar == null) {
            return this.f29743a.G(i10, this.f29744b) * this.f29746d;
        }
        return oVar.w0();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public float h(String str) {
        com.lowagie.text.o oVar = this.f29745c;
        if (oVar == null) {
            return this.f29743a.H(str, this.f29744b) * this.f29746d;
        }
        return oVar.w0();
    }
}
