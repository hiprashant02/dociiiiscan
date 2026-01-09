package com.bytedance.sdk.openadsdk.LbE.Ry;

import android.content.Context;
import android.os.Build;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import com.box.androidsdk.content.models.BoxEvent;
import com.box.androidsdk.content.models.BoxUser;
import com.bytedance.JProtect;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.core.FtF;
import com.bytedance.sdk.openadsdk.core.model.vv;
import com.bytedance.sdk.openadsdk.utils.DeviceUtils;
import com.bytedance.sdk.openadsdk.utils.Gn;
import com.bytedance.sdk.openadsdk.utils.VgX;
import com.bytedance.sdk.openadsdk.utils.kp;
import com.bytedance.sdk.openadsdk.utils.uV;
import com.bytedance.sdk.openadsdk.utils.xD;
import com.ironsource.ge;
import com.ironsource.zk;
import com.microsoft.identity.common.java.cache.CacheKeyValueDelegate;
import java.io.File;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class zJ {
    private final boolean LbE;
    private final String QlQ;
    private long Ry;
    private int tU;
    private final Context zJ;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class Ry {
        private static final zJ Ry = new zJ();
    }

    @JProtect
    private String KN() {
        StringBuilder sb2 = new StringBuilder();
        try {
            if (Gn.QlQ()) {
                sb2.append("MIUI-");
            } else if (Gn.tU()) {
                sb2.append("FLYME-");
            } else {
                String fzd = Gn.fzd();
                if (Gn.Ry(fzd)) {
                    sb2.append("EMUI-");
                }
                if (!TextUtils.isEmpty(fzd)) {
                    sb2.append(fzd);
                    sb2.append(CacheKeyValueDelegate.CACHE_VALUE_SEPARATOR);
                }
            }
            sb2.append(Build.VERSION.INCREMENTAL);
        } catch (Throwable unused) {
        }
        return sb2.toString();
    }

    private int LbE() {
        int rawOffset = TimeZone.getDefault().getRawOffset() / 3600000;
        if (rawOffset < -12) {
            rawOffset = -12;
        }
        if (rawOffset > 12) {
            return 12;
        }
        return rawOffset;
    }

    private String QlQ() {
        if (DeviceUtils.zJ(this.zJ)) {
            return "tv";
        }
        if (DeviceUtils.tU(this.zJ)) {
            return "android_pad";
        }
        return "android";
    }

    private String Ry(int i10) {
        return i10 != 120 ? i10 != 160 ? i10 != 240 ? i10 != 320 ? i10 != 480 ? i10 != 640 ? "mdpi" : "xxxhdpi" : "xxhdpi" : "xhdpi" : "hdpi" : "mdpi" : "ldpi";
    }

    private boolean zJ() {
        try {
            if (!new File("/system/bin/su").exists()) {
                if (!new File("/system/xbin/su").exists()) {
                    return false;
                }
            }
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    public List<com.bytedance.sdk.openadsdk.LbE.Ry> tU(List<com.bytedance.sdk.openadsdk.LbE.Ry> list) {
        ArrayList arrayList = new ArrayList();
        for (com.bytedance.sdk.openadsdk.LbE.Ry ry : list) {
            try {
                JSONObject zJ = ry.zJ();
                zJ.putOpt("_ad_staging_flag", 1);
                arrayList.add(new com.bytedance.sdk.openadsdk.LbE.Ry(ry.Ry, zJ));
            } catch (Exception e10) {
                com.bytedance.sdk.component.utils.AC.Ry("AdLogParamsGenerate", e10.getMessage());
            }
        }
        return arrayList;
    }

    private zJ() {
        this.LbE = zJ();
        this.zJ = FtF.Ry().getApplicationContext();
        this.QlQ = QlQ();
    }

    public static zJ Ry() {
        return Ry.Ry;
    }

    public String Ry(List<com.bytedance.sdk.openadsdk.LbE.Ry> list) {
        return xD.QlQ((list.size() <= 0 || list.get(0) == null || list.get(0).zJ() == null) ? "" : list.get(0).zJ().optString("app_log_url"));
    }

    private void Ry(com.bytedance.sdk.openadsdk.LbE.Ry ry, boolean z10) {
        String optString;
        if (ry == null) {
            return;
        }
        try {
            if (z10) {
                optString = ry.zJ().optJSONObject("params").optString("log_extra", "");
            } else {
                optString = ry.zJ().optString("log_extra", "");
            }
            long Ry2 = vv.Ry(optString);
            int LbE = vv.LbE(optString);
            if (Ry2 == 0) {
                Ry2 = this.Ry;
            }
            this.Ry = Ry2;
            if (LbE == 0) {
                LbE = this.tU;
            }
            this.tU = LbE;
        } catch (Exception e10) {
            com.bytedance.sdk.component.utils.AC.Ry("AdLogParamsGenerate", "getInfoFromLogExtra exception", e10.getMessage());
        }
    }

    @JProtect
    public JSONObject tU() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(ge.f24506c0, xD.zJ());
            jSONObject.put("ad_sdk_version", BuildConfig.VERSION_NAME);
            jSONObject.put("app_version", xD.ISU());
            jSONObject.put("sim_op", Ry(this.zJ));
            jSONObject.put("root", this.LbE ? 1 : 0);
            jSONObject.put(BoxUser.FIELD_TIMEZONE, LbE());
            jSONObject.put("access", kp.Ry(this.zJ));
            jSONObject.put(ge.E, "Android");
            jSONObject.put("os_version", Build.VERSION.RELEASE);
            jSONObject.put("os_api", Build.VERSION.SDK_INT);
            jSONObject.put("device_type", this.QlQ);
            jSONObject.put("device_model", Build.MODEL);
            jSONObject.put("device_brand", Build.BRAND);
            jSONObject.put("device_manufacturer", Build.MANUFACTURER);
            jSONObject.put(BoxUser.FIELD_LANGUAGE, Locale.getDefault().getLanguage());
            jSONObject.put("resolution", uV.LbE(this.zJ) + "x" + uV.zJ(this.zJ));
            jSONObject.put("display_density", Ry(uV.ISU(this.zJ)));
            jSONObject.put("density_dpi", uV.ISU(this.zJ));
            jSONObject.put(zk.f28659b, "1371");
            jSONObject.put("device_id", com.bytedance.sdk.openadsdk.core.AC.Ry(this.zJ));
            jSONObject.put("rom", KN());
            jSONObject.put("cpu_abi", Build.CPU_ABI);
            jSONObject.put("ut", this.tU);
            jSONObject.put("uid", this.Ry);
            jSONObject.put("google_aid", com.bytedance.sdk.openadsdk.ACI.Ry.tU.Ry.Ry().tU());
            jSONObject.put("locale_language", DeviceUtils.LbE());
            jSONObject.put("screen_bright", Math.ceil(DeviceUtils.QlQ() * 10.0f) / 10.0d);
            jSONObject.put("is_screen_off", DeviceUtils.tU() ? 0 : 1);
            com.bytedance.sdk.openadsdk.core.settings.KN LbE = FtF.LbE();
            jSONObject.put("force_language", com.bytedance.sdk.component.utils.vv.Ry(this.zJ, "tt_choose_language"));
            if (LbE.bi("mnc")) {
                jSONObject.put("mnc", VgX.zJ());
            }
            if (LbE.bi("mcc")) {
                jSONObject.put("mcc", VgX.tU());
            }
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    public JSONObject Ry(List<com.bytedance.sdk.openadsdk.LbE.Ry> list, long j10, JSONObject jSONObject, boolean z10) {
        JSONObject jSONObject2 = new JSONObject();
        try {
            Ry(list.get(0), z10);
            jSONObject2.put("header", jSONObject);
            JSONArray jSONArray = new JSONArray();
            for (com.bytedance.sdk.openadsdk.LbE.Ry ry : list) {
                jSONArray.put(ry.Ry(z10));
            }
            if (z10) {
                jSONObject2.put("event_v3", jSONArray);
                jSONObject2.put("magic_tag", "ss_app_log");
            } else {
                jSONObject2.put(BoxEvent.TYPE, jSONArray);
            }
            jSONObject2.put("_gen_time", j10);
            jSONObject2.put("local_time", j10 / 1000);
        } catch (JSONException unused) {
        }
        return jSONObject2;
    }

    public List<com.bytedance.sdk.openadsdk.LbE.Ry> Ry(List<com.bytedance.sdk.openadsdk.LbE.Ry> list, boolean z10) {
        ArrayList arrayList = new ArrayList();
        for (com.bytedance.sdk.openadsdk.LbE.Ry ry : list) {
            try {
                JSONObject jSONObject = new JSONObject();
                JSONObject zJ = ry.zJ();
                jSONObject.putOpt(BoxEvent.TYPE, zJ.optString("label"));
                long optLong = zJ.optLong("event_ts", System.currentTimeMillis());
                jSONObject.putOpt("local_time_ms", Long.valueOf(optLong));
                jSONObject.putOpt("datetime", com.bytedance.sdk.openadsdk.LbE.KN.zJ.format(new Date(optLong)));
                JSONObject jSONObject2 = new JSONObject();
                Iterator<String> keys = zJ.keys();
                while (keys.hasNext()) {
                    String next = keys.next();
                    if (!TextUtils.equals(next, "label")) {
                        jSONObject2.putOpt(next, zJ.opt(next));
                    }
                }
                if (z10) {
                    jSONObject2.putOpt("_ad_staging_flag", 3);
                }
                jSONObject.putOpt("params", jSONObject2);
                arrayList.add(new com.bytedance.sdk.openadsdk.LbE.KN(ry.Ry, jSONObject));
            } catch (Exception e10) {
                com.bytedance.sdk.component.utils.AC.Ry("AdLogParamsGenerate", e10.getMessage());
            }
        }
        return arrayList;
    }

    private String Ry(Context context) {
        try {
            TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService(BoxUser.FIELD_PHONE);
            return telephonyManager == null ? "" : telephonyManager.getSimOperator();
        } catch (Throwable unused) {
            return "";
        }
    }
}
