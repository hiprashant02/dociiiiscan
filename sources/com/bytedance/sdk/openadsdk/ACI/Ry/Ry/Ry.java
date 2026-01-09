package com.bytedance.sdk.openadsdk.ACI.Ry.Ry;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.LbE.AC;
import com.bytedance.sdk.openadsdk.core.model.vv;
import com.bytedance.sdk.openadsdk.utils.xD;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class Ry extends LbE {
    public Ry(Context context, vv vvVar, String str) {
        super(context, vvVar, str);
    }

    @Override // com.bytedance.sdk.openadsdk.ACI.Ry.Ry.LbE, com.bytedance.sdk.openadsdk.ACI.Ry.Ry.KN
    public boolean Ry() {
        HashMap hashMap;
        if (this.Ry == null) {
            return false;
        }
        vv vvVar = this.tU;
        if (vvVar == null || vvVar.zX() != 0) {
            hashMap = null;
        } else {
            hashMap = new HashMap();
            hashMap.put("dpl_probability_jump", Boolean.valueOf(this.KN >= 11));
        }
        return Ry(this.tU, this.Ry.zJ(), zJ(), this.zJ, hashMap);
    }

    @Override // com.bytedance.sdk.openadsdk.ACI.Ry.Ry.LbE
    public boolean tU() {
        boolean z10;
        com.bytedance.sdk.openadsdk.core.LbE.Ry(this.tU, this.zJ, 1, null);
        if (this.tU.akK() != null) {
            HashMap hashMap = new HashMap();
            vv vvVar = this.tU;
            if (vvVar != null && vvVar.zX() == 0) {
                if (this.KN >= 11) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                hashMap.put("dpl_probability_jump", Boolean.valueOf(z10));
            }
            if (Ry(this.tU.akK().Ry(), zJ(), this.zJ, this.tU, hashMap)) {
                return true;
            }
            if (!this.LbE || this.QlQ.get()) {
                this.LbE = true;
                Ry(this.tU, hashMap);
                com.bytedance.sdk.openadsdk.LbE.zJ.Ry(this.tU, this.zJ, "open_fallback_url", hashMap);
            }
        } else {
            com.bytedance.sdk.openadsdk.core.LbE.Ry(this.tU, this.zJ, -1, null);
        }
        return false;
    }

    public static boolean Ry(vv vvVar, String str, Context context, String str2, Map<String, Object> map) {
        Intent Ry;
        if (vvVar != null && vvVar.bB() == 0) {
            return false;
        }
        try {
            if (TextUtils.isEmpty(str) || (Ry = xD.Ry(context, str)) == null) {
                return false;
            }
            Ry.putExtra("START_ONLY_FOR_ANDROID", true);
            if (!(context instanceof Activity)) {
                Ry.addFlags(268435456);
            }
            context.startActivity(Ry);
            if (map == null) {
                map = new HashMap<>();
            }
            Ry(vvVar, map);
            com.bytedance.sdk.openadsdk.LbE.zJ.Ry(vvVar, str2, "click_open", map);
            return true;
        } catch (Throwable unused) {
        }
        return false;
    }

    private static void Ry(vv vvVar, Map<String, Object> map) {
        if (map == null) {
            return;
        }
        if (vvVar != null && vvVar.zX() == 0) {
            map.put("auto_click", Boolean.valueOf(!vvVar.QlQ()));
        }
        map.put("can_query_install", 0);
    }

    public static boolean Ry(String str, Context context, String str2, vv vvVar, Map<String, Object> map) {
        Intent intent = null;
        try {
        } catch (Throwable th2) {
            th = th2;
        }
        if (!TextUtils.isEmpty(str)) {
            Uri parse = Uri.parse(str);
            Intent intent2 = new Intent("android.intent.action.VIEW");
            try {
                intent2.setData(parse);
                if (!(context instanceof Activity)) {
                    intent2.addFlags(268435456);
                }
                if (map == null) {
                    map = new HashMap<>();
                }
                Ry(vvVar, map);
                map.put("url", str);
                com.bytedance.sdk.openadsdk.LbE.zJ.Ry(vvVar, str2, "open_url_app", map);
                context.startActivity(intent2);
                AC.Ry().Ry(map).Ry(vvVar, str2);
                com.bytedance.sdk.openadsdk.LbE.zJ.Ry("dp_start_act_success", vvVar, str2, map);
                return true;
            } catch (Throwable th3) {
                th = th3;
                intent = intent2;
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("exception", th.getMessage());
                    if (intent != null) {
                        jSONObject.put("intent", intent.toString());
                    }
                    jSONObject.put("can_query_install", 0);
                } catch (Exception unused) {
                }
                com.bytedance.sdk.openadsdk.core.LbE.Ry(vvVar, str2, -4, jSONObject);
                return false;
            }
        }
        com.bytedance.sdk.openadsdk.core.LbE.Ry(vvVar, str2, -2, null);
        return false;
    }
}
