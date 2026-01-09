package com.android.volley;

import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.android.volley.a;
import com.android.volley.f;
import com.android.volley.g;
import com.ironsource.cc;
import com.microsoft.identity.common.java.authscheme.TokenAuthenticationScheme;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.Collections;
import java.util.Map;
/* loaded from: classes.dex */
public abstract class Request<T> implements Comparable<Request<T>> {

    /* renamed from: a  reason: collision with root package name */
    private final g.a f8663a;

    /* renamed from: b  reason: collision with root package name */
    private final int f8664b;

    /* renamed from: c  reason: collision with root package name */
    private final String f8665c;

    /* renamed from: d  reason: collision with root package name */
    private final int f8666d;

    /* renamed from: e  reason: collision with root package name */
    private final Object f8667e;

    /* renamed from: f  reason: collision with root package name */
    private f.a f8668f;

    /* renamed from: g  reason: collision with root package name */
    private Integer f8669g;

    /* renamed from: h  reason: collision with root package name */
    private e f8670h;

    /* renamed from: i  reason: collision with root package name */
    private boolean f8671i;

    /* renamed from: j  reason: collision with root package name */
    private boolean f8672j;

    /* renamed from: k  reason: collision with root package name */
    private boolean f8673k;

    /* renamed from: l  reason: collision with root package name */
    private boolean f8674l;

    /* renamed from: m  reason: collision with root package name */
    private boolean f8675m;

    /* renamed from: n  reason: collision with root package name */
    private t2.f f8676n;

    /* renamed from: o  reason: collision with root package name */
    private a.C0146a f8677o;

    /* renamed from: p  reason: collision with root package name */
    private b f8678p;

    /* loaded from: classes.dex */
    public enum Priority {
        LOW,
        NORMAL,
        HIGH,
        IMMEDIATE
    }

    /* loaded from: classes.dex */
    class a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f8679a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ long f8680b;

        a(String str, long j10) {
            this.f8679a = str;
            this.f8680b = j10;
        }

