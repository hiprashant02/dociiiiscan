package androidx.camera.camera2.internal;

import android.hardware.camera2.CameraCharacteristics;
/* compiled from: Camera2PhysicalCameraInfoImpl.java */
/* loaded from: classes.dex */
public class g2 implements androidx.camera.core.s {

    /* renamed from: a  reason: collision with root package name */
    private final String f2270a;

    /* renamed from: b  reason: collision with root package name */
    private final q.c0 f2271b;

    /* renamed from: c  reason: collision with root package name */
    private final v.h f2272c;

    @Override // androidx.camera.core.s
    public int a() {
        return k(0);
    }

    public String b() {
        return this.f2270a;
    }

    @Override // androidx.camera.core.s
    public int d() {
        boolean z10;
        Integer num = (Integer) this.f2271b.a(CameraCharacteristics.LENS_FACING);
        if (num != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        androidx.core.util.i.b(z10, "Unable to get the lens facing of the camera.");
        return d4.a(num.intValue());
    }

    @Override // androidx.camera.core.s
    public int k(int i10) {
        int m10 = m();
        int b10 = y.b.b(i10);
        boolean z10 = true;
        if (1 != d()) {
            z10 = false;
        }
        return y.b.a(b10, m10, z10);
    }

    public v.h l() {
        return this.f2272c;
    }

    int m() {
        Integer num = (Integer) this.f2271b.a(CameraCharacteristics.SENSOR_ORIENTATION);
        androidx.core.util.i.g(num);
        return num.intValue();
    }
}
