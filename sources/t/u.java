package t;

import android.util.Size;
import androidx.camera.camera2.internal.compat.quirk.ExtraCroppingQuirk;
import androidx.camera.core.impl.SurfaceConfig;
import java.util.ArrayList;
import java.util.List;
/* compiled from: ResolutionCorrector.java */
/* loaded from: classes.dex */
public class u {

    /* renamed from: a  reason: collision with root package name */
    private final ExtraCroppingQuirk f52767a;

    public u() {
        this((ExtraCroppingQuirk) androidx.camera.camera2.internal.compat.quirk.b.b(ExtraCroppingQuirk.class));
    }

    public List<Size> a(SurfaceConfig.ConfigType configType, List<Size> list) {
        ExtraCroppingQuirk extraCroppingQuirk = this.f52767a;
        if (extraCroppingQuirk == null) {
            return list;
        }
        Size c10 = extraCroppingQuirk.c(configType);
        if (c10 == null) {
            return list;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(c10);
        for (Size size : list) {
            if (!size.equals(c10)) {
                arrayList.add(size);
            }
        }
        return arrayList;
    }

    u(ExtraCroppingQuirk extraCroppingQuirk) {
        this.f52767a = extraCroppingQuirk;
    }
}
