package com.bytedance.sdk.component.adexpress.dynamic.animation.Ry;

import android.view.View;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.xD;
import java.util.ArrayList;
import java.util.List;
/* loaded from: classes.dex */
public class tU implements xD {
    List<LbE> Ry = new ArrayList();

    public tU(View view, List<com.bytedance.sdk.component.adexpress.dynamic.LbE.Ry> list) {
        for (com.bytedance.sdk.component.adexpress.dynamic.LbE.Ry ry : list) {
            LbE Ry = zJ.Ry().Ry(view, ry);
            if (Ry != null) {
                this.Ry.add(Ry);
            }
        }
    }

    public void Ry() {
        for (LbE lbE : this.Ry) {
            try {
                lbE.zJ();
            } catch (Exception unused) {
            }
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.xD
    public void tU() {
        for (LbE lbE : this.Ry) {
            try {
                lbE.tU();
            } catch (Exception unused) {
            }
        }
    }
}
