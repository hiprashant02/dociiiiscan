package com.bytedance.sdk.openadsdk.api.init;

import android.content.Context;
import android.provider.Settings;
import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.ApmHelper;
import com.bytedance.sdk.openadsdk.FtF.tU;
import com.bytedance.sdk.openadsdk.api.init.PAGConfig;
import com.bytedance.sdk.openadsdk.api.init.PAGSdk;
import com.bytedance.sdk.openadsdk.common.QlQ;
import com.bytedance.sdk.openadsdk.core.AC;
import com.bytedance.sdk.openadsdk.core.FtF;
import com.bytedance.sdk.openadsdk.core.QM;
import com.bytedance.sdk.openadsdk.core.act.Ry;
import com.bytedance.sdk.openadsdk.core.fzd;
import com.bytedance.sdk.openadsdk.core.zJ;
import com.bytedance.sdk.openadsdk.multipro.LbE.LbE;
import com.bytedance.sdk.openadsdk.utils.iy;
import com.bytedance.sdk.openadsdk.utils.pIU;
import com.bytedance.sdk.openadsdk.utils.uV;
import com.ironsource.ge;
import dh.a;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class PAGInitHelper {
    public static final List<PAGSdk.PAGInitCallback> CALLBACK_LIST = new ArrayList();
    public static float animationScale = 1.0f;

    private static void Ry(Context context) {
        zJ.Ry(context).Ry("uuid", pIU.Ry());
    }

    public static void initAPM() {
        if (QlQ.Ry()) {
            return;
        }
        try {
            String LbE = QM.tU().LbE();
            if (TextUtils.isEmpty(LbE)) {
                return;
            }
            ApmHelper.initApm(FtF.Ry(), new PAGConfig.Builder().appId(LbE).build());
        } catch (Exception unused) {
        }
    }

    public static void initAnimationScale(Context context) {
        try {
            float f10 = Settings.System.getFloat(context.getContentResolver(), "animator_duration_scale", 1.0f);
            animationScale = f10;
            if (f10 <= 0.0f) {
                animationScale = 1.0f;
            }
        } catch (Throwable unused) {
            animationScale = 1.0f;
        }
    }

    public static void initMemoryData() {
        FtF.LbE();
        LbE.Ry("ttopenadsdk", a.f41463a, 0);
        LbE.Ry("sp_global_file", a.f41463a, 0);
        LbE.Ry("sp_global_privacy", a.f41463a, 0);
        LbE.Ry("sp_global_app_id", a.f41463a, 0);
        LbE.Ry("sp_global_icon_id", a.f41463a, 0);
        LbE.Ry(tU.Ry, a.f41463a, 0);
        LbE.Ry("tpl_fetch_model", a.f41463a, 0);
        LbE.Ry("tt_sp", a.f41463a, 0);
        LbE.Ry("tt_sdk_event_net_ad", a.f41463a, 0);
        LbE.Ry("tt_sdk_event_net_state", a.f41463a, 0);
        LbE.Ry("tt_sdk_event_net_trail", a.f41463a, 0);
        LbE.Ry("tt_sdk_event_db_ad", a.f41463a, 0);
        LbE.Ry("tt_sdk_event_db_state", a.f41463a, 0);
        LbE.Ry("tt_sdk_event_db_trail", a.f41463a, 0);
        LbE.Ry("pag_sp_bad_par", "did");
        LbE.Ry("pag_sp_bad_par", ge.S0);
    }

    public static void maybeAsyncInitTask(final Context context) {
        Ry.Ry(context);
        iy.Ry();
        uV.Ry(context);
        Ry(context);
        FtF.QlQ();
        String Ry = AC.Ry(context);
        com.bytedance.sdk.openadsdk.core.QM.zJ.tU(Ry);
        com.bytedance.sdk.openadsdk.LbE.Ry.LbE.Ry(Ry, true);
        com.bytedance.sdk.component.adexpress.Ry.tU.tU.Ry();
        com.bytedance.sdk.openadsdk.core.yN.zJ.Ry.Ry().tU();
        initAnimationScale(context);
        fzd.tU().postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.api.init.PAGInitHelper.1
            @Override // java.lang.Runnable
            public void run() {
                com.bytedance.sdk.openadsdk.fzd.zJ.Ry();
                com.bytedance.sdk.openadsdk.fzd.zJ.Ry("android_act", false, new com.bytedance.sdk.openadsdk.fzd.tU() { // from class: com.bytedance.sdk.openadsdk.api.init.PAGInitHelper.1.1
                    @Override // com.bytedance.sdk.openadsdk.fzd.tU
                    public com.bytedance.sdk.openadsdk.fzd.Ry.zJ getLogStats() {
                        JSONObject jSONObject = new JSONObject();
                        try {
                            jSONObject.put("act", Ry.tU(context));
                            jSONObject.put("api_available", Ry.tU());
                            jSONObject.put("act_signals_callback_available", Ry.zJ());
                            jSONObject.put("act_event", Ry.Ry());
                        } catch (Throwable th2) {
                            com.bytedance.sdk.component.utils.AC.Ry("AsyncInitTask", "run: ", th2);
                        }
                        return com.bytedance.sdk.openadsdk.fzd.Ry.LbE.tU().Ry("android_act").tU(jSONObject.toString());
                    }
                });
            }
        }, 10000L);
    }
}
