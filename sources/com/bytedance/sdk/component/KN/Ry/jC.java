package com.bytedance.sdk.component.KN.Ry;

import android.content.Context;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
/* loaded from: classes.dex */
public class jC {
    private static volatile com.bytedance.sdk.component.KN.Ry.QlQ.Ry BOt;
    private static jC yN;
    private volatile Map<Integer, com.bytedance.sdk.component.KN.Ry.tU.zJ> AC;
    private volatile com.bytedance.sdk.component.KN.Ry.Ry.QlQ ISU;
    private volatile com.bytedance.sdk.component.KN.Ry.LbE.tU.Ry KN;
    private volatile com.bytedance.sdk.component.KN.Ry.LbE.tU.Ry LbE;
    private volatile QlQ QM;
    private volatile com.bytedance.sdk.component.KN.Ry.LbE.tU.Ry QlQ;
    private volatile Context Ry;
    private final AtomicBoolean fzd = new AtomicBoolean(false);
    private volatile boolean jC;
    private volatile com.bytedance.sdk.component.KN.Ry.tU.zJ jOT;

    /* renamed from: kj  reason: collision with root package name */
    private long f10662kj;
    private volatile com.bytedance.sdk.component.KN.Ry.LbE.tU.Ry tU;
    private volatile com.bytedance.sdk.component.KN.Ry.LbE.tU.Ry zJ;

    private jC() {
    }

    public static synchronized jC ISU() {
        jC jCVar;
        synchronized (jC.class) {
            if (yN == null) {
                yN = new jC();
            }
            jCVar = yN;
        }
        return jCVar;
    }

    public static com.bytedance.sdk.component.KN.Ry.QlQ.Ry QlQ() {
        if (BOt == null) {
            synchronized (jC.class) {
                if (BOt == null) {
                    BOt = new com.bytedance.sdk.component.KN.Ry.QlQ.tU();
                }
            }
        }
        return BOt;
    }

    public com.bytedance.sdk.component.KN.Ry.LbE.tU.Ry AC() {
        return this.tU;
    }

    public com.bytedance.sdk.component.KN.Ry.LbE.tU.Ry BOt() {
        return this.KN;
    }

    public long FtF() {
        return this.f10662kj * 24 * 60 * 60 * 1000;
    }

    public Context KN() {
        return this.Ry;
    }

    public com.bytedance.sdk.component.KN.Ry.Ry.QlQ LbE() {
        return this.ISU;
    }

    public void QM() {
        com.bytedance.sdk.component.KN.Ry.tU.LbE.Ry.tU();
    }

    public boolean Ry() {
        return this.fzd.get();
    }

    public com.bytedance.sdk.component.KN.Ry.LbE.tU.Ry fzd() {
        return this.LbE;
    }

    public com.bytedance.sdk.component.KN.Ry.tU.zJ jC() {
        return this.jOT;
    }

    public void jOT() {
        com.bytedance.sdk.component.KN.Ry.tU.LbE.Ry.zJ();
    }

    public com.bytedance.sdk.component.KN.Ry.LbE.tU.Ry kj() {
        return this.QlQ;
    }

    public QlQ pjf() {
        return this.QM;
    }

    public boolean tU() {
        return this.jC;
    }

    public com.bytedance.sdk.component.KN.Ry.LbE.tU.Ry yN() {
        return this.zJ;
    }

    public Map<Integer, com.bytedance.sdk.component.KN.Ry.tU.zJ> zJ() {
        return this.AC;
    }

    public void LbE(com.bytedance.sdk.component.KN.Ry.LbE.tU.Ry ry) {
        this.LbE = ry;
    }

    public void Ry(boolean z10) {
        this.fzd.set(z10);
    }

    public void tU(boolean z10) {
        this.jC = z10;
    }

    public void zJ(com.bytedance.sdk.component.KN.Ry.LbE.tU.Ry ry) {
        this.zJ = ry;
    }

    public void Ry(com.bytedance.sdk.component.KN.Ry.Ry.QlQ qlQ) {
        this.ISU = qlQ;
    }

    public void tU(com.bytedance.sdk.component.KN.Ry.LbE.tU.Ry ry) {
        this.tU = ry;
    }

    public void Ry(Context context) {
        this.Ry = context;
    }

    public void Ry(com.bytedance.sdk.component.KN.Ry.tU.zJ zJVar) {
        this.jOT = zJVar;
    }

    public void Ry(com.bytedance.sdk.component.KN.Ry.LbE.tU.Ry ry) {
        this.KN = ry;
    }

    public void QlQ(com.bytedance.sdk.component.KN.Ry.LbE.tU.Ry ry) {
        this.QlQ = ry;
    }

    public void Ry(com.bytedance.sdk.component.KN.Ry.LbE.Ry ry) {
        if (ry == null) {
            return;
        }
        ry.Ry(System.currentTimeMillis());
        com.bytedance.sdk.component.KN.Ry.tU.LbE.Ry.Ry(ry, ry.LbE());
    }

    public void Ry(String str, boolean z10) {
        com.bytedance.sdk.component.KN.Ry.KN.Ry.Ry().Ry(str, z10);
    }

    public void Ry(String str, List<String> list, boolean z10, Map<String, String> map, int i10, String str2) {
        com.bytedance.sdk.component.KN.Ry.KN.Ry.Ry().Ry(str, list, z10, map, i10, str2);
    }

    public void Ry(QlQ qlQ) {
        this.QM = qlQ;
    }

    public void Ry(long j10) {
        this.f10662kj = j10;
    }
}
