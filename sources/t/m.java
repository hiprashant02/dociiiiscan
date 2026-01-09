package t;

import android.graphics.PointF;
import androidx.camera.camera2.internal.compat.quirk.AfRegionFlipHorizontallyQuirk;
import androidx.camera.core.impl.v1;
import androidx.camera.core.r1;
/* compiled from: MeteringRegionCorrection.java */
/* loaded from: classes.dex */
public class m {

    /* renamed from: a  reason: collision with root package name */
    private final v1 f52752a;

    public m(v1 v1Var) {
        this.f52752a = v1Var;
    }

    public PointF a(r1 r1Var, int i10) {
        if (i10 == 1 && this.f52752a.a(AfRegionFlipHorizontallyQuirk.class)) {
            return new PointF(1.0f - r1Var.c(), r1Var.d());
        }
        return new PointF(r1Var.c(), r1Var.d());
    }
}
