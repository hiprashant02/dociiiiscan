package com.bytedance.sdk.openadsdk.component.reward;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import c4.c;
import com.bytedance.sdk.component.utils.kj;
import com.bytedance.sdk.component.utils.kp;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.CacheDirFactory;
import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAd;
import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAdLoadListener;
import com.bytedance.sdk.openadsdk.common.Ry;
import com.bytedance.sdk.openadsdk.core.FtF;
import com.bytedance.sdk.openadsdk.core.model.eJ;
import com.bytedance.sdk.openadsdk.core.model.pIU;
import com.bytedance.sdk.openadsdk.core.model.vv;
import com.bytedance.sdk.openadsdk.core.vv;
import com.bytedance.sdk.openadsdk.core.yN.zJ.Ry;
import com.bytedance.sdk.openadsdk.utils.MSB;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONObject;
import z3.b;
/* loaded from: classes.dex */
public class QlQ {
    private static volatile QlQ Ry;
    private com.bytedance.sdk.component.jC.jC QlQ;
    private final Context tU;
    private final AtomicBoolean zJ = new AtomicBoolean(false);
    private final List<zJ> LbE = Collections.synchronizedList(new ArrayList());
    private final kp.Ry KN = new kp.Ry() { // from class: com.bytedance.sdk.openadsdk.component.reward.QlQ.7
        @Override // com.bytedance.sdk.component.utils.kp.Ry
        public void Ry(Context context, Intent intent, boolean z10, int i10) {
            if (!z10) {
                return;
            }
            if (QlQ.this.QlQ == null) {
                QlQ qlQ = QlQ.this;
                qlQ.QlQ = new com.bytedance.sdk.openadsdk.component.reward.tU("fsv net connect task", qlQ.LbE);
            }
            com.bytedance.sdk.component.utils.ISU.Ry().post(QlQ.this.QlQ);
        }
    };

    /* renamed from: com.bytedance.sdk.openadsdk.component.reward.QlQ$6  reason: invalid class name */
    /* loaded from: classes.dex */
    class AnonymousClass6 implements Ry.InterfaceC0226Ry<Object> {
        final /* synthetic */ boolean KN;
        final /* synthetic */ com.bytedance.sdk.openadsdk.core.model.Ry LbE;
        final /* synthetic */ tU QlQ;
        final /* synthetic */ boolean Ry;
        final /* synthetic */ yN tU;
        final /* synthetic */ AdSlot zJ;

        AnonymousClass6(boolean z10, yN yNVar, AdSlot adSlot, com.bytedance.sdk.openadsdk.core.model.Ry ry, tU tUVar, boolean z11) {
            this.Ry = z10;
            this.tU = yNVar;
            this.zJ = adSlot;
            this.LbE = ry;
            this.QlQ = tUVar;
            this.KN = z11;
        }

