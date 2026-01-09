package com.bytedance.sdk.openadsdk.activity;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.Window;
import android.view.WindowManager;
import com.bytedance.sdk.component.utils.AC;
import com.bytedance.sdk.openadsdk.core.FtF;
import com.bytedance.sdk.openadsdk.core.Gn;
import com.bytedance.sdk.openadsdk.core.QM;
import com.bytedance.sdk.openadsdk.core.fzd;
import com.bytedance.sdk.openadsdk.core.model.vv;
import com.bytedance.sdk.openadsdk.core.zJ.LbE;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
/* loaded from: classes.dex */
public class TTDelegateActivity extends TTBaseActivity {
    private static final Map<String, LbE.Ry> zJ = Collections.synchronizedMap(new HashMap());
    private Intent Ry;
    private Gn tU;

    private void tU() {
        Window window = getWindow();
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.alpha = 0.0f;
        window.setAttributes(attributes);
    }

    private void zJ() {
        int intExtra = this.Ry.getIntExtra("type", 0);
        if (intExtra != 1) {
            if (intExtra != 6) {
                finish();
                return;
            }
            Ry(this.Ry.getStringExtra("ext_info"), this.Ry.getStringExtra("filter_words"), this.Ry.getStringExtra("closed_listener_key"), this.Ry.getStringExtra("creative_info"));
        }
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (!fzd.QlQ()) {
            finish();
            return;
        }
        tU();
        this.Ry = getIntent();
        if (FtF.Ry() == null) {
            FtF.tU(this);
        }
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        Gn gn2 = this.tU;
        if (gn2 != null) {
            gn2.tU();
        }
    }

    @Override // android.app.Activity
    protected void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        if (FtF.Ry() == null) {
            FtF.tU(this);
        }
        setIntent(intent);
        this.Ry = intent;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        Gn gn2 = this.tU;
        if ((gn2 == null || ((com.bytedance.sdk.openadsdk.zJ.zJ) gn2).Ry == null || !((com.bytedance.sdk.openadsdk.zJ.zJ) gn2).Ry.isShowing()) && this.Ry != null) {
            zJ();
        }
    }

    public static void Ry(vv vvVar, String str, LbE.Ry ry) {
        if (vvVar == null) {
            return;
        }
        Intent intent = new Intent(FtF.Ry(), TTDelegateActivity.class);
        intent.addFlags(268435456);
        intent.putExtra("type", 6);
        intent.putExtra("ext_info", vvVar.Cn());
        intent.putExtra("filter_words", com.bytedance.sdk.openadsdk.tool.Ry.Ry(vvVar.SaP()));
        intent.putExtra("creative_info", vvVar.Qd().toString());
        intent.putExtra("closed_listener_key", str);
        if (ry != null) {
            if (com.bytedance.sdk.openadsdk.multipro.tU.zJ()) {
                QM.tU().Ry(str, ry);
            } else {
                zJ.put(str, ry);
            }
        }
        com.bytedance.sdk.component.utils.tU.Ry(FtF.Ry(), intent, null);
    }

    public static void Ry(vv vvVar, String str) {
        Ry(vvVar, str, null);
    }

    private void Ry(String str, String str2, final String str3, String str4) {
        if (str2 != null && str != null && this.tU == null) {
            com.bytedance.sdk.openadsdk.zJ.zJ zJVar = new com.bytedance.sdk.openadsdk.zJ.zJ(this, str, com.bytedance.sdk.openadsdk.tool.Ry.Ry(str2), str4, "other");
            this.tU = zJVar;
            zJVar.Ry(str3);
            this.tU.Ry(new Gn.Ry() { // from class: com.bytedance.sdk.openadsdk.activity.TTDelegateActivity.1
                @Override // com.bytedance.sdk.openadsdk.core.Gn.Ry
                public void Ry(int i10, String str5) {
                    LbE.Ry QlQ;
                    if (TTDelegateActivity.zJ != null && TTDelegateActivity.zJ.size() > 0 && !TextUtils.isEmpty(str3) && !com.bytedance.sdk.openadsdk.multipro.tU.zJ()) {
                        LbE.Ry ry = (LbE.Ry) TTDelegateActivity.zJ.get(str3);
                        if (ry != null) {
                            ry.Ry();
                        }
                    } else if (!TextUtils.isEmpty(str3) && (QlQ = QM.tU().QlQ(str3)) != null) {
                        QlQ.Ry();
                        QM.tU().KN(str3);
                    }
                    TTDelegateActivity.this.Ry(str3);
                    TTDelegateActivity.this.finish();
                }

                @Override // com.bytedance.sdk.openadsdk.core.Gn.Ry
                public void Ry() {
                    if (!((com.bytedance.sdk.openadsdk.zJ.zJ) TTDelegateActivity.this.tU).zJ()) {
                        TTDelegateActivity.this.Ry(str3);
                        TTDelegateActivity.this.finish();
                    }
                    ((com.bytedance.sdk.openadsdk.zJ.zJ) TTDelegateActivity.this.tU).Ry(false);
                }
            });
        }
        Gn gn2 = this.tU;
        if (gn2 != null) {
            gn2.Ry();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Ry(String str) {
        Map<String, LbE.Ry> map = zJ;
        if (map == null || TextUtils.isEmpty(str)) {
            return;
        }
        map.remove(str);
        if (AC.LbE()) {
            map.size();
        }
    }
}
