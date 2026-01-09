package com.bytedance.adsdk.Ry;

import com.bytedance.adsdk.ugeno.zJ.Ry;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class Ry implements com.bytedance.adsdk.ugeno.zJ.Ry {

    /* renamed from: com.bytedance.adsdk.Ry.Ry$Ry  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    static class C0169Ry implements Ry.InterfaceC0186Ry {
        private com.bytedance.adsdk.Ry.tU.Ry Ry;
        private String tU;

        private C0169Ry(String str) {
            this.tU = str;
            this.Ry = com.bytedance.adsdk.Ry.tU.Ry.Ry(str);
        }

        public static C0169Ry Ry(String str) {
            return new C0169Ry(str);
        }

        @Override // com.bytedance.adsdk.ugeno.zJ.Ry.InterfaceC0186Ry
        public Object Ry(JSONObject jSONObject) {
            com.bytedance.adsdk.Ry.tU.Ry ry = this.Ry;
            if (ry == null) {
                return this.tU;
            }
            Object Ry = ry.Ry(jSONObject);
            if (Ry instanceof String) {
                return Ry;
            }
            if (Ry instanceof com.bytedance.adsdk.Ry.tU.Ry.Ry) {
                return String.valueOf(ISU.Ry((com.bytedance.adsdk.Ry.tU.Ry.Ry) Ry));
            }
            return String.valueOf(Ry);
        }
    }

    @Override // com.bytedance.adsdk.ugeno.zJ.Ry
    public Ry.InterfaceC0186Ry Ry(String str) {
        return C0169Ry.Ry(str);
    }
}
