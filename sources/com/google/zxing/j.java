package com.google.zxing;
/* compiled from: ResultPoint.java */
/* loaded from: classes2.dex */
public class j {

    /* renamed from: a  reason: collision with root package name */
    private final float f20389a;

    /* renamed from: b  reason: collision with root package name */
    private final float f20390b;

    public j(float f10, float f11) {
        this.f20389a = f10;
        this.f20390b = f11;
    }

    private static float a(j jVar, j jVar2, j jVar3) {
        float f10 = jVar2.f20389a;
        float f11 = jVar2.f20390b;
        return ((jVar3.f20389a - f10) * (jVar.f20390b - f11)) - ((jVar3.f20390b - f11) * (jVar.f20389a - f10));
    }

    public static float b(j jVar, j jVar2) {
        return ie.a.a(jVar.f20389a, jVar.f20390b, jVar2.f20389a, jVar2.f20390b);
    }

    public static void e(j[] jVarArr) {
        j jVar;
        j jVar2;
        j jVar3;
        float b10 = b(jVarArr[0], jVarArr[1]);
        float b11 = b(jVarArr[1], jVarArr[2]);
        float b12 = b(jVarArr[0], jVarArr[2]);
        if (b11 >= b10 && b11 >= b12) {
            jVar = jVarArr[0];
            jVar2 = jVarArr[1];
            jVar3 = jVarArr[2];
        } else if (b12 >= b11 && b12 >= b10) {
            jVar = jVarArr[1];
            jVar2 = jVarArr[0];
            jVar3 = jVarArr[2];
        } else {
            jVar = jVarArr[2];
            jVar2 = jVarArr[0];
            jVar3 = jVarArr[1];
        }
        if (a(jVar2, jVar, jVar3) < 0.0f) {
            j jVar4 = jVar3;
            jVar3 = jVar2;
            jVar2 = jVar4;
        }
        jVarArr[0] = jVar2;
        jVarArr[1] = jVar;
        jVarArr[2] = jVar3;
    }

    public final float c() {
        return this.f20389a;
    }

    public final float d() {
        return this.f20390b;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof j) {
            j jVar = (j) obj;
            if (this.f20389a == jVar.f20389a && this.f20390b == jVar.f20390b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (Float.floatToIntBits(this.f20389a) * 31) + Float.floatToIntBits(this.f20390b);
    }

    public final String toString() {
        return "(" + this.f20389a + ',' + this.f20390b + ')';
    }
}
