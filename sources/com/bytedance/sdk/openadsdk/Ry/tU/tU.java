package com.bytedance.sdk.openadsdk.Ry.tU;

import android.content.Context;
import android.util.Pair;
import android.view.View;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.ApmHelper;
import com.bytedance.sdk.openadsdk.core.FtF;
import com.bytedance.sdk.openadsdk.core.model.vv;
import com.bytedance.sdk.openadsdk.core.pjf;
import com.bytedance.sdk.openadsdk.core.yN.tU.KN;
import com.bytedance.sdk.openadsdk.multipro.tU.Ry;
import com.iab.omid.library.bytedance2.adsession.FriendlyObstructionPurpose;
import com.microsoft.identity.common.java.eststelemetry.SchemaConstants;
import java.util.List;
import y3.c;
/* loaded from: classes.dex */
public class tU extends jC implements c.a, c.d, Ry.InterfaceC0257Ry {
    private AdSlot AC;
    private boolean BOt;
    private final com.bytedance.sdk.openadsdk.multipro.tU.Ry QM;
    private zJ jC;
    private boolean jOT;
    private long yN;

    public tU(Context context, vv vvVar, int i10, AdSlot adSlot) {
        super(context, vvVar, i10, true);
        this.BOt = false;
        this.jOT = true;
        this.QlQ = i10;
        this.AC = adSlot;
        this.QM = new com.bytedance.sdk.openadsdk.multipro.tU.Ry();
        Ry(this.KN);
        Ry("embeded_ad");
        this.LbE.Ry(this);
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.tU.Ry.InterfaceC0257Ry
    public com.bytedance.sdk.openadsdk.multipro.tU.Ry KN() {
        return this.QM;
    }

    public View QlQ() {
        com.bytedance.sdk.openadsdk.core.yN.tU.KN kn2;
        boolean z10;
        vv vvVar = this.tU;
        if (vvVar != null && this.zJ != null) {
            if (vv.QlQ(vvVar)) {
                try {
                    kn2 = new com.bytedance.sdk.openadsdk.core.yN.tU.KN(this.zJ, this.tU, this.Ry.Ry());
                    vv vvVar2 = this.tU;
                    if (vvVar2 != null && vvVar2.OT()) {
                        com.bytedance.sdk.openadsdk.core.AC.KN Ry = kn2.Ry((List<Pair<View, FriendlyObstructionPurpose>>) null);
                        Ry ry = this.LbE;
                        if (ry != null) {
                            ry.Ry(Ry);
                        }
                    }
                    this.Ry.Ry(kn2.getNativeVideoController());
                    Ry ry2 = this.LbE;
                    if (ry2 != null) {
                        ry2.Ry(kn2);
                    }
                    kn2.setVideoAdClickListenerTTNativeAd(this);
                    kn2.setAdCreativeClickListener(new KN.Ry() { // from class: com.bytedance.sdk.openadsdk.Ry.tU.tU.1
                        @Override // com.bytedance.sdk.openadsdk.core.yN.tU.KN.Ry
                        public void Ry(View view, int i10) {
                            pjf pjfVar = tU.this.Ry;
                            if (pjfVar != null) {
                                pjfVar.Ry(view, i10);
                            }
                        }
                    });
                    kn2.setControllerStatusCallBack(new KN.tU() { // from class: com.bytedance.sdk.openadsdk.Ry.tU.tU.2
                        @Override // com.bytedance.sdk.openadsdk.core.yN.tU.KN.tU
                        public void Ry(boolean z11, long j10, long j11, long j12, boolean z12) {
                            tU.this.QM.Ry = z11;
                            tU.this.QM.QlQ = j10;
                            tU.this.QM.KN = j11;
                            tU.this.QM.ISU = j12;
                            tU.this.QM.LbE = z12;
                        }
                    });
                    kn2.setVideoAdLoadListener(this);
                    kn2.setVideoAdInteractionListener(this);
                    if (5 == this.QlQ) {
                        if (this.BOt) {
                            z10 = this.AC.isAutoPlay();
                        } else {
                            z10 = this.jOT;
                        }
                        kn2.setIsAutoPlay(z10);
                    } else {
                        kn2.setIsAutoPlay(this.jOT);
                    }
                    kn2.setIsQuiet(FtF.LbE().zJ(String.valueOf(this.KN)));
                } catch (Exception e10) {
                    ApmHelper.reportCustomError("", "getAdView null", e10);
                }
                if (!vv.QlQ(this.tU) && kn2 != null && kn2.Ry(0L, true, false)) {
                    return kn2;
                }
                ApmHelper.reportCustomError(this.tU.wJ() + SchemaConstants.SEPARATOR_COMMA + kn2, "getAdView null", new RuntimeException());
            }
            kn2 = null;
            if (!vv.QlQ(this.tU)) {
            }
            ApmHelper.reportCustomError(this.tU.wJ() + SchemaConstants.SEPARATOR_COMMA + kn2, "getAdView null", new RuntimeException());
        }
        return null;
    }

    @Override // y3.c.d
    public void d_() {
        zJ zJVar = this.jC;
        if (zJVar != null) {
            zJVar.Ry(this);
        }
    }

    @Override // y3.c.d
    public void g_() {
        zJ zJVar = this.jC;
        if (zJVar != null) {
            zJVar.tU(this);
        }
    }

    @Override // y3.c.d
    public void i_() {
        zJ zJVar = this.jC;
        if (zJVar != null) {
            zJVar.zJ(this);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.Ry.tU.jC, com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd
    public void showPrivacyActivity() {
        Ry ry = this.LbE;
        if (ry != null) {
            ry.AC();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x0050, code lost:
        if (com.bytedance.sdk.openadsdk.utils.xD.KN(r0) != false) goto L15;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void Ry(int r5) {
        /*
            r4 = this;
            com.bytedance.sdk.openadsdk.core.settings.KN r0 = com.bytedance.sdk.openadsdk.core.FtF.LbE()
            int r5 = r0.tU(r5)
            android.content.Context r0 = com.bytedance.sdk.openadsdk.core.FtF.Ry()
            int r0 = com.bytedance.sdk.component.utils.kj.zJ(r0)
            r1 = 3
            r2 = 0
            if (r1 != r5) goto L19
            r4.BOt = r2
            r4.jOT = r2
            goto L54
        L19:
            r1 = 1
            if (r1 != r5) goto L25
            boolean r3 = com.bytedance.sdk.openadsdk.utils.xD.LbE(r0)
            if (r3 == 0) goto L25
            r4.BOt = r2
            goto L52
        L25:
            r3 = 2
            if (r3 != r5) goto L3d
            boolean r5 = com.bytedance.sdk.openadsdk.utils.xD.QlQ(r0)
            if (r5 != 0) goto L3a
            boolean r5 = com.bytedance.sdk.openadsdk.utils.xD.LbE(r0)
            if (r5 != 0) goto L3a
            boolean r5 = com.bytedance.sdk.openadsdk.utils.xD.KN(r0)
            if (r5 == 0) goto L54
        L3a:
            r4.BOt = r2
            goto L52
        L3d:
            r2 = 4
            if (r2 != r5) goto L43
            r4.BOt = r1
            goto L54
        L43:
            r2 = 5
            if (r2 != r5) goto L54
            boolean r5 = com.bytedance.sdk.openadsdk.utils.xD.LbE(r0)
            if (r5 != 0) goto L52
            boolean r5 = com.bytedance.sdk.openadsdk.utils.xD.KN(r0)
            if (r5 == 0) goto L54
        L52:
            r4.jOT = r1
        L54:
            com.bytedance.sdk.openadsdk.Ry.tU.Ry r5 = r4.LbE
            if (r5 == 0) goto L5d
            boolean r0 = r4.BOt
            r5.Ry(r0)
        L5d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.Ry.tU.tU.Ry(int):void");
    }

    public tU(Context context, vv vvVar, int i10, AdSlot adSlot, Ry ry, pjf pjfVar) {
        super(context, vvVar, i10, false);
        this.BOt = false;
        this.jOT = true;
        this.LbE = ry;
        this.Ry = pjfVar;
        this.QlQ = i10;
        this.AC = adSlot;
        this.QM = new com.bytedance.sdk.openadsdk.multipro.tU.Ry();
        Ry(this.KN);
        Ry("embeded_ad");
        ry.Ry(this);
    }

    public void Ry(zJ zJVar) {
        this.jC = zJVar;
    }

    @Override // y3.c.a
    public void Ry(int i10, int i11) {
        zJ zJVar = this.jC;
        if (zJVar != null) {
            zJVar.Ry(i10, i11);
        }
    }

    @Override // y3.c.d
    public void Ry(long j10, long j11) {
        this.yN = j10;
    }

    @Override // com.bytedance.sdk.openadsdk.Ry.tU.jC
    protected void Ry(String str) {
        super.Ry(str);
    }

    @Override // y3.c.d
    public void h_() {
    }
}
