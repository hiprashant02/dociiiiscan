package com.bytedance.sdk.openadsdk.core.settings;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import com.box.androidsdk.content.models.BoxUser;
import com.bytedance.sdk.component.utils.kp;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.core.FtF;
import com.bytedance.sdk.openadsdk.core.VgX;
import com.bytedance.sdk.openadsdk.multipro.aidl.BinderPoolService;
import com.bytedance.sdk.openadsdk.utils.DeviceUtils;
import com.bytedance.sdk.openadsdk.utils.xD;
import com.inmobi.sdk.InMobiSdk;
import com.ironsource.b9;
import com.ironsource.ge;
import java.io.IOException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import org.json.JSONException;
import org.json.JSONObject;
import w3.b;
import zendesk.core.Constants;
/* loaded from: classes.dex */
public class fzd extends com.bytedance.sdk.component.jC.jC {
    private final Ry Ry;
    private final yN tU;
    private final Set<QlQ> zJ;

    /* loaded from: classes.dex */
    public interface Ry {
        void Ry(boolean z10);
    }

    public fzd(Ry ry, yN yNVar, QlQ... qlQArr) {
        super("SetF");
        HashSet hashSet = new HashSet();
        this.zJ = hashSet;
        this.Ry = ry;
        this.tU = yNVar;
        hashSet.addAll(Arrays.asList(qlQArr));
    }

    private JSONObject tU(JSONObject jSONObject) {
        return com.bytedance.sdk.component.utils.Ry.Ry(jSONObject);
    }

