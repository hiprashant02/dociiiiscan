package com.bytedance.sdk.openadsdk.component.reward;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import c4.c;
import com.bytedance.sdk.component.utils.kj;
import com.bytedance.sdk.component.utils.kp;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.CacheDirFactory;
import com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAd;
import com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAdLoadListener;
import com.bytedance.sdk.openadsdk.common.Ry;
import com.bytedance.sdk.openadsdk.core.FtF;
import com.bytedance.sdk.openadsdk.core.model.eJ;
import com.bytedance.sdk.openadsdk.core.model.pIU;
import com.bytedance.sdk.openadsdk.core.model.vv;
import com.bytedance.sdk.openadsdk.core.vv;
import com.bytedance.sdk.openadsdk.core.yN.zJ.Ry;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONObject;
import z3.b;
/* loaded from: classes.dex */
public class AC {
    private static volatile AC Ry;
    private com.bytedance.sdk.component.jC.jC QlQ;
    private final Context tU;
    private final AtomicBoolean zJ = new AtomicBoolean(false);
    private final List<tU> LbE = Collections.synchronizedList(new ArrayList());
    private final kp.Ry KN = new kp.Ry() { // from class: com.bytedance.sdk.openadsdk.component.reward.AC.7
        @Override // com.bytedance.sdk.component.utils.kp.Ry
        public void Ry(Context context, Intent intent, boolean z10, int i10) {
            if (!z10) {
                return;
            }
            if (AC.this.QlQ == null) {
                AC ac2 = AC.this;
                ac2.QlQ = new com.bytedance.sdk.openadsdk.component.reward.tU("net connect task", ac2.LbE);
            }
            com.bytedance.sdk.component.utils.ISU.Ry().post(AC.this.QlQ);
        }
    };

    /* renamed from: com.bytedance.sdk.openadsdk.component.reward.AC$6  reason: invalid class name */
    /* loaded from: classes.dex */
    class AnonymousClass6 implements Ry.InterfaceC0226Ry<Object> {
        final /* synthetic */ boolean KN;
        final /* synthetic */ com.bytedance.sdk.openadsdk.core.model.Ry LbE;
        final /* synthetic */ zJ QlQ;
        final /* synthetic */ boolean Ry;
        final /* synthetic */ fzd tU;
        final /* synthetic */ AdSlot zJ;

        AnonymousClass6(boolean z10, fzd fzdVar, AdSlot adSlot, com.bytedance.sdk.openadsdk.core.model.Ry ry, zJ zJVar, boolean z11) {
            this.Ry = z10;
            this.tU = fzdVar;
            this.zJ = adSlot;
            this.LbE = ry;
            this.QlQ = zJVar;
            this.KN = z11;
        }

