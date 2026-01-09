package javax.mail.internet;

import com.microsoft.identity.common.adal.internal.AuthenticationConstants;
import java.io.UnsupportedEncodingException;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.Locale;
import javax.mail.Address;
import javax.mail.Session;
/* loaded from: classes5.dex */
public class InternetAddress extends Address implements Cloneable {
    private static final String rfc822phrase = HeaderTokenizer.RFC822.replace(' ', (char) 0).replace('\t', (char) 0);
    private static final long serialVersionUID = -7507595530758302903L;
    private static final String specialsNoDot = "()<>,;:\\\"[]@";
    private static final String specialsNoDotNoAt = "()<>,;:\\\"[]";
    protected String address;
    protected String encodedPersonal;
    protected String personal;

    public InternetAddress() {
    }

    private static void checkAddress(String str, boolean z10, boolean z11) {
        String str2;
        String str3;
        if (str.indexOf(34) >= 0) {
            return;
        }
        int i10 = 0;
        if (z10) {
            while (true) {
                int indexOfAny = indexOfAny(str, ",:", i10);
                if (indexOfAny < 0) {
                    break;
                } else if (str.charAt(i10) == '@') {
                    if (str.charAt(indexOfAny) == ':') {
                        i10 = indexOfAny + 1;
                        break;
                    }
                    i10 = indexOfAny + 1;
                } else {
                    throw new AddressException("Illegal route-addr", str);
                }
            }
        }
        int indexOf = str.indexOf(64, i10);
        if (indexOf >= 0) {
            if (indexOf != i10) {
                if (indexOf != str.length() - 1) {
                    str3 = str.substring(i10, indexOf);
                    str2 = str.substring(indexOf + 1);
                } else {
                    throw new AddressException("Missing domain", str);
                }
            } else {
                throw new AddressException("Missing local name", str);
            }
        } else if (!z11) {
            str2 = null;
            str3 = str;
        } else {
            throw new AddressException("Missing final '@domain'", str);
        }
        if (indexOfAny(str, " \t\n\r") < 0) {
            if (indexOfAny(str3, specialsNoDot) < 0) {
                if (str2 != null && str2.indexOf(91) < 0 && indexOfAny(str2, specialsNoDot) >= 0) {
                    throw new AddressException("Illegal character in domain", str);
                }
                return;
            }
            throw new AddressException("Illegal character in local name", str);
        }
        throw new AddressException("Illegal whitespace in address", str);
    }

    public static InternetAddress getLocalAddress(Session session) {
        String property;
        String str;
        String str2;
        String property2;
        String property3;
        InetAddress localHost;
        try {
            if (session == null) {
                str = System.getProperty("user.name");
                str2 = InetAddress.getLocalHost().getHostName();
                property = null;
            } else {
                property = session.getProperty("mail.from");
                if (property == null) {
                    String property4 = session.getProperty("mail.user");
                    if (property4 == null || property4.length() == 0) {
                        property4 = session.getProperty("user.name");
                    }
                    if (property4 != null && property4.length() != 0) {
                        property2 = property4;
                        property3 = session.getProperty("mail.host");
                        if ((property3 != null || property3.length() == 0) && (localHost = InetAddress.getLocalHost()) != null) {
                            property3 = localHost.getHostName();
                        }
                        String str3 = property2;
                        str2 = property3;
                        str = str3;
                    }
                    property2 = System.getProperty("user.name");
                    property3 = session.getProperty("mail.host");
                    if (property3 != null) {
                    }
                    property3 = localHost.getHostName();
                    String str32 = property2;
                    str2 = property3;
                    str = str32;
                } else {
                    str = null;
                    str2 = null;
                }
            }
            if (property == null && str != null && str.length() != 0 && str2 != null && str2.length() != 0) {
                property = str + "@" + str2;
            }
            if (property != null) {
                return new InternetAddress(property);
            }
        } catch (SecurityException | UnknownHostException | AddressException unused) {
        }
        return null;
    }

    private static int indexOfAny(String str, String str2) {
        return indexOfAny(str, str2, 0);
    }

