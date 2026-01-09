package com.bytedance.sdk.openadsdk.activity;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import com.bytedance.sdk.component.utils.AC;
import com.bytedance.sdk.component.utils.qv;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.ApmHelper;
import com.bytedance.sdk.openadsdk.IListenerManager;
import com.bytedance.sdk.openadsdk.LbE.tU;
import com.bytedance.sdk.openadsdk.component.reward.Ry.jC;
import com.bytedance.sdk.openadsdk.component.reward.Ry.jOT;
import com.bytedance.sdk.openadsdk.component.reward.tU.ISU;
import com.bytedance.sdk.openadsdk.core.FtF;
import com.bytedance.sdk.openadsdk.core.fzd;
import com.bytedance.sdk.openadsdk.core.model.pIU;
import com.bytedance.sdk.openadsdk.core.model.vv;
import com.bytedance.sdk.openadsdk.utils.Gn;
import com.bytedance.sdk.openadsdk.utils.eJ;
import com.bytedance.sdk.openadsdk.utils.uV;
import com.bytedance.sdk.openadsdk.utils.yN;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;
/* loaded from: classes.dex */
public abstract class TTBaseVideoActivity extends TTBaseActivity implements qv.Ry, com.bytedance.sdk.openadsdk.core.yN.LbE.tU {
    private int AC;
    protected com.bytedance.sdk.openadsdk.AC.QlQ BOt;
    int KN;
    final qv LbE;
    int QM;
    protected IListenerManager QlQ;
    public final String Ry;
    boolean jC;
    private boolean jOT;
    com.bytedance.sdk.openadsdk.component.reward.Ry.Ry tU;
    private final AtomicBoolean yN;
    protected com.bytedance.sdk.openadsdk.component.reward.tU.tU zJ;

    public TTBaseVideoActivity() {
        String str;
        if (FtF()) {
            str = "rewarded_video";
        } else {
            str = "fullscreen_interstitial_ad";
        }
        this.Ry = str;
        this.LbE = new qv(Looper.getMainLooper(), this);
        this.jOT = false;
        this.AC = 0;
        this.QM = 1;
        this.yN = new AtomicBoolean(false);
        this.BOt = new com.bytedance.sdk.openadsdk.AC.QlQ() { // from class: com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity.2
            @Override // com.bytedance.sdk.openadsdk.AC.QlQ
            public void Ry() {
                TTBaseVideoActivity.this.fzd();
            }
        };
    }

    private boolean eJ() {
        if (this.tU.BOt.get() && this.tU.ISU) {
            return false;
        }
        if (!(this instanceof TTFullScreenExpressVideoActivity) && !(this instanceof TTRewardExpressVideoActivity)) {
            return true;
        }
        return this.tU.BOt.get();
    }

    private void ri() {
        this.zJ.Ry(this.BOt);
        this.KN = (int) this.tU.pIU.bi();
        pjf();
        zJ();
        if (this.tU.tU.Sp() != null && this.tU.tU.Sp().Ry() != null) {
            this.tU.tU.Sp().Ry().Ry(0L);
        }
    }

    private void vv() {
        setContentView(this.tU.MC);
        this.tU.MC.Ry(this.zJ);
        this.zJ.Ry(this, this.LbE);
        this.zJ.jOT();
    }

