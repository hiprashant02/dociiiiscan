package com.bytedance.sdk.openadsdk.activity;

import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.AsyncTask;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.DownloadListener;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;
import com.box.androidsdk.content.models.BoxEvent;
import com.bykv.vk.openvk.preload.falconx.loader.ILoader;
import com.bykv.vk.openvk.preload.geckox.model.WebResourceResponseModel;
import com.bytedance.sdk.component.QlQ.pjf;
import com.bytedance.sdk.component.utils.AC;
import com.bytedance.sdk.component.utils.kj;
import com.bytedance.sdk.component.utils.kp;
import com.bytedance.sdk.openadsdk.ACI.Ry.Ry.ISU;
import com.bytedance.sdk.openadsdk.ApmHelper;
import com.bytedance.sdk.openadsdk.LbE.BOt;
import com.bytedance.sdk.openadsdk.LbE.jOT;
import com.bytedance.sdk.openadsdk.LbE.zJ;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.bytedance.sdk.openadsdk.common.fzd;
import com.bytedance.sdk.openadsdk.core.FtF;
import com.bytedance.sdk.openadsdk.core.iy;
import com.bytedance.sdk.openadsdk.core.model.vv;
import com.bytedance.sdk.openadsdk.core.qv;
import com.bytedance.sdk.openadsdk.core.widget.Ry.KN;
import com.bytedance.sdk.openadsdk.utils.qi;
import com.bytedance.sdk.openadsdk.utils.uV;
import com.bytedance.sdk.openadsdk.utils.xD;
import java.lang.ref.WeakReference;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import okhttp3.internal.http2.Http2Connection;
import org.json.JSONArray;
import org.json.JSONObject;
import y3.a;
import y3.b;
import y3.c;
/* loaded from: classes.dex */
public abstract class TTVideoLandingPageActivity extends TTBaseActivity implements com.bytedance.sdk.openadsdk.BOt.LbE {
    protected FrameLayout AC;
    protected iy BOt;
    private int FBi;
    protected TextView Gn;
    private ILoader HVo;
    protected KN.Ry Jl;
    protected int KN;
    protected TextView LbE;
    protected com.bytedance.sdk.openadsdk.multipro.tU.Ry MC;
    protected int NpP;
    protected String QM;
    protected Context QlQ;
    protected com.bytedance.sdk.component.QM.LbE Ry;
    protected fzd VgX;
    protected String YrO;

    /* renamed from: bi  reason: collision with root package name */
    protected Button f10786bi;

    /* renamed from: cm  reason: collision with root package name */
    protected jOT f10787cm;
    protected com.bytedance.sdk.openadsdk.core.yN.tU.KN fzd;
    protected com.bytedance.sdk.openadsdk.ACI.Ry.Ry.KN iy;
    protected String jC;
    protected int jOT;
    protected String kV;

    /* renamed from: kj  reason: collision with root package name */
    protected long f10788kj;

    /* renamed from: kp  reason: collision with root package name */
    protected RelativeLayout f10789kp;
    protected TextView pIU;
    private int pNK;
    protected vv pjf;
    protected com.bytedance.sdk.openadsdk.core.widget.Ry qv;
    protected ImageView tU;
    protected TextView utO;
    protected ImageView zJ;
    protected int yN = -1;
    protected int FtF = 0;
    protected int ACI = 0;
    protected int vv = 0;

    /* renamed from: ri  reason: collision with root package name */
    protected int f10791ri = 0;
    protected String eJ = "ダウンロード";
    protected boolean gM = false;

    /* renamed from: qi  reason: collision with root package name */
    protected boolean f10790qi = false;
    protected boolean MSB = true;
    protected boolean xD = false;
    protected String uV = null;

    /* renamed from: wb  reason: collision with root package name */
    protected AtomicBoolean f10793wb = new AtomicBoolean(true);
    protected JSONArray cD = null;
    private final AtomicInteger nvZ = new AtomicInteger(0);
    private final AtomicInteger FQj = new AtomicInteger(0);
    private final AtomicInteger qH = new AtomicInteger(0);
    protected com.bytedance.sdk.openadsdk.core.tU.Ry Fyd = null;

