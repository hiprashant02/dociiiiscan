package com.bytedance.sdk.openadsdk.core.jC;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import com.bytedance.sdk.component.QM.LbE;
import com.bytedance.sdk.openadsdk.core.jC.zJ;
import com.iab.omid.library.bytedance2.adsession.FriendlyObstructionPurpose;
import com.microsoft.identity.common.java.AuthenticationConstants;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class QlQ extends com.bytedance.sdk.component.QM.LbE implements zJ.InterfaceC0238zJ {
    private int AC;
    private List<String> BOt;
    private com.bytedance.sdk.openadsdk.core.model.vv ISU;
    private zJ KN;
    AtomicBoolean LbE;
    private int QM;
    private kp QlQ;
    protected boolean Ry;
    private String jC;
    private tU jOT;
    protected boolean tU;
    private long yN;
    AtomicBoolean zJ;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class Ry extends LbE.Ry {
        public static final Set<String> Ry = new HashSet<String>() { // from class: com.bytedance.sdk.openadsdk.core.jC.QlQ.Ry.1
            {
                add(".jpeg");
                add(".png");
                add(".bmp");
                add(".gif");
                add(".jpg");
                add(".webp");
            }
        };
        zJ.InterfaceC0238zJ tU;

        public Ry(zJ.InterfaceC0238zJ interfaceC0238zJ) {
            this.tU = interfaceC0238zJ;
        }

        private void Ry(String str) {
            int lastIndexOf;
            zJ.InterfaceC0238zJ interfaceC0238zJ;
            if (!TextUtils.isEmpty(str) && (lastIndexOf = str.lastIndexOf(".")) > 0) {
                if (!Ry.contains(str.substring(lastIndexOf).toLowerCase()) || (interfaceC0238zJ = this.tU) == null) {
                    return;
                }
                interfaceC0238zJ.tU(str);
            }
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView webView, String str) {
            super.onPageFinished(webView, str);
            zJ.InterfaceC0238zJ interfaceC0238zJ = this.tU;
            if (interfaceC0238zJ != null) {
                interfaceC0238zJ.Ry();
            }
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedError(WebView webView, int i10, String str, String str2) {
            super.onReceivedError(webView, i10, str, str2);
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
            super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
            if (webResourceRequest != null && webResourceResponse != null && webResourceRequest.getUrl() != null) {
                if (webResourceRequest.isForMainFrame()) {
                    Ry(webResourceRequest.getUrl().toString(), webResourceResponse.getStatusCode(), "");
                }
                Ry(webResourceRequest.getUrl().toString());
            }
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            this.tU.Ry(str);
            return true;
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
            super.onReceivedError(webView, webResourceRequest, webResourceError);
            if (webResourceRequest == null || webResourceRequest.getUrl() == null) {
                return;
            }
            Ry(webResourceRequest.getUrl().toString());
        }

        private void Ry(String str, int i10, String str2) {
            zJ.InterfaceC0238zJ interfaceC0238zJ = this.tU;
            if (interfaceC0238zJ != null) {
                interfaceC0238zJ.Ry(106, i10);
            }
        }
    }

    /* loaded from: classes.dex */
    public interface tU {
        View Ry();

        void Ry(int i10, int i11);

        void Ry(View view, int i10);

        void e_();

        View tU();
    }

    public QlQ(Context context) {
        super(context);
        this.Ry = false;
        this.tU = false;
        this.zJ = new AtomicBoolean(false);
        this.LbE = new AtomicBoolean(false);
        this.QM = 0;
    }

    private void FtF() {
        if (this.BOt == null) {
            com.bytedance.sdk.openadsdk.LbE.zJ.tU(this.ISU, this.jC, "dsp_html_success_url", (JSONObject) null);
        } else {
            com.bytedance.sdk.openadsdk.LbE.zJ.Ry(new com.bytedance.sdk.component.jC.jC("dsp_html_error_url") { // from class: com.bytedance.sdk.openadsdk.core.jC.QlQ.3
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        if (QlQ.this.BOt != null && QlQ.this.LbE.compareAndSet(false, true)) {
                            JSONObject jSONObject = new JSONObject();
                            JSONArray jSONArray = new JSONArray();
                            for (String str : QlQ.this.BOt) {
                                jSONArray.put(str);
                            }
                            jSONObject.put("url", jSONArray);
                            com.bytedance.sdk.openadsdk.LbE.zJ.tU(QlQ.this.ISU, QlQ.this.jC, "dsp_html_error_url", jSONObject);
                            QlQ.this.BOt = null;
                        }
                    } catch (Exception unused) {
                    }
                }
            });
        }
    }

    @Override // com.bytedance.sdk.component.QM.LbE
    public void AC() {
        this.KN.tU();
        super.AC();
    }

    public void kj() {
        tU tUVar = this.jOT;
        if (tUVar != null) {
            tUVar.e_();
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("render_duration", SystemClock.elapsedRealtime() - this.yN);
        } catch (Throwable unused) {
        }
        com.bytedance.sdk.openadsdk.LbE.zJ.tU(this.ISU, this.jC, "render_html_success", jSONObject);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.bytedance.sdk.component.QM.LbE, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.Ry) {
            this.KN.Ry(getWebView());
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.bytedance.sdk.component.QM.LbE, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        this.KN.Ry();
        super.onDetachedFromWindow();
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("rate", this.AC / 100.0f);
        } catch (Throwable unused) {
        }
        com.bytedance.sdk.openadsdk.LbE.zJ.tU(this.ISU, this.jC, "load_rate", jSONObject);
    }

    @Override // android.view.View
    protected void onVisibilityChanged(View view, int i10) {
        boolean z10;
        super.onVisibilityChanged(view, i10);
        if (i10 == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        this.tU = z10;
        this.KN.Ry(z10);
    }

    public void pjf() {
        String str;
        this.zJ.set(false);
        String vIB = this.ISU.vIB();
        if (TextUtils.isEmpty(vIB)) {
            return;
        }
        String Ry2 = com.bytedance.sdk.openadsdk.core.AC.QlQ.Ry(vIB);
        if (TextUtils.isEmpty(Ry2)) {
            str = vIB;
        } else {
            str = Ry2;
        }
        this.QM = 0;
        Ry(null, str, "text/html", "UTF-8", null);
        this.yN = SystemClock.elapsedRealtime();
    }

    @Override // com.bytedance.sdk.openadsdk.core.jC.zJ.InterfaceC0238zJ
    public void tU(String str) {
        if (this.BOt == null) {
            this.BOt = new ArrayList();
        }
        this.BOt.add(str);
    }

    public void Ry(com.bytedance.sdk.openadsdk.core.model.vv vvVar, tU tUVar, String str) {
        this.jOT = tUVar;
        this.ISU = vvVar;
        this.jC = str;
        this.KN = new zJ();
        this.QlQ = new kp(getContext());
        setWebViewClient(new Ry(this));
        setWebChromeClient(new WebChromeClient() { // from class: com.bytedance.sdk.openadsdk.core.jC.QlQ.1
            @Override // android.webkit.WebChromeClient
            public void onProgressChanged(WebView webView, int i10) {
                QlQ.this.AC = i10;
                super.onProgressChanged(webView, i10);
                if (i10 >= 100) {
                    QlQ.this.Ry();
                }
            }
        });
        com.bytedance.sdk.component.utils.ISU.tU().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.jC.QlQ.2
            @Override // java.lang.Runnable
            public void run() {
                WebView webView = QlQ.this.getWebView();
                if (webView != null) {
                    webView.setOnTouchListener(new View.OnTouchListener() { // from class: com.bytedance.sdk.openadsdk.core.jC.QlQ.2.1
                        @Override // android.view.View.OnTouchListener
                        public boolean onTouch(View view, MotionEvent motionEvent) {
                            QlQ.this.QlQ.onTouchEvent(motionEvent);
                            return false;
                        }
                    });
                }
            }
        });
    }

    /* loaded from: classes.dex */
    public static class zJ {
        protected int Ry = 0;
        private com.bytedance.sdk.openadsdk.core.AC.KN tU = com.bytedance.sdk.openadsdk.core.AC.KN.Ry();

        zJ() {
        }

        public void Ry(WebView webView) {
            if (webView != null && this.Ry == 0) {
                if (this.tU == null) {
                    this.tU = com.bytedance.sdk.openadsdk.core.AC.KN.Ry();
                }
                this.tU.Ry(webView);
                this.tU.tU();
                this.Ry = 1;
            }
        }

        public void tU() {
            Ry();
        }

        public void Ry(boolean z10) {
            com.bytedance.sdk.openadsdk.core.AC.KN kn2;
            if (this.Ry == 1 && z10 && (kn2 = this.tU) != null) {
                kn2.zJ();
                this.Ry = 3;
            }
        }

        public void Ry(View view, FriendlyObstructionPurpose friendlyObstructionPurpose) {
            com.bytedance.sdk.openadsdk.core.AC.KN kn2 = this.tU;
            if (kn2 != null) {
                kn2.Ry(view, friendlyObstructionPurpose);
            }
        }

        public void Ry() {
            com.bytedance.sdk.openadsdk.core.AC.KN kn2;
            int i10 = this.Ry;
            if (i10 != 0 && i10 != 4 && (kn2 = this.tU) != null) {
                kn2.LbE();
            }
            this.Ry = 4;
            this.tU = null;
        }
    }

    public void Ry(View view, FriendlyObstructionPurpose friendlyObstructionPurpose) {
        this.KN.Ry(view, friendlyObstructionPurpose);
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:52:? A[RETURN, SYNTHETIC] */
    @Override // com.bytedance.sdk.openadsdk.core.jC.zJ.InterfaceC0238zJ
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void Ry(java.lang.String r21) {
        /*
            Method dump skipped, instructions count: 282
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.jC.QlQ.Ry(java.lang.String):void");
    }

    @Override // com.bytedance.sdk.openadsdk.core.jC.zJ.InterfaceC0238zJ
    public void Ry(int i10, int i11) {
        tU tUVar = this.jOT;
        if (tUVar != null) {
            tUVar.Ry(i10, i11);
        }
        this.QM = i11;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(AuthenticationConstants.OAuth2.ERROR_CODE, i11);
            jSONObject.put("render_duration", SystemClock.elapsedRealtime() - this.yN);
        } catch (Throwable unused) {
        }
        com.bytedance.sdk.openadsdk.LbE.zJ.tU(this.ISU, this.jC, "render_html_fail", jSONObject);
    }

    @Override // com.bytedance.sdk.openadsdk.core.jC.zJ.InterfaceC0238zJ
    public void Ry() {
        if (this.zJ.compareAndSet(false, true)) {
            this.Ry = true;
            this.KN.Ry(getWebView());
            this.KN.Ry(this.tU);
            kj();
            FtF();
        }
    }
}
