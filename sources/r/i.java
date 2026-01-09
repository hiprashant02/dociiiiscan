package r;

import android.hardware.camera2.params.DynamicRangeProfiles;
import java.util.Collections;
import java.util.Set;
import r.f;
/* compiled from: DynamicRangesCompatBaseImpl.java */
/* loaded from: classes.dex */
class i implements f.a {

    /* renamed from: a  reason: collision with root package name */
    static final f f51261a = new f(new i());

    /* renamed from: b  reason: collision with root package name */
    private static final Set<androidx.camera.core.b0> f51262b = Collections.singleton(androidx.camera.core.b0.f2715d);

    i() {
    }

    @Override // r.f.a
    public DynamicRangeProfiles a() {
        return null;
    }

    @Override // r.f.a
    public Set<androidx.camera.core.b0> b(androidx.camera.core.b0 b0Var) {
        boolean equals = androidx.camera.core.b0.f2715d.equals(b0Var);
        androidx.core.util.i.b(equals, "DynamicRange is not supported: " + b0Var);
        return f51262b;
    }

    @Override // r.f.a
    public Set<androidx.camera.core.b0> c() {
        return f51262b;
    }
}
