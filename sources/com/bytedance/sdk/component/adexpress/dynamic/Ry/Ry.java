package com.bytedance.sdk.component.adexpress.dynamic.Ry;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.bytedance.sdk.component.adexpress.dynamic.LbE.KN;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicRootView;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.xD;
import com.bytedance.sdk.component.adexpress.tU.ISU;
import com.bytedance.sdk.component.adexpress.tU.LbE;
import com.bytedance.sdk.component.adexpress.tU.fzd;
import com.bytedance.sdk.component.adexpress.tU.jC;
import com.bytedance.sdk.component.adexpress.tU.jOT;
import com.bytedance.sdk.component.adexpress.tU.yN;
import com.bytedance.sdk.component.adexpress.theme.ThemeStatusBroadcastReceiver;
import com.bytedance.sdk.component.adexpress.zJ;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class Ry implements LbE<DynamicRootView>, jOT {
    private ScheduledFuture<?> ISU;
    private yN KN;
    private ISU LbE;
    private jC QlQ;
    private DynamicRootView Ry;
    private AtomicBoolean jC = new AtomicBoolean(false);
    private com.bytedance.sdk.component.adexpress.dynamic.QlQ.jC tU;
    private Context zJ;

    /* renamed from: com.bytedance.sdk.component.adexpress.dynamic.Ry.Ry$Ry  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    private class RunnableC0206Ry implements Runnable {
        private int tU;

        public RunnableC0206Ry(int i10) {
            this.tU = i10;
        }

        @Override // java.lang.Runnable
        public void run() {
            int i10;
            if (this.tU == 2) {
                if (Ry.this.tU instanceof com.bytedance.sdk.component.adexpress.dynamic.QlQ.ISU) {
                    i10 = 127;
                } else {
                    i10 = 117;
                }
                Ry.this.Ry.callBackRenderFail(i10, null);
            }
        }
    }

    public Ry(Context context, ThemeStatusBroadcastReceiver themeStatusBroadcastReceiver, boolean z10, com.bytedance.sdk.component.adexpress.dynamic.QlQ.jC jCVar, yN yNVar, com.bytedance.sdk.component.adexpress.dynamic.KN.Ry ry) {
        this.zJ = context;
        DynamicRootView dynamicRootView = new DynamicRootView(context, themeStatusBroadcastReceiver, z10, yNVar, ry);
        this.Ry = dynamicRootView;
        this.tU = jCVar;
        this.KN = yNVar;
        dynamicRootView.setRenderListener(this);
        this.KN = yNVar;
    }

    private boolean ISU() {
        DynamicRootView dynamicRootView = this.Ry;
        if (dynamicRootView == null || dynamicRootView.getChildCount() == 0) {
            return false;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void KN() {
        int i10;
        boolean z10;
        this.KN.QlQ().tU(zJ());
        JSONObject zJ = this.KN.zJ();
        if (!com.bytedance.sdk.component.adexpress.Ry.tU.tU.Ry(zJ)) {
            if (this.tU instanceof com.bytedance.sdk.component.adexpress.dynamic.QlQ.ISU) {
                i10 = 123;
            } else {
                i10 = 113;
            }
            DynamicRootView dynamicRootView = this.Ry;
            StringBuilder sb2 = new StringBuilder("data null is ");
            if (zJ == null) {
                z10 = true;
            } else {
                z10 = false;
            }
            sb2.append(z10);
            dynamicRootView.callBackRenderFail(i10, sb2.toString());
            return;
        }
        this.tU.Ry(new com.bytedance.sdk.component.adexpress.dynamic.KN.tU() { // from class: com.bytedance.sdk.component.adexpress.dynamic.Ry.Ry.2
            @Override // com.bytedance.sdk.component.adexpress.dynamic.KN.tU
            public void Ry(final com.bytedance.sdk.component.adexpress.dynamic.LbE.jC jCVar) {
                Ry.this.jC();
                Ry.this.KN.QlQ().zJ(Ry.this.zJ());
                Ry.this.Ry(jCVar);
                Ry.this.tU(jCVar);
                if (Looper.getMainLooper() == Looper.myLooper()) {
                    Ry.this.zJ(jCVar);
                } else {
                    new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.bytedance.sdk.component.adexpress.dynamic.Ry.Ry.2.1
                        @Override // java.lang.Runnable
                        public void run() {
                            Ry.this.zJ(jCVar);
                        }
                    });
                }
                if (Ry.this.Ry != null && jCVar != null) {
                    Ry.this.Ry.setBgColor(jCVar.Ry());
                    Ry.this.Ry.setBgMaterialCenterCalcColor(jCVar.tU());
                }
            }
        });
        this.tU.Ry(this.KN);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void jC() {
        try {
            ScheduledFuture<?> scheduledFuture = this.ISU;
            if (scheduledFuture != null && !scheduledFuture.isCancelled()) {
                this.ISU.cancel(false);
                this.ISU = null;
            }
        } catch (Throwable unused) {
        }
    }

    public DynamicRootView LbE() {
        return this.Ry;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void tU(com.bytedance.sdk.component.adexpress.dynamic.LbE.jC jCVar) {
        float f10;
        float f11;
        List<com.bytedance.sdk.component.adexpress.dynamic.LbE.jC> jOT;
        if (jCVar == null) {
            return;
        }
        List<com.bytedance.sdk.component.adexpress.dynamic.LbE.jC> jOT2 = jCVar.jOT();
        if (jOT2 == null || jOT2.size() <= 0) {
            f10 = 0.0f;
        } else {
            f10 = 0.0f;
            for (com.bytedance.sdk.component.adexpress.dynamic.LbE.jC jCVar2 : jOT2) {
                if (jCVar2.ISU() > jCVar.ISU() - jCVar2.QM() || (jOT = jCVar2.jOT()) == null || jOT.size() <= 0) {
                    f11 = 0.0f;
                } else {
                    f11 = 0.0f;
                    for (com.bytedance.sdk.component.adexpress.dynamic.LbE.jC jCVar3 : jOT) {
                        if (jCVar3.BOt().tU().equals("logo-union")) {
                            f11 = jCVar3.BOt().KN();
                            f10 = (((-f11) + jCVar.ISU()) - jCVar2.ISU()) + jCVar2.BOt().QlQ().Sp();
                        }
                    }
                }
                tU(jCVar2);
                if (f11 <= -15.0f) {
                    jCVar2.KN(jCVar2.QM() - f11);
                    jCVar2.LbE(jCVar2.ISU() + f11);
                    for (com.bytedance.sdk.component.adexpress.dynamic.LbE.jC jCVar4 : jCVar2.jOT()) {
                        jCVar4.LbE(jCVar4.ISU() - f11);
                    }
                }
            }
        }
        com.bytedance.sdk.component.adexpress.dynamic.LbE.jC AC = jCVar.AC();
        if (AC == null) {
            return;
        }
        jCVar.zJ(jCVar.KN() - AC.KN());
        jCVar.LbE(jCVar.ISU() - AC.ISU());
        if (f10 > 0.0f) {
            jCVar.LbE(jCVar.ISU() - f10);
            jCVar.KN(jCVar.QM() + f10);
            for (com.bytedance.sdk.component.adexpress.dynamic.LbE.jC jCVar5 : jCVar.jOT()) {
                jCVar5.LbE(jCVar5.ISU() + f10);
            }
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.tU.LbE
    public void Ry(ISU isu) {
        this.LbE = isu;
        int KN = this.KN.KN();
        if (KN < 0) {
            this.Ry.callBackRenderFail(this.tU instanceof com.bytedance.sdk.component.adexpress.dynamic.QlQ.ISU ? 127 : 117, "time is ".concat(String.valueOf(KN)));
            return;
        }
        this.ISU = com.bytedance.sdk.component.adexpress.LbE.LbE.Ry(new RunnableC0206Ry(2), KN, TimeUnit.MILLISECONDS);
        if (Looper.getMainLooper() == Looper.myLooper() && this.KN.QM() <= 0) {
            KN();
        } else {
            com.bytedance.sdk.component.utils.ISU.tU().postDelayed(new Runnable() { // from class: com.bytedance.sdk.component.adexpress.dynamic.Ry.Ry.1
                @Override // java.lang.Runnable
                public void run() {
                    Ry.this.KN();
                }
            }, this.KN.QM());
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.tU.LbE
    public int zJ() {
        return this.tU instanceof com.bytedance.sdk.component.adexpress.dynamic.QlQ.ISU ? 3 : 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zJ(com.bytedance.sdk.component.adexpress.dynamic.LbE.jC jCVar) {
        if (jCVar == null) {
            this.Ry.callBackRenderFail(this.tU instanceof com.bytedance.sdk.component.adexpress.dynamic.QlQ.ISU ? 123 : 113, "layoutUnit is null");
            return;
        }
        this.KN.QlQ().LbE(zJ());
        try {
            this.Ry.render(jCVar, zJ());
        } catch (Exception e10) {
            int i10 = this.tU instanceof com.bytedance.sdk.component.adexpress.dynamic.QlQ.ISU ? 128 : 118;
            DynamicRootView dynamicRootView = this.Ry;
            dynamicRootView.callBackRenderFail(i10, "exception is " + e10.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Ry(com.bytedance.sdk.component.adexpress.dynamic.LbE.jC jCVar) {
        List<com.bytedance.sdk.component.adexpress.dynamic.LbE.jC> jOT;
        if (jCVar == null || (jOT = jCVar.jOT()) == null || jOT.size() <= 0) {
            return;
        }
        Collections.sort(jOT, new Comparator<com.bytedance.sdk.component.adexpress.dynamic.LbE.jC>() { // from class: com.bytedance.sdk.component.adexpress.dynamic.Ry.Ry.3
            @Override // java.util.Comparator
            /* renamed from: Ry */
            public int compare(com.bytedance.sdk.component.adexpress.dynamic.LbE.jC jCVar2, com.bytedance.sdk.component.adexpress.dynamic.LbE.jC jCVar3) {
                KN QlQ = jCVar2.BOt().QlQ();
                KN QlQ2 = jCVar3.BOt().QlQ();
                if (QlQ != null && QlQ2 != null) {
                    if (QlQ.CD() >= QlQ2.CD()) {
                        return 1;
                    }
                    return -1;
                }
                return 0;
            }
        });
        for (com.bytedance.sdk.component.adexpress.dynamic.LbE.jC jCVar2 : jOT) {
            if (jCVar2 != null) {
                Ry(jCVar2);
            }
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.tU.LbE
    /* renamed from: Ry */
    public DynamicRootView QlQ() {
        return LbE();
    }

    private void Ry(View view) {
        if (view == null) {
            return;
        }
        if (view instanceof ViewGroup) {
            int i10 = 0;
            while (true) {
                ViewGroup viewGroup = (ViewGroup) view;
                if (i10 >= viewGroup.getChildCount()) {
                    break;
                }
                Ry(viewGroup.getChildAt(i10));
                i10++;
            }
        }
        if (view instanceof xD) {
            ((xD) view).tU();
        }
    }

    public void Ry(jC jCVar) {
        this.QlQ = jCVar;
    }

    @Override // com.bytedance.sdk.component.adexpress.tU.jOT
    public void Ry(fzd fzdVar) {
        if (this.jC.get()) {
            return;
        }
        this.jC.set(true);
        if (fzdVar.zJ() && ISU()) {
            this.Ry.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
            this.LbE.Ry(QlQ(), fzdVar);
            return;
        }
        this.LbE.Ry(fzdVar.jOT(), fzdVar.BOt());
    }

    public void tU() {
        Ry(QlQ());
    }

    @Override // com.bytedance.sdk.component.adexpress.tU.jOT
    public void Ry(View view, int i10, zJ zJVar) {
        jC jCVar = this.QlQ;
        if (jCVar != null) {
            jCVar.Ry(view, i10, zJVar);
        }
    }
}
