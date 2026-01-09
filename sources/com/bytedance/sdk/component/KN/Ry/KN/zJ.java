package com.bytedance.sdk.component.KN.Ry.KN;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.bytedance.sdk.component.KN.Ry.jC;
import com.microsoft.identity.common.adal.internal.AuthenticationConstants;
import java.security.SecureRandom;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.UUID;
import org.json.JSONObject;
import zendesk.core.Constants;
/* loaded from: classes.dex */
public class zJ implements tU {
    private final Context Ry;
    private final QlQ tU;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public class Ry extends com.bytedance.sdk.component.KN.Ry.QlQ.QlQ {
        private final Map<String, String> LbE;
        private final LbE tU;
        private final String zJ;

        private String zJ(String str) {
            if (!TextUtils.isEmpty(str)) {
                if (str.contains("{TS}") || str.contains("__TS__")) {
                    long currentTimeMillis = System.currentTimeMillis();
                    str = str.replace("{TS}", String.valueOf(currentTimeMillis)).replace("__TS__", String.valueOf(currentTimeMillis));
                }
                if ((str.contains("{UID}") || str.contains("__UID__")) && !TextUtils.isEmpty(this.zJ)) {
                    return str.replace("{UID}", this.zJ).replace("__UID__", this.zJ);
                }
                return str;
            }
            return str;
        }

        boolean Ry(String str) {
            if (!TextUtils.isEmpty(str)) {
                if (str.startsWith("http://") || str.startsWith(AuthenticationConstants.Broker.REDIRECT_SSL_PREFIX)) {
                    return true;
                }
                return false;
            }
            return false;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.bytedance.sdk.component.KN.Ry.QlQ.LbE lbE;
            com.bytedance.sdk.component.KN.Ry.QlQ pjf = jC.ISU().pjf();
            if (pjf == null || jC.ISU().KN() == null || !pjf.zJ() || !Ry(this.tU.tU())) {
                return;
            }
            if (this.tU.LbE() >= pjf.zJ(this.tU.KN())) {
                zJ.this.tU.zJ(this.tU);
                return;
            }
            try {
                pjf.yN();
                if (this.tU.jOT()) {
                    zJ.this.tU.Ry(this.tU);
                }
                if (!pjf.Ry(zJ.this.Ry())) {
                    return;
                }
                long currentTimeMillis = System.currentTimeMillis();
                String tU = this.tU.tU();
                if (pjf.KN() == 0) {
                    tU = zJ(this.tU.tU());
                    if (this.tU.zJ()) {
                        tU = tU(tU);
                    }
                }
                com.bytedance.sdk.component.KN.Ry.QlQ.zJ BOt = pjf.BOt();
                if (BOt == null) {
                    return;
                }
                BOt.Ry(Constants.USER_AGENT_HEADER_KEY, pjf.QM());
                BOt.Ry("csj_client_source_from", "1");
                if (this.LbE != null) {
                    JSONObject jSONObject = new JSONObject();
                    for (Map.Entry<String, String> entry : this.LbE.entrySet()) {
                        jSONObject.put(entry.getKey(), entry.getValue());
                    }
                    BOt.Ry("csj_extra_info", jSONObject.toString());
                }
                BOt.Ry(tU);
                try {
                    lbE = BOt.Ry();
                    try {
                        pjf.Ry(lbE.Ry());
                    } catch (Throwable unused) {
                    }
                } catch (Throwable unused2) {
                    lbE = null;
                }
                LbE lbE2 = this.tU;
                lbE2.Ry(lbE2.LbE() + 1);
                if (lbE != null && lbE.Ry()) {
                    zJ.this.tU.zJ(this.tU);
                    this.tU.tU();
                    pjf.Ry(true, 200, System.currentTimeMillis() - currentTimeMillis, this.tU);
                    return;
                }
                if (lbE != null) {
                    this.tU.tU(lbE.tU());
                    this.tU.zJ(lbE.zJ());
                }
                if (lbE != null && lbE.tU() == 8848) {
                    lbE.zJ();
                    zJ.this.tU.zJ(this.tU);
                } else {
                    this.tU.tU();
                    if (this.tU.LbE() >= pjf.zJ(this.tU.KN())) {
                        zJ.this.tU.zJ(this.tU);
                        this.tU.tU();
                    } else {
                        zJ.this.tU.tU(this.tU);
                    }
                }
                pjf.Ry(false, this.tU.jC(), System.currentTimeMillis() - currentTimeMillis, this.tU);
            } catch (Throwable unused3) {
            }
        }

        String tU(String str) {
            if (!TextUtils.isEmpty(str)) {
                try {
                    return str.replace("[ss_random]", String.valueOf(zJ.tU().nextLong())).replace("[ss_timestamp]", String.valueOf(System.currentTimeMillis()));
                } catch (Exception unused) {
                    return str;
                }
            }
            return str;
        }

        private Ry(LbE lbE, String str, Map<String, String> map) {
            super("AdsStats");
            this.tU = lbE;
            this.zJ = str;
            this.LbE = map;
        }
    }

