package com.bytedance.sdk.openadsdk.component.reward.Ry;

import android.content.Intent;
import android.os.Bundle;
import android.util.SparseArray;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.bytedance.sdk.openadsdk.core.model.ri;
import com.bytedance.sdk.openadsdk.core.qv;
import java.lang.ref.WeakReference;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class tU {
    private static final SparseArray<WeakReference<com.bytedance.sdk.openadsdk.core.model.vv>> Ry = new SparseArray<>();

    public static void Ry(Ry ry, Intent intent, Bundle bundle) {
        Ry(intent, ry);
        Ry(bundle, ry);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v9, types: [com.bytedance.sdk.openadsdk.core.model.vv] */
    public static com.bytedance.sdk.openadsdk.core.model.vv Ry(Intent intent, Bundle bundle, com.bytedance.sdk.openadsdk.core.yN.LbE.tU tUVar) {
        if (!com.bytedance.sdk.openadsdk.multipro.tU.zJ()) {
            com.bytedance.sdk.openadsdk.core.model.Ry ISU = qv.Ry().ISU();
            r3 = ISU != null ? new ri(ISU) : null;
            if (tUVar != null) {
                tUVar.Ry(bundle);
            }
            qv.Ry().KN();
        } else if (intent != null) {
            try {
                String stringExtra = intent.getStringExtra(TTAdConstant.MULTI_PROCESS_AD_INFO);
                if (stringExtra != null) {
                    r3 = new ri(com.bytedance.sdk.openadsdk.core.model.Ry.zJ(new JSONObject(stringExtra)));
                }
            } catch (Exception e10) {
                com.bytedance.sdk.component.utils.AC.Ry("TTAD.RFDM", "", e10);
            }
        }
        if (bundle != null) {
            try {
                WeakReference<com.bytedance.sdk.openadsdk.core.model.vv> weakReference = Ry.get(bundle.getInt("meta_tmp"));
                if (weakReference != null) {
                    r3 = weakReference.get();
                }
            } catch (Throwable th2) {
                com.bytedance.sdk.component.utils.AC.Ry("TTAD.RFDM", "", th2);
            }
        }
        if (r3 != null) {
            r3.Ry(r3.vv(), 7);
        }
        return r3;
    }

    public static void Ry(Intent intent, Ry ry) {
        if (intent == null) {
            return;
        }
        ry.pIU.zJ(intent.getBooleanExtra("video_is_cached", false));
        ry.Fyd = intent.getStringExtra("multi_process_listener_key");
        ry.FGr = intent.getIntExtra("orientation_angle", 0) == 3;
    }

    public static void Ry(Bundle bundle, Ry ry) {
        if (bundle == null) {
            return;
        }
        ry.Fyd = bundle.getString("multi_process_listener_key");
        ry.pIU.zJ(bundle.getBoolean("video_is_cached", false));
        ry.HVo = bundle.getBoolean("is_mute");
        if (bundle.getLong("video_current") > 0) {
            ry.pIU.Ry(bundle.getLong("video_current", 0L));
        }
        ry.Ry(bundle.getBoolean("has_show_skip_btn"));
    }

    public static void Ry(Ry ry, Bundle bundle) {
        if (bundle == null) {
            return;
        }
        try {
            com.bytedance.sdk.openadsdk.core.model.vv vvVar = ry.tU;
            Ry.append(vvVar.hashCode(), new WeakReference<>(vvVar));
            bundle.putInt("meta_tmp", vvVar.hashCode());
            bundle.putString("multi_process_listener_key", ry.Fyd);
            bundle.putBoolean("video_is_cached", ry.pIU.qv());
            bundle.putLong("video_current", ry.pIU.ISU());
            bundle.putBoolean("is_mute", ry.HVo);
            bundle.putBoolean("has_show_skip_btn", ry.WI);
        } catch (Throwable th2) {
            com.bytedance.sdk.component.utils.AC.Ry("TTAD.RFDM", "onSaveInstanceState: ", th2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0049  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void Ry(android.content.Intent r2, android.app.Activity r3, boolean r4, com.bytedance.sdk.openadsdk.core.model.Ry r5, java.lang.String r6) {
        /*
            if (r3 != 0) goto L8
            r3 = 268435456(0x10000000, float:2.5243549E-29)
            r2.addFlags(r3)
            goto L1d
        L8:
            android.view.WindowManager r3 = r3.getWindowManager()     // Catch: java.lang.Exception -> L15
            android.view.Display r3 = r3.getDefaultDisplay()     // Catch: java.lang.Exception -> L15
            int r3 = r3.getRotation()     // Catch: java.lang.Exception -> L15
            goto L1e
        L15:
            r3 = move-exception
            java.lang.String r0 = "TTAD.RFDM"
            java.lang.String r1 = ""
            com.bytedance.sdk.component.utils.AC.Ry(r0, r1, r3)
        L1d:
            r3 = 0
        L1e:
            java.lang.String r0 = "orientation_angle"
            r2.putExtra(r0, r3)
            java.lang.String r3 = "video_is_cached"
            r2.putExtra(r3, r4)
            boolean r3 = com.bytedance.sdk.openadsdk.multipro.tU.zJ()
            if (r3 == 0) goto L49
            org.json.JSONObject r3 = r5.yN()
            if (r3 != 0) goto L3a
            java.lang.String r2 = "toJsonObj return null"
            com.bytedance.sdk.component.utils.AC.tU(r2)
            return
        L3a:
            java.lang.String r4 = "multi_process_ad_info"
            java.lang.String r3 = r3.toString()
            r2.putExtra(r4, r3)
            java.lang.String r3 = "multi_process_listener_key"
            r2.putExtra(r3, r6)
            return
        L49:
            com.bytedance.sdk.openadsdk.core.qv r2 = com.bytedance.sdk.openadsdk.core.qv.Ry()
            r2.KN()
            com.bytedance.sdk.openadsdk.core.qv r2 = com.bytedance.sdk.openadsdk.core.qv.Ry()
            r2.Ry(r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.component.reward.Ry.tU.Ry(android.content.Intent, android.app.Activity, boolean, com.bytedance.sdk.openadsdk.core.model.Ry, java.lang.String):void");
    }
}
