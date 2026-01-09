package qn;
/* loaded from: classes5.dex */
abstract class k {

    /* renamed from: a  reason: collision with root package name */
    protected final int f51242a;

    /* renamed from: b  reason: collision with root package name */
    protected final int f51243b;

    public k(int i10) {
        this.f51242a = i10;
        this.f51243b = (1 << i10) - 1;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public short a(short s10, short s11) {
        return (short) (s10 ^ s11);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public abstract short b(short s10);

    /* JADX INFO: Access modifiers changed from: protected */
    public abstract short c(short s10, short s11);
}
