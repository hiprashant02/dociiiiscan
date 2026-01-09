package com.onedrive.sdk.generated;

import com.onedrive.sdk.concurrency.AsyncMonitor;
import com.onedrive.sdk.concurrency.AsyncMonitorLocation;
import com.onedrive.sdk.concurrency.ICallback;
import com.onedrive.sdk.concurrency.IExecutors;
import com.onedrive.sdk.concurrency.ResultGetter;
import com.onedrive.sdk.core.ClientException;
import com.onedrive.sdk.extensions.CopyBody;
import com.onedrive.sdk.extensions.CopyRequest;
import com.onedrive.sdk.extensions.ICopyRequest;
import com.onedrive.sdk.extensions.IOneDriveClient;
import com.onedrive.sdk.extensions.Item;
import com.onedrive.sdk.extensions.ItemReference;
import com.onedrive.sdk.extensions.ItemRequest;
import com.onedrive.sdk.http.BaseRequest;
import com.onedrive.sdk.http.HttpMethod;
import com.onedrive.sdk.options.Option;
import com.onedrive.sdk.options.QueryOption;
import java.util.List;
/* loaded from: classes3.dex */
public class BaseCopyRequest extends BaseRequest implements IBaseCopyRequest {
    protected final CopyBody mBody;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.onedrive.sdk.generated.BaseCopyRequest$1  reason: invalid class name */
    /* loaded from: classes3.dex */
    public class AnonymousClass1 implements Runnable {
        final /* synthetic */ ICallback val$callback;

        AnonymousClass1(ICallback iCallback) {
            this.val$callback = iCallback;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                BaseCopyRequest.this.getClient().getExecutors().performOnForeground((IExecutors) BaseCopyRequest.this.post(), (ICallback<IExecutors>) this.val$callback);
            } catch (ClientException e10) {
                BaseCopyRequest.this.getClient().getExecutors().performOnForeground(e10, this.val$callback);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.onedrive.sdk.generated.BaseCopyRequest$2  reason: invalid class name */
    /* loaded from: classes3.dex */
    public class AnonymousClass2 implements ResultGetter<Item> {
        AnonymousClass2() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.onedrive.sdk.concurrency.ResultGetter
        public Item getResultFrom(String str, IOneDriveClient iOneDriveClient) {
            return new ItemRequest(str, iOneDriveClient, null).get();
        }
    }

    public BaseCopyRequest(String str, IOneDriveClient iOneDriveClient, List<Option> list, String str2, ItemReference itemReference) {
        super(str, iOneDriveClient, list, AsyncMonitorLocation.class);
        CopyBody copyBody = new CopyBody();
        this.mBody = copyBody;
        copyBody.name = str2;
        copyBody.parentReference = itemReference;
        addHeader("Prefer", "respond-async");
    }

    @Override // com.onedrive.sdk.generated.IBaseCopyRequest
    @Deprecated
    public void create(ICallback<AsyncMonitor<Item>> iCallback) {
        post(iCallback);
    }

    @Override // com.onedrive.sdk.generated.IBaseCopyRequest
    public ICopyRequest expand(String str) {
        getQueryOptions().add(new QueryOption("expand", str));
        return (CopyRequest) this;
    }

    @Override // com.onedrive.sdk.generated.IBaseCopyRequest
    public void post(ICallback<AsyncMonitor<Item>> iCallback) {
        getClient().getExecutors().performOnBackground(new AnonymousClass1(iCallback));
    }

    @Override // com.onedrive.sdk.generated.IBaseCopyRequest
    public ICopyRequest select(String str) {
        getQueryOptions().add(new QueryOption("select", str));
        return (CopyRequest) this;
    }

    @Override // com.onedrive.sdk.generated.IBaseCopyRequest
    public ICopyRequest top(int i10) {
        List<QueryOption> queryOptions = getQueryOptions();
        queryOptions.add(new QueryOption("top", i10 + ""));
        return (CopyRequest) this;
    }

    @Override // com.onedrive.sdk.generated.IBaseCopyRequest
    @Deprecated
    public AsyncMonitor<Item> create() {
        return post();
    }

    @Override // com.onedrive.sdk.generated.IBaseCopyRequest
    public AsyncMonitor<Item> post() {
        return new AsyncMonitor<>(getClient(), (AsyncMonitorLocation) send(HttpMethod.POST, this.mBody), new AnonymousClass2());
    }
}
