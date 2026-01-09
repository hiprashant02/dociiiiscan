package com.bytedance.sdk.component.QlQ.zJ;

import com.bytedance.sdk.component.QlQ.jOT;
import java.util.Map;
/* loaded from: classes.dex */
public class LbE<T> implements jOT {
    private com.bytedance.sdk.component.QlQ.ISU BOt;
    private Map<String, String> ISU;
    private int KN;
    private T LbE;
    private boolean QM;
    private int QlQ;
    private String Ry;
    private boolean jC;
    private int jOT;
    private String tU;
    private T zJ;

    @Override // com.bytedance.sdk.component.QlQ.jOT
    public int ISU() {
        return this.jOT;
    }

    @Override // com.bytedance.sdk.component.QlQ.jOT
    public boolean KN() {
        return this.QM;
    }

    @Override // com.bytedance.sdk.component.QlQ.jOT
    public Map<String, String> LbE() {
        return this.ISU;
    }

    @Override // com.bytedance.sdk.component.QlQ.jOT
    public boolean QlQ() {
        return this.jC;
    }

    public LbE Ry(zJ zJVar, T t10) {
        this.zJ = t10;
        this.Ry = zJVar.QlQ();
        this.tU = zJVar.Ry();
        this.QlQ = zJVar.tU();
        this.KN = zJVar.zJ();
        this.QM = zJVar.kj();
        this.BOt = zJVar.pjf();
        this.jOT = zJVar.FtF();
        return this;
    }

    @Override // com.bytedance.sdk.component.QlQ.jOT
    public T tU() {
        return this.zJ;
    }

    @Override // com.bytedance.sdk.component.QlQ.jOT
    public T zJ() {
        return this.LbE;
    }

    public LbE Ry(zJ zJVar, T t10, Map<String, String> map, boolean z10) {
        this.ISU = map;
        this.jC = z10;
        return Ry(zJVar, t10);
    }

    @Override // com.bytedance.sdk.component.QlQ.jOT
    public String Ry() {
        return this.tU;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.sdk.component.QlQ.jOT
    public void Ry(Object obj) {
        this.LbE = this.zJ;
        this.zJ = obj;
    }
}
