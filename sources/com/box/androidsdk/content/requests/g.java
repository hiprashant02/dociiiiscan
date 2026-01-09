package com.box.androidsdk.content.requests;

import com.box.androidsdk.content.models.BoxIterator;
import com.box.androidsdk.content.models.BoxIteratorBoxEntity;
import com.box.androidsdk.content.models.BoxJsonObject;
import com.box.androidsdk.content.models.BoxObject;
import com.box.androidsdk.content.models.BoxSession;
import com.box.androidsdk.content.requests.BoxRequest;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.util.Date;
/* compiled from: BoxRequestUpload.java */
/* loaded from: classes.dex */
public abstract class g<E extends BoxJsonObject, R extends BoxRequest<E, R>> extends d<E, R> {

    /* renamed from: d  reason: collision with root package name */
    InputStream f9415d;

    /* renamed from: e  reason: collision with root package name */
    long f9416e;

    /* renamed from: f  reason: collision with root package name */
    Date f9417f;

    /* renamed from: g  reason: collision with root package name */
    Date f9418g;

    /* renamed from: h  reason: collision with root package name */
    String f9419h;

    /* renamed from: i  reason: collision with root package name */
    String f9420i;

    /* renamed from: j  reason: collision with root package name */
    File f9421j;

    /* compiled from: BoxRequestUpload.java */
    /* loaded from: classes.dex */
    public static class a extends BoxRequest.b<g> {
        public a(g gVar) {
            super(gVar);
        }

        @Override // com.box.androidsdk.content.requests.BoxRequest.b
        public <T extends BoxObject> T h(Class<T> cls, b bVar) {
            return ((BoxIterator) super.h(BoxIteratorBoxEntity.class, bVar)).get(0);
        }
    }

    public g(Class<E> cls, InputStream inputStream, String str, BoxSession boxSession) {
        super(cls, null, str, boxSession);
        this.mRequestMethod = BoxRequest.Methods.POST;
        this.f9415d = inputStream;
        this.f9419h = "";
        this.mContentType = null;
        setRequestHandler(new a(this));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public f b() {
        f fVar = new f(buildUrl(), this.mRequestMethod, null);
        setHeaders(fVar);
        fVar.g(c(), this.f9419h, this.f9416e);
        Date date = this.f9417f;
        if (date != null) {
            fVar.e("content_created_at", date);
        }
        Date date2 = this.f9418g;
        if (date2 != null) {
            fVar.e("content_modified_at", date2);
        }
        return fVar;
    }

    protected InputStream c() {
        InputStream inputStream = this.f9415d;
        if (inputStream != null) {
            return inputStream;
        }
        return new FileInputStream(this.f9421j);
    }

    @Override // com.box.androidsdk.content.requests.BoxRequest
    protected com.box.androidsdk.content.requests.a createHttpRequest() {
        return b();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.box.androidsdk.content.requests.BoxRequest
    public b sendRequest(com.box.androidsdk.content.requests.a aVar, HttpURLConnection httpURLConnection) {
        if (aVar instanceof f) {
            ((f) aVar).h(httpURLConnection, null);
        }
        return super.sendRequest(aVar, httpURLConnection);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.box.androidsdk.content.requests.BoxRequest
    public void setHeaders(com.box.androidsdk.content.requests.a aVar) {
        super.setHeaders(aVar);
        String str = this.f9420i;
        if (str != null) {
            aVar.a("Content-MD5", str);
        }
    }
}
