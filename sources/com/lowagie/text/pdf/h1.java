package com.lowagie.text.pdf;

import com.inmobi.commons.core.configs.AdConfig;
import com.ironsource.cc;
import com.lowagie.text.ExceptionConverter;
import java.io.UnsupportedEncodingException;
import java.util.Locale;
import java.util.concurrent.ConcurrentHashMap;
/* compiled from: PdfEncodings.java */
/* loaded from: classes4.dex */
public class h1 {

    /* renamed from: a  reason: collision with root package name */
    static final char[] f29608a = {0, 1, 2, 3, 4, 5, 6, 7, '\b', '\t', '\n', 11, '\f', '\r', 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28, 29, 30, 31, ' ', '!', '\"', '#', '$', '%', '&', '\'', '(', ')', '*', '+', ',', '-', '.', '/', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', ':', ';', '<', cc.T, '>', '?', '@', 'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J', 'K', 'L', 'M', 'N', 'O', 'P', 'Q', 'R', 'S', 'T', 'U', 'V', 'W', 'X', 'Y', 'Z', '[', '\\', ']', '^', '_', '`', 'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j', 'k', 'l', 'm', 'n', 'o', 'p', 'q', 'r', 's', 't', 'u', 'v', 'w', 'x', 'y', 'z', '{', '|', '}', '~', 127, 8364, 65533, 8218, 402, 8222, 8230, 8224, 8225, 710, 8240, 352, 8249, 338, 65533, 381, 65533, 65533, 8216, 8217, 8220, 8221, 8226, 8211, 8212, 732, 8482, 353, 8250, 339, 65533, 382, 376, 160, 161, 162, 163, 164, 165, 166, 167, 168, 169, 170, 171, 172, 173, 174, 175, 176, 177, 178, 179, 180, 181, 182, 183, 184, 185, 186, 187, 188, 189, 190, 191, 192, 193, 194, 195, 196, 197, 198, 199, 200, 201, 202, 203, 204, 205, 206, 207, 208, 209, 210, 211, 212, 213, 214, 215, 216, 217, 218, 219, 220, 221, 222, 223, 224, 225, 226, 227, 228, 229, 230, 231, 232, 233, 234, 235, 236, 237, 238, 239, 240, 241, 242, 243, 244, 245, 246, 247, 248, 249, 250, 251, 252, 253, 254, 255};

    /* renamed from: b  reason: collision with root package name */
    static final char[] f29609b = {0, 1, 2, 3, 4, 5, 6, 7, '\b', '\t', '\n', 11, '\f', '\r', 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28, 29, 30, 31, ' ', '!', '\"', '#', '$', '%', '&', '\'', '(', ')', '*', '+', ',', '-', '.', '/', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', ':', ';', '<', cc.T, '>', '?', '@', 'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J', 'K', 'L', 'M', 'N', 'O', 'P', 'Q', 'R', 'S', 'T', 'U', 'V', 'W', 'X', 'Y', 'Z', '[', '\\', ']', '^', '_', '`', 'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j', 'k', 'l', 'm', 'n', 'o', 'p', 'q', 'r', 's', 't', 'u', 'v', 'w', 'x', 'y', 'z', '{', '|', '}', '~', 127, 8226, 8224, 8225, 8230, 8212, 8211, 402, 8260, 8249, 8250, 8722, 8240, 8222, 8220, 8221, 8216, 8217, 8218, 8482, 64257, 64258, 321, 338, 352, 376, 381, 305, 322, 339, 353, 382, 65533, 8364, 161, 162, 163, 164, 165, 166, 167, 168, 169, 170, 171, 172, 173, 174, 175, 176, 177, 178, 179, 180, 181, 182, 183, 184, 185, 186, 187, 188, 189, 190, 191, 192, 193, 194, 195, 196, 197, 198, 199, 200, 201, 202, 203, 204, 205, 206, 207, 208, 209, 210, 211, 212, 213, 214, 215, 216, 217, 218, 219, 220, 221, 222, 223, 224, 225, 226, 227, 228, 229, 230, 231, 232, 233, 234, 235, 236, 237, 238, 239, 240, 241, 242, 243, 244, 245, 246, 247, 248, 249, 250, 251, 252, 253, 254, 255};

    /* renamed from: c  reason: collision with root package name */
    static final x f29610c = new x();

    /* renamed from: d  reason: collision with root package name */
    static final x f29611d = new x();

    /* renamed from: e  reason: collision with root package name */
    static ConcurrentHashMap<String, q> f29612e = new ConcurrentHashMap<>(200, 0.85f, 64);

    /* renamed from: f  reason: collision with root package name */
    static final ConcurrentHashMap<String, char[][]> f29613f;

    /* renamed from: g  reason: collision with root package name */
    public static final byte[][] f29614g;

    /* compiled from: PdfEncodings.java */
    /* loaded from: classes4.dex */
    private static class b implements q {

        /* renamed from: a  reason: collision with root package name */
        private static x f29615a = new x();

        /* renamed from: b  reason: collision with root package name */
        private static final char[] f29616b = {199, 252, 233, 226, 228, 224, 229, 231, 234, 235, 232, 239, 238, 236, 196, 197, 201, 230, 198, 244, 246, 242, 251, 249, 255, 214, 220, 162, 163, 165, 8359, 402, 225, 237, 243, 250, 241, 209, 170, 186, 191, 8976, 172, 189, 188, 161, 171, 187, 9617, 9618, 9619, 9474, 9508, 9569, 9570, 9558, 9557, 9571, 9553, 9559, 9565, 9564, 9563, 9488, 9492, 9524, 9516, 9500, 9472, 9532, 9566, 9567, 9562, 9556, 9577, 9574, 9568, 9552, 9580, 9575, 9576, 9572, 9573, 9561, 9560, 9554, 9555, 9579, 9578, 9496, 9484, 9608, 9604, 9612, 9616, 9600, 945, 223, 915, 960, 931, 963, 181, 964, 934, 920, 937, 948, 8734, 966, 949, 8745, 8801, 177, 8805, 8804, 8992, 8993, 247, 8776, 176, 8729, 183, 8730, 8319, 178, 9632, 160};

        static {
            int i10 = 0;
            while (true) {
                char[] cArr = f29616b;
                if (i10 < cArr.length) {
                    f29615a.g(cArr[i10], i10 + 128);
                    i10++;
                } else {
                    return;
                }
            }
        }

        private b() {
        }

        @Override // com.lowagie.text.pdf.q
        public byte[] a(char c10, String str) {
            if (c10 < 128) {
                return new byte[]{(byte) c10};
            }
            byte c11 = (byte) f29615a.c(c10);
            return c11 != 0 ? new byte[]{c11} : new byte[0];
        }

        @Override // com.lowagie.text.pdf.q
        public String b(byte[] bArr, String str) {
            int i10;
            char[] cArr = new char[bArr.length];
            int i11 = 0;
            for (byte b10 : bArr) {
                int i12 = b10 & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
                if (i12 >= 32) {
                    if (i12 < 128) {
                        i10 = i11 + 1;
                        cArr[i11] = (char) i12;
                    } else {
                        i10 = i11 + 1;
                        cArr[i11] = f29616b[i12 - 128];
                    }
                    i11 = i10;
                }
            }
            return new String(cArr, 0, i11);
        }

        @Override // com.lowagie.text.pdf.q
        public byte[] c(String str, String str2) {
            int i10;
            char[] charArray = str.toCharArray();
            byte[] bArr = new byte[charArray.length];
            int length = charArray.length;
            int i11 = 0;
            for (char c10 : charArray) {
                if (c10 < 128) {
                    i10 = i11 + 1;
                    bArr[i11] = (byte) c10;
                } else {
                    byte c11 = (byte) f29615a.c(c10);
                    if (c11 != 0) {
                        i10 = i11 + 1;
                        bArr[i11] = c11;
                    }
                }
                i11 = i10;
            }
            if (i11 == length) {
                return bArr;
            }
            byte[] bArr2 = new byte[i11];
            System.arraycopy(bArr, 0, bArr2, 0, i11);
            return bArr2;
        }
    }

    /* compiled from: PdfEncodings.java */
    /* loaded from: classes4.dex */
    private static class c implements q {

        /* renamed from: c  reason: collision with root package name */
        private static final x f29617c = new x();

        /* renamed from: d  reason: collision with root package name */
        private static final x f29618d = new x();

        /* renamed from: e  reason: collision with root package name */
        private static final char[] f29619e = {' ', '!', 8704, '#', 8707, '%', '&', 8715, '(', ')', '*', '+', ',', '-', '.', '/', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', ':', ';', '<', cc.T, '>', '?', 8773, 913, 914, 935, 916, 917, 934, 915, 919, 921, 977, 922, 923, 924, 925, 927, 928, 920, 929, 931, 932, 933, 962, 937, 926, 936, 918, '[', 8756, ']', 8869, '_', 773, 945, 946, 967, 948, 949, 981, 947, 951, 953, 966, 954, 955, 956, 957, 959, 960, 952, 961, 963, 964, 965, 982, 969, 958, 968, 950, '{', '|', '}', '~', 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 8364, 978, 8242, 8804, 8260, 8734, 402, 9827, 9830, 9829, 9824, 8596, 8592, 8593, 8594, 8595, 176, 177, 8243, 8805, 215, 8733, 8706, 8226, 247, 8800, 8801, 8776, 8230, 9474, 9472, 8629, 8501, 8465, 8476, 8472, 8855, 8853, 8709, 8745, 8746, 8835, 8839, 8836, 8834, 8838, 8712, 8713, 8736, 8711, 174, 169, 8482, 8719, 8730, 8226, 172, 8743, 8744, 8660, 8656, 8657, 8658, 8659, 9674, 9001, 0, 0, 0, 8721, 9115, 9116, 9117, 9121, 9122, 9123, 9127, 9128, 9129, 9130, 0, 9002, 8747, 8992, 9134, 8993, 9118, 9119, 9120, 9124, 9125, 9126, 9131, 9132, 9133, 0};

        /* renamed from: f  reason: collision with root package name */
        private static final char[] f29620f = {' ', 9985, 9986, 9987, 9988, 9742, 9990, 9991, 9992, 9993, 9755, 9758, 9996, 9997, 9998, 9999, 10000, 10001, 10002, 10003, 10004, 10005, 10006, 10007, 10008, 10009, 10010, 10011, 10012, 10013, 10014, 10015, 10016, 10017, 10018, 10019, 10020, 10021, 10022, 10023, 9733, 10025, 10026, 10027, 10028, 10029, 10030, 10031, 10032, 10033, 10034, 10035, 10036, 10037, 10038, 10039, 10040, 10041, 10042, 10043, 10044, 10045, 10046, 10047, 10048, 10049, 10050, 10051, 10052, 10053, 10054, 10055, 10056, 10057, 10058, 10059, 9679, 10061, 9632, 10063, 10064, 10065, 10066, 9650, 9660, 9670, 10070, 9687, 10072, 10073, 10074, 10075, 10076, 10077, 10078, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 10081, 10082, 10083, 10084, 10085, 10086, 10087, 9827, 9830, 9829, 9824, 9312, 9313, 9314, 9315, 9316, 9317, 9318, 9319, 9320, 9321, 10102, 10103, 10104, 10105, 10106, 10107, 10108, 10109, 10110, 10111, 10112, 10113, 10114, 10115, 10116, 10117, 10118, 10119, 10120, 10121, 10122, 10123, 10124, 10125, 10126, 10127, 10128, 10129, 10130, 10131, 10132, 8594, 8596, 8597, 10136, 10137, 10138, 10139, 10140, 10141, 10142, 10143, 10144, 10145, 10146, 10147, 10148, 10149, 10150, 10151, 10152, 10153, 10154, 10155, 10156, 10157, 10158, 10159, 0, 10161, 10162, 10163, 10164, 10165, 10166, 10167, 10168, 10169, 10170, 10171, 10172, 10173, 10174, 0};

        /* renamed from: a  reason: collision with root package name */
        private x f29621a;

        /* renamed from: b  reason: collision with root package name */
        private char[] f29622b;

        static {
            int i10 = 0;
            int i11 = 0;
            while (true) {
                char[] cArr = f29619e;
                if (i11 >= cArr.length) {
                    break;
                }
                char c10 = cArr[i11];
                if (c10 != 0) {
                    f29617c.g(c10, i11 + 32);
                }
                i11++;
            }
            while (true) {
                char[] cArr2 = f29620f;
                if (i10 < cArr2.length) {
                    char c11 = cArr2[i10];
                    if (c11 != 0) {
                        f29618d.g(c11, i10 + 32);
                    }
                    i10++;
                } else {
                    return;
                }
            }
        }

        c(boolean z10) {
            if (z10) {
                this.f29621a = f29617c;
                this.f29622b = f29619e;
                return;
            }
            this.f29621a = f29618d;
            this.f29622b = f29620f;
        }

        @Override // com.lowagie.text.pdf.q
        public byte[] a(char c10, String str) {
            byte c11 = (byte) this.f29621a.c(c10);
            return c11 != 0 ? new byte[]{c11} : new byte[0];
        }

        @Override // com.lowagie.text.pdf.q
        public String b(byte[] bArr, String str) {
            int length = bArr.length;
            char[] cArr = new char[length];
            for (int i10 = 0; i10 < length; i10++) {
                int i11 = bArr[i10] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
                if (i11 < 32) {
                    cArr[i10] = 0;
                } else {
                    cArr[i10] = this.f29622b[i11 - 32];
                }
            }
            return new String(cArr);
        }

        @Override // com.lowagie.text.pdf.q
        public byte[] c(String str, String str2) {
            char[] charArray = str.toCharArray();
            byte[] bArr = new byte[charArray.length];
            int length = charArray.length;
            int i10 = 0;
            for (char c10 : charArray) {
                byte c11 = (byte) this.f29621a.c(c10);
                if (c11 != 0) {
                    bArr[i10] = c11;
                    i10++;
                }
            }
            if (i10 == length) {
                return bArr;
            }
            byte[] bArr2 = new byte[i10];
            System.arraycopy(bArr, 0, bArr2, 0, i10);
            return bArr2;
        }
    }

    /* compiled from: PdfEncodings.java */
    /* loaded from: classes4.dex */
    private static class d implements q {
        private d() {
        }

        @Override // com.lowagie.text.pdf.q
        public byte[] a(char c10, String str) {
            int i10 = 65280 & c10;
            return (i10 == 0 || i10 == 61440) ? new byte[]{(byte) c10} : new byte[0];
        }

        @Override // com.lowagie.text.pdf.q
        public String b(byte[] bArr, String str) {
            return null;
        }

        @Override // com.lowagie.text.pdf.q
        public byte[] c(String str, String str2) {
            char[] charArray = str.toCharArray();
            byte[] bArr = new byte[charArray.length];
            int length = charArray.length;
            int i10 = 0;
            for (char c10 : charArray) {
                int i11 = 65280 & c10;
                if (i11 == 0 || i11 == 61440) {
                    bArr[i10] = (byte) c10;
                    i10++;
                }
            }
            if (i10 == length) {
                return bArr;
            }
            byte[] bArr2 = new byte[i10];
            System.arraycopy(bArr, 0, bArr2, 0, i10);
            return bArr2;
        }
    }

    /* compiled from: PdfEncodings.java */
    /* loaded from: classes4.dex */
    private static class e implements q {

        /* renamed from: a  reason: collision with root package name */
        private static final byte[] f29623a = {0, 35, 34, 0, 0, 0, 41, 62, 81, 42, 0, 0, 65, 63, 0, 0, 0, 0, 0, -4, 0, 0, 0, -5, 0, 0, 0, 0, 0, 0, 86, 0, 88, 89, 0, 0, 0, 0, 0, 0, 0, 0, -75, 0, 0, 0, 0, 0, -74, 0, 0, 0, -83, -81, -84, 0, 0, 0, 0, 0, 0, 0, 0, 124, 123, 0, 0, 0, 84, 0, 0, 0, 0, 0, 0, 0, 0, -90, 0, 0, 0, 113, 114, 0, 0, 0, 117, 0, 0, 0, 0, 0, 0, 125, 126, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, -116, -115, -114, -113, -112, -111, -110, -109, -108, -107, -127, -126, -125, -124, -123, -122, -121, -120, -119, -118, -116, -115, -114, -113, -112, -111, -110, -109, -108, -107, -24, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, -24, -40, 0, 0, -60, -58, 0, 0, -16, 0, 0, 0, 0, 0, 0, 0, 0, 0, -36, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0};

        private e() {
        }

        @Override // com.lowagie.text.pdf.q
        public byte[] a(char c10, String str) {
            byte b10;
            return c10 == ' ' ? new byte[]{(byte) c10} : (c10 < 9985 || c10 > 10174 || (b10 = f29623a[c10 + 55552]) == 0) ? new byte[0] : new byte[]{b10};
        }

        @Override // com.lowagie.text.pdf.q
        public String b(byte[] bArr, String str) {
            return null;
        }

        @Override // com.lowagie.text.pdf.q
        public byte[] c(String str, String str2) {
            byte b10;
            int i10;
            char[] charArray = str.toCharArray();
            byte[] bArr = new byte[charArray.length];
            int length = charArray.length;
            int i11 = 0;
            for (char c10 : charArray) {
                if (c10 == ' ') {
                    i10 = i11 + 1;
                    bArr[i11] = (byte) c10;
                } else {
                    if (c10 >= 9985 && c10 <= 10174 && (b10 = f29623a[c10 - 9984]) != 0) {
                        i10 = i11 + 1;
                        bArr[i11] = b10;
                    }
                }
                i11 = i10;
            }
            if (i11 == length) {
                return bArr;
            }
            byte[] bArr2 = new byte[i11];
            System.arraycopy(bArr, 0, bArr2, 0, i11);
            return bArr2;
        }
    }

    static {
        for (int i10 = 128; i10 < 161; i10++) {
            char c10 = f29608a[i10];
            if (c10 != 65533) {
                f29610c.g(c10, i10);
            }
        }
        for (int i11 = 128; i11 < 161; i11++) {
            char c11 = f29609b[i11];
            if (c11 != 65533) {
                f29611d.g(c11, i11);
            }
        }
        a("Wingdings", new e());
        a("Symbol", new c(true));
        a("ZapfDingbats", new c(false));
        a("SymbolTT", new d());
        a("Cp437", new b());
        f29613f = new ConcurrentHashMap<>(100, 0.85f, 64);
        f29614g = new byte[][]{new byte[]{10}, new byte[]{13, 10}};
    }

    public static void a(String str, q qVar) {
        f29612e.putIfAbsent(str.toLowerCase(Locale.ROOT), qVar);
    }

    public static final byte[] b(char c10, String str) {
        x xVar;
        byte[] a10;
        if (str == null || str.length() == 0) {
            return new byte[]{(byte) c10};
        }
        q qVar = f29612e.get(str.toLowerCase(Locale.ROOT));
        if (qVar != null && (a10 = qVar.a(c10, str)) != null) {
            return a10;
        }
        if (str.equals("Cp1252")) {
            xVar = f29610c;
        } else if (str.equals("PDF")) {
            xVar = f29611d;
        } else {
            xVar = null;
        }
        if (xVar != null) {
            char c11 = c10;
            if (c10 >= 128) {
                c11 = c10;
                if (c10 <= 160 || c10 > 255) {
                    c11 = xVar.c(c10);
                }
            }
            return c11 != 0 ? new byte[]{(byte) c11} : new byte[0];
        } else if (str.equals("UnicodeBig")) {
            return new byte[]{-2, -1, (byte) (c10 >> '\b'), (byte) (c10 & 255)};
        } else {
            try {
                return String.valueOf(c10).getBytes(str);
            } catch (UnsupportedEncodingException e10) {
                throw new ExceptionConverter(e10);
            }
        }
    }

    public static final byte[] c(String str, String str2) {
        x xVar;
        byte[] c10;
        int i10 = 0;
        if (str == null) {
            return new byte[0];
        }
        if (str2 != null && str2.length() != 0) {
            q qVar = f29612e.get(str2.toLowerCase(Locale.ROOT));
            if (qVar != null && (c10 = qVar.c(str, str2)) != null) {
                return c10;
            }
            if (str2.equals("Cp1252")) {
                xVar = f29610c;
            } else if (str2.equals("PDF")) {
                xVar = f29611d;
            } else {
                xVar = null;
            }
            if (xVar != null) {
                char[] charArray = str.toCharArray();
                int length = charArray.length;
                byte[] bArr = new byte[length];
                int i11 = 0;
                for (char c11 : charArray) {
                    char c12 = c11;
                    if (c11 >= 128) {
                        c12 = c11;
                        if (c11 <= 160 || c11 > 255) {
                            c12 = xVar.c(c11);
                        }
                    }
                    if (c12 != 0) {
                        bArr[i11] = (byte) c12;
                        i11++;
                    }
                }
                if (i11 == length) {
                    return bArr;
                }
                byte[] bArr2 = new byte[i11];
                System.arraycopy(bArr, 0, bArr2, 0, i11);
                return bArr2;
            } else if (str2.equals("UnicodeBig")) {
                char[] charArray2 = str.toCharArray();
                int length2 = charArray2.length;
                int i12 = 2;
                byte[] bArr3 = new byte[(charArray2.length * 2) + 2];
                bArr3[0] = -2;
                bArr3[1] = -1;
                int length3 = charArray2.length;
                while (i10 < length3) {
                    char c13 = charArray2[i10];
                    int i13 = i12 + 1;
                    bArr3[i12] = (byte) (c13 >> '\b');
                    i12 = i13 + 1;
                    bArr3[i13] = (byte) (c13 & 255);
                    i10++;
                }
                return bArr3;
            } else {
                try {
                    return str.getBytes(str2);
                } catch (UnsupportedEncodingException e10) {
                    throw new ExceptionConverter(e10);
                }
            }
        }
        int length4 = str.length();
        byte[] bArr4 = new byte[length4];
        while (i10 < length4) {
            bArr4[i10] = (byte) str.charAt(i10);
            i10++;
        }
        return bArr4;
    }

    public static final String d(byte[] bArr, String str) {
        char[] cArr;
        String b10;
        if (bArr == null) {
            return "";
        }
        int i10 = 0;
        if (str != null && str.length() != 0) {
            q qVar = f29612e.get(str.toLowerCase(Locale.ROOT));
            if (qVar != null && (b10 = qVar.b(bArr, str)) != null) {
                return b10;
            }
            if (str.equals("Cp1252")) {
                cArr = f29608a;
            } else if (str.equals("PDF")) {
                cArr = f29609b;
            } else {
                cArr = null;
            }
            if (cArr != null) {
                int length = bArr.length;
                char[] cArr2 = new char[length];
                while (i10 < length) {
                    cArr2[i10] = cArr[bArr[i10] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED];
                    i10++;
                }
                return new String(cArr2);
            }
            try {
                return new String(bArr, str);
            } catch (UnsupportedEncodingException e10) {
                throw new ExceptionConverter(e10);
            }
        }
        char[] cArr3 = new char[bArr.length];
        while (i10 < bArr.length) {
            cArr3[i10] = (char) (bArr[i10] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED);
            i10++;
        }
        return new String(cArr3);
    }

    public static boolean e(String str) {
        if (str == null) {
            return true;
        }
        int length = str.length();
        for (int i10 = 0; i10 < length; i10++) {
            char charAt = str.charAt(i10);
            if (charAt >= 128 && ((charAt <= 160 || charAt > 255) && !f29611d.b(charAt))) {
                return false;
            }
        }
        return true;
    }
}
