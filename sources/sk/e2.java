package sk;
/* compiled from: Executors.kt */
/* loaded from: classes5.dex */
final class e2 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    private final d0 f52536a;

    /* renamed from: b  reason: collision with root package name */
    private final m<xj.e0> f52537b;

    /* JADX WARN: Multi-variable type inference failed */
    public e2(d0 d0Var, m<? super xj.e0> mVar) {
        this.f52536a = d0Var;
        this.f52537b = mVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f52537b.m(this.f52536a, xj.e0.f54843a);
    }
}
