package androidx.camera.extensions.internal.compat.quirk;

import androidx.camera.core.impl.q1;
import androidx.camera.core.impl.r1;
import java.util.ArrayList;
import java.util.List;
/* compiled from: DeviceQuirksLoader.java */
/* loaded from: classes.dex */
public class b {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static List<q1> a(r1 r1Var) {
        ArrayList arrayList = new ArrayList();
        if (r1Var.a(ExtensionDisabledQuirk.class, ExtensionDisabledQuirk.f())) {
            arrayList.add(new ExtensionDisabledQuirk());
        }
        if (r1Var.a(CrashWhenOnDisableTooSoon.class, CrashWhenOnDisableTooSoon.c())) {
            arrayList.add(new CrashWhenOnDisableTooSoon());
        }
        if (r1Var.a(GetAvailableKeysNeedsOnInit.class, GetAvailableKeysNeedsOnInit.c())) {
            arrayList.add(new GetAvailableKeysNeedsOnInit());
        }
        if (r1Var.a(CaptureOutputSurfaceOccupiedQuirk.class, CaptureOutputSurfaceOccupiedQuirk.c())) {
            arrayList.add(new CaptureOutputSurfaceOccupiedQuirk());
        }
        return arrayList;
    }
}
