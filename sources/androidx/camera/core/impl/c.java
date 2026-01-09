package androidx.camera.core.impl;

import android.os.Handler;
import java.util.concurrent.Executor;
/* compiled from: AutoValue_CameraThreadConfig.java */
/* loaded from: classes.dex */
final class c extends e0 {

    /* renamed from: a  reason: collision with root package name */
    private final Executor f2883a;

    /* renamed from: b  reason: collision with root package name */
    private final Handler f2884b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public c(Executor executor, Handler handler) {
        if (executor != null) {
            this.f2883a = executor;
            if (handler != null) {
                this.f2884b = handler;
                return;
            }
            throw new NullPointerException("Null schedulerHandler");
        }
        throw new NullPointerException("Null cameraExecutor");
    }

    @Override // androidx.camera.core.impl.e0
    public Executor b() {
        return this.f2883a;
    }

    @Override // androidx.camera.core.impl.e0
    public Handler c() {
        return this.f2884b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof e0)) {
            return false;
        }
        e0 e0Var = (e0) obj;
        if (this.f2883a.equals(e0Var.b()) && this.f2884b.equals(e0Var.c())) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return ((this.f2883a.hashCode() ^ 1000003) * 1000003) ^ this.f2884b.hashCode();
    }

    public String toString() {
        return "CameraThreadConfig{cameraExecutor=" + this.f2883a + ", schedulerHandler=" + this.f2884b + "}";
    }
}