        @Override // com.bytedance.sdk.openadsdk.common.Ry.InterfaceC0226Ry
        public void Ry(boolean z10, Object obj) {
            if (z10) {
                this.tU.tU();
            }
            if (this.Ry) {
                if (z10) {
                    jOT.Ry(AC.this.tU).Ry(this.zJ, this.LbE);
                }
            } else if (z10) {
                if (this.QlQ != null) {
                    if (this.KN || FtF.LbE().vv() == 1) {
                        this.QlQ.onAdLoaded(this.tU.Ry());
                    }
                }
            } else if (this.QlQ != null) {
                if (this.KN || FtF.LbE().vv() == 1) {
                    this.QlQ.onError(-1, "");
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class Ry implements PAGRewardedAdLoadListener {
        private final PAGRewardedAdLoadListener LbE;
        private final boolean QlQ;
        private final Context Ry;
        private final AdSlot tU;
        private final com.bytedance.sdk.openadsdk.core.model.Ry zJ;

        public Ry(Context context, AdSlot adSlot, com.bytedance.sdk.openadsdk.core.model.Ry ry, PAGRewardedAdLoadListener pAGRewardedAdLoadListener, boolean z10) {
            this.Ry = context;
            this.tU = adSlot;
            this.zJ = ry;
            this.LbE = pAGRewardedAdLoadListener;
            this.QlQ = z10;
        }

        @Override // com.bytedance.sdk.openadsdk.api.PAGLoadListener
        /* renamed from: Ry */
        public void onAdLoaded(PAGRewardedAd pAGRewardedAd) {
            AC.Ry(this.Ry).Ry(this.tU, this.zJ, this.LbE, pAGRewardedAd, this.QlQ);
        }

        @Override // com.bytedance.sdk.openadsdk.api.PAGLoadListener, com.bytedance.sdk.openadsdk.common.KN
        public void onError(int i10, String str) {
            PAGRewardedAdLoadListener pAGRewardedAdLoadListener = this.LbE;
            if (pAGRewardedAdLoadListener != null) {
                pAGRewardedAdLoadListener.onError(i10, str);
            }
        }
    }

    /* loaded from: classes.dex */
    public static class tU extends com.bytedance.sdk.component.jC.jC {
        final vv Ry;
        final AdSlot tU;
        final com.bytedance.sdk.openadsdk.core.model.Ry zJ;

        /* renamed from: com.bytedance.sdk.openadsdk.component.reward.AC$tU$2  reason: invalid class name */
        /* loaded from: classes.dex */
        class AnonymousClass2 implements Ry.InterfaceC0226Ry<Object> {
            AnonymousClass2() {
            }

            @Override // com.bytedance.sdk.openadsdk.common.Ry.InterfaceC0226Ry
            public void Ry(boolean z10, Object obj) {
                if (z10) {
                    jOT Ry = jOT.Ry(FtF.Ry());
                    tU tUVar = tU.this;
                    Ry.Ry(tUVar.tU, tUVar.zJ);
                }
            }
        }

        tU(vv vvVar, AdSlot adSlot, com.bytedance.sdk.openadsdk.core.model.Ry ry) {
            super("Reward Task");
            this.Ry = vvVar;
            this.tU = adSlot;
            this.zJ = ry;
        }

        @Override // java.lang.Runnable
        public void run() {
            vv vvVar = this.Ry;
            if (vvVar != null && vvVar.Jl() != null) {
                com.bytedance.sdk.openadsdk.core.yN.Ry.tU Ry = vv.Ry(CacheDirFactory.getICacheDir(this.Ry.XJ()).Ry(), this.Ry);
                Ry.Ry("material_meta", this.Ry);
                Ry.Ry("ad_slot", this.tU);
                com.bytedance.sdk.openadsdk.core.yN.QlQ.Ry.Ry(Ry, new b() { // from class: com.bytedance.sdk.openadsdk.component.reward.AC.tU.1
                    @Override // z3.a.InterfaceC0763a
                    public void Ry(c cVar, int i10, String str) {
                    }

                    @Override // z3.a.InterfaceC0763a
                    public void Ry(c cVar, int i10) {
                        jOT Ry2 = jOT.Ry(FtF.Ry());
                        tU tUVar = tU.this;
                        Ry2.Ry(tUVar.tU, tUVar.zJ);
                    }
                });
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class zJ implements PAGRewardedAdLoadListener {
        private final com.bytedance.sdk.openadsdk.core.model.Ry LbE;
        private final PAGRewardedAdLoadListener Ry;
        private final AtomicBoolean tU;
        private final AtomicInteger zJ;

        @Override // com.bytedance.sdk.openadsdk.api.PAGLoadListener, com.bytedance.sdk.openadsdk.common.KN
        public void onError(int i10, String str) {
            if (this.zJ.decrementAndGet() <= 0 && this.Ry != null && this.tU.compareAndSet(false, true)) {
                this.Ry.onError(i10, str);
                com.bytedance.sdk.openadsdk.fzd.zJ.Ry("choose_ad_load_error", false, new com.bytedance.sdk.openadsdk.fzd.tU() { // from class: com.bytedance.sdk.openadsdk.component.reward.AC.zJ.1
                    @Override // com.bytedance.sdk.openadsdk.fzd.tU
                    public com.bytedance.sdk.openadsdk.fzd.Ry.zJ getLogStats() {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("req_id", zJ.this.LbE.tU());
                        return com.bytedance.sdk.openadsdk.fzd.Ry.LbE.tU().Ry("choose_ad_load_error").tU(jSONObject.toString());
                    }
                });
            }
        }

        private zJ(PAGRewardedAdLoadListener pAGRewardedAdLoadListener, com.bytedance.sdk.openadsdk.core.model.Ry ry) {
            this.tU = new AtomicBoolean(false);
            this.Ry = pAGRewardedAdLoadListener;
            this.LbE = ry;
            this.zJ = new AtomicInteger(Ry());
        }

        private int Ry() {
            if (this.LbE.QlQ()) {
                int i10 = 0;
                for (int i11 = 0; i11 < this.LbE.LbE().size(); i11++) {
                    vv vvVar = this.LbE.LbE().get(i11);
                    if (vvVar != null && !pIU.zJ(vvVar) && vvVar.Jl() != null) {
                        i10++;
                    }
                }
                return i10;
            }
            return 0;
        }

        @Override // com.bytedance.sdk.openadsdk.api.PAGLoadListener
        /* renamed from: Ry */
        public void onAdLoaded(PAGRewardedAd pAGRewardedAd) {
            this.zJ.decrementAndGet();
            if (this.Ry == null || !this.tU.compareAndSet(false, true)) {
                return;
            }
            this.Ry.onAdLoaded(pAGRewardedAd);
        }
    }

    private AC(Context context) {
        Context applicationContext;
        if (context == null) {
            applicationContext = FtF.Ry();
        } else {
            applicationContext = context.getApplicationContext();
        }
        this.tU = applicationContext;
        tU();
    }

    protected void finalize() {
        super.finalize();
        if (this.QlQ != null) {
            try {
                com.bytedance.sdk.component.utils.ISU.Ry().removeCallbacks(this.QlQ);
            } catch (Exception unused) {
            }
            this.QlQ = null;
        }
        zJ();
    }

    private void tU(AdSlot adSlot, PAGRewardedAdLoadListener pAGRewardedAdLoadListener) {
        if (TextUtils.isEmpty(adSlot.getBidAdm())) {
            boolean z10 = true;
            com.bytedance.sdk.openadsdk.core.model.Ry Ry2 = jOT.Ry(this.tU).Ry(adSlot.getCodeId(), true);
            if ((Ry2 == null || !Ry2.QlQ()) ? false : false) {
                vv KN = Ry2.KN();
                for (vv vvVar : Ry2.LbE()) {
                    if (vvVar.MSB() == null) {
                        vvVar.Ry(adSlot);
                    }
                }
                fzd fzdVar = new fzd(this.tU, Ry2, adSlot);
                if (!Ry2.ISU() && !pIU.zJ(KN)) {
                    fzdVar.tU();
                }
                if (pAGRewardedAdLoadListener != null) {
                    if (!Ry2.ISU() && FtF.LbE().vv() == 0) {
                        Ry(adSlot, Ry2, pAGRewardedAdLoadListener, (PAGRewardedAd) fzdVar.Ry(), true);
                    }
                    zJ zJVar = new zJ(new Ry(this.tU, adSlot, Ry2, pAGRewardedAdLoadListener, true), Ry2);
                    for (int i10 = 0; i10 < Ry2.LbE().size(); i10++) {
                        Ry(Ry2.LbE().get(i10), adSlot, zJVar, fzdVar, Ry2.ISU());
                        if (Ry2.AC()) {
                            break;
                        }
                    }
                }
                for (int i11 = 0; i11 < Ry2.LbE().size(); i11++) {
                    com.bytedance.sdk.openadsdk.core.yN.zJ.Ry.Ry().Ry(Ry2.LbE().get(i11), new Ry.InterfaceC0253Ry() { // from class: com.bytedance.sdk.openadsdk.component.reward.AC.1
                    });
                }
                return;
            }
        }
        Ry(adSlot, false, pAGRewardedAdLoadListener);
    }

    private void zJ() {
        if (this.zJ.get()) {
            this.zJ.set(false);
            try {
                kp.Ry(this.KN);
            } catch (Exception unused) {
            }
        }
    }

    public static AC Ry(Context context) {
        if (Ry == null) {
            synchronized (AC.class) {
                if (Ry == null) {
                    Ry = new AC(context);
                }
            }
        }
        return Ry;
    }

    public void Ry(AdSlot adSlot) {
        if (adSlot == null || TextUtils.isEmpty(adSlot.getCodeId()) || !TextUtils.isEmpty(adSlot.getBidAdm()) || jOT.Ry(this.tU).Ry(adSlot.getCodeId(), false) != null) {
            return;
        }
        Ry(adSlot, true, null);
    }

    public void Ry(String str, vv vvVar) {
        jOT.Ry(this.tU).Ry(str, vvVar);
    }

    public void Ry() {
        try {
            jOT.Ry(this.tU).Ry();
        } catch (Throwable unused) {
        }
    }

    public void Ry(AdSlot adSlot, PAGRewardedAdLoadListener pAGRewardedAdLoadListener) {
        tU(adSlot, pAGRewardedAdLoadListener);
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x000e, code lost:
        if (com.bytedance.sdk.openadsdk.core.FtF.LbE().vv() != 1) goto L16;
     */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0018  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:17:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void Ry(com.bytedance.sdk.openadsdk.core.model.vv r4, com.bytedance.sdk.openadsdk.AdSlot r5, final com.bytedance.sdk.openadsdk.component.reward.AC.zJ r6, final com.bytedance.sdk.openadsdk.component.reward.fzd r7, final boolean r8) {
        /*
            r3 = this;
            r0 = 0
            if (r6 == 0) goto L11
            r1 = 1
            if (r8 != 0) goto L12
            com.bytedance.sdk.openadsdk.core.settings.KN r2 = com.bytedance.sdk.openadsdk.core.FtF.LbE()
            int r2 = r2.vv()
            if (r2 != r1) goto L11
            goto L12
        L11:
            r1 = r0
        L12:
            boolean r2 = com.bytedance.sdk.openadsdk.core.model.pIU.zJ(r4)
            if (r2 != 0) goto L3b
            int r1 = r4.XJ()
            a4.b r1 = com.bytedance.sdk.openadsdk.CacheDirFactory.getICacheDir(r1)
            java.lang.String r1 = r1.Ry()
            com.bytedance.sdk.openadsdk.core.yN.Ry.tU r1 = com.bytedance.sdk.openadsdk.core.model.vv.Ry(r1, r4)
            java.lang.String r2 = "material_meta"
            r1.Ry(r2, r4)
            java.lang.String r4 = "ad_slot"
            r1.Ry(r4, r5)
            com.bytedance.sdk.openadsdk.component.reward.AC$2 r4 = new com.bytedance.sdk.openadsdk.component.reward.AC$2
            r4.<init>()
            com.bytedance.sdk.openadsdk.core.yN.QlQ.Ry.Ry(r1, r4)
            goto L3c
        L3b:
            r0 = r1
        L3c:
            if (r0 == 0) goto L45
            com.bytedance.sdk.openadsdk.component.reward.jC r4 = r7.Ry()
            r6.onAdLoaded(r4)
        L45:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.component.reward.AC.Ry(com.bytedance.sdk.openadsdk.core.model.vv, com.bytedance.sdk.openadsdk.AdSlot, com.bytedance.sdk.openadsdk.component.reward.AC$zJ, com.bytedance.sdk.openadsdk.component.reward.fzd, boolean):void");
    }

    private void Ry(final AdSlot adSlot, final boolean z10, final PAGRewardedAdLoadListener pAGRewardedAdLoadListener) {
        if (com.bytedance.sdk.component.utils.AC.LbE()) {
            w3.b.a(adSlot.getBidAdm());
        }
        final long currentTimeMillis = System.currentTimeMillis();
        eJ eJVar = new eJ();
        eJVar.tU = z10 ? 2 : 1;
        if (FtF.LbE().AC(adSlot.getCodeId()) || adSlot.getExpressViewAcceptedWidth() > 0.0f || adSlot.isExpressAd()) {
            eJVar.jC = 2;
        }
        FtF.zJ().Ry(adSlot, eJVar, 7, new vv.Ry() { // from class: com.bytedance.sdk.openadsdk.component.reward.AC.3
            @Override // com.bytedance.sdk.openadsdk.core.vv.Ry
            public void Ry(int i10, String str) {
                PAGRewardedAdLoadListener pAGRewardedAdLoadListener2;
                if (z10 || (pAGRewardedAdLoadListener2 = pAGRewardedAdLoadListener) == null) {
                    return;
                }
                pAGRewardedAdLoadListener2.onError(i10, str);
            }

            @Override // com.bytedance.sdk.openadsdk.core.vv.Ry
            public void Ry(com.bytedance.sdk.openadsdk.core.model.Ry ry, com.bytedance.sdk.openadsdk.core.model.tU tUVar) {
                PAGRewardedAdLoadListener pAGRewardedAdLoadListener2;
                if (ry.LbE() != null && !ry.LbE().isEmpty()) {
                    fzd fzdVar = new fzd(AC.this.tU, ry, adSlot);
                    if (!z10) {
                        if (!TextUtils.isEmpty(adSlot.getBidAdm())) {
                            com.bytedance.sdk.openadsdk.vv.Ry.LbE.Ry().Ry(ry.LbE().isEmpty() ? null : ry.LbE().get(0));
                            com.bytedance.sdk.openadsdk.fzd.zJ.Ry(ry.KN(), System.currentTimeMillis() - currentTimeMillis);
                        }
                        if (!ry.ISU() && pAGRewardedAdLoadListener != null && FtF.LbE().vv() == 0) {
                            AC.this.Ry(adSlot, ry, pAGRewardedAdLoadListener, (PAGRewardedAd) fzdVar.Ry(), false);
                        }
                    }
                    zJ zJVar = new zJ(new Ry(AC.this.tU, adSlot, ry, pAGRewardedAdLoadListener, false), ry);
                    for (int i10 = 0; i10 < ry.LbE().size(); i10++) {
                        AC.this.Ry(ry, ry.LbE().get(i10), fzdVar, adSlot, z10, zJVar, ry.ISU());
                        if (ry.AC()) {
                            return;
                        }
                    }
                } else if (!z10 && (pAGRewardedAdLoadListener2 = pAGRewardedAdLoadListener) != null) {
                    pAGRewardedAdLoadListener2.onError(-3, com.bytedance.sdk.openadsdk.core.jC.Ry(-3));
                    tUVar.Ry(-3);
                    com.bytedance.sdk.openadsdk.core.model.tU.Ry(tUVar);
                }
            }
        });
    }

    private void tU(AdSlot adSlot) {
        if (QlQ.tU() != 2) {
            return;
        }
        jOT.Ry(this.tU).Ry(adSlot.getCodeId());
    }

    private void tU() {
        if (this.zJ.get()) {
            return;
        }
        this.zJ.set(true);
        kp.Ry(this.KN, this.tU);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Ry(final com.bytedance.sdk.openadsdk.core.model.Ry ry, com.bytedance.sdk.openadsdk.core.model.vv vvVar, final fzd fzdVar, final AdSlot adSlot, final boolean z10, final zJ zJVar, final boolean z11) {
        com.bytedance.sdk.openadsdk.core.yN.zJ.Ry.Ry().Ry(vvVar, new Ry.InterfaceC0253Ry() { // from class: com.bytedance.sdk.openadsdk.component.reward.AC.4
        });
        boolean z12 = true;
        if (z10 && !pIU.zJ(vvVar) && FtF.LbE().VgX(adSlot.getCodeId()).LbE == 1 && !kj.LbE(this.tU)) {
            Ry(new tU(vvVar, adSlot, ry));
            return;
        }
        boolean z13 = false;
        if (zJVar == null || (!z11 && FtF.LbE().vv() != 1)) {
            z12 = false;
        }
        if (!pIU.zJ(vvVar)) {
            if (vvVar.Jl() != null) {
                com.bytedance.sdk.openadsdk.core.yN.Ry.tU Ry2 = com.bytedance.sdk.openadsdk.core.model.vv.Ry(CacheDirFactory.getICacheDir(vvVar.XJ()).Ry(), vvVar);
                Ry2.Ry("material_meta", vvVar);
                Ry2.Ry("ad_slot", adSlot);
                com.bytedance.sdk.openadsdk.core.yN.QlQ.Ry.Ry(Ry2, new b() { // from class: com.bytedance.sdk.openadsdk.component.reward.AC.5
                    @Override // z3.a.InterfaceC0763a
                    public void Ry(c cVar, int i10) {
                        fzdVar.tU();
                        if (z10) {
                            jOT.Ry(AC.this.tU).Ry(adSlot, ry);
                        } else if (zJVar != null) {
                            if (z11 || FtF.LbE().vv() == 1) {
                                zJVar.onAdLoaded(fzdVar.Ry());
                            }
                        }
                    }

                    @Override // z3.a.InterfaceC0763a
                    public void Ry(c cVar, int i10, String str) {
                        if (zJVar != null) {
                            if (z11 || FtF.LbE().vv() == 1) {
                                zJVar.onError(i10, str);
                            }
                        }
                    }
                });
            } else {
                z13 = z12;
            }
            z12 = z13;
        } else if (z10) {
            jOT.Ry(this.tU).Ry(adSlot, ry);
        }
        if (z12) {
            zJVar.onAdLoaded(fzdVar.Ry());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Ry(AdSlot adSlot, com.bytedance.sdk.openadsdk.core.model.Ry ry, PAGRewardedAdLoadListener pAGRewardedAdLoadListener, PAGRewardedAd pAGRewardedAd, boolean z10) {
        if (pAGRewardedAdLoadListener != null) {
            pAGRewardedAdLoadListener.onAdLoaded(pAGRewardedAd);
        }
        int tU2 = QlQ.tU();
        if (!z10) {
            if (tU2 == 2) {
                jOT.Ry(this.tU).Ry(adSlot, ry);
                tU(adSlot);
            }
        } else if (tU2 == 2) {
            tU(adSlot);
        } else if (tU2 == 1) {
            jOT.Ry(this.tU).Ry(adSlot.getCodeId(), (com.bytedance.sdk.openadsdk.core.model.vv) null);
        }
    }

    private void Ry(tU tUVar) {
        if (tUVar == null) {
            return;
        }
        if (this.LbE.size() > 0) {
            this.LbE.remove(0);
        }
        this.LbE.add(tUVar);
    }
}
