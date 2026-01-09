package com.bytedance.sdk.openadsdk.component.reward.Ry;

import android.graphics.Bitmap;
import android.net.Uri;
import android.net.http.SslError;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import android.webkit.DownloadListener;
import android.webkit.SslErrorHandler;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import c4.b;
import com.box.androidsdk.content.models.BoxEvent;
import com.bykv.vk.openvk.preload.falconx.loader.ILoader;
import com.bykv.vk.openvk.preload.geckox.model.WebResourceResponseModel;
import com.bytedance.sdk.component.QM.LbE;
import com.bytedance.sdk.component.adexpress.LbE.BOt;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.LbE.zJ;
import com.bytedance.sdk.openadsdk.core.iy;
import com.bytedance.sdk.openadsdk.core.model.pIU;
import com.bytedance.sdk.openadsdk.core.qi;
import com.bytedance.sdk.openadsdk.core.tU.tU;
import com.bytedance.sdk.openadsdk.core.tU.zJ;
import com.bytedance.sdk.openadsdk.core.widget.Ry.KN;
import com.bytedance.sdk.openadsdk.utils.DeviceUtils;
import com.bytedance.sdk.openadsdk.utils.uV;
import com.bytedance.sdk.openadsdk.utils.xD;
import com.ironsource.b9;
import com.microsoft.identity.client.internal.MsalUtils;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class ACI implements com.bytedance.sdk.openadsdk.AC.ISU {
    private final String AC;
    private com.bytedance.sdk.component.QM.LbE ACI;
    private ILoader FBi;
    private boolean FGr;
    private com.bytedance.sdk.component.QM.LbE FtF;
    private long Fyd;
    private View Gn;
    protected String LbE;
    private com.bytedance.sdk.openadsdk.core.widget.Ry.QlQ MC;
    private com.bytedance.sdk.openadsdk.common.yN MSB;
    private boolean OgT;
    com.bytedance.sdk.openadsdk.LbE.jOT QlQ;
    iy Ry;
    private com.bytedance.sdk.openadsdk.common.LbE Un;
    private float VgX;
    private KN.Ry WI;
    private boolean YrO;
    private boolean ZRY;

    /* renamed from: bi  reason: collision with root package name */
    private long f10807bi;
    private boolean cD;

    /* renamed from: cm  reason: collision with root package name */
    private boolean f10808cm;
    private boolean eJ;
    private final boolean fzd;
    protected com.bytedance.sdk.openadsdk.LbE.LbE.QlQ jC;
    private final com.bytedance.sdk.openadsdk.core.model.vv jOT;

    /* renamed from: ka  reason: collision with root package name */
    private String f10809ka;

    /* renamed from: kj  reason: collision with root package name */
    private int f10810kj;

    /* renamed from: kp  reason: collision with root package name */
    private boolean f10811kp;
    private int nvZ;
    private boolean pIU;
    private int pjf;
    private String qH;
    private View qv;
    iy tU;
    private final com.bytedance.sdk.openadsdk.component.reward.Ry.Ry uV;
    private float utO;

    /* renamed from: wb  reason: collision with root package name */
    private boolean f10815wb;
    private boolean xD;
    private int yN;
    protected boolean zJ = true;
    private boolean vv = false;

    /* renamed from: ri  reason: collision with root package name */
    private final AtomicBoolean f10813ri = new AtomicBoolean(true);
    int KN = 0;
    String ISU = "";
    boolean QM = false;
    private SparseArray<zJ.Ry> iy = new SparseArray<>();
    private boolean gM = true;
    private float kV = -1.0f;

    /* renamed from: qi  reason: collision with root package name */
    private float f10812qi = -1.0f;
    private boolean NpP = false;
    private long Jl = -1;
    private volatile int HVo = 0;
    private int FQj = -1;
    private volatile int pNK = 0;

    /* renamed from: rn  reason: collision with root package name */
    private volatile int f10814rn = 0;
    private long fEc = 0;
    public boolean BOt = false;
    private int sI = -1;

    /* loaded from: classes.dex */
    public interface LbE {
        void Ry(WebView webView, int i10);

        void Ry(WebView webView, String str);

        void Ry(WebView webView, String str, Bitmap bitmap);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class tU implements com.bytedance.sdk.openadsdk.AC.Ry {
        private final View Ry;

        public tU(View view) {
            this.Ry = view;
        }

        @Override // com.bytedance.sdk.openadsdk.AC.Ry
        public int Ry() {
            int i10;
            View view = this.Ry;
            if (view != null) {
                i10 = view.getMeasuredHeight();
            } else {
                i10 = -1;
            }
            if (i10 <= 0) {
                return uV.LbE(com.bytedance.sdk.openadsdk.core.FtF.Ry());
            }
            return i10;
        }

        @Override // com.bytedance.sdk.openadsdk.AC.Ry
        public int tU() {
            int i10;
            View view = this.Ry;
            if (view != null) {
                i10 = view.getMeasuredWidth();
            } else {
                i10 = -1;
            }
            if (i10 <= 0) {
                return uV.zJ(com.bytedance.sdk.openadsdk.core.FtF.Ry());
            }
            return i10;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class zJ implements com.bytedance.sdk.openadsdk.AC.QM {
        private final com.bytedance.sdk.component.QM.LbE Ry;

        @Override // com.bytedance.sdk.openadsdk.AC.QM
        public void Ry() {
            com.bytedance.sdk.component.QM.LbE lbE = this.Ry;
            if (lbE == null) {
                return;
            }
            lbE.jOT();
        }

        @Override // com.bytedance.sdk.openadsdk.AC.QM
        public void tU() {
            com.bytedance.sdk.component.QM.LbE lbE = this.Ry;
            if (lbE == null) {
                return;
            }
            lbE.fzd();
        }

        private zJ(com.bytedance.sdk.component.QM.LbE lbE) {
            this.Ry = lbE;
        }
    }

    public ACI(com.bytedance.sdk.openadsdk.component.reward.Ry.Ry ry) {
        this.uV = ry;
        this.jOT = ry.tU;
        this.AC = ry.QlQ;
        this.fzd = ry.LbE;
    }

    static /* synthetic */ int FtF(ACI aci) {
        int i10 = aci.HVo;
        aci.HVo = i10 + 1;
        return i10;
    }

    private void Fyd() {
        this.tU.Ry("showPlayableEndCardOverlay", (JSONObject) null);
        this.uV.YrO.sendEmptyMessageDelayed(600, 1000L);
        this.uV.YrO.postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.component.reward.Ry.ACI.5
            @Override // java.lang.Runnable
            public void run() {
                ACI.this.Jl();
            }
        }, 1000L);
        com.bytedance.sdk.openadsdk.utils.AC ac2 = this.uV.jM;
        if (ac2 != null) {
            ac2.Ry(0L);
        }
    }

    private com.bytedance.sdk.openadsdk.LbE.LbE.QlQ HVo() {
        int i10;
        String str;
        if (pIU.ISU(this.jOT)) {
            i10 = 3;
        } else {
            i10 = 2;
        }
        if (this.fzd) {
            str = "rewarded_video";
        } else {
            str = "fullscreen_interstitial_ad";
        }
        return new com.bytedance.sdk.openadsdk.LbE.FtF(i10, str, this.jOT);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Jl() {
        this.f10808cm = true;
        this.OgT = false;
        this.uV.YrO.removeMessages(600);
        this.uV.YrO.removeMessages(700);
        this.uV.YrO.removeMessages(900);
        this.uV.xD.LbE(false);
        this.uV.vv.set(true);
        this.uV.sI.kj();
        this.jOT.gf();
        if (!this.jOT.gf() && xD.jC(pIU.Ry(this.jOT))) {
            View BOt = this.uV.NpP.BOt();
            View.OnClickListener onClickListener = (View.OnClickListener) BOt.getTag(BOt.getId());
            if (onClickListener != null) {
                Ry ry = new Ry(this.uV, BOt, onClickListener);
                BOt.setOnClickListener(ry);
                BOt.setOnTouchListener(ry);
            }
        }
    }

    static /* synthetic */ int fzd(ACI aci) {
        int i10 = aci.pNK;
        aci.pNK = i10 + 1;
        return i10;
    }

    static /* synthetic */ int pjf(ACI aci) {
        int i10 = aci.f10814rn;
        aci.f10814rn = i10 + 1;
        return i10;
    }

    public boolean MC() {
        return this.OgT;
    }

    public boolean MSB() {
        iy iyVar = this.Ry;
        if (iyVar == null) {
            return false;
        }
        return iyVar.jC();
    }

    public boolean NpP() {
        if (this.eJ && this.f10813ri.get()) {
            return true;
        }
        return false;
    }

    public boolean YrO() {
        return this.BOt;
    }

    public boolean cD() {
        return this.f10808cm;
    }

    public boolean cm() {
        com.bytedance.sdk.component.QM.LbE lbE = this.FtF;
        if (lbE != null && lbE.getWebView() != null) {
            return false;
        }
        return true;
    }

    public void uV() {
        uV.Ry((View) this.ACI, 8);
    }

    public void wb() {
        com.bytedance.sdk.openadsdk.LbE.jOT jot = this.QlQ;
        if (jot != null) {
            jot.QlQ();
        }
    }

    public void xD() {
        uV.Ry((View) this.FtF, 0);
        uV.Ry((View) this.ACI, 8);
    }

    public iy AC() {
        return this.Ry;
    }

    public boolean ACI() {
        return this.f10813ri.get();
    }

    public com.bytedance.sdk.component.QM.LbE BOt() {
        return this.FtF;
    }

    public boolean FtF() {
        String str = this.LbE;
        if (str == null) {
            return false;
        }
        try {
            return Uri.parse(str).getQueryParameterNames().contains("show_landingpage");
        } catch (Exception unused) {
            return false;
        }
    }

    public String Gn() {
        return this.LbE;
    }

    public void QM() {
        this.Ry.Ry("showPlayableEndCardOverlay", (JSONObject) null);
        this.uV.YrO.sendEmptyMessageDelayed(600, 1000L);
        this.uV.YrO.postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.component.reward.Ry.ACI.6
            @Override // java.lang.Runnable
            public void run() {
                ACI.this.Jl();
            }
        }, 1000L);
        com.bytedance.sdk.openadsdk.utils.AC ac2 = this.uV.jM;
        if (ac2 != null) {
            ac2.Ry(0L);
        }
    }

    public void VgX() {
        com.bytedance.sdk.openadsdk.LbE.LbE.QlQ qlQ = this.jC;
        if (qlQ != null) {
            qlQ.jC();
        }
    }

    public void bi() {
        com.bytedance.sdk.openadsdk.LbE.LbE.QlQ qlQ = this.jC;
        if (qlQ != null) {
            qlQ.ISU();
        }
    }

    public void eJ() {
        com.bytedance.sdk.component.QM.LbE lbE = this.FtF;
        if (lbE != null) {
            lbE.jOT();
        }
        com.bytedance.sdk.component.QM.LbE lbE2 = this.ACI;
        if (lbE2 != null) {
            lbE2.jOT();
        }
        if (this.Jl > 0) {
            this.Fyd += SystemClock.elapsedRealtime() - this.Jl;
            this.Jl = 0L;
        }
        iy iyVar = this.Ry;
        if (iyVar != null) {
            iyVar.tU(false);
            tU(this.Ry, false);
            Ry(this.Ry, true, false);
        }
        if (this.tU == null || !pIU.jC(this.jOT)) {
            return;
        }
        this.tU.tU(false);
        tU(this.tU, false);
        Ry(this.tU, true, false);
    }

    public com.bytedance.sdk.openadsdk.LbE.jOT fzd() {
        return this.QlQ;
    }

    public boolean gM() {
        return this.QM;
    }

    public void iy() {
        com.bytedance.sdk.openadsdk.LbE.jOT jot = this.QlQ;
        if (jot != null) {
            jot.Ry(System.currentTimeMillis());
        }
    }

    public com.bytedance.sdk.component.QM.LbE jOT() {
        return this.ACI;
    }

    public void kV() {
        com.bytedance.sdk.openadsdk.LbE.LbE.QlQ qlQ = this.jC;
        if (qlQ != null) {
            qlQ.zJ();
            this.jC.LbE();
        }
    }

    public void kj() {
        b Jl;
        if (pIU.QlQ(this.jOT)) {
            com.bytedance.sdk.openadsdk.core.model.vv vvVar = this.jOT;
            if (vvVar != null && (Jl = vvVar.Jl()) != null) {
                this.LbE = Jl.a();
            }
        } else {
            this.LbE = pIU.yN(this.jOT);
        }
        String Ry2 = Ry(this.LbE, this.jOT, this.yN, this.pjf, this.f10810kj);
        this.LbE = Ry2;
        if (TextUtils.isEmpty(Ry2)) {
            return;
        }
        this.f10815wb = this.LbE.contains("use_second_endcard=1");
    }

    public void kp() {
        com.bytedance.sdk.component.QM.LbE lbE = this.FtF;
        if (lbE != null) {
            lbE.QM();
        }
        com.bytedance.sdk.component.QM.LbE lbE2 = this.ACI;
        if (lbE2 != null) {
            lbE2.QM();
        }
        if (this.Jl == 0) {
            this.Jl = SystemClock.elapsedRealtime();
        }
        iy iyVar = this.Ry;
        if (iyVar != null) {
            iyVar.BOt();
            com.bytedance.sdk.component.QM.LbE lbE3 = this.FtF;
            if (lbE3 != null) {
                if (lbE3.getVisibility() == 0) {
                    this.Ry.tU(true);
                    tU(this.Ry, true);
                    Ry(this.Ry, false, true);
                    if (pIU.BOt(this.jOT) && !this.f10808cm && this.uV.tU.gf()) {
                        QM();
                    }
                } else {
                    this.Ry.tU(false);
                    tU(this.Ry, false);
                    Ry(this.Ry, true, false);
                }
            }
        }
        if (this.tU != null && pIU.jC(this.jOT)) {
            this.tU.BOt();
            com.bytedance.sdk.component.QM.LbE lbE4 = this.ACI;
            if (lbE4 != null) {
                if (lbE4.getVisibility() == 0) {
                    this.tU.tU(true);
                    tU(this.tU, true);
                    Ry(this.tU, false, true);
                    if (!this.f10808cm && this.uV.tU.gf()) {
                        Fyd();
                    }
                } else {
                    this.tU.tU(false);
                    tU(this.tU, false);
                    Ry(this.tU, true, false);
                }
            }
        }
        com.bytedance.sdk.openadsdk.LbE.jOT jot = this.QlQ;
        if (jot != null) {
            jot.ISU();
        }
    }

    public int pIU() {
        return this.KN;
    }

    public void pjf() {
        com.bytedance.sdk.component.QM.LbE lbE = this.FtF;
        if (lbE != null) {
            qi.Ry(lbE.getWebView());
        }
        com.bytedance.sdk.component.QM.LbE lbE2 = this.ACI;
        if (lbE2 != null) {
            qi.Ry(lbE2.getWebView());
        }
        long j10 = this.Fyd;
        boolean z10 = false;
        if (j10 > 0) {
            if (this.Jl > 0) {
                this.Fyd = j10 + (SystemClock.elapsedRealtime() - this.Jl);
            }
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("endcard_overlay_render_type", com.bytedance.sdk.openadsdk.core.model.vv.zJ(this.jOT) ? 7 : 0);
            } catch (Throwable unused) {
            }
            com.bytedance.sdk.openadsdk.LbE.zJ.Ry(this.uV.tU, this.AC, "second_endcard_duration", jSONObject, this.Fyd);
        }
        this.FtF = null;
        if (this.jC != null && !com.bytedance.sdk.openadsdk.core.model.FtF.LbE(this.jOT) && !com.bytedance.sdk.openadsdk.core.model.FtF.QlQ(this.jOT) && !com.bytedance.sdk.openadsdk.core.model.vv.zJ(this.jOT)) {
            this.jC.Ry(true);
            this.jC.AC();
        }
        iy iyVar = this.Ry;
        if (iyVar != null) {
            iyVar.jOT();
        }
        iy iyVar2 = this.tU;
        if (iyVar2 != null) {
            iyVar2.jOT();
        }
        com.bytedance.sdk.openadsdk.LbE.jOT jot = this.QlQ;
        if (jot != null) {
            if (this.jOT.NpP() || pIU.ISU(this.jOT)) {
                z10 = true;
            }
            jot.zJ(z10);
        }
        DeviceUtils.AudioInfoReceiver.tU(this);
    }

    public void qi() {
        com.bytedance.sdk.openadsdk.LbE.LbE.QlQ qlQ = this.jC;
        if (qlQ != null) {
            qlQ.BOt();
        }
    }

    public String qv() {
        return this.ISU;
    }

    public void ri() {
        com.bytedance.sdk.openadsdk.LbE.LbE.QlQ qlQ = this.jC;
        if (qlQ != null) {
            qlQ.QM();
        }
        com.bytedance.sdk.openadsdk.LbE.jOT jot = this.QlQ;
        if (jot != null) {
            jot.jC();
        }
    }

    public boolean utO() {
        return com.bytedance.sdk.openadsdk.core.model.vv.zJ(this.jOT) ? this.f10815wb && !this.cD && this.uV.MSB.AC() : this.f10815wb && !this.cD && this.f10813ri.get() && this.eJ;
    }

    public boolean vv() {
        return this.eJ;
    }

    public iy yN() {
        return this.tU;
    }

    public void ISU() {
        b Jl = this.jOT.Jl();
        if (Jl == null) {
            return;
        }
        String a10 = Jl.a();
        this.f10809ka = a10;
        if (TextUtils.isEmpty(a10)) {
            return;
        }
        this.f10809ka = Ry(this.f10809ka, this.jOT, this.yN, this.pjf, this.f10810kj);
        this.ACI.setWebViewClient(new com.bytedance.sdk.openadsdk.core.widget.Ry.QlQ(com.bytedance.sdk.openadsdk.core.FtF.Ry(), this.tU, this.jOT.FKK(), this.QlQ, this.jOT.NpP() || pIU.ISU(this.jOT)) { // from class: com.bytedance.sdk.openadsdk.component.reward.Ry.ACI.3
            @Override // com.bytedance.sdk.openadsdk.core.widget.Ry.QlQ, android.webkit.WebViewClient
            public void onPageFinished(WebView webView, String str) {
                super.onPageFinished(webView, str);
                com.bytedance.sdk.openadsdk.LbE.LbE.QlQ qlQ = ACI.this.jC;
                if (qlQ != null) {
                    qlQ.KN();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.widget.Ry.QlQ, android.webkit.WebViewClient
            public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
                super.onPageStarted(webView, str, bitmap);
                com.bytedance.sdk.openadsdk.LbE.LbE.QlQ qlQ = ACI.this.jC;
                if (qlQ != null) {
                    qlQ.QlQ();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.widget.Ry.QlQ, android.webkit.WebViewClient
            public void onReceivedError(WebView webView, int i10, String str, String str2) {
                if (ACI.this.Ry(str2)) {
                    return;
                }
                ACI.this.f10811kp = false;
                ACI aci = ACI.this;
                aci.KN = i10;
                aci.ISU = str;
                if (aci.jC != null) {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("code", i10);
                        jSONObject.put("msg", str);
                        ACI.this.jC.Ry(jSONObject);
                    } catch (JSONException unused) {
                    }
                }
                super.onReceivedError(webView, i10, str, str2);
            }

            @Override // com.bytedance.sdk.openadsdk.core.widget.Ry.QlQ, android.webkit.WebViewClient
            public void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
                if (webResourceRequest != null && webResourceRequest.isForMainFrame()) {
                    ACI.this.f10811kp = false;
                    if (webResourceResponse != null) {
                        ACI.this.KN = webResourceResponse.getStatusCode();
                        ACI.this.ISU = "onReceivedHttpError";
                    }
                }
                if (ACI.this.jC != null) {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        if (webResourceResponse != null) {
                            jSONObject.put("code", webResourceResponse.getStatusCode());
                            jSONObject.put("msg", webResourceResponse.getReasonPhrase());
                        }
                        ACI.this.jC.Ry(jSONObject);
                    } catch (JSONException unused) {
                    }
                }
                if (webResourceRequest != null) {
                    super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.widget.Ry.QlQ, android.webkit.WebViewClient
            public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
                if (webResourceRequest == null || webResourceRequest.getUrl() == null || !ACI.this.Ry(webResourceRequest.getUrl().toString())) {
                    ACI.this.f10811kp = false;
                    if (ACI.this.jC != null) {
                        try {
                            JSONObject jSONObject = new JSONObject();
                            if (webResourceError != null) {
                                jSONObject.put("code", webResourceError.getErrorCode());
                                jSONObject.put("msg", webResourceError.getDescription());
                            }
                            ACI.this.jC.Ry(jSONObject);
                        } catch (JSONException unused) {
                        }
                    }
                    if (webResourceError != null) {
                        ACI.this.KN = webResourceError.getErrorCode();
                        ACI.this.ISU = String.valueOf(webResourceError.getDescription());
                    }
                    if (webResourceRequest == null) {
                        return;
                    }
                    super.onReceivedError(webView, webResourceRequest, webResourceError);
                }
            }
        });
        this.ACI.setWebChromeClient(new com.bytedance.sdk.openadsdk.core.widget.Ry.LbE(this.tU, this.QlQ) { // from class: com.bytedance.sdk.openadsdk.component.reward.Ry.ACI.4
            @Override // com.bytedance.sdk.openadsdk.core.widget.Ry.LbE, android.webkit.WebChromeClient
            public void onProgressChanged(WebView webView, int i10) {
                super.onProgressChanged(webView, i10);
                if (ACI.this.uV.ISU && ACI.this.uV.f10824ka != null) {
                    ACI.this.uV.f10824ka.Ry(webView, i10, ACI.this.WI);
                }
            }
        });
        com.bytedance.sdk.openadsdk.utils.vv.Ry(this.ACI, this.f10809ka);
        this.f10811kp = true;
    }

    public void KN() {
        if (TextUtils.isEmpty(com.bytedance.sdk.openadsdk.core.model.vv.Ry(this.uV.cD, this.jOT))) {
            com.bytedance.sdk.openadsdk.core.model.vv vvVar = this.jOT;
            if (vvVar != null && !vvVar.Vm() && this.FBi == null && FtF()) {
                this.qH = this.jOT.LM();
                this.FBi = com.bytedance.sdk.openadsdk.ISU.tU.Ry().tU();
                int Ry2 = com.bytedance.sdk.openadsdk.ISU.tU.Ry().Ry(this.FBi, this.qH);
                this.nvZ = Ry2;
                this.FQj = Ry2 > 0 ? 2 : 0;
                if (!TextUtils.isEmpty(this.qH)) {
                    com.bytedance.sdk.openadsdk.LbE.jOT jot = this.QlQ;
                    if (jot != null) {
                        jot.Ry(this.FQj);
                    }
                    zJ.Ry.Ry(this.fEc, this.jOT, "landingpage_endcard", this.FBi, this.qH);
                }
            }
            if ((TextUtils.isEmpty(this.LbE) || !this.LbE.contains("play.google.com/store")) && !com.bytedance.sdk.openadsdk.core.model.FtF.KN(this.jOT) && !com.bytedance.sdk.openadsdk.core.model.FtF.QlQ(this.jOT)) {
                if (this.zJ) {
                    if (this.FtF != null && !TextUtils.isEmpty(this.LbE) && com.bytedance.sdk.openadsdk.core.model.vv.tU(this.jOT)) {
                        if (this.ZRY) {
                            return;
                        }
                        String str = this.LbE + "&is_pre_render=1";
                        com.bytedance.sdk.openadsdk.LbE.jOT jot2 = this.QlQ;
                        if (jot2 != null) {
                            jot2.LbE();
                        }
                        if (pIU.ISU(this.jOT)) {
                            com.bytedance.sdk.openadsdk.core.yN.zJ.Ry.Ry().tU(this.jOT);
                        }
                        com.bytedance.sdk.openadsdk.utils.vv.Ry(this.FtF, str);
                        this.uV.Gn.Ry(str);
                        this.ZRY = true;
                        return;
                    } else if (com.bytedance.sdk.openadsdk.core.model.vv.zJ(this.jOT)) {
                        this.uV.MSB.zJ();
                        return;
                    } else {
                        return;
                    }
                }
                return;
            }
            this.QM = true;
        }
    }

    public void QlQ() {
        if (pIU.QlQ(this.jOT)) {
            return;
        }
        KN();
    }

    public void jC() {
        if (this.FtF == null) {
            return;
        }
        this.f10813ri.set(this.f10811kp);
        if (this.ACI.getVisibility() == 0 && this.f10811kp) {
            Fyd();
            return;
        }
        this.uV.xD.zJ(false);
        this.uV.Gn.ISU(jC.zJ);
        Ry(this.Ry, true, false);
        tU(this.Ry, false);
        Ry(this.Ry, false);
        this.FtF.AC();
        if (this.f10811kp) {
            this.ACI.setVisibility(0);
            Ry(this.tU, this.uV.HVo, true);
            tU(this.tU, true);
            Ry(this.tU, true);
            this.uV.YrO.removeMessages(600);
            com.bytedance.sdk.openadsdk.component.reward.Ry.Ry ry = this.uV;
            if (!ry.uV.zJ(ry.sI)) {
                this.uV.sI.qv();
            }
        } else {
            if (this.uV.Gn.Ry()) {
                this.uV.Gn.Ry(5);
            }
            this.uV.uV.LbE();
            com.bytedance.sdk.openadsdk.component.reward.Ry.Ry ry2 = this.uV;
            ry2.jM.Ry(ry2.jC);
        }
        this.OgT = true;
    }

    public boolean LbE() {
        return this.cD;
    }

    void tU() {
        com.bytedance.sdk.openadsdk.common.yN yNVar;
        this.qv = this.uV.f10823cm.findViewById(16908290);
        com.bytedance.sdk.openadsdk.component.reward.Ry.Ry ry = this.uV;
        boolean z10 = ry.ISU;
        this.xD = z10;
        if (z10 && (yNVar = this.MSB) != null) {
            this.FtF = yNVar.LbE();
        } else {
            com.bytedance.sdk.component.QM.LbE lbE = (com.bytedance.sdk.component.QM.LbE) ry.MC.findViewById(com.bytedance.sdk.openadsdk.utils.fzd.fzd);
            this.FtF = lbE;
            if (lbE != null && com.bytedance.sdk.openadsdk.core.model.vv.tU(this.jOT)) {
                this.FtF.f_();
            } else {
                uV.Ry((View) this.FtF, 8);
            }
        }
        com.bytedance.sdk.component.QM.LbE lbE2 = (com.bytedance.sdk.component.QM.LbE) this.uV.MC.findViewById(com.bytedance.sdk.openadsdk.utils.fzd.pjf);
        this.ACI = lbE2;
        if (lbE2 != null && pIU.ISU(this.jOT) && pIU.jC(this.jOT)) {
            this.ACI.f_();
            this.ACI.setDisplayZoomControls(false);
        } else {
            uV.Ry((View) this.ACI, 8);
        }
        com.bytedance.sdk.component.QM.LbE lbE3 = this.FtF;
        if (lbE3 != null) {
            lbE3.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.bytedance.sdk.openadsdk.component.reward.Ry.ACI.1
                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public void onGlobalLayout() {
                    if (ACI.this.FtF != null && ACI.this.FtF.getViewTreeObserver() != null) {
                        ACI.this.FtF.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                        int measuredWidth = ACI.this.FtF.getMeasuredWidth();
                        int measuredHeight = ACI.this.FtF.getMeasuredHeight();
                        if (ACI.this.FtF.getVisibility() == 0) {
                            ACI.this.Ry(measuredWidth, measuredHeight);
                        }
                    }
                }
            });
        }
        com.bytedance.sdk.component.QM.LbE lbE4 = this.ACI;
        if (lbE4 != null) {
            lbE4.setLandingPage(true);
            this.ACI.setTag(pIU.ISU(this.jOT) ? this.AC : "landingpage_endcard");
            this.ACI.setWebViewClient(new LbE.Ry());
            this.ACI.setMaterialMeta(this.jOT.kf());
        }
    }

    public boolean zJ() {
        return this.YrO;
    }

    public void LbE(boolean z10) {
        if (this.Ry == null || this.uV.f10823cm.isFinishing()) {
            return;
        }
        this.uV.Gn.QlQ(z10);
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("endcard_mute", z10);
            this.Ry.Ry("volumeChange", jSONObject);
        } catch (Exception unused) {
        }
    }

    public void QlQ(boolean z10) {
        this.cD = true;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("endcard_overlay_render_type", com.bytedance.sdk.openadsdk.core.model.vv.zJ(this.jOT) ? 7 : 0);
        } catch (Throwable unused) {
        }
        com.bytedance.sdk.openadsdk.LbE.zJ.tU(this.jOT, this.AC, "use_second_endcard", jSONObject);
        this.Jl = SystemClock.elapsedRealtime();
        try {
            if (!com.bytedance.sdk.openadsdk.core.model.vv.zJ(this.jOT)) {
                this.Ry.Ry("click_endcard_close", (JSONObject) null);
            } else if (z10) {
                this.uV.MSB.jC();
                com.bytedance.sdk.openadsdk.LbE.zJ.tU(this.jOT, this.AC, "endcard_close_skip", jSONObject);
            }
        } catch (Exception unused2) {
        }
        com.bytedance.sdk.openadsdk.component.reward.Ry.Ry ry = this.uV;
        ry.jM.Ry(ry.jC);
    }

    public void zJ(boolean z10) {
        tU(this.Ry, z10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class Ry extends com.bytedance.sdk.openadsdk.core.tU.Ry implements tU.Ry {
        private final com.bytedance.sdk.openadsdk.component.reward.Ry.Ry Ry;
        private final View tU;
        private final View.OnClickListener zJ;

        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public Ry(com.bytedance.sdk.openadsdk.component.reward.Ry.Ry r5, android.view.View r6, android.view.View.OnClickListener r7) {
            /*
                r4 = this;
                android.app.Activity r0 = r5.f10823cm
                com.bytedance.sdk.openadsdk.core.model.vv r1 = r5.tU
                java.lang.String r2 = r5.QlQ
                boolean r3 = r5.LbE
                if (r3 == 0) goto Lc
                r3 = 7
                goto Ld
            Lc:
                r3 = 5
            Ld:
                r4.<init>(r0, r1, r2, r3)
                r4.Ry = r5
                r4.tU = r6
                r4.zJ = r7
                java.util.HashMap r6 = new java.util.HashMap
                r6.<init>()
                java.lang.String r7 = "close_auto_click"
                java.lang.Boolean r0 = java.lang.Boolean.TRUE
                r6.put(r7, r0)
                r7 = 2
                java.lang.Integer r7 = java.lang.Integer.valueOf(r7)
                java.lang.String r0 = "click_scence"
                r6.put(r0, r7)
                r4.Ry(r6)
                com.bytedance.sdk.openadsdk.component.reward.Ry.LbE r5 = r5.qv
                com.bytedance.sdk.openadsdk.ACI.Ry.Ry.KN r5 = r5.zJ()
                r4.Ry(r5)
                r4.Ry(r4)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.component.reward.Ry.ACI.Ry.<init>(com.bytedance.sdk.openadsdk.component.reward.Ry.Ry, android.view.View, android.view.View$OnClickListener):void");
        }

        @Override // com.bytedance.sdk.openadsdk.core.tU.Ry, com.bytedance.sdk.openadsdk.core.tU.tU, com.bytedance.sdk.openadsdk.core.tU.zJ
        public void Ry(View view, float f10, float f11, float f12, float f13, SparseArray<zJ.Ry> sparseArray, boolean z10) {
            if (((com.bytedance.sdk.openadsdk.core.tU.tU) this).KN.gf()) {
                this.zJ.onClick(view);
                this.tU.setOnTouchListener(null);
                this.tU.setOnClickListener(this.zJ);
                return;
            }
            super.Ry(view, f10, f11, f12, f13, sparseArray, z10);
            this.Ry.f10830wb.c_();
        }

        @Override // com.bytedance.sdk.openadsdk.core.tU.tU.Ry
        public void Ry(View view, int i10) {
            this.tU.setOnTouchListener(null);
            this.tU.setOnClickListener(this.zJ);
        }
    }

    public void Ry() {
        if (this.pIU) {
            return;
        }
        this.pIU = true;
        com.bytedance.sdk.openadsdk.component.reward.Ry.Ry ry = this.uV;
        this.yN = ry.FBi;
        this.f10810kj = ry.f10829rn;
        this.pjf = ry.fEc;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        tU();
        this.fEc = SystemClock.elapsedRealtime() - elapsedRealtime;
    }

    public void Ry(String str, final com.bytedance.sdk.openadsdk.core.yN.LbE.tU tUVar) {
        Ry(str, new LbE() { // from class: com.bytedance.sdk.openadsdk.component.reward.Ry.ACI.12
            @Override // com.bytedance.sdk.openadsdk.component.reward.Ry.ACI.LbE
            public void Ry(WebView webView, String str2) {
                if (ACI.this.uV.f10823cm.isFinishing()) {
                    return;
                }
                ACI.this.uV.Gn.tU(ACI.this.ACI());
            }

            @Override // com.bytedance.sdk.openadsdk.component.reward.Ry.ACI.LbE
            public void Ry(WebView webView, String str2, Bitmap bitmap) {
                if (ACI.this.NpP || !pIU.ACI(ACI.this.uV.tU)) {
                    return;
                }
                ACI.this.NpP = true;
                ACI.this.uV.Gn.Ry(ACI.this.uV.KN, ACI.this.uV.tU, ACI.this.uV.tU.LqB());
                if (!pIU.jC(ACI.this.jOT)) {
                    ACI.this.uV.YrO.sendEmptyMessageDelayed(600, ACI.this.uV.Gn.QM() * 1000);
                }
                ACI.this.uV.Gn.BOt();
                ACI.this.uV.f10830wb.jOT();
            }

            @Override // com.bytedance.sdk.openadsdk.component.reward.Ry.ACI.LbE
            public void Ry(WebView webView, int i10) {
                try {
                    if (!pIU.ACI(ACI.this.uV.tU) || !ACI.this.uV.tU.poV() || ACI.this.uV.f10823cm.isFinishing()) {
                        if (!ACI.this.uV.ISU || ACI.this.uV.f10824ka == null) {
                            return;
                        }
                        ACI.this.uV.f10824ka.Ry(webView, i10, ACI.this.WI);
                        return;
                    }
                    ACI.this.uV.Gn.zJ(i10);
                } catch (Exception unused) {
                }
            }
        });
        if (pIU.ACI(this.uV.tU)) {
            Ry(this.ACI);
            this.uV.Gn.Ry(new DownloadListener() { // from class: com.bytedance.sdk.openadsdk.component.reward.Ry.ACI.13
                @Override // android.webkit.DownloadListener
                public void onDownloadStart(String str2, String str3, String str4, String str5, long j10) {
                    ACI.this.uV.qv.tU();
                    com.bytedance.sdk.openadsdk.core.yN.LbE.tU tUVar2 = tUVar;
                    if (tUVar2 != null) {
                        tUVar2.LbE();
                    }
                }
            });
        }
        com.bytedance.sdk.openadsdk.component.reward.Ry.Ry ry = this.uV;
        ry.Gn.zJ(ry.Un);
        Ry(new DownloadListener() { // from class: com.bytedance.sdk.openadsdk.component.reward.Ry.ACI.14
            @Override // android.webkit.DownloadListener
            public void onDownloadStart(String str2, String str3, String str4, String str5, long j10) {
                ACI.this.uV.qv.tU();
                com.bytedance.sdk.openadsdk.core.yN.LbE.tU tUVar2 = tUVar;
                if (tUVar2 != null) {
                    tUVar2.LbE();
                }
            }
        });
    }

    public void Ry(com.bytedance.sdk.openadsdk.AC.QlQ qlQ, String str, final com.bytedance.sdk.openadsdk.core.yN.LbE.tU tUVar) {
        if (this.FtF == null) {
            return;
        }
        HashMap hashMap = new HashMap();
        if (pIU.ISU(this.jOT)) {
            hashMap.put("click_scence", 3);
        } else {
            hashMap.put("click_scence", 2);
        }
        this.jC = HVo();
        iy iyVar = new iy(this.uV.f10823cm);
        this.Ry = iyVar;
        iyVar.Ry(this.uV.f10830wb);
        String HPA = this.jOT.HPA();
        this.Ry.tU(this.FtF).Ry(this.jOT).zJ(this.jOT.FKK()).LbE(this.jOT.Cn()).tU(this.jOT.LqB() ? 7 : 5).Ry(new tU(this.FtF)).QlQ(HPA).Ry(this.FtF).tU(FtF() ? "landingpage_endcard" : str).Ry(hashMap).Ry(this.jC).Ry(new com.bytedance.sdk.openadsdk.core.widget.KN() { // from class: com.bytedance.sdk.openadsdk.component.reward.Ry.ACI.16
            @Override // com.bytedance.sdk.openadsdk.core.widget.KN
            public void Ry() {
                if (ACI.this.MC != null) {
                    ACI.this.MC.tU();
                }
                com.bytedance.sdk.openadsdk.core.yN.LbE.tU tUVar2 = tUVar;
                if (tUVar2 != null) {
                    tUVar2.LbE();
                }
            }
        }).Ry(new iy.Ry() { // from class: com.bytedance.sdk.openadsdk.component.reward.Ry.ACI.15
            @Override // com.bytedance.sdk.openadsdk.core.iy.Ry
            public void Ry() {
                ACI.this.Jl();
            }
        });
        HashMap hashMap2 = new HashMap();
        if (pIU.jC(this.jOT)) {
            hashMap2.put("click_scence", 2);
        }
        iy iyVar2 = new iy(this.uV.f10823cm);
        this.tU = iyVar2;
        iyVar2.Ry(this.uV.f10830wb);
        iy QlQ = this.tU.tU(this.ACI).Ry(this.jOT).zJ(this.jOT.FKK()).LbE(this.jOT.Cn()).tU(this.jOT.LqB() ? 7 : 5).Ry(new tU(this.ACI)).Ry(this.ACI).QlQ(HPA);
        if (FtF()) {
            str = "landingpage_endcard";
        }
        QlQ.tU(str).Ry(hashMap2).Ry(this.jC).Ry(new com.bytedance.sdk.openadsdk.core.widget.KN() { // from class: com.bytedance.sdk.openadsdk.component.reward.Ry.ACI.18
            @Override // com.bytedance.sdk.openadsdk.core.widget.KN
            public void Ry() {
                if (ACI.this.MC != null) {
                    ACI.this.MC.tU();
                }
            }
        }).Ry(new iy.Ry() { // from class: com.bytedance.sdk.openadsdk.component.reward.Ry.ACI.17
            @Override // com.bytedance.sdk.openadsdk.core.iy.Ry
            public void Ry() {
                ACI.this.Jl();
            }
        });
        this.Ry.Ry(new zJ(this.FtF));
        this.tU.Ry(new zJ(this.ACI));
        this.Ry.Ry(this.uV.NpP.BOt()).Ry(this.uV.Un).Ry(qlQ).Ry(this.uV.Gn.jOT()).Ry(new com.bytedance.sdk.openadsdk.AC.tU() { // from class: com.bytedance.sdk.openadsdk.component.reward.Ry.ACI.19
            @Override // com.bytedance.sdk.openadsdk.AC.tU
            public void Ry(boolean z10, int i10, String str2) {
                if (z10) {
                    ACI aci = ACI.this;
                    aci.BOt = true;
                    if (aci.FGr) {
                        ACI.this.FGr = false;
                        ACI aci2 = ACI.this;
                        aci2.Ry(aci2.uV.HVo, true);
                    }
                }
                if (!com.bytedance.sdk.openadsdk.core.model.vv.LbE(ACI.this.uV.tU) || pIU.ISU(ACI.this.uV.tU)) {
                    return;
                }
                ACI.this.Ry(z10, i10, str2);
            }

            @Override // com.bytedance.sdk.openadsdk.AC.tU
            public void Ry() {
                ACI.this.YrO = true;
                ACI.this.uV.NpP.BOt().performClick();
            }
        });
        this.Ry.QlQ(this.f10815wb);
        this.tU.Ry(this.uV.NpP.BOt()).Ry(new com.bytedance.sdk.openadsdk.AC.tU() { // from class: com.bytedance.sdk.openadsdk.component.reward.Ry.ACI.2
            @Override // com.bytedance.sdk.openadsdk.AC.tU
            public void Ry(boolean z10, int i10, String str2) {
            }

            @Override // com.bytedance.sdk.openadsdk.AC.tU
            public void Ry() {
                ACI.this.YrO = true;
                ACI.this.uV.NpP.BOt().performClick();
            }
        });
    }

    public void tU(int i10) {
        uV.Ry((View) this.FtF, i10);
        com.bytedance.sdk.component.QM.LbE lbE = this.FtF;
        if (lbE != null) {
            uV.Ry((View) lbE.getWebView(), i10);
        }
        if (this.FtF != null && (this.jOT.NpP() || pIU.ISU(this.jOT))) {
            this.FtF.setLandingPage(true);
            this.FtF.setTag(pIU.ISU(this.jOT) ? this.AC : "landingpage_endcard");
            this.FtF.setMaterialMeta(this.jOT.kf());
        }
        if (i10 == 0 && pIU.jC(this.jOT)) {
            ISU();
        }
    }

    public void KN(boolean z10) {
        this.OgT = z10;
    }

    public void tU(boolean z10) {
        Ry(this.Ry, z10);
    }

    public void tU(iy iyVar, boolean z10) {
        try {
            this.uV.Gn.LbE(z10);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("viewStatus", z10 ? 1 : 0);
            iyVar.Ry(b9.g.V, jSONObject);
        } catch (Exception unused) {
        }
    }

    public void Ry(int i10, int i11) {
        if (this.Ry == null || this.uV.f10823cm.isFinishing()) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("width", i10);
            jSONObject.put("height", i11);
            this.Ry.Ry("resize", jSONObject);
        } catch (Exception e10) {
            Log.e("TTAD.RFWVM", "", e10);
        }
    }

    public void Ry(boolean z10) {
        this.zJ = z10;
    }

    private static String Ry(String str, com.bytedance.sdk.openadsdk.core.model.vv vvVar, int i10, int i11, int i12) {
        String str2;
        String str3;
        float Kk = vvVar.Kk();
        if (!TextUtils.isEmpty(str)) {
            if (i10 == 1) {
                if (str.contains(MsalUtils.QUERY_STRING_SYMBOL)) {
                    str3 = str + "&";
                } else {
                    str3 = str + MsalUtils.QUERY_STRING_SYMBOL;
                }
                str = str3 + "orientation=portrait";
            }
            if (str.contains(MsalUtils.QUERY_STRING_SYMBOL)) {
                str2 = str + "&";
            } else {
                str2 = str + MsalUtils.QUERY_STRING_SYMBOL;
            }
            str = str2 + "height=" + i11 + "&width=" + i12 + "&aspect_ratio=" + Kk;
        }
        return !pIU.ISU(vvVar) ? com.bytedance.sdk.openadsdk.utils.LbE.Ry(str) : str;
    }

    public void Ry(com.bytedance.sdk.openadsdk.common.yN yNVar) {
        this.MSB = yNVar;
    }

    public void Ry(float f10) {
        uV.Ry(this.FtF, f10);
    }

    public void Ry(iy iyVar, boolean z10) {
        if (this.Ry == null || this.uV.f10823cm.isFinishing()) {
            return;
        }
        iyVar.tU(z10);
    }

    private void Ry(String str, final LbE lbE) {
        com.bytedance.sdk.component.QM.LbE lbE2;
        com.bytedance.sdk.component.QM.LbE lbE3 = this.FtF;
        if (lbE3 != null && lbE3.getWebView() != null) {
            com.bytedance.sdk.openadsdk.LbE.jOT Ry2 = new com.bytedance.sdk.openadsdk.LbE.jOT(this.jOT, this.FtF.getWebView(), new com.bytedance.sdk.openadsdk.LbE.BOt() { // from class: com.bytedance.sdk.openadsdk.component.reward.Ry.ACI.7
                @Override // com.bytedance.sdk.openadsdk.LbE.BOt
                public void Ry(int i10) {
                    if (!TextUtils.isEmpty(ACI.this.qH)) {
                        zJ.Ry.Ry(ACI.this.nvZ, ACI.this.HVo, ACI.this.f10814rn, ACI.this.pNK - ACI.this.f10814rn, ACI.this.jOT, "landingpage_endcard", i10);
                    }
                }
            }, this.FQj).Ry(true);
            this.QlQ = Ry2;
            this.WI = Ry2.Ry;
            Ry2.Ry(FtF() ? "landingpage_endcard" : str);
            this.QlQ.tU(this.AC);
            this.QlQ.tU(true);
            this.FtF.getWebView().setOnScrollChangeListener(new View.OnScrollChangeListener() { // from class: com.bytedance.sdk.openadsdk.component.reward.Ry.ACI.8
                @Override // android.view.View.OnScrollChangeListener
                public void onScrollChange(View view, int i10, int i11, int i12, int i13) {
                    com.bytedance.sdk.openadsdk.LbE.jOT jot = ACI.this.QlQ;
                    if (jot != null) {
                        jot.tU(i11);
                    }
                }
            });
            jC jCVar = this.uV.Gn;
            if (jCVar != null) {
                this.QlQ.Ry(jCVar.LbE());
            }
            com.bytedance.sdk.openadsdk.common.LbE Ry3 = xD.Ry(this.jOT, this.FtF, this.uV.f10823cm, this.AC);
            this.Un = Ry3;
            if (Ry3 != null) {
                if (FtF()) {
                    str = "landingpage_endcard";
                }
                Ry3.Ry(str);
            }
            if (FtF()) {
                xD.Ry(this.jOT, this.FtF);
            }
            com.bytedance.sdk.openadsdk.core.widget.Ry.QlQ qlQ = new com.bytedance.sdk.openadsdk.core.widget.Ry.QlQ(com.bytedance.sdk.openadsdk.core.FtF.Ry(), this.Ry, this.jOT.FKK(), this.Un, this.QlQ, this.jOT.NpP() || pIU.ISU(this.jOT)) { // from class: com.bytedance.sdk.openadsdk.component.reward.Ry.ACI.9
                @Override // com.bytedance.sdk.openadsdk.core.widget.Ry.QlQ, android.webkit.WebViewClient
                public void onPageFinished(WebView webView, String str2) {
                    super.onPageFinished(webView, str2);
                    ACI.this.ZRY = false;
                    ACI.this.eJ = true;
                    if (ACI.this.uV.f10827qi.utO()) {
                        View BOt = ACI.this.uV.NpP.BOt();
                        if (BOt instanceof com.bytedance.sdk.openadsdk.core.QlQ.LbE) {
                            ((com.bytedance.sdk.openadsdk.core.QlQ.LbE) BOt).setImageResource(com.bytedance.sdk.component.utils.vv.LbE(ACI.this.uV.cD, "tt_skip_btn"));
                        }
                    }
                    DeviceUtils.AudioInfoReceiver.Ry(ACI.this);
                    ACI.this.sI = DeviceUtils.ISU();
                    com.bytedance.sdk.openadsdk.LbE.LbE.QlQ qlQ2 = ACI.this.jC;
                    if (qlQ2 != null) {
                        qlQ2.KN();
                    }
                    ACI.this.uV.Gn.tU(str2);
                    LbE lbE4 = lbE;
                    if (lbE4 != null) {
                        lbE4.Ry(webView, str2);
                    }
                }

                @Override // com.bytedance.sdk.openadsdk.core.widget.Ry.QlQ, android.webkit.WebViewClient
                public void onPageStarted(WebView webView, String str2, Bitmap bitmap) {
                    super.onPageStarted(webView, str2, bitmap);
                    com.bytedance.sdk.openadsdk.LbE.LbE.QlQ qlQ2 = ACI.this.jC;
                    if (qlQ2 != null) {
                        qlQ2.QlQ();
                    }
                    LbE lbE4 = lbE;
                    if (lbE4 != null) {
                        lbE4.Ry(webView, str2, bitmap);
                    }
                }

                @Override // com.bytedance.sdk.openadsdk.core.widget.Ry.QlQ, android.webkit.WebViewClient
                public void onReceivedError(WebView webView, int i10, String str2, String str3) {
                    super.onReceivedError(webView, i10, str2, str3);
                }

                @Override // com.bytedance.sdk.openadsdk.core.widget.Ry.QlQ, android.webkit.WebViewClient
                public void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
                    ACI.this.uV.Gn.Ry(webResourceRequest.isForMainFrame(), webResourceRequest.getUrl().toString(), webResourceResponse.getStatusCode());
                    if (webResourceRequest.getUrl() != null) {
                        Log.i("TTAD.RFWVM", "onReceivedHttpError:url =" + webResourceRequest.getUrl().toString());
                    }
                    if (webResourceRequest.isForMainFrame()) {
                        ACI.this.f10813ri.set(false);
                        ACI.this.ZRY = false;
                        ACI.this.KN = webResourceResponse.getStatusCode();
                        ACI.this.ISU = "onReceivedHttpError";
                    }
                    if (ACI.this.jC != null) {
                        try {
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("code", webResourceResponse.getStatusCode());
                            jSONObject.put("msg", webResourceResponse.getReasonPhrase());
                            ACI.this.jC.Ry(jSONObject);
                        } catch (JSONException unused) {
                        }
                    }
                    super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
                }

                @Override // com.bytedance.sdk.openadsdk.core.widget.Ry.QlQ, android.webkit.WebViewClient
                public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
                    super.onReceivedSslError(webView, sslErrorHandler, sslError);
                }

                @Override // com.bytedance.sdk.openadsdk.core.widget.Ry.QlQ, android.webkit.WebViewClient
                public WebResourceResponse shouldInterceptRequest(WebView webView, String str2) {
                    if (!pIU.ISU(ACI.this.jOT)) {
                        try {
                            if (TextUtils.isEmpty(ACI.this.qH)) {
                                return super.shouldInterceptRequest(webView, str2);
                            }
                            ACI.fzd(ACI.this);
                            WebResourceResponseModel Ry4 = com.bytedance.sdk.openadsdk.ISU.tU.Ry().Ry(ACI.this.FBi, ACI.this.qH, str2);
                            if (Ry4 != null && Ry4.getWebResourceResponse() != null) {
                                ACI.pjf(ACI.this);
                                return Ry4.getWebResourceResponse();
                            }
                            if (Ry4 != null && Ry4.getMsg() == 2) {
                                ACI.FtF(ACI.this);
                            }
                            return super.shouldInterceptRequest(webView, str2);
                        } catch (Throwable th2) {
                            com.bytedance.sdk.component.utils.AC.Ry("TTAD.RFWVM", "shouldInterceptRequest url error", th2);
                            return super.shouldInterceptRequest(webView, str2);
                        }
                    }
                    long currentTimeMillis = System.currentTimeMillis();
                    WebResourceResponse Ry5 = com.bytedance.sdk.openadsdk.core.yN.zJ.Ry.Ry().Ry(ACI.this.jOT.Jl().K(), pIU.yN(ACI.this.jOT), str2);
                    long currentTimeMillis2 = System.currentTimeMillis();
                    if (ACI.this.jC != null) {
                        BOt.Ry Ry6 = com.bytedance.sdk.component.adexpress.LbE.BOt.Ry(str2);
                        int i10 = Ry5 != null ? 1 : 2;
                        if (Ry6 == BOt.Ry.HTML) {
                            ACI.this.jC.Ry(str2, currentTimeMillis, currentTimeMillis2, i10);
                        } else if (Ry6 == BOt.Ry.JS) {
                            ACI.this.jC.tU(str2, currentTimeMillis, currentTimeMillis2, i10);
                        }
                    }
                    return Ry5 != null ? Ry5 : super.shouldInterceptRequest(webView, str2);
                }

                @Override // com.bytedance.sdk.openadsdk.core.widget.Ry.QlQ, android.webkit.WebViewClient
                public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
                    super.onReceivedError(webView, webResourceRequest, webResourceError);
                    if (webResourceError != null && webResourceRequest != null && webResourceRequest.getUrl() != null) {
                        Log.i("TTAD.RFWVM", "onReceivedError WebResourceError : description=" + ((Object) webResourceError.getDescription()) + "  url =" + webResourceRequest.getUrl().toString());
                    }
                    if (webResourceRequest == null || webResourceRequest.getUrl() == null || !ACI.this.Ry(webResourceRequest.getUrl().toString())) {
                        if (webResourceError != null && webResourceRequest != null && webResourceRequest.isForMainFrame()) {
                            ACI.this.uV.Gn.Ry(webResourceError.getErrorCode(), String.valueOf(webResourceError.getDescription()), String.valueOf(webResourceRequest.getUrl()));
                        }
                        if (webResourceRequest == null || webResourceRequest.isForMainFrame()) {
                            ACI.this.f10813ri.set(false);
                            ACI.this.ZRY = false;
                        }
                        if (ACI.this.jC != null) {
                            try {
                                JSONObject jSONObject = new JSONObject();
                                if (webResourceError != null) {
                                    jSONObject.put("code", webResourceError.getErrorCode());
                                    jSONObject.put("msg", webResourceError.getDescription());
                                }
                                ACI.this.jC.Ry(jSONObject);
                            } catch (JSONException unused) {
                            }
                        }
                        if (webResourceError != null) {
                            ACI.this.KN = webResourceError.getErrorCode();
                            ACI.this.ISU = String.valueOf(webResourceError.getDescription());
                        }
                    }
                }

                @Override // com.bytedance.sdk.openadsdk.core.widget.Ry.QlQ, android.webkit.WebViewClient
                public WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
                    try {
                        return shouldInterceptRequest(webView, webResourceRequest.getUrl().toString());
                    } catch (Throwable th2) {
                        com.bytedance.sdk.component.utils.AC.Ry("TTAD.RFWVM", "shouldInterceptRequest error1", th2);
                        return super.shouldInterceptRequest(webView, webResourceRequest);
                    }
                }
            };
            this.MC = qlQ;
            this.FtF.setWebViewClient(qlQ);
            this.MC.Ry(this.jOT);
            this.MC.Ry(this.fzd ? "rewarded_video" : "fullscreen_interstitial_ad");
            if (this.jOT.NpP() && (lbE2 = this.FtF) != null && lbE2.getWebView() != null) {
                this.FtF.getWebView().setOnTouchListener(new View.OnTouchListener() { // from class: com.bytedance.sdk.openadsdk.component.reward.Ry.ACI.10
                    private final int tU = com.bytedance.sdk.openadsdk.core.FtF.tU();

                    @Override // android.view.View.OnTouchListener
                    public boolean onTouch(View view, MotionEvent motionEvent) {
                        int i10;
                        int i11;
                        int i12;
                        int i13;
                        com.bytedance.sdk.openadsdk.LbE.jOT jot = ACI.this.QlQ;
                        if (jot != null) {
                            jot.Ry(motionEvent);
                        }
                        if (ACI.this.Un != null) {
                            ACI.this.Un.Ry(motionEvent);
                        }
                        try {
                            int actionMasked = motionEvent.getActionMasked();
                            if (actionMasked == 0) {
                                ACI.this.gM = true;
                                ACI.this.iy = new SparseArray();
                                ACI.this.utO = motionEvent.getRawX();
                                ACI.this.VgX = motionEvent.getRawY();
                                ACI.this.f10807bi = System.currentTimeMillis();
                                try {
                                    long landingPageClickBegin = ACI.this.FtF.getLandingPageClickBegin();
                                    if (landingPageClickBegin > 0 && landingPageClickBegin < ACI.this.f10807bi) {
                                        ACI.this.f10807bi = landingPageClickBegin;
                                        ACI.this.FtF.setLandingPageClickBegin(-1L);
                                    }
                                } catch (Exception unused) {
                                }
                                ACI.this.kV = -1.0f;
                                ACI.this.f10812qi = -1.0f;
                                i10 = 0;
                            } else {
                                int i14 = 3;
                                if (actionMasked != 1) {
                                    if (actionMasked != 2) {
                                        if (actionMasked != 3) {
                                            i14 = -1;
                                        } else {
                                            i14 = 4;
                                        }
                                    } else {
                                        float rawX = motionEvent.getRawX();
                                        float rawY = motionEvent.getRawY();
                                        if (Math.abs(rawX - ACI.this.utO) >= this.tU || Math.abs(rawY - ACI.this.VgX) >= this.tU) {
                                            ACI.this.gM = false;
                                        }
                                        ACI.this.kV += Math.abs(motionEvent.getX() - ACI.this.utO);
                                        ACI.this.f10812qi += Math.abs(motionEvent.getY() - ACI.this.VgX);
                                        if (System.currentTimeMillis() - ACI.this.f10807bi > 200 && (ACI.this.kV > 8.0f || ACI.this.f10812qi > 8.0f)) {
                                            i13 = 1;
                                        } else {
                                            i13 = 2;
                                        }
                                        if (ACI.this.xD) {
                                            if (rawY - ACI.this.VgX > 8.0f) {
                                                ACI.this.MSB.Ry();
                                            }
                                            if (rawY - ACI.this.VgX < -8.0f) {
                                                ACI.this.MSB.tU();
                                            }
                                        }
                                        i10 = i13;
                                    }
                                }
                                i10 = i14;
                            }
                            ACI.this.iy.put(motionEvent.getActionMasked(), new zJ.Ry(i10, motionEvent.getSize(), motionEvent.getPressure(), System.currentTimeMillis()));
                            if (motionEvent.getAction() == 1 && view.getVisibility() == 0 && Float.valueOf(view.getAlpha()).intValue() == 1) {
                                if ((!ACI.this.vv || com.bytedance.sdk.openadsdk.core.model.FtF.jC(ACI.this.jOT)) && ACI.this.gM) {
                                    JSONObject jSONObject = new JSONObject();
                                    jSONObject.put("down_x", ACI.this.utO);
                                    jSONObject.put("down_y", ACI.this.VgX);
                                    jSONObject.put("down_time", ACI.this.f10807bi);
                                    jSONObject.put("up_x", motionEvent.getRawX());
                                    jSONObject.put("up_y", motionEvent.getRawY());
                                    long currentTimeMillis = System.currentTimeMillis();
                                    try {
                                        long landingPageClickEnd = ACI.this.FtF.getLandingPageClickEnd();
                                        if (landingPageClickEnd > 0 && landingPageClickEnd < currentTimeMillis) {
                                            try {
                                                ACI.this.FtF.setLandingPageClickEnd(-1L);
                                            } catch (Exception unused2) {
                                            }
                                            currentTimeMillis = landingPageClickEnd;
                                        }
                                    } catch (Exception unused3) {
                                    }
                                    jSONObject.put("up_time", currentTimeMillis);
                                    int[] iArr = new int[2];
                                    if (ACI.this.xD) {
                                        ACI aci = ACI.this;
                                        aci.Gn = aci.uV.MC.findViewById(com.bytedance.sdk.openadsdk.utils.fzd.jM);
                                    } else {
                                        ACI aci2 = ACI.this;
                                        aci2.Gn = aci2.uV.MC.findViewById(520093713);
                                    }
                                    if (ACI.this.Gn != null) {
                                        ACI.this.Gn.getLocationOnScreen(iArr);
                                        jSONObject.put("button_x", iArr[0]);
                                        jSONObject.put("button_y", iArr[1]);
                                        jSONObject.put("button_width", ACI.this.Gn.getWidth());
                                        jSONObject.put("button_height", ACI.this.Gn.getHeight());
                                    }
                                    if (ACI.this.qv != null) {
                                        int[] iArr2 = new int[2];
                                        ACI.this.qv.getLocationOnScreen(iArr2);
                                        jSONObject.put("ad_x", iArr2[0]);
                                        jSONObject.put("ad_y", iArr2[1]);
                                        jSONObject.put("width", ACI.this.qv.getWidth());
                                        jSONObject.put("height", ACI.this.qv.getHeight());
                                    }
                                    jSONObject.put("toolType", motionEvent.getToolType(0));
                                    jSONObject.put("deviceId", motionEvent.getDeviceId());
                                    jSONObject.put(BoxEvent.FIELD_SOURCE, motionEvent.getSource());
                                    SparseArray sparseArray = ACI.this.iy;
                                    if (com.bytedance.sdk.openadsdk.core.QM.tU().Ry()) {
                                        i11 = 1;
                                    } else {
                                        i11 = 2;
                                    }
                                    jSONObject.put("ft", com.bytedance.sdk.openadsdk.core.model.BOt.Ry(sparseArray, i11));
                                    if (ACI.this.gM) {
                                        i12 = 1;
                                    } else {
                                        i12 = 2;
                                    }
                                    jSONObject.put("user_behavior_type", i12);
                                    jSONObject.put("click_scence", 2);
                                    if (ACI.this.MC != null) {
                                        ACI.this.MC.Ry(jSONObject);
                                    }
                                    if (!ACI.this.vv && !com.bytedance.sdk.openadsdk.core.model.FtF.ISU(ACI.this.jOT)) {
                                        if (ACI.this.fzd) {
                                            com.bytedance.sdk.openadsdk.LbE.zJ.Ry(ACI.this.jOT, "rewarded_video", "click", jSONObject);
                                        } else {
                                            com.bytedance.sdk.openadsdk.LbE.zJ.Ry(ACI.this.jOT, "fullscreen_interstitial_ad", "click", jSONObject);
                                        }
                                        ACI.this.vv = true;
                                        return false;
                                    }
                                    return false;
                                }
                                return false;
                            }
                            return false;
                        } catch (Throwable th2) {
                            Log.e("TTAD.RFWVM", "TouchRecordTool onTouch error", th2);
                            return false;
                        }
                    }
                });
            }
            com.bytedance.sdk.component.QM.LbE lbE4 = this.FtF;
            if (lbE4 != null) {
                lbE4.setWebChromeClient(new com.bytedance.sdk.openadsdk.core.widget.Ry.LbE(this.Ry, this.QlQ, this.Un) { // from class: com.bytedance.sdk.openadsdk.component.reward.Ry.ACI.11
                    @Override // com.bytedance.sdk.openadsdk.core.widget.Ry.LbE, android.webkit.WebChromeClient
                    public void onProgressChanged(WebView webView, int i10) {
                        super.onProgressChanged(webView, i10);
                        LbE lbE5 = lbE;
                        if (lbE5 != null) {
                            lbE5.Ry(webView, i10);
                        }
                    }
                });
            }
            Ry(this.FtF);
            this.FtF.setLayerType(1, null);
            this.FtF.setBackgroundColor(-1);
            this.FtF.setDisplayZoomControls(false);
        }
        QlQ();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean Ry(String str) {
        if (TextUtils.isEmpty(str)) {
            return true;
        }
        return this.jOT.NpP() && str.endsWith(".mp4");
    }

    public void Ry(DownloadListener downloadListener) {
        com.bytedance.sdk.component.QM.LbE lbE = this.FtF;
        if (lbE == null || downloadListener == null) {
            return;
        }
        lbE.setDownloadListener(downloadListener);
    }

    public void Ry(com.bytedance.sdk.component.QM.LbE lbE) {
        if (lbE == null) {
            return;
        }
        com.bytedance.sdk.openadsdk.core.widget.Ry.zJ.Ry(this.uV.f10823cm).Ry(false).tU(false).Ry(lbE.getWebView());
        lbE.setUserAgentString(com.bytedance.sdk.openadsdk.utils.FtF.Ry(lbE.getWebView(), (int) BuildConfig.VERSION_CODE));
        lbE.setMixedContentMode(0);
    }

    public void Ry(boolean z10, boolean z11) {
        Ry(this.Ry, z10, z11);
    }

    public void Ry(iy iyVar, boolean z10, boolean z11) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("endcard_mute", z10);
            jSONObject.put("endcard_show", z11);
            com.bytedance.sdk.openadsdk.activity.KN kn2 = this.uV.Cn;
            if (kn2 != null) {
                jSONObject.put("multi_ads_show", kn2.qv().ISU());
            }
            iyVar.Ry("endcard_control_event", jSONObject);
            if (z11) {
                if (this.eJ) {
                    return;
                }
                this.FGr = true;
                return;
            }
            this.FGr = false;
        } catch (Exception unused) {
        }
    }

    public void Ry(boolean z10, int i10, String str) {
        com.bytedance.sdk.openadsdk.LbE.LbE.QlQ qlQ = this.jC;
        if (qlQ == null) {
            return;
        }
        if (z10) {
            qlQ.tU();
        } else {
            qlQ.Ry(i10, str);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.AC.ISU
    public void Ry(int i10) {
        int i11 = this.sI;
        if (i11 <= 0 && i10 > 0) {
            LbE(false);
        } else if (i11 > 0 && i10 == 0) {
            LbE(true);
        }
        this.sI = i10;
    }
}
