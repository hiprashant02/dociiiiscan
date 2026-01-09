package com.bytedance.sdk.component.QM;

import android.graphics.Bitmap;
import android.net.http.SslError;
import android.os.Build;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.SslErrorHandler;
import android.webkit.WebBackForwardList;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.bytedance.sdk.component.QM.Ry;
import java.util.List;
/* loaded from: classes.dex */
public class QlQ extends WebViewClient {
    private final WebViewClient Ry;
    private final Ry.InterfaceC0195Ry tU;
    private final List<String> zJ;

    public QlQ(Ry.InterfaceC0195Ry interfaceC0195Ry, WebViewClient webViewClient, List<String> list) {
        this.tU = interfaceC0195Ry;
        this.Ry = webViewClient;
        this.zJ = list;
    }

    private int Ry(WebView webView) {
        try {
            WebBackForwardList copyBackForwardList = webView.copyBackForwardList();
            if (copyBackForwardList == null) {
                return -1;
            }
            return copyBackForwardList.getCurrentIndex() + 1;
        } catch (Throwable unused) {
            return -1;
        }
    }

    @Override // android.webkit.WebViewClient
    public void onPageFinished(WebView webView, String str) {
        this.Ry.onPageFinished(webView, str);
    }

    @Override // android.webkit.WebViewClient
    public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        Ry.InterfaceC0195Ry interfaceC0195Ry = this.tU;
        if (interfaceC0195Ry != null) {
            interfaceC0195Ry.Ry(Ry(webView));
        }
        this.Ry.onPageStarted(webView, str, bitmap);
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        this.Ry.onReceivedError(webView, webResourceRequest, webResourceError);
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
        this.Ry.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
        this.Ry.onReceivedSslError(webView, sslErrorHandler, sslError);
    }

    @Override // android.webkit.WebViewClient
    public boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        boolean onRenderProcessGone;
        if (Build.VERSION.SDK_INT >= 26) {
            onRenderProcessGone = this.Ry.onRenderProcessGone(webView, renderProcessGoneDetail);
            return onRenderProcessGone;
        }
        return super.onRenderProcessGone(webView, renderProcessGoneDetail);
    }

    @Override // android.webkit.WebViewClient
    public WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
        return this.Ry.shouldInterceptRequest(webView, str);
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView webView, String str) {
        Ry.InterfaceC0195Ry interfaceC0195Ry = this.tU;
        if (interfaceC0195Ry != null) {
            interfaceC0195Ry.Ry();
        }
        return this.Ry.shouldOverrideUrlLoading(webView, str);
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedError(WebView webView, int i10, String str, String str2) {
        this.Ry.onReceivedError(webView, i10, str, str2);
    }

    @Override // android.webkit.WebViewClient
    public WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
        Ry.InterfaceC0195Ry interfaceC0195Ry;
        if (tU.Ry(this.zJ, webResourceRequest.getUrl().toString()) && (interfaceC0195Ry = this.tU) != null) {
            interfaceC0195Ry.Ry();
        }
        return this.Ry.shouldInterceptRequest(webView, webResourceRequest);
    }
}
