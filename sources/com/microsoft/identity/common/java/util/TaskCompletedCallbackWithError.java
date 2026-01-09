package com.microsoft.identity.common.java.util;
/* loaded from: classes4.dex */
public interface TaskCompletedCallbackWithError<T, U> extends TaskCompletedCallback<T> {
    void onError(U u10);
}
