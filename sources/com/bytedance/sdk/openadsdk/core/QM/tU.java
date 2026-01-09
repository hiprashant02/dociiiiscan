package com.bytedance.sdk.openadsdk.core.QM;

import android.text.TextUtils;
import android.view.MotionEvent;
import java.util.HashMap;
import java.util.Map;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class tU {
    private static com.bytedance.sdk.openadsdk.core.QM.Ry Ry;
    private String tU;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class Ry {
        private static final tU Ry = new tU();
    }

    public int ISU() {
        com.bytedance.sdk.openadsdk.core.QM.Ry ry = Ry;
        if (ry != null) {
            return ry.ISU();
        }
        return 1;
    }

    public long KN() {
        com.bytedance.sdk.openadsdk.core.QM.Ry ry = Ry;
        if (ry != null) {
            return ry.KN();
        }
        return 0L;
    }

    public String LbE() {
        String LbE;
        com.bytedance.sdk.openadsdk.core.QM.Ry ry = Ry;
        if (ry != null && (LbE = ry.LbE()) != null) {
            return LbE;
        }
        return "";
    }

    public String QlQ() {
        com.bytedance.sdk.openadsdk.core.QM.Ry ry = Ry;
        if (ry != null) {
            return ry.QlQ();
        }
        return "";
    }

    public void Ry(String str) {
        com.bytedance.sdk.openadsdk.core.QM.Ry ry;
        if (TextUtils.isEmpty(str) || (ry = Ry) == null) {
            return;
        }
        ry.Ry(str);
    }

    public void tU(String str) {
        com.bytedance.sdk.openadsdk.core.QM.Ry ry;
        if (TextUtils.isEmpty(str) || (ry = Ry) == null) {
            return;
        }
        ry.tU(str);
    }

    public boolean zJ() {
        com.bytedance.sdk.openadsdk.core.QM.Ry ry = Ry;
        if (ry == null) {
            return false;
        }
        return ry.tU();
    }

    private tU() {
        this.tU = null;
        Ry = new com.bytedance.sdk.openadsdk.core.QM.Ry();
    }

    public static tU tU() {
        return Ry.Ry;
    }

    public void Ry() {
        com.bytedance.sdk.openadsdk.core.QM.Ry ry = Ry;
        if (ry != null) {
            ry.zJ();
        }
    }

    public void Ry(String str, Map<String, Object> map) {
        com.bytedance.sdk.openadsdk.core.QM.Ry ry = Ry;
        if (ry != null) {
            ry.Ry(str, map);
        }
    }

    public Map<String, String> Ry(String str, byte[] bArr) {
        com.bytedance.sdk.openadsdk.core.QM.Ry ry = Ry;
        if (ry != null) {
            return ry.Ry(str, bArr);
        }
        return new HashMap();
    }

    public void Ry(MotionEvent motionEvent) {
        com.bytedance.sdk.openadsdk.core.QM.Ry ry = Ry;
        if (ry != null) {
            ry.Ry(motionEvent);
        }
    }
}
