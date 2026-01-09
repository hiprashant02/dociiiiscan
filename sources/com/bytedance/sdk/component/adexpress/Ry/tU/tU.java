package com.bytedance.sdk.component.adexpress.Ry.tU;

import android.text.TextUtils;
import android.util.Pair;
import android.webkit.WebResourceResponse;
import com.bytedance.sdk.component.adexpress.LbE.BOt;
import com.bytedance.sdk.component.adexpress.Ry.zJ.Ry;
import com.bytedance.sdk.component.utils.AC;
import com.ironsource.cc;
import java.io.File;
import java.io.FileInputStream;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class tU {
    static Object Ry = new Object();

    private static File ISU(String str) {
        List<Pair<String, String>> tU;
        Ry.tU QlQ = LbE().QlQ();
        if (QlQ == null || (tU = QlQ.tU()) == null || tU.size() <= 0) {
            return null;
        }
        for (Pair<String, String> pair : tU) {
            Object obj = pair.second;
            if (obj != null && ((String) obj).equals(str)) {
                return new File(QlQ.jC(), (String) pair.first);
            }
        }
        return null;
    }

    @Deprecated
    private static String KN() {
        com.bytedance.sdk.component.adexpress.Ry.zJ.Ry LbE = LbE();
        if (LbE == null) {
            return null;
        }
        return LbE.LbE();
    }

    public static com.bytedance.sdk.component.adexpress.Ry.zJ.Ry LbE() {
        return QlQ.tU().KN();
    }

    public static boolean QlQ() {
        return QlQ.tU().QlQ();
    }

    public static void Ry() {
        QlQ.tU();
    }

    public static void tU() {
        try {
            jC.LbE();
            File jC = QlQ.jC();
            if (jC == null || !jC.exists()) {
                return;
            }
            if (jC.getParentFile() != null) {
                com.bytedance.sdk.component.utils.KN.zJ(jC.getParentFile());
            } else {
                com.bytedance.sdk.component.utils.KN.zJ(jC);
            }
        } catch (Throwable unused) {
        }
    }

    public static String zJ() {
        return KN.zJ();
    }

    public static String LbE(String str) {
        com.bytedance.sdk.component.adexpress.Ry.zJ.Ry ry;
        com.bytedance.sdk.component.adexpress.Ry.zJ.Ry LbE = LbE();
        if (LbE == null) {
            return null;
        }
        if (!TextUtils.isEmpty(str)) {
            Map<String, com.bytedance.sdk.component.adexpress.Ry.zJ.Ry> Ry2 = LbE.Ry();
            if (Ry2 == null || Ry2.size() <= 0 || (ry = Ry2.get(str)) == null) {
                return null;
            }
            return ry.LbE();
        }
        return KN();
    }

    private static boolean QlQ(String str) {
        com.bytedance.sdk.component.adexpress.Ry.zJ.Ry LbE;
        List<Ry.C0204Ry> KN;
        if (!QlQ() || (LbE = LbE()) == null || (KN = LbE.KN()) == null) {
            return false;
        }
        for (Ry.C0204Ry c0204Ry : KN) {
            if (c0204Ry != null && TextUtils.equals(str, c0204Ry.Ry())) {
                return true;
            }
        }
        return false;
    }

    public static com.bytedance.sdk.component.adexpress.Ry.zJ.tU Ry(String str) {
        return ISU.Ry().Ry(str);
    }

    public static com.bytedance.sdk.component.adexpress.Ry.zJ.tU zJ(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        com.bytedance.sdk.component.adexpress.Ry.zJ.tU Ry2 = ISU.Ry().Ry(str);
        if (Ry2 != null) {
            Ry2.Ry(Long.valueOf(System.currentTimeMillis()));
            Ry(Ry2);
        }
        return Ry2;
    }

    private static File KN(String str) {
        if (QlQ()) {
            for (Ry.C0204Ry c0204Ry : LbE().KN()) {
                if (c0204Ry.Ry() != null && c0204Ry.Ry().equals(str)) {
                    File file = new File(QlQ.jC(), com.bytedance.sdk.component.utils.QlQ.Ry(c0204Ry.Ry()));
                    String Ry2 = com.bytedance.sdk.component.utils.QlQ.Ry(file);
                    if (c0204Ry.tU() == null || !c0204Ry.tU().equals(Ry2)) {
                        return null;
                    }
                    return file;
                }
            }
            return null;
        }
        return null;
    }

    public static void Ry(com.bytedance.sdk.component.adexpress.Ry.zJ.LbE lbE) {
        ISU.Ry().Ry(lbE, lbE.KN);
    }

    private static void Ry(final com.bytedance.sdk.component.adexpress.Ry.zJ.tU tUVar) {
        com.bytedance.sdk.component.adexpress.LbE.LbE.Ry(new com.bytedance.sdk.component.jC.jC("updateTmplTime") { // from class: com.bytedance.sdk.component.adexpress.Ry.tU.tU.1
            @Override // java.lang.Runnable
            public void run() {
                synchronized (tU.Ry) {
                    KN.Ry().Ry(tUVar, true);
                }
            }
        }, 10);
    }

    public static Ry Ry(String str, BOt.Ry ry, String str2, String str3) {
        File file;
        Ry ry2 = new Ry();
        if (TextUtils.isEmpty(str3)) {
            file = null;
        } else {
            file = tU(str3, str);
            if (file != null) {
                ry2.Ry(1);
            }
        }
        if (file == null && (file = ISU(str)) != null) {
            ry2.Ry(3);
        }
        if (file == null && (file = KN(str)) != null) {
            ry2.Ry(2);
        }
        if (!TextUtils.isEmpty(str3)) {
            if (!Ry(str, str3)) {
                ry2.Ry(4);
            }
        } else if (!QlQ(str)) {
            ry2.Ry(6);
        }
        ry2.tU();
        if (file != null) {
            try {
                ry2.Ry(new WebResourceResponse(ry.Ry(), cc.N, new FileInputStream(file)));
            } catch (Throwable th2) {
                AC.Ry("TTDynamic", "get html WebResourceResponse error", th2);
            }
        }
        return ry2;
    }

    public static boolean zJ(JSONObject jSONObject) {
        Object opt;
        if (jSONObject == null) {
            return false;
        }
        try {
            JSONArray optJSONArray = jSONObject.optJSONArray("creatives");
            if (optJSONArray != null && optJSONArray.length() > 0) {
                for (int i10 = 0; i10 < optJSONArray.length(); i10++) {
                    JSONObject optJSONObject = optJSONArray.optJSONObject(i10);
                    if (optJSONObject == null || (opt = optJSONObject.opt("template_Plugin")) == null || TextUtils.isEmpty(opt.toString())) {
                        return false;
                    }
                }
                return true;
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    public static Set<String> tU(String str) {
        return ISU.Ry().tU(str);
    }

    private static File tU(String str, String str2) {
        com.bytedance.sdk.component.adexpress.Ry.zJ.Ry ry;
        com.bytedance.sdk.component.adexpress.Ry.zJ.Ry LbE = LbE();
        if (LbE == null || !QlQ()) {
            return null;
        }
        Map<String, com.bytedance.sdk.component.adexpress.Ry.zJ.Ry> Ry2 = LbE.Ry();
        if (Ry2.size() == 0 || (ry = Ry2.get(str)) == null) {
            return null;
        }
        for (Ry.C0204Ry c0204Ry : ry.KN()) {
            if (c0204Ry.Ry() != null && c0204Ry.Ry().equals(str2)) {
                File file = new File(QlQ.jC(), com.bytedance.sdk.component.utils.QlQ.Ry(c0204Ry.Ry()));
                String Ry3 = com.bytedance.sdk.component.utils.QlQ.Ry(file);
                if (c0204Ry.tU() == null || !c0204Ry.tU().equals(Ry3)) {
                    return null;
                }
                return file;
            }
        }
        return null;
    }

    public static boolean tU(JSONObject jSONObject) {
        Object opt;
        return (jSONObject == null || (opt = jSONObject.opt("xTemplate")) == null || TextUtils.isEmpty(opt.toString())) ? false : true;
    }

    private static boolean Ry(String str, String str2) {
        com.bytedance.sdk.component.adexpress.Ry.zJ.Ry LbE;
        com.bytedance.sdk.component.adexpress.Ry.zJ.Ry ry;
        if (!QlQ() || (LbE = LbE()) == null) {
            return false;
        }
        Map<String, com.bytedance.sdk.component.adexpress.Ry.zJ.Ry> Ry2 = LbE.Ry();
        if (Ry2.size() == 0 || (ry = Ry2.get(str2)) == null) {
            return false;
        }
        for (Ry.C0204Ry c0204Ry : ry.KN()) {
            if (c0204Ry != null && TextUtils.equals(str, c0204Ry.Ry())) {
                return true;
            }
        }
        return false;
    }

    public static boolean Ry(JSONObject jSONObject) {
        Object opt;
        return (jSONObject == null || (opt = jSONObject.opt("template_Plugin")) == null || TextUtils.isEmpty(opt.toString())) ? false : true;
    }
}
