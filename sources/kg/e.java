package kg;

import com.ironsource.b9;
import com.microsoft.graph.core.ClientException;
import com.microsoft.graph.http.HttpMethod;
import com.microsoft.identity.common.java.eststelemetry.SchemaConstants;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import okhttp3.HttpUrl;
/* compiled from: BaseRequest.java */
/* loaded from: classes4.dex */
public abstract class e<T> implements l {

    /* renamed from: a  reason: collision with root package name */
    private HttpMethod f47749a;

    /* renamed from: b  reason: collision with root package name */
    private final String f47750b;

    /* renamed from: c  reason: collision with root package name */
    private final jg.c<?> f47751c;

    /* renamed from: d  reason: collision with root package name */
    private final List<pg.b> f47752d;

    /* renamed from: e  reason: collision with root package name */
    protected final List<pg.d> f47753e;

    /* renamed from: f  reason: collision with root package name */
    protected final List<pg.a> f47754f;

    /* renamed from: g  reason: collision with root package name */
    private final Class<? extends T> f47755g;

    /* renamed from: h  reason: collision with root package name */
    private int f47756h = 5;

    /* renamed from: i  reason: collision with root package name */
    private mg.a f47757i = mg.d.f48872c;

    /* renamed from: j  reason: collision with root package name */
    private int f47758j = 3;

    /* renamed from: k  reason: collision with root package name */
    private long f47759k = 3;

    /* renamed from: l  reason: collision with root package name */
    private mg.b f47760l = mg.f.f48875d;

    public e(String str, jg.c<?> cVar, List<? extends pg.c> list, Class<? extends T> cls) {
        Objects.requireNonNull(str, "parameter requestUrl cannot be null");
        this.f47750b = str;
        Objects.requireNonNull(cVar, "parameter client cannot be null");
        this.f47751c = cVar;
        Objects.requireNonNull(cls, "parameter responseClass cannot be null");
        this.f47755g = cls;
        this.f47752d = new ArrayList();
        this.f47753e = new ArrayList();
        this.f47754f = new ArrayList();
        if (list != null) {
            for (pg.c cVar2 : list) {
                if (cVar2 instanceof pg.b) {
                    this.f47752d.add((pg.b) cVar2);
                }
                if (cVar2 instanceof pg.d) {
                    this.f47753e.add((pg.d) cVar2);
                }
                if (cVar2 instanceof pg.a) {
                    this.f47754f.add((pg.a) cVar2);
                }
            }
        }
        String a10 = cVar.a();
        if (a10 != null) {
            this.f47752d.add(new pg.b("SdkVersion", "graph-java/v" + a10));
        }
    }

    private String f() {
        StringBuilder sb2 = new StringBuilder(this.f47750b);
        if (!k().isEmpty()) {
            sb2.append("(");
            int i10 = 0;
            while (i10 < this.f47754f.size()) {
                pg.a aVar = this.f47754f.get(i10);
                sb2.append(aVar.a());
                sb2.append(b9.i.f23662b);
                if (aVar.b() != null) {
                    if (aVar.b() instanceof String) {
                        sb2.append("'");
                        sb2.append(aVar.b());
                        sb2.append("'");
                    } else {
                        sb2.append(aVar.b());
                    }
                } else {
                    sb2.append("null");
                }
                i10++;
                if (i10 < this.f47754f.size()) {
                    sb2.append(SchemaConstants.SEPARATOR_COMMA);
                }
            }
            sb2.append(")");
        }
        return sb2.toString();
    }

    @Override // kg.l
    public int a() {
        return this.f47758j;
    }

    @Override // kg.l
    public mg.b b() {
        return this.f47760l;
    }

    @Override // kg.l
    public int c() {
        return this.f47756h;
    }

    @Override // kg.l
    public mg.a d() {
        return this.f47757i;
    }

    @Override // kg.l
    public long e() {
        return this.f47759k;
    }

    public void g(String str, String str2) {
        Objects.requireNonNull(str, "parameter header cannot be null");
        this.f47752d.add(new pg.b(str, str2));
    }

    @Override // kg.l
    public List<pg.b> getHeaders() {
        return this.f47752d;
    }

    @Override // kg.l
    public HttpMethod getHttpMethod() {
        return this.f47749a;
    }

    @Override // kg.l
    public URL getRequestUrl() {
        String f10 = f();
        HttpUrl parse = HttpUrl.parse(f10);
        if (parse != null) {
            HttpUrl.Builder newBuilder = parse.newBuilder();
            for (pg.d dVar : this.f47753e) {
                newBuilder.addQueryParameter(dVar.a(), dVar.b().toString());
            }
            try {
                return new URL(newBuilder.build().toString());
            } catch (MalformedURLException e10) {
                throw new ClientException("Invalid URL: " + newBuilder, e10);
            }
        }
        throw new ClientException("Invalid URL " + f10, null);
    }

    public void h(pg.d dVar) {
        Objects.requireNonNull(dVar, "parameter option cannot be null");
        this.f47753e.add(dVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void i(String str) {
        Objects.requireNonNull(str, "parameter value cannot be null");
        h(new pg.d("$select", str));
    }

    public jg.c<?> j() {
        return this.f47751c;
    }

    public List<pg.a> k() {
        return this.f47754f;
    }

    public Class<? extends T> l() {
        return this.f47755g;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public <T1> T m(HttpMethod httpMethod, T1 t12) {
        this.f47749a = httpMethod;
        return (T) this.f47751c.getHttpProvider().a(this, (Class<? extends T>) this.f47755g, t12);
    }

    public void n(HttpMethod httpMethod) {
        Objects.requireNonNull(httpMethod, "parameter httpMethod cannot be null");
        this.f47749a = httpMethod;
    }
}
