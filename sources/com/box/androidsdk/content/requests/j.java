package com.box.androidsdk.content.requests;

import com.box.androidsdk.content.models.BoxFile;
import com.box.androidsdk.content.models.BoxSession;
import com.box.androidsdk.content.requests.BoxRequest;
import java.io.InputStream;
/* compiled from: BoxRequestsFile.java */
/* loaded from: classes.dex */
public class j extends g<BoxFile, j> {

    /* renamed from: k  reason: collision with root package name */
    String f9422k;

    public j(InputStream inputStream, String str, String str2, String str3, BoxSession boxSession) {
        super(BoxFile.class, inputStream, str3, boxSession);
        this.mRequestUrlString = str3;
        this.mRequestMethod = BoxRequest.Methods.POST;
        this.f9419h = str;
        this.f9415d = inputStream;
        this.f9422k = str2;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.box.androidsdk.content.requests.g
    public f b() {
        f b10 = super.b();
        b10.d("parent_id", this.f9422k);
        return b10;
    }
}
