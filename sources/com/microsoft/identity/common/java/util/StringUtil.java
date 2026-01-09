package com.microsoft.identity.common.java.util;

import com.microsoft.identity.common.java.AuthenticationConstants;
import com.microsoft.identity.common.java.authscheme.TokenAuthenticationScheme;
import com.microsoft.identity.common.java.logging.Logger;
import com.microsoft.identity.common.java.util.ported.ObjectUtils;
import gj.a;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.text.SimpleDateFormat;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.StringTokenizer;
import java.util.TimeZone;
import java.util.UUID;
import java.util.regex.Pattern;
import lombok.NonNull;
/* loaded from: classes4.dex */
public class StringUtil {
    private static final String RFC3339_DATE_FORMAT = "yyyy-MM-dd'T'HH:mm:ss'Z'";
    private static String TAG = "StringUtil";
    private static final String TOKEN_HASH_ALGORITHM = "SHA256";

    @NonNull
    public static String RFC3339DateToString(@NonNull Date date) {
        if (date != null) {
            Logger.verbose(TAG + "RFC3339DateToString", "RFC3339DateToString is called.");
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat(RFC3339_DATE_FORMAT, Locale.US);
            simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
            return simpleDateFormat.format(date);
        }
        throw new NullPointerException("date is marked non-null but is null");
    }

    @NonNull
    public static Date RFC3339StringToDate(@NonNull String str) {
        if (str != null) {
            Logger.verbose(TAG + "RFC3339StringToDate", "RFC3339StringToDate is called.");
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat(RFC3339_DATE_FORMAT, Locale.US);
            simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
            return simpleDateFormat.parse(str);
        }
        throw new NullPointerException("dateStr is marked non-null but is null");
    }

    public static byte[] base64Decode(@NonNull String str) {
        if (str != null) {
            return a.a(str, 2);
        }
        throw new NullPointerException("encodedString is marked non-null but is null");
    }

    public static byte[] base64DecodeUrlSafeString(@NonNull String str) {
        if (str != null) {
            return a.a(str, 11);
        }
        throw new NullPointerException("encodedString is marked non-null but is null");
    }

    public static String base64Encode(byte[] bArr) {
        return a.f(bArr, 2);
    }

    public static boolean containsSubString(String str, String str2) {
        if (isNullOrEmpty(str)) {
            return false;
        }
        return str.contains(str2);
    }

    public static String createHash(String str) {
        if (!isNullOrEmpty(str)) {
            MessageDigest messageDigest = MessageDigest.getInstance(TOKEN_HASH_ALGORITHM);
            Charset charset = AuthenticationConstants.ENCODING_UTF8;
            return new String(a.d(messageDigest.digest(str.getBytes(charset)), 2), charset);
        }
        return str;
    }

    public static String encodeUrlSafeString(@NonNull byte[] bArr) {
        if (bArr != null) {
            return a.f(bArr, 11);
        }
        throw new NullPointerException("bytesToEncode is marked non-null but is null");
    }

    public static boolean equalsIgnoreCase(String str, String str2) {
        if (!ObjectUtils.equals(str, str2) && (str == null || !str.equalsIgnoreCase(str2))) {
            return false;
        }
        return true;
    }

    public static boolean equalsIgnoreCaseTrim(String str, String str2) {
        if (str != str2 && (str2 == null || !equalsIgnoreCase(str, str2.trim()))) {
            return false;
        }
        return true;
    }

    public static boolean equalsIgnoreCaseTrimBoth(String str, String str2) {
        String str3;
        if (str != null) {
            str3 = str.trim();
        } else {
            str3 = null;
        }
        return equalsIgnoreCaseTrim(str3, str2);
    }

    public static String fromByteArray(byte[] bArr) {
        return new String(bArr, AuthenticationConstants.ENCODING_UTF8);
    }

    public static String getStackTraceAsString(@NonNull Throwable th2) {
        if (th2 != null) {
            PrintWriter printWriter = new PrintWriter(new StringWriter());
            th2.printStackTrace(printWriter);
            return printWriter.toString();
        }
        throw new NullPointerException("throwable is marked non-null but is null");
    }

    public static List<String> getStringTokens(String str, String str2) {
        StringTokenizer stringTokenizer = new StringTokenizer(str, str2);
        ArrayList arrayList = new ArrayList();
        while (stringTokenizer.hasMoreTokens()) {
            String nextToken = stringTokenizer.nextToken();
            if (!isNullOrEmpty(nextToken)) {
                arrayList.add(nextToken);
            }
        }
        return arrayList;
    }

    public static Map.Entry<String, String> getTenantInfo(@NonNull String str) {
        String str2;
        String str3;
        if (str != null) {
            String[] split = str.split("\\.");
            if (2 == split.length && !isNullOrEmpty(split[0]) && !isNullOrEmpty(split[1])) {
                str2 = split[0];
                str3 = split[1];
            } else {
                String str4 = TAG;
                Logger.warn(str4, "We had a home account id that could not be split correctly, We expected it to split into 2 parts but instead we had " + split.length + " when splitting the string on dot ('.')");
                String str5 = TAG;
                Logger.warnPII(str5, "We had a home account id that could not be split correctly, Its value was: '" + str + "', and we expected it to split into 2 parts but instead we had " + split.length + " when splitting the string on dot ('.')");
                str2 = null;
                str3 = null;
            }
            return new AbstractMap.SimpleEntry(str2, str3);
        }
        throw new NullPointerException("homeAccountId is marked non-null but is null");
    }

