package com.ironsource;

import android.content.Context;
import android.content.Intent;
import android.os.Message;
import android.text.TextUtils;
import android.util.Log;
import android.view.ViewGroup;
import android.webkit.JavascriptInterface;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.ironsource.b9;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.sdk.controller.OpenUrlActivity;
import com.ironsource.sdk.controller.k;
import com.ironsource.sdk.utils.Logger;
import com.ironsource.wh;
import org.json.JSONObject;
/* loaded from: classes4.dex */
public class bh implements wh {

    /* renamed from: g  reason: collision with root package name */
    private static final String f23710g = "loadWithUrl | webView is not null";

    /* renamed from: h  reason: collision with root package name */
    private static final String f23711h = "bh";

    /* renamed from: i  reason: collision with root package name */
    private static final String f23712i = "file://";

    /* renamed from: a  reason: collision with root package name */
    private final String f23713a;

    /* renamed from: b  reason: collision with root package name */
    private String f23714b;

    /* renamed from: c  reason: collision with root package name */
    private WebView f23715c;

    /* renamed from: d  reason: collision with root package name */
    private zg f23716d;

    /* renamed from: e  reason: collision with root package name */
    private ug f23717e;

    /* renamed from: f  reason: collision with root package name */
    private Context f23718f;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes4.dex */
    public class a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f23719a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ JSONObject f23720b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ String f23721c;

