package com.lowagie.text.pdf;

import com.facebook.spectrum.image.ImageSize;
import com.google.firebase.crashlytics.internal.metadata.UserMetadata;
import com.inmobi.commons.core.configs.AdConfig;
import com.lowagie.text.DocumentException;
import java.io.InputStream;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.StringTokenizer;
import java.util.concurrent.ConcurrentHashMap;
/* compiled from: BaseFont.java */
/* loaded from: classes4.dex */
public abstract class c {

    /* renamed from: q  reason: collision with root package name */
    public static final int[] f29353q = {0, 383, UserMetadata.MAX_INTERNAL_KEY_SIZE, 8303, 8352, 8399, 64256, 64262};

    /* renamed from: r  reason: collision with root package name */
    public static final int[] f29354r = {0, 127, 1536, 1663, 8352, 8399, 64336, 64511, 65136, 65279};

    /* renamed from: s  reason: collision with root package name */
    public static final int[] f29355s = {0, 127, 1424, 1535, 8352, 8399, 64285, 64335};

    /* renamed from: t  reason: collision with root package name */
    public static final int[] f29356t = {0, 127, 1024, 1327, UserMetadata.MAX_INTERNAL_KEY_SIZE, 8303, 8352, 8399};

    /* renamed from: u  reason: collision with root package name */
    protected static ConcurrentHashMap<String, c> f29357u = new ConcurrentHashMap<>(500, 0.85f, 64);

    /* renamed from: v  reason: collision with root package name */
    protected static final HashMap<String, a2> f29358v;

    /* renamed from: a  reason: collision with root package name */
    protected ArrayList<int[]> f29359a;

    /* renamed from: b  reason: collision with root package name */
    int f29360b;

    /* renamed from: g  reason: collision with root package name */
    protected String f29365g;

    /* renamed from: h  reason: collision with root package name */
    protected boolean f29366h;

    /* renamed from: o  reason: collision with root package name */
    protected x f29373o;

    /* renamed from: p  reason: collision with root package name */
    protected SecureRandom f29374p;

    /* renamed from: c  reason: collision with root package name */
    protected int[] f29361c = new int[256];

    /* renamed from: d  reason: collision with root package name */
    protected String[] f29362d = new String[256];

    /* renamed from: e  reason: collision with root package name */
    protected char[] f29363e = new char[256];

    /* renamed from: f  reason: collision with root package name */
    protected int[][] f29364f = new int[256];

    /* renamed from: i  reason: collision with root package name */
    protected int f29367i = -1;

    /* renamed from: j  reason: collision with root package name */
    protected boolean f29368j = true;

    /* renamed from: k  reason: collision with root package name */
    protected boolean f29369k = false;

    /* renamed from: l  reason: collision with root package name */
    protected boolean f29370l = false;

    /* renamed from: m  reason: collision with root package name */
    protected boolean f29371m = true;

    /* renamed from: n  reason: collision with root package name */
    protected boolean f29372n = false;

    static {
        HashMap<String, a2> hashMap = new HashMap<>();
        f29358v = hashMap;
        hashMap.put("Courier", a2.f29023c3);
        hashMap.put("Courier-Bold", a2.f29035d3);
        hashMap.put("Courier-BoldOblique", a2.f29061f3);
        hashMap.put("Courier-Oblique", a2.f29048e3);
        hashMap.put("Helvetica", a2.S5);
        hashMap.put("Helvetica-Bold", a2.T5);
        hashMap.put("Helvetica-BoldOblique", a2.V5);
        hashMap.put("Helvetica-Oblique", a2.U5);
        hashMap.put("Symbol", a2.f29019bb);
        hashMap.put("Times-Roman", a2.f29215rb);
        hashMap.put("Times-Bold", a2.f29227sb);
        hashMap.put("Times-BoldItalic", a2.f29251ub);
        hashMap.put("Times-Italic", a2.f29239tb);
        hashMap.put("ZapfDingbats", a2.f29058ed);
    }

    public static InputStream A(String str, ClassLoader classLoader) {
        InputStream inputStream;
        if (str.startsWith("/")) {
            str = str.substring(1);
        }
        if (classLoader != null) {
            inputStream = classLoader.getResourceAsStream(str);
            if (inputStream != null) {
                return inputStream;
            }
        } else {
            inputStream = null;
        }
        try {
            ClassLoader contextClassLoader = Thread.currentThread().getContextClassLoader();
            if (contextClassLoader != null) {
                inputStream = contextClassLoader.getResourceAsStream(str);
            }
        } catch (Throwable unused) {
        }
        if (inputStream == null) {
            inputStream = c.class.getResourceAsStream("/" + str);
        }
        if (inputStream == null) {
            return ClassLoader.getSystemResourceAsStream(str);
        }
        return inputStream;
    }

    protected static String L(String str) {
        if (!str.equals("winansi") && !str.equals("")) {
            if (str.equals("macroman")) {
                return "MacRoman";
            }
            return str;
        }
        return "Cp1252";
    }

    public static c e(String str, String str2, boolean z10) {
        return g(str, str2, z10, true, null, null, false);
    }

