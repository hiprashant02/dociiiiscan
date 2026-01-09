package com.onedrive.sdk.generated;

import com.onedrive.sdk.concurrency.ICallback;
import com.onedrive.sdk.extensions.Drive;
import com.onedrive.sdk.http.IHttpRequest;
/* loaded from: classes3.dex */
public interface IBaseDriveRequest extends IHttpRequest {
    @Deprecated
    Drive create(Drive drive);

    @Deprecated
    void create(Drive drive, ICallback<Drive> iCallback);

    void delete();

    void delete(ICallback<Void> iCallback);

    IBaseDriveRequest expand(String str);

    Drive get();

    void get(ICallback<Drive> iCallback);

    Drive patch(Drive drive);

    void patch(Drive drive, ICallback<Drive> iCallback);

    Drive post(Drive drive);

    void post(Drive drive, ICallback<Drive> iCallback);

    IBaseDriveRequest select(String str);

    IBaseDriveRequest top(int i10);

    @Deprecated
    Drive update(Drive drive);

    @Deprecated
    void update(Drive drive, ICallback<Drive> iCallback);
}
