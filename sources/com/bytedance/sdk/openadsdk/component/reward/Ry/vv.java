package com.bytedance.sdk.openadsdk.component.reward.Ry;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.bytedance.sdk.component.QM.LbE;
import com.bytedance.sdk.openadsdk.core.qi;
import com.bytedance.sdk.openadsdk.utils.DeviceUtils;
import com.bytedance.sdk.openadsdk.utils.uV;
import com.microsoft.identity.common.java.AuthenticationConstants;
import java.lang.ref.WeakReference;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class vv implements com.bytedance.sdk.openadsdk.AC.ISU {
    private int BOt;
    private final AtomicBoolean ISU = new AtomicBoolean(false);
    private com.bytedance.sdk.openadsdk.core.tU.ISU KN;
    private ImageView LbE;
    private final com.bytedance.sdk.openadsdk.component.reward.Ry.Ry QM;
    private boolean QlQ;
    private final Activity Ry;
    private volatile boolean jC;
    private final com.bytedance.sdk.openadsdk.core.model.vv tU;
    private com.bytedance.sdk.component.QM.LbE zJ;

    public vv(com.bytedance.sdk.openadsdk.component.reward.Ry.Ry ry) {
        this.QM = ry;
        this.tU = ry.tU;
        this.Ry = ry.f10823cm;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void LbE() {
        Ry(Integer.MAX_VALUE, (String) null);
    }

    private void QlQ() {
        this.zJ.f_();
        Ry(this.zJ);
        this.zJ.setDisplayZoomControls(false);
        this.zJ.setWebChromeClient(new WebChromeClient() { // from class: com.bytedance.sdk.openadsdk.component.reward.Ry.vv.3
            @Override // android.webkit.WebChromeClient
            public void onProgressChanged(WebView webView, int i10) {
                super.onProgressChanged(webView, i10);
                if (i10 == 100) {
                    vv.this.LbE();
                }
            }
        });
        this.zJ.setWebViewClient(new LbE.Ry() { // from class: com.bytedance.sdk.openadsdk.component.reward.Ry.vv.4
            @Override // android.webkit.WebViewClient
            public void onPageFinished(WebView webView, String str) {
                super.onPageFinished(webView, str);
                vv.this.LbE();
            }

            @Override // android.webkit.WebViewClient
            public void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
                String str;
                super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
                if (!webResourceRequest.isForMainFrame()) {
                    return;
                }
                int statusCode = webResourceResponse.getStatusCode();
                if (webResourceRequest.getUrl() != null) {
                    str = webResourceRequest.getUrl().toString();
                } else {
                    str = null;
                }
                vv.this.Ry(statusCode, str);
            }

            @Override // android.webkit.WebViewClient
            public boolean shouldOverrideUrlLoading(WebView webView, String str) {
                if (vv.this.Ry(str)) {
                    return true;
                }
                return super.shouldOverrideUrlLoading(webView, str);
            }
        });
    }

    public boolean zJ() {
        if (!this.QlQ) {
            return false;
        }
        ImageView imageView = this.LbE;
        if (imageView != null) {
            imageView.performClick();
            return true;
        }
        com.bytedance.sdk.component.QM.LbE lbE = this.zJ;
        if (lbE == null) {
            return false;
        }
        this.KN.onClick(lbE);
        return true;
    }

    public void tU() {
        DeviceUtils.AudioInfoReceiver.tU(this);
        com.bytedance.sdk.component.QM.LbE lbE = this.zJ;
        if (lbE != null) {
            qi.Ry(lbE.getWebView());
        }
    }

    public void Ry() {
        DeviceUtils.AudioInfoReceiver.Ry(this);
        this.BOt = DeviceUtils.ISU();
        if (this.tU.Sp() != null) {
            this.KN = new com.bytedance.sdk.openadsdk.core.tU.ISU("VAST_END_CARD", this.tU.Sp()) { // from class: com.bytedance.sdk.openadsdk.component.reward.Ry.vv.1
            };
            com.bytedance.sdk.openadsdk.core.AC.zJ zJ = this.tU.Sp().zJ();
            if (zJ != null) {
                String QlQ = zJ.QlQ();
                if (!TextUtils.isEmpty(QlQ)) {
                    this.QlQ = true;
                    this.LbE = (ImageView) this.QM.MC.findViewById(com.bytedance.sdk.openadsdk.utils.fzd.jC);
                    Ry(zJ.tU(), zJ.zJ());
                    com.bytedance.sdk.openadsdk.QM.LbE.Ry(QlQ).Ry(zJ.tU()).tU(zJ.zJ()).QlQ(uV.LbE(com.bytedance.sdk.openadsdk.core.FtF.Ry())).LbE(uV.zJ(com.bytedance.sdk.openadsdk.core.FtF.Ry())).zJ(2).Ry(new com.bytedance.sdk.openadsdk.QM.tU(this.tU, QlQ, new Ry(this.LbE, QlQ, this, this.ISU)));
                    return;
                }
                com.bytedance.sdk.component.QM.LbE lbE = (com.bytedance.sdk.component.QM.LbE) this.QM.MC.findViewById(com.bytedance.sdk.openadsdk.utils.fzd.QM);
                this.zJ = lbE;
                if (lbE == null) {
                    return;
                }
                QlQ();
                String LbE = zJ.LbE();
                if (LbE != null) {
                    this.QlQ = true;
                    if (LbE.startsWith("http")) {
                        this.zJ.a_(LbE);
                        return;
                    }
                    String Ry2 = com.bytedance.sdk.openadsdk.core.AC.QlQ.Ry(LbE);
                    String str = TextUtils.isEmpty(Ry2) ? LbE : Ry2;
                    this.zJ.setDefaultTextEncodingName("UTF -8");
                    this.zJ.Ry(null, str, "text/html", "UTF-8", null);
                }
            }
        }
    }

    /* loaded from: classes.dex */
    private static class Ry implements com.bytedance.sdk.component.QlQ.pjf<Bitmap> {
        private final AtomicBoolean LbE;
        private final WeakReference<ImageView> Ry;
        private final String tU;
        private final WeakReference<vv> zJ;

        public Ry(ImageView imageView, String str, vv vvVar, AtomicBoolean atomicBoolean) {
            this.Ry = new WeakReference<>(imageView);
            this.tU = str;
            this.zJ = new WeakReference<>(vvVar);
            this.LbE = atomicBoolean;
        }

        @Override // com.bytedance.sdk.component.QlQ.pjf
        public void Ry(com.bytedance.sdk.component.QlQ.jOT<Bitmap> jot) {
            vv vvVar;
            ImageView imageView = this.Ry.get();
            if (imageView == null || (vvVar = this.zJ.get()) == null || jot == null) {
                return;
            }
            Bitmap tU = jot.tU();
            if (tU == null) {
                vvVar.Ry(-1, this.tU);
                return;
            }
            imageView.setImageBitmap(tU);
            this.LbE.set(true);
            vvVar.LbE();
        }

        @Override // com.bytedance.sdk.component.QlQ.pjf
        public void Ry(int i10, String str, Throwable th2) {
            vv vvVar;
            ImageView imageView = this.Ry.get();
            if (imageView == null || (vvVar = this.zJ.get()) == null) {
                return;
            }
            imageView.setVisibility(8);
            vvVar.Ry(-2, this.tU);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Ry(final int i10, final String str) {
        if (this.jC) {
            return;
        }
        this.jC = true;
        final String jOT = this.tU.Sp() != null ? this.tU.Sp().jOT() : "";
        if (i10 == Integer.MAX_VALUE) {
            com.bytedance.sdk.openadsdk.LbE.zJ.tU(this.tU, jOT, "load_vast_endcard_success", (JSONObject) null);
        } else {
            com.bytedance.sdk.openadsdk.LbE.zJ.Ry(new com.bytedance.sdk.component.jC.jC("load_vast_endcard_fail") { // from class: com.bytedance.sdk.openadsdk.component.reward.Ry.vv.2
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("reason_code", i10);
                        jSONObject.put(AuthenticationConstants.OAuth2.ERROR_CODE, i10);
                        String str2 = str;
                        if (str2 != null) {
                            jSONObject.put("url", str2);
                        }
                        com.bytedance.sdk.openadsdk.LbE.zJ.tU(vv.this.tU, jOT, "load_vast_endcard_fail", jSONObject);
                    } catch (Exception unused) {
                    }
                }
            });
        }
    }

    private void Ry(com.bytedance.sdk.component.QM.LbE lbE) {
        lbE.setVerticalScrollBarEnabled(false);
        lbE.setHorizontalScrollBarEnabled(false);
        lbE.setMixedContentMode(0);
        lbE.setJavaScriptEnabled(true);
        lbE.setJavaScriptCanOpenWindowsAutomatically(true);
        lbE.setDomStorageEnabled(true);
        lbE.setDatabaseEnabled(true);
        lbE.setCacheMode(-1);
        lbE.setAllowFileAccess(false);
        lbE.setSupportZoom(true);
        lbE.setBuiltInZoomControls(true);
        lbE.setLayoutAlgorithm(WebSettings.LayoutAlgorithm.NARROW_COLUMNS);
        lbE.setUseWideViewPort(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean Ry(String str) {
        com.bytedance.sdk.openadsdk.core.model.vv vvVar;
        if (str == null || (vvVar = this.tU) == null || vvVar.Sp() == null || this.KN == null) {
            return false;
        }
        this.tU.Sp().ISU(str);
        this.KN.onClick(this.zJ);
        return true;
    }

    private void Ry(int i10, int i11) {
        float f10;
        float f11;
        if (i10 == 0 || i11 == 0 || this.LbE == null) {
            return;
        }
        int zJ = uV.zJ((Context) this.Ry);
        int LbE = uV.LbE((Context) this.Ry);
        if (i10 / i11 <= zJ / LbE) {
            zJ = (int) Math.ceil(f11 * f10);
        } else {
            LbE = (int) Math.ceil(f11 / f10);
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.LbE.getLayoutParams();
        layoutParams.width = zJ;
        layoutParams.height = LbE;
        layoutParams.gravity = 17;
        this.LbE.setLayoutParams(layoutParams);
        this.LbE.setOnClickListener(this.KN);
        this.LbE.setOnTouchListener(this.KN);
    }

    public boolean Ry(FtF ftF) {
        com.bytedance.sdk.openadsdk.core.AC.zJ zJ;
        if (this.QlQ) {
            if (this.LbE != null && this.ISU.get()) {
                this.LbE.setVisibility(0);
            } else {
                com.bytedance.sdk.component.QM.LbE lbE = this.zJ;
                if (lbE != null) {
                    lbE.setVisibility(0);
                    if (this.zJ.getWebView() != null) {
                        this.zJ.getWebView().setOnTouchListener(this.KN);
                    }
                }
            }
            com.bytedance.sdk.openadsdk.core.model.vv vvVar = this.tU;
            if (vvVar == null || vvVar.Sp() == null || (zJ = this.tU.Sp().zJ()) == null) {
                return true;
            }
            zJ.tU(ftF != null ? ftF.ISU() : -1L);
            return true;
        }
        return false;
    }

    public void Ry(com.bytedance.sdk.openadsdk.core.tU.QlQ qlQ) {
        com.bytedance.sdk.openadsdk.core.tU.ISU isu = this.KN;
        if (isu != null) {
            isu.Ry(qlQ);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.AC.ISU
    public void Ry(int i10) {
        int i11 = this.BOt;
        if (i11 == 0 && i10 > 0) {
            this.tU.Sp().Ry().QM(this.QM.pIU.ISU());
        } else if (i11 > 0 && i10 == 0) {
            this.tU.Sp().Ry().jC(this.QM.pIU.ISU());
        }
        this.BOt = i10;
    }
}
