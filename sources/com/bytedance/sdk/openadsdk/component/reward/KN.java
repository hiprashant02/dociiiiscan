package com.bytedance.sdk.openadsdk.component.reward;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.RemoteException;
import android.os.SystemClock;
import com.bytedance.sdk.component.utils.tU;
import com.bytedance.sdk.openadsdk.IListenerManager;
import com.bytedance.sdk.openadsdk.activity.TTAdActivity;
import com.bytedance.sdk.openadsdk.activity.TTFullScreenExpressVideoActivity;
import com.bytedance.sdk.openadsdk.activity.TTFullScreenVideoActivity;
import com.bytedance.sdk.openadsdk.activity.TTInterstitialActivity;
import com.bytedance.sdk.openadsdk.activity.TTInterstitialExpressActivity;
import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAd;
import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAdInteractionCallback;
import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAdInteractionListener;
import com.bytedance.sdk.openadsdk.core.FtF;
import com.bytedance.sdk.openadsdk.core.model.vv;
import com.bytedance.sdk.openadsdk.core.qv;
import com.bytedance.sdk.openadsdk.core.settings.pjf;
import com.bytedance.sdk.openadsdk.oem.IPMiBroadcastReceiver;
import com.bytedance.sdk.openadsdk.utils.bi;
import com.bytedance.sdk.openadsdk.utils.pIU;
import com.bytedance.sdk.openadsdk.utils.qi;
import i4.a;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
/* loaded from: classes.dex */
class KN extends PAGInterstitialAd {
    private boolean QM;
    private final Context Ry;
    private boolean jC;
    private final com.bytedance.sdk.openadsdk.core.model.Ry tU;
    private com.bytedance.sdk.openadsdk.Ry.zJ.tU zJ;
    private final AtomicBoolean QlQ = new AtomicBoolean(false);
    private boolean KN = false;
    private boolean LbE = false;
    private final String ISU = pIU.Ry();

    /* JADX INFO: Access modifiers changed from: package-private */
    public KN(Context context, com.bytedance.sdk.openadsdk.core.model.Ry ry) {
        this.Ry = context;
        this.tU = ry;
    }

