package com.onedrive.sdk.generated;

import com.onedrive.sdk.concurrency.ICallback;
import com.onedrive.sdk.extensions.Thumbnail;
import com.onedrive.sdk.http.IHttpRequest;
/* loaded from: classes3.dex */
public interface IBaseThumbnailRequest extends IHttpRequest {
    @Deprecated
    Thumbnail create(Thumbnail thumbnail);

    @Deprecated
    void create(Thumbnail thumbnail, ICallback<Thumbnail> iCallback);

    void delete();

    void delete(ICallback<Void> iCallback);

    IBaseThumbnailRequest expand(String str);

    Thumbnail get();

    void get(ICallback<Thumbnail> iCallback);

    Thumbnail patch(Thumbnail thumbnail);

    void patch(Thumbnail thumbnail, ICallback<Thumbnail> iCallback);

    Thumbnail post(Thumbnail thumbnail);

    void post(Thumbnail thumbnail, ICallback<Thumbnail> iCallback);

    IBaseThumbnailRequest select(String str);

    IBaseThumbnailRequest top(int i10);

    @Deprecated
    Thumbnail update(Thumbnail thumbnail);

    @Deprecated
    void update(Thumbnail thumbnail, ICallback<Thumbnail> iCallback);
}
