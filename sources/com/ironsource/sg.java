package com.ironsource;

import android.net.Uri;
import android.util.Pair;
import com.inmobi.media.Ec;
import com.microsoft.identity.common.java.net.HttpConstants;
import java.io.DataOutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
/* loaded from: classes4.dex */
public class sg {

    /* renamed from: a  reason: collision with root package name */
    private static final String f27577a = "POST";

    /* renamed from: b  reason: collision with root package name */
    private static final String f27578b = "GET";

    /* renamed from: c  reason: collision with root package name */
    private static final String f27579c = "ISHttpService";

    /* loaded from: classes4.dex */
    public static class a {

        /* renamed from: h  reason: collision with root package name */
        private static final int f27580h = 15000;

        /* renamed from: i  reason: collision with root package name */
        private static final int f27581i = 15000;

        /* renamed from: j  reason: collision with root package name */
        private static final String f27582j = "UTF-8";

        /* renamed from: a  reason: collision with root package name */
        final String f27583a;

        /* renamed from: b  reason: collision with root package name */
        final String f27584b;

        /* renamed from: c  reason: collision with root package name */
        final String f27585c;

        /* renamed from: d  reason: collision with root package name */
        final int f27586d;

        /* renamed from: e  reason: collision with root package name */
        final int f27587e;

        /* renamed from: f  reason: collision with root package name */
        final String f27588f;

        /* renamed from: g  reason: collision with root package name */
        ArrayList<Pair<String, String>> f27589g;

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: com.ironsource.sg$a$a  reason: collision with other inner class name */
        /* loaded from: classes4.dex */
        public static class C0419a {

            /* renamed from: b  reason: collision with root package name */
            String f27591b;

            /* renamed from: d  reason: collision with root package name */
            String f27593d;

            /* renamed from: a  reason: collision with root package name */
            List<Pair<String, String>> f27590a = new ArrayList();

            /* renamed from: c  reason: collision with root package name */
            String f27592c = "POST";

            /* renamed from: e  reason: collision with root package name */
            int f27594e = Ec.DEFAULT_TIMEOUT;

            /* renamed from: f  reason: collision with root package name */
            int f27595f = Ec.DEFAULT_TIMEOUT;

            /* renamed from: g  reason: collision with root package name */
            String f27596g = "UTF-8";

            C0419a() {
            }

            C0419a a(int i10) {
                this.f27594e = i10;
                return this;
            }

            C0419a b(int i10) {
                this.f27595f = i10;
                return this;
            }

            C0419a c(String str) {
                this.f27591b = str;
                return this;
            }

            C0419a d(String str) {
                this.f27592c = str;
                return this;
            }

            C0419a a(Pair<String, String> pair) {
                this.f27590a.add(pair);
                return this;
            }

            C0419a b(String str) {
                this.f27596g = str;
                return this;
            }

            C0419a a(String str) {
                this.f27593d = str;
                return this;
            }

            C0419a a(List<Pair<String, String>> list) {
                this.f27590a.addAll(list);
                return this;
            }

            a a() {
                return new a(this);
            }
        }

        public a(C0419a c0419a) {
            this.f27583a = c0419a.f27591b;
            this.f27584b = c0419a.f27592c;
            this.f27585c = c0419a.f27593d;
            this.f27589g = new ArrayList<>(c0419a.f27590a);
            this.f27586d = c0419a.f27594e;
            this.f27587e = c0419a.f27595f;
            this.f27588f = c0419a.f27596g;
        }

        boolean a() {
            return "POST".equals(this.f27584b);
        }
    }

    public static gq a(String str, String str2, List<Pair<String, String>> list) {
        Uri build = Uri.parse(str).buildUpon().encodedQuery(str2).build();
        a.C0419a c0419a = new a.C0419a();
        c0419a.c(build.toString()).a(str2).d("GET").a(list);
        return b(c0419a.a());
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x0068, code lost:
        r6 = r3.getResponseCode();
        r2.f24602a = r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0070, code lost:
        if (r6 < 400) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0072, code lost:
        android.util.Log.d(com.ironsource.sg.f27579c, "Failed post to " + r9.f27583a + " StatusCode: " + r2.f24602a);
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0090, code lost:
        if (r4 == null) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0092, code lost:
        r8 = r4;
        r4 = r3;
        r3 = r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0095, code lost:
        r3.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0099, code lost:
        r4 = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x009a, code lost:
        r4.disconnect();
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x009d, code lost:
        return r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0032, code lost:
        if (r3 != null) goto L15;
     */
    /* JADX WARN: Not initialized variable reg: 4, insn: 0x00a0: MOVE  (r8 I:??[OBJECT, ARRAY]) = (r4 I:??[OBJECT, ARRAY]), block:B:42:0x00a0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.ironsource.gq b(com.ironsource.sg.a r9) {
        /*
            Method dump skipped, instructions count: 221
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.sg.b(com.ironsource.sg$a):com.ironsource.gq");
    }

    private static HttpURLConnection a(a aVar) {
        HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(aVar.f27583a).openConnection();
        httpURLConnection.setConnectTimeout(aVar.f27586d);
        httpURLConnection.setReadTimeout(aVar.f27587e);
        httpURLConnection.setRequestMethod(aVar.f27584b);
        return httpURLConnection;
    }

    public static gq b(String str, String str2, List<Pair<String, String>> list) {
        a.C0419a c0419a = new a.C0419a();
        c0419a.c(str).a(str2).d("POST").a(list);
        return b(c0419a.a());
    }

    private static void a(HttpURLConnection httpURLConnection, a aVar) {
        if (aVar.a()) {
            byte[] bytes = aVar.f27585c.getBytes(aVar.f27588f);
            httpURLConnection.setRequestProperty(HttpConstants.HeaderField.CONTENT_LENGTH, Integer.toString(bytes.length));
            a(httpURLConnection, bytes);
        }
    }

    private static void a(HttpURLConnection httpURLConnection, List<Pair<String, String>> list) {
        for (Pair<String, String> pair : list) {
            httpURLConnection.setRequestProperty((String) pair.first, (String) pair.second);
        }
    }

    private static void a(HttpURLConnection httpURLConnection, byte[] bArr) {
        httpURLConnection.setDoOutput(true);
        DataOutputStream dataOutputStream = new DataOutputStream(httpURLConnection.getOutputStream());
        try {
            dataOutputStream.write(bArr);
            dataOutputStream.flush();
        } finally {
            dataOutputStream.close();
        }
    }

    private static boolean a(String str, String str2) {
        return (str == null || str.isEmpty() || str2 == null || str2.isEmpty()) ? false : true;
    }
}
