package com.onedrive.sdk.generated;

import com.onedrive.sdk.concurrency.ICallback;
import com.onedrive.sdk.extensions.Item;
import com.onedrive.sdk.http.IHttpStreamRequest;
import java.io.InputStream;
/* loaded from: classes3.dex */
public interface IBaseItemStreamRequest extends IHttpStreamRequest {
    InputStream get();

    void get(ICallback<InputStream> iCallback);

    Item put(byte[] bArr);

    void put(byte[] bArr, ICallback<Item> iCallback);
}
