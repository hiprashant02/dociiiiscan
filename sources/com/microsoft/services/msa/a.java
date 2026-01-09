package com.microsoft.services.msa;

import android.text.TextUtils;
import java.util.List;
import java.util.Locale;
import org.apache.http.NameValuePair;
import org.apache.http.client.HttpClient;
import org.apache.http.message.BasicNameValuePair;
/* compiled from: AccessTokenRequest.java */
/* loaded from: classes4.dex */
class a extends o {

    /* renamed from: d  reason: collision with root package name */
    private final String f40173d;

    /* renamed from: e  reason: collision with root package name */
    private final OAuth$GrantType f40174e;

    public a(HttpClient httpClient, String str, String str2, h hVar) {
        super(httpClient, str, hVar);
        if (!TextUtils.isEmpty(str2)) {
            this.f40173d = str2;
            this.f40174e = OAuth$GrantType.AUTHORIZATION_CODE;
            return;
        }
        throw new AssertionError();
    }

    @Override // com.microsoft.services.msa.o
    protected void a(List<NameValuePair> list) {
        list.add(new BasicNameValuePair("code", this.f40173d));
        list.add(new BasicNameValuePair("redirect_uri", this.f40235c.getDesktopUri().toString()));
        list.add(new BasicNameValuePair("grant_type", this.f40174e.toString().toLowerCase(Locale.US)));
    }
}
