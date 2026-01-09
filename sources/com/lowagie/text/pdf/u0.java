package com.lowagie.text.pdf;

import com.microsoft.identity.common.java.authscheme.TokenAuthenticationScheme;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
/* compiled from: PdfChunk.java */
/* loaded from: classes4.dex */
public class u0 {

    /* renamed from: m */
    private static final char[] f29974m = {' '};

    /* renamed from: n */
    private static final u0[] f29975n = new u0[1];

    /* renamed from: o */
    private static final Map<String, Object> f29976o;

    /* renamed from: p */
    private static final Map<String, Object> f29977p;

    /* renamed from: a */
    protected String f29978a;

    /* renamed from: b */
    protected String f29979b;

    /* renamed from: c */
    protected l1 f29980c;

    /* renamed from: d */
    protected c f29981d;

    /* renamed from: e */
    protected com.lowagie.text.k0 f29982e;

    /* renamed from: f */
    protected Map<String, Object> f29983f;

    /* renamed from: g */
    protected Map<String, Object> f29984g;

    /* renamed from: h */
    protected boolean f29985h;

    /* renamed from: i */
    protected com.lowagie.text.o f29986i;

    /* renamed from: j */
    protected float f29987j;

    /* renamed from: k */
    protected float f29988k;

    /* renamed from: l */
    protected boolean f29989l;

    static {
        HashMap hashMap = new HashMap();
        f29976o = hashMap;
        HashMap hashMap2 = new HashMap();
        f29977p = hashMap2;
        hashMap.put("ACTION", null);
        hashMap.put("UNDERLINE", null);
        hashMap.put("REMOTEGOTO", null);
        hashMap.put("LOCALGOTO", null);
        hashMap.put("LOCALDESTINATION", null);
        hashMap.put("GENERICTAG", null);
        hashMap.put("NEWPAGE", null);
        hashMap.put("IMAGE", null);
        hashMap.put("BACKGROUND", null);
        hashMap.put("PDFANNOTATION", null);
        hashMap.put("SKEW", null);
        hashMap.put("HSCALE", null);
        hashMap.put("SEPARATOR", null);
        hashMap.put("TAB", null);
        hashMap.put("CHAR_SPACING", null);
        hashMap2.put("SUBSUPSCRIPT", null);
        hashMap2.put("SPLITCHARACTER", null);
        hashMap2.put("HYPHENATION", null);
        hashMap2.put("TEXTRENDERMODE", null);
    }

    public u0(String str, u0 u0Var) {
        this.f29978a = "";
        this.f29979b = "Cp1252";
        this.f29983f = new HashMap();
        this.f29984g = new HashMap();
        this.f29989l = false;
        f29975n[0] = this;
        this.f29978a = str;
        this.f29980c = u0Var.f29980c;
        Map<String, Object> map = u0Var.f29983f;
        this.f29983f = map;
        this.f29984g = u0Var.f29984g;
        this.f29981d = u0Var.f29981d;
        Object[] objArr = (Object[]) map.get("IMAGE");
        if (objArr == null) {
            this.f29986i = null;
        } else {
            this.f29986i = (com.lowagie.text.o) objArr[0];
            this.f29987j = ((Float) objArr[1]).floatValue();
            this.f29988k = ((Float) objArr[2]).floatValue();
            this.f29989l = ((Boolean) objArr[3]).booleanValue();
        }
        this.f29979b = this.f29980c.b().r();
        com.lowagie.text.k0 k0Var = (com.lowagie.text.k0) this.f29984g.get("SPLITCHARACTER");
        this.f29982e = k0Var;
        if (k0Var == null) {
            this.f29982e = m.f29758a;
        }
    }

    public static boolean A(int i10) {
        if ((i10 >= 8203 && i10 <= 8207) || (i10 >= 8234 && i10 <= 8238)) {
            return true;
        }
        return false;
    }

    public static /* synthetic */ boolean x(int i10) {
        if ((i10 >= 32 && i10 <= 255) || i10 == 9) {
            return true;
        }
        return false;
    }

    public void B(String str) {
        this.f29978a = str;
    }

