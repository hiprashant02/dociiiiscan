package com.bytedance.sdk.openadsdk.core.model;

import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.net.http.SslError;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.webkit.DownloadListener;
import android.webkit.SslErrorHandler;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.box.androidsdk.content.models.BoxRepresentation;
import com.bykv.vk.openvk.preload.falconx.loader.ILoader;
import com.bykv.vk.openvk.preload.geckox.model.WebResourceResponseModel;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.LbE.zJ;
import com.bytedance.sdk.openadsdk.activity.TTCeilingLandingPageActivity;
import com.bytedance.sdk.openadsdk.core.iy;
import com.bytedance.sdk.openadsdk.core.qi;
import com.bytedance.sdk.openadsdk.utils.uV;
import com.bytedance.sdk.openadsdk.utils.xD;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import y3.c;
/* loaded from: classes.dex */
public class FtF implements Handler.Callback {
    c.b AC;
    private TextView ACI;
    ValueAnimator BOt;
    private int FBi;
    private FrameLayout FGr;
    private View FtF;
    private ILoader Fyd;
    private com.bytedance.sdk.openadsdk.common.AC Gn;
    final vv ISU;
    private String Jl;
    RelativeLayout KN;
    FrameLayout LbE;
    private com.bytedance.sdk.openadsdk.LbE.jOT MC;
    private final com.bytedance.sdk.openadsdk.core.yN.LbE.tU MSB;
    private com.bytedance.sdk.openadsdk.ACI.Ry.Ry.KN NpP;
    private LinearLayout.LayoutParams OgT;
    ObjectAnimator QM;
    View QlQ;
    ImageView Ry;
    private AtomicBoolean Un;
    private ImageView VgX;
    private com.bytedance.sdk.openadsdk.core.widget.Ry.QlQ YrO;
    private com.bytedance.sdk.openadsdk.core.widget.FtF ZRY;

    /* renamed from: bi  reason: collision with root package name */
    private View f10885bi;
    private boolean cD;

    /* renamed from: cm  reason: collision with root package name */
    private boolean f10886cm;
    private TextView eJ;
    private com.bytedance.sdk.openadsdk.core.jC.vv fEc;
    com.bytedance.sdk.openadsdk.core.tU.tU fzd;
    private long iy;
    FrameLayout jC;
    ObjectAnimator jOT;
    private final Activity kV;

    /* renamed from: ka  reason: collision with root package name */
    private com.bytedance.sdk.openadsdk.core.QlQ.jC f10887ka;

    /* renamed from: kj  reason: collision with root package name */
    private Handler f10888kj;

    /* renamed from: kp  reason: collision with root package name */
    private iy f10889kp;
    private com.bytedance.sdk.component.QM.LbE pIU;
    private com.bytedance.sdk.openadsdk.common.LbE pNK;
    private View pjf;
    private int qH;

    /* renamed from: qi  reason: collision with root package name */
    private String f10890qi;
    private FrameLayout qv;

    /* renamed from: ri  reason: collision with root package name */
    private com.bytedance.sdk.openadsdk.core.widget.FtF f10891ri;

    /* renamed from: rn  reason: collision with root package name */
    private com.bytedance.sdk.openadsdk.core.QlQ.LbE f10892rn;
    FrameLayout tU;
    private int uV;
    private View utO;
    private TextView vv;
    private final View xD;
    com.bytedance.sdk.openadsdk.core.tU.Ry yN;
    TextView zJ;
    private final AtomicBoolean gM = new AtomicBoolean(false);

    /* renamed from: wb  reason: collision with root package name */
    private final AtomicBoolean f10893wb = new AtomicBoolean(false);
    private volatile int HVo = 0;
    private volatile int nvZ = 0;
    private volatile int FQj = 0;
    private float WI = -1.0f;
    private final AtomicBoolean sI = new AtomicBoolean(false);
    private long FKK = -1;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class Ry implements com.bytedance.sdk.component.QlQ.jC {
        @Override // com.bytedance.sdk.component.QlQ.jC
        public Bitmap Ry(Bitmap bitmap) {
            return com.bytedance.sdk.component.adexpress.LbE.Ry.Ry(com.bytedance.sdk.openadsdk.core.FtF.Ry(), bitmap, 25);
        }
    }

    /* loaded from: classes.dex */
    public static class tU implements com.bytedance.sdk.openadsdk.LbE.BOt {
        private final WeakReference<FtF> LbE;
        private final int Ry;
        private final vv tU;
        private final String zJ;

        public tU(int i10, vv vvVar, String str, FtF ftF) {
            this.Ry = i10;
            this.tU = vvVar;
            this.zJ = str;
            this.LbE = new WeakReference<>(ftF);
        }

        @Override // com.bytedance.sdk.openadsdk.LbE.BOt
        public void Ry(int i10) {
            FtF ftF = this.LbE.get();
            if (ftF != null) {
                zJ.Ry.Ry(this.Ry, ftF.FQj, ftF.nvZ, ftF.HVo - ftF.nvZ, this.tU, this.zJ, i10);
            }
        }
    }