    private boolean isSimple() {
        String str = this.address;
        if (str != null && indexOfAny(str, specialsNoDotNoAt) >= 0) {
            return false;
        }
        return true;
    }

    private static int lengthOfFirstSegment(String str) {
        int indexOf = str.indexOf("\r\n");
        if (indexOf != -1) {
            return indexOf;
        }
        return str.length();
    }

    private static int lengthOfLastSegment(String str, int i10) {
        int lastIndexOf = str.lastIndexOf("\r\n");
        if (lastIndexOf != -1) {
            return (str.length() - lastIndexOf) - 2;
        }
        return str.length() + i10;
    }

    public static InternetAddress[] parse(String str) {
        return parse(str, true);
    }

    public static InternetAddress[] parseHeader(String str, boolean z10) {
        return parse(str, z10, true);
    }

    private static String quotePhrase(String str) {
        int length = str.length();
        boolean z10 = false;
        for (int i10 = 0; i10 < length; i10++) {
            char charAt = str.charAt(i10);
            if (charAt != '\"' && charAt != '\\') {
                if ((charAt < ' ' && charAt != '\r' && charAt != '\n' && charAt != '\t') || charAt >= 127 || rfc822phrase.indexOf(charAt) >= 0) {
                    z10 = true;
                }
            } else {
                StringBuffer stringBuffer = new StringBuffer(length + 3);
                stringBuffer.append('\"');
                for (int i11 = 0; i11 < length; i11++) {
                    char charAt2 = str.charAt(i11);
                    if (charAt2 == '\"' || charAt2 == '\\') {
                        stringBuffer.append('\\');
                    }
                    stringBuffer.append(charAt2);
                }
                stringBuffer.append('\"');
                return stringBuffer.toString();
            }
        }
        if (z10) {
            StringBuffer stringBuffer2 = new StringBuffer(length + 2);
            stringBuffer2.append('\"');
            stringBuffer2.append(str);
            stringBuffer2.append('\"');
            return stringBuffer2.toString();
        }
        return str;
    }

    private static String unquote(String str) {
        if (str.startsWith("\"") && str.endsWith("\"")) {
            String substring = str.substring(1, str.length() - 1);
            if (substring.indexOf(92) >= 0) {
                StringBuffer stringBuffer = new StringBuffer(substring.length());
                int i10 = 0;
                while (i10 < substring.length()) {
                    char charAt = substring.charAt(i10);
                    if (charAt == '\\' && i10 < substring.length() - 1) {
                        i10++;
                        charAt = substring.charAt(i10);
                    }
                    stringBuffer.append(charAt);
                    i10++;
                }
                return stringBuffer.toString();
            }
            return substring;
        }
        return str;
    }

    public Object clone() {
        try {
            return (InternetAddress) super.clone();
        } catch (CloneNotSupportedException unused) {
            return null;
        }
    }

    @Override // javax.mail.Address
    public boolean equals(Object obj) {
        if (!(obj instanceof InternetAddress)) {
            return false;
        }
        String address = ((InternetAddress) obj).getAddress();
        String str = this.address;
        if (address == str) {
            return true;
        }
        if (str == null || !str.equalsIgnoreCase(address)) {
            return false;
        }
        return true;
    }

    public String getAddress() {
        return this.address;
    }

    public InternetAddress[] getGroup(boolean z10) {
        int indexOf;
        String address = getAddress();
        if (!address.endsWith(AuthenticationConstants.Broker.CHALLENGE_REQUEST_CERT_AUTH_DELIMETER) || (indexOf = address.indexOf(58)) < 0) {
            return null;
        }
        return parseHeader(address.substring(indexOf + 1, address.length() - 1), z10);
    }

    public String getPersonal() {
        String str = this.personal;
        if (str != null) {
            return str;
        }
        String str2 = this.encodedPersonal;
        if (str2 != null) {
            try {
                String decodeText = MimeUtility.decodeText(str2);
                this.personal = decodeText;
                return decodeText;
            } catch (Exception unused) {
                return this.encodedPersonal;
            }
        }
        return null;
    }

    @Override // javax.mail.Address
    public String getType() {
        return "rfc822";
    }

    public int hashCode() {
        String str = this.address;
        if (str == null) {
            return 0;
        }
        return str.toLowerCase(Locale.ENGLISH).hashCode();
    }

