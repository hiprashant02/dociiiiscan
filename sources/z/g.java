package z;

import java.util.concurrent.ScheduledFuture;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class g implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ScheduledFuture f55457a;

    public /* synthetic */ g(ScheduledFuture scheduledFuture) {
        this.f55457a = scheduledFuture;
    }

    @Override // java.lang.Runnable
    public final void run() {
        n.i(this.f55457a);
    }
}
