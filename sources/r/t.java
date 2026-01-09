package r;

import android.hardware.camera2.params.OutputConfiguration;
import android.view.Surface;
/* compiled from: OutputConfigurationCompatApi33Impl.java */
/* loaded from: classes.dex */
public class t extends p {
    /* JADX INFO: Access modifiers changed from: package-private */
    public t(int i10, Surface surface) {
        this(new OutputConfiguration(i10, surface));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static t n(OutputConfiguration outputConfiguration) {
        return new t(outputConfiguration);
    }

    @Override // r.l, r.u, r.k.a
    public /* bridge */ /* synthetic */ Surface a() {
        return super.a();
    }

    @Override // r.u, r.k.a
    public void b(long j10) {
        if (j10 != -1) {
            ((OutputConfiguration) i()).setStreamUseCase(j10);
        }
    }

    @Override // r.n, r.u, r.k.a
    public /* bridge */ /* synthetic */ void c(Surface surface) {
        super.c(surface);
    }

    @Override // r.p, r.n, r.l, r.u, r.k.a
    public void d(long j10) {
        ((OutputConfiguration) i()).setDynamicRangeProfile(j10);
    }

    @Override // r.p, r.n, r.l, r.u, r.k.a
    public /* bridge */ /* synthetic */ void e(String str) {
        super.e(str);
    }

    @Override // r.u
    public /* bridge */ /* synthetic */ boolean equals(Object obj) {
        return super.equals(obj);
    }

    @Override // r.p, r.n, r.l, r.u, r.k.a
    public /* bridge */ /* synthetic */ String f() {
        return super.f();
    }

    @Override // r.n, r.l, r.u, r.k.a
    public /* bridge */ /* synthetic */ void g() {
        super.g();
    }

    @Override // r.u, r.k.a
    public void h(int i10) {
        ((OutputConfiguration) i()).setMirrorMode(i10);
    }

    @Override // r.u
    public /* bridge */ /* synthetic */ int hashCode() {
        return super.hashCode();
    }

    @Override // r.p, r.n, r.l, r.u, r.k.a
    public Object i() {
        androidx.core.util.i.a(this.f51275a instanceof OutputConfiguration);
        return this.f51275a;
    }

    t(Object obj) {
        super(obj);
    }
}
