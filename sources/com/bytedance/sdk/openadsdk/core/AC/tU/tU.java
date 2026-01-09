package com.bytedance.sdk.openadsdk.core.AC.tU;

import com.bytedance.sdk.openadsdk.core.AC.tU.zJ;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class tU extends zJ implements Comparable<tU> {
    private final float Ry;

    /* loaded from: classes.dex */
    public static class Ry {
        private final String Ry;
        private final float tU;
        private zJ.EnumC0229zJ zJ = zJ.EnumC0229zJ.TRACKING_URL;
        private boolean LbE = false;

        public Ry(String str, float f10) {
            this.Ry = str;
            this.tU = f10;
        }

        public tU Ry() {
            return new tU(this.tU, this.Ry, this.zJ, Boolean.valueOf(this.LbE));
        }
    }

    public boolean Ry(float f10) {
        return this.Ry <= f10 && !QlQ();
    }

    @Override // com.bytedance.sdk.openadsdk.core.AC.tU.zJ
    public void j_() {
        super.j_();
    }

    public JSONObject tU() {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("content", zJ());
        jSONObject.put("trackingFraction", this.Ry);
        return jSONObject;
    }

    private tU(float f10, String str, zJ.EnumC0229zJ enumC0229zJ, Boolean bool) {
        super(str, enumC0229zJ, bool);
        this.Ry = f10;
    }

    @Override // java.lang.Comparable
    /* renamed from: Ry */
    public int compareTo(tU tUVar) {
        if (tUVar != null) {
            float f10 = this.Ry;
            float f11 = tUVar.Ry;
            if (f10 > f11) {
                return 1;
            }
            return f10 < f11 ? -1 : 0;
        }
        return 1;
    }
}