        @Override // java.lang.Runnable
        public void run() {
            Request.this.f8663a.a(this.f8679a, this.f8680b);
            Request.this.f8663a.b(Request.this.toString());
        }
    }

    /* loaded from: classes.dex */
    interface b {
        void a(Request<?> request, f<?> fVar);

        void b(Request<?> request);
    }

    public Request(int i10, String str, f.a aVar) {
        g.a aVar2;
        if (g.a.f8730c) {
            aVar2 = new g.a();
        } else {
            aVar2 = null;
        }
        this.f8663a = aVar2;
        this.f8667e = new Object();
        this.f8671i = true;
        this.f8672j = false;
        this.f8673k = false;
        this.f8674l = false;
        this.f8675m = false;
        this.f8677o = null;
        this.f8664b = i10;
        this.f8665c = str;
        this.f8668f = aVar;
        K(new t2.a());
        this.f8666d = h(str);
    }

    private byte[] g(Map<String, String> map, String str) {
        StringBuilder sb2 = new StringBuilder();
        try {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                if (entry.getKey() != null && entry.getValue() != null) {
                    sb2.append(URLEncoder.encode(entry.getKey(), str));
                    sb2.append(cc.T);
                    sb2.append(URLEncoder.encode(entry.getValue(), str));
                    sb2.append('&');
                } else {
                    throw new IllegalArgumentException(String.format("Request#getParams() or Request#getPostParams() returned a map containing a null key or value: (%s, %s). All keys and values must be non-null.", entry.getKey(), entry.getValue()));
                }
            }
            return sb2.toString().getBytes(str);
        } catch (UnsupportedEncodingException e10) {
            throw new RuntimeException("Encoding not supported: " + str, e10);
        }
    }

    private static int h(String str) {
        Uri parse;
        String host;
        if (!TextUtils.isEmpty(str) && (parse = Uri.parse(str)) != null && (host = parse.getHost()) != null) {
            return host.hashCode();
        }
        return 0;
    }

    public boolean A() {
        boolean z10;
        synchronized (this.f8667e) {
            z10 = this.f8672j;
        }
        return z10;
    }

    public void B() {
        synchronized (this.f8667e) {
            this.f8673k = true;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void C() {
        b bVar;
        synchronized (this.f8667e) {
            bVar = this.f8678p;
        }
        if (bVar != null) {
            bVar.b(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void D(f<?> fVar) {
        b bVar;
        synchronized (this.f8667e) {
            bVar = this.f8678p;
        }
        if (bVar != null) {
            bVar.a(this, fVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public abstract f<T> F(t2.d dVar);

    /* JADX INFO: Access modifiers changed from: package-private */
    public void G(int i10) {
        e eVar = this.f8670h;
        if (eVar != null) {
            eVar.f(this, i10);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Request<?> H(a.C0146a c0146a) {
        this.f8677o = c0146a;
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void I(b bVar) {
        synchronized (this.f8667e) {
            this.f8678p = bVar;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Request<?> J(e eVar) {
        this.f8670h = eVar;
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Request<?> K(t2.f fVar) {
        this.f8676n = fVar;
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Request<?> L(int i10) {
        this.f8669g = Integer.valueOf(i10);
        return this;
    }

    public final boolean M() {
        return this.f8671i;
    }

    public final boolean N() {
        return this.f8675m;
    }

    public final boolean O() {
        return this.f8674l;
    }

    public void b(String str) {
        if (g.a.f8730c) {
            this.f8663a.a(str, Thread.currentThread().getId());
        }
    }

    public void c() {
        synchronized (this.f8667e) {
            this.f8672j = true;
            this.f8668f = null;
        }
    }

    @Override // java.lang.Comparable
    /* renamed from: d */
    public int compareTo(Request<T> request) {
        Priority u10 = u();
        Priority u11 = request.u();
        if (u10 == u11) {
            return this.f8669g.intValue() - request.f8669g.intValue();
        }
        return u11.ordinal() - u10.ordinal();
    }

    public void e(VolleyError volleyError) {
        f.a aVar;
        synchronized (this.f8667e) {
            aVar = this.f8668f;
        }
        if (aVar != null) {
            aVar.b(volleyError);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public abstract void f(T t10);

    /* JADX INFO: Access modifiers changed from: package-private */
    public void i(String str) {
        e eVar = this.f8670h;
        if (eVar != null) {
            eVar.c(this);
        }
        if (g.a.f8730c) {
            long id2 = Thread.currentThread().getId();
            if (Looper.myLooper() != Looper.getMainLooper()) {
                new Handler(Looper.getMainLooper()).post(new a(str, id2));
                return;
            }
            this.f8663a.a(str, id2);
            this.f8663a.b(toString());
        }
    }

    public byte[] j() {
        Map<String, String> p10 = p();
        if (p10 != null && p10.size() > 0) {
            return g(p10, q());
        }
        return null;
    }

    public String k() {
        return "application/x-www-form-urlencoded; charset=" + q();
    }

    public a.C0146a l() {
        return this.f8677o;
    }

    public String m() {
        String y10 = y();
        int o10 = o();
        if (o10 != 0 && o10 != -1) {
            return Integer.toString(o10) + '-' + y10;
        }
        return y10;
    }

    public Map<String, String> n() {
        return Collections.emptyMap();
    }

    public int o() {
        return this.f8664b;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public Map<String, String> p() {
        return null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public String q() {
        return "UTF-8";
    }

    @Deprecated
    public byte[] r() {
        Map<String, String> s10 = s();
        if (s10 != null && s10.size() > 0) {
            return g(s10, t());
        }
        return null;
    }

    @Deprecated
    protected Map<String, String> s() {
        return p();
    }

    @Deprecated
    protected String t() {
        return q();
    }

    public String toString() {
        String str;
        String str2 = "0x" + Integer.toHexString(x());
        StringBuilder sb2 = new StringBuilder();
        if (A()) {
            str = "[X] ";
        } else {
            str = "[ ] ";
        }
        sb2.append(str);
        sb2.append(y());
        sb2.append(TokenAuthenticationScheme.SCHEME_DELIMITER);
        sb2.append(str2);
        sb2.append(TokenAuthenticationScheme.SCHEME_DELIMITER);
        sb2.append(u());
        sb2.append(TokenAuthenticationScheme.SCHEME_DELIMITER);
        sb2.append(this.f8669g);
        return sb2.toString();
    }

    public Priority u() {
        return Priority.NORMAL;
    }

    public t2.f v() {
        return this.f8676n;
    }

    public final int w() {
        return v().c();
    }

    public int x() {
        return this.f8666d;
    }

    public String y() {
        return this.f8665c;
    }

    public boolean z() {
        boolean z10;
        synchronized (this.f8667e) {
            z10 = this.f8673k;
        }
        return z10;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public VolleyError E(VolleyError volleyError) {
        return volleyError;
    }
}
