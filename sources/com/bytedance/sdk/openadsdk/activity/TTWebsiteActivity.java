package com.bytedance.sdk.openadsdk.activity;

import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.bytedance.sdk.component.QM.LbE;
import com.bytedance.sdk.component.utils.AC;
import com.bytedance.sdk.component.utils.vv;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.bytedance.sdk.openadsdk.common.FtF;
import com.bytedance.sdk.openadsdk.core.QlQ.ISU;
import com.bytedance.sdk.openadsdk.core.QlQ.jC;
import com.bytedance.sdk.openadsdk.core.fzd;
import com.bytedance.sdk.openadsdk.core.qi;
import com.bytedance.sdk.openadsdk.utils.QM;
import com.bytedance.sdk.openadsdk.utils.uV;
import com.microsoft.identity.client.internal.MsalUtils;
import java.net.URLEncoder;
import java.util.HashMap;
/* loaded from: classes.dex */
public class TTWebsiteActivity extends TTBaseActivity {
    private String Ry = null;
    private FtF tU;
    private WebView zJ;

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        com.bytedance.sdk.openadsdk.core.FtF.tU(getApplicationContext());
        if (!fzd.QlQ()) {
            finish();
            return;
        }
        final String stringExtra = getIntent().getStringExtra("_extra_meta");
        String stringExtra2 = getIntent().getStringExtra("_extra_glo_d");
        com.bytedance.sdk.openadsdk.core.QlQ.QlQ qlQ = new com.bytedance.sdk.openadsdk.core.QlQ.QlQ(this);
        if (Build.VERSION.SDK_INT >= 35) {
            qlQ.setFitsSystemWindows(true);
        }
        qlQ.setBackgroundColor(-1);
        qlQ.setId(520093726);
        qlQ.setOrientation(1);
        qlQ.setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
        try {
            setContentView(qlQ);
            int zJ = uV.zJ(this, 5.0f);
            int zJ2 = uV.zJ(this, 8.0f);
            int zJ3 = uV.zJ(this, 10.0f);
            int zJ4 = uV.zJ(this, 12.0f);
            int zJ5 = uV.zJ(this, 14.0f);
            int zJ6 = uV.zJ(this, 20.0f);
            int zJ7 = uV.zJ(this, 24.0f);
            int zJ8 = uV.zJ(this, 40.0f);
            int zJ9 = uV.zJ(this, 44.0f);
            int zJ10 = uV.zJ(this, 191.0f);
            ISU isu = new ISU(this);
            isu.setGravity(15);
            isu.setLayoutParams(new LinearLayout.LayoutParams(-1, zJ9));
            com.bytedance.sdk.openadsdk.core.QlQ.LbE lbE = new com.bytedance.sdk.openadsdk.core.QlQ.LbE(this);
            lbE.setId(520093720);
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(zJ8, zJ9);
            layoutParams.setMarginStart(zJ2);
            lbE.setLayoutParams(layoutParams);
            lbE.setClickable(true);
            lbE.setFocusable(true);
            lbE.setPadding(zJ5, zJ4, zJ5, zJ4);
            lbE.setImageDrawable(vv.zJ(this, "tt_ad_arrow_backward"));
            final com.bytedance.sdk.openadsdk.core.QlQ.LbE lbE2 = new com.bytedance.sdk.openadsdk.core.QlQ.LbE(this);
            lbE2.setId(520093716);
            RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(zJ8, zJ9);
            layoutParams2.addRule(17, 520093720);
            lbE2.setLayoutParams(layoutParams2);
            lbE2.setClickable(true);
            lbE2.setFocusable(true);
            lbE2.setPadding(zJ4, zJ5, zJ4, zJ5);
            lbE2.setImageDrawable(vv.zJ(this, "tt_ad_xmark"));
            jC jCVar = new jC(this);
            jCVar.setId(com.bytedance.sdk.openadsdk.utils.fzd.Cps);
            RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(zJ10, zJ7);
            layoutParams3.setMarginStart(zJ);
            layoutParams3.addRule(15);
            layoutParams3.addRule(16, 520093741);
            layoutParams3.addRule(17, 520093716);
            jCVar.setLayoutParams(layoutParams3);
            jCVar.setEllipsize(TextUtils.TruncateAt.MARQUEE);
            jCVar.setGravity(17);
            jCVar.setSingleLine(true);
            jCVar.setTextColor(Color.parseColor("#222222"));
            jCVar.setTextSize(17.0f);
            com.bytedance.sdk.openadsdk.core.QlQ.LbE lbE3 = new com.bytedance.sdk.openadsdk.core.QlQ.LbE(this);
            lbE3.setId(520093741);
            RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(zJ8, zJ9);
            layoutParams4.addRule(16, 520093742);
            lbE3.setLayoutParams(layoutParams4);
            lbE3.setPadding(zJ3, zJ4, zJ3, zJ4);
            lbE3.setImageDrawable(vv.zJ(this, "tt_ad_link"));
            com.bytedance.sdk.openadsdk.core.QlQ.LbE lbE4 = new com.bytedance.sdk.openadsdk.core.QlQ.LbE(this);
            lbE4.setId(520093742);
            RelativeLayout.LayoutParams layoutParams5 = new RelativeLayout.LayoutParams(zJ8, zJ9);
            layoutParams5.addRule(21);
            layoutParams5.setMarginEnd(zJ2);
            lbE4.setLayoutParams(layoutParams5);
            lbE4.setPadding(zJ4, zJ6, zJ4, zJ6);
            lbE4.setImageDrawable(vv.zJ(this, "tt_ad_threedots"));
            final com.bytedance.sdk.openadsdk.core.QlQ.KN kn2 = new com.bytedance.sdk.openadsdk.core.QlQ.KN(this, null, 16973855);
            kn2.setId(520093743);
            RelativeLayout.LayoutParams layoutParams6 = new RelativeLayout.LayoutParams(-1, uV.zJ(this, 2.0f));
            layoutParams6.addRule(12);
            kn2.setLayoutParams(layoutParams6);
            kn2.setProgress(1);
            kn2.setProgressDrawable(QM.Ry(this, "tt_privacy_progress_style"));
            View view = new View(this);
            RelativeLayout.LayoutParams layoutParams7 = new RelativeLayout.LayoutParams(-1, uV.zJ(this, 1.0f));
            layoutParams7.addRule(12);
            view.setLayoutParams(layoutParams7);
            isu.addView(lbE);
            isu.addView(lbE2);
            isu.addView(jCVar);
            isu.addView(lbE3);
            isu.addView(lbE4);
            isu.addView(kn2);
            isu.addView(view);
            qlQ.addView(isu);
            try {
                WebView webView = new WebView(getApplicationContext());
                this.zJ = webView;
                webView.setBackgroundColor(-1);
                qlQ.addView(this.zJ, new ViewGroup.LayoutParams(-1, -1));
                lbE.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTWebsiteActivity.1
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view2) {
                        if (TTWebsiteActivity.this.zJ.canGoBack()) {
                            TTWebsiteActivity.this.zJ.goBack();
                        } else {
                            TTWebsiteActivity.this.finish();
                        }
                    }
                });
                lbE2.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTWebsiteActivity.2
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view2) {
                        TTWebsiteActivity.this.finish();
                    }
                });
                lbE2.setVisibility(4);
                lbE2.setClickable(false);
                jCVar.setText(vv.Ry(this, "tt_privacy_title"));
                lbE3.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTWebsiteActivity.3
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view2) {
                        Intent intent = new Intent("android.intent.action.VIEW");
                        String url = TTWebsiteActivity.this.zJ.getUrl();
                        if (!TextUtils.isEmpty(url)) {
                            intent.setData(Uri.parse(url));
                            com.bytedance.sdk.component.utils.tU.Ry(TTWebsiteActivity.this, intent, null);
                        }
                    }
                });
                lbE4.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTWebsiteActivity.4
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view2) {
                        if (TTWebsiteActivity.this.tU == null) {
                            TTWebsiteActivity.this.tU = new FtF(TTWebsiteActivity.this);
                            TTWebsiteActivity.this.tU.Ry(stringExtra);
                            TTWebsiteActivity.this.tU.setCanceledOnTouchOutside(false);
                        }
                        TTWebsiteActivity.this.tU.show();
                    }
                });
                if (com.bytedance.sdk.openadsdk.core.FtF.LbE() != null) {
                    this.Ry = com.bytedance.sdk.openadsdk.core.FtF.LbE().xD();
                    if (!TextUtils.isEmpty(stringExtra2)) {
                        String encode = URLEncoder.encode(stringExtra2);
                        if (this.Ry.contains(MsalUtils.QUERY_STRING_SYMBOL)) {
                            this.Ry += "&gdid_encrypted=" + encode;
                        } else {
                            this.Ry += "?gdid_encrypted=" + encode;
                        }
                    }
                }
                if (this.Ry != null) {
                    WebSettings settings = this.zJ.getSettings();
                    settings.setMixedContentMode(0);
                    try {
                        settings.setJavaScriptEnabled(true);
                        settings.setDomStorageEnabled(true);
                        settings.setSavePassword(false);
                        settings.setAllowFileAccess(false);
                    } catch (Throwable unused) {
                    }
                    HashMap hashMap = new HashMap();
                    hashMap.put("Referer", TTAdConstant.REQUEST_HEAD_REFERER);
                    try {
                        this.zJ.loadUrl(this.Ry, hashMap);
                    } catch (Throwable unused2) {
                        this.zJ.loadUrl(this.Ry);
                    }
                    this.zJ.setWebChromeClient(new WebChromeClient() { // from class: com.bytedance.sdk.openadsdk.activity.TTWebsiteActivity.5
                        @Override // android.webkit.WebChromeClient
                        public void onProgressChanged(WebView webView2, int i10) {
                            super.onProgressChanged(webView2, i10);
                            if (kn2 != null && !TTWebsiteActivity.this.isFinishing()) {
                                if (i10 == 100) {
                                    kn2.setVisibility(8);
                                    if (webView2.canGoBack()) {
                                        lbE2.setVisibility(0);
                                        lbE2.setClickable(true);
                                        return;
                                    }
                                    lbE2.setVisibility(4);
                                    lbE2.setClickable(false);
                                    return;
                                }
                                kn2.setVisibility(0);
                                kn2.setProgress(i10);
                            }
                        }
                    });
                    this.zJ.setWebViewClient(new LbE.Ry() { // from class: com.bytedance.sdk.openadsdk.activity.TTWebsiteActivity.6
                        @Override // android.webkit.WebViewClient
                        public void onPageFinished(WebView webView2, String str) {
                            super.onPageFinished(webView2, str);
                        }

                        @Override // android.webkit.WebViewClient
                        public void onReceivedError(WebView webView2, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
                            super.onReceivedError(webView2, webResourceRequest, webResourceError);
                            AC.Ry("TTAD.TTWebsiteActivity", "onReceivedError invoke....onReceivedError=" + webResourceError.getErrorCode());
                        }

                        @Override // android.webkit.WebViewClient
                        public void onReceivedHttpError(WebView webView2, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
                            super.onReceivedHttpError(webView2, webResourceRequest, webResourceResponse);
                            AC.Ry("TTAD.TTWebsiteActivity", "onReceivedHttpError invoke....errorResponse=".concat(String.valueOf(webResourceResponse)));
                        }

                        @Override // android.webkit.WebViewClient
                        public boolean shouldOverrideUrlLoading(WebView webView2, WebResourceRequest webResourceRequest) {
                            if (webView2 != null && webResourceRequest != null) {
                                webView2.loadUrl(webResourceRequest.getUrl().toString());
                                return true;
                            }
                            return false;
                        }

                        @Override // android.webkit.WebViewClient
                        public void onReceivedError(WebView webView2, int i10, String str, String str2) {
                            super.onReceivedError(webView2, i10, str, str2);
                        }
                    });
                    com.bytedance.sdk.openadsdk.core.widget.Ry.zJ.tU(this.zJ);
                    return;
                }
                finish();
            } catch (Exception e10) {
                AC.Ry("TTAD.TTWebsiteActivity", "onCreate: ", e10);
                finish();
            }
        } catch (Throwable unused3) {
            finish();
        }
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        qi.Ry(this.zJ);
        super.onDestroy();
    }

    public static void Ry(Context context, com.bytedance.sdk.openadsdk.core.model.vv vvVar, String str) {
        if (context == null) {
            return;
        }
        com.bytedance.sdk.openadsdk.LbE.zJ.Ry(System.currentTimeMillis(), vvVar, str, "open_policy");
        if (TextUtils.isEmpty(com.bytedance.sdk.openadsdk.core.FtF.LbE().xD())) {
            return;
        }
        Intent intent = new Intent(context, TTWebsiteActivity.class);
        if (vvVar != null) {
            intent.putExtra("_extra_meta", vvVar.YUj().toString());
            intent.putExtra("_extra_glo_d", vvVar.My());
        }
        com.bytedance.sdk.component.utils.tU.Ry(context, intent, null);
    }
}
