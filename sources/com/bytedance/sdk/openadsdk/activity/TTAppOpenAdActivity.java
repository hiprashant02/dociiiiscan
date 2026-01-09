package com.bytedance.sdk.openadsdk.activity;

import android.app.Activity;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import android.util.Pair;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.bytedance.sdk.component.utils.AC;
import com.bytedance.sdk.component.utils.qv;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.ApmHelper;
import com.bytedance.sdk.openadsdk.FilterWord;
import com.bytedance.sdk.openadsdk.IListenerManager;
import com.bytedance.sdk.openadsdk.LbE.ISU;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.bytedance.sdk.openadsdk.common.TTAdDislikeToast;
import com.bytedance.sdk.openadsdk.common.kj;
import com.bytedance.sdk.openadsdk.component.QM.jC;
import com.bytedance.sdk.openadsdk.core.FtF;
import com.bytedance.sdk.openadsdk.core.fzd;
import com.bytedance.sdk.openadsdk.core.model.vv;
import com.bytedance.sdk.openadsdk.core.pIU;
import com.bytedance.sdk.openadsdk.core.settings.pjf;
import com.bytedance.sdk.openadsdk.pIU.tU.QlQ;
import com.bytedance.sdk.openadsdk.utils.MSB;
import com.bytedance.sdk.openadsdk.utils.eJ;
import com.bytedance.sdk.openadsdk.utils.qi;
import com.bytedance.sdk.openadsdk.utils.uV;
import com.inmobi.commons.core.configs.TelemetryConfig;
import com.ironsource.b9;
import com.ironsource.ou;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class TTAppOpenAdActivity extends TTBaseActivity implements qv.Ry {
    private static com.bytedance.sdk.openadsdk.Ry.LbE.tU jC;
    private TTAdDislikeToast AC;
    private boolean ACI;
    private com.bytedance.sdk.openadsdk.component.KN.tU BOt;
    private float FtF;
    private int Gn;
    private FrameLayout VgX;

    /* renamed from: bi  reason: collision with root package name */
    private boolean f10766bi;
    private vv eJ;
    private AdSlot gM;
    private com.bytedance.sdk.openadsdk.component.zJ iy;
    private kj jOT;

    /* renamed from: kj  reason: collision with root package name */
    private ISU f10767kj;

    /* renamed from: kp  reason: collision with root package name */
    private IListenerManager f10768kp;
    private com.bytedance.sdk.openadsdk.Ry.LbE.tU pIU;
    private float pjf;

    /* renamed from: ri  reason: collision with root package name */
    private String f10770ri;
    private int utO;
    private int vv;
    protected final AtomicBoolean Ry = new AtomicBoolean(false);
    protected final qv tU = new qv(Looper.getMainLooper(), this);
    final AtomicBoolean zJ = new AtomicBoolean(false);
    final AtomicBoolean LbE = new AtomicBoolean(false);
    private final com.bytedance.sdk.openadsdk.component.jC.Ry QM = new com.bytedance.sdk.openadsdk.component.jC.Ry();
    protected boolean QlQ = false;
    private final AtomicBoolean yN = new AtomicBoolean(false);
    private MSB fzd = MSB.zJ();
    private final AtomicBoolean qv = new AtomicBoolean(false);
    long KN = 0;
    private volatile boolean kV = false;

    /* renamed from: qi  reason: collision with root package name */
    private final com.bytedance.sdk.openadsdk.component.Ry f10769qi = new com.bytedance.sdk.openadsdk.component.Ry() { // from class: com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity.1
        @Override // com.bytedance.sdk.openadsdk.component.Ry
        public void LbE() {
            TTAppOpenAdActivity.this.finish();
        }

        @Override // com.bytedance.sdk.openadsdk.component.Ry
        public void QlQ() {
            TTAppOpenAdActivity.this.vv();
        }

        @Override // com.bytedance.sdk.openadsdk.component.Ry, y3.c.b
        public void Ry() {
            TTAppOpenAdActivity.this.ri();
            TTAppOpenAdActivity.this.finish();
        }

        @Override // com.bytedance.sdk.openadsdk.component.Ry, y3.c.b
        public void tU(long j10, int i10) {
            com.bytedance.sdk.openadsdk.component.jC.zJ ISU;
            StringBuilder sb2 = new StringBuilder("onError() called with: totalPlayTime = [");
            sb2.append(j10);
            sb2.append("], percent = [");
            sb2.append(i10);
            sb2.append(b9.i.f23668e);
            if (TTAppOpenAdActivity.this.iy != null && (ISU = TTAppOpenAdActivity.this.iy.ISU()) != null) {
                ISU.Ry(true);
            }
            TTAppOpenAdActivity.this.ri();
            TTAppOpenAdActivity.this.finish();
        }

        @Override // com.bytedance.sdk.openadsdk.component.Ry
        public void zJ() {
            TTAppOpenAdActivity.this.KN();
            TTAppOpenAdActivity.this.fzd.QlQ();
            TTAppOpenAdActivity.this.FtF();
            if (TTAppOpenAdActivity.this.ACI) {
                TTAppOpenAdActivity.this.AC();
            }
        }

        @Override // com.bytedance.sdk.openadsdk.component.Ry, y3.c.b
        public void Ry(long j10, long j11) {
            TTAppOpenAdActivity.this.QM.Ry(j10);
            TTAppOpenAdActivity tTAppOpenAdActivity = TTAppOpenAdActivity.this;
            if (!tTAppOpenAdActivity.QlQ && tTAppOpenAdActivity.iy != null && TTAppOpenAdActivity.this.iy.ISU() != null && TTAppOpenAdActivity.this.iy.ISU().LbE()) {
                TTAppOpenAdActivity.this.iy.ISU().ISU();
            }
            TTAppOpenAdActivity.this.yN();
        }

        @Override // com.bytedance.sdk.openadsdk.component.Ry, com.bytedance.sdk.openadsdk.component.KN.Ry
        public void tU(View view) {
            TTAppOpenAdActivity.this.Ry();
        }

        @Override // com.bytedance.sdk.openadsdk.component.Ry, com.bytedance.sdk.openadsdk.component.KN.Ry
        public void tU() {
            TTAppOpenAdActivity.this.kV = true;
            if (com.bytedance.sdk.openadsdk.ri.Ry.Ry("splash_auto_close_switch", 0) == 0) {
                TTAppOpenAdActivity.this.ISU();
                TTAppOpenAdActivity.this.finish();
            }
        }

        @Override // com.bytedance.sdk.openadsdk.component.Ry, com.bytedance.sdk.openadsdk.component.KN.Ry
        public void Ry(View view) {
            TTAppOpenAdActivity.this.eJ();
        }

        @Override // com.bytedance.sdk.openadsdk.component.Ry, com.bytedance.sdk.openadsdk.component.KN.Ry
        public void Ry(int i10, int i11, boolean z10) {
            if (TTAppOpenAdActivity.this.iy != null) {
                TTAppOpenAdActivity.this.iy.Ry(i10, i11, z10 || i10 == 0);
            }
        }
    };
    private final Runnable MSB = new Runnable() { // from class: com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity.5
        @Override // java.lang.Runnable
        public void run() {
            String str;
            int i10;
            if (TTAppOpenAdActivity.this.yN.get()) {
                return;
            }
            if (TTAppOpenAdActivity.this.eJ != null && TTAppOpenAdActivity.this.eJ.OT() && TTAppOpenAdActivity.this.eJ.Sp() != null && TTAppOpenAdActivity.this.eJ.Sp().Ry() != null) {
                TTAppOpenAdActivity.this.eJ.Sp().Ry().Ry(0L);
            }
            TTAppOpenAdActivity.this.f10767kj = new ISU();
            TTAppOpenAdActivity.this.f10767kj.Ry(System.currentTimeMillis(), 1.0f);
            TTAppOpenAdActivity.this.fzd.QlQ();
            if (TTAppOpenAdActivity.this.BOt != null) {
                TTAppOpenAdActivity.this.BOt.tU();
            }
            if (TTAppOpenAdActivity.this.iy != null) {
                TTAppOpenAdActivity.this.iy.QlQ();
            }
            TTAppOpenAdActivity.this.ACI();
            View findViewById = TTAppOpenAdActivity.this.findViewById(16908290);
            JSONObject jSONObject = new JSONObject();
            if (findViewById != null) {
                try {
                    jSONObject.put("width", findViewById.getWidth());
                    jSONObject.put("height", findViewById.getHeight());
                    jSONObject.put("alpha", findViewById.getAlpha());
                } catch (JSONException e10) {
                    Log.e("TTAppOpenAdActivity", "run: ", e10);
                    TTAppOpenAdActivity.this.finish();
                    return;
                }
            }
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("root_view", jSONObject.toString());
            jSONObject2.put("ad_root", TTAppOpenAdActivity.this.Gn);
            if (TTAppOpenAdActivity.this.ACI) {
                str = "video_normal_ad";
            } else {
                str = "image_normal_ad";
            }
            jSONObject2.put("openad_creative_type", str);
            if (jC.zJ() == null) {
                jSONObject2.put("appicon_acquirefail", "1");
            }
            if (TTAppOpenAdActivity.this.f10766bi || TTAppOpenAdActivity.this.eJ.JjF()) {
                jSONObject2.put("dynamic_show_type", TTAppOpenAdActivity.this.pjf());
                TTAppOpenAdActivity.this.Ry(jSONObject2);
            }
            if (TTAppOpenAdActivity.this.eJ.AK()) {
                i10 = 1;
            } else {
                i10 = 0;
            }
            jSONObject2.put("is_icon_only", i10);
            com.bytedance.sdk.openadsdk.LbE.zJ.Ry(TTAppOpenAdActivity.this.eJ, "open_ad", jSONObject2);
            com.bytedance.sdk.openadsdk.pIU.tU.QlQ.Ry(TTAppOpenAdActivity.this.findViewById(16908290), TTAppOpenAdActivity.this.eJ, new QlQ.Ry(TTAppOpenAdActivity.this.pjf()));
            com.bytedance.sdk.openadsdk.pIU.Ry.zJ.Ry(TTAppOpenAdActivity.this.eJ);
            TTAppOpenAdActivity.this.yN.set(true);
        }
    };

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    public void finish() {
        super.finish();
        overridePendingTransition(0, 0);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        uV.Ry((Activity) this);
        getWindow().getDecorView().setOnSystemUiVisibilityChangeListener(new View.OnSystemUiVisibilityChangeListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity.7
            @Override // android.view.View.OnSystemUiVisibilityChangeListener
            public void onSystemUiVisibilityChange(int i10) {
                if (i10 == 0) {
                    try {
                        if (TTAppOpenAdActivity.this.isFinishing()) {
                            return;
                        }
                        TTAppOpenAdActivity.this.getWindow().getDecorView().postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity.7.1
                            @Override // java.lang.Runnable
                            public void run() {
                                uV.Ry((Activity) TTAppOpenAdActivity.this);
                            }
                        }, 2500L);
                    } catch (Exception e10) {
                        AC.Ry("TTAppOpenAdActivity", e10.getMessage());
                    }
                }
            }
        });
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        if (FtF.LbE().eJ(String.valueOf(this.vv)) == 1) {
            if (this.QM.tU() >= FtF.LbE().kp(String.valueOf(this.vv)) * 1000) {
                eJ();
            }
        }
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        FtF.tU(getApplicationContext());
        if (!tU(bundle)) {
            finish();
        } else if (!fzd.QlQ()) {
            finish();
        } else {
            if (bundle != null) {
                com.bytedance.sdk.openadsdk.LbE.zJ.QlQ(this.eJ, "open_ad", (JSONObject) null);
            }
            this.ACI = vv.QlQ(this.eJ);
            new StringBuilder("onCreate: isVideo is ").append(this.ACI);
            if (this.ACI) {
                this.QM.Ry((float) this.eJ.Jl().h());
            } else {
                this.QM.Ry(FtF.LbE().pIU(String.valueOf(this.vv)));
            }
            com.bytedance.sdk.openadsdk.component.KN.tU tUVar = new com.bytedance.sdk.openadsdk.component.KN.tU(this.QM);
            this.BOt = tUVar;
            tUVar.Ry(this.f10769qi);
            jC();
            FrameLayout frameLayout = new FrameLayout(this);
            this.VgX = frameLayout;
            frameLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
            try {
                setContentView(this.VgX);
                this.VgX.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity.2
                    /* JADX WARN: Removed duplicated region for block: B:12:0x002f A[Catch: all -> 0x00c9, TryCatch #0 {all -> 0x00c9, blocks: (B:2:0x0000, B:4:0x0012, B:10:0x0024, B:12:0x002f, B:14:0x00a7, B:13:0x0064), top: B:19:0x0000 }] */
                    /* JADX WARN: Removed duplicated region for block: B:13:0x0064 A[Catch: all -> 0x00c9, TryCatch #0 {all -> 0x00c9, blocks: (B:2:0x0000, B:4:0x0012, B:10:0x0024, B:12:0x002f, B:14:0x00a7, B:13:0x0064), top: B:19:0x0000 }] */
                    @Override // java.lang.Runnable
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public void run() {
                        /*
                            r11 = this;
                            com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity r0 = com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity.this     // Catch: java.lang.Throwable -> Lc9
                            com.bytedance.sdk.openadsdk.core.model.vv r0 = com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity.yN(r0)     // Catch: java.lang.Throwable -> Lc9
                            int r0 = r0.VgX()     // Catch: java.lang.Throwable -> Lc9
                            com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity r1 = com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity.this     // Catch: java.lang.Throwable -> Lc9
                            com.bytedance.sdk.openadsdk.core.model.vv r2 = com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity.yN(r1)     // Catch: java.lang.Throwable -> Lc9
                            if (r2 == 0) goto L23
                            com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity r2 = com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity.this     // Catch: java.lang.Throwable -> Lc9
                            com.bytedance.sdk.openadsdk.core.model.vv r2 = com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity.yN(r2)     // Catch: java.lang.Throwable -> Lc9
                            int r2 = r2.qv()     // Catch: java.lang.Throwable -> Lc9
                            r3 = 2
                            if (r2 != r3) goto L23
                            r2 = 1
                            if (r0 == r2) goto L23
                            goto L24
                        L23:
                            r2 = 0
                        L24:
                            com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity.tU(r1, r2)     // Catch: java.lang.Throwable -> Lc9
                            com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity r0 = com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity.this     // Catch: java.lang.Throwable -> Lc9
                            boolean r0 = com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity.fzd(r0)     // Catch: java.lang.Throwable -> Lc9
                            if (r0 == 0) goto L64
                            com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity r0 = com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity.this     // Catch: java.lang.Throwable -> Lc9
                            com.bytedance.sdk.openadsdk.component.tU r10 = new com.bytedance.sdk.openadsdk.component.tU     // Catch: java.lang.Throwable -> Lc9
                            com.bytedance.sdk.openadsdk.core.model.vv r3 = com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity.yN(r0)     // Catch: java.lang.Throwable -> Lc9
                            com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity r1 = com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity.this     // Catch: java.lang.Throwable -> Lc9
                            android.widget.FrameLayout r4 = com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity.kj(r1)     // Catch: java.lang.Throwable -> Lc9
                            com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity r1 = com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity.this     // Catch: java.lang.Throwable -> Lc9
                            com.bytedance.sdk.openadsdk.component.Ry r5 = com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity.pjf(r1)     // Catch: java.lang.Throwable -> Lc9
                            com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity r1 = com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity.this     // Catch: java.lang.Throwable -> Lc9
                            int r6 = com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity.FtF(r1)     // Catch: java.lang.Throwable -> Lc9
                            com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity r1 = com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity.this     // Catch: java.lang.Throwable -> Lc9
                            boolean r7 = com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity.BOt(r1)     // Catch: java.lang.Throwable -> Lc9
                            com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity r1 = com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity.this     // Catch: java.lang.Throwable -> Lc9
                            com.bytedance.sdk.openadsdk.component.jC.Ry r8 = com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity.zJ(r1)     // Catch: java.lang.Throwable -> Lc9
                            com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity r1 = com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity.this     // Catch: java.lang.Throwable -> Lc9
                            com.bytedance.sdk.openadsdk.component.KN.tU r9 = com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity.ACI(r1)     // Catch: java.lang.Throwable -> Lc9
                            r1 = r10
                            r2 = r0
                            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9)     // Catch: java.lang.Throwable -> Lc9
                            com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity.Ry(r0, r10)     // Catch: java.lang.Throwable -> Lc9
                            goto La7
                        L64:
                            com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity r0 = com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity.this     // Catch: java.lang.Throwable -> Lc9
                            com.bytedance.sdk.openadsdk.component.zJ r9 = new com.bytedance.sdk.openadsdk.component.zJ     // Catch: java.lang.Throwable -> Lc9
                            com.bytedance.sdk.openadsdk.core.model.vv r3 = com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity.yN(r0)     // Catch: java.lang.Throwable -> Lc9
                            com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity r1 = com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity.this     // Catch: java.lang.Throwable -> Lc9
                            android.widget.FrameLayout r4 = com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity.kj(r1)     // Catch: java.lang.Throwable -> Lc9
                            com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity r1 = com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity.this     // Catch: java.lang.Throwable -> Lc9
                            com.bytedance.sdk.openadsdk.component.Ry r5 = com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity.pjf(r1)     // Catch: java.lang.Throwable -> Lc9
                            com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity r1 = com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity.this     // Catch: java.lang.Throwable -> Lc9
                            int r6 = com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity.FtF(r1)     // Catch: java.lang.Throwable -> Lc9
                            com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity r1 = com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity.this     // Catch: java.lang.Throwable -> Lc9
                            boolean r7 = com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity.BOt(r1)     // Catch: java.lang.Throwable -> Lc9
                            com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity r1 = com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity.this     // Catch: java.lang.Throwable -> Lc9
                            com.bytedance.sdk.openadsdk.component.jC.Ry r8 = com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity.zJ(r1)     // Catch: java.lang.Throwable -> Lc9
                            r1 = r9
                            r2 = r0
                            r1.<init>(r2, r3, r4, r5, r6, r7, r8)     // Catch: java.lang.Throwable -> Lc9
                            com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity.Ry(r0, r9)     // Catch: java.lang.Throwable -> Lc9
                            com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity r0 = com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity.this     // Catch: java.lang.Throwable -> Lc9
                            com.bytedance.sdk.openadsdk.component.zJ r0 = com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity.Ry(r0)     // Catch: java.lang.Throwable -> Lc9
                            com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity r1 = com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity.this     // Catch: java.lang.Throwable -> Lc9
                            float r1 = com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity.vv(r1)     // Catch: java.lang.Throwable -> Lc9
                            com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity r2 = com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity.this     // Catch: java.lang.Throwable -> Lc9
                            float r2 = com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity.ri(r2)     // Catch: java.lang.Throwable -> Lc9
                            r0.Ry(r1, r2)     // Catch: java.lang.Throwable -> Lc9
                        La7:
                            com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity r0 = com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity.this     // Catch: java.lang.Throwable -> Lc9
                            com.bytedance.sdk.openadsdk.component.zJ r0 = com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity.Ry(r0)     // Catch: java.lang.Throwable -> Lc9
                            com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity r1 = com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity.this     // Catch: java.lang.Throwable -> Lc9
                            android.widget.FrameLayout r1 = com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity.kj(r1)     // Catch: java.lang.Throwable -> Lc9
                            r0.Ry(r1)     // Catch: java.lang.Throwable -> Lc9
                            com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity r0 = com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity.this     // Catch: java.lang.Throwable -> Lc9
                            com.bytedance.sdk.openadsdk.component.zJ r0 = com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity.Ry(r0)     // Catch: java.lang.Throwable -> Lc9
                            r0.Ry()     // Catch: java.lang.Throwable -> Lc9
                            com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity r0 = com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity.this     // Catch: java.lang.Throwable -> Lc9
                            com.bytedance.sdk.openadsdk.component.zJ r0 = com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity.Ry(r0)     // Catch: java.lang.Throwable -> Lc9
                            r0.tU()     // Catch: java.lang.Throwable -> Lc9
                            return
                        Lc9:
                            r0 = move-exception
                            com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity r1 = com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity.this
                            r1.finish()
                            java.lang.String r1 = "TTAppOpenAdActivity"
                            java.lang.String r0 = r0.getMessage()
                            com.bytedance.sdk.component.utils.AC.Ry(r1, r0)
                            return
                        */
                        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity.AnonymousClass2.run():void");
                    }
                });
                try {
                    final View decorView = getWindow().getDecorView();
                    if (Build.VERSION.SDK_INT >= 35) {
                        decorView.setOnApplyWindowInsetsListener(new View.OnApplyWindowInsetsListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity.3
                            /* JADX WARN: Code restructure failed: missing block: B:4:0x0006, code lost:
                                r0 = r5.getBoundingRects();
                             */
                            @Override // android.view.View.OnApplyWindowInsetsListener
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                                To view partially-correct add '--show-bad-code' argument
                            */
                            public android.view.WindowInsets onApplyWindowInsets(android.view.View r5, android.view.WindowInsets r6) {
                                /*
                                    r4 = this;
                                    android.view.DisplayCutout r5 = androidx.core.view.e4.a(r6)     // Catch: java.lang.Throwable -> L27
                                    if (r5 == 0) goto L27
                                    java.util.List r0 = androidx.core.view.q.a(r5)     // Catch: java.lang.Throwable -> L27
                                    if (r0 == 0) goto L27
                                    boolean r0 = r0.isEmpty()     // Catch: java.lang.Throwable -> L27
                                    if (r0 != 0) goto L27
                                    android.view.View r0 = r2     // Catch: java.lang.Throwable -> L27
                                    int r1 = androidx.core.view.s.a(r5)     // Catch: java.lang.Throwable -> L27
                                    int r2 = androidx.core.view.t.a(r5)     // Catch: java.lang.Throwable -> L27
                                    int r3 = androidx.core.view.u.a(r5)     // Catch: java.lang.Throwable -> L27
                                    int r5 = androidx.core.view.r.a(r5)     // Catch: java.lang.Throwable -> L27
                                    r0.setPadding(r1, r2, r3, r5)     // Catch: java.lang.Throwable -> L27
                                L27:
                                    return r6
                                */
                                throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity.AnonymousClass3.onApplyWindowInsets(android.view.View, android.view.WindowInsets):android.view.WindowInsets");
                            }
                        });
                    }
                } catch (Throwable unused) {
                }
            } catch (Throwable unused2) {
                com.bytedance.sdk.openadsdk.fzd.zJ.tU();
                finish();
            }
        }
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        if (this.eJ != null) {
            com.bytedance.sdk.openadsdk.KN.tU.Ry().Ry("videoForceBreak", this.eJ);
        }
        this.tU.removeCallbacksAndMessages(null);
        com.bytedance.sdk.openadsdk.component.KN.tU tUVar = this.BOt;
        if (tUVar != null) {
            tUVar.QlQ();
        }
        com.bytedance.sdk.openadsdk.pIU.tU.QlQ.Ry(this.eJ);
        com.bytedance.sdk.openadsdk.pIU.Ry.zJ.tU(this.eJ);
        if (this.ACI) {
            com.bytedance.sdk.openadsdk.component.LbE.Ry.Ry(this.eJ, this.QM.tU(), this.QM.Ry(), true);
        } else {
            com.bytedance.sdk.openadsdk.component.LbE.Ry.Ry(this.eJ, -1L, this.QM.Ry(), false);
        }
        if (this.fzd.KN() && this.yN.get()) {
            com.bytedance.sdk.openadsdk.LbE.zJ.Ry(String.valueOf(this.fzd.LbE()), this.eJ, "open_ad", this.f10767kj);
            this.fzd = MSB.zJ();
        }
        com.bytedance.sdk.openadsdk.component.zJ zJVar = this.iy;
        if (zJVar != null) {
            zJVar.zJ();
        }
        if (com.bytedance.sdk.openadsdk.multipro.tU.zJ()) {
            Ry("recycleRes");
        }
        ISU();
        jC = null;
        this.pIU = null;
        kj kjVar = this.jOT;
        if (kjVar != null) {
            kjVar.setCallback(null);
        }
        if (pjf.vIB().Gn(String.valueOf(this.vv)) == 1 && !vv.KN(this.eJ)) {
            com.bytedance.sdk.openadsdk.component.KN.Ry(FtF.Ry()).Ry(this.gM);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        this.QlQ = false;
        zJ();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    public void onResume() {
        com.bytedance.sdk.openadsdk.component.zJ zJVar;
        super.onResume();
        this.QlQ = true;
        if (this.Ry.getAndSet(true)) {
            if (this.qv.get()) {
                ri();
                if (this.ACI && (zJVar = this.iy) != null && zJVar.ISU() != null) {
                    this.iy.ISU().Ry(3);
                }
                finish();
                return;
            }
            tU();
        }
    }

    @Override // android.app.Activity
    protected void onSaveInstanceState(Bundle bundle) {
        String str;
        if (bundle == null) {
            bundle = new Bundle();
        }
        try {
            vv vvVar = this.eJ;
            if (vvVar != null) {
                str = vvVar.Qd().toString();
            } else {
                str = null;
            }
            bundle.putString("material_meta", str);
            bundle.putString(TTAdConstant.MULTI_PROCESS_META_MD5, this.f10770ri);
            bundle.putInt("ad_source", this.Gn);
            bundle.putLong("start_show_time", this.KN);
        } catch (Throwable th2) {
            AC.Ry("TTAppOpenAdActivity", th2.getMessage());
        }
        jC = this.pIU;
        super.onSaveInstanceState(bundle);
    }

    @Override // android.app.Activity
    protected void onStart() {
        super.onStart();
        com.bytedance.sdk.openadsdk.utils.zJ.Ry(this, this.eJ);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z10) {
        int i10;
        super.onWindowFocusChanged(z10);
        if (z10) {
            if (!this.f10766bi) {
                this.fzd.QlQ();
            }
            vv vvVar = this.eJ;
            if (vvVar != null && vvVar.gf() && !this.eJ.mG()) {
                this.eJ.ISU(true);
                vv vvVar2 = this.eJ;
                com.bytedance.sdk.openadsdk.LbE.zJ.Ry(vvVar2, "open_ad", vvVar2.iVw());
            }
        } else if (this.yN.get()) {
            if (this.fzd.KN()) {
                com.bytedance.sdk.openadsdk.LbE.zJ.Ry(String.valueOf(this.fzd.LbE()), this.eJ, "open_ad", this.f10767kj);
            }
            this.fzd = MSB.zJ();
        }
        vv vvVar3 = this.eJ;
        if (z10) {
            i10 = 4;
        } else {
            i10 = 8;
        }
        com.bytedance.sdk.openadsdk.pIU.tU.QlQ.Ry(vvVar3, i10);
        com.bytedance.sdk.openadsdk.pIU.Ry.zJ.Ry(this.eJ, z10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void AC() {
        if (!this.ACI || this.eJ.AK() || this.kV) {
            return;
        }
        this.tU.sendEmptyMessageDelayed(100, TelemetryConfig.DEFAULT_LOG_RETRY_INTERVAL);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ACI() {
        if (com.bytedance.sdk.openadsdk.multipro.tU.zJ()) {
            Ry("onAdShow");
            return;
        }
        com.bytedance.sdk.openadsdk.Ry.LbE.tU tUVar = this.pIU;
        if (tUVar != null) {
            tUVar.Ry();
        }
    }

    private void BOt() {
        if (this.utO == 2) {
            if (QlQ()) {
                setRequestedOrientation(8);
            } else {
                setRequestedOrientation(0);
            }
        } else {
            setRequestedOrientation(1);
        }
        if (this.utO == 2 || !uV.zJ((Activity) this)) {
            getWindow().addFlags(1024);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void FtF() {
        if (this.yN.get()) {
            return;
        }
        try {
            getWindow().getDecorView().post(this.MSB);
        } catch (Throwable unused) {
            finish();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ISU() {
        eJ.Ry("TTAppOpenAdActivity", "invoke callback onAdDismiss, ".concat(String.valueOf(this)));
        if (com.bytedance.sdk.openadsdk.multipro.tU.zJ()) {
            Ry("onAdTimeOver");
            return;
        }
        com.bytedance.sdk.openadsdk.Ry.LbE.tU tUVar = this.pIU;
        if (tUVar != null) {
            tUVar.zJ();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void KN() {
        Log.d("TTAppOpenAdActivity", "startCountDownTimer() called");
        this.BOt.tU(FtF.LbE().kp(String.valueOf(this.vv)));
        this.BOt.Ry(this.QM.Ry());
    }

    private void QM() {
        int min;
        int max;
        new StringBuilder("changeScreenOrientation: mOrientation=").append(this.utO);
        int i10 = Build.VERSION.SDK_INT;
        if (i10 != 26) {
            if (i10 == 27) {
                try {
                    BOt();
                } catch (Throwable th2) {
                    AC.Ry("TTAppOpenAdActivity", th2.getMessage());
                    return;
                }
            } else {
                BOt();
            }
        }
        Pair<Integer, Integer> jC2 = uV.jC(getApplicationContext());
        if (this.utO == 2) {
            min = Math.max(((Integer) jC2.first).intValue(), ((Integer) jC2.second).intValue());
            max = Math.min(((Integer) jC2.first).intValue(), ((Integer) jC2.second).intValue());
        } else {
            min = Math.min(((Integer) jC2.first).intValue(), ((Integer) jC2.second).intValue());
            max = Math.max(((Integer) jC2.first).intValue(), ((Integer) jC2.second).intValue());
        }
        this.pjf = max;
        this.FtF = min;
        float Ry = uV.Ry();
        if (uV.zJ((Activity) this)) {
            int i11 = this.utO;
            if (i11 == 1) {
                this.pjf -= Ry;
            } else if (i11 == 2) {
                this.FtF -= Ry;
            }
        }
        com.bytedance.sdk.openadsdk.component.zJ zJVar = this.iy;
        if (zJVar != null) {
            zJVar.Ry(this.FtF, this.pjf);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void eJ() {
        com.bytedance.sdk.openadsdk.component.zJ zJVar;
        pIU.zJ(this.vv);
        ri();
        if (this.ACI && (zJVar = this.iy) != null && zJVar.ISU() != null) {
            this.iy.ISU().Ry(4);
        }
        com.bytedance.sdk.openadsdk.component.LbE.Ry.Ry(this.eJ, (int) this.QM.tU(), this.BOt.Ry(), this.QM.Ry());
        vv vvVar = this.eJ;
        if (vvVar != null && vvVar.OT() && this.eJ.Sp() != null && this.eJ.Sp().Ry() != null) {
            com.bytedance.sdk.openadsdk.core.AC.LbE Ry = this.eJ.Sp().Ry();
            com.bytedance.sdk.openadsdk.component.zJ zJVar2 = this.iy;
            long AC = (zJVar2 == null || zJVar2.ISU() == null) ? 0L : this.iy.ISU().AC();
            Ry.KN(AC);
            Ry.QlQ(AC);
        }
        finish();
    }

    private void fzd() {
        this.AC.show(TTAdDislikeToast.getDislikeTip());
    }

    private void jC() {
        if (26 == Build.VERSION.SDK_INT) {
            if (getResources().getConfiguration().orientation == 1) {
                this.utO = 1;
            } else {
                this.utO = 2;
            }
        } else {
            this.utO = this.eJ.il();
        }
        QM();
    }

    private void jOT() {
        if (this.jOT == null) {
            kj kjVar = new kj(this, this.eJ);
            this.jOT = kjVar;
            kjVar.setDislikeSource("video_player");
            this.jOT.setCallback(new kj.Ry() { // from class: com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity.4
                @Override // com.bytedance.sdk.openadsdk.common.kj.Ry
                public void Ry(View view) {
                    TTAppOpenAdActivity.this.zJ.set(true);
                    TTAppOpenAdActivity.this.zJ();
                    com.bytedance.sdk.openadsdk.pIU.Ry.zJ.Ry(TTAppOpenAdActivity.this.eJ, 8);
                }

                @Override // com.bytedance.sdk.openadsdk.common.kj.Ry
                public void tU(View view) {
                    TTAppOpenAdActivity.this.zJ.set(false);
                    TTAppOpenAdActivity.this.tU();
                    com.bytedance.sdk.openadsdk.pIU.Ry.zJ.Ry(TTAppOpenAdActivity.this.eJ, 4);
                }

                @Override // com.bytedance.sdk.openadsdk.common.kj.Ry
                public void Ry(FilterWord filterWord) {
                    if (TTAppOpenAdActivity.this.LbE.get() || filterWord == null || filterWord.hasSecondOptions()) {
                        return;
                    }
                    TTAppOpenAdActivity.this.LbE.set(true);
                    TTAppOpenAdActivity.this.kj();
                }
            });
        }
        FrameLayout frameLayout = (FrameLayout) findViewById(16908290);
        frameLayout.addView(this.jOT);
        if (this.AC == null) {
            TTAdDislikeToast tTAdDislikeToast = new TTAdDislikeToast(this);
            this.AC = tTAdDislikeToast;
            frameLayout.addView(tTAdDislikeToast);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void kj() {
        this.AC.show(TTAdDislikeToast.getDislikeSendTip());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int pjf() {
        if (this.eJ.JjF()) {
            return 5;
        }
        if (this.f10766bi) {
            return this.iy.LbE();
        }
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ri() {
        if (com.bytedance.sdk.openadsdk.multipro.tU.zJ()) {
            Ry("onAdSkip");
            return;
        }
        com.bytedance.sdk.openadsdk.Ry.LbE.tU tUVar = this.pIU;
        if (tUVar != null) {
            tUVar.tU();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void vv() {
        if (com.bytedance.sdk.openadsdk.multipro.tU.zJ()) {
            Ry(ou.f26553f);
        } else {
            com.bytedance.sdk.openadsdk.Ry.LbE.tU tUVar = this.pIU;
            if (tUVar != null) {
                tUVar.onAdClicked();
            }
        }
        if (pjf.vIB().qv(String.valueOf(this.vv))) {
            this.qv.set(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void yN() {
        if (!this.ACI || this.eJ.AK()) {
            return;
        }
        this.tU.removeMessages(100);
    }

    protected IListenerManager LbE() {
        if (this.f10768kp == null) {
            this.f10768kp = IListenerManager.Stub.asInterface(com.bytedance.sdk.openadsdk.multipro.aidl.Ry.Ry().Ry(7));
        }
        return this.f10768kp;
    }

    protected boolean QlQ() {
        try {
            return getIntent().getIntExtra("orientation_angle", 0) == 3;
        } catch (Exception e10) {
            AC.Ry("TTAppOpenAdActivity", e10.getMessage());
            return false;
        }
    }

    void zJ() {
        if (this.ACI) {
            com.bytedance.sdk.openadsdk.component.zJ zJVar = this.iy;
            if (zJVar != null && zJVar.ISU() != null && this.iy.ISU().LbE()) {
                this.iy.ISU().ISU();
            }
            yN();
        }
        com.bytedance.sdk.openadsdk.component.KN.tU tUVar = this.BOt;
        if (tUVar != null) {
            tUVar.LbE();
        }
    }

    void tU() {
        if (this.zJ.get()) {
            return;
        }
        if (this.ACI) {
            com.bytedance.sdk.openadsdk.component.zJ zJVar = this.iy;
            if (zJVar != null && zJVar.ISU() != null && this.iy.ISU().QlQ()) {
                this.iy.ISU().BOt();
            }
            AC();
        }
        com.bytedance.sdk.openadsdk.component.KN.tU tUVar = this.BOt;
        if (tUVar != null) {
            tUVar.zJ();
        }
    }

    protected void Ry() {
        if (isFinishing()) {
            return;
        }
        if (this.LbE.get()) {
            fzd();
            return;
        }
        if (this.jOT == null) {
            try {
                jOT();
            } catch (Throwable th2) {
                ApmHelper.reportCustomError("initDislike error", "TTAppOpenAdActivity", th2);
            }
        }
        kj kjVar = this.jOT;
        if (kjVar != null) {
            kjVar.Ry();
        }
    }

    private boolean tU(Bundle bundle) {
        if (com.bytedance.sdk.openadsdk.multipro.tU.zJ()) {
            Intent intent = getIntent();
            if (intent != null) {
                String stringExtra = intent.getStringExtra(TTAdConstant.MULTI_PROCESS_MATERIALMETA);
                if (stringExtra != null) {
                    try {
                        this.eJ = com.bytedance.sdk.openadsdk.core.tU.Ry(new JSONObject(stringExtra));
                    } catch (Exception e10) {
                        AC.Ry("TTAppOpenAdActivity", "open_ad", "initData MultiGlobalInfo throws ", e10);
                    }
                }
                this.f10770ri = intent.getStringExtra(TTAdConstant.MULTI_PROCESS_META_MD5);
            }
        } else {
            this.eJ = com.bytedance.sdk.openadsdk.core.qv.Ry().tU();
            this.pIU = com.bytedance.sdk.openadsdk.core.qv.Ry().QlQ();
            com.bytedance.sdk.openadsdk.core.qv.Ry().KN();
        }
        Ry(getIntent());
        Ry(bundle);
        vv vvVar = this.eJ;
        if (vvVar == null) {
            finish();
            return false;
        }
        this.gM = vvVar.MSB();
        this.eJ.Ry(this.KN);
        this.vv = this.eJ.UMT();
        com.bytedance.sdk.openadsdk.utils.tU.Ry(this.eJ);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public JSONObject Ry(JSONObject jSONObject) {
        if (pjf() == 0) {
            return this.iy.Ry(jSONObject);
        }
        return null;
    }

    private void Ry(final String str) {
        qi.zJ(new com.bytedance.sdk.component.jC.jC("AppOpenAd_executeMultiProcessCallback") { // from class: com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity.6
            @Override // java.lang.Runnable
            public void run() {
                try {
                    TTAppOpenAdActivity.this.LbE().executeAppOpenAdCallback(TTAppOpenAdActivity.this.f10770ri, str);
                } catch (Throwable th2) {
                    AC.Ry("TTAppOpenAdActivity", "open_ad", "executeAppOpenAdCallback execute throw Exception : ", th2);
                }
            }
        }, 5);
    }

    protected void Ry(Intent intent) {
        if (intent != null) {
            this.Gn = intent.getIntExtra("ad_source", 0);
            this.KN = intent.getLongExtra("start_show_time", 0L);
        }
    }

    protected void Ry(Bundle bundle) {
        if (bundle != null) {
            if (this.pIU == null) {
                this.pIU = jC;
                jC = null;
            }
            try {
                String string = bundle.getString("material_meta");
                this.f10770ri = bundle.getString(TTAdConstant.MULTI_PROCESS_META_MD5);
                this.Gn = bundle.getInt("ad_source", 0);
                this.KN = bundle.getLong("start_show_time", 0L);
                this.eJ = com.bytedance.sdk.openadsdk.core.tU.Ry(new JSONObject(string));
            } catch (Throwable th2) {
                AC.Ry("TTAppOpenAdActivity", th2.getMessage());
            }
        }
    }

    @Override // com.bytedance.sdk.component.utils.qv.Ry
    public void Ry(Message message) {
        com.bytedance.sdk.openadsdk.component.zJ zJVar;
        if (message.what == 100) {
            if (this.ACI && (zJVar = this.iy) != null && zJVar.ISU() != null) {
                this.iy.ISU().Ry(1);
            }
            ri();
            finish();
        }
    }
}
