package com.bytedance.sdk.openadsdk.component;

import android.content.Context;
import android.os.Message;
import android.text.TextUtils;
import android.util.Log;
import com.bytedance.sdk.component.utils.qv;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.api.open.PAGAppOpenAdLoadListener;
import com.bytedance.sdk.openadsdk.component.KN;
import com.bytedance.sdk.openadsdk.core.FtF;
import com.bytedance.sdk.openadsdk.core.fzd;
import com.bytedance.sdk.openadsdk.core.jC;
import com.bytedance.sdk.openadsdk.core.model.Gn;
import com.bytedance.sdk.openadsdk.core.model.eJ;
import com.bytedance.sdk.openadsdk.core.settings.pjf;
import com.bytedance.sdk.openadsdk.core.vv;
import com.bytedance.sdk.openadsdk.utils.MSB;
import com.bytedance.sdk.openadsdk.utils.qi;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.vungle.ads.internal.protos.Sdk$SDKError;
import java.util.concurrent.atomic.AtomicBoolean;
/* loaded from: classes.dex */
public class ISU implements qv.Ry {
    private PAGAppOpenAdLoadListener ISU;
    private AdSlot KN;
    private final Context Ry;
    private int jC;
    private boolean jOT;
    private final vv<com.bytedance.sdk.openadsdk.LbE.Ry> tU;
    private final KN zJ;
    private final AtomicBoolean LbE = new AtomicBoolean(false);
    private int QlQ = 0;
    private volatile int QM = 0;
    private final Gn BOt = new Gn();

    public ISU(Context context) {
        if (context != null) {
            this.Ry = context.getApplicationContext();
        } else {
            this.Ry = FtF.Ry();
        }
        this.tU = FtF.zJ();
        this.zJ = KN.Ry(this.Ry);
    }

