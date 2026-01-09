package com.box.androidsdk.content.requests;

import com.box.androidsdk.content.models.BoxFile;
import com.box.androidsdk.content.models.BoxSession;
import com.box.androidsdk.content.requests.BoxRequest;
/* compiled from: BoxRequestsFile.java */
/* loaded from: classes.dex */
public class i extends d<BoxFile, i> {
    public i(String str, String str2, BoxSession boxSession) {
        super(BoxFile.class, str, str2, boxSession);
        this.mRequestMethod = BoxRequest.Methods.GET;
    }

    @Override // com.box.androidsdk.content.requests.BoxRequest
    /* renamed from: b */
    public i setIfNoneMatchEtag(String str) {
        return (i) super.setIfNoneMatchEtag(str);
    }

    @Override // com.box.androidsdk.content.requests.BoxRequest
    public String getIfNoneMatchEtag() {
        return super.getIfNoneMatchEtag();
    }
}
