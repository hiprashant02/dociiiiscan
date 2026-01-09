package com.bytedance.sdk.openadsdk.core.QM;

import android.content.Context;
import android.text.TextUtils;
import android.view.MotionEvent;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.core.AC;
import com.bytedance.sdk.openadsdk.core.FtF;
import com.bytedance.sdk.openadsdk.core.QM;
import com.bytedance.sdk.openadsdk.core.fzd;
import com.bytedance.sdk.openadsdk.fzd.Ry.LbE;
import com.bytedance.sdk.openadsdk.utils.eJ;
import com.pgl.ssdk.ces.out.PglSSConfig;
import com.pgl.ssdk.ces.out.PglSSManager;
import java.util.HashMap;
import java.util.Map;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class Ry {
    private PglSSManager Ry;
    private volatile boolean tU;
    private volatile boolean zJ = true;
    private volatile boolean LbE = false;

    public Ry() {
        Ry();
    }

    private Class BOt() {
        Class<PglSSManager> cls;
        try {
            cls = PglSSManager.class;
            String str = PglSSManager.REPORT_SCENE_ADSHOW;
        } catch (Throwable unused) {
            cls = null;
        }
        try {
            this.zJ = true;
        } catch (Throwable unused2) {
            this.zJ = false;
            return cls;
        }
        return cls;
    }

    private void QM() {
        if (this.Ry == null) {
            this.Ry = PglSSManager.getInstance();
        }
    }

    private boolean jC() {
        if (!this.tU && this.zJ) {
            Ry();
        }
        return this.tU;
    }

    public int ISU() {
        if (this.zJ) {
            return PglSSManager.getInitStatus();
        }
        return 5;
    }

    public long KN() {
        if (!jC()) {
            return 0L;
        }
        QM();
        PglSSManager pglSSManager = this.Ry;
        if (pglSSManager == null) {
            return 0L;
        }
        return pglSSManager.getECForBidding();
    }

    public String LbE() {
        if (!jC()) {
            return "";
        }
        QM();
        PglSSManager pglSSManager = this.Ry;
        if (pglSSManager == null) {
            return "";
        }
        return pglSSManager.getToken();
    }

    public String QlQ() {
        if (!jC()) {
            return "";
        }
        QM();
        PglSSManager pglSSManager = this.Ry;
        if (pglSSManager == null) {
            return "";
        }
        return pglSSManager.getSofChara();
    }

    public boolean tU() {
        return this.tU;
    }

    public void zJ() {
        if (jC()) {
            QM();
            if (this.Ry != null) {
                fzd.tU().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.QM.Ry.1
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            HashMap hashMap = new HashMap();
                            hashMap.put(PglSSConfig.CUSTOMINFO_KEY_CHECKCLAZZ, FtF.LbE().bB());
                            Ry.this.Ry.setCustomInfo(hashMap);
                        } catch (Throwable th2) {
                            eJ.tU("MSSdkImpl", "setCustomInfo", th2.getMessage());
                        }
                    }
                });
            }
        }
    }

    public synchronized void Ry() {
        if (this.tU) {
            return;
        }
        Context Ry = FtF.Ry();
        String LbE = QM.tU().LbE();
        if (TextUtils.isEmpty(LbE)) {
            LbE = QM.Ry("app_id", Long.MAX_VALUE);
        }
        if (TextUtils.isEmpty(LbE)) {
            return;
        }
        PglSSManager.init(Ry, PglSSConfig.builder().setAppId(LbE).setOVRegionType(0).setAdsdkVersion(BuildConfig.VERSION_NAME).build(), null, null, AC.Ry(Ry), com.bytedance.sdk.openadsdk.ACI.Ry.tU.Ry.Ry().tU());
        QM();
        this.tU = true;
        if (this.zJ) {
            zJ(PglSSManager.getLoadError());
        }
    }

    public void tU(String str) {
        if (jC()) {
            QM();
            PglSSManager pglSSManager = this.Ry;
            if (pglSSManager != null) {
                pglSSManager.setDeviceId(str);
            }
        }
    }

    private void zJ(final String str) {
        if (this.LbE || TextUtils.isEmpty(str)) {
            return;
        }
        FtF.QlQ().Ry(new com.bytedance.sdk.openadsdk.fzd.tU() { // from class: com.bytedance.sdk.openadsdk.core.QM.Ry.2
            @Override // com.bytedance.sdk.openadsdk.fzd.tU
            public com.bytedance.sdk.openadsdk.fzd.Ry.zJ getLogStats() {
                return LbE.tU().Ry("secsdk_init_error").tU(str);
            }
        }, false);
        this.LbE = true;
    }

    public void Ry(String str) {
        if (jC()) {
            QM();
            PglSSManager pglSSManager = this.Ry;
            if (pglSSManager != null) {
                pglSSManager.setGaid(str);
            }
        }
    }

    public void Ry(String str, Map<String, Object> map) {
        if (jC()) {
            QM();
            PglSSManager pglSSManager = this.Ry;
            if (pglSSManager != null) {
                pglSSManager.reportNow(str, map);
            }
        }
    }

    public void Ry(MotionEvent motionEvent) {
        if (tU()) {
            QM();
            PglSSManager pglSSManager = this.Ry;
            if (pglSSManager != null) {
                pglSSManager.checkEventVirtual(motionEvent);
            }
        }
    }

    public Map<String, String> Ry(String str, byte[] bArr) {
        Map<String, String> featureHash;
        return (!jC() || (featureHash = this.Ry.getFeatureHash(str, bArr)) == null) ? new HashMap() : featureHash;
    }
}
