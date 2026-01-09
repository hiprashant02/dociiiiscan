package com.microsoft.identity.common.java.util.ported;

import com.microsoft.identity.common.java.logging.Logger;
import lombok.NonNull;
/* loaded from: classes4.dex */
public final class ObjectUtils {
    private static String TAG = "ObjectUtils";

    private ObjectUtils() {
    }

    public static boolean equals(Object obj, Object obj2) {
        if (obj != obj2 && (obj == null || !obj.equals(obj2))) {
            return false;
        }
        return true;
    }

    public static void throwIfArgumentIsNull(Object obj, @NonNull String str, @NonNull String str2) {
        if (str != null) {
            if (str2 != null) {
                if (obj != null) {
                    return;
                }
                Logger.error(TAG + str2, str + " is null.", null);
                throw new NullPointerException(str + " is null.");
            }
            throw new NullPointerException("methodName is marked non-null but is null");
        }
        throw new NullPointerException("argumentName is marked non-null but is null");
    }
}
