package androidx.camera.core.impl;

import androidx.camera.core.impl.SurfaceConfig;
/* compiled from: AutoValue_SurfaceConfig.java */
/* loaded from: classes.dex */
final class k extends SurfaceConfig {

    /* renamed from: a  reason: collision with root package name */
    private final SurfaceConfig.ConfigType f2989a;

    /* renamed from: b  reason: collision with root package name */
    private final SurfaceConfig.ConfigSize f2990b;

    /* renamed from: c  reason: collision with root package name */
    private final long f2991c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public k(SurfaceConfig.ConfigType configType, SurfaceConfig.ConfigSize configSize, long j10) {
        if (configType != null) {
            this.f2989a = configType;
            if (configSize != null) {
                this.f2990b = configSize;
                this.f2991c = j10;
                return;
            }
            throw new NullPointerException("Null configSize");
        }
        throw new NullPointerException("Null configType");
    }

    @Override // androidx.camera.core.impl.SurfaceConfig
    public SurfaceConfig.ConfigSize c() {
        return this.f2990b;
    }

    @Override // androidx.camera.core.impl.SurfaceConfig
    public SurfaceConfig.ConfigType d() {
        return this.f2989a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof SurfaceConfig)) {
            return false;
        }
        SurfaceConfig surfaceConfig = (SurfaceConfig) obj;
        if (this.f2989a.equals(surfaceConfig.d()) && this.f2990b.equals(surfaceConfig.c()) && this.f2991c == surfaceConfig.f()) {
            return true;
        }
        return false;
    }

    @Override // androidx.camera.core.impl.SurfaceConfig
    public long f() {
        return this.f2991c;
    }

    public int hashCode() {
        long j10 = this.f2991c;
        return ((((this.f2989a.hashCode() ^ 1000003) * 1000003) ^ this.f2990b.hashCode()) * 1000003) ^ ((int) (j10 ^ (j10 >>> 32)));
    }

    public String toString() {
        return "SurfaceConfig{configType=" + this.f2989a + ", configSize=" + this.f2990b + ", streamUseCase=" + this.f2991c + "}";
    }
}
