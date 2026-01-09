package com.bytedance.sdk.openadsdk.core.jC;

import android.os.SystemClock;
import com.ironsource.b9;
import java.util.concurrent.atomic.AtomicBoolean;
/* loaded from: classes.dex */
public class eJ implements com.bytedance.sdk.openadsdk.core.jOT.QlQ.zJ {
    private String KN;
    private long Ry = 0;
    private long tU = 0;
    private int zJ = 0;
    private String LbE = null;
    private String QlQ = null;
    private final AtomicBoolean ISU = new AtomicBoolean(false);

    @Override // com.bytedance.sdk.openadsdk.core.jOT.QlQ.zJ
    public void Ry(String str) {
        this.KN = str;
        this.Ry = SystemClock.elapsedRealtime();
    }

    @Override // com.bytedance.sdk.openadsdk.core.jOT.QlQ.zJ
    public void tU(String str) {
        this.QlQ = str;
        this.tU = SystemClock.elapsedRealtime();
        this.ISU.set(true);
    }

    @Override // com.bytedance.sdk.openadsdk.core.jOT.QlQ.zJ
    public void Ry(int i10, String str, String str2) {
        this.zJ = i10;
        this.LbE = str;
        this.QlQ = str2;
        this.tU = SystemClock.elapsedRealtime();
        this.ISU.set(false);
    }

    public void Ry(com.bytedance.sdk.openadsdk.core.model.vv vvVar, String str) {
        if (this.ISU.get()) {
            com.bytedance.sdk.openadsdk.LbE.zJ.Ry(vvVar, false, str, "success", this.tU - this.Ry, this.QlQ, this.KN, 0, null);
        } else {
            com.bytedance.sdk.openadsdk.LbE.zJ.Ry(vvVar, false, str, b9.f.f23576e, this.tU - this.Ry, this.QlQ, this.KN, this.zJ, this.LbE);
        }
    }
}