    public boolean isGroup() {
        String str = this.address;
        if (str != null && str.endsWith(AuthenticationConstants.Broker.CHALLENGE_REQUEST_CERT_AUTH_DELIMETER) && this.address.indexOf(58) > 0) {
            return true;
        }
        return false;
    }

    public void setAddress(String str) {
        this.address = str;
    }

    public void setPersonal(String str, String str2) {
        this.personal = str;
        if (str != null) {
            this.encodedPersonal = MimeUtility.encodeWord(str, str2, null);
        } else {
            this.encodedPersonal = null;
        }
    }

    @Override // javax.mail.Address
    public String toString() {
        String str;
        if (this.encodedPersonal == null && (str = this.personal) != null) {
            try {
                this.encodedPersonal = MimeUtility.encodeWord(str);
            } catch (UnsupportedEncodingException unused) {
            }
        }
        String str2 = this.encodedPersonal;
        if (str2 != null) {
            return String.valueOf(quotePhrase(str2)) + " <" + this.address + ">";
        } else if (!isGroup() && !isSimple()) {
            return "<" + this.address + ">";
        } else {
            return this.address;
        }
    }

    public String toUnicodeString() {
        String personal = getPersonal();
        if (personal != null) {
            return String.valueOf(quotePhrase(personal)) + " <" + this.address + ">";
        } else if (!isGroup() && !isSimple()) {
            return "<" + this.address + ">";
        } else {
            return this.address;
        }
    }

    public void validate() {
        checkAddress(getAddress(), true, true);
    }

    public InternetAddress(String str) {
        InternetAddress[] parse = parse(str, true);
        if (parse.length == 1) {
            InternetAddress internetAddress = parse[0];
            this.address = internetAddress.address;
            this.personal = internetAddress.personal;
            this.encodedPersonal = internetAddress.encodedPersonal;
            return;
        }
        throw new AddressException("Illegal address", str);
    }

    private static int indexOfAny(String str, String str2, int i10) {
        try {
            int length = str.length();
            while (i10 < length) {
                if (str2.indexOf(str.charAt(i10)) >= 0) {
                    return i10;
                }
                i10++;
            }
            return -1;
        } catch (StringIndexOutOfBoundsException unused) {
            return -1;
        }
    }

    public static InternetAddress[] parse(String str, boolean z10) {
        return parse(str, z10, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:179:0x0237  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x023a A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:190:0x0195 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:194:0x00dc A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00ec  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static javax.mail.internet.InternetAddress[] parse(java.lang.String r16, boolean r17, boolean r18) {
        /*
            Method dump skipped, instructions count: 592
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: javax.mail.internet.InternetAddress.parse(java.lang.String, boolean, boolean):javax.mail.internet.InternetAddress[]");
    }

    public void setPersonal(String str) {
        this.personal = str;
        if (str != null) {
            this.encodedPersonal = MimeUtility.encodeWord(str);
        } else {
            this.encodedPersonal = null;
        }
    }

    public static String toString(Address[] addressArr) {
        return toString(addressArr, 0);
    }

    public InternetAddress(String str, boolean z10) {
        this(str);
        if (z10) {
            checkAddress(this.address, true, true);
        }
    }

    public static String toString(Address[] addressArr, int i10) {
        if (addressArr == null || addressArr.length == 0) {
            return null;
        }
        StringBuffer stringBuffer = new StringBuffer();
        for (int i11 = 0; i11 < addressArr.length; i11++) {
            if (i11 != 0) {
                stringBuffer.append(", ");
                i10 += 2;
            }
            String address = addressArr[i11].toString();
            if (lengthOfFirstSegment(address) + i10 > 76) {
                stringBuffer.append("\r\n\t");
                i10 = 8;
            }
            stringBuffer.append(address);
            i10 = lengthOfLastSegment(address, i10);
        }
        return stringBuffer.toString();
    }

    public InternetAddress(String str, String str2) {
        this(str, str2, null);
    }

    public InternetAddress(String str, String str2, String str3) {
        this.address = str;
        setPersonal(str2, str3);
    }
}
