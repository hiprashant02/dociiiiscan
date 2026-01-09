package t;

import android.util.Size;
import androidx.camera.camera2.internal.compat.quirk.ExtraCroppingQuirk;
import androidx.camera.core.impl.SurfaceConfig;
/* compiled from: MaxPreviewSize.java */
/* loaded from: classes.dex */
public class l {

    /* renamed from: a  reason: collision with root package name */
    private final ExtraCroppingQuirk f52751a;

    public l() {
        this((ExtraCroppingQuirk) androidx.camera.camera2.internal.compat.quirk.b.b(ExtraCroppingQuirk.class));
    }

    public Size a(Size size) {
        boolean z10;
        ExtraCroppingQuirk extraCroppingQuirk = this.f52751a;
        if (extraCroppingQuirk == null) {
            return size;
        }
        Size c10 = extraCroppingQuirk.c(SurfaceConfig.ConfigType.PRIV);
        if (c10 == null) {
            return size;
        }
        if (c10.getWidth() * c10.getHeight() > size.getWidth() * size.getHeight()) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            return c10;
        }
        return size;
    }

    l(ExtraCroppingQuirk extraCroppingQuirk) {
        this.f52751a = extraCroppingQuirk;
    }
}
