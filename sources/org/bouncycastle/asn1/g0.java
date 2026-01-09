package org.bouncycastle.asn1;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes5.dex */
public abstract class g0 extends c0 {

    /* renamed from: b  reason: collision with root package name */
    final a0 f49756b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public g0(Class cls, int i10) {
        super(cls);
        this.f49756b = a0.a(0, i10);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final t a(t tVar) {
        if (this.f49725a.isInstance(tVar)) {
            return tVar;
        }
        throw new IllegalStateException("unexpected object: " + tVar.getClass().getName());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final t b(byte[] bArr) {
        return a(t.o(bArr));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public t c(w wVar) {
        throw new IllegalStateException("unexpected implicit constructed encoding");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public t d(k1 k1Var) {
        throw new IllegalStateException("unexpected implicit primitive encoding");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final t e(b0 b0Var, boolean z10) {
        if (128 == b0Var.C()) {
            return a(b0Var.w(z10, this));
        }
        throw new IllegalStateException("this method only valid for CONTEXT_SPECIFIC tags");
    }
}
