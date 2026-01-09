package androidx.camera.camera2.internal;

import android.util.Size;
import androidx.camera.camera2.internal.Camera2CameraImpl;
import androidx.camera.core.impl.SessionConfig;
import androidx.camera.core.impl.UseCaseConfigFactory;
import java.util.List;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: AutoValue_Camera2CameraImpl_UseCaseInfo.java */
/* loaded from: classes.dex */
public final class d extends Camera2CameraImpl.j {

    /* renamed from: a  reason: collision with root package name */
    private final String f2220a;

    /* renamed from: b  reason: collision with root package name */
    private final Class<?> f2221b;

    /* renamed from: c  reason: collision with root package name */
    private final SessionConfig f2222c;

    /* renamed from: d  reason: collision with root package name */
    private final androidx.camera.core.impl.p2<?> f2223d;

    /* renamed from: e  reason: collision with root package name */
    private final Size f2224e;

    /* renamed from: f  reason: collision with root package name */
    private final androidx.camera.core.impl.f2 f2225f;

    /* renamed from: g  reason: collision with root package name */
    private final List<UseCaseConfigFactory.CaptureType> f2226g;

    /* JADX INFO: Access modifiers changed from: package-private */
    public d(String str, Class<?> cls, SessionConfig sessionConfig, androidx.camera.core.impl.p2<?> p2Var, Size size, androidx.camera.core.impl.f2 f2Var, List<UseCaseConfigFactory.CaptureType> list) {
        if (str != null) {
            this.f2220a = str;
            if (cls != null) {
                this.f2221b = cls;
                if (sessionConfig != null) {
                    this.f2222c = sessionConfig;
                    if (p2Var != null) {
                        this.f2223d = p2Var;
                        this.f2224e = size;
                        this.f2225f = f2Var;
                        this.f2226g = list;
                        return;
                    }
                    throw new NullPointerException("Null useCaseConfig");
                }
                throw new NullPointerException("Null sessionConfig");
            }
            throw new NullPointerException("Null useCaseType");
        }
        throw new NullPointerException("Null useCaseId");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.camera.camera2.internal.Camera2CameraImpl.j
    public List<UseCaseConfigFactory.CaptureType> c() {
        return this.f2226g;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.camera.camera2.internal.Camera2CameraImpl.j
    public SessionConfig d() {
        return this.f2222c;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.camera.camera2.internal.Camera2CameraImpl.j
    public androidx.camera.core.impl.f2 e() {
        return this.f2225f;
    }

    public boolean equals(Object obj) {
        Size size;
        androidx.camera.core.impl.f2 f2Var;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Camera2CameraImpl.j)) {
            return false;
        }
        Camera2CameraImpl.j jVar = (Camera2CameraImpl.j) obj;
        if (this.f2220a.equals(jVar.h()) && this.f2221b.equals(jVar.i()) && this.f2222c.equals(jVar.d()) && this.f2223d.equals(jVar.g()) && ((size = this.f2224e) != null ? size.equals(jVar.f()) : jVar.f() == null) && ((f2Var = this.f2225f) != null ? f2Var.equals(jVar.e()) : jVar.e() == null)) {
            List<UseCaseConfigFactory.CaptureType> list = this.f2226g;
            if (list == null) {
                if (jVar.c() == null) {
                    return true;
                }
            } else if (list.equals(jVar.c())) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.camera.camera2.internal.Camera2CameraImpl.j
    public Size f() {
        return this.f2224e;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.camera.camera2.internal.Camera2CameraImpl.j
    public androidx.camera.core.impl.p2<?> g() {
        return this.f2223d;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.camera.camera2.internal.Camera2CameraImpl.j
    public String h() {
        return this.f2220a;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3 = (((((((this.f2220a.hashCode() ^ 1000003) * 1000003) ^ this.f2221b.hashCode()) * 1000003) ^ this.f2222c.hashCode()) * 1000003) ^ this.f2223d.hashCode()) * 1000003;
        Size size = this.f2224e;
        int i10 = 0;
        if (size == null) {
            hashCode = 0;
        } else {
            hashCode = size.hashCode();
        }
        int i11 = (hashCode3 ^ hashCode) * 1000003;
        androidx.camera.core.impl.f2 f2Var = this.f2225f;
        if (f2Var == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = f2Var.hashCode();
        }
        int i12 = (i11 ^ hashCode2) * 1000003;
        List<UseCaseConfigFactory.CaptureType> list = this.f2226g;
        if (list != null) {
            i10 = list.hashCode();
        }
        return i12 ^ i10;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.camera.camera2.internal.Camera2CameraImpl.j
    public Class<?> i() {
        return this.f2221b;
    }

    public String toString() {
        return "UseCaseInfo{useCaseId=" + this.f2220a + ", useCaseType=" + this.f2221b + ", sessionConfig=" + this.f2222c + ", useCaseConfig=" + this.f2223d + ", surfaceResolution=" + this.f2224e + ", streamSpec=" + this.f2225f + ", captureTypes=" + this.f2226g + "}";
    }
}