    @Override // com.bytedance.sdk.openadsdk.api.PangleAd
    public Object getExtraInfo(String str) {
        com.bytedance.sdk.openadsdk.core.model.Ry ry = this.tU;
        if (ry != null && ry.KN() != null && this.tU.KN().Cps() != null) {
            try {
                return this.tU.KN().Cps().get(str);
            } catch (Throwable th2) {
                com.bytedance.sdk.component.utils.AC.Ry("TTFullScreenVideoAdImpl", th2.getMessage());
                return null;
            }
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.api.PangleAd
    public Map<String, Object> getMediaExtraInfo() {
        com.bytedance.sdk.openadsdk.core.model.Ry ry = this.tU;
        if (ry != null && ry.KN() != null) {
            return this.tU.KN().Cps();
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGClientBidding
    public void loss(Double d10, String str, String str2) {
        if (!this.QM) {
            bi.Ry(this.tU.KN(), d10, str, str2);
            this.QM = true;
        }
    }

    @Override // com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAd
    public void setAdInteractionCallback(PAGInterstitialAdInteractionCallback pAGInterstitialAdInteractionCallback) {
        this.zJ = new com.bytedance.sdk.openadsdk.component.zJ.Ry(pAGInterstitialAdInteractionCallback);
        Ry(1);
    }

    @Override // com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAd
    public void setAdInteractionListener(PAGInterstitialAdInteractionListener pAGInterstitialAdInteractionListener) {
        this.zJ = new com.bytedance.sdk.openadsdk.component.zJ.Ry(pAGInterstitialAdInteractionListener);
        Ry(1);
    }

    @Override // com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAd
    public void show(Activity activity) {
        Context context;
        Intent intent;
        Intent intent2;
        if (activity != null && activity.isFinishing()) {
            com.bytedance.sdk.component.utils.AC.Ry("TTFullScreenVideoAdImpl", "showFullScreenVideoAd error1: activity is finishing");
            activity = null;
        }
        com.bytedance.sdk.openadsdk.core.model.Ry ry = this.tU;
        if (ry != null && ry.QlQ()) {
            boolean ISU = this.tU.ISU();
            final vv KN = this.tU.KN();
            if (a.a()) {
                List<vv> LbE = this.tU.LbE();
                if (LbE != null) {
                    for (vv vvVar : LbE) {
                        IPMiBroadcastReceiver.Ry(this.Ry, vvVar);
                    }
                }
                if (this.QlQ.get()) {
                    return;
                }
                this.QlQ.set(true);
                if (KN != null && (KN.Jl() != null || KN.fEc() != null)) {
                    if (activity == null) {
                        context = this.Ry;
                    } else {
                        context = activity;
                    }
                    if (context == null) {
                        context = FtF.Ry();
                    }
                    if (pjf.vIB().YUj() && jC.Ry(this.tU)) {
                        intent = new Intent(context, TTAdActivity.class);
                    } else {
                        if (ISU) {
                            intent2 = new Intent(context, TTFullScreenExpressVideoActivity.class);
                        } else if (Ry(KN)) {
                            if (com.bytedance.sdk.openadsdk.component.reward.tU.QM.Ry(KN)) {
                                intent = new Intent(context, TTInterstitialExpressActivity.class);
                            } else {
                                intent2 = new Intent(context, TTFullScreenExpressVideoActivity.class);
                            }
                        } else if (com.bytedance.sdk.openadsdk.component.reward.tU.QM.Ry(KN)) {
                            intent = new Intent(context, TTInterstitialActivity.class);
                        } else {
                            intent = new Intent(context, TTFullScreenVideoActivity.class);
                        }
                        intent = intent2;
                    }
                    intent.putExtra("start_show_time", SystemClock.elapsedRealtime());
                    com.bytedance.sdk.openadsdk.component.reward.Ry.tU.Ry(intent, activity, this.LbE, this.tU, this.ISU);
                    intent.putExtra("is_verity_playable", this.KN);
                    if (!com.bytedance.sdk.openadsdk.multipro.tU.zJ()) {
                        qv.Ry().Ry(this.zJ);
                        this.zJ = null;
                    }
                    com.bytedance.sdk.component.utils.tU.Ry(context, intent, new tU.InterfaceC0213tU() { // from class: com.bytedance.sdk.openadsdk.component.reward.KN.1
                        @Override // com.bytedance.sdk.component.utils.tU.InterfaceC0213tU
                        public void Ry() {
                            if (KN.this.KN) {
                                try {
                                    com.bytedance.sdk.openadsdk.fzd.zJ.Ry().Ry(KN.Jl().a());
                                } catch (Throwable unused) {
                                }
                            }
                        }

                        @Override // com.bytedance.sdk.component.utils.tU.InterfaceC0213tU
                        public void Ry(Throwable th2) {
                            com.bytedance.sdk.component.utils.AC.Ry("TTFullScreenVideoAdImpl", "show full screen video error: ", th2);
                            if (KN.this.KN) {
                                try {
                                    com.bytedance.sdk.openadsdk.fzd.zJ.Ry().Ry(KN.Jl().a(), -1, th2 != null ? th2.getMessage() : "playable tool error open");
                                } catch (Throwable unused) {
                                }
                            }
                            com.bytedance.sdk.openadsdk.LbE.zJ.Ry(KN, "fullscreen_interstitial_ad", "activity_start_fail");
                        }
                    }, true);
                    if (!ISU) {
                        Ry.Ry(this.tU.KN(), this.LbE, false);
                        return;
                    }
                    return;
                }
                com.bytedance.sdk.openadsdk.LbE.zJ.Ry(KN, "fullscreen_interstitial_ad", "materialMeta error ");
                return;
            }
            com.bytedance.sdk.openadsdk.LbE.zJ.Ry(KN, "fullscreen_interstitial_ad", "showFullScreenVideoAd error2: not main looper");
            com.bytedance.sdk.component.utils.AC.Ry("TTFullScreenVideoAdImpl", "showFullScreenVideoAd error2: not main looper");
            throw new IllegalStateException("Cannot be called in a child thread —— TTFullScreenVideoAd.showFullScreenVideoAd");
        }
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGClientBidding
    public void win(Double d10) {
        if (!this.jC) {
            bi.Ry(this.tU.KN(), d10);
            this.jC = true;
        }
    }

    public void Ry(boolean z10) {
        this.KN = z10;
    }

    public void Ry() {
        if (this.QlQ.get()) {
            return;
        }
        this.LbE = true;
    }

    private static boolean Ry(vv vvVar) {
        if (vvVar == null) {
            return false;
        }
        int ACI = vvVar.ACI();
        return (vvVar.qv() != 2 || ACI == 5 || ACI == 33 || ACI == 6 || ACI == 19 || ACI == 12) ? false : true;
    }

    private void Ry(final int i10) {
        if (com.bytedance.sdk.openadsdk.multipro.tU.zJ()) {
            qi.zJ(new com.bytedance.sdk.component.jC.jC("FullScreen_registerMultiProcessListener") { // from class: com.bytedance.sdk.openadsdk.component.reward.KN.2
                @Override // java.lang.Runnable
                public void run() {
                    com.bytedance.sdk.openadsdk.multipro.aidl.Ry Ry = com.bytedance.sdk.openadsdk.multipro.aidl.Ry.Ry();
                    if (i10 == 1 && KN.this.zJ != null) {
                        com.bytedance.sdk.openadsdk.multipro.aidl.tU.zJ zJVar = new com.bytedance.sdk.openadsdk.multipro.aidl.tU.zJ(KN.this.zJ);
                        IListenerManager asInterface = IListenerManager.Stub.asInterface(Ry.Ry(1));
                        if (asInterface != null) {
                            try {
                                asInterface.registerFullVideoListener(KN.this.ISU, zJVar);
                            } catch (RemoteException e10) {
                                com.bytedance.sdk.component.utils.AC.Ry("TTFullScreenVideoAdImpl", e10.getMessage());
                            }
                        }
                    }
                }
            }, 5);
        }
    }
}
