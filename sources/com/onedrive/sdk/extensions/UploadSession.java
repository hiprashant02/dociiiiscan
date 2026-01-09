package com.onedrive.sdk.extensions;

import com.onedrive.sdk.concurrency.ChunkedUploadProvider;
import com.onedrive.sdk.generated.BaseUploadSession;
import java.io.InputStream;
/* loaded from: classes3.dex */
public class UploadSession<UploadType> extends BaseUploadSession {
    public ChunkedUploadProvider createUploadProvider(IOneDriveClient iOneDriveClient, InputStream inputStream, int i10, Class<UploadType> cls) {
        return new ChunkedUploadProvider(this, iOneDriveClient, inputStream, i10, cls);
    }
}
