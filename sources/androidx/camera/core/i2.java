package androidx.camera.core;

import android.graphics.Rect;
import android.util.Size;
import android.view.Surface;
import androidx.camera.core.impl.CameraInternal;
import java.io.Closeable;
import java.util.concurrent.Executor;
/* compiled from: SurfaceOutput.java */
/* loaded from: classes.dex */
public interface i2 extends Closeable {

    /* compiled from: SurfaceOutput.java */
    /* loaded from: classes.dex */
    public static abstract class a {
        public static a f(Size size, Rect rect, CameraInternal cameraInternal, int i10, boolean z10) {
            return new j(size, rect, cameraInternal, i10, z10);
        }

        public abstract CameraInternal a();

        public abstract Rect b();

        public abstract Size c();

        public abstract boolean d();

        public abstract int e();
    }

    /* compiled from: SurfaceOutput.java */
    /* loaded from: classes.dex */
    public static abstract class b {
        public static b c(int i10, i2 i2Var) {
            return new k(i10, i2Var);
        }

        public abstract int a();

        public abstract i2 b();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    void close();

    default int getFormat() {
        return 34;
    }

    Size getSize();

    void n0(float[] fArr, float[] fArr2);

    Surface p0(Executor executor, androidx.core.util.a<b> aVar);

    default void g(float[] fArr, float[] fArr2, boolean z10) {
    }
}
