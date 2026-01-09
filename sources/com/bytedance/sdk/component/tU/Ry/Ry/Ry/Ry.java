package com.bytedance.sdk.component.tU.Ry.Ry.Ry;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;
/* loaded from: classes.dex */
public class Ry extends com.bytedance.sdk.component.tU.Ry.LbE {
    public static volatile QM Ry;
    private ExecutorService LbE;
    private List<com.bytedance.sdk.component.tU.Ry.tU> tU = new CopyOnWriteArrayList();
    private List<com.bytedance.sdk.component.tU.Ry.tU> zJ = new CopyOnWriteArrayList();

    public Ry(ExecutorService executorService) {
        this.LbE = executorService;
    }

    @Override // com.bytedance.sdk.component.tU.Ry.LbE
    public List<com.bytedance.sdk.component.tU.Ry.tU> LbE() {
        return this.zJ;
    }

    public boolean QlQ() {
        if (Ry != null && Ry.Ry() != null) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.sdk.component.tU.Ry.LbE
    public int Ry() {
        return 0;
    }

    @Override // com.bytedance.sdk.component.tU.Ry.LbE
    public ExecutorService tU() {
        ExecutorService executorService;
        if (Ry != null) {
            executorService = Ry.Ry();
        } else {
            executorService = null;
        }
        if (executorService != null) {
            return executorService;
        }
        return this.LbE;
    }

    @Override // com.bytedance.sdk.component.tU.Ry.LbE
    public List<com.bytedance.sdk.component.tU.Ry.tU> zJ() {
        return this.tU;
    }

    @Override // com.bytedance.sdk.component.tU.Ry.LbE
    public void Ry(int i10) {
    }

    public static void Ry(QM qm2) {
        Ry = qm2;
    }
}
