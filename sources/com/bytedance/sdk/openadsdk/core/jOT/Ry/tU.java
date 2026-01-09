package com.bytedance.sdk.openadsdk.core.jOT.Ry;

import android.text.TextUtils;
import com.bytedance.sdk.component.jC.jC;
import com.bytedance.sdk.component.utils.AC;
import com.bytedance.sdk.openadsdk.core.FtF;
import com.bytedance.sdk.openadsdk.core.QM;
import com.bytedance.sdk.openadsdk.utils.qi;
import java.io.IOException;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class tU {
    private static volatile tU Ry;

    /* loaded from: classes.dex */
    public interface Ry {
        void Ry(int i10, String str, String str2);

        void Ry(JSONObject jSONObject, String str);
    }

    private void tU(String str, String str2, String str3, String str4, String str5) {
        com.bytedance.sdk.openadsdk.core.jOT.Ry.Ry ry = new com.bytedance.sdk.openadsdk.core.jOT.Ry.Ry();
        ry.zJ(str).QlQ(str3).LbE(str4).tU(str2).Ry(str5).Ry(Long.valueOf(System.currentTimeMillis()));
        zJ.Ry().Ry(ry);
        tU();
    }

    public static tU Ry() {
        if (Ry == null) {
            synchronized (tU.class) {
                if (Ry == null) {
                    Ry = new tU();
                }
            }
        }
        return Ry;
    }

    public void Ry(com.bytedance.sdk.openadsdk.core.jOT.KN.Ry ry, String str) {
        if (ry == null) {
            return;
        }
        if (TextUtils.isEmpty(ry.Ry())) {
            AC.Ry("UGTemplateManager", "save ugen template error : tmpId is empty");
            return;
        }
        final String str2 = str + "_" + ry.Ry();
        final String zJ = ry.zJ();
        final String tU = ry.tU();
        final String LbE = ry.LbE();
        String QlQ = ry.QlQ();
        if (TextUtils.isEmpty(QlQ)) {
            if (str.equals("ad")) {
                QlQ = QM.tU().LbE();
            } else if (str.equals("adv3")) {
                QlQ = QM.tU().LbE() + "_v3";
            }
        }
        final String str3 = QlQ;
        qi.Ry(new jC("saveUGenTemplate") { // from class: com.bytedance.sdk.openadsdk.core.jOT.Ry.tU.1
            @Override // java.lang.Runnable
            public void run() {
                tU.this.Ry(str2, zJ, tU, LbE, str3);
            }
        }, 10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void tU() {
        int LbE = FtF.LbE().LbE();
        if (LbE <= 0) {
            LbE = 100;
        }
        List<com.bytedance.sdk.openadsdk.core.jOT.Ry.Ry> tU = zJ.Ry().tU();
        if (tU == null || tU.isEmpty() || LbE >= tU.size()) {
            if (tU == null) {
                return;
            }
            tU.size();
            return;
        }
        int size = (int) (tU.size() - (LbE * 0.75f));
        if (size <= 0) {
            return;
        }
        TreeMap treeMap = new TreeMap();
        for (com.bytedance.sdk.openadsdk.core.jOT.Ry.Ry ry : tU) {
            treeMap.put(ry.LbE(), ry);
        }
        HashSet hashSet = new HashSet();
        int i10 = 0;
        for (Map.Entry entry : treeMap.entrySet()) {
            if (entry != null && i10 < size) {
                i10++;
                com.bytedance.sdk.openadsdk.core.jOT.Ry.Ry ry2 = (com.bytedance.sdk.openadsdk.core.jOT.Ry.Ry) entry.getValue();
                if (ry2 != null) {
                    hashSet.add(ry2.Ry());
                }
            }
        }
        Ry(hashSet);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Ry(String str, String str2, String str3, String str4, String str5) {
        if (Ry(str, str3) != null) {
            if (TextUtils.isEmpty(str4) || TextUtils.isEmpty(str3)) {
                return;
            }
            tU(str2, str3, str5, str4, str);
        } else if (TextUtils.isEmpty(str4)) {
            Ry(str2, str, str3, str5, (Ry) null);
        } else {
            tU(str2, str3, str5, str4, str);
        }
    }

    public void Ry(String str, String str2, String str3, String str4, String str5, final Ry ry) {
        if (TextUtils.isEmpty(str3) || TextUtils.isEmpty(str4)) {
            if (ry != null) {
                ry.Ry(1, "id  or md5 is empty", "net");
                return;
            }
            return;
        }
        String str6 = str + "_" + str3;
        com.bytedance.sdk.openadsdk.core.jOT.Ry.Ry Ry2 = Ry(str6, str4);
        if (Ry2 != null && !TextUtils.isEmpty(Ry2.QlQ())) {
            Ry(Ry2);
            if (ry != null) {
                try {
                    ry.Ry(new JSONObject(Ry2.QlQ()), "local");
                    return;
                } catch (JSONException unused) {
                    ry.Ry(2, "parse json exception data is " + Ry2.QlQ(), "local");
                    return;
                }
            }
            return;
        }
        Ry(str2, str6, str4, str5, new Ry() { // from class: com.bytedance.sdk.openadsdk.core.jOT.Ry.tU.2
            @Override // com.bytedance.sdk.openadsdk.core.jOT.Ry.tU.Ry
            public void Ry(JSONObject jSONObject, String str7) {
                Ry ry2 = ry;
                if (ry2 != null) {
                    ry2.Ry(jSONObject, str7);
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.jOT.Ry.tU.Ry
            public void Ry(int i10, String str7, String str8) {
                Ry ry2 = ry;
                if (ry2 != null) {
                    ry2.Ry(i10, str7, str8);
                }
            }
        });
    }

    private void Ry(final String str, final String str2, final String str3, final String str4, final Ry ry) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3)) {
            if (ry != null) {
                ry.Ry(1, "template url or id  or md5 is empty", "net");
                return;
            }
            return;
        }
        com.bytedance.sdk.component.ISU.tU.tU zJ = com.bytedance.sdk.openadsdk.FtF.zJ.Ry().tU().zJ();
        zJ.tU(str);
        zJ.Ry(7);
        zJ.Ry("load_ug_t");
        zJ.Ry(new com.bytedance.sdk.component.ISU.Ry.Ry() { // from class: com.bytedance.sdk.openadsdk.core.jOT.Ry.tU.3
            @Override // com.bytedance.sdk.component.ISU.Ry.Ry
            public void Ry(com.bytedance.sdk.component.ISU.tU.zJ zJVar, com.bytedance.sdk.component.ISU.tU tUVar) {
                if (tUVar == null) {
                    return;
                }
                if (tUVar.KN()) {
                    String LbE = tUVar.LbE();
                    if (TextUtils.isEmpty(LbE)) {
                        Ry ry2 = ry;
                        if (ry2 != null) {
                            ry2.Ry(3, "net data is null", "net");
                            return;
                        }
                        return;
                    }
                    zJ.Ry().Ry(new com.bytedance.sdk.openadsdk.core.jOT.Ry.Ry().Ry(str2).tU(str3).zJ(str).QlQ(str4).LbE(LbE).Ry(Long.valueOf(System.currentTimeMillis())));
                    tU.this.tU();
                    if (ry != null) {
                        try {
                            ry.Ry(new JSONObject(LbE), "net");
                            return;
                        } catch (JSONException unused) {
                            ry.Ry(2, "parse json exception data is".concat(String.valueOf(LbE)), "net");
                            return;
                        }
                    }
                    return;
                }
                Ry ry3 = ry;
                if (ry3 != null) {
                    ry3.Ry(3, "net code error code is " + tUVar.Ry() + " message is " + tUVar.tU(), "net");
                }
            }

            @Override // com.bytedance.sdk.component.ISU.Ry.Ry
            public void Ry(com.bytedance.sdk.component.ISU.tU.zJ zJVar, IOException iOException) {
                Ry ry2 = ry;
                if (ry2 != null) {
                    ry2.Ry(3, "net error " + iOException.getMessage(), "net");
                }
            }
        });
    }

    public Set<com.bytedance.sdk.openadsdk.core.jOT.Ry.Ry> Ry(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return zJ.Ry().Ry(str);
    }

    public String Ry(String str, String str2, String str3) {
        com.bytedance.sdk.openadsdk.core.jOT.Ry.Ry Ry2 = Ry(str + "_" + str2, str3);
        if (Ry2 == null) {
            return null;
        }
        Ry(Ry2);
        return Ry2.QlQ();
    }

    private com.bytedance.sdk.openadsdk.core.jOT.Ry.Ry Ry(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return null;
        }
        return zJ.Ry().Ry(str, str2);
    }

    private void Ry(final com.bytedance.sdk.openadsdk.core.jOT.Ry.Ry ry) {
        ry.Ry(Long.valueOf(System.currentTimeMillis()));
        qi.Ry(new jC("updateTmplTime") { // from class: com.bytedance.sdk.openadsdk.core.jOT.Ry.tU.4
            @Override // java.lang.Runnable
            public void run() {
                zJ.Ry().Ry(ry);
            }
        }, 10);
    }

    public void Ry(Set<String> set) {
        try {
            zJ.Ry().Ry(set);
        } catch (Throwable th2) {
            th2.getMessage();
        }
    }
}
