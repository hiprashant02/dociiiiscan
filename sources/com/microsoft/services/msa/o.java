package com.microsoft.services.msa;

import android.text.TextUtils;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.List;
import org.apache.http.NameValuePair;
import org.apache.http.client.ClientProtocolException;
import org.apache.http.client.HttpClient;
import org.apache.http.client.entity.UrlEncodedFormEntity;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.message.BasicNameValuePair;
import org.apache.http.util.EntityUtils;
import org.json.JSONException;
import org.json.JSONObject;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: TokenRequest.java */
/* loaded from: classes4.dex */
public abstract class o {

    /* renamed from: a  reason: collision with root package name */
    protected final HttpClient f40233a;

    /* renamed from: b  reason: collision with root package name */
    protected final String f40234b;

    /* renamed from: c  reason: collision with root package name */
    protected final h f40235c;

    public o(HttpClient httpClient, String str, h hVar) {
        if (httpClient != null) {
            if (str != null) {
                if (!TextUtils.isEmpty(str)) {
                    this.f40233a = httpClient;
                    this.f40234b = str;
                    this.f40235c = hVar;
                    return;
                }
                throw new AssertionError();
            }
            throw new AssertionError();
        }
        throw new AssertionError();
    }

    protected abstract void a(List<NameValuePair> list);

    public k b() {
        HttpPost httpPost = new HttpPost(this.f40235c.getTokenUri().toString());
        ArrayList arrayList = new ArrayList();
        arrayList.add(new BasicNameValuePair("client_id", this.f40234b));
        a(arrayList);
        try {
            UrlEncodedFormEntity urlEncodedFormEntity = new UrlEncodedFormEntity(arrayList, "UTF-8");
            urlEncodedFormEntity.setContentType("application/x-www-form-urlencoded;charset=UTF-8");
            httpPost.setEntity(urlEncodedFormEntity);
            try {
                try {
                    try {
                        JSONObject jSONObject = new JSONObject(EntityUtils.toString(this.f40233a.execute(httpPost).getEntity()));
                        if (i.f(jSONObject)) {
                            return i.b(jSONObject);
                        }
                        if (m.n(jSONObject)) {
                            return m.c(jSONObject);
                        }
                        throw new LiveAuthException("An error occured while communicating with the server during the operation. Please try again later.");
                    } catch (JSONException e10) {
                        throw new LiveAuthException("An error occured while communicating with the server during the operation. Please try again later.", e10);
                    }
                } catch (IOException e11) {
                    throw new LiveAuthException("An error occured while communicating with the server during the operation. Please try again later.", e11);
                }
            } catch (IOException e12) {
                throw new LiveAuthException("An error occured while communicating with the server during the operation. Please try again later.", e12);
            } catch (ClientProtocolException e13) {
                throw new LiveAuthException("An error occured while communicating with the server during the operation. Please try again later.", e13);
            }
        } catch (UnsupportedEncodingException e14) {
            throw new LiveAuthException("An error occured on the client during the operation.", e14);
        }
    }
}
