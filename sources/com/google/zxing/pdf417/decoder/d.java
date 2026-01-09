package com.google.zxing.pdf417.decoder;
/* compiled from: Codeword.java */
/* loaded from: classes2.dex */
final class d {

    /* renamed from: a  reason: collision with root package name */
    private final int f20490a;

    /* renamed from: b  reason: collision with root package name */
    private final int f20491b;

    /* renamed from: c  reason: collision with root package name */
    private final int f20492c;

    /* renamed from: d  reason: collision with root package name */
    private final int f20493d;

    /* renamed from: e  reason: collision with root package name */
    private int f20494e = -1;

    /* JADX INFO: Access modifiers changed from: package-private */
    public d(int i10, int i11, int i12, int i13) {
        this.f20490a = i10;
        this.f20491b = i11;
        this.f20492c = i12;
        this.f20493d = i13;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int a() {
        return this.f20492c;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int b() {
        return this.f20491b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int c() {
        return this.f20494e;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int d() {
        return this.f20490a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int e() {
        return this.f20493d;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int f() {
        return this.f20491b - this.f20490a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean g() {
        return h(this.f20494e);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean h(int i10) {
        if (i10 != -1 && this.f20492c == (i10 % 3) * 3) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void i(int i10) {
        this.f20494e = i10;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void j() {
        this.f20494e = ((this.f20493d / 30) * 3) + (this.f20492c / 3);
    }

    public String toString() {
        return this.f20494e + "|" + this.f20493d;
    }
}
