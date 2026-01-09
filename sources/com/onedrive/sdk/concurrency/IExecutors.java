package com.onedrive.sdk.concurrency;

import com.onedrive.sdk.core.ClientException;
/* loaded from: classes3.dex */
public interface IExecutors {
    void performOnBackground(Runnable runnable);

    <Result> void performOnForeground(int i10, int i11, IProgressCallback<Result> iProgressCallback);

    <Result> void performOnForeground(ClientException clientException, ICallback<Result> iCallback);

    <Result> void performOnForeground(Result result, ICallback<Result> iCallback);
}
