package yd;

import android.graphics.Bitmap;
import android.media.Image;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.GmsLogger;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.mlkit.common.MlKitException;
import java.nio.ByteBuffer;
/* compiled from: com.google.mlkit:vision-common@@17.3.0 */
@KeepForSdk
/* loaded from: classes2.dex */
public class d {

    /* renamed from: a  reason: collision with root package name */
    private static final GmsLogger f55196a = new GmsLogger("MLKitImageUtils", "");

    /* renamed from: b  reason: collision with root package name */
    private static final d f55197b = new d();

    private d() {
    }

    @KeepForSdk
    public static d b() {
        return f55197b;
    }

    @KeepForSdk
    public IObjectWrapper a(xd.a aVar) {
        int g10 = aVar.g();
        if (g10 != -1) {
            if (g10 != 17) {
                if (g10 != 35) {
                    if (g10 != 842094169) {
                        int g11 = aVar.g();
                        throw new MlKitException("Unsupported image format: " + g11, 3);
                    }
                } else {
                    return ObjectWrapper.wrap(aVar.i());
                }
            }
            return ObjectWrapper.wrap((ByteBuffer) Preconditions.checkNotNull(aVar.e()));
        }
        return ObjectWrapper.wrap((Bitmap) Preconditions.checkNotNull(aVar.d()));
    }

    @KeepForSdk
    public int c(xd.a aVar) {
        return aVar.g();
    }

    @KeepForSdk
    public int d(xd.a aVar) {
        if (aVar.g() == -1) {
            return ((Bitmap) Preconditions.checkNotNull(aVar.d())).getAllocationByteCount();
        }
        if (aVar.g() != 17 && aVar.g() != 842094169) {
            if (aVar.g() != 35) {
                return 0;
            }
            return (((Image.Plane[]) Preconditions.checkNotNull(aVar.j()))[0].getBuffer().limit() * 3) / 2;
        }
        return ((ByteBuffer) Preconditions.checkNotNull(aVar.e())).limit();
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0067 A[Catch: FileNotFoundException -> 0x00ca, TryCatch #5 {FileNotFoundException -> 0x00ca, blocks: (B:3:0x0004, B:5:0x000a, B:7:0x0018, B:33:0x006d, B:34:0x0082, B:45:0x00b3, B:47:0x00bd, B:36:0x0087, B:37:0x008b, B:38:0x0092, B:39:0x0096, B:40:0x009d, B:41:0x00a1, B:43:0x00a8, B:32:0x0067, B:29:0x0055, B:49:0x00c2, B:50:0x00c9), top: B:59:0x0004 }] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0087 A[Catch: FileNotFoundException -> 0x00ca, TryCatch #5 {FileNotFoundException -> 0x00ca, blocks: (B:3:0x0004, B:5:0x000a, B:7:0x0018, B:33:0x006d, B:34:0x0082, B:45:0x00b3, B:47:0x00bd, B:36:0x0087, B:37:0x008b, B:38:0x0092, B:39:0x0096, B:40:0x009d, B:41:0x00a1, B:43:0x00a8, B:32:0x0067, B:29:0x0055, B:49:0x00c2, B:50:0x00c9), top: B:59:0x0004 }] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x008b A[Catch: FileNotFoundException -> 0x00ca, TryCatch #5 {FileNotFoundException -> 0x00ca, blocks: (B:3:0x0004, B:5:0x000a, B:7:0x0018, B:33:0x006d, B:34:0x0082, B:45:0x00b3, B:47:0x00bd, B:36:0x0087, B:37:0x008b, B:38:0x0092, B:39:0x0096, B:40:0x009d, B:41:0x00a1, B:43:0x00a8, B:32:0x0067, B:29:0x0055, B:49:0x00c2, B:50:0x00c9), top: B:59:0x0004 }] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0092 A[Catch: FileNotFoundException -> 0x00ca, TryCatch #5 {FileNotFoundException -> 0x00ca, blocks: (B:3:0x0004, B:5:0x000a, B:7:0x0018, B:33:0x006d, B:34:0x0082, B:45:0x00b3, B:47:0x00bd, B:36:0x0087, B:37:0x008b, B:38:0x0092, B:39:0x0096, B:40:0x009d, B:41:0x00a1, B:43:0x00a8, B:32:0x0067, B:29:0x0055, B:49:0x00c2, B:50:0x00c9), top: B:59:0x0004 }] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0096 A[Catch: FileNotFoundException -> 0x00ca, TryCatch #5 {FileNotFoundException -> 0x00ca, blocks: (B:3:0x0004, B:5:0x000a, B:7:0x0018, B:33:0x006d, B:34:0x0082, B:45:0x00b3, B:47:0x00bd, B:36:0x0087, B:37:0x008b, B:38:0x0092, B:39:0x0096, B:40:0x009d, B:41:0x00a1, B:43:0x00a8, B:32:0x0067, B:29:0x0055, B:49:0x00c2, B:50:0x00c9), top: B:59:0x0004 }] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x009d A[Catch: FileNotFoundException -> 0x00ca, TryCatch #5 {FileNotFoundException -> 0x00ca, blocks: (B:3:0x0004, B:5:0x000a, B:7:0x0018, B:33:0x006d, B:34:0x0082, B:45:0x00b3, B:47:0x00bd, B:36:0x0087, B:37:0x008b, B:38:0x0092, B:39:0x0096, B:40:0x009d, B:41:0x00a1, B:43:0x00a8, B:32:0x0067, B:29:0x0055, B:49:0x00c2, B:50:0x00c9), top: B:59:0x0004 }] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00a1 A[Catch: FileNotFoundException -> 0x00ca, TryCatch #5 {FileNotFoundException -> 0x00ca, blocks: (B:3:0x0004, B:5:0x000a, B:7:0x0018, B:33:0x006d, B:34:0x0082, B:45:0x00b3, B:47:0x00bd, B:36:0x0087, B:37:0x008b, B:38:0x0092, B:39:0x0096, B:40:0x009d, B:41:0x00a1, B:43:0x00a8, B:32:0x0067, B:29:0x0055, B:49:0x00c2, B:50:0x00c9), top: B:59:0x0004 }] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00a8 A[Catch: FileNotFoundException -> 0x00ca, TryCatch #5 {FileNotFoundException -> 0x00ca, blocks: (B:3:0x0004, B:5:0x000a, B:7:0x0018, B:33:0x006d, B:34:0x0082, B:45:0x00b3, B:47:0x00bd, B:36:0x0087, B:37:0x008b, B:38:0x0092, B:39:0x0096, B:40:0x009d, B:41:0x00a1, B:43:0x00a8, B:32:0x0067, B:29:0x0055, B:49:0x00c2, B:50:0x00c9), top: B:59:0x0004 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.graphics.Bitmap e(android.content.ContentResolver r11, android.net.Uri r12) {
        /*
            Method dump skipped, instructions count: 238
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: yd.d.e(android.content.ContentResolver, android.net.Uri):android.graphics.Bitmap");
    }
}
