package androidx.camera.core;

import android.view.Surface;
import androidx.camera.core.t2;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: AutoValue_SurfaceRequest_Result.java */
/* loaded from: classes.dex */
public final class l extends t2.g {

    /* renamed from: a  reason: collision with root package name */
    private final int f3192a;

    /* renamed from: b  reason: collision with root package name */
    private final Surface f3193b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public l(int i10, Surface surface) {
        this.f3192a = i10;
        if (surface != null) {
            this.f3193b = surface;
            return;
        }
        throw new NullPointerException("Null surface");
    }

    @Override // androidx.camera.core.t2.g
    public int a() {
        return this.f3192a;
    }

    @Override // androidx.camera.core.t2.g
    public Surface b() {
        return this.f3193b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof t2.g)) {
            return false;
        }
        t2.g gVar = (t2.g) obj;
        if (this.f3192a == gVar.a() && this.f3193b.equals(gVar.b())) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return ((this.f3192a ^ 1000003) * 1000003) ^ this.f3193b.hashCode();
    }

    public String toString() {
        return "Result{resultCode=" + this.f3192a + ", surface=" + this.f3193b + "}";
    }
}
