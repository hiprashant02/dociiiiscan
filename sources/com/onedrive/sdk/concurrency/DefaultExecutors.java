package com.onedrive.sdk.concurrency;

import com.onedrive.sdk.core.ClientException;
import com.onedrive.sdk.logger.ILogger;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadPoolExecutor;
/* loaded from: classes3.dex */
public class DefaultExecutors implements IExecutors {
    private final ThreadPoolExecutor mBackgroundExecutor = (ThreadPoolExecutor) Executors.newCachedThreadPool();
    private final SynchronousExecutor mForegroundExecutor = new SynchronousExecutor();
    private final ILogger mLogger;

    /* renamed from: com.onedrive.sdk.concurrency.DefaultExecutors$1  reason: invalid class name */
    /* loaded from: classes3.dex */
    class AnonymousClass1 implements Runnable {
        final /* synthetic */ ICallback val$callback;
        final /* synthetic */ Object val$result;

        AnonymousClass1(ICallback iCallback, Object obj) {
            this.val$callback = iCallback;
            this.val$result = obj;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.val$callback.success(this.val$result);
        }
    }

    /* renamed from: com.onedrive.sdk.concurrency.DefaultExecutors$2  reason: invalid class name */
    /* loaded from: classes3.dex */
    class AnonymousClass2 implements Runnable {
        final /* synthetic */ IProgressCallback val$callback;
        final /* synthetic */ int val$progress;
        final /* synthetic */ int val$progressMax;

        AnonymousClass2(IProgressCallback iProgressCallback, int i10, int i11) {
            this.val$callback = iProgressCallback;
            this.val$progress = i10;
            this.val$progressMax = i11;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.val$callback.progress(this.val$progress, this.val$progressMax);
        }
    }

    /* renamed from: com.onedrive.sdk.concurrency.DefaultExecutors$3  reason: invalid class name */
    /* loaded from: classes3.dex */
    class AnonymousClass3 implements Runnable {
        final /* synthetic */ ICallback val$callback;
        final /* synthetic */ ClientException val$exception;

        AnonymousClass3(ICallback iCallback, ClientException clientException) {
            this.val$callback = iCallback;
            this.val$exception = clientException;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.val$callback.failure(this.val$exception);
        }
    }

    public DefaultExecutors(ILogger iLogger) {
        this.mLogger = iLogger;
    }

    @Override // com.onedrive.sdk.concurrency.IExecutors
    public void performOnBackground(Runnable runnable) {
        ILogger iLogger = this.mLogger;
        iLogger.logDebug("Starting background task, current active count: " + this.mBackgroundExecutor.getActiveCount());
        this.mBackgroundExecutor.execute(runnable);
    }

    @Override // com.onedrive.sdk.concurrency.IExecutors
    public <Result> void performOnForeground(Result result, ICallback<Result> iCallback) {
        ILogger iLogger = this.mLogger;
        iLogger.logDebug("Starting foreground task, current active count:" + this.mForegroundExecutor.getActiveCount() + ", with result " + result);
        this.mForegroundExecutor.execute(new AnonymousClass1(iCallback, result));
    }

    @Override // com.onedrive.sdk.concurrency.IExecutors
    public <Result> void performOnForeground(int i10, int i11, IProgressCallback<Result> iProgressCallback) {
        ILogger iLogger = this.mLogger;
        iLogger.logDebug("Starting foreground task, current active count:" + this.mForegroundExecutor.getActiveCount() + ", with progress  " + i10 + ", max progress" + i11);
        this.mForegroundExecutor.execute(new AnonymousClass2(iProgressCallback, i10, i11));
    }

    @Override // com.onedrive.sdk.concurrency.IExecutors
    public <Result> void performOnForeground(ClientException clientException, ICallback<Result> iCallback) {
        ILogger iLogger = this.mLogger;
        iLogger.logDebug("Starting foreground task, current active count:" + this.mForegroundExecutor.getActiveCount() + ", with exception " + clientException);
        this.mForegroundExecutor.execute(new AnonymousClass3(iCallback, clientException));
    }
}