    @Override // java.lang.Runnable
    public void run() {
        final String str;
        Log.d("TTAD.SdkSettingsFetch", "Start Try");
        int Ry2 = kp.Ry(FtF.Ry(), 0L);
        if (Ry2 == 0) {
            Log.d("TTAD.SdkSettingsFetch", "No net");
            this.Ry.Ry(false);
            return;
        }
        final com.bytedance.sdk.openadsdk.fzd.Ry.KN kn2 = new com.bytedance.sdk.openadsdk.fzd.Ry.KN(1);
        JSONObject Ry3 = Ry(Ry2);
        com.bytedance.sdk.component.ISU.tU.LbE tU = com.bytedance.sdk.openadsdk.FtF.zJ.Ry().tU().tU();
        try {
            str = com.bytedance.sdk.openadsdk.jC.LbE.Ry(tU, xD.LbE("/api/ad/union/sdk/settings/"));
            try {
                tU.tU(str);
                tU.tU(Constants.USER_AGENT_HEADER_KEY, xD.zJ());
                kn2.Ry(str);
            } catch (Exception unused) {
            }
        } catch (Exception unused2) {
            str = null;
        }
        String jSONObject = tU(Ry3).toString();
        if (FtF.LbE().nvZ() && VgX.Ry().ISU() == 1) {
            xD.Ry("Pangle_Debug_Mode", jSONObject, FtF.Ry());
        }
        tU.Ry(jSONObject, FtF.LbE().FtF());
        kn2.Ry(tU.LbE()).Ry();
        tU.Ry(6);
        tU.Ry("setting");
        com.bytedance.sdk.openadsdk.pjf.zJ.Ry(new com.bytedance.sdk.openadsdk.pjf.LbE() { // from class: com.bytedance.sdk.openadsdk.core.settings.fzd.1
            @Override // com.bytedance.sdk.openadsdk.pjf.LbE
            public com.bytedance.sdk.openadsdk.pjf.tU.Ry generatorModel() {
                com.bytedance.sdk.openadsdk.pjf.tU.Ry ry = new com.bytedance.sdk.openadsdk.pjf.tU.Ry();
                ry.tU("settings_fetch");
                return ry;
            }
        });
        tU.Ry(new com.bytedance.sdk.component.ISU.Ry.Ry() { // from class: com.bytedance.sdk.openadsdk.core.settings.fzd.2
            @Override // com.bytedance.sdk.component.ISU.Ry.Ry
            public void Ry(com.bytedance.sdk.component.ISU.tU.zJ zJVar, com.bytedance.sdk.component.ISU.tU tUVar) {
                JSONObject jSONObject2;
                int optInt;
                int Ry4 = tUVar.Ry();
                String LbE = tUVar.LbE();
                if (FtF.LbE().nvZ() && VgX.Ry().ISU() == 1) {
                    xD.Ry("Pangle_Debug_Mode", LbE, FtF.Ry());
                }
                if (tUVar.KN() && !TextUtils.isEmpty(LbE)) {
                    kn2.zJ(LbE).Ry(Ry4).Ry(true);
                    String str2 = null;
                    try {
                        jSONObject2 = new JSONObject(LbE);
                    } catch (JSONException unused3) {
                        jSONObject2 = null;
                    }
                    if (jSONObject2 != null && (optInt = jSONObject2.optInt("cypher", -1)) != -1) {
                        if (optInt == 3) {
                            str2 = com.bytedance.sdk.component.utils.Ry.zJ(jSONObject2.optString("message"));
                            if (!TextUtils.isEmpty(str2)) {
                                try {
                                    jSONObject2 = new JSONObject(str2);
                                } catch (Throwable unused4) {
                                }
                            }
                        }
                        try {
                            fzd.this.Ry(str2, tUVar.zJ());
                        } catch (Throwable unused5) {
                        }
                        try {
                            fzd.this.Ry(jSONObject2);
                            FtF.LbE().Ry(System.currentTimeMillis());
                            com.bytedance.sdk.openadsdk.pjf.zJ.tU(new com.bytedance.sdk.openadsdk.pjf.LbE() { // from class: com.bytedance.sdk.openadsdk.core.settings.fzd.2.1
                                @Override // com.bytedance.sdk.openadsdk.pjf.LbE
                                public com.bytedance.sdk.openadsdk.pjf.tU.Ry generatorModel() {
                                    com.bytedance.sdk.openadsdk.pjf.tU.Ry ry = new com.bytedance.sdk.openadsdk.pjf.tU.Ry();
                                    ry.tU("settings_fetch");
                                    return ry;
                                }
                            });
                        } catch (Throwable unused6) {
                        }
                        fzd.this.Ry.Ry(true);
                        com.bytedance.sdk.openadsdk.core.BOt.Ry.Ry();
                        return;
                    }
                } else {
                    com.bytedance.sdk.openadsdk.pjf.zJ.zJ(new com.bytedance.sdk.openadsdk.pjf.LbE() { // from class: com.bytedance.sdk.openadsdk.core.settings.fzd.2.2
                        @Override // com.bytedance.sdk.openadsdk.pjf.LbE
                        public com.bytedance.sdk.openadsdk.pjf.tU.Ry generatorModel() {
                            com.bytedance.sdk.openadsdk.pjf.tU.Ry ry = new com.bytedance.sdk.openadsdk.pjf.tU.Ry();
                            ry.tU("settings_fetch");
                            return ry;
                        }
                    });
                }
                kn2.zJ(LbE).Ry(Ry4).LbE(tUVar.tU()).Ry(tUVar.KN());
                if (!tUVar.KN()) {
                    com.bytedance.sdk.openadsdk.fzd.Ry.QlQ.Ry("settings_fetch", str, Ry4, tUVar.tU());
                }
                fzd.this.Ry.Ry(false);
            }

            @Override // com.bytedance.sdk.component.ISU.Ry.Ry
            public void Ry(com.bytedance.sdk.component.ISU.tU.zJ zJVar, IOException iOException) {
                kn2.LbE(iOException != null ? iOException.getMessage() : null).Ry(false);
                fzd.this.Ry.Ry(false);
                com.bytedance.sdk.openadsdk.core.BOt.Ry.Ry();
                com.bytedance.sdk.openadsdk.pjf.zJ.zJ(new com.bytedance.sdk.openadsdk.pjf.LbE() { // from class: com.bytedance.sdk.openadsdk.core.settings.fzd.2.3
                    @Override // com.bytedance.sdk.openadsdk.pjf.LbE
                    public com.bytedance.sdk.openadsdk.pjf.tU.Ry generatorModel() {
                        com.bytedance.sdk.openadsdk.pjf.tU.Ry ry = new com.bytedance.sdk.openadsdk.pjf.tU.Ry();
                        ry.tU("settings_fetch");
                        return ry;
                    }
                });
                com.bytedance.sdk.openadsdk.fzd.Ry.QlQ.Ry("settings_fetch", str, -1, iOException != null ? iOException.getMessage() : null);
            }
        });
        DeviceUtils.jOT();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Ry(String str, Map<String, String> map) {
        int i10 = 1;
        try {
            if (!TextUtils.isEmpty(str) && map != null) {
                HashMap hashMap = new HashMap();
                for (Map.Entry<String, String> entry : map.entrySet()) {
                    String key = entry.getKey();
                    if (key != null) {
                        hashMap.put(key.toLowerCase(Locale.US), entry.getValue());
                    }
                }
                int parseInt = Integer.parseInt((String) hashMap.get("active-control"));
                long parseLong = Long.parseLong((String) hashMap.get("ts"));
                String str2 = (String) hashMap.get("pst");
                String a10 = b.a(str + parseInt + parseLong);
                if (a10 != null) {
                    if (a10.equalsIgnoreCase(str2)) {
                        i10 = parseInt;
                    }
                }
            }
        } catch (Throwable unused) {
        }
        AC.Ry(i10);
    }

    public static JSONObject Ry(int i10) {
        JSONObject jSONObject = new JSONObject();
        try {
            KN LbE = FtF.LbE();
            jSONObject.put(ge.B, Build.MODEL);
            jSONObject.put("device_city", xD.kj());
            if (LbE.bi(ge.S0)) {
                jSONObject.put(ge.S0, com.bytedance.sdk.openadsdk.ACI.Ry.tU.Ry.Ry().tU());
            }
            jSONObject.put(InMobiSdk.IM_GDPR_CONSENT_GDPR_APPLIES, com.bytedance.sdk.openadsdk.core.QM.tU().QM());
            jSONObject.put("coppa", com.bytedance.sdk.openadsdk.core.QM.tU().jC());
            jSONObject.put("ccpa", com.bytedance.sdk.openadsdk.core.QM.tU().ri());
            if (LbE.bi("mcc")) {
                jSONObject.put("mcc", com.bytedance.sdk.openadsdk.utils.VgX.tU());
            }
            Context Ry2 = FtF.Ry();
            jSONObject.put("conn_type", xD.ISU(i10));
            jSONObject.put(ge.E, 1);
            jSONObject.put("oversea_version_type", 1);
            jSONObject.put("os_version", Build.VERSION.RELEASE);
            jSONObject.put("aos_api_level", Build.VERSION.SDK_INT);
            jSONObject.put("sdk_version", BuildConfig.VERSION_NAME);
            jSONObject.put(BoxUser.FIELD_LANGUAGE, com.bytedance.sdk.openadsdk.core.AC.tU());
            jSONObject.put("time_zone", xD.ACI());
            jSONObject.put(b9.h.V, xD.QlQ());
            jSONObject.put(b9.h.L, xD.Ry() ? 1 : 2);
            jSONObject.put("app_version", xD.ISU());
            jSONObject.put("vendor", Build.MANUFACTURER);
            jSONObject.put("uuid", com.bytedance.sdk.openadsdk.core.AC.zJ(Ry2));
            String LbE2 = com.bytedance.sdk.openadsdk.core.QM.tU().LbE();
            if (LbE2 != null) {
                jSONObject.put("app_id", LbE2);
            }
            long currentTimeMillis = System.currentTimeMillis() / 1000;
            jSONObject.put("ts", currentTimeMillis);
            jSONObject.put("req_sign", com.bytedance.sdk.component.utils.QlQ.Ry(LbE2 != null ? LbE2.concat(String.valueOf(currentTimeMillis)).concat(BuildConfig.VERSION_NAME) : ""));
            jSONObject.put("tcstring", pjf.zJ(Ry2));
            jSONObject.put("tcf_gdpr", pjf.tU(Ry2));
            jSONObject.put("lmt", DeviceUtils.zJ());
            jSONObject.put("locale_language", DeviceUtils.LbE());
            jSONObject.put("channel", b9.h.Z);
            JSONObject QlQ = LbE.QlQ();
            if (QlQ != null) {
                jSONObject.put("digest", QlQ);
            }
            jSONObject.put("data_time", LbE.KN());
            jSONObject.put("app_set_id_scope", LbE.tU());
            jSONObject.put("app_set_id", LbE.zJ());
            jSONObject.put("installed_source", LbE.LbE());
            if (LbE.bi(ge.S0)) {
                jSONObject.put("did", com.bytedance.sdk.openadsdk.core.AC.Ry(FtF.Ry()));
            }
            String QlQ2 = com.bytedance.sdk.openadsdk.core.QM.tU().QlQ();
            if (!TextUtils.isEmpty(QlQ2)) {
                jSONObject.put("mediation", QlQ2);
            }
            jSONObject.put(b9.h.G, DeviceUtils.Ry(Ry2, true));
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    public boolean Ry(JSONObject jSONObject) {
        this.tU.Ry(jSONObject);
        for (QlQ qlQ : this.zJ) {
            if (qlQ != null) {
                qlQ.Ry(jSONObject);
            }
        }
        return this.tU.zJ;
    }

    public static boolean Ry() {
        return BinderPoolService.Ry;
    }
}
