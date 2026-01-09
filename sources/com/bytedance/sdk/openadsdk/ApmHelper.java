package com.bytedance.sdk.openadsdk;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.apm.insight.AttachUserData;
import com.apm.insight.CrashType;
import com.apm.insight.ICrashCallback;
import com.apm.insight.MonitorCrash;
import com.bytedance.sdk.component.jC.jC;
import com.bytedance.sdk.openadsdk.LbE.zJ;
import com.bytedance.sdk.openadsdk.core.AC;
import com.bytedance.sdk.openadsdk.core.FtF;
import com.bytedance.sdk.openadsdk.core.model.vv;
import com.bytedance.sdk.openadsdk.core.settings.KN;
import com.bytedance.sdk.openadsdk.utils.qi;
import com.bytedance.sdk.openadsdk.utils.xD;
import com.ironsource.ge;
import com.ironsource.zk;
import com.microsoft.identity.common.adal.internal.AuthenticationConstants;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class ApmHelper {
    private static Ry ISU = null;
    private static tU KN = null;
    private static boolean LbE = false;
    private static volatile boolean Ry = false;
    private static String zJ;
    private static final AtomicBoolean tU = new AtomicBoolean(false);
    private static boolean QlQ = false;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class Ry {
        public final String Ry;
        public final String tU;
        public final Throwable zJ;

        public Ry(String str, String str2, Throwable th2) {
            this.Ry = str;
            this.tU = str2;
            this.zJ = th2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public interface tU {
        void Ry(String str, String str2, Throwable th2);
    }

    private static Map<String, String> QM() {
        HashMap hashMap = new HashMap();
        vv Ry2 = com.bytedance.sdk.openadsdk.utils.tU.Ry();
        if (Ry2 != null) {
            hashMap.put("adType", String.valueOf(Ry2.him()));
            hashMap.put(zk.f28659b, String.valueOf(Ry2.Ya()));
            hashMap.put("cid", Ry2.FKK());
            hashMap.put("reqId", Ry2.Vr());
            hashMap.put("rit", Ry2.Gn("-1"));
            int VgX = Ry2.VgX();
            if (Ry2.qv() != 2) {
                VgX = -1;
            }
            hashMap.put("render_type", String.valueOf(VgX));
        }
        return hashMap;
    }

    public static void initApm(final Context context, final InitConfig initConfig) {
        if (!tU.compareAndSet(false, true) || Ry) {
            return;
        }
        qi.Ry(new jC("init-apm") { // from class: com.bytedance.sdk.openadsdk.ApmHelper.1
            @Override // java.lang.Runnable
            public void run() {
                if (!ApmHelper.Ry) {
                    KN LbE2 = FtF.LbE();
                    boolean unused = ApmHelper.LbE = LbE2.Jl();
                    if (ApmHelper.LbE && !TextUtils.isEmpty(LbE2.MSB())) {
                        String unused2 = ApmHelper.zJ = initConfig.getAppId();
                        String[] strArr = {"com.bytedance.sdk.component", "com.bytedance.sdk.mediation", BuildConfig.LIBRARY_PACKAGE_NAME, "com.com.bytedance.overseas.sdk", "com.pgl.ssdk", "com.bykv.vk", "com.iab.omid.library.bytedance2", "com.bytedance.adsdk"};
                        String Ry2 = AC.Ry(context);
                        String MSB = LbE2.MSB();
                        try {
                            final MonitorCrash initSDK = MonitorCrash.initSDK(context, "10000001", 6509L, BuildConfig.VERSION_NAME, strArr);
                            initSDK.setCustomDataCallback(new AttachUserData() { // from class: com.bytedance.sdk.openadsdk.ApmHelper.1.1
                                @Override // com.apm.insight.AttachUserData
                                public Map<? extends String, ? extends String> getUserData(CrashType crashType) {
                                    Map<? extends String, ? extends String> zJ2 = ApmHelper.zJ();
                                    if (zJ2.containsKey("render_type")) {
                                        initSDK.addTags("render_type", zJ2.get("render_type"));
                                    } else {
                                        initSDK.addTags("render_type", "-2");
                                    }
                                    return zJ2;
                                }
                            });
                            if (LbE2.OgT()) {
                                initSDK.config().setSoList(new String[]{"libnms.so", "libtobEmbedPagEncrypt.so", "tt_ugen_layout.so"});
                            }
                            initSDK.config().setDeviceId(Ry2);
                            initSDK.setReportUrl(MSB);
                            initSDK.addTags("host_appid", ApmHelper.zJ);
                            initSDK.addTags("sdk_version", BuildConfig.VERSION_NAME);
                            tU unused3 = ApmHelper.KN = new tU() { // from class: com.bytedance.sdk.openadsdk.ApmHelper.1.2
                                @Override // com.bytedance.sdk.openadsdk.ApmHelper.tU
                                public void Ry(String str, String str2, Throwable th2) {
                                    initSDK.reportCustomErr(str, str2, th2);
                                }
                            };
                            boolean unused4 = ApmHelper.Ry = true;
                            ApmHelper.zJ(Ry2, MSB);
                            initSDK.registerCrashCallback(new ICrashCallback() { // from class: com.bytedance.sdk.openadsdk.ApmHelper.1.3
                                @Override // com.apm.insight.ICrashCallback
                                public void onCrash(CrashType crashType, String str, Thread thread) {
                                    if (!ApmHelper.QlQ) {
                                        ApmHelper.LbE(crashType.getName());
                                    }
                                    boolean unused5 = ApmHelper.QlQ = true;
                                }
                            }, CrashType.ALL);
                            Ry ry = ApmHelper.ISU;
                            Ry unused5 = ApmHelper.ISU = null;
                            if (ry != null) {
                                ApmHelper.KN.Ry(ry.Ry, ry.tU, ry.zJ);
                            }
                        } catch (Throwable unused6) {
                            boolean unused7 = ApmHelper.Ry = false;
                        }
                    }
                }
                ApmHelper.tU.set(false);
            }
        });
    }

    public static boolean isIsInit() {
        return Ry;
    }

    public static void reportCustomError(String str, String str2, Throwable th2) {
        tU tUVar = KN;
        if (tUVar != null) {
            tUVar.Ry(str, str2, th2);
        } else {
            ISU = new Ry(str, str2, th2);
        }
    }

    public static void reportPvFromBackGround() {
        if (LbE) {
            tU(AC.Ry(FtF.Ry()), FtF.LbE().MSB());
        }
    }

    static /* synthetic */ Map zJ() {
        return QM();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void LbE(final String str) {
        final vv Ry2 = com.bytedance.sdk.openadsdk.utils.tU.Ry();
        if (Ry2 != null) {
            String Ry3 = xD.Ry(Ry2);
            if (TextUtils.isEmpty(Ry3)) {
                return;
            }
            zJ.Ry(System.currentTimeMillis(), Ry2, Ry3, "sdk_crash_info", new com.bytedance.sdk.openadsdk.fzd.zJ.Ry() { // from class: com.bytedance.sdk.openadsdk.ApmHelper.2
                @Override // com.bytedance.sdk.openadsdk.fzd.zJ.Ry
                public JSONObject Ry() {
                    JSONObject jSONObject = new JSONObject();
                    try {
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("type", str);
                        jSONObject2.put("material", com.bytedance.sdk.component.utils.Ry.Ry(Ry2.Qd()).toString());
                        jSONObject.put("ad_extra_data", jSONObject2.toString());
                    } catch (JSONException unused) {
                    }
                    return jSONObject;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void zJ(String str, String str2) {
        tU(str, str2);
    }

    private static void tU(String str, String str2) {
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        FtF.zJ().Ry(zJ(str), AuthenticationConstants.Broker.REDIRECT_SSL_PREFIX + str2 + "/monitor/collect/c/session?version_code=6509&device_platform=android&aid=10000001");
    }

    private static JSONObject zJ(String str) {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        JSONObject jSONObject3 = new JSONObject();
        try {
            jSONObject3.put("sdk_version", BuildConfig.VERSION_NAME);
            jSONObject3.put("host_app_id", zJ);
            jSONObject2.putOpt("custom", jSONObject3);
            jSONObject2.put(ge.E, "Android");
            jSONObject2.put("os_version", Build.VERSION.RELEASE);
            jSONObject2.put("device_model", Build.MODEL);
            jSONObject2.put("device_brand", Build.BRAND);
            jSONObject2.put("sdk_version_name", "0.0.5");
            jSONObject2.put(zk.f28659b, "10000001");
            jSONObject2.put("update_version_code", BuildConfig.VERSION_CODE);
            jSONObject2.put("bd_did", str);
            jSONObject.putOpt("header", jSONObject2);
            jSONObject.putOpt("local_time", Long.valueOf(System.currentTimeMillis()));
            JSONArray jSONArray = new JSONArray();
            jSONArray.put(new JSONObject().put("local_time_ms", System.currentTimeMillis()));
            jSONObject.putOpt("launch", jSONArray);
        } catch (JSONException e10) {
            com.bytedance.sdk.component.utils.AC.Ry("ApmHelper", e10.getMessage());
        }
        return jSONObject;
    }
}
