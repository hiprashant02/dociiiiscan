package androidx.camera.core;

import androidx.camera.core.i2;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: AutoValue_SurfaceOutput_Event.java */
/* loaded from: classes.dex */
public final class k extends i2.b {

    /* renamed from: a  reason: collision with root package name */
    private final int f3187a;

    /* renamed from: b  reason: collision with root package name */
    private final i2 f3188b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public k(int i10, i2 i2Var) {
        this.f3187a = i10;
        if (i2Var != null) {
            this.f3188b = i2Var;
            return;
        }
        throw new NullPointerException("Null surfaceOutput");
    }

    @Override // androidx.camera.core.i2.b
    public int a() {
        return this.f3187a;
    }

    @Override // androidx.camera.core.i2.b
    public i2 b() {
        return this.f3188b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof i2.b)) {
            return false;
        }
        i2.b bVar = (i2.b) obj;
        if (this.f3187a == bVar.a() && this.f3188b.equals(bVar.b())) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return ((this.f3187a ^ 1000003) * 1000003) ^ this.f3188b.hashCode();
    }

    public String toString() {
        return "Event{eventCode=" + this.f3187a + ", surfaceOutput=" + this.f3188b + "}";
    }
}
