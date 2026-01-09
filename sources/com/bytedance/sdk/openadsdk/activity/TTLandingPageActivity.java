package com.bytedance.sdk.openadsdk.activity;

import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.DownloadListener;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.box.androidsdk.content.models.BoxEvent;
import com.bykv.vk.openvk.preload.falconx.loader.ILoader;
import com.bykv.vk.openvk.preload.geckox.model.WebResourceResponseModel;
import com.bytedance.sdk.openadsdk.ApmHelper;
import com.bytedance.sdk.openadsdk.FilterWord;
import com.bytedance.sdk.openadsdk.LbE.BOt;
import com.bytedance.sdk.openadsdk.LbE.jOT;
import com.bytedance.sdk.openadsdk.LbE.zJ;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.bytedance.sdk.openadsdk.common.AC;
import com.bytedance.sdk.openadsdk.common.TTAdDislikeToast;
import com.bytedance.sdk.openadsdk.common.fzd;
import com.bytedance.sdk.openadsdk.common.kj;
import com.bytedance.sdk.openadsdk.core.FtF;
import com.bytedance.sdk.openadsdk.core.iy;
import com.bytedance.sdk.openadsdk.core.model.vv;
import com.bytedance.sdk.openadsdk.core.qi;
import com.bytedance.sdk.openadsdk.core.qv;
import com.bytedance.sdk.openadsdk.core.widget.Ry.KN;
import com.bytedance.sdk.openadsdk.utils.ISU;
import com.bytedance.sdk.openadsdk.utils.QM;
import com.bytedance.sdk.openadsdk.utils.uV;
import com.bytedance.sdk.openadsdk.utils.xD;
import java.lang.ref.WeakReference;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class TTLandingPageActivity extends TTBaseActivity {
    private Button AC;
    private String ACI;
    private Context BOt;
    private int FtF;
    private com.bytedance.sdk.component.QM.LbE KN;
    private KN.Ry MSB;
    private TextView QM;
    jOT Ry;
    private int VgX;

    /* renamed from: bi  reason: collision with root package name */
    private int f10771bi;
    private String eJ;
    private String fzd;
    private AC gM;
    private ImageView jC;
    private fzd jOT;
    private boolean kV;

    /* renamed from: kj  reason: collision with root package name */
    private String f10772kj;
    private String pIU;
    private iy pjf;

    /* renamed from: qi  reason: collision with root package name */
    private com.bytedance.sdk.openadsdk.utils.AC f10774qi;
    private ILoader qv;

    /* renamed from: ri  reason: collision with root package name */
    private com.bytedance.sdk.openadsdk.ACI.Ry.Ry.KN f10775ri;
    kj tU;
    private com.bytedance.sdk.openadsdk.core.widget.Ry.QlQ uV;
    private vv vv;
    private com.bytedance.sdk.openadsdk.common.LbE xD;
    private com.bytedance.sdk.openadsdk.core.QlQ.KN yN;
    TTAdDislikeToast zJ;

    /* renamed from: kp  reason: collision with root package name */
    private final AtomicBoolean f10773kp = new AtomicBoolean(true);
    private final AtomicInteger Gn = new AtomicInteger(0);
    private final AtomicInteger utO = new AtomicInteger(0);
    private final AtomicInteger iy = new AtomicInteger(0);
    final AtomicBoolean LbE = new AtomicBoolean(false);
    final AtomicBoolean QlQ = new AtomicBoolean(false);
    private String NpP = "ダウンロード";

    /* loaded from: classes.dex */
    public static class Ry implements BOt {
        private final WeakReference<TTLandingPageActivity> LbE;
        private final int Ry;
        private final vv tU;
        private final String zJ;

        public Ry(int i10, vv vvVar, String str, TTLandingPageActivity tTLandingPageActivity) {
            this.Ry = i10;
            this.tU = vvVar;
            this.zJ = str;
            this.LbE = new WeakReference<>(tTLandingPageActivity);
        }

        @Override // com.bytedance.sdk.openadsdk.LbE.BOt
        public void Ry(int i10) {
            TTLandingPageActivity tTLandingPageActivity = this.LbE.get();
            if (tTLandingPageActivity != null) {
                zJ.Ry.Ry(this.Ry, tTLandingPageActivity.utO.get(), tTLandingPageActivity.iy.get(), tTLandingPageActivity.Gn.get() - tTLandingPageActivity.iy.get(), this.tU, this.zJ, i10);
            }
        }
    }

    /* loaded from: classes.dex */
    private static class tU implements View.OnScrollChangeListener {
        private final WeakReference<jOT> Ry;

        public tU(jOT jot) {
            this.Ry = new WeakReference<>(jot);
        }

        @Override // android.view.View.OnScrollChangeListener
        public void onScrollChange(View view, int i10, int i11, int i12, int i13) {
            jOT jot = this.Ry.get();
            if (jot != null) {
                jot.tU(i11);
            }
        }
    }

    /* loaded from: classes.dex */
    private static class zJ implements View.OnTouchListener {
        private final WeakReference<jOT> Ry;
        private final WeakReference<com.bytedance.sdk.openadsdk.common.LbE> tU;

        public zJ(jOT jot, com.bytedance.sdk.openadsdk.common.LbE lbE) {
            this.Ry = new WeakReference<>(jot);
            this.tU = new WeakReference<>(lbE);
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            jOT jot = this.Ry.get();
            if (jot != null) {
                jot.Ry(motionEvent);
            }
            com.bytedance.sdk.openadsdk.common.LbE lbE = this.tU.get();
            if (lbE != null) {
                lbE.Ry(motionEvent);
                return false;
            }
            return false;
        }
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        if (ISU() && !this.f10773kp.getAndSet(true)) {
            jC();
            tU(0);
            return;
        }
        try {
            super.onBackPressed();
        } catch (Throwable th2) {
            com.bytedance.sdk.component.utils.AC.Ry("TTAD.LandingPageAct", "onBackPressed: ", th2.getMessage());
        }
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        try {
            super.onConfigurationChanged(configuration);
        } catch (Throwable unused) {
        }
        zJ();
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        int i10;
        Ry(3);
        super.onCreate(bundle);
        if (!com.bytedance.sdk.openadsdk.core.fzd.QlQ()) {
            finish();
            return;
        }
        try {
            FtF.tU(this);
        } catch (Throwable unused) {
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        try {
            setContentView(tU());
            Intent intent = getIntent();
            int intExtra = intent.getIntExtra("sdk_version", 1);
            this.fzd = intent.getStringExtra("adid");
            this.f10772kj = intent.getStringExtra("log_extra");
            this.FtF = intent.getIntExtra(BoxEvent.FIELD_SOURCE, -1);
            String stringExtra = intent.getStringExtra("url");
            this.eJ = stringExtra;
            tU(4);
            String stringExtra2 = intent.getStringExtra("web_title");
            this.ACI = intent.getStringExtra("event_tag");
            this.pIU = intent.getStringExtra("gecko_id");
            if (com.bytedance.sdk.openadsdk.multipro.tU.zJ()) {
                String stringExtra3 = intent.getStringExtra(TTAdConstant.MULTI_PROCESS_MATERIALMETA);
                if (stringExtra3 != null) {
                    try {
                        this.vv = com.bytedance.sdk.openadsdk.core.tU.Ry(new JSONObject(stringExtra3));
                    } catch (Exception e10) {
                        com.bytedance.sdk.component.utils.AC.Ry("TTAD.LandingPageAct", "TTLandingPageActivity - onCreate MultiGlobalInfo : ", e10);
                    }
                }
            } else {
                this.vv = qv.Ry().tU();
                qv.Ry().KN();
            }
            if (this.vv == null) {
                finish();
                return;
            }
            QlQ();
            if (!TextUtils.isEmpty(this.pIU)) {
                this.qv = com.bytedance.sdk.openadsdk.ISU.tU.Ry().tU();
                int Ry2 = com.bytedance.sdk.openadsdk.ISU.tU.Ry().Ry(this.qv, this.pIU);
                this.VgX = Ry2;
                if (Ry2 > 0) {
                    i10 = 2;
                } else {
                    i10 = 0;
                }
                this.f10771bi = i10;
            }
            this.BOt = this;
            if (this.KN != null) {
                com.bytedance.sdk.openadsdk.core.widget.Ry.zJ.Ry(this).Ry(false).tU(false).Ry(this.KN.getWebView());
            }
            com.bytedance.sdk.component.QM.LbE lbE = this.KN;
            if (lbE != null && lbE.getWebView() != null) {
                jOT Ry3 = new jOT(this.vv, this.KN.getWebView(), new Ry(this.VgX, this.vv, "landingpage", this), this.f10771bi).Ry(true);
                this.Ry = Ry3;
                this.MSB = Ry3.Ry;
                this.xD = xD.Ry(this.vv, this.KN, this.BOt, this.ACI);
            }
            KN();
            this.KN.setLandingPage(true);
            this.KN.setTag("landingpage");
            this.KN.setMaterialMeta(this.vv.kf());
            com.bytedance.sdk.openadsdk.core.widget.Ry.QlQ qlQ = new com.bytedance.sdk.openadsdk.core.widget.Ry.QlQ(this.BOt, this.pjf, this.fzd, this.xD, this.Ry, true) { // from class: com.bytedance.sdk.openadsdk.activity.TTLandingPageActivity.1
                @Override // com.bytedance.sdk.openadsdk.core.widget.Ry.QlQ, android.webkit.WebViewClient
                public void onPageFinished(WebView webView, String str) {
                    super.onPageFinished(webView, str);
                    try {
                        if (TTLandingPageActivity.this.yN != null && !TTLandingPageActivity.this.isFinishing()) {
                            TTLandingPageActivity.this.yN.setVisibility(8);
                        }
                    } catch (Throwable unused2) {
                    }
                    if (TTLandingPageActivity.this.gM != null) {
                        TTLandingPageActivity.this.gM.tU();
                    }
                }

                @Override // com.bytedance.sdk.openadsdk.core.widget.Ry.QlQ, android.webkit.WebViewClient
                public WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
                    try {
                        if (TextUtils.isEmpty(TTLandingPageActivity.this.pIU)) {
                            return super.shouldInterceptRequest(webView, str);
                        }
                        TTLandingPageActivity.this.Gn.incrementAndGet();
                        WebResourceResponseModel Ry4 = com.bytedance.sdk.openadsdk.ISU.tU.Ry().Ry(TTLandingPageActivity.this.qv, TTLandingPageActivity.this.pIU, str);
                        if (Ry4 != null && Ry4.getWebResourceResponse() != null) {
                            TTLandingPageActivity.this.iy.incrementAndGet();
                            return Ry4.getWebResourceResponse();
                        }
                        if (Ry4 != null && Ry4.getMsg() == 2) {
                            TTLandingPageActivity.this.utO.incrementAndGet();
                        }
                        return super.shouldInterceptRequest(webView, str);
                    } catch (Throwable th2) {
                        com.bytedance.sdk.component.utils.AC.Ry("TTAD.LandingPageAct", "shouldInterceptRequest url error", th2);
                        return super.shouldInterceptRequest(webView, str);
                    }
                }
            };
            this.uV = qlQ;
            qlQ.Ry(this.vv);
            this.KN.setWebViewClient(this.uV);
            com.bytedance.sdk.component.QM.LbE lbE2 = this.KN;
            if (lbE2 != null) {
                lbE2.setUserAgentString(com.bytedance.sdk.openadsdk.utils.FtF.Ry(lbE2.getWebView(), intExtra));
            }
            com.bytedance.sdk.component.QM.LbE lbE3 = this.KN;
            if (lbE3 != null) {
                lbE3.setMixedContentMode(0);
            }
            com.bytedance.sdk.openadsdk.LbE.zJ.Ry(this.vv, "landingpage", this.f10771bi);
            com.bytedance.sdk.openadsdk.utils.vv.Ry(this.KN, stringExtra);
            this.KN.setWebChromeClient(new com.bytedance.sdk.openadsdk.core.widget.Ry.LbE(this.pjf, this.Ry, this.xD) { // from class: com.bytedance.sdk.openadsdk.activity.TTLandingPageActivity.5
                @Override // com.bytedance.sdk.openadsdk.core.widget.Ry.LbE, android.webkit.WebChromeClient
                public void onProgressChanged(WebView webView, int i11) {
                    super.onProgressChanged(webView, i11);
                    if (TTLandingPageActivity.this.gM != null) {
                        TTLandingPageActivity.this.gM.Ry(i11);
                    }
                    if (TTLandingPageActivity.this.yN != null && !TTLandingPageActivity.this.isFinishing()) {
                        if (i11 == 100 && TTLandingPageActivity.this.yN.isShown()) {
                            TTLandingPageActivity.this.yN.setVisibility(8);
                        } else {
                            TTLandingPageActivity.this.yN.setProgress(i11);
                        }
                    }
                }
            });
            if (this.KN.getWebView() != null) {
                this.KN.getWebView().setOnScrollChangeListener(new tU(this.Ry));
                this.KN.getWebView().setOnTouchListener(new zJ(this.Ry, this.xD));
            }
            this.KN.setDownloadListener(new DownloadListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTLandingPageActivity.6
                @Override // android.webkit.DownloadListener
                public void onDownloadStart(String str, String str2, String str3, String str4, long j10) {
                    if (TTLandingPageActivity.this.f10775ri != null) {
                        TTLandingPageActivity.this.f10775ri.LbE();
                    }
                }
            });
            TextView textView = this.QM;
            if (textView != null) {
                if (TextUtils.isEmpty(stringExtra2)) {
                    stringExtra2 = com.bytedance.sdk.component.utils.vv.Ry(this, "tt_web_title_default");
                }
                textView.setText(stringExtra2);
            }
            zJ();
            com.bytedance.sdk.openadsdk.utils.AC Ry4 = ISU.Ry(this, new ISU.Ry() { // from class: com.bytedance.sdk.openadsdk.activity.TTLandingPageActivity.7
                @Override // com.bytedance.sdk.openadsdk.utils.ISU.Ry
                public View Ry() {
                    return TTLandingPageActivity.this.jC;
                }

                @Override // com.bytedance.sdk.openadsdk.utils.ISU.Ry
                public void tU() {
                }
            });
            this.f10774qi = Ry4;
            Ry4.Ry(0L);
            zJ.Ry.Ry(SystemClock.elapsedRealtime() - elapsedRealtime, this.vv, "landingpage", this.qv, this.pIU);
        } catch (Throwable unused2) {
            finish();
        }
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        com.bytedance.sdk.component.QM.LbE lbE;
        super.onDestroy();
        jOT jot = this.Ry;
        if (jot != null && (lbE = this.KN) != null) {
            jot.Ry(lbE);
        }
        try {
            if (getWindow() != null) {
                ((ViewGroup) getWindow().getDecorView()).removeAllViews();
            }
        } catch (Throwable unused) {
        }
        com.bytedance.sdk.component.QM.LbE lbE2 = this.KN;
        if (lbE2 != null) {
            qi.Ry(lbE2.getWebView());
        }
        this.KN = null;
        iy iyVar = this.pjf;
        if (iyVar != null) {
            iyVar.jOT();
        }
        jOT jot2 = this.Ry;
        if (jot2 != null) {
            jot2.zJ(true);
        }
        if (!TextUtils.isEmpty(this.pIU)) {
            zJ.Ry.Ry(this.iy.get(), this.Gn.get(), this.vv);
        }
        com.bytedance.sdk.openadsdk.ISU.tU.Ry().Ry(this.qv);
        com.bytedance.sdk.openadsdk.utils.AC ac2 = this.f10774qi;
        if (ac2 != null) {
            ac2.zJ();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        com.bytedance.sdk.openadsdk.utils.AC ac2 = this.f10774qi;
        if (ac2 != null) {
            ac2.tU();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        iy iyVar = this.pjf;
        if (iyVar != null) {
            iyVar.BOt();
        }
        jOT jot = this.Ry;
        if (jot != null) {
            jot.ISU();
        }
        if (!this.kV) {
            this.kV = true;
            Ry(4);
        }
        com.bytedance.sdk.openadsdk.utils.AC ac2 = this.f10774qi;
        if (ac2 != null) {
            ac2.Ry();
        }
    }

    @Override // android.app.Activity
    protected void onStart() {
        super.onStart();
        com.bytedance.sdk.openadsdk.utils.zJ.Ry(this, this.vv);
    }

    @Override // android.app.Activity
    protected void onStop() {
        super.onStop();
        jOT jot = this.Ry;
        if (jot != null) {
            jot.jC();
        }
    }

    private void BOt() {
        TTAdDislikeToast tTAdDislikeToast = this.zJ;
        if (tTAdDislikeToast == null) {
            return;
        }
        tTAdDislikeToast.show(TTAdDislikeToast.getDislikeTip());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean ISU() {
        return !TextUtils.isEmpty(this.eJ) && this.eJ.contains("__luban_sdk");
    }

    private void KN() {
        iy iyVar = new iy(this);
        this.pjf = iyVar;
        iyVar.tU(this.KN).zJ(this.fzd).LbE(this.f10772kj).Ry(this.vv).tU(this.FtF).Ry(this.vv.MC()).QlQ(this.vv.HPA()).Ry(this.KN).tU("landingpage");
    }

    private String LbE() {
        vv vvVar = this.vv;
        if (vvVar != null && !TextUtils.isEmpty(vvVar.sI())) {
            this.NpP = this.vv.sI();
        }
        return this.NpP;
    }

    private void QM() {
        try {
            if (this.tU == null) {
                kj kjVar = new kj(this.BOt, this.vv);
                this.tU = kjVar;
                kjVar.setDislikeSource("landing_page");
                this.tU.setCallback(new kj.Ry() { // from class: com.bytedance.sdk.openadsdk.activity.TTLandingPageActivity.4
                    @Override // com.bytedance.sdk.openadsdk.common.kj.Ry
                    public void Ry(View view) {
                        TTLandingPageActivity.this.LbE.set(true);
                    }

                    @Override // com.bytedance.sdk.openadsdk.common.kj.Ry
                    public void tU(View view) {
                        TTLandingPageActivity.this.LbE.set(false);
                    }

                    @Override // com.bytedance.sdk.openadsdk.common.kj.Ry
                    public void Ry(FilterWord filterWord) {
                        if (TTLandingPageActivity.this.QlQ.get() || filterWord == null || filterWord.hasSecondOptions()) {
                            return;
                        }
                        TTLandingPageActivity.this.QlQ.set(true);
                        TTLandingPageActivity.this.jOT();
                    }
                });
            }
            FrameLayout frameLayout = (FrameLayout) findViewById(16908290);
            frameLayout.addView(this.tU);
            if (this.zJ == null) {
                TTAdDislikeToast tTAdDislikeToast = new TTAdDislikeToast(this.BOt);
                this.zJ = tTAdDislikeToast;
                frameLayout.addView(tTAdDislikeToast);
            }
        } catch (Throwable th2) {
            ApmHelper.reportCustomError("initDislike error", "LandingPageActivity", th2);
        }
    }

    private void QlQ() {
        com.bytedance.sdk.component.QM.LbE lbE = (com.bytedance.sdk.component.QM.LbE) findViewById(com.bytedance.sdk.openadsdk.utils.fzd.Fyd);
        this.KN = lbE;
        xD.Ry(this.vv, lbE);
        this.jOT = (fzd) findViewById(com.bytedance.sdk.openadsdk.utils.fzd.fEc);
        fzd fzdVar = (fzd) findViewById(com.bytedance.sdk.openadsdk.utils.fzd.WI);
        AC ac2 = (AC) findViewById(520093721);
        this.gM = ac2;
        if (ac2 != null) {
            ac2.Ry(this.vv);
            this.gM.Ry();
        }
        if (fzdVar != null) {
            fzdVar.setVisibility(0);
        }
        ImageView imageView = (ImageView) findViewById(520093720);
        if (imageView != null) {
            imageView.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTLandingPageActivity.11
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    if (TTLandingPageActivity.this.KN != null) {
                        if (TTLandingPageActivity.this.MSB != null) {
                            TTLandingPageActivity.this.MSB.Ry();
                        }
                        if (TTLandingPageActivity.this.KN.QlQ()) {
                            TTLandingPageActivity.this.KN.KN();
                        } else if (TTLandingPageActivity.this.ISU()) {
                            TTLandingPageActivity.this.onBackPressed();
                        } else {
                            TTLandingPageActivity.this.finish();
                        }
                    }
                }
            });
        }
        ImageView imageView2 = (ImageView) findViewById(520093716);
        this.jC = imageView2;
        if (imageView2 != null) {
            imageView2.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTLandingPageActivity.12
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    TTLandingPageActivity.this.finish();
                }
            });
        }
        this.QM = (TextView) findViewById(com.bytedance.sdk.openadsdk.utils.fzd.Cps);
        com.bytedance.sdk.openadsdk.core.QlQ.KN kn2 = (com.bytedance.sdk.openadsdk.core.QlQ.KN) findViewById(com.bytedance.sdk.openadsdk.utils.fzd.f10975ka);
        this.yN = kn2;
        if (kn2 != null) {
            kn2.setVisibility(0);
        }
        View findViewById = findViewById(com.bytedance.sdk.openadsdk.utils.fzd.fS);
        if (findViewById != null) {
            findViewById.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTLandingPageActivity.2
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    TTLandingPageActivity.this.Ry();
                }
            });
        }
    }

    private void Ry(int i10) {
        int i11;
        if (i10 == 1 || (i11 = Build.VERSION.SDK_INT) == 26) {
            return;
        }
        if (i11 == 27) {
            try {
                setRequestedOrientation(i10);
                return;
            } catch (Throwable unused) {
                return;
            }
        }
        setRequestedOrientation(i10);
    }

    private void jC() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("isBackIntercept", true);
            this.pjf.Ry("temai_back_event", jSONObject);
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void jOT() {
        TTAdDislikeToast tTAdDislikeToast;
        if (isFinishing() || (tTAdDislikeToast = this.zJ) == null) {
            return;
        }
        tTAdDislikeToast.show(TTAdDislikeToast.getDislikeSendTip());
    }

    private View tU() {
        com.bytedance.sdk.openadsdk.core.QlQ.zJ zJVar = new com.bytedance.sdk.openadsdk.core.QlQ.zJ(this);
        if (Build.VERSION.SDK_INT >= 35) {
            zJVar.setFitsSystemWindows(true);
        }
        com.bytedance.sdk.openadsdk.core.QlQ.QlQ qlQ = new com.bytedance.sdk.openadsdk.core.QlQ.QlQ(this);
        qlQ.setOrientation(1);
        zJVar.addView(qlQ, new FrameLayout.LayoutParams(-1, -1));
        View fzdVar = new fzd(this, new fzd.Ry() { // from class: com.bytedance.sdk.openadsdk.activity.TTLandingPageActivity.8
            @Override // com.bytedance.sdk.openadsdk.common.fzd.Ry
            public View Ry(Context context) {
                return new com.bytedance.sdk.openadsdk.common.BOt(context);
            }
        });
        fzdVar.setId(com.bytedance.sdk.openadsdk.utils.fzd.WI);
        qlQ.addView(fzdVar, new LinearLayout.LayoutParams(-1, uV.zJ(this, 44.0f)));
        com.bytedance.sdk.openadsdk.core.QlQ.zJ zJVar2 = new com.bytedance.sdk.openadsdk.core.QlQ.zJ(this);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, 0);
        layoutParams.weight = 1.0f;
        qlQ.addView(zJVar2, layoutParams);
        com.bytedance.sdk.component.QM.LbE lbE = new com.bytedance.sdk.component.QM.LbE(this);
        lbE.setId(com.bytedance.sdk.openadsdk.utils.fzd.Fyd);
        zJVar2.addView(lbE, new FrameLayout.LayoutParams(-1, -1));
        fzd fzdVar2 = new fzd(this, new fzd.Ry() { // from class: com.bytedance.sdk.openadsdk.activity.TTLandingPageActivity.9
            @Override // com.bytedance.sdk.openadsdk.common.fzd.Ry
            public View Ry(Context context) {
                return new com.bytedance.sdk.openadsdk.common.ISU(context);
            }
        });
        fzdVar2.setId(com.bytedance.sdk.openadsdk.utils.fzd.fEc);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -2);
        layoutParams2.gravity = 81;
        zJVar2.addView(fzdVar2, layoutParams2);
        com.bytedance.sdk.openadsdk.core.QlQ.KN kn2 = new com.bytedance.sdk.openadsdk.core.QlQ.KN(this, null, 16973855);
        kn2.setId(com.bytedance.sdk.openadsdk.utils.fzd.f10975ka);
        kn2.setProgress(1);
        kn2.setVisibility(8);
        kn2.setProgressDrawable(QM.Ry(this, "tt_browser_progress_style"));
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-1, uV.zJ(this, 3.0f));
        layoutParams3.gravity = 49;
        zJVar2.addView(kn2, layoutParams3);
        View ac2 = new AC(this);
        ac2.setId(520093721);
        zJVar.addView(ac2, new FrameLayout.LayoutParams(-1, -1));
        return zJVar;
    }

    private void zJ() {
        vv vvVar = this.vv;
        if (vvVar == null || vvVar.HVo() != 4) {
            return;
        }
        fzd fzdVar = this.jOT;
        if (fzdVar != null) {
            fzdVar.setVisibility(0);
        }
        Button button = (Button) findViewById(com.bytedance.sdk.openadsdk.utils.fzd.Kuk);
        this.AC = button;
        if (button != null) {
            Ry(LbE());
            if (this.f10775ri == null) {
                this.f10775ri = com.bytedance.sdk.openadsdk.ACI.Ry.Ry.ISU.Ry(this, this.vv, TextUtils.isEmpty(this.ACI) ? xD.tU(this.FtF) : this.ACI);
            }
            com.bytedance.sdk.openadsdk.core.tU.Ry ry = new com.bytedance.sdk.openadsdk.core.tU.Ry(this, this.vv, this.ACI, this.FtF);
            ry.Ry(false);
            this.AC.setOnClickListener(ry);
            this.AC.setOnTouchListener(ry);
            ry.zJ(true);
            ry.Ry(this.f10775ri);
        }
    }

    private void Ry(final String str) {
        Button button;
        if (TextUtils.isEmpty(str) || (button = this.AC) == null) {
            return;
        }
        button.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.activity.TTLandingPageActivity.10
            @Override // java.lang.Runnable
            public void run() {
                if (TTLandingPageActivity.this.AC != null && !TTLandingPageActivity.this.isFinishing()) {
                    TTLandingPageActivity.this.AC.setText(str);
                }
            }
        });
    }

    protected void Ry() {
        if (isFinishing()) {
            return;
        }
        if (this.QlQ.get()) {
            BOt();
            return;
        }
        if (this.tU == null) {
            QM();
        }
        kj kjVar = this.tU;
        if (kjVar != null) {
            kjVar.Ry();
        }
    }

    private void tU(final int i10) {
        if (this.jC == null || !ISU()) {
            return;
        }
        com.bytedance.sdk.openadsdk.utils.qi.Ry(new Runnable() { // from class: com.bytedance.sdk.openadsdk.activity.TTLandingPageActivity.3
            @Override // java.lang.Runnable
            public void run() {
                uV.Ry((View) TTLandingPageActivity.this.jC, i10);
            }
        });
    }
}
