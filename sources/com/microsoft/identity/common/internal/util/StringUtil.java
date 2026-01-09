package com.microsoft.identity.common.internal.util;

import android.text.TextUtils;
import com.microsoft.identity.common.adal.internal.util.StringExtensions;
import com.microsoft.identity.common.logging.Logger;
import java.util.AbstractMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
/* loaded from: classes4.dex */
public final class StringUtil {
    private static final String TAG = "StringUtil";

    private StringUtil() {
    }

    public static boolean containsSubString(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return str.contains(str2);
    }

    public static String convertSetToString(Set<String> set, String str) {
        if (set != null && !set.isEmpty() && str != null) {
            StringBuilder sb2 = new StringBuilder();
            Iterator<String> it2 = set.iterator();
            sb2.append(it2.next());
            while (it2.hasNext()) {
                sb2.append(str);
                sb2.append(it2.next());
            }
            return sb2.toString();
        }
        return "";
    }

    public static boolean equalsIgnoreCase(String str, String str2) {
        if (str != str2 && (str == null || !str.equalsIgnoreCase(str2))) {
            return false;
        }
        return true;
    }

    public static Map.Entry<String, String> getTenantInfo(String str) {
        String str2;
        String str3;
        String str4 = TAG + ":getTenantInfo";
        String[] split = str.split("\\.");
        if (2 == split.length && !StringExtensions.isNullOrBlank(split[0]) && !StringExtensions.isNullOrBlank(split[1])) {
            str2 = split[0];
            str3 = split[1];
        } else {
            Logger.warn(str4, "We had a home account id that could not be split correctly, We expected it to split into 2 parts but instead we had " + split.length + " when splitting the string on dot ('.')");
            Logger.warnPII(str4, "We had a home account id that could not be split correctly, Its value was: '" + str + "', and we expected it to split into 2 parts but instead we had " + split.length + " when splitting the string on dot ('.')");
            str2 = null;
            str3 = null;
        }
        return new AbstractMap.SimpleEntry(str2, str3);
    }

    public static boolean isEmpty(String str) {
        if (str != null && str.trim().length() != 0) {
            return false;
        }
        return true;
    }

    public static String join(char c10, Iterable<String> iterable) {
        StringBuilder sb2 = new StringBuilder();
        char c11 = 0;
        for (String str : iterable) {
            if (c11 != 0) {
                sb2.append(c11);
            }
            sb2.append(str);
            c11 = c10;
        }
        return sb2.toString();
    }
}
