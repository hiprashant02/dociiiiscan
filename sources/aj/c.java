package aj;

import bj.g;
import dp.x;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
/* compiled from: RetrofitErrorResponse.java */
/* loaded from: classes5.dex */
public class c implements a {

    /* renamed from: a  reason: collision with root package name */
    private Throwable f520a;

    /* renamed from: b  reason: collision with root package name */
    private x f521b;

    private c(Throwable th2) {
        this.f520a = th2;
    }

    public static c e(x xVar) {
        return new c(xVar);
    }

    public static c f(Throwable th2) {
        return new c(th2);
    }

    @Override // aj.a
    public boolean a() {
        Throwable th2 = this.f520a;
        if (th2 != null && (th2 instanceof IOException)) {
            return true;
        }
        return false;
    }

    @Override // aj.a
    public String b() {
        x xVar = this.f521b;
        if (xVar != null && xVar.d() != null) {
            return this.f521b.d().contentType().toString();
        }
        return "";
    }

    @Override // aj.a
    public boolean c() {
        x xVar;
        if (this.f520a == null && (xVar = this.f521b) != null && !xVar.e()) {
            return true;
        }
        return false;
    }

    @Override // aj.a
    public String d() {
        x xVar = this.f521b;
        if (xVar != null && xVar.d() != null) {
            try {
                return new String(this.f521b.d().bytes(), "UTF-8");
            } catch (UnsupportedEncodingException unused) {
                throw new AssertionError("UTF-8 must be supported");
            } catch (IOException unused2) {
            }
        }
        return "";
    }

    @Override // aj.a
    public String getReason() {
        Throwable th2 = this.f520a;
        if (th2 != null) {
            return th2.getMessage();
        }
        StringBuilder sb2 = new StringBuilder();
        x xVar = this.f521b;
        if (xVar != null) {
            if (g.b(xVar.f())) {
                sb2.append(this.f521b.f());
            } else {
                sb2.append(this.f521b.b());
            }
        }
        return sb2.toString();
    }

    @Override // aj.a
    public int getStatus() {
        x xVar = this.f521b;
        if (xVar != null) {
            return xVar.b();
        }
        return -1;
    }

    @Override // aj.a
    public String getUrl() {
        x xVar = this.f521b;
        if (xVar != null && xVar.g().request() != null && this.f521b.g().request().url() != null) {
            return this.f521b.g().request().url().toString();
        }
        return "";
    }

    private c(x xVar) {
        this.f521b = xVar;
    }
}
