package o8;

import com.dropbox.core.http.SSLConfig;
import com.dropbox.core.util.IOUtil;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.Proxy;
import java.net.URL;
import java.util.logging.Logger;
import javax.net.ssl.HttpsURLConnection;
import o8.a;
import okhttp3.internal.http2.Http2;
/* compiled from: StandardHttpRequestor.java */
/* loaded from: classes2.dex */
public class b extends o8.a {

    /* renamed from: d  reason: collision with root package name */
    private static final Logger f49441d = Logger.getLogger(b.class.getCanonicalName());

    /* renamed from: e  reason: collision with root package name */
    public static final b f49442e = new b(C0651b.f49445d);

    /* renamed from: f  reason: collision with root package name */
    private static volatile boolean f49443f = false;

    /* renamed from: c  reason: collision with root package name */
    private final C0651b f49444c;

    /* compiled from: StandardHttpRequestor.java */
    /* renamed from: o8.b$b  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static final class C0651b {

        /* renamed from: d  reason: collision with root package name */
        public static final C0651b f49445d = a().a();

        /* renamed from: a  reason: collision with root package name */
        private final Proxy f49446a;

        /* renamed from: b  reason: collision with root package name */
        private final long f49447b;

        /* renamed from: c  reason: collision with root package name */
        private final long f49448c;

        /* compiled from: StandardHttpRequestor.java */
        /* renamed from: o8.b$b$a */
        /* loaded from: classes2.dex */
        public static final class a {

            /* renamed from: a  reason: collision with root package name */
            private Proxy f49449a;

            /* renamed from: b  reason: collision with root package name */
            private long f49450b;

            /* renamed from: c  reason: collision with root package name */
            private long f49451c;

            public C0651b a() {
                return new C0651b(this.f49449a, this.f49450b, this.f49451c);
            }

            private a() {
                this(Proxy.NO_PROXY, o8.a.f49434a, o8.a.f49435b);
            }

            private a(Proxy proxy, long j10, long j11) {
                this.f49449a = proxy;
                this.f49450b = j10;
                this.f49451c = j11;
            }
        }

        public static a a() {
            return new a();
        }

        public long b() {
            return this.f49447b;
        }

        public Proxy c() {
            return this.f49446a;
        }

        public long d() {
            return this.f49448c;
        }

        private C0651b(Proxy proxy, long j10, long j11) {
            this.f49446a = proxy;
            this.f49447b = j10;
            this.f49448c = j11;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: StandardHttpRequestor.java */
    /* loaded from: classes2.dex */
    public class c extends a.c {

        /* renamed from: a  reason: collision with root package name */
        private final com.dropbox.core.util.a f49452a;

        /* renamed from: b  reason: collision with root package name */
        private HttpURLConnection f49453b;

        public c(HttpURLConnection httpURLConnection) {
            this.f49453b = httpURLConnection;
            this.f49452a = new com.dropbox.core.util.a(b.g(httpURLConnection));
            httpURLConnection.connect();
        }

        @Override // o8.a.c
        public void a() {
            HttpURLConnection httpURLConnection = this.f49453b;
            if (httpURLConnection == null) {
                return;
            }
            if (httpURLConnection.getDoOutput()) {
                try {
                    IOUtil.b(this.f49453b.getOutputStream());
                } catch (IOException unused) {
                }
            }
            this.f49453b = null;
        }

        @Override // o8.a.c
        public a.b b() {
            HttpURLConnection httpURLConnection = this.f49453b;
            if (httpURLConnection != null) {
                try {
                    return b.this.m(httpURLConnection);
                } finally {
                    this.f49453b = null;
                }
            }
            throw new IllegalStateException("Can't finish().  Uploader already closed.");
        }

        @Override // o8.a.c
        public OutputStream c() {
            return this.f49452a;
        }

        @Override // o8.a.c
        public void d(IOUtil.c cVar) {
            this.f49452a.b(cVar);
        }
    }

    public b(C0651b c0651b) {
        this.f49444c = c0651b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static OutputStream g(HttpURLConnection httpURLConnection) {
        httpURLConnection.setDoOutput(true);
        return httpURLConnection.getOutputStream();
    }

    private static void i() {
        if (!f49443f) {
            f49443f = true;
            f49441d.warning("Certificate pinning disabled for HTTPS connections. This is likely because your JRE does not return javax.net.ssl.HttpsURLConnection objects for https network connections. Be aware your app may be prone to man-in-the-middle attacks without proper SSL certificate validation. If you are using Google App Engine, please configure DbxRequestConfig to use GoogleAppEngineRequestor.");
        }
    }

    private HttpURLConnection j(String str, Iterable<a.C0650a> iterable, boolean z10) {
        HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str).openConnection(this.f49444c.c());
        httpURLConnection.setConnectTimeout((int) this.f49444c.b());
        httpURLConnection.setReadTimeout((int) this.f49444c.d());
        httpURLConnection.setUseCaches(false);
        httpURLConnection.setAllowUserInteraction(false);
        if (z10) {
            httpURLConnection.setChunkedStreamingMode(Http2.INITIAL_MAX_FRAME_SIZE);
        }
        if (httpURLConnection instanceof HttpsURLConnection) {
            HttpsURLConnection httpsURLConnection = (HttpsURLConnection) httpURLConnection;
            SSLConfig.b(httpsURLConnection);
            f(httpsURLConnection);
        } else {
            i();
        }
        e(httpURLConnection);
        for (a.C0650a c0650a : iterable) {
            httpURLConnection.addRequestProperty(c0650a.a(), c0650a.b());
        }
        return httpURLConnection;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public a.b m(HttpURLConnection httpURLConnection) {
        InputStream errorStream;
        int responseCode = httpURLConnection.getResponseCode();
        if (responseCode < 400 && responseCode != -1) {
            errorStream = httpURLConnection.getInputStream();
        } else {
            errorStream = httpURLConnection.getErrorStream();
        }
        h(httpURLConnection);
        return new a.b(responseCode, errorStream, httpURLConnection.getHeaderFields());
    }

    @Override // o8.a
    /* renamed from: k */
    public c a(String str, Iterable<a.C0650a> iterable) {
        HttpURLConnection j10 = j(str, iterable, false);
        j10.setRequestMethod("POST");
        return new c(j10);
    }

    @Override // o8.a
    /* renamed from: l */
    public c b(String str, Iterable<a.C0650a> iterable) {
        HttpURLConnection j10 = j(str, iterable, true);
        j10.setRequestMethod("POST");
        return new c(j10);
    }

    protected void e(HttpURLConnection httpURLConnection) {
    }

    @Deprecated
    protected void f(HttpsURLConnection httpsURLConnection) {
    }

    protected void h(HttpURLConnection httpURLConnection) {
    }
}
