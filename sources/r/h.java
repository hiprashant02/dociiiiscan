package r;

import android.hardware.camera2.params.DynamicRangeProfiles;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import r.f;
/* compiled from: DynamicRangesCompatApi33Impl.java */
/* loaded from: classes.dex */
class h implements f.a {

    /* renamed from: a  reason: collision with root package name */
    private final DynamicRangeProfiles f51260a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public h(Object obj) {
        this.f51260a = e.a(obj);
    }

    private Long d(androidx.camera.core.b0 b0Var) {
        return c.a(b0Var, this.f51260a);
    }

    private static Set<androidx.camera.core.b0> e(Set<Long> set) {
        if (set.isEmpty()) {
            return Collections.emptySet();
        }
        HashSet hashSet = new HashSet(set.size());
        for (Long l10 : set) {
            hashSet.add(f(l10.longValue()));
        }
        return Collections.unmodifiableSet(hashSet);
    }

    private static androidx.camera.core.b0 f(long j10) {
        androidx.camera.core.b0 b10 = c.b(j10);
        return (androidx.camera.core.b0) androidx.core.util.i.h(b10, "Dynamic range profile cannot be converted to a DynamicRange object: " + j10);
    }

    @Override // r.f.a
    public DynamicRangeProfiles a() {
        return this.f51260a;
    }

    @Override // r.f.a
    public Set<androidx.camera.core.b0> b(androidx.camera.core.b0 b0Var) {
        boolean z10;
        Set profileCaptureRequestConstraints;
        Long d10 = d(b0Var);
        if (d10 != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        androidx.core.util.i.b(z10, "DynamicRange is not supported: " + b0Var);
        profileCaptureRequestConstraints = this.f51260a.getProfileCaptureRequestConstraints(d10.longValue());
        return e(profileCaptureRequestConstraints);
    }

    @Override // r.f.a
    public Set<androidx.camera.core.b0> c() {
        Set supportedProfiles;
        supportedProfiles = this.f51260a.getSupportedProfiles();
        return e(supportedProfiles);
    }
}
