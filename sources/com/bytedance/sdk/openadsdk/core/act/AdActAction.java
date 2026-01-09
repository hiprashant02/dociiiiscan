package com.bytedance.sdk.openadsdk.core.act;

import android.content.Context;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.browser.customtabs.b;
import androidx.browser.customtabs.c;
import androidx.browser.customtabs.i;
import androidx.browser.customtabs.j;
import com.bytedance.sdk.component.utils.AC;
import com.bytedance.sdk.openadsdk.core.QM;
import com.bytedance.sdk.openadsdk.core.model.BOt;
import com.bytedance.sdk.openadsdk.core.model.pIU;
import com.bytedance.sdk.openadsdk.core.model.vv;
import com.bytedance.sdk.openadsdk.utils.qi;
import com.bytedance.sdk.openadsdk.utils.uV;
import com.bytedance.sdk.openadsdk.utils.xD;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class AdActAction {
    private i ISU;
    private String LbE;
    private String QlQ;
    private ActServiceConnection jC;

    /* renamed from: kj  reason: collision with root package name */
    private Long f10851kj;
    private BindCustomTabsServiceCallback pjf;
    private Context tU;
    private vv zJ;
    private c KN = null;
    private boolean QM = false;
    private boolean BOt = false;
    private boolean jOT = false;
    private boolean AC = false;
    private boolean yN = false;
    private long fzd = 0;
    private tU FtF = new tU() { // from class: com.bytedance.sdk.openadsdk.core.act.AdActAction.1
        @Override // com.bytedance.sdk.openadsdk.core.act.tU
        public void Ry(final c cVar) {
            if (!qi.QlQ()) {
                qi.Ry(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.act.AdActAction.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        AdActAction.this.Ry(cVar);
                    }
                });
            } else {
                AdActAction.this.Ry(cVar);
            }
        }

        @Override // com.bytedance.sdk.openadsdk.core.act.tU
        public void Ry() {
            AdActAction.this.KN = null;
            AdActAction.this.jC = null;
            AdActAction.this.ISU = null;
        }
    };
    public j Ry = new PAGEngagementSignalsCallback();
    private b ACI = new PAGCustomTabsCallback();

    /* loaded from: classes.dex */
    public interface BindCustomTabsServiceCallback {
        void onBindFail(int i10, String str);

        void onBindSuccess(i iVar);
    }

    /* loaded from: classes.dex */
    public class PAGCustomTabsCallback extends b {
        public PAGCustomTabsCallback() {
        }

        @Override // androidx.browser.customtabs.b
        public void onNavigationEvent(int i10, Bundle bundle) {
            if (i10 != 1) {
                if (i10 != 2) {
                    if (i10 != 3) {
                        if (i10 == 6) {
                            AdActAction.this.Ry();
                            if (!AdActAction.this.yN && AdActAction.this.zJ != null && !AdActAction.this.jOT && !AdActAction.this.BOt && AdActAction.this.f10851kj != null) {
                                com.bytedance.sdk.openadsdk.LbE.zJ.Ry(AdActAction.this.zJ, xD.Ry(AdActAction.this.zJ), SystemClock.elapsedRealtime() - AdActAction.this.f10851kj.longValue(), 0, 1);
                                return;
                            }
                            return;
                        }
                        return;
                    } else if (!AdActAction.this.jOT && AdActAction.this.zJ != null) {
                        try {
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.putOpt("render_type", "h5");
                            jSONObject.putOpt("render_type_2", 0);
                            jSONObject.put("url", AdActAction.this.QlQ);
                            jSONObject.put("preload_h5_type", AdActAction.this.zJ.KMP());
                            AdActAction.this.Ry("load_fail", jSONObject, 0L);
                            AdActAction.this.jOT = true;
                            return;
                        } catch (Throwable th2) {
                            AC.Ry("AdActAction", th2.getMessage());
                            return;
                        }
                    } else {
                        return;
                    }
                } else if (!AdActAction.this.BOt && AdActAction.this.f10851kj != null && AdActAction.this.zJ != null) {
                    long longValue = AdActAction.this.f10851kj.longValue() - SystemClock.elapsedRealtime();
                    JSONObject jSONObject2 = new JSONObject();
                    try {
                        jSONObject2.put("first_page", true);
                        jSONObject2.putOpt("render_type", "h5");
                        jSONObject2.putOpt("render_type_2", 0);
                        jSONObject2.put("url", AdActAction.this.QlQ);
                        jSONObject2.put("preload_h5_type", AdActAction.this.zJ.KMP());
                        AdActAction.this.Ry("load_finish", jSONObject2, longValue);
                        AdActAction.this.BOt = true;
                        return;
                    } catch (Throwable th3) {
                        AC.Ry("AdActAction", th3.getMessage());
                        return;
                    }
                } else {
                    return;
                }
            }
            AdActAction.this.f10851kj = Long.valueOf(SystemClock.elapsedRealtime());
            if (!AdActAction.this.AC && AdActAction.this.zJ != null) {
                JSONObject jSONObject3 = new JSONObject();
                try {
                    jSONObject3.putOpt("render_type", "h5");
                    jSONObject3.putOpt("render_type_2", 0);
                    AdActAction.this.Ry("load_start", jSONObject3, 0L);
                    AdActAction.this.AC = true;
                } catch (Throwable th4) {
                    AC.Ry("AdActAction", th4.getMessage());
                }
            }
        }
    }

    public AdActAction(Context context, vv vvVar, String str, String str2) {
        this.tU = context;
        this.zJ = vvVar;
        this.LbE = str;
        this.QlQ = str2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Ry(c cVar) {
        this.KN = cVar;
        this.ISU = cVar.e(this.ACI);
        com.bytedance.sdk.openadsdk.fzd.Ry.tU Ry = Ry(9);
        try {
            i iVar = this.ISU;
            Bundle bundle = Bundle.EMPTY;
            if (iVar.h(bundle)) {
                boolean l10 = this.ISU.l(this.Ry, bundle);
                Ry.zJ(1);
                Ry.Ry(1);
                if (l10) {
                    Ry.LbE(1);
                    Ry.tU(1);
                } else {
                    Ry.tU(0);
                }
            } else {
                Ry.zJ(0);
                Ry.Ry(0);
            }
            com.bytedance.sdk.openadsdk.LbE.zJ.Ry(Ry);
            BindCustomTabsServiceCallback bindCustomTabsServiceCallback = this.pjf;
            if (bindCustomTabsServiceCallback != null) {
                bindCustomTabsServiceCallback.onBindSuccess(this.ISU);
            }
        } catch (Throwable th2) {
            BindCustomTabsServiceCallback bindCustomTabsServiceCallback2 = this.pjf;
            if (bindCustomTabsServiceCallback2 != null) {
                bindCustomTabsServiceCallback2.onBindFail(11, th2.getMessage());
            }
        }
    }

    public void Ry(BindCustomTabsServiceCallback bindCustomTabsServiceCallback) {
        this.pjf = bindCustomTabsServiceCallback;
        if (this.tU == null || this.zJ == null) {
            return;
        }
        try {
            com.bytedance.sdk.openadsdk.LbE.zJ.Ry(Ry(8));
            String Ry = Ry.Ry(this.tU);
            if (Ry == null) {
                return;
            }
            ActServiceConnection actServiceConnection = new ActServiceConnection(this.FtF);
            this.jC = actServiceConnection;
            c.a(this.tU, Ry, actServiceConnection);
        } catch (Throwable th2) {
            String message = th2.getMessage();
            AC.Ry("AdActAction", message);
            BindCustomTabsServiceCallback bindCustomTabsServiceCallback2 = this.pjf;
            if (bindCustomTabsServiceCallback2 != null) {
                bindCustomTabsServiceCallback2.onBindFail(10, message);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Ry() {
        try {
            ActServiceConnection actServiceConnection = this.jC;
            if (actServiceConnection == null) {
                return;
            }
            this.tU.unbindService(actServiceConnection);
            this.KN = null;
            this.ISU = null;
            this.jC = null;
        } catch (Throwable th2) {
            AC.Ry("AdActAction", th2.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Ry(String str, final JSONObject jSONObject, final long j10) {
        if (this.zJ == null || TextUtils.isEmpty(str)) {
            return;
        }
        long currentTimeMillis = System.currentTimeMillis();
        vv vvVar = this.zJ;
        com.bytedance.sdk.openadsdk.LbE.zJ.Ry(currentTimeMillis, vvVar, xD.Ry(vvVar), str, new com.bytedance.sdk.openadsdk.fzd.zJ.Ry() { // from class: com.bytedance.sdk.openadsdk.core.act.AdActAction.2
            @Override // com.bytedance.sdk.openadsdk.fzd.zJ.Ry
            public JSONObject Ry() {
                JSONObject jSONObject2;
                Throwable th2;
                int i10;
                try {
                    JSONObject jSONObject3 = jSONObject;
                    int i11 = 1;
                    if (pIU.tU(AdActAction.this.zJ)) {
                        i10 = 1;
                    } else {
                        i10 = 0;
                    }
                    jSONObject3.put("is_playable", i10);
                    JSONObject jSONObject4 = jSONObject;
                    if (!com.bytedance.sdk.openadsdk.core.yN.zJ.Ry.Ry().Ry(AdActAction.this.zJ)) {
                        i11 = 0;
                    }
                    jSONObject4.put("usecache", i11);
                    jSONObject2 = new JSONObject();
                    try {
                        jSONObject2.put("ad_extra_data", jSONObject.toString());
                        long j11 = j10;
                        if (j11 > 0) {
                            jSONObject2.put(IronSourceConstants.EVENTS_DURATION, j11);
                        }
                    } catch (Throwable th3) {
                        th2 = th3;
                        AC.Ry("AdActAction", th2.getMessage());
                        return jSONObject2;
                    }
                } catch (Throwable th4) {
                    jSONObject2 = null;
                    th2 = th4;
                }
                return jSONObject2;
            }
        });
    }

    private com.bytedance.sdk.openadsdk.fzd.Ry.tU Ry(int i10) {
        com.bytedance.sdk.openadsdk.fzd.Ry.tU tUVar = new com.bytedance.sdk.openadsdk.fzd.Ry.tU();
        tUVar.Ry(this.LbE);
        tUVar.Ry(this.zJ);
        tUVar.tU(xD.Ry(this.zJ));
        tUVar.Ry(i10);
        tUVar.Ry(false);
        tUVar.tU(8);
        return tUVar;
    }

    /* loaded from: classes.dex */
    public class PAGEngagementSignalsCallback implements j {
        public PAGEngagementSignalsCallback() {
        }

        @Override // androidx.browser.customtabs.j
        public void onVerticalScrollEvent(boolean z10, Bundle bundle) {
            int i10;
            AdActAction.this.fzd = System.currentTimeMillis();
            if (AdActAction.this.zJ != null && !AdActAction.this.QM) {
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("url", AdActAction.this.QlQ);
                    jSONObject.put("down_time", AdActAction.this.fzd);
                    long currentTimeMillis = System.currentTimeMillis();
                    jSONObject.put("up_time", currentTimeMillis);
                    com.bytedance.sdk.openadsdk.LbE.zJ.tU(AdActAction.this.zJ, xD.Ry(AdActAction.this.zJ), "in_web_click", jSONObject, currentTimeMillis - AdActAction.this.fzd);
                } catch (Throwable th2) {
                    AC.Ry("AdActAction", th2.getMessage());
                }
                if (!TextUtils.isEmpty(vv.Ry(AdActAction.this.tU, AdActAction.this.zJ))) {
                    BOt.Ry Ry = new BOt.Ry().tU(AdActAction.this.fzd).Ry(System.currentTimeMillis());
                    if (QM.tU().Ry()) {
                        i10 = 1;
                    } else {
                        i10 = 2;
                    }
                    com.bytedance.sdk.openadsdk.LbE.zJ.Ry("click", AdActAction.this.zJ, Ry.tU(i10).zJ(uV.ISU(AdActAction.this.tU)).Ry(uV.QlQ(AdActAction.this.tU)).tU(uV.KN(AdActAction.this.tU)).Ry(), xD.Ry(AdActAction.this.zJ), true, (Map<String, Object>) new HashMap(), 2);
                }
                AdActAction.this.QM = true;
            }
        }

        @Override // androidx.browser.customtabs.j
        public void onGreatestScrollPercentageIncreased(int i10, Bundle bundle) {
        }

        @Override // androidx.browser.customtabs.j
        public void onSessionEnded(boolean z10, Bundle bundle) {
        }
    }
}
