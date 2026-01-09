package l2;

import androidx.work.impl.workers.ConstraintTrackingWorker;
import sk.o1;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class b implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ o1 f48225a;

    public /* synthetic */ b(o1 o1Var) {
        this.f48225a = o1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ConstraintTrackingWorker.f(this.f48225a);
    }
}
