package com.bytedance.adsdk.ugeno.Ry.Ry;

import android.animation.PropertyValuesHolder;
import android.graphics.Canvas;
import java.util.List;
import org.json.JSONObject;
/* loaded from: classes.dex */
public abstract class Ry {
    protected JSONObject Ry;
    protected com.bytedance.adsdk.ugeno.tU.zJ tU;
    private String zJ;

    /* renamed from: com.bytedance.adsdk.ugeno.Ry.Ry.Ry$Ry  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0179Ry {
        public static Ry Ry(com.bytedance.adsdk.ugeno.tU.zJ zJVar, JSONObject jSONObject) {
            if (zJVar == null || jSONObject == null) {
                return null;
            }
            String optString = jSONObject.optString("type");
            optString.hashCode();
            char c10 = 65535;
            switch (optString.hashCode()) {
                case -1881872635:
                    if (optString.equals("stretch")) {
                        c10 = 0;
                        break;
                    }
                    break;
                case -930826704:
                    if (optString.equals("ripple")) {
                        c10 = 1;
                        break;
                    }
                    break;
                case -920177947:
                    if (optString.equals("rub_in")) {
                        c10 = 2;
                        break;
                    }
                    break;
                case 109407595:
                    if (optString.equals("shine")) {
                        c10 = 3;
                        break;
                    }
                    break;
            }
            switch (c10) {
                case 0:
                    return new QlQ(zJVar, jSONObject);
                case 1:
                    return new tU(zJVar, jSONObject);
                case 2:
                    return new zJ(zJVar, jSONObject);
                case 3:
                    return new LbE(zJVar, jSONObject);
                default:
                    return null;
            }
        }
    }

    public Ry(com.bytedance.adsdk.ugeno.tU.zJ zJVar, JSONObject jSONObject) {
        this.Ry = jSONObject;
        this.tU = zJVar;
        Ry();
    }

    public String LbE() {
        return this.zJ;
    }

    public void Ry() {
        this.zJ = this.Ry.optString("type");
        tU();
    }

    public abstract void Ry(int i10, int i11);

    public abstract void Ry(Canvas canvas);

    public abstract void tU();

    public abstract List<PropertyValuesHolder> zJ();
}
