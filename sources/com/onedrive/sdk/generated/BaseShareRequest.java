package com.onedrive.sdk.generated;

import com.onedrive.sdk.concurrency.ICallback;
import com.onedrive.sdk.extensions.IOneDriveClient;
import com.onedrive.sdk.extensions.IShareRequest;
import com.onedrive.sdk.extensions.Share;
import com.onedrive.sdk.extensions.ShareRequest;
import com.onedrive.sdk.http.BaseRequest;
import com.onedrive.sdk.http.HttpMethod;
import com.onedrive.sdk.options.Option;
import com.onedrive.sdk.options.QueryOption;
import java.util.List;
/* loaded from: classes3.dex */
public class BaseShareRequest extends BaseRequest implements IBaseShareRequest {
    public BaseShareRequest(String str, IOneDriveClient iOneDriveClient, List<Option> list) {
        super(str, iOneDriveClient, list, Share.class);
    }

    @Override // com.onedrive.sdk.generated.IBaseShareRequest
    @Deprecated
    public void create(Share share, ICallback<Share> iCallback) {
        post(share, iCallback);
    }

    @Override // com.onedrive.sdk.generated.IBaseShareRequest
    public void delete(ICallback<Void> iCallback) {
        send(HttpMethod.DELETE, iCallback, null);
    }

    @Override // com.onedrive.sdk.generated.IBaseShareRequest
    public void get(ICallback<Share> iCallback) {
        send(HttpMethod.GET, iCallback, null);
    }

    @Override // com.onedrive.sdk.generated.IBaseShareRequest
    public void patch(Share share, ICallback<Share> iCallback) {
        send(HttpMethod.PATCH, iCallback, share);
    }

    @Override // com.onedrive.sdk.generated.IBaseShareRequest
    public void post(Share share, ICallback<Share> iCallback) {
        send(HttpMethod.POST, iCallback, share);
    }

    @Override // com.onedrive.sdk.generated.IBaseShareRequest
    @Deprecated
    public void update(Share share, ICallback<Share> iCallback) {
        patch(share, iCallback);
    }

    @Override // com.onedrive.sdk.generated.IBaseShareRequest
    @Deprecated
    public Share create(Share share) {
        return post(share);
    }

    @Override // com.onedrive.sdk.generated.IBaseShareRequest
    public void delete() {
        send(HttpMethod.DELETE, null);
    }

    @Override // com.onedrive.sdk.generated.IBaseShareRequest
    public IShareRequest expand(String str) {
        getQueryOptions().add(new QueryOption("expand", str));
        return (ShareRequest) this;
    }

    @Override // com.onedrive.sdk.generated.IBaseShareRequest
    public Share get() {
        return (Share) send(HttpMethod.GET, null);
    }

    @Override // com.onedrive.sdk.generated.IBaseShareRequest
    public Share patch(Share share) {
        return (Share) send(HttpMethod.PATCH, share);
    }

    @Override // com.onedrive.sdk.generated.IBaseShareRequest
    public Share post(Share share) {
        return (Share) send(HttpMethod.POST, share);
    }

    @Override // com.onedrive.sdk.generated.IBaseShareRequest
    public IShareRequest select(String str) {
        getQueryOptions().add(new QueryOption("select", str));
        return (ShareRequest) this;
    }

    @Override // com.onedrive.sdk.generated.IBaseShareRequest
    public IShareRequest top(int i10) {
        List<QueryOption> queryOptions = getQueryOptions();
        queryOptions.add(new QueryOption("top", i10 + ""));
        return (ShareRequest) this;
    }

    @Override // com.onedrive.sdk.generated.IBaseShareRequest
    @Deprecated
    public Share update(Share share) {
        return patch(share);
    }
}
