package d0;

import android.media.MediaCodec;
import androidx.camera.core.impl.DeferrableSurface;
import androidx.camera.core.impl.SessionConfig;
import androidx.camera.core.internal.compat.quirk.SurfaceOrderQuirk;
import androidx.camera.core.z1;
import java.util.Collections;
import java.util.List;
/* compiled from: SurfaceSorter.java */
/* loaded from: classes.dex */
public class f {

    /* renamed from: a  reason: collision with root package name */
    private final boolean f41267a;

    public f() {
        boolean z10;
        if (androidx.camera.core.internal.compat.quirk.a.b(SurfaceOrderQuirk.class) != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        this.f41267a = z10;
    }

    private int b(DeferrableSurface deferrableSurface) {
        if (deferrableSurface.g() == MediaCodec.class) {
            return 2;
        }
        if (deferrableSurface.g() == z1.class) {
            return 0;
        }
        return 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ int c(SessionConfig.f fVar, SessionConfig.f fVar2) {
        return b(fVar.f()) - b(fVar2.f());
    }

    public void d(List<SessionConfig.f> list) {
        if (!this.f41267a) {
            return;
        }
        Collections.sort(list, new e(this));
    }
}