    public FtF(Activity activity, final vv vvVar, String str, FrameLayout frameLayout, com.bytedance.sdk.openadsdk.core.yN.LbE.tU tUVar, View view) {
        int i10;
        this.kV = activity;
        this.ISU = vvVar;
        this.f10890qi = str;
        this.MSB = tUVar;
        this.xD = view;
        this.uV = xD.Ry(str);
        if (vvVar != null) {
            this.Jl = vvVar.LM();
        }
        if (!TextUtils.isEmpty(this.Jl)) {
            this.Fyd = com.bytedance.sdk.openadsdk.ISU.tU.Ry().tU();
            int Ry2 = com.bytedance.sdk.openadsdk.ISU.tU.Ry().Ry(this.Fyd, this.Jl);
            this.qH = Ry2;
            if (Ry2 > 0) {
                i10 = 2;
            } else {
                i10 = 0;
            }
            this.FBi = i10;
        }
        boolean LbE = LbE(vvVar);
        boolean QlQ = QlQ(vvVar);
        if (tU(vvVar)) {
            this.f10890qi = "landingpage_split_screen";
        } else if (LbE) {
            this.f10890qi = "landingpage_direct";
        } else if (QlQ) {
            this.f10890qi = "aggregate_page";
        } else if (zJ(vvVar)) {
            this.f10890qi = "landingpage_split_ceiling";
        }
        this.yN = new com.bytedance.sdk.openadsdk.core.tU.Ry(com.bytedance.sdk.openadsdk.core.FtF.Ry(), vvVar, this.f10890qi, xD.Ry(str));
        HashMap hashMap = new HashMap();
        hashMap.put("click_scence", 1);
        this.yN.Ry(hashMap);
        View findViewById = activity.findViewById(16908290);
        this.yN.Ry(findViewById);
        com.bytedance.sdk.openadsdk.core.tU.tU tUVar2 = new com.bytedance.sdk.openadsdk.core.tU.tU(activity, vvVar, this.f10890qi, xD.Ry(str), true) { // from class: com.bytedance.sdk.openadsdk.core.model.FtF.1
            @Override // com.bytedance.sdk.openadsdk.core.tU.tU
            public boolean Ry(BOt bOt, Map<String, Object> map) {
                if (FtF.jC(vvVar) && FtF.this.YrO != null) {
                    FtF.this.YrO.Ry(bOt);
                    FtF.this.YrO.Ry(map);
                    if (FtF.ISU(FtF.this.ISU) || FtF.this.cD) {
                        return true;
                    }
                }
                return super.Ry(bOt, map);
            }
        };
        this.fzd = tUVar2;
        tUVar2.Ry(hashMap);
        this.fzd.Ry(findViewById);
        this.jC = frameLayout;
        if (LbE || QlQ) {
            try {
                Handler handler = new Handler(Looper.getMainLooper(), this);
                this.f10888kj = handler;
                handler.sendMessage(handler.obtainMessage(100, 0, 0));
            } catch (Exception e10) {
                Log.e("LandingPageModel", "LandingPageModel: ", e10);
            }
        }
    }

    static /* synthetic */ int fzd(FtF ftF) {
        int i10 = ftF.FQj;
        ftF.FQj = i10 + 1;
        return i10;
    }

