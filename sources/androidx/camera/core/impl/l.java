package androidx.camera.core.impl;

import android.util.Size;
import java.util.Map;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: AutoValue_SurfaceSizeDefinition.java */
/* loaded from: classes.dex */
public final class l extends h2 {

    /* renamed from: a  reason: collision with root package name */
    private final Size f2993a;

    /* renamed from: b  reason: collision with root package name */
    private final Map<Integer, Size> f2994b;

    /* renamed from: c  reason: collision with root package name */
    private final Size f2995c;

    /* renamed from: d  reason: collision with root package name */
    private final Map<Integer, Size> f2996d;

    /* renamed from: e  reason: collision with root package name */
    private final Size f2997e;

    /* renamed from: f  reason: collision with root package name */
    private final Map<Integer, Size> f2998f;

    /* renamed from: g  reason: collision with root package name */
    private final Map<Integer, Size> f2999g;

    /* JADX INFO: Access modifiers changed from: package-private */
    public l(Size size, Map<Integer, Size> map, Size size2, Map<Integer, Size> map2, Size size3, Map<Integer, Size> map3, Map<Integer, Size> map4) {
        if (size != null) {
            this.f2993a = size;
            if (map != null) {
                this.f2994b = map;
                if (size2 != null) {
                    this.f2995c = size2;
                    if (map2 != null) {
                        this.f2996d = map2;
                        if (size3 != null) {
                            this.f2997e = size3;
                            if (map3 != null) {
                                this.f2998f = map3;
                                if (map4 != null) {
                                    this.f2999g = map4;
                                    return;
                                }
                                throw new NullPointerException("Null ultraMaximumSizeMap");
                            }
                            throw new NullPointerException("Null maximumSizeMap");
                        }
                        throw new NullPointerException("Null recordSize");
                    }
                    throw new NullPointerException("Null s1440pSizeMap");
                }
                throw new NullPointerException("Null previewSize");
            }
            throw new NullPointerException("Null s720pSizeMap");
        }
        throw new NullPointerException("Null analysisSize");
    }

    @Override // androidx.camera.core.impl.h2
    public Size b() {
        return this.f2993a;
    }

    @Override // androidx.camera.core.impl.h2
    public Map<Integer, Size> d() {
        return this.f2998f;
    }

    @Override // androidx.camera.core.impl.h2
    public Size e() {
        return this.f2995c;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof h2)) {
            return false;
        }
        h2 h2Var = (h2) obj;
        if (this.f2993a.equals(h2Var.b()) && this.f2994b.equals(h2Var.j()) && this.f2995c.equals(h2Var.e()) && this.f2996d.equals(h2Var.h()) && this.f2997e.equals(h2Var.f()) && this.f2998f.equals(h2Var.d()) && this.f2999g.equals(h2Var.l())) {
            return true;
        }
        return false;
    }

    @Override // androidx.camera.core.impl.h2
    public Size f() {
        return this.f2997e;
    }

    @Override // androidx.camera.core.impl.h2
    public Map<Integer, Size> h() {
        return this.f2996d;
    }

    public int hashCode() {
        return ((((((((((((this.f2993a.hashCode() ^ 1000003) * 1000003) ^ this.f2994b.hashCode()) * 1000003) ^ this.f2995c.hashCode()) * 1000003) ^ this.f2996d.hashCode()) * 1000003) ^ this.f2997e.hashCode()) * 1000003) ^ this.f2998f.hashCode()) * 1000003) ^ this.f2999g.hashCode();
    }

    @Override // androidx.camera.core.impl.h2
    public Map<Integer, Size> j() {
        return this.f2994b;
    }

    @Override // androidx.camera.core.impl.h2
    public Map<Integer, Size> l() {
        return this.f2999g;
    }

    public String toString() {
        return "SurfaceSizeDefinition{analysisSize=" + this.f2993a + ", s720pSizeMap=" + this.f2994b + ", previewSize=" + this.f2995c + ", s1440pSizeMap=" + this.f2996d + ", recordSize=" + this.f2997e + ", maximumSizeMap=" + this.f2998f + ", ultraMaximumSizeMap=" + this.f2999g + "}";
    }
}
