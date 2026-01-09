package com.bytedance.sdk.openadsdk.core.jOT.tU;

import android.content.Context;
import android.view.View;
import com.bytedance.sdk.component.adexpress.tU.BOt;
import com.bytedance.sdk.component.adexpress.tU.fzd;
import com.bytedance.sdk.component.adexpress.tU.jC;
import com.bytedance.sdk.component.adexpress.tU.kj;
import com.bytedance.sdk.component.adexpress.tU.yN;
import com.bytedance.sdk.component.utils.AC;
import com.bytedance.sdk.openadsdk.utils.qi;
import com.vungle.ads.internal.protos.Sdk$SDKError;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
/* loaded from: classes.dex */
public class ISU implements BOt {
    private ScheduledFuture<?> LbE;
    private AtomicBoolean QlQ = new AtomicBoolean(false);
    private Context Ry;
    private com.bytedance.sdk.openadsdk.core.jOT.LbE.zJ tU;
    private yN zJ;

    /* loaded from: classes.dex */
    private class Ry implements Runnable {
        BOt.Ry Ry;
        private int zJ;

        Ry(int i10, BOt.Ry ry) {
            this.zJ = i10;
            this.Ry = ry;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.zJ == 1) {
                ISU.this.tU.Ry(true);
                ISU isu = ISU.this;
                BOt.Ry ry = this.Ry;
                isu.Ry(ry, Sdk$SDKError.Reason.TPAT_RETRY_FAILED_VALUE, "real time out" + ISU.this.zJ.KN());
            }
        }
    }

    public ISU(Context context, com.bytedance.sdk.openadsdk.core.jOT.LbE.zJ zJVar, jC jCVar, yN yNVar) {
        this.Ry = context;
        this.tU = zJVar;
        this.zJ = yNVar;
        this.tU.Ry(jCVar);
    }

    @Override // com.bytedance.sdk.component.adexpress.tU.BOt
    public void Ry() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void tU() {
        try {
            ScheduledFuture<?> scheduledFuture = this.LbE;
            if (scheduledFuture == null || scheduledFuture.isCancelled()) {
                return;
            }
            this.LbE.cancel(false);
            this.LbE = null;
        } catch (Throwable th2) {
            AC.Ry("RenderInterceptor", "remove ugen time out task fail", th2.getMessage());
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.tU.BOt
    public boolean Ry(final BOt.Ry ry) {
        int KN = this.zJ.KN();
        if (KN < 0) {
            Ry(ry, Sdk$SDKError.Reason.TPAT_RETRY_FAILED_VALUE, "time is ".concat(String.valueOf(KN)));
        } else {
            this.LbE = qi.Ry().schedule(new Ry(1, ry), KN, TimeUnit.MILLISECONDS);
            this.tU.Ry(new com.bytedance.sdk.component.adexpress.tU.ISU() { // from class: com.bytedance.sdk.openadsdk.core.jOT.tU.ISU.1
                @Override // com.bytedance.sdk.component.adexpress.tU.ISU
                public void Ry(View view, fzd fzdVar) {
                    ISU.this.tU();
                    if (ry.zJ()) {
                        return;
                    }
                    com.bytedance.adsdk.ugeno.core.fzd fzdVar2 = new com.bytedance.adsdk.ugeno.core.fzd();
                    fzdVar2.Ry(0);
                    ((com.bytedance.sdk.openadsdk.core.jOT.LbE.Ry) ISU.this.zJ).iy().Ry(fzdVar2);
                    ISU.this.zJ.QlQ().BOt();
                    kj tU = ry.tU();
                    if (tU == null) {
                        return;
                    }
                    tU.Ry(ISU.this.tU, fzdVar);
                    ry.Ry(true);
                }

                @Override // com.bytedance.sdk.component.adexpress.tU.ISU
                public void Ry(int i10, String str) {
                    ISU.this.Ry(ry, i10, str);
                }
            });
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Ry(BOt.Ry ry, int i10, String str) {
        kj tU;
        if (ry.zJ() || this.QlQ.get()) {
            return;
        }
        tU();
        com.bytedance.adsdk.ugeno.core.fzd fzdVar = new com.bytedance.adsdk.ugeno.core.fzd();
        fzdVar.Ry(i10);
        fzdVar.Ry(str);
        ((com.bytedance.sdk.openadsdk.core.jOT.LbE.Ry) this.zJ).iy().Ry(fzdVar);
        if (ry.tU(this)) {
            ry.Ry(this);
        } else if (ry.zJ() || (tU = ry.tU()) == null) {
            return;
        } else {
            ry.Ry(true);
            tU.a_(i10);
        }
        this.QlQ.getAndSet(true);
    }
}
