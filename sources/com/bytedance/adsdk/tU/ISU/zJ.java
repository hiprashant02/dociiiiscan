package com.bytedance.adsdk.tU.ISU;
/* loaded from: classes.dex */
public class zJ {
    private float Ry;
    private float tU;

    public zJ(float f10, float f11) {
        this.Ry = f10;
        this.tU = f11;
    }

    public float Ry() {
        return this.Ry;
    }

    public float tU() {
        return this.tU;
    }

    public String toString() {
        return Ry() + "x" + tU();
    }

    public void Ry(float f10, float f11) {
        this.Ry = f10;
        this.tU = f11;
    }

    public boolean tU(float f10, float f11) {
        return this.Ry == f10 && this.tU == f11;
    }

    public zJ() {
        this(1.0f, 1.0f);
    }
}