    /* JADX WARN: Code restructure failed: missing block: B:160:0x0133, code lost:
        r21.f29985h = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:161:0x0136, code lost:
        if (r6 != '\r') goto L97;
     */
    /* JADX WARN: Code restructure failed: missing block: B:162:0x0138, code lost:
        r1 = r9 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:163:0x013a, code lost:
        if (r1 >= r5) goto L97;
     */
    /* JADX WARN: Code restructure failed: missing block: B:165:0x013e, code lost:
        if (r12[r1] != '\n') goto L97;
     */
    /* JADX WARN: Code restructure failed: missing block: B:166:0x0140, code lost:
        r14 = 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:167:0x0142, code lost:
        r14 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:168:0x0143, code lost:
        r1 = r21.f29978a.substring(r14 + r9);
        r2 = r21.f29978a.substring(0, r9);
        r21.f29978a = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:169:0x0158, code lost:
        if (r2.length() >= 1) goto L95;
     */
    /* JADX WARN: Code restructure failed: missing block: B:170:0x015a, code lost:
        r21.f29978a = com.microsoft.identity.common.java.authscheme.TokenAuthenticationScheme.SCHEME_DELIMITER;
     */
    /* JADX WARN: Code restructure failed: missing block: B:172:0x0163, code lost:
        return new com.lowagie.text.pdf.u0(r1, r21);
     */
    /* JADX WARN: Type inference failed for: r10v0 */
    /* JADX WARN: Type inference failed for: r10v4, types: [boolean] */
    /* JADX WARN: Type inference failed for: r10v6 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.lowagie.text.pdf.u0 C(float r22) {
        /*
            Method dump skipped, instructions count: 523
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lowagie.text.pdf.u0.C(float):com.lowagie.text.pdf.u0");
    }

    String D(String str) {
        c b10 = this.f29980c.b();
        if (b10.u() != 2 || b10.D(32) == 32) {
            while (true) {
                if (!str.endsWith(TokenAuthenticationScheme.SCHEME_DELIMITER) && !str.endsWith("\t")) {
                    break;
                }
                str = str.substring(0, str.length() - 1);
            }
        } else {
            while (str.endsWith("\u0001")) {
                str = str.substring(0, str.length() - 1);
            }
        }
        return str;
    }

    public float E() {
        c b10 = this.f29980c.b();
        if (b10.u() == 2 && b10.D(32) != 32) {
            if (this.f29978a.length() > 1 && this.f29978a.startsWith("\u0001")) {
                this.f29978a = this.f29978a.substring(1);
                return this.f29980c.g(1);
            }
            return 0.0f;
        } else if (this.f29978a.length() > 1 && this.f29978a.startsWith(TokenAuthenticationScheme.SCHEME_DELIMITER)) {
            this.f29978a = this.f29978a.substring(1);
            return this.f29980c.g(32);
        } else {
            return 0.0f;
        }
    }

    public float F() {
        c b10 = this.f29980c.b();
        if (b10.u() == 2 && b10.D(32) != 32) {
            if (this.f29978a.length() > 1 && this.f29978a.endsWith("\u0001")) {
                String str = this.f29978a;
                this.f29978a = str.substring(0, str.length() - 1);
                return this.f29980c.g(1);
            }
            return 0.0f;
        } else if (this.f29978a.length() > 1 && this.f29978a.endsWith(TokenAuthenticationScheme.SCHEME_DELIMITER)) {
            String str2 = this.f29978a;
            this.f29978a = str2.substring(0, str2.length() - 1);
            return this.f29980c.g(32);
        } else {
            return 0.0f;
        }
    }

    public u0 G(float f10) {
        float f11;
        com.lowagie.text.o oVar = this.f29986i;
        if (oVar != null) {
            if (oVar.w0() <= f10) {
                return null;
            }
            u0 u0Var = new u0("", this);
            this.f29978a = "";
            this.f29983f.remove("IMAGE");
            this.f29986i = null;
            this.f29980c = l1.a();
            return u0Var;
        }
        int i10 = 1;
        if (f10 < this.f29980c.f()) {
            String substring = this.f29978a.substring(1);
            this.f29978a = this.f29978a.substring(0, 1);
            return new u0(substring, this);
        }
        int length = this.f29978a.length();
        float f12 = 0.0f;
        int i11 = 0;
        boolean z10 = false;
        while (i11 < length) {
            z10 = com.lowagie.text.n0.g(this.f29978a, i11);
            if (z10) {
                f11 = f(com.lowagie.text.n0.c(this.f29978a, i11));
            } else {
                f11 = f(this.f29978a.charAt(i11));
            }
            f12 += f11;
            if (f12 > f10) {
                break;
            }
            if (z10) {
                i11++;
            }
            i11++;
        }
        if (i11 == length) {
            return null;
        }
        if (i11 == 0) {
            if (z10) {
                i10 = 2;
            }
        } else {
            i10 = i11;
        }
        String substring2 = this.f29978a.substring(i10);
        this.f29978a = this.f29978a.substring(0, i10);
        return new u0(substring2, this);
    }

    public float H() {
        if (n("CHAR_SPACING")) {
            return this.f29980c.h(this.f29978a) + (this.f29978a.length() * ((Float) e("CHAR_SPACING")).floatValue());
        }
        return this.f29980c.h(this.f29978a);
    }

    public void b(float f10) {
        Object[] objArr = (Object[]) this.f29983f.get("TAB");
        if (objArr != null) {
            this.f29983f.put("TAB", new Object[]{objArr[0], objArr[1], objArr[2], Float.valueOf(f10)});
        }
    }

    public sj.a c() {
        return (sj.a) this.f29984g.get("COLOR");
    }

    public l1 d() {
        return this.f29980c;
    }

    public Object e(String str) {
        if (this.f29983f.containsKey(str)) {
            return this.f29983f.get(str);
        }
        return this.f29984g.get(str);
    }

    public float f(int i10) {
        if (A(i10)) {
            return 0.0f;
        }
        if (n("CHAR_SPACING")) {
            return this.f29980c.g(i10) + ((Float) e("CHAR_SPACING")).floatValue();
        }
        return this.f29980c.g(i10);
    }

    public com.lowagie.text.o g() {
        return this.f29986i;
    }

    public float h() {
        return this.f29987j;
    }

    public float i() {
        return this.f29988k;
    }

    public float j() {
        Float f10 = (Float) e("SUBSUPSCRIPT");
        if (f10 != null) {
            return f10.floatValue();
        }
        return 0.0f;
    }

    public int k(int i10) {
        return this.f29981d.D(i10);
    }

    public float l(float f10, float f11) {
        com.lowagie.text.o oVar = this.f29986i;
        if (oVar != null) {
            return oVar.w0() + f10;
        }
        int i10 = 0;
        int i11 = -1;
        while (true) {
            i11 = this.f29978a.indexOf(32, i11 + 1);
            if (i11 >= 0) {
                i10++;
            } else {
                return H() + (this.f29978a.length() * f10) + (i10 * f11);
            }
        }
    }

    protected int m(String str, int i10) {
        int length = str.length();
        while (i10 < length && Character.isLetter(str.charAt(i10))) {
            i10++;
        }
        return i10;
    }

    public boolean n(String str) {
        if (this.f29983f.containsKey(str)) {
            return true;
        }
        return this.f29984g.containsKey(str);
    }

    public boolean o(int i10, int i11, int i12, char[] cArr, u0[] u0VarArr) {
        return this.f29982e.a(i10, i11, i12, cArr, u0VarArr);
    }

    public boolean p() {
        if (n("SEPARATOR")) {
            return !((Boolean) ((Object[]) e("SEPARATOR"))[1]).booleanValue();
        }
        return false;
    }

    public boolean q() {
        if (this.f29986i != null) {
            return true;
        }
        return false;
    }

    public boolean r() {
        return this.f29985h;
    }

    public boolean s() {
        return n("SEPARATOR");
    }

    public boolean t() {
        if (!this.f29979b.equals("UnicodeBigUnmarked") && !this.f29979b.equals("Identity-H")) {
            return false;
        }
        return true;
    }

    public String toString() {
        return this.f29978a;
    }

    public boolean u() {
        return !this.f29983f.isEmpty();
    }

    public boolean v() {
        return n("TAB");
    }

    public boolean w() {
        if (n("SEPARATOR")) {
            return ((Boolean) ((Object[]) e("SEPARATOR"))[1]).booleanValue();
        }
        return false;
    }

    public int y() {
        return this.f29978a.length();
    }

    public int z() {
        if (!"Identity-H".equals(this.f29979b)) {
            return this.f29978a.length();
        }
        int length = this.f29978a.length();
        int i10 = 0;
        int i11 = 0;
        while (i10 < length) {
            if (com.lowagie.text.n0.e(this.f29978a.charAt(i10))) {
                i10++;
            }
            i11++;
            i10++;
        }
        return i11;
    }

    public u0(com.lowagie.text.f fVar, m0 m0Var) {
        this.f29978a = "";
        this.f29979b = "Cp1252";
        this.f29983f = new HashMap();
        this.f29984g = new HashMap();
        this.f29989l = false;
        f29975n[0] = this;
        this.f29978a = fVar.i();
        com.lowagie.text.l j10 = fVar.j();
        float k10 = j10.k();
        k10 = k10 == -1.0f ? 12.0f : k10;
        this.f29981d = j10.b();
        int l10 = j10.l();
        l10 = l10 == -1 ? 0 : l10;
        if (this.f29981d != null) {
            if ((l10 & 1) != 0) {
                this.f29983f.put("TEXTRENDERMODE", new Object[]{2, Float.valueOf(k10 / 30.0f), null});
            }
            if ((l10 & 2) != 0) {
                this.f29983f.put("SKEW", new float[]{0.0f, 0.21256f});
            }
        } else if (fVar.i().chars().allMatch(new t0())) {
            this.f29981d = j10.c(false);
        } else {
            try {
                this.f29981d = c.e("font-fallback/LiberationSans-Regular.ttf", "Identity-H", true);
            } catch (IOException e10) {
                throw new RuntimeException(e10);
            }
        }
        this.f29980c = new l1(this.f29981d, k10);
        Map<String, Object> f10 = fVar.f();
        if (f10 != null) {
            for (Map.Entry<String, Object> entry : f10.entrySet()) {
                String key = entry.getKey();
                if (f29976o.containsKey(key)) {
                    this.f29983f.put(key, entry.getValue());
                } else if (f29977p.containsKey(key)) {
                    this.f29984g.put(key, entry.getValue());
                }
            }
            if ("".equals(f10.get("GENERICTAG"))) {
                this.f29983f.put("GENERICTAG", fVar.i());
            }
        }
        if (j10.o()) {
            this.f29983f.put("UNDERLINE", com.lowagie.text.n0.a((Object[][]) this.f29983f.get("UNDERLINE"), new Object[]{null, new float[]{0.0f, 0.06666667f, 0.0f, -0.33333334f, 0.0f}}));
        }
        if (j10.n()) {
            this.f29983f.put("UNDERLINE", com.lowagie.text.n0.a((Object[][]) this.f29983f.get("UNDERLINE"), new Object[]{null, new float[]{0.0f, 0.06666667f, 0.0f, 0.33333334f, 0.0f}}));
        }
        if (m0Var != null) {
            this.f29983f.put("ACTION", m0Var);
        }
        this.f29984g.put("COLOR", j10.g());
        this.f29984g.put("ENCODING", this.f29980c.b().r());
        Object[] objArr = (Object[]) this.f29983f.get("IMAGE");
        if (objArr == null) {
            this.f29986i = null;
        } else {
            this.f29983f.remove("HSCALE");
            this.f29986i = (com.lowagie.text.o) objArr[0];
            this.f29987j = ((Float) objArr[1]).floatValue();
            this.f29988k = ((Float) objArr[2]).floatValue();
            this.f29989l = ((Boolean) objArr[3]).booleanValue();
        }
        this.f29980c.d(this.f29986i);
        Float f11 = (Float) this.f29983f.get("HSCALE");
        if (f11 != null) {
            this.f29980c.c(f11.floatValue());
        }
        this.f29979b = this.f29980c.b().r();
        com.lowagie.text.k0 k0Var = (com.lowagie.text.k0) this.f29984g.get("SPLITCHARACTER");
        this.f29982e = k0Var;
        if (k0Var == null) {
            this.f29982e = m.f29758a;
        }
    }
}
