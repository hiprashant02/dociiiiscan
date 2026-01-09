package com.bytedance.sdk.openadsdk.component.reward.Ry;

import android.app.Activity;
import android.content.Context;
import android.content.IntentFilter;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import android.webkit.DownloadListener;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import com.bytedance.sdk.component.utils.HomeWatcherReceiver;
import com.bytedance.sdk.component.utils.qv;
import com.bytedance.sdk.openadsdk.core.model.pIU;
import com.bytedance.sdk.openadsdk.utils.DeviceUtils;
import com.bytedance.sdk.openadsdk.utils.uV;
import com.bytedance.sdk.openadsdk.vv.ISU;
import com.google.logging.type.LogSeverity;
import com.ironsource.b9;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.ironsource.x8;
import com.microsoft.identity.client.internal.MsalUtils;
import java.lang.ref.WeakReference;
import java.net.URLEncoder;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class QM implements Handler.Callback, com.bytedance.sdk.openadsdk.AC.ISU {
    private static final ISU.Ry BOt = new ISU.Ry() { // from class: com.bytedance.sdk.openadsdk.component.reward.Ry.QM.1
        @Override // com.bytedance.sdk.openadsdk.vv.ISU.Ry
        public void Ry(String str, String str2, Throwable th2) {
            com.bytedance.sdk.component.utils.AC.Ry(str, str2, th2);
        }
    };
    private final Activity AC;
    private ACI FtF;
    private boolean Gn;
    private boolean QM;
    private HomeWatcherReceiver eJ;
    private final String fzd;
    private boolean jC;
    private volatile boolean jOT;

    /* renamed from: kj  reason: collision with root package name */
    private final Ry f10819kj;

    /* renamed from: kp  reason: collision with root package name */
    private com.bytedance.sdk.openadsdk.vv.jC f10820kp;
    private boolean pIU;
    private volatile boolean qv;
    private boolean utO;
    private com.bytedance.sdk.openadsdk.core.widget.jOT vv;
    private final com.bytedance.sdk.openadsdk.core.model.vv yN;
    protected final AtomicBoolean Ry = new AtomicBoolean(false);
    private final Handler pjf = new Handler(this);
    boolean tU = false;
    boolean zJ = false;
    long LbE = 0;
    int QlQ = 0;
    int KN = 0;
    int ISU = 0;
    private int ACI = 1;

    /* renamed from: ri  reason: collision with root package name */
    private boolean f10821ri = true;
    private final com.bytedance.sdk.openadsdk.AC.LbE VgX = new com.bytedance.sdk.openadsdk.AC.LbE() { // from class: com.bytedance.sdk.openadsdk.component.reward.Ry.QM.8
        @Override // com.bytedance.sdk.openadsdk.AC.LbE
        public void Ry(int i10) {
        }

        @Override // com.bytedance.sdk.openadsdk.AC.LbE
        public void Ry() {
            if (!QM.this.f10819kj.f10823cm.isFinishing() && QM.this.f10819kj.tU.poV() && pIU.pjf(QM.this.f10819kj.tU)) {
                QM.this.pjf.removeMessages(LogSeverity.EMERGENCY_VALUE);
                QM.this.pjf.sendMessage(QM.Ry(1, 0));
            }
        }

        @Override // com.bytedance.sdk.openadsdk.AC.LbE
        public void tU() {
        }
    };

    public QM(Ry ry) {
        this.jC = true;
        this.f10819kj = ry;
        this.AC = ry.f10823cm;
        this.fzd = ry.QlQ;
        com.bytedance.sdk.openadsdk.core.model.vv vvVar = ry.tU;
        this.yN = vvVar;
        this.jC = pIU.ISU(vvVar);
    }

    private void eJ() {
        if (!this.jC) {
            return;
        }
        this.vv = (com.bytedance.sdk.openadsdk.core.widget.jOT) this.f10819kj.MC.findViewById(com.bytedance.sdk.openadsdk.utils.fzd.Vr);
    }

    private boolean kp() {
        if (this.vv == null) {
            return false;
        }
        if (this.yN.poV() && pIU.ACI(this.yN)) {
            this.vv.tU(this.yN, this.ACI);
            return true;
        }
        this.vv.zJ();
        return false;
    }

    private String pIU() {
        String str;
        String str2;
        String utO = com.bytedance.sdk.openadsdk.core.FtF.LbE().utO();
        if (!TextUtils.isEmpty(utO) && this.yN.XXD() != null) {
            String tU = this.yN.XXD().tU();
            double LbE = this.yN.XXD().LbE();
            int QlQ = this.yN.XXD().QlQ();
            if (this.yN.FBi() != null && !TextUtils.isEmpty(this.yN.FBi().Ry())) {
                str = this.yN.FBi().Ry();
            } else {
                str = "";
            }
            String FKK = this.yN.FKK();
            String zJ = this.yN.XXD().zJ();
            String Ry = this.yN.XXD().Ry();
            String tU2 = this.yN.XXD().tU();
            String ka2 = this.yN.ka();
            StringBuilder sb2 = new StringBuilder();
            sb2.append("appname=");
            sb2.append(URLEncoder.encode(tU));
            sb2.append("&stars=");
            sb2.append(LbE);
            sb2.append("&comments=");
            sb2.append(QlQ);
            sb2.append("&icon=");
            sb2.append(URLEncoder.encode(str));
            sb2.append("&downloading=true&id=");
            sb2.append(URLEncoder.encode(FKK));
            sb2.append("&packageName=");
            sb2.append(URLEncoder.encode(zJ));
            sb2.append("&downloadUrl=");
            sb2.append(URLEncoder.encode(Ry));
            sb2.append("&name=");
            sb2.append(URLEncoder.encode(tU2));
            sb2.append("&orientation=");
            if (this.ACI == 1) {
                str2 = b9.h.D;
            } else {
                str2 = b9.h.C;
            }
            sb2.append(str2);
            sb2.append("&apptitle=");
            sb2.append(URLEncoder.encode(ka2));
            return utO + MsalUtils.QUERY_STRING_SYMBOL + ((Object) sb2);
        }
        return utO;
    }

    private static com.bytedance.sdk.openadsdk.vv.LbE ri() {
        String KN = com.bytedance.sdk.openadsdk.common.tU.KN();
        KN.hashCode();
        char c10 = 65535;
        switch (KN.hashCode()) {
            case 1653:
                if (KN.equals("2g")) {
                    c10 = 0;
                    break;
                }
                break;
            case 1684:
                if (KN.equals(x8.f28356a)) {
                    c10 = 1;
                    break;
                }
                break;
            case 1715:
                if (KN.equals("4g")) {
                    c10 = 2;
                    break;
                }
                break;
            case 1746:
                if (KN.equals("5g")) {
                    c10 = 3;
                    break;
                }
                break;
            case 3649301:
                if (KN.equals(x8.f28357b)) {
                    c10 = 4;
                    break;
                }
                break;
        }
        switch (c10) {
            case 0:
                return com.bytedance.sdk.openadsdk.vv.LbE.TYPE_2G;
            case 1:
                return com.bytedance.sdk.openadsdk.vv.LbE.TYPE_3G;
            case 2:
                return com.bytedance.sdk.openadsdk.vv.LbE.TYPE_4G;
            case 3:
                return com.bytedance.sdk.openadsdk.vv.LbE.TYPE_5G;
            case 4:
                return com.bytedance.sdk.openadsdk.vv.LbE.TYPE_WIFI;
            default:
                return com.bytedance.sdk.openadsdk.vv.LbE.TYPE_UNKNOWN;
        }
    }

    static /* synthetic */ com.bytedance.sdk.openadsdk.vv.LbE vv() {
        return ri();
    }

    public void AC() {
        if (!this.jC) {
            return;
        }
        com.bytedance.sdk.openadsdk.vv.jC jCVar = this.f10820kp;
        if (jCVar != null) {
            jCVar.zJ(false);
        }
        this.pjf.removeMessages(900);
    }

    public com.bytedance.sdk.openadsdk.vv.jC ACI() {
        return this.f10820kp;
    }

    public int BOt() {
        return this.QlQ;
    }

    public boolean FtF() {
        com.bytedance.sdk.openadsdk.core.widget.jOT jot = this.vv;
        if (jot != null && jot.isShown()) {
            return true;
        }
        return false;
    }

    public void ISU() {
        int i10;
        if (!this.jC || this.vv.isShown()) {
            return;
        }
        com.bytedance.sdk.openadsdk.core.widget.jOT jot = this.vv;
        if (jot != null) {
            jot.tU(this.yN, this.ACI);
            if (this.f10819kj.f10827qi.BOt() != null) {
                i10 = this.f10819kj.f10827qi.BOt().getProgress();
            } else {
                i10 = 0;
            }
            this.vv.setProgress(i10);
        }
        com.bytedance.sdk.openadsdk.vv.jC jCVar = this.f10820kp;
        if (jCVar != null) {
            jCVar.iy();
        }
    }

    public int QM() {
        return this.KN;
    }

    public com.bytedance.sdk.openadsdk.AC.LbE fzd() {
        return this.VgX;
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        com.bytedance.sdk.openadsdk.core.widget.jOT jot;
        ACI aci;
        int i10 = message.what;
        if (i10 == 900) {
            if (!this.jOT || !pIU.ACI(this.f10819kj.tU)) {
                return true;
            }
            int i11 = message.arg1;
            if (i11 > 0) {
                this.f10819kj.xD.LbE(true);
                int tU = this.f10819kj.Gn.tU(i11);
                if (tU == i11) {
                    this.f10819kj.xD.Ry(String.valueOf(i11), null);
                } else if (tU > 0) {
                    this.f10819kj.xD.Ry(String.valueOf(i11), String.format(com.bytedance.sdk.component.utils.vv.Ry(this.f10819kj.f10823cm.getApplicationContext(), "tt_skip_ad_time_text"), Integer.valueOf(tU)));
                } else if (pIU.jC(this.yN) && !kj()) {
                    this.f10819kj.xD.Ry(String.valueOf(i11), com.bytedance.sdk.component.utils.vv.Ry(this.f10819kj.f10823cm.getApplicationContext(), "tt_reward_screen_skip_tx"));
                    this.f10819kj.xD.QlQ(true);
                } else {
                    this.f10819kj.vv.set(true);
                    this.f10819kj.sI.kj();
                }
                Message obtain = Message.obtain();
                obtain.what = 900;
                obtain.arg1 = i11 - 1;
                this.pjf.sendMessageDelayed(obtain, 1000L);
                QlQ(i11);
            } else {
                if (pIU.jC(this.yN) && (!pIU.pIU(this.yN) || !this.f10819kj.Gn.ISU())) {
                    this.f10819kj.xD.zJ();
                    this.f10819kj.xD.QlQ(true);
                } else {
                    this.f10819kj.xD.LbE(false);
                    this.f10819kj.vv.set(true);
                    this.f10819kj.sI.kj();
                }
                if (!this.QM) {
                    this.Gn = true;
                }
            }
            this.f10819kj.f10830wb.fzd();
        } else if (i10 != 800 || ((jot = this.vv) != null && (!jot.isShown() || this.vv.LbE()))) {
            return true;
        } else {
            JSONObject jSONObject = new JSONObject();
            long j10 = 0;
            try {
                jSONObject.put("remove_loading_page_type", message.arg1);
                int i12 = message.arg2;
                if (i12 != 0) {
                    jSONObject.put("remove_loading_page_reason", i12);
                }
                String AC = pIU.AC(this.yN);
                Ry ry = this.f10819kj;
                if (ry != null && (aci = ry.f10827qi) != null) {
                    String Gn = aci.Gn();
                    if (!TextUtils.isEmpty(Gn)) {
                        AC = Gn;
                    }
                }
                jSONObject.put("playable_url", AC);
                com.bytedance.sdk.openadsdk.core.widget.jOT jot2 = this.vv;
                if (jot2 != null) {
                    j10 = jot2.getDisplayDuration();
                }
                jSONObject.put(IronSourceConstants.EVENTS_DURATION, j10);
            } catch (JSONException e10) {
                com.bytedance.sdk.component.utils.AC.Ry("TTAD.RFPM", "handleMessage json error", e10);
            }
            Ry ry2 = this.f10819kj;
            com.bytedance.sdk.openadsdk.LbE.zJ.Ry(ry2.tU, ry2.QlQ, "remove_loading_page", jSONObject, j10);
            this.pjf.removeMessages(LogSeverity.EMERGENCY_VALUE);
            if (!this.AC.isFinishing()) {
                this.f10819kj.Gn.QlQ();
            }
        }
        return true;
    }

    public boolean jC() {
        return this.jOT;
    }

    public void jOT() {
        if (this.jC && this.f10820kp != null && uV.LbE(this.f10819kj.f10827qi.BOt())) {
            this.f10820kp.zJ(true);
        }
    }

    public boolean kj() {
        return this.qv;
    }

    public boolean pjf() {
        return this.Gn;
    }

    public void yN() {
        if (!this.jC) {
            return;
        }
        this.pjf.removeMessages(900);
        this.pjf.removeMessages(600);
    }

    public void KN() {
        com.bytedance.sdk.openadsdk.vv.jC jCVar;
        com.bytedance.sdk.openadsdk.utils.AC ac2;
        if (this.jC) {
            if (!pIU.jC(this.yN) && this.vv.isShown() && (ac2 = this.f10819kj.jM) != null) {
                ac2.Ry(QM() * 1000);
            }
            if (pIU.vv(this.yN) && this.vv.isShown()) {
                Ry ry = this.f10819kj;
                ry.uV.tU(ry.sI);
            }
            com.bytedance.sdk.openadsdk.core.widget.jOT jot = this.vv;
            if (jot != null) {
                jot.zJ();
            }
            if (this.Ry.getAndSet(true)) {
                return;
            }
            if (this.f10819kj.f10827qi.NpP() && (jCVar = this.f10820kp) != null) {
                jCVar.Ry(1);
            }
            if (pIU.ISU(this.yN) && pIU.pIU(this.yN)) {
                ACI aci = this.f10819kj.f10827qi;
                if (aci != null && !aci.NpP()) {
                    int i10 = !this.f10819kj.f10827qi.ACI() ? 2 : 3;
                    com.bytedance.sdk.openadsdk.vv.jC jCVar2 = this.f10820kp;
                    if (jCVar2 != null) {
                        jCVar2.Ry(i10);
                    }
                    if (pIU.ACI(this.f10819kj.tU)) {
                        Ry ry2 = this.f10819kj;
                        int i11 = ry2.KN;
                        com.bytedance.sdk.openadsdk.core.model.vv vvVar = ry2.tU;
                        Ry(i11, vvVar, vvVar.LqB());
                        QlQ();
                        this.f10819kj.f10830wb.jOT();
                    }
                    this.f10819kj.uV.Ry(false);
                    this.f10819kj.f10827qi.uV();
                    this.qv = true;
                    this.f10819kj.xD.zJ(false);
                    this.f10819kj.kV.Ry(true);
                    this.f10819kj.HVo = true;
                    if (pIU.vv(this.yN)) {
                        this.pjf.removeMessages(900);
                        this.f10819kj.xD.LbE(false);
                        qv qvVar = this.f10819kj.YrO;
                        if (qvVar != null) {
                            qvVar.removeMessages(1);
                            this.f10819kj.YrO.sendEmptyMessageDelayed(600, 1000L);
                        }
                    }
                    com.bytedance.sdk.openadsdk.vv.jC jCVar3 = this.f10820kp;
                    if (jCVar3 != null) {
                        jCVar3.zJ(true);
                        return;
                    }
                    return;
                }
                Ry ry3 = this.f10819kj;
                ry3.uV.Ry(ry3.sI);
            }
        }
    }

    public void LbE() {
        if (this.jC) {
            try {
                HomeWatcherReceiver homeWatcherReceiver = new HomeWatcherReceiver();
                this.eJ = homeWatcherReceiver;
                homeWatcherReceiver.Ry(new HomeWatcherReceiver.Ry() { // from class: com.bytedance.sdk.openadsdk.component.reward.Ry.QM.7
                    @Override // com.bytedance.sdk.component.utils.HomeWatcherReceiver.Ry
                    public void Ry() {
                        QM.this.zJ = true;
                    }

                    @Override // com.bytedance.sdk.component.utils.HomeWatcherReceiver.Ry
                    public void tU() {
                        QM.this.zJ = true;
                    }
                });
                this.AC.getApplicationContext().registerReceiver(this.eJ, new IntentFilter("android.intent.action.CLOSE_SYSTEM_DIALOGS"));
            } catch (Throwable unused) {
            }
        }
    }

    public void QlQ() {
        if (this.jC && this.LbE <= 0) {
            this.LbE = System.currentTimeMillis();
            Handler handler = this.pjf;
            handler.sendMessage(handler.obtainMessage(900, QM(), 0));
            zJ(true);
        }
    }

    public void tU(int i10) {
        if (this.jC) {
            if (i10 == 5) {
                this.QM = true;
                if (pIU.pIU(this.yN)) {
                    this.pjf.removeMessages(900);
                    this.f10819kj.YrO.sendEmptyMessage(600);
                }
            }
            this.pjf.sendMessage(Ry(i10, 0));
        }
    }

    public void zJ() {
        if (this.jC && !this.utO) {
            this.utO = true;
            zJ(false);
            Ry(this.AC.getApplicationContext());
            com.bytedance.sdk.openadsdk.vv.jC jCVar = this.f10820kp;
            if (jCVar != null) {
                jCVar.xD();
            }
            this.pjf.removeCallbacksAndMessages(null);
            DeviceUtils.AudioInfoReceiver.tU(this);
        }
    }

    public static Message Ry(int i10, int i11) {
        Message obtain = Message.obtain();
        obtain.what = LogSeverity.EMERGENCY_VALUE;
        obtain.arg1 = i10;
        if (i10 == 3) {
            obtain.arg2 = i11;
        }
        return obtain;
    }

    public int LbE(int i10) {
        return this.ISU - (this.KN - i10);
    }

    public void QlQ(int i10) {
        this.QlQ = i10 - 1;
    }

    public void Ry() {
        if (this.jC && !this.pIU) {
            this.pIU = true;
            Ry ry = this.f10819kj;
            this.FtF = ry.f10827qi;
            this.ACI = ry.FBi;
            eJ();
            if (pIU.ISU(this.yN)) {
                DeviceUtils.AudioInfoReceiver.Ry(this);
            }
            if (kp() && pIU.ACI(this.yN) && pIU.pjf(this.yN)) {
                Handler handler = this.pjf;
                handler.sendMessageDelayed(handler.obtainMessage(LogSeverity.EMERGENCY_VALUE, 2, pIU.Ry(2)), pIU.ri(this.yN) * 1000);
            }
        }
    }

    public void LbE(boolean z10) {
        com.bytedance.sdk.openadsdk.vv.jC jCVar;
        if (this.jC && (jCVar = this.f10820kp) != null) {
            jCVar.zJ(z10);
        }
    }

    public void QlQ(boolean z10) {
        com.bytedance.sdk.openadsdk.vv.jC jCVar;
        if (this.jC && (jCVar = this.f10820kp) != null) {
            jCVar.Ry(z10);
        }
    }

    public void tU() {
        if (this.jC && !this.Ry.getAndSet(true)) {
            this.FtF.xD();
            if (pIU.jC(this.yN)) {
                this.FtF.ISU();
            }
        }
    }

    public void zJ(int i10) {
        com.bytedance.sdk.openadsdk.core.widget.jOT jot;
        if (this.jC && (jot = this.vv) != null) {
            jot.setProgress(i10);
        }
    }

    public void tU(boolean z10) {
        if (this.jC) {
            if (z10) {
                try {
                    if (!TextUtils.isEmpty(this.FtF.Gn()) && this.FtF.pIU() != 0) {
                        com.bytedance.sdk.openadsdk.fzd.zJ.Ry().Ry(this.FtF.Gn(), this.FtF.pIU(), this.FtF.qv());
                    }
                } catch (Throwable unused) {
                }
            }
            if (z10) {
                try {
                    if (TextUtils.isEmpty(this.FtF.Gn())) {
                        return;
                    }
                    com.bytedance.sdk.openadsdk.fzd.zJ.Ry().tU(this.FtF.Gn());
                } catch (Throwable unused2) {
                }
            }
        }
    }

    public void zJ(boolean z10) {
        if (this.jC) {
            this.jOT = z10;
            if (z10) {
                return;
            }
            this.pjf.removeMessages(900);
        }
    }

    public void zJ(String str) {
        com.bytedance.sdk.openadsdk.vv.jC jCVar = this.f10820kp;
        if (jCVar == null || !this.jC) {
            return;
        }
        jCVar.KN(com.bytedance.sdk.openadsdk.core.yN.zJ.Ry.Ry().Ry(this.yN));
        this.f10820kp.jC(str);
    }

    public void tU(String str) {
        com.bytedance.sdk.openadsdk.vv.jC jCVar = this.f10820kp;
        if (jCVar != null) {
            if (!this.jC) {
                return;
            }
            jCVar.KN(com.bytedance.sdk.openadsdk.core.yN.zJ.Ry.Ry().Ry(this.yN));
            this.f10820kp.QM(str);
        }
        if (kj()) {
            this.f10819kj.f10827qi.LbE(true);
            this.f10819kj.kV.Ry(true);
            this.f10819kj.HVo = true;
        }
    }

    public void Ry(final com.bytedance.sdk.openadsdk.AC.QlQ qlQ, boolean z10) {
        com.bytedance.sdk.openadsdk.fzd.tU tUVar;
        com.bytedance.sdk.component.Ry.FtF Ry;
        com.bytedance.sdk.openadsdk.vv.jC QlQ;
        if (this.jC && pIU.ISU(this.yN) && this.f10819kj.Jl) {
            if (com.bytedance.sdk.openadsdk.core.QM.tU().FtF()) {
                com.bytedance.sdk.openadsdk.vv.ISU.Ry(BOt);
            }
            com.bytedance.sdk.openadsdk.vv.Ry ry = new com.bytedance.sdk.openadsdk.vv.Ry() { // from class: com.bytedance.sdk.openadsdk.component.reward.Ry.QM.2
                @Override // com.bytedance.sdk.openadsdk.vv.Ry
                public void Ry(int i10, String str) {
                    super.Ry(i10, str);
                    if (QM.this.vv == null || !QM.this.vv.isShown()) {
                        return;
                    }
                    QM.this.pjf.sendMessage(QM.Ry(3, pIU.Ry(i10)));
                }

                @Override // com.bytedance.sdk.openadsdk.vv.Ry
                public void tU() {
                    QM.this.f10819kj.f10827qi.AC().zJ(true);
                    com.bytedance.sdk.openadsdk.AC.QlQ qlQ2 = qlQ;
                    if (qlQ2 != null) {
                        qlQ2.Ry();
                    }
                }

                @Override // com.bytedance.sdk.openadsdk.vv.Ry
                public com.bytedance.sdk.openadsdk.vv.LbE Ry() {
                    return QM.vv();
                }

                @Override // com.bytedance.sdk.openadsdk.vv.Ry
                public void Ry(JSONObject jSONObject) {
                    com.bytedance.sdk.openadsdk.LbE.zJ.tU(QM.this.yN, QM.this.fzd, "playable_track", jSONObject);
                }
            };
            com.bytedance.sdk.openadsdk.vv.zJ zJVar = new com.bytedance.sdk.openadsdk.vv.zJ() { // from class: com.bytedance.sdk.openadsdk.component.reward.Ry.QM.3
                @Override // com.bytedance.sdk.openadsdk.vv.zJ
                public void Ry(String str, JSONObject jSONObject) {
                    QM.this.f10819kj.f10827qi.AC().Ry(str, jSONObject);
                }
            };
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("cid", this.yN.FKK());
                jSONObject.put("log_extra", this.yN.Cn());
                QlQ = com.bytedance.sdk.openadsdk.vv.jC.Ry(com.bytedance.sdk.openadsdk.core.FtF.Ry(), this.f10819kj.f10827qi.BOt().getWebView(), zJVar, ry).ISU(this.f10819kj.f10827qi.Gn()).QlQ(com.bytedance.sdk.openadsdk.common.tU.Ry(com.bytedance.sdk.openadsdk.core.FtF.Ry())).Ry(com.bytedance.sdk.openadsdk.common.tU.Ry()).zJ(jSONObject).Ry("sdkEdition", com.bytedance.sdk.openadsdk.common.tU.zJ()).tU(com.bytedance.sdk.openadsdk.common.tU.QlQ()).LbE(com.bytedance.sdk.openadsdk.common.tU.LbE()).LbE(false).Ry(z10).Ry(pIU.ri(this.yN)).tU(pIU.ri(this.yN)).QlQ(pIU.ACI(this.yN));
                this.f10820kp = QlQ;
            } catch (Exception unused) {
                if (this.f10820kp == null) {
                    tUVar = new com.bytedance.sdk.openadsdk.fzd.tU() { // from class: com.bytedance.sdk.openadsdk.component.reward.Ry.QM.4
                        @Override // com.bytedance.sdk.openadsdk.fzd.tU
                        public com.bytedance.sdk.openadsdk.fzd.Ry.zJ getLogStats() {
                            JSONObject jSONObject2 = new JSONObject();
                            jSONObject2.put("PlayablePlugin_is_null", true);
                            return com.bytedance.sdk.openadsdk.fzd.Ry.LbE.tU().Ry("PlayablePlugin_init").tU(jSONObject2.toString());
                        }
                    };
                }
            } catch (Throwable th2) {
                if (this.f10820kp == null) {
                    com.bytedance.sdk.openadsdk.fzd.zJ.Ry("PlayablePlugin_init", false, new com.bytedance.sdk.openadsdk.fzd.tU() { // from class: com.bytedance.sdk.openadsdk.component.reward.Ry.QM.4
                        @Override // com.bytedance.sdk.openadsdk.fzd.tU
                        public com.bytedance.sdk.openadsdk.fzd.Ry.zJ getLogStats() {
                            JSONObject jSONObject2 = new JSONObject();
                            jSONObject2.put("PlayablePlugin_is_null", true);
                            return com.bytedance.sdk.openadsdk.fzd.Ry.LbE.tU().Ry("PlayablePlugin_init").tU(jSONObject2.toString());
                        }
                    });
                }
                throw th2;
            }
            if (QlQ == null) {
                tUVar = new com.bytedance.sdk.openadsdk.fzd.tU() { // from class: com.bytedance.sdk.openadsdk.component.reward.Ry.QM.4
                    @Override // com.bytedance.sdk.openadsdk.fzd.tU
                    public com.bytedance.sdk.openadsdk.fzd.Ry.zJ getLogStats() {
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("PlayablePlugin_is_null", true);
                        return com.bytedance.sdk.openadsdk.fzd.Ry.LbE.tU().Ry("PlayablePlugin_init").tU(jSONObject2.toString());
                    }
                };
                com.bytedance.sdk.openadsdk.fzd.zJ.Ry("PlayablePlugin_init", false, tUVar);
            }
            if (this.f10820kp != null && !TextUtils.isEmpty(pIU.jOT(this.yN))) {
                this.f10820kp.zJ(pIU.jOT(this.yN));
            }
            com.bytedance.sdk.openadsdk.vv.jC jCVar = this.f10820kp;
            if (jCVar != null) {
                Set<String> jOT = jCVar.jOT();
                final WeakReference weakReference = new WeakReference(this.f10820kp);
                for (String str : jOT) {
                    if (!"subscribe_app_ad".equals(str) && !"adInfo".equals(str) && !"webview_time_track".equals(str) && !"download_app_ad".equals(str) && (Ry = this.f10819kj.f10827qi.AC().Ry()) != null) {
                        Ry.Ry(str, new com.bytedance.sdk.component.Ry.QlQ<JSONObject, JSONObject>() { // from class: com.bytedance.sdk.openadsdk.component.reward.Ry.QM.5
                            @Override // com.bytedance.sdk.component.Ry.QlQ
                            public JSONObject Ry(JSONObject jSONObject2, com.bytedance.sdk.component.Ry.KN kn2) {
                                try {
                                    com.bytedance.sdk.openadsdk.vv.jC jCVar2 = (com.bytedance.sdk.openadsdk.vv.jC) weakReference.get();
                                    if (jCVar2 == null) {
                                        return null;
                                    }
                                    return jCVar2.LbE(Ry(), jSONObject2);
                                } catch (Throwable unused2) {
                                    return null;
                                }
                            }
                        });
                    }
                }
            }
        }
    }

    public void KN(int i10) {
        this.QlQ = i10;
    }

    public void KN(boolean z10) {
        if (this.jC && z10 && !this.f10819kj.Gn.ISU()) {
            com.bytedance.sdk.openadsdk.vv.jC jCVar = this.f10820kp;
            if (jCVar != null) {
                jCVar.Ry(1);
            }
            boolean ACI = pIU.ACI(this.yN);
            if ((ACI || pIU.pIU(this.yN)) && this.yN.poV() && !pIU.pjf(this.yN)) {
                Handler handler = this.pjf;
                handler.sendMessageDelayed(handler.obtainMessage(LogSeverity.EMERGENCY_VALUE, 0, 0), 1000L);
            }
            if (ACI) {
                this.f10819kj.Gn.jC();
                this.f10819kj.f10827qi.tU(true);
                this.f10819kj.f10827qi.zJ(true);
                com.bytedance.sdk.openadsdk.LbE.zJ.Ry(System.currentTimeMillis(), this.f10819kj.tU, this.fzd, "py_loading_success");
            }
        }
    }

    public void Ry(DownloadListener downloadListener) {
        com.bytedance.sdk.component.QM.LbE jOT;
        if (this.jC && (jOT = this.FtF.jOT()) != null) {
            String pIU = pIU();
            if (TextUtils.isEmpty(pIU)) {
                return;
            }
            jOT.setWebViewClient(new com.bytedance.sdk.openadsdk.core.widget.Ry.QlQ(this.AC, this.FtF.yN(), this.yN.FKK(), null, false) { // from class: com.bytedance.sdk.openadsdk.component.reward.Ry.QM.6
                @Override // com.bytedance.sdk.openadsdk.core.widget.Ry.QlQ, android.webkit.WebViewClient
                public void onPageFinished(WebView webView, String str) {
                    if (QM.this.f10821ri) {
                        com.bytedance.sdk.openadsdk.LbE.zJ.Ry(System.currentTimeMillis(), QM.this.yN, QM.this.fzd, "loading_h5_success");
                    }
                    super.onPageFinished(webView, str);
                }

                @Override // com.bytedance.sdk.openadsdk.core.widget.Ry.QlQ, android.webkit.WebViewClient
                public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
                    super.onReceivedError(webView, webResourceRequest, webResourceError);
                    QM.this.f10821ri = false;
                }

                @Override // com.bytedance.sdk.openadsdk.core.widget.Ry.QlQ, android.webkit.WebViewClient
                public void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
                    super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
                    QM.this.f10821ri = false;
                }

                @Override // com.bytedance.sdk.openadsdk.core.widget.Ry.QlQ, android.webkit.WebViewClient
                public void onReceivedError(WebView webView, int i10, String str, String str2) {
                    super.onReceivedError(webView, i10, str, str2);
                    QM.this.f10821ri = false;
                }
            });
            jOT.a_(pIU);
            jOT.setDisplayZoomControls(false);
            jOT.setWebChromeClient(new com.bytedance.sdk.openadsdk.core.widget.Ry.LbE(this.FtF.yN(), this.FtF.fzd()));
            jOT.setDownloadListener(downloadListener);
        }
    }

    public void Ry(boolean z10) {
        if (this.jC && z10) {
            this.FtF.BOt().setDomStorageEnabled(true);
        }
    }

    private void Ry(Context context) {
        if (this.jC) {
            try {
                this.eJ.Ry(null);
                context.getApplicationContext().unregisterReceiver(this.eJ);
            } catch (Throwable unused) {
            }
        }
    }

    public void Ry(String str) {
        if (this.jC && this.zJ) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put(IronSourceConstants.EVENTS_DURATION, System.currentTimeMillis() - this.LbE);
            } catch (JSONException e10) {
                com.bytedance.sdk.component.utils.AC.Ry("TTAD.RFPM", "sendPlayableEvent error", e10);
            }
            com.bytedance.sdk.openadsdk.LbE.zJ.tU(this.yN, this.fzd, str, jSONObject);
            if ("return_foreground".equals(str)) {
                this.zJ = false;
            }
        }
    }

    public void Ry(JSONObject jSONObject) {
        if (this.jC && jSONObject != null) {
            try {
                jSONObject.put(IronSourceConstants.EVENTS_DURATION, System.currentTimeMillis() - this.LbE);
            } catch (JSONException e10) {
                com.bytedance.sdk.component.utils.AC.Ry("TTAD.RFPM", "endShow json error", e10);
            }
        }
    }

    public void Ry(com.bytedance.sdk.openadsdk.core.tU.QlQ qlQ) {
        com.bytedance.sdk.openadsdk.core.widget.jOT jot;
        if (!this.jC || (jot = this.vv) == null || jot.getDownloadButton() == null) {
            return;
        }
        if (pIU.ACI(this.yN) || pIU.pIU(this.yN)) {
            this.vv.getDownloadButton().setOnClickListener(qlQ);
            this.vv.getDownloadButton().setOnTouchListener(qlQ);
        }
    }

    public void Ry(int i10, com.bytedance.sdk.openadsdk.core.model.vv vvVar, boolean z10) {
        if (this.jC && vvVar != null) {
            this.KN = vvVar.ib();
            this.ISU = com.bytedance.sdk.openadsdk.core.FtF.LbE().Ry(String.valueOf(i10), z10);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.AC.ISU
    public void Ry(int i10) {
        if (this.jC) {
            if (!pIU.vv(this.f10819kj.tU) || this.f10819kj.BOt.get()) {
                if (pIU.ACI(this.f10819kj.tU) || pIU.vv(this.f10819kj.tU)) {
                    if (this.f10819kj.kV.tU()) {
                        Ry ry = this.f10819kj;
                        boolean z10 = ry.HVo;
                        ry.kV.Ry();
                        if (i10 == 0) {
                            this.f10819kj.xD.tU(true);
                            this.f10819kj.pIU.tU(true);
                            return;
                        }
                        this.f10819kj.xD.tU(false);
                        this.f10819kj.pIU.tU(false);
                        return;
                    }
                    this.f10819kj.kV.Ry(-1);
                    Ry ry2 = this.f10819kj;
                    boolean z11 = ry2.HVo;
                    ry2.kV.Ry();
                    Ry ry3 = this.f10819kj;
                    if (ry3.nvZ) {
                        if (i10 == 0) {
                            ry3.HVo = true;
                            ry3.xD.tU(true);
                            this.f10819kj.pIU.tU(true);
                            return;
                        }
                        ry3.HVo = false;
                        ry3.xD.tU(false);
                        this.f10819kj.pIU.tU(false);
                    }
                }
            }
        }
    }

    public void Ry(int i10, String str, String str2) {
        if (this.jC) {
            try {
                com.bytedance.sdk.openadsdk.vv.jC jCVar = this.f10820kp;
                if (jCVar != null) {
                    jCVar.KN(com.bytedance.sdk.openadsdk.core.yN.zJ.Ry.Ry().Ry(this.yN));
                    this.f10820kp.Ry(i10, str, str2);
                }
            } catch (Exception unused) {
            }
        }
    }

    public void Ry(boolean z10, String str, int i10) {
        if (this.jC) {
            try {
                com.bytedance.sdk.openadsdk.vv.jC jCVar = this.f10820kp;
                if (jCVar != null) {
                    jCVar.KN(com.bytedance.sdk.openadsdk.core.yN.zJ.Ry.Ry().Ry(this.yN));
                    this.f10820kp.Ry(z10, str, i10);
                }
            } catch (Exception unused) {
            }
        }
    }

    public void Ry(long j10) {
        if (this.jC) {
            Message obtain = Message.obtain();
            obtain.what = 900;
            obtain.arg1 = BOt();
            this.pjf.sendMessageDelayed(obtain, j10);
        }
    }
}
