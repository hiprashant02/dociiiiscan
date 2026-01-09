package androidx.camera.camera2.internal.compat.quirk;

import androidx.camera.core.impl.q1;
import androidx.camera.core.impl.r1;
import androidx.camera.core.impl.s1;
import androidx.camera.core.impl.v1;
import androidx.camera.core.n1;
/* compiled from: DeviceQuirks.java */
/* loaded from: classes.dex */
public class b {

    /* renamed from: a */
    private static volatile v1 f2219a;

    static {
        s1.b().c(androidx.camera.core.impl.utils.executor.a.a(), new s.a());
    }

    public static <T extends q1> T b(Class<T> cls) {
        return (T) f2219a.b(cls);
    }

    public static v1 c() {
        return f2219a;
    }

    public static /* synthetic */ void d(r1 r1Var) {
        f2219a = new v1(c.a(r1Var));
        n1.a("DeviceQuirks", "camera2 DeviceQuirks = " + v1.d(f2219a));
    }
}
