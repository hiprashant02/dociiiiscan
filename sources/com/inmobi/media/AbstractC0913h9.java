package com.inmobi.media;

import java.io.BufferedOutputStream;
import java.io.Closeable;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.zip.GZIPOutputStream;
import org.json.JSONException;
import org.json.JSONObject;
/* renamed from: com.inmobi.media.h9  reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC0913h9 {

    /* renamed from: a  reason: collision with root package name */
    public static final /* synthetic */ int f22536a = 0;

    static {
        kotlin.jvm.internal.r.f(AbstractC0913h9.class.getSimpleName(), "getSimpleName(...)");
    }

    /* JADX WARN: Code restructure failed: missing block: B:80:0x0186, code lost:
        if (r0 != false) goto L15;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:50:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x018f  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0196  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x00f2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.net.HttpURLConnection] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.inmobi.media.C1050qb a(com.inmobi.media.C0990mb r10, jk.p r11) {
        /*
            Method dump skipped, instructions count: 448
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.AbstractC0913h9.a(com.inmobi.media.mb, jk.p):com.inmobi.media.qb");
    }

    public static HttpURLConnection a(C0990mb c0990mb, String str) {
        URLConnection openConnection = new URL(str).openConnection();
        kotlin.jvm.internal.r.e(openConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
        HttpURLConnection httpURLConnection = (HttpURLConnection) openConnection;
        httpURLConnection.setConnectTimeout(c0990mb.f22731i);
        httpURLConnection.setReadTimeout(c0990mb.f22732j);
        httpURLConnection.setUseCaches(false);
        HashMap hashMap = c0990mb.f22725c;
        if (hashMap != null) {
            for (Map.Entry entry : hashMap.entrySet()) {
                httpURLConnection.setRequestProperty((String) entry.getKey(), (String) entry.getValue());
            }
        }
        httpURLConnection.setRequestMethod(c0990mb.f22724b.name());
        if (EnumC0945jb.f22615a != c0990mb.f22724b) {
            httpURLConnection.setDoOutput(true);
            httpURLConnection.setDoInput(true);
        }
        return httpURLConnection;
    }

    public static void a(String str, HttpURLConnection httpURLConnection, boolean z10) {
        OutputStream bufferedOutputStream;
        OutputStream outputStream = null;
        try {
            if (z10) {
                bufferedOutputStream = new GZIPOutputStream(httpURLConnection.getOutputStream(), 4096);
            } else {
                bufferedOutputStream = new BufferedOutputStream(httpURLConnection.getOutputStream());
            }
            outputStream = bufferedOutputStream;
            byte[] bytes = str.getBytes(kotlin.text.e.f48076b);
            kotlin.jvm.internal.r.f(bytes, "this as java.lang.String).getBytes(charset)");
            outputStream.write(bytes);
            outputStream.flush();
        } finally {
            C1033p9.a(outputStream);
        }
    }

    public static C1050qb a(C0990mb c0990mb, HttpURLConnection httpURLConnection) {
        EnumC0833c4 enumC0833c4;
        String str;
        JSONObject jSONObject;
        C1050qb c1050qb = new C1050qb();
        int responseCode = httpURLConnection.getResponseCode();
        c1050qb.f22854d = Integer.valueOf(responseCode);
        c1050qb.f22852b = httpURLConnection.getHeaderFields();
        c1050qb.f22855e = httpURLConnection.getContentLength();
        if (c0990mb.f22733k) {
            return c1050qb;
        }
        if (responseCode == 200) {
            InputStream inputStream = httpURLConnection.getInputStream();
            kotlin.jvm.internal.r.f(inputStream, "getInputStream(...)");
            a(c1050qb, inputStream);
        } else {
            EnumC0833c4.f22306b.getClass();
            if (400 <= responseCode && 500 > responseCode) {
                enumC0833c4 = EnumC0833c4.f22313i;
            } else if (200 < responseCode && 300 > responseCode) {
                enumC0833c4 = EnumC0833c4.f22315k;
            } else {
                enumC0833c4 = (EnumC0833c4) EnumC0833c4.f22307c.get(responseCode);
                if (enumC0833c4 == null) {
                    enumC0833c4 = EnumC0833c4.f22309e;
                }
            }
            if (enumC0833c4 == EnumC0833c4.f22313i) {
                InputStream errorStream = httpURLConnection.getErrorStream();
                kotlin.jvm.internal.r.f(errorStream, "getErrorStream(...)");
                a(c1050qb, errorStream);
                try {
                    jSONObject = new JSONObject(AbstractC0943j9.a(c1050qb.f22853c));
                } catch (JSONException unused) {
                }
                if (jSONObject.has("errorMessage")) {
                    str = jSONObject.getString("errorMessage");
                    c1050qb.f22851a = new C0928i9(enumC0833c4, str);
                }
                str = null;
                c1050qb.f22851a = new C0928i9(enumC0833c4, str);
            } else {
                c1050qb.f22851a = new C0928i9(enumC0833c4, "HTTP:" + responseCode);
            }
        }
        return c1050qb;
    }

    public static void a(C1050qb c1050qb, InputStream inputStream) {
        byte[] a10 = C1033p9.a(inputStream);
        C1033p9.a((Closeable) inputStream);
        if (a10 != null) {
            if (!(a10.length == 0)) {
                kotlin.jvm.internal.r.g(c1050qb, "<this>");
                Map map = c1050qb.f22852b;
                List list = map != null ? (List) map.get("Content-Encoding") : null;
                if (kotlin.jvm.internal.r.b(list != null ? (String) list.get(0) : null, "gzip") && (a10 = C1033p9.a(a10)) == null) {
                    c1050qb.f22851a = new C0928i9(EnumC0833c4.f22312h, "Failed to uncompress gzip response");
                }
                if (a10 != null) {
                    c1050qb.f22853c = a10;
                }
            }
        }
    }
}
