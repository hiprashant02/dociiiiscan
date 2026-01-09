package androidx.camera.core.internal.compat.quirk;

import androidx.camera.core.impl.q1;
import androidx.camera.core.impl.r1;
import androidx.camera.core.impl.s1;
import androidx.camera.core.impl.v1;
import androidx.camera.core.n1;
/* compiled from: DeviceQuirks.java */
/* loaded from: classes.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    private static volatile v1 f3180a;

    static {
        s1.b().c(androidx.camera.core.impl.utils.executor.a.a(), new androidx.core.util.a() { // from class: c0.a
            @Override // androidx.core.util.a
            public final void accept(Object obj) {
                androidx.camera.core.internal.compat.quirk.a.d((r1) obj);
            }
        });
    }

    public static <T extends q1> T b(Class<T> cls) {
        return (T) f3180a.b(cls);
    }

    public static v1 c() {
        return f3180a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void d(r1 r1Var) {
        f3180a = new v1(b.a(r1Var));
        n1.a("DeviceQuirks", "core DeviceQuirks = " + v1.d(f3180a));
    }
}
