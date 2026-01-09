package ll;

import kotlin.jvm.internal.r;
import okio.a0;
/* compiled from: SegmentedByteString.kt */
/* loaded from: classes5.dex */
public final class c {
    public static final int a(int[] iArr, int i10, int i11, int i12) {
        r.g(iArr, "<this>");
        int i13 = i12 - 1;
        while (i11 <= i13) {
            int i14 = (i11 + i13) >>> 1;
            int i15 = iArr[i14];
            if (i15 < i10) {
                i11 = i14 + 1;
            } else if (i15 > i10) {
                i13 = i14 - 1;
            } else {
                return i14;
            }
        }
        return (-i11) - 1;
    }

    public static final int b(a0 a0Var, int i10) {
        r.g(a0Var, "<this>");
        int a10 = a(a0Var.A(), i10 + 1, 0, a0Var.B().length);
        if (a10 < 0) {
            return ~a10;
        }
        return a10;
    }
}
