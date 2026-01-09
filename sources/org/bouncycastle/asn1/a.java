package org.bouncycastle.asn1;
/* loaded from: classes5.dex */
public abstract class a extends b0 {

    /* renamed from: e  reason: collision with root package name */
    final b0 f49711e;

    /* JADX INFO: Access modifiers changed from: package-private */
    public a(b0 b0Var) {
        super(b0Var.f49718a, I(b0Var.f49719b), b0Var.f49720c, b0Var.f49721d);
        this.f49711e = b0Var;
    }

    private static int I(int i10) {
        if (64 == i10) {
            return i10;
        }
        throw new IllegalArgumentException();
    }

    @Override // org.bouncycastle.asn1.b0
    public boolean E(int i10) {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // org.bouncycastle.asn1.b0
    public w H(t tVar) {
        return this.f49711e.H(tVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // org.bouncycastle.asn1.t
    public void i(s sVar, boolean z10) {
        this.f49711e.i(sVar, z10);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // org.bouncycastle.asn1.t
    public boolean j() {
        return this.f49711e.j();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // org.bouncycastle.asn1.t
    public int m(boolean z10) {
        return this.f49711e.m(z10);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // org.bouncycastle.asn1.b0, org.bouncycastle.asn1.t
    public t p() {
        return new z0((b0) this.f49711e.p());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // org.bouncycastle.asn1.b0, org.bouncycastle.asn1.t
    public t q() {
        return new w1((b0) this.f49711e.q());
    }
}
