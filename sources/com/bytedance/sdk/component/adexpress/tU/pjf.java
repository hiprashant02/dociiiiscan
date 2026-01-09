package com.bytedance.sdk.component.adexpress.tU;

import android.content.Context;
import android.view.View;
import com.bytedance.sdk.component.adexpress.tU.BOt;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
/* loaded from: classes.dex */
public class pjf implements BOt {
    private AtomicBoolean KN = new AtomicBoolean(false);
    private yN LbE;
    private ScheduledFuture<?> QlQ;
    private Context Ry;
    private com.bytedance.sdk.component.adexpress.QlQ.Ry tU;
    private jC zJ;

    /* loaded from: classes.dex */
    private class Ry implements Runnable {
        BOt.Ry Ry;
        private int zJ;

        public Ry(int i10, BOt.Ry ry) {
            this.zJ = i10;
            this.Ry = ry;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.zJ == 1) {
                pjf.this.tU.Ry(true);
                pjf.this.Ry(this.Ry, 107, null);
            }
        }
    }

    public pjf(Context context, yN yNVar, com.bytedance.sdk.component.adexpress.QlQ.Ry ry, jC jCVar) {
        this.Ry = context;
        this.LbE = yNVar;
        this.zJ = jCVar;
        this.tU = ry;
        ry.Ry(this.zJ);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zJ() {
        try {
            ScheduledFuture<?> scheduledFuture = this.QlQ;
            if (scheduledFuture != null && !scheduledFuture.isCancelled()) {
                this.QlQ.cancel(false);
                this.QlQ = null;
            }
        } catch (Throwable unused) {
        }
    }

    public com.bytedance.sdk.component.adexpress.QlQ.Ry tU() {
        return this.tU;
    }

    @Override // com.bytedance.sdk.component.adexpress.tU.BOt
    public boolean Ry(final BOt.Ry ry) {
        int KN = this.LbE.KN();
        if (KN < 0) {
            Ry(ry, 107, "time is ".concat(String.valueOf(KN)));
        } else {
            this.QlQ = com.bytedance.sdk.component.adexpress.LbE.LbE.Ry(new Ry(1, ry), KN, TimeUnit.MILLISECONDS);
            this.tU.Ry(new ISU() { // from class: com.bytedance.sdk.component.adexpress.tU.pjf.1
                @Override // com.bytedance.sdk.component.adexpress.tU.ISU
                public void Ry(View view, fzd fzdVar) {
                    kj tU;
                    pjf.this.zJ();
                    if (ry.zJ() || (tU = ry.tU()) == null) {
                        return;
                    }
                    tU.Ry(pjf.this.tU, fzdVar);
                    ry.Ry(true);
                }

                @Override // com.bytedance.sdk.component.adexpress.tU.ISU
                public void Ry(int i10, String str) {
                    pjf.this.Ry(ry, i10, str);
                }
            });
        }
        return true;
    }

    @Override // com.bytedance.sdk.component.adexpress.tU.BOt
    public void Ry() {
        this.tU.LbE();
        zJ();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Ry(BOt.Ry ry, int i10, String str) {
        kj tU;
        if (ry.zJ() || this.KN.get()) {
            return;
        }
        zJ();
        this.LbE.QlQ().Ry(i10, str);
        if (ry.tU(this)) {
            ry.Ry(this);
        } else if (ry.zJ() || (tU = ry.tU()) == null) {
            return;
        } else {
            ry.Ry(true);
            tU.a_(i10);
        }
        this.KN.getAndSet(true);
    }
}
