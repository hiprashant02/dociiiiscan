package r;

import android.hardware.camera2.params.OutputConfiguration;
import android.view.Surface;
import java.util.Objects;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: OutputConfigurationCompatApi28Impl.java */
/* loaded from: classes.dex */
public class p extends n {

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: OutputConfigurationCompatApi28Impl.java */
    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        final OutputConfiguration f51273a;

        /* renamed from: b  reason: collision with root package name */
        long f51274b = 1;

        a(OutputConfiguration outputConfiguration) {
            this.f51273a = outputConfiguration;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (!Objects.equals(this.f51273a, aVar.f51273a) || this.f51274b != aVar.f51274b) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            int hashCode = this.f51273a.hashCode() ^ 31;
            return Long.hashCode(this.f51274b) ^ ((hashCode << 5) - hashCode);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public p(int i10, Surface surface) {
        this(new a(new OutputConfiguration(i10, surface)));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static p m(OutputConfiguration outputConfiguration) {
        return new p(new a(outputConfiguration));
    }

    @Override // r.n, r.l, r.u, r.k.a
    public void d(long j10) {
        ((a) this.f51275a).f51274b = j10;
    }

    @Override // r.n, r.l, r.u, r.k.a
    public void e(String str) {
        ((OutputConfiguration) i()).setPhysicalCameraId(str);
    }

    @Override // r.n, r.l, r.u, r.k.a
    public String f() {
        return null;
    }

    @Override // r.n, r.l, r.u, r.k.a
    public Object i() {
        androidx.core.util.i.a(this.f51275a instanceof a);
        return ((a) this.f51275a).f51273a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public p(Object obj) {
        super(obj);
    }
}
