package com.bytedance.sdk.openadsdk.core.AC;

import android.text.TextUtils;
import java.net.URL;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class BOt {
    private final String LbE;
    private final String Ry;
    private final URL tU;
    private final String zJ;

    private BOt(String str, String str2, String str3, String str4) {
        this.Ry = str2;
        this.tU = new URL(str);
        this.zJ = str3;
        this.LbE = str4;
    }

    public JSONObject LbE() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("apiFramework", "omid");
            jSONObject.put("javascriptResourceUrl", this.tU.toString());
            if (!TextUtils.isEmpty(this.Ry)) {
                jSONObject.put("vendorKey", this.Ry);
            }
            if (!TextUtils.isEmpty(this.zJ)) {
                jSONObject.put("verificationParameters", this.zJ);
            }
            if (!TextUtils.isEmpty(this.LbE)) {
                jSONObject.put("verificationNotExecuted", this.LbE);
            }
            return jSONObject;
        } catch (Throwable unused) {
            return null;
        }
    }

    public String Ry() {
        return this.Ry;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BOt)) {
            return false;
        }
        BOt bOt = (BOt) obj;
        if (!Ry(this.Ry, bOt.Ry) || !Ry(this.tU, bOt.tU) || !Ry(this.zJ, bOt.zJ)) {
            return false;
        }
        return Ry(this.LbE, bOt.LbE);
    }

    public int hashCode() {
        int i10;
        int i11;
        String str = this.Ry;
        int i12 = 0;
        if (str != null) {
            i10 = str.hashCode();
        } else {
            i10 = 0;
        }
        int hashCode = ((i10 * 31) + this.tU.hashCode()) * 31;
        String str2 = this.zJ;
        if (str2 != null) {
            i11 = str2.hashCode();
        } else {
            i11 = 0;
        }
        int i13 = (hashCode + i11) * 31;
        String str3 = this.LbE;
        if (str3 != null) {
            i12 = str3.hashCode();
        }
        return i13 + i12;
    }

    public String tU() {
        return this.zJ;
    }

    public URL zJ() {
        return this.tU;
    }

    private boolean Ry(Object obj, Object obj2) {
        return Objects.equals(obj, obj2);
    }

    public static BOt Ry(String str, String str2, String str3, String str4, String str5) {
        if ("omid".equalsIgnoreCase(str) && !TextUtils.isEmpty(str2)) {
            try {
                return new BOt(str2, str3, str4, str5);
            } catch (Throwable unused) {
            }
        }
        return null;
    }

    public static BOt Ry(JSONObject jSONObject) {
        try {
            String optString = jSONObject.optString("apiFramework");
            String optString2 = jSONObject.optString("javascriptResourceUrl");
            if ("omid".equalsIgnoreCase(optString) && !TextUtils.isEmpty(optString2)) {
                return new BOt(optString2, jSONObject.optString("vendorKey"), jSONObject.optString("verificationParameters"), jSONObject.optString("verificationNotExecuted"));
            }
        } catch (Throwable unused) {
        }
        return null;
    }

    public static Set<BOt> Ry(JSONArray jSONArray) {
        HashSet hashSet = new HashSet();
        if (jSONArray == null) {
            return hashSet;
        }
        for (int i10 = 0; i10 < jSONArray.length(); i10++) {
            try {
                hashSet.add(Ry(jSONArray.getJSONObject(i10)));
            } catch (Throwable unused) {
            }
        }
        return hashSet;
    }
}
