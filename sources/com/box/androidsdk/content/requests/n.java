package com.box.androidsdk.content.requests;

import com.box.androidsdk.content.models.BoxIterator;
import com.box.androidsdk.content.models.BoxIteratorItems;
import com.box.androidsdk.content.models.BoxSession;
import com.box.androidsdk.content.requests.BoxRequest;
/* compiled from: BoxRequestsFolder.java */
/* loaded from: classes.dex */
public class n extends d<BoxIteratorItems, n> {
    public n(String str, String str2, BoxSession boxSession) {
        super(BoxIteratorItems.class, str, str2, boxSession);
        this.mRequestMethod = BoxRequest.Methods.GET;
        this.mQueryMap.put(BoxIterator.FIELD_LIMIT, "1000");
        this.mQueryMap.put("offset", "0");
    }

    public n b(int i10) {
        this.mQueryMap.put(BoxIterator.FIELD_LIMIT, String.valueOf(i10));
        return this;
    }

    public n c(int i10) {
        this.mQueryMap.put("offset", String.valueOf(i10));
        return this;
    }
}
