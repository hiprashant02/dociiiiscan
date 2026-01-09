package com.bytedance.sdk.openadsdk.core.jC;

import android.view.View;
import com.bytedance.sdk.component.adexpress.theme.ThemeStatusBroadcastReceiver;
import com.bytedance.sdk.openadsdk.utils.qi;
import java.util.concurrent.atomic.AtomicBoolean;
/* loaded from: classes.dex */
public class ri extends com.bytedance.sdk.component.adexpress.tU.Ry<Ry> {
    private final com.bytedance.sdk.component.adexpress.tU.yN KN;
    private com.bytedance.sdk.component.adexpress.tU.zJ LbE;
    private com.bytedance.sdk.component.adexpress.tU.ISU QlQ;
    AtomicBoolean Ry = new AtomicBoolean(false);
    private Ry tU;
    private final View zJ;

    public ri(View view, ThemeStatusBroadcastReceiver themeStatusBroadcastReceiver, com.bytedance.sdk.component.adexpress.tU.yN yNVar) {
        this.zJ = view;
        this.KN = yNVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void tU() {
        float realWidth;
        if (this.Ry.get()) {
            return;
        }
        com.bytedance.sdk.component.adexpress.tU.zJ zJVar = this.LbE;
        boolean z10 = false;
        if (zJVar != null && zJVar.Ry((vv) this.zJ, 0)) {
            z10 = true;
        }
        if (!z10) {
            this.QlQ.Ry(107, "backup false");
            return;
        }
        this.KN.QlQ().ISU();
        Ry ry = (Ry) this.zJ.findViewWithTag("tt_express_backup_fl_tag_26");
        this.tU = ry;
        if (ry != null) {
            com.bytedance.sdk.component.adexpress.tU.fzd fzdVar = new com.bytedance.sdk.component.adexpress.tU.fzd();
            Ry ry2 = this.tU;
            float f10 = 0.0f;
            if (ry2 == null) {
                realWidth = 0.0f;
            } else {
                realWidth = ry2.getRealWidth();
            }
            Ry ry3 = this.tU;
            if (ry3 != null) {
                f10 = ry3.getRealHeight();
            }
            fzdVar.Ry(true);
            fzdVar.Ry(realWidth);
            fzdVar.tU(f10);
            this.QlQ.Ry(this.tU, fzdVar);
            return;
        }
        this.QlQ.Ry(107, "backupview is null");
    }

    @Override // com.bytedance.sdk.component.adexpress.tU.LbE
    public void Ry(com.bytedance.sdk.component.adexpress.tU.ISU isu) {
        this.QlQ = isu;
        qi.Ry(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.jC.ri.1
            @Override // java.lang.Runnable
            public void run() {
                ri.this.tU();
            }
        });
    }

    @Override // com.bytedance.sdk.component.adexpress.tU.LbE
    /* renamed from: Ry */
    public Ry QlQ() {
        return this.tU;
    }

    @Override // com.bytedance.sdk.component.adexpress.tU.Ry
    public void Ry(com.bytedance.sdk.component.adexpress.tU.zJ zJVar) {
        this.LbE = zJVar;
    }
}