    private void tU(final AdSlot adSlot) {
        final MSB tU = MSB.tU();
        this.QM = 1;
        eJ eJVar = new eJ();
        eJVar.BOt = this.BOt;
        eJVar.LbE = 1;
        eJVar.jC = 2;
        this.tU.Ry(adSlot, eJVar, 3, new vv.Ry() { // from class: com.bytedance.sdk.openadsdk.component.ISU.1
            @Override // com.bytedance.sdk.openadsdk.core.vv.Ry
            public void Ry(int i10, String str) {
                ISU.this.QM = 3;
                ISU.this.Ry(new com.bytedance.sdk.openadsdk.component.QlQ.tU(2, 100, i10, str));
            }

            @Override // com.bytedance.sdk.openadsdk.core.vv.Ry
            public void Ry(final com.bytedance.sdk.openadsdk.core.model.Ry ry, com.bytedance.sdk.openadsdk.core.model.tU tUVar) {
                ISU.this.QM = 2;
                if (ry == null || ry.LbE() == null || ry.LbE().size() == 0) {
                    ISU.this.QM = 3;
                    ISU.this.Ry(new com.bytedance.sdk.openadsdk.component.QlQ.tU(2, 100, (int) Sdk$SDKError.Reason.AD_SERVER_ERROR_VALUE, jC.Ry(Sdk$SDKError.Reason.AD_SERVER_ERROR_VALUE)));
                    tUVar.Ry(-3);
                    com.bytedance.sdk.openadsdk.core.model.tU.Ry(tUVar);
                    return;
                }
                final com.bytedance.sdk.openadsdk.core.model.vv vvVar = ry.LbE().get(0);
                long pjf = vvVar.pjf();
                ISU.this.BOt.tU = pjf;
                boolean KN = com.bytedance.sdk.openadsdk.core.model.vv.KN(vvVar);
                if (vvVar.AK()) {
                    ISU.this.Ry(new com.bytedance.sdk.openadsdk.component.QlQ.tU(1, 100, vvVar, ry));
                } else if (KN) {
                    ISU.this.Ry(new com.bytedance.sdk.openadsdk.component.QlQ.tU(1, 100, vvVar, ry));
                    if (com.bytedance.sdk.openadsdk.core.model.vv.QlQ(vvVar)) {
                        ISU.this.Ry(vvVar, adSlot, false, ry);
                    } else {
                        ISU.this.Ry(vvVar, false, ry);
                    }
                } else {
                    if (com.bytedance.sdk.openadsdk.core.model.vv.QlQ(vvVar)) {
                        int AC = FtF.LbE().AC();
                        if (AC == 1 || AC == 3) {
                            ISU.this.BOt.tU = -1L;
                            ISU.this.BOt.Ry(3);
                            ISU.this.Ry(new com.bytedance.sdk.openadsdk.component.QlQ.tU(1, 100, vvVar, ry));
                            ISU.this.Ry(vvVar, adSlot, false, ry);
                            return;
                        }
                        ISU isu = ISU.this;
                        isu.Ry(vvVar, adSlot, !isu.BOt.Ry, ry);
                    } else if (FtF.LbE().jOT() == 1) {
                        ISU.this.BOt.tU = -1L;
                        ISU.this.BOt.Ry(3);
                        ISU.this.Ry(new com.bytedance.sdk.openadsdk.component.QlQ.tU(1, 100, vvVar, ry));
                        ISU.this.Ry(vvVar, false, ry);
                        return;
                    } else {
                        ISU isu2 = ISU.this;
                        isu2.Ry(vvVar, !isu2.BOt.Ry, ry);
                    }
                    if (ISU.this.BOt.Ry) {
                        com.bytedance.sdk.openadsdk.fzd.zJ.Ry(vvVar, tU.LbE());
                        if (pjf == 0) {
                            ISU.this.BOt.Ry(2);
                            ISU.this.Ry(new com.bytedance.sdk.openadsdk.component.QlQ.tU(1, 100, vvVar, ry));
                            return;
                        }
                        fzd.tU().postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.component.ISU.1.1
                            @Override // java.lang.Runnable
                            public void run() {
                                ISU.this.BOt.Ry(2);
                                ISU.this.Ry(new com.bytedance.sdk.openadsdk.component.QlQ.tU(1, 100, vvVar, ry));
                            }
                        }, pjf);
                    }
                }
            }
        });
    }

    public static ISU Ry(Context context) {
        return new ISU(context);
    }

    public void Ry(AdSlot adSlot, com.bytedance.sdk.openadsdk.common.KN kn2, int i10) {
        if (kn2 == null) {
            return;
        }
        if (i10 <= 0) {
            i10 = IronSourceConstants.BN_AUCTION_REQUEST;
        }
        this.KN = adSlot;
        this.BOt.Ry = !TextUtils.isEmpty(adSlot.getBidAdm());
        if (kn2 instanceof PAGAppOpenAdLoadListener) {
            this.ISU = (PAGAppOpenAdLoadListener) kn2;
        }
        this.QlQ = Ry(this.KN);
        this.jC = i10;
        this.BOt.Ry(MSB.tU());
        if (this.BOt.Ry || pjf.vIB().Gn(this.KN.getCodeId()) == 0) {
            tU(this.KN);
        }
        if (this.BOt.Ry) {
            return;
        }
        new qv(fzd.tU().getLooper(), this).sendEmptyMessageDelayed(1, i10);
        Ry();
    }

    private void Ry() {
        qi.tU(new com.bytedance.sdk.component.jC.jC("tryGetAppOpenAdFromCache") { // from class: com.bytedance.sdk.openadsdk.component.ISU.2
            @Override // java.lang.Runnable
            public void run() {
                int AC;
                com.bytedance.sdk.openadsdk.core.model.vv QlQ = ISU.this.zJ.QlQ(ISU.this.QlQ);
                if (QlQ == null) {
                    ISU.this.Ry(false);
                    return;
                }
                if (QlQ.MSB() == null) {
                    QlQ.Ry(ISU.this.KN);
                }
                boolean QlQ2 = com.bytedance.sdk.openadsdk.core.model.vv.QlQ(QlQ);
                if (QlQ.AK()) {
                    ISU.this.Ry(new com.bytedance.sdk.openadsdk.component.QlQ.tU(1, 101, QlQ, (com.bytedance.sdk.openadsdk.core.model.Ry) null));
                } else if (!QlQ2 && FtF.LbE().jOT() == 1) {
                    ISU.this.Ry(new com.bytedance.sdk.openadsdk.component.QlQ.tU(1, 101, QlQ, (com.bytedance.sdk.openadsdk.core.model.Ry) null));
                } else if (QlQ2 && ((AC = FtF.LbE().AC()) == 2 || AC == 3)) {
                    ISU.this.Ry(new com.bytedance.sdk.openadsdk.component.QlQ.tU(1, 101, QlQ, (com.bytedance.sdk.openadsdk.core.model.Ry) null));
                } else if (!ISU.this.zJ.tU(ISU.this.QlQ) && !ISU.this.zJ.LbE(ISU.this.QlQ)) {
                    ISU.this.Ry(true);
                } else {
                    if (pjf.vIB().Gn(ISU.this.KN.getCodeId()) == 0) {
                        ISU.this.zJ.ISU(ISU.this.QlQ);
                    }
                    if (QlQ2) {
                        if (!TextUtils.isEmpty(ISU.this.zJ.Ry(QlQ))) {
                            ISU.this.Ry(new com.bytedance.sdk.openadsdk.component.QlQ.tU(1, 101, QlQ, (com.bytedance.sdk.openadsdk.core.model.Ry) null));
                            return;
                        }
                        ISU.this.Ry(false);
                        com.bytedance.sdk.openadsdk.component.LbE.Ry.tU(QlQ);
                    } else if (ISU.this.zJ.tU(QlQ)) {
                        ISU.this.Ry(new com.bytedance.sdk.openadsdk.component.QlQ.tU(1, 101, QlQ, (com.bytedance.sdk.openadsdk.core.model.Ry) null));
                    } else {
                        ISU.this.Ry(false);
                        com.bytedance.sdk.openadsdk.component.LbE.Ry.tU(QlQ);
                    }
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Ry(boolean z10) {
        if (z10) {
            this.zJ.ISU(this.QlQ);
        }
        if (pjf.vIB().Gn(this.KN.getCodeId()) == 1) {
            tU(this.KN);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Ry(final com.bytedance.sdk.openadsdk.core.model.vv vvVar, AdSlot adSlot, final boolean z10, final com.bytedance.sdk.openadsdk.core.model.Ry ry) {
        this.zJ.Ry(vvVar, adSlot, this.BOt, new KN.zJ() { // from class: com.bytedance.sdk.openadsdk.component.ISU.3
            @Override // com.bytedance.sdk.openadsdk.component.KN.zJ
            public void Ry() {
                Log.d("TTAppOpenAdLoadManager", "preLoadSuccess: video load success");
                if (z10) {
                    ISU.this.QM = 4;
                    com.bytedance.sdk.openadsdk.component.QlQ.tU tUVar = new com.bytedance.sdk.openadsdk.component.QlQ.tU(1, 100, vvVar, ry);
                    tUVar.Ry(true);
                    ISU.this.Ry(tUVar);
                }
            }

            @Override // com.bytedance.sdk.openadsdk.component.KN.zJ
            public void Ry(int i10, String str) {
                if (z10) {
                    ISU.this.QM = 5;
                    ISU.this.Ry(new com.bytedance.sdk.openadsdk.component.QlQ.tU(2, 100, 10003, jC.Ry(10003)));
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Ry(final com.bytedance.sdk.openadsdk.core.model.vv vvVar, final boolean z10, final com.bytedance.sdk.openadsdk.core.model.Ry ry) {
        this.zJ.Ry(vvVar, this.BOt, new KN.tU() { // from class: com.bytedance.sdk.openadsdk.component.ISU.4
            @Override // com.bytedance.sdk.openadsdk.component.KN.tU
            public void Ry(com.bytedance.sdk.openadsdk.FtF.Ry.tU tUVar) {
                Log.d("TTAppOpenAdLoadManager", "preLoadSuccess: image load success");
                if (z10) {
                    ISU.this.QM = 4;
                    com.bytedance.sdk.openadsdk.component.QlQ.tU tUVar2 = new com.bytedance.sdk.openadsdk.component.QlQ.tU(1, 100, vvVar, ry);
                    tUVar2.Ry(true);
                    ISU.this.Ry(tUVar2);
                }
            }

            @Override // com.bytedance.sdk.openadsdk.component.KN.tU
            public void Ry() {
                Log.d("TTAppOpenAdLoadManager", "preLoadFail: image load fail");
                if (z10) {
                    ISU.this.QM = 5;
                    ISU.this.Ry(new com.bytedance.sdk.openadsdk.component.QlQ.tU(2, 100, 10003, jC.Ry(10003)));
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Ry(com.bytedance.sdk.openadsdk.component.QlQ.tU tUVar) {
        int zJ = tUVar.zJ();
        int LbE = tUVar.LbE();
        if (this.LbE.get()) {
            if (zJ == 1 && LbE == 100 && tUVar.tU()) {
                KN.Ry(FtF.Ry()).Ry(new com.bytedance.sdk.openadsdk.component.QlQ.Ry(this.QlQ, tUVar.QlQ(), tUVar.Ry()));
                if (this.jOT) {
                    return;
                }
                com.bytedance.sdk.openadsdk.component.LbE.Ry.Ry(tUVar.QlQ(), 1, this.BOt);
            }
        } else if (zJ != 1) {
            if (zJ == 2 || zJ == 3) {
                PAGAppOpenAdLoadListener pAGAppOpenAdLoadListener = this.ISU;
                if (pAGAppOpenAdLoadListener != null) {
                    pAGAppOpenAdLoadListener.onError(tUVar.KN(), tUVar.ISU());
                }
                this.LbE.set(true);
                if (zJ == 3) {
                    com.bytedance.sdk.openadsdk.component.LbE.Ry.Ry(this.QM, this.jC);
                }
            }
        } else {
            if (this.ISU != null) {
                this.ISU.onAdLoaded(new LbE(this.Ry, tUVar.QlQ(), LbE == 101, this.KN));
            }
            this.LbE.set(true);
            if (LbE == 101) {
                com.bytedance.sdk.openadsdk.component.LbE.Ry.Ry(tUVar.QlQ(), this.BOt.Ry().LbE());
            } else if (LbE == 100) {
                com.bytedance.sdk.openadsdk.component.LbE.Ry.Ry(tUVar.QlQ(), 0, this.BOt);
                this.jOT = true;
                if (this.BOt.Ry || com.bytedance.sdk.openadsdk.core.model.vv.KN(tUVar.QlQ())) {
                    return;
                }
                if (pjf.vIB().Gn(this.KN.getCodeId()) == 0) {
                    this.zJ.Ry(this.KN);
                } else {
                    this.zJ.Ry(new com.bytedance.sdk.openadsdk.component.QlQ.Ry(this.QlQ, tUVar.QlQ(), tUVar.Ry()));
                }
            }
        }
    }

    public int Ry(AdSlot adSlot) {
        try {
            return Integer.parseInt(adSlot.getCodeId());
        } catch (Throwable unused) {
            return 0;
        }
    }

    @Override // com.bytedance.sdk.component.utils.qv.Ry
    public void Ry(Message message) {
        if (message.what != 1 || this.LbE.get()) {
            return;
        }
        Ry(new com.bytedance.sdk.openadsdk.component.QlQ.tU(3, 102, (int) Sdk$SDKError.Reason.AD_LOAD_TOO_FREQUENTLY_VALUE, jC.Ry(Sdk$SDKError.Reason.AD_LOAD_TOO_FREQUENTLY_VALUE)));
    }
}
