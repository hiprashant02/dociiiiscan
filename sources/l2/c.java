package l2;

import androidx.work.impl.workers.ConstraintTrackingWorker;
import com.google.common.util.concurrent.f;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class c implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ConstraintTrackingWorker f48226a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ f f48227b;

    public /* synthetic */ c(ConstraintTrackingWorker constraintTrackingWorker, f fVar) {
        this.f48226a = constraintTrackingWorker;
        this.f48227b = fVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ConstraintTrackingWorker.g(this.f48226a, this.f48227b);
    }
}
