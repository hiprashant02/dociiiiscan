package a3;

import android.util.Log;
import com.android.volley.Request;
import com.android.volley.VolleyError;
import com.android.volley.e;
import com.android.volley.f;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.data.d;
import g3.h;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.util.Map;
/* compiled from: VolleyStreamFetcher.java */
/* loaded from: classes.dex */
public class b implements d<InputStream> {

    /* renamed from: e  reason: collision with root package name */
    public static final a3.a f39e = new a();

    /* renamed from: a  reason: collision with root package name */
    private final e f40a;

    /* renamed from: b  reason: collision with root package name */
    private final a3.a f41b;

    /* renamed from: c  reason: collision with root package name */
    private final h f42c;

    /* renamed from: d  reason: collision with root package name */
    private volatile Request<byte[]> f43d;

    /* compiled from: VolleyStreamFetcher.java */
    /* loaded from: classes.dex */
    class a implements a3.a {
        a() {
        }

        @Override // a3.a
        public Request<byte[]> a(String str, d.a<? super InputStream> aVar, Request.Priority priority, Map<String, String> map) {
            return new c(str, aVar, priority, map);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: VolleyStreamFetcher.java */
    /* renamed from: a3.b$b  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class C0001b {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f44a;

        static {
            int[] iArr = new int[Priority.values().length];
            f44a = iArr;
            try {
                iArr[Priority.LOW.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f44a[Priority.HIGH.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f44a[Priority.IMMEDIATE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public b(e eVar, h hVar, a3.a aVar) {
        this.f40a = eVar;
        this.f42c = hVar;
        this.f41b = aVar;
    }

    private static Request.Priority c(Priority priority) {
        int i10 = C0001b.f44a[priority.ordinal()];
        if (i10 != 1) {
            if (i10 != 2) {
                if (i10 != 3) {
                    return Request.Priority.NORMAL;
                }
                return Request.Priority.IMMEDIATE;
            }
            return Request.Priority.HIGH;
        }
        return Request.Priority.LOW;
    }

    @Override // com.bumptech.glide.load.data.d
    public Class<InputStream> a() {
        return InputStream.class;
    }

    @Override // com.bumptech.glide.load.data.d
    public void cancel() {
        Request<byte[]> request = this.f43d;
        if (request != null) {
            request.c();
        }
    }

    @Override // com.bumptech.glide.load.data.d
    public DataSource d() {
        return DataSource.REMOTE;
    }

    @Override // com.bumptech.glide.load.data.d
    public void e(Priority priority, d.a<? super InputStream> aVar) {
        this.f43d = this.f41b.a(this.f42c.h(), aVar, c(priority), this.f42c.e());
        this.f40a.a(this.f43d);
    }

    @Override // com.bumptech.glide.load.data.d
    public void b() {
    }

    /* compiled from: VolleyStreamFetcher.java */
    /* loaded from: classes.dex */
    public static class c extends Request<byte[]> {

        /* renamed from: q  reason: collision with root package name */
        private final d.a<? super InputStream> f45q;

        /* renamed from: r  reason: collision with root package name */
        private final Request.Priority f46r;

        /* renamed from: s  reason: collision with root package name */
        private final Map<String, String> f47s;

        public c(String str, d.a<? super InputStream> aVar, Request.Priority priority, Map<String, String> map) {
            super(0, str, null);
            this.f45q = aVar;
            this.f46r = priority;
            this.f47s = map;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.android.volley.Request
        public VolleyError E(VolleyError volleyError) {
            if (Log.isLoggable("VolleyStreamFetcher", 3)) {
                Log.d("VolleyStreamFetcher", "Volley failed to retrieve response", volleyError);
            }
            if (!A()) {
                this.f45q.c(volleyError);
            }
            return super.E(volleyError);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.android.volley.Request
        public f<byte[]> F(t2.d dVar) {
            if (!A()) {
                this.f45q.f(new ByteArrayInputStream(dVar.f52794b));
            }
            return f.c(dVar.f52794b, u2.e.e(dVar));
        }

        @Override // com.android.volley.Request
        public Map<String, String> n() {
            return this.f47s;
        }

        @Override // com.android.volley.Request
        public Request.Priority u() {
            return this.f46r;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.android.volley.Request
        /* renamed from: P */
        public void f(byte[] bArr) {
        }
    }
}
