package com.lowagie.text.pdf;

import com.facebook.spectrum.image.ImageSize;
import com.lowagie.text.DocumentException;
import com.microsoft.identity.common.java.cache.CacheKeyValueDelegate;
import java.io.InputStream;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Hashtable;
import java.util.Properties;
import java.util.StringTokenizer;
import java.util.concurrent.ConcurrentHashMap;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: CJKFont.java */
/* loaded from: classes4.dex */
public class h extends c {
    static Properties G = new Properties();
    static Properties H = new Properties();
    static ConcurrentHashMap<String, HashMap<Object, Object>> I = new ConcurrentHashMap<>(500, 0.85f, 64);
    private static boolean J = false;
    private static Object K = new Object();
    private boolean A;
    private char[] B;
    private x C;
    private x D;
    private HashMap<Object, Object> E;
    private boolean F;

    /* renamed from: w  reason: collision with root package name */
    Hashtable<String, char[]> f29599w = new Hashtable<>();

    /* renamed from: x  reason: collision with root package name */
    private String f29600x;

    /* renamed from: y  reason: collision with root package name */
    private String f29601y;

    /* renamed from: z  reason: collision with root package name */
    private String f29602z;

    /* JADX INFO: Access modifiers changed from: package-private */
    public h(String str, String str2, boolean z10) {
        this.f29601y = "";
        this.A = false;
        this.F = false;
        X();
        this.f29360b = 2;
        String n10 = c.n(str);
        if (W(n10, str2)) {
            if (n10.length() < str.length()) {
                this.f29601y = str.substring(n10.length());
                str = n10;
            }
            this.f29600x = str;
            this.f29365g = "UnicodeBigUnmarked";
            this.F = str2.endsWith("V");
            this.f29602z = str2;
            if (str2.startsWith("Identity-")) {
                this.A = true;
                String property = G.getProperty(str);
                String substring = property.substring(0, property.indexOf(95));
                char[] cArr = this.f29599w.get(substring);
                if (cArr == null) {
                    cArr = Y(substring);
                    if (cArr != null) {
                        cArr[32767] = '\n';
                        this.f29599w.put(substring, cArr);
                    } else {
                        throw new DocumentException(p003if.a.c("the.cmap.1.does.not.exist.as.a.resource", substring));
                    }
                }
                this.B = cArr;
            } else {
                char[] cArr2 = this.f29599w.get(str2);
                if (cArr2 == null) {
                    String property2 = H.getProperty(str2);
                    if (property2 != null) {
                        StringTokenizer stringTokenizer = new StringTokenizer(property2);
                        String nextToken = stringTokenizer.nextToken();
                        char[] cArr3 = this.f29599w.get(nextToken);
                        if (cArr3 == null) {
                            cArr3 = Y(nextToken);
                            this.f29599w.put(nextToken, cArr3);
                        }
                        cArr2 = cArr3;
                        if (stringTokenizer.hasMoreTokens()) {
                            char[] Y = Y(stringTokenizer.nextToken());
                            for (int i10 = 0; i10 < 65536; i10++) {
                                if (Y[i10] == 0) {
                                    Y[i10] = cArr2[i10];
                                }
                            }
                            this.f29599w.put(str2, Y);
                            cArr2 = Y;
                        }
                    } else {
                        throw new DocumentException(p003if.a.c("the.resource.cjkencodings.properties.does.not.contain.the.encoding.1", str2));
                    }
                }
                this.B = cArr2;
            }
            HashMap<Object, Object> hashMap = I.get(str);
            this.E = hashMap;
            if (hashMap == null) {
                HashMap<Object, Object> Z = Z(str);
                this.E = Z;
                I.putIfAbsent(str, Z);
                this.E = I.get(str);
            }
            this.D = (x) this.E.get("W");
            this.C = (x) this.E.get("W2");
            return;
        }
        throw new DocumentException(p003if.a.d("font.1.with.2.encoding.is.not.a.cjk.font", str, str2));
    }

