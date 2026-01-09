package androidx.camera.core.impl;

import android.content.Context;
import android.util.Pair;
import android.util.Size;
import java.util.List;
import java.util.Map;
import java.util.Set;
/* compiled from: CameraDeviceSurfaceManager.java */
/* loaded from: classes.dex */
public interface u {

    /* compiled from: CameraDeviceSurfaceManager.java */
    /* loaded from: classes.dex */
    public interface a {
        u a(Context context, Object obj, Set<String> set);
    }

    Pair<Map<p2<?>, f2>, Map<androidx.camera.core.impl.a, f2>> a(int i10, String str, List<androidx.camera.core.impl.a> list, Map<p2<?>, List<Size>> map, boolean z10, boolean z11);

    SurfaceConfig b(int i10, String str, int i11, Size size);
}
