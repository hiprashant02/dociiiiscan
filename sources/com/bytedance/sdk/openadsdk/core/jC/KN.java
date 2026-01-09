package com.bytedance.sdk.openadsdk.core.jC;

import android.content.Context;
import com.bytedance.sdk.component.adexpress.theme.ThemeStatusBroadcastReceiver;
import com.bytedance.sdk.openadsdk.utils.qi;
/* loaded from: classes.dex */
public class KN extends com.bytedance.sdk.component.adexpress.dynamic.Ry.Ry {
    private final Runnable LbE;
    private final com.bytedance.sdk.component.adexpress.tU.yN Ry;
    private com.bytedance.sdk.component.adexpress.tU.ISU tU;
    private final com.bytedance.sdk.component.jC.jC zJ;

    public KN(Context context, ThemeStatusBroadcastReceiver themeStatusBroadcastReceiver, boolean z10, com.bytedance.sdk.component.adexpress.dynamic.QlQ.jC jCVar, com.bytedance.sdk.component.adexpress.tU.yN yNVar, com.bytedance.sdk.component.adexpress.dynamic.KN.Ry ry) {
        super(context, themeStatusBroadcastReceiver, z10, jCVar, yNVar, ry);
        this.zJ = new com.bytedance.sdk.component.jC.jC("dynamic_render_template") { // from class: com.bytedance.sdk.openadsdk.core.jC.KN.1
            @Override // java.lang.Runnable
            public void run() {
                KN.this.Ry.zJ();
                com.bytedance.sdk.openadsdk.core.fzd.zJ().post(KN.this.LbE);
            }
        };
        this.LbE = new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.jC.KN.2
            @Override // java.lang.Runnable
            public void run() {
                if (KN.this.tU != null) {
                    KN kn2 = KN.this;
                    KN.super.Ry(kn2.tU);
                }
            }
        };
        this.Ry = yNVar;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.Ry.Ry
    public void tU() {
        super.tU();
        com.bytedance.sdk.openadsdk.core.fzd.zJ().removeCallbacks(this.LbE);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.Ry.Ry, com.bytedance.sdk.component.adexpress.tU.LbE
    public void Ry(com.bytedance.sdk.component.adexpress.tU.ISU isu) {
        this.tU = isu;
        qi.tU(this.zJ);
    }
}
