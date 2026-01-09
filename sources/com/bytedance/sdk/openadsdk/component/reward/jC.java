package com.bytedance.sdk.openadsdk.component.reward;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.RemoteException;
import android.os.SystemClock;
import android.text.TextUtils;
import c4.b;
import com.bytedance.sdk.component.utils.tU;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.IListenerManager;
import com.bytedance.sdk.openadsdk.activity.TTAdActivity;
import com.bytedance.sdk.openadsdk.activity.TTRewardExpressVideoActivity;
import com.bytedance.sdk.openadsdk.activity.TTRewardVideoActivity;
import com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAd;
import com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAdInteractionCallback;
import com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAdInteractionListener;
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
import org.json.JSONArray;
/* loaded from: classes.dex */
class jC extends PAGRewardedAd {
    private com.bytedance.sdk.openadsdk.Ry.QlQ.Ry LbE;
    private boolean QM;
    private boolean QlQ;
    private final Context Ry;
    private boolean jC;
    private final com.bytedance.sdk.openadsdk.core.model.Ry tU;
    private final AdSlot zJ;
    private final AtomicBoolean KN = new AtomicBoolean(false);
    private final String ISU = pIU.Ry();

    /* JADX INFO: Access modifiers changed from: package-private */
    public jC(Context context, com.bytedance.sdk.openadsdk.core.model.Ry ry, AdSlot adSlot) {
        this.Ry = context;
        this.tU = ry;
        this.zJ = adSlot;
    }

