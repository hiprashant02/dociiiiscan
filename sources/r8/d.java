package r8;

import com.inmobi.commons.core.configs.AdConfig;
import com.ironsource.cc;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Collection;
/* compiled from: StringUtil.java */
/* loaded from: classes2.dex */
public class d {

    /* renamed from: a  reason: collision with root package name */
    public static final Charset f51850a = Charset.forName("UTF-8");

    /* renamed from: b  reason: collision with root package name */
    private static final char[] f51851b = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    public static String a(byte[] bArr) {
        return b("ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/", bArr);
    }

    public static String b(String str, byte[] bArr) {
        if (bArr != null) {
            if (str != null) {
                if (str.length() == 64) {
                    StringBuilder sb2 = new StringBuilder(((bArr.length + 2) / 3) * 4);
                    int i10 = 0;
                    while (i10 + 3 <= bArr.length) {
                        int i11 = i10 + 1;
                        int i12 = bArr[i10] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
                        int i13 = i11 + 1;
                        int i14 = bArr[i11] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
                        int i15 = i13 + 1;
                        int i16 = bArr[i13] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
                        int i17 = i12 >>> 2;
                        sb2.append(str.charAt(i17));
                        sb2.append(str.charAt(((i12 & 3) << 4) | (i14 >>> 4)));
                        sb2.append(str.charAt(((i14 & 15) << 2) | (i16 >>> 6)));
                        sb2.append(str.charAt(i16 & 63));
                        i10 = i15;
                    }
                    int length = bArr.length - i10;
                    if (length != 0) {
                        if (length == 1) {
                            int i18 = bArr[i10] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
                            sb2.append(str.charAt(i18 >>> 2));
                            sb2.append(str.charAt((i18 & 3) << 4));
                            sb2.append("==");
                        } else if (length == 2) {
                            int i19 = i10 + 1;
                            int i20 = bArr[i10] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
                            int i21 = bArr[i19] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
                            sb2.append(str.charAt(i20 >>> 2));
                            sb2.append(str.charAt(((i20 & 3) << 4) | (i21 >>> 4)));
                            sb2.append(str.charAt((i21 & 15) << 2));
                            sb2.append(cc.T);
                        } else {
                            throw new AssertionError("data.length: " + bArr.length + ", i: " + i10);
                        }
                    }
                    return sb2.toString();
                }
                throw new IllegalArgumentException("'digits' must be 64 characters long: " + h(str));
            }
            throw new IllegalArgumentException("'digits' can't be null");
        }
        throw new IllegalArgumentException("'data' can't be null");
    }

    public static char c(int i10) {
        return f51851b[i10];
    }

    public static String d(String str) {
        StringBuilder sb2 = new StringBuilder(str.length() * 2);
        sb2.append('\"');
        for (int i10 = 0; i10 < str.length(); i10++) {
            char charAt = str.charAt(i10);
            if (charAt != 0) {
                if (charAt != '\r') {
                    if (charAt != '\"') {
                        if (charAt != '\\') {
                            if (charAt != '\t') {
                                if (charAt != '\n') {
                                    if (charAt >= ' ' && charAt <= '~') {
                                        sb2.append(charAt);
                                    } else {
                                        sb2.append("\\u");
                                        sb2.append(c((charAt >> '\f') & 15));
                                        sb2.append(c((charAt >> '\b') & 15));
                                        sb2.append(c((charAt >> 4) & 15));
                                        sb2.append(c(charAt & 15));
                                    }
                                } else {
                                    sb2.append("\\n");
                                }
                            } else {
                                sb2.append("\\r");
                            }
                        } else {
                            sb2.append("\\\\");
                        }
                    } else {
                        sb2.append("\\\"");
                    }
                } else {
                    sb2.append("\\t");
                }
            } else {
                sb2.append("\\000");
            }
        }
        sb2.append('\"');
        return sb2.toString();
    }

    public static String e(Iterable<String> iterable) {
        StringBuilder sb2 = new StringBuilder();
        String str = "";
        for (String str2 : iterable) {
            sb2.append(str);
            sb2.append(d(str2));
            str = ", ";
        }
        return sb2.toString();
    }

    public static String f(String[] strArr) {
        return e(Arrays.asList(strArr));
    }

    public static String g(Collection<String> collection, String str) {
        StringBuilder sb2 = new StringBuilder();
        int i10 = 0;
        for (String str2 : collection) {
            if (i10 > 0) {
                sb2.append(str);
            }
            sb2.append(str2);
            i10++;
        }
        return sb2.toString();
    }

    public static String h(String str) {
        return d(str);
    }

    public static String i(String[] strArr) {
        return f(strArr);
    }

    public static byte[] j(String str) {
        try {
            return str.getBytes("UTF-8");
        } catch (UnsupportedEncodingException e10) {
            throw c.a("UTF-8 should always be supported", e10);
        }
    }

    public static String k(byte[] bArr) {
        return b("ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789-_", bArr);
    }

    public static String l(byte[] bArr) {
        return m(bArr, 0, bArr.length);
    }

    public static String m(byte[] bArr, int i10, int i11) {
        return f51850a.newDecoder().decode(ByteBuffer.wrap(bArr, i10, i11)).toString();
    }
}
