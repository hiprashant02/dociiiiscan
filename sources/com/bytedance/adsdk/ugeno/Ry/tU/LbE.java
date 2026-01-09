package com.bytedance.adsdk.ugeno.Ry.tU;

import android.animation.FloatEvaluator;
import android.animation.Keyframe;
import android.animation.PropertyValuesHolder;
import android.animation.TypeEvaluator;
import android.content.Context;
import android.text.TextUtils;
import com.bytedance.adsdk.ugeno.ISU.jC;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
/* loaded from: classes.dex */
public class LbE extends Ry {
    private List<Keyframe> jC;

    /* renamed from: com.bytedance.adsdk.ugeno.Ry.tU.LbE$1  reason: invalid class name */
    /* loaded from: classes.dex */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] Ry;

        static {
            int[] iArr = new int[com.bytedance.adsdk.ugeno.Ry.LbE.values().length];
            Ry = iArr;
            try {
                iArr[com.bytedance.adsdk.ugeno.Ry.LbE.TRANSLATE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                Ry[com.bytedance.adsdk.ugeno.Ry.LbE.SCALE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public LbE(Context context, com.bytedance.adsdk.ugeno.tU.zJ zJVar, String str, Map<Float, String> map) {
        super(context, zJVar, str, map);
        this.jC = new ArrayList();
    }

    @Override // com.bytedance.adsdk.ugeno.Ry.tU.Ry
    public TypeEvaluator KN() {
        return new FloatEvaluator();
    }

    @Override // com.bytedance.adsdk.ugeno.Ry.tU.Ry
    public List<PropertyValuesHolder> QlQ() {
        String tU = this.LbE.tU();
        LbE();
        PropertyValuesHolder ofKeyframe = PropertyValuesHolder.ofKeyframe(tU + "X", (Keyframe[]) this.QlQ.toArray(new Keyframe[0]));
        this.KN.add(ofKeyframe);
        PropertyValuesHolder ofKeyframe2 = PropertyValuesHolder.ofKeyframe(tU + "Y", (Keyframe[]) this.jC.toArray(new Keyframe[0]));
        this.KN.add(ofKeyframe2);
        TypeEvaluator KN = KN();
        if (KN != null) {
            ofKeyframe.setEvaluator(KN);
            ofKeyframe2.setEvaluator(KN);
        }
        return this.KN;
    }

    @Override // com.bytedance.adsdk.ugeno.Ry.tU.Ry
    public void Ry(float f10, String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            JSONArray jSONArray = new JSONArray(str);
            if (jSONArray.length() != 2) {
                return;
            }
            float optDouble = (float) jSONArray.optDouble(0);
            float optDouble2 = (float) jSONArray.optDouble(1);
            if (this.LbE == com.bytedance.adsdk.ugeno.Ry.LbE.TRANSLATE) {
                optDouble = jC.Ry(this.Ry, optDouble);
                optDouble2 = jC.Ry(this.Ry, optDouble2);
            }
            this.QlQ.add(Keyframe.ofFloat(f10, optDouble));
            this.jC.add(Keyframe.ofFloat(f10, optDouble2));
        } catch (JSONException unused) {
        }
    }

    @Override // com.bytedance.adsdk.ugeno.Ry.tU.Ry
    public void tU() {
        Keyframe ofFloat;
        Keyframe ofFloat2;
        int i10 = AnonymousClass1.Ry[this.LbE.ordinal()];
        if (i10 != 1) {
            if (i10 != 2) {
                ofFloat = null;
                ofFloat2 = null;
            } else {
                ofFloat = Keyframe.ofFloat(0.0f, this.ISU.fzd());
                ofFloat2 = Keyframe.ofFloat(0.0f, this.ISU.kj());
            }
        } else {
            ofFloat = Keyframe.ofFloat(0.0f, this.ISU.AC());
            ofFloat2 = Keyframe.ofFloat(0.0f, this.ISU.yN());
        }
        if (ofFloat != null) {
            this.QlQ.add(ofFloat);
        }
        if (ofFloat2 != null) {
            this.jC.add(ofFloat2);
        }
    }
}