    static /* synthetic */ int jOT(FtF ftF) {
        int i10 = ftF.HVo;
        ftF.HVo = i10 + 1;
        return i10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean tU(int i10) {
        return i10 == 1 || i10 == 2 || i10 == 4 || i10 == 5;
    }

    static /* synthetic */ int yN(FtF ftF) {
        int i10 = ftF.nvZ;
        ftF.nvZ = i10 + 1;
        return i10;
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        long j10;
        vv vvVar;
        vv vvVar2;
        if (message.what == 100) {
            int i10 = message.arg1;
            if (LbE(this.ISU) && (vvVar2 = this.ISU) != null && vvVar2.BOt() != null) {
                j10 = this.ISU.BOt().tU();
            } else if (QlQ(this.ISU) && (vvVar = this.ISU) != null && vvVar.BOt() != null) {
                j10 = this.ISU.BOt().LbE();
            } else {
                j10 = 20;
            }
            c.b bVar = this.AC;
            if (bVar != null) {
                bVar.Ry(i10 * 1000, j10 * 1000);
            }
            int i11 = (i10 > j10 ? 1 : (i10 == j10 ? 0 : -1));
            if (i11 >= 0) {
                c.b bVar2 = this.AC;
                if (bVar2 != null) {
                    bVar2.Ry(j10 * 1000, 100);
                }
            } else if (i11 < 0 && this.f10888kj != null) {
                Message obtain = Message.obtain();
                obtain.what = 100;
                obtain.arg1 = i10 + 1;
                this.f10888kj.sendMessageDelayed(obtain, 1000L);
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void AC() {
        if (this.gM.get() || this.f10893wb.get()) {
            return;
        }
        this.gM.set(true);
        long elapsedRealtime = this.FKK == -1 ? 0L : SystemClock.elapsedRealtime() - this.FKK;
        if (zJ(this.ISU)) {
            com.bytedance.sdk.openadsdk.LbE.zJ.zJ(this.ISU, this.f10890qi, elapsedRealtime);
        }
        com.bytedance.sdk.openadsdk.LbE.zJ.Ry(this.ISU, this.f10890qi, System.currentTimeMillis() - this.iy, true);
        yN();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean ACI() {
        return vv.QlQ(this.ISU);
    }

    private void BOt() {
        com.bytedance.sdk.openadsdk.common.AC ac2;
        com.bytedance.sdk.component.QM.LbE lbE = this.pIU;
        if (lbE != null && lbE.getWebView() != null) {
            com.bytedance.sdk.openadsdk.core.widget.Ry.zJ.Ry(com.bytedance.sdk.openadsdk.core.FtF.Ry()).Ry(false).tU(false).Ry(this.pIU.getWebView());
            com.bytedance.sdk.component.QM.LbE lbE2 = this.pIU;
            if (lbE2 != null && lbE2.getWebView() != null) {
                com.bytedance.sdk.openadsdk.LbE.jOT Ry2 = new com.bytedance.sdk.openadsdk.LbE.jOT(this.ISU, this.pIU.getWebView(), new tU(this.qH, this.ISU, this.f10890qi, this), this.FBi).Ry(true);
                this.MC = Ry2;
                Ry2.Ry(this.f10890qi);
                com.bytedance.sdk.openadsdk.common.LbE Ry3 = xD.Ry(this.ISU, this.pIU, this.kV, this.f10890qi);
                this.pNK = Ry3;
                if (Ry3 != null) {
                    Ry3.Ry(this.f10890qi);
                }
                xD.Ry(this.ISU, this.pIU);
            }
            jOT();
            this.pIU.setLandingPage(true);
            this.pIU.setTag(this.f10890qi);
            this.pIU.setMaterialMeta(this.ISU.kf());
            com.bytedance.sdk.openadsdk.core.widget.Ry.QlQ qlQ = new com.bytedance.sdk.openadsdk.core.widget.Ry.QlQ(com.bytedance.sdk.openadsdk.core.FtF.Ry(), this.f10889kp, this.ISU.FKK(), this.pNK, this.MC, true) { // from class: com.bytedance.sdk.openadsdk.core.model.FtF.10
                @Override // com.bytedance.sdk.openadsdk.core.widget.Ry.QlQ, android.webkit.WebViewClient
                public void onPageFinished(WebView webView, String str) {
                    super.onPageFinished(webView, str);
                    FtF.this.AC();
                }

                @Override // com.bytedance.sdk.openadsdk.core.widget.Ry.QlQ, android.webkit.WebViewClient
                public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
                    super.onPageStarted(webView, str, bitmap);
                    FtF.this.MSB.jOT();
                    FtF.this.iy = System.currentTimeMillis();
                }

                @Override // com.bytedance.sdk.openadsdk.core.widget.Ry.QlQ, android.webkit.WebViewClient
                public void onReceivedError(WebView webView, int i10, String str, String str2) {
                    boolean z10;
                    boolean z11;
                    super.onReceivedError(webView, i10, str, str2);
                    String LbE = com.bytedance.sdk.openadsdk.core.widget.Ry.QlQ.LbE(str2);
                    boolean z12 = true;
                    if (this.KN != null) {
                        if (webView != null && str2 != null && str2.equals(webView.getUrl())) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        this.KN.Ry(webView, i10, str, str2, com.bytedance.sdk.openadsdk.core.widget.Ry.QlQ.LbE(str2), z11);
                    }
                    if (LbE != null && LbE.startsWith("image")) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if (LbE == null || !LbE.startsWith(BoxRepresentation.TYPE_MP4)) {
                        z12 = false;
                    }
                    if (!z10 && !z12 && !FtF.this.gM.get()) {
                        FtF.this.fzd();
                    }
                }

                @Override // com.bytedance.sdk.openadsdk.core.widget.Ry.QlQ, android.webkit.WebViewClient
                public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
                    if (sslErrorHandler != null) {
                        FtF.this.fzd();
                    }
                    super.onReceivedSslError(webView, sslErrorHandler, sslError);
                }

                @Override // com.bytedance.sdk.openadsdk.core.widget.Ry.QlQ, android.webkit.WebViewClient
                public WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
                    try {
                        if (TextUtils.isEmpty(FtF.this.Jl)) {
                            return super.shouldInterceptRequest(webView, str);
                        }
                        FtF.jOT(FtF.this);
                        WebResourceResponseModel Ry4 = com.bytedance.sdk.openadsdk.ISU.tU.Ry().Ry(FtF.this.Fyd, FtF.this.Jl, str);
                        if (Ry4 != null && Ry4.getWebResourceResponse() != null) {
                            FtF.yN(FtF.this);
                            return Ry4.getWebResourceResponse();
                        }
                        if (Ry4 != null && Ry4.getMsg() == 2) {
                            FtF.fzd(FtF.this);
                        }
                        return super.shouldInterceptRequest(webView, str);
                    } catch (Throwable th2) {
                        com.bytedance.sdk.component.utils.AC.Ry("LandingPageModel", "shouldInterceptRequest url error", th2);
                        return super.shouldInterceptRequest(webView, str);
                    }
                }

                @Override // com.bytedance.sdk.openadsdk.core.widget.Ry.QlQ, android.webkit.WebViewClient
                public boolean shouldOverrideUrlLoading(WebView webView, String str) {
                    if (FtF.zJ(FtF.this.ISU) && xD.Ry(webView) == 1) {
                        Intent intent = new Intent(FtF.this.kV, TTCeilingLandingPageActivity.class);
                        intent.putExtra("second_url", str);
                        com.bytedance.sdk.openadsdk.core.qv.Ry().KN();
                        com.bytedance.sdk.openadsdk.core.qv.Ry().Ry(FtF.this.ISU);
                        com.bytedance.sdk.component.utils.tU.Ry(this.LbE, intent, null);
                        return true;
                    }
                    return super.shouldOverrideUrlLoading(webView, str);
                }
            };
            this.YrO = qlQ;
            this.pIU.setWebViewClient(qlQ);
            this.YrO.Ry(this.ISU);
            this.YrO.Ry(this.f10890qi);
            this.pIU.setWebChromeClient(new com.bytedance.sdk.openadsdk.core.widget.Ry.LbE(this.f10889kp, this.MC, this.pNK) { // from class: com.bytedance.sdk.openadsdk.core.model.FtF.11
                @Override // com.bytedance.sdk.openadsdk.core.widget.Ry.LbE, android.webkit.WebChromeClient
                public void onProgressChanged(WebView webView, int i10) {
                    super.onProgressChanged(webView, i10);
                    if (FtF.this.kV != null && !FtF.this.kV.isFinishing() && i10 == 100) {
                        FtF.this.AC();
                    }
                    if (FtF.this.Gn != null) {
                        FtF.this.Gn.Ry(i10);
                    }
                }
            });
            if (this.NpP == null) {
                this.NpP = com.bytedance.sdk.openadsdk.ACI.Ry.Ry.ISU.Ry(com.bytedance.sdk.openadsdk.core.FtF.Ry(), this.ISU, this.f10890qi);
            }
            this.pIU.setDownloadListener(new DownloadListener() { // from class: com.bytedance.sdk.openadsdk.core.model.FtF.12
                @Override // android.webkit.DownloadListener
                public void onDownloadStart(String str, String str2, String str3, String str4, long j10) {
                    if (FtF.this.NpP != null) {
                        FtF.this.NpP.LbE();
                    }
                }
            });
            com.bytedance.sdk.component.QM.LbE lbE3 = this.pIU;
            lbE3.setUserAgentString(com.bytedance.sdk.openadsdk.utils.FtF.Ry(lbE3.getWebView(), (int) BuildConfig.VERSION_CODE));
            this.pIU.setMixedContentMode(0);
            this.pIU.getWebView().setOnScrollChangeListener(new View.OnScrollChangeListener() { // from class: com.bytedance.sdk.openadsdk.core.model.FtF.13
                @Override // android.view.View.OnScrollChangeListener
                public void onScrollChange(View view, int i10, int i11, int i12, int i13) {
                    if (FtF.this.MC != null) {
                        FtF.this.MC.tU(i11);
                    }
                }
            });
            this.pIU.getWebView().setOnTouchListener(new View.OnTouchListener() { // from class: com.bytedance.sdk.openadsdk.core.model.FtF.14
                @Override // android.view.View.OnTouchListener
                public boolean onTouch(View view, MotionEvent motionEvent) {
                    if (FtF.this.QM()) {
                        int action = motionEvent.getAction();
                        if (action != 0) {
                            if (action != 1) {
                                if (action == 2) {
                                    motionEvent.setAction(3);
                                }
                            } else {
                                if (uV.Ry(FtF.this.WI, motionEvent.getY(), FtF.this.kV)) {
                                    FtF.this.Ry(5);
                                }
                            }
                        } else {
                            FtF.this.WI = motionEvent.getY();
                        }
                    }
                    if ((!FtF.this.cD || FtF.jC(FtF.this.ISU)) && !FtF.QlQ(FtF.this.ISU)) {
                        FtF.this.fzd.onTouch(view, motionEvent);
                    }
                    if ((!FtF.this.cD || FtF.jC(FtF.this.ISU)) && !FtF.QlQ(FtF.this.ISU) && motionEvent.getAction() == 1 && FtF.this.fzd.ISU()) {
                        FtF.this.pIU.getWebView().performClick();
                        FtF.this.cD = true;
                    }
                    if (FtF.this.MC != null) {
                        FtF.this.MC.Ry(motionEvent);
                    }
                    if (FtF.this.pNK != null) {
                        FtF.this.pNK.Ry(motionEvent);
                        return false;
                    }
                    return false;
                }
            });
            this.pIU.getWebView().setOnClickListener(this.fzd);
            com.bytedance.sdk.openadsdk.LbE.zJ.Ry(this.ISU, this.f10890qi, this.FBi);
            com.bytedance.sdk.openadsdk.utils.vv.Ry(this.pIU, this.ISU.rn());
            this.f10886cm = true;
        }
        if (this.pIU == null || (ac2 = this.Gn) == null) {
            return;
        }
        ac2.Ry();
    }

    private void FtF() {
        if (LbE()) {
            this.utO.setVisibility(0);
            ObjectAnimator duration = ObjectAnimator.ofFloat(this.VgX, "translationY", 16.0f, 0.0f).setDuration(500L);
            this.QM = duration;
            duration.setRepeatMode(2);
            this.QM.setRepeatCount(-1);
            this.QM.start();
            this.utO.setClickable(true);
            this.utO.setOnTouchListener(new View.OnTouchListener() { // from class: com.bytedance.sdk.openadsdk.core.model.FtF.5
                @Override // android.view.View.OnTouchListener
                public boolean onTouch(View view, MotionEvent motionEvent) {
                    if (!FtF.this.cD) {
                        FtF.this.fzd.onTouch(view, motionEvent);
                    }
                    if (motionEvent.getAction() != 3 && motionEvent.getAction() != 1) {
                        return false;
                    }
                    FtF.this.BOt = ObjectAnimator.ofFloat(this, "timeSlide", 0.0f, 1.0f);
                    FtF.this.BOt.setDuration(200L);
                    FtF.this.BOt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.sdk.openadsdk.core.model.FtF.5.1
                        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                        public void onAnimationUpdate(ValueAnimator valueAnimator) {
                            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) FtF.this.qv.getLayoutParams();
                            layoutParams.weight = (float) ((((Float) valueAnimator.getAnimatedValue()).floatValue() * 2.07f) + 0.25d);
                            FtF.this.Ry((float) (0.800000011920929d - (((Float) valueAnimator.getAnimatedValue()).floatValue() * 0.5d)));
                            FtF.this.qv.setLayoutParams(layoutParams);
                        }
                    });
                    if (FtF.this.fzd.ISU()) {
                        FtF.this.utO.performClick();
                        FtF.this.cD = true;
                    }
                    FtF.this.BOt.start();
                    FtF.this.utO.setVisibility(8);
                    return true;
                }
            });
            this.utO.setOnClickListener(this.fzd);
        }
        if (!ACI()) {
            this.jC.setVisibility(8);
            this.tU.setVisibility(0);
            this.Ry.setScaleType(ImageView.ScaleType.FIT_CENTER);
            this.Ry.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.model.FtF.6
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    FtF ftF = FtF.this;
                    com.bytedance.sdk.openadsdk.LbE.zJ.tU(ftF.ISU, ftF.f10890qi);
                }
            });
            vv vvVar = this.ISU;
            if (vvVar != null && vvVar.fEc() != null && this.ISU.fEc().size() > 0 && this.ISU.fEc().get(0) != null && !TextUtils.isEmpty(this.ISU.fEc().get(0).Ry())) {
                com.bytedance.sdk.openadsdk.FtF.zJ.Ry().Ry(this.ISU.fEc().get(0), this.Ry, this.ISU);
            }
        }
        try {
            String Ry2 = this.ISU.fEc().get(0).Ry();
            com.bytedance.sdk.openadsdk.QM.LbE.Ry().Ry(Ry2).Ry(this.ISU.fEc().get(0).tU()).tU(this.ISU.fEc().get(0).zJ()).QlQ(uV.LbE(com.bytedance.sdk.openadsdk.core.FtF.Ry())).LbE(uV.zJ(com.bytedance.sdk.openadsdk.core.FtF.Ry())).zJ(2).Ry(new Ry()).Ry(new com.bytedance.sdk.openadsdk.QM.tU(this.ISU, Ry2, new com.bytedance.sdk.component.QlQ.pjf<Bitmap>() { // from class: com.bytedance.sdk.openadsdk.core.model.FtF.7
                @Override // com.bytedance.sdk.component.QlQ.pjf
                public void Ry(int i10, String str, Throwable th2) {
                }

                @Override // com.bytedance.sdk.component.QlQ.pjf
                public void Ry(com.bytedance.sdk.component.QlQ.jOT<Bitmap> jot) {
                    try {
                        Bitmap tU2 = jot.tU();
                        if (tU2 != null && jot.zJ() != null) {
                            BitmapDrawable bitmapDrawable = new BitmapDrawable(com.bytedance.sdk.openadsdk.core.FtF.Ry().getResources(), tU2);
                            if (!FtF.this.ACI()) {
                                FtF.this.tU.setBackground(bitmapDrawable);
                                return;
                            }
                            FtF.this.LbE.setBackground(bitmapDrawable);
                            View BOt = FtF.this.MSB.BOt();
                            if (BOt == null || !(BOt.getParent() instanceof View)) {
                                return;
                            }
                            ((View) BOt.getParent()).setBackground(bitmapDrawable);
                        }
                    } catch (Exception unused) {
                    }
                }
            }));
        } catch (Exception unused) {
        }
    }

    public static boolean ISU(vv vvVar) {
        return (vvVar == null || vvVar.ANN() == 1 || !jC(vvVar)) ? false : true;
    }

    public static boolean KN(vv vvVar) {
        return LbE(vvVar) && !QM(vvVar);
    }

    public static boolean QM(vv vvVar) {
        return vvVar != null && vvVar.ACI() == 19;
    }

    public static boolean QlQ(vv vvVar) {
        return vvVar != null && vvVar.ACI() == 33;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void fzd() {
        LinearLayout.LayoutParams layoutParams;
        if (this.gM.get()) {
            return;
        }
        kj();
        this.f10893wb.set(true);
        this.MSB.jC();
        com.bytedance.sdk.openadsdk.common.AC ac2 = this.Gn;
        if (ac2 != null) {
            ac2.tU();
        }
        if (QlQ(this.ISU)) {
            com.bytedance.sdk.openadsdk.LbE.zJ.Ry(System.currentTimeMillis(), this.ISU, this.f10890qi, "show_agg_backup");
            View view = this.FtF;
            if (view != null) {
                view.setVisibility(0);
                RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) this.FtF.getLayoutParams();
                layoutParams2.addRule(13);
                layoutParams2.addRule(10, 0);
                this.FtF.setLayoutParams(layoutParams2);
                RelativeLayout relativeLayout = this.KN;
                if (relativeLayout != null) {
                    relativeLayout.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.model.FtF.2
                        @Override // android.view.View.OnClickListener
                        public void onClick(View view2) {
                        }
                    });
                    return;
                }
                return;
            }
            return;
        }
        this.pjf.setVisibility(0);
        RelativeLayout.LayoutParams layoutParams3 = (RelativeLayout.LayoutParams) this.pjf.getLayoutParams();
        layoutParams3.addRule(13);
        layoutParams3.addRule(10, 0);
        this.pjf.setLayoutParams(layoutParams3);
        if (this.ISU.FBi() != null && !TextUtils.isEmpty(this.ISU.FBi().Ry())) {
            com.bytedance.sdk.openadsdk.FtF.zJ.Ry().Ry(this.ISU.FBi().Ry(), this.ISU.FBi().tU(), this.ISU.FBi().zJ(), this.f10891ri, this.ISU);
        }
        this.ACI.setText(this.ISU.Fyd());
        this.vv.setText(this.ISU.OgT());
        if (this.eJ != null) {
            tU();
            this.eJ.setClickable(true);
            this.eJ.setOnClickListener(this.yN);
            this.eJ.setOnTouchListener(this.yN);
        }
        if (!zJ(this.ISU) || (layoutParams = this.OgT) == null) {
            return;
        }
        if (layoutParams.weight < 30.0f) {
            zJ(8);
        } else {
            zJ(0);
        }
    }

    public static boolean jC(vv vvVar) {
        if (vvVar != null) {
            return vvVar.ACI() == 19 || vvVar.ACI() == 20;
        }
        return false;
    }

    private void jOT() {
        iy iyVar = new iy(this.kV);
        this.f10889kp = iyVar;
        iyVar.tU(this.pIU).zJ(this.ISU.FKK()).LbE(this.ISU.Cn()).Ry(this.ISU).tU(QlQ(this.ISU) ? this.uV : -1).Ry(this.ISU.MC()).tU(this.f10890qi).QlQ(this.ISU.HPA()).Ry(this.pIU).Ry(new com.bytedance.sdk.openadsdk.core.widget.KN() { // from class: com.bytedance.sdk.openadsdk.core.model.FtF.15
            @Override // com.bytedance.sdk.openadsdk.core.widget.KN
            public void Ry() {
                if (FtF.QlQ(FtF.this.ISU) && (FtF.this.kV instanceof com.bytedance.sdk.openadsdk.core.yN.LbE.tU)) {
                    ((com.bytedance.sdk.openadsdk.core.yN.LbE.tU) FtF.this.kV).c_();
                } else if (FtF.this.YrO != null) {
                    FtF.this.YrO.tU();
                }
            }
        });
    }

    private void kj() {
        if ((LbE(this.ISU) || QlQ(this.ISU)) && (this.kV instanceof com.bytedance.sdk.openadsdk.core.yN.LbE.tU)) {
            this.MSB.jOT();
            this.MSB.AC();
        }
    }

    private void pjf() {
        com.bytedance.sdk.openadsdk.common.jOT loadingStyle;
        com.bytedance.sdk.openadsdk.common.AC ac2 = this.Gn;
        if (ac2 != null && (loadingStyle = ac2.getLoadingStyle()) != null) {
            this.ZRY = loadingStyle.tU();
            this.f10887ka = loadingStyle.zJ();
        }
        com.bytedance.sdk.openadsdk.core.QlQ.LbE lbE = this.f10892rn;
        if (lbE != null) {
            lbE.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.model.FtF.3
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    if (FtF.this.f10892rn.getTag() != null) {
                        if (FtF.this.f10892rn.getTag().equals(1)) {
                            FtF.this.Ry(3);
                        } else if (FtF.this.f10892rn.getTag().equals(2)) {
                            FtF.this.Ry(4);
                        }
                    }
                }
            });
        }
    }

    private void yN() {
        this.KN.setVisibility(8);
        if (LbE(this.ISU) || QlQ(this.ISU) || !LbE() || zJ(this.ISU)) {
            return;
        }
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this, "timeVisible", 0.0f, 1.0f);
        this.jOT = ofFloat;
        ofFloat.setDuration(100L);
        this.jOT.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.sdk.openadsdk.core.model.FtF.16
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) FtF.this.qv.getLayoutParams();
                layoutParams.weight = (float) (((Float) valueAnimator.getAnimatedValue()).floatValue() * 0.25d);
                FtF.this.Ry((float) (1.0d - (((Float) valueAnimator.getAnimatedValue()).floatValue() * 0.2d)));
                FtF.this.qv.setLayoutParams(layoutParams);
            }
        });
        this.jOT.start();
    }

    public boolean LbE() {
        return this.ISU.wJ() == 15 || this.ISU.wJ() == 16;
    }

    public void zJ() {
        if (ACI()) {
            try {
                String c10 = this.ISU.Jl().c();
                com.bytedance.sdk.openadsdk.QM.LbE.Ry().Ry(c10).Ry(this.ISU.Jl().L()).tU(this.ISU.Jl().G()).QlQ(uV.LbE(com.bytedance.sdk.openadsdk.core.FtF.Ry())).LbE(uV.zJ(com.bytedance.sdk.openadsdk.core.FtF.Ry())).zJ(2).Ry(new Ry()).Ry(new com.bytedance.sdk.openadsdk.QM.tU(this.ISU, c10, new com.bytedance.sdk.component.QlQ.pjf<Bitmap>() { // from class: com.bytedance.sdk.openadsdk.core.model.FtF.4
                    @Override // com.bytedance.sdk.component.QlQ.pjf
                    public void Ry(int i10, String str, Throwable th2) {
                    }

                    @Override // com.bytedance.sdk.component.QlQ.pjf
                    public void Ry(com.bytedance.sdk.component.QlQ.jOT<Bitmap> jot) {
                        try {
                            Bitmap tU2 = jot.tU();
                            if (tU2 != null && jot.zJ() != null) {
                                BitmapDrawable bitmapDrawable = new BitmapDrawable(com.bytedance.sdk.openadsdk.core.FtF.Ry().getResources(), tU2);
                                View BOt = FtF.this.MSB.BOt();
                                if (BOt == null || !(BOt.getParent() instanceof View)) {
                                    return;
                                }
                                ((View) BOt.getParent()).setBackground(bitmapDrawable);
                            }
                        } catch (Throwable th2) {
                            com.bytedance.sdk.component.utils.AC.Ry("LandingPageModel", th2.getMessage());
                        }
                    }
                }));
            } catch (Exception unused) {
            }
        }
    }

    public void KN() {
        com.bytedance.sdk.component.QM.LbE lbE;
        com.bytedance.sdk.openadsdk.LbE.jOT jot = this.MC;
        if (jot != null && (lbE = this.pIU) != null) {
            jot.Ry(lbE);
        }
        Handler handler = this.f10888kj;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
        ValueAnimator valueAnimator = this.BOt;
        if (valueAnimator != null) {
            valueAnimator.removeAllUpdateListeners();
            this.BOt.cancel();
        }
        ObjectAnimator objectAnimator = this.jOT;
        if (objectAnimator != null) {
            objectAnimator.removeAllUpdateListeners();
            this.jOT.cancel();
        }
        com.bytedance.sdk.openadsdk.common.AC ac2 = this.Gn;
        if (ac2 != null) {
            ac2.tU();
        }
        ObjectAnimator objectAnimator2 = this.QM;
        if (objectAnimator2 != null) {
            objectAnimator2.cancel();
        }
        com.bytedance.sdk.component.QM.LbE lbE2 = this.pIU;
        if (lbE2 != null) {
            qi.Ry(lbE2.getWebView());
        }
        this.pIU = null;
        iy iyVar = this.f10889kp;
        if (iyVar != null) {
            iyVar.jOT();
        }
        com.bytedance.sdk.openadsdk.LbE.jOT jot2 = this.MC;
        if (jot2 != null) {
            jot2.zJ(true);
        }
        if (!TextUtils.isEmpty(this.Jl) && this.f10886cm) {
            zJ.Ry.Ry(this.nvZ, this.HVo, this.ISU);
        }
        com.bytedance.sdk.openadsdk.ISU.tU.Ry().Ry(this.Fyd);
    }

    public boolean QM() {
        AtomicBoolean atomicBoolean;
        return (!zJ(this.ISU) || (atomicBoolean = this.Un) == null || atomicBoolean.get()) ? false : true;
    }

    public void QlQ() {
        FrameLayout frameLayout = this.qv;
        if (frameLayout != null) {
            frameLayout.setVisibility(8);
            View view = this.f10885bi;
            if (view != null) {
                view.setVisibility(0);
            }
        }
    }

    public static boolean LbE(vv vvVar) {
        if (vvVar == null) {
            return false;
        }
        if (QM(vvVar)) {
            return true;
        }
        return vvVar.HVo() == 3 && vvVar.ACI() == 5 && !pIU.tU(vvVar) && (vvVar.Kk() == 0.0f || vvVar.Kk() == 100.0f);
    }

    public void ISU() {
        iy iyVar = this.f10889kp;
        if (iyVar != null) {
            iyVar.BOt();
        }
        com.bytedance.sdk.openadsdk.LbE.jOT jot = this.MC;
        if (jot != null) {
            jot.ISU();
        }
    }

    public void jC() {
        com.bytedance.sdk.openadsdk.LbE.jOT jot = this.MC;
        if (jot != null) {
            jot.jC();
        }
    }

    protected void tU() {
        vv vvVar = this.ISU;
        if (vvVar == null || TextUtils.isEmpty(vvVar.sI())) {
            return;
        }
        this.eJ.setText(this.ISU.sI());
    }

    public static boolean tU(vv vvVar) {
        return vvVar != null && vvVar.HVo() == 3 && vvVar.ACI() == 6 && !pIU.tU(vvVar) && vvVar.il() == 1 && (vvVar.Kk() == 0.0f || vvVar.Kk() == 100.0f);
    }

    public void Ry(c.b bVar) {
        this.AC = bVar;
    }

    public void Ry() {
        long Ry2;
        View view;
        Long valueOf = Long.valueOf(SystemClock.elapsedRealtime());
        com.bytedance.sdk.component.QM.LbE lbE = (com.bytedance.sdk.component.QM.LbE) this.xD.findViewById(com.bytedance.sdk.openadsdk.utils.fzd.eJ);
        this.pIU = lbE;
        if (lbE != null && !vv.Ry(this.ISU)) {
            this.pIU.f_();
        } else {
            uV.Ry((View) this.pIU, 8);
        }
        this.qv = (FrameLayout) this.xD.findViewById(com.bytedance.sdk.openadsdk.utils.fzd.f10982ri);
        this.Gn = (com.bytedance.sdk.openadsdk.common.AC) this.xD.findViewById(com.bytedance.sdk.openadsdk.utils.fzd.Gn);
        this.utO = this.xD.findViewById(com.bytedance.sdk.openadsdk.utils.fzd.f10978kp);
        this.VgX = (ImageView) this.xD.findViewById(com.bytedance.sdk.openadsdk.utils.fzd.pIU);
        this.f10885bi = this.xD.findViewById(com.bytedance.sdk.openadsdk.utils.fzd.MSB);
        this.tU = (FrameLayout) this.xD.findViewById(com.bytedance.sdk.openadsdk.utils.fzd.ACI);
        this.Ry = (ImageView) this.xD.findViewById(com.bytedance.sdk.openadsdk.utils.fzd.vv);
        this.KN = (RelativeLayout) this.xD.findViewById(com.bytedance.sdk.openadsdk.utils.fzd.qv);
        this.zJ = (TextView) this.xD.findViewById(com.bytedance.sdk.openadsdk.utils.fzd.yBS);
        this.LbE = (FrameLayout) this.xD.findViewById(com.bytedance.sdk.openadsdk.utils.fzd.BOt);
        View findViewById = this.xD.findViewById(com.bytedance.sdk.openadsdk.utils.fzd.utO);
        this.pjf = findViewById;
        if (findViewById == null) {
            this.pjf = this.xD.findViewById(com.bytedance.sdk.openadsdk.utils.fzd.uV);
        }
        this.FtF = this.kV.findViewById(com.bytedance.sdk.openadsdk.utils.fzd.VgX);
        this.ACI = (TextView) this.xD.findViewById(com.bytedance.sdk.openadsdk.utils.fzd.iy);
        this.vv = (TextView) this.xD.findViewById(com.bytedance.sdk.openadsdk.utils.fzd.gM);
        this.f10891ri = (com.bytedance.sdk.openadsdk.core.widget.FtF) this.xD.findViewById(com.bytedance.sdk.openadsdk.utils.fzd.f10970bi);
        this.eJ = (TextView) this.xD.findViewById(com.bytedance.sdk.openadsdk.utils.fzd.kV);
        if (this.zJ != null && this.ISU.BOt() != null) {
            this.zJ.setText(this.ISU.BOt().QlQ());
        }
        this.QlQ = this.xD.findViewById(com.bytedance.sdk.openadsdk.utils.fzd.f10981qi);
        this.f10892rn = (com.bytedance.sdk.openadsdk.core.QlQ.LbE) this.xD.findViewById(com.bytedance.sdk.openadsdk.utils.fzd.KMP);
        if ((LbE(this.ISU) || tU(this.ISU) || QlQ(this.ISU) || zJ(this.ISU)) && this.ISU.BOt() != null) {
            View view2 = this.QlQ;
            if (view2 != null) {
                view2.setVisibility(8);
            }
            if (QlQ(this.ISU)) {
                Ry2 = this.ISU.BOt().zJ();
            } else {
                Ry2 = this.ISU.BOt().Ry();
            }
            com.bytedance.sdk.openadsdk.core.fzd.zJ().postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.model.FtF.9
                @Override // java.lang.Runnable
                public void run() {
                    if (!FtF.this.gM.get()) {
                        FtF ftF = FtF.this;
                        com.bytedance.sdk.openadsdk.LbE.zJ.Ry(ftF.ISU, ftF.f10890qi, System.currentTimeMillis() - FtF.this.iy, false);
                        FtF.this.fzd();
                    }
                }
            }, Ry2 * 1000);
        }
        BOt();
        if (tU(this.ISU)) {
            FtF();
            if (!LbE()) {
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.qv.getLayoutParams();
                layoutParams.weight = 2.33f;
                this.qv.setLayoutParams(layoutParams);
            }
        }
        if ((LbE(this.ISU) || QlQ(this.ISU)) && (view = this.f10885bi) != null) {
            view.setVisibility(8);
        }
        com.bytedance.sdk.openadsdk.common.AC ac2 = this.Gn;
        if (ac2 != null) {
            ac2.Ry(this.ISU);
        }
        if (zJ(this.ISU)) {
            pjf();
        }
        zJ.Ry.Ry(SystemClock.elapsedRealtime() - valueOf.longValue(), this.ISU, this.f10890qi, this.Fyd, this.Jl);
    }

    public static boolean zJ(vv vvVar) {
        return vvVar != null && vvVar.HVo() == 3 && vvVar.vv() == 38 && vvVar.il() == 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zJ(int i10) {
        uV.Ry((View) this.ZRY, i10);
        uV.Ry((View) this.f10887ka, i10);
        if (this.f10893wb.get()) {
            uV.Ry((View) this.ACI, i10);
            uV.Ry((View) this.vv, i10);
            uV.Ry((View) this.f10891ri, i10);
            uV.Ry((View) this.eJ, 0);
        }
    }

    public static boolean BOt(vv vvVar) {
        return (vvVar == null || !com.bytedance.sdk.openadsdk.core.FtF.LbE().kp() || !vvVar.NpP() || tU(vvVar) || LbE(vvVar) || QlQ(vvVar)) ? false : true;
    }

    public static boolean Ry(vv vvVar) {
        if (vvVar == null || QM(vvVar)) {
            return false;
        }
        return LbE(vvVar) || tU(vvVar) || QlQ(vvVar);
    }

    public void Ry(float f10) {
        try {
            this.MSB.QM();
        } catch (Throwable unused) {
        }
    }

    public void Ry(com.bytedance.sdk.openadsdk.core.jC.vv vvVar, FrameLayout frameLayout) {
        this.fEc = vvVar;
        this.FGr = frameLayout;
    }

    public void Ry(int i10) {
        com.bytedance.sdk.openadsdk.core.jC.vv vvVar = this.fEc;
        if (vvVar != null) {
            vvVar.QlQ(i10);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00e6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void Ry(final int r18, com.bytedance.sdk.component.adexpress.tU.fzd r19) {
        /*
            Method dump skipped, instructions count: 254
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.model.FtF.Ry(int, com.bytedance.sdk.component.adexpress.tU.fzd):void");
    }
}
