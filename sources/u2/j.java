package u2;

import com.android.volley.Request;
import com.android.volley.f;
import com.ironsource.cc;
import java.io.UnsupportedEncodingException;
/* compiled from: JsonRequest.java */
/* loaded from: classes.dex */
public abstract class j<T> extends Request<T> {

    /* renamed from: t  reason: collision with root package name */
    private static final String f53309t = String.format("application/json; charset=%s", cc.N);

    /* renamed from: q  reason: collision with root package name */
    private final Object f53310q;

    /* renamed from: r  reason: collision with root package name */
    private f.b<T> f53311r;

    /* renamed from: s  reason: collision with root package name */
    private final String f53312s;

    public j(int i10, String str, String str2, f.b<T> bVar, f.a aVar) {
        super(i10, str, aVar);
        this.f53310q = new Object();
        this.f53311r = bVar;
        this.f53312s = str2;
    }

    @Override // com.android.volley.Request
    public void c() {
        super.c();
        synchronized (this.f53310q) {
            this.f53311r = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.android.volley.Request
    public void f(T t10) {
        f.b<T> bVar;
        synchronized (this.f53310q) {
            bVar = this.f53311r;
        }
        if (bVar != null) {
            bVar.a(t10);
        }
    }

    @Override // com.android.volley.Request
    public byte[] j() {
        try {
            String str = this.f53312s;
            if (str == null) {
                return null;
            }
            return str.getBytes(cc.N);
        } catch (UnsupportedEncodingException unused) {
            com.android.volley.g.f("Unsupported Encoding while trying to get the bytes of %s using %s", this.f53312s, cc.N);
            return null;
        }
    }

    @Override // com.android.volley.Request
    public String k() {
        return f53309t;
    }

    @Override // com.android.volley.Request
    @Deprecated
    public byte[] r() {
        return j();
    }
}
