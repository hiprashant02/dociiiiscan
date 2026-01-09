package z;

import java.util.concurrent.ScheduledFuture;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class l implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ScheduledFuture f55469a;

    public /* synthetic */ l(ScheduledFuture scheduledFuture) {
        this.f55469a = scheduledFuture;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f55469a.cancel(true);
    }
}
