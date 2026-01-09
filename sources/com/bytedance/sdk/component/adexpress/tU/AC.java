package com.bytedance.sdk.component.adexpress.tU;

import com.bytedance.sdk.component.adexpress.tU.BOt;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
/* loaded from: classes.dex */
public class AC implements BOt.Ry {
    private AtomicBoolean LbE = new AtomicBoolean(false);
    kj Ry;
    private List<BOt> tU;
    private QM zJ;

    public AC(List<BOt> list, QM qm2) {
        this.tU = list;
        this.zJ = qm2;
    }

    @Override // com.bytedance.sdk.component.adexpress.tU.BOt.Ry
    public void Ry() {
        this.zJ.LbE();
        Iterator<BOt> it2 = this.tU.iterator();
        while (it2.hasNext() && !it2.next().Ry(this)) {
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.tU.BOt.Ry
    public boolean tU(BOt bOt) {
        int indexOf = this.tU.indexOf(bOt);
        return indexOf < this.tU.size() - 1 && indexOf >= 0;
    }

    @Override // com.bytedance.sdk.component.adexpress.tU.BOt.Ry
    public boolean zJ() {
        return this.LbE.get();
    }

    @Override // com.bytedance.sdk.component.adexpress.tU.BOt.Ry
    public kj tU() {
        return this.Ry;
    }

    @Override // com.bytedance.sdk.component.adexpress.tU.BOt.Ry
    public void Ry(BOt bOt) {
        int indexOf = this.tU.indexOf(bOt);
        if (indexOf < 0) {
            return;
        }
        do {
            indexOf++;
            if (indexOf >= this.tU.size()) {
                return;
            }
        } while (!this.tU.get(indexOf).Ry(this));
    }

    @Override // com.bytedance.sdk.component.adexpress.tU.BOt.Ry
    public void Ry(kj kjVar) {
        this.Ry = kjVar;
    }

    @Override // com.bytedance.sdk.component.adexpress.tU.BOt.Ry
    public void Ry(boolean z10) {
        this.LbE.getAndSet(z10);
    }
}
