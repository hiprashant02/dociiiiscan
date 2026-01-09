package com.bytedance.sdk.openadsdk.vv.Ry;

import android.content.Context;
import android.text.TextUtils;
import android.webkit.ConsoleMessage;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.widget.FrameLayout;
import com.bytedance.sdk.component.Ry.KN;
import com.bytedance.sdk.component.utils.AC;
import com.bytedance.sdk.openadsdk.AC.QlQ;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.core.FtF;
import com.bytedance.sdk.openadsdk.core.QM;
import com.bytedance.sdk.openadsdk.core.iy;
import com.bytedance.sdk.openadsdk.core.model.pIU;
import com.bytedance.sdk.openadsdk.core.model.vv;
import com.bytedance.sdk.openadsdk.core.widget.BOt;
import com.bytedance.sdk.openadsdk.core.widget.jOT;
import com.bytedance.sdk.openadsdk.utils.xD;
import com.bytedance.sdk.openadsdk.vv.ISU;
import com.bytedance.sdk.openadsdk.vv.jC;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.ironsource.x8;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class Ry {
    private boolean AC;
    private InterfaceC0263Ry ACI;
    private jC BOt;
    private com.bytedance.sdk.openadsdk.core.tU.Ry FtF;
    private iy ISU;
    private jOT KN;
    private final int LbE;
    private final String QM;
    private final FrameLayout QlQ;
    protected com.bytedance.sdk.component.QM.LbE Ry;
    private volatile boolean fzd;
    private String jC;
    private QlQ jOT;

    /* renamed from: kj  reason: collision with root package name */
    private AtomicBoolean f10986kj;
    private BOt pjf;
    private final Context tU;
    private volatile boolean yN;
    private final vv zJ;

    /* renamed from: com.bytedance.sdk.openadsdk.vv.Ry.Ry$Ry  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public interface InterfaceC0263Ry {
        void Ry();
    }

    public Ry(Context context, vv vvVar, int i10, boolean z10, FrameLayout frameLayout) {
        this(context, vvVar, i10, z10, frameLayout, false);
    }

    public Ry(Context context, vv vvVar, int i10, boolean z10, FrameLayout frameLayout, boolean z11) {
        this.AC = true;
        this.f10986kj = new AtomicBoolean(false);
        this.tU = context;
        this.zJ = vvVar;
        this.LbE = i10;
        String zJ = xD.zJ(vvVar.MSB().getDurationSlotType());
        this.jC = zJ;
        int Ry = xD.Ry(zJ);
        if (z11) {
            this.jC = xD.tU(Ry);
        }
        this.QM = pIU.yN(vvVar);
        this.QlQ = frameLayout;
        Ry(frameLayout);
        Ry(Ry);
        zJ(z10);
        ISU();
    }

    private void ISU() {
        this.Ry.setWebViewClient(new com.bytedance.sdk.openadsdk.core.widget.Ry.QlQ(FtF.Ry(), this.ISU, this.zJ.FKK(), null, true) { // from class: com.bytedance.sdk.openadsdk.vv.Ry.Ry.5
            @Override // com.bytedance.sdk.openadsdk.core.widget.Ry.QlQ, android.webkit.WebViewClient
            public void onPageFinished(WebView webView, String str) {
                super.onPageFinished(webView, str);
                if (Ry.this.BOt != null) {
                    Ry.this.BOt.QM(str);
                }
                if (Ry.this.AC) {
                    Ry.this.Ry(0, 0);
                    com.bytedance.sdk.openadsdk.LbE.zJ.Ry(System.currentTimeMillis(), Ry.this.zJ, Ry.this.jC, "py_loading_success");
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.widget.Ry.QlQ, android.webkit.WebViewClient
            public void onReceivedError(WebView webView, int i10, String str, String str2) {
                super.onReceivedError(webView, i10, str, str2);
                Ry.this.AC = false;
                if (Ry.this.BOt != null) {
                    Ry.this.BOt.KN(com.bytedance.sdk.openadsdk.core.yN.zJ.Ry.Ry().Ry(Ry.this.zJ));
                    Ry.this.BOt.Ry(i10, str, str2);
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.widget.Ry.QlQ, android.webkit.WebViewClient
            public void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
                super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
                if (webResourceRequest.isForMainFrame()) {
                    Ry.this.AC = false;
                    if (Ry.this.BOt != null) {
                        Ry.this.BOt.KN(com.bytedance.sdk.openadsdk.core.yN.zJ.Ry.Ry().Ry(Ry.this.zJ));
                        Ry.this.BOt.Ry(webResourceRequest.isForMainFrame(), webResourceRequest.getUrl().toString(), webResourceResponse.getStatusCode());
                    }
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.widget.Ry.QlQ, android.webkit.WebViewClient
            public WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
                try {
                    if (Ry.this.zJ.Jl() != null && !TextUtils.isEmpty(Ry.this.zJ.Jl().K())) {
                        if (Ry.this.BOt != null) {
                            Ry.this.BOt.BOt(str);
                        }
                        String yN = pIU.yN(Ry.this.zJ);
                        WebResourceResponse Ry = com.bytedance.sdk.openadsdk.core.yN.zJ.Ry.Ry().Ry(Ry.this.zJ.Jl().K(), yN, str);
                        if (Ry != null) {
                            if (Ry.this.BOt != null) {
                                Ry.this.BOt.jOT(str);
                            }
                            return Ry;
                        }
                        return super.shouldInterceptRequest(webView, str);
                    }
                    return super.shouldInterceptRequest(webView, str);
                } catch (Throwable unused) {
                    return super.shouldInterceptRequest(webView, str);
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.widget.Ry.QlQ, android.webkit.WebViewClient
            public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
                super.onReceivedError(webView, webResourceRequest, webResourceError);
                if (webResourceRequest.isForMainFrame()) {
                    Ry.this.AC = false;
                    if (Ry.this.BOt == null || webResourceError == null) {
                        return;
                    }
                    Ry.this.BOt.KN(com.bytedance.sdk.openadsdk.core.yN.zJ.Ry.Ry().Ry(Ry.this.zJ));
                    Ry.this.BOt.Ry(webResourceError.getErrorCode(), String.valueOf(webResourceError.getDescription()), String.valueOf(webResourceRequest.getUrl()));
                }
            }
        });
        this.Ry.setWebChromeClient(new com.bytedance.sdk.openadsdk.core.widget.Ry.LbE(this.ISU) { // from class: com.bytedance.sdk.openadsdk.vv.Ry.Ry.6
            @Override // com.bytedance.sdk.openadsdk.core.widget.Ry.LbE, android.webkit.WebChromeClient
            public boolean onConsoleMessage(ConsoleMessage consoleMessage) {
                return super.onConsoleMessage(consoleMessage);
            }

            @Override // com.bytedance.sdk.openadsdk.core.widget.Ry.LbE, android.webkit.WebChromeClient
            public void onProgressChanged(WebView webView, int i10) {
                super.onProgressChanged(webView, i10);
                if (Ry.this.KN != null && Ry.this.KN.getVisibility() == 0) {
                    Ry.this.KN.setProgress(i10);
                }
            }
        });
        com.bytedance.sdk.openadsdk.core.widget.Ry.zJ.Ry(this.tU).Ry(false).tU(false).Ry(this.Ry.getWebView());
        com.bytedance.sdk.component.QM.LbE lbE = this.Ry;
        lbE.setUserAgentString(com.bytedance.sdk.openadsdk.utils.FtF.Ry(lbE.getWebView(), (int) BuildConfig.VERSION_CODE));
        this.Ry.setMixedContentMode(0);
    }

    private void zJ(boolean z10) {
        com.bytedance.sdk.component.Ry.FtF Ry;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("cid", this.zJ.FKK());
            jSONObject.put("log_extra", this.zJ.Cn());
        } catch (Throwable unused) {
        }
        if (QM.tU().FtF()) {
            ISU.Ry(new ISU.Ry() { // from class: com.bytedance.sdk.openadsdk.vv.Ry.Ry.1
                @Override // com.bytedance.sdk.openadsdk.vv.ISU.Ry
                public void Ry(String str, String str2, Throwable th2) {
                    AC.Ry(str, str2, th2);
                }
            });
        }
        jC Ry2 = jC.Ry(FtF.Ry(), this.Ry.getWebView(), new com.bytedance.sdk.openadsdk.vv.zJ() { // from class: com.bytedance.sdk.openadsdk.vv.Ry.Ry.2
            @Override // com.bytedance.sdk.openadsdk.vv.zJ
            public void Ry(String str, JSONObject jSONObject2) {
                if (Ry.this.ISU != null) {
                    Ry.this.ISU.Ry(str, jSONObject2);
                }
            }
        }, new com.bytedance.sdk.openadsdk.vv.Ry() { // from class: com.bytedance.sdk.openadsdk.vv.Ry.Ry.3
            @Override // com.bytedance.sdk.openadsdk.vv.Ry
            public com.bytedance.sdk.openadsdk.vv.LbE Ry() {
                String KN = com.bytedance.sdk.openadsdk.common.tU.KN();
                KN.hashCode();
                char c10 = 65535;
                switch (KN.hashCode()) {
                    case 1653:
                        if (KN.equals("2g")) {
                            c10 = 0;
                            break;
                        }
                        break;
                    case 1684:
                        if (KN.equals(x8.f28356a)) {
                            c10 = 1;
                            break;
                        }
                        break;
                    case 1715:
                        if (KN.equals("4g")) {
                            c10 = 2;
                            break;
                        }
                        break;
                    case 1746:
                        if (KN.equals("5g")) {
                            c10 = 3;
                            break;
                        }
                        break;
                    case 3649301:
                        if (KN.equals(x8.f28357b)) {
                            c10 = 4;
                            break;
                        }
                        break;
                }
                switch (c10) {
                    case 0:
                        return com.bytedance.sdk.openadsdk.vv.LbE.TYPE_2G;
                    case 1:
                        return com.bytedance.sdk.openadsdk.vv.LbE.TYPE_3G;
                    case 2:
                        return com.bytedance.sdk.openadsdk.vv.LbE.TYPE_4G;
                    case 3:
                        return com.bytedance.sdk.openadsdk.vv.LbE.TYPE_5G;
                    case 4:
                        return com.bytedance.sdk.openadsdk.vv.LbE.TYPE_WIFI;
                    default:
                        return com.bytedance.sdk.openadsdk.vv.LbE.TYPE_UNKNOWN;
                }
            }

            @Override // com.bytedance.sdk.openadsdk.vv.Ry
            public void tU() {
                Ry.this.ISU.zJ(true);
                if (Ry.this.jOT != null) {
                    Ry.this.jOT.Ry();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.vv.Ry
            public void Ry(JSONObject jSONObject2) {
                if (jSONObject2 == null) {
                    jSONObject2 = new JSONObject();
                }
                try {
                    JSONObject jSONObject3 = new JSONObject();
                    jSONObject3.put("is_new_playable", 1);
                    if (Ry.this.zJ.Bi()) {
                        jSONObject3.put("is_pre_render", 1);
                    }
                    jSONObject2.put("pag_json_data", jSONObject3.toString());
                } catch (JSONException e10) {
                    AC.Ry("PlayableManager", e10.getMessage());
                }
                com.bytedance.sdk.openadsdk.LbE.zJ.tU(Ry.this.zJ, Ry.this.jC, "playable_track", jSONObject2);
            }

            @Override // com.bytedance.sdk.openadsdk.vv.Ry
            public void Ry(int i10, String str) {
                Ry.this.AC = false;
                if (i10 == 2 || i10 == 3 || i10 == 4) {
                    Ry.this.Ry(2, i10);
                } else if (i10 == 5) {
                    Ry.this.Ry(3, i10);
                } else {
                    Ry.this.Ry(1, 0);
                }
            }
        });
        this.BOt = Ry2;
        Ry2.ISU(this.QM).QlQ(com.bytedance.sdk.openadsdk.common.tU.Ry(FtF.Ry())).tU(com.bytedance.sdk.openadsdk.common.tU.QlQ()).Ry(com.bytedance.sdk.openadsdk.common.tU.Ry()).LbE(com.bytedance.sdk.openadsdk.common.tU.LbE()).zJ(jSONObject).zJ(pIU.jOT(this.zJ)).LbE(true).Ry(z10).zJ(false).Ry(pIU.ri(this.zJ)).tU(pIU.ri(this.zJ)).Ry("sdkEdition", com.bytedance.sdk.openadsdk.common.tU.zJ()).QlQ(pIU.KN(this.zJ)).KN(this.jC);
        this.BOt.Ry(com.bytedance.sdk.openadsdk.vv.QlQ.tU(this.tU));
        Set<String> jOT = this.BOt.jOT();
        final WeakReference weakReference = new WeakReference(this.BOt);
        for (String str : jOT) {
            if (!"subscribe_app_ad".equals(str) && !"adInfo".equals(str) && !"webview_time_track".equals(str) && !"download_app_ad".equals(str) && (Ry = this.ISU.Ry()) != null) {
                Ry.Ry(str, new com.bytedance.sdk.component.Ry.QlQ<JSONObject, JSONObject>() { // from class: com.bytedance.sdk.openadsdk.vv.Ry.Ry.4
                    @Override // com.bytedance.sdk.component.Ry.QlQ
                    public JSONObject Ry(JSONObject jSONObject2, KN kn2) {
                        try {
                            jC jCVar = (jC) weakReference.get();
                            if (jCVar == null) {
                                return null;
                            }
                            return jCVar.LbE(Ry(), jSONObject2);
                        } catch (Throwable unused2) {
                            return null;
                        }
                    }
                });
            }
        }
    }

    public boolean KN() {
        iy iyVar = this.ISU;
        if (iyVar != null) {
            return iyVar.QlQ();
        }
        return false;
    }

    public void LbE() {
        jC jCVar = this.BOt;
        if (jCVar != null) {
            jCVar.xD();
        }
        com.bytedance.sdk.component.QM.LbE lbE = this.Ry;
        if (lbE != null) {
            lbE.AC();
        }
        iy iyVar = this.ISU;
        if (iyVar != null) {
            iyVar.jOT();
        }
        this.Ry = null;
    }

    public boolean QlQ() {
        return this.yN;
    }

    public void tU() {
        jC jCVar;
        if (!this.f10986kj.get() || (jCVar = this.BOt) == null) {
            return;
        }
        jCVar.zJ(true);
    }

    public static void Ry(vv vvVar, JSONObject jSONObject) {
        if (jSONObject == null || vvVar == null || !pIU.tU(vvVar) || !vvVar.KR()) {
            return;
        }
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("is_new_playable", 1);
            jSONObject.put("pag_json_data", jSONObject2.toString());
        } catch (JSONException unused) {
        }
    }

    public void tU(boolean z10) {
        jC jCVar = this.BOt;
        if (jCVar != null) {
            jCVar.QlQ(z10);
        }
    }

    private void Ry(FrameLayout frameLayout) {
        com.bytedance.sdk.component.QM.LbE lbE = new com.bytedance.sdk.component.QM.LbE(this.tU);
        this.Ry = lbE;
        lbE.f_();
        this.Ry.setLayerType(2, null);
        this.Ry.setVisibility(4);
        this.Ry.setBackgroundColor(-16777216);
        this.Ry.setEnabled(true);
        this.Ry.setTag(this.jC);
        this.Ry.setMaterialMeta(this.zJ.kf());
        this.Ry.setLandingPage(true);
        frameLayout.addView(this.Ry, new FrameLayout.LayoutParams(-1, -1));
        BOt bOt = new BOt(this.tU);
        this.pjf = bOt;
        bOt.Ry(this.zJ, this.jC, this.FtF);
        frameLayout.addView(this.pjf, new FrameLayout.LayoutParams(-1, -1));
        if (this.zJ.poV()) {
            jOT jot = new jOT(this.tU);
            this.KN = jot;
            jot.tU();
            frameLayout.addView(this.KN, new FrameLayout.LayoutParams(-1, -1));
        }
    }

    private void Ry(int i10) {
        HashMap hashMap = new HashMap();
        hashMap.put("click_scence", 3);
        this.ISU = new iy(this.tU);
        this.ISU.tU(this.Ry).Ry(this.zJ).zJ(this.zJ.FKK()).LbE(this.zJ.Cn()).tU(i10).QlQ(this.zJ.HPA()).Ry(this.Ry).tU(this.jC).Ry(hashMap).Ry(new com.bytedance.sdk.openadsdk.LbE.FtF(3, this.jC, this.zJ));
    }

    public void zJ() {
        jC jCVar;
        if (!this.f10986kj.get() || (jCVar = this.BOt) == null) {
            return;
        }
        jCVar.zJ(false);
    }

    public void Ry(boolean z10, QlQ qlQ) {
        this.jOT = qlQ;
        this.BOt.tU(z10);
        com.bytedance.sdk.openadsdk.core.yN.zJ.Ry.Ry().tU(this.zJ);
        this.Ry.a_(this.QM);
        jC jCVar = this.BOt;
        if (jCVar != null) {
            jCVar.KN(com.bytedance.sdk.openadsdk.core.yN.zJ.Ry.Ry().Ry(this.zJ));
            this.BOt.jC(this.QM);
        }
    }

    public void Ry() {
        boolean z10;
        jOT jot;
        if (this.f10986kj.getAndSet(true)) {
            return;
        }
        FrameLayout frameLayout = this.QlQ;
        if (frameLayout != null) {
            frameLayout.setVisibility(0);
        }
        if (!this.fzd && (jot = this.KN) != null) {
            jot.tU(this.zJ, this.LbE);
            jC jCVar = this.BOt;
            if (jCVar != null) {
                jCVar.iy();
            }
            z10 = true;
        } else {
            this.BOt.zJ(true);
            z10 = false;
        }
        if (this.BOt != null) {
            JSONObject jSONObject = new JSONObject();
            try {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("webview_state", this.BOt.MC());
                jSONObject2.put("has_loading", z10);
                jSONObject2.put("is_new_playable", 1);
                jSONObject.put("pag_json_data", jSONObject2.toString());
                jSONObject.put("playable_event", "start_show_plb");
            } catch (Throwable unused) {
            }
            com.bytedance.sdk.openadsdk.LbE.zJ.tU(this.zJ, this.jC, "playable_track", jSONObject);
            this.BOt.KN(com.bytedance.sdk.openadsdk.core.yN.zJ.Ry.Ry().Ry(this.zJ));
        }
        this.Ry.setVisibility(0);
    }

    public void Ry(final int i10, final int i11) {
        jC jCVar;
        InterfaceC0263Ry interfaceC0263Ry;
        if (this.fzd) {
            return;
        }
        this.fzd = true;
        if (i10 == 2) {
            this.yN = true;
            this.BOt.Ry(3);
        } else if (i10 == 1) {
            this.yN = true;
            this.BOt.Ry(2);
        } else if (i10 == 3) {
            this.yN = true;
            this.BOt.Ry(4);
        } else if (i10 == 0) {
            this.BOt.Ry(1);
        }
        if (this.yN && (interfaceC0263Ry = this.ACI) != null) {
            interfaceC0263Ry.Ry();
        }
        if (this.f10986kj.get() && (jCVar = this.BOt) != null) {
            jCVar.zJ(true);
        }
        jOT jot = this.KN;
        if (jot != null) {
            jot.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.vv.Ry.Ry.7
                @Override // java.lang.Runnable
                public void run() {
                    if (Ry.this.yN) {
                        Ry.this.pjf.setVisibility(0);
                        Ry.this.Ry(true);
                    }
                    Ry.this.KN.zJ();
                    if (Ry.this.f10986kj.get()) {
                        JSONObject jSONObject = new JSONObject();
                        try {
                            JSONObject jSONObject2 = new JSONObject();
                            jSONObject2.put("remove_loading_page_type", i10);
                            jSONObject2.put("remove_loading_page_reason", i11);
                            jSONObject2.put("playable_url", Ry.this.QM);
                            jSONObject2.put(IronSourceConstants.EVENTS_DURATION, Ry.this.KN.getDisplayDuration());
                            jSONObject2.put("is_new_playable", 1);
                            jSONObject.put("pag_json_data", jSONObject2.toString());
                            jSONObject.put("playable_event", "remove_loading_page");
                        } catch (Throwable unused) {
                        }
                        com.bytedance.sdk.openadsdk.LbE.zJ.tU(Ry.this.zJ, Ry.this.jC, "playable_track", jSONObject);
                    }
                }
            });
        }
    }

    public void Ry(boolean z10) {
        jC jCVar = this.BOt;
        if (jCVar != null) {
            jCVar.Ry(z10);
        }
    }

    public void Ry(com.bytedance.sdk.openadsdk.core.tU.Ry ry) {
        this.FtF = ry;
        jOT jot = this.KN;
        if (jot != null && jot.getDownloadButton() != null) {
            com.bytedance.sdk.openadsdk.core.QlQ.jC downloadButton = this.KN.getDownloadButton();
            downloadButton.setOnClickListener(ry);
            downloadButton.setOnTouchListener(ry);
        }
        BOt bOt = this.pjf;
        if (bOt != null) {
            bOt.setClickListener(ry);
        }
    }

    public void Ry(InterfaceC0263Ry interfaceC0263Ry) {
        this.ACI = interfaceC0263Ry;
    }

    public void Ry(com.bytedance.sdk.openadsdk.core.yN.LbE.tU tUVar) {
        iy iyVar = this.ISU;
        if (iyVar != null) {
            iyVar.Ry(tUVar);
        }
    }
}
