package com.bytedance.sdk.openadsdk.LbE;

import android.text.TextUtils;
import com.box.androidsdk.content.models.BoxEvent;
import com.bytedance.sdk.openadsdk.core.model.pIU;
import com.bytedance.sdk.openadsdk.core.model.vv;
import com.bytedance.sdk.openadsdk.utils.qi;
import com.microsoft.identity.common.java.AuthenticationConstants;
import com.microsoft.identity.common.java.cache.CacheKeyValueDelegate;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class Ry implements com.bytedance.sdk.component.KN.Ry.LbE.Ry.tU {
    private static final Set<String> BOt = new HashSet(Arrays.asList("insight_log"));
    private static final Map<String, String> jOT = new HashMap<String, String>() { // from class: com.bytedance.sdk.openadsdk.LbE.Ry.1
        {
            put("id", "extra_id");
            put(BoxEvent.FIELD_SOURCE, "extra_source");
            put("url", "extra_url");
            put("toolType", "extra_tool_type");
            put("storeOpenType", "store_open_type");
            put("errorCode", AuthenticationConstants.OAuth2.ERROR_CODE);
            put("md5", "extra_md5");
            put("areaType", "area_type");
            put("rectInfo", "rect_info");
        }
    };
    private final AtomicBoolean AC;
    private String ACI;
    private String FtF;
    private int ISU;
    private final String KN;
    private long LbE;
    private int QM;
    private long QlQ;
    public final String Ry;
    private String eJ;
    private String fzd;
    private int jC;

    /* renamed from: kj  reason: collision with root package name */
    private String f10751kj;

    /* renamed from: kp  reason: collision with root package name */
    private String f10752kp;
    private int pIU;
    private String pjf;
    private String qv;

    /* renamed from: ri  reason: collision with root package name */
    private com.bytedance.sdk.openadsdk.LbE.tU.Ry f10753ri;
    protected final JSONObject tU;
    private String vv;
    private JSONObject yN;
    private boolean zJ;

    /* renamed from: com.bytedance.sdk.openadsdk.LbE.Ry$Ry  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static final class C0218Ry {
        private final int AC;
        private int ACI;
        private JSONObject BOt;
        private int FtF;
        private String ISU;
        private String KN;
        private String LbE;
        private String QM;
        private String QlQ;
        public int Ry;
        private com.bytedance.sdk.openadsdk.LbE.tU.tU fzd;
        private String jC;
        private String jOT;

        /* renamed from: kj  reason: collision with root package name */
        private com.bytedance.sdk.openadsdk.LbE.tU.Ry f10754kj;
        private final long pjf;

        /* renamed from: ri  reason: collision with root package name */
        private String f10755ri;
        private String tU;
        private boolean vv;
        private String yN;
        private String zJ;

        public C0218Ry(long j10, vv vvVar) {
            this.FtF = -1;
            this.ACI = -1;
            this.Ry = -1;
            if (vvVar != null) {
                this.vv = pIU.tU(vvVar);
                this.FtF = vvVar.vv();
                this.ACI = vvVar.ACI();
                this.Ry = vvVar.wJ();
            }
            this.pjf = j10;
            this.AC = com.bytedance.sdk.component.utils.kj.zJ(com.bytedance.sdk.openadsdk.core.FtF.Ry());
        }

        public C0218Ry ISU(String str) {
            this.ISU = str;
            return this;
        }

        public C0218Ry KN(String str) {
            this.QM = str;
            return this;
        }

        public C0218Ry LbE(String str) {
            this.QlQ = str;
            return this;
        }

        public C0218Ry QlQ(String str) {
            this.jC = str;
            return this;
        }

        public C0218Ry jC(String str) {
            this.f10755ri = str;
            return this;
        }

        public C0218Ry tU(String str) {
            this.zJ = str;
            return this;
        }

        public C0218Ry zJ(String str) {
            this.LbE = str;
            return this;
        }

        public C0218Ry Ry(String str) {
            this.yN = str;
            return this;
        }

        public C0218Ry Ry(JSONObject jSONObject) {
            if (jSONObject == null) {
                return this;
            }
            this.BOt = jSONObject;
            return this;
        }

        public void Ry(com.bytedance.sdk.openadsdk.LbE.tU.Ry ry) {
            com.bytedance.sdk.openadsdk.KN.tU.Ry().Ry(this.LbE, this.f10755ri, this.ISU, this.zJ);
            this.f10754kj = ry;
            final Ry ry2 = new Ry(this);
            try {
                com.bytedance.sdk.openadsdk.LbE.tU.tU tUVar = this.fzd;
                if (tUVar != null) {
                    tUVar.Ry(ry2.tU, this.pjf);
                } else {
                    new com.bytedance.sdk.openadsdk.LbE.tU.zJ().Ry(ry2.tU, this.pjf);
                }
            } catch (Throwable unused) {
            }
            if (com.bytedance.sdk.openadsdk.multipro.tU.zJ()) {
                qi.zJ(new com.bytedance.sdk.component.jC.jC("dispatchEvent") { // from class: com.bytedance.sdk.openadsdk.LbE.Ry.Ry.1
                    @Override // java.lang.Runnable
                    public void run() {
                        com.bytedance.sdk.openadsdk.LbE.Ry.LbE.Ry(ry2);
                    }
                });
            } else {
                com.bytedance.sdk.openadsdk.LbE.Ry.LbE.Ry(ry2);
            }
        }
    }

    public Ry(String str, JSONObject jSONObject) {
        this.KN = "adiff";
        this.AC = new AtomicBoolean(false);
        this.yN = new JSONObject();
        this.Ry = str;
        this.tU = jSONObject;
    }

    private void ISU() {
        this.tU.putOpt("app_log_url", this.qv);
        this.tU.putOpt("tag", this.fzd);
        this.tU.putOpt("label", this.f10751kj);
        this.tU.putOpt("category", this.pjf);
        if (!TextUtils.isEmpty(this.FtF)) {
            try {
                this.tU.putOpt("value", Long.valueOf(Long.parseLong(this.FtF)));
            } catch (NumberFormatException unused) {
                this.tU.putOpt("value", 0L);
            }
        }
        if (!TextUtils.isEmpty(this.vv)) {
            try {
                this.tU.putOpt("ext_value", Long.valueOf(Long.parseLong(this.vv)));
            } catch (Exception unused2) {
            }
        }
        if (!TextUtils.isEmpty(this.f10752kp)) {
            this.tU.putOpt("log_extra", this.f10752kp);
        }
        if (!TextUtils.isEmpty(this.eJ)) {
            try {
                this.tU.putOpt("ua_policy", Integer.valueOf(Integer.parseInt(this.eJ)));
            } catch (NumberFormatException unused3) {
            }
        }
        Ry(this.tU, this.f10751kj);
        try {
            this.tU.putOpt("nt", Integer.valueOf(this.pIU));
        } catch (Exception unused4) {
        }
        Iterator<String> keys = this.yN.keys();
        while (keys.hasNext()) {
            String next = keys.next();
            this.tU.putOpt(next, this.yN.opt(next));
        }
    }

    private void KN() {
        JSONObject jSONObject = this.yN;
        if (jSONObject == null) {
            if (!Ry(this.FtF, this.pjf, this.f10752kp)) {
                return;
            }
        } else {
            String optString = jSONObject.optString("value");
            String optString2 = this.yN.optString("category");
            String optString3 = this.yN.optString("log_extra");
            if (Ry(this.FtF, this.pjf, this.f10752kp)) {
                if (!TextUtils.isEmpty(optString) && TextUtils.equals(optString, "0")) {
                    return;
                }
                if (!TextUtils.isEmpty(optString2) && !tU(optString2)) {
                    return;
                }
            } else if ((!TextUtils.isEmpty(optString) && !TextUtils.equals(optString, "0")) || (!TextUtils.isEmpty(this.FtF) && !TextUtils.equals(this.FtF, "0"))) {
                if ((!TextUtils.isEmpty(this.pjf) && tU(this.pjf)) || (!TextUtils.isEmpty(optString2) && tU(optString2))) {
                    if (TextUtils.isEmpty(this.f10752kp) && TextUtils.isEmpty(optString3)) {
                        return;
                    }
                } else {
                    return;
                }
            } else {
                return;
            }
        }
        this.LbE = com.bytedance.sdk.openadsdk.LbE.Ry.LbE.Ry.incrementAndGet();
    }

    private boolean Ry(String str, String str2, String str3) {
        if (TextUtils.isEmpty(str) || TextUtils.equals(str, "0") || TextUtils.isEmpty(str3)) {
            return false;
        }
        str2.hashCode();
        char c10 = 65535;
        switch (str2.hashCode()) {
            case 111399750:
                if (str2.equals("umeng")) {
                    c10 = 0;
                    break;
                }
                break;
            case 278118976:
                if (str2.equals("event_v1")) {
                    c10 = 1;
                    break;
                }
                break;
            case 278118978:
                if (str2.equals("event_v3")) {
                    c10 = 2;
                    break;
                }
                break;
            case 1844205361:
                if (str2.equals("app_union")) {
                    c10 = 3;
                    break;
                }
                break;
        }
        switch (c10) {
            case 0:
            case 1:
            case 2:
            case 3:
                return true;
            default:
                return false;
        }
    }

    private boolean tU(String str) {
        str.hashCode();
        char c10 = 65535;
        switch (str.hashCode()) {
            case 111399750:
                if (str.equals("umeng")) {
                    c10 = 0;
                    break;
                }
                break;
            case 278118976:
                if (str.equals("event_v1")) {
                    c10 = 1;
                    break;
                }
                break;
            case 278118978:
                if (str.equals("event_v3")) {
                    c10 = 2;
                    break;
                }
                break;
            case 1844205361:
                if (str.equals("app_union")) {
                    c10 = 3;
                    break;
                }
                break;
        }
        switch (c10) {
            case 0:
            case 1:
            case 2:
            case 3:
                return true;
            default:
                return false;
        }
    }

    public String LbE() {
        return this.Ry;
    }

    public boolean QlQ() {
        Set<String> yN;
        if (this.tU == null || (yN = com.bytedance.sdk.openadsdk.core.FtF.LbE().yN()) == null) {
            return false;
        }
        String optString = this.tU.optString("label");
        if (TextUtils.isEmpty(optString)) {
            if (TextUtils.isEmpty(this.f10751kj)) {
                return false;
            }
            return yN.contains(this.f10751kj);
        }
        return yN.contains(optString);
    }

    public JSONObject zJ() {
        if (this.AC.get()) {
            return this.tU;
        }
        try {
            ISU();
        } catch (Throwable unused) {
        }
        if (this.tU.has("ad_extra_data")) {
            Object opt = this.tU.opt("ad_extra_data");
            if (opt != null) {
                try {
                    if (opt instanceof JSONObject) {
                        com.bytedance.sdk.component.utils.AC.Ry("AdEvent", "ad_extra_data is JSONObject");
                        this.tU.put("ad_extra_data", Ry((JSONObject) opt).toString());
                    } else if (opt instanceof String) {
                        this.tU.put("ad_extra_data", Ry(new JSONObject((String) opt)).toString());
                    }
                } catch (JSONException e10) {
                    com.bytedance.sdk.component.utils.AC.Ry("AdEvent", "json error", e10.getMessage());
                }
            }
            this.AC.set(true);
            return this.tU;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("adiff", this.Ry);
            if (this.zJ) {
                jSONObject.put("interaction_method", this.ISU);
                jSONObject.put("real_interaction_method", this.jC);
                jSONObject.put("image_mode", this.QM);
            }
            this.tU.put("ad_extra_data", jSONObject.toString());
        } catch (JSONException e11) {
            com.bytedance.sdk.component.utils.AC.Ry("AdEvent", "json error", e11.getMessage());
        }
        this.AC.set(true);
        return this.tU;
        return this.tU;
    }

    private void tU(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        for (String str : jOT.keySet()) {
            try {
                if (jSONObject.has(str)) {
                    Object opt = jSONObject.opt(str);
                    jSONObject.remove(str);
                    jSONObject.put(jOT.get(str), opt);
                }
            } catch (Throwable unused) {
            }
        }
    }

    private JSONObject Ry(JSONObject jSONObject) {
        try {
            if (!jSONObject.has("adiff")) {
                jSONObject.put("adiff", this.Ry);
            }
            if (this.zJ) {
                if (!jSONObject.has("interaction_method")) {
                    jSONObject.put("interaction_method", this.ISU);
                }
                if (!jSONObject.has("real_interaction_method")) {
                    jSONObject.put("real_interaction_method", this.jC);
                }
                if (!jSONObject.has("image_mode")) {
                    jSONObject.put("image_mode", this.QM);
                }
            }
            if (com.bytedance.sdk.openadsdk.ri.Ry.Ry("replace_log_extra_key", false)) {
                tU(jSONObject);
            }
            jSONObject.put("pangle_client_unique_id", "pangle-" + this.Ry + CacheKeyValueDelegate.CACHE_VALUE_SEPARATOR + System.currentTimeMillis());
            return jSONObject;
        } catch (Throwable th2) {
            com.bytedance.sdk.component.utils.AC.Ry("AdEvent", th2.getMessage() == null ? "error " : th2.getMessage());
            return jSONObject;
        }
    }

    Ry(C0218Ry c0218Ry) {
        this.KN = "adiff";
        this.AC = new AtomicBoolean(false);
        this.yN = new JSONObject();
        if (!TextUtils.isEmpty(c0218Ry.tU)) {
            this.Ry = c0218Ry.tU;
        } else {
            this.Ry = com.bytedance.sdk.openadsdk.utils.pIU.Ry();
        }
        this.f10753ri = c0218Ry.f10754kj;
        this.f10752kp = c0218Ry.KN;
        this.fzd = c0218Ry.zJ;
        this.f10751kj = c0218Ry.LbE;
        if (!TextUtils.isEmpty(c0218Ry.QlQ)) {
            this.pjf = c0218Ry.QlQ;
        } else {
            this.pjf = "app_union";
        }
        this.eJ = c0218Ry.jOT;
        this.FtF = c0218Ry.jC;
        this.vv = c0218Ry.QM;
        this.ACI = c0218Ry.ISU;
        this.pIU = c0218Ry.AC;
        this.qv = c0218Ry.yN;
        this.yN = c0218Ry.BOt = c0218Ry.BOt != null ? c0218Ry.BOt : new JSONObject();
        JSONObject jSONObject = new JSONObject();
        this.tU = jSONObject;
        if (!TextUtils.isEmpty(c0218Ry.yN)) {
            try {
                jSONObject.put("app_log_url", c0218Ry.yN);
            } catch (JSONException e10) {
                com.bytedance.sdk.component.utils.AC.Ry("AdEvent", e10.getMessage());
            }
        }
        this.ISU = c0218Ry.FtF;
        this.jC = c0218Ry.ACI;
        this.QM = c0218Ry.Ry;
        this.zJ = c0218Ry.vv;
        this.QlQ = System.currentTimeMillis();
        KN();
    }

    @Override // com.bytedance.sdk.component.KN.Ry.LbE.Ry.tU
    public long tU() {
        return this.LbE;
    }

    public JSONObject Ry(boolean z10) {
        JSONObject zJ = zJ();
        try {
            if (z10) {
                JSONObject jSONObject = new JSONObject(zJ.toString());
                JSONObject optJSONObject = jSONObject.optJSONObject("params");
                if (optJSONObject != null) {
                    optJSONObject.remove("app_log_url");
                }
                return jSONObject;
            }
            JSONObject jSONObject2 = new JSONObject(zJ.toString());
            jSONObject2.remove("app_log_url");
            return jSONObject2;
        } catch (JSONException e10) {
            com.bytedance.sdk.component.utils.AC.Ry("AdEvent", e10.getMessage());
            return zJ;
        }
    }

    @Override // com.bytedance.sdk.component.KN.Ry.LbE.Ry.tU
    public JSONObject Ry(String str) {
        return zJ();
    }

    @Override // com.bytedance.sdk.component.KN.Ry.LbE.Ry.tU
    public long Ry() {
        return this.QlQ;
    }

    private static void Ry(JSONObject jSONObject, String str) {
        try {
            Set<String> set = BOt;
            if (!set.contains(str) && !set.contains(jSONObject.get("label"))) {
                jSONObject.putOpt("is_ad_event", "1");
            }
        } catch (Throwable th2) {
            com.bytedance.sdk.component.utils.AC.Ry("AdEvent", th2);
        }
    }
}
