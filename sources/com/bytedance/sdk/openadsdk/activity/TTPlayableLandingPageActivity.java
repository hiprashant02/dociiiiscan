package com.bytedance.sdk.openadsdk.activity;

import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.Toast;
import com.box.androidsdk.content.models.BoxEvent;
import com.bykv.vk.openvk.preload.falconx.loader.ILoader;
import com.bykv.vk.openvk.preload.geckox.model.WebResourceResponseModel;
import com.bytedance.sdk.component.adexpress.LbE.BOt;
import com.bytedance.sdk.component.utils.AC;
import com.bytedance.sdk.component.utils.qv;
import com.bytedance.sdk.openadsdk.AC.ISU;
import com.bytedance.sdk.openadsdk.LbE.jOT;
import com.bytedance.sdk.openadsdk.LbE.zJ;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.bytedance.sdk.openadsdk.common.TTAdDislikeToast;
import com.bytedance.sdk.openadsdk.core.FtF;
import com.bytedance.sdk.openadsdk.core.Gn;
import com.bytedance.sdk.openadsdk.core.iy;
import com.bytedance.sdk.openadsdk.core.model.pIU;
import com.bytedance.sdk.openadsdk.core.model.vv;
import com.bytedance.sdk.openadsdk.core.qi;
import com.bytedance.sdk.openadsdk.core.tU.zJ;
import com.bytedance.sdk.openadsdk.core.widget.BOt;
import com.bytedance.sdk.openadsdk.core.widget.fzd;
import com.bytedance.sdk.openadsdk.core.widget.kj;
import com.bytedance.sdk.openadsdk.utils.DeviceUtils;
import com.bytedance.sdk.openadsdk.utils.QM;
import com.bytedance.sdk.openadsdk.utils.uV;
import com.bytedance.sdk.openadsdk.vv.ISU;
import com.bytedance.sdk.openadsdk.vv.jC;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.ironsource.x8;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import okhttp3.internal.http2.Http2Connection;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class TTPlayableLandingPageActivity extends TTBaseActivity implements qv.Ry, ISU, com.bytedance.sdk.openadsdk.core.tU.LbE {
    private static final ISU.Ry Fyd = new ISU.Ry() { // from class: com.bytedance.sdk.openadsdk.activity.TTPlayableLandingPageActivity.1
        @Override // com.bytedance.sdk.openadsdk.vv.ISU.Ry
        public void Ry(String str, String str2, Throwable th2) {
            AC.Ry(str, str2, th2);
        }
    };
    private fzd AC;
    private String ACI;
    private RelativeLayout BOt;
    private com.bytedance.sdk.openadsdk.vv.Ry.Ry FQj;
    private BOt FtF;
    private jOT Jl;
    private int MC;
    private int NpP;
    private com.bytedance.sdk.component.QM.LbE QlQ;
    Gn Ry;
    private com.bytedance.sdk.openadsdk.LbE.LbE.QlQ YrO;

    /* renamed from: bi  reason: collision with root package name */
    private boolean f10776bi;

    /* renamed from: cm  reason: collision with root package name */
    private jC f10777cm;
    private iy eJ;
    private int fzd;
    private com.bytedance.sdk.openadsdk.ACI.Ry.Ry.KN gM;
    private boolean iy;
    private kj jOT;

    /* renamed from: kj  reason: collision with root package name */
    private com.bytedance.sdk.openadsdk.core.QlQ.KN f10778kj;

    /* renamed from: kp  reason: collision with root package name */
    private int f10779kp;
    private boolean nvZ;
    private String pIU;
    private com.bytedance.sdk.openadsdk.core.widget.jOT pjf;

    /* renamed from: qi  reason: collision with root package name */
    private String f10780qi;
    private String qv;

    /* renamed from: ri  reason: collision with root package name */
    private iy f10781ri;
    TTAdDislikeToast tU;
    private vv utO;
    private String vv;

    /* renamed from: wb  reason: collision with root package name */
    private ILoader f10782wb;
    private Context yN;
    private boolean KN = true;
    private boolean jC = false;
    private boolean QM = true;
    final AtomicBoolean zJ = new AtomicBoolean(false);
    private final String Gn = "embeded_ad";
    private final qv VgX = new qv(Looper.getMainLooper(), this);
    private final AtomicBoolean kV = new AtomicBoolean(false);
    private final AtomicInteger MSB = new AtomicInteger(0);
    private final AtomicInteger xD = new AtomicInteger(0);
    private final AtomicInteger uV = new AtomicInteger(0);
    private boolean cD = false;
    protected com.bytedance.sdk.openadsdk.AC.LbE LbE = new com.bytedance.sdk.openadsdk.AC.LbE() { // from class: com.bytedance.sdk.openadsdk.activity.TTPlayableLandingPageActivity.8
        @Override // com.bytedance.sdk.openadsdk.AC.LbE
        public void Ry() {
            if (!TTPlayableLandingPageActivity.this.isFinishing() && pIU.fzd(TTPlayableLandingPageActivity.this.utO) && pIU.pjf(TTPlayableLandingPageActivity.this.utO)) {
                TTPlayableLandingPageActivity.this.VgX.removeMessages(2);
                TTPlayableLandingPageActivity.this.VgX.sendMessage(TTPlayableLandingPageActivity.this.Ry(1, 0));
            }
        }

        @Override // com.bytedance.sdk.openadsdk.AC.LbE
        public void tU() {
            if (pIU.fzd(TTPlayableLandingPageActivity.this.utO) && pIU.kj(TTPlayableLandingPageActivity.this.utO)) {
                TTPlayableLandingPageActivity.this.VgX.sendMessageDelayed(TTPlayableLandingPageActivity.this.Ry(0, 0), 1000L);
            }
        }

        @Override // com.bytedance.sdk.openadsdk.AC.LbE
        public void Ry(int i10) {
            if (!pIU.fzd(TTPlayableLandingPageActivity.this.utO) || TTPlayableLandingPageActivity.this.pjf == null) {
                return;
            }
            TTPlayableLandingPageActivity.this.pjf.setProgress(i10);
        }
    };
    private int HVo = 1;

    @Override // android.app.Activity
    public void onBackPressed() {
        super.onBackPressed();
        com.bytedance.sdk.openadsdk.LbE.LbE.QlQ qlQ = this.YrO;
        if (qlQ != null) {
            qlQ.jC();
        }
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        com.bytedance.sdk.openadsdk.vv.Ry.Ry ry;
        super.onCreate(bundle);
        if (!com.bytedance.sdk.openadsdk.core.fzd.QlQ()) {
            finish();
            return;
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        try {
            requestWindowFeature(1);
            getWindow().addFlags(1024);
            getWindow().addFlags(Http2Connection.OKHTTP_CLIENT_WINDOW_SIZE);
            FtF.tU(this);
        } catch (Throwable unused) {
        }
        Ry(bundle);
        vv vvVar = this.utO;
        if (vvVar == null) {
            return;
        }
        this.nvZ = vvVar.KR();
        int FtF = pIU.FtF(this.utO);
        int i10 = 0;
        if (FtF != 0) {
            if (FtF != 1) {
                if (FtF == 2) {
                    setRequestedOrientation(0);
                    this.HVo = 2;
                }
            } else {
                setRequestedOrientation(1);
            }
        } else {
            setRequestedOrientation(14);
        }
        this.yN = this;
        try {
            setContentView(LbE());
            QM();
            KN();
            if (this.nvZ) {
                fzd();
                this.FQj.Ry(false, (com.bytedance.sdk.openadsdk.AC.QlQ) null);
            } else {
                Ry();
                jOT();
                if (!TextUtils.isEmpty(this.f10780qi)) {
                    this.f10782wb = com.bytedance.sdk.openadsdk.ISU.tU.Ry().tU();
                    int Ry = com.bytedance.sdk.openadsdk.ISU.tU.Ry().Ry(this.f10782wb, this.f10780qi);
                    this.NpP = Ry;
                    if (Ry > 0) {
                        i10 = 2;
                    }
                    this.MC = i10;
                }
                jC();
                com.bytedance.sdk.openadsdk.LbE.LbE.QlQ qlQ = this.YrO;
                if (qlQ != null) {
                    qlQ.ISU();
                }
            }
            ISU();
            zJ.Ry.Ry(SystemClock.elapsedRealtime() - elapsedRealtime, this.utO, "embeded_ad", this.f10782wb, this.f10780qi);
            if (this.nvZ && (ry = this.FQj) != null) {
                ry.Ry();
            }
        } catch (Throwable unused2) {
            finish();
        }
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        com.bytedance.sdk.openadsdk.vv.Ry.Ry ry = this.FQj;
        if (ry != null) {
            ry.LbE();
        }
        com.bytedance.sdk.openadsdk.LbE.LbE.QlQ qlQ = this.YrO;
        if (qlQ != null) {
            qlQ.Ry(true);
            this.YrO.AC();
        }
        this.VgX.removeCallbacksAndMessages(null);
        try {
            if (getWindow() != null) {
                ((ViewGroup) getWindow().getDecorView()).removeAllViews();
            }
        } catch (Throwable unused) {
        }
        if (!TextUtils.isEmpty(this.f10780qi)) {
            zJ.Ry.Ry(this.xD.get(), this.MSB.get(), this.utO);
        }
        com.bytedance.sdk.openadsdk.ISU.tU.Ry().Ry(this.f10782wb);
        com.bytedance.sdk.component.QM.LbE lbE = this.QlQ;
        if (lbE != null) {
            qi.Ry(lbE.getWebView());
            this.QlQ.AC();
        }
        this.QlQ = null;
        iy iyVar = this.f10781ri;
        if (iyVar != null) {
            iyVar.jOT();
        }
        iy iyVar2 = this.eJ;
        if (iyVar2 != null) {
            iyVar2.jOT();
        }
        jC jCVar = this.f10777cm;
        if (jCVar != null) {
            jCVar.xD();
        }
        jOT jot = this.Jl;
        if (jot != null) {
            jot.zJ(true);
        }
        Gn gn2 = this.Ry;
        if (gn2 != null) {
            gn2.tU();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        iy iyVar = this.f10781ri;
        if (iyVar != null) {
            iyVar.tU(false);
        }
        jC jCVar = this.f10777cm;
        if (jCVar != null) {
            jCVar.Ry(true);
            this.f10777cm.zJ(false);
        }
        DeviceUtils.AudioInfoReceiver.tU((com.bytedance.sdk.openadsdk.AC.ISU) this);
        com.bytedance.sdk.openadsdk.vv.Ry.Ry ry = this.FQj;
        if (ry != null) {
            ry.zJ();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    public void onResume() {
        boolean z10;
        super.onResume();
        iy iyVar = this.f10781ri;
        if (iyVar != null) {
            iyVar.BOt();
            com.bytedance.sdk.component.QM.LbE lbE = this.QlQ;
            if (lbE != null) {
                iy iyVar2 = this.f10781ri;
                if (lbE.getVisibility() == 0) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                iyVar2.tU(z10);
            }
        }
        iy iyVar3 = this.eJ;
        if (iyVar3 != null) {
            iyVar3.BOt();
        }
        jC jCVar = this.f10777cm;
        if (jCVar != null) {
            jCVar.zJ(true);
        }
        jOT jot = this.Jl;
        if (jot != null) {
            jot.ISU();
        }
        DeviceUtils.AudioInfoReceiver.Ry((com.bytedance.sdk.openadsdk.AC.ISU) this);
        if (DeviceUtils.ISU() == 0) {
            this.cD = true;
        }
        zJ(this.cD);
        com.bytedance.sdk.openadsdk.vv.Ry.Ry ry = this.FQj;
        if (ry != null) {
            ry.tU();
        }
    }

    @Override // android.app.Activity
    protected void onSaveInstanceState(Bundle bundle) {
        String str;
        if (bundle == null) {
            bundle = new Bundle();
        }
        try {
            vv vvVar = this.utO;
            if (vvVar != null) {
                str = vvVar.Qd().toString();
            } else {
                str = null;
            }
            bundle.putString("material_meta", str);
            bundle.putInt("sdk_version", this.fzd);
            bundle.putString("adid", this.ACI);
            bundle.putString("log_extra", this.vv);
            bundle.putInt(BoxEvent.FIELD_SOURCE, this.f10779kp);
            bundle.putBoolean("ad_pending_download", this.f10776bi);
            bundle.putString("url", this.pIU);
            bundle.putString("web_title", this.qv);
            bundle.putString("event_tag", "embeded_ad");
        } catch (Throwable unused) {
        }
        super.onSaveInstanceState(bundle);
    }

    @Override // android.app.Activity
    protected void onStart() {
        super.onStart();
        com.bytedance.sdk.openadsdk.LbE.LbE.QlQ qlQ = this.YrO;
        if (qlQ != null) {
            qlQ.BOt();
        }
    }

    @Override // android.app.Activity
    protected void onStop() {
        super.onStop();
        com.bytedance.sdk.openadsdk.LbE.LbE.QlQ qlQ = this.YrO;
        if (qlQ != null) {
            qlQ.QM();
        }
        jOT jot = this.Jl;
        if (jot != null) {
            jot.jC();
        }
    }

    private void AC() {
        TTAdDislikeToast tTAdDislikeToast = this.tU;
        if (tTAdDislikeToast != null) {
            tTAdDislikeToast.show(TTAdDislikeToast.getDislikeTip());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void BOt() {
        if (this.kV.getAndSet(true)) {
            return;
        }
        if (pIU.pIU(this.utO) && (!this.jC || !this.KN)) {
            if (this.FtF == null || this.pjf == null) {
                return;
            }
            com.bytedance.sdk.openadsdk.core.tU.Ry ry = new com.bytedance.sdk.openadsdk.core.tU.Ry(this, this.utO, "embeded_ad", this.f10779kp);
            ry.Ry(this.gM);
            this.FtF.Ry(this.utO, "embeded_ad", ry);
            uV.Ry((View) this.FtF, 0);
            uV.Ry((View) this.pjf, 8);
            uV.Ry((View) this.AC, 8);
            return;
        }
        com.bytedance.sdk.component.QM.LbE lbE = this.QlQ;
        if (lbE == null || this.pjf == null) {
            return;
        }
        uV.Ry((View) lbE, 0);
        uV.Ry((View) this.pjf, 8);
    }

    private void ISU() {
        int i10 = FtF.LbE().VgX(String.valueOf(this.utO.UMT())).FtF;
        if (i10 >= 0) {
            this.VgX.sendEmptyMessageDelayed(1, i10 * 1000);
        } else {
            uV.Ry((View) this.BOt, 0);
        }
    }

    private void KN() {
        if (this.utO.HVo() == 4) {
            this.gM = com.bytedance.sdk.openadsdk.ACI.Ry.Ry.ISU.Ry(this.yN, this.utO, "interaction");
        }
    }

    private void QM() {
        RelativeLayout relativeLayout = this.BOt;
        if (relativeLayout != null) {
            relativeLayout.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTPlayableLandingPageActivity.2
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    if (TTPlayableLandingPageActivity.this.YrO != null) {
                        TTPlayableLandingPageActivity.this.YrO.jC();
                    }
                    TTPlayableLandingPageActivity.this.VgX.sendMessage(TTPlayableLandingPageActivity.this.Ry(4, 0));
                    TTPlayableLandingPageActivity.this.Ry("playable_close");
                    TTPlayableLandingPageActivity.this.finish();
                }
            });
        }
        kj kjVar = this.jOT;
        if (kjVar != null) {
            kjVar.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTPlayableLandingPageActivity.3
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    TTPlayableLandingPageActivity.this.tU();
                }
            });
        }
        fzd fzdVar = this.AC;
        if (fzdVar != null) {
            fzdVar.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTPlayableLandingPageActivity.4
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    TTPlayableLandingPageActivity tTPlayableLandingPageActivity = TTPlayableLandingPageActivity.this;
                    tTPlayableLandingPageActivity.cD = !tTPlayableLandingPageActivity.cD;
                    TTPlayableLandingPageActivity tTPlayableLandingPageActivity2 = TTPlayableLandingPageActivity.this;
                    tTPlayableLandingPageActivity2.zJ(tTPlayableLandingPageActivity2.cD);
                    if (TTPlayableLandingPageActivity.this.f10777cm != null) {
                        TTPlayableLandingPageActivity.this.f10777cm.Ry(TTPlayableLandingPageActivity.this.cD);
                    }
                }
            });
        }
        if (this.nvZ) {
            return;
        }
        this.QlQ.setBackgroundColor(-16777216);
        uV.Ry((View) this.QlQ, 4);
        this.pjf.tU(this.utO, this.HVo);
    }

    private void fzd() {
        com.bytedance.sdk.openadsdk.core.tU.Ry ry = new com.bytedance.sdk.openadsdk.core.tU.Ry(this, this.utO, "embeded_ad", this.f10779kp) { // from class: com.bytedance.sdk.openadsdk.activity.TTPlayableLandingPageActivity.7
            @Override // com.bytedance.sdk.openadsdk.core.tU.Ry, com.bytedance.sdk.openadsdk.core.tU.tU, com.bytedance.sdk.openadsdk.core.tU.zJ
            public void Ry(View view, float f10, float f11, float f12, float f13, SparseArray<zJ.Ry> sparseArray, boolean z10) {
                vv vvVar = ((com.bytedance.sdk.openadsdk.core.tU.tU) this).KN;
                if (vvVar != null && vvVar.eJ() == 1 && !z10) {
                    return;
                }
                super.Ry(view, f10, f11, f12, f13, sparseArray, z10);
                TTPlayableLandingPageActivity.this.f10776bi = true;
                TTPlayableLandingPageActivity.this.iy = true;
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("playable_url", TTPlayableLandingPageActivity.this.pIU);
                } catch (JSONException e10) {
                    AC.Ry("TTPWPActivity", "onClick JSON ERROR", e10);
                }
                com.bytedance.sdk.openadsdk.LbE.zJ.tU(TTPlayableLandingPageActivity.this.utO, ((com.bytedance.sdk.openadsdk.core.tU.tU) this).ISU, "click_playable_download_button_loading", jSONObject);
            }
        };
        ry.Ry(this.gM);
        com.bytedance.sdk.openadsdk.vv.Ry.Ry ry2 = this.FQj;
        if (ry2 != null) {
            ry2.Ry(ry);
        }
    }

    private void jC() {
        com.bytedance.sdk.component.QM.LbE lbE = this.QlQ;
        if (lbE == null) {
            return;
        }
        lbE.setLandingPage(true);
        this.QlQ.setTag("landingpage");
        this.QlQ.setMaterialMeta(this.utO.kf());
        jOT Ry = new jOT(this.utO, this.QlQ.getWebView(), new com.bytedance.sdk.openadsdk.LbE.BOt() { // from class: com.bytedance.sdk.openadsdk.activity.TTPlayableLandingPageActivity.12
            @Override // com.bytedance.sdk.openadsdk.LbE.BOt
            public void Ry(int i10) {
                zJ.Ry.Ry(TTPlayableLandingPageActivity.this.NpP, TTPlayableLandingPageActivity.this.uV.get(), TTPlayableLandingPageActivity.this.xD.get(), TTPlayableLandingPageActivity.this.MSB.get() - TTPlayableLandingPageActivity.this.xD.get(), TTPlayableLandingPageActivity.this.utO, "embeded_ad", i10);
            }
        }, this.MC).Ry(true);
        this.Jl = Ry;
        Ry.Ry("embeded_ad");
        this.Jl.Ry(this.YrO);
        this.Jl.Ry(this.f10777cm);
        this.QlQ.setWebViewClient(new com.bytedance.sdk.openadsdk.core.widget.Ry.QlQ(this.yN, this.f10781ri, this.ACI, this.Jl, true) { // from class: com.bytedance.sdk.openadsdk.activity.TTPlayableLandingPageActivity.13
            @Override // com.bytedance.sdk.openadsdk.core.widget.Ry.QlQ, android.webkit.WebViewClient
            public void onPageFinished(WebView webView, String str) {
                super.onPageFinished(webView, str);
                TTPlayableLandingPageActivity.this.jC = true;
                if (TTPlayableLandingPageActivity.this.isFinishing()) {
                    return;
                }
                if (TTPlayableLandingPageActivity.this.f10777cm != null) {
                    TTPlayableLandingPageActivity.this.f10777cm.QM(str);
                }
                try {
                    TTPlayableLandingPageActivity.this.LbE.tU();
                } catch (Throwable unused) {
                }
                try {
                    if (TTPlayableLandingPageActivity.this.f10778kj != null) {
                        TTPlayableLandingPageActivity.this.f10778kj.setVisibility(8);
                    }
                    if (TTPlayableLandingPageActivity.this.KN) {
                        TTPlayableLandingPageActivity.this.BOt();
                        TTPlayableLandingPageActivity.this.Ry("py_loading_success");
                        iy iyVar = this.zJ;
                        if (iyVar != null) {
                            iyVar.tU(true);
                        }
                    }
                } catch (Throwable unused2) {
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.widget.Ry.QlQ, android.webkit.WebViewClient
            public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
                super.onPageStarted(webView, str, bitmap);
            }

            @Override // com.bytedance.sdk.openadsdk.core.widget.Ry.QlQ, android.webkit.WebViewClient
            public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
                super.onReceivedError(webView, webResourceRequest, webResourceError);
                TTPlayableLandingPageActivity.this.KN = false;
                if (TTPlayableLandingPageActivity.this.f10777cm == null || webResourceError == null || webResourceRequest == null) {
                    return;
                }
                TTPlayableLandingPageActivity.this.f10777cm.Ry(webResourceError.getErrorCode(), String.valueOf(webResourceError.getDescription()), String.valueOf(webResourceRequest.getUrl()));
            }

            @Override // com.bytedance.sdk.openadsdk.core.widget.Ry.QlQ, android.webkit.WebViewClient
            public void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
                if (TTPlayableLandingPageActivity.this.pIU != null && webResourceRequest != null && webResourceRequest.getUrl() != null && TTPlayableLandingPageActivity.this.pIU.equals(webResourceRequest.getUrl().toString())) {
                    TTPlayableLandingPageActivity.this.KN = false;
                }
                if (TTPlayableLandingPageActivity.this.f10777cm != null && webResourceRequest != null) {
                    try {
                        TTPlayableLandingPageActivity.this.f10777cm.Ry(webResourceRequest.isForMainFrame(), webResourceRequest.getUrl().toString(), webResourceResponse.getStatusCode());
                    } catch (Throwable unused) {
                    }
                }
                super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
            }

            @Override // com.bytedance.sdk.openadsdk.core.widget.Ry.QlQ, android.webkit.WebViewClient
            public WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
                int i10;
                try {
                    if (TTPlayableLandingPageActivity.this.f10777cm != null) {
                        TTPlayableLandingPageActivity.this.f10777cm.BOt(str);
                    }
                    if (!TextUtils.isEmpty(TTPlayableLandingPageActivity.this.f10780qi)) {
                        TTPlayableLandingPageActivity.this.MSB.incrementAndGet();
                    }
                    long currentTimeMillis = System.currentTimeMillis();
                    WebResourceResponseModel Ry2 = com.bytedance.sdk.openadsdk.ISU.tU.Ry().Ry(TTPlayableLandingPageActivity.this.f10782wb, TTPlayableLandingPageActivity.this.f10780qi, str);
                    long currentTimeMillis2 = System.currentTimeMillis();
                    if (TTPlayableLandingPageActivity.this.YrO != null) {
                        BOt.Ry Ry3 = com.bytedance.sdk.component.adexpress.LbE.BOt.Ry(str);
                        if (Ry2 != null && Ry2.getWebResourceResponse() != null) {
                            i10 = 1;
                        } else {
                            i10 = 2;
                        }
                        if (Ry3 == BOt.Ry.HTML) {
                            TTPlayableLandingPageActivity.this.YrO.Ry(str, currentTimeMillis, currentTimeMillis2, i10);
                        } else if (Ry3 == BOt.Ry.JS) {
                            TTPlayableLandingPageActivity.this.YrO.tU(str, currentTimeMillis, currentTimeMillis2, i10);
                        }
                    }
                    if (Ry2 != null && Ry2.getWebResourceResponse() != null) {
                        TTPlayableLandingPageActivity.this.xD.incrementAndGet();
                        if (TTPlayableLandingPageActivity.this.f10777cm != null) {
                            TTPlayableLandingPageActivity.this.f10777cm.jOT(str);
                        }
                        return Ry2.getWebResourceResponse();
                    }
                    if (Ry2 != null && Ry2.getMsg() == 2) {
                        TTPlayableLandingPageActivity.this.uV.incrementAndGet();
                    }
                    return super.shouldInterceptRequest(webView, str);
                } catch (Exception unused) {
                    return super.shouldInterceptRequest(webView, str);
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.widget.Ry.QlQ, android.webkit.WebViewClient
            public void onReceivedError(WebView webView, int i10, String str, String str2) {
                super.onReceivedError(webView, i10, str, str2);
            }
        });
        Ry(this.QlQ);
        com.bytedance.sdk.openadsdk.utils.vv.Ry(this.QlQ, this.pIU);
        jC jCVar = this.f10777cm;
        if (jCVar != null) {
            jCVar.jC(this.pIU);
        }
        this.QlQ.setWebChromeClient(new com.bytedance.sdk.openadsdk.core.widget.Ry.LbE(this.f10781ri, this.Jl) { // from class: com.bytedance.sdk.openadsdk.activity.TTPlayableLandingPageActivity.14
            @Override // com.bytedance.sdk.openadsdk.core.widget.Ry.LbE, android.webkit.WebChromeClient
            public void onProgressChanged(WebView webView, int i10) {
                super.onProgressChanged(webView, i10);
                if (TTPlayableLandingPageActivity.this.isFinishing()) {
                    return;
                }
                try {
                    TTPlayableLandingPageActivity.this.LbE.Ry(i10);
                } catch (Throwable unused) {
                }
                if (TTPlayableLandingPageActivity.this.f10778kj != null) {
                    if (i10 == 100) {
                        TTPlayableLandingPageActivity.this.jC = true;
                        TTPlayableLandingPageActivity.this.f10778kj.setVisibility(8);
                        TTPlayableLandingPageActivity.this.BOt();
                        return;
                    }
                    TTPlayableLandingPageActivity.this.f10778kj.setProgress(i10);
                }
            }
        });
        this.QlQ.setOnTouchListener(new View.OnTouchListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTPlayableLandingPageActivity.15
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view, MotionEvent motionEvent) {
                if (TTPlayableLandingPageActivity.this.Jl != null) {
                    TTPlayableLandingPageActivity.this.Jl.Ry(motionEvent);
                    return false;
                }
                return false;
            }
        });
    }

    private void jOT() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(this.utO);
        this.YrO = new com.bytedance.sdk.openadsdk.LbE.FtF(3, "embeded_ad", this.utO);
        this.f10781ri = new iy(this);
        this.f10781ri.tU(this.QlQ).Ry(this.utO).Ry(arrayList).zJ(this.ACI).LbE(this.vv).tU("embeded_ad").tU(this.f10779kp).Ry(this).Ry(this.YrO).Ry(this.LbE).Ry(this.QlQ).QlQ(this.utO.HPA());
        QlQ();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void yN() {
        TTAdDislikeToast tTAdDislikeToast = this.tU;
        if (tTAdDislikeToast != null) {
            tTAdDislikeToast.show(TTAdDislikeToast.getDislikeSendTip());
        }
    }

    private View LbE() {
        com.bytedance.sdk.openadsdk.core.QlQ.zJ zJVar = new com.bytedance.sdk.openadsdk.core.QlQ.zJ(this);
        zJVar.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        if (this.nvZ) {
            this.FQj = new com.bytedance.sdk.openadsdk.vv.Ry.Ry(this.yN, this.utO, this.HVo, this.cD, zJVar, true);
        } else {
            this.QlQ = new com.bytedance.sdk.component.QM.LbE(this);
            this.QlQ.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
            this.QlQ.setVisibility(4);
            this.f10778kj = new com.bytedance.sdk.openadsdk.core.QlQ.KN(this, null, 16973855);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, uV.zJ(this, 3.0f));
            layoutParams.gravity = 49;
            this.f10778kj.setLayoutParams(layoutParams);
            this.f10778kj.setProgress(1);
            this.f10778kj.setProgressDrawable(QM.Ry(this, "tt_browser_progress_style"));
            this.pjf = new com.bytedance.sdk.openadsdk.core.widget.jOT(this);
            this.pjf.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
            this.pjf.setClickable(true);
            this.pjf.setFocusable(true);
            this.FtF = new com.bytedance.sdk.openadsdk.core.widget.BOt(this);
            this.FtF.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        }
        this.AC = new fzd(this);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(uV.zJ(this, 28.0f), uV.zJ(this, 28.0f));
        layoutParams2.leftMargin = uV.zJ(this, 12.0f);
        layoutParams2.topMargin = uV.zJ(this, 20.0f);
        this.AC.setLayoutParams(layoutParams2);
        this.AC.setScaleType(ImageView.ScaleType.CENTER);
        this.AC.setImageDrawable(QM.Ry(this, "tt_unmute_wrapper"));
        this.jOT = new kj(this);
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-2, uV.zJ(this, 28.0f));
        layoutParams3.gravity = 8388661;
        layoutParams3.leftMargin = uV.zJ(this, 16.0f);
        layoutParams3.rightMargin = uV.zJ(this, 80.0f);
        layoutParams3.topMargin = uV.zJ(this, 20.0f);
        this.jOT.setLayoutParams(layoutParams3);
        this.jOT.setGravity(17);
        this.jOT.setText(com.bytedance.sdk.component.utils.vv.Ry(this, "tt_reward_feedback"));
        this.jOT.setTextColor(-1);
        this.jOT.setTextSize(14.0f);
        this.BOt = new com.bytedance.sdk.openadsdk.core.QlQ.ISU(this);
        FrameLayout.LayoutParams layoutParams4 = new FrameLayout.LayoutParams(uV.zJ(this, 28.0f), uV.zJ(this, 28.0f));
        layoutParams4.gravity = 8388661;
        layoutParams4.topMargin = uV.zJ(this, 20.0f);
        layoutParams4.rightMargin = uV.zJ(this, 24.0f);
        this.BOt.setLayoutParams(layoutParams4);
        this.BOt.setBackground(QM.Ry(this, "tt_mute_btn_bg"));
        this.BOt.setGravity(17);
        this.BOt.setVisibility(8);
        com.bytedance.sdk.openadsdk.core.QlQ.LbE lbE = new com.bytedance.sdk.openadsdk.core.QlQ.LbE(this);
        lbE.setLayoutParams(new RelativeLayout.LayoutParams(uV.zJ(this, 12.0f), uV.zJ(this, 12.0f)));
        lbE.setImageDrawable(com.bytedance.sdk.component.utils.vv.zJ(this, "tt_video_close_drawable"));
        lbE.setVisibility(0);
        this.BOt.addView(lbE);
        if (!this.nvZ) {
            zJVar.addView(this.QlQ);
            zJVar.addView(this.f10778kj);
            zJVar.addView(this.FtF);
            zJVar.addView(this.pjf);
        }
        zJVar.addView(this.AC);
        zJVar.addView(this.jOT);
        zJVar.addView(this.BOt);
        return zJVar;
    }

    private void QlQ() {
        if (this.f10777cm != null) {
            return;
        }
        if (com.bytedance.sdk.openadsdk.core.QM.tU().FtF()) {
            com.bytedance.sdk.openadsdk.vv.ISU.Ry(Fyd);
        }
        com.bytedance.sdk.openadsdk.vv.Ry ry = new com.bytedance.sdk.openadsdk.vv.Ry() { // from class: com.bytedance.sdk.openadsdk.activity.TTPlayableLandingPageActivity.9
            @Override // com.bytedance.sdk.openadsdk.vv.Ry
            public void Ry(int i10, String str) {
                super.Ry(i10, str);
                if (pIU.pIU(TTPlayableLandingPageActivity.this.utO)) {
                    TTPlayableLandingPageActivity.this.VgX.sendMessage(TTPlayableLandingPageActivity.this.Ry(3, pIU.Ry(i10)));
                    TTPlayableLandingPageActivity.this.BOt();
                }
            }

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
            public void Ry(JSONObject jSONObject) {
                com.bytedance.sdk.openadsdk.LbE.zJ.tU(TTPlayableLandingPageActivity.this.utO, "embeded_ad", "playable_track", jSONObject);
            }
        };
        com.bytedance.sdk.openadsdk.vv.zJ zJVar = new com.bytedance.sdk.openadsdk.vv.zJ() { // from class: com.bytedance.sdk.openadsdk.activity.TTPlayableLandingPageActivity.10
            @Override // com.bytedance.sdk.openadsdk.vv.zJ
            public void Ry(String str, JSONObject jSONObject) {
                TTPlayableLandingPageActivity.this.f10781ri.Ry(str, jSONObject);
            }
        };
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("cid", this.ACI);
            jSONObject.put("log_extra", this.vv);
            this.f10777cm = jC.Ry(getApplicationContext(), this.QlQ.getWebView(), zJVar, ry).ISU(this.pIU).QlQ(com.bytedance.sdk.openadsdk.common.tU.Ry(FtF.Ry())).Ry(com.bytedance.sdk.openadsdk.common.tU.Ry()).zJ(jSONObject).tU(com.bytedance.sdk.openadsdk.common.tU.QlQ()).Ry("sdkEdition", com.bytedance.sdk.openadsdk.common.tU.zJ()).LbE(com.bytedance.sdk.openadsdk.common.tU.LbE()).LbE(false).Ry(this.cD).Ry(pIU.ri(this.utO)).tU(pIU.ri(this.utO)).QlQ(true);
        } catch (Throwable unused) {
        }
        if (this.f10777cm == null) {
            AC.Ry("Pangle", "new PlayablePlugin Object failed, mPlayablePlugin is null");
            return;
        }
        if (!TextUtils.isEmpty(pIU.jOT(this.utO))) {
            this.f10777cm.zJ(pIU.jOT(this.utO));
        }
        Set<String> jOT = this.f10777cm.jOT();
        final WeakReference weakReference = new WeakReference(this.f10777cm);
        for (String str : jOT) {
            if (!"subscribe_app_ad".equals(str) && !"adInfo".equals(str) && !"webview_time_track".equals(str) && !"download_app_ad".equals(str)) {
                this.f10781ri.Ry().Ry(str, new com.bytedance.sdk.component.Ry.QlQ<JSONObject, JSONObject>() { // from class: com.bytedance.sdk.openadsdk.activity.TTPlayableLandingPageActivity.11
                    @Override // com.bytedance.sdk.component.Ry.QlQ
                    public JSONObject Ry(JSONObject jSONObject2, com.bytedance.sdk.component.Ry.KN kn2) {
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

    protected void tU() {
        if (this.utO == null || isFinishing()) {
            return;
        }
        if (this.zJ.get()) {
            AC();
            return;
        }
        if (this.Ry == null) {
            zJ();
        }
        this.Ry.Ry(new Gn.Ry() { // from class: com.bytedance.sdk.openadsdk.activity.TTPlayableLandingPageActivity.6
            @Override // com.bytedance.sdk.openadsdk.core.Gn.Ry
            public void Ry() {
            }

            @Override // com.bytedance.sdk.openadsdk.core.Gn.Ry
            public void Ry(int i10, String str) {
                if (TTPlayableLandingPageActivity.this.zJ.get() || TextUtils.isEmpty(str)) {
                    return;
                }
                TTPlayableLandingPageActivity.this.zJ.set(true);
                TTPlayableLandingPageActivity.this.yN();
            }
        });
        Gn gn2 = this.Ry;
        if (gn2 != null) {
            gn2.Ry();
        }
    }

    void zJ() {
        vv vvVar = this.utO;
        if (vvVar != null) {
            this.Ry = new com.bytedance.sdk.openadsdk.zJ.zJ(this, vvVar.Cn(), this.utO.SaP(), this.utO.Qd().toString(), "playable");
        }
        if (this.tU == null) {
            this.tU = new TTAdDislikeToast(this);
            ((FrameLayout) findViewById(16908290)).addView(this.tU);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Message Ry(int i10, int i11) {
        Message obtain = Message.obtain();
        obtain.what = 2;
        obtain.arg1 = i10;
        if (i10 == 3) {
            obtain.arg2 = i11;
        }
        return obtain;
    }

    private void Ry(Bundle bundle) {
        Intent intent = getIntent();
        if (intent != null) {
            this.fzd = intent.getIntExtra("sdk_version", 1);
            this.ACI = intent.getStringExtra("adid");
            this.vv = intent.getStringExtra("log_extra");
            this.f10779kp = intent.getIntExtra(BoxEvent.FIELD_SOURCE, -1);
            this.f10776bi = intent.getBooleanExtra("ad_pending_download", false);
            this.pIU = intent.getStringExtra("url");
            this.f10780qi = intent.getStringExtra("gecko_id");
            this.qv = intent.getStringExtra("web_title");
            if (com.bytedance.sdk.openadsdk.multipro.tU.zJ()) {
                String stringExtra = intent.getStringExtra(TTAdConstant.MULTI_PROCESS_MATERIALMETA);
                if (stringExtra != null) {
                    try {
                        this.utO = com.bytedance.sdk.openadsdk.core.tU.Ry(new JSONObject(stringExtra));
                    } catch (Exception e10) {
                        AC.Ry("TTPWPActivity", "TTPlayableLandingPageActivity - onCreate MultiGlobalInfo : ", e10);
                    }
                }
            } else {
                this.utO = com.bytedance.sdk.openadsdk.core.qv.Ry().tU();
                com.bytedance.sdk.openadsdk.core.qv.Ry().KN();
            }
        }
        if (bundle != null) {
            try {
                this.fzd = bundle.getInt("sdk_version", 1);
                this.ACI = bundle.getString("adid");
                this.vv = bundle.getString("log_extra");
                this.f10779kp = bundle.getInt(BoxEvent.FIELD_SOURCE, -1);
                this.f10776bi = bundle.getBoolean("ad_pending_download", false);
                this.pIU = bundle.getString("url");
                this.qv = bundle.getString("web_title");
                String string = bundle.getString("material_meta", null);
                if (!TextUtils.isEmpty(string)) {
                    this.utO = com.bytedance.sdk.openadsdk.core.tU.Ry(new JSONObject(string));
                }
            } catch (Throwable unused) {
            }
        }
        if (this.utO == null) {
            AC.Ry("TTPWPActivity", "material is null, no data to display");
            finish();
            return;
        }
        try {
            this.cD = FtF.LbE().FtF(this.utO.MSB().getCodeId());
        } catch (Throwable th2) {
            AC.Ry("TTPWPActivity", th2.getMessage());
        }
    }

    protected void zJ(boolean z10) {
        Drawable Ry;
        try {
            this.cD = z10;
            if (z10) {
                Ry = QM.Ry(this.yN, "tt_mute_wrapper");
            } else {
                Ry = QM.Ry(this.yN, "tt_unmute_wrapper");
            }
            this.AC.setImageDrawable(Ry);
            jC jCVar = this.f10777cm;
            if (jCVar != null) {
                jCVar.Ry(z10);
            }
            com.bytedance.sdk.openadsdk.vv.Ry.Ry ry = this.FQj;
            if (ry != null) {
                ry.Ry(z10);
            }
        } catch (Exception e10) {
            AC.Ry("TTPWPActivity", e10.getMessage());
        }
    }

    protected void Ry() {
        if (this.pjf == null) {
            return;
        }
        vv vvVar = this.utO;
        if (vvVar != null && !pIU.fzd(vvVar)) {
            this.pjf.zJ();
            return;
        }
        this.pjf.tU(this.utO, this.HVo);
        if (this.pjf.getDownloadButton() != null) {
            com.bytedance.sdk.openadsdk.core.tU.Ry ry = new com.bytedance.sdk.openadsdk.core.tU.Ry(this, this.utO, "embeded_ad", this.f10779kp) { // from class: com.bytedance.sdk.openadsdk.activity.TTPlayableLandingPageActivity.5
                @Override // com.bytedance.sdk.openadsdk.core.tU.Ry, com.bytedance.sdk.openadsdk.core.tU.tU, com.bytedance.sdk.openadsdk.core.tU.zJ
                public void Ry(View view, float f10, float f11, float f12, float f13, SparseArray<zJ.Ry> sparseArray, boolean z10) {
                    vv vvVar2 = ((com.bytedance.sdk.openadsdk.core.tU.tU) this).KN;
                    if (vvVar2 != null && vvVar2.eJ() == 1 && !z10) {
                        return;
                    }
                    super.Ry(view, f10, f11, f12, f13, sparseArray, z10);
                    TTPlayableLandingPageActivity.this.f10776bi = true;
                    TTPlayableLandingPageActivity.this.iy = true;
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("playable_url", TTPlayableLandingPageActivity.this.pIU);
                    } catch (JSONException e10) {
                        AC.Ry("TTPWPActivity", "onClick JSON ERROR", e10);
                    }
                    com.bytedance.sdk.openadsdk.LbE.zJ.tU(TTPlayableLandingPageActivity.this.utO, ((com.bytedance.sdk.openadsdk.core.tU.tU) this).ISU, "click_playable_download_button_loading", jSONObject);
                }
            };
            ry.Ry(this.gM);
            this.pjf.getDownloadButton().setOnClickListener(ry);
        }
        if (pIU.pjf(this.utO)) {
            this.VgX.sendMessageDelayed(Ry(2, pIU.Ry(2)), pIU.eJ(this.utO));
        }
    }

    private void Ry(com.bytedance.sdk.component.QM.LbE lbE) {
        if (lbE == null) {
            return;
        }
        com.bytedance.sdk.openadsdk.core.widget.Ry.zJ.Ry(this.yN).Ry(false).tU(false).Ry(lbE.getWebView());
        lbE.setUserAgentString(com.bytedance.sdk.openadsdk.utils.FtF.Ry(lbE.getWebView(), this.fzd));
        lbE.setMixedContentMode(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Ry(String str) {
        com.bytedance.sdk.openadsdk.LbE.zJ.Ry(System.currentTimeMillis(), this.utO, "embeded_ad", str);
    }

    @Override // com.bytedance.sdk.component.utils.qv.Ry
    public void Ry(Message message) {
        int i10 = message.what;
        if (i10 == 1) {
            uV.Ry((View) this.BOt, 0);
        } else if (i10 != 2) {
        } else {
            com.bytedance.sdk.openadsdk.core.widget.jOT jot = this.pjf;
            if (jot == null || !jot.LbE()) {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("remove_loading_page_type", message.arg1);
                    int i11 = message.arg2;
                    if (i11 != 0) {
                        jSONObject.put("remove_loading_page_reason", i11);
                    }
                    jSONObject.put("playable_url", this.pIU);
                    com.bytedance.sdk.openadsdk.core.widget.jOT jot2 = this.pjf;
                    jSONObject.put(IronSourceConstants.EVENTS_DURATION, jot2 != null ? jot2.getDisplayDuration() : 0L);
                } catch (JSONException e10) {
                    AC.Ry("TTPWPActivity", "handleMsg json error", e10);
                }
                com.bytedance.sdk.openadsdk.LbE.zJ.tU(this.utO, "embeded_ad", "remove_loading_page", jSONObject);
                this.VgX.removeMessages(2);
                com.bytedance.sdk.openadsdk.core.widget.jOT jot3 = this.pjf;
                if (jot3 != null) {
                    jot3.zJ();
                }
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.tU.LbE
    public void Ry(boolean z10) {
        com.bytedance.sdk.openadsdk.ACI.Ry.Ry.KN kn2;
        this.f10776bi = true;
        this.iy = z10;
        if (!z10) {
            try {
                Toast.makeText(this.yN, "Download later", 0).show();
            } catch (Throwable unused) {
            }
        }
        if (!this.iy || (kn2 = this.gM) == null) {
            return;
        }
        kn2.LbE();
    }

    @Override // com.bytedance.sdk.openadsdk.AC.ISU
    public void Ry(int i10) {
        zJ(i10 <= 0);
    }
}
