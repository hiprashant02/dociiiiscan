package nj;

import com.inmobi.commons.core.configs.AdConfig;
import com.ironsource.b9;
import com.microsoft.identity.common.java.AuthenticationConstants;
import java.net.IDN;
import java.net.InetAddress;
import java.util.Locale;
import okio.e;
/* compiled from: HttpUrl.java */
/* loaded from: classes5.dex */
public final class a {

    /* renamed from: e  reason: collision with root package name */
    private static final char[] f49267e = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    /* renamed from: a  reason: collision with root package name */
    private final String f49268a;

    /* renamed from: b  reason: collision with root package name */
    private final String f49269b;

    /* renamed from: c  reason: collision with root package name */
    private final int f49270c;

    /* renamed from: d  reason: collision with root package name */
    private final String f49271d;

    /* compiled from: HttpUrl.java */
    /* loaded from: classes5.dex */
    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        String f49272a;

        /* renamed from: b  reason: collision with root package name */
        String f49273b;

        /* renamed from: c  reason: collision with root package name */
        int f49274c = -1;

        private static String b(String str, int i10, int i11) {
            String d10 = a.d(str, i10, i11, false);
            if (d10.startsWith(b9.i.f23666d) && d10.endsWith(b9.i.f23668e)) {
                InetAddress e10 = e(d10, 1, d10.length() - 1);
                if (e10 == null) {
                    return null;
                }
                byte[] address = e10.getAddress();
                if (address.length == 16) {
                    return i(address);
                }
                throw new AssertionError();
            }
            return f(d10);
        }

        private static boolean c(String str) {
            for (int i10 = 0; i10 < str.length(); i10++) {
                char charAt = str.charAt(i10);
                if (charAt <= 31 || charAt >= 127 || " #%/:?@[\\]".indexOf(charAt) != -1) {
                    return true;
                }
            }
            return false;
        }

        private static boolean d(String str, int i10, int i11, byte[] bArr, int i12) {
            int i13 = i12;
            while (i10 < i11) {
                if (i13 == bArr.length) {
                    return false;
                }
                if (i13 != i12) {
                    if (str.charAt(i10) != '.') {
                        return false;
                    }
                    i10++;
                }
                int i14 = i10;
                int i15 = 0;
                while (i14 < i11) {
                    char charAt = str.charAt(i14);
                    if (charAt < '0' || charAt > '9') {
                        break;
                    } else if ((i15 == 0 && i10 != i14) || (i15 = ((i15 * 10) + charAt) - 48) > 255) {
                        return false;
                    } else {
                        i14++;
                    }
                }
                if (i14 - i10 == 0) {
                    return false;
                }
                bArr[i13] = (byte) i15;
                i13++;
                i10 = i14;
            }
            if (i13 != i12 + 4) {
                return false;
            }
            return true;
        }

