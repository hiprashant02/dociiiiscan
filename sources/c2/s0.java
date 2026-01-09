package c2;

import android.webkit.WebView;
import org.chromium.support_lib_boundary.StaticsBoundaryInterface;
import org.chromium.support_lib_boundary.WebViewProviderBoundaryInterface;
import org.chromium.support_lib_boundary.WebViewProviderFactoryBoundaryInterface;
import org.chromium.support_lib_boundary.WebkitToCompatConverterBoundaryInterface;
/* compiled from: WebViewProviderFactoryAdapter.java */
/* loaded from: classes.dex */
public class s0 implements r0 {

    /* renamed from: a  reason: collision with root package name */
    final WebViewProviderFactoryBoundaryInterface f7878a;

    public s0(WebViewProviderFactoryBoundaryInterface webViewProviderFactoryBoundaryInterface) {
        this.f7878a = webViewProviderFactoryBoundaryInterface;
    }

    @Override // c2.r0
    public String[] a() {
        return this.f7878a.getSupportedFeatures();
    }

    @Override // c2.r0
    public WebViewProviderBoundaryInterface createWebView(WebView webView) {
        return (WebViewProviderBoundaryInterface) so.a.a(WebViewProviderBoundaryInterface.class, this.f7878a.createWebView(webView));
    }

    @Override // c2.r0
    public StaticsBoundaryInterface getStatics() {
        return (StaticsBoundaryInterface) so.a.a(StaticsBoundaryInterface.class, this.f7878a.getStatics());
    }

    @Override // c2.r0
    public WebkitToCompatConverterBoundaryInterface getWebkitToCompatConverter() {
        return (WebkitToCompatConverterBoundaryInterface) so.a.a(WebkitToCompatConverterBoundaryInterface.class, this.f7878a.getWebkitToCompatConverter());
    }
}
