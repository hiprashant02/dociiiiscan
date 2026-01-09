package k9;

import com.fasterxml.jackson.core.JsonEncoding;
/* compiled from: IOContext.java */
/* loaded from: classes2.dex */
public class b {

    /* renamed from: a  reason: collision with root package name */
    protected final Object f47515a;

    /* renamed from: b  reason: collision with root package name */
    protected JsonEncoding f47516b;

    /* renamed from: c  reason: collision with root package name */
    protected final boolean f47517c;

    /* renamed from: d  reason: collision with root package name */
    protected final n9.a f47518d;

    /* renamed from: e  reason: collision with root package name */
    protected byte[] f47519e;

    /* renamed from: f  reason: collision with root package name */
    protected byte[] f47520f;

    /* renamed from: g  reason: collision with root package name */
    protected char[] f47521g;

    /* renamed from: h  reason: collision with root package name */
    protected char[] f47522h;

    /* renamed from: i  reason: collision with root package name */
    protected char[] f47523i;

    public b(n9.a aVar, Object obj, boolean z10) {
        this.f47518d = aVar;
        this.f47515a = obj;
        this.f47517c = z10;
    }

    private IllegalArgumentException s() {
        return new IllegalArgumentException("Trying to release buffer not owned by the context");
    }

    protected final void a(Object obj) {
        if (obj == null) {
            return;
        }
        throw new IllegalStateException("Trying to call same allocXxx() method second time");
    }

    protected final void b(byte[] bArr, byte[] bArr2) {
        if (bArr != bArr2 && bArr.length <= bArr2.length) {
            throw s();
        }
    }

    protected final void c(char[] cArr, char[] cArr2) {
        if (cArr != cArr2 && cArr.length <= cArr2.length) {
            throw s();
        }
    }

    public char[] d() {
        a(this.f47522h);
        char[] c10 = this.f47518d.c(1);
        this.f47522h = c10;
        return c10;
    }

    public byte[] e() {
        a(this.f47519e);
        byte[] a10 = this.f47518d.a(0);
        this.f47519e = a10;
        return a10;
    }

    public char[] f() {
        a(this.f47521g);
        char[] c10 = this.f47518d.c(0);
        this.f47521g = c10;
        return c10;
    }

    public char[] g(int i10) {
        a(this.f47521g);
        char[] d10 = this.f47518d.d(0, i10);
        this.f47521g = d10;
        return d10;
    }

    public byte[] h() {
        a(this.f47520f);
        byte[] a10 = this.f47518d.a(1);
        this.f47520f = a10;
        return a10;
    }

    public n9.f i() {
        return new n9.f(this.f47518d);
    }

    public JsonEncoding j() {
        return this.f47516b;
    }

    public Object k() {
        return this.f47515a;
    }

    public boolean l() {
        return this.f47517c;
    }

    public void m(char[] cArr) {
        if (cArr != null) {
            c(cArr, this.f47522h);
            this.f47522h = null;
            this.f47518d.j(1, cArr);
        }
    }

    public void n(char[] cArr) {
        if (cArr != null) {
            c(cArr, this.f47523i);
            this.f47523i = null;
            this.f47518d.j(3, cArr);
        }
    }

    public void o(byte[] bArr) {
        if (bArr != null) {
            b(bArr, this.f47519e);
            this.f47519e = null;
            this.f47518d.i(0, bArr);
        }
    }

    public void p(char[] cArr) {
        if (cArr != null) {
            c(cArr, this.f47521g);
            this.f47521g = null;
            this.f47518d.j(0, cArr);
        }
    }

    public void q(byte[] bArr) {
        if (bArr != null) {
            b(bArr, this.f47520f);
            this.f47520f = null;
            this.f47518d.i(1, bArr);
        }
    }

    public void r(JsonEncoding jsonEncoding) {
        this.f47516b = jsonEncoding;
    }
}
