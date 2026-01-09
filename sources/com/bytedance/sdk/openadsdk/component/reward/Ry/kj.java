package com.bytedance.sdk.openadsdk.component.reward.Ry;

import android.os.SystemClock;
import android.view.View;
import android.widget.FrameLayout;
import com.bytedance.sdk.openadsdk.utils.uV;
import com.ironsource.b9;
import java.util.concurrent.atomic.AtomicBoolean;
/* loaded from: classes.dex */
public class kj {
    private boolean FtF;
    private volatile long ISU;
    private volatile long KN;
    private String QM;
    final com.bytedance.sdk.openadsdk.core.model.vv Ry;
    private com.bytedance.adsdk.ugeno.tU.zJ fzd;
    private volatile long jC;
    private final Ry tU;
    private com.bytedance.adsdk.ugeno.tU.zJ yN;
    private FrameLayout zJ;
    private final AtomicBoolean LbE = new AtomicBoolean(false);
    private final AtomicBoolean QlQ = new AtomicBoolean(false);
    private final AtomicBoolean BOt = new AtomicBoolean(false);
    private long jOT = 0;
    private long AC = 0;

    /* renamed from: kj  reason: collision with root package name */
    private String f10831kj = null;
    private boolean pjf = false;

    public kj(Ry ry) {
        this.tU = ry;
        this.Ry = ry.tU;
        this.QM = ry.QlQ;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void fzd() {
        com.bytedance.sdk.openadsdk.core.jOT.KN.Ry LlD;
        com.bytedance.sdk.openadsdk.core.model.vv vvVar = this.Ry;
        if (vvVar == null || (LlD = vvVar.LlD()) == null) {
            return;
        }
        com.bytedance.sdk.openadsdk.core.jOT.zJ.tU tUVar = new com.bytedance.sdk.openadsdk.core.jOT.zJ.tU(this.tU.f10823cm, this.Ry, LlD, this.QM, new com.bytedance.sdk.openadsdk.core.jOT.QlQ.tU() { // from class: com.bytedance.sdk.openadsdk.component.reward.Ry.kj.3
            @Override // com.bytedance.sdk.openadsdk.core.jOT.QlQ.tU
            public void Ry() {
            }

            @Override // com.bytedance.sdk.openadsdk.core.jOT.QlQ.zJ
            public void tU(String str) {
                kj kjVar = kj.this;
                com.bytedance.sdk.openadsdk.LbE.zJ.Ry(kjVar.Ry, true, kjVar.QM, "success", SystemClock.elapsedRealtime() - kj.this.AC, str, "endcard", 0, null);
            }

            @Override // com.bytedance.sdk.openadsdk.core.jOT.QlQ.zJ
            public void Ry(String str) {
                kj.this.AC = SystemClock.elapsedRealtime();
            }

            @Override // com.bytedance.sdk.openadsdk.core.jOT.QlQ.zJ
            public void Ry(int i10, String str, String str2) {
                kj.this.QlQ.set(false);
                kj kjVar = kj.this;
                com.bytedance.sdk.openadsdk.LbE.zJ.Ry(kjVar.Ry, true, kjVar.QM, b9.f.f23576e, SystemClock.elapsedRealtime() - kj.this.AC, str2, "endcard", i10, str);
            }

            @Override // com.bytedance.sdk.openadsdk.core.jOT.QlQ.tU
            public void Ry(int i10, String str) {
                kj.this.QlQ.set(false);
            }

            @Override // com.bytedance.sdk.openadsdk.core.jOT.QlQ.tU
            public void Ry(com.bytedance.adsdk.ugeno.tU.zJ<View> zJVar) {
                kj.this.fzd = zJVar;
                kj.this.QlQ.set(true);
            }
        });
        tUVar.Ry(new com.bytedance.sdk.openadsdk.core.jOT.QlQ.Ry() { // from class: com.bytedance.sdk.openadsdk.component.reward.Ry.kj.4
            @Override // com.bytedance.sdk.openadsdk.core.jOT.QlQ.Ry
            public String Ry() {
                return "overlay";
            }

            @Override // com.bytedance.sdk.openadsdk.core.jOT.QlQ.Ry
            public void tU() {
                kj.this.pjf = true;
                kj.this.tU.NpP.BOt().performClick();
            }
        });
        tUVar.Ry();
        tUVar.Ry(this.tU.NpP.BOt());
    }

    public boolean AC() {
        return this.LbE.get();
    }

    public void BOt() {
        com.bytedance.sdk.openadsdk.LbE.zJ.zJ(this.Ry, this.QM);
    }

    public void jOT() {
        com.bytedance.sdk.openadsdk.LbE.zJ.Ry(SystemClock.elapsedRealtime() - this.jC, this.Ry, this.QM);
    }

    public boolean yN() {
        return this.QlQ.get();
    }

    public void ISU() {
        BOt();
        QM();
        com.bytedance.adsdk.ugeno.tU.zJ zJVar = this.yN;
        if (zJVar != null) {
            this.zJ.addView(zJVar.QM(), new FrameLayout.LayoutParams(this.yN.qi(), this.yN.MSB()));
        }
    }

    public void KN() {
        this.jC = SystemClock.elapsedRealtime();
    }

    public boolean LbE() {
        return this.pjf;
    }

    public void QM() {
        if (this.jC <= 0 || this.ISU <= 0 || this.BOt.getAndSet(true)) {
            return;
        }
        com.bytedance.sdk.openadsdk.LbE.zJ.tU(this.ISU - this.jC, this.Ry, this.QM, this.f10831kj);
    }

    public void QlQ() {
        this.KN = SystemClock.elapsedRealtime();
        com.bytedance.sdk.openadsdk.LbE.zJ.Ry(this.Ry, this.QM);
    }

    public void jC() {
        com.bytedance.adsdk.ugeno.tU.zJ zJVar = this.fzd;
        if (zJVar != null) {
            this.zJ.addView(zJVar.QM(), new FrameLayout.LayoutParams(this.fzd.qi(), this.fzd.MSB()));
        }
    }

    public void zJ() {
        com.bytedance.sdk.openadsdk.core.jOT.KN.Ry UDz;
        com.bytedance.sdk.openadsdk.core.model.vv vvVar = this.Ry;
        if (vvVar == null || (UDz = vvVar.UDz()) == null) {
            return;
        }
        com.bytedance.sdk.openadsdk.core.jOT.zJ.tU tUVar = new com.bytedance.sdk.openadsdk.core.jOT.zJ.tU(this.tU.f10823cm, this.Ry, UDz, this.QM, new com.bytedance.sdk.openadsdk.core.jOT.QlQ.tU() { // from class: com.bytedance.sdk.openadsdk.component.reward.Ry.kj.1
            @Override // com.bytedance.sdk.openadsdk.core.jOT.QlQ.zJ
            public void Ry(String str) {
                kj.this.jOT = SystemClock.elapsedRealtime();
            }

            @Override // com.bytedance.sdk.openadsdk.core.jOT.QlQ.zJ
            public void tU(String str) {
                kj.this.f10831kj = str;
                kj kjVar = kj.this;
                com.bytedance.sdk.openadsdk.LbE.zJ.Ry(kjVar.Ry, false, kjVar.QM, "success", SystemClock.elapsedRealtime() - kj.this.jOT, str, "endcard", 0, null);
            }

            @Override // com.bytedance.sdk.openadsdk.core.jOT.QlQ.zJ
            public void Ry(int i10, String str, String str2) {
                kj.this.f10831kj = str2;
                kj.this.LbE.set(false);
                kj kjVar = kj.this;
                com.bytedance.sdk.openadsdk.LbE.zJ.Ry(kjVar.Ry, false, kjVar.QM, b9.f.f23576e, SystemClock.elapsedRealtime() - kj.this.jOT, str2, "endcard", i10, str);
            }

            @Override // com.bytedance.sdk.openadsdk.core.jOT.QlQ.tU
            public void Ry() {
                kj.this.QlQ();
            }

            @Override // com.bytedance.sdk.openadsdk.core.jOT.QlQ.tU
            public void Ry(int i10, String str) {
                kj.this.LbE.set(false);
                long elapsedRealtime = SystemClock.elapsedRealtime();
                kj kjVar = kj.this;
                com.bytedance.sdk.openadsdk.LbE.zJ.Ry(kjVar.Ry, kjVar.QM, elapsedRealtime - kj.this.KN, i10, str, (String) null);
            }

            @Override // com.bytedance.sdk.openadsdk.core.jOT.QlQ.tU
            public void Ry(com.bytedance.adsdk.ugeno.tU.zJ<View> zJVar) {
                kj.this.yN = zJVar;
                kj.this.LbE.set(true);
                kj.this.ISU = SystemClock.elapsedRealtime();
                if (kj.this.tU.f10827qi.utO()) {
                    View BOt = kj.this.tU.NpP.BOt();
                    if (BOt instanceof com.bytedance.sdk.openadsdk.core.QlQ.LbE) {
                        ((com.bytedance.sdk.openadsdk.core.QlQ.LbE) BOt).setImageResource(com.bytedance.sdk.component.utils.vv.LbE(kj.this.tU.cD, "tt_skip_btn"));
                    }
                }
                kj.this.fzd();
                kj.this.QM();
                kj kjVar = kj.this;
                com.bytedance.sdk.openadsdk.LbE.zJ.Ry(kjVar.Ry, kjVar.QM, kj.this.ISU - kj.this.KN);
            }
        });
        if (this.Ry.LlD() != null) {
            tUVar.Ry(new com.bytedance.sdk.openadsdk.core.jOT.QlQ.Ry() { // from class: com.bytedance.sdk.openadsdk.component.reward.Ry.kj.2
                @Override // com.bytedance.sdk.openadsdk.core.jOT.QlQ.Ry
                public String Ry() {
                    return "normal";
                }

                @Override // com.bytedance.sdk.openadsdk.core.jOT.QlQ.Ry
                public void tU() {
                }
            });
        }
        tUVar.Ry();
        tUVar.Ry(this.tU.NpP.BOt());
    }

    void tU() {
        this.zJ = (FrameLayout) this.tU.MC.findViewById(com.bytedance.sdk.openadsdk.utils.fzd.f10977kj);
    }

    public void Ry() {
        if (this.FtF) {
            return;
        }
        this.FtF = true;
        tU();
    }

    public void Ry(int i10) {
        uV.Ry((View) this.zJ, i10);
    }
}
