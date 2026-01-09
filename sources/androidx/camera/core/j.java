package androidx.camera.core;

import android.graphics.Rect;
import android.util.Size;
import androidx.camera.core.i2;
import androidx.camera.core.impl.CameraInternal;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: AutoValue_SurfaceOutput_CameraInputInfo.java */
/* loaded from: classes.dex */
public final class j extends i2.a {

    /* renamed from: a  reason: collision with root package name */
    private final Size f3182a;

    /* renamed from: b  reason: collision with root package name */
    private final Rect f3183b;

    /* renamed from: c  reason: collision with root package name */
    private final CameraInternal f3184c;

    /* renamed from: d  reason: collision with root package name */
    private final int f3185d;

    /* renamed from: e  reason: collision with root package name */
    private final boolean f3186e;

    /* JADX INFO: Access modifiers changed from: package-private */
    public j(Size size, Rect rect, CameraInternal cameraInternal, int i10, boolean z10) {
        if (size != null) {
            this.f3182a = size;
            if (rect != null) {
                this.f3183b = rect;
                this.f3184c = cameraInternal;
                this.f3185d = i10;
                this.f3186e = z10;
                return;
            }
            throw new NullPointerException("Null inputCropRect");
        }
        throw new NullPointerException("Null inputSize");
    }

    @Override // androidx.camera.core.i2.a
    public CameraInternal a() {
        return this.f3184c;
    }

    @Override // androidx.camera.core.i2.a
    public Rect b() {
        return this.f3183b;
    }

    @Override // androidx.camera.core.i2.a
    public Size c() {
        return this.f3182a;
    }

    @Override // androidx.camera.core.i2.a
    public boolean d() {
        return this.f3186e;
    }

    @Override // androidx.camera.core.i2.a
    public int e() {
        return this.f3185d;
    }

    public boolean equals(Object obj) {
        CameraInternal cameraInternal;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof i2.a)) {
            return false;
        }
        i2.a aVar = (i2.a) obj;
        if (this.f3182a.equals(aVar.c()) && this.f3183b.equals(aVar.b()) && ((cameraInternal = this.f3184c) != null ? cameraInternal.equals(aVar.a()) : aVar.a() == null) && this.f3185d == aVar.e() && this.f3186e == aVar.d()) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        int hashCode;
        int i10;
        int hashCode2 = (((this.f3182a.hashCode() ^ 1000003) * 1000003) ^ this.f3183b.hashCode()) * 1000003;
        CameraInternal cameraInternal = this.f3184c;
        if (cameraInternal == null) {
            hashCode = 0;
        } else {
            hashCode = cameraInternal.hashCode();
        }
        int i11 = (((hashCode2 ^ hashCode) * 1000003) ^ this.f3185d) * 1000003;
        if (this.f3186e) {
            i10 = 1231;
        } else {
            i10 = 1237;
        }
        return i11 ^ i10;
    }

    public String toString() {
        return "CameraInputInfo{inputSize=" + this.f3182a + ", inputCropRect=" + this.f3183b + ", cameraInternal=" + this.f3184c + ", rotationDegrees=" + this.f3185d + ", mirroring=" + this.f3186e + "}";
    }
}
