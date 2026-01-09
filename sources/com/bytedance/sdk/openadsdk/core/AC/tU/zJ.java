package com.bytedance.sdk.openadsdk.core.AC.tU;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.box.androidsdk.content.models.BoxItem;
import com.bytedance.sdk.component.jC.jC;
import com.bytedance.sdk.component.utils.kp;
import com.bytedance.sdk.openadsdk.core.AC.tU.Ry;
import com.bytedance.sdk.openadsdk.core.AC.tU.tU;
import com.bytedance.sdk.openadsdk.core.FtF;
import com.bytedance.sdk.openadsdk.core.model.vv;
import com.bytedance.sdk.openadsdk.utils.xD;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class zJ {
    private boolean LbE;
    private final String Ry;
    private EnumC0229zJ tU;
    private boolean zJ;
    private static final Map<String, tU> QlQ = new ConcurrentHashMap();
    private static final AtomicBoolean KN = new AtomicBoolean(false);

    /* loaded from: classes.dex */
    public static class Ry {
        private final String Ry;
        private EnumC0229zJ tU = EnumC0229zJ.TRACKING_URL;
        private boolean zJ = false;

        public Ry(String str) {
            this.Ry = str;
        }

        public Ry Ry(boolean z10) {
            this.zJ = z10;
            return this;
        }

        public zJ Ry() {
            return new zJ(this.Ry, this.tU, Boolean.valueOf(this.zJ));
        }
    }

    /* loaded from: classes.dex */
    public static class tU {
        String Ry;
        vv tU;
        float zJ;

        public tU(String str, vv vvVar) {
            this(str, vvVar, -1.0f);
        }

        public tU(String str, vv vvVar, float f10) {
            this.Ry = str;
            this.tU = vvVar;
            this.zJ = f10;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.bytedance.sdk.openadsdk.core.AC.tU.zJ$zJ  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public enum EnumC0229zJ {
        TRACKING_URL,
        QUARTILE_EVENT
    }

    static {
        kp.Ry(new kp.Ry() { // from class: com.bytedance.sdk.openadsdk.core.AC.tU.zJ.1
            @Override // com.bytedance.sdk.component.utils.kp.Ry
            public void Ry(Context context, Intent intent, boolean z10, int i10) {
                if (i10 != 0 && zJ.QlQ.size() > 0) {
                    zJ.tU();
                }
            }
        }, FtF.Ry());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public zJ(String str, EnumC0229zJ enumC0229zJ, Boolean bool) {
        this.Ry = str;
        this.tU = enumC0229zJ;
        this.zJ = bool.booleanValue();
    }

    public static void tU(List<zJ> list, com.bytedance.sdk.openadsdk.core.AC.Ry.Ry ry, long j10, String str) {
        Ry(list, ry, j10, str, null);
    }

    public boolean LbE() {
        return this.zJ;
    }

    public boolean QlQ() {
        return this.LbE;
    }

    public void j_() {
        this.LbE = true;
    }

    public String zJ() {
        return this.Ry;
    }

    public static List<String> Ry(List<zJ> list, com.bytedance.sdk.openadsdk.core.AC.Ry.Ry ry, long j10, String str) {
        if (list == null) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList(list.size());
        for (zJ zJVar : list) {
            if (zJVar != null && (!zJVar.QlQ() || zJVar.LbE())) {
                arrayList.add(zJVar.zJ());
                zJVar.j_();
            }
        }
        return new com.bytedance.sdk.openadsdk.core.AC.zJ.zJ(arrayList).Ry(ry).Ry(j10).Ry(str).Ry();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void tU() {
        if (KN.compareAndSet(false, true)) {
            Map<String, tU> map = QlQ;
            HashSet<Map.Entry> hashSet = new HashSet(map.entrySet());
            map.clear();
            for (Map.Entry entry : hashSet) {
                if (entry != null) {
                    Ry((String) entry.getKey(), (tU) entry.getValue(), true);
                }
            }
            KN.set(false);
        }
    }

    public static List<com.bytedance.sdk.openadsdk.core.AC.tU.Ry> zJ(JSONArray jSONArray) {
        ArrayList arrayList = new ArrayList();
        if (jSONArray != null) {
            for (int i10 = 0; i10 < jSONArray.length(); i10++) {
                JSONObject optJSONObject = jSONArray.optJSONObject(i10);
                if (optJSONObject != null) {
                    arrayList.add(new Ry.C0228Ry(optJSONObject.optString("content"), optJSONObject.optLong("trackingMilliseconds", 0L)).Ry());
                }
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void tU(final boolean z10, final String str, final String str2, final tU tUVar, final String str3, final boolean z11) {
        com.bytedance.sdk.openadsdk.LbE.zJ.Ry(new jC("dsp_track_link_result") { // from class: com.bytedance.sdk.openadsdk.core.AC.tU.zJ.3
            @Override // java.lang.Runnable
            public void run() {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("type", tUVar.Ry);
                    jSONObject.put("success", z10);
                    if (!TextUtils.isEmpty(str)) {
                        jSONObject.put(BoxItem.FIELD_DESCRIPTION, str);
                    }
                    jSONObject.put("url", str3);
                    float f10 = tUVar.zJ;
                    if (f10 >= 0.0f) {
                        jSONObject.put("progress", Math.round(f10 * 100.0f) / 100.0d);
                    }
                    if (z11) {
                        jSONObject.put("retry", true);
                    }
                } catch (Throwable unused) {
                }
                com.bytedance.sdk.openadsdk.LbE.zJ.tU(tUVar.tU, str2, "dsp_track_link_result", jSONObject);
            }
        });
    }

    public static List<com.bytedance.sdk.openadsdk.core.AC.tU.tU> tU(JSONArray jSONArray) {
        ArrayList arrayList = new ArrayList();
        if (jSONArray != null) {
            for (int i10 = 0; i10 < jSONArray.length(); i10++) {
                JSONObject optJSONObject = jSONArray.optJSONObject(i10);
                if (optJSONObject != null) {
                    arrayList.add(new tU.Ry(optJSONObject.optString("content"), (float) optJSONObject.optDouble("trackingFraction", 0.0d)).Ry());
                }
            }
        }
        return arrayList;
    }

    public static void Ry(List<zJ> list, com.bytedance.sdk.openadsdk.core.AC.Ry.Ry ry, long j10, String str, tU tUVar) {
        Ry(Ry(list, ry, j10, str), tUVar);
    }

    public static void Ry(List<String> list, tU tUVar) {
        for (int i10 = 0; i10 < list.size(); i10++) {
            String str = list.get(i10);
            if (!TextUtils.isEmpty(str)) {
                Ry(str, tUVar, false);
            }
        }
    }

    private static void Ry(final String str, final tU tUVar, final boolean z10) {
        com.bytedance.sdk.component.ISU.tU.tU zJ = com.bytedance.sdk.openadsdk.FtF.zJ.Ry().tU().zJ();
        if (zJ == null) {
            return;
        }
        zJ.Ry(true);
        zJ.tU(str);
        zJ.Ry(new com.bytedance.sdk.component.ISU.Ry.Ry() { // from class: com.bytedance.sdk.openadsdk.core.AC.tU.zJ.2
            @Override // com.bytedance.sdk.component.ISU.Ry.Ry
            public void Ry(com.bytedance.sdk.component.ISU.tU.zJ zJVar, com.bytedance.sdk.component.ISU.tU tUVar2) {
                boolean z11;
                tU tUVar3 = tU.this;
                if (tUVar3 == null || tUVar3.tU == null) {
                    return;
                }
                String str2 = null;
                if (tUVar2 == null || !tUVar2.KN()) {
                    z11 = false;
                    if (tUVar2 != null) {
                        str2 = tUVar2.Ry() + ":" + tUVar2.tU();
                        if (!z10 && (tUVar2.Ry() <= 300 || tUVar2.Ry() >= 400)) {
                            zJ.QlQ.put(str, tU.this);
                        }
                    }
                } else {
                    z11 = true;
                }
                zJ.tU(z11, str2, xD.zJ(tU.this.tU.mKs()), tU.this, str, z10);
                if (tUVar2 == null || tUVar2.Ry() != 200 || zJ.QlQ.size() <= 0) {
                    return;
                }
                zJ.tU();
            }

            @Override // com.bytedance.sdk.component.ISU.Ry.Ry
            public void Ry(com.bytedance.sdk.component.ISU.tU.zJ zJVar, IOException iOException) {
                vv vvVar;
                tU tUVar2 = tU.this;
                if (tUVar2 != null && (vvVar = tUVar2.tU) != null) {
                    zJ.tU(false, iOException != null ? iOException.getMessage() : null, xD.zJ(vvVar.mKs()), tU.this, str, z10);
                }
                if (z10 || tU.this == null) {
                    return;
                }
                zJ.QlQ.put(str, tU.this);
            }
        });
    }

    public static JSONArray Ry(List<zJ> list) {
        JSONArray jSONArray = new JSONArray();
        for (int i10 = 0; i10 < list.size(); i10++) {
            jSONArray.put(list.get(i10).zJ());
        }
        return jSONArray;
    }

    public static List<zJ> Ry(JSONArray jSONArray) {
        return Ry(jSONArray, false);
    }

    public static List<zJ> Ry(JSONArray jSONArray, boolean z10) {
        ArrayList arrayList = new ArrayList();
        if (jSONArray != null) {
            for (int i10 = 0; i10 < jSONArray.length(); i10++) {
                String optString = jSONArray.optString(i10);
                if (!TextUtils.isEmpty(optString)) {
                    arrayList.add(new Ry(optString).Ry(z10).Ry());
                }
            }
        }
        return arrayList;
    }
}
