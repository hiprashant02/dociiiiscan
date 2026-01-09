package com.box.androidsdk.content.requests;

import com.box.androidsdk.content.models.BoxSession;
import com.box.androidsdk.content.models.BoxUser;
import com.box.androidsdk.content.requests.BoxRequest;
/* compiled from: BoxRequestsUser.java */
/* loaded from: classes.dex */
public class p extends d<BoxUser, p> {
    public p(String str, BoxSession boxSession) {
        super(BoxUser.class, null, str, boxSession);
        this.mRequestMethod = BoxRequest.Methods.GET;
    }
}
