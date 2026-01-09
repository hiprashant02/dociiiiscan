package l2;

import androidx.work.impl.workers.ConstraintTrackingWorker;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class a implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ConstraintTrackingWorker f48224a;

    public /* synthetic */ a(ConstraintTrackingWorker constraintTrackingWorker) {
        this.f48224a = constraintTrackingWorker;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ConstraintTrackingWorker.c(this.f48224a);
    }
}
