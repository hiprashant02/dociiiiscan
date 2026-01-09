package g3;

import android.net.Uri;
import android.text.TextUtils;
import java.net.URL;
import java.security.MessageDigest;
import java.util.Map;
/* compiled from: GlideUrl.java */
/* loaded from: classes.dex */
public class h implements b3.b {

    /* renamed from: b  reason: collision with root package name */
    private final i f42775b;

    /* renamed from: c  reason: collision with root package name */
    private final URL f42776c;

    /* renamed from: d  reason: collision with root package name */
    private final String f42777d;

    /* renamed from: e  reason: collision with root package name */
    private String f42778e;

    /* renamed from: f  reason: collision with root package name */
    private URL f42779f;

    /* renamed from: g  reason: collision with root package name */
    private volatile byte[] f42780g;

    /* renamed from: h  reason: collision with root package name */
    private int f42781h;

    public h(URL url) {
        this(url, i.f42783b);
    }

    private byte[] d() {
        if (this.f42780g == null) {
            this.f42780g = c().getBytes(b3.b.f7545a);
        }
        return this.f42780g;
    }

    private String f() {
        if (TextUtils.isEmpty(this.f42778e)) {
            String str = this.f42777d;
            if (TextUtils.isEmpty(str)) {
                str = ((URL) t3.k.d(this.f42776c)).toString();
            }
            this.f42778e = Uri.encode(str, "@#&=*+-_.,:!?()/~'%;$");
        }
        return this.f42778e;
    }

    private URL g() {
        if (this.f42779f == null) {
            this.f42779f = new URL(f());
        }
        return this.f42779f;
    }

    @Override // b3.b
    public void b(MessageDigest messageDigest) {
        messageDigest.update(d());
    }

    public String c() {
        String str = this.f42777d;
        if (str == null) {
            return ((URL) t3.k.d(this.f42776c)).toString();
        }
        return str;
    }

    public Map<String, String> e() {
        return this.f42775b.getHeaders();
    }

    @Override // b3.b
    public boolean equals(Object obj) {
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        if (!c().equals(hVar.c()) || !this.f42775b.equals(hVar.f42775b)) {
            return false;
        }
        return true;
    }

    public String h() {
        return f();
    }

    @Override // b3.b
    public int hashCode() {
        if (this.f42781h == 0) {
            int hashCode = c().hashCode();
            this.f42781h = hashCode;
            this.f42781h = (hashCode * 31) + this.f42775b.hashCode();
        }
        return this.f42781h;
    }

    public URL i() {
        return g();
    }

    public String toString() {
        return c();
    }

    public h(String str) {
        this(str, i.f42783b);
    }

    public h(URL url, i iVar) {
        this.f42776c = (URL) t3.k.d(url);
        this.f42777d = null;
        this.f42775b = (i) t3.k.d(iVar);
    }

    public h(String str, i iVar) {
        this.f42776c = null;
        this.f42777d = t3.k.b(str);
        this.f42775b = (i) t3.k.d(iVar);
    }
}
