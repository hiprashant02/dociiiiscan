package com.ironsource.sdk.controller;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import com.ironsource.b9;
import com.ironsource.is;
import com.ironsource.jk;
import com.ironsource.kv;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.o8;
import com.ironsource.o9;
import com.ironsource.sdk.utils.Logger;
import com.ironsource.sdk.utils.SDKUtils;
import com.ironsource.wj;
/* loaded from: classes4.dex */
public class OpenUrlActivity extends Activity {

    /* renamed from: j  reason: collision with root package name */
    private static final String f27107j = "OpenUrlActivity";

    /* renamed from: k  reason: collision with root package name */
    private static final int f27108k = SDKUtils.generateViewId();

    /* renamed from: l  reason: collision with root package name */
    private static final int f27109l = SDKUtils.generateViewId();

    /* renamed from: b  reason: collision with root package name */
    private v f27111b;

    /* renamed from: c  reason: collision with root package name */
    private ProgressBar f27112c;

    /* renamed from: d  reason: collision with root package name */
    boolean f27113d;

    /* renamed from: e  reason: collision with root package name */
    private RelativeLayout f27114e;

    /* renamed from: f  reason: collision with root package name */
    private String f27115f;

    /* renamed from: a  reason: collision with root package name */
    private WebView f27110a = null;

    /* renamed from: g  reason: collision with root package name */
    private final Handler f27116g = new Handler(Looper.getMainLooper());

    /* renamed from: h  reason: collision with root package name */
    private boolean f27117h = false;

    /* renamed from: i  reason: collision with root package name */
    private final Runnable f27118i = new b();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes4.dex */
    public class a implements View.OnSystemUiVisibilityChangeListener {
        a() {
        }

        @Override // android.view.View.OnSystemUiVisibilityChangeListener
        public void onSystemUiVisibilityChange(int i10) {
            if ((i10 & 4098) == 0) {
                OpenUrlActivity.this.f27116g.removeCallbacks(OpenUrlActivity.this.f27118i);
                OpenUrlActivity.this.f27116g.postDelayed(OpenUrlActivity.this.f27118i, 500L);
            }
        }
    }

    /* loaded from: classes4.dex */
    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            OpenUrlActivity.this.getWindow().getDecorView().setSystemUiVisibility(SDKUtils.getActivityUIFlags(OpenUrlActivity.this.f27117h));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes4.dex */
    public class c extends WebViewClient {
        private c() {
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView webView, String str) {
            super.onPageFinished(webView, str);
            OpenUrlActivity.this.f27112c.setVisibility(4);
        }

        @Override // android.webkit.WebViewClient
        public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
            super.onPageStarted(webView, str, bitmap);
            OpenUrlActivity.this.f27112c.setVisibility(0);
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedError(WebView webView, int i10, String str, String str2) {
            super.onReceivedError(webView, i10, str, str2);
            try {
                o8 featureFlagCatchUrlError = FeaturesManager.getInstance().getFeatureFlagCatchUrlError();
                if (featureFlagCatchUrlError.c()) {
                    if (featureFlagCatchUrlError.e() && OpenUrlActivity.this.f27111b != null) {
                        OpenUrlActivity.this.f27111b.d(str, str2);
                    }
                    if (featureFlagCatchUrlError.d()) {
                        OpenUrlActivity.this.finish();
                    }
                }
            } catch (Throwable th2) {
                o9.d().a(th2);
            }
        }

        @Override // android.webkit.WebViewClient
        public boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
            boolean didCrash;
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Chromium process crashed - detail.didCrash():");
            didCrash = renderProcessGoneDetail.didCrash();
            sb2.append(didCrash);
            Logger.e(OpenUrlActivity.f27107j, sb2.toString());
            OpenUrlActivity.this.finish();
            return true;
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            String str2;
            if (new is(str, jk.e().d(), FeaturesManager.getInstance().getFeatureFlagClickCheck().c()).a()) {
                try {
                    kv.a(OpenUrlActivity.this, str);
                    OpenUrlActivity.this.f27111b.z();
                } catch (Exception e10) {
                    o9.d().a(e10);
                    StringBuilder sb2 = new StringBuilder();
                    if (e10 instanceof ActivityNotFoundException) {
                        str2 = b9.c.f23549x;
                    } else {
                        str2 = b9.c.f23550y;
                    }
                    sb2.append(str2);
                    if (OpenUrlActivity.this.f27111b != null) {
                        OpenUrlActivity.this.f27111b.d(sb2.toString(), str);
                    }
                }
                OpenUrlActivity.this.finish();
                return true;
            }
            return super.shouldOverrideUrlLoading(webView, str);
        }

