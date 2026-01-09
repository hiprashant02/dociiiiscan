package jl;

import android.hardware.Camera;
/* compiled from: CameraWrapper.java */
/* loaded from: classes5.dex */
public class e {

    /* renamed from: a  reason: collision with root package name */
    public final Camera f47259a;

    /* renamed from: b  reason: collision with root package name */
    public final int f47260b;

    private e(Camera camera, int i10) {
        if (camera != null) {
            this.f47259a = camera;
            this.f47260b = i10;
            return;
        }
        throw new NullPointerException("Camera cannot be null");
    }

    public static e a(Camera camera, int i10) {
        if (camera == null) {
            return null;
        }
        return new e(camera, i10);
    }
}
