package com.nimbusds.jose.shaded.json;

import com.microsoft.identity.common.java.telemetry.TelemetryEventStrings;
import java.io.IOException;
/* loaded from: classes2.dex */
class JStylerObj {
    public static final MPSimple MP_SIMPLE = new MPSimple();
    public static final MPTrue MP_TRUE = new MPTrue();
    public static final MPAgressive MP_AGGRESIVE = new MPAgressive();
    public static final EscapeLT ESCAPE_LT = new EscapeLT();
    public static final Escape4Web ESCAPE4Web = new Escape4Web();

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public static class Escape4Web implements StringProtector {
        private Escape4Web() {
        }

        @Override // com.nimbusds.jose.shaded.json.JStylerObj.StringProtector
        public void escape(String str, Appendable appendable) {
            try {
                int length = str.length();
                for (int i10 = 0; i10 < length; i10++) {
                    char charAt = str.charAt(i10);
                    if (charAt != '\f') {
                        if (charAt != '\r') {
                            if (charAt != '\"') {
                                if (charAt != '/') {
                                    if (charAt != '\\') {
                                        switch (charAt) {
                                            case '\b':
                                                appendable.append("\\b");
                                                continue;
                                            case '\t':
                                                appendable.append("\\t");
                                                continue;
                                            case '\n':
                                                appendable.append("\\n");
                                                continue;
                                            default:
                                                if ((charAt >= 0 && charAt <= 31) || ((charAt >= 127 && charAt <= 159) || (charAt >= 8192 && charAt <= 8447))) {
                                                    appendable.append("\\u");
                                                    appendable.append("0123456789ABCDEF".charAt((charAt >> '\f') & 15));
                                                    appendable.append("0123456789ABCDEF".charAt((charAt >> '\b') & 15));
                                                    appendable.append("0123456789ABCDEF".charAt((charAt >> 4) & 15));
                                                    appendable.append("0123456789ABCDEF".charAt((charAt >> 0) & 15));
                                                    continue;
                                                } else {
                                                    appendable.append(charAt);
                                                    break;
                                                }
                                                break;
                                        }
                                    } else {
                                        appendable.append("\\\\");
                                    }
                                } else {
                                    appendable.append("\\/");
                                }
                            } else {
                                appendable.append("\\\"");
                            }
                        } else {
                            appendable.append("\\r");
                        }
                    } else {
                        appendable.append("\\f");
                    }
                }
            } catch (IOException unused) {
                throw new RuntimeException("Impossible Error");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public static class EscapeLT implements StringProtector {
        private EscapeLT() {
        }

        @Override // com.nimbusds.jose.shaded.json.JStylerObj.StringProtector
        public void escape(String str, Appendable appendable) {
            try {
                int length = str.length();
                for (int i10 = 0; i10 < length; i10++) {
                    char charAt = str.charAt(i10);
                    if (charAt != '\f') {
                        if (charAt != '\r') {
                            if (charAt != '\"') {
                                if (charAt != '\\') {
                                    switch (charAt) {
                                        case '\b':
                                            appendable.append("\\b");
                                            continue;
                                        case '\t':
                                            appendable.append("\\t");
                                            continue;
                                        case '\n':
                                            appendable.append("\\n");
                                            continue;
                                        default:
                                            if ((charAt >= 0 && charAt <= 31) || ((charAt >= 127 && charAt <= 159) || (charAt >= 8192 && charAt <= 8447))) {
                                                appendable.append("\\u");
                                                appendable.append("0123456789ABCDEF".charAt((charAt >> '\f') & 15));
                                                appendable.append("0123456789ABCDEF".charAt((charAt >> '\b') & 15));
                                                appendable.append("0123456789ABCDEF".charAt((charAt >> 4) & 15));
                                                appendable.append("0123456789ABCDEF".charAt((charAt >> 0) & 15));
                                                continue;
                                            } else {
                                                appendable.append(charAt);
                                                break;
                                            }
                                    }
                                } else {
                                    appendable.append("\\\\");
                                }
                            } else {
                                appendable.append("\\\"");
                            }
                        } else {
                            appendable.append("\\r");
                        }
                    } else {
                        appendable.append("\\f");
                    }
                }
            } catch (IOException unused) {
                throw new RuntimeException("Impossible Exeption");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public static class MPAgressive implements MustProtect {
        private MPAgressive() {
        }

        @Override // com.nimbusds.jose.shaded.json.JStylerObj.MustProtect
        public boolean mustBeProtect(String str) {
            if (str == null) {
                return false;
            }
            int length = str.length();
            if (length == 0 || str.trim() != str) {
                return true;
            }
            char charAt = str.charAt(0);
            if (JStylerObj.isSpecial(charAt) || JStylerObj.isUnicode(charAt)) {
                return true;
            }
            for (int i10 = 1; i10 < length; i10++) {
                char charAt2 = str.charAt(i10);
                if (JStylerObj.isSpecialClose(charAt2) || JStylerObj.isUnicode(charAt2)) {
                    return true;
                }
            }
            if (JStylerObj.isKeyword(str)) {
                return true;
            }
            char charAt3 = str.charAt(0);
            if ((charAt3 >= '0' && charAt3 <= '9') || charAt3 == '-') {
                int i11 = 1;
                while (i11 < length) {
                    charAt3 = str.charAt(i11);
                    if (charAt3 < '0' || charAt3 > '9') {
                        break;
                    }
                    i11++;
                }
                if (i11 == length) {
                    return true;
                }
                if (charAt3 == '.') {
                    i11++;
                }
                while (i11 < length) {
                    charAt3 = str.charAt(i11);
                    if (charAt3 < '0' || charAt3 > '9') {
                        break;
                    }
                    i11++;
                }
                if (i11 == length) {
                    return true;
                }
                if (charAt3 == 'E' || charAt3 == 'e') {
                    i11++;
                    if (i11 == length) {
                        return false;
                    }
                    char charAt4 = str.charAt(i11);
                    if (charAt4 == '+' || charAt4 == '-') {
                        i11++;
                        str.charAt(i11);
                    }
                }
                if (i11 == length) {
                    return false;
                }
                while (i11 < length) {
                    char charAt5 = str.charAt(i11);
                    if (charAt5 < '0' || charAt5 > '9') {
                        break;
                    }
                    i11++;
                }
                if (i11 == length) {
                    return true;
                }
            }
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public static class MPSimple implements MustProtect {
        private MPSimple() {
        }

        @Override // com.nimbusds.jose.shaded.json.JStylerObj.MustProtect
        public boolean mustBeProtect(String str) {
            if (str == null) {
                return false;
            }
            int length = str.length();
            if (length == 0 || str.trim() != str) {
                return true;
            }
            char charAt = str.charAt(0);
            if ((charAt >= '0' && charAt <= '9') || charAt == '-') {
                return true;
            }
            for (int i10 = 0; i10 < length; i10++) {
                char charAt2 = str.charAt(i10);
                if (JStylerObj.isSpace(charAt2) || JStylerObj.isSpecial(charAt2) || JStylerObj.isSpecialChar(charAt2) || JStylerObj.isUnicode(charAt2)) {
                    return true;
                }
            }
            if (!JStylerObj.isKeyword(str)) {
                return false;
            }
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public static class MPTrue implements MustProtect {
        private MPTrue() {
        }

        @Override // com.nimbusds.jose.shaded.json.JStylerObj.MustProtect
        public boolean mustBeProtect(String str) {
            return true;
        }
    }

    /* loaded from: classes2.dex */
    public interface MustProtect {
        boolean mustBeProtect(String str);
    }

    /* loaded from: classes2.dex */
    public interface StringProtector {
        void escape(String str, Appendable appendable);
    }

    JStylerObj() {
    }

    public static boolean isKeyword(String str) {
        if (str.length() < 3) {
            return false;
        }
        char charAt = str.charAt(0);
        if (charAt == 'n') {
            return str.equals("null");
        }
        if (charAt == 't') {
            return str.equals("true");
        }
        if (charAt == 'f') {
            return str.equals(TelemetryEventStrings.Value.FALSE);
        }
        if (charAt != 'N') {
            return false;
        }
        return str.equals("NaN");
    }

    public static boolean isSpace(char c10) {
        if (c10 != '\r' && c10 != '\n' && c10 != '\t' && c10 != ' ') {
            return false;
        }
        return true;
    }

    public static boolean isSpecial(char c10) {
        if (c10 != '{' && c10 != '[' && c10 != ',' && c10 != '}' && c10 != ']' && c10 != ':' && c10 != '\'' && c10 != '\"') {
            return false;
        }
        return true;
    }

    public static boolean isSpecialChar(char c10) {
        if (c10 != '\b' && c10 != '\f' && c10 != '\n') {
            return false;
        }
        return true;
    }

    public static boolean isSpecialClose(char c10) {
        if (c10 != '}' && c10 != ']' && c10 != ',' && c10 != ':') {
            return false;
        }
        return true;
    }

    public static boolean isSpecialOpen(char c10) {
        if (c10 != '{' && c10 != '[' && c10 != ',' && c10 != ':') {
            return false;
        }
        return true;
    }

    public static boolean isUnicode(char c10) {
        if ((c10 >= 0 && c10 <= 31) || ((c10 >= 127 && c10 <= 159) || (c10 >= 8192 && c10 <= 8447))) {
            return true;
        }
        return false;
    }
}
