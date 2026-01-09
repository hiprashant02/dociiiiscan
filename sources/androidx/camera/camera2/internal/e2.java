package androidx.camera.camera2.internal;

import android.content.Context;
import android.media.CamcorderProfile;
import android.util.Pair;
import android.util.Size;
import androidx.camera.core.impl.SurfaceConfig;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
/* compiled from: Camera2DeviceSurfaceManager.java */
/* loaded from: classes.dex */
public final class e2 implements androidx.camera.core.impl.u {

    /* renamed from: a  reason: collision with root package name */
    private final Map<String, p4> f2240a;

    /* renamed from: b  reason: collision with root package name */
    private final f f2241b;

    /* compiled from: Camera2DeviceSurfaceManager.java */
    /* loaded from: classes.dex */
    class a implements f {
        a() {
        }

        @Override // androidx.camera.camera2.internal.f
        public CamcorderProfile a(int i10, int i11) {
            return CamcorderProfile.get(i10, i11);
        }

        @Override // androidx.camera.camera2.internal.f
        public boolean b(int i10, int i11) {
            return CamcorderProfile.hasProfile(i10, i11);
        }
    }

    public e2(Context context, Object obj, Set<String> set) {
        this(context, new a(), obj, set);
    }

    private void c(Context context, q.r0 r0Var, Set<String> set) {
        androidx.core.util.i.g(context);
        for (String str : set) {
            this.f2240a.put(str, new p4(context, str, r0Var, this.f2241b));
        }
    }

    @Override // androidx.camera.core.impl.u
    public Pair<Map<androidx.camera.core.impl.p2<?>, androidx.camera.core.impl.f2>, Map<androidx.camera.core.impl.a, androidx.camera.core.impl.f2>> a(int i10, String str, List<androidx.camera.core.impl.a> list, Map<androidx.camera.core.impl.p2<?>, List<Size>> map, boolean z10, boolean z11) {
        androidx.core.util.i.b(!map.isEmpty(), "No new use cases to be bound.");
        p4 p4Var = this.f2240a.get(str);
        if (p4Var != null) {
            return p4Var.A(i10, list, map, z10, z11);
        }
        throw new IllegalArgumentException("No such camera id in supported combination list: " + str);
    }

    @Override // androidx.camera.core.impl.u
    public SurfaceConfig b(int i10, String str, int i11, Size size) {
        p4 p4Var = this.f2240a.get(str);
        if (p4Var != null) {
            return p4Var.M(i10, i11, size);
        }
        return null;
    }

    e2(Context context, f fVar, Object obj, Set<String> set) {
        q.r0 a10;
        this.f2240a = new HashMap();
        androidx.core.util.i.g(fVar);
        this.f2241b = fVar;
        if (obj instanceof q.r0) {
            a10 = (q.r0) obj;
        } else {
            a10 = q.r0.a(context);
        }
        c(context, a10, set);
    }
}
