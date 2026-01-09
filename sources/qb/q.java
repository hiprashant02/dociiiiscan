package qb;

import com.google.android.gms.tasks.TaskCompletionSource;
/* compiled from: com.google.android.play:app-update@@2.1.0 */
/* loaded from: classes3.dex */
public abstract class q implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    private final TaskCompletionSource f51040a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public q() {
        this.f51040a = null;
    }

    protected abstract void a();

    /* JADX INFO: Access modifiers changed from: package-private */
    public final TaskCompletionSource b() {
        return this.f51040a;
    }

    public final void c(Exception exc) {
        TaskCompletionSource taskCompletionSource = this.f51040a;
        if (taskCompletionSource != null) {
            taskCompletionSource.trySetException(exc);
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            a();
        } catch (Exception e10) {
            c(e10);
        }
    }

    public q(TaskCompletionSource taskCompletionSource) {
        this.f51040a = taskCompletionSource;
    }
}
