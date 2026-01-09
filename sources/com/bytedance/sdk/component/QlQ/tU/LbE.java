package com.bytedance.sdk.component.QlQ.tU;

import com.bytedance.sdk.component.QlQ.ISU;
import com.bytedance.sdk.component.QlQ.KN;
import java.util.Map;
/* loaded from: classes.dex */
public class LbE<T> implements KN {
    private String LbE;
    private ISU QlQ;
    Map<String, String> Ry;
    private int tU;
    private T zJ;

    public LbE(int i10, T t10, String str) {
        this.tU = i10;
        this.zJ = t10;
        this.LbE = str;
    }

    @Override // com.bytedance.sdk.component.QlQ.KN
    public String LbE() {
        return this.LbE;
    }

    @Override // com.bytedance.sdk.component.QlQ.KN
    public Map<String, String> QlQ() {
        return this.Ry;
    }

    @Override // com.bytedance.sdk.component.QlQ.KN
    public ISU Ry() {
        return this.QlQ;
    }

    @Override // com.bytedance.sdk.component.QlQ.KN
    public int tU() {
        return this.tU;
    }

    @Override // com.bytedance.sdk.component.QlQ.KN
    public T zJ() {
        return this.zJ;
    }

    public void Ry(ISU isu) {
        this.QlQ = isu;
    }

    public LbE(int i10, T t10, String str, Map<String, String> map) {
        this(i10, t10, str);
        this.Ry = map;
    }
}
