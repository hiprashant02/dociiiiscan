package c2;

import android.webkit.WebViewClient;
import b2.k;
import org.chromium.support_lib_boundary.WebViewProviderBoundaryInterface;
/* compiled from: WebViewProviderAdapter.java */
/* loaded from: classes.dex */
public class q0 {

    /* renamed from: a  reason: collision with root package name */
    WebViewProviderBoundaryInterface f7877a;

    public q0(WebViewProviderBoundaryInterface webViewProviderBoundaryInterface) {
        this.f7877a = webViewProviderBoundaryInterface;
    }

    public h0 a(String str, String[] strArr) {
        return h0.a(this.f7877a.addDocumentStartJavaScript(str, strArr));
    }

    public void b(String str, String[] strArr, k.b bVar) {
        this.f7877a.addWebMessageListener(str, strArr, so.a.c(new l0(bVar)));
    }

    public WebViewClient c() {
        return this.f7877a.getWebViewClient();
    }

    public void d(String str) {
        this.f7877a.removeWebMessageListener(str);
    }

    public void e(boolean z10) {
        this.f7877a.setAudioMuted(z10);
    }
}
