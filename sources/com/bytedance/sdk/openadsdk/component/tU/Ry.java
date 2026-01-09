package com.bytedance.sdk.openadsdk.component.tU;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.CacheDirFactory;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAdLoadListener;
import com.bytedance.sdk.openadsdk.common.KN;
import com.bytedance.sdk.openadsdk.core.FtF;
import com.bytedance.sdk.openadsdk.core.jC;
import com.bytedance.sdk.openadsdk.core.model.eJ;
import com.bytedance.sdk.openadsdk.core.model.tU;
import com.bytedance.sdk.openadsdk.core.vv;
import com.bytedance.sdk.openadsdk.fzd.zJ;
import com.bytedance.sdk.openadsdk.oem.IPMiBroadcastReceiver;
import com.bytedance.sdk.openadsdk.utils.MSB;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
/* loaded from: classes.dex */
public class Ry {
    private static volatile Ry Ry;
    private final vv tU = FtF.zJ();

    private Ry() {
    }

    public static Ry Ry() {
        if (Ry == null) {
            synchronized (Ry.class) {
                if (Ry == null) {
                    Ry = new Ry();
                }
            }
        }
        return Ry;
    }

    public void Ry(final Context context, final AdSlot adSlot, final KN kn2) {
        final MSB tU = MSB.tU();
        this.tU.Ry(adSlot, new eJ(), 5, new vv.Ry() { // from class: com.bytedance.sdk.openadsdk.component.tU.Ry.1
            @Override // com.bytedance.sdk.openadsdk.core.vv.Ry
            public void Ry(int i10, String str) {
                kn2.onError(i10, str);
            }

            @Override // com.bytedance.sdk.openadsdk.core.vv.Ry
            public void Ry(com.bytedance.sdk.openadsdk.core.model.Ry ry, tU tUVar) {
                boolean z10;
                if (ry.LbE() != null && !ry.LbE().isEmpty()) {
                    List<com.bytedance.sdk.openadsdk.core.model.vv> LbE = ry.LbE();
                    ArrayList arrayList = new ArrayList(LbE.size());
                    Iterator<com.bytedance.sdk.openadsdk.core.model.vv> it2 = LbE.iterator();
                    while (true) {
                        z10 = true;
                        if (!it2.hasNext()) {
                            break;
                        }
                        com.bytedance.sdk.openadsdk.core.model.vv next = it2.next();
                        if (com.bytedance.sdk.openadsdk.core.model.vv.QlQ(next) || (next != null && next.muP())) {
                            PAGNativeAd Ry2 = Ry(context, next, adSlot);
                            if (kn2 instanceof PAGNativeAdLoadListener) {
                                arrayList.add(Ry2);
                            }
                        }
                        if (com.bytedance.sdk.openadsdk.core.model.vv.QlQ(next) && next.Jl() != null && next.Jl().B() != null) {
                            if (FtF.LbE().QlQ(String.valueOf(next.UMT())) && FtF.LbE().FBi()) {
                                if (next.Jl() != null) {
                                    next.Jl().i(1);
                                }
                                if (next.tI() != null) {
                                    next.tI().i(1);
                                }
                                com.bytedance.sdk.openadsdk.core.yN.Ry.tU Ry3 = com.bytedance.sdk.openadsdk.core.model.vv.Ry(CacheDirFactory.getICacheDir(next.XJ()).zJ(), next);
                                Ry3.Ry("material_meta", next);
                                Ry3.Ry("ad_slot", adSlot);
                                com.bytedance.sdk.openadsdk.core.yN.QlQ.Ry.Ry(Ry3, null);
                            }
                            IPMiBroadcastReceiver.Ry(context, next);
                        }
                    }
                    if (!(kn2 instanceof PAGNativeAdLoadListener) || arrayList.isEmpty()) {
                        z10 = false;
                    }
                    if (z10) {
                        AdSlot adSlot2 = adSlot;
                        if (adSlot2 != null && !TextUtils.isEmpty(adSlot2.getBidAdm())) {
                            zJ.Ry(LbE.get(0), tU.LbE());
                        }
                        KN kn3 = kn2;
                        if (kn3 instanceof PAGNativeAdLoadListener) {
                            ((PAGNativeAdLoadListener) kn3).onAdLoaded(arrayList.get(0));
                        }
                        if (tUVar.QlQ() == null || tUVar.QlQ().isEmpty()) {
                            return;
                        }
                        tU.Ry(tUVar);
                        return;
                    }
                    kn2.onError(-4, jC.Ry(-4));
                    tUVar.Ry(-4);
                    tU.Ry(tUVar);
                    return;
                }
                kn2.onError(-3, jC.Ry(-3));
                tUVar.Ry(-3);
                tU.Ry(tUVar);
            }

            private PAGNativeAd Ry(Context context2, com.bytedance.sdk.openadsdk.core.model.vv vvVar, AdSlot adSlot2) {
                if (vvVar.qv() != 2) {
                    return new com.bytedance.sdk.openadsdk.Ry.tU.tU(context2, vvVar, 5, adSlot2);
                }
                if (vvVar.Jl() != null) {
                    return new com.bytedance.sdk.openadsdk.Ry.tU.Ry.tU(context2, vvVar, adSlot2);
                }
                return new com.bytedance.sdk.openadsdk.Ry.tU.Ry.zJ(context2, vvVar, adSlot2);
            }
        });
    }
}
