package androidx.camera.core.impl;

import android.util.Range;
import android.util.Size;
import androidx.camera.core.impl.UseCaseConfigFactory;
import androidx.camera.core.impl.f2;
import java.util.List;
/* compiled from: AttachedSurfaceInfo.java */
/* loaded from: classes.dex */
public abstract class a {
    public static a a(SurfaceConfig surfaceConfig, int i10, Size size, androidx.camera.core.b0 b0Var, List<UseCaseConfigFactory.CaptureType> list, Config config, Range<Integer> range) {
        return new b(surfaceConfig, i10, size, b0Var, list, config, range);
    }

    public abstract List<UseCaseConfigFactory.CaptureType> b();

    public abstract androidx.camera.core.b0 c();

    public abstract int d();

    public abstract Config e();

    public abstract Size f();

    public abstract SurfaceConfig g();

    public abstract Range<Integer> h();

    public f2 i(Config config) {
        f2.a d10 = f2.a(f()).b(c()).d(config);
        if (h() != null) {
            d10.c(h());
        }
        return d10.a();
    }
}
