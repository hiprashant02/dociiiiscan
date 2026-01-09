package com.bytedance.sdk.component.Ry;

import android.text.TextUtils;
import com.microsoft.identity.common.java.eststelemetry.SchemaConstants;
/* loaded from: classes.dex */
class qv {
    private static boolean Ry;

    /* JADX INFO: Access modifiers changed from: package-private */
    public static String Ry() {
        return "";
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static String Ry(Throwable th2) {
        StringBuilder sb2 = new StringBuilder("{\"code\":");
        sb2.append(th2 instanceof ACI ? ((ACI) th2).Ry : 0);
        sb2.append("}");
        return sb2.toString();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static String Ry(String str) {
        if (TextUtils.isEmpty(str)) {
            return "{\"code\":1}";
        }
        String substring = Ry ? str.substring(1, str.length() - 1) : "";
        String concat = "{\"code\":1,\"__data\":".concat(String.valueOf(str));
        if (!substring.isEmpty()) {
            return concat + SchemaConstants.SEPARATOR_COMMA + substring + "}";
        }
        return concat + "}";
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void Ry(boolean z10) {
        Ry = z10;
    }
}
