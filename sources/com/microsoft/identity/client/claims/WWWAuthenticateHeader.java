package com.microsoft.identity.client.claims;
/* loaded from: classes4.dex */
public class WWWAuthenticateHeader {
    static final String CLAIMS_DIRECTIVE = "claims=";
    static final char COMMA = ',';
    static final char DOUBLE_QUOTE = '\"';
    static final char SINGLE_QUOTE = '\'';
    static final char SPACE = ' ';

    public static ClaimsRequest getClaimsRequestFromWWWAuthenticateHeaderValue(String str) {
        String substring;
        int indexOf = str.indexOf(CLAIMS_DIRECTIVE);
        if (indexOf == -1) {
            return null;
        }
        int i10 = indexOf + 7;
        int i11 = i10 + 1;
        char charAt = str.substring(i10, i11).charAt(0);
        if (charAt == '\'') {
            substring = str.substring(i11, str.indexOf(39, i11));
        } else if (charAt == '\"') {
            substring = str.substring(i11, str.indexOf("}\"", i11) + 1);
        } else {
            int indexOf2 = str.indexOf(44, i10);
            int indexOf3 = str.indexOf(32, i10);
            if (indexOf2 == -1 && indexOf3 == -1) {
                substring = str.substring(i10);
            } else if (indexOf2 != -1) {
                substring = str.substring(i10, indexOf2);
            } else {
                substring = str.substring(i10, indexOf3);
            }
        }
        return ClaimsRequest.getClaimsRequestFromJsonString(substring);
    }

    public static Boolean hasClaimsDirective(String str) {
        if (str.indexOf(CLAIMS_DIRECTIVE) == -1) {
            return Boolean.FALSE;
        }
        return Boolean.TRUE;
    }
}
