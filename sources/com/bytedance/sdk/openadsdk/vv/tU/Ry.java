package com.bytedance.sdk.openadsdk.vv.tU;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class Ry {
    private String Ry;
    private List<C0264Ry> tU;
    private List<C0264Ry> zJ;

    /* renamed from: com.bytedance.sdk.openadsdk.vv.tU.Ry$Ry  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0264Ry {
        private String Ry;
        private String tU;
        private int zJ;

        public boolean equals(Object obj) {
            String str;
            if (obj instanceof C0264Ry) {
                String str2 = this.Ry;
                if (str2 != null) {
                    C0264Ry c0264Ry = (C0264Ry) obj;
                    if (str2.equals(c0264Ry.Ry) && (str = this.tU) != null && str.equals(c0264Ry.tU)) {
                        return true;
                    }
                }
                return false;
            }
            return super.equals(obj);
        }

        public static C0264Ry Ry(JSONObject jSONObject) {
            if (jSONObject == null) {
                return null;
            }
            C0264Ry c0264Ry = new C0264Ry();
            c0264Ry.Ry = jSONObject.optString("url");
            c0264Ry.tU = jSONObject.optString("md5");
            c0264Ry.zJ = jSONObject.optInt("type");
            return c0264Ry;
        }

        public String Ry() {
            return this.Ry;
        }
    }

    public void Ry(String str) {
        this.Ry = str;
    }

    public void tU(List<C0264Ry> list) {
        this.zJ = list;
    }

    public List<C0264Ry> zJ() {
        return this.zJ;
    }

    public void Ry(List<C0264Ry> list) {
        this.tU = list;
    }

    public List<C0264Ry> tU() {
        return this.tU;
    }

    public static Ry tU(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            Ry ry = new Ry();
            ry.Ry(jSONObject.optString("version"));
            JSONArray optJSONArray = jSONObject.optJSONArray("resources");
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            if (optJSONArray != null && optJSONArray.length() > 0) {
                for (int i10 = 0; i10 < optJSONArray.length(); i10++) {
                    C0264Ry Ry = C0264Ry.Ry(optJSONArray.optJSONObject(i10));
                    if (Ry != null) {
                        if (Ry.zJ != 1) {
                            if (Ry.zJ == 2 && arrayList2.size() < 10) {
                                arrayList2.add(Ry);
                            }
                        } else {
                            arrayList.add(Ry);
                        }
                    }
                }
            }
            ry.Ry(arrayList);
            ry.tU(arrayList2);
            return ry;
        } catch (JSONException unused) {
            return null;
        }
    }

    public String Ry() {
        return this.Ry;
    }
}