    public static String getUIdFromHomeAccountId(String str) {
        if (!isNullOrEmpty(str)) {
            String[] split = str.split(Pattern.quote("."));
            if (split.length == 2) {
                Logger.info(TAG + ":getUIdFromHomeAccountId", "Home account id is tenanted, returning uid ");
                return split[0];
            } else if (split.length == 1) {
                Logger.info(TAG + ":getUIdFromHomeAccountId", "Home account id not tenanted, it's the uid added by v1 broker ");
                return split[0];
            }
        }
        Logger.warn(TAG + ":getUIdFromHomeAccountId", "Home Account id doesn't have uid or tenant id information, returning null ");
        return null;
    }

    public static boolean hasPrefixInHeader(String str, String str2) {
        if (str.startsWith(str2) && str.length() > str2.length() + 2 && Character.isWhitespace(str.charAt(str2.length()))) {
            return true;
        }
        return false;
    }

    public static boolean isNullOrEmpty(String str) {
        if (str != null && str.trim().length() != 0) {
            return false;
        }
        return true;
    }

    public static boolean isUuid(@NonNull String str) {
        if (str != null) {
            try {
                UUID.fromString(str);
                return true;
            } catch (IllegalArgumentException unused) {
                return false;
            }
        }
        throw new NullPointerException("inputString is marked non-null but is null");
    }

    public static <T extends CharSequence> String join(CharSequence charSequence, @NonNull Iterable<T> iterable) {
        if (iterable != null) {
            Iterator<T> it2 = iterable.iterator();
            if (!it2.hasNext()) {
                return "";
            }
            T next = it2.next();
            if (!it2.hasNext()) {
                if (next instanceof String) {
                    return (String) next;
                }
                return next.toString();
            }
            StringBuilder sb2 = new StringBuilder();
            sb2.append((CharSequence) next);
            while (it2.hasNext()) {
                sb2.append(charSequence);
                sb2.append((CharSequence) it2.next());
            }
            return sb2.toString();
        }
        throw new NullPointerException("segments is marked non-null but is null");
    }

    public static String removeQuoteInHeaderValue(String str) {
        if (!isNullOrEmpty(str)) {
            return str.replace("\"", "");
        }
        return null;
    }

    public static String sanitizeNull(String str) {
        if (str == null) {
            return "";
        }
        return str;
    }

    public static String sanitizeNullAndLowercaseAndTrim(String str) {
        if (str == null) {
            return "";
        }
        return str.toLowerCase(Locale.US).trim();
    }

    public static ArrayList<String> splitWithQuotes(String str, char c10) {
        ArrayList<String> arrayList = new ArrayList<>();
        int i10 = 0;
        boolean z10 = false;
        for (int i11 = 0; i11 < str.length(); i11++) {
            if (str.charAt(i11) == c10 && !z10) {
                String substring = str.substring(i10, i11);
                if (!isNullOrEmpty(substring.trim())) {
                    arrayList.add(substring);
                }
                i10 = i11 + 1;
            } else if (str.charAt(i11) == '\"') {
                z10 = !z10;
            }
        }
        String substring2 = str.substring(i10);
        if (!isNullOrEmpty(substring2.trim())) {
            arrayList.add(substring2);
        }
        return arrayList;
    }

    public static void throwIfArgumentIsNullOrEmpty(String str, @NonNull String str2, @NonNull String str3) {
        if (str2 != null) {
            if (str3 != null) {
                if (!isNullOrEmpty(str)) {
                    return;
                }
                Logger.error(TAG + str3, str2 + " is null or empty.", null);
                throw new NullPointerException(str2 + " is null or empty.");
            }
            throw new NullPointerException("methodName is marked non-null but is null");
        }
        throw new NullPointerException("argumentName is marked non-null but is null");
    }

    public static byte[] toByteArray(@NonNull String str) {
        if (str != null) {
            return str.getBytes(AuthenticationConstants.ENCODING_UTF8);
        }
        throw new NullPointerException("string is marked non-null but is null");
    }

    public static String urlFormDecode(String str) {
        if (isNullOrEmpty(str)) {
            return "";
        }
        return URLDecoder.decode(str, "UTF-8");
    }

    public static String urlFormEncode(String str) {
        return URLEncoder.encode(str, "UTF-8");
    }

    public static byte[] base64Decode(@NonNull String str, int i10, @NonNull String str2) {
        if (str != null) {
            if (str2 != null) {
                String str3 = TAG + ":base64Decode";
                try {
                    return a.a(str, i10);
                } catch (IllegalArgumentException e10) {
                    Logger.error(str3, str2 + TokenAuthenticationScheme.SCHEME_DELIMITER + e10.getMessage(), null);
                    throw e10;
                }
            }
            throw new NullPointerException("failureMessage is marked non-null but is null");
        }
        throw new NullPointerException("input is marked non-null but is null");
    }

    public static String encodeUrlSafeString(@NonNull String str) {
        if (str != null) {
            return a.f(toByteArray(str), 11);
        }
        throw new NullPointerException("stringToEncode is marked non-null but is null");
    }
}
