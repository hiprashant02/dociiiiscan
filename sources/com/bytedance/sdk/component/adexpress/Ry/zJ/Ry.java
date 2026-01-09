package com.bytedance.sdk.component.adexpress.Ry.zJ;

import android.text.TextUtils;
import android.util.Pair;
import com.ironsource.b9;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class Ry {
    private Map<String, Ry> KN = new ConcurrentHashMap();
    private List<C0204Ry> LbE;
    private tU QlQ;
    private String Ry;
    private String tU;
    private String zJ;

    /* renamed from: com.bytedance.sdk.component.adexpress.Ry.zJ.Ry$Ry  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0204Ry {
        private String Ry;
        private String tU;
        private int zJ;

        public String Ry() {
            return this.Ry;
        }

        public boolean equals(Object obj) {
            String str;
            if (obj instanceof C0204Ry) {
                String str2 = this.Ry;
                if (str2 != null) {
                    C0204Ry c0204Ry = (C0204Ry) obj;
                    if (str2.equals(c0204Ry.Ry()) && (str = this.tU) != null && str.equals(c0204Ry.tU())) {
                        return true;
                    }
                }
                return false;
            }
            return super.equals(obj);
        }

        public String tU() {
            return this.tU;
        }

        public int zJ() {
            return this.zJ;
        }

        public void Ry(String str) {
            this.Ry = str;
        }

        public void tU(String str) {
            this.tU = str;
        }

        public void Ry(int i10) {
            this.zJ = i10;
        }
    }

    /* loaded from: classes.dex */
    public static class tU {
        private String Ry;
        private String tU;
        private List<Pair<String, String>> zJ;

        public String Ry() {
            return this.Ry;
        }

        public void tU(String str) {
            this.tU = str;
        }

        public void Ry(String str) {
            this.Ry = str;
        }

        public List<Pair<String, String>> tU() {
            return this.zJ;
        }

        public void Ry(List<Pair<String, String>> list) {
            this.zJ = list;
        }
    }

    public boolean ISU() {
        if (!TextUtils.isEmpty(LbE()) && !TextUtils.isEmpty(zJ()) && !TextUtils.isEmpty(tU())) {
            return true;
        }
        return false;
    }

    public List<C0204Ry> KN() {
        if (this.LbE == null) {
            this.LbE = new ArrayList();
        }
        return this.LbE;
    }

    public String LbE() {
        return this.zJ;
    }

    public String QM() {
        JSONObject jC;
        if (ISU() && (jC = jC()) != null) {
            return jC.toString();
        }
        return null;
    }

    public tU QlQ() {
        return this.QlQ;
    }

    public Map<String, Ry> Ry() {
        return this.KN;
    }

    public JSONObject jC() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.putOpt("name", tU());
            jSONObject.putOpt("version", zJ());
            jSONObject.putOpt(b9.h.Z, LbE());
            JSONArray jSONArray = new JSONArray();
            if (KN() != null) {
                for (C0204Ry c0204Ry : KN()) {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.putOpt("url", c0204Ry.Ry());
                    jSONObject2.putOpt("md5", c0204Ry.tU());
                    jSONObject2.putOpt("level", Integer.valueOf(c0204Ry.zJ()));
                    jSONArray.put(jSONObject2);
                }
            }
            jSONObject.putOpt("resources", jSONArray);
            if (!this.KN.isEmpty()) {
                JSONObject jSONObject3 = new JSONObject();
                boolean z10 = false;
                for (String str : this.KN.keySet()) {
                    Ry ry = this.KN.get(str);
                    if (ry != null) {
                        jSONObject3.put(str, ry.jC());
                        z10 = true;
                    }
                }
                if (z10) {
                    jSONObject.put("engines", jSONObject3);
                }
            }
            tU QlQ = QlQ();
            if (QlQ != null) {
                JSONObject jSONObject4 = new JSONObject();
                jSONObject4.put("url", QlQ.Ry);
                jSONObject4.put("md5", QlQ.tU);
                JSONObject jSONObject5 = new JSONObject();
                List<Pair<String, String>> tU2 = QlQ.tU();
                if (tU2 != null) {
                    for (Pair<String, String> pair : tU2) {
                        jSONObject5.put((String) pair.first, pair.second);
                    }
                }
                jSONObject4.put("map", jSONObject5);
                jSONObject.putOpt("resources_archive", jSONObject4);
            }
            return jSONObject;
        } catch (Throwable unused) {
            return null;
        }
    }

    public String tU() {
        return this.Ry;
    }

    public String zJ() {
        return this.tU;
    }

    public static Ry LbE(String str) {
        if (str == null) {
            return null;
        }
        try {
            return Ry(new JSONObject(str));
        } catch (Exception unused) {
            return null;
        }
    }

    public void Ry(String str) {
        this.Ry = str;
    }

    public void tU(String str) {
        this.tU = str;
    }

    public void zJ(String str) {
        this.zJ = str;
    }

    public void Ry(tU tUVar) {
        this.QlQ = tUVar;
    }

    public void Ry(List<C0204Ry> list) {
        if (list == null) {
            list = new ArrayList<>();
        }
        this.LbE = list;
    }

    public static Ry Ry(JSONObject jSONObject) {
        JSONObject optJSONObject;
        if (jSONObject == null) {
            return null;
        }
        Ry ry = new Ry();
        ry.Ry(jSONObject.optString("name"));
        ry.tU(jSONObject.optString("version"));
        ry.zJ(jSONObject.optString(b9.h.Z));
        JSONArray optJSONArray = jSONObject.optJSONArray("resources");
        ArrayList arrayList = new ArrayList();
        if (optJSONArray != null && optJSONArray.length() > 0) {
            for (int i10 = 0; i10 < optJSONArray.length(); i10++) {
                JSONObject optJSONObject2 = optJSONArray.optJSONObject(i10);
                C0204Ry c0204Ry = new C0204Ry();
                c0204Ry.Ry(optJSONObject2.optString("url"));
                c0204Ry.tU(optJSONObject2.optString("md5"));
                c0204Ry.Ry(optJSONObject2.optInt("level"));
                arrayList.add(c0204Ry);
            }
        }
        ry.Ry(arrayList);
        try {
            JSONObject optJSONObject3 = jSONObject.optJSONObject("engines");
            if (optJSONObject3 != null) {
                Iterator<String> keys = optJSONObject3.keys();
                while (keys.hasNext()) {
                    String next = keys.next();
                    Ry Ry = Ry(optJSONObject3.optJSONObject(next));
                    if (Ry != null) {
                        ry.Ry().put(next, Ry);
                    }
                }
            }
        } catch (Exception e10) {
            e10.getMessage();
        }
        if (jSONObject.has("resources_archive") && (optJSONObject = jSONObject.optJSONObject("resources_archive")) != null) {
            tU tUVar = new tU();
            tUVar.Ry(optJSONObject.optString("url"));
            tUVar.tU(optJSONObject.optString("md5"));
            JSONObject optJSONObject4 = optJSONObject.optJSONObject("map");
            if (optJSONObject4 != null) {
                Iterator<String> keys2 = optJSONObject4.keys();
                ArrayList arrayList2 = new ArrayList();
                while (keys2.hasNext()) {
                    String next2 = keys2.next();
                    arrayList2.add(new Pair<>(next2, optJSONObject4.optString(next2)));
                }
                tUVar.Ry(arrayList2);
            }
            ry.Ry(tUVar);
        }
        if (ry.ISU()) {
            return ry;
        }
        return null;
    }
}
