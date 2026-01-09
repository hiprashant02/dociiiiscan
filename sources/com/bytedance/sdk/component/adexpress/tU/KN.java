package com.bytedance.sdk.component.adexpress.tU;

import android.content.Context;
import android.view.View;
import com.bytedance.sdk.component.adexpress.tU.BOt;
/* loaded from: classes.dex */
public class KN implements BOt {
    private Context Ry;
    private Ry tU;
    private yN zJ;

    public KN(Context context, yN yNVar, Ry ry) {
        this.Ry = context;
        this.tU = ry;
        this.zJ = yNVar;
    }

    @Override // com.bytedance.sdk.component.adexpress.tU.BOt
    public void Ry() {
    }

    @Override // com.bytedance.sdk.component.adexpress.tU.BOt
    public boolean Ry(final BOt.Ry ry) {
        this.zJ.QlQ().KN();
        this.tU.Ry(new ISU() { // from class: com.bytedance.sdk.component.adexpress.tU.KN.1
            @Override // com.bytedance.sdk.component.adexpress.tU.ISU
            public void Ry(View view, fzd fzdVar) {
                if (ry.zJ()) {
                    return;
                }
                kj tU = ry.tU();
                if (tU != null) {
                    tU.Ry(KN.this.tU, fzdVar);
                }
                ry.Ry(true);
            }

            @Override // com.bytedance.sdk.component.adexpress.tU.ISU
            public void Ry(int i10, String str) {
                kj tU = ry.tU();
                if (tU != null) {
                    tU.a_(i10);
                }
            }
        });
        return true;
    }

    public void Ry(zJ zJVar) {
        this.tU.Ry(zJVar);
    }
}
