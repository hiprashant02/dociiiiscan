package com.bytedance.sdk.openadsdk.component;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Looper;
import android.os.RemoteException;
import android.os.SystemClock;
import com.bytedance.sdk.component.jC.jC;
import com.bytedance.sdk.component.utils.AC;
import com.bytedance.sdk.component.utils.tU;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.IListenerManager;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity;
import com.bytedance.sdk.openadsdk.api.open.PAGAppOpenAd;
import com.bytedance.sdk.openadsdk.api.open.PAGAppOpenAdInteractionCallback;
import com.bytedance.sdk.openadsdk.api.open.PAGAppOpenAdInteractionListener;
import com.bytedance.sdk.openadsdk.core.FtF;
import com.bytedance.sdk.openadsdk.core.fzd;
import com.bytedance.sdk.openadsdk.core.model.vv;
import com.bytedance.sdk.openadsdk.core.qv;
import com.bytedance.sdk.openadsdk.core.settings.pjf;
import com.bytedance.sdk.openadsdk.oem.IPMiBroadcastReceiver;
import com.bytedance.sdk.openadsdk.utils.bi;
import com.bytedance.sdk.openadsdk.utils.pIU;
import com.bytedance.sdk.openadsdk.utils.qi;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
/* loaded from: classes.dex */
public class LbE extends PAGAppOpenAd {
    private final boolean ISU;
    private com.bytedance.sdk.openadsdk.Ry.LbE.tU LbE;
    private boolean QM;
    private final Context Ry;
    private boolean jC;
    private final vv tU;
    private final AdSlot zJ;
    private final AtomicBoolean QlQ = new AtomicBoolean(false);
    private final String KN = pIU.Ry();

    public LbE(Context context, vv vvVar, boolean z10, AdSlot adSlot) {
        this.Ry = context;
        this.tU = vvVar;
        this.ISU = z10;
        this.zJ = adSlot;
    }

