package com.bytedance.sdk.openadsdk.core;

import android.content.Context;
import android.os.Build;
import android.os.SystemClock;
import android.text.TextUtils;
import com.bytedance.sdk.component.embedapplog.PangleEncryptConstant;
import com.bytedance.sdk.component.embedapplog.PangleEncryptManager;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.utils.uV;
import com.bytedance.sdk.openadsdk.utils.xD;
import com.ironsource.b9;
import com.ironsource.ge;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import org.json.JSONObject;
import w3.c;
@Deprecated
/* loaded from: classes.dex */
public class bi implements utO {
    private static final Map<Integer, String> QlQ = new HashMap<Integer, String>(12) { // from class: com.bytedance.sdk.openadsdk.core.bi.1
        {
            put(1, "abtest");
            put(2, "user_data");
            put(3, ge.S0);
            put(4, "apk-sign");
            put(5, "app_set_id_scope");
            put(6, "app_set_id");
            put(7, "installed_source");
            put(8, "app_running_time");
            put(9, "vendor");
            put(10, ge.B);
            put(11, "user_agent_device");
            put(12, "user_agent_webview");
            put(13, "sys_compiling_time");
            put(14, "sec_did");
            put(15, "url");
            put(16, "X-Argus");
            put(17, "X-Ladon");
            put(18, "X-Khronos");
            put(19, "X-Gorgon");
            put(20, "pangle_m");
            put(21, "screen_height");
            put(22, "screen_width");
            put(23, "rom_version");
            put(24, "carrier_name");
            put(25, "os_version");
            put(26, "conn_type");
            put(27, "boot");
            put(28, "feature_data");
            put(29, "t_ver");
            put(30, "aab");
            put(31, "w_ver");
            put(32, "is_fold");
            put(33, "abi");
        }
    };
    boolean Ry = false;
    boolean tU = false;
    String zJ = "com.union_test.internationad";
    String LbE = "8025677";
    private int KN = 0;

    @Override // com.bytedance.sdk.openadsdk.core.utO
    public int ISU() {
        return this.KN;
    }

    @Override // com.bytedance.sdk.openadsdk.core.utO
    public int KN() {
        return QM.tU().ri();
    }

    @Override // com.bytedance.sdk.openadsdk.core.utO
    public String LbE() {
        return BuildConfig.VERSION_NAME;
    }

    @Override // com.bytedance.sdk.openadsdk.core.utO
    /* renamed from: QlQ */
    public bi tU(String str) {
        QM.tU().zJ(str);
        return this;
    }

    @Override // com.bytedance.sdk.openadsdk.core.utO
    public utO zJ(int i10) {
        QM.tU().zJ(i10);
        return this;
    }

    @Override // com.bytedance.sdk.openadsdk.core.utO
    public utO KN(int i10) {
        QM.tU().Ry(i10);
        return this;
    }

    @Override // com.bytedance.sdk.openadsdk.core.utO
    /* renamed from: LbE */
    public bi Ry(String str) {
        QM.tU().Ry(str);
        return this;
    }

    @Override // com.bytedance.sdk.openadsdk.core.utO
    public String QlQ() {
        return zJ((String) null);
    }

    @Override // com.bytedance.sdk.openadsdk.core.utO
    public utO Ry(int i10) {
        QM.tU().QlQ(i10);
        return this;
    }

    @Override // com.bytedance.sdk.openadsdk.core.utO
    public utO tU(int i10) {
        QM.tU().tU(i10);
        return this;
    }

    @Override // com.bytedance.sdk.openadsdk.core.utO
    public int zJ() {
        return QM.tU().QM();
    }

    @Override // com.bytedance.sdk.openadsdk.core.utO
    public utO LbE(int i10) {
        QM.tU().KN(i10);
        return this;
    }

    @Override // com.bytedance.sdk.openadsdk.core.utO
    public utO QlQ(int i10) {
        this.KN = i10;
        return this;
    }

    @Override // com.bytedance.sdk.openadsdk.core.utO
    public utO Ry() {
        com.bytedance.sdk.component.utils.AC.Ry("PangleSDK-6509");
        c.c("PangleSDK-6509");
        com.bytedance.sdk.component.utils.AC.tU();
        com.bytedance.sdk.component.ISU.Ry.Ry();
        c.a();
        com.bytedance.sdk.openadsdk.utils.eJ.Ry();
        return this;
    }

    @Override // com.bytedance.sdk.openadsdk.core.utO
    public int tU() {
        return QM.tU().jC();
    }

