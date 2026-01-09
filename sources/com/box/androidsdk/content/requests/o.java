package com.box.androidsdk.content.requests;

import com.box.androidsdk.content.BoxException;
import com.box.androidsdk.content.models.BoxFolder;
import com.box.androidsdk.content.models.BoxItem;
import com.box.androidsdk.content.models.BoxIterator;
import com.box.androidsdk.content.models.BoxIteratorItems;
import com.box.androidsdk.content.models.BoxSession;
import com.box.androidsdk.content.requests.BoxRequest;
import java.util.Iterator;
import java.util.concurrent.TimeUnit;
/* compiled from: BoxRequestsFolder.java */
/* loaded from: classes.dex */
public class o extends d<BoxFolder, o> {

    /* renamed from: g  reason: collision with root package name */
    private static int f9424g = 100;

    /* renamed from: h  reason: collision with root package name */
    public static int f9425h = 4000;

    /* renamed from: d  reason: collision with root package name */
    private String f9426d;

    /* renamed from: e  reason: collision with root package name */
    private String f9427e;

    /* renamed from: f  reason: collision with root package name */
    private int f9428f;

    public o(String str, String str2, String str3, BoxSession boxSession) {
        super(BoxFolder.class, str, str2, boxSession);
        this.f9428f = -1;
        this.mRequestMethod = BoxRequest.Methods.GET;
        this.f9426d = str;
        this.f9427e = str3;
    }

    @Override // com.box.androidsdk.content.requests.BoxRequest
    /* renamed from: b */
    public BoxFolder onSend() {
        long longValue;
        String str = this.mQueryMap.get(d.f9403c);
        m c10 = new a(this.f9426d, this.mRequestUrlString, this.mSession).a(str).c(f9424g);
        if (!w2.g.f(getIfNoneMatchEtag())) {
            c10.setIfNoneMatchEtag(getIfNoneMatchEtag());
        }
        BoxFolder boxFolder = (BoxFolder) c10.send();
        c c11 = new c().c(w2.g.b(10, 10, 3600L, TimeUnit.SECONDS));
        BoxIteratorItems itemCollection = boxFolder.getItemCollection();
        int intValue = itemCollection.offset().intValue();
        int intValue2 = itemCollection.limit().intValue();
        int i10 = this.f9428f;
        if (i10 > 0 && i10 < itemCollection.fullSize().longValue()) {
            longValue = this.f9428f;
        } else {
            longValue = itemCollection.fullSize().longValue();
        }
        while (true) {
            intValue += intValue2;
            if (intValue >= longValue) {
                break;
            }
            intValue2 = f9424g;
            c11.a(new b(this.f9426d, this.f9427e, this.mSession).a(str).c(intValue).b(intValue2));
        }
        com.eclipsesource.json.d jsonObject = boxFolder.toJsonObject();
        com.eclipsesource.json.a a10 = jsonObject.z(BoxFolder.FIELD_ITEM_COLLECTION).g().z(BoxIterator.FIELD_ENTRIES).a();
        Iterator<q> it2 = c11.send().b().iterator();
        while (it2.hasNext()) {
            q next = it2.next();
            if (next.c()) {
                Iterator<E> it3 = ((BoxIteratorItems) next.b()).iterator();
                while (it3.hasNext()) {
                    a10.x(((BoxItem) it3.next()).toJsonObject());
                }
            } else {
                throw ((BoxException) next.a());
            }
        }
        return new BoxFolder(jsonObject);
    }

    @Override // com.box.androidsdk.content.requests.BoxRequest
    /* renamed from: c */
    public o setIfNoneMatchEtag(String str) {
        return (o) super.setIfNoneMatchEtag(str);
    }

    public o d(int i10) {
        this.f9428f = i10;
        return this;
    }

    @Override // com.box.androidsdk.content.requests.BoxRequest
    public String getIfNoneMatchEtag() {
        return super.getIfNoneMatchEtag();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.box.androidsdk.content.requests.d, com.box.androidsdk.content.requests.BoxRequest
    public void onSendCompleted(q<BoxFolder> qVar) {
        super.onSendCompleted(qVar);
        super.handleUpdateCache(qVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: BoxRequestsFolder.java */
    /* loaded from: classes.dex */
    public class a extends m {
        a(String str, String str2, BoxSession boxSession) {
            super(str, str2, boxSession);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.box.androidsdk.content.requests.d, com.box.androidsdk.content.requests.BoxRequest
        public void onSendCompleted(q<BoxFolder> qVar) {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: BoxRequestsFolder.java */
    /* loaded from: classes.dex */
    public class b extends n {
        b(String str, String str2, BoxSession boxSession) {
            super(str, str2, boxSession);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.box.androidsdk.content.requests.d, com.box.androidsdk.content.requests.BoxRequest
        public void onSendCompleted(q<BoxIteratorItems> qVar) {
        }
    }
}