    public boolean ACI() {
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.core.yN.LbE.tU
    public View BOt() {
        return this.tU.pIU.gM();
    }

    public abstract boolean FtF();

    protected void ISU() {
        if (!ACI() || this.jOT) {
            return;
        }
        this.jOT = true;
        getWindow().getDecorView().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity.3
            @Override // java.lang.Runnable
            public void run() {
                TTBaseVideoActivity tTBaseVideoActivity = TTBaseVideoActivity.this;
                com.bytedance.sdk.openadsdk.component.reward.Ry.Ry ry = tTBaseVideoActivity.tU;
                com.bytedance.sdk.openadsdk.component.reward.Ry.KN kn2 = ry.iy;
                float[] Ry = ry.VgX.Ry(tTBaseVideoActivity.QM);
                TTBaseVideoActivity tTBaseVideoActivity2 = TTBaseVideoActivity.this;
                kn2.Ry(Ry, tTBaseVideoActivity2, tTBaseVideoActivity2.zJ);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.core.yN.LbE.tU
    public final void KN() {
        if (!this.yN.compareAndSet(false, true)) {
            return;
        }
        eJ.Ry("BVA", "invoke callback onShow, ".concat(String.valueOf(this)));
        QlQ();
    }

    @Override // com.bytedance.sdk.openadsdk.core.yN.LbE.tU
    public void QM() {
        this.tU.pIU.iy();
    }

    protected abstract void QlQ();

    protected abstract void Ry();

    /* JADX INFO: Access modifiers changed from: protected */
    public void Ry(Intent intent) {
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    public void finish() {
        super.finish();
        if (this.tU == null) {
            return;
        }
        if (Gn.QlQ()) {
            uV.tU((Activity) this);
        }
        if (pIU.ISU(this.tU.tU) && !this.tU.BOt.get()) {
            ApmHelper.reportCustomError("invalid finish", "playable", new RuntimeException());
        } else if (pIU.QlQ(this.tU.tU) && !this.tU.Gn.jC(jC.tU)) {
            ApmHelper.reportCustomError("invalid finish", "playable", new RuntimeException());
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.yN.LbE.tU
    public void jC() {
        com.bytedance.sdk.openadsdk.component.reward.tU.tU tUVar = this.zJ;
        if (tUVar == null) {
            return;
        }
        tUVar.yN();
    }

    @Override // com.bytedance.sdk.openadsdk.core.yN.LbE.tU
    public void jOT() {
        if (this.tU.fzd.getAndSet(true) && !pIU.zJ(this.tU.tU)) {
            return;
        }
        this.tU.f10822bi.Ry();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void kj() {
        this.LbE.removeMessages(400);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        com.bytedance.sdk.openadsdk.component.reward.Ry.Ry ry = this.tU;
        if (ry == null) {
            return;
        }
        ry.VgX.Ry();
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        com.bytedance.sdk.openadsdk.component.reward.tU.tU tUVar;
        if (this.tU != null && (tUVar = this.zJ) != null) {
            tUVar.pIU();
        } else {
            super.onBackPressed();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        com.bytedance.sdk.openadsdk.component.reward.Ry.Ry ry;
        super.onCreate(bundle);
        eJ.Ry("BVA", "onCreate ".concat(String.valueOf(this)));
        FtF.tU(getApplicationContext());
        if (!fzd.QlQ()) {
            finish();
            return;
        }
        vv Ry = com.bytedance.sdk.openadsdk.component.reward.Ry.tU.Ry(getIntent(), bundle, this);
        if (Ry == null) {
            finish();
            return;
        }
        com.bytedance.sdk.openadsdk.utils.tU.Ry(Ry);
        this.QM = Ry.il();
        Ry(Ry, bundle);
        if (bundle != null) {
            if (Ry.qm()) {
                this.yN.set(true);
            }
            if (Ry.BJ() && (ry = this.tU) != null) {
                ry.yN.set(true);
            }
            com.bytedance.sdk.openadsdk.component.reward.Ry.Ry ry2 = this.tU;
            if (ry2 != null) {
                ry2.f10822bi.ISU();
            }
        }
        try {
            vv();
            ri();
        } catch (Throwable th2) {
            AC.Ry("TTAD.BVA", "onCreate: ", th2);
            com.bytedance.sdk.openadsdk.fzd.zJ.tU();
            finish();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        eJ.Ry("BVA", "onDestroy ".concat(String.valueOf(this)));
        com.bytedance.sdk.openadsdk.component.reward.Ry.Ry ry = this.tU;
        if (ry != null && this.zJ != null) {
            if (ry.ZRY > 0 && ry.yN.get()) {
                String valueOf = String.valueOf(SystemClock.elapsedRealtime() - this.tU.ZRY);
                com.bytedance.sdk.openadsdk.component.reward.Ry.Ry ry2 = this.tU;
                com.bytedance.sdk.openadsdk.LbE.zJ.Ry(valueOf, ry2.tU, this.Ry, ry2.pIU.Ry());
                this.tU.ZRY = 0L;
            }
            this.tU.gM.tU();
            this.LbE.removeCallbacksAndMessages(null);
            this.zJ.kp();
            com.bytedance.sdk.openadsdk.pIU.tU.QlQ.Ry(this.tU.tU);
            com.bytedance.sdk.openadsdk.pIU.Ry.zJ.tU(this.tU.tU);
            final AdSlot MSB = this.tU.tU.MSB();
            if (!this.tU.pIU.qv() && MSB != null && TextUtils.isEmpty(MSB.getBidAdm())) {
                fzd.tU().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity.1
                    @Override // java.lang.Runnable
                    public void run() {
                        if (TTBaseVideoActivity.this.FtF()) {
                            com.bytedance.sdk.openadsdk.component.reward.AC.Ry(FtF.Ry()).Ry(MSB);
                        } else {
                            com.bytedance.sdk.openadsdk.component.reward.QlQ.Ry(FtF.Ry()).Ry(MSB);
                        }
                    }
                });
            }
            yN.Ry();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        eJ.Ry("BVA", "onPause ".concat(String.valueOf(this)));
        com.bytedance.sdk.openadsdk.component.reward.tU.tU tUVar = this.zJ;
        if (tUVar == null) {
            return;
        }
        tUVar.ri();
    }

    @Override // android.app.Activity
    protected void onRestart() {
        vv vvVar;
        super.onRestart();
        com.bytedance.sdk.openadsdk.component.reward.Ry.Ry ry = this.tU;
        if (ry != null && (vvVar = ry.tU) != null) {
            if (this.ISU && !vvVar.np() && !TextUtils.isEmpty(vv.Ry(this, vvVar))) {
                finish();
            }
            if (vvVar.np()) {
                vvVar.QlQ(false);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    public void onResume() {
        com.bytedance.sdk.openadsdk.component.reward.tU.tU tUVar;
        boolean z10;
        super.onResume();
        eJ.Ry("BVA", "onResume ".concat(String.valueOf(this)));
        if (this.tU != null && (tUVar = this.zJ) != null) {
            tUVar.FtF();
            com.bytedance.sdk.openadsdk.component.reward.Ry.Ry ry = this.tU;
            ry.nvZ = true;
            ry.VgX.tU(this.LbE);
            if (eJ()) {
                com.bytedance.sdk.openadsdk.component.reward.Ry.Ry ry2 = this.tU;
                ry2.xD.Ry(ry2.tU.GzA());
            }
            this.tU.NpP.kj();
            this.tU.f10827qi.kp();
            this.tU.Gn.yN();
            if (this.zJ.tU()) {
                this.tU.pIU.Ry(this.zJ);
                com.bytedance.sdk.openadsdk.component.reward.Ry.FtF ftF = this.tU.pIU;
                if (this.AC != 0) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                ftF.Ry(false, this, z10);
            }
            this.AC++;
            ISU();
            com.bytedance.sdk.openadsdk.component.reward.view.jC jCVar = this.tU.utO;
            if (jCVar != null) {
                jCVar.ISU();
            }
            this.tU.VgX.Ry(this.LbE);
            this.zJ.vv();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        com.bytedance.sdk.openadsdk.component.reward.Ry.Ry ry = this.tU;
        if (ry == null) {
            super.onSaveInstanceState(bundle);
            return;
        }
        if (ry.yN.get()) {
            this.tU.tU.jC(true);
        }
        if (this.yN.get()) {
            this.tU.tU.aY();
        }
        com.bytedance.sdk.openadsdk.component.reward.Ry.tU.Ry(this.tU, bundle);
        super.onSaveInstanceState(bundle);
    }

    @Override // android.app.Activity
    protected void onStart() {
        super.onStart();
        eJ.Ry("BVA", "onStart ".concat(String.valueOf(this)));
        com.bytedance.sdk.openadsdk.component.reward.Ry.Ry ry = this.tU;
        if (ry == null) {
            return;
        }
        ry.f10827qi.qi();
        com.bytedance.sdk.openadsdk.utils.zJ.Ry(this, this.tU.tU);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.app.Activity
    public void onStop() {
        super.onStop();
        eJ.Ry("BVA", "onStop ".concat(String.valueOf(this)));
        com.bytedance.sdk.openadsdk.component.reward.tU.tU tUVar = this.zJ;
        if (tUVar == null) {
            return;
        }
        tUVar.eJ();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z10) {
        jOT jot;
        super.onWindowFocusChanged(z10);
        com.bytedance.sdk.openadsdk.component.reward.Ry.Ry ry = this.tU;
        if (ry != null && (jot = ry.f10822bi) != null) {
            jot.tU(z10);
            this.tU.f10822bi.zJ(z10);
        }
        com.bytedance.sdk.openadsdk.component.reward.Ry.Ry ry2 = this.tU;
        if (ry2 != null) {
            com.bytedance.sdk.openadsdk.component.reward.tU.tU tUVar = ry2.sI;
            if (tUVar instanceof com.bytedance.sdk.openadsdk.component.reward.tU.KN) {
                ((com.bytedance.sdk.openadsdk.component.reward.tU.KN) tUVar).tU(z10);
            }
        }
    }

    protected abstract void pjf();

    /* JADX INFO: Access modifiers changed from: protected */
    public IListenerManager tU(int i10) {
        if (this.QlQ == null) {
            this.QlQ = IListenerManager.Stub.asInterface(com.bytedance.sdk.openadsdk.multipro.aidl.Ry.Ry().Ry(i10));
        }
        return this.QlQ;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void yN() {
        Message message = new Message();
        message.what = 400;
        if (FtF()) {
            Ry(10000);
        }
        this.LbE.sendMessageDelayed(message, 2000L);
    }

    protected void zJ() {
        if (pIU.zJ(this.tU.tU)) {
            Ry(false, tU.C0219tU.zJ);
            return;
        }
        com.bytedance.sdk.openadsdk.component.reward.tU.tU tUVar = this.zJ;
        if (tUVar != null) {
            tUVar.Ry(this.tU.NpP.KN());
            this.zJ.utO();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.yN.LbE.tU
    public void Ry(Bundle bundle) {
    }

    private void Ry(vv vvVar, Bundle bundle) {
        com.bytedance.sdk.openadsdk.component.reward.Ry.Ry ry = new com.bytedance.sdk.openadsdk.component.reward.Ry.Ry(this, this.LbE, vvVar, this, 0);
        this.tU = ry;
        com.bytedance.sdk.openadsdk.component.reward.Ry.tU.Ry(ry, getIntent(), bundle);
        Intent intent = getIntent();
        if (intent != null) {
            Ry(intent);
            vvVar.Ry(intent.getLongExtra("start_show_time", 0L));
        }
        if (bundle != null && this.tU.WI) {
            Ry();
        }
        com.bytedance.sdk.openadsdk.component.reward.tU.tU Ry = ISU.Ry(this.tU);
        this.zJ = Ry;
        com.bytedance.sdk.openadsdk.component.reward.Ry.Ry ry2 = this.tU;
        ry2.sI = Ry;
        yN.Ry(ry2);
        Objects.toString(this.zJ);
    }

    public void Ry(boolean z10, int i10) {
        Ry(z10, false, i10);
    }

    public void Ry(boolean z10, boolean z11, int i10) {
        com.bytedance.sdk.openadsdk.component.reward.tU.tU tUVar = this.zJ;
        if (tUVar == null) {
            return;
        }
        tUVar.Ry(z10, z11, false, i10);
    }

    @Override // com.bytedance.sdk.component.utils.qv.Ry
    public void Ry(Message message) {
        com.bytedance.sdk.openadsdk.component.reward.tU.tU tUVar = this.zJ;
        if (tUVar == null) {
            return;
        }
        tUVar.Ry(message);
    }

    @Override // com.bytedance.sdk.openadsdk.core.yN.LbE.tU
    public void AC() {
    }
}
