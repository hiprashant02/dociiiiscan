package oo;

import com.facebook.spectrum.image.ImageSize;
import com.inmobi.commons.core.configs.AdConfig;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.security.AccessController;
import java.security.PrivilegedAction;
/* loaded from: classes5.dex */
public final class j {

    /* renamed from: a  reason: collision with root package name */
    private static String f49700a;

    /* loaded from: classes5.dex */
    static class a implements PrivilegedAction<String> {
        a() {
        }

        @Override // java.security.PrivilegedAction
        /* renamed from: a */
        public String run() {
            return System.getProperty("line.separator");
        }
    }

    static {
        try {
            try {
                f49700a = (String) AccessController.doPrivileged(new a());
            } catch (Exception unused) {
                f49700a = String.format("%n", new Object[0]);
            }
        } catch (Exception unused2) {
            f49700a = "\n";
        }
    }

    public static char[] a(byte[] bArr) {
        int length = bArr.length;
        char[] cArr = new char[length];
        for (int i10 = 0; i10 != length; i10++) {
            cArr[i10] = (char) (bArr[i10] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED);
        }
        return cArr;
    }

    public static String b(byte[] bArr) {
        return new String(a(bArr));
    }

    public static String c(byte[] bArr) {
        char[] cArr = new char[bArr.length];
        int c10 = po.c.c(bArr, cArr);
        if (c10 >= 0) {
            return new String(cArr, 0, c10);
        }
        throw new IllegalArgumentException("Invalid UTF-8 input");
    }

    public static String d() {
        return f49700a;
    }

    public static byte[] e(String str) {
        int length = str.length();
        byte[] bArr = new byte[length];
        for (int i10 = 0; i10 != length; i10++) {
            bArr[i10] = (byte) str.charAt(i10);
        }
        return bArr;
    }

    public static String f(String str) {
        char[] charArray = str.toCharArray();
        boolean z10 = false;
        for (int i10 = 0; i10 != charArray.length; i10++) {
            char c10 = charArray[i10];
            if ('A' <= c10 && 'Z' >= c10) {
                charArray[i10] = (char) ((c10 - 'A') + 97);
                z10 = true;
            }
        }
        if (z10) {
            return new String(charArray);
        }
        return str;
    }

    public static void g(char[] cArr, OutputStream outputStream) {
        int i10;
        char c10;
        int i11 = 0;
        while (i11 < cArr.length) {
            char c11 = cArr[i11];
            char c12 = c11;
            if (c11 >= 128) {
                if (c11 < 2048) {
                    i10 = (c11 >> 6) | 192;
                } else if (c11 >= 55296 && c11 <= 57343) {
                    i11++;
                    if (i11 < cArr.length) {
                        char c13 = cArr[i11];
                        if (c11 <= 56319) {
                            int i12 = (((c11 & 1023) << 10) | (c13 & 1023)) + ImageSize.MAX_IMAGE_SIDE_DIMENSION;
                            outputStream.write((i12 >> 18) | 240);
                            outputStream.write(((i12 >> 12) & 63) | 128);
                            outputStream.write(((i12 >> 6) & 63) | 128);
                            c10 = i12;
                            c12 = (c10 & 63) | 128;
                        } else {
                            throw new IllegalStateException("invalid UTF-16 codepoint");
                        }
                    } else {
                        throw new IllegalStateException("invalid UTF-16 codepoint");
                    }
                } else {
                    outputStream.write((c11 >> '\f') | 224);
                    i10 = ((c11 >> 6) & 63) | 128;
                }
                outputStream.write(i10);
                c10 = c11;
                c12 = (c10 & 63) | 128;
            }
            outputStream.write(c12);
            i11++;
        }
    }

    public static byte[] h(char[] cArr) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            g(cArr, byteArrayOutputStream);
            return byteArrayOutputStream.toByteArray();
        } catch (IOException unused) {
            throw new IllegalStateException("cannot encode string to byte array!");
        }
    }

    public static String i(String str) {
        char[] charArray = str.toCharArray();
        boolean z10 = false;
        for (int i10 = 0; i10 != charArray.length; i10++) {
            char c10 = charArray[i10];
            if ('a' <= c10 && 'z' >= c10) {
                charArray[i10] = (char) ((c10 - 'a') + 65);
                z10 = true;
            }
        }
        if (z10) {
            return new String(charArray);
        }
        return str;
    }
}
