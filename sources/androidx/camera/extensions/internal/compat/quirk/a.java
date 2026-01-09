package androidx.camera.extensions.internal.compat.quirk;

import androidx.camera.core.impl.q1;
import androidx.camera.core.impl.r1;
import androidx.camera.core.impl.s1;
import androidx.camera.core.impl.v1;
import androidx.camera.core.n1;
/* compiled from: DeviceQuirks.java */
/* loaded from: classes.dex */
public class a {

    /* renamed from: a */
    private static volatile v1 f3427a;

    static {
        s1.b().c(androidx.camera.core.impl.utils.executor.a.a(), new l0.a());
    }

    public static <T extends q1> T b(Class<T> cls) {
        return (T) f3427a.b(cls);
    }

    public static /* synthetic */ void c(r1 r1Var) {
        f3427a = new v1(b.a(r1Var));
        n1.a("DeviceQuirks", "extensions DeviceQuirks = " + v1.d(f3427a));
    }
}
