package com.box.androidsdk.content.requests;

import android.text.TextUtils;
import com.box.androidsdk.content.models.BoxJsonObject;
import com.box.androidsdk.content.models.BoxRepresentation;
import com.box.androidsdk.content.models.BoxSession;
import com.box.androidsdk.content.requests.BoxRequest;
import java.util.Locale;
/* compiled from: BoxRequestItem.java */
/* loaded from: classes.dex */
public abstract class d<E extends BoxJsonObject, R extends BoxRequest<E, R>> extends BoxRequest<E, R> {

    /* renamed from: c  reason: collision with root package name */
    protected static String f9403c = "fields";

    /* renamed from: a  reason: collision with root package name */
    protected String f9404a;

    /* renamed from: b  reason: collision with root package name */
    protected StringBuffer f9405b;

    public d(Class<E> cls, String str, String str2, BoxSession boxSession) {
        super(cls, str2, boxSession);
        this.f9404a = null;
        this.f9405b = new StringBuffer();
        this.mContentType = BoxRequest.ContentTypes.JSON;
        this.f9404a = str;
    }

    public R a(String... strArr) {
        if (strArr.length == 1 && strArr[0] == null) {
            this.mQueryMap.remove(f9403c);
            return this;
        }
        if (strArr.length > 0) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(strArr[0]);
            for (int i10 = 1; i10 < strArr.length; i10++) {
                sb2.append(String.format(Locale.ENGLISH, ",%s", strArr[i10]));
            }
            this.mQueryMap.put(f9403c, sb2.toString());
        }
        return this;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.box.androidsdk.content.requests.BoxRequest
    public void createHeaderMap() {
        super.createHeaderMap();
        if (!TextUtils.isEmpty(this.f9405b)) {
            this.mHeaderMap.put(BoxRepresentation.REP_HINTS_HEADER, this.f9405b.toString());
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.box.androidsdk.content.requests.BoxRequest
    public void onSendCompleted(q<E> qVar) {
        super.onSendCompleted(qVar);
        super.handleUpdateCache(qVar);
    }
}
