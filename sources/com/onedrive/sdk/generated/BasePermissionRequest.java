package com.onedrive.sdk.generated;

import com.onedrive.sdk.concurrency.ICallback;
import com.onedrive.sdk.extensions.IOneDriveClient;
import com.onedrive.sdk.extensions.IPermissionRequest;
import com.onedrive.sdk.extensions.Permission;
import com.onedrive.sdk.extensions.PermissionRequest;
import com.onedrive.sdk.http.BaseRequest;
import com.onedrive.sdk.http.HttpMethod;
import com.onedrive.sdk.options.Option;
import com.onedrive.sdk.options.QueryOption;
import java.util.List;
/* loaded from: classes3.dex */
public class BasePermissionRequest extends BaseRequest implements IBasePermissionRequest {
    public BasePermissionRequest(String str, IOneDriveClient iOneDriveClient, List<Option> list) {
        super(str, iOneDriveClient, list, Permission.class);
    }

    @Override // com.onedrive.sdk.generated.IBasePermissionRequest
    @Deprecated
    public void create(Permission permission, ICallback<Permission> iCallback) {
        post(permission, iCallback);
    }

    @Override // com.onedrive.sdk.generated.IBasePermissionRequest
    public void delete(ICallback<Void> iCallback) {
        send(HttpMethod.DELETE, iCallback, null);
    }

    @Override // com.onedrive.sdk.generated.IBasePermissionRequest
    public void get(ICallback<Permission> iCallback) {
        send(HttpMethod.GET, iCallback, null);
    }

    @Override // com.onedrive.sdk.generated.IBasePermissionRequest
    public void patch(Permission permission, ICallback<Permission> iCallback) {
        send(HttpMethod.PATCH, iCallback, permission);
    }

    @Override // com.onedrive.sdk.generated.IBasePermissionRequest
    public void post(Permission permission, ICallback<Permission> iCallback) {
        send(HttpMethod.POST, iCallback, permission);
    }

    @Override // com.onedrive.sdk.generated.IBasePermissionRequest
    @Deprecated
    public void update(Permission permission, ICallback<Permission> iCallback) {
        patch(permission, iCallback);
    }

    @Override // com.onedrive.sdk.generated.IBasePermissionRequest
    @Deprecated
    public Permission create(Permission permission) {
        return post(permission);
    }

    @Override // com.onedrive.sdk.generated.IBasePermissionRequest
    public void delete() {
        send(HttpMethod.DELETE, null);
    }

    @Override // com.onedrive.sdk.generated.IBasePermissionRequest
    public IPermissionRequest expand(String str) {
        getQueryOptions().add(new QueryOption("expand", str));
        return (PermissionRequest) this;
    }

    @Override // com.onedrive.sdk.generated.IBasePermissionRequest
    public Permission get() {
        return (Permission) send(HttpMethod.GET, null);
    }

    @Override // com.onedrive.sdk.generated.IBasePermissionRequest
    public Permission patch(Permission permission) {
        return (Permission) send(HttpMethod.PATCH, permission);
    }

    @Override // com.onedrive.sdk.generated.IBasePermissionRequest
    public Permission post(Permission permission) {
        return (Permission) send(HttpMethod.POST, permission);
    }

    @Override // com.onedrive.sdk.generated.IBasePermissionRequest
    public IPermissionRequest select(String str) {
        getQueryOptions().add(new QueryOption("select", str));
        return (PermissionRequest) this;
    }

    @Override // com.onedrive.sdk.generated.IBasePermissionRequest
    public IPermissionRequest top(int i10) {
        List<QueryOption> queryOptions = getQueryOptions();
        queryOptions.add(new QueryOption("top", i10 + ""));
        return (PermissionRequest) this;
    }

    @Override // com.onedrive.sdk.generated.IBasePermissionRequest
    @Deprecated
    public Permission update(Permission permission) {
        return patch(permission);
    }
}
