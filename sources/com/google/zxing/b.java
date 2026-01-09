package com.google.zxing;
/* compiled from: BinaryBitmap.java */
/* loaded from: classes2.dex */
public final class b {

    /* renamed from: a  reason: collision with root package name */
    private final a f20344a;

    /* renamed from: b  reason: collision with root package name */
    private he.b f20345b;

    public b(a aVar) {
        if (aVar != null) {
            this.f20344a = aVar;
            return;
        }
        throw new IllegalArgumentException("Binarizer must be non-null.");
    }

    public he.b a() {
        if (this.f20345b == null) {
            this.f20345b = this.f20344a.b();
        }
        return this.f20345b;
    }

    public he.a b(int i10, he.a aVar) {
        return this.f20344a.c(i10, aVar);
    }

    public int c() {
        return this.f20344a.d();
    }

    public int d() {
        return this.f20344a.f();
    }

    public boolean e() {
        return this.f20344a.e().e();
    }

    public b f() {
        return new b(this.f20344a.a(this.f20344a.e().f()));
    }

    public String toString() {
        try {
            return a().toString();
        } catch (NotFoundException unused) {
            return "";
        }
    }
}
