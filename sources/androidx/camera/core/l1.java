package androidx.camera.core;

import android.graphics.Matrix;
import androidx.camera.core.impl.utils.ExifData;
/* compiled from: ImmutableImageInfo.java */
/* loaded from: classes.dex */
public abstract class l1 implements e1 {
    public static e1 e(androidx.camera.core.impl.i2 i2Var, long j10, int i10, Matrix matrix) {
        return new h(i2Var, j10, i10, matrix);
    }

    @Override // androidx.camera.core.e1
    public abstract long a();

    @Override // androidx.camera.core.e1
    public void b(ExifData.b bVar) {
        bVar.m(d());
    }

    @Override // androidx.camera.core.e1
    public abstract androidx.camera.core.impl.i2 c();

    @Override // androidx.camera.core.e1
    public abstract int d();

    public abstract Matrix f();
}
