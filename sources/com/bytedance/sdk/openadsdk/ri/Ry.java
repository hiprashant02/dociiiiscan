package com.bytedance.sdk.openadsdk.ri;

import android.content.Context;
import android.os.Handler;
import android.text.TextUtils;
import com.bykv.vk.openvk.Ry.Ry.tU.LbE.a;
import com.bytedance.sdk.component.utils.AC;
import com.bytedance.sdk.component.utils.kp;
import com.bytedance.sdk.openadsdk.core.FtF;
import com.bytedance.sdk.openadsdk.core.QM;
import com.bytedance.sdk.openadsdk.core.settings.fzd;
import com.bytedance.sdk.openadsdk.eJ.LbE;
import com.bytedance.sdk.openadsdk.eJ.zJ;
import com.bytedance.sdk.openadsdk.utils.qi;
import com.bytedance.sdk.openadsdk.utils.xD;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import org.json.JSONObject;
import zendesk.core.Constants;
/* loaded from: classes.dex */
public class Ry {
    public static final ConcurrentHashMap<String, Object> Ry = new ConcurrentHashMap<>();
    private static volatile zJ tU;

    private static zJ ISU() {
        return Ry(FtF.Ry(), QM.tU().LbE());
    }

    public static int KN() {
        if (!tU()) {
            return 0;
        }
        return Ry("ad_load_and_render_opt", "webview_preload_cache_v3", 0);
    }

    public static boolean LbE() {
        if (!tU() || Ry("ad_load_and_render_opt", "sync_barrier_switch_opt", 0) != 1) {
            return false;
        }
        return true;
    }

    public static int QlQ() {
        if (!tU()) {
            return 0;
        }
        return Ry("ad_load_and_render_opt", "webview_preload_cache", 0);
    }

    public static zJ Ry(final Context context, final String str) {
        if (tU == null) {
            synchronized (Ry.class) {
                if (tU == null) {
                    zJ zJVar = new zJ(new LbE() { // from class: com.bytedance.sdk.openadsdk.ri.Ry.1
                        @Override // com.bytedance.sdk.openadsdk.eJ.LbE
                        public Map<String, String> ISU() {
                            HashMap hashMap = new HashMap();
                            hashMap.put(Constants.USER_AGENT_HEADER_KEY, xD.zJ());
                            return hashMap;
                        }

                        @Override // com.bytedance.sdk.openadsdk.eJ.LbE
                        public JSONObject KN() {
                            try {
                                JSONObject Ry2 = fzd.Ry(kp.Ry(FtF.Ry(), 0L));
                                if (!Ry2.has("app_id")) {
                                    if (!TextUtils.isEmpty(str)) {
                                        Ry2.put("app_id", str);
                                    } else if (TextUtils.isEmpty(QM.tU().LbE())) {
                                        return null;
                                    } else {
                                        Ry2.put("app_id", QM.tU().LbE());
                                    }
                                }
                                return com.bytedance.sdk.component.utils.Ry.Ry(Ry2);
                            } catch (Throwable th2) {
                                AC.Ry("StrategyUtils", th2.getMessage());
                                return null;
                            }
                        }

                        @Override // com.bytedance.sdk.openadsdk.eJ.LbE
                        public Handler LbE() {
                            return com.bytedance.sdk.openadsdk.core.fzd.tU();
                        }

                        @Override // com.bytedance.sdk.openadsdk.eJ.LbE
                        public String QlQ() {
                            return xD.LbE("/api/ad/union/sdk/strategies/adn");
                        }

                        @Override // com.bytedance.sdk.openadsdk.eJ.LbE
                        public ExecutorService Ry() {
                            return qi.LbE();
                        }

                        @Override // com.bytedance.sdk.openadsdk.eJ.LbE
                        public Context tU() {
                            Context context2 = context;
                            if (context2 != null) {
                                return context2;
                            }
                            return FtF.Ry();
                        }

                        @Override // com.bytedance.sdk.openadsdk.eJ.LbE
                        public String zJ() {
                            return "pag_adn_strategy_center";
                        }

                        @Override // com.bytedance.sdk.openadsdk.eJ.LbE
                        public JSONObject Ry(JSONObject jSONObject) {
                            int optInt = jSONObject.optInt("cypher", -1);
                            if (optInt != -1 && optInt == 3) {
                                String zJ = com.bytedance.sdk.component.utils.Ry.zJ(jSONObject.optString("message"));
                                if (TextUtils.isEmpty(zJ)) {
                                    return jSONObject;
                                }
                                try {
                                    return new JSONObject(zJ);
                                } catch (Throwable unused) {
                                    return jSONObject;
                                }
                            }
                            return jSONObject;
                        }
                    });
                    tU = zJVar;
                    zJVar.Ry(new com.bytedance.sdk.openadsdk.eJ.Ry() { // from class: com.bytedance.sdk.openadsdk.ri.Ry.2
                        @Override // com.bytedance.sdk.openadsdk.eJ.Ry
                        public void Ry() {
                            com.bytedance.sdk.openadsdk.pjf.zJ.Ry(new com.bytedance.sdk.openadsdk.pjf.LbE() { // from class: com.bytedance.sdk.openadsdk.ri.Ry.2.1
                                @Override // com.bytedance.sdk.openadsdk.pjf.LbE
                                public com.bytedance.sdk.openadsdk.pjf.tU.Ry generatorModel() {
                                    com.bytedance.sdk.openadsdk.pjf.tU.Ry ry = new com.bytedance.sdk.openadsdk.pjf.tU.Ry();
                                    ry.tU("strategy_fetch");
                                    return ry;
                                }
                            });
                        }

                        @Override // com.bytedance.sdk.openadsdk.eJ.Ry
                        public void tU() {
                            com.bytedance.sdk.openadsdk.pjf.zJ.tU(new com.bytedance.sdk.openadsdk.pjf.LbE() { // from class: com.bytedance.sdk.openadsdk.ri.Ry.2.2
                                @Override // com.bytedance.sdk.openadsdk.pjf.LbE
                                public com.bytedance.sdk.openadsdk.pjf.tU.Ry generatorModel() {
                                    com.bytedance.sdk.openadsdk.pjf.tU.Ry ry = new com.bytedance.sdk.openadsdk.pjf.tU.Ry();
                                    ry.tU("strategy_fetch");
                                    return ry;
                                }
                            });
                            com.bytedance.sdk.openadsdk.KN.Ry.Ry().tU();
                            com.bytedance.sdk.openadsdk.vv.Ry.zJ.Ry().tU();
                            a.zJ(!com.bytedance.sdk.openadsdk.core.yN.QlQ.Ry.Ry());
                        }

                        @Override // com.bytedance.sdk.openadsdk.eJ.Ry
                        public void Ry(int i10, String str2) {
                            com.bytedance.sdk.openadsdk.pjf.zJ.zJ(new com.bytedance.sdk.openadsdk.pjf.LbE() { // from class: com.bytedance.sdk.openadsdk.ri.Ry.2.3
                                @Override // com.bytedance.sdk.openadsdk.pjf.LbE
                                public com.bytedance.sdk.openadsdk.pjf.tU.Ry generatorModel() {
                                    com.bytedance.sdk.openadsdk.pjf.tU.Ry ry = new com.bytedance.sdk.openadsdk.pjf.tU.Ry();
                                    ry.tU("strategy_fetch");
                                    return ry;
                                }
                            });
                        }
                    });
                }
            }
        }
        return tU;
    }

