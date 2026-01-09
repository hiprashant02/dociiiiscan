package j2;
/* compiled from: StopWorkRunnable.kt */
/* loaded from: classes.dex */
public final class w implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    private final androidx.work.impl.u f46918a;

    /* renamed from: b  reason: collision with root package name */
    private final androidx.work.impl.a0 f46919b;

    /* renamed from: c  reason: collision with root package name */
    private final boolean f46920c;

    /* renamed from: d  reason: collision with root package name */
    private final int f46921d;

    public w(androidx.work.impl.u processor, androidx.work.impl.a0 token, boolean z10, int i10) {
        kotlin.jvm.internal.r.g(processor, "processor");
        kotlin.jvm.internal.r.g(token, "token");
        this.f46918a = processor;
        this.f46919b = token;
        this.f46920c = z10;
        this.f46921d = i10;
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean w10;
        if (this.f46920c) {
            w10 = this.f46918a.v(this.f46919b, this.f46921d);
        } else {
            w10 = this.f46918a.w(this.f46919b, this.f46921d);
        }
        androidx.work.n e10 = androidx.work.n.e();
        String i10 = androidx.work.n.i("StopWorkRunnable");
        e10.a(i10, "StopWorkRunnable for " + this.f46919b.a().b() + "; Processor.stopWork = " + w10);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public w(androidx.work.impl.u processor, androidx.work.impl.a0 token, boolean z10) {
        this(processor, token, z10, -512);
        kotlin.jvm.internal.r.g(processor, "processor");
        kotlin.jvm.internal.r.g(token, "token");
    }
}
