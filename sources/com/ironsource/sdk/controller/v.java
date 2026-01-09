package com.ironsource.sdk.controller;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.net.Uri;
import android.os.CountDownTimer;
import android.os.Message;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.webkit.ConsoleMessage;
import android.webkit.DownloadListener;
import android.webkit.JavascriptInterface;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceResponse;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.FrameLayout;
import com.ironsource.a3;
import com.ironsource.b9;
import com.ironsource.c4;
import com.ironsource.cc;
import com.ironsource.ch;
import com.ironsource.d9;
import com.ironsource.e9;
import com.ironsource.ep;
import com.ironsource.fh;
import com.ironsource.fp;
import com.ironsource.fr;
import com.ironsource.gb;
import com.ironsource.ge;
import com.ironsource.gh;
import com.ironsource.gr;
import com.ironsource.h9;
import com.ironsource.hh;
import com.ironsource.i9;
import com.ironsource.ig;
import com.ironsource.is;
import com.ironsource.jk;
import com.ironsource.k1;
import com.ironsource.kh;
import com.ironsource.kv;
import com.ironsource.l9;
import com.ironsource.lk;
import com.ironsource.m0;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mh;
import com.ironsource.nm;
import com.ironsource.nw;
import com.ironsource.o9;
import com.ironsource.of;
import com.ironsource.oh;
import com.ironsource.ow;
import com.ironsource.pm;
import com.ironsource.q9;
import com.ironsource.qo;
import com.ironsource.re;
import com.ironsource.rv;
import com.ironsource.s3;
import com.ironsource.s9;
import com.ironsource.sdk.controller.OpenUrlActivity;
import com.ironsource.sdk.controller.f;
import com.ironsource.sdk.controller.k;
import com.ironsource.sdk.controller.l;
import com.ironsource.sdk.controller.m;
import com.ironsource.sdk.controller.p;
import com.ironsource.sdk.utils.IronSourceStorageUtils;
import com.ironsource.sdk.utils.Logger;
import com.ironsource.sdk.utils.SDKUtils;
import com.ironsource.sk;
import com.ironsource.t9;
import com.ironsource.to;
import com.ironsource.u3;
import com.ironsource.u9;
import com.ironsource.ue;
import com.ironsource.uo;
import com.ironsource.v8;
import com.ironsource.v9;
import com.ironsource.va;
import com.ironsource.vo;
import com.ironsource.wa;
import com.ironsource.wg;
import com.ironsource.wh;
import com.ironsource.wk;
import com.ironsource.x8;
import com.ironsource.y8;
import com.ironsource.y9;
import com.ironsource.z2;
import com.ironsource.za;
import com.microsoft.identity.client.internal.MsalUtils;
import com.microsoft.identity.common.java.authscheme.TokenAuthenticationScheme;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes4.dex */
public class v implements com.ironsource.sdk.controller.l, qo, DownloadListener {

    /* renamed from: b0 */
    private static final String f27400b0 = "about:blank";

    /* renamed from: c0 */
    public static int f27401c0 = 0;

    /* renamed from: d0 */
    public static String f27402d0 = "is_store";

    /* renamed from: e0 */
    public static String f27403e0 = "external_url";

    /* renamed from: f0 */
    public static String f27404f0 = "secondary_web_view";

    /* renamed from: g0 */
    private static String f27405g0 = "success";

    /* renamed from: h0 */
    private static String f27406h0 = "fail";
    private String A;
    private com.ironsource.sdk.controller.d B;
    private rv C;
    private a3 D;
    private wa G;
    private com.ironsource.sdk.controller.o H;
    private com.ironsource.sdk.controller.q I;
    private com.ironsource.sdk.controller.u J;
    private com.ironsource.sdk.controller.i K;
    private com.ironsource.sdk.controller.a L;
    private com.ironsource.sdk.controller.j M;
    private s3 N;
    private y9 O;
    private nw P;
    private com.ironsource.sdk.controller.c Q;
    private v8 R;
    private JSONObject S;
    private l.a T;
    private l.b U;
    private l9 V;
    private boolean W;
    e9 Y;
    final lk Z;

    /* renamed from: a */
    private final ig f27407a;

    /* renamed from: a0 */
    private to f27408a0;

    /* renamed from: b */
    private h9 f27409b;

    /* renamed from: f */
    private String f27413f;

    /* renamed from: g */
    private String f27414g;

    /* renamed from: h */
    private final gb f27415h;

    /* renamed from: i */
    private boolean f27416i;

    /* renamed from: j */
    private p f27417j;

    /* renamed from: k */
    private boolean f27418k;

    /* renamed from: l */
    private CountDownTimer f27419l;

    /* renamed from: m */
    public CountDownTimer f27420m;

    /* renamed from: q */
    private final o f27424q;

    /* renamed from: r */
    private View f27425r;

    /* renamed from: s */
    private FrameLayout f27426s;

    /* renamed from: t */
    private WebChromeClient.CustomViewCallback f27427t;

    /* renamed from: u */
    private FrameLayout f27428u;

    /* renamed from: v */
    private u f27429v;

    /* renamed from: w */
    private String f27430w;

    /* renamed from: x */
    private v9 f27431x;

    /* renamed from: y */
    private u9 f27432y;

    /* renamed from: z */
    private t9 f27433z;

    /* renamed from: c */
    private String f27410c = v.class.getSimpleName();

    /* renamed from: d */
    private String f27411d = "IronSource";

    /* renamed from: e */
    private final String f27412e = "We're sorry, some error occurred. we will investigate it";

    /* renamed from: n */
    private int f27421n = 50;

    /* renamed from: o */
    private int f27422o = 50;

    /* renamed from: p */
    private String f27423p = b9.e.f23566b;
    private Object E = new Object();
    private boolean F = false;
    private final of X = nm.S().f();

    /* loaded from: classes4.dex */
    public class a implements Runnable {
        a() {
            v.this = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            v.this.a(1);
        }
    }

    /* loaded from: classes4.dex */
    public class b implements Runnable {

        /* renamed from: a */
        final /* synthetic */ gh f27435a;

        b(gh ghVar) {
            v.this = r1;
            this.f27435a = ghVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.ironsource.sdk.controller.c cVar = v.this.Q;
            cVar.b("controller html - failed to download - " + this.f27435a.b());
        }
    }

    /* loaded from: classes4.dex */
    public class c implements Runnable {

        /* renamed from: a */
        final /* synthetic */ Context f27437a;

        c(Context context) {
            v.this = r1;
            this.f27437a = context;
        }

