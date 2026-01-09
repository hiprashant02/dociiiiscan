package u0;

import android.view.View;
/* compiled from: ViewOscillator.java */
/* loaded from: classes.dex */
public abstract class b extends r0.d {
    public abstract void b(View view, float f10);

    /* compiled from: ViewOscillator.java */
    /* loaded from: classes.dex */
    public static class a extends b {
        public void c(View view, float f10, double d10, double d11) {
            view.setRotation(a(f10) + ((float) Math.toDegrees(Math.atan2(d11, d10))));
        }

        @Override // u0.b
        public void b(View view, float f10) {
        }
    }
}
