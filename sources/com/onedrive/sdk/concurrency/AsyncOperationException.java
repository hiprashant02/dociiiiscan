package com.onedrive.sdk.concurrency;

import com.onedrive.sdk.core.ClientException;
import com.onedrive.sdk.core.OneDriveErrorCodes;
import com.onedrive.sdk.extensions.AsyncOperationStatus;
/* loaded from: classes3.dex */
public class AsyncOperationException extends ClientException {
    private final AsyncOperationStatus mStatus;

    public AsyncOperationException(AsyncOperationStatus asyncOperationStatus) {
        super(asyncOperationStatus.status + ": " + asyncOperationStatus.statusDescription, null, OneDriveErrorCodes.AsyncTaskFailed);
        this.mStatus = asyncOperationStatus;
    }

    public AsyncOperationStatus getStatus() {
        return this.mStatus;
    }
}
