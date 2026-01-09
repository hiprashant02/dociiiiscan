package com.iab.omid.library.inmobi.publisher;

import android.os.Handler;
import android.util.Log;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.iab.omid.library.inmobi.adsession.AdSessionContext;
import com.iab.omid.library.inmobi.adsession.VerificationScriptResource;
import com.iab.omid.library.inmobi.internal.g;
import com.iab.omid.library.inmobi.internal.h;
import com.iab.omid.library.inmobi.utils.c;
import com.iab.omid.library.inmobi.utils.f;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;
/* loaded from: classes2.dex */
public class b extends AdSessionStatePublisher {

    /* renamed from: g  reason: collision with root package name */
    private WebView f20888g;

    /* renamed from: h  reason: collision with root package name */
    private Long f20889h;

    /* renamed from: i  reason: collision with root package name */
    private final Map<String, VerificationScriptResource> f20890i;

    /* renamed from: j  reason: collision with root package name */
    private final String f20891j;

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

    /* renamed from: com.iab.omid.library.inmobi.publisher.b$b  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    class RunnableC0389b implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        private final WebView f20893a;

        RunnableC0389b() {
            this.f20893a = b.this.f20888g;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f20893a.destroy();
        }
    }

    public b(String str, Map<String, VerificationScriptResource> map, String str2) {
        super(str);
        this.f20889h = null;
        this.f20890i = map;
        this.f20891j = str2;
    }

    @Override // com.iab.omid.library.inmobi.publisher.AdSessionStatePublisher
    public void b() {
        long convert;
        super.b();
        if (this.f20889h == null) {
            convert = 4000;
        } else {
            convert = TimeUnit.MILLISECONDS.convert(f.b() - this.f20889h.longValue(), TimeUnit.NANOSECONDS);
        }
        new Handler().postDelayed(new RunnableC0389b(), Math.max(4000 - convert, 2000L));
        this.f20888g = null;
    }

    @Override // com.iab.omid.library.inmobi.publisher.AdSessionStatePublisher
    public void i() {
        super.i();
        j();
    }

    void j() {
        WebView webView = new WebView(g.b().a());
        this.f20888g = webView;
        webView.getSettings().setJavaScriptEnabled(true);
        this.f20888g.getSettings().setAllowContentAccess(false);
        this.f20888g.getSettings().setAllowFileAccess(false);
        this.f20888g.setWebViewClient(new a());
        a(this.f20888g);
        h.a().c(this.f20888g, this.f20891j);
        for (String str : this.f20890i.keySet()) {
            h.a().d(this.f20888g, this.f20890i.get(str).getResourceUrl().toExternalForm(), str);
        }
        this.f20889h = Long.valueOf(f.b());
    }

    @Override // com.iab.omid.library.inmobi.publisher.AdSessionStatePublisher
    public void a(com.iab.omid.library.inmobi.adsession.a aVar, AdSessionContext adSessionContext) {
        JSONObject jSONObject = new JSONObject();
        Map<String, VerificationScriptResource> injectedResourcesMap = adSessionContext.getInjectedResourcesMap();
        for (String str : injectedResourcesMap.keySet()) {
            c.a(jSONObject, str, injectedResourcesMap.get(str).toJsonObject());
        }
        a(aVar, adSessionContext, jSONObject);
    }
}
