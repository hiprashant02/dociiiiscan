package com.bumptech.glide.load.data;

import android.text.TextUtils;
import android.util.Log;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.HttpException;
import com.bumptech.glide.load.data.d;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.Map;
/* compiled from: HttpUrlFetcher.java */
/* loaded from: classes.dex */
public class j implements d<InputStream> {

    /* renamed from: g  reason: collision with root package name */
    static final b f9572g = new a();

    /* renamed from: a  reason: collision with root package name */
    private final g3.h f9573a;

    /* renamed from: b  reason: collision with root package name */
    private final int f9574b;

    /* renamed from: c  reason: collision with root package name */
    private final b f9575c;

    /* renamed from: d  reason: collision with root package name */
    private HttpURLConnection f9576d;

    /* renamed from: e  reason: collision with root package name */
    private InputStream f9577e;

    /* renamed from: f  reason: collision with root package name */
    private volatile boolean f9578f;

    /* compiled from: HttpUrlFetcher.java */
    /* loaded from: classes.dex */
    private static class a implements b {
        a() {
        }

        @Override // com.bumptech.glide.load.data.j.b
        public HttpURLConnection a(URL url) {
            return (HttpURLConnection) url.openConnection();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: HttpUrlFetcher.java */
    /* loaded from: classes.dex */
    public interface b {
        HttpURLConnection a(URL url);
    }

    public j(g3.h hVar, int i10) {
        this(hVar, i10, f9572g);
    }

    private HttpURLConnection c(URL url, Map<String, String> map) {
        try {
            HttpURLConnection a10 = this.f9575c.a(url);
            for (Map.Entry<String, String> entry : map.entrySet()) {
                a10.addRequestProperty(entry.getKey(), entry.getValue());
            }
            a10.setConnectTimeout(this.f9574b);
            a10.setReadTimeout(this.f9574b);
            a10.setUseCaches(false);
            a10.setDoInput(true);
            a10.setInstanceFollowRedirects(false);
            return a10;
        } catch (IOException e10) {
            throw new HttpException("URL.openConnection threw", 0, e10);
        }
    }

    private static int f(HttpURLConnection httpURLConnection) {
        try {
            return httpURLConnection.getResponseCode();
        } catch (IOException e10) {
            if (Log.isLoggable("HttpUrlFetcher", 3)) {
                Log.d("HttpUrlFetcher", "Failed to get a response code", e10);
                return -1;
            }
            return -1;
        }
    }

    private InputStream g(HttpURLConnection httpURLConnection) {
        try {
            if (TextUtils.isEmpty(httpURLConnection.getContentEncoding())) {
                this.f9577e = t3.c.c(httpURLConnection.getInputStream(), httpURLConnection.getContentLength());
            } else {
                if (Log.isLoggable("HttpUrlFetcher", 3)) {
                    Log.d("HttpUrlFetcher", "Got non empty content encoding: " + httpURLConnection.getContentEncoding());
                }
                this.f9577e = httpURLConnection.getInputStream();
            }
            return this.f9577e;
        } catch (IOException e10) {
            throw new HttpException("Failed to obtain InputStream", f(httpURLConnection), e10);
        }
    }

    private static boolean h(int i10) {
        if (i10 / 100 == 2) {
            return true;
        }
        return false;
    }

    private static boolean i(int i10) {
        if (i10 / 100 == 3) {
            return true;
        }
        return false;
    }

    private InputStream j(URL url, int i10, URL url2, Map<String, String> map) {
        if (i10 < 5) {
            if (url2 != null) {
                try {
                    if (url.toURI().equals(url2.toURI())) {
                        throw new HttpException("In re-direct loop", -1);
                    }
                } catch (URISyntaxException unused) {
                }
            }
            HttpURLConnection c10 = c(url, map);
            this.f9576d = c10;
            try {
                c10.connect();
                this.f9577e = this.f9576d.getInputStream();
                if (this.f9578f) {
                    return null;
                }
                int f10 = f(this.f9576d);
                if (h(f10)) {
                    return g(this.f9576d);
                }
                if (i(f10)) {
                    String headerField = this.f9576d.getHeaderField("Location");
                    if (!TextUtils.isEmpty(headerField)) {
                        try {
                            URL url3 = new URL(url, headerField);
                            b();
                            return j(url3, i10 + 1, url, map);
                        } catch (MalformedURLException e10) {
                            throw new HttpException("Bad redirect url: " + headerField, f10, e10);
                        }
                    }
                    throw new HttpException("Received empty or null redirect url", f10);
                } else if (f10 == -1) {
                    throw new HttpException(f10);
                } else {
                    try {
                        throw new HttpException(this.f9576d.getResponseMessage(), f10);
                    } catch (IOException e11) {
                        throw new HttpException("Failed to get a response message", f10, e11);
                    }
                }
            } catch (IOException e12) {
                throw new HttpException("Failed to connect or obtain data", f(this.f9576d), e12);
            }
        }
        throw new HttpException("Too many (> 5) redirects!", -1);
    }

    @Override // com.bumptech.glide.load.data.d
    public Class<InputStream> a() {
        return InputStream.class;
    }

    @Override // com.bumptech.glide.load.data.d
    public void b() {
        InputStream inputStream = this.f9577e;
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (IOException unused) {
            }
        }
        HttpURLConnection httpURLConnection = this.f9576d;
        if (httpURLConnection != null) {
            httpURLConnection.disconnect();
        }
        this.f9576d = null;
    }

    @Override // com.bumptech.glide.load.data.d
    public void cancel() {
        this.f9578f = true;
    }

    @Override // com.bumptech.glide.load.data.d
    public DataSource d() {
        return DataSource.REMOTE;
    }

    @Override // com.bumptech.glide.load.data.d
    public void e(Priority priority, d.a<? super InputStream> aVar) {
        StringBuilder sb2;
        long b10 = t3.g.b();
        try {
            try {
                aVar.f(j(this.f9573a.i(), 0, null, this.f9573a.e()));
            } catch (IOException e10) {
                if (Log.isLoggable("HttpUrlFetcher", 3)) {
                    Log.d("HttpUrlFetcher", "Failed to load data for url", e10);
                }
                aVar.c(e10);
                if (Log.isLoggable("HttpUrlFetcher", 2)) {
                    sb2 = new StringBuilder();
                } else {
                    return;
                }
            }
            if (Log.isLoggable("HttpUrlFetcher", 2)) {
                sb2 = new StringBuilder();
                sb2.append("Finished http url fetcher fetch in ");
                sb2.append(t3.g.a(b10));
                Log.v("HttpUrlFetcher", sb2.toString());
            }
        } catch (Throwable th2) {
            if (Log.isLoggable("HttpUrlFetcher", 2)) {
                Log.v("HttpUrlFetcher", "Finished http url fetcher fetch in " + t3.g.a(b10));
            }
            throw th2;
        }
    }

    j(g3.h hVar, int i10, b bVar) {
        this.f9573a = hVar;
        this.f9574b = i10;
        this.f9575c = bVar;
    }
}
