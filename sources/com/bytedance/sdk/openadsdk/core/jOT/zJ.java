package com.bytedance.sdk.openadsdk.core.jOT;

import android.text.TextUtils;
import com.box.androidsdk.content.models.BoxItem;
import com.box.androidsdk.content.models.BoxUser;
import com.bytedance.sdk.openadsdk.core.AC;
import com.bytedance.sdk.openadsdk.core.QM;
import com.bytedance.sdk.openadsdk.core.model.vv;
import com.ironsource.ge;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class zJ {
    private static String Ry = "";

    public static boolean Ry(int i10) {
        return i10 == 10 || i10 == 9;
    }

    public static boolean tU(vv vvVar) {
        if (vvVar == null || vvVar.VgX() != 10) {
            return false;
        }
        return true;
    }

    private static JSONArray zJ(vv vvVar) {
        try {
            vv.Ry cm2 = vvVar.cm();
            if (cm2 != null) {
                JSONObject jSONObject = new JSONObject(cm2.jOT());
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.putOpt("original_price", Double.valueOf(jSONObject.optDouble("original_price", 0.0d)));
                jSONObject2.putOpt("price_unit", jSONObject.optString("price_unit"));
                jSONObject2.putOpt("discount", Double.valueOf(jSONObject.optDouble("discount", 0.0d)));
                jSONObject2.putOpt("product_name", jSONObject.optString("dpa_product_name"));
                jSONObject2.putOpt(BoxItem.FIELD_DESCRIPTION, jSONObject.optString("dpa_description"));
                JSONArray optJSONArray = jSONObject.optJSONArray("dpa_images");
                if (optJSONArray != null && optJSONArray.length() > 0) {
                    jSONObject2.putOpt("image", optJSONArray.get(0));
                }
                jSONObject2.putOpt("brand_name", jSONObject.optString("dpa_brand_name"));
                jSONObject2.putOpt("sale_price_i18n", Integer.valueOf(jSONObject.optInt("sale_price_i18n")));
                jSONObject2.putOpt("real_price", Double.valueOf(jSONObject.optDouble("real_price", 0.0d)));
                jSONObject2.put("button_text", vvVar.sI());
                JSONArray jSONArray = new JSONArray();
                JSONArray optJSONArray2 = jSONObject.optJSONArray("dpa_related_products");
                if (optJSONArray2 != null) {
                    jSONArray.put(jSONObject2);
                    for (int i10 = 0; i10 < optJSONArray2.length(); i10++) {
                        try {
                            JSONObject jSONObject3 = optJSONArray2.getJSONObject(i10);
                            jSONObject3.put("button_text", vvVar.sI());
                            jSONArray.put(jSONObject3);
                        } catch (Throwable unused) {
                        }
                    }
                }
                return jSONArray;
            }
            return null;
        } catch (Throwable unused2) {
            return null;
        }
    }

    public static JSONObject Ry(vv vvVar, String str) {
        JSONObject Qd = vvVar.Qd();
        try {
            Qd.put("show_dislike", vvVar.GzA());
            Qd.put(BoxUser.FIELD_LANGUAGE, AC.tU());
            if ("open_ad".equals(str)) {
                JSONObject jSONObject = new JSONObject();
                String KN = QM.tU().KN();
                int ISU = QM.tU().ISU();
                jSONObject.put("app_name", KN);
                jSONObject.put("app_icon_id", "@".concat(String.valueOf(ISU)));
                Qd.put("open_app_info", jSONObject);
            }
            Qd.put(ge.E, "Android");
            JSONArray zJ = zJ(vvVar);
            if (zJ != null) {
                Qd.put("dpa_data", zJ);
            }
        } catch (Throwable th2) {
            com.bytedance.sdk.component.utils.AC.Ry("UgenUtils", "parseUGenDataInfo exception", th2.getMessage());
        }
        return Qd;
    }

    public static boolean Ry(vv vvVar) {
        return vvVar != null && vvVar.VgX() == 7;
    }

    public static String Ry() {
        return Ry;
    }

    public static JSONObject Ry(vv vvVar, com.bytedance.sdk.openadsdk.core.jOT.QlQ.zJ zJVar) {
        JSONObject jSONObject;
        zJVar.Ry("ad");
        String str = "";
        Ry = "";
        JSONObject jSONObject2 = null;
        try {
            vv.Ry cm2 = vvVar.cm();
            if (cm2 != null) {
                str = cm2.FtF();
                if (TextUtils.isEmpty(str) && !TextUtils.isEmpty(cm2.pjf()) && !TextUtils.isEmpty(cm2.KN())) {
                    str = com.bytedance.sdk.openadsdk.core.jOT.Ry.tU.Ry().Ry("ad", cm2.KN(), cm2.pjf());
                }
            }
            if (!TextUtils.isEmpty(str)) {
                try {
                    jSONObject = new JSONObject(str);
                    try {
                        try {
                            Ry = "getTemplate success";
                            zJVar.tU("local");
                            return jSONObject;
                        } catch (JSONException unused) {
                            String concat = "parse json exception data is ".concat(String.valueOf(str));
                            Ry = concat;
                            zJVar.Ry(2, concat, "local");
                            return null;
                        }
                    } catch (Throwable th2) {
                        jSONObject2 = jSONObject;
                        th = th2;
                        String str2 = "get template error " + th.getMessage();
                        Ry = str2;
                        zJVar.Ry(2, str2, "local");
                        return jSONObject2;
                    }
                } catch (JSONException unused2) {
                    jSONObject = null;
                }
            } else {
                String str3 = "local data is null id is " + cm2.KN() + " md5 is " + cm2.pjf();
                Ry = str3;
                zJVar.Ry(3, str3, "net");
                return null;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }
}
