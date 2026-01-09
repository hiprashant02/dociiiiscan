package com.onedrive.sdk.concurrency;

import com.onedrive.sdk.core.ClientException;
import com.onedrive.sdk.core.OneDriveErrorCodes;
import com.onedrive.sdk.extensions.AsyncOperationStatus;
import com.onedrive.sdk.extensions.IOneDriveClient;
import com.onedrive.sdk.http.BaseRequest;
import com.onedrive.sdk.http.HttpMethod;
import com.onedrive.sdk.logger.ILogger;
import java.util.List;
/* loaded from: classes3.dex */
public class AsyncMonitor<T> {
    private final IOneDriveClient mClient;
    private final AsyncMonitorResponseHandler mHandler = new AsyncMonitorResponseHandler();
    private final AsyncMonitorLocation mMonitorLocation;
    private final ResultGetter<T> mResultGetter;

    /* renamed from: com.onedrive.sdk.concurrency.AsyncMonitor$1  reason: invalid class name */
    /* loaded from: classes3.dex */
    class AnonymousClass1 implements Runnable {
        final /* synthetic */ ICallback val$callback;

        AnonymousClass1(ICallback iCallback) {
            this.val$callback = iCallback;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                AsyncMonitor.this.mClient.getExecutors().performOnForeground((IExecutors) AsyncMonitor.this.getStatus(), (ICallback<IExecutors>) this.val$callback);
            } catch (ClientException e10) {
                AsyncMonitor.this.mClient.getExecutors().performOnForeground(e10, this.val$callback);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.onedrive.sdk.concurrency.AsyncMonitor$2  reason: invalid class name */
    /* loaded from: classes3.dex */
    public class AnonymousClass2 extends BaseRequest {
        AnonymousClass2(String str, IOneDriveClient iOneDriveClient, List list, Class cls) {
            super(str, iOneDriveClient, list, cls);
        }
    }

    /* renamed from: com.onedrive.sdk.concurrency.AsyncMonitor$3  reason: invalid class name */
    /* loaded from: classes3.dex */
    class AnonymousClass3 implements Runnable {
        final /* synthetic */ ICallback val$callback;

        AnonymousClass3(ICallback iCallback) {
            this.val$callback = iCallback;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                AsyncMonitor.this.mClient.getExecutors().performOnForeground((IExecutors) AsyncMonitor.this.getResult(), (ICallback<IExecutors>) this.val$callback);
            } catch (ClientException e10) {
                AsyncMonitor.this.mClient.getExecutors().performOnForeground(e10, this.val$callback);
            }
        }
    }

    /* renamed from: com.onedrive.sdk.concurrency.AsyncMonitor$4  reason: invalid class name */
    /* loaded from: classes3.dex */
    class AnonymousClass4 implements Runnable {
        final /* synthetic */ IProgressCallback val$callback;
        final /* synthetic */ long val$millisBetweenPoll;

        AnonymousClass4(long j10, IProgressCallback iProgressCallback) {
            this.val$millisBetweenPoll = j10;
            this.val$callback = iProgressCallback;
        }

        @Override // java.lang.Runnable
        public void run() {
            AsyncOperationStatus asyncOperationStatus = null;
            do {
                if (asyncOperationStatus != null) {
                    try {
                        try {
                            Thread.sleep(this.val$millisBetweenPoll);
                        } catch (InterruptedException unused) {
                            AsyncMonitor.this.mClient.getLogger().logDebug("InterruptedException ignored");
                        }
                    } catch (ClientException e10) {
                        AsyncMonitor.this.mClient.getExecutors().performOnForeground(e10, (ICallback) this.val$callback);
                        return;
                    }
                }
                asyncOperationStatus = AsyncMonitor.this.getStatus();
                if (asyncOperationStatus.percentageComplete != null) {
                    AsyncMonitor.this.mClient.getExecutors().performOnForeground(asyncOperationStatus.percentageComplete.intValue(), 100, this.val$callback);
                }
                if (AsyncMonitor.this.isCompleted(asyncOperationStatus)) {
                    break;
                }
            } while (!AsyncMonitor.this.isFailed(asyncOperationStatus));
            ILogger logger = AsyncMonitor.this.mClient.getLogger();
            logger.logDebug("Polling has completed, got final status: " + asyncOperationStatus.status);
            if (AsyncMonitor.this.isFailed(asyncOperationStatus)) {
                AsyncMonitor.this.mClient.getExecutors().performOnForeground((ClientException) new AsyncOperationException(asyncOperationStatus), (ICallback) this.val$callback);
            }
            AsyncMonitor.this.mClient.getExecutors().performOnForeground((IExecutors) AsyncMonitor.this.getResult(), (ICallback<IExecutors>) this.val$callback);
        }
    }

    public AsyncMonitor(IOneDriveClient iOneDriveClient, AsyncMonitorLocation asyncMonitorLocation, ResultGetter<T> resultGetter) {
        this.mClient = iOneDriveClient;
        this.mMonitorLocation = asyncMonitorLocation;
        this.mResultGetter = resultGetter;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isCompleted(AsyncOperationStatus asyncOperationStatus) {
        return asyncOperationStatus.status.equalsIgnoreCase("completed");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isFailed(AsyncOperationStatus asyncOperationStatus) {
        return asyncOperationStatus.status.equalsIgnoreCase("failed");
    }

    public void getResult(ICallback<T> iCallback) {
        this.mClient.getExecutors().performOnBackground(new AnonymousClass3(iCallback));
    }

    public void getStatus(ICallback<AsyncOperationStatus> iCallback) {
        this.mClient.getExecutors().performOnBackground(new AnonymousClass1(iCallback));
    }

    public void pollForResult(long j10, IProgressCallback<T> iProgressCallback) {
        ILogger logger = this.mClient.getLogger();
        logger.logDebug("Starting to poll for request " + this.mMonitorLocation.getLocation());
        this.mClient.getExecutors().performOnBackground(new AnonymousClass4(j10, iProgressCallback));
    }

    public T getResult() {
        AsyncOperationStatus status = getStatus();
        String str = status.seeOther;
        if (str != null) {
            return this.mResultGetter.getResultFrom(str, this.mClient);
        }
        throw new ClientException("Async operation '" + status.operation + "' has not completed!", null, OneDriveErrorCodes.AsyncTaskNotCompleted);
    }

    public AsyncOperationStatus getStatus() {
        AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.mMonitorLocation.getLocation(), this.mClient, null, null);
        anonymousClass2.setHttpMethod(HttpMethod.GET);
        return (AsyncOperationStatus) this.mClient.getHttpProvider().send(anonymousClass2, AsyncOperationStatus.class, (Class) null, this.mHandler);
    }
}
