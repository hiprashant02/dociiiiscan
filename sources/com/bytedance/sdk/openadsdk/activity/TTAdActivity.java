package com.bytedance.sdk.openadsdk.activity;

import android.app.Activity;
import android.os.Bundle;
import com.bytedance.sdk.openadsdk.core.model.vv;
import com.bytedance.sdk.openadsdk.core.qv;
import com.bytedance.sdk.openadsdk.utils.yN;
/* loaded from: classes.dex */
public class TTAdActivity extends TTBaseActivity {
    private tU Ry;

    @Override // android.app.Activity, android.view.Window.Callback
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        tU tUVar = this.Ry;
        if (tUVar != null) {
            tUVar.Ry((Activity) this);
        }
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        tU tUVar = this.Ry;
        if (tUVar == null) {
            super.onBackPressed();
        } else {
            tUVar.LbE();
        }
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        com.bytedance.sdk.openadsdk.Ry.QlQ.Ry zJ = qv.Ry().zJ();
        com.bytedance.sdk.openadsdk.Ry.zJ.tU LbE = qv.Ry().LbE();
        vv Ry = com.bytedance.sdk.openadsdk.component.reward.Ry.tU.Ry(getIntent(), bundle, (com.bytedance.sdk.openadsdk.core.yN.LbE.tU) null);
        if (Ry != null) {
            tU tUVar = new tU(this, Ry);
            this.Ry = tUVar;
            tUVar.Ry(this, bundle, zJ, LbE);
            return;
        }
        finish();
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        tU tUVar = this.Ry;
        if (tUVar != null) {
            tUVar.QlQ(this);
        }
        qv.Ry().Ry((com.bytedance.sdk.openadsdk.Ry.QlQ.Ry) null);
        qv.Ry().Ry((com.bytedance.sdk.openadsdk.Ry.zJ.tU) null);
        yN.Ry();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        tU tUVar = this.Ry;
        if (tUVar != null) {
            tUVar.zJ(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        tU tUVar = this.Ry;
        if (tUVar != null) {
            tUVar.tU(this);
        }
    }

    @Override // android.app.Activity
    protected void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        tU tUVar = this.Ry;
        if (tUVar != null) {
            tUVar.Ry(this, bundle);
        }
    }

    @Override // android.app.Activity
    protected void onStart() {
        super.onStart();
        tU tUVar = this.Ry;
        if (tUVar != null) {
            tUVar.Ry(this);
        }
    }

    @Override // android.app.Activity
    protected void onStop() {
        super.onStop();
        tU tUVar = this.Ry;
        if (tUVar != null) {
            tUVar.LbE(this);
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z10) {
        super.onWindowFocusChanged(z10);
        tU tUVar = this.Ry;
        if (tUVar != null) {
            tUVar.Ry(z10);
        }
    }
}
