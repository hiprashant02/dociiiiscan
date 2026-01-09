package com.bytedance.sdk.openadsdk.component.ISU;

import android.content.Context;
import com.bytedance.sdk.component.utils.AC;
import com.bytedance.sdk.openadsdk.CacheDirFactory;
import com.bytedance.sdk.openadsdk.component.KN;
import com.bytedance.sdk.openadsdk.core.FtF;
import com.bytedance.sdk.openadsdk.core.QM;
import com.bytedance.sdk.openadsdk.core.model.vv;
import com.bytedance.sdk.openadsdk.multipro.tU;
import com.bytedance.sdk.openadsdk.utils.jOT;
import java.io.File;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class Ry {
    public static File Ry(String str) {
        return new File(CacheDirFactory.getICacheDir(0).tU() + File.separator + str);
    }

    public static File tU(String str) {
        return Ry(FtF.Ry(), KN.Ry(FtF.Ry()).tU(), str);
    }

    public static String Ry() {
        return jOT.Ry();
    }

    public static File Ry(Context context, String str, String str2) {
        return com.bytedance.sdk.component.utils.KN.Ry(context, tU.zJ(), str, str2);
    }

    public static void Ry(File file) {
        if (file == null) {
            return;
        }
        try {
            com.bytedance.sdk.component.utils.KN.tU(file);
        } catch (Throwable unused) {
        }
    }

    public static String tU() {
        return com.bytedance.sdk.component.utils.KN.Ry(FtF.Ry(), tU.zJ(), KN.Ry(FtF.Ry()).tU()).getAbsolutePath();
    }

    public static void Ry(Context context) {
        try {
            KN.Ry(context).Ry();
        } catch (Throwable unused) {
        }
    }

    public static void Ry(JSONObject jSONObject, int i10, boolean z10) {
        try {
            String KN = QM.tU().KN();
            int ISU = QM.tU().ISU();
            JSONObject jSONObject2 = jSONObject.getJSONObject("creative");
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("app_name", KN);
            if (z10) {
                if (QM.tU().ISU() != 0) {
                    jSONObject3.put("app_icon_id", "local://pag_open_icon_id");
                }
            } else {
                jSONObject3.put("app_icon_id", "@".concat(String.valueOf(ISU)));
            }
            jSONObject2.put("open_app_info", jSONObject3);
            if (jSONObject2.optJSONObject("video") == null) {
                JSONObject jSONObject4 = new JSONObject();
                jSONObject4.put("video_duration", FtF.LbE().pIU(String.valueOf(i10)));
                jSONObject2.put("video", jSONObject4);
            }
        } catch (Exception e10) {
            AC.Ry("TTAppOpenUtils", e10.getMessage());
        }
    }

    public static int Ry(vv vvVar, int i10) {
        return i10 - vvVar.APM();
    }
}