    /* renamed from: rn  reason: collision with root package name */
    private final c.InterfaceC0750c f10792rn = new c.InterfaceC0750c() { // from class: com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageActivity.11
        @Override // y3.c.InterfaceC0750c
        public void Ry(boolean z10) {
            TTVideoLandingPageActivity tTVideoLandingPageActivity = TTVideoLandingPageActivity.this;
            tTVideoLandingPageActivity.gM = z10;
            if (!tTVideoLandingPageActivity.isFinishing()) {
                if (z10) {
                    uV.Ry((View) TTVideoLandingPageActivity.this.Ry, 8);
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) TTVideoLandingPageActivity.this.AC.getLayoutParams();
                    TTVideoLandingPageActivity tTVideoLandingPageActivity2 = TTVideoLandingPageActivity.this;
                    tTVideoLandingPageActivity2.ACI = marginLayoutParams.leftMargin;
                    tTVideoLandingPageActivity2.FtF = marginLayoutParams.topMargin;
                    tTVideoLandingPageActivity2.vv = marginLayoutParams.width;
                    tTVideoLandingPageActivity2.f10791ri = marginLayoutParams.height;
                    marginLayoutParams.width = -1;
                    marginLayoutParams.height = -1;
                    marginLayoutParams.topMargin = 0;
                    marginLayoutParams.leftMargin = 0;
                    tTVideoLandingPageActivity2.AC.setLayoutParams(marginLayoutParams);
                    return;
                }
                uV.Ry((View) TTVideoLandingPageActivity.this.Ry, 0);
                ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) TTVideoLandingPageActivity.this.AC.getLayoutParams();
                TTVideoLandingPageActivity tTVideoLandingPageActivity3 = TTVideoLandingPageActivity.this;
                marginLayoutParams2.width = tTVideoLandingPageActivity3.vv;
                marginLayoutParams2.height = tTVideoLandingPageActivity3.f10791ri;
                marginLayoutParams2.leftMargin = tTVideoLandingPageActivity3.ACI;
                marginLayoutParams2.topMargin = tTVideoLandingPageActivity3.FtF;
                tTVideoLandingPageActivity3.AC.setLayoutParams(marginLayoutParams2);
            }
        }
    };
    private final kp.Ry fEc = new kp.Ry() { // from class: com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageActivity.2
        @Override // com.bytedance.sdk.component.utils.kp.Ry
        public void Ry(Context context, Intent intent, boolean z10, final int i10) {
            qi.Ry(new Runnable() { // from class: com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageActivity.2.1
                @Override // java.lang.Runnable
                public void run() {
                    Ry(i10);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void Ry(int i10) {
            com.bytedance.sdk.component.QM.LbE lbE;
            String str;
            TTVideoLandingPageActivity tTVideoLandingPageActivity = TTVideoLandingPageActivity.this;
            if (tTVideoLandingPageActivity.NpP == 0 && i10 != 0 && (lbE = tTVideoLandingPageActivity.Ry) != null && (str = tTVideoLandingPageActivity.uV) != null) {
                lbE.a_(str);
            }
            com.bytedance.sdk.openadsdk.core.yN.tU.KN kn2 = TTVideoLandingPageActivity.this.fzd;
            if (kn2 != null && kn2.getNativeVideoController() != null) {
                TTVideoLandingPageActivity tTVideoLandingPageActivity2 = TTVideoLandingPageActivity.this;
                if (!tTVideoLandingPageActivity2.f10790qi && tTVideoLandingPageActivity2.NpP != i10) {
                    ((com.bytedance.sdk.openadsdk.core.yN.tU.zJ) tTVideoLandingPageActivity2.fzd.getNativeVideoController()).zJ(i10);
                }
            }
            TTVideoLandingPageActivity.this.NpP = i10;
        }
    };

    /* loaded from: classes.dex */
    private static class Ry extends AsyncTask<Void, Void, Drawable> {
        private final Bitmap Ry;
        private final WeakReference<b> tU;

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* renamed from: Ry */
        public Drawable doInBackground(Void... voidArr) {
            try {
                Bitmap Ry = com.bytedance.sdk.component.adexpress.LbE.Ry.Ry(FtF.Ry(), this.Ry, 25);
                if (Ry == null) {
                    return null;
                }
                return new BitmapDrawable(FtF.Ry().getResources(), Ry);
            } catch (Throwable th2) {
                AC.Ry("TTVideoLandingPage", th2.getMessage());
                return null;
            }
        }

        private Ry(Bitmap bitmap, b bVar) {
            this.Ry = bitmap;
            this.tU = new WeakReference<>(bVar);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* renamed from: Ry */
        public void onPostExecute(Drawable drawable) {
            WeakReference<b> weakReference;
            if (drawable == null || (weakReference = this.tU) == null || weakReference.get() == null) {
                return;
            }
            this.tU.get().Ry(drawable);
        }
    }

    private void AC() {
        vv vvVar = this.pjf;
        if (vvVar != null && vvVar.HVo() == 4) {
            this.VgX.setVisibility(0);
            Button button = (Button) findViewById(com.bytedance.sdk.openadsdk.utils.fzd.Kuk);
            this.f10786bi = button;
            if (button != null) {
                Ry(tU());
                this.f10786bi.setOnClickListener(this.Fyd);
                this.f10786bi.setOnTouchListener(this.Fyd);
            }
        }
    }

    private void ACI() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("isBackIntercept", true);
            this.BOt.Ry("temai_back_event", jSONObject);
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean FtF() {
        if (!TextUtils.isEmpty(this.uV) && this.uV.contains("__luban_sdk")) {
            return true;
        }
        return false;
    }

    private void fzd() {
        com.bytedance.sdk.openadsdk.core.yN.tU.KN kn2 = this.fzd;
        if (kn2 != null && kn2.getNativeVideoController() != null && !pjf()) {
            this.fzd.yN();
        }
    }

    private void kj() {
        if (this.fzd != null && !pjf()) {
            this.fzd.yN();
        }
    }

    private boolean pjf() {
        com.bytedance.sdk.openadsdk.core.yN.tU.KN kn2 = this.fzd;
        if (kn2 != null && kn2.getNativeVideoController() != null) {
            return this.fzd.getNativeVideoController().kj();
        }
        return true;
    }

    private void yN() {
        iy iyVar = new iy(this);
        this.BOt = iyVar;
        iyVar.tU(this.Ry).zJ(this.jC).LbE(this.QM).tU(this.jOT).Ry(this.pjf).Ry(this.pjf.MC()).Ry(this.Ry).tU("landingpage_split_screen").QlQ(this.pjf.HPA());
    }

    protected void BOt() {
        kp.Ry(this.fEc, this.QlQ);
    }

    protected int ISU() {
        com.bytedance.sdk.openadsdk.core.yN.tU.KN kn2 = this.fzd;
        if (kn2 != null && kn2.getNativeVideoController() != null) {
            return this.fzd.getNativeVideoController().BOt();
        }
        return 0;
    }

    public void QM() {
        vv vvVar = this.pjf;
        if (vvVar == null) {
            return;
        }
        this.iy = ISU.Ry(this, vvVar, this.kV);
        com.bytedance.sdk.openadsdk.core.tU.Ry ry = new com.bytedance.sdk.openadsdk.core.tU.Ry(this, this.pjf, this.kV, this.jOT);
        this.Fyd = ry;
        ry.Ry(false);
        this.Fyd.zJ(true);
        this.utO.setOnClickListener(this.Fyd);
        this.utO.setOnTouchListener(this.Fyd);
        this.Fyd.Ry(this.iy);
    }

    protected abstract boolean QlQ();

    protected abstract View Ry();

    protected void jC() {
        String str;
        vv vvVar = this.pjf;
        if (vvVar != null && vvVar.HVo() == 4) {
            uV.Ry((View) this.f10789kp, 0);
            if (!TextUtils.isEmpty(this.pjf.ka())) {
                str = this.pjf.ka();
            } else if (!TextUtils.isEmpty(this.pjf.OgT())) {
                str = this.pjf.OgT();
            } else if (!TextUtils.isEmpty(this.pjf.Fyd())) {
                str = this.pjf.Fyd();
            } else {
                str = "";
            }
            if (this.pjf.FBi() != null && this.pjf.FBi().Ry() != null) {
                uV.Ry((View) this.qv, 0);
                uV.Ry((View) this.pIU, 4);
                com.bytedance.sdk.openadsdk.FtF.zJ.Ry().Ry(this.pjf.FBi(), this.qv, this.pjf);
            } else if (!TextUtils.isEmpty(str)) {
                uV.Ry((View) this.qv, 4);
                uV.Ry((View) this.pIU, 0);
                this.pIU.setText(str.substring(0, 1));
            }
            if (!TextUtils.isEmpty(this.pjf.sI())) {
                this.utO.setText(this.pjf.sI());
            }
            if (!TextUtils.isEmpty(str)) {
                this.Gn.setText(str);
            }
            uV.Ry((View) this.Gn, 0);
            uV.Ry((View) this.utO, 0);
        }
    }

    protected void jOT() {
        try {
            kp.Ry(this.fEc);
        } catch (Exception unused) {
        }
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        com.bytedance.sdk.openadsdk.core.yN.tU.KN kn2;
        if (this.gM && (kn2 = this.fzd) != null && kn2.getNativeVideoController() != null) {
            ((a) this.fzd.getNativeVideoController()).QlQ(null, null);
            this.gM = false;
        } else if (FtF() && !this.f10793wb.getAndSet(true)) {
            ACI();
            Ry(0);
        } else {
            super.onBackPressed();
        }
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        AC();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        int i10;
        super.onCreate(bundle);
        if (!com.bytedance.sdk.openadsdk.core.fzd.QlQ()) {
            finish();
            return;
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        try {
            getWindow().addFlags(Http2Connection.OKHTTP_CLIENT_WINDOW_SIZE);
        } catch (Throwable unused) {
        }
        try {
            FtF.tU(this);
        } catch (Throwable unused2) {
        }
        this.NpP = kj.zJ(getApplicationContext());
        try {
            setContentView(Ry());
            this.QlQ = this;
            Intent intent = getIntent();
            this.KN = intent.getIntExtra("sdk_version", 1);
            this.jC = intent.getStringExtra("adid");
            this.QM = intent.getStringExtra("log_extra");
            this.jOT = intent.getIntExtra(BoxEvent.FIELD_SOURCE, -1);
            this.uV = intent.getStringExtra("url");
            String stringExtra = intent.getStringExtra("web_title");
            this.kV = intent.getStringExtra("event_tag");
            this.YrO = intent.getStringExtra("gecko_id");
            this.xD = intent.getBooleanExtra("video_is_auto_play", true);
            if (bundle != null && bundle.getLong("video_play_position") > 0) {
                this.f10788kj = bundle.getLong("video_play_position", 0L);
            }
            String stringExtra2 = intent.getStringExtra(TTAdConstant.MULTI_PROCESS_DATA);
            if (com.bytedance.sdk.openadsdk.multipro.tU.zJ()) {
                String stringExtra3 = intent.getStringExtra(TTAdConstant.MULTI_PROCESS_MATERIALMETA);
                if (stringExtra3 != null) {
                    try {
                        this.pjf = com.bytedance.sdk.openadsdk.core.tU.Ry(new JSONObject(stringExtra3));
                    } catch (Exception unused3) {
                    }
                }
                vv vvVar = this.pjf;
                if (vvVar != null) {
                    this.yN = vvVar.wJ();
                }
            } else {
                vv tU = qv.Ry().tU();
                this.pjf = tU;
                if (tU != null) {
                    this.yN = tU.wJ();
                }
                qv.Ry().KN();
            }
            if (this.pjf == null) {
                finish();
                return;
            }
            if (!TextUtils.isEmpty(this.YrO)) {
                this.HVo = com.bytedance.sdk.openadsdk.ISU.tU.Ry().tU();
                int Ry2 = com.bytedance.sdk.openadsdk.ISU.tU.Ry().Ry(this.HVo, this.YrO);
                this.FBi = Ry2;
                if (Ry2 > 0) {
                    i10 = 2;
                } else {
                    i10 = 0;
                }
                this.pNK = i10;
            }
            if (stringExtra2 != null) {
                try {
                    this.MC = com.bytedance.sdk.openadsdk.multipro.tU.Ry.Ry(new JSONObject(stringExtra2));
                } catch (Exception unused4) {
                }
                com.bytedance.sdk.openadsdk.multipro.tU.Ry ry = this.MC;
                if (ry != null) {
                    this.f10788kj = ry.ISU;
                }
            }
            if (bundle != null) {
                String string = bundle.getString("material_meta");
                if (this.pjf == null) {
                    try {
                        this.pjf = com.bytedance.sdk.openadsdk.core.tU.Ry(new JSONObject(string));
                    } catch (Throwable unused5) {
                    }
                }
                long j10 = bundle.getLong("video_play_position");
                if (j10 > 0) {
                    this.f10788kj = j10;
                }
            }
            zJ();
            QM();
            yN();
            Ry(4);
            if (this.Ry != null) {
                com.bytedance.sdk.openadsdk.core.widget.Ry.zJ.Ry(this.QlQ).Ry(true).tU(false).Ry(this.Ry.getWebView());
                jOT Ry3 = new jOT(this.pjf, this.Ry.getWebView(), new BOt() { // from class: com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageActivity.1
                    @Override // com.bytedance.sdk.openadsdk.LbE.BOt
                    public void Ry(int i11) {
                        zJ.Ry.Ry(TTVideoLandingPageActivity.this.FBi, TTVideoLandingPageActivity.this.qH.get(), TTVideoLandingPageActivity.this.FQj.get(), TTVideoLandingPageActivity.this.nvZ.get() - TTVideoLandingPageActivity.this.FQj.get(), TTVideoLandingPageActivity.this.pjf, "landingpage_split_screen", i11);
                    }
                }, this.pNK).Ry(true);
                this.f10787cm = Ry3;
                this.Jl = Ry3.Ry;
                Ry3.Ry("landingpage_split_screen");
            }
            com.bytedance.sdk.component.QM.LbE lbE = this.Ry;
            if (lbE != null) {
                lbE.setLandingPage(true);
                this.Ry.setTag("landingpage_split_screen");
                this.Ry.setMaterialMeta(this.pjf.kf());
                this.Ry.setWebViewClient(new com.bytedance.sdk.openadsdk.core.widget.Ry.QlQ(this.QlQ, this.BOt, this.jC, this.f10787cm, true) { // from class: com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageActivity.4
                    @Override // com.bytedance.sdk.openadsdk.core.widget.Ry.QlQ, android.webkit.WebViewClient
                    public WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
                        try {
                            if (TextUtils.isEmpty(TTVideoLandingPageActivity.this.YrO)) {
                                return super.shouldInterceptRequest(webView, str);
                            }
                            TTVideoLandingPageActivity.this.nvZ.incrementAndGet();
                            WebResourceResponseModel Ry4 = com.bytedance.sdk.openadsdk.ISU.tU.Ry().Ry(TTVideoLandingPageActivity.this.HVo, TTVideoLandingPageActivity.this.YrO, str);
                            if (Ry4 != null && Ry4.getWebResourceResponse() != null) {
                                TTVideoLandingPageActivity.this.FQj.incrementAndGet();
                                return Ry4.getWebResourceResponse();
                            }
                            if (Ry4 != null && Ry4.getMsg() == 2) {
                                TTVideoLandingPageActivity.this.qH.incrementAndGet();
                            }
                            return super.shouldInterceptRequest(webView, str);
                        } catch (Throwable th2) {
                            AC.Ry("TTVideoLandingPage", "shouldInterceptRequest url error", th2);
                            return super.shouldInterceptRequest(webView, str);
                        }
                    }
                });
                com.bytedance.sdk.component.QM.LbE lbE2 = this.Ry;
                lbE2.setUserAgentString(com.bytedance.sdk.openadsdk.utils.FtF.Ry(lbE2.getWebView(), this.KN));
            }
            com.bytedance.sdk.component.QM.LbE lbE3 = this.Ry;
            if (lbE3 != null) {
                lbE3.setMixedContentMode(0);
            }
            com.bytedance.sdk.openadsdk.LbE.zJ.Ry(this.pjf, "landingpage_split_screen", this.pNK);
            com.bytedance.sdk.openadsdk.utils.vv.Ry(this.Ry, this.uV);
            this.Ry.setWebChromeClient(new com.bytedance.sdk.openadsdk.core.widget.Ry.LbE(this.BOt, this.f10787cm) { // from class: com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageActivity.5
                @Override // com.bytedance.sdk.openadsdk.core.widget.Ry.LbE, android.webkit.WebChromeClient
                public void onProgressChanged(WebView webView, int i11) {
                    super.onProgressChanged(webView, i11);
                }
            });
            this.Ry.setDownloadListener(new DownloadListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageActivity.6
                @Override // android.webkit.DownloadListener
                public void onDownloadStart(String str, String str2, String str3, String str4, long j11) {
                    com.bytedance.sdk.openadsdk.ACI.Ry.Ry.KN kn2 = TTVideoLandingPageActivity.this.iy;
                    if (kn2 != null) {
                        kn2.LbE();
                    }
                }
            });
            TextView textView = this.LbE;
            if (textView != null) {
                if (TextUtils.isEmpty(stringExtra)) {
                    stringExtra = com.bytedance.sdk.component.utils.vv.Ry(this, "tt_web_title_default");
                }
                textView.setText(stringExtra);
            }
            BOt();
            LbE();
            AC();
            zJ.Ry.Ry(SystemClock.elapsedRealtime() - elapsedRealtime, this.pjf, "landingpage_split_screen", this.HVo, this.YrO);
        } catch (Throwable unused6) {
            finish();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        jOT();
        try {
            if (getWindow() != null) {
                ((ViewGroup) getWindow().getDecorView()).removeAllViews();
            }
            this.pjf.KN(false);
        } catch (Throwable unused) {
        }
        com.bytedance.sdk.component.QM.LbE lbE = this.Ry;
        if (lbE != null) {
            com.bytedance.sdk.openadsdk.core.qi.Ry(lbE.getWebView());
        }
        this.Ry = null;
        iy iyVar = this.BOt;
        if (iyVar != null) {
            iyVar.jOT();
        }
        com.bytedance.sdk.openadsdk.core.yN.tU.KN kn2 = this.fzd;
        if (kn2 != null && kn2.getNativeVideoController() != null) {
            this.fzd.getNativeVideoController().LbE();
        }
        this.fzd = null;
        this.pjf = null;
        jOT jot = this.f10787cm;
        if (jot != null) {
            jot.zJ(true);
        }
        if (!TextUtils.isEmpty(this.YrO)) {
            zJ.Ry.Ry(this.FQj.get(), this.nvZ.get(), this.pjf);
        }
        com.bytedance.sdk.openadsdk.ISU.tU.Ry().Ry(this.HVo);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        kj();
        com.bytedance.sdk.openadsdk.core.yN.tU.KN kn2 = this.fzd;
        if (kn2 != null && kn2.getNativeVideoController() != null) {
            Ry(this.fzd.getNativeVideoController());
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        if (!this.MSB) {
            fzd();
        }
        this.MSB = false;
        iy iyVar = this.BOt;
        if (iyVar != null) {
            iyVar.BOt();
        }
        jOT jot = this.f10787cm;
        if (jot != null) {
            jot.ISU();
        }
    }

    @Override // android.app.Activity
    protected void onSaveInstanceState(Bundle bundle) {
        String str;
        if (bundle == null) {
            bundle = new Bundle();
        }
        vv vvVar = this.pjf;
        if (vvVar != null) {
            str = vvVar.Qd().toString();
        } else {
            str = null;
        }
        bundle.putString("material_meta", str);
        bundle.putLong("video_play_position", this.f10788kj);
        bundle.putBoolean("is_complete", this.f10790qi);
        long j10 = this.f10788kj;
        com.bytedance.sdk.openadsdk.core.yN.tU.KN kn2 = this.fzd;
        if (kn2 != null && kn2.getNativeVideoController() != null) {
            j10 = this.fzd.getNativeVideoController().QlQ();
        }
        bundle.putLong("video_play_position", j10);
        super.onSaveInstanceState(bundle);
    }

    @Override // android.app.Activity
    protected void onStart() {
        super.onStart();
        com.bytedance.sdk.openadsdk.utils.zJ.Ry(this, this.pjf);
    }

    @Override // android.app.Activity
    protected void onStop() {
        super.onStop();
        jOT jot = this.f10787cm;
        if (jot != null) {
            jot.jC();
        }
    }

    private void Ry(final String str) {
        Button button;
        if (TextUtils.isEmpty(str) || (button = this.f10786bi) == null) {
            return;
        }
        button.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageActivity.7
            @Override // java.lang.Runnable
            public void run() {
                TTVideoLandingPageActivity tTVideoLandingPageActivity = TTVideoLandingPageActivity.this;
                if (tTVideoLandingPageActivity.f10786bi != null && !tTVideoLandingPageActivity.isFinishing()) {
                    TTVideoLandingPageActivity.this.f10786bi.setText(str);
                }
            }
        });
    }

    protected long KN() {
        com.bytedance.sdk.openadsdk.core.yN.tU.KN kn2 = this.fzd;
        if (kn2 == null || kn2.getNativeVideoController() == null) {
            return 0L;
        }
        return this.fzd.getNativeVideoController().jC();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void LbE() {
        if (QlQ()) {
            try {
                com.bytedance.sdk.openadsdk.core.yN.tU.KN kn2 = new com.bytedance.sdk.openadsdk.core.yN.tU.KN(this.QlQ, this.pjf, true, null);
                this.fzd = kn2;
                if (kn2.getNativeVideoController() != null) {
                    this.fzd.getNativeVideoController().Ry(false);
                }
                if (this.f10790qi) {
                    this.AC.setVisibility(0);
                    this.AC.removeAllViews();
                    this.AC.addView(this.fzd);
                    this.fzd.tU(true);
                } else {
                    if (!this.xD) {
                        this.f10788kj = 0L;
                    }
                    if (this.MC != null && this.fzd.getNativeVideoController() != null) {
                        this.fzd.getNativeVideoController().tU(this.MC.ISU);
                        this.fzd.getNativeVideoController().zJ(this.MC.QlQ);
                        this.fzd.setIsQuiet(FtF.LbE().zJ(String.valueOf(this.pjf.UMT())));
                    }
                    if (this.fzd.Ry(this.f10788kj, this.MSB, this.f10790qi)) {
                        this.AC.setVisibility(0);
                        this.AC.removeAllViews();
                        this.AC.addView(this.fzd);
                    }
                    if (this.fzd.getNativeVideoController() != null) {
                        this.fzd.getNativeVideoController().Ry(false);
                        this.fzd.getNativeVideoController().Ry(this.f10792rn);
                    }
                }
                String Ry2 = this.pjf.fEc().get(0).Ry();
                com.bytedance.sdk.openadsdk.QM.LbE.Ry().Ry(Ry2).Ry(this.pjf.fEc().get(0).tU()).tU(this.pjf.fEc().get(0).zJ()).QlQ(uV.LbE(FtF.Ry())).LbE(uV.zJ(FtF.Ry())).zJ(2).Ry(new com.bytedance.sdk.openadsdk.QM.tU(this.pjf, Ry2, new pjf<Bitmap>() { // from class: com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageActivity.10
                    @Override // com.bytedance.sdk.component.QlQ.pjf
                    public void Ry(int i10, String str, Throwable th2) {
                    }

                    @Override // com.bytedance.sdk.component.QlQ.pjf
                    public void Ry(com.bytedance.sdk.component.QlQ.jOT<Bitmap> jot) {
                        try {
                            new Ry(jot.tU(), TTVideoLandingPageActivity.this.fzd.getNativeVideoController().yN()).execute(new Void[0]);
                        } catch (Exception unused) {
                        }
                    }
                }), 4);
                this.fzd.findViewById(520093726).setOnTouchListener(null);
                this.fzd.findViewById(520093726).setOnClickListener(null);
            } catch (Exception e10) {
                AC.Ry("TTVideoLandingPage", e10.getMessage());
                if (this.fzd == null) {
                    ApmHelper.reportCustomError("mNativeVideoTsView is null", "FUNCTION EXCEPTION", e10);
                }
            }
            if (this.NpP == 0) {
                try {
                    Toast.makeText(this, com.bytedance.sdk.component.utils.vv.Ry(this, "tt_no_network"), 0).show();
                } catch (Throwable unused) {
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public String tU() {
        vv vvVar = this.pjf;
        if (vvVar != null && !TextUtils.isEmpty(vvVar.sI())) {
            this.eJ = this.pjf.sI();
        }
        return this.eJ;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void zJ() {
        this.VgX = (fzd) findViewById(com.bytedance.sdk.openadsdk.utils.fzd.fEc);
        this.Ry = (com.bytedance.sdk.component.QM.LbE) findViewById(com.bytedance.sdk.openadsdk.utils.fzd.Fyd);
        ImageView imageView = (ImageView) findViewById(520093720);
        this.tU = imageView;
        if (imageView != null) {
            imageView.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageActivity.8
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    JSONObject jSONObject;
                    TTVideoLandingPageActivity tTVideoLandingPageActivity = TTVideoLandingPageActivity.this;
                    if (tTVideoLandingPageActivity.Ry != null) {
                        KN.Ry ry = tTVideoLandingPageActivity.Jl;
                        if (ry != null) {
                            ry.Ry();
                        }
                        if (TTVideoLandingPageActivity.this.Ry.QlQ()) {
                            TTVideoLandingPageActivity.this.Ry.KN();
                        } else if (TTVideoLandingPageActivity.this.FtF()) {
                            TTVideoLandingPageActivity.this.onBackPressed();
                        } else {
                            com.bytedance.sdk.openadsdk.core.yN.tU.KN kn2 = TTVideoLandingPageActivity.this.fzd;
                            if (kn2 != null && kn2.getNativeVideoController() != null) {
                                TTVideoLandingPageActivity tTVideoLandingPageActivity2 = TTVideoLandingPageActivity.this;
                                jSONObject = xD.Ry(tTVideoLandingPageActivity2.pjf, tTVideoLandingPageActivity2.fzd.getNativeVideoController().KN(), TTVideoLandingPageActivity.this.fzd.getNativeVideoController().AC());
                            } else {
                                jSONObject = null;
                            }
                            JSONObject jSONObject2 = jSONObject;
                            TTVideoLandingPageActivity tTVideoLandingPageActivity3 = TTVideoLandingPageActivity.this;
                            com.bytedance.sdk.openadsdk.LbE.zJ.Ry(tTVideoLandingPageActivity3.pjf, "embeded_ad", "detail_back", tTVideoLandingPageActivity3.KN(), TTVideoLandingPageActivity.this.ISU(), jSONObject2, (com.bytedance.sdk.openadsdk.LbE.ISU) null);
                            TTVideoLandingPageActivity.this.finish();
                        }
                    }
                }
            });
        }
        com.bytedance.sdk.openadsdk.core.yN.tU.KN kn2 = this.fzd;
        if (kn2 != null) {
            kn2.setIsAutoPlay(this.xD);
        }
        ImageView imageView2 = (ImageView) findViewById(com.bytedance.sdk.openadsdk.utils.fzd.MC);
        this.zJ = imageView2;
        if (imageView2 != null) {
            imageView2.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageActivity.9
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    JSONObject jSONObject;
                    com.bytedance.sdk.openadsdk.core.yN.tU.KN kn3 = TTVideoLandingPageActivity.this.fzd;
                    if (kn3 != null) {
                        if (kn3.getNativeVideoController() != null) {
                            TTVideoLandingPageActivity tTVideoLandingPageActivity = TTVideoLandingPageActivity.this;
                            jSONObject = xD.Ry(tTVideoLandingPageActivity.pjf, tTVideoLandingPageActivity.fzd.getNativeVideoController().KN(), TTVideoLandingPageActivity.this.fzd.getNativeVideoController().AC());
                        } else {
                            jSONObject = null;
                        }
                        JSONObject jSONObject2 = jSONObject;
                        TTVideoLandingPageActivity tTVideoLandingPageActivity2 = TTVideoLandingPageActivity.this;
                        com.bytedance.sdk.openadsdk.LbE.zJ.Ry(tTVideoLandingPageActivity2.pjf, "embeded_ad", "detail_skip", tTVideoLandingPageActivity2.KN(), TTVideoLandingPageActivity.this.ISU(), jSONObject2, (com.bytedance.sdk.openadsdk.LbE.ISU) null);
                    }
                    TTVideoLandingPageActivity.this.finish();
                }
            });
        }
        this.LbE = (TextView) findViewById(com.bytedance.sdk.openadsdk.utils.fzd.Cps);
        this.AC = (FrameLayout) findViewById(com.bytedance.sdk.openadsdk.utils.fzd.NpP);
        this.f10789kp = (RelativeLayout) findViewById(com.bytedance.sdk.openadsdk.utils.fzd.f10971cm);
        this.pIU = (TextView) findViewById(com.bytedance.sdk.openadsdk.utils.fzd.cD);
        this.Gn = (TextView) findViewById(com.bytedance.sdk.openadsdk.utils.fzd.YrO);
        this.utO = (TextView) findViewById(com.bytedance.sdk.openadsdk.utils.fzd.Jl);
        this.qv = (com.bytedance.sdk.openadsdk.core.widget.Ry) findViewById(com.bytedance.sdk.openadsdk.utils.fzd.f10984wb);
        jC();
    }

    private void Ry(c cVar) {
        this.f10790qi = this.f10790qi || cVar.kj();
        Boolean bool = Boolean.TRUE;
        com.bytedance.sdk.openadsdk.multipro.LbE.Ry.Ry("sp_multi_native_video_data", "key_video_is_update_flag", bool);
        com.bytedance.sdk.openadsdk.multipro.LbE.Ry.Ry("sp_multi_native_video_data", "key_video_isfromvideodetailpage", bool);
        com.bytedance.sdk.openadsdk.multipro.LbE.Ry.Ry("sp_multi_native_video_data", "key_native_video_complete", Boolean.valueOf(this.f10790qi));
        com.bytedance.sdk.openadsdk.multipro.LbE.Ry.Ry("sp_multi_native_video_data", "key_video_current_play_position", Long.valueOf(cVar.QlQ()));
        com.bytedance.sdk.openadsdk.multipro.LbE.Ry.Ry("sp_multi_native_video_data", "key_video_total_play_duration", Long.valueOf(cVar.jC() + cVar.KN()));
        com.bytedance.sdk.openadsdk.multipro.LbE.Ry.Ry("sp_multi_native_video_data", "key_video_duration", Long.valueOf(cVar.jC()));
    }

    private void Ry(final int i10) {
        if (this.zJ == null || !FtF()) {
            return;
        }
        qi.Ry(new Runnable() { // from class: com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageActivity.3
            @Override // java.lang.Runnable
            public void run() {
                uV.Ry((View) TTVideoLandingPageActivity.this.zJ, i10);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.BOt.LbE
    public void Ry(boolean z10, JSONArray jSONArray) {
        if (!z10 || jSONArray == null || jSONArray.length() <= 0) {
            return;
        }
        this.cD = jSONArray;
    }
}
