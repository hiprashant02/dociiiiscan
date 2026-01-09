package androidx.camera.core;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.media.Image;
import androidx.camera.core.i1;
import java.nio.ByteBuffer;
/* compiled from: AndroidImageProxy.java */
/* loaded from: classes.dex */
final class a implements i1 {

    /* renamed from: a  reason: collision with root package name */
    private final Image f2698a;

    /* renamed from: b  reason: collision with root package name */
    private final C0029a[] f2699b;

    /* renamed from: c  reason: collision with root package name */
    private final e1 f2700c;

    /* compiled from: AndroidImageProxy.java */
    /* renamed from: androidx.camera.core.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    private static final class C0029a implements i1.a {

        /* renamed from: a  reason: collision with root package name */
        private final Image.Plane f2701a;

        C0029a(Image.Plane plane) {
            this.f2701a = plane;
        }

        @Override // androidx.camera.core.i1.a
        public int A() {
            return this.f2701a.getRowStride();
        }

        @Override // androidx.camera.core.i1.a
        public int B() {
            return this.f2701a.getPixelStride();
        }

        @Override // androidx.camera.core.i1.a
        public ByteBuffer z() {
            return this.f2701a.getBuffer();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public a(Image image) {
        this.f2698a = image;
        Image.Plane[] planes = image.getPlanes();
        if (planes != null) {
            this.f2699b = new C0029a[planes.length];
            for (int i10 = 0; i10 < planes.length; i10++) {
                this.f2699b[i10] = new C0029a(planes[i10]);
            }
        } else {
            this.f2699b = new C0029a[0];
        }
        this.f2700c = l1.e(androidx.camera.core.impl.i2.b(), image.getTimestamp(), 0, new Matrix());
    }

    @Override // androidx.camera.core.i1
    public e1 Q0() {
        return this.f2700c;
    }

    @Override // androidx.camera.core.i1
    public Image V0() {
        return this.f2698a;
    }

    @Override // androidx.camera.core.i1, java.lang.AutoCloseable
    public void close() {
        this.f2698a.close();
    }

    @Override // androidx.camera.core.i1
    public int getFormat() {
        return this.f2698a.getFormat();
    }

    @Override // androidx.camera.core.i1
    public int getHeight() {
        return this.f2698a.getHeight();
    }

    @Override // androidx.camera.core.i1
    public int getWidth() {
        return this.f2698a.getWidth();
    }

    @Override // androidx.camera.core.i1
    public i1.a[] j0() {
        return this.f2699b;
    }

    @Override // androidx.camera.core.i1
    public void p(Rect rect) {
        this.f2698a.setCropRect(rect);
    }
}
