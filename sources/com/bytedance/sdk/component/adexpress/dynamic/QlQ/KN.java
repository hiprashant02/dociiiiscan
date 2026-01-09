package com.bytedance.sdk.component.adexpress.dynamic.QlQ;

import android.text.TextUtils;
import com.box.androidsdk.content.models.BoxEvent;
import com.box.androidsdk.content.models.BoxItem;
import com.bytedance.sdk.component.adexpress.dynamic.QlQ.QlQ;
import com.bytedance.sdk.component.adexpress.tU.yN;
import com.ironsource.b9;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class KN {
    private static HashMap<String, String> ISU;
    private com.bytedance.sdk.component.adexpress.dynamic.LbE.LbE KN;
    private Ry LbE;
    private zJ QlQ;
    private JSONObject Ry;
    private JSONObject tU;
    private com.bytedance.sdk.component.adexpress.dynamic.LbE.zJ zJ;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class Ry {
        float Ry;
        float tU;
        boolean zJ;

        public static Ry Ry(JSONObject jSONObject) {
            Ry ry = new Ry();
            if (jSONObject != null) {
                ry.Ry = (float) jSONObject.optDouble("width");
                ry.tU = (float) jSONObject.optDouble("height");
                ry.zJ = jSONObject.optBoolean("isLandscape");
            }
            return ry;
        }
    }

    static {
        HashMap<String, String> hashMap = new HashMap<>();
        ISU = hashMap;
        hashMap.put("subtitle", BoxItem.FIELD_DESCRIPTION);
        ISU.put(BoxEvent.FIELD_SOURCE, "source|app.app_name");
        ISU.put("screenshot", "dynamic_creative.screenshot");
    }

    public KN(JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3, JSONObject jSONObject4) {
        this.Ry = jSONObject;
        this.tU = jSONObject2;
        this.zJ = new com.bytedance.sdk.component.adexpress.dynamic.LbE.zJ(jSONObject2);
        this.LbE = Ry.Ry(jSONObject3);
        this.KN = com.bytedance.sdk.component.adexpress.dynamic.LbE.LbE.Ry(jSONObject4);
    }

    private void tU(com.bytedance.sdk.component.adexpress.dynamic.LbE.jC jCVar) {
        com.bytedance.sdk.component.adexpress.dynamic.LbE.zJ zJVar;
        Object Ry2;
        Object Ry3;
        Object Ry4;
        Object Ry5;
        if (jCVar == null || (zJVar = this.zJ) == null || (Ry2 = zJVar.Ry("image.0.url")) == null) {
            return;
        }
        String valueOf = String.valueOf(Ry2);
        if (TextUtils.isEmpty(valueOf) || (Ry3 = this.zJ.Ry(b9.h.D0)) == null) {
            return;
        }
        String valueOf2 = String.valueOf(Ry3);
        if (TextUtils.isEmpty(valueOf2) || (Ry4 = this.zJ.Ry(BoxItem.FIELD_DESCRIPTION)) == null) {
            return;
        }
        String valueOf3 = String.valueOf(Ry4);
        if (TextUtils.isEmpty(valueOf3) || (Ry5 = this.zJ.Ry(b9.h.H0)) == null) {
            return;
        }
        String valueOf4 = String.valueOf(Ry5);
        if (TextUtils.isEmpty(valueOf4)) {
            return;
        }
        Object Ry6 = this.zJ.Ry("app.app_name");
        Object Ry7 = this.zJ.Ry(BoxEvent.FIELD_SOURCE);
        if (Ry6 == null && Ry7 == null) {
            return;
        }
        if (Ry6 == null) {
            Ry6 = Ry7;
        }
        String valueOf5 = String.valueOf(Ry6);
        if (TextUtils.isEmpty(valueOf5)) {
            return;
        }
        jCVar.Ry("imageUrl", valueOf);
        jCVar.Ry(b9.h.D0, valueOf2);
        jCVar.Ry(BoxItem.FIELD_DESCRIPTION, valueOf3);
        jCVar.Ry(b9.h.H0, valueOf4);
        jCVar.Ry("app_name", valueOf5);
        jCVar.Ry(true);
    }

    public com.bytedance.sdk.component.adexpress.dynamic.LbE.jC Ry(double d10, int i10, double d11, String str, yN yNVar) {
        JSONObject jSONObject;
        this.zJ.Ry();
        try {
            jSONObject = new JSONObject(this.KN.tU);
        } catch (JSONException unused) {
            jSONObject = null;
        }
        com.bytedance.sdk.component.adexpress.dynamic.LbE.jC Ry2 = Ry(LbE.Ry(this.Ry, jSONObject), (com.bytedance.sdk.component.adexpress.dynamic.LbE.jC) null);
        Ry(Ry2);
        QlQ qlQ = new QlQ(d10, i10, d11, str, yNVar);
        QlQ.Ry ry = new QlQ.Ry();
        Ry ry2 = this.LbE;
        ry.Ry = ry2.Ry;
        ry.tU = ry2.tU;
        ry.zJ = 0.0f;
        qlQ.Ry(ry);
        qlQ.Ry(Ry2, 0.0f, 0.0f);
        qlQ.Ry();
        com.bytedance.sdk.component.adexpress.dynamic.LbE.tU tUVar = qlQ.Ry;
        if (tUVar.LbE == 65536.0f) {
            return null;
        }
        return tUVar.KN;
    }

    private void Ry(com.bytedance.sdk.component.adexpress.dynamic.LbE.jC jCVar) {
        int Ry2;
        if (jCVar == null) {
            return;
        }
        if (com.bytedance.sdk.component.adexpress.Ry.Ry.Ry.Ry().zJ() != null) {
            Ry2 = com.bytedance.sdk.component.adexpress.Ry.Ry.Ry.Ry().zJ().kj();
        } else {
            Ry2 = com.bytedance.sdk.component.adexpress.LbE.jC.Ry(com.bytedance.sdk.component.adexpress.LbE.Ry());
        }
        int tU = com.bytedance.sdk.component.adexpress.LbE.jC.tU(com.bytedance.sdk.component.adexpress.LbE.Ry(), Ry2);
        Ry ry = this.LbE;
        float min = ry.zJ ? ry.Ry : Math.min(ry.Ry, tU);
        if (this.LbE.tU == 0.0f) {
            jCVar.QlQ(min);
            jCVar.BOt().QlQ().BOt("auto");
            jCVar.KN(0.0f);
            return;
        }
        jCVar.QlQ(min);
        int tU2 = com.bytedance.sdk.component.adexpress.LbE.jC.tU(com.bytedance.sdk.component.adexpress.LbE.Ry(), com.bytedance.sdk.component.adexpress.LbE.jC.tU(com.bytedance.sdk.component.adexpress.LbE.Ry()));
        Ry ry2 = this.LbE;
        jCVar.KN(ry2.zJ ? ry2.tU : Math.min(ry2.tU, tU2));
        jCVar.BOt().QlQ().BOt("fixed");
    }

    public com.bytedance.sdk.component.adexpress.dynamic.LbE.jC Ry(JSONObject jSONObject, com.bytedance.sdk.component.adexpress.dynamic.LbE.jC jCVar) {
        int length;
        if (jSONObject == null) {
            return null;
        }
        String optString = jSONObject.optString("type");
        if (TextUtils.equals(optString, "custom-component-vessel")) {
            int optInt = jSONObject.optInt("componentId");
            if (this.KN != null) {
                zJ zJVar = new zJ();
                this.QlQ = zJVar;
                JSONObject Ry2 = zJVar.Ry(this.KN.Ry, optInt, jSONObject);
                if (Ry2 != null) {
                    jSONObject = Ry2;
                }
            }
        }
        com.bytedance.sdk.component.adexpress.dynamic.LbE.jC Ry3 = Ry(jSONObject);
        Ry3.Ry(jCVar);
        JSONArray optJSONArray = jSONObject.optJSONArray("children");
        if (optJSONArray == null) {
            Ry3.Ry((List<com.bytedance.sdk.component.adexpress.dynamic.LbE.jC>) null);
            return Ry3;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (int i10 = 0; i10 < optJSONArray.length(); i10++) {
            JSONArray optJSONArray2 = optJSONArray.optJSONArray(i10);
            if (optJSONArray2 != null) {
                ArrayList arrayList3 = new ArrayList();
                if (TextUtils.equals(optString, "tag-group")) {
                    length = Ry3.BOt().QlQ().jM();
                } else {
                    length = optJSONArray2.length();
                }
                for (int i11 = 0; i11 < length; i11++) {
                    com.bytedance.sdk.component.adexpress.dynamic.LbE.jC Ry4 = Ry(optJSONArray2.optJSONObject(i11), Ry3);
                    if (com.bytedance.sdk.component.adexpress.LbE.tU() && "skip-with-time".equals(Ry3.BOt().tU()) && !b9.h.T.equals(Ry3.pIU()) && !TextUtils.isEmpty(Ry3.pIU())) {
                        Ry4.zJ(Ry3.pIU());
                    }
                    arrayList.add(Ry4);
                    arrayList3.add(Ry4);
                }
                arrayList2.add(arrayList3);
            }
        }
        if (arrayList.size() > 0) {
            Ry3.Ry(arrayList);
        }
        if (arrayList2.size() > 0) {
            Ry3.tU(arrayList2);
        }
        return Ry3;
    }

    public com.bytedance.sdk.component.adexpress.dynamic.LbE.jC Ry(JSONObject jSONObject) {
        String Ry2;
        JSONObject jSONObject2;
        String optString = jSONObject.optString("type");
        String optString2 = jSONObject.optString("id");
        JSONObject optJSONObject = jSONObject.optJSONObject("values");
        QM.Ry(optString, optJSONObject);
        JSONObject Ry3 = QM.Ry(optString, QM.Ry(jSONObject.optJSONArray("sceneValues")), optJSONObject);
        com.bytedance.sdk.component.adexpress.dynamic.LbE.jC jCVar = new com.bytedance.sdk.component.adexpress.dynamic.LbE.jC();
        if (TextUtils.isEmpty(optString2)) {
            jCVar.tU(String.valueOf(jCVar.hashCode()));
        } else {
            jCVar.tU(optString2);
        }
        if (optJSONObject != null) {
            tU(jCVar);
            jCVar.zJ((float) optJSONObject.optDouble("x"));
            jCVar.LbE((float) optJSONObject.optDouble("y"));
            jCVar.QlQ((float) optJSONObject.optDouble("width"));
            jCVar.KN((float) optJSONObject.optDouble("height"));
            jCVar.ISU(optJSONObject.optInt("remainWidth"));
            com.bytedance.sdk.component.adexpress.dynamic.LbE.QlQ qlQ = new com.bytedance.sdk.component.adexpress.dynamic.LbE.QlQ();
            qlQ.Ry(optString);
            qlQ.tU(optJSONObject.optString("data"));
            qlQ.zJ(optJSONObject.optString("dataExtraInfo"));
            com.bytedance.sdk.component.adexpress.dynamic.LbE.KN Ry4 = com.bytedance.sdk.component.adexpress.dynamic.LbE.KN.Ry(optJSONObject);
            qlQ.Ry(Ry4);
            com.bytedance.sdk.component.adexpress.dynamic.LbE.KN Ry5 = com.bytedance.sdk.component.adexpress.dynamic.LbE.KN.Ry(Ry3);
            if (Ry5 == null) {
                qlQ.tU(Ry4);
            } else {
                qlQ.tU(Ry5);
            }
            Ry(Ry4);
            Ry(Ry5);
            if (TextUtils.equals(optString, "video-image-budget") && (jSONObject2 = this.tU) != null) {
                Ry(qlQ, jSONObject2.optInt("image_mode"));
            }
            String tU = qlQ.tU();
            com.bytedance.sdk.component.adexpress.dynamic.LbE.KN QlQ = qlQ.QlQ();
            if (ISU.containsKey(tU) && !QlQ.pNK()) {
                QlQ.ri(ISU.get(tU));
            }
            if (QlQ.pNK()) {
                Ry2 = qlQ.zJ();
            } else {
                Ry2 = Ry(qlQ.zJ());
            }
            if (com.bytedance.sdk.component.adexpress.LbE.tU()) {
                if (TextUtils.equals(tU, "star") || TextUtils.equals(tU, "text_star")) {
                    Ry2 = Ry("dynamic_creative.score_exact_i18n|");
                }
                if (TextUtils.equals(tU, "score-count") || TextUtils.equals(tU, "score-count-type-1") || TextUtils.equals(tU, "score-count-type-2")) {
                    Ry2 = Ry("dynamic_creative.comment_num_i18n|");
                }
                if ("root".equals(tU) && Ry4.AH()) {
                    Ry2 = Ry("image.0.url");
                }
            }
            if (!TextUtils.isEmpty(Ry()) && (TextUtils.equals("logo-union", optString) || TextUtils.equals("logo", optString))) {
                qlQ.tU(Ry2 + "adx:" + Ry());
            } else {
                qlQ.tU(Ry2);
            }
            jCVar.Ry(qlQ);
        }
        return jCVar;
    }

    private void Ry(com.bytedance.sdk.component.adexpress.dynamic.LbE.QlQ qlQ, int i10) {
        int lastIndexOf;
        if (i10 != 5 && i10 != 15 && i10 != 50 && i10 != 154) {
            qlQ.Ry("image");
            String Ry2 = QM.Ry("image");
            com.bytedance.sdk.component.adexpress.dynamic.LbE.KN QlQ = qlQ.QlQ();
            QlQ.ri(Ry2);
            qlQ.ISU().ri(Ry2);
            String Ry3 = QM.Ry("image", "clickArea");
            if (!TextUtils.isEmpty(Ry3)) {
                QlQ.kj(Ry3);
                qlQ.ISU().kj(Ry3);
            }
            JSONObject DL = QlQ.DL();
            if (DL != null) {
                QlQ.pIU(DL.optString("imageLottieTosPath"));
                QlQ.AC(DL.optBoolean("animationsLoop"));
                QlQ.utO(DL.optInt("lottieAppNameMaxLength"));
                QlQ.bi(DL.optInt("lottieAdDescMaxLength"));
                QlQ.VgX(DL.optInt("lottieAdTitleMaxLength"));
            }
            qlQ.tU(Ry2);
            if (Ry2 != null && (lastIndexOf = Ry2.lastIndexOf(".")) > 0) {
                String substring = Ry2.substring(0, lastIndexOf);
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("width", Ry(substring + ".width"));
                    jSONObject.put("height", Ry(substring + ".height"));
                } catch (JSONException unused) {
                }
                qlQ.zJ(jSONObject.toString());
            }
            QlQ.nd();
            return;
        }
        qlQ.Ry("video");
        String Ry4 = QM.Ry("video");
        qlQ.QlQ().ri(Ry4);
        String Ry5 = QM.Ry("video", "clickArea");
        if (!TextUtils.isEmpty(Ry5)) {
            qlQ.QlQ().kj(Ry5);
            qlQ.ISU().kj(Ry5);
        }
        qlQ.ISU().ri(Ry4);
        qlQ.tU(Ry4);
        qlQ.QlQ().XJ();
    }

    private String Ry(String str) {
        String[] split;
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        for (String str2 : str.split("\\|")) {
            if (this.zJ.tU(str2)) {
                String valueOf = String.valueOf(this.zJ.Ry(str2));
                if (!TextUtils.isEmpty(valueOf)) {
                    return valueOf;
                }
            }
        }
        return "";
    }

    private String Ry() {
        com.bytedance.sdk.component.adexpress.dynamic.LbE.zJ zJVar = this.zJ;
        return zJVar == null ? "" : String.valueOf(zJVar.Ry("adx_name"));
    }

    private void Ry(com.bytedance.sdk.component.adexpress.dynamic.LbE.KN kn2) {
        if (kn2 == null) {
            return;
        }
        String iy = kn2.iy();
        if (com.bytedance.sdk.component.adexpress.LbE.tU()) {
            String zJ = com.bytedance.sdk.component.adexpress.LbE.jC.zJ(com.bytedance.sdk.component.adexpress.LbE.Ry());
            if ("zh".equals(zJ)) {
                zJ = "cn";
            }
            if (!TextUtils.isEmpty(zJ) && kn2.KN() != null) {
                String optString = kn2.KN().optString(zJ);
                if (!TextUtils.isEmpty(optString)) {
                    iy = optString;
                }
            }
        }
        if (TextUtils.isEmpty(iy)) {
            return;
        }
        int indexOf = iy.indexOf("{{");
        int indexOf2 = iy.indexOf("}}");
        if (indexOf >= 0 && indexOf2 >= 0 && indexOf2 >= indexOf) {
            String Ry2 = Ry(iy.substring(indexOf + 2, indexOf2));
            StringBuilder sb2 = new StringBuilder(iy.substring(0, indexOf));
            if (!TextUtils.isEmpty(Ry2)) {
                sb2.append(Ry2);
            }
            sb2.append(iy.substring(indexOf2 + 2));
            kn2.AC(sb2.toString());
            return;
        }
        kn2.AC(iy);
    }
}
