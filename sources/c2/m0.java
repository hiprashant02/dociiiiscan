package c2;

import android.webkit.WebMessage;
import android.webkit.WebMessagePort;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Proxy;
import org.chromium.support_lib_boundary.WebMessagePortBoundaryInterface;
/* compiled from: WebMessagePortImpl.java */
/* loaded from: classes.dex */
public class m0 extends b2.h {

    /* renamed from: a  reason: collision with root package name */
    private WebMessagePort f7838a;

    /* renamed from: b  reason: collision with root package name */
    private WebMessagePortBoundaryInterface f7839b;

    public m0(WebMessagePort webMessagePort) {
        this.f7838a = webMessagePort;
    }

    public static WebMessagePort[] b(b2.h[] hVarArr) {
        if (hVarArr == null) {
            return null;
        }
        int length = hVarArr.length;
        WebMessagePort[] webMessagePortArr = new WebMessagePort[length];
        for (int i10 = 0; i10 < length; i10++) {
            webMessagePortArr[i10] = hVarArr[i10].a();
        }
        return webMessagePortArr;
    }

    public static b2.g c(WebMessage webMessage) {
        return c.d(webMessage);
    }

    private WebMessagePort d() {
        if (this.f7838a == null) {
            this.f7838a = p0.c().c(Proxy.getInvocationHandler(this.f7839b));
        }
        return this.f7838a;
    }

    public static b2.h[] e(WebMessagePort[] webMessagePortArr) {
        if (webMessagePortArr == null) {
            return null;
        }
        b2.h[] hVarArr = new b2.h[webMessagePortArr.length];
        for (int i10 = 0; i10 < webMessagePortArr.length; i10++) {
            hVarArr[i10] = new m0(webMessagePortArr[i10]);
        }
        return hVarArr;
    }

    @Override // b2.h
    public WebMessagePort a() {
        return d();
    }

    public m0(InvocationHandler invocationHandler) {
        this.f7839b = (WebMessagePortBoundaryInterface) so.a.a(WebMessagePortBoundaryInterface.class, invocationHandler);
    }
}