        /* synthetic */ c(OpenUrlActivity openUrlActivity, a aVar) {
            this();
        }
    }

    /* loaded from: classes4.dex */
    static class d {

        /* renamed from: a  reason: collision with root package name */
        static final String f27122a = "is_store";

        /* renamed from: b  reason: collision with root package name */
        static final String f27123b = "external_url";

        /* renamed from: c  reason: collision with root package name */
        static final String f27124c = "secondary_web_view";

        /* renamed from: d  reason: collision with root package name */
        static final String f27125d = "immersive";

        /* renamed from: e  reason: collision with root package name */
        static final String f27126e = "no activity to handle url";

        /* renamed from: f  reason: collision with root package name */
        static final String f27127f = "activity failed to open with unspecified reason";

        private d() {
        }
    }

    /* loaded from: classes4.dex */
    public static class e {

        /* renamed from: a  reason: collision with root package name */
        private final com.ironsource.h f27128a;

        /* renamed from: b  reason: collision with root package name */
        private int f27129b;

        /* renamed from: c  reason: collision with root package name */
        private String f27130c;

        /* renamed from: d  reason: collision with root package name */
        private boolean f27131d = false;

        /* renamed from: e  reason: collision with root package name */
        private boolean f27132e = false;

        /* renamed from: f  reason: collision with root package name */
        private boolean f27133f = false;

        public e(com.ironsource.h hVar) {
            this.f27128a = hVar;
        }

        public Intent a(Context context) {
            Intent a10 = this.f27128a.a(context);
            a10.putExtra("external_url", this.f27130c);
            a10.putExtra("secondary_web_view", this.f27131d);
            a10.putExtra("is_store", this.f27132e);
            a10.putExtra(b9.h.f23650v, this.f27133f);
            if (!(context instanceof Activity)) {
                a10.setFlags(this.f27129b);
            }
            return a10;
        }

        public e b(boolean z10) {
            this.f27131d = z10;
            return this;
        }

        public e c(boolean z10) {
            this.f27132e = z10;
            return this;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public e a(int i10) {
            this.f27129b = i10;
            return this;
        }

        public e a(String str) {
            this.f27130c = str;
            return this;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public e a(boolean z10) {
            this.f27133f = z10;
            return this;
        }
    }

    private void e() {
        requestWindowFeature(1);
    }

    private void f() {
        getWindow().setFlags(1024, 1024);
    }

    private void g() {
        ViewGroup viewGroup;
        v vVar = this.f27111b;
        if (vVar != null) {
            vVar.a(false, b9.h.Y);
            if (this.f27114e != null && (viewGroup = (ViewGroup) this.f27110a.getParent()) != null) {
                if (viewGroup.findViewById(f27108k) != null) {
                    viewGroup.removeView(this.f27110a);
                }
                if (viewGroup.findViewById(f27109l) != null) {
                    viewGroup.removeView(this.f27112c);
                }
            }
        }
    }

    @Override // android.app.Activity
    public void finish() {
        v vVar;
        if (this.f27113d && (vVar = this.f27111b) != null) {
            vVar.c(b9.h.f23626j);
        }
        super.finish();
    }

    public void loadUrl(String str) {
        this.f27110a.stopLoading();
        this.f27110a.clearHistory();
        try {
            this.f27110a.loadUrl(str);
        } catch (Throwable th2) {
            o9.d().a(th2);
            Logger.e(f27107j, "OpenUrlActivity:: loadUrl: " + th2.toString());
        }
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        if (this.f27110a.canGoBack()) {
            this.f27110a.goBack();
        } else {
            super.onBackPressed();
        }
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Logger.i(f27107j, "onCreate()");
        try {
            this.f27111b = (v) wj.b((Context) this).a().j();
            e();
            f();
            Bundle extras = getIntent().getExtras();
            this.f27115f = extras.getString("external_url");
            this.f27113d = extras.getBoolean("secondary_web_view");
            boolean booleanExtra = getIntent().getBooleanExtra(b9.h.f23650v, false);
            this.f27117h = booleanExtra;
            if (booleanExtra) {
                getWindow().getDecorView().setOnSystemUiVisibilityChangeListener(new a());
                runOnUiThread(this.f27118i);
            }
            RelativeLayout relativeLayout = new RelativeLayout(this);
            this.f27114e = relativeLayout;
            setContentView(relativeLayout, new ViewGroup.LayoutParams(-1, -1));
        } catch (Exception e10) {
            o9.d().a(e10);
            IronLog.INTERNAL.error(e10.toString());
            finish();
        }
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        c();
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i10, KeyEvent keyEvent) {
        if (this.f27117h && (i10 == 25 || i10 == 24)) {
            this.f27116g.postDelayed(this.f27118i, 500L);
        }
        return super.onKeyDown(i10, keyEvent);
    }

    @Override // android.app.Activity
    protected void onPause() {
        super.onPause();
        g();
    }

    @Override // android.app.Activity
    protected void onResume() {
        super.onResume();
        b();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z10) {
        super.onWindowFocusChanged(z10);
        if (this.f27117h && z10) {
            runOnUiThread(this.f27118i);
        }
    }

    private void a() {
        if (this.f27112c == null) {
            ProgressBar progressBar = new ProgressBar(new ContextThemeWrapper(this, 16973939));
            this.f27112c = progressBar;
            progressBar.setId(f27109l);
        }
        if (findViewById(f27109l) == null) {
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams.addRule(13);
            this.f27112c.setLayoutParams(layoutParams);
            this.f27112c.setVisibility(4);
            this.f27114e.addView(this.f27112c);
        }
    }

    private void b() {
        if (this.f27110a == null) {
            WebView webView = new WebView(getApplicationContext());
            this.f27110a = webView;
            webView.setId(f27108k);
            this.f27110a.getSettings().setJavaScriptEnabled(true);
            this.f27110a.setWebViewClient(new c(this, null));
            loadUrl(this.f27115f);
        }
        if (findViewById(f27108k) == null) {
            this.f27114e.addView(this.f27110a, new RelativeLayout.LayoutParams(-1, -1));
        }
        a();
        v vVar = this.f27111b;
        if (vVar != null) {
            vVar.a(true, b9.h.Y);
        }
    }

    private void c() {
        WebView webView = this.f27110a;
        if (webView != null) {
            webView.destroy();
        }
    }

    private void d() {
        getWindow().addFlags(16);
    }
}
