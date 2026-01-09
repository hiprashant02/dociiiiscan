package javax.activation;

import com.ironsource.cc;
import java.util.Enumeration;
import java.util.Hashtable;
import java.util.Locale;
/* loaded from: classes5.dex */
public class MimeTypeParameterList {
    private static final String TSPECIALS = "()<>@,;:/[]?=\\\"";
    private Hashtable parameters = new Hashtable();

    public MimeTypeParameterList() {
    }

    private static boolean isTokenChar(char c10) {
        if (c10 > ' ' && c10 < 127 && TSPECIALS.indexOf(c10) < 0) {
            return true;
        }
        return false;
    }

    private static String quote(String str) {
        int length = str.length();
        boolean z10 = false;
        for (int i10 = 0; i10 < length && !z10; i10++) {
            z10 = !isTokenChar(str.charAt(i10));
        }
        if (z10) {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.ensureCapacity((int) (length * 1.5d));
            stringBuffer.append('\"');
            for (int i11 = 0; i11 < length; i11++) {
                char charAt = str.charAt(i11);
                if (charAt == '\\' || charAt == '\"') {
                    stringBuffer.append('\\');
                }
                stringBuffer.append(charAt);
            }
            stringBuffer.append('\"');
            return stringBuffer.toString();
        }
        return str;
    }

    private static int skipWhiteSpace(String str, int i10) {
        int length = str.length();
        while (i10 < length && Character.isWhitespace(str.charAt(i10))) {
            i10++;
        }
        return i10;
    }

    private static String unquote(String str) {
        int length = str.length();
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.ensureCapacity(length);
        boolean z10 = false;
        for (int i10 = 0; i10 < length; i10++) {
            char charAt = str.charAt(i10);
            if (!z10 && charAt != '\\') {
                stringBuffer.append(charAt);
            } else if (z10) {
                stringBuffer.append(charAt);
                z10 = false;
            } else {
                z10 = true;
            }
        }
        return stringBuffer.toString();
    }

    public String get(String str) {
        return (String) this.parameters.get(str.trim().toLowerCase(Locale.ENGLISH));
    }

    public Enumeration getNames() {
        return this.parameters.keys();
    }

    public boolean isEmpty() {
        return this.parameters.isEmpty();
    }

    protected void parse(String str) {
        int length;
        int i10;
        String substring;
        if (str == null || (length = str.length()) <= 0) {
            return;
        }
        int skipWhiteSpace = skipWhiteSpace(str, 0);
        while (skipWhiteSpace < length && str.charAt(skipWhiteSpace) == ';') {
            int skipWhiteSpace2 = skipWhiteSpace(str, skipWhiteSpace + 1);
            if (skipWhiteSpace2 >= length) {
                return;
            }
            int i11 = skipWhiteSpace2;
            while (i11 < length && isTokenChar(str.charAt(i11))) {
                i11++;
            }
            String lowerCase = str.substring(skipWhiteSpace2, i11).toLowerCase(Locale.ENGLISH);
            int skipWhiteSpace3 = skipWhiteSpace(str, i11);
            if (skipWhiteSpace3 < length && str.charAt(skipWhiteSpace3) == '=') {
                int skipWhiteSpace4 = skipWhiteSpace(str, skipWhiteSpace3 + 1);
                if (skipWhiteSpace4 < length) {
                    char charAt = str.charAt(skipWhiteSpace4);
                    if (charAt == '\"') {
                        int i12 = skipWhiteSpace4 + 1;
                        if (i12 < length) {
                            int i13 = i12;
                            while (i13 < length) {
                                charAt = str.charAt(i13);
                                if (charAt == '\"') {
                                    break;
                                }
                                if (charAt == '\\') {
                                    i13++;
                                }
                                i13++;
                            }
                            if (charAt == '\"') {
                                substring = unquote(str.substring(i12, i13));
                                i10 = i13 + 1;
                            } else {
                                throw new MimeTypeParseException("Encountered unterminated quoted parameter value.");
                            }
                        } else {
                            throw new MimeTypeParseException("Encountered unterminated quoted parameter value.");
                        }
                    } else if (isTokenChar(charAt)) {
                        i10 = skipWhiteSpace4;
                        while (i10 < length && isTokenChar(str.charAt(i10))) {
                            i10++;
                        }
                        substring = str.substring(skipWhiteSpace4, i10);
                    } else {
                        throw new MimeTypeParseException("Unexpected character encountered at index " + skipWhiteSpace4);
                    }
                    this.parameters.put(lowerCase, substring);
                    skipWhiteSpace = skipWhiteSpace(str, i10);
                } else {
                    throw new MimeTypeParseException("Couldn't find a value for parameter named " + lowerCase);
                }
            } else {
                throw new MimeTypeParseException("Couldn't find the '=' that separates a parameter name from its value.");
            }
        }
        if (skipWhiteSpace >= length) {
            return;
        }
        throw new MimeTypeParseException("More characters encountered in input than expected.");
    }

    public void remove(String str) {
        this.parameters.remove(str.trim().toLowerCase(Locale.ENGLISH));
    }

    public void set(String str, String str2) {
        this.parameters.put(str.trim().toLowerCase(Locale.ENGLISH), str2);
    }

    public int size() {
        return this.parameters.size();
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.ensureCapacity(this.parameters.size() * 16);
        Enumeration keys = this.parameters.keys();
        while (keys.hasMoreElements()) {
            String str = (String) keys.nextElement();
            stringBuffer.append("; ");
            stringBuffer.append(str);
            stringBuffer.append(cc.T);
            stringBuffer.append(quote((String) this.parameters.get(str)));
        }
        return stringBuffer.toString();
    }

    public MimeTypeParameterList(String str) {
        parse(str);
    }
}
