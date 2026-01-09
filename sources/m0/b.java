package m0;

import android.media.Image;
import android.media.ImageWriter;
import android.os.Build;
import android.util.Size;
import android.view.Surface;
import androidx.camera.core.i1;
import androidx.camera.core.impl.y0;
import androidx.camera.core.k1;
import androidx.camera.core.n1;
import androidx.camera.extensions.internal.compat.quirk.CaptureOutputSurfaceOccupiedQuirk;
/* compiled from: CaptureOutputSurfaceForCaptureProcessor.java */
/* loaded from: classes.dex */
public class b {

    /* renamed from: b */
    private final ImageWriter f48641b;

    /* renamed from: c */
    private final y0 f48642c;

    /* renamed from: e */
    private final Surface f48644e;

    /* renamed from: f */
    private final boolean f48645f;

    /* renamed from: g */
    private final boolean f48646g;

    /* renamed from: a */
    private final Object f48640a = new Object();

    /* renamed from: d */
    private boolean f48643d = false;

    /* renamed from: h */
    long f48647h = -1;

    /* compiled from: CaptureOutputSurfaceForCaptureProcessor.java */
    /* loaded from: classes.dex */
    public static final class a {
        static void a(Image image, long j10) {
            image.setTimestamp(j10);
        }
    }

    /* compiled from: CaptureOutputSurfaceForCaptureProcessor.java */
    /* renamed from: m0.b$b */
    /* loaded from: classes.dex */
    public static final class C0627b {
        static void a(ImageWriter imageWriter) {
            imageWriter.close();
        }

        static ImageWriter b(Surface surface, int i10, int i11) {
            ImageWriter newInstance;
            newInstance = ImageWriter.newInstance(surface, i10, i11);
            return newInstance;
        }

        static void c(ImageWriter imageWriter, Image image) {
            imageWriter.queueInputImage(image);
        }
    }

    public b(Surface surface, Size size, boolean z10) {
        boolean z11 = false;
        this.f48646g = z10;
        z11 = (androidx.camera.extensions.internal.compat.quirk.a.b(CaptureOutputSurfaceOccupiedQuirk.class) != null || z10) ? true : true;
        this.f48645f = z11;
        if (Build.VERSION.SDK_INT >= 29 && z11) {
            n1.a("CaptureOutputSurface", "Enabling intermediate surface");
            y0 a10 = k1.a(size.getWidth(), size.getHeight(), 35, 2);
            this.f48642c = a10;
            this.f48644e = a10.a();
            this.f48641b = C0627b.b(surface, 2, 35);
            a10.g(new m0.a(this), androidx.camera.core.impl.utils.executor.a.a());
            return;
        }
        this.f48644e = surface;
        this.f48642c = null;
        this.f48641b = null;
    }

    public /* synthetic */ void d(y0 y0Var) {
        Image V0;
        synchronized (this.f48640a) {
            if (this.f48643d) {
                return;
            }
            i1 h10 = y0Var.h();
            if (h10 != null && (V0 = h10.V0()) != null) {
                if (this.f48646g) {
                    long j10 = this.f48647h;
                    if (j10 != -1) {
                        a.a(V0, j10);
                    }
                }
                C0627b.c(this.f48641b, V0);
            }
        }
    }

    public void b() {
        synchronized (this.f48640a) {
            this.f48643d = true;
            if (Build.VERSION.SDK_INT >= 29 && this.f48645f) {
                this.f48642c.e();
                this.f48642c.close();
                C0627b.a(this.f48641b);
            }
        }
    }

    public Surface c() {
        return this.f48644e;
    }

    public void e(long j10) {
        if (this.f48646g) {
            this.f48647h = j10;
        }
    }
}
