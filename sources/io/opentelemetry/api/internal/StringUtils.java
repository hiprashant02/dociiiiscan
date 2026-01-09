package io.opentelemetry.api.internal;

import java.util.Objects;
import javax.annotation.concurrent.Immutable;
@Immutable
/* loaded from: classes5.dex */
public final class StringUtils {
    private StringUtils() {
    }

    @Contract("null -> true")
    public static boolean isNullOrEmpty(String str) {
        if (str != null && !str.isEmpty()) {
            return false;
        }
        return true;
    }

    private static boolean isPrintableChar(char c10) {
        if (c10 >= ' ' && c10 <= '~') {
            return true;
        }
        return false;
    }

    public static boolean isPrintableString(String str) {
        for (int i10 = 0; i10 < str.length(); i10++) {
            if (!isPrintableChar(str.charAt(i10))) {
                return false;
            }
        }
        return true;
    }

    public static String padLeft(String str, int i10) {
        return padStart(str, i10, '0');
    }

    private static String padStart(String str, int i10, char c10) {
        Objects.requireNonNull(str);
        if (str.length() >= i10) {
            return str;
        }
        StringBuilder sb2 = new StringBuilder(i10);
        for (int length = str.length(); length < i10; length++) {
            sb2.append(c10);
        }
        sb2.append(str);
        return sb2.toString();
    }
}
