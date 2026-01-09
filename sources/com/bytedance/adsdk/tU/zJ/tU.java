package com.bytedance.adsdk.tU.zJ;

import android.graphics.PointF;
import com.bytedance.component.sdk.annotation.ColorInt;
import com.bytedance.component.sdk.annotation.RestrictTo;
@RestrictTo({RestrictTo.Scope.LIBRARY})
/* loaded from: classes.dex */
public class tU {
    public PointF AC;
    public float BOt;
    public float ISU;
    public float KN;
    public Ry LbE;
    @ColorInt
    public int QM;
    public int QlQ;
    public String Ry;
    @ColorInt
    public int jC;
    public boolean jOT;
    public String tU;
    public PointF yN;
    public float zJ;

    /* loaded from: classes.dex */
    public enum Ry {
        LEFT_ALIGN,
        RIGHT_ALIGN,
        CENTER
    }

    public tU(String str, String str2, float f10, Ry ry, int i10, float f11, float f12, @ColorInt int i11, @ColorInt int i12, float f13, boolean z10, PointF pointF, PointF pointF2) {
        Ry(str, str2, f10, ry, i10, f11, f12, i11, i12, f13, z10, pointF, pointF2);
    }

    public void Ry(String str, String str2, float f10, Ry ry, int i10, float f11, float f12, @ColorInt int i11, @ColorInt int i12, float f13, boolean z10, PointF pointF, PointF pointF2) {
        this.Ry = str;
        this.tU = str2;
        this.zJ = f10;
        this.LbE = ry;
        this.QlQ = i10;
        this.KN = f11;
        this.ISU = f12;
        this.jC = i11;
        this.QM = i12;
        this.BOt = f13;
        this.jOT = z10;
        this.AC = pointF;
        this.yN = pointF2;
    }

    public int hashCode() {
        int hashCode = (((((int) ((((this.Ry.hashCode() * 31) + this.tU.hashCode()) * 31) + this.zJ)) * 31) + this.LbE.ordinal()) * 31) + this.QlQ;
        long floatToRawIntBits = Float.floatToRawIntBits(this.KN);
        return (((hashCode * 31) + ((int) (floatToRawIntBits ^ (floatToRawIntBits >>> 32)))) * 31) + this.jC;
    }

    public tU() {
    }
}