    @Override // com.bytedance.sdk.openadsdk.core.utO
    public String zJ(String str) {
        int i10;
        xD.BOt("getBiddingToken");
        com.bytedance.sdk.openadsdk.core.QM.zJ.Ry();
        try {
            JSONObject jSONObject = new JSONObject();
            boolean z10 = true;
            jSONObject.put("is_init", fzd.QlQ() ? 1 : 0);
            String BOt = FtF.LbE().BOt();
            String ri2 = FtF.LbE().ri();
            if (BOt != null && ri2 != null) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("version", BOt);
                jSONObject2.put("param", ri2);
                jSONObject.put("abtest", jSONObject2);
            }
            jSONObject.put("ad_sdk_version", BuildConfig.VERSION_NAME);
            jSONObject.put(b9.h.V, xD.QlQ());
            jSONObject.put("user_data", ri.Ry(TextUtils.isEmpty(str) ? null : new AdSlot.Builder().setCodeId(str).build()));
            jSONObject.put("ts", System.currentTimeMillis() / 1000);
            if (jSONObject.toString().getBytes().length <= 2680) {
                com.bytedance.sdk.openadsdk.core.settings.KN LbE = FtF.LbE();
                if (LbE.bi(ge.S0)) {
                    jSONObject.put(ge.S0, com.bytedance.sdk.openadsdk.ACI.Ry.tU.Ry.Ry().tU());
                }
                jSONObject.put("app_reg", LbE.Sp() ? 1 : 0);
                Context Ry = FtF.Ry();
                jSONObject.put("apk-sign", com.bytedance.sdk.openadsdk.common.tU.ISU());
                jSONObject.put("app_set_id_scope", com.bytedance.sdk.openadsdk.core.settings.LbE.tU());
                jSONObject.put("app_set_id", com.bytedance.sdk.openadsdk.core.settings.LbE.zJ());
                jSONObject.put("installed_source", com.bytedance.sdk.openadsdk.core.settings.LbE.LbE());
                jSONObject.put("app_running_time", (System.currentTimeMillis() - fzd.Ry()) / 1000);
                jSONObject.put("rewardedfull_link", com.bytedance.sdk.openadsdk.core.settings.pjf.vIB().YUj() ? 1 : 0);
                jSONObject.put("js_render_ver", com.bytedance.sdk.openadsdk.core.jC.AC.tU());
                jSONObject.put("js_render_v3_ver", com.bytedance.sdk.openadsdk.core.jC.AC.zJ());
                jSONObject.put("vendor", Build.MANUFACTURER);
                jSONObject.put(ge.B, Build.MODEL);
                jSONObject.put("user_agent_device", xD.tU());
                jSONObject.put("user_agent_webview", xD.zJ());
                jSONObject.put("sys_compiling_time", AC.tU(Ry));
                jSONObject.put("screen_height", uV.LbE(Ry));
                jSONObject.put("screen_width", uV.zJ(Ry));
                jSONObject.put("rom_version", com.bytedance.sdk.openadsdk.utils.Gn.Ry());
                jSONObject.put("carrier_name", com.bytedance.sdk.openadsdk.utils.VgX.Ry());
                jSONObject.put("os_version", Build.VERSION.RELEASE);
                jSONObject.put("conn_type", xD.AC(Ry));
                if (LbE.bi("boot")) {
                    jSONObject.put("boot", String.valueOf(System.currentTimeMillis() - SystemClock.elapsedRealtime()));
                }
                xD.Ry(jSONObject);
                com.bytedance.sdk.openadsdk.core.QM.zJ.Ry(jSONObject);
                com.bytedance.sdk.openadsdk.utils.KN.Ry(jSONObject, Ry);
                i10 = QlQ.size();
            } else {
                i10 = 2;
            }
            while (i10 > 0 && jSONObject.toString().getBytes().length > 2680) {
                jSONObject.remove(QlQ.get(Integer.valueOf(i10)));
                i10--;
            }
            com.bytedance.sdk.openadsdk.KN.tU.Ry().Ry(jSONObject);
            if (!com.bytedance.sdk.openadsdk.core.settings.pjf.AH() || !com.bytedance.sdk.openadsdk.core.settings.pjf.vIB().Ry(PangleEncryptConstant.CryptDataScene.BIDDING_TOKEN)) {
                z10 = false;
            }
            JSONObject Ry2 = Ry(jSONObject, z10);
            while (i10 > 0 && Ry2.toString().getBytes().length > 4096) {
                jSONObject.remove(QlQ.get(Integer.valueOf(i10)));
                Ry2 = Ry(jSONObject, z10);
                i10--;
            }
            if (com.bytedance.sdk.component.utils.AC.LbE()) {
                Objects.toString(Ry2);
                int length = Ry2.toString().getBytes().length;
            }
            Objects.toString(Ry2);
            return Ry2.toString();
        } catch (Throwable unused) {
            return "";
        }
    }

    private JSONObject Ry(JSONObject jSONObject, boolean z10) {
        JSONObject Ry;
        if (z10) {
            Ry = PangleEncryptManager.encryptType4(jSONObject, new eJ(PangleEncryptConstant.CryptDataScene.BIDDING_TOKEN));
            kp.Ry(Ry);
        } else {
            Ry = com.bytedance.sdk.component.utils.Ry.Ry(jSONObject);
        }
        return Ry != null ? Ry : new JSONObject();
    }

    @Override // com.bytedance.sdk.openadsdk.core.utO
    public boolean Ry(String str, int i10, String str2, String str3, String str4) {
        if (this.zJ.equals(FtF.Ry().getPackageName()) && this.LbE.equals(QM.tU().LbE()) && !TextUtils.isEmpty(str)) {
            try {
                Method Ry = com.bytedance.sdk.component.utils.pIU.Ry("com.bytedance.sdk.openadsdk.TTC3Proxy", "verityPlayable", String.class, Integer.TYPE, String.class, String.class, String.class);
                if (Ry != null) {
                    Ry.invoke(null, str, Integer.valueOf(i10), str2, str3, str4);
                }
            } catch (Throwable unused) {
            }
            return true;
        }
        return false;
    }
}
