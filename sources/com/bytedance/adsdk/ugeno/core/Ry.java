package com.bytedance.adsdk.ugeno.core;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class Ry {
    private String KN;
    private long LbE;
    private long QlQ;
    private String Ry;
    private float tU;
    private List<C0180Ry> zJ;

    /* renamed from: com.bytedance.adsdk.ugeno.core.Ry$Ry  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0180Ry {
        private String BOt;
        private float ISU;
        private float KN;
        private long LbE;
        private String QM;
        private String QlQ;
        private long Ry;
        private float[] jC;
        private float tU;
        private String zJ;

        public String BOt() {
            return this.BOt;
        }

        public float ISU() {
            return this.ISU;
        }

        public float KN() {
            return this.KN;
        }

        public long LbE() {
            return this.LbE;
        }

        public String QM() {
            return this.QM;
        }

        public String QlQ() {
            return this.QlQ;
        }

        public long Ry() {
            return this.Ry;
        }

        public float[] jC() {
            return this.jC;
        }

        public float tU() {
            return this.tU;
        }

        public String zJ() {
            return this.zJ;
        }

        public void LbE(String str) {
            this.QM = str;
        }

        public void Ry(long j10) {
            this.Ry = j10;
        }

        public void tU(long j10) {
            this.LbE = j10;
        }

        public void zJ(float f10) {
            this.ISU = f10;
        }

        public void Ry(float f10) {
            this.tU = f10;
        }

        public void tU(String str) {
            this.QlQ = str;
        }

        public void zJ(String str) {
            this.BOt = str;
        }

        public void Ry(String str) {
            this.zJ = str;
        }

        public void tU(float f10) {
            this.KN = f10;
        }

        public void Ry(float[] fArr) {
            this.jC = fArr;
        }

        public static C0180Ry Ry(JSONObject jSONObject, com.bytedance.adsdk.ugeno.tU.zJ zJVar) {
            if (jSONObject == null) {
                return null;
            }
            C0180Ry c0180Ry = new C0180Ry();
            c0180Ry.Ry(jSONObject.optLong(IronSourceConstants.EVENTS_DURATION));
            String optString = jSONObject.optString("loop");
            if (TextUtils.equals("infinite", optString)) {
                c0180Ry.Ry(-1.0f);
            } else {
                try {
                    c0180Ry.Ry(Float.parseFloat(optString));
                } catch (NumberFormatException unused) {
                    c0180Ry.Ry(0.0f);
                }
            }
            c0180Ry.Ry(jSONObject.optString("loopMode"));
            c0180Ry.tU(jSONObject.optString("type"));
            if (TextUtils.equals(c0180Ry.QlQ(), "ripple")) {
                c0180Ry.zJ(jSONObject.optString("rippleColor"));
            }
            View QM = zJVar.QM();
            Context context = QM != null ? QM.getContext() : null;
            if (TextUtils.equals(c0180Ry.QlQ(), "backgroundColor")) {
                String Ry = com.bytedance.adsdk.ugeno.zJ.tU.Ry(jSONObject.optString("valueTo"), zJVar.BOt());
                int Ry2 = com.bytedance.adsdk.ugeno.ISU.Ry.Ry(jSONObject.optString("valueFrom"));
                int Ry3 = com.bytedance.adsdk.ugeno.ISU.Ry.Ry(Ry);
                c0180Ry.tU(Ry2);
                c0180Ry.zJ(Ry3);
            } else if ((TextUtils.equals(c0180Ry.QlQ(), "translateX") || TextUtils.equals(c0180Ry.QlQ(), "translateY")) && context != null) {
                try {
                    float Ry4 = com.bytedance.adsdk.ugeno.ISU.jC.Ry(context, (float) jSONObject.optDouble("valueFrom"));
                    float Ry5 = com.bytedance.adsdk.ugeno.ISU.jC.Ry(context, (float) jSONObject.optDouble("valueTo"));
                    c0180Ry.tU(Ry4);
                    c0180Ry.zJ(Ry5);
                } catch (Exception unused2) {
                    Log.e("animation", "animation ");
                }
            } else {
                c0180Ry.tU((float) jSONObject.optDouble("valueFrom"));
                c0180Ry.zJ((float) jSONObject.optDouble("valueTo"));
            }
            c0180Ry.LbE(jSONObject.optString("interpolator"));
            String Ry6 = com.bytedance.adsdk.ugeno.zJ.tU.Ry(jSONObject.optString("startDelay"), zJVar.BOt());
            Log.d("TAG", "createAnimationModel: ");
            c0180Ry.tU(com.bytedance.adsdk.ugeno.ISU.zJ.Ry(Ry6, 0L));
            JSONArray optJSONArray = jSONObject.optJSONArray("values");
            if (optJSONArray != null && optJSONArray.length() > 0) {
                float[] fArr = new float[optJSONArray.length()];
                int i10 = 0;
                if ((TextUtils.equals(c0180Ry.QlQ(), "translateX") || TextUtils.equals(c0180Ry.QlQ(), "translateY")) && context != null) {
                    while (i10 < optJSONArray.length()) {
                        fArr[i10] = com.bytedance.adsdk.ugeno.ISU.jC.Ry(context, (float) Ry.Ry(optJSONArray.optString(i10), zJVar.BOt()));
                        i10++;
                    }
                } else {
                    while (i10 < optJSONArray.length()) {
                        fArr[i10] = (float) Ry.Ry(optJSONArray.optString(i10), zJVar.BOt());
                        i10++;
                    }
                }
                c0180Ry.Ry(fArr);
            }
            return c0180Ry;
        }
    }

    public String KN() {
        return this.KN;
    }

    public long LbE() {
        return this.LbE;
    }

    public long QlQ() {
        return this.QlQ;
    }

    public String Ry() {
        return this.Ry;
    }

    public float tU() {
        return this.tU;
    }

    public List<C0180Ry> zJ() {
        return this.zJ;
    }

    public void Ry(String str) {
        this.Ry = str;
    }

    public void tU(long j10) {
        this.QlQ = j10;
    }

    public void Ry(float f10) {
        this.tU = f10;
    }

    public void tU(String str) {
        this.KN = str;
    }

    public void Ry(List<C0180Ry> list) {
        this.zJ = list;
    }

    public void Ry(long j10) {
        this.LbE = j10;
    }

    public static Ry Ry(String str, com.bytedance.adsdk.ugeno.tU.zJ zJVar) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            return Ry(new JSONObject(str), zJVar);
        } catch (JSONException unused) {
            return null;
        }
    }

    public static Ry Ry(JSONObject jSONObject, com.bytedance.adsdk.ugeno.tU.zJ zJVar) {
        return Ry(jSONObject, null, zJVar);
    }

    public static Ry Ry(JSONObject jSONObject, JSONObject jSONObject2, com.bytedance.adsdk.ugeno.tU.zJ zJVar) {
        if (jSONObject == null) {
            return null;
        }
        Ry ry = new Ry();
        ry.Ry(jSONObject.optString("ordering"));
        String optString = jSONObject.optString("loop");
        if (TextUtils.equals("infinite", optString)) {
            ry.Ry(-1.0f);
        } else {
            try {
                ry.Ry(Float.parseFloat(optString));
            } catch (NumberFormatException unused) {
                ry.Ry(0.0f);
            }
        }
        ry.Ry(jSONObject.optLong(IronSourceConstants.EVENTS_DURATION, 0L));
        ry.tU(com.bytedance.adsdk.ugeno.ISU.zJ.Ry(com.bytedance.adsdk.ugeno.zJ.tU.Ry(jSONObject.optString("startDelay"), zJVar.BOt()), 0L));
        ry.tU(jSONObject.optString("loopMode"));
        JSONArray optJSONArray = jSONObject.optJSONArray("animators");
        if (optJSONArray != null) {
            ArrayList arrayList = new ArrayList();
            for (int i10 = 0; i10 < optJSONArray.length(); i10++) {
                JSONObject optJSONObject = optJSONArray.optJSONObject(i10);
                if (jSONObject2 != null) {
                    com.bytedance.adsdk.ugeno.ISU.tU.Ry(jSONObject2, optJSONObject);
                }
                arrayList.add(C0180Ry.Ry(optJSONObject, zJVar));
            }
            ry.Ry(arrayList);
        }
        return ry;
    }

    public static double Ry(Object obj, JSONObject jSONObject) {
        if (obj instanceof String) {
            return com.bytedance.adsdk.ugeno.ISU.zJ.Ry(com.bytedance.adsdk.ugeno.zJ.tU.Ry((String) obj, jSONObject), 0.0d);
        }
        if (obj instanceof Double) {
            return ((Double) obj).doubleValue();
        }
        if (obj instanceof Long) {
            return ((Double) obj).doubleValue();
        }
        if (obj instanceof Integer) {
            return ((Double) obj).doubleValue();
        }
        return 0.0d;
    }
}
