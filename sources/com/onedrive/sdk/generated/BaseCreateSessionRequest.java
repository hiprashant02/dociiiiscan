package com.onedrive.sdk.generated;

import com.onedrive.sdk.concurrency.ICallback;
import com.onedrive.sdk.extensions.ChunkedUploadSessionDescriptor;
import com.onedrive.sdk.extensions.CreateSessionBody;
import com.onedrive.sdk.extensions.CreateSessionRequest;
import com.onedrive.sdk.extensions.ICreateSessionRequest;
import com.onedrive.sdk.extensions.IOneDriveClient;
import com.onedrive.sdk.extensions.UploadSession;
import com.onedrive.sdk.http.BaseRequest;
import com.onedrive.sdk.http.HttpMethod;
import com.onedrive.sdk.options.Option;
import com.onedrive.sdk.options.QueryOption;
import java.util.List;
/* loaded from: classes3.dex */
public class BaseCreateSessionRequest extends BaseRequest implements IBaseCreateSessionRequest {
    protected final CreateSessionBody mBody;

    public BaseCreateSessionRequest(String str, IOneDriveClient iOneDriveClient, List<Option> list, ChunkedUploadSessionDescriptor chunkedUploadSessionDescriptor) {
        super(str, iOneDriveClient, list, UploadSession.class);
        CreateSessionBody createSessionBody = new CreateSessionBody();
        this.mBody = createSessionBody;
        createSessionBody.item = chunkedUploadSessionDescriptor;
    }

    @Override // com.onedrive.sdk.generated.IBaseCreateSessionRequest
    @Deprecated
    public void create(ICallback<UploadSession> iCallback) {
        post(iCallback);
    }

    @Override // com.onedrive.sdk.generated.IBaseCreateSessionRequest
    public ICreateSessionRequest expand(String str) {
        getQueryOptions().add(new QueryOption("expand", str));
        return (CreateSessionRequest) this;
    }

    @Override // com.onedrive.sdk.generated.IBaseCreateSessionRequest
    public void post(ICallback<UploadSession> iCallback) {
        send(HttpMethod.POST, iCallback, this.mBody);
    }

    @Override // com.onedrive.sdk.generated.IBaseCreateSessionRequest
    public ICreateSessionRequest select(String str) {
        getQueryOptions().add(new QueryOption("select", str));
        return (CreateSessionRequest) this;
    }

    @Override // com.onedrive.sdk.generated.IBaseCreateSessionRequest
    public ICreateSessionRequest top(int i10) {
        List<QueryOption> queryOptions = getQueryOptions();
        queryOptions.add(new QueryOption("top", i10 + ""));
        return (CreateSessionRequest) this;
    }

    @Override // com.onedrive.sdk.generated.IBaseCreateSessionRequest
    @Deprecated
    public UploadSession create() {
        return post();
    }

    @Override // com.onedrive.sdk.generated.IBaseCreateSessionRequest
    public UploadSession post() {
        return (UploadSession) send(HttpMethod.POST, this.mBody);
    }
}
