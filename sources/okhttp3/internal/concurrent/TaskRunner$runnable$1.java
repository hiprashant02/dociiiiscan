package okhttp3.internal.concurrent;

import java.util.logging.Level;
import kotlin.jvm.internal.r;
import xj.e0;
/* compiled from: TaskRunner.kt */
/* loaded from: classes5.dex */
public final class TaskRunner$runnable$1 implements Runnable {
    final /* synthetic */ TaskRunner this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    public TaskRunner$runnable$1(TaskRunner taskRunner) {
        this.this$0 = taskRunner;
    }

    @Override // java.lang.Runnable
    public void run() {
        Task awaitTaskToRun;
        long j10;
        while (true) {
            TaskRunner taskRunner = this.this$0;
            synchronized (taskRunner) {
                awaitTaskToRun = taskRunner.awaitTaskToRun();
            }
            if (awaitTaskToRun == null) {
                return;
            }
            TaskQueue queue$okhttp = awaitTaskToRun.getQueue$okhttp();
            r.d(queue$okhttp);
            TaskRunner taskRunner2 = this.this$0;
            boolean isLoggable = TaskRunner.Companion.getLogger().isLoggable(Level.FINE);
            if (isLoggable) {
                j10 = queue$okhttp.getTaskRunner$okhttp().getBackend().nanoTime();
                TaskLoggerKt.log(awaitTaskToRun, queue$okhttp, "starting");
            } else {
                j10 = -1;
            }
            try {
                taskRunner2.runTask(awaitTaskToRun);
                e0 e0Var = e0.f54843a;
                if (isLoggable) {
                    long nanoTime = queue$okhttp.getTaskRunner$okhttp().getBackend().nanoTime() - j10;
                    TaskLoggerKt.log(awaitTaskToRun, queue$okhttp, "finished run in " + TaskLoggerKt.formatDuration(nanoTime));
                }
            } catch (Throwable th2) {
                if (isLoggable) {
                    TaskLoggerKt.log(awaitTaskToRun, queue$okhttp, "failed a run in " + TaskLoggerKt.formatDuration(queue$okhttp.getTaskRunner$okhttp().getBackend().nanoTime() - j10));
                }
                throw th2;
            }
        }
    }
}
