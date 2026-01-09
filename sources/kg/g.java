package kg;

import com.microsoft.graph.http.HttpMethod;
import java.net.URL;
import java.util.List;
import java.util.Objects;
/* compiled from: BaseStreamRequest.java */
/* loaded from: classes4.dex */
public abstract class g<T> implements l {

    /* renamed from: a  reason: collision with root package name */
    private final e<T> f47764a;

    /* compiled from: BaseStreamRequest.java */
    /* loaded from: classes4.dex */
    class a extends e<T> {
        a(String str, jg.c cVar, List list, Class cls) {
            super(str, cVar, list, cls);
        }
    }

    public g(String str, jg.c<?> cVar, List<? extends pg.c> list, Class<T> cls) {
        this.f47764a = new a(str, cVar, list, cls);
    }

    @Override // kg.l
    public int a() {
        return this.f47764a.a();
    }

    @Override // kg.l
    public mg.b b() {
        return this.f47764a.b();
    }

    @Override // kg.l
    public int c() {
        return this.f47764a.c();
    }

    @Override // kg.l
    public mg.a d() {
        return this.f47764a.d();
    }

    @Override // kg.l
    public long e() {
        return this.f47764a.e();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public T f(byte[] bArr) {
        Objects.requireNonNull(bArr, "parameter fileContents cannot be null");
        this.f47764a.n(HttpMethod.PUT);
        return (T) this.f47764a.j().getHttpProvider().a(this, (Class<? extends T>) this.f47764a.l(), bArr);
    }

    @Override // kg.l
    public List<pg.b> getHeaders() {
        return this.f47764a.getHeaders();
    }

    @Override // kg.l
    public HttpMethod getHttpMethod() {
        return this.f47764a.getHttpMethod();
    }

    @Override // kg.l
    public URL getRequestUrl() {
        return this.f47764a.getRequestUrl();
    }
}
