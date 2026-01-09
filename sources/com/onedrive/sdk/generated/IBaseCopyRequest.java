package com.onedrive.sdk.generated;

import com.onedrive.sdk.concurrency.AsyncMonitor;
import com.onedrive.sdk.concurrency.ICallback;
import com.onedrive.sdk.extensions.ICopyRequest;
import com.onedrive.sdk.extensions.Item;
/* loaded from: classes3.dex */
public interface IBaseCopyRequest {
    @Deprecated
    AsyncMonitor<Item> create();

    @Deprecated
    void create(ICallback<AsyncMonitor<Item>> iCallback);

    ICopyRequest expand(String str);

    AsyncMonitor<Item> post();

    void post(ICallback<AsyncMonitor<Item>> iCallback);

    ICopyRequest select(String str);

    ICopyRequest top(int i10);
}
