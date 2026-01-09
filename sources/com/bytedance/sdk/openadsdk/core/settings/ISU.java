package com.bytedance.sdk.openadsdk.core.settings;

import android.text.TextUtils;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class ISU {
    public static final ISU Ry = new ISU(null);
    public static String tU = "";
    public boolean KN;
    public boolean LbE;
    public boolean QlQ;
    public String zJ;

    public ISU(String str) {
        this.zJ = "https://sf19-static.i18n-pglstatp.com/obj/ad-pattern-sg/3p_monitor.9db44671.js";
        this.LbE = true;
        this.QlQ = true;
        this.KN = true;
        try {
            JSONObject optJSONObject = new JSONObject(str).optJSONObject("performance_js");
            String optString = optJSONObject.optString("url", "https://sf19-static.i18n-pglstatp.com/obj/ad-pattern-sg/3p_monitor.9db44671.js");
            if (!TextUtils.isEmpty(optString)) {
                this.zJ = optString;
            }
            JSONArray optJSONArray = optJSONObject.optJSONArray("execute_time");
            ArrayList arrayList = new ArrayList();
            for (int i10 = 0; i10 < optJSONArray.length(); i10++) {
                arrayList.add(optJSONArray.optString(i10));
            }
            this.LbE = arrayList.contains("load_finish");
            this.KN = arrayList.contains("load_fail");
            this.QlQ = arrayList.contains("load");
        } catch (Exception unused) {
        }
    }
}
