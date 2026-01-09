package x;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.media.Image;
import androidx.camera.core.i1;
import androidx.camera.core.impl.i2;
import androidx.camera.core.impl.utils.ExifData;
import androidx.camera.core.internal.utils.ImageUtil;
import java.nio.ByteBuffer;
import java.util.Objects;
/* compiled from: RgbaImageProxy.java */
/* loaded from: classes.dex */
public final class u0 implements i1 {

    /* renamed from: a  reason: collision with root package name */
    private final Object f54565a;

    /* renamed from: b  reason: collision with root package name */
    private final int f54566b;

    /* renamed from: c  reason: collision with root package name */
    private final int f54567c;

    /* renamed from: d  reason: collision with root package name */
    private final Rect f54568d;

    /* renamed from: e  reason: collision with root package name */
    i1.a[] f54569e;

    /* renamed from: f  reason: collision with root package name */
    private final androidx.camera.core.e1 f54570f;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: RgbaImageProxy.java */
    /* loaded from: classes.dex */
    public class a implements i1.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ int f54571a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ int f54572b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ ByteBuffer f54573c;

        a(int i10, int i11, ByteBuffer byteBuffer) {
            this.f54571a = i10;
            this.f54572b = i11;
            this.f54573c = byteBuffer;
        }

        @Override // androidx.camera.core.i1.a
        public int A() {
            return this.f54571a;
        }

        @Override // androidx.camera.core.i1.a
        public int B() {
            return this.f54572b;
        }

        @Override // androidx.camera.core.i1.a
        public ByteBuffer z() {
            return this.f54573c;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: RgbaImageProxy.java */
    /* loaded from: classes.dex */
    public class b implements androidx.camera.core.e1 {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ long f54574a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ int f54575b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ Matrix f54576c;

        b(long j10, int i10, Matrix matrix) {
            this.f54574a = j10;
            this.f54575b = i10;
            this.f54576c = matrix;
        }

        @Override // androidx.camera.core.e1
        public long a() {
            return this.f54574a;
        }

        @Override // androidx.camera.core.e1
        public void b(ExifData.b bVar) {
            throw new UnsupportedOperationException("Custom ImageProxy does not contain Exif data.");
        }

        @Override // androidx.camera.core.e1
        public i2 c() {
            throw new UnsupportedOperationException("Custom ImageProxy does not contain TagBundle");
        }

        @Override // androidx.camera.core.e1
        public int d() {
            return this.f54575b;
        }
    }

    public u0(f0.b0<Bitmap> b0Var) {
        this(b0Var.c(), b0Var.b(), b0Var.f(), b0Var.g(), b0Var.a().a());
    }

    private void b() {
        boolean z10;
        synchronized (this.f54565a) {
            if (this.f54569e != null) {
                z10 = true;
            } else {
                z10 = false;
            }
            androidx.core.util.i.j(z10, "The image is closed.");
        }
    }

    private static androidx.camera.core.e1 c(long j10, int i10, Matrix matrix) {
        return new b(j10, i10, matrix);
    }

    private static i1.a d(ByteBuffer byteBuffer, int i10, int i11) {
        return new a(i10, i11, byteBuffer);
    }

    @Override // androidx.camera.core.i1
    public androidx.camera.core.e1 Q0() {
        androidx.camera.core.e1 e1Var;
        synchronized (this.f54565a) {
            b();
            e1Var = this.f54570f;
        }
        return e1Var;
    }

    @Override // androidx.camera.core.i1
    public Image V0() {
        synchronized (this.f54565a) {
            b();
        }
        return null;
    }

    @Override // androidx.camera.core.i1, java.lang.AutoCloseable
    public void close() {
        synchronized (this.f54565a) {
            b();
            this.f54569e = null;
        }
    }

    @Override // androidx.camera.core.i1
    public int getFormat() {
        synchronized (this.f54565a) {
            b();
        }
        return 1;
    }

    @Override // androidx.camera.core.i1
    public int getHeight() {
        int i10;
        synchronized (this.f54565a) {
            b();
            i10 = this.f54567c;
        }
        return i10;
    }

    @Override // androidx.camera.core.i1
    public int getWidth() {
        int i10;
        synchronized (this.f54565a) {
            b();
            i10 = this.f54566b;
        }
        return i10;
    }

    @Override // androidx.camera.core.i1
    public i1.a[] j0() {
        i1.a[] aVarArr;
        synchronized (this.f54565a) {
            b();
            i1.a[] aVarArr2 = this.f54569e;
            Objects.requireNonNull(aVarArr2);
            aVarArr = aVarArr2;
        }
        return aVarArr;
    }

    @Override // androidx.camera.core.i1
    public void p(Rect rect) {
        synchronized (this.f54565a) {
            b();
            if (rect != null) {
                this.f54568d.set(rect);
            }
        }
    }

    public u0(Bitmap bitmap, Rect rect, int i10, Matrix matrix, long j10) {
        this(ImageUtil.f(bitmap), 4, bitmap.getWidth(), bitmap.getHeight(), rect, i10, matrix, j10);
    }

    public u0(ByteBuffer byteBuffer, int i10, int i11, int i12, Rect rect, int i13, Matrix matrix, long j10) {
        this.f54565a = new Object();
        this.f54566b = i11;
        this.f54567c = i12;
        this.f54568d = rect;
        this.f54570f = c(j10, i13, matrix);
        byteBuffer.rewind();
        this.f54569e = new i1.a[]{d(byteBuffer, i11 * i10, i10)};
    }
}
