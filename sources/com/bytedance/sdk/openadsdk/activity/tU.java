package com.bytedance.sdk.openadsdk.activity;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import c4.b;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.core.FtF;
import com.bytedance.sdk.openadsdk.core.QlQ.jC;
import com.bytedance.sdk.openadsdk.core.fzd;
import com.bytedance.sdk.openadsdk.core.model.pIU;
import com.bytedance.sdk.openadsdk.core.model.ri;
import com.bytedance.sdk.openadsdk.core.model.vv;
import com.bytedance.sdk.openadsdk.core.settings.pjf;
import com.bytedance.sdk.openadsdk.utils.AC;
import com.bytedance.sdk.openadsdk.utils.ISU;
import com.bytedance.sdk.openadsdk.utils.uV;
import com.bytedance.sdk.openadsdk.yN.jOT;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class tU {
    private static com.bytedance.sdk.openadsdk.Ry.QlQ.Ry tU;
    private static com.bytedance.sdk.openadsdk.Ry.zJ.tU zJ;
    private KN AC;
    private int ACI;
    private boolean BOt;
    private jC FtF;
    private int Gn;
    private final com.bytedance.sdk.openadsdk.AC.jC ISU;
    private com.bytedance.sdk.openadsdk.Ry.zJ.tU QM;
    private final vv QlQ;
    public AC Ry;
    private com.bytedance.sdk.openadsdk.component.reward.top.zJ eJ;
    private com.bytedance.sdk.openadsdk.core.QlQ.zJ fzd;
    private com.bytedance.sdk.openadsdk.Ry.QlQ.Ry jC;
    private Activity jOT;

    /* renamed from: kj  reason: collision with root package name */
    private com.bytedance.sdk.openadsdk.activity.zJ f10796kj;

    /* renamed from: kp  reason: collision with root package name */
    private AbstractC0224tU f10797kp;
    private boolean pIU;
    private com.bytedance.sdk.openadsdk.core.QlQ.zJ pjf;
    private boolean qv;

    /* renamed from: ri  reason: collision with root package name */
    private jOT f10798ri;
    private Runnable utO;
    private Bundle vv;
    private int yN;
    private final List<KN> LbE = new ArrayList();
    private final Bundle KN = new Bundle();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class LbE extends AbstractC0224tU {
        private int ISU;
        private final int KN;
        private boolean jC;

        public LbE(tU tUVar, vv vvVar, com.bytedance.sdk.openadsdk.component.reward.top.zJ zJVar) {
            super(tUVar, vvVar, zJVar);
            this.KN = FtF.LbE().VgX(String.valueOf(vvVar.UMT())).KN;
        }

        @Override // com.bytedance.sdk.openadsdk.activity.tU.AbstractC0224tU
        protected int Ry(vv vvVar) {
            return FtF.LbE().jOT(String.valueOf(vvVar.UMT()));
        }

        @Override // com.bytedance.sdk.openadsdk.activity.tU.AbstractC0224tU, android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            if (!this.jC && this.LbE <= this.ISU) {
                this.jC = true;
                KN vv = this.Ry.vv();
                if (vv instanceof com.bytedance.sdk.openadsdk.activity.QlQ) {
                    ((com.bytedance.sdk.openadsdk.activity.QlQ) vv).pIU();
                }
            }
            super.handleMessage(message);
            return true;
        }

        @Override // com.bytedance.sdk.openadsdk.activity.tU.AbstractC0224tU
        public void Ry(int i10) {
            boolean z10 = this.QlQ == 0;
            int i11 = this.LbE;
            super.Ry(i10);
            if (z10) {
                if (this.QlQ == 1) {
                    this.ISU = 3;
                } else {
                    this.ISU = (int) ((1.0f - (this.KN / 100.0f)) * this.zJ);
                }
            } else if (this.zJ < i11) {
                this.ISU = (int) ((1.0f - (this.KN / 100.0f)) * this.LbE);
            }
        }
    }

    /* loaded from: classes.dex */
    public static class QlQ {
        public boolean LbE;
        public boolean QlQ;
        public final Bundle Ry = new Bundle();
        public final int tU;
        public final com.bytedance.sdk.openadsdk.component.reward.Ry.Ry zJ;

        public QlQ(int i10, com.bytedance.sdk.openadsdk.component.reward.Ry.Ry ry) {
            this.tU = i10;
            this.zJ = ry;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class Ry extends AbstractC0224tU {
        public Ry(tU tUVar, vv vvVar, com.bytedance.sdk.openadsdk.component.reward.top.zJ zJVar) {
            super(tUVar, vvVar, zJVar);
        }

        @Override // com.bytedance.sdk.openadsdk.activity.tU.AbstractC0224tU
        protected int Ry(vv vvVar) {
            return FtF.LbE().vv(String.valueOf(vvVar.UMT()));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.bytedance.sdk.openadsdk.activity.tU$tU  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static abstract class AbstractC0224tU implements Handler.Callback {
        private boolean BOt;
        private final com.bytedance.sdk.openadsdk.component.reward.top.zJ ISU;
        private final Handler KN = new Handler(Looper.getMainLooper(), this);
        protected int LbE;
        private boolean QM;
        protected int QlQ;
        protected final tU Ry;
        private final Context jC;
        protected final vv tU;
        protected float zJ;

        public AbstractC0224tU(tU tUVar, vv vvVar, com.bytedance.sdk.openadsdk.component.reward.top.zJ zJVar) {
            this.Ry = tUVar;
            this.tU = vvVar;
            this.ISU = zJVar;
            this.jC = zJVar.getContext();
            this.LbE = Ry(vvVar);
        }

        private void LbE() {
            if (this.Ry.ri()) {
                this.ISU.showSkipButton();
                this.QM = true;
                return;
            }
            this.BOt = true;
            this.ISU.showCloseButton();
        }

        protected abstract int Ry(vv vvVar);

        public void Ry() {
            this.KN.removeMessages(this.QlQ);
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            int i10 = message.what;
            if (i10 == 1) {
                if (this.LbE > 0) {
                    com.bytedance.sdk.openadsdk.component.reward.top.zJ zJVar = this.ISU;
                    zJVar.setSkipText(this.LbE + "s");
                    int i11 = this.LbE - 1;
                    this.LbE = i11;
                    if (i11 >= 0) {
                        this.KN.removeMessages(message.what);
                        this.KN.sendEmptyMessageDelayed(message.what, 1000L);
                    }
                } else {
                    LbE();
                }
            } else if (i10 == 2) {
                if (this.LbE > 0) {
                    com.bytedance.sdk.openadsdk.component.reward.top.zJ zJVar2 = this.ISU;
                    zJVar2.setSkipText(this.LbE + "s");
                    int i12 = this.LbE - 1;
                    this.LbE = i12;
                    if (i12 >= 0) {
                        this.KN.removeMessages(message.what);
                        this.KN.sendEmptyMessageDelayed(message.what, 1000L);
                    }
                } else {
                    LbE();
                }
            }
            return true;
        }

        public void tU() {
            if (this.LbE >= 0 && !this.QM && !this.BOt) {
                this.KN.removeMessages(this.QlQ);
                this.KN.sendEmptyMessage(this.QlQ);
            }
        }

        public void zJ() {
            this.KN.removeMessages(this.QlQ);
        }

        public void Ry(int i10) {
            if (this.QM || this.BOt) {
                return;
            }
            float f10 = i10;
            this.zJ = f10;
            if (f10 > this.LbE) {
                if (this.QlQ == 0) {
                    this.QlQ = 1;
                }
            } else {
                this.QlQ = 2;
                this.LbE = (int) f10;
            }
            this.KN.removeCallbacksAndMessages(null);
            this.KN.sendEmptyMessage(this.QlQ);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class zJ implements Runnable {
        private final vv Ry;

        public zJ(vv vvVar) {
            this.Ry = vvVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.Ry.LqB()) {
                com.bytedance.sdk.openadsdk.component.reward.AC.Ry(FtF.Ry()).Ry(this.Ry.MSB());
            } else {
                com.bytedance.sdk.openadsdk.component.reward.QlQ.Ry(FtF.Ry()).Ry(this.Ry.MSB());
            }
        }
    }

    public tU(Activity activity, vv vvVar) {
        com.bytedance.sdk.openadsdk.core.model.Ry YTP;
        List<vv> LbE2;
        this.QlQ = vvVar;
        this.jOT = activity;
        this.ISU = new com.bytedance.sdk.openadsdk.AC.jC(activity.getApplicationContext());
        int i10 = 0;
        if ((vvVar instanceof ri) && (YTP = ((ri) vvVar).YTP()) != null) {
            boolean AC = YTP.AC();
            this.BOt = AC;
            if (AC) {
                if (!pjf.vIB().YUj()) {
                    this.BOt = false;
                }
                if (this.BOt && (LbE2 = YTP.LbE()) != null) {
                    for (vv vvVar2 : LbE2) {
                        this.LbE.add(Ry(this, vvVar2, i10));
                        this.Gn++;
                        i10++;
                    }
                }
            }
        }
        if (this.LbE.isEmpty() && !pIU.zJ(vvVar)) {
            this.LbE.add(Ry(this, vvVar, i10));
            i10++;
        }
        if (!pjf.vIB().fzd(String.valueOf(vvVar.UMT())) && !pIU.zJ(vvVar)) {
            if (Ry()) {
                this.Ry = ISU.Ry(activity, new ISU.Ry() { // from class: com.bytedance.sdk.openadsdk.activity.tU.1
                    @Override // com.bytedance.sdk.openadsdk.utils.ISU.Ry
                    public View Ry() {
                        if (tU.this.eJ != null) {
                            return tU.this.eJ.getCloseButton();
                        }
                        return null;
                    }

                    @Override // com.bytedance.sdk.openadsdk.utils.ISU.Ry
                    public void tU() {
                        if (tU.this.eJ != null) {
                            tU.this.eJ.setSkipInvisiable();
                        }
                    }
                });
                return;
            }
            return;
        }
        this.LbE.add(new com.bytedance.sdk.openadsdk.activity.zJ(this, vvVar, i10));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean ri() {
        if (this.LbE.isEmpty()) {
            return false;
        }
        List<KN> list = this.LbE;
        return list.get(list.size() - 1) instanceof com.bytedance.sdk.openadsdk.activity.zJ;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public KN vv() {
        return this.AC;
    }

    public void AC() {
        com.bytedance.sdk.openadsdk.Ry.QlQ.Ry ry = this.jC;
        if (ry != null) {
            ry.tU();
            return;
        }
        com.bytedance.sdk.openadsdk.Ry.zJ.tU tUVar = this.QM;
        if (tUVar != null) {
            tUVar.tU();
        }
    }

    public com.bytedance.sdk.openadsdk.AC.jC ACI() {
        return this.ISU;
    }

    public Bundle BOt() {
        return this.KN;
    }

    public void FtF() {
        this.pIU = true;
    }

    public int ISU() {
        return this.yN;
    }

    public com.bytedance.sdk.openadsdk.activity.Ry KN() {
        KN kn2;
        KN kn3 = this.AC;
        if (kn3 == null) {
            return null;
        }
        int i10 = kn3.QM;
        do {
            i10++;
            if (i10 >= this.LbE.size()) {
                return null;
            }
            kn2 = this.LbE.get(i10);
        } while (!(kn2 instanceof com.bytedance.sdk.openadsdk.activity.Ry));
        return (com.bytedance.sdk.openadsdk.activity.Ry) kn2;
    }

    public KN QM() {
        int i10;
        KN kn2 = this.AC;
        if (kn2 == null || (i10 = kn2.QM + 1) < 0 || i10 >= this.LbE.size()) {
            return null;
        }
        return this.LbE.get(i10);
    }

    public void QlQ(TTAdActivity tTAdActivity) {
        this.ACI = 6;
        int tU2 = tU();
        for (KN kn2 : this.LbE) {
            if (kn2.QM >= tU2) {
                kn2.kj();
            }
        }
        KN kn3 = this.AC;
        if (kn3 != null) {
            kn3.VgX();
        }
        KN kn4 = this.AC;
        if (kn4 != null && !kn4.vv()) {
            fzd.tU().post(new zJ(this.QlQ));
        }
        AbstractC0224tU abstractC0224tU = this.f10797kp;
        if (abstractC0224tU != null) {
            abstractC0224tU.zJ();
        }
        AC ac2 = this.Ry;
        if (ac2 != null) {
            ac2.zJ();
        }
        this.AC = null;
        this.jOT = null;
    }

    public boolean fzd() {
        return this.qv;
    }

    public com.bytedance.sdk.openadsdk.component.reward.top.zJ jC() {
        return this.eJ;
    }

    public void jOT() {
        com.bytedance.sdk.openadsdk.Ry.QlQ.Ry ry = this.jC;
        if (ry != null) {
            ry.onAdClicked();
            return;
        }
        com.bytedance.sdk.openadsdk.Ry.zJ.tU tUVar = this.QM;
        if (tUVar != null) {
            tUVar.onAdClicked();
        }
    }

    public void kj() {
        this.qv = true;
    }

    public boolean pjf() {
        return this.pIU;
    }

    public void yN() {
        if (pjf()) {
            return;
        }
        FtF();
        com.bytedance.sdk.openadsdk.Ry.QlQ.Ry ry = this.jC;
        if (ry != null) {
            ry.Ry();
        } else {
            com.bytedance.sdk.openadsdk.Ry.zJ.tU tUVar = this.QM;
            if (tUVar != null) {
                tUVar.Ry();
            }
        }
        Runnable runnable = this.utO;
        if (runnable != null) {
            runnable.run();
            this.utO = null;
        }
    }

    private static KN Ry(tU tUVar, vv vvVar, int i10) {
        boolean LqB = vvVar.LqB();
        AdSlot MSB = vvVar.MSB();
        if (MSB != null) {
            LqB = MSB.getDurationSlotType() == 7;
        }
        if (LqB) {
            return new com.bytedance.sdk.openadsdk.activity.QlQ(tUVar, vvVar, i10);
        }
        return new com.bytedance.sdk.openadsdk.activity.LbE(tUVar, vvVar, i10);
    }

    private void zJ(KN kn2, QlQ qlQ) {
        if (this.jOT == null) {
            return;
        }
        tU();
        if (kn2 == null) {
            KN kn3 = this.AC;
            int i10 = kn3 != null ? kn3.QM + 1 : 0;
            if (i10 < this.LbE.size()) {
                kn2 = this.LbE.get(i10);
            }
            if (kn2 == null) {
                Ry(this.AC);
                return;
            }
        }
        KN kn4 = this.AC;
        if (kn4 != null) {
            if (kn4 == kn2) {
                return;
            }
            kn4.QlQ(this.jOT);
            this.AC.zJ(this.jOT);
            View Ry2 = this.AC.Ry();
            if (Ry2 != null) {
                this.pjf.removeView(Ry2);
            }
            this.AC.kj();
            this.AC.BOt = false;
        }
        kn2.BOt = true;
        kn2.Ry(this.jOT, qlQ);
        View Ry3 = kn2.Ry();
        if (Ry3 != null) {
            ViewParent parent = Ry3.getParent();
            if (parent != null) {
                if (parent == this.pjf) {
                    Ry3.setVisibility(0);
                } else if (parent instanceof ViewGroup) {
                    ((ViewGroup) parent).removeView(Ry3);
                }
            }
            if (Ry3.getParent() == null) {
                this.pjf.addView(Ry3, new ViewGroup.LayoutParams(-1, -1));
            }
            if (this.jOT.getWindow().getContainer() == null) {
                this.jOT.setContentView(this.fzd);
            }
        }
        KN kn5 = this.AC;
        this.AC = kn2;
        Ry(kn5, kn2, qlQ);
    }

    public void LbE(TTAdActivity tTAdActivity) {
        this.ACI = 5;
        KN kn2 = this.AC;
        if (kn2 != null) {
            kn2.zJ(tTAdActivity);
        }
    }

    public void tU(TTAdActivity tTAdActivity) {
        this.ACI = 3;
        KN kn2 = this.AC;
        if (kn2 != null) {
            kn2.tU(tTAdActivity);
        }
        AbstractC0224tU abstractC0224tU = this.f10797kp;
        if (abstractC0224tU != null) {
            abstractC0224tU.tU();
        }
        AC ac2 = this.Ry;
        if (ac2 != null) {
            ac2.Ry();
        }
    }

    public void LbE() {
        KN kn2 = this.AC;
        if (kn2 != null) {
            kn2.FtF();
        }
    }

    public boolean Ry() {
        return this.BOt;
    }

    public void Ry(TTAdActivity tTAdActivity, Bundle bundle, com.bytedance.sdk.openadsdk.Ry.QlQ.Ry ry, com.bytedance.sdk.openadsdk.Ry.zJ.tU tUVar) {
        this.vv = bundle;
        this.ACI = 1;
        com.bytedance.sdk.openadsdk.core.QlQ.zJ zJVar = new com.bytedance.sdk.openadsdk.core.QlQ.zJ(tTAdActivity);
        this.fzd = zJVar;
        if (Build.VERSION.SDK_INT >= 35) {
            zJVar.setFitsSystemWindows(true);
        }
        com.bytedance.sdk.openadsdk.core.QlQ.zJ zJVar2 = new com.bytedance.sdk.openadsdk.core.QlQ.zJ(tTAdActivity);
        this.pjf = zJVar2;
        this.fzd.addView(zJVar2, new FrameLayout.LayoutParams(-1, -1));
        if (this.BOt) {
            this.f10798ri = new jOT(tTAdActivity);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, uV.zJ(tTAdActivity, 2.0f));
            layoutParams.gravity = 80;
            this.fzd.addView(this.f10798ri, layoutParams);
            jC jCVar = new jC(tTAdActivity);
            this.FtF = jCVar;
            jCVar.setTextColor(-1);
            this.FtF.setTextSize(15.0f);
            this.FtF.setShadowLayer(1.0f, 0.0f, 1.0f, -16777216);
            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-2, -2);
            layoutParams2.topMargin = uV.zJ(tTAdActivity, 60.0f);
            layoutParams2.rightMargin = uV.zJ(tTAdActivity, 16.0f);
            layoutParams2.gravity = 8388661;
            this.fzd.addView(this.FtF, layoutParams2);
            com.bytedance.sdk.openadsdk.component.reward.top.zJ zJVar3 = new com.bytedance.sdk.openadsdk.component.reward.top.zJ(tTAdActivity);
            this.eJ = zJVar3;
            this.fzd.addView(zJVar3, new FrameLayout.LayoutParams(-1, -2));
            this.eJ.Ry(this.QlQ);
            this.eJ.setShowDislike(true);
        }
        this.jC = ry;
        this.QM = tUVar;
        if (ry == null && bundle != null) {
            this.jC = tU;
            tU = null;
        }
        if (tUVar == null && bundle != null) {
            this.QM = zJ;
            zJ = null;
        }
        zJ(null, new QlQ(1, null));
    }

    public int tU() {
        KN kn2 = this.AC;
        if (kn2 != null) {
            return kn2.QM;
        }
        return -1;
    }

    public void tU(KN kn2, QlQ qlQ) {
        KN kn3 = this.AC;
        if (kn3 == null || kn3 == kn2) {
            if (kn3 != null && (kn3 instanceof com.bytedance.sdk.openadsdk.activity.Ry)) {
                final long jC = (kn3.kp() == null || this.AC.kp().pIU == null) ? 0L : this.AC.kp().pIU.jC();
                final int i10 = this.AC.QM + 1;
                long currentTimeMillis = System.currentTimeMillis();
                KN kn4 = this.AC;
                com.bytedance.sdk.openadsdk.LbE.zJ.Ry(currentTimeMillis, kn4.jC, kn4.b_(), "dislike_skip", new com.bytedance.sdk.openadsdk.fzd.zJ.Ry() { // from class: com.bytedance.sdk.openadsdk.activity.tU.2
                    @Override // com.bytedance.sdk.openadsdk.fzd.zJ.Ry
                    public JSONObject Ry() {
                        JSONObject jSONObject = new JSONObject();
                        try {
                            JSONObject jSONObject2 = new JSONObject();
                            JSONObject jSONObject3 = new JSONObject();
                            jSONObject3.put("ad_show_order", i10);
                            jSONObject2.put("pag_json_data", jSONObject3.toString());
                            jSONObject.put(IronSourceConstants.EVENTS_DURATION, jC);
                            jSONObject.put("ad_extra_data", jSONObject2);
                        } catch (Throwable unused) {
                        }
                        return jSONObject;
                    }
                });
            }
            zJ(KN(), qlQ);
        }
    }

    public com.bytedance.sdk.openadsdk.activity.zJ QlQ() {
        com.bytedance.sdk.openadsdk.activity.zJ zJVar = this.f10796kj;
        if (zJVar != null) {
            return zJVar;
        }
        KN kn2 = this.AC;
        int i10 = kn2 != null ? kn2.QM : -1;
        int size = this.LbE.size() - 1;
        while (true) {
            if (size <= i10) {
                break;
            }
            KN kn3 = this.LbE.get(size);
            if (kn3 instanceof com.bytedance.sdk.openadsdk.activity.zJ) {
                this.f10796kj = (com.bytedance.sdk.openadsdk.activity.zJ) kn3;
                break;
            }
            size--;
        }
        return this.f10796kj;
    }

    public void zJ(TTAdActivity tTAdActivity) {
        this.ACI = 4;
        KN kn2 = this.AC;
        if (kn2 != null) {
            kn2.QlQ(tTAdActivity);
        }
        AbstractC0224tU abstractC0224tU = this.f10797kp;
        if (abstractC0224tU != null) {
            abstractC0224tU.Ry();
        }
        AC ac2 = this.Ry;
        if (ac2 != null) {
            ac2.tU();
        }
    }

    public Activity zJ() {
        return this.jOT;
    }

    private void Ry(KN kn2, KN kn3, QlQ qlQ) {
        if (this.BOt) {
            boolean z10 = kn3 instanceof com.bytedance.sdk.openadsdk.activity.Ry;
            if (z10) {
                this.yN++;
                Ry(0.0f);
                if (this.f10797kp == null) {
                    if (kn3 instanceof com.bytedance.sdk.openadsdk.activity.LbE) {
                        this.f10797kp = new Ry(this, this.QlQ, this.eJ);
                    } else {
                        this.f10797kp = new LbE(this, this.QlQ, this.eJ);
                    }
                }
                int i10 = 0;
                for (int i11 = kn3.QM; i11 < this.LbE.size(); i11++) {
                    KN kn4 = this.LbE.get(i11);
                    if (kn4 instanceof com.bytedance.sdk.openadsdk.activity.zJ) {
                        break;
                    }
                    b Jl = kn4.jC.Jl();
                    i10 = Jl != null ? (int) (i10 + Jl.h()) : (int) (i10 + 10);
                }
                this.f10797kp.Ry(i10);
                AC ac2 = this.Ry;
                if (ac2 != null && kn2 == null) {
                    ac2.Ry(i10 * 1000);
                }
            } else if (kn3 instanceof com.bytedance.sdk.openadsdk.activity.zJ) {
                jOT jot = this.f10798ri;
                if (jot != null) {
                    uV.ISU(jot);
                    this.f10798ri = null;
                }
                com.bytedance.sdk.openadsdk.component.reward.top.zJ zJVar = this.eJ;
                if (zJVar != null) {
                    uV.ISU(zJVar);
                    uV.ISU(this.eJ.getITopLayout());
                    this.eJ = null;
                }
                AbstractC0224tU abstractC0224tU = this.f10797kp;
                if (abstractC0224tU != null) {
                    abstractC0224tU.zJ();
                }
                if (kn2 instanceof com.bytedance.sdk.openadsdk.activity.QlQ) {
                    ((com.bytedance.sdk.openadsdk.activity.QlQ) kn2).pIU();
                }
                AC ac3 = this.Ry;
                if (ac3 != null) {
                    ac3.zJ();
                }
            }
            if (z10) {
                this.FtF.setText(this.jOT.getString(com.bytedance.sdk.component.utils.vv.tU(FtF.Ry(), "tt_multiple_ad_indicator"), Integer.valueOf(kn3.QM + 1), Integer.valueOf(this.Gn)));
            } else {
                this.FtF.setVisibility(8);
            }
        }
        for (int i12 = kn2 != null ? kn2.QM : 0; i12 < this.LbE.size(); i12++) {
            this.LbE.get(i12).Ry(kn2, kn3, qlQ);
        }
        kn3.Ry(this.jOT, this.vv);
        int i13 = this.ACI;
        if (i13 == 2) {
            kn3.LbE(this.jOT);
        } else if (i13 == 3) {
            kn3.LbE(this.jOT);
            kn3.tU(this.jOT);
            kn3.tU(true);
        } else if (i13 == 4) {
            kn3.tU(false);
            kn3.QlQ(this.jOT);
        } else if (i13 == 5) {
            kn3.zJ(this.jOT);
        }
    }

    public void Ry(TTAdActivity tTAdActivity) {
        this.ACI = 2;
        KN kn2 = this.AC;
        if (kn2 != null) {
            kn2.LbE(tTAdActivity);
        }
    }

    public void Ry(boolean z10) {
        KN kn2 = this.AC;
        if (kn2 != null) {
            kn2.tU(z10);
        }
    }

    public void Ry(TTAdActivity tTAdActivity, Bundle bundle) {
        com.bytedance.sdk.openadsdk.Ry.QlQ.Ry ry = this.jC;
        if (ry != null) {
            tU = ry;
            return;
        }
        com.bytedance.sdk.openadsdk.Ry.zJ.tU tUVar = this.QM;
        if (tUVar != null) {
            zJ = tUVar;
        }
    }

    public void Ry(KN kn2, QlQ qlQ) {
        KN kn3 = this.AC;
        if (kn3 == null || kn3 == kn2) {
            zJ(null, qlQ);
        }
    }

    public void Ry(KN kn2) {
        Activity activity = this.jOT;
        if (activity != null) {
            activity.finish();
        }
    }

    public void Ry(KN kn2, boolean z10, boolean z11, boolean z12, int i10) {
        com.bytedance.sdk.openadsdk.activity.zJ QlQ2;
        KN kn3 = this.AC;
        if ((kn3 == null || kn3 == kn2) && (QlQ2 = QlQ()) != null) {
            QlQ qlQ = new QlQ(i10, kn2 != null ? kn2.kp() : null);
            qlQ.Ry.putBoolean("isSkip", z10);
            qlQ.Ry.putBoolean("force", z11);
            qlQ.Ry.putBoolean("isFromLandingPage", z12);
            zJ(QlQ2, qlQ);
        }
    }

    public void Ry(Activity activity) {
        KN kn2 = this.AC;
        if (kn2 != null) {
            kn2.Ry(activity);
        }
    }

    public void Ry(float f10) {
        jOT jot = this.f10798ri;
        if (jot == null) {
            return;
        }
        jot.setProgress(f10);
        int i10 = (f10 > 0.0f ? 1 : (f10 == 0.0f ? 0 : -1));
        if (i10 == 0 && this.f10798ri.getVisibility() == 0) {
            this.f10798ri.setVisibility(4);
        } else if (i10 <= 0 || this.f10798ri.getVisibility() == 0) {
        } else {
            this.f10798ri.setVisibility(0);
        }
    }

    public void Ry(int i10) {
        AbstractC0224tU abstractC0224tU = this.f10797kp;
        if (abstractC0224tU == null) {
            return;
        }
        if (i10 == 2) {
            abstractC0224tU.Ry();
            AC ac2 = this.Ry;
            if (ac2 != null) {
                ac2.tU();
            }
        } else if (i10 == 1) {
            abstractC0224tU.tU();
            AC ac3 = this.Ry;
            if (ac3 != null) {
                ac3.Ry();
            }
        }
    }

    public void Ry(final KN kn2, final boolean z10, final int i10, final String str, final int i11, final String str2) {
        Activity activity;
        if (!this.pIU) {
            this.utO = new Runnable() { // from class: com.bytedance.sdk.openadsdk.activity.tU.3
                @Override // java.lang.Runnable
                public void run() {
                    tU.this.Ry(kn2, z10, i10, str, i11, str2);
                }
            };
        } else if (fzd()) {
        } else {
            kj();
            if (this.jC == null || (activity = this.jOT) == null) {
                return;
            }
            activity.runOnUiThread(new Runnable() { // from class: com.bytedance.sdk.openadsdk.activity.tU.4
                @Override // java.lang.Runnable
                public void run() {
                    tU.this.jC.Ry(z10, i10, str, i11, str2);
                }
            });
            if (Ry()) {
                com.bytedance.sdk.openadsdk.LbE.zJ.Ry(System.currentTimeMillis(), kn2.jC, kn2.b_(), z10 ? "reward_success" : "reward_fail");
            }
        }
    }

    public void Ry(View view) {
        if (view.getParent() != null) {
            return;
        }
        view.setVisibility(4);
        this.pjf.addView(view, 0);
    }
}
