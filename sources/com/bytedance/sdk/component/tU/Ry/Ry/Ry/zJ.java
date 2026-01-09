package com.bytedance.sdk.component.tU.Ry.Ry.Ry;

import com.bytedance.sdk.component.tU.Ry.jC;
import com.bytedance.sdk.component.tU.Ry.kj;
import com.bytedance.sdk.component.tU.Ry.yN;
import java.util.List;
/* loaded from: classes.dex */
public class zJ implements jC.Ry {
    List<com.bytedance.sdk.component.tU.Ry.jC> Ry;
    yN tU;
    int zJ = 0;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zJ(List<com.bytedance.sdk.component.tU.Ry.jC> list, yN yNVar) {
        this.Ry = list;
        this.tU = yNVar;
    }

    @Override // com.bytedance.sdk.component.tU.Ry.jC.Ry
    public yN Ry() {
        return this.tU;
    }

    @Override // com.bytedance.sdk.component.tU.Ry.jC.Ry
    public kj Ry(yN yNVar) {
        this.tU = yNVar;
        int i10 = this.zJ + 1;
        this.zJ = i10;
        if (i10 >= this.Ry.size()) {
            return null;
        }
        return this.Ry.get(this.zJ).Ry(this);
    }
}
