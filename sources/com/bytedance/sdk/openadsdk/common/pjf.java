package com.bytedance.sdk.openadsdk.common;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import android.webkit.WebBackForwardList;
import android.webkit.WebView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.bytedance.sdk.openadsdk.core.model.vv;
import com.bytedance.sdk.openadsdk.core.widget.Ry.KN;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class pjf {
    private ImageView ISU;
    private ImageView KN;
    private final String LbE;
    private final Context QlQ;
    private final LinearLayout Ry;
    private KN.Ry jC;
    private final com.bytedance.sdk.component.QM.LbE tU;
    private final vv zJ;

    public pjf(Context context, LinearLayout linearLayout, com.bytedance.sdk.component.QM.LbE lbE, vv vvVar, String str) {
        this.QlQ = context;
        this.Ry = linearLayout;
        this.tU = lbE;
        this.zJ = vvVar;
        this.LbE = str;
        zJ();
    }

    private void zJ() {
        this.KN = (ImageView) this.Ry.findViewById(com.bytedance.sdk.openadsdk.utils.fzd.Cn);
        this.ISU = (ImageView) this.Ry.findViewById(com.bytedance.sdk.openadsdk.utils.fzd.wJ);
        this.KN.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.common.pjf.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (pjf.this.tU != null && pjf.this.tU.QlQ()) {
                    if (pjf.this.jC != null) {
                        pjf.this.jC.Ry();
                    }
                    pjf.this.Ry("backward");
                    pjf.this.tU.KN();
                }
            }
        });
        this.ISU.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.common.pjf.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (pjf.this.tU != null && pjf.this.tU.ISU()) {
                    pjf.this.Ry("forward");
                    pjf.this.tU.jC();
                }
            }
        });
        ((ImageView) this.Ry.findViewById(com.bytedance.sdk.openadsdk.utils.fzd.SaP)).setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.common.pjf.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (pjf.this.tU != null) {
                    pjf.this.tU("refresh");
                    pjf.this.tU.LbE();
                }
            }
        });
        ((ImageView) this.Ry.findViewById(com.bytedance.sdk.openadsdk.utils.fzd.LM)).setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.common.pjf.4
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (pjf.this.tU != null) {
                    pjf.this.tU("external_btn_click");
                    Intent intent = new Intent("android.intent.action.VIEW");
                    String url = pjf.this.tU.getUrl();
                    if (!TextUtils.isEmpty(url)) {
                        intent.setData(Uri.parse(url));
                        com.bytedance.sdk.component.utils.tU.Ry(pjf.this.QlQ, intent, null);
                    }
                }
            }
        });
        this.Ry.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.common.pjf.5
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
            }
        });
        this.KN.setClickable(false);
        this.ISU.setClickable(false);
        this.KN.setColorFilter(Color.parseColor("#A8FFFFFF"), PorterDuff.Mode.ADD);
        this.ISU.setColorFilter(Color.parseColor("#A8FFFFFF"), PorterDuff.Mode.ADD);
    }

    public void Ry(WebView webView, KN.Ry ry) {
        this.jC = ry;
        try {
            if (this.KN != null) {
                if (webView.canGoBack()) {
                    this.KN.setClickable(true);
                    this.KN.clearColorFilter();
                } else {
                    this.KN.setClickable(false);
                    this.KN.setColorFilter(Color.parseColor("#A8FFFFFF"), PorterDuff.Mode.ADD);
                }
            }
            if (this.ISU != null) {
                if (webView.canGoForward()) {
                    this.ISU.setClickable(true);
                    this.ISU.clearColorFilter();
                    return;
                }
                this.ISU.setClickable(false);
                this.ISU.setColorFilter(Color.parseColor("#A8FFFFFF"), PorterDuff.Mode.ADD);
            }
        } catch (Throwable unused) {
        }
    }

    public void tU() {
        if (this.Ry.getAlpha() == 1.0f) {
            ObjectAnimator.ofFloat(this.Ry, "alpha", 1.0f, 0.0f).setDuration(300L).start();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void tU(String str) {
        WebBackForwardList copyBackForwardList;
        JSONObject jSONObject = new JSONObject();
        try {
            if (this.tU.getWebView() != null && (copyBackForwardList = this.tU.getWebView().copyBackForwardList()) != null) {
                String url = copyBackForwardList.getItemAtIndex(copyBackForwardList.getCurrentIndex()).getUrl();
                if (TextUtils.isEmpty(url)) {
                    url = this.tU.getUrl();
                }
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.putOpt("url", url);
                jSONObject2.putOpt("first_page", Integer.valueOf(copyBackForwardList.getCurrentIndex() == 0 ? 1 : 0));
                jSONObject.put("ad_extra_data", jSONObject2.toString());
            }
        } catch (Exception unused) {
        }
        com.bytedance.sdk.openadsdk.LbE.zJ.Ry(System.currentTimeMillis(), this.zJ, this.LbE, str, jSONObject, (com.bytedance.sdk.openadsdk.LbE.ISU) null, (com.bytedance.sdk.openadsdk.LbE.tU.Ry) null);
    }

    public void Ry() {
        if (this.Ry.getAlpha() == 0.0f) {
            ObjectAnimator.ofFloat(this.Ry, "alpha", 0.0f, 1.0f).setDuration(300L).start();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Ry(String str) {
        WebBackForwardList copyBackForwardList;
        JSONObject jSONObject = new JSONObject();
        try {
            if (this.tU.getWebView() != null && (copyBackForwardList = this.tU.getWebView().copyBackForwardList()) != null) {
                int currentIndex = copyBackForwardList.getCurrentIndex();
                String url = copyBackForwardList.getItemAtIndex(currentIndex).getUrl();
                if (TextUtils.isEmpty(url)) {
                    url = this.tU.getUrl();
                }
                String url2 = str.equals("backward") ? copyBackForwardList.getItemAtIndex(currentIndex - 1).getUrl() : "";
                int i10 = 1;
                if (str.equals("forward")) {
                    url2 = copyBackForwardList.getItemAtIndex(currentIndex + 1).getUrl();
                }
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.putOpt("url", url);
                jSONObject2.putOpt("next_url", url2);
                if (copyBackForwardList.getCurrentIndex() != 0) {
                    i10 = 0;
                }
                jSONObject2.putOpt("first_page", Integer.valueOf(i10));
                jSONObject.put("ad_extra_data", jSONObject2.toString());
            }
        } catch (Exception unused) {
        }
        com.bytedance.sdk.openadsdk.LbE.zJ.Ry(System.currentTimeMillis(), this.zJ, this.LbE, str, jSONObject, (com.bytedance.sdk.openadsdk.LbE.ISU) null, (com.bytedance.sdk.openadsdk.LbE.tU.Ry) null);
    }
}