        @Override // java.lang.Runnable
        public void run() {
            v.this.e(this.f27437a);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes4.dex */
    public class d implements Runnable {

        /* renamed from: a */
        final /* synthetic */ Context f27439a;

        d(Context context) {
            v.this = r1;
            this.f27439a = context;
        }

        @Override // java.lang.Runnable
        public void run() {
            v.this.f(this.f27439a);
        }
    }

    /* loaded from: classes4.dex */
    public class e implements Runnable {

        /* renamed from: a */
        final /* synthetic */ fh.e f27441a;

        /* renamed from: b */
        final /* synthetic */ String f27442b;

        e(fh.e eVar, String str) {
            v.this = r1;
            this.f27441a = eVar;
            this.f27442b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            s9 a10;
            fh.e eVar = this.f27441a;
            if ((eVar == fh.e.RewardedVideo || eVar == fh.e.Interstitial) && (a10 = v.this.a(eVar)) != null) {
                a10.a(this.f27441a, this.f27442b);
            }
        }
    }

    /* loaded from: classes4.dex */
    public class f extends v8 {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(JSONObject jSONObject, Context context) {
            super(jSONObject, context);
            v.this = r1;
        }

        @Override // com.ironsource.v8, com.ironsource.jf
        public void a() {
            if (v.this.f27416i) {
                v.this.m("none");
            }
        }

        @Override // com.ironsource.v8, com.ironsource.jf
        public void b(String str, JSONObject jSONObject) {
            if (jSONObject != null && v.this.f27416i) {
                try {
                    jSONObject.put(b9.i.f23697t, str);
                    v.this.e(jSONObject);
                } catch (JSONException e10) {
                    o9.d().a(e10);
                    IronLog.INTERNAL.error(e10.toString());
                }
            }
        }

        @Override // com.ironsource.v8, com.ironsource.jf
        public void a(String str, JSONObject jSONObject) {
            if (v.this.f27416i) {
                v.this.m(str);
            }
        }
    }

    /* loaded from: classes4.dex */
    public class g implements nw {
        g() {
            v.this = r1;
        }

        @Override // com.ironsource.nw
        public void a(String str, JSONObject jSONObject) {
            v.this.i(v.this.e(str, jSONObject.toString()));
        }
    }

    /* loaded from: classes4.dex */
    public class h implements Runnable {

        /* renamed from: a */
        final /* synthetic */ JSONObject f27446a;

        /* renamed from: b */
        final /* synthetic */ WebView f27447b;

        /* renamed from: c */
        final /* synthetic */ String f27448c;

        h(JSONObject jSONObject, WebView webView, String str) {
            v.this = r1;
            this.f27446a = jSONObject;
            this.f27447b = webView;
            this.f27448c = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            v.this.a(this.f27446a, this.f27447b);
            v.this.l(v.f27400b0);
            v.this.l(this.f27448c);
        }
    }

    /* loaded from: classes4.dex */
    public class i extends CountDownTimer {

        /* renamed from: a */
        final /* synthetic */ int f27450a;

        /* loaded from: classes4.dex */
        class a implements Runnable {
            a() {
                i.this = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                v.this.Q.b(b9.c.f23535j);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        i(long j10, long j11, int i10) {
            super(j10, j11);
            v.this = r1;
            this.f27450a = i10;
        }

        @Override // android.os.CountDownTimer
        public void onFinish() {
            Logger.i(v.this.f27410c, "Loading Controller Timer Finish");
            int i10 = this.f27450a;
            if (i10 == 3) {
                v.this.b(new a());
            } else {
                v.this.a(i10 + 1);
            }
        }

        @Override // android.os.CountDownTimer
        public void onTick(long j10) {
            String str = v.this.f27410c;
            Logger.i(str, "Loading Controller Timer Tick " + j10);
        }
    }

    /* loaded from: classes4.dex */
    public class j implements s {
        j() {
            v.this = r1;
        }

        @Override // com.ironsource.sdk.controller.v.s
        public void a(String str, fh.e eVar, va vaVar) {
            v.this.a(str, eVar, vaVar);
        }
    }

    /* loaded from: classes4.dex */
    public class k implements s {
        k() {
            v.this = r1;
        }

        @Override // com.ironsource.sdk.controller.v.s
        public void a(String str, fh.e eVar, va vaVar) {
            v.this.a(str, eVar, vaVar);
        }
    }

    /* loaded from: classes4.dex */
    class l implements s {
        l() {
            v.this = r1;
        }

        @Override // com.ironsource.sdk.controller.v.s
        public void a(String str, fh.e eVar, va vaVar) {
            v.this.a(str, eVar, vaVar);
        }
    }

    /* loaded from: classes4.dex */
    public class m implements Runnable {

        /* renamed from: a */
        final /* synthetic */ fh.e f27456a;

        /* renamed from: b */
        final /* synthetic */ va f27457b;

        /* renamed from: c */
        final /* synthetic */ String f27458c;

        m(fh.e eVar, va vaVar, String str) {
            v.this = r1;
            this.f27456a = eVar;
            this.f27457b = vaVar;
            this.f27458c = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            va vaVar;
            fh.e eVar = fh.e.RewardedVideo;
            fh.e eVar2 = this.f27456a;
            if ((eVar == eVar2 || fh.e.Interstitial == eVar2 || fh.e.Banner == eVar2) && (vaVar = this.f27457b) != null && !TextUtils.isEmpty(vaVar.h())) {
                s9 a10 = v.this.a(this.f27456a);
                String str = v.this.f27410c;
                Log.d(str, "onAdProductInitFailed (message:" + this.f27458c + ")(" + this.f27456a + ")");
                if (a10 != null) {
                    a10.a(this.f27456a, this.f27457b.h(), this.f27458c);
                }
            }
        }
    }

    /* loaded from: classes4.dex */
    public class n implements Runnable {
        n() {
            v.this = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            v.this.a(1);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes4.dex */
    public class o extends WebChromeClient {
        private o() {
            v.this = r1;
        }

        @Override // android.webkit.WebChromeClient
        public View getVideoLoadingProgressView() {
            FrameLayout frameLayout = new FrameLayout(v.this.Z.getContext());
            frameLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
            return frameLayout;
        }

        @Override // android.webkit.WebChromeClient
        public boolean onConsoleMessage(ConsoleMessage consoleMessage) {
            Logger.i("MyApplication", consoleMessage.message() + " -- From line " + consoleMessage.lineNumber() + " of " + consoleMessage.sourceId());
            return true;
        }

        @Override // android.webkit.WebChromeClient
        public boolean onCreateWindow(WebView webView, boolean z10, boolean z11, Message message) {
            WebView webView2 = new WebView(webView.getContext());
            webView2.setWebChromeClient(this);
            webView2.setWebViewClient(new q(v.this, null));
            ((WebView.WebViewTransport) message.obj).setWebView(webView2);
            message.sendToTarget();
            Logger.i("onCreateWindow", "onCreateWindow");
            return true;
        }

        @Override // android.webkit.WebChromeClient
        public void onHideCustomView() {
            Logger.i("Test", "onHideCustomView");
            if (v.this.f27425r == null) {
                return;
            }
            v.this.f27425r.setVisibility(8);
            v.this.f27426s.removeView(v.this.f27425r);
            v.this.f27425r = null;
            v.this.f27426s.setVisibility(8);
            v.this.f27427t.onCustomViewHidden();
            v.this.Z.setVisibility(0);
        }

        @Override // android.webkit.WebChromeClient
        public void onShowCustomView(View view, WebChromeClient.CustomViewCallback customViewCallback) {
            Logger.i("Test", "onShowCustomView");
            v.this.Z.setVisibility(8);
            if (v.this.f27425r != null) {
                Logger.i("Test", "mCustomView != null");
                customViewCallback.onCustomViewHidden();
                return;
            }
            Logger.i("Test", "mCustomView == null");
            v.this.f27426s.addView(view);
            v.this.f27425r = view;
            v.this.f27427t = customViewCallback;
            v.this.f27426s.setVisibility(0);
        }

        /* synthetic */ o(v vVar, f fVar) {
            this();
        }
    }

    /* loaded from: classes4.dex */
    public static class p {

        /* renamed from: a */
        fh.e f27462a;

        /* renamed from: b */
        String f27463b;

        public p(fh.e eVar, String str) {
            this.f27462a = eVar;
            this.f27463b = str;
        }

        String a() {
            return this.f27463b;
        }

        fh.e b() {
            return this.f27462a;
        }
    }

    /* loaded from: classes4.dex */
    private class q extends WebViewClient {
        private q() {
            v.this = r1;
        }

        @Override // android.webkit.WebViewClient
        public boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
            boolean didCrash;
            String str = v.this.f27410c;
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Chromium process crashed - detail.didCrash(): ");
            didCrash = renderProcessGoneDetail.didCrash();
            sb2.append(didCrash);
            Logger.e(str, sb2.toString());
            return true;
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            Context q10 = v.this.q();
            q10.startActivity(new OpenUrlActivity.e(new k.b()).a(str).b(false).a(q10));
            return true;
        }

        /* synthetic */ q(v vVar, f fVar) {
            this();
        }
    }

    /* loaded from: classes4.dex */
    public class r {

        /* loaded from: classes4.dex */
        class a implements Runnable {

            /* renamed from: a */
            final /* synthetic */ String f27466a;

            /* renamed from: b */
            final /* synthetic */ String f27467b;

            a(String str, String str2) {
                r.this = r1;
                this.f27466a = str;
                this.f27467b = str2;
            }

            @Override // java.lang.Runnable
            public void run() {
                String str = this.f27466a;
                if (str == null) {
                    str = "We're sorry, some error occurred. we will investigate it";
                }
                String str2 = v.this.f27410c;
                Log.d(str2, "onRVShowFail(message:" + this.f27466a + ")");
                v.this.f27431x.d(this.f27467b, str);
            }
        }

        /* loaded from: classes4.dex */
        class b implements Runnable {

            /* renamed from: a */
            final /* synthetic */ String f27469a;

            b(String str) {
                r.this = r1;
                this.f27469a = str;
            }

            @Override // java.lang.Runnable
            public void run() {
                Log.d(v.this.f27410c, "onInterstitialInitSuccess()");
                v.this.f27432y.a(fh.e.Interstitial, this.f27469a, (z2) null);
            }
        }

        /* loaded from: classes4.dex */
        class c implements Runnable {

            /* renamed from: a */
            final /* synthetic */ String f27471a;

            /* renamed from: b */
            final /* synthetic */ String f27472b;

            c(String str, String str2) {
                r.this = r1;
                this.f27471a = str;
                this.f27472b = str2;
            }

            @Override // java.lang.Runnable
            public void run() {
                String str = this.f27471a;
                if (str == null) {
                    str = "We're sorry, some error occurred. we will investigate it";
                }
                String str2 = v.this.f27410c;
                Log.d(str2, "onInterstitialInitFail(message:" + str + ")");
                v.this.f27432y.a(fh.e.Interstitial, this.f27472b, str);
            }
        }

        /* loaded from: classes4.dex */
        class d implements Runnable {

            /* renamed from: a */
            final /* synthetic */ s9 f27474a;

            /* renamed from: b */
            final /* synthetic */ fh.e f27475b;

            /* renamed from: c */
            final /* synthetic */ String f27476c;

            d(s9 s9Var, fh.e eVar, String str) {
                r.this = r1;
                this.f27474a = s9Var;
                this.f27475b = eVar;
                this.f27476c = str;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.f27474a.c(this.f27475b, this.f27476c);
            }
        }

        /* loaded from: classes4.dex */
        class e implements Runnable {

            /* renamed from: a */
            final /* synthetic */ String f27478a;

            /* renamed from: b */
            final /* synthetic */ JSONObject f27479b;

            e(String str, JSONObject jSONObject) {
                r.this = r1;
                this.f27478a = str;
                this.f27479b = jSONObject;
            }

            @Override // java.lang.Runnable
            public void run() {
                v.this.f27432y.a(this.f27478a, this.f27479b);
            }
        }

        /* loaded from: classes4.dex */
        class f implements Runnable {

            /* renamed from: a */
            final /* synthetic */ String f27481a;

            /* renamed from: b */
            final /* synthetic */ String f27482b;

            f(String str, String str2) {
                r.this = r1;
                this.f27481a = str;
                this.f27482b = str2;
            }

            @Override // java.lang.Runnable
            public void run() {
                String str = this.f27481a;
                if (str == null) {
                    str = "We're sorry, some error occurred. we will investigate it";
                }
                v.this.f27432y.c(this.f27482b, str);
            }
        }

        /* loaded from: classes4.dex */
        class g implements Runnable {

            /* renamed from: a */
            final /* synthetic */ String f27484a;

            g(String str) {
                r.this = r1;
                this.f27484a = str;
            }

            @Override // java.lang.Runnable
            public void run() {
                Log.d(v.this.f27410c, "onBannerInitSuccess()");
                v.this.f27433z.a(fh.e.Banner, this.f27484a, (z2) null);
            }
        }

        /* loaded from: classes4.dex */
        class h implements Runnable {

            /* renamed from: a */
            final /* synthetic */ String f27486a;

            /* renamed from: b */
            final /* synthetic */ String f27487b;

            h(String str, String str2) {
                r.this = r1;
                this.f27486a = str;
                this.f27487b = str2;
            }

            @Override // java.lang.Runnable
            public void run() {
                String str = this.f27486a;
                if (str == null) {
                    str = "We're sorry, some error occurred. we will investigate it";
                }
                String str2 = v.this.f27410c;
                Log.d(str2, "onBannerInitFail(message:" + str + ")");
                v.this.f27433z.a(fh.e.Banner, this.f27487b, str);
            }
        }

        /* loaded from: classes4.dex */
        class i implements Runnable {

            /* renamed from: a */
            final /* synthetic */ String f27489a;

            /* renamed from: b */
            final /* synthetic */ wg f27490b;

            i(String str, wg wgVar) {
                r.this = r1;
                this.f27489a = str;
                this.f27490b = wgVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                Log.d(v.this.f27410c, "onBannerLoadSuccess()");
                v.this.f27433z.a(this.f27489a, this.f27490b);
            }
        }

        /* loaded from: classes4.dex */
        class j implements Runnable {

            /* renamed from: a */
            final /* synthetic */ String f27492a;

            /* renamed from: b */
            final /* synthetic */ String f27493b;

            j(String str, String str2) {
                r.this = r1;
                this.f27492a = str;
                this.f27493b = str2;
            }

            @Override // java.lang.Runnable
            public void run() {
                Log.d(v.this.f27410c, "onLoadBannerFail()");
                String str = this.f27492a;
                if (str == null) {
                    str = "We're sorry, some error occurred. we will investigate it";
                }
                v.this.f27433z.a(this.f27493b, str);
            }
        }

        /* loaded from: classes4.dex */
        class k implements Runnable {
            k() {
                r.this = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                v.this.F();
            }
        }

        /* loaded from: classes4.dex */
        class l implements Runnable {

            /* renamed from: a */
            final /* synthetic */ String f27496a;

            l(String str) {
                r.this = r1;
                this.f27496a = str;
            }

            @Override // java.lang.Runnable
            public void run() {
                try {
                    if (new JSONObject(this.f27496a).has(f.b.f27259b)) {
                        v.this.T.a(f.a.a(this.f27496a));
                    } else {
                        v.this.U.a(pm.a(this.f27496a));
                    }
                } catch (JSONException e10) {
                    o9.d().a(e10);
                    Logger.e(v.this.f27410c, "failed to parse received message");
                    IronLog.INTERNAL.error(e10.toString());
                }
            }
        }

        /* loaded from: classes4.dex */
        class m implements Runnable {

            /* renamed from: a */
            final /* synthetic */ fh.e f27498a;

            /* renamed from: b */
            final /* synthetic */ String f27499b;

            /* renamed from: c */
            final /* synthetic */ String f27500c;

            /* renamed from: d */
            final /* synthetic */ JSONObject f27501d;

            m(fh.e eVar, String str, String str2, JSONObject jSONObject) {
                r.this = r1;
                this.f27498a = eVar;
                this.f27499b = str;
                this.f27500c = str2;
                this.f27501d = jSONObject;
            }

            @Override // java.lang.Runnable
            public void run() {
                s9 a10;
                fh.e eVar = this.f27498a;
                if ((eVar == fh.e.Interstitial || eVar == fh.e.RewardedVideo || eVar == fh.e.Banner) && (a10 = v.this.a(eVar)) != null) {
                    a10.a(this.f27498a, this.f27499b, this.f27500c, this.f27501d);
                }
            }
        }

        /* loaded from: classes4.dex */
        class n implements Runnable {

            /* renamed from: a */
            final /* synthetic */ String f27503a;

            n(String str) {
                r.this = r1;
                this.f27503a = str;
            }

            @Override // java.lang.Runnable
            public void run() {
                try {
                    String str = v.this.f27410c;
                    Logger.i(str, "omidAPI(" + this.f27503a + ")");
                    v.this.H.a(new gr(this.f27503a).toString(), new w());
                } catch (Exception e10) {
                    o9.d().a(e10);
                    IronLog.INTERNAL.error(e10.toString());
                    String str2 = v.this.f27410c;
                    Logger.i(str2, "omidAPI failed with exception " + e10.getMessage());
                }
            }
        }

        /* loaded from: classes4.dex */
        class o implements Runnable {
            o() {
                r.this = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                v.this.B();
            }
        }

        /* loaded from: classes4.dex */
        class p implements Runnable {
            p() {
                r.this = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                v.this.Z.removeJavascriptInterface(b9.f23480e);
            }
        }

        /* loaded from: classes4.dex */
        class q implements Runnable {
            q() {
                r.this = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                v.this.Z.getSettings().setMixedContentMode(0);
            }
        }

        /* renamed from: com.ironsource.sdk.controller.v$r$r */
        /* loaded from: classes4.dex */
        class RunnableC0416r implements Runnable {

            /* renamed from: a */
            final /* synthetic */ int f27508a;

            /* renamed from: b */
            final /* synthetic */ String f27509b;

            /* renamed from: c */
            final /* synthetic */ z2 f27510c;

            RunnableC0416r(int i10, String str, z2 z2Var) {
                r.this = r1;
                this.f27508a = i10;
                this.f27509b = str;
                this.f27510c = z2Var;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (this.f27508a > 0) {
                    Log.d(v.this.f27410c, "onRVInitSuccess()");
                    v.this.f27431x.a(fh.e.RewardedVideo, this.f27509b, this.f27510c);
                    return;
                }
                v.this.f27431x.c(this.f27509b);
            }
        }

        /* loaded from: classes4.dex */
        class s implements Runnable {

            /* renamed from: a */
            final /* synthetic */ String f27512a;

            s(String str) {
                r.this = r1;
                this.f27512a = str;
            }

            @Override // java.lang.Runnable
            public void run() {
                try {
                    v.this.M.a(new JSONObject(this.f27512a), new w());
                } catch (Exception e10) {
                    o9.d().a(e10);
                    IronLog.INTERNAL.error(e10.toString());
                    String str = v.this.f27410c;
                    Logger.i(str, "fileSystemAPI failed with exception " + e10.getMessage());
                }
            }
        }

        /* loaded from: classes4.dex */
        class t implements Runnable {

            /* renamed from: a */
            final /* synthetic */ String f27514a;

            /* renamed from: b */
            final /* synthetic */ String f27515b;

            /* renamed from: c */
            final /* synthetic */ int f27516c;

            t(String str, String str2, int i10) {
                r.this = r1;
                this.f27514a = str;
                this.f27515b = str2;
                this.f27516c = i10;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (this.f27514a.equalsIgnoreCase(fh.e.RewardedVideo.toString())) {
                    v.this.f27431x.a(this.f27515b, this.f27516c);
                }
            }
        }

        /* loaded from: classes4.dex */
        public class u implements Runnable {

            /* renamed from: a */
            final /* synthetic */ String f27518a;

            /* renamed from: b */
            final /* synthetic */ int f27519b;

            u(String str, int i10) {
                r.this = r1;
                this.f27518a = str;
                this.f27519b = i10;
            }

            @Override // java.lang.Runnable
            public void run() {
                v.this.f27432y.onInterstitialAdRewarded(this.f27518a, this.f27519b);
            }
        }

        /* renamed from: com.ironsource.sdk.controller.v$r$v */
        /* loaded from: classes4.dex */
        class RunnableC0417v implements Runnable {

            /* renamed from: a */
            final /* synthetic */ String f27521a;

            /* renamed from: b */
            final /* synthetic */ String f27522b;

            RunnableC0417v(String str, String str2) {
                r.this = r1;
                this.f27521a = str;
                this.f27522b = str2;
            }

            @Override // java.lang.Runnable
            public void run() {
                String str = this.f27521a;
                if (str == null) {
                    str = "We're sorry, some error occurred. we will investigate it";
                }
                String str2 = v.this.f27410c;
                Log.d(str2, "onRVInitFail(message:" + str + ")");
                v.this.f27431x.a(fh.e.RewardedVideo, this.f27522b, str);
            }
        }

        /* loaded from: classes4.dex */
        public class w implements sk {
            public w() {
                r.this = r1;
            }

            @Override // com.ironsource.sk
            public void a(boolean z10, String str, gr grVar) {
                String str2;
                if (z10) {
                    str2 = v.f27405g0;
                } else {
                    str2 = v.f27406h0;
                }
                grVar.b(str2, str);
                v.this.a(grVar.toString(), z10, (String) null, (String) null);
            }

            @Override // com.ironsource.sk
            public void a(boolean z10, String str, String str2) {
                String str3;
                gr grVar = new gr();
                if (z10) {
                    str3 = v.f27405g0;
                } else {
                    str3 = v.f27406h0;
                }
                grVar.b(str3, str);
                grVar.b("data", str2);
                v.this.a(grVar.toString(), z10, (String) null, (String) null);
            }

            @Override // com.ironsource.sk
            public void a(boolean z10, String str, JSONObject jSONObject) {
                String str2;
                try {
                    if (z10) {
                        str2 = v.f27405g0;
                    } else {
                        str2 = v.f27406h0;
                    }
                    jSONObject.put(str2, str);
                    v.this.a(jSONObject.toString(), z10, (String) null, (String) null);
                } catch (JSONException e10) {
                    o9.d().a(e10);
                    IronLog.INTERNAL.error(e10.toString());
                }
            }
        }

        public r() {
            v.this = r1;
        }

        @JavascriptInterface
        public void adClicked(String str) {
            String str2 = v.this.f27410c;
            Logger.i(str2, "adClicked(" + str + ")");
            gr grVar = new gr(str);
            String d10 = grVar.d(b9.h.f23632m);
            String fetchDemandSourceId = SDKUtils.fetchDemandSourceId(grVar);
            if (!TextUtils.isEmpty(fetchDemandSourceId)) {
                fh.e g10 = v.this.g(d10);
                s9 a10 = v.this.a(g10);
                if (g10 != null && a10 != null) {
                    v.this.b(new d(a10, g10, fetchDemandSourceId));
                }
            }
        }

        @JavascriptInterface
        public void adCredited(String str) {
            int i10;
            String str2 = v.this.f27411d;
            Log.d(str2, "adCredited(" + str + ")");
            gr grVar = new gr(str);
            String d10 = grVar.d(b9.h.f23628k);
            if (d10 != null) {
                i10 = Integer.parseInt(d10);
            } else {
                i10 = 0;
            }
            String fetchDemandSourceId = SDKUtils.fetchDemandSourceId(grVar);
            String d11 = grVar.d(b9.h.f23632m);
            if (TextUtils.isEmpty(d11)) {
                Log.d(v.this.f27411d, "adCredited | product type is missing");
            }
            if (fh.e.Interstitial.toString().equalsIgnoreCase(d11)) {
                a(fetchDemandSourceId, i10);
            } else if (v.this.q(d11)) {
                v.this.b(new t(d11, fetchDemandSourceId, i10));
            }
        }

        @JavascriptInterface
        public void adUnitsReady(String str) {
            String str2 = v.this.f27410c;
            Logger.i(str2, "adUnitsReady(" + str + ")");
            String fetchDemandSourceId = SDKUtils.fetchDemandSourceId(new gr(str));
            z2 z2Var = new z2(str);
            if (!z2Var.g()) {
                v.this.a(str, false, b9.c.f23543r, (String) null);
                return;
            }
            v.this.a(str, true, (String) null, (String) null);
            String d10 = z2Var.d();
            if (fh.e.RewardedVideo.toString().equalsIgnoreCase(d10) && v.this.q(d10)) {
                v.this.b(new RunnableC0416r(Integer.parseInt(z2Var.c()), fetchDemandSourceId, z2Var));
            }
        }

        @JavascriptInterface
        public void adViewAPI(String str) {
            try {
                String str2 = v.this.f27410c;
                Logger.i(str2, "adViewAPI(" + str + ")");
                v.this.L.a(new gr(str).toString(), new w());
            } catch (Exception e10) {
                o9.d().a(e10);
                IronLog.INTERNAL.error(e10.toString());
                String str3 = v.this.f27410c;
                Logger.i(str3, "adViewAPI failed with exception " + e10.getMessage());
            }
        }

        @JavascriptInterface
        public void androidSandboxApi(String str) {
            ig.f24794a.b(new f0(this, str));
        }

        @JavascriptInterface
        public void bannerViewAPI(String str) {
            Logger.i(v.this.f27410c, "bannerViewAPI is not supported in this native version, only adview API");
        }

        @JavascriptInterface
        public void cleanAdInstance(String str) {
            fh.e g10;
            try {
                String str2 = v.this.f27410c;
                Logger.i(str2, "cleanAdInstance(" + str + ")");
                gr grVar = new gr(str);
                String d10 = grVar.d(b9.h.f23632m);
                String fetchDemandSourceId = SDKUtils.fetchDemandSourceId(grVar);
                if (!TextUtils.isEmpty(fetchDemandSourceId) && (g10 = v.this.g(d10)) != null) {
                    v.this.G.b(g10, fetchDemandSourceId);
                }
            } catch (Exception e10) {
                o9.d().a(e10);
                v.this.a(str, false, e10.getMessage(), (String) null);
                IronLog.INTERNAL.error(e10.toString());
            }
        }

        @JavascriptInterface
        public void clearLastUpdateTimeData(String str) {
            try {
                ArrayList<String> a10 = jk.e().a();
                gr grVar = new gr(str);
                if (!a10.isEmpty()) {
                    grVar.b(b9.h.f23655x0, a10.toString());
                }
                v.this.a(grVar.toString(), true, (String) null, (String) null);
            } catch (Exception e10) {
                o9.d().a(e10);
                v.this.a(str, false, e10.getMessage(), (String) null);
                IronLog.INTERNAL.error(e10.toString());
            }
        }

        public void d(String str) {
            v.this.i(v.this.a(b9.g.f23583e, str, (String) null, (String) null));
        }

        @JavascriptInterface
        public void deleteFile(String str) {
            try {
                String str2 = v.this.f27410c;
                Logger.i(str2, "deleteFile(" + str + ")");
                gr grVar = new gr(str);
                String d10 = grVar.d("file");
                String d11 = grVar.d("path");
                if (d11 != null && !TextUtils.isEmpty(d10)) {
                    oh ohVar = new oh(IronSourceStorageUtils.buildAbsolutePathToDirInCache(v.this.A, d11), d10);
                    IronSourceStorageUtils.ensurePathSafety(ohVar, v.this.A);
                    if (!ohVar.exists()) {
                        v.this.a(str, false, b9.c.f23531f, "1");
                        return;
                    }
                    v.this.a(str, IronSourceStorageUtils.deleteFile(ohVar), (String) null, (String) null);
                    return;
                }
                v.this.a(str, false, b9.c.f23532g, "1");
            } catch (Exception e10) {
                o9.d().a(e10);
                v.this.a(str, false, e10.getMessage(), (String) null);
                IronLog.INTERNAL.error(e10.toString());
            }
        }

        @JavascriptInterface
        public void deleteFolder(String str) {
            try {
                String str2 = v.this.f27410c;
                Logger.i(str2, "deleteFolder(" + str + ")");
                String d10 = new gr(str).d("path");
                if (d10 == null) {
                    v.this.a(str, false, b9.c.f23532g, "1");
                    return;
                }
                oh ohVar = new oh(IronSourceStorageUtils.buildAbsolutePathToDirInCache(v.this.A, d10));
                IronSourceStorageUtils.ensurePathSafety(ohVar, v.this.A);
                if (!ohVar.exists()) {
                    v.this.a(str, false, b9.c.f23530e, "1");
                    return;
                }
                v.this.a(str, IronSourceStorageUtils.deleteFolder(ohVar.getPath()), (String) null, (String) null);
            } catch (Exception e10) {
                o9.d().a(e10);
                v.this.a(str, false, e10.getMessage(), (String) null);
                IronLog.INTERNAL.error(e10.toString());
            }
        }

        @JavascriptInterface
        public void deviceDataAPI(String str) {
            try {
                String str2 = v.this.f27410c;
                Logger.i(str2, "deviceDataAPI(" + str + ")");
                v.this.K.a(new gr(str).toString(), new w());
            } catch (Exception e10) {
                o9.d().a(e10);
                IronLog.INTERNAL.error(e10.toString());
                String str3 = v.this.f27410c;
                Logger.i(str3, "deviceDataAPI failed with exception " + e10.getMessage());
            }
        }

        @JavascriptInterface
        public void displayWebView(String str) {
            Intent intent;
            String str2 = v.this.f27410c;
            Logger.i(str2, "displayWebView(" + str + ")");
            v.this.a(str, true, (String) null, (String) null);
            gr grVar = new gr(str);
            boolean booleanValue = ((Boolean) grVar.b(b9.h.f23614d)).booleanValue();
            String d10 = grVar.d(b9.h.f23632m);
            boolean c10 = grVar.c(b9.h.f23648u);
            String d11 = grVar.d("adViewId");
            String fetchDemandSourceId = SDKUtils.fetchDemandSourceId(grVar);
            boolean c11 = grVar.c(b9.h.f23659z0);
            if (booleanValue) {
                v.this.F = grVar.c(b9.h.f23650v);
                boolean c12 = grVar.c(b9.h.f23656y);
                u v10 = v.this.v();
                u uVar = u.Display;
                if (v10 == uVar) {
                    String str3 = v.this.f27410c;
                    Logger.i(str3, "State: " + v.this.f27429v);
                    return;
                }
                v.this.a(uVar);
                String str4 = v.this.f27410c;
                Logger.i(str4, "State: " + v.this.f27429v);
                Context q10 = v.this.q();
                String t10 = v.this.t();
                int L = v.this.X.L(q10);
                if (c10) {
                    com.ironsource.sdk.controller.h hVar = new com.ironsource.sdk.controller.h(q10);
                    hVar.addView(v.this.f27428u);
                    hVar.a(v.this);
                    return;
                }
                if (c12) {
                    intent = new Intent(q10, InterstitialActivity.class);
                } else {
                    intent = new Intent(q10, ControllerActivity.class);
                }
                fh.e eVar = fh.e.RewardedVideo;
                if (eVar.toString().equalsIgnoreCase(d10)) {
                    if ("application".equals(t10)) {
                        t10 = SDKUtils.translateRequestedOrientation(v.this.X.N(q10));
                    }
                    intent.putExtra(b9.h.f23632m, eVar.toString());
                    v.this.D.a(eVar.ordinal());
                    v.this.D.f(fetchDemandSourceId);
                    if (v.this.q(eVar.toString())) {
                        v.this.f27431x.b(eVar, fetchDemandSourceId);
                    }
                } else {
                    fh.e eVar2 = fh.e.Interstitial;
                    if (eVar2.toString().equalsIgnoreCase(d10)) {
                        if ("application".equals(t10)) {
                            t10 = SDKUtils.translateRequestedOrientation(v.this.X.N(q10));
                        }
                        intent.putExtra(b9.h.f23632m, eVar2.toString());
                    }
                }
                if (d11 != null) {
                    intent.putExtra("adViewId", d11);
                }
                intent.putExtra(b9.h.f23659z0, c11);
                intent.setFlags(536870912);
                intent.putExtra(b9.h.f23650v, v.this.F);
                intent.putExtra(b9.h.A, t10);
                intent.putExtra(b9.h.B, L);
                v vVar = v.this;
                vVar.f27417j = new p(vVar.g(d10), fetchDemandSourceId);
                q10.startActivity(intent);
                return;
            }
            v.this.a(u.Gone);
            v.this.o();
        }

        @JavascriptInterface
        public void dsSharedSignalsAPI(String str) {
            try {
                String str2 = v.this.f27410c;
                Logger.i(str2, "dsSharedSignalsAPI(" + str + ")");
                v.this.O.a(new gr(str).toString(), new w());
            } catch (Exception e10) {
                o9.d().a(e10);
                IronLog.INTERNAL.error(e10.toString());
                String str3 = v.this.f27410c;
                Logger.i(str3, "dsSharedSignalsAPI failed with exception " + e10.getMessage());
            }
        }

        @JavascriptInterface
        public void fileSystemAPI(String str) {
            String str2 = v.this.f27410c;
            Logger.i(str2, "fileSystemAPI(" + str + ")");
            v.this.a(new s(str));
        }

        /* JADX WARN: Code restructure failed: missing block: B:24:0x005c, code lost:
            if (android.text.TextUtils.isEmpty(r0) == false) goto L6;
         */
        @android.webkit.JavascriptInterface
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void getApplicationInfo(java.lang.String r5) {
            /*
                r4 = this;
                com.ironsource.sdk.controller.v r0 = com.ironsource.sdk.controller.v.this
                java.lang.String r0 = com.ironsource.sdk.controller.v.A(r0)
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                r1.<init>()
                java.lang.String r2 = "getApplicationInfo("
                r1.append(r2)
                r1.append(r5)
                java.lang.String r2 = ")"
                r1.append(r2)
                java.lang.String r1 = r1.toString()
                com.ironsource.sdk.utils.Logger.i(r0, r1)
                com.ironsource.sdk.controller.v r0 = com.ironsource.sdk.controller.v.this
                java.lang.String r0 = com.ironsource.sdk.controller.v.a(r0, r5)
                com.ironsource.sdk.controller.v r1 = com.ironsource.sdk.controller.v.this
                java.lang.String r1 = com.ironsource.sdk.controller.v.b(r1, r5)
                com.ironsource.gr r2 = new com.ironsource.gr
                r2.<init>(r5)
                java.lang.String r5 = "productType"
                java.lang.String r5 = r2.d(r5)
                java.lang.String r2 = com.ironsource.sdk.utils.SDKUtils.fetchDemandSourceId(r2)
                com.ironsource.sdk.controller.v r3 = com.ironsource.sdk.controller.v.this
                java.lang.Object[] r5 = com.ironsource.sdk.controller.v.a(r3, r5, r2)
                r2 = 0
                r2 = r5[r2]
                java.lang.String r2 = (java.lang.String) r2
                r3 = 1
                r5 = r5[r3]
                java.lang.Boolean r5 = (java.lang.Boolean) r5
                boolean r5 = r5.booleanValue()
                if (r5 == 0) goto L58
                boolean r5 = android.text.TextUtils.isEmpty(r1)
                if (r5 != 0) goto L5f
                r0 = r1
                goto L60
            L58:
                boolean r5 = android.text.TextUtils.isEmpty(r0)
                if (r5 != 0) goto L5f
                goto L60
            L5f:
                r0 = 0
            L60:
                boolean r5 = android.text.TextUtils.isEmpty(r0)
                if (r5 != 0) goto L75
                com.ironsource.sdk.controller.v r5 = com.ironsource.sdk.controller.v.this
                java.lang.String r1 = "onGetApplicationInfoSuccess"
                java.lang.String r3 = "onGetApplicationInfoFail"
                java.lang.String r5 = com.ironsource.sdk.controller.v.a(r5, r0, r2, r1, r3)
                com.ironsource.sdk.controller.v r0 = com.ironsource.sdk.controller.v.this
                com.ironsource.sdk.controller.v.e(r0, r5)
            L75:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ironsource.sdk.controller.v.r.getApplicationInfo(java.lang.String):void");
        }

        @JavascriptInterface
        public void getCachedFilesMap(String str) {
            v vVar;
            String str2;
            String str3 = v.this.f27410c;
            Logger.i(str3, "getCachedFilesMap(" + str + ")");
            String e10 = v.this.e(str);
            if (!TextUtils.isEmpty(e10)) {
                gr grVar = new gr(str);
                if (!grVar.a("path")) {
                    vVar = v.this;
                    str2 = b9.c.f23544s;
                } else {
                    String str4 = (String) grVar.b("path");
                    if (!IronSourceStorageUtils.isPathExist(v.this.A, str4)) {
                        vVar = v.this;
                        str2 = b9.c.f23545t;
                    } else {
                        v.this.i(v.this.a(e10, IronSourceStorageUtils.getCachedFilesMap(v.this.A, str4), b9.g.f23598s, b9.g.f23597r));
                        return;
                    }
                }
                vVar.a(str, false, str2, (String) null);
            }
        }

        @JavascriptInterface
        public void getConnectivityInfo(String str) {
            String e10;
            String str2 = v.this.f27410c;
            Logger.i(str2, "getConnectivityInfo(" + str + ")");
            gr grVar = new gr(str);
            String d10 = grVar.d(v.f27405g0);
            String d11 = grVar.d(v.f27406h0);
            JSONObject jSONObject = new JSONObject();
            if (v.this.R != null) {
                jSONObject = v.this.R.a(v.this.Z.getContext());
            }
            if (jSONObject.length() > 0) {
                e10 = v.this.e(d10, jSONObject.toString());
            } else {
                e10 = v.this.e(d11, v.this.a("errMsg", b9.c.A, null, null, null, null, null, null, null, false));
            }
            v.this.i(e10);
        }

        @JavascriptInterface
        public void getControllerConfig(String str) {
            String str2 = v.this.f27410c;
            Logger.i(str2, "getControllerConfig(" + str + ")");
            String d10 = new gr(str).d(v.f27405g0);
            if (!TextUtils.isEmpty(d10)) {
                JSONObject controllerConfigAsJSONObject = SDKUtils.getControllerConfigAsJSONObject();
                c(controllerConfigAsJSONObject);
                v.this.i(v.this.e(d10, controllerConfigAsJSONObject.toString()));
            }
        }

        @JavascriptInterface
        public void getDemandSourceState(String str) {
            String d10;
            String str2 = v.this.f27410c;
            Logger.i(str2, "getMediationState(" + str + ")");
            gr grVar = new gr(str);
            String d11 = grVar.d("demandSourceName");
            String fetchDemandSourceId = SDKUtils.fetchDemandSourceId(grVar);
            String d12 = grVar.d(b9.h.f23632m);
            if (d12 != null && d11 != null) {
                try {
                    fh.e productType = SDKUtils.getProductType(d12);
                    if (productType != null) {
                        va a10 = v.this.G.a(productType, fetchDemandSourceId);
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put(b9.h.f23632m, d12);
                        jSONObject.put("demandSourceName", d11);
                        jSONObject.put("demandSourceId", fetchDemandSourceId);
                        if (a10 == null || a10.a(-1)) {
                            d10 = v.this.d(str);
                        } else {
                            d10 = v.this.e(str);
                            jSONObject.put("state", a10.j());
                        }
                        a(d10, jSONObject.toString());
                    }
                } catch (Exception e10) {
                    o9.d().a(e10);
                    v.this.a(str, false, e10.getMessage(), (String) null);
                    IronLog.INTERNAL.error(e10.toString());
                }
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:24:0x0053, code lost:
            if (android.text.TextUtils.isEmpty(r0) == false) goto L6;
         */
        @android.webkit.JavascriptInterface
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void getDeviceStatus(java.lang.String r5) {
            /*
                r4 = this;
                com.ironsource.sdk.controller.v r0 = com.ironsource.sdk.controller.v.this
                java.lang.String r0 = com.ironsource.sdk.controller.v.A(r0)
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                r1.<init>()
                java.lang.String r2 = "getDeviceStatus("
                r1.append(r2)
                r1.append(r5)
                java.lang.String r2 = ")"
                r1.append(r2)
                java.lang.String r1 = r1.toString()
                com.ironsource.sdk.utils.Logger.i(r0, r1)
                com.ironsource.sdk.controller.v r0 = com.ironsource.sdk.controller.v.this
                java.lang.String r0 = com.ironsource.sdk.controller.v.a(r0, r5)
                com.ironsource.sdk.controller.v r1 = com.ironsource.sdk.controller.v.this
                java.lang.String r5 = com.ironsource.sdk.controller.v.b(r1, r5)
                com.ironsource.sdk.controller.v r1 = com.ironsource.sdk.controller.v.this
                com.ironsource.lk r2 = r1.Z
                android.content.Context r2 = r2.getContext()
                java.lang.Object[] r1 = com.ironsource.sdk.controller.v.a(r1, r2)
                r2 = 0
                r2 = r1[r2]
                java.lang.String r2 = (java.lang.String) r2
                r3 = 1
                r1 = r1[r3]
                java.lang.Boolean r1 = (java.lang.Boolean) r1
                boolean r1 = r1.booleanValue()
                if (r1 == 0) goto L4f
                boolean r0 = android.text.TextUtils.isEmpty(r5)
                if (r0 != 0) goto L56
                r0 = r5
                goto L57
            L4f:
                boolean r5 = android.text.TextUtils.isEmpty(r0)
                if (r5 != 0) goto L56
                goto L57
            L56:
                r0 = 0
            L57:
                boolean r5 = android.text.TextUtils.isEmpty(r0)
                if (r5 != 0) goto L6c
                com.ironsource.sdk.controller.v r5 = com.ironsource.sdk.controller.v.this
                java.lang.String r1 = "onGetDeviceStatusSuccess"
                java.lang.String r3 = "onGetDeviceStatusFail"
                java.lang.String r5 = com.ironsource.sdk.controller.v.a(r5, r0, r2, r1, r3)
                com.ironsource.sdk.controller.v r0 = com.ironsource.sdk.controller.v.this
                com.ironsource.sdk.controller.v.e(r0, r5)
            L6c:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ironsource.sdk.controller.v.r.getDeviceStatus(java.lang.String):void");
        }

        @JavascriptInterface
        public void getDeviceVolume(String str) {
            String str2 = v.this.f27410c;
            Logger.i(str2, "getDeviceVolume(" + str + ")");
            try {
                Context context = v.this.Z.getContext();
                float a10 = za.b(context).a(context);
                gr grVar = new gr(str);
                grVar.b(b9.i.P, String.valueOf(a10));
                v.this.a(grVar.toString(), true, (String) null, (String) null);
            } catch (Exception e10) {
                o9.d().a(e10);
                IronLog.INTERNAL.error(e10.toString());
            }
        }

        @JavascriptInterface
        public void getInitSummery(String str) {
            String str2 = v.this.f27410c;
            Logger.i(str2, "getInitSummery(" + str + ")");
            gr grVar = new gr(str);
            grVar.a(b9.i.f23695r0, v.this.S);
            v.this.a(grVar.toString(), true, (String) null, (String) null);
        }

        @JavascriptInterface
        public void getOrientation(String str) {
            mh.a(fr.f24406z, new hh().a(cc.f23852y, str).a());
            String e10 = v.this.e(str);
            String jSONObject = SDKUtils.getOrientation(v.this.Z.getContext()).toString();
            if (!TextUtils.isEmpty(e10)) {
                v.this.i(v.this.a(e10, jSONObject, b9.g.X, b9.g.Y));
            }
        }

        @JavascriptInterface
        public void getUserData(String str) {
            String str2 = v.this.f27410c;
            Logger.i(str2, "getUserData(" + str + ")");
            gr grVar = new gr(str);
            if (grVar.a(b9.h.W)) {
                String e10 = v.this.e(str);
                String d10 = grVar.d(b9.h.W);
                v.this.i(v.this.e(e10, v.this.a(d10, jk.e().a(d10), null, null, null, null, null, null, null, false)));
                return;
            }
            v.this.a(str, false, b9.c.F, (String) null);
        }

        @JavascriptInterface
        public void iabTokenAPI(String str) {
            try {
                String str2 = v.this.f27410c;
                Logger.i(str2, "iabTokenAPI(" + str + ")");
                v.this.J.a(new gr(str).toString(), new w());
            } catch (Exception e10) {
                o9.d().a(e10);
                IronLog.INTERNAL.error(e10.toString());
                String str3 = v.this.f27410c;
                Logger.i(str3, "iabTokenAPI failed with exception " + e10.getMessage());
            }
        }

        @JavascriptInterface
        public void initController(String str) {
            String str2 = v.this.f27410c;
            Logger.i(str2, "initController(" + str + ")");
            gr grVar = new gr(str);
            CountDownTimer countDownTimer = v.this.f27420m;
            if (countDownTimer != null) {
                countDownTimer.cancel();
                v.this.f27420m = null;
            }
            if (grVar.a(b9.h.f23640q)) {
                String d10 = grVar.d(b9.h.f23640q);
                if (b9.h.f23644s.equalsIgnoreCase(d10)) {
                    v.this.f27416i = true;
                    v.this.Q.c();
                } else if (b9.h.f23642r.equalsIgnoreCase(d10)) {
                    v.this.Q.b();
                } else if ("failed".equalsIgnoreCase(d10)) {
                    String d11 = grVar.d("errMsg");
                    com.ironsource.sdk.controller.c cVar = v.this.Q;
                    cVar.b("controller js failed to initialize : " + d11);
                } else {
                    Logger.i(v.this.f27410c, "No STAGE mentioned! should not get here!");
                }
            }
        }

        @JavascriptInterface
        public void omidAPI(String str) {
            v.this.c(new n(str));
        }

        @JavascriptInterface
        public void onAdWindowsClosed(String str) {
            String str2 = v.this.f27410c;
            Logger.i(str2, "onAdWindowsClosed(" + str + ")");
            v.this.D.a();
            v.this.D.f(null);
            v.this.f27417j = null;
            gr grVar = new gr(str);
            String d10 = grVar.d(b9.h.f23632m);
            String fetchDemandSourceId = SDKUtils.fetchDemandSourceId(grVar);
            fh.e g10 = v.this.g(d10);
            String str3 = v.this.f27411d;
            Log.d(str3, "onAdClosed() with type " + g10);
            if (v.this.q(d10)) {
                v.this.a(g10, fetchDemandSourceId);
            }
        }

        @JavascriptInterface
        public void onCleanUpNonDisplayBannersSuccess(String str) {
            String str2 = v.this.f27410c;
            Logger.i(str2, "onCleanUpNonDisplayBannersSuccess() value=" + str);
        }

        @JavascriptInterface
        public void onGetApplicationInfoFail(String str) {
            String str2 = v.this.f27410c;
            Logger.i(str2, "onGetApplicationInfoFail(" + str + ")");
            v.this.a(str, true, (String) null, (String) null);
        }

        @JavascriptInterface
        public void onGetApplicationInfoSuccess(String str) {
            String str2 = v.this.f27410c;
            Logger.i(str2, "onGetApplicationInfoSuccess(" + str + ")");
            v.this.a(str, true, (String) null, (String) null);
        }

        @JavascriptInterface
        public void onGetCachedFilesMapFail(String str) {
            String str2 = v.this.f27410c;
            Logger.i(str2, "onGetCachedFilesMapFail(" + str + ")");
            v.this.a(str, true, (String) null, (String) null);
        }

        @JavascriptInterface
        public void onGetCachedFilesMapSuccess(String str) {
            String str2 = v.this.f27410c;
            Logger.i(str2, "onGetCachedFilesMapSuccess(" + str + ")");
            v.this.a(str, true, (String) null, (String) null);
        }

        @JavascriptInterface
        public void onGetDeviceStatusFail(String str) {
            String str2 = v.this.f27410c;
            Logger.i(str2, "onGetDeviceStatusFail(" + str + ")");
            v.this.a(str, true, (String) null, (String) null);
        }

        @JavascriptInterface
        public void onGetDeviceStatusSuccess(String str) {
            String str2 = v.this.f27410c;
            Logger.i(str2, "onGetDeviceStatusSuccess(" + str + ")");
            v.this.a(str, true, (String) null, (String) null);
        }

        @JavascriptInterface
        public void onInitBannerFail(String str) {
            String str2 = v.this.f27410c;
            Logger.i(str2, "onInitBannerFail(" + str + ")");
            gr grVar = new gr(str);
            String d10 = grVar.d("errMsg");
            String fetchDemandSourceId = SDKUtils.fetchDemandSourceId(grVar);
            if (!TextUtils.isEmpty(fetchDemandSourceId)) {
                wa waVar = v.this.G;
                fh.e eVar = fh.e.Banner;
                va a10 = waVar.a(eVar, fetchDemandSourceId);
                if (a10 != null) {
                    a10.b(3);
                }
                if (v.this.q(eVar.toString())) {
                    v.this.b(new h(d10, fetchDemandSourceId));
                }
                v.this.a(str, true, (String) null, (String) null);
                return;
            }
            Logger.i(v.this.f27410c, "onInitBannerFail failed with no demand source");
        }

        @JavascriptInterface
        public void onInitBannerSuccess(String str) {
            Logger.i(v.this.f27410c, "onInitBannerSuccess()");
            String fetchDemandSourceId = SDKUtils.fetchDemandSourceId(new gr(str));
            if (TextUtils.isEmpty(fetchDemandSourceId)) {
                Logger.i(v.this.f27410c, "onInitBannerSuccess failed with no demand source");
            } else if (v.this.q(fh.e.Banner.toString())) {
                v.this.b(new g(fetchDemandSourceId));
            }
        }

        @JavascriptInterface
        public void onInitInterstitialFail(String str) {
            String str2 = v.this.f27410c;
            Logger.i(str2, "onInitInterstitialFail(" + str + ")");
            gr grVar = new gr(str);
            String d10 = grVar.d("errMsg");
            String fetchDemandSourceId = SDKUtils.fetchDemandSourceId(grVar);
            if (!TextUtils.isEmpty(fetchDemandSourceId)) {
                wa waVar = v.this.G;
                fh.e eVar = fh.e.Interstitial;
                va a10 = waVar.a(eVar, fetchDemandSourceId);
                if (a10 != null) {
                    a10.b(3);
                }
                if (v.this.q(eVar.toString())) {
                    v.this.b(new c(d10, fetchDemandSourceId));
                }
                v.this.a(str, true, (String) null, (String) null);
                return;
            }
            Logger.i(v.this.f27410c, "onInitInterstitialSuccess failed with no demand source");
        }

        @JavascriptInterface
        public void onInitInterstitialSuccess(String str) {
            Logger.i(v.this.f27410c, "onInitInterstitialSuccess()");
            String fetchDemandSourceId = SDKUtils.fetchDemandSourceId(new gr(str));
            if (TextUtils.isEmpty(fetchDemandSourceId)) {
                Logger.i(v.this.f27410c, "onInitInterstitialSuccess failed with no demand source");
            } else if (v.this.q(fh.e.Interstitial.toString())) {
                v.this.b(new b(fetchDemandSourceId));
            }
        }

        @JavascriptInterface
        public void onInitRewardedVideoFail(String str) {
            String str2 = v.this.f27410c;
            Logger.i(str2, "onInitRewardedVideoFail(" + str + ")");
            gr grVar = new gr(str);
            String d10 = grVar.d("errMsg");
            String fetchDemandSourceId = SDKUtils.fetchDemandSourceId(grVar);
            wa waVar = v.this.G;
            fh.e eVar = fh.e.RewardedVideo;
            va a10 = waVar.a(eVar, fetchDemandSourceId);
            if (a10 != null) {
                a10.b(3);
            }
            if (v.this.q(eVar.toString())) {
                v.this.b(new RunnableC0417v(d10, fetchDemandSourceId));
            }
            v.this.a(str, true, (String) null, (String) null);
        }

        @JavascriptInterface
        public void onLoadBannerFail(String str) {
            Logger.i(v.this.f27410c, "onLoadBannerFail()");
            gr grVar = new gr(str);
            String d10 = grVar.d("errMsg");
            String fetchDemandSourceId = SDKUtils.fetchDemandSourceId(grVar);
            v.this.a(str, true, (String) null, (String) null);
            if (!TextUtils.isEmpty(fetchDemandSourceId) && v.this.q(fh.e.Banner.toString())) {
                v.this.b(new j(d10, fetchDemandSourceId));
            }
        }

        @JavascriptInterface
        public void onLoadBannerSuccess(String str) {
            Logger.i(v.this.f27410c, "onLoadBannerSuccess()");
            gr grVar = new gr(str);
            String fetchDemandSourceId = SDKUtils.fetchDemandSourceId(grVar);
            String d10 = grVar.d("adViewId");
            v.this.a(str, true, (String) null, (String) null);
            wh a10 = ch.a().a(d10);
            if (a10 == null) {
                t9 t9Var = v.this.f27433z;
                t9Var.a(fetchDemandSourceId, "not found view for the current adViewId= " + d10);
            } else if (a10 instanceof wg) {
                wg wgVar = (wg) a10;
                if (v.this.q(fh.e.Banner.toString())) {
                    v.this.b(new i(fetchDemandSourceId, wgVar));
                }
            }
        }

        @JavascriptInterface
        public void onLoadInterstitialFail(String str) {
            String str2 = v.this.f27410c;
            Logger.i(str2, "onLoadInterstitialFail(" + str + ")");
            gr grVar = new gr(str);
            String d10 = grVar.d("errMsg");
            String fetchDemandSourceId = SDKUtils.fetchDemandSourceId(grVar);
            v.this.a(str, true, (String) null, (String) null);
            if (TextUtils.isEmpty(fetchDemandSourceId)) {
                return;
            }
            a(fetchDemandSourceId, false);
            if (v.this.q(fh.e.Interstitial.toString())) {
                v.this.b(new f(d10, fetchDemandSourceId));
            }
        }

        @JavascriptInterface
        public void onLoadInterstitialSuccess(String str) {
            String str2 = v.this.f27410c;
            Logger.i(str2, "onLoadInterstitialSuccess(" + str + ")");
            gr grVar = new gr(str);
            String fetchDemandSourceId = SDKUtils.fetchDemandSourceId(grVar);
            JSONObject a10 = grVar.a();
            a(fetchDemandSourceId, true);
            v.this.a(str, true, (String) null, (String) null);
            if (v.this.q(fh.e.Interstitial.toString())) {
                v.this.b(new e(fetchDemandSourceId, a10));
            }
        }

        @JavascriptInterface
        public void onReceivedMessage(String str) {
            String str2 = v.this.f27410c;
            Logger.i(str2, "onReceivedMessage(" + str + ")");
            ig.f24794a.b(new l(str));
        }

        @JavascriptInterface
        public void onShowInterstitialFail(String str) {
            String str2 = v.this.f27410c;
            Logger.i(str2, "onShowInterstitialFail(" + str + ")");
            gr grVar = new gr(str);
            String d10 = grVar.d("errMsg");
            String fetchDemandSourceId = SDKUtils.fetchDemandSourceId(grVar);
            v.this.a(str, true, (String) null, (String) null);
            if (!TextUtils.isEmpty(fetchDemandSourceId)) {
                v.this.b(new d0(this, v.this.q(fh.e.Interstitial.toString()), d10, fetchDemandSourceId));
            }
        }

        @JavascriptInterface
        public void onShowInterstitialSuccess(String str) {
            String str2 = v.this.f27410c;
            Logger.i(str2, "onShowInterstitialSuccess(" + str + ")");
            v.this.a(str, true, (String) null, (String) null);
            String fetchDemandSourceId = SDKUtils.fetchDemandSourceId(new gr(str));
            if (!TextUtils.isEmpty(fetchDemandSourceId)) {
                a3 a3Var = v.this.D;
                fh.e eVar = fh.e.Interstitial;
                a3Var.a(eVar.ordinal());
                v.this.D.f(fetchDemandSourceId);
                v.this.b(new e0(this, v.this.q(eVar.toString()), fetchDemandSourceId));
                return;
            }
            Logger.i(v.this.f27410c, "onShowInterstitialSuccess called with no demand");
        }

        @JavascriptInterface
        public void onShowRewardedVideoFail(String str) {
            String str2 = v.this.f27410c;
            Logger.i(str2, "onShowRewardedVideoFail(" + str + ")");
            gr grVar = new gr(str);
            String d10 = grVar.d("errMsg");
            String fetchDemandSourceId = SDKUtils.fetchDemandSourceId(grVar);
            if (v.this.q(fh.e.RewardedVideo.toString())) {
                v.this.b(new a(d10, fetchDemandSourceId));
            }
            v.this.a(str, true, (String) null, (String) null);
        }

        @JavascriptInterface
        public void onShowRewardedVideoSuccess(String str) {
            String str2 = v.this.f27410c;
            Logger.i(str2, "onShowRewardedVideoSuccess(" + str + ")");
            v.this.a(str, true, (String) null, (String) null);
        }

        @JavascriptInterface
        public void onVideoStatusChanged(String str) {
            String str2 = v.this.f27410c;
            Log.d(str2, "onVideoStatusChanged(" + str + ")");
            gr grVar = new gr(str);
            String d10 = grVar.d(b9.h.f23632m);
            if (v.this.C != null && !TextUtils.isEmpty(d10)) {
                String d11 = grVar.d("status");
                if (b9.h.f23615d0.equalsIgnoreCase(d11)) {
                    v.this.C.onVideoStarted();
                } else if (b9.h.f23617e0.equalsIgnoreCase(d11)) {
                    v.this.C.onVideoPaused();
                } else if (b9.h.f23619f0.equalsIgnoreCase(d11)) {
                    v.this.C.onVideoResumed();
                } else if (b9.h.f23621g0.equalsIgnoreCase(d11)) {
                    v.this.C.onVideoEnded();
                } else if (!b9.h.f23623h0.equalsIgnoreCase(d11)) {
                    String str3 = v.this.f27410c;
                    Logger.i(str3, "onVideoStatusChanged: unknown status: " + d11);
                } else {
                    v.this.C.onVideoStopped();
                }
            }
        }

        @JavascriptInterface
        public void openUrl(String str) {
            Context q10;
            try {
                String str2 = v.this.f27410c;
                Logger.i(str2, "openUrl(" + str + ")");
                gr grVar = new gr(str);
                String d10 = grVar.d("url");
                String d11 = grVar.d("method");
                String d12 = grVar.d(b9.h.V);
                if (grVar.c(b9.h.L0)) {
                    q10 = v.this.Z.getContext();
                } else {
                    q10 = v.this.q();
                }
                p.c a10 = new p.a(d11, new vo(v.this.F, 805306368)).a(q10, new uo(d10, d12));
                if (a10 instanceof p.c.a) {
                    v.this.a(str, false, ((p.c.a) a10).b(), (String) null);
                } else {
                    v.this.a(str, true, (String) null, (String) null);
                }
            } catch (Exception e10) {
                v.this.a(str, false, e10.getLocalizedMessage(), (String) null);
            }
        }

        @JavascriptInterface
        public void pauseControllerWebview() {
            v.this.c(new o());
        }

        @JavascriptInterface
        public void permissionsAPI(String str) {
            try {
                String str2 = v.this.f27410c;
                Logger.i(str2, "permissionsAPI(" + str + ")");
                v.this.I.a(new gr(str).toString(), new w());
            } catch (Exception e10) {
                o9.d().a(e10);
                IronLog.INTERNAL.error(e10.toString());
                String str3 = v.this.f27410c;
                Logger.i(str3, "permissionsAPI failed with exception " + e10.getMessage());
            }
        }

        @JavascriptInterface
        public void postAdEventNotification(String str) {
            String str2;
            try {
                String str3 = v.this.f27410c;
                Logger.i(str3, "postAdEventNotification(" + str + ")");
                gr grVar = new gr(str);
                String d10 = grVar.d(b9.h.f23627j0);
                if (TextUtils.isEmpty(d10)) {
                    v.this.a(str, false, b9.c.f23548w, (String) null);
                    return;
                }
                String d11 = grVar.d(b9.h.f23629k0);
                String fetchDemandSourceId = SDKUtils.fetchDemandSourceId(grVar);
                if (!TextUtils.isEmpty(fetchDemandSourceId)) {
                    str2 = fetchDemandSourceId;
                } else {
                    str2 = d11;
                }
                JSONObject jSONObject = (JSONObject) grVar.b(b9.h.f23631l0);
                String d12 = grVar.d(b9.h.f23632m);
                fh.e g10 = v.this.g(d12);
                if (v.this.q(d12)) {
                    String e10 = v.this.e(str);
                    if (!TextUtils.isEmpty(e10)) {
                        v.this.i(v.this.a(e10, v.this.a(b9.h.f23632m, d12, b9.h.f23627j0, d10, "demandSourceName", d11, "demandSourceId", str2, null, false), b9.g.f23580c0, b9.g.f23582d0));
                    }
                    v.this.b(new m(g10, str2, d10, jSONObject));
                    return;
                }
                v.this.a(str, false, b9.c.f23547v, (String) null);
            } catch (Exception e11) {
                o9.d().a(e11);
                IronLog.INTERNAL.error(e11.toString());
            }
        }

        @JavascriptInterface
        public void removeCloseEventHandler(String str) {
            String str2 = v.this.f27410c;
            Logger.i(str2, "removeCloseEventHandler(" + str + ")");
            if (v.this.f27419l != null) {
                v.this.f27419l.cancel();
            }
            v.this.f27418k = true;
        }

        @JavascriptInterface
        public void removeMessagingInterface(String str) {
            v.this.c(new p());
        }

        @JavascriptInterface
        public void requestToDestroyBanner(String str) {
            String str2 = v.this.f27410c;
            Logger.i(str2, "onCleanUpNonDisplayBannersFail() value=" + str);
        }

        @JavascriptInterface
        public void resumeControllerWebview() {
            v.this.c(new k());
        }

        @JavascriptInterface
        public void saveFile(String str) {
            try {
                String str2 = v.this.f27410c;
                Logger.i(str2, "saveFile(" + str + ")");
                gr grVar = new gr(str);
                String d10 = grVar.d("path");
                String d11 = grVar.d("file");
                if (TextUtils.isEmpty(d11)) {
                    v.this.a(str, false, b9.c.f23532g, "1");
                    return;
                }
                oh ohVar = new oh(IronSourceStorageUtils.buildAbsolutePathToDirInCache(v.this.A, d10), SDKUtils.getFileName(d11));
                IronSourceStorageUtils.ensurePathSafety(ohVar, v.this.A);
                if (v.this.X.a(v.this.A) <= 0) {
                    v.this.a(str, false, d9.A, (String) null);
                } else if (ohVar.exists()) {
                    v.this.a(str, false, d9.f23966z, (String) null);
                } else if (!x8.h(v.this.Z.getContext())) {
                    v.this.a(str, false, d9.C, (String) null);
                } else {
                    v.this.a(str, true, (String) null, (String) null);
                    v.this.f27415h.a(ohVar, d11, grVar.a("connectionTimeout", 0), grVar.a("readTimeout", 0));
                }
            } catch (Exception e10) {
                o9.d().a(e10);
                v.this.a(str, false, e10.getMessage(), (String) null);
                IronLog.INTERNAL.error(e10.toString());
            }
        }

        @JavascriptInterface
        public void setBackButtonState(String str) {
            String str2 = v.this.f27410c;
            Logger.i(str2, "setBackButtonState(" + str + ")");
            jk.e().c(new gr(str).d("state"));
        }

        @JavascriptInterface
        public void setForceClose(String str) {
            String str2 = v.this.f27410c;
            Logger.i(str2, "setForceClose(" + str + ")");
            gr grVar = new gr(str);
            String d10 = grVar.d("width");
            String d11 = grVar.d("height");
            v.this.f27421n = Integer.parseInt(d10);
            v.this.f27422o = Integer.parseInt(d11);
            v.this.f27423p = grVar.d(b9.h.L);
        }

        @JavascriptInterface
        public void setMixedContentAlwaysAllow(String str) {
            String str2 = v.this.f27410c;
            Logger.i(str2, "setMixedContentAlwaysAllow(" + str + ")");
            v.this.c(new q());
        }

        @JavascriptInterface
        public void setOrientation(String str) {
            try {
                String str2 = v.this.f27410c;
                Logger.i(str2, "setOrientation(" + str + ")");
                String d10 = new gr(str).d(b9.h.f23634n);
                v.this.n(d10);
                if (v.this.f27408a0 != null) {
                    v.this.f27408a0.onOrientationChanged(d10, v.this.X.L(v.this.Z.getContext()));
                }
            } catch (Exception e10) {
                o9.d().a(e10);
                IronLog.INTERNAL.error(e10.toString());
            }
        }

        @JavascriptInterface
        public void setStoreSearchKeys(String str) {
            String str2 = v.this.f27410c;
            Logger.i(str2, "setStoreSearchKeys(" + str + ")");
            jk.e().e(str);
        }

        @JavascriptInterface
        public void setUserData(String str) {
            String str2 = v.this.f27410c;
            Logger.i(str2, "setUserData(" + str + ")");
            gr grVar = new gr(str);
            if (!grVar.a(b9.h.W)) {
                v.this.a(str, false, b9.c.F, (String) null);
            } else if (!grVar.a("value")) {
                v.this.a(str, false, b9.c.G, (String) null);
            } else {
                String d10 = grVar.d(b9.h.W);
                String d11 = grVar.d("value");
                jk.e().a(d10, d11);
                v.this.i(v.this.e(v.this.e(str), v.this.a(d10, d11, null, null, null, null, null, null, null, false)));
            }
        }

        @JavascriptInterface
        public void setWebviewBackgroundColor(String str) {
            String str2 = v.this.f27410c;
            Logger.i(str2, "setWebviewBackgroundColor(" + str + ")");
            v.this.p(str);
        }

        @JavascriptInterface
        public void stillAlive(String str) {
            String str2 = v.this.f27410c;
            Logger.i(str2, "stillAlive(" + str + ")");
            v.this.f27409b.a();
        }

        private void a(String str, int i10) {
            va a10;
            v vVar = v.this;
            fh.e eVar = fh.e.Interstitial;
            if (vVar.q(eVar.toString()) && (a10 = v.this.G.a(eVar, str)) != null && a10.k()) {
                v.this.b(new u(str, i10));
            }
        }

        public /* synthetic */ void b(String str) {
            try {
                s3.a a10 = v.this.N.a(v.this.Z.getContext(), u3.a(str));
                v.this.i(v.this.e(a10.f(), a10.i().toString()));
            } catch (Exception e10) {
                o9.d().a(e10);
                IronLog.INTERNAL.error(e10.toString());
            }
        }

        public void c(String str) {
            v.this.i(v.this.a(b9.g.f23581d, str, (String) null, (String) null));
        }

        private void a(String str, String str2) {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            v.this.i(v.this.e(str, str2));
        }

        private void b(JSONObject jSONObject) {
            try {
                FeaturesManager featuresManager = FeaturesManager.getInstance();
                if (featuresManager.a().isEmpty()) {
                    return;
                }
                jSONObject.put(b9.a.f23507h, new JSONArray((Collection) featuresManager.a()));
            } catch (Exception e10) {
                o9.d().a(e10);
                mh.a(fr.f24396p, new hh().a(cc.A, e10.getMessage()).a());
                Logger.d(v.this.f27410c, "getControllerConfig Error while adding supported features data from FeaturesManager");
            }
        }

        private void c(JSONObject jSONObject) {
            b(jSONObject);
            a(jSONObject, SDKUtils.getTesterParameters());
            if (v.this.W) {
                return;
            }
            a(jSONObject);
        }

        private void a(String str, boolean z10) {
            va a10 = v.this.G.a(fh.e.Interstitial, str);
            if (a10 != null) {
                a10.a(z10);
            }
        }

        private void a(JSONObject jSONObject) {
            try {
                jSONObject.put("controllerSourceData", v.this.B.f());
            } catch (Exception e10) {
                o9.d().a(e10);
                Logger.d(v.this.f27410c, "Unable to add controller source data into controllerConfig");
            }
        }

        private void a(JSONObject jSONObject, String str) {
            if (a(str)) {
                try {
                    JSONObject jSONObject2 = new JSONObject(str);
                    jSONObject.putOpt("testerABGroup", jSONObject2.get("testerABGroup"));
                    jSONObject.putOpt("testFriendlyName", jSONObject2.get("testFriendlyName"));
                } catch (JSONException e10) {
                    o9.d().a(e10);
                    Logger.d(v.this.f27410c, "getControllerConfig Error while parsing Tester AB Group parameters");
                }
            }
        }

        public /* synthetic */ void a(boolean z10, String str) {
            if (z10) {
                v.this.f27432y.b(fh.e.Interstitial, str);
                v.this.f27432y.b(str);
            }
            a(str, false);
        }

        public /* synthetic */ void a(boolean z10, String str, String str2) {
            if (z10) {
                if (str == null) {
                    str = "We're sorry, some error occurred. we will investigate it";
                }
                v.this.f27432y.b(str2, str);
            }
            a(str2, false);
        }

        boolean a(String str) {
            if (TextUtils.isEmpty(str) || str.contains("-1")) {
                return false;
            }
            try {
                JSONObject jSONObject = new JSONObject(str);
                if (jSONObject.getString("testerABGroup").isEmpty()) {
                    return false;
                }
                return !jSONObject.getString("testFriendlyName").isEmpty();
            } catch (JSONException e10) {
                o9.d().a(e10);
                IronLog.INTERNAL.error(e10.toString());
                return false;
            }
        }
    }

    /* loaded from: classes4.dex */
    public interface s {
        void a(String str, fh.e eVar, va vaVar);
    }

    /* loaded from: classes4.dex */
    public static class t {

        /* renamed from: a */
        String f27525a;

        /* renamed from: b */
        String f27526b;

        t() {
        }
    }

    /* loaded from: classes4.dex */
    public enum u {
        Display,
        Gone
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.ironsource.sdk.controller.v$v */
    /* loaded from: classes4.dex */
    public class C0418v extends WebViewClient {
        private C0418v() {
            v.this = r1;
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView webView, String str) {
            Logger.i("onPageFinished", str);
            if (str.contains("adUnit") || str.contains(com.vungle.ads.internal.e.AD_INDEX_FILE_NAME)) {
                v.this.A();
            }
            super.onPageFinished(webView, str);
        }

        @Override // android.webkit.WebViewClient
        public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
            Logger.i("onPageStarted", str);
            super.onPageStarted(webView, str, bitmap);
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedError(WebView webView, int i10, String str, String str2) {
            Logger.i("onReceivedError", str2 + TokenAuthenticationScheme.SCHEME_DELIMITER + str);
            if (str2.contains(b9.f23481f) && v.this.Q != null) {
                com.ironsource.sdk.controller.c cVar = v.this.Q;
                cVar.b("controller html - web-view receivedError on loading - " + str + " (errorCode: " + i10 + ")");
            }
            super.onReceivedError(webView, i10, str, str2);
        }

        @Override // android.webkit.WebViewClient
        public boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
            boolean didCrash;
            boolean didCrash2;
            String str;
            String str2 = v.this.f27410c;
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Chromium process crashed - detail.didCrash(): ");
            didCrash = renderProcessGoneDetail.didCrash();
            sb2.append(didCrash);
            Log.e(str2, sb2.toString());
            didCrash2 = renderProcessGoneDetail.didCrash();
            if (didCrash2) {
                str = "Render process was observed to crash";
            } else {
                str = "Render process was killed by the system";
            }
            if (v.this.Q != null) {
                v.this.Q.c(str);
            }
            v.this.w();
            return true;
        }

        @Override // android.webkit.WebViewClient
        public WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
            boolean z10;
            Logger.i("shouldInterceptRequest", str);
            try {
                z10 = new URL(str).getFile().contains(com.vungle.ads.internal.e.AD_MRAID_JS_FILE_NAME);
            } catch (MalformedURLException e10) {
                o9.d().a(e10);
                z10 = false;
            }
            if (z10) {
                String str2 = com.vungle.ads.internal.model.a.FILE_SCHEME + v.this.A + File.separator + com.vungle.ads.internal.e.AD_MRAID_JS_FILE_NAME;
                try {
                    new FileInputStream(new File(str2));
                    return new WebResourceResponse("text/javascript", "UTF-8", getClass().getResourceAsStream(str2));
                } catch (FileNotFoundException e11) {
                    o9.d().a(e11);
                }
            }
            return super.shouldInterceptRequest(webView, str);
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            Logger.i("shouldOverrideUrlLoading", str);
            try {
                if (v.this.h(str)) {
                    v.this.z();
                    return true;
                }
            } catch (Exception e10) {
                o9.d().a(e10);
                IronLog.INTERNAL.error(e10.toString());
            }
            return super.shouldOverrideUrlLoading(webView, str);
        }

        /* synthetic */ C0418v(v vVar, f fVar) {
            this();
        }
    }

    public v(Context context, wa waVar, e9 e9Var, com.ironsource.sdk.controller.c cVar, ig igVar, int i10, gb gbVar, String str, l.a aVar, l.b bVar, String str2, String str3) {
        lk lkVar = new lk(context, new wk.a());
        this.Z = lkVar;
        Logger.i(this.f27410c, "C'tor");
        this.Y = e9Var;
        this.Q = cVar;
        this.f27407a = igVar;
        this.G = waVar;
        a(context, lkVar);
        this.A = str;
        this.D = new a3();
        this.S = new JSONObject();
        this.f27415h = gbVar;
        this.T = aVar;
        this.U = bVar;
        boolean optBoolean = SDKUtils.getNetworkConfiguration().optBoolean(b9.a.f23508i, false);
        this.W = optBoolean;
        if (optBoolean) {
            this.V = new l9(new i9(SDKUtils.getControllerUrl(), this.A, SDKUtils.getNetworkConfiguration().optBoolean("useWebViewUserAgent", false), new fp(SDKUtils.getControllerUrl())), new c0(this), gbVar, new q9.a());
        } else {
            gbVar.a(this);
            this.B = new com.ironsource.sdk.controller.d(SDKUtils.getNetworkConfiguration(), this.A, SDKUtils.getControllerUrl(), gbVar);
        }
        o oVar = new o(this, null);
        this.f27424q = oVar;
        lkVar.setWebViewClient(new C0418v(this, null));
        lkVar.setWebChromeClient(oVar);
        ow.a(lkVar);
        a(lkVar);
        lkVar.setDownloadListener(this);
        this.R = c(context);
        b(context);
        b(i10);
        this.f27413f = str2;
        this.f27414g = str3;
        this.f27409b = h9.a(FeaturesManager.getInstance().getFeatureFlagHealthCheck());
    }

    private v8 c(Context context) {
        return new f(SDKUtils.getControllerConfigAsJSONObject(), context);
    }

    public String e(String str) {
        return new gr(str).d(f27405g0);
    }

    @Override // com.ironsource.sdk.controller.l
    public void destroy() {
        this.Z.destroy();
        gb gbVar = this.f27415h;
        if (gbVar != null) {
            gbVar.d();
        }
        v8 v8Var = this.R;
        if (v8Var != null) {
            v8Var.b();
        }
        CountDownTimer countDownTimer = this.f27420m;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
    }

    @Override // com.ironsource.sdk.controller.l
    public fh.c g() {
        return fh.c.Web;
    }

    @Override // android.webkit.DownloadListener
    public void onDownloadStart(String str, String str2, String str3, String str4, long j10) {
        String str5 = this.f27410c;
        Logger.i(str5, str + TokenAuthenticationScheme.SCHEME_DELIMITER + str4);
    }

    public Context q() {
        return this.Y.a();
    }

    public int r() {
        return f27401c0;
    }

    public FrameLayout s() {
        return this.f27428u;
    }

    public a3 u() {
        return this.D;
    }

    public u v() {
        return this.f27429v;
    }

    private void G() {
    }

    public String d(String str) {
        return new gr(str).d(f27406h0);
    }

    public String e(String str, String str2) {
        return new m.a(str, str2).a();
    }

    public fh.e g(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        fh.e eVar = fh.e.Interstitial;
        if (str.equalsIgnoreCase(eVar.toString())) {
            return eVar;
        }
        fh.e eVar2 = fh.e.RewardedVideo;
        if (str.equalsIgnoreCase(eVar2.toString())) {
            return eVar2;
        }
        fh.e eVar3 = fh.e.Banner;
        if (str.equalsIgnoreCase(eVar3.toString())) {
            return eVar3;
        }
        return null;
    }

    public void l(String str) {
        try {
            String str2 = this.f27410c;
            Logger.i(str2, "load(): " + str);
            this.Z.loadUrl(str);
        } catch (Throwable th2) {
            o9.d().a(th2);
            String str3 = this.f27410c;
            Logger.e(str3, "WebViewController::load: " + th2);
        }
    }

    public void o() {
        to toVar = this.f27408a0;
        if (toVar != null) {
            toVar.onCloseRequested();
        }
    }

    public void A() {
        i(f(b9.g.A));
    }

    public void B() {
        try {
            this.Z.onPause();
        } catch (Throwable th2) {
            o9.d().a(th2);
            String str = this.f27410c;
            Logger.i(str, "WebViewController: onPause() - " + th2);
        }
    }

    public void C() {
        this.C = null;
    }

    public void D() {
        this.Z.a();
        this.f27408a0 = null;
    }

    public void E() {
        this.Z.requestFocus();
    }

    public void F() {
        try {
            this.Z.onResume();
        } catch (Throwable th2) {
            o9.d().a(th2);
            String str = this.f27410c;
            Logger.i(str, "WebViewController: onResume() - " + th2);
        }
    }

    public void k(String str) {
        i(e(b9.g.f23602w, a("action", str, null, null, null, null, null, null, null, false)));
    }

    public void m(String str) {
        try {
            String d10 = y8.d(this.Z.getContext());
            String str2 = this.f27410c;
            Logger.i(str2, "device status changed, connection type " + str);
            kh.a(str);
            kh.b(d10);
            i(e(b9.g.f23603x, a(b9.i.f23697t, str, b9.i.f23698u, d10, null, null, null, null, null, false)));
        } catch (Exception e10) {
            o9.d().a(e10);
            IronLog ironLog = IronLog.INTERNAL;
            ironLog.error("Exception: " + Log.getStackTraceString(e10));
        }
    }

    public nw p() {
        if (this.P == null) {
            this.P = new g();
        }
        return this.P;
    }

    public String t() {
        return this.f27430w;
    }

    public void w() {
        if (this.f27417j == null) {
            return;
        }
        o();
        fh.e b10 = this.f27417j.b();
        String a10 = this.f27417j.a();
        if (q(b10.toString())) {
            a(b10, a10);
        }
    }

    public void x() {
        this.f27424q.onHideCustomView();
    }

    public boolean y() {
        return this.f27425r != null;
    }

    public void z() {
        i(f(b9.g.Z));
    }

    public Object c(oh ohVar) {
        this.f27415h.a(this);
        if (ohVar == null || !ohVar.exists()) {
            a(new oh(b9.f23481f), new gh(1, "Unable to download Html file"));
            return null;
        }
        a(ohVar);
        return null;
    }

    private String d(JSONObject jSONObject) {
        za b10 = za.b(this.Z.getContext());
        StringBuilder sb2 = new StringBuilder();
        String sDKVersion = SDKUtils.getSDKVersion();
        if (!TextUtils.isEmpty(sDKVersion)) {
            sb2.append(b9.i.f23692q);
            sb2.append(b9.i.f23662b);
            sb2.append(sDKVersion);
            sb2.append("&");
        }
        String e10 = b10.e();
        if (!TextUtils.isEmpty(e10)) {
            sb2.append(b9.i.f23684m);
            sb2.append(b9.i.f23662b);
            sb2.append(e10);
        }
        Uri parse = Uri.parse(SDKUtils.getControllerUrl());
        if (parse != null) {
            String str = parse.getScheme() + ":";
            String host = parse.getHost();
            int port = parse.getPort();
            if (port != -1) {
                host = host + ":" + port;
            }
            sb2.append("&");
            sb2.append(b9.i.C);
            sb2.append(b9.i.f23662b);
            sb2.append(str);
            sb2.append("&");
            sb2.append(b9.i.D);
            sb2.append(b9.i.f23662b);
            sb2.append(host);
            if (jSONObject.keys().hasNext()) {
                try {
                    String jSONObject2 = new JSONObject(jSONObject, new String[]{b9.i.Z, b9.i.f23672g}).toString();
                    if (!TextUtils.isEmpty(jSONObject2)) {
                        sb2.append("&");
                        sb2.append("controllerConfig");
                        sb2.append(b9.i.f23662b);
                        sb2.append(jSONObject2);
                    }
                } catch (JSONException e11) {
                    o9.d().a(e11);
                    IronLog.INTERNAL.error(e11.toString());
                }
            }
            sb2.append("&");
            sb2.append("debug");
            sb2.append(b9.i.f23662b);
            sb2.append(r());
        }
        return sb2.toString();
    }

    private String f(String str) {
        return new m.a(str).a();
    }

    public void i(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        c(new z(this, str));
    }

    public /* synthetic */ void j(String str) {
        this.Z.a(new m.b(str, r()).a());
    }

    private void o(String str) {
        WebSettings settings;
        int i10;
        if (str.equalsIgnoreCase("0")) {
            settings = this.Z.getSettings();
            i10 = 2;
        } else {
            settings = this.Z.getSettings();
            i10 = -1;
        }
        settings.setCacheMode(i10);
    }

    public void p(String str) {
        WebView webView;
        gr grVar = new gr(str);
        String d10 = grVar.d(b9.h.S);
        String d11 = grVar.d("adViewId");
        int parseColor = !b9.h.T.equalsIgnoreCase(d10) ? Color.parseColor(d10) : 0;
        if (d11 != null) {
            webView = ch.a().a(d11).getPresentingView();
            if (webView == null) {
                return;
            }
        } else {
            webView = this.Z;
        }
        webView.setBackgroundColor(parseColor);
    }

    public boolean q(String str) {
        boolean z10 = false;
        if (TextUtils.isEmpty(str)) {
            Logger.d(this.f27410c, "Trying to trigger a listener - no product was found");
            return false;
        }
        if (!str.equalsIgnoreCase(fh.e.Interstitial.toString()) ? !(!str.equalsIgnoreCase(fh.e.RewardedVideo.toString()) ? !str.equalsIgnoreCase(fh.e.Banner.toString()) || this.f27433z == null : this.f27431x == null) : this.f27432y != null) {
            z10 = true;
        }
        if (!z10) {
            String str2 = this.f27410c;
            Logger.d(str2, "Trying to trigger a listener - no listener was found for product " + str);
        }
        return z10;
    }

    @Override // com.ironsource.sdk.controller.l
    public void e() {
        a(this.D);
    }

    public boolean h(String str) {
        try {
            if (new is(str, jk.e().d(), FeaturesManager.getInstance().getFeatureFlagClickCheck().c()).a()) {
                kv.a(q(), str);
                return true;
            }
            return false;
        } catch (Exception e10) {
            o9.d().a(e10);
            IronLog.INTERNAL.error(e10.toString());
            return false;
        }
    }

    public void n(String str) {
        this.f27430w = str;
    }

    private String c(String str, String str2, String str3) {
        return new m.a(str, null, str2, str3).a();
    }

    public void e(Context context) {
        try {
            v8 v8Var = this.R;
            if (v8Var == null) {
                return;
            }
            v8Var.b(context);
        } catch (Throwable th2) {
            o9.d().a(th2);
            IronLog.INTERNAL.error(th2.toString());
        }
    }

    com.ironsource.sdk.controller.r b(com.ironsource.sdk.controller.s sVar) {
        return new com.ironsource.sdk.controller.r(sVar);
    }

    @Override // com.ironsource.sdk.controller.l
    public void d() {
        i(f(b9.g.f23599t));
    }

    @Override // com.ironsource.sdk.controller.l
    public void f() {
        i(f(b9.g.f23600u));
    }

    public void f(Context context) {
        try {
            v8 v8Var = this.R;
            if (v8Var == null) {
                return;
            }
            v8Var.c(context);
        } catch (Throwable th2) {
            o9.d().a(th2);
            IronLog.INTERNAL.error(th2.toString());
        }
    }

    public void d(String str, String str2) {
        if (TextUtils.isEmpty(str2)) {
            str2 = b9.c.f23551z;
        }
        i(e(b9.g.f23578a0, a("errMsg", str, "url", str2, null, null, null, null, null, false)));
    }

    public void g(String str, String str2) {
        i(e(b9.g.W, a(b9.h.f23638p, str2, b9.h.f23632m, str, null, null, null, null, null, false)));
    }

    public s9 a(fh.e eVar) {
        if (eVar == fh.e.Interstitial) {
            return this.f27432y;
        }
        if (eVar == fh.e.RewardedVideo) {
            return this.f27431x;
        }
        if (eVar == fh.e.Banner) {
            return this.f27433z;
        }
        return null;
    }

    public Object[] f(String str, String str2) {
        boolean z10;
        JSONObject jSONObject = new JSONObject();
        Map<String, String> map = null;
        if (TextUtils.isEmpty(str)) {
            z10 = true;
        } else {
            va a10 = this.G.a(g(str), str2);
            if (a10 != null) {
                map = a10.g();
                map.put("demandSourceName", a10.f());
                map.put("demandSourceId", a10.h());
            }
            try {
                jSONObject.put(b9.h.f23632m, str);
            } catch (JSONException e10) {
                o9.d().a(e10);
                IronLog.INTERNAL.error(e10.toString());
            }
            try {
                Map<String, String> initSDKParams = SDKUtils.getInitSDKParams();
                if (initSDKParams != null) {
                    jSONObject = SDKUtils.mergeJSONObjects(jSONObject, new JSONObject(initSDKParams));
                }
            } catch (Exception e11) {
                o9.d().a(e11);
                IronLog.INTERNAL.error(e11.toString());
            }
            z10 = false;
        }
        if (!TextUtils.isEmpty(this.f27414g)) {
            try {
                jSONObject.put(SDKUtils.encodeString(b9.i.f23670f), SDKUtils.encodeString(this.f27414g));
            } catch (JSONException e12) {
                o9.d().a(e12);
                IronLog.INTERNAL.error(e12.toString());
            }
        }
        if (TextUtils.isEmpty(this.f27413f)) {
            z10 = true;
        } else {
            try {
                jSONObject.put(SDKUtils.encodeString(b9.i.f23672g), SDKUtils.encodeString(this.f27413f));
            } catch (JSONException e13) {
                o9.d().a(e13);
                IronLog.INTERNAL.error(e13.toString());
            }
        }
        if (map != null && !map.isEmpty()) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                if (entry.getKey().equalsIgnoreCase("sdkWebViewCache")) {
                    o(entry.getValue());
                }
                try {
                    jSONObject.put(SDKUtils.encodeString(entry.getKey()), SDKUtils.encodeString(entry.getValue()));
                } catch (JSONException e14) {
                    o9.d().a(e14);
                    IronLog.INTERNAL.error(e14.toString());
                }
            }
        }
        return new Object[]{jSONObject.toString(), Boolean.valueOf(z10)};
    }

    void c(Runnable runnable) {
        ig igVar = this.f27407a;
        if (igVar != null) {
            igVar.d(runnable);
        }
    }

    public void e(JSONObject jSONObject) {
        String str = this.f27410c;
        Logger.i(str, "device connection info changed: " + jSONObject.toString());
        i(e(b9.g.f23604y, a(b9.i.f23675h0, jSONObject.toString(), null, null, null, null, null, null, null, false)));
    }

    private String b(String str) {
        String str2 = this.A + File.separator;
        return str.contains(str2) ? str.substring(str2.length()) : str;
    }

    public Object[] d(Context context) {
        boolean z10;
        za b10 = za.b(context);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(b9.i.f23703z, "none");
            jSONObject.put(b9.i.A, SDKUtils.translateDeviceOrientation(this.X.H(context)));
            String d10 = b10.d();
            if (d10 != null) {
                jSONObject.put(SDKUtils.encodeString(b9.i.f23680k), SDKUtils.encodeString(d10));
            }
            String c10 = b10.c();
            if (c10 != null) {
                jSONObject.put(SDKUtils.encodeString(b9.i.f23682l), SDKUtils.encodeString(c10));
                z10 = false;
            } else {
                z10 = true;
            }
            try {
                SDKUtils.loadGoogleAdvertiserInfo(context);
                String advertiserId = SDKUtils.getAdvertiserId();
                if (!TextUtils.isEmpty(advertiserId)) {
                    Logger.i(this.f27410c, "add AID");
                    jSONObject.put("deviceIds" + b9.i.f23666d + b9.i.L + b9.i.f23668e, SDKUtils.encodeString(advertiserId));
                }
                String limitAdTracking = SDKUtils.getLimitAdTracking();
                if (!TextUtils.isEmpty(limitAdTracking)) {
                    Logger.i(this.f27410c, "add LAT");
                    jSONObject.put(b9.i.M, Boolean.parseBoolean(limitAdTracking));
                }
                String e10 = b10.e();
                if (e10 != null) {
                    jSONObject.put(SDKUtils.encodeString(b9.i.f23684m), SDKUtils.encodeString(e10));
                } else {
                    z10 = true;
                }
                String f10 = b10.f();
                if (f10 != null) {
                    jSONObject.put(SDKUtils.encodeString(b9.i.f23686n), f10.replaceAll("[^0-9/.]", ""));
                } else {
                    z10 = true;
                }
                String f11 = b10.f();
                if (f11 != null) {
                    jSONObject.put(SDKUtils.encodeString(b9.i.f23688o), SDKUtils.encodeString(f11));
                }
                String valueOf = String.valueOf(b10.a());
                if (valueOf != null) {
                    jSONObject.put(SDKUtils.encodeString(b9.i.f23690p), valueOf);
                } else {
                    z10 = true;
                }
                jSONObject.put(ge.f24518g0, String.valueOf(k1.a()));
                String sDKVersion = SDKUtils.getSDKVersion();
                if (sDKVersion != null) {
                    jSONObject.put(SDKUtils.encodeString(b9.i.f23692q), SDKUtils.encodeString(sDKVersion));
                }
                if (b10.b() != null && b10.b().length() > 0) {
                    jSONObject.put(SDKUtils.encodeString(b9.i.f23694r), SDKUtils.encodeString(b10.b()));
                }
                String b11 = y8.b(context);
                if (b11.equals("none")) {
                    z10 = true;
                } else {
                    jSONObject.put(SDKUtils.encodeString(b9.i.f23697t), SDKUtils.encodeString(b11));
                }
                String d11 = y8.d(context);
                if (d11 != null) {
                    jSONObject.put(SDKUtils.encodeString(b9.i.f23698u), SDKUtils.encodeString(d11));
                } else {
                    z10 = true;
                }
                jSONObject.put(SDKUtils.encodeString(b9.i.f23699v), y8.e(context));
                jSONObject.put("uxt", IronSourceStorageUtils.isUxt());
                String language = context.getResources().getConfiguration().locale.getLanguage();
                if (!TextUtils.isEmpty(language)) {
                    jSONObject.put(SDKUtils.encodeString(b9.i.f23701x), SDKUtils.encodeString(language.toUpperCase(Locale.getDefault())));
                }
                jSONObject.put(b9.i.f23702y, SDKUtils.encodeString(String.valueOf(this.X.a(this.A))));
                String valueOf2 = String.valueOf(this.X.s());
                if (TextUtils.isEmpty(valueOf2)) {
                    z10 = true;
                } else {
                    jSONObject.put(SDKUtils.encodeString(b9.i.G) + b9.i.f23666d + SDKUtils.encodeString("width") + b9.i.f23668e, SDKUtils.encodeString(valueOf2));
                }
                jSONObject.put(SDKUtils.encodeString(b9.i.G) + b9.i.f23666d + SDKUtils.encodeString("height") + b9.i.f23668e, SDKUtils.encodeString(String.valueOf(this.X.a())));
                String g10 = c4.g(this.Z.getContext());
                if (!TextUtils.isEmpty(g10)) {
                    jSONObject.put(SDKUtils.encodeString("bundleId"), SDKUtils.encodeString(g10));
                }
                String valueOf3 = String.valueOf(this.X.h());
                if (!TextUtils.isEmpty(valueOf3)) {
                    jSONObject.put(SDKUtils.encodeString(b9.i.K), SDKUtils.encodeString(valueOf3));
                }
                String valueOf4 = String.valueOf(this.X.f());
                if (!TextUtils.isEmpty(valueOf4)) {
                    jSONObject.put(SDKUtils.encodeString(b9.i.O), SDKUtils.encodeString(valueOf4));
                }
                jSONObject.put(SDKUtils.encodeString(b9.i.P), za.b(context).a(context));
                jSONObject.put(SDKUtils.encodeString(b9.i.Y), this.X.y(context));
                jSONObject.put(SDKUtils.encodeString("mcc"), x8.b(context));
                jSONObject.put(SDKUtils.encodeString("mnc"), x8.c(context));
                jSONObject.put(SDKUtils.encodeString(b9.i.S), x8.f(context));
                jSONObject.put(SDKUtils.encodeString(b9.i.R), SDKUtils.encodeString(x8.g(context)));
                jSONObject.put(SDKUtils.encodeString(b9.i.V), c4.f(context));
                jSONObject.put(SDKUtils.encodeString(b9.i.X), c4.d(context));
                jSONObject.put(SDKUtils.encodeString(b9.i.W), SDKUtils.encodeString(c4.b(context)));
                String e11 = c4.e(context);
                if (!TextUtils.isEmpty(e11)) {
                    jSONObject.put(SDKUtils.encodeString(b9.i.f23665c0), SDKUtils.encodeString(e11));
                }
                c(jSONObject);
                jSONObject.put(SDKUtils.encodeString(b9.i.f23691p0), this.X.C(context));
            } catch (JSONException e12) {
                e = e12;
                o9.d().a(e);
                IronLog.INTERNAL.error(e.toString());
                return new Object[]{jSONObject.toString(), Boolean.valueOf(z10)};
            }
        } catch (JSONException e13) {
            e = e13;
            z10 = false;
        }
        return new Object[]{jSONObject.toString(), Boolean.valueOf(z10)};
    }

    public void c(String str) {
        if (str.equals(b9.h.f23624i)) {
            o();
        }
        i(e(b9.g.f23605z, a("action", str, null, null, null, null, null, null, null, false)));
    }

    private String b(String str, String str2) {
        return a(str, str2, "errMsg");
    }

    com.ironsource.sdk.controller.g a(com.ironsource.sdk.controller.s sVar) {
        return new com.ironsource.sdk.controller.g(new com.ironsource.sdk.controller.b(new r()), sVar);
    }

    public void c(String str, String str2) {
        try {
            i(e(b9.g.f23595p, a("file", str, "path", b(str2), null, null, null, null, null, false)));
        } catch (Exception e10) {
            o9.d().a(e10);
            b(str, str2, e10.getMessage());
        }
    }

    private void c(JSONObject jSONObject) {
        jSONObject.put(SDKUtils.encodeString("gpi"), ep.d(this.Z.getContext()));
    }

    public void b(int i10) {
        f27401c0 = i10;
    }

    private t a(fh.e eVar, va vaVar) {
        t tVar = new t();
        if (eVar == fh.e.RewardedVideo || eVar == fh.e.Interstitial || eVar == fh.e.Banner) {
            HashMap hashMap = new HashMap();
            hashMap.put(b9.i.f23672g, this.f27413f);
            if (!TextUtils.isEmpty(this.f27414g)) {
                hashMap.put(b9.i.f23670f, this.f27414g);
            }
            if (vaVar != null) {
                if (vaVar.g() != null) {
                    hashMap.putAll(vaVar.g());
                    hashMap.put(b9.h.f23657y0, String.valueOf(m0.f25233a.c(vaVar.h())));
                }
                hashMap.put("demandSourceName", vaVar.f());
                hashMap.put("demandSourceId", vaVar.h());
            }
            String flatMapToJsonAsString = SDKUtils.flatMapToJsonAsString(hashMap);
            b9.g a10 = b9.g.a(eVar);
            String a11 = a(a10.f23606a, flatMapToJsonAsString, a10.f23607b, a10.f23608c);
            tVar.f27525a = a10.f23606a;
            tVar.f27526b = a11;
        }
        return tVar;
    }

    @Override // com.ironsource.sdk.controller.l
    public void b(Context context) {
        a(new c(context));
    }

    private String a(fh.e eVar, JSONObject jSONObject) {
        HashMap hashMap = new HashMap();
        hashMap.put("sessionDepth", Integer.toString(jSONObject.optInt("sessionDepth")));
        String optString = jSONObject.optString("demandSourceName");
        String fetchDemandSourceId = SDKUtils.fetchDemandSourceId(jSONObject);
        va a10 = this.G.a(eVar, fetchDemandSourceId);
        if (a10 != null) {
            if (a10.g() != null) {
                hashMap.putAll(a10.g());
            }
            if (!TextUtils.isEmpty(optString)) {
                hashMap.put("demandSourceName", optString);
            }
            if (!TextUtils.isEmpty(fetchDemandSourceId)) {
                hashMap.put("demandSourceId", fetchDemandSourceId);
            }
        }
        String flatMapToJsonAsString = SDKUtils.flatMapToJsonAsString(hashMap);
        b9.g b10 = b9.g.b(eVar);
        return a(b10.f23606a, flatMapToJsonAsString, b10.f23607b, b10.f23608c);
    }

    @Override // com.ironsource.sdk.controller.l
    public void b(va vaVar) {
        Map<String, String> b10 = vaVar.b();
        if (b10 != null) {
            i(e(b9.g.T, SDKUtils.flatMapToJsonAsString(b10)));
        }
        this.G.b(fh.e.Interstitial, vaVar.h());
    }

    @Override // com.ironsource.sdk.controller.l
    public void b(va vaVar, Map<String, String> map, u9 u9Var) {
        a(vaVar, map);
    }

    void b(Runnable runnable) {
        ig igVar = this.f27407a;
        if (igVar != null) {
            igVar.c(runnable);
        }
    }

    private String a(String str, String str2) {
        return a(str, str2, b9.h.f23620g);
    }

    public void b(String str, String str2, String str3) {
        try {
            i(e(b9.g.f23596q, a("file", str, "path", b(str2), "errMsg", str3, null, null, null, false)));
        } catch (Exception e10) {
            o9.d().a(e10);
        }
    }

    private String a(String str, String str2, String str3) {
        if (TextUtils.isEmpty(str2)) {
            return str;
        }
        try {
            return new JSONObject(str).put(str3, str2).toString();
        } catch (JSONException e10) {
            o9.d().a(e10);
            return str;
        }
    }

    @Override // com.ironsource.sdk.controller.l
    public void b(JSONObject jSONObject) {
        i(e(b9.g.f23584e0, jSONObject != null ? jSONObject.toString() : null));
    }

    public String a(String str, String str2, String str3, String str4) {
        return new m.a(str, str2, str3, str4).a();
    }

    public String a(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, boolean z10) {
        JSONObject jSONObject = new JSONObject();
        try {
            if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
                jSONObject.put(str, SDKUtils.encodeString(str2));
            }
            if (!TextUtils.isEmpty(str3) && !TextUtils.isEmpty(str4)) {
                jSONObject.put(str3, SDKUtils.encodeString(str4));
            }
            if (!TextUtils.isEmpty(str5) && !TextUtils.isEmpty(str6)) {
                jSONObject.put(str5, SDKUtils.encodeString(str6));
            }
            if (!TextUtils.isEmpty(str7) && !TextUtils.isEmpty(str8)) {
                jSONObject.put(str7, SDKUtils.encodeString(str8));
            }
            if (!TextUtils.isEmpty(str9)) {
                jSONObject.put(str9, z10);
            }
        } catch (JSONException e10) {
            o9.d().a(e10);
            IronLog.INTERNAL.error(e10.toString());
        }
        return jSONObject.toString();
    }

    @Override // com.ironsource.sdk.controller.l
    public void a() {
        if (this.W) {
            this.V.a();
            return;
        }
        this.B.a(new hh());
        if (this.B.k()) {
            a(1);
        }
    }

    public void a(int i10) {
        if (!this.W && !this.B.m()) {
            Logger.i(this.f27410c, "load(): Mobile Controller HTML Does not exist");
            return;
        }
        JSONObject controllerConfigAsJSONObject = SDKUtils.getControllerConfigAsJSONObject();
        String d10 = d(controllerConfigAsJSONObject);
        Map<String, String> initSDKParams = SDKUtils.getInitSDKParams();
        if (initSDKParams != null && initSDKParams.containsKey("sessionid")) {
            d10 = String.format("%s&sessionid=%s", d10, initSDKParams.get("sessionid"));
        }
        String uri = (this.W ? this.V.b() : this.B.g()).toURI().toString();
        this.f27407a.d(new h(controllerConfigAsJSONObject, this.Z, uri + MsalUtils.QUERY_STRING_SYMBOL + d10));
        this.f27420m = new i(50000L, 1000L, i10).start();
    }

    @Override // com.ironsource.sdk.controller.l
    public void a(Activity activity) {
        this.Y.a(activity);
    }

    @Override // com.ironsource.sdk.controller.l
    public void a(Context context) {
        a(new d(context));
    }

    private void a(Context context, WebView webView) {
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        this.f27428u = new FrameLayout(context);
        this.f27426s = new FrameLayout(context);
        this.f27426s.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        this.f27426s.setVisibility(8);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        frameLayout.addView(webView);
        this.f27428u.addView(this.f27426s, layoutParams);
        this.f27428u.addView(frameLayout);
    }

    private void a(WebSettings webSettings) {
        webSettings.setMediaPlaybackRequiresUserGesture(false);
    }

    private void a(WebView webView) {
        com.ironsource.sdk.controller.s sVar = new com.ironsource.sdk.controller.s(com.ironsource.sdk.controller.s.a());
        webView.addJavascriptInterface(a(sVar), "Android");
        webView.addJavascriptInterface(b(sVar), b9.f23480e);
    }

    /* JADX WARN: Code restructure failed: missing block: B:72:0x004c, code lost:
        if (android.text.TextUtils.isEmpty(r1) == false) goto L16;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void a(com.ironsource.a3 r11) {
        /*
            Method dump skipped, instructions count: 335
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.sdk.controller.v.a(com.ironsource.a3):void");
    }

    void a(fh.e eVar, String str) {
        b(new e(eVar, str));
    }

    @Override // com.ironsource.qo
    public void a(oh ohVar) {
        if (this.W && this.V.a(ohVar)) {
            a(1);
        } else if (ohVar.getName().contains(b9.f23481f)) {
            this.B.a(new n());
        } else {
            c(ohVar.getName(), ohVar.getParent());
        }
    }

    @Override // com.ironsource.qo
    public void a(oh ohVar, gh ghVar) {
        if (!this.W || !this.V.a(ohVar)) {
            if (ohVar.getName().contains(b9.f23481f)) {
                this.B.a(new a(), new b(ghVar));
                return;
            } else {
                b(ohVar.getName(), ohVar.getParent(), ghVar.b());
                return;
            }
        }
        com.ironsource.sdk.controller.c cVar = this.Q;
        cVar.b("controller html - failed to download - " + ghVar.b());
    }

    public /* synthetic */ void a(re reVar) {
        try {
            this.Q.a(reVar);
        } catch (Exception e10) {
            o9.d().a(e10);
            String str = this.f27410c;
            Logger.e(str, "handleLoadAd: " + e10);
        }
    }

    public void a(rv rvVar) {
        this.C = rvVar;
    }

    public void a(s3 s3Var) {
        this.N = s3Var;
    }

    public void a(com.ironsource.sdk.controller.a aVar) {
        this.L = aVar;
        aVar.a(p());
    }

    @Override // com.ironsource.sdk.controller.l
    public void a(f.c cVar, l.a aVar) {
        i(a(cVar.e(), cVar.h(), b9.g.U, b9.g.U));
    }

    public void a(com.ironsource.sdk.controller.i iVar) {
        this.K = iVar;
    }

    public void a(com.ironsource.sdk.controller.j jVar) {
        this.M = jVar;
    }

    public void a(com.ironsource.sdk.controller.o oVar) {
        this.H = oVar;
    }

    public void a(com.ironsource.sdk.controller.q qVar) {
        this.I = qVar;
    }

    public void a(com.ironsource.sdk.controller.u uVar) {
        this.J = uVar;
    }

    public void a(u uVar) {
        this.f27429v = uVar;
    }

    public void a(to toVar) {
        this.f27408a0 = toVar;
        this.Z.a(toVar);
    }

    public /* synthetic */ void a(ue ueVar) {
        ueVar.a(new b0(this));
    }

    @Override // com.ironsource.sdk.controller.l
    public void a(va vaVar) {
        Map<String, String> b10 = vaVar.b();
        if (b10 != null) {
            i(a(b9.g.S, SDKUtils.flatMapToJsonAsString(b10), b9.g.P, b9.g.Q));
        }
        this.G.b(fh.e.Banner, vaVar.h());
    }

    private void a(va vaVar, Map<String, String> map) {
        Map<String, String> mergeHashMaps = SDKUtils.mergeHashMaps(new Map[]{map, vaVar.b()});
        if (map.containsKey("adm")) {
            this.f27409b.a(new a0(this));
        }
        this.D.d(vaVar.h(), true);
        i(a(b9.g.E, SDKUtils.flatMapToJsonAsString(mergeHashMaps), b9.g.F, b9.g.G));
    }

    @Override // com.ironsource.sdk.controller.l
    public void a(va vaVar, Map<String, String> map, t9 t9Var) {
        Map<String, String> mergeHashMaps = SDKUtils.mergeHashMaps(new Map[]{map, vaVar.b()});
        if (map != null) {
            i(a(b9.g.N, SDKUtils.flatMapToJsonAsString(mergeHashMaps), b9.g.O, b9.g.R));
        }
    }

    @Override // com.ironsource.sdk.controller.l
    public void a(va vaVar, Map<String, String> map, u9 u9Var) {
        i(a(fh.e.Interstitial, new JSONObject(SDKUtils.mergeHashMaps(new Map[]{map, vaVar.b()}))));
    }

    public void a(y9 y9Var) {
        this.O = y9Var;
    }

    void a(Runnable runnable) {
        ig igVar = this.f27407a;
        if (igVar != null) {
            igVar.b(runnable);
        }
    }

    public void a(String str, fh.e eVar, va vaVar) {
        if (q(eVar.toString())) {
            b(new m(eVar, vaVar, str));
        }
    }

    private void a(String str, fh.e eVar, va vaVar, s sVar) {
        if (TextUtils.isEmpty(str)) {
            sVar.a("Application key are missing", eVar, vaVar);
        } else {
            i(a(eVar, vaVar).f27526b);
        }
    }

    @Override // com.ironsource.sdk.controller.l
    public void a(String str, u9 u9Var) {
        HashMap hashMap = new HashMap();
        hashMap.put("demandSourceName", str);
        String flatMapToJsonAsString = SDKUtils.flatMapToJsonAsString(hashMap);
        this.D.d(str, true);
        i(a(b9.g.E, flatMapToJsonAsString, b9.g.F, b9.g.G));
    }

    @Override // com.ironsource.sdk.controller.l
    public void a(String str, String str2, va vaVar, t9 t9Var) {
        this.f27413f = str;
        this.f27414g = str2;
        this.f27433z = t9Var;
        a(str, fh.e.Banner, vaVar, new l());
    }

    @Override // com.ironsource.sdk.controller.l
    public void a(String str, String str2, va vaVar, u9 u9Var) {
        this.f27413f = str;
        this.f27414g = str2;
        this.f27432y = u9Var;
        this.D.g(str);
        this.D.h(this.f27414g);
        a(this.f27413f, fh.e.Interstitial, vaVar, new k());
    }

    @Override // com.ironsource.sdk.controller.l
    public void a(String str, String str2, va vaVar, v9 v9Var) {
        this.f27413f = str;
        this.f27414g = str2;
        this.f27431x = v9Var;
        this.D.i(str);
        this.D.j(str2);
        a(str, fh.e.RewardedVideo, vaVar, new j());
    }

    public void a(String str, boolean z10, String str2, String str3) {
        String d10 = new gr(str).d(z10 ? f27405g0 : f27406h0);
        if (TextUtils.isEmpty(d10)) {
            return;
        }
        i(e(d10, a(b(str, str2), str3)));
    }

    @Override // com.ironsource.sdk.controller.l
    public void a(JSONObject jSONObject) {
        if (jSONObject != null) {
            this.S = jSONObject;
        }
    }

    public void a(JSONObject jSONObject, WebView webView) {
        boolean optBoolean = jSONObject.optBoolean("inspectWebview");
        if (optBoolean) {
            WebView.setWebContentsDebuggingEnabled(optBoolean);
        }
    }

    @Override // com.ironsource.sdk.controller.l
    public void a(JSONObject jSONObject, t9 t9Var) {
        i(a(b9.g.N, jSONObject.toString(), b9.g.O, b9.g.R));
    }

    @Override // com.ironsource.sdk.controller.l
    public void a(JSONObject jSONObject, u9 u9Var) {
        i(a(fh.e.Interstitial, jSONObject));
    }

    @Override // com.ironsource.sdk.controller.l
    public void a(JSONObject jSONObject, v9 v9Var) {
        i(a(fh.e.RewardedVideo, jSONObject));
    }

    public void a(boolean z10, String str) {
        i(e(b9.g.V, a(b9.h.K, str, null, null, null, null, null, null, b9.h.f23636o, z10)));
    }

    @Override // com.ironsource.sdk.controller.l
    public boolean a(String str) {
        va a10 = this.G.a(fh.e.Interstitial, str);
        return a10 != null && a10.d();
    }
}
