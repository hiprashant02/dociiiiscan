package com.bytedance.sdk.component.adexpress.Ry.tU;

import android.text.TextUtils;
import com.bytedance.sdk.component.utils.AC;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class ISU {
    private static volatile ISU Ry;
    private AtomicBoolean tU = new AtomicBoolean(false);

    private ISU() {
    }

    private JSONObject zJ(String str) {
        com.bytedance.sdk.component.adexpress.Ry.Ry.zJ zJ = com.bytedance.sdk.component.adexpress.Ry.Ry.Ry.Ry().zJ();
        if (zJ == null) {
            return null;
        }
        com.bytedance.sdk.component.ISU.tU.tU ISU = zJ.ISU();
        ISU.tU(str);
        com.bytedance.sdk.component.ISU.tU Ry2 = ISU.Ry();
        if (Ry2 != null) {
            try {
                if (Ry2.KN() && Ry2.LbE() != null) {
                    return new JSONObject(Ry2.LbE());
                }
            } catch (Exception unused) {
            }
        }
        return null;
    }

    public Set<String> tU(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return KN.Ry().tU(str);
    }

    public static ISU Ry() {
        if (Ry == null) {
            synchronized (ISU.class) {
                if (Ry == null) {
                    Ry = new ISU();
                }
            }
        }
        return Ry;
    }

    private void tU() {
        if (com.bytedance.sdk.component.adexpress.Ry.Ry.Ry.Ry().zJ() == null) {
            return;
        }
        int Ry2 = com.bytedance.sdk.component.adexpress.Ry.Ry.Ry.Ry().zJ().Ry();
        if (Ry2 <= 0) {
            Ry2 = 100;
        }
        List<com.bytedance.sdk.component.adexpress.Ry.zJ.tU> tU = KN.Ry().tU();
        if (tU == null || tU.isEmpty() || Ry2 >= tU.size()) {
            if (tU == null) {
                return;
            }
            tU.size();
            return;
        }
        TreeMap treeMap = new TreeMap();
        for (com.bytedance.sdk.component.adexpress.Ry.zJ.tU tUVar : tU) {
            treeMap.put(tUVar.ISU(), tUVar);
        }
        HashSet hashSet = new HashSet();
        int size = (int) (tU.size() - (Ry2 * 0.75f));
        int i10 = 0;
        for (Map.Entry entry : treeMap.entrySet()) {
            if (entry != null && i10 < size) {
                i10++;
                ((Long) entry.getKey()).longValue();
                com.bytedance.sdk.component.adexpress.Ry.zJ.tU tUVar2 = (com.bytedance.sdk.component.adexpress.Ry.zJ.tU) entry.getValue();
                if (tUVar2 != null) {
                    hashSet.add(tUVar2.tU());
                }
            }
        }
        Ry(hashSet);
        this.tU.set(false);
    }

    public com.bytedance.sdk.component.adexpress.Ry.zJ.tU Ry(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return KN.Ry().Ry(str);
    }

    public void Ry(com.bytedance.sdk.component.adexpress.Ry.zJ.LbE lbE, String str) {
        if (lbE == null) {
            AC.Ry("TmplDiffManager", "saveTemplate error: tplInfo == null");
            return;
        }
        final String str2 = lbE.Ry;
        final String str3 = lbE.zJ;
        final String str4 = lbE.tU;
        final String str5 = lbE.LbE;
        final String str6 = lbE.QlQ;
        final String jC = TextUtils.isEmpty(str) ? com.bytedance.sdk.component.adexpress.Ry.Ry.Ry.Ry().zJ() != null ? com.bytedance.sdk.component.adexpress.Ry.Ry.Ry.Ry().zJ().jC() : "" : str;
        if (TextUtils.isEmpty(str2)) {
            AC.Ry("TmplDiffManager", "saveTemplate error:tmpId is empty");
        } else {
            com.bytedance.sdk.component.adexpress.LbE.LbE.Ry(new com.bytedance.sdk.component.jC.jC("saveTemplate") { // from class: com.bytedance.sdk.component.adexpress.Ry.tU.ISU.1
                @Override // java.lang.Runnable
                public void run() {
                    ISU.this.Ry(str2, str3, str4, str5, str6, jC);
                }
            }, 10);
        }
    }

    private void tU(String str, String str2, String str3, String str4, String str5, String str6) {
        KN.Ry().Ry(new com.bytedance.sdk.component.adexpress.Ry.zJ.tU().Ry(str).tU(str2).zJ(str3).LbE(str4).QlQ(str5).KN(str6).Ry(Long.valueOf(System.currentTimeMillis())), false);
        tU();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void Ry(String str, String str2, String str3, String str4, String str5, String str6) {
        if (Ry(str) != null) {
            if (!TextUtils.isEmpty(str4) && !TextUtils.isEmpty(str3)) {
                tU(str6, str, str3, str2, str4, str5);
            }
            return;
        } else if (TextUtils.isEmpty(str4)) {
            Ry(str2, str6, str);
        } else if (TextUtils.isEmpty(str3)) {
            Ry(str2, str6, str);
        } else {
            tU(str6, str, str3, str2, str4, str5);
        }
        boolean Ry2 = jC.Ry(str5);
        if (!tU.QlQ() || Ry2) {
            QlQ.tU().Ry(true);
        }
    }

    private void Ry(String str, String str2, String str3) {
        JSONObject zJ;
        if (TextUtils.isEmpty(str) || (zJ = zJ(str)) == null) {
            return;
        }
        String optString = zJ.optString("md5");
        String optString2 = zJ.optString("version");
        String optString3 = zJ.optString("data");
        if (TextUtils.isEmpty(optString) || TextUtils.isEmpty(optString2) || TextUtils.isEmpty(optString3)) {
            return;
        }
        com.bytedance.sdk.component.adexpress.Ry.zJ.tU Ry2 = new com.bytedance.sdk.component.adexpress.Ry.zJ.tU().Ry(str2).tU(str3).zJ(optString).LbE(str).QlQ(optString3).KN(optString2).Ry(Long.valueOf(System.currentTimeMillis()));
        KN.Ry().Ry(Ry2, false);
        tU();
        if (jC.Ry(optString2)) {
            Ry2.KN(optString2);
            QlQ.tU().Ry(true);
        }
    }

    public void Ry(Set<String> set) {
        try {
            KN.Ry().Ry(set);
        } catch (Throwable th2) {
            th2.getMessage();
        }
    }
}
