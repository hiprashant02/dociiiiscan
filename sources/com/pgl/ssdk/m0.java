package com.pgl.ssdk;

import android.content.Context;
import com.google.api.client.http.HttpMethods;
import com.microsoft.identity.common.java.eststelemetry.SchemaConstants;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.util.Locale;
import zendesk.core.Constants;
/* loaded from: classes3.dex */
public abstract class m0 {

    /* renamed from: b  reason: collision with root package name */
    private Context f40534b;

    /* renamed from: c  reason: collision with root package name */
    private String f40535c;

    /* renamed from: d  reason: collision with root package name */
    private int f40536d;

    /* renamed from: e  reason: collision with root package name */
    private int f40537e;

    /* renamed from: f  reason: collision with root package name */
    private byte[] f40538f;

    /* renamed from: a  reason: collision with root package name */
    public String f40533a = "";

    /* renamed from: g  reason: collision with root package name */
    private int f40539g = -1;

    /* renamed from: h  reason: collision with root package name */
    private byte[] f40540h = null;

    /* renamed from: i  reason: collision with root package name */
    private int f40541i = 10000;

    /* renamed from: j  reason: collision with root package name */
    private int f40542j = 2;

    /* renamed from: k  reason: collision with root package name */
    private int f40543k = 0;

    /* renamed from: l  reason: collision with root package name */
    private boolean f40544l = false;

    /* renamed from: m  reason: collision with root package name */
    private boolean f40545m = true;

    /* renamed from: n  reason: collision with root package name */
    private HttpURLConnection f40546n = null;

    /* renamed from: o  reason: collision with root package name */
    private Runnable f40547o = new a();

