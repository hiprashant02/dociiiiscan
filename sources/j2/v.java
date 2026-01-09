package j2;

import androidx.work.WorkerParameters;
/* compiled from: StartWorkRunnable.kt */
/* loaded from: classes.dex */
public final class v implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    private final androidx.work.impl.u f46915a;

    /* renamed from: b  reason: collision with root package name */
    private final androidx.work.impl.a0 f46916b;

    /* renamed from: c  reason: collision with root package name */
    private final WorkerParameters.a f46917c;

    public v(androidx.work.impl.u processor, androidx.work.impl.a0 startStopToken, WorkerParameters.a aVar) {
        kotlin.jvm.internal.r.g(processor, "processor");
        kotlin.jvm.internal.r.g(startStopToken, "startStopToken");
        this.f46915a = processor;
        this.f46916b = startStopToken;
        this.f46917c = aVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f46915a.s(this.f46916b, this.f46917c);
    }
}
