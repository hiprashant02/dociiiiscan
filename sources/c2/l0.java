package c2;

import android.net.Uri;
import android.webkit.WebView;
import b2.k;
import java.lang.reflect.InvocationHandler;
import org.chromium.support_lib_boundary.WebMessageBoundaryInterface;
import org.chromium.support_lib_boundary.WebMessageListenerBoundaryInterface;
/* compiled from: WebMessageListenerAdapter.java */
/* loaded from: classes.dex */
public class l0 implements WebMessageListenerBoundaryInterface {

    /* renamed from: a  reason: collision with root package name */
    private k.b f7837a;

    public l0(k.b bVar) {
        this.f7837a = bVar;
    }

    @Override // org.chromium.support_lib_boundary.FeatureFlagHolderBoundaryInterface
    public String[] getSupportedFeatures() {
        return new String[]{"WEB_MESSAGE_LISTENER", "WEB_MESSAGE_ARRAY_BUFFER"};
    }

    @Override // org.chromium.support_lib_boundary.WebMessageListenerBoundaryInterface
    public void onPostMessage(WebView webView, InvocationHandler invocationHandler, Uri uri, boolean z10, InvocationHandler invocationHandler2) {
        b2.g b10 = k0.b((WebMessageBoundaryInterface) so.a.a(WebMessageBoundaryInterface.class, invocationHandler));
        if (b10 != null) {
            this.f7837a.onPostMessage(webView, b10, uri, z10, e0.a(invocationHandler2));
        }
    }
}
