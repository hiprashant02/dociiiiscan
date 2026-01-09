package com.bytedance.sdk.openadsdk.ISU;

import android.text.TextUtils;
import com.bykv.vk.openvk.preload.falconx.loader.ILoader;
import com.bykv.vk.openvk.preload.geckox.GeckoHubImp;
import com.bykv.vk.openvk.preload.geckox.IThreadPoolCallback;
import com.bykv.vk.openvk.preload.geckox.model.WebResourceResponseModel;
import com.bykv.vk.openvk.preload.geckox.statistic.IStatisticMonitor;
import com.bytedance.sdk.component.utils.AC;
import com.bytedance.sdk.openadsdk.LbE.zJ;
import com.bytedance.sdk.openadsdk.core.FtF;
import com.bytedance.sdk.openadsdk.core.model.vv;
import com.bytedance.sdk.openadsdk.fzd.zJ;
import com.bytedance.sdk.openadsdk.utils.qi;
import java.security.SecureRandom;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class tU {
    private static final String[] Ry = {"gecko-pangle-sg.byteoversea.com"};

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class Ry {
        private static final tU Ry = new tU();
    }

    private static String LbE() {
        String[] fEc = FtF.LbE().fEc();
        if (fEc == null) {
            fEc = Ry;
        }
        String str = fEc[new SecureRandom().nextInt(fEc.length)];
        if (TextUtils.isEmpty(str)) {
            SecureRandom secureRandom = new SecureRandom();
            String[] strArr = Ry;
            return strArr[secureRandom.nextInt(strArr.length)];
        }
        return str;
    }

    public static void zJ() {
        try {
            GeckoHubImp.setThreadPoolExecutorCallback(new IThreadPoolCallback() { // from class: com.bytedance.sdk.openadsdk.ISU.tU.2
                @Override // com.bykv.vk.openvk.preload.geckox.IThreadPoolCallback
                public ExecutorService getThreadPool() {
                    return qi.LbE();
                }
            });
        } catch (Throwable th2) {
            AC.Ry("GeckoHub", "setThreadPoolExecutor error", th2);
        }
    }

    public ILoader tU() {
        try {
            return GeckoHubImp.inst(FtF.Ry()).getGeckoResLoader();
        } catch (Throwable th2) {
            AC.Ry("GeckoHub", "getGeckoResLoader error", th2);
            return null;
        }
    }

    private tU() {
        try {
            GeckoHubImp.inst(FtF.Ry());
        } catch (Throwable th2) {
            AC.Ry("GeckoHub", "GeckoHubImp init error", th2);
        }
    }

    public static tU Ry() {
        return Ry.Ry;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void tU(Map<String, vv> map, JSONObject jSONObject, String str) {
        try {
            JSONObject jSONObject2 = new JSONObject();
            if (jSONObject == null) {
                jSONObject2.put("success", false);
                jSONObject2.put("msg", str);
                jSONObject2.put("code", 1);
                jSONObject = jSONObject2;
            }
            for (vv vvVar : map.values()) {
                zJ.Ry(vvVar, jSONObject);
            }
        } catch (Throwable th2) {
            AC.Ry("GeckoHub", "upLoadStateEvent error", th2);
        }
    }

    public void Ry(final Map<String, vv> map) {
        try {
            String Ry2 = com.bytedance.sdk.openadsdk.core.AC.Ry(FtF.Ry());
            if (TextUtils.isEmpty(Ry2)) {
                return;
            }
            for (vv vvVar : map.values()) {
                zJ.tU(vvVar);
            }
            GeckoHubImp.setRandomHost(LbE());
            GeckoHubImp.inst(FtF.Ry()).preload(Ry2, new IStatisticMonitor() { // from class: com.bytedance.sdk.openadsdk.ISU.tU.1
                @Override // com.bykv.vk.openvk.preload.geckox.statistic.IStatisticMonitor
                public void upload(String str, JSONObject jSONObject) {
                    if ("geckosdk_update_stats".equals(str)) {
                        vv vvVar2 = (vv) map.get(jSONObject.optString("channel"));
                        if (vvVar2 != null) {
                            zJ.Ry.Ry(str, jSONObject, vvVar2);
                        }
                    } else if ("download_gecko_end".equals(str)) {
                        tU.tU(map, jSONObject, "");
                    }
                }
            }, map.keySet(), new com.bytedance.sdk.openadsdk.ISU.Ry());
        } catch (Throwable th2) {
            tU(map, null, th2.toString());
            AC.Ry("GeckoHub", "releaseGeckoResLoader error", th2);
        }
    }

    public void Ry(ILoader iLoader) {
        if (iLoader != null) {
            try {
                GeckoHubImp.inst(FtF.Ry()).releaseGeckoResLoader(iLoader);
            } catch (Throwable th2) {
                AC.Ry("GeckoHub", "releaseGeckoResLoader error", th2);
            }
        }
    }

    public WebResourceResponseModel Ry(ILoader iLoader, String str, String str2) {
        if (iLoader != null) {
            try {
                return GeckoHubImp.inst(FtF.Ry()).findResAndMsg(iLoader, str, str2);
            } catch (Throwable th2) {
                AC.Ry("GeckoHub", "findRes error", th2);
                return null;
            }
        }
        return null;
    }

    public int Ry(ILoader iLoader, String str) {
        try {
            return GeckoHubImp.inst(FtF.Ry()).getResCount(iLoader, str);
        } catch (Throwable th2) {
            AC.Ry("GeckoHub", "getResCount error", th2);
            return 0;
        }
    }
}
