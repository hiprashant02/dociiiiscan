package io.opentelemetry.context;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class e implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Context f46766a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Runnable f46767b;

    public /* synthetic */ e(Context context, Runnable runnable) {
        this.f46766a = context;
        this.f46767b = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f46766a.lambda$wrap$1(this.f46767b);
    }
}
