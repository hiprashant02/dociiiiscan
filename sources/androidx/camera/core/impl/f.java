package androidx.camera.core.impl;

import android.util.Size;
import android.view.Surface;
/* compiled from: AutoValue_OutputSurface.java */
/* loaded from: classes.dex */
final class f extends n1 {

    /* renamed from: a  reason: collision with root package name */
    private final Surface f2927a;

    /* renamed from: b  reason: collision with root package name */
    private final Size f2928b;

    /* renamed from: c  reason: collision with root package name */
    private final int f2929c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public f(Surface surface, Size size, int i10) {
        if (surface != null) {
            this.f2927a = surface;
            if (size != null) {
                this.f2928b = size;
                this.f2929c = i10;
                return;
            }
            throw new NullPointerException("Null size");
        }
        throw new NullPointerException("Null surface");
    }

    @Override // androidx.camera.core.impl.n1
    public int b() {
        return this.f2929c;
    }

    @Override // androidx.camera.core.impl.n1
    public Size c() {
        return this.f2928b;
    }

    @Override // androidx.camera.core.impl.n1
    public Surface d() {
        return this.f2927a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof n1)) {
            return false;
        }
        n1 n1Var = (n1) obj;
        if (this.f2927a.equals(n1Var.d()) && this.f2928b.equals(n1Var.c()) && this.f2929c == n1Var.b()) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return ((((this.f2927a.hashCode() ^ 1000003) * 1000003) ^ this.f2928b.hashCode()) * 1000003) ^ this.f2929c;
    }

    public String toString() {
        return "OutputSurface{surface=" + this.f2927a + ", size=" + this.f2928b + ", imageFormat=" + this.f2929c + "}";
    }
}
