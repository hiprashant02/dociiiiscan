package u0;

import android.view.View;
import r0.f;
/* compiled from: ViewTimeCycle.java */
/* loaded from: classes.dex */
public abstract class d extends f {

    /* compiled from: ViewTimeCycle.java */
    /* loaded from: classes.dex */
    public static class a extends d {
        @Override // u0.d
        public boolean b(View view, float f10, long j10, r0.c cVar) {
            return this.f51306h;
        }

        public boolean c(View view, r0.c cVar, float f10, long j10, double d10, double d11) {
            view.setRotation(a(f10, j10, view, cVar) + ((float) Math.toDegrees(Math.atan2(d11, d10))));
            return this.f51306h;
        }
    }

    public float a(float f10, long j10, View view, r0.c cVar) {
        this.f51299a.c(f10, this.f51305g);
        float[] fArr = this.f51305g;
        float f11 = fArr[1];
        if (f11 == 0.0f) {
            this.f51306h = false;
            return fArr[2];
        } else if (Float.isNaN(this.f51308j)) {
            throw null;
        } else {
            this.f51308j = (float) ((this.f51308j + (((j10 - this.f51307i) * 1.0E-9d) * f11)) % 1.0d);
            throw null;
        }
    }

    public abstract boolean b(View view, float f10, long j10, r0.c cVar);
}
