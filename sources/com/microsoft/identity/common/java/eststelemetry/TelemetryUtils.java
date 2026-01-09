package com.microsoft.identity.common.java.eststelemetry;

import com.microsoft.identity.common.java.telemetry.TelemetryEventStrings;
import com.microsoft.identity.common.java.util.StringUtil;
import lombok.NonNull;
/* loaded from: classes4.dex */
public class TelemetryUtils {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean getBooleanFromString(String str) {
        if (str != null && str.equals("1")) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @NonNull
    public static String getSchemaCompliantString(String str) {
        if (StringUtil.isNullOrEmpty(str)) {
            return "";
        }
        if (str.equals("true")) {
            return "1";
        }
        if (str.equals(TelemetryEventStrings.Value.FALSE)) {
            return "0";
        }
        return str;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static String getSchemaCompliantStringFromBoolean(boolean z10) {
        if (z10) {
            return "1";
        }
        return "0";
    }
}
