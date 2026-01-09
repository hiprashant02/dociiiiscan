package ub;

import com.google.android.gms.tasks.TaskCompletionSource;
/* compiled from: com.google.android.play:review@@2.0.1 */
/* loaded from: classes3.dex */
public abstract class j implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    private final TaskCompletionSource f53585a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public j() {
        this.f53585a = null;
    }

    protected abstract void a();

    /* JADX INFO: Access modifiers changed from: package-private */
    public final TaskCompletionSource b() {
        return this.f53585a;
    }

    public final void c(Exception exc) {
        TaskCompletionSource taskCompletionSource = this.f53585a;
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

    public j(TaskCompletionSource taskCompletionSource) {
        this.f53585a = taskCompletionSource;
    }
}
