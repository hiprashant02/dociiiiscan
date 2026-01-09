package com.cv.docscanner.activity;

import android.app.Activity;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.Toast;
import com.cv.docscanner.R;
import com.cv.lufick.common.helper.q3;
import com.google.android.material.snackbar.Snackbar;
import r4.w;
/* loaded from: classes.dex */
public class HelpOrFAQWebViewActivity extends com.cv.lufick.common.activity.b {

    /* renamed from: a */
    Activity f11170a;

    /* renamed from: b */
    WebView f11171b;

    /* renamed from: c */
    Snackbar f11172c;

    /* renamed from: d */
    String f11173d;

    /* loaded from: classes.dex */
    public static class b extends WebViewClient {
        private b() {
        }

        @Override // android.webkit.WebViewClient
        public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
            super.onPageStarted(webView, str, bitmap);
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
            return super.shouldOverrideUrlLoading(webView, webResourceRequest);
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            return (str.contains("https://cvinfotech.zendesk.com/hc/en-us/articles") || str.contains("https://cvinfotech.zendesk.com/hc/en-us/requests") || str.contains("https://cvinfotech.zendesk.com/hc/en-us/signin") || str.contains("https://cvinfotech.zendesk.com/auth") || str.contains("https://cvinfotech.zendesk.com/hc/en-us/related")) ? false : true;
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView webView, String str) {
        }
    }

    private void N() {
        if (FAQActivity.X(this.f11170a)) {
            Q();
            return;
        }
        Snackbar snackbar = this.f11172c;
        if (snackbar != null && snackbar.L()) {
            this.f11172c.y();
        }
        R();
    }

    private void O() {
        this.f11170a = this;
        this.f11171b = (WebView) findViewById(R.id.web_view);
    }

    public /* synthetic */ void P(View view) {
        N();
    }

    private void Q() {
        this.f11171b.getSettings().setJavaScriptEnabled(true);
        this.f11171b.loadUrl(this.f11173d);
        this.f11171b.setWebViewClient(new b());
    }

    private void R() {
        Snackbar r02 = Snackbar.o0(this.f11171b, q3.e(R.string.no_internet_connection), -2).r0(q3.e(R.string.retry), new w(this));
        this.f11172c = r02;
        r02.Y();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        finish();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.cv.lufick.common.activity.b, com.lufick.globalappsmodule.theme.a, androidx.fragment.app.j, androidx.activity.ComponentActivity, androidx.core.app.h, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_web_view);
        String stringExtra = getIntent().getStringExtra("WEB_VIEW_ACTIVITY_URL");
        this.f11173d = stringExtra;
        if (TextUtils.isEmpty(stringExtra)) {
            Toast.makeText(this.f11170a, q3.e(R.string.url_not_found), 0).show();
            finish();
            return;
        }
        O();
        N();
    }
}
