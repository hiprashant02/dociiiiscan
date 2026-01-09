package xd;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.media.Image;
import android.net.Uri;
import android.os.SystemClock;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.mlkit_vision_common.zzms;
import com.google.android.gms.internal.mlkit_vision_common.zzmu;
import com.google.mlkit.common.sdkinternal.h;
import java.nio.ByteBuffer;
import javax.annotation.concurrent.Immutable;
import yd.c;
import yd.d;
/* compiled from: com.google.mlkit:vision-common@@17.3.0 */
@Immutable
/* loaded from: classes2.dex */
public class a implements h {

    /* renamed from: a  reason: collision with root package name */
    private volatile Bitmap f54729a;

    /* renamed from: b  reason: collision with root package name */
    private volatile ByteBuffer f54730b;

    /* renamed from: c  reason: collision with root package name */
    private volatile b f54731c;

    /* renamed from: d  reason: collision with root package name */
    private final int f54732d;

    /* renamed from: e  reason: collision with root package name */
    private final int f54733e;

    /* renamed from: f  reason: collision with root package name */
    private final int f54734f;

    /* renamed from: g  reason: collision with root package name */
    private final int f54735g;

    /* renamed from: h  reason: collision with root package name */
    private final Matrix f54736h;

    private a(Bitmap bitmap, int i10) {
        this.f54729a = (Bitmap) Preconditions.checkNotNull(bitmap);
        this.f54732d = bitmap.getWidth();
        this.f54733e = bitmap.getHeight();
        m(i10);
        this.f54734f = i10;
        this.f54735g = -1;
        this.f54736h = null;
    }

    public static a a(Bitmap bitmap, int i10) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        a aVar = new a(bitmap, i10);
        o(-1, 1, elapsedRealtime, bitmap.getHeight(), bitmap.getWidth(), bitmap.getAllocationByteCount(), i10);
        return aVar;
    }

    public static a b(Context context, Uri uri) {
        Preconditions.checkNotNull(context, "Please provide a valid Context");
        Preconditions.checkNotNull(uri, "Please provide a valid imageUri");
        long elapsedRealtime = SystemClock.elapsedRealtime();
        Bitmap e10 = d.b().e(context.getContentResolver(), uri);
        a aVar = new a(e10, 0);
        o(-1, 4, elapsedRealtime, e10.getHeight(), e10.getWidth(), e10.getAllocationByteCount(), 0);
        return aVar;
    }

    public static a c(Image image, int i10) {
        return n(image, i10, null);
    }

    private static int m(int i10) {
        boolean z10 = true;
        if (i10 != 0 && i10 != 90 && i10 != 180) {
            if (i10 == 270) {
                i10 = 270;
            } else {
                z10 = false;
            }
        }
        Preconditions.checkArgument(z10, "Invalid rotation. Only 0, 90, 180, 270 are supported currently.");
        return i10;
    }

    private static a n(Image image, int i10, Matrix matrix) {
        a aVar;
        int limit;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        Preconditions.checkNotNull(image, "Please provide a valid image");
        m(i10);
        boolean z10 = true;
        if (image.getFormat() != 256 && image.getFormat() != 35) {
            z10 = false;
        }
        Preconditions.checkArgument(z10, "Only JPEG and YUV_420_888 are supported now");
        Image.Plane[] planes = image.getPlanes();
        if (image.getFormat() == 256) {
            limit = image.getPlanes()[0].getBuffer().limit();
            aVar = new a(c.f().c(image, i10), 0);
        } else {
            for (Image.Plane plane : planes) {
                if (plane.getBuffer() != null) {
                    plane.getBuffer().rewind();
                }
            }
            aVar = new a(image, image.getWidth(), image.getHeight(), i10, matrix);
            limit = (image.getPlanes()[0].getBuffer().limit() * 3) / 2;
        }
        int i11 = limit;
        a aVar2 = aVar;
        o(image.getFormat(), 5, elapsedRealtime, image.getHeight(), image.getWidth(), i11, i10);
        return aVar2;
    }

    private static void o(int i10, int i11, long j10, int i12, int i13, int i14, int i15) {
        zzmu.zza(zzms.zzb("vision-common"), i10, i11, j10, i12, i13, i14, i15);
    }

    @KeepForSdk
    public Bitmap d() {
        return this.f54729a;
    }

    @KeepForSdk
    public ByteBuffer e() {
        return this.f54730b;
    }

    @KeepForSdk
    public Matrix f() {
        return this.f54736h;
    }

    @KeepForSdk
    public int g() {
        return this.f54735g;
    }

    @KeepForSdk
    public int h() {
        return this.f54733e;
    }

    @KeepForSdk
    public Image i() {
        if (this.f54731c == null) {
            return null;
        }
        return this.f54731c.a();
    }

    @KeepForSdk
    public Image.Plane[] j() {
        if (this.f54731c == null) {
            return null;
        }
        return this.f54731c.b();
    }

    @KeepForSdk
    public int k() {
        return this.f54734f;
    }

    @KeepForSdk
    public int l() {
        return this.f54732d;
    }

    private a(Image image, int i10, int i11, int i12, Matrix matrix) {
        Preconditions.checkNotNull(image);
        this.f54731c = new b(image);
        this.f54732d = i10;
        this.f54733e = i11;
        m(i12);
        this.f54734f = i12;
        this.f54735g = 35;
        this.f54736h = matrix;
    }
}
