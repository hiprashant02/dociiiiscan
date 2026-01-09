package com.bytedance.sdk.openadsdk.core.jC;

import android.content.Context;
import android.webkit.WebSettings;
import android.webkit.WebView;
import com.bytedance.sdk.component.adexpress.theme.ThemeStatusBroadcastReceiver;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.core.iy;
import com.bytedance.sdk.openadsdk.core.model.vv;
import com.bytedance.sdk.openadsdk.utils.kV;
import com.bytedance.sdk.openadsdk.utils.qi;
import com.bytedance.sdk.openadsdk.utils.xD;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class pIU extends com.bytedance.sdk.component.adexpress.QlQ.Ry {
    private String AC;
    private volatile int ACI;
    private JSONObject BOt;
    private vv.Ry FtF;
    private Context ISU;
    com.bytedance.sdk.openadsdk.utils.Ry KN;
    private com.bytedance.sdk.openadsdk.core.model.vv QM;
    private final Runnable eJ;
    private final Map<String, com.bytedance.sdk.openadsdk.ACI.Ry.Ry.KN> fzd;
    private String jC;
    private com.bytedance.sdk.openadsdk.LbE.LbE.QlQ jOT;

    /* renamed from: kj  reason: collision with root package name */
    private iy f10860kj;
    private com.bytedance.sdk.component.adexpress.tU.ISU pjf;

    /* renamed from: ri  reason: collision with root package name */
    private final com.bytedance.sdk.component.jC.jC f10861ri;
    private BOt vv;
    private com.bytedance.sdk.openadsdk.LbE.jOT yN;

    public pIU(Context context, com.bytedance.sdk.component.adexpress.tU.yN yNVar, ThemeStatusBroadcastReceiver themeStatusBroadcastReceiver, com.bytedance.sdk.openadsdk.LbE.LbE.QlQ qlQ, com.bytedance.sdk.openadsdk.core.model.vv vvVar) {
        super(context, yNVar, themeStatusBroadcastReceiver);
        this.fzd = Collections.synchronizedMap(new HashMap());
        this.ACI = 0;
        this.f10861ri = new com.bytedance.sdk.component.jC.jC("webviewrender_template") { // from class: com.bytedance.sdk.openadsdk.core.jC.pIU.1
            @Override // java.lang.Runnable
            public void run() {
                if (((com.bytedance.sdk.component.adexpress.QlQ.Ry) pIU.this).QlQ.get()) {
                    return;
                }
                if ((pIU.this.QM instanceof com.bytedance.sdk.openadsdk.core.model.ri) && ((com.bytedance.sdk.openadsdk.core.model.ri) pIU.this.QM).rN()) {
                    pIU.this.tU(true);
                }
                pIU piu = pIU.this;
                piu.BOt = piu.jOT().zJ();
                pIU piu2 = pIU.this;
                piu2.Ry(piu2.BOt);
                if (pIU.this.ACI == 0) {
                    pIU.this.FtF();
                }
                com.bytedance.sdk.openadsdk.core.fzd.zJ().post(pIU.this.eJ);
            }
        };
        this.eJ = new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.jC.pIU.2
            @Override // java.lang.Runnable
            public void run() {
                if (!((com.bytedance.sdk.component.adexpress.QlQ.Ry) pIU.this).QlQ.get() && pIU.this.pjf != null) {
                    pIU.this.AC();
                    pIU piu = pIU.this;
                    pIU.super.Ry(piu.pjf);
                }
            }
        };
        if (this.zJ == null) {
            return;
        }
        this.ISU = context;
        this.jC = yNVar.LbE();
        this.QM = vvVar;
        this.jOT = qlQ;
        themeStatusBroadcastReceiver.Ry(this);
        FtF();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ACI() {
        com.bytedance.sdk.component.QM.LbE lbE = this.zJ;
        if (lbE == null || lbE.getWebView() == null || this.ACI == 2) {
            return;
        }
        this.AC = Ry(this.QM);
        this.zJ.setDisplayZoomControls(false);
        Ry(kV.Ry(this.AC));
        yN();
        iy iyVar = new iy(this.ISU);
        this.f10860kj = iyVar;
        iyVar.LbE(true);
        fzd();
        this.ACI = 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void FtF() {
        if (this.zJ.getWebView() != null && qi.QlQ()) {
            ACI();
            return;
        }
        this.ACI = 1;
        qi.Ry(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.jC.pIU.3
            @Override // java.lang.Runnable
            public void run() {
                pIU.this.ACI();
            }
        });
    }

    public void AC() {
        iy iyVar;
        com.bytedance.sdk.component.QM.LbE lbE = this.zJ;
        if (lbE != null && lbE.getWebView() != null && (iyVar = this.f10860kj) != null) {
            iyVar.tU(this.zJ).Ry(this.QM).zJ(this.QM.FKK()).LbE(this.QM.Cn()).tU(xD.Ry(this.jC)).QlQ(this.QM.HPA()).Ry(this).Ry(this.BOt).Ry(this.zJ).Ry(this.jOT);
        }
    }

    public void fzd() {
        com.bytedance.sdk.component.QM.LbE lbE = this.zJ;
        if (lbE != null && lbE.getWebView() != null) {
            this.zJ.setBackgroundColor(0);
            this.zJ.setBackgroundResource(17170445);
            Ry(this.zJ);
            if (Ry() != null) {
                this.yN = new com.bytedance.sdk.openadsdk.LbE.jOT(this.QM, Ry().getWebView()).Ry(false);
            }
            this.yN.Ry(this.jOT);
            BOt bOt = new BOt(this.ISU, this.f10860kj, this.QM, this.yN, jOT());
            this.vv = bOt;
            this.zJ.setWebViewClient(bOt);
            this.zJ.setWebChromeClient(new com.bytedance.sdk.openadsdk.core.widget.Ry.LbE(this.f10860kj, this.yN));
            com.bytedance.sdk.component.adexpress.QlQ.QlQ.Ry().Ry(this.zJ, this.f10860kj);
        }
    }

    public BOt kj() {
        return this.vv;
    }

    @Override // com.bytedance.sdk.component.adexpress.theme.Ry
    public void onThemeChanged(int i10) {
        if (this.f10860kj == null) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("status", i10);
        } catch (JSONException unused) {
        }
        this.f10860kj.Ry("themeChange", jSONObject);
    }

    public iy pjf() {
        return this.f10860kj;
    }

    public void yN() {
        com.bytedance.sdk.openadsdk.core.model.vv vvVar = this.QM;
        if (vvVar != null && vvVar.cm() != null) {
            this.FtF = this.QM.cm();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.bytedance.sdk.component.adexpress.QlQ.Ry
    public void BOt() {
        super.BOt();
        com.bytedance.sdk.openadsdk.utils.Ry ry = this.KN;
        if (ry != null) {
            ry.tU(this);
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.QlQ.Ry
    public void ISU() {
        iy iyVar = this.f10860kj;
        if (iyVar == null) {
            return;
        }
        iyVar.Ry("expressWebviewRecycle", (JSONObject) null);
    }

    @Override // com.bytedance.sdk.component.adexpress.QlQ.Ry
    public void KN() {
        if (Ry() == null) {
            return;
        }
        try {
            Ry().getWebView().resumeTimers();
        } catch (Exception unused) {
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.QlQ.Ry
    public void LbE() {
        if (this.QlQ.get()) {
            return;
        }
        super.LbE();
        iy iyVar = this.f10860kj;
        if (iyVar != null) {
            iyVar.tU();
            this.f10860kj.jOT();
            this.f10860kj = null;
        }
        com.bytedance.sdk.openadsdk.LbE.jOT jot = this.yN;
        if (jot != null) {
            jot.zJ(false);
        }
        com.bytedance.sdk.openadsdk.core.fzd.zJ().removeCallbacks(this.eJ);
        this.fzd.clear();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.bytedance.sdk.component.adexpress.QlQ.Ry
    public void QM() {
        super.QM();
        com.bytedance.sdk.openadsdk.utils.Ry QlQ = com.bytedance.sdk.openadsdk.core.kj.Ry().QlQ();
        this.KN = QlQ;
        QlQ.Ry(this);
    }

    @Override // com.bytedance.sdk.component.adexpress.QlQ.Ry
    public void jC() {
        super.jC();
        if (this.f10860kj == null) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("expressShow", true);
            this.f10860kj.Ry("expressShow", jSONObject);
        } catch (Exception unused) {
        }
    }

    public void tU(int i10) {
        if (this.f10860kj == null) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("zoom_type", i10);
            this.f10860kj.Ry("expressAdViewWillZoom", jSONObject);
        } catch (JSONException e10) {
            com.bytedance.sdk.component.utils.AC.Ry("TTAD.WebViewRender", e10.getMessage());
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.QlQ.Ry, com.bytedance.sdk.component.adexpress.tU.LbE
    public int zJ() {
        return this.QM.VgX();
    }

    private void zJ(boolean z10) {
        if (this.f10860kj != null && this.zJ != null) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("adVisible", z10);
                this.f10860kj.Ry("expressAdShow", jSONObject);
            } catch (Exception unused) {
            }
        }
    }

    public static String Ry(com.bytedance.sdk.openadsdk.core.model.vv vvVar) {
        return com.bytedance.sdk.component.adexpress.Ry.tU.tU.LbE((vvVar == null || !vvVar.wb()) ? null : "v3");
    }

    @Override // com.bytedance.sdk.component.adexpress.QlQ.Ry, com.bytedance.sdk.component.adexpress.tU.LbE
    public void Ry(com.bytedance.sdk.component.adexpress.tU.ISU isu) {
        this.pjf = isu;
        qi.tU(this.f10861ri);
    }

    public static boolean tU(String str) {
        return "banner_call".equals(str) || "banner_ad".equals(str) || "slide_banner_ad".equals(str) || "banner_ad_landingpage".equals(str);
    }

    private void Ry(com.bytedance.sdk.component.QM.LbE lbE) {
        if (lbE == null) {
            return;
        }
        try {
            com.bytedance.sdk.openadsdk.core.widget.Ry.zJ.Ry(this.ISU).Ry(false).Ry(lbE.getWebView());
            lbE.setVerticalScrollBarEnabled(false);
            lbE.setHorizontalScrollBarEnabled(false);
            com.bytedance.sdk.openadsdk.core.widget.Ry.zJ.Ry(lbE);
            lbE.BOt();
            lbE.setUserAgentString(com.bytedance.sdk.openadsdk.utils.FtF.Ry(lbE.getWebView(), (int) BuildConfig.VERSION_CODE));
            lbE.setMixedContentMode(0);
            lbE.setJavaScriptEnabled(true);
            lbE.setJavaScriptCanOpenWindowsAutomatically(true);
            lbE.setDomStorageEnabled(true);
            lbE.setDatabaseEnabled(true);
            lbE.setAllowFileAccess(false);
            lbE.setSupportZoom(true);
            lbE.setBuiltInZoomControls(true);
            lbE.setLayoutAlgorithm(WebSettings.LayoutAlgorithm.NARROW_COLUMNS);
            lbE.setUseWideViewPort(true);
            lbE.setCacheMode(-1);
        } catch (Exception e10) {
            com.bytedance.sdk.component.utils.AC.Ry("TTAD.WebViewRender", e10.toString());
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.QlQ.Ry
    public com.bytedance.sdk.component.QM.LbE Ry() {
        return this.zJ;
    }

    @Override // com.bytedance.sdk.component.adexpress.QlQ.Ry
    public void Ry(int i10) {
        if (i10 == this.LbE) {
            return;
        }
        this.LbE = i10;
        zJ(i10 == 0);
    }

    @Override // com.bytedance.sdk.component.adexpress.QlQ.Ry, com.bytedance.sdk.component.adexpress.tU.jOT
    public void Ry(com.bytedance.sdk.component.adexpress.tU.fzd fzdVar) {
        super.Ry(fzdVar);
        if (this.tU) {
            com.bytedance.sdk.component.utils.ISU.tU().postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.jC.pIU.4
                @Override // java.lang.Runnable
                public void run() {
                    WebView webView = ((com.bytedance.sdk.component.adexpress.QlQ.Ry) pIU.this).zJ.getWebView();
                    if (webView != null) {
                        webView.resumeTimers();
                    }
                }
            }, 2000L);
        }
    }
}
