package com.iab.omid.library.ironsrc.publisher;

import android.os.Handler;
import android.util.Log;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.iab.omid.library.ironsrc.adsession.AdSessionContext;
import com.iab.omid.library.ironsrc.adsession.VerificationScriptResource;
import com.iab.omid.library.ironsrc.internal.g;
import com.iab.omid.library.ironsrc.internal.h;
import com.iab.omid.library.ironsrc.utils.c;
import com.iab.omid.library.ironsrc.utils.f;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;
/* loaded from: classes2.dex */
public class b extends AdSessionStatePublisher {

    /* renamed from: g  reason: collision with root package name */
    private WebView f21023g;

    /* renamed from: h  reason: collision with root package name */
    private Long f21024h;

    /* renamed from: i  reason: collision with root package name */
    private final Map<String, VerificationScriptResource> f21025i;

    /* renamed from: j  reason: collision with root package name */
    private final String f21026j;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public class a extends WebViewClient {
        a() {
        }

        @Override // android.webkit.WebViewClient
        public boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
            Log.w("NativeBridge", "WebView renderer gone: " + renderProcessGoneDetail.toString() + "for WebView: " + webView);
            if (b.this.getWebView() == webView) {
                Log.w("NativeBridge", "Deallocating the Native bridge as it is unusable. No further events will be generated for this session.");
                b.this.a((WebView) null);
            }
            webView.destroy();
            return true;
        }
    }

    /* renamed from: com.iab.omid.library.ironsrc.publisher.b$b  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    class RunnableC0393b implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        private final WebView f21028a;

        RunnableC0393b() {
            this.f21028a = b.this.f21023g;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f21028a.destroy();
        }
    }

    public b(String str, Map<String, VerificationScriptResource> map, String str2) {
        super(str);
        this.f21024h = null;
        this.f21025i = map;
        this.f21026j = str2;
    }

    @Override // com.iab.omid.library.ironsrc.publisher.AdSessionStatePublisher
    public void b() {
        long convert;
        super.b();
        if (this.f21024h == null) {
            convert = 4000;
        } else {
            convert = TimeUnit.MILLISECONDS.convert(f.b() - this.f21024h.longValue(), TimeUnit.NANOSECONDS);
        }
        new Handler().postDelayed(new RunnableC0393b(), Math.max(4000 - convert, 2000L));
        this.f21023g = null;
    }

    @Override // com.iab.omid.library.ironsrc.publisher.AdSessionStatePublisher
    public void i() {
        super.i();
        j();
    }

    void j() {
        WebView webView = new WebView(g.b().a());
        this.f21023g = webView;
        webView.getSettings().setJavaScriptEnabled(true);
        this.f21023g.getSettings().setAllowContentAccess(false);
        this.f21023g.getSettings().setAllowFileAccess(false);
        this.f21023g.setWebViewClient(new a());
        a(this.f21023g);
        h.a().c(this.f21023g, this.f21026j);
        for (String str : this.f21025i.keySet()) {
            h.a().d(this.f21023g, this.f21025i.get(str).getResourceUrl().toExternalForm(), str);
        }
        this.f21024h = Long.valueOf(f.b());
    }

    @Override // com.iab.omid.library.ironsrc.publisher.AdSessionStatePublisher
    public void a(com.iab.omid.library.ironsrc.adsession.a aVar, AdSessionContext adSessionContext) {
        JSONObject jSONObject = new JSONObject();
        Map<String, VerificationScriptResource> injectedResourcesMap = adSessionContext.getInjectedResourcesMap();
        for (String str : injectedResourcesMap.keySet()) {
            c.a(jSONObject, str, injectedResourcesMap.get(str).toJsonObject());
        }
        a(aVar, adSessionContext, jSONObject);
    }
}
