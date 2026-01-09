package com.microsoft.identity.common.adal.internal.util;

import android.net.Uri;
import android.util.Base64;
import android.util.Log;
import com.microsoft.identity.common.java.exception.ErrorStrings;
import com.microsoft.identity.common.logging.Logger;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URL;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.StringTokenizer;
/* loaded from: classes4.dex */
public final class StringExtensions {
    public static final String ENCODING_UTF8 = "UTF-8";
    private static final String TAG = "StringExtensions";
    private static final String TOKEN_HASH_ALGORITHM = "SHA256";

    private StringExtensions() {
    }

    public static String appendQueryParameterToUrl(String str, Map<String, String> map) {
        if (!isNullOrBlank(str)) {
            if (map.isEmpty()) {
                return str;
            }
            Uri.Builder buildUpon = Uri.parse(str).buildUpon();
            for (Map.Entry<String, String> entry : map.entrySet()) {
                buildUpon.appendQueryParameter(entry.getKey(), entry.getValue());
            }
            return buildUpon.build().toString();
        }
        throw new IllegalArgumentException("Empty authority endpoint parameter.");
    }

    public static String base64UrlEncodeToString(String str) {
        return Base64.encodeToString(str.getBytes(Charset.forName("UTF-8")), 10);
    }

    public static String createHash(String str) {
        if (!isNullOrBlank(str)) {
            return new String(Base64.encode(MessageDigest.getInstance(TOKEN_HASH_ALGORITHM).digest(str.getBytes("UTF-8")), 2), "UTF-8");
        }
        return str;
    }

    public static String encodeBase64URLSafeString(byte[] bArr) {
        return new String(Base64.encode(bArr, 11), "UTF-8");
    }

    public static List<String> getStringTokens(String str, String str2) {
        StringTokenizer stringTokenizer = new StringTokenizer(str, str2);
        ArrayList arrayList = new ArrayList();
        while (stringTokenizer.hasMoreTokens()) {
            String nextToken = stringTokenizer.nextToken();
            if (!isNullOrBlank(nextToken)) {
                arrayList.add(nextToken);
            }
        }
        return arrayList;
    }

    public static URL getUrl(String str) {
        try {
            return new URL(str);
        } catch (MalformedURLException unused) {
            Log.e(TAG, ErrorStrings.AUTHORITY_URL_NOT_VALID);
            return null;
        }
    }

    public static HashMap<String, String> getUrlParameters(String str) {
        String str2 = TAG + ":getUrlParameters";
        Uri parse = Uri.parse(str);
        if (!HashMapExtensions.urlFormDecode(parse.getFragment()).isEmpty()) {
            Logger.warn(str2, "Received url contains unexpected fragment parameters.");
            Logger.warnPII(str2, "Unexpected fragment: " + parse.getFragment());
        }
        return HashMapExtensions.urlFormDecode(parse.getEncodedQuery());
    }

    public static boolean hasPrefixInHeader(String str, String str2) {
        if (str.startsWith(str2) && str.length() > str2.length() + 2 && Character.isWhitespace(str.charAt(str2.length()))) {
            return true;
        }
        return false;
    }

    public static boolean isNullOrBlank(String str) {
        if (str != null && str.trim().length() != 0) {
            return false;
        }
        return true;
    }

    public static String removeQueryParameterFromUrl(String str) {
        URI uri = new URI(str);
        return new URI(uri.getScheme(), uri.getAuthority(), uri.getPath(), null, uri.getFragment()).toString();
    }

    public static String removeQuoteInHeaderValue(String str) {
        if (!isNullOrBlank(str)) {
            return str.replace("\"", "");
        }
        return null;
    }

    public static ArrayList<String> splitWithQuotes(String str, char c10) {
        ArrayList<String> arrayList = new ArrayList<>();
        int i10 = 0;
        boolean z10 = false;
        for (int i11 = 0; i11 < str.length(); i11++) {
            if (str.charAt(i11) == c10 && !z10) {
                String substring = str.substring(i10, i11);
                if (!isNullOrBlank(substring.trim())) {
                    arrayList.add(substring);
                }
                i10 = i11 + 1;
            } else if (str.charAt(i11) == '\"') {
                z10 = !z10;
            }
        }
        String substring2 = str.substring(i10);
        if (!isNullOrBlank(substring2.trim())) {
            arrayList.add(substring2);
        }
        return arrayList;
    }

    public static String urlFormDecode(String str) {
        return URLDecoder.decode(str, "UTF-8");
    }

    public static String urlFormEncode(String str) {
        return URLEncoder.encode(str, "UTF-8");
    }
}
