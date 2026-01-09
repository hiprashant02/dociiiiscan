package okhttp3.logging;

import java.io.EOFException;
import kotlin.jvm.internal.r;
import ok.g;
import okio.e;
/* compiled from: utf8.kt */
/* loaded from: classes5.dex */
public final class Utf8Kt {
    public static final boolean isProbablyUtf8(e isProbablyUtf8) {
        long e10;
        r.g(isProbablyUtf8, "$this$isProbablyUtf8");
        try {
            e eVar = new e();
            e10 = g.e(isProbablyUtf8.C0(), 64L);
            isProbablyUtf8.r(eVar, 0L, e10);
            for (int i10 = 0; i10 < 16; i10++) {
                if (!eVar.v0()) {
                    int u02 = eVar.u0();
                    if (Character.isISOControl(u02) && !Character.isWhitespace(u02)) {
                        return false;
                    }
                } else {
                    return true;
                }
            }
            return true;
        } catch (EOFException unused) {
            return false;
        }
    }
}