    public static boolean tU() {
        if (Ry("ad_load_and_render_opt", com.ironsource.mediationsdk.metadata.a.f25795j, 0) != 1) {
            return false;
        }
        return true;
    }

    public static boolean zJ() {
        if (!tU() || Ry("ad_load_and_render_opt", "thread_switch_opt", 0) != 1) {
            return false;
        }
        return true;
    }

    public static int Ry(String str, int i10) {
        zJ ISU = ISU();
        return ISU != null ? ISU.Ry(str, i10) : i10;
    }

    public static boolean Ry(String str, boolean z10) {
        zJ ISU = ISU();
        return ISU != null ? ISU.Ry(str, z10) : z10;
    }

    public static String Ry(String str, String str2) {
        zJ ISU = ISU();
        return ISU != null ? ISU.Ry(str, str2) : str2;
    }

    public static int Ry(String str, String str2, int i10) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            String str3 = str + "_" + str2;
            ConcurrentHashMap<String, Object> concurrentHashMap = Ry;
            Object obj = concurrentHashMap.get(str3);
            if (obj != null && (obj instanceof Integer)) {
                return ((Integer) obj).intValue();
            }
            try {
                String Ry2 = ISU().Ry(str, "");
                if (TextUtils.isEmpty(Ry2)) {
                    return i10;
                }
                int optInt = new JSONObject(Ry2).optInt(str2, i10);
                concurrentHashMap.put(str3, Integer.valueOf(optInt));
                return optInt;
            } catch (Throwable th2) {
                AC.Ry("StrategyUtils", th2.getMessage());
            }
        }
        return i10;
    }

    public static String Ry(String str, String str2, String str3) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            String str4 = str + "_" + str2;
            ConcurrentHashMap<String, Object> concurrentHashMap = Ry;
            Object obj = concurrentHashMap.get(str4);
            if (obj != null && (obj instanceof String)) {
                return (String) obj;
            }
            try {
                String Ry2 = ISU().Ry(str, "");
                if (TextUtils.isEmpty(Ry2)) {
                    return str3;
                }
                String optString = new JSONObject(Ry2).optString(str2, str3);
                concurrentHashMap.put(str4, optString);
                return optString;
            } catch (Throwable th2) {
                AC.Ry("StrategyUtils", th2.getMessage());
            }
        }
        return str3;
    }

    public static void Ry() {
        zJ ISU = ISU();
        if (ISU != null) {
            ISU.Ry();
        }
    }
}
