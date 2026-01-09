package com.onedrive.sdk.generated;

import com.onedrive.sdk.concurrency.ICallback;
import com.onedrive.sdk.extensions.IOneDriveClient;
import com.onedrive.sdk.extensions.Item;
import com.onedrive.sdk.http.BaseStreamRequest;
import com.onedrive.sdk.options.Option;
import java.io.InputStream;
import java.util.List;
/* loaded from: classes3.dex */
public class BaseItemStreamRequest extends BaseStreamRequest<Item> implements IBaseItemStreamRequest {
    public BaseItemStreamRequest(String str, IOneDriveClient iOneDriveClient, List<Option> list) {
        super(str, iOneDriveClient, list, Item.class);
    }

    @Override // com.onedrive.sdk.generated.IBaseItemStreamRequest
    public void get(ICallback<InputStream> iCallback) {
        send(iCallback);
    }

    @Override // com.onedrive.sdk.generated.IBaseItemStreamRequest
    public void put(byte[] bArr, ICallback<Item> iCallback) {
        send(bArr, iCallback);
    }

    @Override // com.onedrive.sdk.generated.IBaseItemStreamRequest
    public InputStream get() {
        return send();
    }

    @Override // com.onedrive.sdk.generated.IBaseItemStreamRequest
    public Item put(byte[] bArr) {
        return send(bArr);
    }
}
