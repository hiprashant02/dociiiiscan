package com.bytedance.adsdk.ugeno.Ry.tU;

import android.animation.ArgbEvaluator;
import android.animation.IntEvaluator;
import android.animation.Keyframe;
import android.animation.TypeEvaluator;
import android.content.Context;
import java.util.TreeMap;
/* loaded from: classes.dex */
public class zJ extends Ry {
    public zJ(Context context, com.bytedance.adsdk.ugeno.tU.zJ zJVar, String str, TreeMap<Float, String> treeMap) {
        super(context, zJVar, str, treeMap);
    }

    @Override // com.bytedance.adsdk.ugeno.Ry.tU.Ry
    public TypeEvaluator KN() {
        if (this.LbE == com.bytedance.adsdk.ugeno.Ry.LbE.BACKGROUND_COLOR) {
            return new ArgbEvaluator();
        }
        return new IntEvaluator();
    }

    @Override // com.bytedance.adsdk.ugeno.Ry.tU.Ry
    public void Ry(float f10, String str) {
        Keyframe ofInt;
        if (this.LbE == com.bytedance.adsdk.ugeno.Ry.LbE.BACKGROUND_COLOR) {
            ofInt = Keyframe.ofInt(f10, com.bytedance.adsdk.ugeno.ISU.Ry.Ry(str));
        } else {
            ofInt = Keyframe.ofInt(f10, com.bytedance.adsdk.ugeno.ISU.zJ.Ry(str, 0));
        }
        this.QlQ.add(ofInt);
    }

    @Override // com.bytedance.adsdk.ugeno.Ry.tU.Ry
    public void tU() {
        if (this.LbE == com.bytedance.adsdk.ugeno.Ry.LbE.BACKGROUND_COLOR) {
            this.QlQ.add(Keyframe.ofInt(0.0f, this.ISU.uV()));
        }
    }
}