        @Override // com.bytedance.sdk.openadsdk.common.Ry.InterfaceC0226Ry
        public void Ry(boolean z10, Object obj) {
            if (z10) {
                this.tU.tU();
            }
            if (this.Ry) {
                if (z10) {
                    LbE.Ry(QlQ.this.tU).Ry(this.zJ, this.LbE);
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
    public static class Ry implements PAGInterstitialAdLoadListener {
        private final PAGInterstitialAdLoadListener LbE;
        private final boolean QlQ;
        private final Context Ry;
        private final AdSlot tU;
        private final com.bytedance.sdk.openadsdk.core.model.Ry zJ;

        public Ry(Context context, AdSlot adSlot, com.bytedance.sdk.openadsdk.core.model.Ry ry, PAGInterstitialAdLoadListener pAGInterstitialAdLoadListener, boolean z10) {
            this.Ry = context;
            this.tU = adSlot;
            this.zJ = ry;
            this.LbE = pAGInterstitialAdLoadListener;
            this.QlQ = z10;
        }

        @Override // com.bytedance.sdk.openadsdk.api.PAGLoadListener
        /* renamed from: Ry */
        public void onAdLoaded(PAGInterstitialAd pAGInterstitialAd) {
            QlQ.Ry(this.Ry).Ry(this.tU, this.zJ, this.LbE, pAGInterstitialAd, this.QlQ);
        }

        @Override // com.bytedance.sdk.openadsdk.api.PAGLoadListener, com.bytedance.sdk.openadsdk.common.KN
        public void onError(int i10, String str) {
            PAGInterstitialAdLoadListener pAGInterstitialAdLoadListener = this.LbE;
            if (pAGInterstitialAdLoadListener != null) {
                pAGInterstitialAdLoadListener.onError(i10, str);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class tU implements PAGInterstitialAdLoadListener {
        private final com.bytedance.sdk.openadsdk.core.model.Ry LbE;
        private final PAGInterstitialAdLoadListener Ry;
        private final AtomicBoolean tU;
        private final AtomicInteger zJ;

        @Override // com.bytedance.sdk.openadsdk.api.PAGLoadListener, com.bytedance.sdk.openadsdk.common.KN
        public void onError(int i10, String str) {
            if (this.zJ.decrementAndGet() <= 0 && this.tU.compareAndSet(false, true)) {
                this.Ry.onError(i10, str);
                com.bytedance.sdk.openadsdk.fzd.zJ.Ry("choose_ad_load_error", false, new com.bytedance.sdk.openadsdk.fzd.tU() { // from class: com.bytedance.sdk.openadsdk.component.reward.QlQ.tU.1
                    @Override // com.bytedance.sdk.openadsdk.fzd.tU
                    public com.bytedance.sdk.openadsdk.fzd.Ry.zJ getLogStats() {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("req_id", tU.this.LbE.tU());
                        return com.bytedance.sdk.openadsdk.fzd.Ry.LbE.tU().Ry("choose_ad_load_error").tU(jSONObject.toString());
                    }
                });
            }
        }

        private tU(PAGInterstitialAdLoadListener pAGInterstitialAdLoadListener, com.bytedance.sdk.openadsdk.core.model.Ry ry) {
            this.tU = new AtomicBoolean(false);
            this.Ry = pAGInterstitialAdLoadListener;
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
        public void onAdLoaded(PAGInterstitialAd pAGInterstitialAd) {
            this.zJ.decrementAndGet();
            if (this.Ry == null || !this.tU.compareAndSet(false, true)) {
                return;
            }
            this.Ry.onAdLoaded(pAGInterstitialAd);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class zJ extends com.bytedance.sdk.component.jC.jC {
        final vv Ry;
        final AdSlot tU;
        final com.bytedance.sdk.openadsdk.core.model.Ry zJ;

        /* renamed from: com.bytedance.sdk.openadsdk.component.reward.QlQ$zJ$2  reason: invalid class name */
        /* loaded from: classes.dex */
        class AnonymousClass2 implements Ry.InterfaceC0226Ry<Object> {
            AnonymousClass2() {
            }

            @Override // com.bytedance.sdk.openadsdk.common.Ry.InterfaceC0226Ry
            public void Ry(boolean z10, Object obj) {
                if (z10) {
                    LbE Ry = LbE.Ry(FtF.Ry());
                    zJ zJVar = zJ.this;
                    Ry.Ry(zJVar.tU, zJVar.zJ);
                }
            }
        }

        zJ(vv vvVar, AdSlot adSlot, com.bytedance.sdk.openadsdk.core.model.Ry ry) {
            super("Fullscreen Task");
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
                com.bytedance.sdk.openadsdk.core.yN.QlQ.Ry.Ry(Ry, new b() { // from class: com.bytedance.sdk.openadsdk.component.reward.QlQ.zJ.1
                    @Override // z3.a.InterfaceC0763a
                    public void Ry(c cVar, int i10, String str) {
                    }

                    @Override // z3.a.InterfaceC0763a
                    public void Ry(c cVar, int i10) {
                        LbE Ry2 = LbE.Ry(FtF.Ry());
                        zJ zJVar = zJ.this;
                        Ry2.Ry(zJVar.tU, zJVar.zJ);
                    }
                });
            }
        }
    }

    private QlQ(Context context) {
        Context applicationContext;
        if (context == null) {
            applicationContext = FtF.Ry();
        } else {
            applicationContext = context.getApplicationContext();
        }
        this.tU = applicationContext;
        zJ();
    }

    private void LbE() {
        if (!this.zJ.get()) {
            return;
        }
        this.zJ.set(false);
        try {
            kp.Ry(this.KN);
        } catch (Exception unused) {
        }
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
        LbE();
    }

    private void tU(AdSlot adSlot, PAGInterstitialAdLoadListener pAGInterstitialAdLoadListener) {
        MSB tU2 = MSB.tU();
        if (TextUtils.isEmpty(adSlot.getBidAdm())) {
            boolean z10 = true;
            com.bytedance.sdk.openadsdk.core.model.Ry Ry2 = LbE.Ry(this.tU).Ry(adSlot.getCodeId(), true);
            if ((Ry2 == null || !Ry2.QlQ()) ? false : false) {
                vv KN = Ry2.KN();
                for (vv vvVar : Ry2.LbE()) {
                    if (vvVar.MSB() == null) {
                        vvVar.Ry(adSlot);
                    }
                }
                yN yNVar = new yN(this.tU, Ry2);
                if (!Ry2.ISU() && !pIU.zJ(KN)) {
                    yNVar.tU();
                }
                if (pAGInterstitialAdLoadListener != null) {
                    if (!Ry2.ISU() && FtF.LbE().vv() == 0) {
                        Ry(adSlot, Ry2, pAGInterstitialAdLoadListener, yNVar.Ry(), true);
                    }
                    tU tUVar = new tU(new Ry(this.tU, adSlot, Ry2, pAGInterstitialAdLoadListener, true), Ry2);
                    for (int i10 = 0; i10 < Ry2.LbE().size(); i10++) {
                        Ry(Ry2.LbE().get(i10), adSlot, tUVar, tU2, yNVar, Ry2.ISU());
                        if (Ry2.AC()) {
                            break;
                        }
                    }
                }
                for (int i11 = 0; i11 < Ry2.LbE().size(); i11++) {
                    com.bytedance.sdk.openadsdk.core.yN.zJ.Ry.Ry().Ry(Ry2.LbE().get(i11), new Ry.InterfaceC0253Ry() { // from class: com.bytedance.sdk.openadsdk.component.reward.QlQ.1
                    });
                }
                return;
            }
        }
        Ry(adSlot, false, tU2, pAGInterstitialAdLoadListener);
    }

    private void zJ() {
        if (this.zJ.get()) {
            return;
        }
        this.zJ.set(true);
        kp.Ry(this.KN, this.tU);
    }

    public static QlQ Ry(Context context) {
        if (Ry == null) {
            synchronized (QlQ.class) {
                if (Ry == null) {
                    Ry = new QlQ(context);
                }
            }
        }
        return Ry;
    }

    public void Ry() {
        try {
            LbE.Ry(this.tU).Ry();
        } catch (Throwable unused) {
        }
    }

    public void Ry(AdSlot adSlot) {
        if (adSlot == null || TextUtils.isEmpty(adSlot.getCodeId()) || !TextUtils.isEmpty(adSlot.getBidAdm()) || LbE.Ry(this.tU).Ry(adSlot.getCodeId(), false) != null) {
            return;
        }
        Ry(adSlot, true, MSB.tU(), null);
    }

    public void Ry(AdSlot adSlot, PAGInterstitialAdLoadListener pAGInterstitialAdLoadListener) {
        tU(adSlot, pAGInterstitialAdLoadListener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Ry(AdSlot adSlot, com.bytedance.sdk.openadsdk.core.model.Ry ry, PAGInterstitialAdLoadListener pAGInterstitialAdLoadListener, PAGInterstitialAd pAGInterstitialAd, boolean z10) {
        if (pAGInterstitialAdLoadListener != null) {
            pAGInterstitialAdLoadListener.onAdLoaded(pAGInterstitialAd);
        }
        int tU2 = tU();
        if (!z10) {
            if (tU2 == 2) {
                LbE.Ry(this.tU).Ry(adSlot, ry);
                tU(adSlot);
            }
        } else if (tU2 == 2) {
            tU(adSlot);
        } else if (tU2 == 1) {
            LbE.Ry(this.tU).Ry(adSlot.getCodeId(), (vv) null);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x000e, code lost:
        if (com.bytedance.sdk.openadsdk.core.FtF.LbE().vv() != 1) goto L18;
     */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:19:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void Ry(com.bytedance.sdk.openadsdk.core.model.vv r3, com.bytedance.sdk.openadsdk.AdSlot r4, final com.bytedance.sdk.openadsdk.component.reward.QlQ.tU r5, com.bytedance.sdk.openadsdk.utils.MSB r6, final com.bytedance.sdk.openadsdk.component.reward.yN r7, final boolean r8) {
        /*
            r2 = this;
            r6 = 0
            if (r5 == 0) goto L11
            r0 = 1
            if (r8 != 0) goto L12
            com.bytedance.sdk.openadsdk.core.settings.KN r1 = com.bytedance.sdk.openadsdk.core.FtF.LbE()
            int r1 = r1.vv()
            if (r1 != r0) goto L11
            goto L12
        L11:
            r0 = r6
        L12:
            boolean r1 = com.bytedance.sdk.openadsdk.core.model.pIU.zJ(r3)
            if (r1 != 0) goto L44
            boolean r1 = com.bytedance.sdk.openadsdk.core.model.vv.QlQ(r3)
            if (r1 == 0) goto L44
            r3.Jl()
            int r0 = r3.XJ()
            a4.b r0 = com.bytedance.sdk.openadsdk.CacheDirFactory.getICacheDir(r0)
            java.lang.String r0 = r0.Ry()
            com.bytedance.sdk.openadsdk.core.yN.Ry.tU r0 = com.bytedance.sdk.openadsdk.core.model.vv.Ry(r0, r3)
            java.lang.String r1 = "material_meta"
            r0.Ry(r1, r3)
            java.lang.String r3 = "ad_slot"
            r0.Ry(r3, r4)
            com.bytedance.sdk.openadsdk.component.reward.QlQ$2 r3 = new com.bytedance.sdk.openadsdk.component.reward.QlQ$2
            r3.<init>()
            com.bytedance.sdk.openadsdk.core.yN.QlQ.Ry.Ry(r0, r3)
            goto L45
        L44:
            r6 = r0
        L45:
            if (r6 == 0) goto L4e
            com.bytedance.sdk.openadsdk.component.reward.KN r3 = r7.Ry()
            r5.onAdLoaded(r3)
        L4e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.component.reward.QlQ.Ry(com.bytedance.sdk.openadsdk.core.model.vv, com.bytedance.sdk.openadsdk.AdSlot, com.bytedance.sdk.openadsdk.component.reward.QlQ$tU, com.bytedance.sdk.openadsdk.utils.MSB, com.bytedance.sdk.openadsdk.component.reward.yN, boolean):void");
    }

    private void tU(AdSlot adSlot) {
        if (tU() != 2) {
            return;
        }
        LbE.Ry(this.tU).Ry(adSlot.getCodeId());
    }

    public static int tU() {
        return com.bytedance.sdk.openadsdk.ri.Ry.Ry("ivrv_load_ad_cache_strategy", 0);
    }

    private void Ry(final AdSlot adSlot, final boolean z10, final MSB msb, final PAGInterstitialAdLoadListener pAGInterstitialAdLoadListener) {
        final long currentTimeMillis = System.currentTimeMillis();
        eJ eJVar = new eJ();
        eJVar.zJ = z10 ? 2 : 1;
        if (FtF.LbE().AC(adSlot.getCodeId()) || adSlot.getExpressViewAcceptedWidth() > 0.0f || adSlot.isExpressAd()) {
            eJVar.jC = 2;
        }
        FtF.zJ().Ry(adSlot, eJVar, 8, new vv.Ry() { // from class: com.bytedance.sdk.openadsdk.component.reward.QlQ.3
            @Override // com.bytedance.sdk.openadsdk.core.vv.Ry
            public void Ry(int i10, String str) {
                PAGInterstitialAdLoadListener pAGInterstitialAdLoadListener2;
                if (z10 || (pAGInterstitialAdLoadListener2 = pAGInterstitialAdLoadListener) == null) {
                    return;
                }
                pAGInterstitialAdLoadListener2.onError(i10, str);
            }

            @Override // com.bytedance.sdk.openadsdk.core.vv.Ry
            public void Ry(com.bytedance.sdk.openadsdk.core.model.Ry ry, com.bytedance.sdk.openadsdk.core.model.tU tUVar) {
                PAGInterstitialAdLoadListener pAGInterstitialAdLoadListener2;
                if (ry.LbE() != null && !ry.LbE().isEmpty()) {
                    yN yNVar = new yN(QlQ.this.tU, ry);
                    if (!z10) {
                        if (!TextUtils.isEmpty(adSlot.getBidAdm())) {
                            com.bytedance.sdk.openadsdk.vv.Ry.LbE.Ry().Ry(ry.LbE().isEmpty() ? null : ry.LbE().get(0));
                            com.bytedance.sdk.openadsdk.fzd.zJ.Ry(ry.KN(), System.currentTimeMillis() - currentTimeMillis);
                        }
                        if (!ry.ISU() && pAGInterstitialAdLoadListener != null && FtF.LbE().vv() == 0) {
                            QlQ.this.Ry(adSlot, ry, pAGInterstitialAdLoadListener, yNVar.Ry(), false);
                        }
                    }
                    tU tUVar2 = new tU(new Ry(QlQ.this.tU, adSlot, ry, pAGInterstitialAdLoadListener, false), ry);
                    for (int i10 = 0; i10 < ry.LbE().size(); i10++) {
                        QlQ.this.Ry(ry, ry.LbE().get(i10), yNVar, adSlot, z10, msb, tUVar2, ry.ISU());
                        if (ry.AC()) {
                            return;
                        }
                    }
                } else if (!z10 && (pAGInterstitialAdLoadListener2 = pAGInterstitialAdLoadListener) != null) {
                    pAGInterstitialAdLoadListener2.onError(-3, com.bytedance.sdk.openadsdk.core.jC.Ry(-3));
                    tUVar.Ry(-3);
                    com.bytedance.sdk.openadsdk.core.model.tU.Ry(tUVar);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Ry(final com.bytedance.sdk.openadsdk.core.model.Ry ry, com.bytedance.sdk.openadsdk.core.model.vv vvVar, final yN yNVar, final AdSlot adSlot, final boolean z10, MSB msb, final tU tUVar, final boolean z11) {
        com.bytedance.sdk.openadsdk.core.yN.zJ.Ry.Ry().Ry(vvVar, new Ry.InterfaceC0253Ry() { // from class: com.bytedance.sdk.openadsdk.component.reward.QlQ.4
        });
        boolean z12 = true;
        if (z10 && !pIU.zJ(vvVar) && com.bytedance.sdk.openadsdk.core.model.vv.QlQ(vvVar) && FtF.LbE().VgX(adSlot.getCodeId()).LbE == 1 && !kj.LbE(this.tU)) {
            Ry(new zJ(vvVar, adSlot, ry));
            return;
        }
        boolean z13 = false;
        if (tUVar == null || (!z11 && FtF.LbE().vv() != 1)) {
            z12 = false;
        }
        if (pIU.zJ(vvVar)) {
            if (z10) {
                LbE.Ry(this.tU).Ry(adSlot, ry);
            }
        } else if (com.bytedance.sdk.openadsdk.core.model.vv.QlQ(vvVar)) {
            if (vvVar.Jl() != null) {
                com.bytedance.sdk.openadsdk.core.yN.Ry.tU Ry2 = com.bytedance.sdk.openadsdk.core.model.vv.Ry(CacheDirFactory.getICacheDir(vvVar.XJ()).Ry(), vvVar);
                Ry2.Ry("material_meta", vvVar);
                Ry2.Ry("ad_slot", adSlot);
                com.bytedance.sdk.openadsdk.core.yN.QlQ.Ry.Ry(Ry2, new b() { // from class: com.bytedance.sdk.openadsdk.component.reward.QlQ.5
                    @Override // z3.a.InterfaceC0763a
                    public void Ry(c cVar, int i10) {
                        yNVar.tU();
                        if (z10) {
                            LbE.Ry(QlQ.this.tU).Ry(adSlot, ry);
                        } else if (tUVar != null) {
                            if (z11 || FtF.LbE().vv() == 1) {
                                tUVar.onAdLoaded(yNVar.Ry());
                            }
                        }
                    }

                    @Override // z3.a.InterfaceC0763a
                    public void Ry(c cVar, int i10, String str) {
                        if (tUVar != null) {
                            if (z11 || FtF.LbE().vv() == 1) {
                                tUVar.onError(i10, str);
                            }
                        }
                    }
                });
            } else {
                z13 = z12;
            }
            z12 = z13;
        } else if (z10) {
            LbE.Ry(this.tU).Ry(adSlot, ry);
        }
        if (z12) {
            tUVar.onAdLoaded(yNVar.Ry());
        }
    }

    private void Ry(zJ zJVar) {
        if (zJVar == null) {
            return;
        }
        if (this.LbE.size() > 0) {
            this.LbE.remove(0);
        }
        this.LbE.add(zJVar);
    }

    public void Ry(String str, com.bytedance.sdk.openadsdk.core.model.vv vvVar) {
        LbE.Ry(this.tU).Ry(str, vvVar);
    }
}
