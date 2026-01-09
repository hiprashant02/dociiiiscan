package dp;

import java.io.IOException;
import java.util.Objects;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.MediaType;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okio.d0;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: OkHttpCall.java */
/* loaded from: classes5.dex */
public final class m<T> implements dp.b<T> {

    /* renamed from: a  reason: collision with root package name */
    private final w f41599a;

    /* renamed from: b  reason: collision with root package name */
    private final Object[] f41600b;

    /* renamed from: c  reason: collision with root package name */
    private final Call.Factory f41601c;

    /* renamed from: d  reason: collision with root package name */
    private final f<ResponseBody, T> f41602d;

    /* renamed from: e  reason: collision with root package name */
    private volatile boolean f41603e;

    /* renamed from: f  reason: collision with root package name */
    private Call f41604f;

    /* renamed from: g  reason: collision with root package name */
    private Throwable f41605g;

    /* renamed from: h  reason: collision with root package name */
    private boolean f41606h;

    /* compiled from: OkHttpCall.java */
    /* loaded from: classes5.dex */
    class a implements Callback {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ d f41607a;

        a(d dVar) {
            this.f41607a = dVar;
        }

        private void a(Throwable th2) {
            try {
                this.f41607a.b(m.this, th2);
            } catch (Throwable th3) {
                c0.s(th3);
                th3.printStackTrace();
            }
        }

        @Override // okhttp3.Callback
        public void onFailure(Call call, IOException iOException) {
            a(iOException);
        }

        @Override // okhttp3.Callback
        public void onResponse(Call call, Response response) {
            try {
                try {
                    this.f41607a.a(m.this, m.this.d(response));
                } catch (Throwable th2) {
                    c0.s(th2);
                    th2.printStackTrace();
                }
            } catch (Throwable th3) {
                c0.s(th3);
                a(th3);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: OkHttpCall.java */
    /* loaded from: classes5.dex */
    public static final class b extends ResponseBody {

        /* renamed from: a  reason: collision with root package name */
        private final ResponseBody f41609a;

        /* renamed from: b  reason: collision with root package name */
        private final okio.g f41610b;

        /* renamed from: c  reason: collision with root package name */
        IOException f41611c;

        /* compiled from: OkHttpCall.java */
        /* loaded from: classes5.dex */
        class a extends okio.k {
            a(d0 d0Var) {
                super(d0Var);
            }

            @Override // okio.k, okio.d0
            public long read(okio.e eVar, long j10) {
                try {
                    return super.read(eVar, j10);
                } catch (IOException e10) {
                    b.this.f41611c = e10;
                    throw e10;
                }
            }
        }

        b(ResponseBody responseBody) {
            this.f41609a = responseBody;
            this.f41610b = okio.q.d(new a(responseBody.source()));
        }

        @Override // okhttp3.ResponseBody, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            this.f41609a.close();
        }

        @Override // okhttp3.ResponseBody
        public long contentLength() {
            return this.f41609a.contentLength();
        }

        @Override // okhttp3.ResponseBody
        public MediaType contentType() {
            return this.f41609a.contentType();
        }

        @Override // okhttp3.ResponseBody
        public okio.g source() {
            return this.f41610b;
        }

        void throwIfCaught() {
            IOException iOException = this.f41611c;
            if (iOException == null) {
                return;
            }
            throw iOException;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: OkHttpCall.java */
    /* loaded from: classes5.dex */
    public static final class c extends ResponseBody {

        /* renamed from: a  reason: collision with root package name */
        private final MediaType f41613a;

        /* renamed from: b  reason: collision with root package name */
        private final long f41614b;

        c(MediaType mediaType, long j10) {
            this.f41613a = mediaType;
            this.f41614b = j10;
        }

        @Override // okhttp3.ResponseBody
        public long contentLength() {
            return this.f41614b;
        }

        @Override // okhttp3.ResponseBody
        public MediaType contentType() {
            return this.f41613a;
        }

        @Override // okhttp3.ResponseBody
        public okio.g source() {
            throw new IllegalStateException("Cannot read raw response body of a converted body.");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public m(w wVar, Object[] objArr, Call.Factory factory, f<ResponseBody, T> fVar) {
        this.f41599a = wVar;
        this.f41600b = objArr;
        this.f41601c = factory;
        this.f41602d = fVar;
    }

    private Call b() {
        Call newCall = this.f41601c.newCall(this.f41599a.a(this.f41600b));
        if (newCall != null) {
            return newCall;
        }
        throw new NullPointerException("Call.Factory returned null.");
    }

    private Call c() {
        Call call = this.f41604f;
        if (call != null) {
            return call;
        }
        Throwable th2 = this.f41605g;
        if (th2 != null) {
            if (!(th2 instanceof IOException)) {
                if (th2 instanceof RuntimeException) {
                    throw ((RuntimeException) th2);
                }
                throw ((Error) th2);
            }
            throw ((IOException) th2);
        }
        try {
            Call b10 = b();
            this.f41604f = b10;
            return b10;
        } catch (IOException | Error | RuntimeException e10) {
            c0.s(e10);
            this.f41605g = e10;
            throw e10;
        }
    }

    @Override // dp.b
    /* renamed from: a */
    public m<T> m108clone() {
        return new m<>(this.f41599a, this.f41600b, this.f41601c, this.f41602d);
    }

    @Override // dp.b
    public void cancel() {
        Call call;
        this.f41603e = true;
        synchronized (this) {
            call = this.f41604f;
        }
        if (call != null) {
            call.cancel();
        }
    }

    x<T> d(Response response) {
        ResponseBody body = response.body();
        Response build = response.newBuilder().body(new c(body.contentType(), body.contentLength())).build();
        int code = build.code();
        if (code >= 200 && code < 300) {
            if (code != 204 && code != 205) {
                b bVar = new b(body);
                try {
                    return x.h(this.f41602d.convert(bVar), build);
                } catch (RuntimeException e10) {
                    bVar.throwIfCaught();
                    throw e10;
                }
            }
            body.close();
            return x.h(null, build);
        }
        try {
            return x.c(c0.a(body), build);
        } finally {
            body.close();
        }
    }

    @Override // dp.b
    public x<T> execute() {
        Call c10;
        synchronized (this) {
            if (!this.f41606h) {
                this.f41606h = true;
                c10 = c();
            } else {
                throw new IllegalStateException("Already executed.");
            }
        }
        if (this.f41603e) {
            c10.cancel();
        }
        return d(c10.execute());
    }

    @Override // dp.b
    public void f(d<T> dVar) {
        Call call;
        Throwable th2;
        Objects.requireNonNull(dVar, "callback == null");
        synchronized (this) {
            if (!this.f41606h) {
                this.f41606h = true;
                call = this.f41604f;
                th2 = this.f41605g;
                if (call == null && th2 == null) {
                    Call b10 = b();
                    this.f41604f = b10;
                    call = b10;
                }
            } else {
                throw new IllegalStateException("Already executed.");
            }
        }
        if (th2 != null) {
            dVar.b(this, th2);
            return;
        }
        if (this.f41603e) {
            call.cancel();
        }
        call.enqueue(new a(dVar));
    }

    @Override // dp.b
    public boolean isCanceled() {
        boolean z10 = true;
        if (this.f41603e) {
            return true;
        }
        synchronized (this) {
            Call call = this.f41604f;
            if (call == null || !call.isCanceled()) {
                z10 = false;
            }
        }
        return z10;
    }

    @Override // dp.b
    public synchronized Request request() {
        try {
        } catch (IOException e10) {
            throw new RuntimeException("Unable to create request.", e10);
        }
        return c().request();
    }
}
