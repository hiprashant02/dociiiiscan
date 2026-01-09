package com.lowagie.text.pdf;
/* compiled from: PdfShading.java */
/* loaded from: classes4.dex */
public class b3 {

    /* renamed from: a  reason: collision with root package name */
    protected d1 f29344a;

    /* renamed from: b  reason: collision with root package name */
    protected q3 f29345b;

    /* renamed from: c  reason: collision with root package name */
    protected k f29346c;

    /* renamed from: d  reason: collision with root package name */
    protected a2 f29347d;

    /* renamed from: e  reason: collision with root package name */
    protected u1 f29348e;

    /* renamed from: f  reason: collision with root package name */
    private sj.a f29349f;

    /* renamed from: g  reason: collision with root package name */
    protected float[] f29350g;

    /* renamed from: h  reason: collision with root package name */
    protected boolean f29351h;

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a() {
        float[] fArr = this.f29350g;
        if (fArr != null) {
            this.f29344a.D(a2.X, new p0(fArr));
        }
        if (this.f29351h) {
            this.f29344a.D(a2.E, q0.f29843e);
        }
        this.f29345b.E(this.f29344a, d());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public k b() {
        return this.f29346c;
    }

    public sj.a c() {
        return this.f29349f;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public u1 d() {
        if (this.f29348e == null) {
            this.f29348e = this.f29345b.f0();
        }
        return this.f29348e;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void e(int i10) {
        this.f29347d = new a2("Sh" + i10);
    }
}
