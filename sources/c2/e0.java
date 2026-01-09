package c2;

import java.lang.reflect.InvocationHandler;
import java.util.concurrent.Callable;
import org.chromium.support_lib_boundary.JsReplyProxyBoundaryInterface;
/* compiled from: JavaScriptReplyProxyImpl.java */
/* loaded from: classes.dex */
public class e0 extends b2.a {

    /* renamed from: a  reason: collision with root package name */
    private JsReplyProxyBoundaryInterface f7827a;

    /* compiled from: JavaScriptReplyProxyImpl.java */
    /* loaded from: classes.dex */
    class a implements Callable<Object> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ JsReplyProxyBoundaryInterface f7828a;

        a(JsReplyProxyBoundaryInterface jsReplyProxyBoundaryInterface) {
            this.f7828a = jsReplyProxyBoundaryInterface;
        }

        @Override // java.util.concurrent.Callable
        public Object call() {
            return new e0(this.f7828a);
        }
    }

    public e0(JsReplyProxyBoundaryInterface jsReplyProxyBoundaryInterface) {
        this.f7827a = jsReplyProxyBoundaryInterface;
    }

    public static e0 a(InvocationHandler invocationHandler) {
        JsReplyProxyBoundaryInterface jsReplyProxyBoundaryInterface = (JsReplyProxyBoundaryInterface) so.a.a(JsReplyProxyBoundaryInterface.class, invocationHandler);
        return (e0) jsReplyProxyBoundaryInterface.getOrCreatePeer(new a(jsReplyProxyBoundaryInterface));
    }
}