        a(String str, JSONObject jSONObject, String str2) {
            this.f23719a = str;
            this.f23720b = jSONObject;
            this.f23721c = str2;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (bh.this.f23715c != null) {
                mh.a(fr.f24397q, new hh().a(cc.A, bh.f23710g).a());
            }
            try {
                bh.this.b(this.f23719a);
                bh.this.f23715c.loadUrl(bh.this.a(this.f23720b.getString("urlForWebView")));
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("adViewId", bh.this.f23713a);
                bh.this.f23716d.a(this.f23721c, jSONObject);
            } catch (Exception e10) {
                o9.d().a(e10);
                bh.this.b(this.f23719a, e10.getMessage());
                mh.a(fr.f24397q, new hh().a(cc.A, e10.getMessage()).a());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes4.dex */
    public class b implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f23723a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f23724b;

        b(String str, String str2) {
            this.f23723a = str;
            this.f23724b = str2;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                if (bh.this.f23715c != null) {
                    bh.this.f23715c.destroy();
                }
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("adViewId", bh.this.f23713a);
                if (bh.this.f23716d != null) {
                    bh.this.f23716d.a(this.f23723a, jSONObject);
                    bh.this.f23716d.b();
                }
                bh.this.f23716d = null;
                bh.this.f23718f = null;
            } catch (Exception e10) {
                o9.d().a(e10);
                String str = bh.f23711h;
                Log.e(str, "performCleanup | could not destroy ISNAdView webView ID: " + bh.this.f23713a);
                mh.a(fr.f24398r, new hh().a(cc.A, e10.getMessage()).a());
                bh.this.b(this.f23724b, e10.getMessage());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes4.dex */
    public class c implements wh.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f23726a;

        c(String str) {
            this.f23726a = str;
        }

        @Override // com.ironsource.wh.a
        public void a(String str) {
            String str2 = bh.f23711h;
            Logger.i(str2, "ISNAdViewWebPresenter | WebViewClient | reportOnError: " + str);
            bh.this.b(this.f23726a, str);
        }

        @Override // com.ironsource.wh.a
        public void b(String str) {
            String str2 = bh.f23711h;
            Logger.i(str2, "ISNAdViewWebPresenter | WebViewClient | onRenderProcessGone: " + str);
            try {
                ((ViewGroup) bh.this.f23715c.getParent()).removeView(bh.this.f23715c);
            } catch (Exception e10) {
                o9.d().a(e10);
                IronLog.INTERNAL.error(e10.toString());
            }
            bh.this.e();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes4.dex */
    public class d extends WebChromeClient {
        private d() {
        }

        @Override // android.webkit.WebChromeClient
        public boolean onCreateWindow(WebView webView, boolean z10, boolean z11, Message message) {
            WebView webView2 = new WebView(webView.getContext());
            webView2.setWebChromeClient(new d());
            webView2.setWebViewClient(new e(bh.this, null));
            ((WebView.WebViewTransport) message.obj).setWebView(webView2);
            message.sendToTarget();
            Logger.i("onCreateWindow", "onCreateWindow");
            return true;
        }

        /* synthetic */ d(bh bhVar, a aVar) {
            this();
        }
    }

    /* loaded from: classes4.dex */
    private class e extends WebViewClient {
        private e() {
        }

        @Override // android.webkit.WebViewClient
        public boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
            boolean didCrash;
            String str = bh.f23711h;
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Chromium process crashed - detail.didCrash(): ");
            didCrash = renderProcessGoneDetail.didCrash();
            sb2.append(didCrash);
            Logger.e(str, sb2.toString());
            return true;
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            Context context = webView.getContext();
            Intent a10 = new OpenUrlActivity.e(new k.b()).a(str).b(false).a(context);
            a10.addFlags(268435456);
            context.startActivity(a10);
            return true;
        }

        /* synthetic */ e(bh bhVar, a aVar) {
            this();
        }
    }

    public bh(xg xgVar, Context context, String str, ug ugVar) {
        this.f23718f = context;
        zg zgVar = new zg();
        this.f23716d = zgVar;
        zgVar.g(str);
        this.f23713a = str;
        this.f23716d.a(xgVar);
        this.f23717e = ugVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void e() {
        a("", "");
    }

    public String b() {
        return this.f23713a;
    }

    public zg c() {
        return this.f23716d;
    }

    public ug d() {
        return this.f23717e;
    }

    @Override // com.ironsource.wh
    public WebView getPresentingView() {
        return this.f23715c;
    }

    @JavascriptInterface
    public void handleMessageFromAd(String str) {
        this.f23716d.c(str);
    }

    private String d(String str) {
        String substring = str.substring(str.indexOf("/") + 1);
        return substring.substring(substring.indexOf("/"));
    }

    public void e(String str) {
        this.f23714b = str;
    }

    @Override // com.ironsource.wh
    public void c(JSONObject jSONObject, String str, String str2) {
        try {
            this.f23716d.a(jSONObject.getString("params"), str, str2);
        } catch (Exception e10) {
            o9.d().a(e10);
            String str3 = f23711h;
            Logger.i(str3, "sendMessageToAd fail message: " + e10.getMessage());
            throw e10;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(String str) {
        Logger.i(f23711h, "ISNAdViewWebPresenter | createWebView");
        WebView webView = new WebView(this.f23718f);
        this.f23715c = webView;
        webView.addJavascriptInterface(new yg(this), vg.f28080e);
        this.f23715c.setWebViewClient(new ah(new c(str)));
        this.f23715c.setWebChromeClient(new d(this, null));
        ow.a(this.f23715c);
        this.f23716d.a(this.f23715c);
    }

    private boolean c(String str) {
        return str.startsWith(".");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String a(String str) {
        if (c(str)) {
            return "file://" + this.f23714b + d(str);
        }
        return str;
    }

    public void b(String str, String str2) {
        zg zgVar = this.f23716d;
        if (zgVar != null) {
            zgVar.a(str, str2);
        }
    }

    @Override // com.ironsource.wh
    public void b(JSONObject jSONObject, String str, String str2) {
        ig.f24794a.d(new a(str2, jSONObject, str));
    }

    @Override // com.ironsource.wh
    public synchronized void a(String str, String str2) {
        if (this.f23718f == null) {
            return;
        }
        Logger.i(f23711h, "performCleanup");
        ig.f24794a.d(new b(str, str2));
    }

    @Override // com.ironsource.wh
    public void a(String str, String str2, String str3) {
        if (TextUtils.isEmpty(str)) {
            b(str3, b9.c.D);
            return;
        }
        String str4 = f23711h;
        Logger.i(str4, "trying to perform WebView Action: " + str);
        try {
            if (str.equals(b9.h.f23647t0)) {
                this.f23715c.onPause();
            } else if (!str.equals(b9.h.f23649u0)) {
                b(str3, b9.c.C);
                return;
            } else {
                this.f23715c.onResume();
            }
            this.f23716d.f(str2);
        } catch (Exception e10) {
            o9.d().a(e10);
            b(str3, b9.c.E);
        }
    }

    @Override // com.ironsource.wh
    public void a(JSONObject jSONObject, String str, String str2) {
        try {
            this.f23716d.e(str);
        } catch (Exception e10) {
            o9.d().a(e10);
            String str3 = f23711h;
            Logger.i(str3, "sendHandleGetViewVisibility fail with reason: " + e10.getMessage());
        }
    }
}
