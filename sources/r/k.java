package r;

import android.hardware.camera2.params.OutputConfiguration;
import android.os.Build;
import android.view.Surface;
/* compiled from: OutputConfigurationCompat.java */
/* loaded from: classes.dex */
public final class k {

    /* renamed from: a  reason: collision with root package name */
    private final a f51265a;

    /* compiled from: OutputConfigurationCompat.java */
    /* loaded from: classes.dex */
    interface a {
        Surface a();

        void b(long j10);

        void c(Surface surface);

        void d(long j10);

        void e(String str);

        String f();

        void g();

        void h(int i10);

        Object i();
    }

    public k(int i10, Surface surface) {
        int i11 = Build.VERSION.SDK_INT;
        if (i11 >= 33) {
            this.f51265a = new t(i10, surface);
        } else if (i11 >= 28) {
            this.f51265a = new p(i10, surface);
        } else if (i11 >= 26) {
            this.f51265a = new n(i10, surface);
        } else {
            this.f51265a = new l(i10, surface);
        }
    }

    public static k j(Object obj) {
        a k10;
        if (obj == null) {
            return null;
        }
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 33) {
            k10 = t.n((OutputConfiguration) obj);
        } else if (i10 >= 28) {
            k10 = p.m((OutputConfiguration) obj);
        } else if (i10 >= 26) {
            k10 = n.l((OutputConfiguration) obj);
        } else {
            k10 = l.k((OutputConfiguration) obj);
        }
        if (k10 == null) {
            return null;
        }
        return new k(k10);
    }

    public void a(Surface surface) {
        this.f51265a.c(surface);
    }

    public void b() {
        this.f51265a.g();
    }

    public String c() {
        return this.f51265a.f();
    }

    public Surface d() {
        return this.f51265a.a();
    }

    public void e(long j10) {
        this.f51265a.d(j10);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof k)) {
            return false;
        }
        return this.f51265a.equals(((k) obj).f51265a);
    }

    public void f(int i10) {
        this.f51265a.h(i10);
    }

    public void g(String str) {
        this.f51265a.e(str);
    }

    public void h(long j10) {
        this.f51265a.b(j10);
    }

    public int hashCode() {
        return this.f51265a.hashCode();
    }

    public Object i() {
        return this.f51265a.i();
    }

    public k(OutputConfiguration outputConfiguration) {
        this.f51265a = t.n(outputConfiguration);
    }

    private k(a aVar) {
        this.f51265a = aVar;
    }
}
