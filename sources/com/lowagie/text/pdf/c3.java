package com.lowagie.text.pdf;
/* compiled from: PdfShadingPattern.java */
/* loaded from: classes4.dex */
public class c3 extends d1 {

    /* renamed from: k  reason: collision with root package name */
    protected b3 f29379k;

    /* renamed from: l  reason: collision with root package name */
    protected q3 f29380l;

    /* renamed from: m  reason: collision with root package name */
    protected float[] f29381m;

    /* renamed from: n  reason: collision with root package name */
    protected a2 f29382n;

    /* renamed from: o  reason: collision with root package name */
    protected u1 f29383o;

    /* JADX INFO: Access modifiers changed from: package-private */
    public void I() {
        D(a2.f29202qa, N());
        D(a2.f29091h7, new p0(this.f29381m));
        this.f29380l.E(this, L());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public k J() {
        return this.f29379k.b();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public a2 K() {
        return this.f29382n;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public u1 L() {
        if (this.f29383o == null) {
            this.f29383o = this.f29380l.f0();
        }
        return this.f29383o;
    }

    public b3 M() {
        return this.f29379k;
    }

    u1 N() {
        return this.f29379k.d();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void O(int i10) {
        this.f29382n = new a2("P" + i10);
    }
}
