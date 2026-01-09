package com.bytedance.sdk.component.adexpress.tU;

import android.content.Context;
import android.view.View;
import com.bytedance.sdk.component.adexpress.tU.BOt;
import com.bytedance.sdk.component.adexpress.theme.ThemeStatusBroadcastReceiver;
/* loaded from: classes.dex */
public class tU implements BOt {
    private int KN;
    private jC LbE;
    private yN QlQ;
    private Context Ry;
    private com.bytedance.sdk.component.adexpress.dynamic.Ry.Ry tU;
    private ThemeStatusBroadcastReceiver zJ;

    public tU(Context context, yN yNVar, ThemeStatusBroadcastReceiver themeStatusBroadcastReceiver, boolean z10, com.bytedance.sdk.component.adexpress.dynamic.QlQ.jC jCVar, jC jCVar2, com.bytedance.sdk.component.adexpress.dynamic.KN.Ry ry, com.bytedance.sdk.component.adexpress.dynamic.Ry.Ry ry2) {
        this.Ry = context;
        this.QlQ = yNVar;
        this.zJ = themeStatusBroadcastReceiver;
        this.LbE = jCVar2;
        if (ry2 != null) {
            this.tU = ry2;
        } else {
            this.tU = new com.bytedance.sdk.component.adexpress.dynamic.Ry.Ry(context, themeStatusBroadcastReceiver, z10, jCVar, yNVar, ry);
        }
        this.tU.Ry(this.LbE);
        if (jCVar instanceof com.bytedance.sdk.component.adexpress.dynamic.QlQ.ISU) {
            this.KN = 3;
        } else {
            this.KN = 2;
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.tU.BOt
    public boolean Ry(final BOt.Ry ry) {
        this.QlQ.QlQ().Ry(this.KN);
        this.tU.Ry(new ISU() { // from class: com.bytedance.sdk.component.adexpress.tU.tU.1
            @Override // com.bytedance.sdk.component.adexpress.tU.ISU
            public void Ry(View view, fzd fzdVar) {
                if (ry.zJ()) {
                    return;
                }
                tU.this.QlQ.QlQ().QlQ(tU.this.KN);
                tU.this.QlQ.QlQ().KN(tU.this.KN);
                tU.this.QlQ.QlQ().BOt();
                kj tU = ry.tU();
                if (tU == null) {
                    return;
                }
                tU.Ry(tU.this.tU, fzdVar);
                ry.Ry(true);
            }

            @Override // com.bytedance.sdk.component.adexpress.tU.ISU
            public void Ry(int i10, String str) {
                tU.this.QlQ.QlQ().Ry(tU.this.KN, i10, str, ry.tU(tU.this));
                if (ry.tU(tU.this)) {
                    ry.Ry(tU.this);
                    return;
                }
                kj tU = ry.tU();
                if (tU == null) {
                    return;
                }
                tU.a_(i10);
            }
        });
        return true;
    }

    public com.bytedance.sdk.component.adexpress.dynamic.LbE tU() {
        com.bytedance.sdk.component.adexpress.dynamic.Ry.Ry ry = this.tU;
        if (ry != null) {
            return ry.LbE();
        }
        return null;
    }

    @Override // com.bytedance.sdk.component.adexpress.tU.BOt
    public void Ry() {
        com.bytedance.sdk.component.adexpress.dynamic.Ry.Ry ry = this.tU;
        if (ry != null) {
            ry.tU();
        }
    }
}
