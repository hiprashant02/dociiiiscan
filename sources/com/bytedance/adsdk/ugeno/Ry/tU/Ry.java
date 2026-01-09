package com.bytedance.adsdk.ugeno.Ry.tU;

import android.animation.Keyframe;
import android.animation.PropertyValuesHolder;
import android.animation.TypeEvaluator;
import android.content.Context;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
/* loaded from: classes.dex */
public abstract class Ry {
    protected com.bytedance.adsdk.ugeno.tU.zJ ISU;
    protected com.bytedance.adsdk.ugeno.Ry.LbE LbE;
    protected Context Ry;
    protected String tU;
    protected Map<Float, String> zJ;
    protected List<PropertyValuesHolder> KN = new ArrayList();
    protected List<Keyframe> QlQ = new ArrayList();

    public Ry(Context context, com.bytedance.adsdk.ugeno.tU.zJ zJVar, String str, Map<Float, String> map) {
        this.Ry = context;
        this.tU = str;
        this.zJ = map;
        this.LbE = com.bytedance.adsdk.ugeno.Ry.LbE.Ry(this.tU);
        this.ISU = zJVar;
    }

    public abstract TypeEvaluator KN();

    public void LbE() {
        Map<Float, String> map = this.zJ;
        if (map != null && map.size() > 0) {
            if (!Ry()) {
                tU();
            }
            for (Map.Entry<Float, String> entry : this.zJ.entrySet()) {
                if (entry != null) {
                    Ry(entry.getKey().floatValue() / 100.0f, entry.getValue());
                }
            }
            zJ();
        }
    }

    public List<PropertyValuesHolder> QlQ() {
        String tU = this.LbE.tU();
        LbE();
        PropertyValuesHolder ofKeyframe = PropertyValuesHolder.ofKeyframe(tU, (Keyframe[]) this.QlQ.toArray(new Keyframe[0]));
        TypeEvaluator KN = KN();
        if (KN != null) {
            ofKeyframe.setEvaluator(KN);
        }
        this.KN.add(ofKeyframe);
        return this.KN;
    }

    public abstract void Ry(float f10, String str);

    public boolean Ry() {
        Map<Float, String> map = this.zJ;
        if (map == null || map.size() <= 0) {
            return false;
        }
        return this.zJ.containsKey(Float.valueOf(0.0f));
    }

    public abstract void tU();

    public void zJ() {
        Map<Float, String> map = this.zJ;
        if (map != null && map.size() > 0) {
            Map<Float, String> map2 = this.zJ;
            if (map2 instanceof TreeMap) {
                float floatValue = ((Float) ((TreeMap) map2).lastKey()).floatValue();
                if (floatValue != 100.0f) {
                    Ry(100.0f, this.zJ.get(Float.valueOf(floatValue)));
                }
            }
        }
    }
}
