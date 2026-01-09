package com.box.androidsdk.content.requests;

import com.box.androidsdk.content.BoxException;
import com.google.firebase.crashlytics.internal.metadata.UserMetadata;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.util.zip.GZIPInputStream;
/* compiled from: BoxHttpResponse.java */
/* loaded from: classes.dex */
public class b {

    /* renamed from: a  reason: collision with root package name */
    protected final HttpURLConnection f9395a;

    /* renamed from: b  reason: collision with root package name */
    protected int f9396b;

    /* renamed from: c  reason: collision with root package name */
    protected String f9397c;

    /* renamed from: d  reason: collision with root package name */
    private String f9398d;

    /* renamed from: e  reason: collision with root package name */
    private String f9399e;

    /* renamed from: f  reason: collision with root package name */
    private InputStream f9400f = null;

    public b(HttpURLConnection httpURLConnection) {
        this.f9395a = httpURLConnection;
    }

    private static boolean e(int i10) {
        if (i10 >= 400) {
            return true;
        }
        return false;
    }

    private String g(InputStream inputStream) {
        if (inputStream == null) {
            return null;
        }
        String str = this.f9399e;
        if (str != null && str.equalsIgnoreCase("gzip")) {
            inputStream = new GZIPInputStream(inputStream);
        }
        StringBuilder sb2 = new StringBuilder();
        char[] cArr = new char[UserMetadata.MAX_INTERNAL_KEY_SIZE];
        try {
            InputStreamReader inputStreamReader = new InputStreamReader(inputStream, "UTF-8");
            for (int read = inputStreamReader.read(cArr, 0, UserMetadata.MAX_INTERNAL_KEY_SIZE); read != -1; read = inputStreamReader.read(cArr, 0, UserMetadata.MAX_INTERNAL_KEY_SIZE)) {
                sb2.append(cArr, 0, read);
            }
            inputStreamReader.close();
            return sb2.toString();
        } catch (IOException e10) {
            throw new BoxException("Unable to read stream", e10);
        }
    }

    public String a() {
        return this.f9397c;
    }

    public HttpURLConnection b() {
        return this.f9395a;
    }

    public int c() {
        return this.f9396b;
    }

    public String d() {
        InputStream inputStream;
        String str = this.f9398d;
        if (str != null) {
            return str;
        }
        try {
            if (e(this.f9396b)) {
                inputStream = this.f9395a.getErrorStream();
            } else {
                inputStream = this.f9395a.getInputStream();
            }
            String g10 = g(inputStream);
            this.f9398d = g10;
            return g10;
        } catch (IOException e10) {
            throw new BoxException("Unable to get string body", e10);
        }
    }

    public void f() {
        this.f9395a.connect();
        this.f9397c = this.f9395a.getContentType();
        this.f9396b = this.f9395a.getResponseCode();
        this.f9399e = this.f9395a.getContentEncoding();
    }
}
