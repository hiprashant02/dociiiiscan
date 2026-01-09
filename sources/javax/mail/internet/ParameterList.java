package javax.mail.internet;

import com.inmobi.commons.core.configs.AdConfig;
import com.ironsource.cc;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
/* loaded from: classes5.dex */
public class ParameterList {
    private static boolean applehack = false;
    private static boolean decodeParameters = false;
    private static boolean decodeParametersStrict = false;
    private static boolean encodeParameters = false;
    private static final char[] hex;
    private String lastName;
    private Map list;
    private Set multisegmentNames;
    private Map slist;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes5.dex */
    public static class MultiValue extends ArrayList {
        String value;

        private MultiValue() {
        }

        /* synthetic */ MultiValue(MultiValue multiValue) {
            this();
        }
    }

    /* loaded from: classes5.dex */
    private static class ParamEnum implements Enumeration {

        /* renamed from: it  reason: collision with root package name */
        private Iterator f47098it;

        ParamEnum(Iterator it2) {
            this.f47098it = it2;
        }

        @Override // java.util.Enumeration
        public boolean hasMoreElements() {
            return this.f47098it.hasNext();
        }

        @Override // java.util.Enumeration
        public Object nextElement() {
            return this.f47098it.next();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes5.dex */
    public static class ToStringBuffer {

        /* renamed from: sb  reason: collision with root package name */
        private StringBuffer f47099sb = new StringBuffer();
        private int used;

        public ToStringBuffer(int i10) {
            this.used = i10;
        }

        public void addNV(String str, String str2) {
            int lastIndexOf;
            String quote = ParameterList.quote(str2);
            this.f47099sb.append("; ");
            this.used += 2;
            if (this.used + str.length() + quote.length() + 1 > 76) {
                this.f47099sb.append("\r\n\t");
                this.used = 8;
            }
            StringBuffer stringBuffer = this.f47099sb;
            stringBuffer.append(str);
            stringBuffer.append(cc.T);
            int length = this.used + str.length() + 1;
            this.used = length;
            if (length + quote.length() > 76) {
                String fold = MimeUtility.fold(this.used, quote);
                this.f47099sb.append(fold);
                if (fold.lastIndexOf(10) >= 0) {
                    this.used += (fold.length() - lastIndexOf) - 1;
                    return;
                } else {
                    this.used += fold.length();
                    return;
                }
            }
            this.f47099sb.append(quote);
            this.used += quote.length();
        }

        public String toString() {
            return this.f47099sb.toString();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes5.dex */
    public static class Value {
        String charset;
        String encodedValue;
        String value;

        private Value() {
        }

        /* synthetic */ Value(Value value) {
            this();
        }
    }

    static {
        boolean z10;
        boolean z11;
        boolean z12;
        try {
            String property = System.getProperty("mail.mime.encodeparameters");
            boolean z13 = true;
            if (property != null && property.equalsIgnoreCase("true")) {
                z10 = true;
            } else {
                z10 = false;
            }
            encodeParameters = z10;
            String property2 = System.getProperty("mail.mime.decodeparameters");
            if (property2 != null && property2.equalsIgnoreCase("true")) {
                z11 = true;
            } else {
                z11 = false;
            }
            decodeParameters = z11;
            String property3 = System.getProperty("mail.mime.decodeparameters.strict");
            if (property3 != null && property3.equalsIgnoreCase("true")) {
                z12 = true;
            } else {
                z12 = false;
            }
            decodeParametersStrict = z12;
            String property4 = System.getProperty("mail.mime.applefilenames");
            if (property4 == null || !property4.equalsIgnoreCase("true")) {
                z13 = false;
            }
            applehack = z13;
        } catch (SecurityException unused) {
        }
        hex = new char[]{'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
    }

    public ParameterList() {
        this.list = new LinkedHashMap();
        this.lastName = null;
        if (decodeParameters) {
            this.multisegmentNames = new HashSet();
            this.slist = new HashMap();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x00d8 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:97:0x00eb A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:98:0x00ff A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void combineMultisegmentNames(boolean r13) {
        /*
            Method dump skipped, instructions count: 352
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: javax.mail.internet.ParameterList.combineMultisegmentNames(boolean):void");
    }

    private static String decodeBytes(String str, String str2) {
        byte[] bArr = new byte[str.length()];
        int i10 = 0;
        int i11 = 0;
        while (i10 < str.length()) {
            char charAt = str.charAt(i10);
            if (charAt == '%') {
                charAt = (char) Integer.parseInt(str.substring(i10 + 1, i10 + 3), 16);
                i10 += 2;
            }
            bArr[i11] = (byte) charAt;
            i10++;
            i11++;
        }
        return new String(bArr, 0, i11, MimeUtility.javaCharset(str2));
    }

    private static Value decodeValue(String str) {
        int indexOf;
        Value value = new Value(null);
        value.encodedValue = str;
        value.value = str;
        try {
            indexOf = str.indexOf(39);
        } catch (UnsupportedEncodingException e10) {
            if (decodeParametersStrict) {
                throw new ParseException(e10.toString());
            }
        } catch (NumberFormatException e11) {
            if (decodeParametersStrict) {
                throw new ParseException(e11.toString());
            }
        } catch (StringIndexOutOfBoundsException e12) {
            if (decodeParametersStrict) {
                throw new ParseException(e12.toString());
            }
        }
        if (indexOf <= 0) {
            if (!decodeParametersStrict) {
                return value;
            }
            throw new ParseException("Missing charset in encoded value: " + str);
        }
        String substring = str.substring(0, indexOf);
        int i10 = indexOf + 1;
        int indexOf2 = str.indexOf(39, i10);
        if (indexOf2 < 0) {
            if (!decodeParametersStrict) {
                return value;
            }
            throw new ParseException("Missing language in encoded value: " + str);
        }
        str.substring(i10, indexOf2);
        String substring2 = str.substring(indexOf2 + 1);
        value.charset = substring;
        value.value = decodeBytes(substring2, substring);
        return value;
    }

    private static Value encodeValue(String str, String str2) {
        if (MimeUtility.checkAscii(str) == 1) {
            return null;
        }
        try {
            byte[] bytes = str.getBytes(MimeUtility.javaCharset(str2));
            StringBuffer stringBuffer = new StringBuffer(bytes.length + str2.length() + 2);
            stringBuffer.append(str2);
            stringBuffer.append("''");
            for (byte b10 : bytes) {
                char c10 = (char) (b10 & AdConfig.NETWORK_LOAD_LIMIT_DISABLED);
                if (c10 > ' ' && c10 < 127 && c10 != '*' && c10 != '\'' && c10 != '%' && HeaderTokenizer.MIME.indexOf(c10) < 0) {
                    stringBuffer.append(c10);
                } else {
                    stringBuffer.append('%');
                    char[] cArr = hex;
                    stringBuffer.append(cArr[c10 >> 4]);
                    stringBuffer.append(cArr[c10 & 15]);
                }
            }
            Value value = new Value(null);
            value.charset = str2;
            value.value = str;
            value.encodedValue = stringBuffer.toString();
            return value;
        } catch (UnsupportedEncodingException unused) {
            return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void putEncodedName(String str, String str2) {
        int indexOf = str.indexOf(42);
        if (indexOf < 0) {
            this.list.put(str, str2);
        } else if (indexOf == str.length() - 1) {
            this.list.put(str.substring(0, indexOf), decodeValue(str2));
        } else {
            String substring = str.substring(0, indexOf);
            this.multisegmentNames.add(substring);
            this.list.put(substring, "");
            if (str.endsWith("*")) {
                Value value = new Value(null);
                value.encodedValue = str2;
                value.value = str2;
                str = str.substring(0, str.length() - 1);
                str2 = value;
            }
            this.slist.put(str, str2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String quote(String str) {
        return MimeUtility.quote(str, HeaderTokenizer.MIME);
    }

    public String get(String str) {
        Object obj = this.list.get(str.trim().toLowerCase(Locale.ENGLISH));
        if (obj instanceof MultiValue) {
            return ((MultiValue) obj).value;
        }
        if (obj instanceof Value) {
            return ((Value) obj).value;
        }
        return (String) obj;
    }

    public Enumeration getNames() {
        return new ParamEnum(this.list.keySet().iterator());
    }

    public void remove(String str) {
        this.list.remove(str.trim().toLowerCase(Locale.ENGLISH));
    }

    public void set(String str, String str2) {
        if (str == null && str2 != null && str2.equals("DONE")) {
            if (!decodeParameters || this.multisegmentNames.size() <= 0) {
                return;
            }
            try {
                combineMultisegmentNames(true);
                return;
            } catch (ParseException unused) {
                return;
            }
        }
        String lowerCase = str.trim().toLowerCase(Locale.ENGLISH);
        if (decodeParameters) {
            try {
                putEncodedName(lowerCase, str2);
                return;
            } catch (ParseException unused2) {
                this.list.put(lowerCase, str2);
                return;
            }
        }
        this.list.put(lowerCase, str2);
    }

    public int size() {
        return this.list.size();
    }

    public String toString() {
        return toString(0);
    }

    public String toString(int i10) {
        ToStringBuffer toStringBuffer = new ToStringBuffer(i10);
        for (String str : this.list.keySet()) {
            Object obj = this.list.get(str);
            if (obj instanceof MultiValue) {
                MultiValue multiValue = (MultiValue) obj;
                String str2 = String.valueOf(str) + "*";
                for (int i11 = 0; i11 < multiValue.size(); i11++) {
                    E e10 = multiValue.get(i11);
                    if (e10 instanceof Value) {
                        toStringBuffer.addNV(String.valueOf(str2) + i11 + "*", ((Value) e10).encodedValue);
                    } else {
                        toStringBuffer.addNV(String.valueOf(str2) + i11, (String) e10);
                    }
                }
            } else if (obj instanceof Value) {
                toStringBuffer.addNV(String.valueOf(str) + "*", ((Value) obj).encodedValue);
            } else {
                toStringBuffer.addNV(str, (String) obj);
            }
        }
        return toStringBuffer.toString();
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x002a, code lost:
        if (javax.mail.internet.ParameterList.decodeParameters == false) goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x002c, code lost:
        combineMultisegmentNames(false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0030, code lost:
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0124, code lost:
        throw new javax.mail.internet.ParseException("Expected ';', got \"" + r8.getValue() + "\"");
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:?, code lost:
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public ParameterList(java.lang.String r8) {
        /*
            Method dump skipped, instructions count: 293
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: javax.mail.internet.ParameterList.<init>(java.lang.String):void");
    }

    public void set(String str, String str2, String str3) {
        if (encodeParameters) {
            Value encodeValue = encodeValue(str2, str3);
            if (encodeValue != null) {
                this.list.put(str.trim().toLowerCase(Locale.ENGLISH), encodeValue);
                return;
            } else {
                set(str, str2);
                return;
            }
        }
        set(str, str2);
    }
}
