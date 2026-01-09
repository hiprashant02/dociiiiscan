package io.opentelemetry.api.internal;

import javax.annotation.concurrent.Immutable;
@Immutable
/* loaded from: classes5.dex */
public final class Utils {
    private Utils() {
    }

    public static void checkArgument(boolean z10, String str) {
        if (z10) {
            return;
        }
        throw new IllegalArgumentException(str);
    }
}
