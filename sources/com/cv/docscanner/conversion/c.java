package com.cv.docscanner.conversion;

import com.android.volley.ParseError;
import com.android.volley.Request;
import com.android.volley.VolleyError;
import com.android.volley.f;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.util.Map;
import t2.d;
import u2.e;
/* compiled from: VolleyMultipartRequest.java */
/* loaded from: classes2.dex */
public class c extends Request<d> {

    /* renamed from: q  reason: collision with root package name */
    private final String f12075q;

    /* renamed from: r  reason: collision with root package name */
    private final String f12076r;

    /* renamed from: s  reason: collision with root package name */
    private final String f12077s;

    /* renamed from: t  reason: collision with root package name */
    private f.b<d> f12078t;

    /* renamed from: u  reason: collision with root package name */
    private f.a f12079u;

    /* renamed from: v  reason: collision with root package name */
    private Map<String, String> f12080v;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: VolleyMultipartRequest.java */
    /* loaded from: classes2.dex */
    public class a {

        /* renamed from: a  reason: collision with root package name */
        private String f12081a;

        /* renamed from: b  reason: collision with root package name */
        private byte[] f12082b;

        /* renamed from: c  reason: collision with root package name */
        private String f12083c;

        /* JADX INFO: Access modifiers changed from: package-private */
        public a(String str, byte[] bArr) {
            this.f12081a = str;
            this.f12082b = bArr;
        }

        byte[] a() {
            return this.f12082b;
        }

        String b() {
            return this.f12081a;
        }

        String c() {
            return this.f12083c;
        }
    }

    public c(int i10, String str, f.b<d> bVar, f.a aVar) {
        super(i10, str, aVar);
        this.f12075q = "--";
        this.f12076r = "\r\n";
        this.f12077s = "apiclient-" + System.currentTimeMillis();
        this.f12078t = bVar;
        this.f12079u = aVar;
    }

    private void P(DataOutputStream dataOutputStream, a aVar, String str) {
        dataOutputStream.writeBytes("--" + this.f12077s + "\r\n");
        dataOutputStream.writeBytes("Content-Disposition: form-data; name=\"" + str + "\"; filename=\"" + aVar.b() + "\"\r\n");
        if (aVar.c() != null && !aVar.c().trim().isEmpty()) {
            dataOutputStream.writeBytes("Content-Type: " + aVar.c() + "\r\n");
        }
        dataOutputStream.writeBytes("\r\n");
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(aVar.a());
        int min = Math.min(byteArrayInputStream.available(), 1048576);
        byte[] bArr = new byte[min];
        int read = byteArrayInputStream.read(bArr, 0, min);
        while (read > 0) {
            dataOutputStream.write(bArr, 0, min);
            min = Math.min(byteArrayInputStream.available(), 1048576);
            read = byteArrayInputStream.read(bArr, 0, min);
        }
        dataOutputStream.writeBytes("\r\n");
    }

    private void Q(DataOutputStream dataOutputStream, String str, String str2) {
        dataOutputStream.writeBytes("--" + this.f12077s + "\r\n");
        dataOutputStream.writeBytes("Content-Disposition: form-data; name=\"" + str + "\"\r\n");
        dataOutputStream.writeBytes("\r\n");
        StringBuilder sb2 = new StringBuilder();
        sb2.append(str2);
        sb2.append("\r\n");
        dataOutputStream.writeBytes(sb2.toString());
    }

    private void R(DataOutputStream dataOutputStream, Map<String, a> map) {
        for (Map.Entry<String, a> entry : map.entrySet()) {
            P(dataOutputStream, entry.getValue(), entry.getKey());
        }
    }

    private void U(DataOutputStream dataOutputStream, Map<String, String> map, String str) {
        try {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                Q(dataOutputStream, entry.getKey(), entry.getValue());
            }
        } catch (UnsupportedEncodingException e10) {
            throw new RuntimeException("Encoding not supported: " + str, e10);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.android.volley.Request
    public f<d> F(d dVar) {
        try {
            return f.c(dVar, e.e(dVar));
        } catch (Exception e10) {
            return f.a(new ParseError(e10));
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.android.volley.Request
    /* renamed from: S */
    public void f(d dVar) {
        this.f12078t.a(dVar);
    }

    protected Map<String, a> T() {
        throw null;
    }

    @Override // com.android.volley.Request
    public void e(VolleyError volleyError) {
        this.f12079u.b(volleyError);
    }

    @Override // com.android.volley.Request
    public byte[] j() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
        try {
            Map<String, String> p10 = p();
            if (p10 != null && p10.size() > 0) {
                U(dataOutputStream, p10, q());
            }
            Map<String, a> T = T();
            if (T != null && T.size() > 0) {
                R(dataOutputStream, T);
            }
            dataOutputStream.writeBytes("--" + this.f12077s + "--\r\n");
            return byteArrayOutputStream.toByteArray();
        } catch (IOException e10) {
            e10.printStackTrace();
            return null;
        }
    }

    @Override // com.android.volley.Request
    public String k() {
        return "multipart/form-data;boundary=" + this.f12077s;
    }

    @Override // com.android.volley.Request
    public Map<String, String> n() {
        Map<String, String> map = this.f12080v;
        if (map == null) {
            return super.n();
        }
        return map;
    }
}
