package r;

import android.hardware.camera2.params.OutputConfiguration;
import android.view.Surface;
import java.util.Objects;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: OutputConfigurationCompatApi26Impl.java */
/* loaded from: classes.dex */
public class n extends l {

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: OutputConfigurationCompatApi26Impl.java */
    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        final OutputConfiguration f51270a;

        /* renamed from: b  reason: collision with root package name */
        String f51271b;

        /* renamed from: c  reason: collision with root package name */
        long f51272c = 1;

        a(OutputConfiguration outputConfiguration) {
            this.f51270a = outputConfiguration;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (!Objects.equals(this.f51270a, aVar.f51270a) || this.f51272c != aVar.f51272c || !Objects.equals(this.f51271b, aVar.f51271b)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            int hashCode;
            int hashCode2 = this.f51270a.hashCode() ^ 31;
            int i10 = (hashCode2 << 5) - hashCode2;
            String str = this.f51271b;
            if (str == null) {
                hashCode = 0;
            } else {
                hashCode = str.hashCode();
            }
            int i11 = hashCode ^ i10;
            return Long.hashCode(this.f51272c) ^ ((i11 << 5) - i11);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public n(int i10, Surface surface) {
        this(new a(new OutputConfiguration(i10, surface)));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static n l(OutputConfiguration outputConfiguration) {
        return new n(new a(outputConfiguration));
    }

    @Override // r.u, r.k.a
    public void c(Surface surface) {
        ((OutputConfiguration) i()).addSurface(surface);
    }

    @Override // r.l, r.u, r.k.a
    public void d(long j10) {
        ((a) this.f51275a).f51272c = j10;
    }

    @Override // r.l, r.u, r.k.a
    public void e(String str) {
        ((a) this.f51275a).f51271b = str;
    }

    @Override // r.l, r.u, r.k.a
    public String f() {
        return ((a) this.f51275a).f51271b;
    }

    @Override // r.l, r.u, r.k.a
    public void g() {
        ((OutputConfiguration) i()).enableSurfaceSharing();
    }

    @Override // r.l, r.u, r.k.a
    public Object i() {
        androidx.core.util.i.a(this.f51275a instanceof a);
        return ((a) this.f51275a).f51270a;
    }

    @Override // r.l, r.u
    final boolean j() {
        throw new AssertionError("isSurfaceSharingEnabled() should not be called on API >= 26");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public n(Object obj) {
        super(obj);
    }
}
