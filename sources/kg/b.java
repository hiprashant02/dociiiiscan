package kg;

import com.microsoft.graph.core.ClientException;
import com.microsoft.graph.http.BaseCollectionPage;
import com.microsoft.graph.http.HttpMethod;
import com.microsoft.graph.http.ICollectionResponse;
import java.lang.reflect.InvocationTargetException;
import java.net.URL;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
/* compiled from: BaseCollectionRequest.java */
/* loaded from: classes4.dex */
public abstract class b<T, T2 extends ICollectionResponse<T>, T3 extends BaseCollectionPage<T, ? extends f<T>>> implements l {

    /* renamed from: a  reason: collision with root package name */
    private final e<T2> f47742a;

    /* renamed from: b  reason: collision with root package name */
    protected final Class<T2> f47743b;

    /* renamed from: c  reason: collision with root package name */
    private final Class<T3> f47744c;

    /* renamed from: d  reason: collision with root package name */
    private final Class<? extends c<T, ? extends f<T>, T2, T3, ? extends b<T, T2, T3>>> f47745d;

    /* compiled from: BaseCollectionRequest.java */
    /* loaded from: classes4.dex */
    class a extends e<T2> {
        a(String str, jg.c cVar, List list, Class cls) {
            super(str, cVar, list, cls);
        }
    }

    public b(String str, jg.c<?> cVar, List<? extends pg.c> list, Class<T2> cls, Class<T3> cls2, Class<? extends c<T, ? extends f<T>, T2, T3, ? extends b<T, T2, T3>>> cls3) {
        Objects.requireNonNull(cls, "parameter responseCollectionClass cannot be null");
        this.f47743b = cls;
        Objects.requireNonNull(cls2, "parameter collectionPageClass cannot be null");
        this.f47744c = cls2;
        Objects.requireNonNull(cls3, "parameter collectionRequestBuilderClass cannot be null");
        this.f47745d = cls3;
        this.f47742a = new a(str, cVar, list, cls);
    }

    @Override // kg.l
    public int a() {
        return this.f47742a.a();
    }

    @Override // kg.l
    public mg.b b() {
        return this.f47742a.b();
    }

    @Override // kg.l
    public int c() {
        return this.f47742a.c();
    }

    @Override // kg.l
    public mg.a d() {
        return this.f47742a.d();
    }

    @Override // kg.l
    public long e() {
        return this.f47742a.e();
    }

    public T3 f(T2 t22) {
        c<T, ? extends f<T>, T2, T3, ? extends b<T, T2, T3>> newInstance;
        Objects.requireNonNull(t22, "parameter response cannot be null");
        try {
            if (t22.g() == null) {
                newInstance = null;
            } else {
                newInstance = this.f47745d.getConstructor(String.class, jg.c.class, List.class).newInstance(t22.g(), g().j(), Collections.emptyList());
            }
            return this.f47744c.getConstructor(t22.getClass(), this.f47745d).newInstance(t22, newInstance);
        } catch (IllegalAccessException | IllegalArgumentException | InstantiationException | NoSuchMethodException | SecurityException | InvocationTargetException e10) {
            throw new ClientException("Could not find the required class", e10);
        }
    }

    public e<T2> g() {
        return this.f47742a;
    }

    @Override // kg.l
    public List<pg.b> getHeaders() {
        return this.f47742a.getHeaders();
    }

    @Override // kg.l
    public HttpMethod getHttpMethod() {
        return this.f47742a.getHttpMethod();
    }

    @Override // kg.l
    public URL getRequestUrl() {
        return this.f47742a.getRequestUrl();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public T2 h() {
        this.f47742a.n(HttpMethod.GET);
        return (T2) this.f47742a.j().getHttpProvider().a(this, (Class<T2>) this.f47743b, null);
    }
}
