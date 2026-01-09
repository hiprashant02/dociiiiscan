package com.bytedance.sdk.openadsdk.core.jC;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.CacheDirFactory;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAd;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdLoadListener;
import com.bytedance.sdk.openadsdk.core.vv;
import com.bytedance.sdk.openadsdk.utils.MSB;
import com.bytedance.sdk.openadsdk.utils.qi;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class ISU {
    private List<com.bytedance.sdk.openadsdk.core.model.vv> ISU;
    private List<com.bytedance.sdk.openadsdk.core.model.vv> KN;
    private PAGBannerAdLoadListener LbE;
    private AdSlot Ry;
    private Ry jC;
    private final Context zJ;
    private final AtomicBoolean QlQ = new AtomicBoolean(false);
    private int QM = 5;
    private final MSB BOt = MSB.zJ();
    private final com.bytedance.sdk.openadsdk.core.vv tU = com.bytedance.sdk.openadsdk.core.FtF.zJ();

    /* loaded from: classes.dex */
    public interface Ry {
    }

    private ISU(Context context) {
        if (context != null) {
            this.zJ = context.getApplicationContext();
        } else {
            this.zJ = com.bytedance.sdk.openadsdk.core.FtF.Ry();
        }
    }

    public static ISU Ry(Context context) {
        return new ISU(context);
    }

    public void Ry(AdSlot adSlot, int i10, com.bytedance.sdk.openadsdk.common.KN kn2, int i11) {
        Ry(adSlot, i10, kn2, null, i11);
    }

    public void Ry(AdSlot adSlot, int i10, com.bytedance.sdk.openadsdk.common.KN kn2, Ry ry, int i11) {
        this.BOt.QlQ();
        if (this.QlQ.get()) {
            com.bytedance.sdk.component.utils.AC.Ry("ExpressAdLoadManager", "express ad is loading...");
            return;
        }
        this.QM = i10;
        this.QlQ.set(true);
        this.Ry = adSlot;
        if (kn2 instanceof PAGBannerAdLoadListener) {
            this.LbE = (PAGBannerAdLoadListener) kn2;
        }
        this.jC = ry;
        Ry(adSlot, kn2);
    }

    private void Ry(final AdSlot adSlot, com.bytedance.sdk.openadsdk.common.KN kn2) {
        if (adSlot == null) {
            return;
        }
        com.bytedance.sdk.openadsdk.core.model.eJ eJVar = new com.bytedance.sdk.openadsdk.core.model.eJ();
        eJVar.jC = 2;
        this.tU.Ry(adSlot, eJVar, this.QM, new vv.Ry() { // from class: com.bytedance.sdk.openadsdk.core.jC.ISU.1
            @Override // com.bytedance.sdk.openadsdk.core.vv.Ry
            public void Ry(int i10, String str) {
                ISU.this.Ry(i10, str);
            }

            @Override // com.bytedance.sdk.openadsdk.core.vv.Ry
            public void Ry(final com.bytedance.sdk.openadsdk.core.model.Ry ry, com.bytedance.sdk.openadsdk.core.model.tU tUVar) {
                if (ry.LbE() == null || ry.LbE().isEmpty()) {
                    ISU.this.Ry(-3, com.bytedance.sdk.openadsdk.core.jC.Ry(-3));
                    tUVar.Ry(-3);
                    com.bytedance.sdk.openadsdk.core.model.tU.Ry(tUVar);
                    return;
                }
                ISU.this.KN = ry.LbE();
                ISU.this.ISU = ry.LbE();
                ISU.this.Ry(adSlot);
                if (com.bytedance.sdk.component.utils.AC.LbE()) {
                    Log.e("ExpressAdLoadManager", "onAdLoad: net work response duration = " + ISU.this.BOt.LbE() + "run in  " + Thread.currentThread().getName());
                }
                if (ISU.this.QlQ.getAndSet(false)) {
                    qi.Ry(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.jC.ISU.1.1
                        @Override // java.lang.Runnable
                        public void run() {
                            long elapsedRealtime = SystemClock.elapsedRealtime();
                            if (ISU.this.ISU != null && ISU.this.ISU.size() > 0) {
                                ISU isu = ISU.this;
                                isu.Ry(ry, isu.BOt, elapsedRealtime);
                                if (ISU.this.jC != null) {
                                    Ry unused = ISU.this.jC;
                                    List unused2 = ISU.this.ISU;
                                }
                            } else if (ISU.this.jC != null) {
                                Ry unused3 = ISU.this.jC;
                            }
                            ISU.this.Ry();
                        }
                    });
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Ry(AdSlot adSlot) {
        List<com.bytedance.sdk.openadsdk.core.model.vv> list = this.KN;
        if (list == null) {
            return;
        }
        for (com.bytedance.sdk.openadsdk.core.model.vv vvVar : list) {
            if (com.bytedance.sdk.openadsdk.core.model.vv.QlQ(vvVar) && vvVar.Jl() != null && vvVar.Jl().B() != null) {
                if (com.bytedance.sdk.openadsdk.core.FtF.LbE().QlQ(String.valueOf(vvVar.UMT())) && com.bytedance.sdk.openadsdk.core.FtF.LbE().FBi()) {
                    com.bytedance.sdk.openadsdk.core.yN.Ry.tU Ry2 = com.bytedance.sdk.openadsdk.core.model.vv.Ry(CacheDirFactory.getICacheDir(vvVar.XJ()).zJ(), vvVar);
                    Ry2.Ry("material_meta", vvVar);
                    Ry2.Ry("ad_slot", adSlot);
                    com.bytedance.sdk.openadsdk.core.yN.QlQ.Ry.Ry(Ry2, null);
                }
            }
        }
    }

    private PAGBannerAd Ry(MSB msb) {
        Iterator<com.bytedance.sdk.openadsdk.core.model.vv> it2 = this.ISU.iterator();
        PAGBannerAd pAGBannerAd = null;
        while (it2.hasNext() && (pAGBannerAd = Ry(it2.next())) == null) {
        }
        return pAGBannerAd;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Ry(com.bytedance.sdk.openadsdk.core.model.Ry ry, MSB msb, long j10) {
        if (this.LbE != null) {
            PAGBannerAd Ry2 = Ry(msb);
            if (Ry2 != null) {
                long elapsedRealtime = SystemClock.elapsedRealtime();
                long LbE = this.BOt.LbE();
                if (!TextUtils.isEmpty(this.Ry.getBidAdm())) {
                    com.bytedance.sdk.openadsdk.fzd.zJ.Ry(this.ISU.get(0), LbE);
                }
                this.LbE.onAdLoaded(Ry2);
                Ry(ry, LbE, j10, elapsedRealtime);
                return;
            }
            this.LbE.onError(103, com.bytedance.sdk.openadsdk.core.jC.Ry(103));
            Ry(103);
        }
    }

    private void Ry(com.bytedance.sdk.openadsdk.core.model.Ry ry, final long j10, final long j11, final long j12) {
        com.bytedance.sdk.openadsdk.core.model.vv vvVar;
        try {
            if (com.bytedance.sdk.openadsdk.core.FtF.LbE().qH()) {
                if (com.bytedance.sdk.openadsdk.ri.Ry.LbE()) {
                    try {
                        if (this.QM != 1 || ry == null || ry.LbE() == null || ry.LbE().isEmpty() || ry.Ry() == null || (vvVar = ry.LbE().get(0)) == null) {
                            return;
                        }
                        final JSONObject Ry2 = ry.Ry();
                        com.bytedance.sdk.openadsdk.LbE.zJ.Ry(System.currentTimeMillis(), vvVar, Ry2.optString("tag", ""), "load_ad_time", new com.bytedance.sdk.openadsdk.fzd.zJ.Ry() { // from class: com.bytedance.sdk.openadsdk.core.jC.ISU.2
                            @Override // com.bytedance.sdk.openadsdk.fzd.zJ.Ry
                            public JSONObject Ry() {
                                JSONObject jSONObject = new JSONObject();
                                try {
                                    long optLong = Ry2.optLong("callback_start", 0L);
                                    long j13 = j11;
                                    long j14 = j13 - optLong;
                                    long j15 = j12 - j13;
                                    long optLong2 = Ry2.optLong(IronSourceConstants.EVENTS_DURATION, 0L);
                                    JSONObject optJSONObject = Ry2.optJSONObject("extra_data");
                                    if (optJSONObject == null) {
                                        optJSONObject = new JSONObject();
                                    }
                                    optJSONObject.put("thread_dispatch_duration", j14);
                                    optJSONObject.put("build_banner_ad_duration", j15);
                                    optJSONObject.put("ad_load_duration_full", j10);
                                    jSONObject.put(IronSourceConstants.EVENTS_DURATION, optLong2);
                                    jSONObject.put("ad_extra_data", optJSONObject.toString());
                                    if (com.bytedance.sdk.component.utils.AC.LbE()) {
                                        com.bytedance.sdk.component.utils.AC.Ry("ExpressAdLoadManager", "reportAdLoadTime: result = ".concat(String.valueOf(jSONObject)));
                                    }
                                } catch (Throwable unused) {
                                }
                                return jSONObject;
                            }
                        });
                    } catch (Throwable unused) {
                    }
                }
            }
        } catch (Throwable unused2) {
        }
    }

    private void Ry(int i10) {
        List<com.bytedance.sdk.openadsdk.core.model.vv> list = this.KN;
        com.bytedance.sdk.openadsdk.fzd.zJ.Ry().Ry(com.bytedance.sdk.openadsdk.fzd.Ry.LbE.tU().Ry(this.QM).zJ(this.Ry.getCodeId()).QlQ((list == null || list.size() <= 0) ? "" : this.KN.get(0).Vr()).tU(i10).KN(com.bytedance.sdk.openadsdk.core.jC.Ry(i10)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Ry(int i10, String str) {
        if (this.QlQ.getAndSet(false)) {
            PAGBannerAdLoadListener pAGBannerAdLoadListener = this.LbE;
            if (pAGBannerAdLoadListener != null) {
                pAGBannerAdLoadListener.onError(i10, str);
            }
            Ry();
        }
    }

    private PAGBannerAd Ry(com.bytedance.sdk.openadsdk.core.model.vv vvVar) {
        if (this.QM == 1) {
            if (vvVar.Jl() != null) {
                return new com.bytedance.sdk.openadsdk.core.zJ.KN(this.zJ, vvVar, this.Ry);
            }
            return new com.bytedance.sdk.openadsdk.core.zJ.LbE(this.zJ, vvVar, this.Ry);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Ry() {
        List<com.bytedance.sdk.openadsdk.core.model.vv> list = this.KN;
        if (list != null) {
            list.clear();
        }
        List<com.bytedance.sdk.openadsdk.core.model.vv> list2 = this.ISU;
        if (list2 != null) {
            list2.clear();
        }
    }
}
