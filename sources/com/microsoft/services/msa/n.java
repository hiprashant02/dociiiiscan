package com.microsoft.services.msa;

import android.text.TextUtils;
import java.util.List;
import org.apache.http.NameValuePair;
import org.apache.http.client.HttpClient;
import org.apache.http.message.BasicNameValuePair;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: RefreshAccessTokenRequest.java */
/* loaded from: classes4.dex */
public class n extends o {

    /* renamed from: d  reason: collision with root package name */
    private final OAuth$GrantType f40230d;

    /* renamed from: e  reason: collision with root package name */
    private final String f40231e;

    /* renamed from: f  reason: collision with root package name */
    private final String f40232f;

    public n(HttpClient httpClient, String str, String str2, String str3, h hVar) {
        super(httpClient, str, hVar);
        this.f40230d = OAuth$GrantType.REFRESH_TOKEN;
        if (str2 != null) {
            if (!TextUtils.isEmpty(str2)) {
                if (str3 != null) {
                    if (!TextUtils.isEmpty(str3)) {
                        this.f40231e = str2;
                        this.f40232f = str3;
                        return;
                    }
                    throw new AssertionError();
                }
                throw new AssertionError();
            }
            throw new AssertionError();
        }
        throw new AssertionError();
    }

    @Override // com.microsoft.services.msa.o
    protected void a(List<NameValuePair> list) {
        list.add(new BasicNameValuePair("refresh_token", this.f40231e));
        list.add(new BasicNameValuePair("scope", this.f40232f));
        list.add(new BasicNameValuePair("grant_type", this.f40230d.toString()));
    }
}
