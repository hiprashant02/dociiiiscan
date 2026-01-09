package com.bytedance.adsdk.tU.zJ.Ry;

import java.util.Arrays;
import java.util.List;
/* loaded from: classes.dex */
abstract class fzd<V, O> implements yN<V, O> {
    final List<com.bytedance.adsdk.tU.ISU.Ry<V>> Ry;

    /* JADX INFO: Access modifiers changed from: package-private */
    public fzd(List<com.bytedance.adsdk.tU.ISU.Ry<V>> list) {
        this.Ry = list;
    }

    @Override // com.bytedance.adsdk.tU.zJ.Ry.yN
    public boolean tU() {
        if (this.Ry.isEmpty() || (this.Ry.size() == 1 && this.Ry.get(0).QlQ())) {
            return true;
        }
        return false;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        if (!this.Ry.isEmpty()) {
            sb2.append("values=");
            sb2.append(Arrays.toString(this.Ry.toArray()));
        }
        return sb2.toString();
    }

    @Override // com.bytedance.adsdk.tU.zJ.Ry.yN
    public List<com.bytedance.adsdk.tU.ISU.Ry<V>> zJ() {
        return this.Ry;
    }
}
