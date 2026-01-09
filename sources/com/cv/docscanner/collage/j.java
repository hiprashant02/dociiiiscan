package com.cv.docscanner.collage;

import android.graphics.PointF;
/* compiled from: Vector2D.java */
/* loaded from: classes2.dex */
public class j extends PointF {
    public j() {
    }

    public static float a(j jVar, j jVar2) {
        jVar.e();
        jVar2.e();
        return (float) ((Math.atan2(((PointF) jVar2).y, ((PointF) jVar2).x) - Math.atan2(((PointF) jVar).y, ((PointF) jVar).x)) * 57.29577951308232d);
    }

    public void e() {
        float f10 = ((PointF) this).x;
        float f11 = ((PointF) this).y;
        float sqrt = (float) Math.sqrt((f10 * f10) + (f11 * f11));
        ((PointF) this).x /= sqrt;
        ((PointF) this).y /= sqrt;
    }

    public j(float f10, float f11) {
        super(f10, f11);
    }
}