    static String N(int[] iArr, x xVar) {
        if (iArr.length == 0) {
            return null;
        }
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        while (true) {
            if (i10 >= iArr.length) {
                break;
            }
            i11 = iArr[i10];
            i12 = xVar.c(i11);
            if (i12 != 0) {
                i10++;
                break;
            }
            i10++;
        }
        if (i12 == 0) {
            return null;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append('[');
        sb2.append(i11);
        boolean z10 = false;
        while (i10 < iArr.length) {
            int i13 = iArr[i10];
            int c10 = xVar.c(i13);
            if (c10 != 0) {
                if (z10) {
                    if (!z10) {
                        if (z10 && (i13 != i11 + 1 || c10 != i12)) {
                            sb2.append(' ');
                            sb2.append(i11);
                            sb2.append(' ');
                            sb2.append(i12);
                            sb2.append(' ');
                            sb2.append(i13);
                            z10 = false;
                        }
                        i11 = i13;
                        i12 = c10;
                    } else {
                        int i14 = i11 + 1;
                        if (i13 == i14 && c10 == i12) {
                            sb2.append(']');
                            sb2.append(i11);
                            z10 = true;
                            i11 = i13;
                            i12 = c10;
                        } else if (i13 == i14) {
                            sb2.append(' ');
                            sb2.append(i12);
                            i11 = i13;
                            i12 = c10;
                        } else {
                            sb2.append(' ');
                            sb2.append(i12);
                            sb2.append(']');
                            sb2.append(i13);
                            z10 = false;
                            i11 = i13;
                            i12 = c10;
                        }
                    }
                } else {
                    int i15 = i11 + 1;
                    if (i13 != i15 || c10 != i12) {
                        if (i13 == i15) {
                            sb2.append('[');
                            sb2.append(i12);
                            z10 = true;
                        } else {
                            sb2.append('[');
                            sb2.append(i12);
                            sb2.append(']');
                            sb2.append(i13);
                        }
                        i11 = i13;
                        i12 = c10;
                    }
                    z10 = true;
                    i11 = i13;
                    i12 = c10;
                }
            }
            i10++;
        }
        if (z10) {
            if (!z10) {
                if (z10) {
                    sb2.append(' ');
                    sb2.append(i11);
                    sb2.append(' ');
                    sb2.append(i12);
                    sb2.append(']');
                }
            } else {
                sb2.append(' ');
                sb2.append(i12);
                sb2.append("]]");
            }
        } else {
            sb2.append('[');
            sb2.append(i12);
            sb2.append("]]");
        }
        return sb2.toString();
    }

    static String O(int[] iArr, x xVar, x xVar2) {
        int i10;
        if (iArr.length == 0) {
            return null;
        }
        int i11 = 0;
        int i12 = 0;
        int i13 = 0;
        int i14 = 0;
        while (true) {
            if (i11 >= iArr.length) {
                break;
            }
            i14 = iArr[i11];
            i12 = xVar.c(i14);
            if (i12 != 0) {
                i11++;
                break;
            }
            i13 = xVar2.c(i14);
            i11++;
        }
        if (i12 == 0) {
            return null;
        }
        if (i13 == 0) {
            i13 = 1000;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append('[');
        sb2.append(i14);
        boolean z10 = false;
        while (i11 < iArr.length) {
            int i15 = iArr[i11];
            int c10 = xVar.c(i15);
            if (c10 != 0) {
                int c11 = xVar2.c(i14);
                if (c11 == 0) {
                    i10 = 1000;
                } else {
                    i10 = c11;
                }
                if (z10) {
                    if (z10 && (i15 != i14 + 1 || c10 != i12 || i10 != i13)) {
                        sb2.append(' ');
                        sb2.append(i14);
                        sb2.append(' ');
                        sb2.append(-i12);
                        sb2.append(' ');
                        sb2.append(i13 / 2);
                        sb2.append(' ');
                        sb2.append(880);
                        sb2.append(' ');
                        sb2.append(i15);
                        z10 = false;
                    }
                } else if (i15 == i14 + 1 && c10 == i12 && i10 == i13) {
                    z10 = true;
                } else {
                    sb2.append(' ');
                    sb2.append(i14);
                    sb2.append(' ');
                    sb2.append(-i12);
                    sb2.append(' ');
                    sb2.append(i13 / 2);
                    sb2.append(' ');
                    sb2.append(880);
                    sb2.append(' ');
                    sb2.append(i15);
                }
                i13 = i10;
                i14 = i15;
                i12 = c10;
            }
            i11++;
        }
        sb2.append(' ');
        sb2.append(i14);
        sb2.append(' ');
        sb2.append(-i12);
        sb2.append(' ');
        sb2.append(i13 / 2);
        sb2.append(' ');
        sb2.append(880);
        sb2.append(" ]");
        return sb2.toString();
    }

    static x P(String str) {
        x xVar = new x();
        StringTokenizer stringTokenizer = new StringTokenizer(str);
        while (stringTokenizer.hasMoreTokens()) {
            xVar.g(Integer.parseInt(stringTokenizer.nextToken()), Integer.parseInt(stringTokenizer.nextToken()));
        }
        return xVar;
    }

    private float Q(int i10) {
        StringTokenizer stringTokenizer = new StringTokenizer((String) this.E.get("FontBBox"), " []\r\n\t\f");
        String nextToken = stringTokenizer.nextToken();
        for (int i11 = 0; i11 < i10; i11++) {
            nextToken = stringTokenizer.nextToken();
        }
        return Integer.parseInt(nextToken);
    }

    private d1 R(u1 u1Var, x xVar) {
        d1 d1Var = new d1(a2.f29050e5);
        d1Var.D(a2.Xa, a2.O0);
        a2 a2Var = a2.V;
        d1Var.D(a2Var, new a2(this.f29600x + this.f29601y));
        d1Var.D(a2.f29076g5, u1Var);
        int[] k10 = xVar.k();
        String N = N(k10, this.D);
        if (N != null) {
            d1Var.D(a2.Dc, new y1(N));
        }
        if (this.F) {
            String O = O(k10, this.C, this.D);
            if (O != null) {
                d1Var.D(a2.Ec, new y1(O));
            }
        } else {
            d1Var.D(a2.f29049e4, new d2(1000));
        }
        d1 d1Var2 = new d1();
        d1Var2.D(a2.F9, new i3((String) this.E.get("Registry"), null));
        d1Var2.D(a2.f29212r8, new i3((String) this.E.get("Ordering"), null));
        d1Var2.D(a2.Ya, new y1((String) this.E.get("Supplement")));
        d1Var.D(a2.R0, d1Var2);
        return d1Var;
    }

    private float T(String str) {
        return Integer.parseInt((String) this.E.get(str));
    }

    private d1 U(u1 u1Var) {
        d1 d1Var = new d1(a2.f29050e5);
        d1Var.D(a2.Xa, a2.Ub);
        String str = this.f29600x;
        if (this.f29601y.length() > 0) {
            str = str + CacheKeyValueDelegate.CACHE_VALUE_SEPARATOR + this.f29601y.substring(1);
        }
        d1Var.D(a2.V, new a2(str + CacheKeyValueDelegate.CACHE_VALUE_SEPARATOR + this.f29602z));
        d1Var.D(a2.f29184p4, new a2(this.f29602z));
        d1Var.D(a2.C3, new p0(u1Var));
        return d1Var;
    }

    private d1 V() {
        d1 d1Var = new d1(a2.f29076g5);
        d1Var.D(a2.K, new y1((String) this.E.get("Ascent")));
        d1Var.D(a2.A0, new y1((String) this.E.get("CapHeight")));
        d1Var.D(a2.D3, new y1((String) this.E.get("Descent")));
        d1Var.D(a2.Z4, new y1((String) this.E.get("Flags")));
        d1Var.D(a2.f29063f5, new y1((String) this.E.get("FontBBox")));
        a2 a2Var = a2.f29137l5;
        d1Var.D(a2Var, new a2(this.f29600x + this.f29601y));
        d1Var.D(a2.f29294y6, new y1((String) this.E.get("ItalicAngle")));
        d1Var.D(a2.Ma, new y1((String) this.E.get("StemV")));
        d1 d1Var2 = new d1();
        d1Var2.D(a2.F8, new i3((String) this.E.get("Panose"), null));
        d1Var.D(a2.Ta, d1Var2);
        return d1Var;
    }

    public static boolean W(String str, String str2) {
        X();
        String property = G.getProperty(str);
        if (property != null) {
            if (!str2.equals("Identity-H") && !str2.equals("Identity-V")) {
                if (property.contains("_" + str2 + "_")) {
                }
            }
            return true;
        }
        return false;
    }

    private static void X() {
        if (J) {
            return;
        }
        synchronized (K) {
            if (J) {
                return;
            }
            try {
                InputStream z10 = c.z("com/lowagie/text/pdf/fonts/cjkfonts.properties");
                G.load(z10);
                z10.close();
                InputStream z11 = c.z("com/lowagie/text/pdf/fonts/cjkencodings.properties");
                H.load(z11);
                z11.close();
            } catch (Exception unused) {
                G = new Properties();
                H = new Properties();
            }
            J = true;
        }
    }

    static char[] Y(String str) {
        try {
            InputStream z10 = c.z("com/lowagie/text/pdf/fonts/" + (str + ".cmap"));
            char[] cArr = new char[ImageSize.MAX_IMAGE_SIDE_DIMENSION];
            for (int i10 = 0; i10 < 65536; i10++) {
                cArr[i10] = (char) ((z10.read() << 8) + z10.read());
            }
            z10.close();
            return cArr;
        } catch (Exception unused) {
            return null;
        }
    }

    static HashMap<Object, Object> Z(String str) {
        try {
            InputStream z10 = c.z("com/lowagie/text/pdf/fonts/" + (str + ".properties"));
            Properties properties = new Properties();
            properties.load(z10);
            z10.close();
            x P = P(properties.getProperty("W"));
            properties.remove("W");
            x P2 = P(properties.getProperty("W2"));
            properties.remove("W2");
            HashMap<Object, Object> hashMap = new HashMap<>();
            Enumeration keys = properties.keys();
            while (keys.hasMoreElements()) {
                Object nextElement = keys.nextElement();
                hashMap.put(nextElement, properties.getProperty((String) nextElement));
            }
            hashMap.put("W", P);
            hashMap.put("W2", P2);
            return hashMap;
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // com.lowagie.text.pdf.c
    public int D(int i10) {
        if (this.A) {
            return this.B[i10];
        }
        return i10;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: InitCodeVariables
        jadx.core.utils.exceptions.JadxRuntimeException: Several immutable types in one variable: [int, char], vars: [r2v0 ??, r2v1 ??, r2v6 ??]
        	at jadx.core.dex.visitors.InitCodeVariables.setCodeVarType(InitCodeVariables.java:107)
        	at jadx.core.dex.visitors.InitCodeVariables.setCodeVar(InitCodeVariables.java:83)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVar(InitCodeVariables.java:74)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVar(InitCodeVariables.java:57)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVars(InitCodeVariables.java:45)
        	at jadx.core.dex.visitors.InitCodeVariables.visit(InitCodeVariables.java:29)
        */
    @Override // com.lowagie.text.pdf.c
    public int E(
    /*  JADX ERROR: JadxRuntimeException in pass: InitCodeVariables
        jadx.core.utils.exceptions.JadxRuntimeException: Several immutable types in one variable: [int, char], vars: [r2v0 ??, r2v1 ??, r2v6 ??]
        	at jadx.core.dex.visitors.InitCodeVariables.setCodeVarType(InitCodeVariables.java:107)
        	at jadx.core.dex.visitors.InitCodeVariables.setCodeVar(InitCodeVariables.java:83)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVar(InitCodeVariables.java:74)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVar(InitCodeVariables.java:57)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVars(InitCodeVariables.java:45)
        */
    /*  JADX ERROR: Method generation error
        jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r2v0 ??
        	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:227)
        	at jadx.core.codegen.MethodGen.addMethodArguments(MethodGen.java:222)
        	at jadx.core.codegen.MethodGen.addDefinition(MethodGen.java:167)
        	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:372)
        	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:306)
        	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$2(ClassGen.java:272)
        	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:183)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
        	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
        	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:258)
        */

    @Override // com.lowagie.text.pdf.c
    public int F(String str) {
        int c10;
        int i10 = 0;
        for (int i11 = 0; i11 < str.length(); i11++) {
            char charAt = str.charAt(i11);
            if (!this.A) {
                charAt = this.B[charAt];
            }
            if (this.F) {
                c10 = this.C.c(charAt);
            } else {
                c10 = this.D.c(charAt);
            }
            if (c10 > 0) {
                i10 += c10;
            } else {
                i10 += 1000;
            }
        }
        return i10;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.lowagie.text.pdf.c
    public void M(q3 q3Var, u1 u1Var, Object[] objArr) {
        u1 u1Var2;
        x xVar = (x) objArr[0];
        d1 V = V();
        if (V != null) {
            u1Var2 = q3Var.B(V).a();
        } else {
            u1Var2 = null;
        }
        d1 R = R(u1Var2, xVar);
        if (R != null) {
            u1Var2 = q3Var.B(R).a();
        }
        q3Var.E(U(u1Var2), u1Var);
    }

    public int S(int i10) {
        if (this.A) {
            return i10;
        }
        return this.B[i10];
    }

    @Override // com.lowagie.text.pdf.c
    public boolean a(int i10) {
        char[] cArr = this.B;
        if (i10 >= cArr.length || cArr[i10] == 0) {
            return false;
        }
        return true;
    }

    @Override // com.lowagie.text.pdf.c
    public int[] o(int i10) {
        return null;
    }

    @Override // com.lowagie.text.pdf.c
    public String[][] s() {
        return v();
    }

    @Override // com.lowagie.text.pdf.c
    public float t(int i10, float f10) {
        float Q;
        switch (i10) {
            case 1:
            case 9:
                return (T("Ascent") * f10) / 1000.0f;
            case 2:
                return (T("CapHeight") * f10) / 1000.0f;
            case 3:
            case 10:
                return (T("Descent") * f10) / 1000.0f;
            case 4:
                return T("ItalicAngle");
            case 5:
                Q = Q(0);
                break;
            case 6:
                Q = Q(1);
                break;
            case 7:
                Q = Q(2);
                break;
            case 8:
                Q = Q(3);
                break;
            case 11:
            default:
                return 0.0f;
            case 12:
                Q = Q(2) - Q(0);
                break;
        }
        return (f10 * Q) / 1000.0f;
    }

    @Override // com.lowagie.text.pdf.c
    public String[][] v() {
        return new String[][]{new String[]{"", "", "", this.f29600x}};
    }

    @Override // com.lowagie.text.pdf.c
    public String w() {
        return this.f29600x;
    }

    @Override // com.lowagie.text.pdf.c
    protected int[] x(int i10, String str) {
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.lowagie.text.pdf.c
    public int y(int i10, String str) {
        return 0;
    }
}
