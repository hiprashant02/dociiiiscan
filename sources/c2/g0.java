package c2;

import android.webkit.SafeBrowsingResponse;
import c2.a;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Proxy;
import org.chromium.support_lib_boundary.SafeBrowsingResponseBoundaryInterface;
/* compiled from: SafeBrowsingResponseImpl.java */
/* loaded from: classes.dex */
public class g0 extends b2.b {

    /* renamed from: a  reason: collision with root package name */
    private SafeBrowsingResponse f7829a;

    /* renamed from: b  reason: collision with root package name */
    private SafeBrowsingResponseBoundaryInterface f7830b;

    public g0(InvocationHandler invocationHandler) {
        this.f7830b = (SafeBrowsingResponseBoundaryInterface) so.a.a(SafeBrowsingResponseBoundaryInterface.class, invocationHandler);
    }

    private SafeBrowsingResponseBoundaryInterface b() {
        if (this.f7830b == null) {
            this.f7830b = (SafeBrowsingResponseBoundaryInterface) so.a.a(SafeBrowsingResponseBoundaryInterface.class, p0.c().b(this.f7829a));
        }
        return this.f7830b;
    }

    private SafeBrowsingResponse c() {
        if (this.f7829a == null) {
            this.f7829a = p0.c().a(Proxy.getInvocationHandler(this.f7830b));
        }
        return this.f7829a;
    }

    @Override // b2.b
    public void a(boolean z10) {
        a.f fVar = o0.f7873z;
        if (fVar.b()) {
            q.e(c(), z10);
        } else if (fVar.c()) {
            b().showInterstitial(z10);
        } else {
            throw o0.a();
        }
    }

    public g0(SafeBrowsingResponse safeBrowsingResponse) {
        this.f7829a = safeBrowsingResponse;
    }
}
