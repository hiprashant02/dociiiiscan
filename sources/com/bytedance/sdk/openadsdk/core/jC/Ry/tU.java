package com.bytedance.sdk.openadsdk.core.jC.Ry;

import android.text.TextUtils;
import c4.b;
import com.box.androidsdk.content.models.BoxEvent;
import com.box.androidsdk.content.models.BoxItem;
import com.box.androidsdk.content.models.BoxUser;
import com.bytedance.sdk.openadsdk.core.AC;
import com.bytedance.sdk.openadsdk.core.FtF;
import com.bytedance.sdk.openadsdk.core.QM;
import com.bytedance.sdk.openadsdk.core.iy;
import com.bytedance.sdk.openadsdk.core.jOT.QlQ.zJ;
import com.bytedance.sdk.openadsdk.core.model.Ry;
import com.bytedance.sdk.openadsdk.core.model.kj;
import com.bytedance.sdk.openadsdk.core.model.pjf;
import com.bytedance.sdk.openadsdk.core.model.ri;
import com.bytedance.sdk.openadsdk.core.model.utO;
import com.bytedance.sdk.openadsdk.core.model.vv;
import com.google.firebase.crashlytics.internal.metadata.UserMetadata;
import com.ironsource.b9;
import com.ironsource.ge;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class tU {
    public static String Ry = "https://pag_open_icon_id/appicon.png";
    private static String tU = "";

    public static String Ry() {
        return tU;
    }

    public static boolean tU() {
        return true;
    }

    public static JSONObject Ry(float f10, float f11, boolean z10, vv vvVar) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(ge.G, "android");
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("width", f10);
            jSONObject2.put("height", f11);
            if (z10) {
                jSONObject2.put("isLandscape", true);
            }
            jSONObject.put("AdSize", jSONObject2);
            if ((vvVar instanceof ri) && ((ri) vvVar).rN()) {
                JSONObject jSONObject3 = new JSONObject();
                jSONObject.put("choose_ui_data", jSONObject3);
                Ry.C0244Ry ao2 = ((ri) vvVar).ao();
                JSONObject tU2 = ao2.tU();
                if (TextUtils.isEmpty(ao2.QM())) {
                    tU2.put("data", tU(ao2));
                }
                jSONObject3.put("tpl_info", tU2);
                JSONArray jSONArray = new JSONArray();
                jSONObject.put("creatives", jSONArray);
                for (vv vvVar2 : ((ri) vvVar).Jd()) {
                    JSONObject Ry2 = Ry(false, vvVar2);
                    if (Ry2 != null) {
                        Ry2.put("template_Plugin", tU(vvVar2.cm()));
                        Ry2.put("diff_template_Plugin", Ry(vvVar2.cm()));
                        jSONArray.put(Ry2);
                    }
                }
                return jSONObject;
            }
            jSONObject.put("creative", Ry(false, vvVar));
            jSONObject.put("template_Plugin", tU(vvVar.cm()));
            jSONObject.put("diff_template_Plugin", Ry(vvVar.cm()));
            return jSONObject;
        } catch (Exception unused) {
            return null;
        }
    }

    private static JSONObject tU(vv vvVar) {
        JSONObject jSONObject = new JSONObject();
        try {
            iy.Ry(jSONObject, vvVar);
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    private static String tU(vv.Ry ry) {
        com.bytedance.sdk.component.adexpress.Ry.zJ.tU zJ;
        if (ry != null) {
            String QM = ry.QM();
            return (!TextUtils.isEmpty(QM) || (zJ = com.bytedance.sdk.component.adexpress.Ry.tU.tU.zJ(ry.KN())) == null) ? QM : zJ.QlQ();
        }
        return "";
    }

    public static JSONObject Ry(float f10, float f11, boolean z10, vv vvVar, String str, zJ zJVar) {
        tU = "";
        JSONObject jSONObject = null;
        if (vvVar == null) {
            return null;
        }
        try {
            jSONObject = vvVar.Qd();
            Ry(jSONObject, vvVar, str);
            JSONObject tU2 = iy.tU(vvVar);
            tU2.put(BoxUser.FIELD_LANGUAGE, AC.tU());
            jSONObject.put("xSetting", tU2);
            jSONObject.put("xAdInfo", Ry(str, tU(vvVar), vvVar));
            JSONObject jSONObject2 = new JSONObject();
            iy.tU(jSONObject2);
            jSONObject2.put(ge.G, "android");
            jSONObject.put("xAppInfo", jSONObject2);
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("width", f10);
            jSONObject3.put("height", f11);
            if (z10) {
                jSONObject3.put("isLandscape", true);
            }
            jSONObject.put("xSize", jSONObject3);
            zJVar.Ry("adv3");
            utO cD = vvVar.cD();
            if (cD != null) {
                String LbE = cD.LbE();
                if (!TextUtils.isEmpty(LbE)) {
                    jSONObject.put("xTemplate", new JSONObject(LbE));
                    tU = "getTemplate success by local data";
                    zJVar.tU("local");
                } else {
                    String Ry2 = com.bytedance.sdk.openadsdk.core.jOT.Ry.tU.Ry().Ry("adv3", cD.Ry(), cD.tU());
                    if (!TextUtils.isEmpty(Ry2)) {
                        jSONObject.put("xTemplate", new JSONObject(Ry2));
                        tU = "getTemplate success by db data";
                        zJVar.tU("local");
                    } else {
                        String str2 = "local db data is null id is " + cD.Ry() + " md5 is " + cD.tU();
                        tU = str2;
                        zJVar.Ry(3, str2, "net");
                    }
                }
            }
        } catch (Exception e10) {
            String str3 = "load template exception " + e10.getMessage();
            tU = str3;
            zJVar.Ry(3, str3, "net");
        }
        return jSONObject;
    }

    private static void Ry(JSONObject jSONObject, vv vvVar, String str) {
        b Jl;
        if (vvVar == null || jSONObject == null) {
            return;
        }
        try {
            if (jSONObject.has("h265_video")) {
                jSONObject.remove("h265_video");
            }
            if (!jSONObject.has("video") || (Jl = vvVar.Jl()) == null) {
                return;
            }
            JSONObject b10 = Jl.b();
            if (b10 != null) {
                if ("open_ad".equals(str)) {
                    b10.put("video_duration", FtF.LbE().pIU(String.valueOf(vvVar.UMT())));
                } else {
                    b10.put("video_duration", Jl.h() * Jl.D());
                }
            }
            jSONObject.put("video", b10);
        } catch (Exception e10) {
            e10.getMessage();
        }
    }

    private static JSONObject Ry(String str, JSONObject jSONObject, vv vvVar) {
        if (vvVar == null) {
            return jSONObject;
        }
        try {
            if ("open_ad".equals(str)) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("app_name", QM.tU().KN());
                int ISU = QM.tU().ISU();
                if (ISU != 0) {
                    int VgX = vvVar.VgX();
                    if (9 == VgX) {
                        jSONObject2.put("app_icon", Ry);
                    } else if (10 == VgX) {
                        jSONObject2.put("app_icon", "@".concat(String.valueOf(ISU)));
                    }
                }
                jSONObject.put("open_app_info", jSONObject2);
            }
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    public static JSONObject Ry(JSONObject jSONObject, JSONObject jSONObject2) {
        if (jSONObject2 == null) {
            return jSONObject;
        }
        JSONObject jSONObject3 = new JSONObject();
        if (jSONObject == null) {
            return jSONObject3;
        }
        try {
            JSONArray optJSONArray = jSONObject2.optJSONArray(UserMetadata.KEYDATA_FILENAME);
            if (optJSONArray != null && optJSONArray.length() > 0) {
                for (int i10 = 0; i10 < optJSONArray.length(); i10++) {
                    String optString = optJSONArray.optString(i10);
                    if (jSONObject.has(optString)) {
                        jSONObject3.put(optString, jSONObject.opt(optString));
                    }
                }
                jSONObject3.put("xSetting", jSONObject.opt("xSetting"));
                jSONObject3.put("xAdInfo", jSONObject.opt("xAdInfo"));
                jSONObject3.put("xAppInfo", jSONObject.opt("xAppInfo"));
                jSONObject3.put("xSize", jSONObject.opt("xSize"));
                jSONObject3.put("xTemplate", jSONObject.opt("xTemplate"));
                return jSONObject3;
            }
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    private static String Ry(vv.Ry ry) {
        return ry != null ? ry.BOt() : "";
    }

    public static JSONObject Ry(boolean z10, vv vvVar) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("button_text", vvVar.sI());
            if (vvVar.FBi() != null) {
                if (vvVar.FBi() != null && !TextUtils.isEmpty(vvVar.FBi().Ry())) {
                    jSONObject.put(b9.h.H0, vvVar.FBi().Ry());
                } else {
                    jSONObject.put(b9.h.H0, "");
                }
            }
            JSONArray jSONArray = new JSONArray();
            if (vvVar.fEc() != null) {
                for (int i10 = 0; i10 < vvVar.fEc().size(); i10++) {
                    kj kjVar = vvVar.fEc().get(i10);
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("height", kjVar.zJ());
                    jSONObject2.put("width", kjVar.tU());
                    jSONObject2.put("url", kjVar.Ry());
                    jSONArray.put(jSONObject2);
                }
            }
            jSONObject.put("image", jSONArray);
            jSONObject.put("image_mode", vvVar.wJ());
            jSONObject.put("interaction_type", vvVar.HVo());
            jSONObject.put("interaction_method", vvVar.vv());
            jSONObject.put("is_compliance_template", tU());
            jSONObject.put(b9.h.D0, vvVar.ka());
            jSONObject.put(BoxItem.FIELD_DESCRIPTION, vvVar.OgT());
            jSONObject.put(BoxEvent.FIELD_SOURCE, vvVar.Fyd());
            JSONObject jSONObject3 = new JSONObject();
            pjf jOT = vvVar.jOT();
            if (jOT == null) {
                jOT = new pjf();
            }
            jSONObject3.put("ceiling_time", jOT.Ry());
            jSONObject3.put("ceiling_ratio", jOT.tU());
            jSONObject3.put("expand_ratio", jOT.zJ());
            jSONObject.put("interaction_params", jSONObject3);
            if (vvVar.XXD() != null) {
                jSONObject.put("comment_num", vvVar.XXD().QlQ());
                jSONObject.put("score", vvVar.XXD().LbE());
                jSONObject.put("app_size", vvVar.XXD().KN());
                jSONObject.put("app", vvVar.XXD().jC());
            }
            b Jl = vvVar.Jl();
            if (Jl != null) {
                JSONObject b10 = Jl.b();
                b10.put("video_duration", Jl.h() * Jl.D());
                jSONObject.put("video", b10);
            }
            if (vvVar.cm() != null) {
                jSONObject.put("dynamic_creative", vvVar.cm().jOT());
            }
            return jSONObject;
        } catch (Exception unused) {
            return null;
        }
    }

    public static String Ry(vv vvVar, String str) {
        List<kj> fEc;
        if (vvVar != null && (fEc = vvVar.fEc()) != null && fEc.size() > 0) {
            for (kj kjVar : fEc) {
                if (kjVar != null && TextUtils.equals(str, kjVar.Ry())) {
                    return kjVar.ISU();
                }
            }
        }
        return null;
    }

    public static Map<String, String> Ry(vv vvVar) {
        HashMap hashMap = null;
        if (vvVar == null) {
            return null;
        }
        List<kj> fEc = vvVar.fEc();
        if (fEc != null && fEc.size() > 0) {
            hashMap = new HashMap();
            for (kj kjVar : fEc) {
                if (kjVar != null) {
                    hashMap.put(kjVar.Ry(), kjVar.ISU());
                }
            }
            kj FBi = vvVar.FBi();
            if (FBi != null) {
                hashMap.put(FBi.Ry(), FBi.ISU());
            }
        }
        return hashMap;
    }
}
