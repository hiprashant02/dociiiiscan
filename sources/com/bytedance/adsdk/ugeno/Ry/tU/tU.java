package com.bytedance.adsdk.ugeno.Ry.tU;

import android.animation.FloatEvaluator;
import android.animation.Keyframe;
import android.animation.TypeEvaluator;
import android.content.Context;
import com.bytedance.adsdk.ugeno.ISU.jC;
import java.util.TreeMap;
/* loaded from: classes.dex */
public class tU extends Ry {

    /* renamed from: com.bytedance.adsdk.ugeno.Ry.tU.tU$1  reason: invalid class name */
    /* loaded from: classes.dex */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] Ry;

        static {
            int[] iArr = new int[com.bytedance.adsdk.ugeno.Ry.LbE.values().length];
            Ry = iArr;
            try {
                iArr[com.bytedance.adsdk.ugeno.Ry.LbE.TRANSLATE_X.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                Ry[com.bytedance.adsdk.ugeno.Ry.LbE.TRANSLATE_Y.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                Ry[com.bytedance.adsdk.ugeno.Ry.LbE.SCALE_X.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                Ry[com.bytedance.adsdk.ugeno.Ry.LbE.SCALE_Y.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                Ry[com.bytedance.adsdk.ugeno.Ry.LbE.ROTATE_X.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                Ry[com.bytedance.adsdk.ugeno.Ry.LbE.ROTATE_Y.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                Ry[com.bytedance.adsdk.ugeno.Ry.LbE.ROTATE_Z.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                Ry[com.bytedance.adsdk.ugeno.Ry.LbE.ALPHA.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                Ry[com.bytedance.adsdk.ugeno.Ry.LbE.BORDER_RADIUS.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
        }
    }

    public tU(Context context, com.bytedance.adsdk.ugeno.tU.zJ zJVar, String str, TreeMap<Float, String> treeMap) {
        super(context, zJVar, str, treeMap);
    }

    @Override // com.bytedance.adsdk.ugeno.Ry.tU.Ry
    public TypeEvaluator KN() {
        return new FloatEvaluator();
    }

    @Override // com.bytedance.adsdk.ugeno.Ry.tU.Ry
    public void Ry(float f10, String str) {
        float Ry;
        if (!this.tU.startsWith(com.bytedance.adsdk.ugeno.Ry.LbE.TRANSLATE.Ry()) && this.LbE != com.bytedance.adsdk.ugeno.Ry.LbE.BORDER_RADIUS) {
            Ry = com.bytedance.adsdk.ugeno.ISU.zJ.Ry(str, 0.0f);
        } else {
            Ry = jC.Ry(this.Ry, com.bytedance.adsdk.ugeno.ISU.zJ.Ry(str, 0.0f));
        }
        this.QlQ.add(Keyframe.ofFloat(f10, Ry));
    }

    @Override // com.bytedance.adsdk.ugeno.Ry.tU.Ry
    public void tU() {
        float AC;
        switch (AnonymousClass1.Ry[this.LbE.ordinal()]) {
            case 1:
                AC = this.ISU.AC();
                break;
            case 2:
                AC = this.ISU.yN();
                break;
            case 3:
                AC = this.ISU.fzd();
                break;
            case 4:
                AC = this.ISU.kj();
                break;
            case 5:
                AC = this.ISU.pjf();
                break;
            case 6:
                AC = this.ISU.FtF();
                break;
            case 7:
                AC = this.ISU.ACI();
                break;
            case 8:
                AC = this.ISU.vv();
                break;
            case 9:
                AC = this.ISU.ri();
                break;
            default:
                AC = 0.0f;
                break;
        }
        this.QlQ.add(Keyframe.ofFloat(0.0f, AC));
    }
}