    public zJ(Context context, QlQ qlQ) {
        this.Ry = context;
        this.tU = qlQ;
    }

    static /* synthetic */ Random tU() {
        return zJ();
    }

    private static Random zJ() {
        SecureRandom instanceStrong;
        if (Build.VERSION.SDK_INT >= 26) {
            try {
                instanceStrong = SecureRandom.getInstanceStrong();
                return instanceStrong;
            } catch (Throwable unused) {
                return new SecureRandom();
            }
        }
        return new SecureRandom();
    }

    public Context Ry() {
        Context context = this.Ry;
        return context == null ? jC.ISU().KN() : context;
    }

    @Override // com.bytedance.sdk.component.KN.Ry.KN.tU
    public void Ry(String str, List<String> list, boolean z10, Map<String, String> map, int i10, String str2) {
        com.bytedance.sdk.component.KN.Ry.QlQ pjf = jC.ISU().pjf();
        if (pjf == null || jC.ISU().KN() == null || pjf.LbE() == null || !pjf.zJ() || list == null || list.size() == 0) {
            return;
        }
        for (String str3 : list) {
            pjf.LbE().execute(new Ry(new LbE(UUID.randomUUID().toString() + "_" + System.currentTimeMillis(), str3, z10, i10, str2), str, map));
        }
    }

    @Override // com.bytedance.sdk.component.KN.Ry.KN.tU
    public Runnable Ry(final LbE lbE, final String str, final Map<String, String> map) {
        if (lbE == null || TextUtils.isEmpty(lbE.Ry())) {
            return null;
        }
        return new Runnable() { // from class: com.bytedance.sdk.component.KN.Ry.KN.zJ.1
            @Override // java.lang.Runnable
            public void run() {
                if (zJ.this.tU.Ry(lbE.Ry()) != null) {
                    new Ry(lbE, str, map).run();
                }
            }
        };
    }

    @Override // com.bytedance.sdk.component.KN.Ry.KN.tU
    public void Ry(final String str, final boolean z10) {
        com.bytedance.sdk.component.KN.Ry.QlQ pjf = jC.ISU().pjf();
        if (pjf == null || jC.ISU().KN() == null || !pjf.zJ()) {
            return;
        }
        com.bytedance.sdk.component.KN.Ry.QlQ.QlQ qlQ = new com.bytedance.sdk.component.KN.Ry.QlQ.QlQ("trackFailedUrls") { // from class: com.bytedance.sdk.component.KN.Ry.KN.zJ.2
            @Override // java.lang.Runnable
            public void run() {
                zJ.this.Ry(zJ.this.tU.Ry(), str, z10);
            }
        };
        qlQ.Ry(1);
        if (pjf.LbE() != null) {
            pjf.LbE().execute(qlQ);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Ry(List<LbE> list, String str, boolean z10) {
        if (list == null || list.size() == 0) {
            return;
        }
        com.bytedance.sdk.component.KN.Ry.QlQ pjf = jC.ISU().pjf();
        for (LbE lbE : list) {
            if (pjf != null && pjf.LbE() != null) {
                lbE.Ry(z10);
                pjf.LbE().execute(new Ry(lbE, str, null));
            }
        }
    }
}
