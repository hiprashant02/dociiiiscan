package okhttp3;

import java.util.Comparator;
import kotlin.jvm.internal.r;
/* compiled from: CipherSuite.kt */
/* loaded from: classes5.dex */
public final class CipherSuite$Companion$ORDER_BY_NAME$1 implements Comparator<String> {
    @Override // java.util.Comparator
    public int compare(String a10, String b10) {
        r.g(a10, "a");
        r.g(b10, "b");
        int min = Math.min(a10.length(), b10.length());
        for (int i10 = 4; i10 < min; i10++) {
            char charAt = a10.charAt(i10);
            char charAt2 = b10.charAt(i10);
            if (charAt != charAt2) {
                return r.i(charAt, charAt2) < 0 ? -1 : 1;
            }
        }
        int length = a10.length();
        int length2 = b10.length();
        if (length != length2) {
            return length < length2 ? -1 : 1;
        }
        return 0;
    }
}
