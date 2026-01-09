package u2;

import com.android.volley.Request;
import com.android.volley.f;
import java.io.UnsupportedEncodingException;
/* compiled from: StringRequest.java */
/* loaded from: classes.dex */
public class n extends Request<String> {

    /* renamed from: q  reason: collision with root package name */
    private final Object f53320q;

    /* renamed from: r  reason: collision with root package name */
    private f.b<String> f53321r;

    public n(int i10, String str, f.b<String> bVar, f.a aVar) {
        super(i10, str, aVar);
        this.f53320q = new Object();
        this.f53321r = bVar;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.android.volley.Request
    public com.android.volley.f<String> F(t2.d dVar) {
        String str;
        try {
            str = new String(dVar.f52794b, e.f(dVar.f52795c));
        } catch (UnsupportedEncodingException unused) {
            str = new String(dVar.f52794b);
        }
        return com.android.volley.f.c(str, e.e(dVar));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.android.volley.Request
    /* renamed from: P */
    public void f(String str) {
        f.b<String> bVar;
        synchronized (this.f53320q) {
            bVar = this.f53321r;
        }
        if (bVar != null) {
            bVar.a(str);
        }
    }

    @Override // com.android.volley.Request
    public void c() {
        super.c();
        synchronized (this.f53320q) {
            this.f53321r = null;
        }
    }
}
