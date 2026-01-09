package com.microsoft.identity.client.internal;

import com.microsoft.identity.client.exception.MsalException;
/* loaded from: classes4.dex */
public class AsyncResult<T> {
    private MsalException mMsalException;
    private T mResult;

    public AsyncResult(T t10, MsalException msalException) {
        this.mResult = t10;
        this.mMsalException = msalException;
    }

    public MsalException getException() {
        return this.mMsalException;
    }

    public T getResult() {
        return this.mResult;
    }

    public boolean getSuccess() {
        if (this.mMsalException == null) {
            return true;
        }
        return false;
    }
}
