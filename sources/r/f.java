package r;

import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.params.DynamicRangeProfiles;
import android.os.Build;
import java.util.Set;
/* compiled from: DynamicRangesCompat.java */
/* loaded from: classes.dex */
public final class f {

    /* renamed from: a  reason: collision with root package name */
    private final a f51250a;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DynamicRangesCompat.java */
    /* loaded from: classes.dex */
    public interface a {
        DynamicRangeProfiles a();

        Set<androidx.camera.core.b0> b(androidx.camera.core.b0 b0Var);

        Set<androidx.camera.core.b0> c();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public f(a aVar) {
        this.f51250a = aVar;
    }

    public static f a(q.c0 c0Var) {
        f fVar;
        CameraCharacteristics.Key key;
        if (Build.VERSION.SDK_INT >= 33) {
            key = CameraCharacteristics.REQUEST_AVAILABLE_DYNAMIC_RANGE_PROFILES;
            fVar = e(e.a(c0Var.a(key)));
        } else {
            fVar = null;
        }
        if (fVar == null) {
            return i.f51261a;
        }
        return fVar;
    }

    public static f e(DynamicRangeProfiles dynamicRangeProfiles) {
        boolean z10;
        if (dynamicRangeProfiles == null) {
            return null;
        }
        if (Build.VERSION.SDK_INT >= 33) {
            z10 = true;
        } else {
            z10 = false;
        }
        androidx.core.util.i.j(z10, "DynamicRangeProfiles can only be converted to DynamicRangesCompat on API 33 or higher.");
        return new f(new h(dynamicRangeProfiles));
    }

    public Set<androidx.camera.core.b0> b(androidx.camera.core.b0 b0Var) {
        return this.f51250a.b(b0Var);
    }

    public Set<androidx.camera.core.b0> c() {
        return this.f51250a.c();
    }

    public DynamicRangeProfiles d() {
        boolean z10;
        if (Build.VERSION.SDK_INT >= 33) {
            z10 = true;
        } else {
            z10 = false;
        }
        androidx.core.util.i.j(z10, "DynamicRangesCompat can only be converted to DynamicRangeProfiles on API 33 or higher.");
        return this.f51250a.a();
    }
}
