package androidx.camera.core;

import android.media.Image;
import android.media.ImageReader;
import android.view.Surface;
import androidx.camera.core.impl.y0;
import java.util.concurrent.Executor;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: AndroidImageReaderProxy.java */
/* loaded from: classes.dex */
public class d implements androidx.camera.core.impl.y0 {

    /* renamed from: a  reason: collision with root package name */
    private final ImageReader f2739a;

    /* renamed from: b  reason: collision with root package name */
    private final Object f2740b = new Object();

    /* renamed from: c  reason: collision with root package name */
    private boolean f2741c = true;

    /* JADX INFO: Access modifiers changed from: package-private */
    public d(ImageReader imageReader) {
        this.f2739a = imageReader;
    }

    private boolean j(RuntimeException runtimeException) {
        return "ImageReaderContext is not initialized".equals(runtimeException.getMessage());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void k(y0.a aVar) {
        aVar.a(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void l(Executor executor, final y0.a aVar, ImageReader imageReader) {
        synchronized (this.f2740b) {
            if (!this.f2741c) {
                executor.execute(new Runnable() { // from class: androidx.camera.core.c
                    @Override // java.lang.Runnable
                    public final void run() {
                        d.this.k(aVar);
                    }
                });
            }
        }
    }

    @Override // androidx.camera.core.impl.y0
    public Surface a() {
        Surface surface;
        synchronized (this.f2740b) {
            surface = this.f2739a.getSurface();
        }
        return surface;
    }

    @Override // androidx.camera.core.impl.y0
    public i1 c() {
        Image image;
        synchronized (this.f2740b) {
            try {
                image = this.f2739a.acquireLatestImage();
            } catch (RuntimeException e10) {
                if (j(e10)) {
                    image = null;
                } else {
                    throw e10;
                }
            }
            if (image == null) {
                return null;
            }
            return new a(image);
        }
    }

    @Override // androidx.camera.core.impl.y0
    public void close() {
        synchronized (this.f2740b) {
            this.f2739a.close();
        }
    }

    @Override // androidx.camera.core.impl.y0
    public int d() {
        int imageFormat;
        synchronized (this.f2740b) {
            imageFormat = this.f2739a.getImageFormat();
        }
        return imageFormat;
    }

    @Override // androidx.camera.core.impl.y0
    public void e() {
        synchronized (this.f2740b) {
            this.f2741c = true;
            this.f2739a.setOnImageAvailableListener(null, null);
        }
    }

    @Override // androidx.camera.core.impl.y0
    public int f() {
        int maxImages;
        synchronized (this.f2740b) {
            maxImages = this.f2739a.getMaxImages();
        }
        return maxImages;
    }

    @Override // androidx.camera.core.impl.y0
    public void g(final y0.a aVar, final Executor executor) {
        synchronized (this.f2740b) {
            this.f2741c = false;
            this.f2739a.setOnImageAvailableListener(new ImageReader.OnImageAvailableListener() { // from class: androidx.camera.core.b
                @Override // android.media.ImageReader.OnImageAvailableListener
                public final void onImageAvailable(ImageReader imageReader) {
                    d.this.l(executor, aVar, imageReader);
                }
            }, y.h.a());
        }
    }

    @Override // androidx.camera.core.impl.y0
    public int getHeight() {
        int height;
        synchronized (this.f2740b) {
            height = this.f2739a.getHeight();
        }
        return height;
    }

    @Override // androidx.camera.core.impl.y0
    public int getWidth() {
        int width;
        synchronized (this.f2740b) {
            width = this.f2739a.getWidth();
        }
        return width;
    }

    @Override // androidx.camera.core.impl.y0
    public i1 h() {
        Image image;
        synchronized (this.f2740b) {
            try {
                image = this.f2739a.acquireNextImage();
            } catch (RuntimeException e10) {
                if (j(e10)) {
                    image = null;
                } else {
                    throw e10;
                }
            }
            if (image == null) {
                return null;
            }
            return new a(image);
        }
    }
}