        /* JADX WARN: Code restructure failed: missing block: B:41:0x0079, code lost:
            return null;
         */
        /* JADX WARN: Removed duplicated region for block: B:31:0x004f  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        private static java.net.InetAddress e(java.lang.String r11, int r12, int r13) {
            /*
                r0 = 16
                byte[] r1 = new byte[r0]
                r2 = 0
                r3 = -1
                r4 = r2
                r5 = r3
                r6 = r5
            L9:
                r7 = 0
                if (r12 >= r13) goto L7a
                if (r4 != r0) goto Lf
                return r7
            Lf:
                int r8 = r12 + 2
                if (r8 > r13) goto L27
                java.lang.String r9 = "::"
                r10 = 2
                boolean r9 = r11.regionMatches(r12, r9, r2, r10)
                if (r9 == 0) goto L27
                if (r5 == r3) goto L1f
                return r7
            L1f:
                int r4 = r4 + 2
                r5 = r4
                if (r8 != r13) goto L25
                goto L7a
            L25:
                r6 = r8
                goto L4b
            L27:
                if (r4 == 0) goto L4a
                java.lang.String r8 = ":"
                r9 = 1
                boolean r8 = r11.regionMatches(r12, r8, r2, r9)
                if (r8 == 0) goto L35
                int r12 = r12 + 1
                goto L4a
            L35:
                java.lang.String r8 = "."
                boolean r12 = r11.regionMatches(r12, r8, r2, r9)
                if (r12 == 0) goto L49
                int r12 = r4 + (-2)
                boolean r11 = d(r11, r6, r13, r1, r12)
                if (r11 != 0) goto L46
                return r7
            L46:
                int r4 = r4 + 2
                goto L7a
            L49:
                return r7
            L4a:
                r6 = r12
            L4b:
                r8 = r2
                r12 = r6
            L4d:
                if (r12 >= r13) goto L60
                char r9 = r11.charAt(r12)
                int r9 = nj.a.a(r9)
                if (r9 != r3) goto L5a
                goto L60
            L5a:
                int r8 = r8 << 4
                int r8 = r8 + r9
                int r12 = r12 + 1
                goto L4d
            L60:
                int r9 = r12 - r6
                if (r9 == 0) goto L79
                r10 = 4
                if (r9 <= r10) goto L68
                goto L79
            L68:
                int r7 = r4 + 1
                int r9 = r8 >>> 8
                r9 = r9 & 255(0xff, float:3.57E-43)
                byte r9 = (byte) r9
                r1[r4] = r9
                int r4 = r7 + 1
                r8 = r8 & 255(0xff, float:3.57E-43)
                byte r8 = (byte) r8
                r1[r7] = r8
                goto L9
            L79:
                return r7
            L7a:
                if (r4 == r0) goto L8b
                if (r5 != r3) goto L7f
                return r7
            L7f:
                int r11 = r4 - r5
                int r12 = 16 - r11
                java.lang.System.arraycopy(r1, r5, r1, r12, r11)
                int r0 = r0 - r4
                int r0 = r0 + r5
                java.util.Arrays.fill(r1, r5, r0, r2)
            L8b:
                java.net.InetAddress r11 = java.net.InetAddress.getByAddress(r1)     // Catch: java.net.UnknownHostException -> L90
                return r11
            L90:
                java.lang.AssertionError r11 = new java.lang.AssertionError
                r11.<init>()
                throw r11
            */
            throw new UnsupportedOperationException("Method not decompiled: nj.a.b.e(java.lang.String, int, int):java.net.InetAddress");
        }

        private static String f(String str) {
            try {
                String lowerCase = IDN.toASCII(str).toLowerCase(Locale.US);
                if (lowerCase.isEmpty()) {
                    return null;
                }
                if (c(lowerCase)) {
                    return null;
                }
                return lowerCase;
            } catch (IllegalArgumentException unused) {
                return null;
            }
        }

        private static String i(byte[] bArr) {
            int i10 = -1;
            int i11 = 0;
            int i12 = 0;
            int i13 = 0;
            while (i12 < bArr.length) {
                int i14 = i12;
                while (i14 < 16 && bArr[i14] == 0 && bArr[i14 + 1] == 0) {
                    i14 += 2;
                }
                int i15 = i14 - i12;
                if (i15 > i13) {
                    i10 = i12;
                    i13 = i15;
                }
                i12 = i14 + 2;
            }
            e eVar = new e();
            while (i11 < bArr.length) {
                if (i11 == i10) {
                    eVar.writeByte(58);
                    i11 += i13;
                    if (i11 == 16) {
                        eVar.writeByte(58);
                    }
                } else {
                    if (i11 > 0) {
                        eVar.writeByte(58);
                    }
                    eVar.N0(((bArr[i11] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8) | (bArr[i11 + 1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED));
                    i11 += 2;
                }
            }
            return eVar.Y0();
        }

        public a a() {
            if (this.f49272a != null) {
                if (this.f49273b != null) {
                    return new a(this);
                }
                throw new IllegalStateException("host == null");
            }
            throw new IllegalStateException("scheme == null");
        }

        int g() {
            int i10 = this.f49274c;
            if (i10 == -1) {
                return a.b(this.f49272a);
            }
            return i10;
        }

        public b h(String str) {
            if (str != null) {
                String b10 = b(str, 0, str.length());
                if (b10 != null) {
                    this.f49273b = b10;
                    return this;
                }
                throw new IllegalArgumentException("unexpected host: " + str);
            }
            throw new IllegalArgumentException("host == null");
        }

        public b j(int i10) {
            if (i10 > 0 && i10 <= 65535) {
                this.f49274c = i10;
                return this;
            }
            throw new IllegalArgumentException("unexpected port: " + i10);
        }

        public b k(String str) {
            if (str != null) {
                if (str.equalsIgnoreCase("http")) {
                    this.f49272a = "http";
                } else if (str.equalsIgnoreCase(AuthenticationConstants.HTTPS_PROTOCOL_STRING)) {
                    this.f49272a = AuthenticationConstants.HTTPS_PROTOCOL_STRING;
                } else {
                    throw new IllegalArgumentException("unexpected scheme: " + str);
                }
                return this;
            }
            throw new IllegalArgumentException("scheme == null");
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(this.f49272a);
            sb2.append("://");
            if (this.f49273b.indexOf(58) != -1) {
                sb2.append('[');
                sb2.append(this.f49273b);
                sb2.append(']');
            } else {
                sb2.append(this.f49273b);
            }
            int g10 = g();
            if (g10 != a.b(this.f49272a)) {
                sb2.append(':');
                sb2.append(g10);
            }
            return sb2.toString();
        }
    }

    static int a(char c10) {
        if (c10 >= '0' && c10 <= '9') {
            return c10 - '0';
        }
        char c11 = 'a';
        if (c10 < 'a' || c10 > 'f') {
            c11 = 'A';
            if (c10 < 'A' || c10 > 'F') {
                return -1;
            }
        }
        return (c10 - c11) + 10;
    }

    public static int b(String str) {
        if (str.equals("http")) {
            return 80;
        }
        if (str.equals(AuthenticationConstants.HTTPS_PROTOCOL_STRING)) {
            return 443;
        }
        return -1;
    }

    static String d(String str, int i10, int i11, boolean z10) {
        for (int i12 = i10; i12 < i11; i12++) {
            char charAt = str.charAt(i12);
            if (charAt == '%' || (charAt == '+' && z10)) {
                e eVar = new e();
                eVar.y1(str, i10, i12);
                e(eVar, str, i12, i11, z10);
                return eVar.Y0();
            }
        }
        return str.substring(i10, i11);
    }

    static void e(e eVar, String str, int i10, int i11, boolean z10) {
        int i12;
        while (i10 < i11) {
            int codePointAt = str.codePointAt(i10);
            if (codePointAt == 37 && (i12 = i10 + 2) < i11) {
                int a10 = a(str.charAt(i10 + 1));
                int a11 = a(str.charAt(i12));
                if (a10 != -1 && a11 != -1) {
                    eVar.writeByte((a10 << 4) + a11);
                    i10 = i12;
                }
                eVar.z1(codePointAt);
            } else {
                if (codePointAt == 43 && z10) {
                    eVar.writeByte(32);
                }
                eVar.z1(codePointAt);
            }
            i10 += Character.charCount(codePointAt);
        }
    }

    public String c() {
        return this.f49269b;
    }

    public boolean equals(Object obj) {
        if ((obj instanceof a) && ((a) obj).f49271d.equals(this.f49271d)) {
            return true;
        }
        return false;
    }

    public int f() {
        return this.f49270c;
    }

    public int hashCode() {
        return this.f49271d.hashCode();
    }

    public String toString() {
        return this.f49271d;
    }

    private a(b bVar) {
        this.f49268a = bVar.f49272a;
        this.f49269b = bVar.f49273b;
        this.f49270c = bVar.g();
        this.f49271d = bVar.toString();
    }
}
