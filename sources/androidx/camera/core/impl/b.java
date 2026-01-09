package androidx.camera.core.impl;

import android.util.Range;
import android.util.Size;
import androidx.camera.core.impl.UseCaseConfigFactory;
import java.util.List;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: AutoValue_AttachedSurfaceInfo.java */
/* loaded from: classes.dex */
public final class b extends a {

    /* renamed from: a  reason: collision with root package name */
    private final SurfaceConfig f2871a;

    /* renamed from: b  reason: collision with root package name */
    private final int f2872b;

    /* renamed from: c  reason: collision with root package name */
    private final Size f2873c;

    /* renamed from: d  reason: collision with root package name */
    private final androidx.camera.core.b0 f2874d;

    /* renamed from: e  reason: collision with root package name */
    private final List<UseCaseConfigFactory.CaptureType> f2875e;

    /* renamed from: f  reason: collision with root package name */
    private final Config f2876f;

    /* renamed from: g  reason: collision with root package name */
    private final Range<Integer> f2877g;

    /* JADX INFO: Access modifiers changed from: package-private */
    public b(SurfaceConfig surfaceConfig, int i10, Size size, androidx.camera.core.b0 b0Var, List<UseCaseConfigFactory.CaptureType> list, Config config, Range<Integer> range) {
        if (surfaceConfig != null) {
            this.f2871a = surfaceConfig;
            this.f2872b = i10;
            if (size != null) {
                this.f2873c = size;
                if (b0Var != null) {
                    this.f2874d = b0Var;
                    if (list != null) {
                        this.f2875e = list;
                        this.f2876f = config;
                        this.f2877g = range;
                        return;
                    }
                    throw new NullPointerException("Null captureTypes");
                }
                throw new NullPointerException("Null dynamicRange");
            }
            throw new NullPointerException("Null size");
        }
        throw new NullPointerException("Null surfaceConfig");
    }

    @Override // androidx.camera.core.impl.a
    public List<UseCaseConfigFactory.CaptureType> b() {
        return this.f2875e;
    }

    @Override // androidx.camera.core.impl.a
    public androidx.camera.core.b0 c() {
        return this.f2874d;
    }

    @Override // androidx.camera.core.impl.a
    public int d() {
        return this.f2872b;
    }

    @Override // androidx.camera.core.impl.a
    public Config e() {
        return this.f2876f;
    }

    public boolean equals(Object obj) {
        Config config;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        if (this.f2871a.equals(aVar.g()) && this.f2872b == aVar.d() && this.f2873c.equals(aVar.f()) && this.f2874d.equals(aVar.c()) && this.f2875e.equals(aVar.b()) && ((config = this.f2876f) != null ? config.equals(aVar.e()) : aVar.e() == null)) {
            Range<Integer> range = this.f2877g;
            if (range == null) {
                if (aVar.h() == null) {
                    return true;
                }
            } else if (range.equals(aVar.h())) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.camera.core.impl.a
    public Size f() {
        return this.f2873c;
    }

    @Override // androidx.camera.core.impl.a
    public SurfaceConfig g() {
        return this.f2871a;
    }

    @Override // androidx.camera.core.impl.a
    public Range<Integer> h() {
        return this.f2877g;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2 = (((((((((this.f2871a.hashCode() ^ 1000003) * 1000003) ^ this.f2872b) * 1000003) ^ this.f2873c.hashCode()) * 1000003) ^ this.f2874d.hashCode()) * 1000003) ^ this.f2875e.hashCode()) * 1000003;
        Config config = this.f2876f;
        int i10 = 0;
        if (config == null) {
            hashCode = 0;
        } else {
            hashCode = config.hashCode();
        }
        int i11 = (hashCode2 ^ hashCode) * 1000003;
        Range<Integer> range = this.f2877g;
        if (range != null) {
            i10 = range.hashCode();
        }
        return i11 ^ i10;
    }

    public String toString() {
        return "AttachedSurfaceInfo{surfaceConfig=" + this.f2871a + ", imageFormat=" + this.f2872b + ", size=" + this.f2873c + ", dynamicRange=" + this.f2874d + ", captureTypes=" + this.f2875e + ", implementationOptions=" + this.f2876f + ", targetFrameRate=" + this.f2877g + "}";
    }
}
