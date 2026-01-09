package androidx.camera.view.internal.compat.quirk;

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
        if (r1Var.a(SurfaceViewStretchedQuirk.class, SurfaceViewStretchedQuirk.f())) {
            arrayList.add(new SurfaceViewStretchedQuirk());
        }
        if (r1Var.a(SurfaceViewNotCroppedByParentQuirk.class, SurfaceViewNotCroppedByParentQuirk.c())) {
            arrayList.add(new SurfaceViewNotCroppedByParentQuirk());
        }
        return arrayList;
    }
}
