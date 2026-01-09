package j0;

import androidx.camera.core.impl.UseCaseConfigFactory;
import androidx.camera.core.impl.g1;
import androidx.camera.core.impl.h1;
import androidx.camera.core.impl.m1;
import androidx.camera.core.impl.p2;
import com.microsoft.identity.common.java.cache.CacheKeyValueDelegate;
import java.util.UUID;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: StreamSharingBuilder.java */
/* loaded from: classes.dex */
public class i implements p2.a<h, j, i> {

    /* renamed from: a  reason: collision with root package name */
    private final h1 f46806a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public i() {
        this(h1.c0());
    }

    @Override // androidx.camera.core.c0
    public g1 a() {
        return this.f46806a;
    }

    @Override // androidx.camera.core.impl.p2.a
    /* renamed from: b */
    public j d() {
        return new j(m1.a0(this.f46806a));
    }

    public i c(UseCaseConfigFactory.CaptureType captureType) {
        a().r(p2.F, captureType);
        return this;
    }

    public i e(Class<h> cls) {
        a().r(a0.k.f35c, cls);
        if (a().g(a0.k.f34b, null) == null) {
            f(cls.getCanonicalName() + CacheKeyValueDelegate.CACHE_VALUE_SEPARATOR + UUID.randomUUID());
        }
        return this;
    }

    public i f(String str) {
        a().r(a0.k.f34b, str);
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public i(h1 h1Var) {
        this.f46806a = h1Var;
        Class cls = (Class) h1Var.g(a0.k.f35c, null);
        if (cls != null && !cls.equals(h.class)) {
            throw new IllegalArgumentException("Invalid target class configuration for " + this + ": " + cls);
        }
        c(UseCaseConfigFactory.CaptureType.STREAM_SHARING);
        e(h.class);
    }
}