    public static c f(String str, String str2, boolean z10, boolean z11, byte[] bArr, byte[] bArr2) {
        return g(str, str2, z10, z11, bArr, bArr2, false);
    }

    public static c g(String str, String str2, boolean z10, boolean z11, byte[] bArr, byte[] bArr2, boolean z12) {
        return h(str, str2, z10, z11, bArr, bArr2, false, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:57:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.lowagie.text.pdf.c h(java.lang.String r11, java.lang.String r12, boolean r13, boolean r14, byte[] r15, byte[] r16, boolean r17, boolean r18) {
        /*
            Method dump skipped, instructions count: 266
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lowagie.text.pdf.c.h(java.lang.String, java.lang.String, boolean, boolean, byte[], byte[], boolean, boolean):com.lowagie.text.pdf.c");
    }

    public static String[] j(String str) {
        return new o(str).n0();
    }

    public static Object[] k(String str, String str2, byte[] bArr) {
        c z3Var;
        String n10 = n(str);
        if (!n10.toLowerCase().endsWith(".ttf") && !n10.toLowerCase().endsWith(".otf") && n10.toLowerCase().indexOf(".ttc,") <= 0) {
            z3Var = f(str, str2, false, false, bArr, null);
        } else {
            z3Var = new z3(str, "Cp1252", false, bArr, true, false);
        }
        return new Object[]{z3Var.w(), z3Var.s(), z3Var.v()};
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public static String n(String str) {
        if (str.endsWith(",Bold")) {
            return str.substring(0, str.length() - 5);
        }
        if (str.endsWith(",Italic")) {
            return str.substring(0, str.length() - 7);
        }
        if (str.endsWith(",BoldItalic")) {
            return str.substring(0, str.length() - 11);
        }
        return str;
    }

    public static InputStream z(String str) {
        return A(str, null);
    }

    protected SecureRandom B() {
        SecureRandom secureRandom = this.f29374p;
        if (secureRandom != null) {
            return secureRandom;
        }
        return new SecureRandom();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public char C(int i10) {
        return this.f29363e[i10];
    }

    public int E(int i10) {
        if (this.f29372n) {
            if (i10 >= 128 && (i10 < 160 || i10 > 255)) {
                return this.f29361c[h1.f29610c.c(i10)];
            }
            return this.f29361c[i10];
        }
        int i11 = 0;
        for (byte b10 : b((char) i10)) {
            i11 += this.f29361c[b10 & AdConfig.NETWORK_LOAD_LIMIT_DISABLED];
        }
        return i11;
    }

    public int F(String str) {
        int i10;
        int i11 = 0;
        if (this.f29372n) {
            int length = str.length();
            int i12 = 0;
            while (i11 < length) {
                char charAt = str.charAt(i11);
                if (charAt >= 128 && (charAt < 160 || charAt > 255)) {
                    i10 = this.f29361c[h1.f29610c.c(charAt)];
                } else {
                    i10 = this.f29361c[charAt];
                }
                i12 += i10;
                i11++;
            }
            return i12;
        }
        byte[] c10 = c(str);
        int length2 = c10.length;
        int i13 = 0;
        while (i11 < length2) {
            i13 += this.f29361c[c10[i11] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED];
            i11++;
        }
        return i13;
    }

    public float G(int i10, float f10) {
        return E(i10) * 0.001f * f10;
    }

    public float H(String str, float f10) {
        return F(str) * 0.001f * f10;
    }

    public boolean I() {
        return this.f29366h;
    }

    public boolean J() {
        return this.f29368j;
    }

    public boolean K() {
        return this.f29371m;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract void M(q3 q3Var, u1 u1Var, Object[] objArr);

    public boolean a(int i10) {
        if (b(i10).length > 0) {
            return true;
        }
        return false;
    }

    byte[] b(int i10) {
        if (this.f29370l) {
            return h1.b((char) i10, null);
        }
        x xVar = this.f29373o;
        if (xVar != null) {
            return xVar.b(i10) ? new byte[]{(byte) this.f29373o.c(i10)} : new byte[0];
        }
        return h1.b((char) i10, this.f29365g);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public byte[] c(String str) {
        if (this.f29370l) {
            return h1.c(str, null);
        }
        if (this.f29373o != null) {
            byte[] bArr = new byte[str.length()];
            int length = str.length();
            int i10 = 0;
            for (int i11 = 0; i11 < length; i11++) {
                char charAt = str.charAt(i11);
                if (this.f29373o.b(charAt)) {
                    bArr[i10] = (byte) this.f29373o.c(charAt);
                    i10++;
                }
            }
            if (i10 < length) {
                byte[] bArr2 = new byte[i10];
                System.arraycopy(bArr, 0, bArr2, 0, i10);
                return bArr2;
            }
            return bArr;
        }
        return h1.c(str, this.f29365g);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void d() {
        char c10;
        int i10;
        int parseInt;
        int i11 = 0;
        if (this.f29365g.startsWith("#")) {
            this.f29373o = new x();
            StringTokenizer stringTokenizer = new StringTokenizer(this.f29365g.substring(1), " ,\t\n\r\f");
            if (stringTokenizer.nextToken().equals("full")) {
                while (stringTokenizer.hasMoreTokens()) {
                    String nextToken = stringTokenizer.nextToken();
                    String nextToken2 = stringTokenizer.nextToken();
                    char parseInt2 = (char) Integer.parseInt(stringTokenizer.nextToken(), 16);
                    if (nextToken.startsWith("'")) {
                        parseInt = nextToken.charAt(1);
                    } else {
                        parseInt = Integer.parseInt(nextToken);
                    }
                    int i12 = parseInt % 256;
                    this.f29373o.g(parseInt2, i12);
                    this.f29362d[i12] = nextToken2;
                    this.f29363e[i12] = parseInt2;
                    this.f29361c[i12] = y(parseInt2, nextToken2);
                    this.f29364f[i12] = x(parseInt2, nextToken2);
                }
            } else {
                if (stringTokenizer.hasMoreTokens()) {
                    i10 = Integer.parseInt(stringTokenizer.nextToken());
                } else {
                    i10 = 0;
                }
                while (stringTokenizer.hasMoreTokens() && i10 < 256) {
                    int parseInt3 = Integer.parseInt(stringTokenizer.nextToken(), 16) % ImageSize.MAX_IMAGE_SIDE_DIMENSION;
                    String b10 = u.b(parseInt3);
                    if (b10 != null) {
                        this.f29373o.g(parseInt3, i10);
                        this.f29362d[i10] = b10;
                        this.f29363e[i10] = (char) parseInt3;
                        this.f29361c[i10] = y(parseInt3, b10);
                        this.f29364f[i10] = x(parseInt3, b10);
                        i10++;
                    }
                }
            }
            while (i11 < 256) {
                String[] strArr = this.f29362d;
                if (strArr[i11] == null) {
                    strArr[i11] = ".notdef";
                }
                i11++;
            }
        } else if (this.f29368j) {
            while (i11 < 256) {
                this.f29361c[i11] = y(i11, null);
                this.f29364f[i11] = x(i11, null);
                i11++;
            }
        } else {
            byte[] bArr = new byte[1];
            for (int i13 = 0; i13 < 256; i13++) {
                bArr[0] = (byte) i13;
                String d10 = h1.d(bArr, this.f29365g);
                if (d10.length() > 0) {
                    c10 = d10.charAt(0);
                } else {
                    c10 = '?';
                }
                String b11 = u.b(c10);
                if (b11 == null) {
                    b11 = ".notdef";
                }
                this.f29362d[i13] = b11;
                this.f29363e[i13] = c10;
                this.f29361c[i13] = y(c10, b11);
                this.f29364f[i13] = x(c10, b11);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public String i() {
        SecureRandom B = B();
        String str = "";
        for (int i10 = 0; i10 < 6; i10++) {
            str = str + ((char) ((B.nextDouble() * 26.0d) + 65.0d));
        }
        return str + "+";
    }

    public int l(String str) {
        int i10;
        int i11 = 0;
        for (char c10 : str.toCharArray()) {
            int[] o10 = o(c10);
            if (o10 != null && (i10 = o10[3]) > i11) {
                i11 = i10;
            }
        }
        return i11;
    }

    public float m(String str, float f10) {
        return l(str) * 0.001f * f10;
    }

    public int[] o(int i10) {
        byte[] b10 = b(i10);
        if (b10.length == 0) {
            return null;
        }
        return this.f29364f[b10[0] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED];
    }

    public int p(String str) {
        int i10;
        int i11 = 0;
        for (char c10 : str.toCharArray()) {
            int[] o10 = o(c10);
            if (o10 != null && (i10 = o10[1]) < i11) {
                i11 = i10;
            }
        }
        return i11;
    }

    public float q(String str, float f10) {
        return p(str) * 0.001f * f10;
    }

    public String r() {
        return this.f29365g;
    }

    public abstract String[][] s();

    public abstract float t(int i10, float f10);

    public int u() {
        return this.f29360b;
    }

    public abstract String[][] v();

    public abstract String w();

    protected abstract int[] x(int i10, String str);

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract int y(int i10, String str);

    /* compiled from: BaseFont.java */
    /* loaded from: classes4.dex */
    static class a extends h3 {
        public a(byte[] bArr, int[] iArr, int i10) {
            try {
                this.f29624a = bArr;
                D(a2.T6, new d2(bArr.length));
                int i11 = 0;
                while (i11 < iArr.length) {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("Length");
                    int i12 = i11 + 1;
                    sb2.append(i12);
                    D(new a2(sb2.toString()), new d2(iArr[i11]));
                    i11 = i12;
                }
                I(i10);
            } catch (Exception e10) {
                throw new DocumentException(e10);
            }
        }

        public a(byte[] bArr, String str, int i10) {
            try {
                this.f29624a = bArr;
                D(a2.T6, new d2(bArr.length));
                if (str != null) {
                    D(a2.Xa, new a2(str));
                }
                I(i10);
            } catch (Exception e10) {
                throw new DocumentException(e10);
            }
        }
    }

    public int D(int i10) {
        return i10;
    }
}
