package androidx.camera.core.impl.utils;

import androidx.camera.core.impl.utils.ExifData;
import androidx.core.util.i;
import com.facebook.spectrum.image.ImageSize;
import java.io.BufferedOutputStream;
import java.io.FilterOutputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Map;
import org.opencv.android.LoaderCallbackInterface;
/* compiled from: ExifOutputStream.java */
/* loaded from: classes.dex */
public final class c extends FilterOutputStream {

    /* renamed from: g  reason: collision with root package name */
    private static final byte[] f3079g = "Exif\u0000\u0000".getBytes(b.f3071e);

    /* renamed from: a  reason: collision with root package name */
    private final ExifData f3080a;

    /* renamed from: b  reason: collision with root package name */
    private final byte[] f3081b;

    /* renamed from: c  reason: collision with root package name */
    private final ByteBuffer f3082c;

    /* renamed from: d  reason: collision with root package name */
    private int f3083d;

    /* renamed from: e  reason: collision with root package name */
    private int f3084e;

    /* renamed from: f  reason: collision with root package name */
    private int f3085f;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ExifOutputStream.java */
    /* loaded from: classes.dex */
    public static final class a {
        public static boolean a(short s10) {
            if (s10 >= -64 && s10 <= -49 && s10 != -60 && s10 != -56 && s10 != -52) {
                return true;
            }
            return false;
        }
    }

    public c(OutputStream outputStream, ExifData exifData) {
        super(new BufferedOutputStream(outputStream, ImageSize.MAX_IMAGE_SIDE_DIMENSION));
        this.f3081b = new byte[1];
        this.f3082c = ByteBuffer.allocate(4);
        this.f3083d = 0;
        this.f3080a = exifData;
    }

    private int b(int i10, byte[] bArr, int i11, int i12) {
        int min = Math.min(i12, i10 - this.f3082c.position());
        this.f3082c.put(bArr, i11, min);
        return min;
    }

    private void c(androidx.camera.core.impl.utils.a aVar) {
        d[] dVarArr;
        short s10;
        d[][] dVarArr2 = ExifData.f3050i;
        int[] iArr = new int[dVarArr2.length];
        int[] iArr2 = new int[dVarArr2.length];
        for (d dVar : ExifData.f3048g) {
            for (int i10 = 0; i10 < ExifData.f3050i.length; i10++) {
                this.f3080a.c(i10).remove(dVar.f3087b);
            }
        }
        if (!this.f3080a.c(1).isEmpty()) {
            this.f3080a.c(0).put(ExifData.f3048g[1].f3087b, b.f(0L, this.f3080a.d()));
        }
        if (!this.f3080a.c(2).isEmpty()) {
            this.f3080a.c(0).put(ExifData.f3048g[2].f3087b, b.f(0L, this.f3080a.d()));
        }
        if (!this.f3080a.c(3).isEmpty()) {
            this.f3080a.c(1).put(ExifData.f3048g[3].f3087b, b.f(0L, this.f3080a.d()));
        }
        for (int i11 = 0; i11 < ExifData.f3050i.length; i11++) {
            int i12 = 0;
            for (Map.Entry<String, b> entry : this.f3080a.c(i11).entrySet()) {
                int j10 = entry.getValue().j();
                if (j10 > 4) {
                    i12 += j10;
                }
            }
            iArr2[i11] = iArr2[i11] + i12;
        }
        int i13 = 8;
        for (int i14 = 0; i14 < ExifData.f3050i.length; i14++) {
            if (!this.f3080a.c(i14).isEmpty()) {
                iArr[i14] = i13;
                i13 += (this.f3080a.c(i14).size() * 12) + 2 + 4 + iArr2[i14];
            }
        }
        int i15 = i13 + 8;
        if (!this.f3080a.c(1).isEmpty()) {
            this.f3080a.c(0).put(ExifData.f3048g[1].f3087b, b.f(iArr[1], this.f3080a.d()));
        }
        if (!this.f3080a.c(2).isEmpty()) {
            this.f3080a.c(0).put(ExifData.f3048g[2].f3087b, b.f(iArr[2], this.f3080a.d()));
        }
        if (!this.f3080a.c(3).isEmpty()) {
            this.f3080a.c(1).put(ExifData.f3048g[3].f3087b, b.f(iArr[3], this.f3080a.d()));
        }
        aVar.n(i15);
        aVar.write(f3079g);
        if (this.f3080a.d() == ByteOrder.BIG_ENDIAN) {
            s10 = 19789;
        } else {
            s10 = 18761;
        }
        aVar.f(s10);
        aVar.b(this.f3080a.d());
        aVar.n(42);
        aVar.k(8L);
        for (int i16 = 0; i16 < ExifData.f3050i.length; i16++) {
            if (!this.f3080a.c(i16).isEmpty()) {
                aVar.n(this.f3080a.c(i16).size());
                int size = iArr[i16] + 2 + (this.f3080a.c(i16).size() * 12) + 4;
                for (Map.Entry<String, b> entry2 : this.f3080a.c(i16).entrySet()) {
                    int i17 = ((d) i.h(ExifData.b.f3058f.get(i16).get(entry2.getKey()), "Tag not supported: " + entry2.getKey() + ". Tag needs to be ported from ExifInterface to ExifData.")).f3086a;
                    b value = entry2.getValue();
                    int j11 = value.j();
                    aVar.n(i17);
                    aVar.n(value.f3075a);
                    aVar.d(value.f3076b);
                    if (j11 > 4) {
                        aVar.k(size);
                        size += j11;
                    } else {
                        aVar.write(value.f3078d);
                        if (j11 < 4) {
                            while (j11 < 4) {
                                aVar.c(0);
                                j11++;
                            }
                        }
                    }
                }
                aVar.k(0L);
                for (Map.Entry<String, b> entry3 : this.f3080a.c(i16).entrySet()) {
                    byte[] bArr = entry3.getValue().f3078d;
                    if (bArr.length > 4) {
                        aVar.write(bArr, 0, bArr.length);
                    }
                }
            }
        }
        aVar.b(ByteOrder.BIG_ENDIAN);
    }

    /* JADX WARN: Code restructure failed: missing block: B:44:0x0106, code lost:
        if (r9 <= 0) goto L12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0108, code lost:
        ((java.io.FilterOutputStream) r6).out.write(r7, r8, r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x010d, code lost:
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:?, code lost:
        return;
     */
    @Override // java.io.FilterOutputStream, java.io.OutputStream
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void write(byte[] r7, int r8, int r9) {
        /*
            Method dump skipped, instructions count: 270
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.camera.core.impl.utils.c.write(byte[], int, int):void");
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public void write(int i10) {
        byte[] bArr = this.f3081b;
        bArr[0] = (byte) (i10 & LoaderCallbackInterface.INIT_FAILED);
        write(bArr);
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public void write(byte[] bArr) {
        write(bArr, 0, bArr.length);
    }
}