    /* loaded from: classes3.dex */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (!m0.this.a() && m0.this.f40543k < m0.this.f40542j) {
                m0.c(m0.this);
                o0.a(this);
            }
        }
    }

    public m0(Context context, String str) {
        str = (str == null || str.length() <= 0) ? "" : "";
        this.f40534b = context;
        this.f40535c = str;
    }

    static /* synthetic */ int c(m0 m0Var) {
        int i10 = m0Var.f40543k;
        m0Var.f40543k = i10 + 1;
        return i10;
    }

    public abstract boolean a(int i10, byte[] bArr);

    private void a(int i10) {
        this.f40546n.setRequestMethod(i10 != 1 ? i10 != 3 ? i10 != 4 ? i10 != 5 ? i10 != 6 ? "GET" : HttpMethods.TRACE : HttpMethods.HEAD : HttpMethods.DELETE : HttpMethods.PUT : "POST");
    }

    private void b(int i10) {
        String str = i10 != 1 ? i10 != 2 ? "" : "application/octet-stream" : "application/json; charset=utf-8";
        if (str.length() > 0) {
            this.f40546n.addRequestProperty("Content-Type", str);
        }
        HttpURLConnection httpURLConnection = this.f40546n;
        httpURLConnection.addRequestProperty("Cookie", "sessionid=" + this.f40535c);
        try {
            String language = Locale.getDefault().getLanguage();
            if (language.equalsIgnoreCase("zh")) {
                HttpURLConnection httpURLConnection2 = this.f40546n;
                httpURLConnection2.addRequestProperty(Constants.ACCEPT_LANGUAGE, Locale.getDefault().toString() + SchemaConstants.SEPARATOR_COMMA + language + ";q=0.9");
                return;
            }
            HttpURLConnection httpURLConnection3 = this.f40546n;
            httpURLConnection3.addRequestProperty(Constants.ACCEPT_LANGUAGE, Locale.getDefault().toString() + SchemaConstants.SEPARATOR_COMMA + language + ";q=0.9,en-US;q=0.6,en;q=0.4");
        } catch (Throwable unused) {
        }
    }

    private byte[] a(InputStream inputStream) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[1024];
        while (true) {
            int read = inputStream.read(bArr, 0, 1024);
            if (read > 0) {
                byteArrayOutputStream.write(bArr, 0, read);
            } else {
                return byteArrayOutputStream.toByteArray();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x006e, code lost:
        if (r1 != null) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0072, code lost:
        if (r1 != null) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0075, code lost:
        r1.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0078, code lost:
        r1 = r4.f40546n;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x007a, code lost:
        if (r1 == null) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0080, code lost:
        if (r1 != null) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0083, code lost:
        r1.disconnect();
        r4.f40546n = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0088, code lost:
        if (r2 == false) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x008a, code lost:
        a(r4.f40539g, r4.f40540h);
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0091, code lost:
        return r2;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean a() {
        /*
            r4 = this;
            r0 = 0
            java.net.URL r1 = new java.net.URL     // Catch: java.lang.Throwable -> L7d
            java.lang.String r2 = r4.f40533a     // Catch: java.lang.Throwable -> L7d
            r1.<init>(r2)     // Catch: java.lang.Throwable -> L7d
            boolean r2 = r4.f40545m     // Catch: java.lang.Throwable -> L7d
            if (r2 == 0) goto L17
            java.net.Proxy r2 = java.net.Proxy.NO_PROXY     // Catch: java.lang.Throwable -> L7d
            java.net.URLConnection r1 = r1.openConnection(r2)     // Catch: java.lang.Throwable -> L7d
            java.net.HttpURLConnection r1 = (java.net.HttpURLConnection) r1     // Catch: java.lang.Throwable -> L7d
            r4.f40546n = r1     // Catch: java.lang.Throwable -> L7d
            goto L1f
        L17:
            java.net.URLConnection r1 = r1.openConnection()     // Catch: java.lang.Throwable -> L7d
            java.net.HttpURLConnection r1 = (java.net.HttpURLConnection) r1     // Catch: java.lang.Throwable -> L7d
            r4.f40546n = r1     // Catch: java.lang.Throwable -> L7d
        L1f:
            java.net.HttpURLConnection r1 = r4.f40546n     // Catch: java.lang.Throwable -> L7d
            int r2 = r4.f40541i     // Catch: java.lang.Throwable -> L7d
            r1.setConnectTimeout(r2)     // Catch: java.lang.Throwable -> L7d
            java.net.HttpURLConnection r1 = r4.f40546n     // Catch: java.lang.Throwable -> L7d
            int r2 = r4.f40541i     // Catch: java.lang.Throwable -> L7d
            r1.setReadTimeout(r2)     // Catch: java.lang.Throwable -> L7d
            int r1 = r4.f40536d     // Catch: java.lang.Throwable -> L7d
            r4.a(r1)     // Catch: java.lang.Throwable -> L7d
            int r1 = r4.f40537e     // Catch: java.lang.Throwable -> L7d
            r4.b(r1)     // Catch: java.lang.Throwable -> L7d
            byte[] r1 = r4.f40538f     // Catch: java.lang.Throwable -> L7d
            r2 = 1
            if (r1 == 0) goto L55
            int r1 = r1.length     // Catch: java.lang.Throwable -> L7d
            if (r1 <= 0) goto L55
            java.net.HttpURLConnection r1 = r4.f40546n     // Catch: java.lang.Throwable -> L7d
            r1.setDoOutput(r2)     // Catch: java.lang.Throwable -> L7d
            java.net.HttpURLConnection r1 = r4.f40546n     // Catch: java.lang.Throwable -> L7d
            java.io.OutputStream r1 = r1.getOutputStream()     // Catch: java.lang.Throwable -> L7d
            byte[] r3 = r4.f40538f     // Catch: java.lang.Throwable -> L7d
            r1.write(r3)     // Catch: java.lang.Throwable -> L7d
            r1.flush()     // Catch: java.lang.Throwable -> L7d
            r1.close()     // Catch: java.lang.Throwable -> L7d
        L55:
            java.net.HttpURLConnection r1 = r4.f40546n     // Catch: java.lang.Throwable -> L7d
            r1.connect()     // Catch: java.lang.Throwable -> L7d
            java.net.HttpURLConnection r1 = r4.f40546n     // Catch: java.lang.Throwable -> L71
            int r1 = r1.getResponseCode()     // Catch: java.lang.Throwable -> L71
            r4.f40539g = r1     // Catch: java.lang.Throwable -> L71
            java.net.HttpURLConnection r1 = r4.f40546n     // Catch: java.lang.Throwable -> L71
            java.io.InputStream r1 = r1.getInputStream()     // Catch: java.lang.Throwable -> L71
            byte[] r3 = r4.a(r1)     // Catch: java.lang.Throwable -> L72
            r4.f40540h = r3     // Catch: java.lang.Throwable -> L72
            if (r1 == 0) goto L78
            goto L75
        L71:
            r1 = r0
        L72:
            if (r1 != 0) goto L75
            goto L78
        L75:
            r1.close()     // Catch: java.lang.Throwable -> L7d
        L78:
            java.net.HttpURLConnection r1 = r4.f40546n
            if (r1 == 0) goto L88
            goto L83
        L7d:
            java.net.HttpURLConnection r1 = r4.f40546n
            r2 = 0
            if (r1 != 0) goto L83
            goto L88
        L83:
            r1.disconnect()
            r4.f40546n = r0
        L88:
            if (r2 == 0) goto L91
            int r0 = r4.f40539g
            byte[] r1 = r4.f40540h
            r4.a(r0, r1)
        L91:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.pgl.ssdk.m0.a():boolean");
    }

    private void b(int i10, int i11, byte[] bArr) {
        this.f40536d = i10;
        this.f40537e = i11;
        this.f40538f = bArr;
    }

    public void a(int i10, int i11, byte[] bArr) {
        b(i10, i11, bArr);
        o0.a(this.f40547o);
    }
}
