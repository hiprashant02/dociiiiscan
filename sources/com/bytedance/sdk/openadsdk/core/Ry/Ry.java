package com.bytedance.sdk.openadsdk.core.Ry;

import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.core.model.tU;
import com.bytedance.sdk.openadsdk.core.vv;
import com.bytedance.sdk.openadsdk.pjf.LbE;
import com.bytedance.sdk.openadsdk.pjf.zJ;
import com.bytedance.sdk.openadsdk.utils.qi;
import com.bytedance.sdk.openadsdk.utils.xD;
import com.vungle.ads.internal.e;
/* loaded from: classes.dex */
public class Ry implements vv.Ry {
    private final vv.Ry Ry;
    private final AdSlot tU;

    public Ry(vv.Ry ry, AdSlot adSlot) {
        this.Ry = ry;
        this.tU = adSlot;
    }

    @Override // com.bytedance.sdk.openadsdk.core.vv.Ry
    public void Ry(final int i10, final String str) {
        AdSlot adSlot;
        if (this.Ry != null) {
            if (!qi.QlQ() && ((adSlot = this.tU) == null || adSlot.getDurationSlotType() == 5 || com.bytedance.sdk.openadsdk.ri.Ry.Ry("start_activity_async", 0) != 1)) {
                qi.Ry(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.Ry.Ry.1
                    @Override // java.lang.Runnable
                    public void run() {
                        Ry.this.Ry.Ry(i10, str);
                    }
                });
            } else {
                this.Ry.Ry(i10, str);
            }
            AdSlot adSlot2 = this.tU;
            if (adSlot2 == null || adSlot2.isPreload()) {
                return;
            }
            zJ.zJ(new LbE() { // from class: com.bytedance.sdk.openadsdk.core.Ry.Ry.2
                @Override // com.bytedance.sdk.openadsdk.pjf.LbE
                public com.bytedance.sdk.openadsdk.pjf.tU.Ry generatorModel() {
                    com.bytedance.sdk.openadsdk.pjf.tU.Ry ry = new com.bytedance.sdk.openadsdk.pjf.tU.Ry();
                    ry.tU(e.LOAD_AD);
                    ry.zJ(Ry.this.tU.getCodeId());
                    ry.LbE(xD.zJ(Ry.this.tU.getDurationSlotType()));
                    ry.Ry(BuildConfig.VERSION_NAME);
                    ry.ISU(xD.Ry(Ry.this.tU).toString());
                    return ry;
                }
            });
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.vv.Ry
    public void Ry(final com.bytedance.sdk.openadsdk.core.model.Ry ry, final tU tUVar) {
        AdSlot adSlot;
        if (this.Ry != null) {
            if (!qi.QlQ() && ((adSlot = this.tU) == null || adSlot.getDurationSlotType() == 5 || com.bytedance.sdk.openadsdk.ri.Ry.Ry("start_activity_async", 0) != 1)) {
                qi.Ry(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.Ry.Ry.3
                    @Override // java.lang.Runnable
                    public void run() {
                        Ry.this.Ry.Ry(ry, tUVar);
                    }
                });
            } else {
                this.Ry.Ry(ry, tUVar);
            }
            AdSlot adSlot2 = this.tU;
            if (adSlot2 == null || adSlot2.isPreload()) {
                return;
            }
            zJ.tU(new LbE() { // from class: com.bytedance.sdk.openadsdk.core.Ry.Ry.4
                @Override // com.bytedance.sdk.openadsdk.pjf.LbE
                public com.bytedance.sdk.openadsdk.pjf.tU.Ry generatorModel() {
                    com.bytedance.sdk.openadsdk.pjf.tU.Ry ry2 = new com.bytedance.sdk.openadsdk.pjf.tU.Ry();
                    ry2.tU(e.LOAD_AD);
                    ry2.zJ(Ry.this.tU.getCodeId());
                    ry2.LbE(xD.zJ(Ry.this.tU.getDurationSlotType()));
                    ry2.Ry(BuildConfig.VERSION_NAME);
                    ry2.ISU(xD.Ry(Ry.this.tU).toString());
                    return ry2;
                }
            });
        }
    }
}
