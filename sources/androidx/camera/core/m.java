package androidx.camera.core;

import android.graphics.Matrix;
import android.graphics.Rect;
import androidx.camera.core.t2;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: AutoValue_SurfaceRequest_TransformationInfo.java */
/* loaded from: classes.dex */
public final class m extends t2.h {

    /* renamed from: a  reason: collision with root package name */
    private final Rect f3197a;

    /* renamed from: b  reason: collision with root package name */
    private final int f3198b;

    /* renamed from: c  reason: collision with root package name */
    private final int f3199c;

    /* renamed from: d  reason: collision with root package name */
    private final boolean f3200d;

    /* renamed from: e  reason: collision with root package name */
    private final Matrix f3201e;

    /* renamed from: f  reason: collision with root package name */
    private final boolean f3202f;

    /* JADX INFO: Access modifiers changed from: package-private */
    public m(Rect rect, int i10, int i11, boolean z10, Matrix matrix, boolean z11) {
        if (rect != null) {
            this.f3197a = rect;
            this.f3198b = i10;
            this.f3199c = i11;
            this.f3200d = z10;
            if (matrix != null) {
                this.f3201e = matrix;
                this.f3202f = z11;
                return;
            }
            throw new NullPointerException("Null getSensorToBufferTransform");
        }
        throw new NullPointerException("Null getCropRect");
    }

    @Override // androidx.camera.core.t2.h
    public Rect a() {
        return this.f3197a;
    }

    @Override // androidx.camera.core.t2.h
    public int b() {
        return this.f3198b;
    }

    @Override // androidx.camera.core.t2.h
    public Matrix c() {
        return this.f3201e;
    }

    @Override // androidx.camera.core.t2.h
    public int d() {
        return this.f3199c;
    }

    @Override // androidx.camera.core.t2.h
    public boolean e() {
        return this.f3200d;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof t2.h)) {
            return false;
        }
        t2.h hVar = (t2.h) obj;
        if (this.f3197a.equals(hVar.a()) && this.f3198b == hVar.b() && this.f3199c == hVar.d() && this.f3200d == hVar.e() && this.f3201e.equals(hVar.c()) && this.f3202f == hVar.f()) {
            return true;
        }
        return false;
    }

    @Override // androidx.camera.core.t2.h
    public boolean f() {
        return this.f3202f;
    }

    public int hashCode() {
        int i10;
        int hashCode = (((((this.f3197a.hashCode() ^ 1000003) * 1000003) ^ this.f3198b) * 1000003) ^ this.f3199c) * 1000003;
        int i11 = 1231;
        if (this.f3200d) {
            i10 = 1231;
        } else {
            i10 = 1237;
        }
        int hashCode2 = (((hashCode ^ i10) * 1000003) ^ this.f3201e.hashCode()) * 1000003;
        if (!this.f3202f) {
            i11 = 1237;
        }
        return hashCode2 ^ i11;
    }

    public String toString() {
        return "TransformationInfo{getCropRect=" + this.f3197a + ", getRotationDegrees=" + this.f3198b + ", getTargetRotation=" + this.f3199c + ", hasCameraTransform=" + this.f3200d + ", getSensorToBufferTransform=" + this.f3201e + ", isMirroring=" + this.f3202f + "}";
    }
}
