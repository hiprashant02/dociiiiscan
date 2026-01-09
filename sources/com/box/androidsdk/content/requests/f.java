package com.box.androidsdk.content.requests;

import com.box.androidsdk.content.BoxException;
import com.box.androidsdk.content.requests.BoxRequest;
import com.google.firebase.crashlytics.internal.metadata.UserMetadata;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.Charset;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;
/* compiled from: BoxRequestMultipart.java */
/* loaded from: classes.dex */
class f extends a {

    /* renamed from: i  reason: collision with root package name */
    private static final Logger f9407i = Logger.getLogger(f.class.getName());

    /* renamed from: b  reason: collision with root package name */
    private final StringBuilder f9408b;

    /* renamed from: c  reason: collision with root package name */
    private OutputStream f9409c;

    /* renamed from: d  reason: collision with root package name */
    private InputStream f9410d;

    /* renamed from: e  reason: collision with root package name */
    private String f9411e;

    /* renamed from: f  reason: collision with root package name */
    private long f9412f;

    /* renamed from: g  reason: collision with root package name */
    private Map<String, String> f9413g;

    /* renamed from: h  reason: collision with root package name */
    private boolean f9414h;

    public f(URL url, BoxRequest.Methods methods, v2.a aVar) {
        super(url, methods, aVar);
        this.f9408b = new StringBuilder();
        this.f9413g = new HashMap();
        this.f9414h = true;
        a("Content-Type", "multipart/form-data; boundary=da39a3ee5e6b4b0d3255bfef95601890afd80709");
    }

    private void i() {
        if (!this.f9414h) {
            j("\r\n");
        }
        this.f9414h = false;
        j("--");
        j("da39a3ee5e6b4b0d3255bfef95601890afd80709");
    }

    private void j(String str) {
        this.f9409c.write(str.getBytes(Charset.forName("UTF-8")));
        if (f9407i.isLoggable(Level.FINE)) {
            this.f9408b.append(str);
        }
    }

    private void k(String[][] strArr) {
        l(strArr, null);
    }

    private void l(String[][] strArr, String str) {
        i();
        j("\r\n");
        j("Content-Disposition: form-data");
        for (int i10 = 0; i10 < strArr.length; i10++) {
            j("; ");
            j(strArr[i10][0]);
            j("=\"");
            j(strArr[i10][1]);
            j("\"");
        }
        if (str != null) {
            j("\r\nContent-Type: ");
            j(str);
        }
        j("\r\n\r\n");
    }

    @Override // com.box.androidsdk.content.requests.a
    public a c(InputStream inputStream) {
        throw new UnsupportedOperationException();
    }

    public void d(String str, String str2) {
        this.f9413g.put(str, str2);
    }

    public void e(String str, Date date) {
        this.f9413g.put(str, w2.a.a(date));
    }

    public void f(InputStream inputStream, String str) {
        this.f9410d = inputStream;
        this.f9411e = str;
    }

    public void g(InputStream inputStream, String str, long j10) {
        f(inputStream, str);
        this.f9412f = j10;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void h(HttpURLConnection httpURLConnection, v2.a aVar) {
        OutputStream outputStream;
        try {
            try {
                try {
                    httpURLConnection.setChunkedStreamingMode(0);
                    httpURLConnection.setDoOutput(true);
                    httpURLConnection.setUseCaches(false);
                    this.f9409c = httpURLConnection.getOutputStream();
                    for (Map.Entry<String, String> entry : this.f9413g.entrySet()) {
                        k(new String[][]{new String[]{"name", entry.getKey()}});
                        j(entry.getValue());
                    }
                    l(new String[][]{new String[]{"name", "filename"}, new String[]{"filename", this.f9411e}}, "application/octet-stream");
                    OutputStream outputStream2 = this.f9409c;
                    if (aVar != null) {
                        outputStream2 = new w2.f(this.f9409c, aVar, this.f9412f);
                    }
                    byte[] bArr = new byte[UserMetadata.MAX_INTERNAL_KEY_SIZE];
                    int read = this.f9410d.read(bArr);
                    while (read != -1) {
                        if (!Thread.currentThread().isInterrupted()) {
                            outputStream2.write(bArr, 0, read);
                            read = this.f9410d.read(bArr);
                        } else {
                            throw new InterruptedException();
                        }
                    }
                    if (f9407i.isLoggable(Level.FINE)) {
                        this.f9408b.append("<File Contents Omitted>");
                    }
                    i();
                    j("--");
                    if (outputStream != null) {
                        try {
                            this.f9409c.close();
                        } catch (Exception unused) {
                        }
                    }
                } catch (IOException e10) {
                    throw new BoxException("Couldn't connect to the Box API due to a network error.", e10);
                }
            } catch (InterruptedException e11) {
                throw new BoxException("Thread has been interrupted", e11);
            }
        } finally {
            outputStream = this.f9409c;
            if (outputStream != null) {
                try {
                    outputStream.close();
                } catch (Exception unused2) {
                }
            }
        }
    }
}
