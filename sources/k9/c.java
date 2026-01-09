package k9;

import com.facebook.spectrum.image.ImageSize;
import java.lang.ref.SoftReference;
/* compiled from: JsonStringEncoder.java */
/* loaded from: classes2.dex */
public final class c {

    /* renamed from: c  reason: collision with root package name */
    private static final char[] f47524c = a.d();

    /* renamed from: d  reason: collision with root package name */
    private static final byte[] f47525d = a.c();

    /* renamed from: e  reason: collision with root package name */
    protected static final ThreadLocal<SoftReference<c>> f47526e = new ThreadLocal<>();

    /* renamed from: a  reason: collision with root package name */
    protected n9.b f47527a;

    /* renamed from: b  reason: collision with root package name */
    protected final char[] f47528b;

    public c() {
        this.f47528b = r0;
        char[] cArr = {'\\', 0, '0', '0'};
    }

    private static int a(int i10, int i11) {
        if (i11 >= 56320 && i11 <= 57343) {
            return ((i10 - 55296) << 10) + ImageSize.MAX_IMAGE_SIDE_DIMENSION + (i11 - 56320);
        }
        throw new IllegalArgumentException("Broken surrogate pair: first char 0x" + Integer.toHexString(i10) + ", second 0x" + Integer.toHexString(i11) + "; illegal combination");
    }

    private static void b(int i10) {
        throw new IllegalArgumentException(i.d(i10));
    }

    public static c d() {
        c cVar;
        ThreadLocal<SoftReference<c>> threadLocal = f47526e;
        SoftReference<c> softReference = threadLocal.get();
        if (softReference == null) {
            cVar = null;
        } else {
            cVar = softReference.get();
        }
        if (cVar == null) {
            c cVar2 = new c();
            threadLocal.set(new SoftReference<>(cVar2));
            return cVar2;
        }
        return cVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00dc A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public byte[] c(java.lang.String r11) {
        /*
            Method dump skipped, instructions count: 239
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: k9.c.c(java.lang.String):byte[]");
    }
}
