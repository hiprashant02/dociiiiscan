package c2;

import android.webkit.WebResourceError;
import c2.a;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Proxy;
import org.chromium.support_lib_boundary.WebResourceErrorBoundaryInterface;
/* compiled from: WebResourceErrorImpl.java */
/* loaded from: classes.dex */
public class n0 extends b2.i {

    /* renamed from: a  reason: collision with root package name */
    private WebResourceError f7840a;

    /* renamed from: b  reason: collision with root package name */
    private WebResourceErrorBoundaryInterface f7841b;

    public n0(InvocationHandler invocationHandler) {
        this.f7841b = (WebResourceErrorBoundaryInterface) so.a.a(WebResourceErrorBoundaryInterface.class, invocationHandler);
    }

    private WebResourceErrorBoundaryInterface c() {
        if (this.f7841b == null) {
            this.f7841b = (WebResourceErrorBoundaryInterface) so.a.a(WebResourceErrorBoundaryInterface.class, p0.c().e(this.f7840a));
        }
        return this.f7841b;
    }

    private WebResourceError d() {
        if (this.f7840a == null) {
            this.f7840a = p0.c().d(Proxy.getInvocationHandler(this.f7841b));
        }
        return this.f7840a;
    }

    @Override // b2.i
    public CharSequence a() {
        a.b bVar = o0.f7869v;
        if (bVar.b()) {
            return c.e(d());
        }
        if (bVar.c()) {
            return c().getDescription();
        }
        throw o0.a();
    }

    @Override // b2.i
    public int b() {
        a.b bVar = o0.f7870w;
        if (bVar.b()) {
            return c.f(d());
        }
        if (bVar.c()) {
            return c().getErrorCode();
        }
        throw o0.a();
    }

    public n0(WebResourceError webResourceError) {
        this.f7840a = webResourceError;
    }
}
