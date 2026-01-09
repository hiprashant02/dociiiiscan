package r;

import android.util.Size;
import android.view.Surface;
import java.util.List;
import java.util.Objects;
import r.k;
/* compiled from: OutputConfigurationCompatBaseImpl.java */
/* loaded from: classes.dex */
class u implements k.a {

    /* renamed from: a  reason: collision with root package name */
    final Object f51275a;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: OutputConfigurationCompatBaseImpl.java */
    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        final List<Surface> f51276a;

        /* renamed from: b  reason: collision with root package name */
        final Size f51277b;

        /* renamed from: c  reason: collision with root package name */
        final int f51278c;

        /* renamed from: d  reason: collision with root package name */
        final int f51279d;

        /* renamed from: e  reason: collision with root package name */
        String f51280e;

        /* renamed from: f  reason: collision with root package name */
        boolean f51281f;

        /* renamed from: g  reason: collision with root package name */
        long f51282g;

        public boolean equals(Object obj) {
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (!this.f51277b.equals(aVar.f51277b) || this.f51278c != aVar.f51278c || this.f51279d != aVar.f51279d || this.f51281f != aVar.f51281f || this.f51282g != aVar.f51282g || !Objects.equals(this.f51280e, aVar.f51280e)) {
                return false;
            }
            int min = Math.min(this.f51276a.size(), aVar.f51276a.size());
            for (int i10 = 0; i10 < min; i10++) {
                if (this.f51276a.get(i10) != aVar.f51276a.get(i10)) {
                    return false;
                }
            }
            return true;
        }

        public int hashCode() {
            int hashCode;
            int hashCode2 = this.f51276a.hashCode() ^ 31;
            int i10 = this.f51279d ^ ((hashCode2 << 5) - hashCode2);
            int hashCode3 = this.f51277b.hashCode() ^ ((i10 << 5) - i10);
            int i11 = this.f51278c ^ ((hashCode3 << 5) - hashCode3);
            int i12 = (this.f51281f ? 1 : 0) ^ ((i11 << 5) - i11);
            int i13 = (i12 << 5) - i12;
            String str = this.f51280e;
            if (str == null) {
                hashCode = 0;
            } else {
                hashCode = str.hashCode();
            }
            int i14 = hashCode ^ i13;
            return Long.hashCode(this.f51282g) ^ ((i14 << 5) - i14);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public u(Object obj) {
        this.f51275a = obj;
    }

    @Override // r.k.a
    public Surface a() {
        List<Surface> list = ((a) this.f51275a).f51276a;
        if (list.size() == 0) {
            return null;
        }
        return list.get(0);
    }

    @Override // r.k.a
    public void c(Surface surface) {
        androidx.core.util.i.h(surface, "Surface must not be null");
        if (a() != surface) {
            if (!j()) {
                throw new IllegalStateException("Cannot have 2 surfaces for a non-sharing configuration");
            }
            throw new IllegalArgumentException("Exceeds maximum number of surfaces");
        }
        throw new IllegalStateException("Surface is already added!");
    }

    @Override // r.k.a
    public void d(long j10) {
        ((a) this.f51275a).f51282g = j10;
    }

    @Override // r.k.a
    public void e(String str) {
        ((a) this.f51275a).f51280e = str;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof u)) {
            return false;
        }
        return Objects.equals(this.f51275a, ((u) obj).f51275a);
    }

    @Override // r.k.a
    public String f() {
        return ((a) this.f51275a).f51280e;
    }

    @Override // r.k.a
    public void g() {
        ((a) this.f51275a).f51281f = true;
    }

    public int hashCode() {
        return this.f51275a.hashCode();
    }

    @Override // r.k.a
    public Object i() {
        return null;
    }

    boolean j() {
        return ((a) this.f51275a).f51281f;
    }

    @Override // r.k.a
    public void b(long j10) {
    }

    @Override // r.k.a
    public void h(int i10) {
    }
}