    @Override // com.bytedance.sdk.openadsdk.api.PangleAd
    public Object getExtraInfo(String str) {
        com.bytedance.sdk.openadsdk.core.model.Ry ry = this.tU;
        if (ry != null && ry.KN() != null && this.tU.KN().Cps() != null) {
            try {
                return this.tU.KN().Cps().get(str);
            } catch (Throwable th2) {
                com.bytedance.sdk.component.utils.AC.Ry("TTRewardVideoAdImpl", th2.getMessage());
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

    @Override // com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAd
    public void setAdInteractionCallback(PAGRewardedAdInteractionCallback pAGRewardedAdInteractionCallback) {
        this.LbE = new QM(pAGRewardedAdInteractionCallback);
        Ry(0);
    }

    @Override // com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAd
    public void setAdInteractionListener(PAGRewardedAdInteractionListener pAGRewardedAdInteractionListener) {
        this.LbE = new QM(pAGRewardedAdInteractionListener);
        Ry(0);
    }

    @Override // com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAd
    public void show(Activity activity) {
        Context context;
        Intent intent;
        Intent intent2;
        if (activity != null && activity.isFinishing()) {
            com.bytedance.sdk.component.utils.AC.Ry("TTRewardVideoAdImpl", "showRewardVideoAd error1: activity is finishing");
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
                if (!this.KN.compareAndSet(false, true)) {
                    return;
                }
                if (KN != null && KN.Jl() != null) {
                    if (activity == null) {
                        context = this.Ry;
                    } else {
                        context = activity;
                    }
                    if (context == null) {
                        context = FtF.Ry();
                    }
                    if (pjf.vIB().YUj() && Ry(this.tU)) {
                        intent = new Intent(context, TTAdActivity.class);
                    } else {
                        if (ISU) {
                            intent2 = new Intent(context, TTRewardExpressVideoActivity.class);
                        } else if (Ry(KN)) {
                            intent2 = new Intent(context, TTRewardExpressVideoActivity.class);
                        } else {
                            intent = new Intent(context, TTRewardVideoActivity.class);
                        }
                        intent = intent2;
                    }
                    com.bytedance.sdk.openadsdk.component.reward.Ry.tU.Ry(intent, activity, this.QlQ, this.tU, this.ISU);
                    intent.putExtra("media_extra", this.zJ.getMediaExtra());
                    intent.putExtra("user_id", this.zJ.getUserID());
                    intent.putExtra("start_show_time", SystemClock.elapsedRealtime());
                    if (!com.bytedance.sdk.openadsdk.multipro.tU.zJ()) {
                        qv.Ry().Ry(this.LbE);
                        this.LbE = null;
                    }
                    com.bytedance.sdk.component.utils.tU.Ry(context, intent, new tU.InterfaceC0213tU() { // from class: com.bytedance.sdk.openadsdk.component.reward.jC.1
                        @Override // com.bytedance.sdk.component.utils.tU.InterfaceC0213tU
                        public void Ry() {
                        }

                        @Override // com.bytedance.sdk.component.utils.tU.InterfaceC0213tU
                        public void Ry(Throwable th2) {
                            com.bytedance.sdk.component.utils.AC.Ry("TTRewardVideoAdImpl", "show reward video error: ", th2);
                            com.bytedance.sdk.openadsdk.LbE.zJ.Ry(KN, "fullscreen_interstitial_ad", "activity_start_fail");
                        }
                    }, true);
                    if (!ISU) {
                        Ry.Ry(this.tU.KN(), this.QlQ, true);
                        return;
                    }
                    return;
                }
                com.bytedance.sdk.openadsdk.LbE.zJ.Ry(KN, "fullscreen_interstitial_ad", "materialMeta error ");
                return;
            }
            com.bytedance.sdk.openadsdk.LbE.zJ.Ry(KN, "fullscreen_interstitial_ad", "showFullScreenVideoAd error2: not main looper");
            com.bytedance.sdk.component.utils.AC.Ry("TTRewardVideoAdImpl", "showRewardVideoAd error2: not main looper");
            throw new IllegalStateException("Cannot be called in a child thread —— TTRewardVideoAd.showRewardVideoAd");
        }
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGClientBidding
    public void win(Double d10) {
        if (!this.jC) {
            bi.Ry(this.tU.KN(), d10);
            this.jC = true;
        }
    }

    public void Ry() {
        if (this.KN.get()) {
            return;
        }
        this.QlQ = true;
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
            qi.zJ(new com.bytedance.sdk.component.jC.jC("Reward_registerMultiProcessListener") { // from class: com.bytedance.sdk.openadsdk.component.reward.jC.2
                @Override // java.lang.Runnable
                public void run() {
                    com.bytedance.sdk.openadsdk.multipro.aidl.Ry Ry = com.bytedance.sdk.openadsdk.multipro.aidl.Ry.Ry();
                    if (i10 == 0 && jC.this.LbE != null) {
                        com.bytedance.sdk.openadsdk.multipro.aidl.tU.LbE lbE = new com.bytedance.sdk.openadsdk.multipro.aidl.tU.LbE(jC.this.LbE);
                        IListenerManager asInterface = IListenerManager.Stub.asInterface(Ry.Ry(0));
                        if (asInterface != null) {
                            try {
                                asInterface.registerRewardVideoListener(jC.this.ISU, lbE);
                            } catch (RemoteException e10) {
                                com.bytedance.sdk.component.utils.AC.Ry("TTRewardVideoAdImpl", e10.getMessage());
                            }
                        }
                    }
                }
            }, 5);
        }
    }

    public static boolean Ry(com.bytedance.sdk.openadsdk.core.model.Ry ry) {
        vv KN;
        b Jl;
        String a10;
        if (ry == null || (KN = ry.KN()) == null || com.bytedance.sdk.openadsdk.core.model.FtF.zJ(KN)) {
            return false;
        }
        String Ry = com.bytedance.sdk.openadsdk.ri.Ry.Ry("rviv_new_arch_not_support_style", (String) null);
        if (TextUtils.isEmpty(Ry)) {
            return true;
        }
        try {
            JSONArray jSONArray = new JSONArray(Ry);
            for (int i10 = 0; i10 < jSONArray.length(); i10++) {
                int i11 = jSONArray.getInt(i10);
                if (i11 != 0) {
                    if (KN.ACI() == i11) {
                        return false;
                    }
                    if (i11 == 8 && (Jl = KN.Jl()) != null && (a10 = Jl.a()) != null && Uri.parse(a10).getQueryParameterNames().contains("show_landingpage")) {
                        return false;
                    }
                }
            }
            return true;
        } catch (Exception unused) {
            return true;
        }
    }
}
