package com.bytedance.adsdk.tU.zJ;

import android.graphics.PointF;
import com.bytedance.component.sdk.annotation.RestrictTo;
@RestrictTo({RestrictTo.Scope.LIBRARY})
/* loaded from: classes.dex */
public class Ry {
    private final PointF Ry;
    private final PointF tU;
    private final PointF zJ;

    public Ry() {
        this.Ry = new PointF();
        this.tU = new PointF();
        this.zJ = new PointF();
    }

    public void Ry(float f10, float f11) {
        this.Ry.set(f10, f11);
    }

    public void tU(float f10, float f11) {
        this.tU.set(f10, f11);
    }

    public String toString() {
        return String.format("v=%.2f,%.2f cp1=%.2f,%.2f cp2=%.2f,%.2f", Float.valueOf(this.zJ.x), Float.valueOf(this.zJ.y), Float.valueOf(this.Ry.x), Float.valueOf(this.Ry.y), Float.valueOf(this.tU.x), Float.valueOf(this.tU.y));
    }

    public void zJ(float f10, float f11) {
        this.zJ.set(f10, f11);
    }

    public PointF Ry() {
        return this.Ry;
    }

    public PointF tU() {
        return this.tU;
    }

    public PointF zJ() {
        return this.zJ;
    }

    public Ry(PointF pointF, PointF pointF2, PointF pointF3) {
        this.Ry = pointF;
        this.tU = pointF2;
        this.zJ = pointF3;
    }
}
