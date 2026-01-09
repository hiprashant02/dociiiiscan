package r;

import android.hardware.camera2.params.OutputConfiguration;
import android.view.Surface;
import java.util.Objects;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: OutputConfigurationCompatApi24Impl.java */
/* loaded from: classes.dex */
public class l extends u {

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: OutputConfigurationCompatApi24Impl.java */
    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        final OutputConfiguration f51266a;

        /* renamed from: b  reason: collision with root package name */
        String f51267b;

        /* renamed from: c  reason: collision with root package name */
        boolean f51268c;

        /* renamed from: d  reason: collision with root package name */
        long f51269d = 1;

        a(OutputConfiguration outputConfiguration) {
            this.f51266a = outputConfiguration;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (!Objects.equals(this.f51266a, aVar.f51266a) || this.f51268c != aVar.f51268c || this.f51269d != aVar.f51269d || !Objects.equals(this.f51267b, aVar.f51267b)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            int hashCode;
            int hashCode2 = this.f51266a.hashCode() ^ 31;
            int i10 = (this.f51268c ? 1 : 0) ^ ((hashCode2 << 5) - hashCode2);
            int i11 = (i10 << 5) - i10;
            String str = this.f51267b;
            if (str == null) {
                hashCode = 0;
            } else {
                hashCode = str.hashCode();
            }
            int i12 = hashCode ^ i11;
            return Long.hashCode(this.f51269d) ^ ((i12 << 5) - i12);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public l(int i10, Surface surface) {
        this(new a(new OutputConfiguration(i10, surface)));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static l k(OutputConfiguration outputConfiguration) {
        return new l(new a(outputConfiguration));
    }

    @Override // r.u, r.k.a
    public Surface a() {
        return ((OutputConfiguration) i()).getSurface();
    }

    @Override // r.u, r.k.a
    public void d(long j10) {
        ((a) this.f51275a).f51269d = j10;
    }

    @Override // r.u, r.k.a
    public void e(String str) {
        ((a) this.f51275a).f51267b = str;
    }

    @Override // r.u, r.k.a
    public String f() {
        return ((a) this.f51275a).f51267b;
    }

    @Override // r.u, r.k.a
    public void g() {
        ((a) this.f51275a).f51268c = true;
    }

    @Override // r.u, r.k.a
    public Object i() {
        androidx.core.util.i.a(this.f51275a instanceof a);
        return ((a) this.f51275a).f51266a;
    }

    @Override // r.u
    boolean j() {
        return ((a) this.f51275a).f51268c;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public l(Object obj) {
        super(obj);
    }
}
