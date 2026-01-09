package a0;

import androidx.camera.core.e1;
import androidx.camera.core.impl.i2;
import androidx.camera.core.impl.o;
import androidx.camera.core.impl.utils.ExifData;
/* compiled from: CameraCaptureResultImageInfo.java */
/* loaded from: classes.dex */
public final class b implements e1 {

    /* renamed from: a  reason: collision with root package name */
    private final o f15a;

    public b(o oVar) {
        this.f15a = oVar;
    }

    @Override // androidx.camera.core.e1
    public long a() {
        return this.f15a.a();
    }

    @Override // androidx.camera.core.e1
    public void b(ExifData.b bVar) {
        this.f15a.b(bVar);
    }

    @Override // androidx.camera.core.e1
    public i2 c() {
        return this.f15a.c();
    }

    @Override // androidx.camera.core.e1
    public int d() {
        return 0;
    }

    public o e() {
        return this.f15a;
    }
}
