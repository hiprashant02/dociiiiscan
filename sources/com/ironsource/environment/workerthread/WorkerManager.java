package com.ironsource.environment.workerthread;

import com.ironsource.environment.workerthread.WorkerResult;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.o9;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
/* loaded from: classes4.dex */
public class WorkerManager<T> {

    /* renamed from: a  reason: collision with root package name */
    List<Callable<T>> f24208a = new ArrayList();

    /* renamed from: b  reason: collision with root package name */
    private final ExecutorService f24209b;

    /* loaded from: classes4.dex */
    public interface WorkEndedListener<T> {
        void onWorkCompleted(List<WorkerResult<T>> list, long j10);

        void onWorkFailed(String str);
    }

    public WorkerManager(ExecutorService executorService) {
        this.f24209b = executorService;
    }

    public void addCallable(Callable<T> callable) {
        this.f24208a.add(callable);
    }

    public void startWork(WorkEndedListener<T> workEndedListener, long j10, TimeUnit timeUnit) {
        WorkerResult.Canceled canceled;
        if (this.f24209b.isShutdown()) {
            workEndedListener.onWorkFailed("can not start work, executor has been shut down");
        } else if (this.f24208a.isEmpty()) {
            workEndedListener.onWorkFailed("can not start work, callable list is empty");
        } else {
            long currentTimeMillis = System.currentTimeMillis();
            ArrayList arrayList = new ArrayList();
            try {
                List<Future<T>> invokeAll = this.f24209b.invokeAll(this.f24208a, j10, timeUnit);
                for (int i10 = 0; i10 < invokeAll.size(); i10++) {
                    Future<T> future = invokeAll.get(i10);
                    if (future.isDone() && !future.isCancelled()) {
                        try {
                            arrayList.add(new WorkerResult.Completed(future.get()));
                        } catch (InterruptedException e10) {
                            e = e10;
                            o9.d().a(e);
                            arrayList.add(new WorkerResult.Failed(this.f24208a.get(i10), e));
                        } catch (CancellationException e11) {
                            o9.d().a(e11);
                            canceled = new WorkerResult.Canceled(this.f24208a.get(i10));
                        } catch (ExecutionException e12) {
                            e = e12;
                            o9.d().a(e);
                            arrayList.add(new WorkerResult.Failed(this.f24208a.get(i10), e));
                        }
                    } else {
                        canceled = new WorkerResult.Canceled(this.f24208a.get(i10));
                    }
                    arrayList.add(canceled);
                }
                workEndedListener.onWorkCompleted(arrayList, System.currentTimeMillis() - currentTimeMillis);
                this.f24209b.shutdownNow();
            } catch (Exception e13) {
                o9.d().a(e13);
                IronLog.INTERNAL.error(e13.toString());
                workEndedListener.onWorkFailed("failed to invoke callables, error= " + e13.getMessage());
                this.f24209b.shutdownNow();
            }
        }
    }
}
