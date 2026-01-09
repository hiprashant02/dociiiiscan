package okio;

import okio.e;
import org.opencv.android.LoaderCallbackInterface;
/* compiled from: Util.kt */
/* loaded from: classes5.dex */
public final class b {

    /* renamed from: a  reason: collision with root package name */
    private static final e.a f49592a = new e.a();

    /* renamed from: b  reason: collision with root package name */
    private static final int f49593b = -1234567890;

    public static final boolean a(byte[] a10, int i10, byte[] b10, int i11, int i12) {
        kotlin.jvm.internal.r.g(a10, "a");
        kotlin.jvm.internal.r.g(b10, "b");
        for (int i13 = 0; i13 < i12; i13++) {
            if (a10[i13 + i10] != b10[i13 + i11]) {
                return false;
            }
        }
        return true;
    }

    public static final void b(long j10, long j11, long j12) {
        if ((j11 | j12) >= 0 && j11 <= j10 && j10 - j11 >= j12) {
            return;
        }
        throw new ArrayIndexOutOfBoundsException("size=" + j10 + " offset=" + j11 + " byteCount=" + j12);
    }

    public static final int c() {
        return f49593b;
    }

    public static final e.a d() {
        return f49592a;
    }

    public static final int e(h hVar, int i10) {
        kotlin.jvm.internal.r.g(hVar, "<this>");
        if (i10 == f49593b) {
            return hVar.u();
        }
        return i10;
    }

    public static final int f(byte[] bArr, int i10) {
        kotlin.jvm.internal.r.g(bArr, "<this>");
        if (i10 == f49593b) {
            return bArr.length;
        }
        return i10;
    }

    public static final e.a g(e.a unsafeCursor) {
        kotlin.jvm.internal.r.g(unsafeCursor, "unsafeCursor");
        if (unsafeCursor == f49592a) {
            return new e.a();
        }
        return unsafeCursor;
    }

    public static final int h(int i10) {
        return ((i10 & LoaderCallbackInterface.INIT_FAILED) << 24) | (((-16777216) & i10) >>> 24) | ((16711680 & i10) >>> 8) | ((65280 & i10) << 8);
    }

    public static final short i(short s10) {
        int i10 = s10 & 65535;
        return (short) (((i10 & LoaderCallbackInterface.INIT_FAILED) << 8) | ((65280 & i10) >>> 8));
    }

    public static final String j(byte b10) {
        String t10;
        t10 = kotlin.text.u.t(new char[]{ll.b.f()[(b10 >> 4) & 15], ll.b.f()[b10 & 15]});
        return t10;
    }

    public static final String k(int i10) {
        String u10;
        if (i10 == 0) {
            return "0";
        }
        int i11 = 0;
        char[] cArr = {ll.b.f()[(i10 >> 28) & 15], ll.b.f()[(i10 >> 24) & 15], ll.b.f()[(i10 >> 20) & 15], ll.b.f()[(i10 >> 16) & 15], ll.b.f()[(i10 >> 12) & 15], ll.b.f()[(i10 >> 8) & 15], ll.b.f()[(i10 >> 4) & 15], ll.b.f()[i10 & 15]};
        while (i11 < 8 && cArr[i11] == '0') {
            i11++;
        }
        u10 = kotlin.text.u.u(cArr, i11, 8);
        return u10;
    }
}