    @Override // com.bytedance.sdk.openadsdk.api.PangleAd
    public Object getExtraInfo(String str) {
        vv vvVar = this.tU;
        if (vvVar != null && vvVar.Cps() != null) {
            try {
                return this.tU.Cps().get(str);
            } catch (Throwable th2) {
                AC.Ry("TTAppOpenAdImpl", th2.getMessage());
                return null;
            }
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.api.PangleAd
    public Map<String, Object> getMediaExtraInfo() {
        vv vvVar = this.tU;
        if (vvVar != null) {
            return vvVar.Cps();
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGClientBidding
    public void loss(Double d10, String str, String str2) {
        if (!this.QM) {
            bi.Ry(this.tU, d10, str, str2);
            this.QM = true;
        }
    }

    @Override // com.bytedance.sdk.openadsdk.api.open.PAGAppOpenAd
    public void setAdInteractionCallback(PAGAppOpenAdInteractionCallback pAGAppOpenAdInteractionCallback) {
        this.LbE = new QlQ(pAGAppOpenAdInteractionCallback);
        Ry();
    }

    @Override // com.bytedance.sdk.openadsdk.api.open.PAGAppOpenAd
    public void setAdInteractionListener(PAGAppOpenAdInteractionListener pAGAppOpenAdInteractionListener) {
        this.LbE = new QlQ(pAGAppOpenAdInteractionListener);
        Ry();
    }

    @Override // com.bytedance.sdk.openadsdk.api.open.PAGAppOpenAd
    public void show(Activity activity) {
        Context context;
        int i10;
        if (activity != null && activity.isFinishing()) {
            activity = null;
        }
        int i11 = 1;
        if (this.QlQ.getAndSet(true)) {
            com.bytedance.sdk.openadsdk.Ry.LbE.tU tUVar = this.LbE;
            if (tUVar != null) {
                tUVar.tU();
            }
            com.bytedance.sdk.openadsdk.fzd.zJ.zJ("activity_start_repeat");
        } else if (Looper.getMainLooper() == Looper.myLooper()) {
            IPMiBroadcastReceiver.Ry(this.Ry, this.tU);
            if (activity != null) {
                context = activity;
            } else {
                context = this.Ry;
            }
            if (context == null) {
                context = FtF.Ry();
            }
            try {
                i10 = activity.getWindowManager().getDefaultDisplay().getRotation();
            } catch (Exception unused) {
                i10 = 0;
            }
            Intent intent = new Intent(context, TTAppOpenAdActivity.class);
            intent.putExtra("orientation_angle", i10);
            if (!this.ISU) {
                i11 = 2;
            }
            intent.putExtra("ad_source", i11);
            if (com.bytedance.sdk.openadsdk.multipro.tU.zJ()) {
                intent.putExtra(TTAdConstant.MULTI_PROCESS_MATERIALMETA, this.tU.Qd().toString());
                intent.putExtra(TTAdConstant.MULTI_PROCESS_META_MD5, this.KN);
            } else {
                qv.Ry().KN();
                qv.Ry().Ry(this.tU);
                qv.Ry().Ry(this.LbE);
                this.LbE = null;
            }
            intent.putExtra("start_show_time", SystemClock.elapsedRealtime());
            com.bytedance.sdk.component.utils.tU.Ry(context, intent, new tU.InterfaceC0213tU() { // from class: com.bytedance.sdk.openadsdk.component.LbE.2
                @Override // com.bytedance.sdk.component.utils.tU.InterfaceC0213tU
                public void Ry() {
                }

                @Override // com.bytedance.sdk.component.utils.tU.InterfaceC0213tU
                public void Ry(Throwable th2) {
                    com.bytedance.sdk.openadsdk.Ry.LbE.tU QlQ = qv.Ry().QlQ();
                    if (QlQ != null) {
                        QlQ.tU();
                    }
                    com.bytedance.sdk.openadsdk.fzd.zJ.zJ("activity_start_fail");
                }
            });
            fzd.tU().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.component.LbE.3
                @Override // java.lang.Runnable
                public void run() {
                    if (LbE.this.zJ != null) {
                        try {
                            if (pjf.vIB().Gn(LbE.this.zJ.getCodeId()) == 1 && !vv.KN(LbE.this.tU)) {
                                KN Ry = KN.Ry(LbE.this.Ry);
                                Ry.ISU(Integer.parseInt(LbE.this.zJ.getCodeId()));
                                Ry.Ry(LbE.this.zJ);
                            }
                        } catch (Throwable unused2) {
                        }
                    }
                }
            });
        } else {
            AC.Ry("TTAppOpenAdImpl", "showTTAppOpenAd error: not main looper");
            throw new IllegalStateException("Cannot be called in a child thread ---- TTAppOpenAdImpl.showAppOpenAd");
        }
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGClientBidding
    public void win(Double d10) {
        if (!this.jC) {
            bi.Ry(this.tU, d10);
            this.jC = true;
        }
    }

    private void Ry() {
        if (com.bytedance.sdk.openadsdk.multipro.tU.zJ()) {
            qi.zJ(new jC("AppOpenAd_registerMultiProcessListener") { // from class: com.bytedance.sdk.openadsdk.component.LbE.1
                @Override // java.lang.Runnable
                public void run() {
                    IListenerManager asInterface;
                    com.bytedance.sdk.openadsdk.multipro.aidl.Ry Ry = com.bytedance.sdk.openadsdk.multipro.aidl.Ry.Ry();
                    if (LbE.this.LbE != null && (asInterface = IListenerManager.Stub.asInterface(Ry.Ry(7))) != null) {
                        try {
                            asInterface.registerAppOpenAdListener(LbE.this.KN, new com.bytedance.sdk.openadsdk.multipro.aidl.tU.Ry(LbE.this.LbE));
                            LbE.this.LbE = null;
                        } catch (RemoteException e10) {
                            AC.Ry("TTAppOpenAdImpl", e10.getMessage());
                        }
                    }
                }
            }, 5);
        }
    }
}
