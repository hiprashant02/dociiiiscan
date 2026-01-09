package com.bytedance.sdk.component.Ry;
/* loaded from: classes.dex */
public abstract class LbE<P, R> extends com.bytedance.sdk.component.Ry.tU<P, R> {
    private boolean Ry = true;
    private Ry tU;
    private KN zJ;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public interface Ry {
        void Ry(Object obj);

        void Ry(Throwable th2);
    }

    /* loaded from: classes.dex */
    public interface tU {
        LbE Ry();
    }

    private boolean KN() {
        if (!this.Ry) {
            QM.Ry(new IllegalStateException("Jsb async call already finished: " + Ry() + ", hashcode: " + hashCode()));
            return false;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void LbE() {
        this.Ry = false;
        this.zJ = null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void QlQ() {
        LbE();
    }

    @Override // com.bytedance.sdk.component.Ry.tU
    public /* bridge */ /* synthetic */ String Ry() {
        return super.Ry();
    }

    protected abstract void Ry(P p10, KN kn2);

    /* JADX INFO: Access modifiers changed from: protected */
    public final void zJ() {
        Ry((Throwable) null);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void Ry(R r10) {
        if (KN()) {
            this.tU.Ry(r10);
            LbE();
        }
    }

    protected final void Ry(Throwable th2) {
        if (KN()) {
            this.tU.Ry(th2);
            LbE();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void Ry(P p10, KN kn2, Ry ry) {
        this.zJ = kn2;
        this.tU = ry;
        Ry(p10, kn2);
    }
}
