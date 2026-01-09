package a0;
/* compiled from: AutoValue_ImmutableZoomState.java */
/* loaded from: classes.dex */
final class a extends e {

    /* renamed from: a  reason: collision with root package name */
    private final float f11a;

    /* renamed from: b  reason: collision with root package name */
    private final float f12b;

    /* renamed from: c  reason: collision with root package name */
    private final float f13c;

    /* renamed from: d  reason: collision with root package name */
    private final float f14d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public a(float f10, float f11, float f12, float f13) {
        this.f11a = f10;
        this.f12b = f11;
        this.f13c = f12;
        this.f14d = f13;
    }

    @Override // a0.e, androidx.camera.core.v2
    public float a() {
        return this.f12b;
    }

    @Override // a0.e, androidx.camera.core.v2
    public float b() {
        return this.f14d;
    }

    @Override // a0.e, androidx.camera.core.v2
    public float c() {
        return this.f13c;
    }

    @Override // a0.e, androidx.camera.core.v2
    public float d() {
        return this.f11a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        if (Float.floatToIntBits(this.f11a) == Float.floatToIntBits(eVar.d()) && Float.floatToIntBits(this.f12b) == Float.floatToIntBits(eVar.a()) && Float.floatToIntBits(this.f13c) == Float.floatToIntBits(eVar.c()) && Float.floatToIntBits(this.f14d) == Float.floatToIntBits(eVar.b())) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return ((((((Float.floatToIntBits(this.f11a) ^ 1000003) * 1000003) ^ Float.floatToIntBits(this.f12b)) * 1000003) ^ Float.floatToIntBits(this.f13c)) * 1000003) ^ Float.floatToIntBits(this.f14d);
    }

    public String toString() {
        return "ImmutableZoomState{zoomRatio=" + this.f11a + ", maxZoomRatio=" + this.f12b + ", minZoomRatio=" + this.f13c + ", linearZoom=" + this.f14d + "}";
    }
}
