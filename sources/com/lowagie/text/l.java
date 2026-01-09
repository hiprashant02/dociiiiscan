package com.lowagie.text;

import java.util.Locale;
/* compiled from: Font.java */
/* loaded from: classes4.dex */
public class l implements Comparable {

    /* renamed from: a  reason: collision with root package name */
    private int f28944a;

    /* renamed from: b  reason: collision with root package name */
    private float f28945b;

    /* renamed from: c  reason: collision with root package name */
    private int f28946c;

    /* renamed from: d  reason: collision with root package name */
    private sj.a f28947d;

    /* renamed from: e  reason: collision with root package name */
    private com.lowagie.text.pdf.c f28948e;

    public l(l lVar) {
        this.f28944a = -1;
        this.f28945b = -1.0f;
        this.f28946c = -1;
        this.f28947d = null;
        this.f28948e = null;
        this.f28944a = lVar.f28944a;
        this.f28945b = lVar.f28945b;
        this.f28946c = lVar.f28946c;
        this.f28947d = lVar.f28947d;
        this.f28948e = lVar.f28948e;
    }

    public static int j(String str) {
        String lowerCase = str.toLowerCase(Locale.ROOT);
        boolean contains = lowerCase.contains("bold");
        if (lowerCase.contains("italic") || lowerCase.contains("oblique")) {
            return (contains ? 1 : 0) | 2;
        }
        return contains ? 1 : 0;
    }

    public l a(l lVar) {
        int i10;
        if (lVar == null) {
            return this;
        }
        float f10 = lVar.f28945b;
        if (f10 == -1.0f) {
            f10 = this.f28945b;
        }
        int i11 = this.f28946c;
        int l10 = lVar.l();
        if (i11 == -1 && l10 == -1) {
            i10 = -1;
        } else {
            if (i11 == -1) {
                i11 = 0;
            }
            if (l10 == -1) {
                l10 = 0;
            }
            i10 = l10 | i11;
        }
        sj.a aVar = lVar.f28947d;
        if (aVar == null) {
            aVar = this.f28947d;
        }
        com.lowagie.text.pdf.c cVar = lVar.f28948e;
        if (cVar != null) {
            return new l(cVar, f10, i10, aVar);
        }
        if (lVar.h() != -1) {
            return new l(lVar.f28944a, f10, i10, aVar);
        }
        com.lowagie.text.pdf.c cVar2 = this.f28948e;
        if (cVar2 != null) {
            if (i10 == i11) {
                return new l(cVar2, f10, i10, aVar);
            }
            return m.a(i(), f10, i10, aVar);
        }
        return new l(this.f28944a, f10, i10, aVar);
    }

    public com.lowagie.text.pdf.c b() {
        return this.f28948e;
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0032, code lost:
        if (r9 != false) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0037, code lost:
        if (r9 != false) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0039, code lost:
        r9 = r0;
        r6 = r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x003c, code lost:
        r9 = r0;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.lowagie.text.pdf.c c(boolean r9) {
        /*
            r8 = this;
            com.lowagie.text.pdf.c r0 = r8.f28948e
            if (r0 == 0) goto L5
            return r0
        L5:
            int r0 = r8.f28946c
            r1 = -1
            r2 = 0
            if (r0 != r1) goto Lc
            r0 = r2
        Lc:
            int r1 = r8.f28944a
            r3 = 1
            r4 = 2
            r5 = 3
            java.lang.String r6 = "Cp1252"
            if (r1 == 0) goto L52
            if (r1 == r4) goto L3e
            if (r1 == r5) goto L35
            r7 = 4
            if (r1 == r7) goto L30
            r9 = r0 & 3
            if (r9 == r3) goto L2d
            if (r9 == r4) goto L2a
            if (r9 == r5) goto L27
            java.lang.String r9 = "Helvetica"
            goto L65
        L27:
            java.lang.String r9 = "Helvetica-BoldOblique"
            goto L65
        L2a:
            java.lang.String r9 = "Helvetica-Oblique"
            goto L65
        L2d:
            java.lang.String r9 = "Helvetica-Bold"
            goto L65
        L30:
            java.lang.String r0 = "ZapfDingbats"
            if (r9 == 0) goto L3c
            goto L39
        L35:
            java.lang.String r0 = "Symbol"
            if (r9 == 0) goto L3c
        L39:
            r9 = r0
            r6 = r9
            goto L65
        L3c:
            r9 = r0
            goto L65
        L3e:
            r9 = r0 & 3
            if (r9 == r3) goto L4f
            if (r9 == r4) goto L4c
            if (r9 == r5) goto L49
            java.lang.String r9 = "Times-Roman"
            goto L65
        L49:
            java.lang.String r9 = "Times-BoldItalic"
            goto L65
        L4c:
            java.lang.String r9 = "Times-Italic"
            goto L65
        L4f:
            java.lang.String r9 = "Times-Bold"
            goto L65
        L52:
            r9 = r0 & 3
            if (r9 == r3) goto L63
            if (r9 == r4) goto L60
            if (r9 == r5) goto L5d
            java.lang.String r9 = "Courier"
            goto L65
        L5d:
            java.lang.String r9 = "Courier-BoldOblique"
            goto L65
        L60:
            java.lang.String r9 = "Courier-Oblique"
            goto L65
        L63:
            java.lang.String r9 = "Courier-Bold"
        L65:
            com.lowagie.text.pdf.c r9 = com.lowagie.text.pdf.c.e(r9, r6, r2)     // Catch: java.lang.Exception -> L6a
            return r9
        L6a:
            r9 = move-exception
            com.lowagie.text.ExceptionConverter r0 = new com.lowagie.text.ExceptionConverter
            r0.<init>(r9)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lowagie.text.l.c(boolean):com.lowagie.text.pdf.c");
    }

    @Override // java.lang.Comparable
    public int compareTo(Object obj) {
        if (obj == null) {
            return -1;
        }
        try {
            l lVar = (l) obj;
            com.lowagie.text.pdf.c cVar = this.f28948e;
            if (cVar != null && !cVar.equals(lVar.b())) {
                return -2;
            }
            if (this.f28944a != lVar.h()) {
                return 1;
            }
            if (this.f28945b != lVar.k()) {
                return 2;
            }
            if (this.f28946c != lVar.l()) {
                return 3;
            }
            sj.a aVar = this.f28947d;
            if (aVar == null) {
                if (lVar.f28947d == null) {
                    return 0;
                }
                return 4;
            } else if (lVar.f28947d != null && aVar.equals(lVar.g())) {
                return 0;
            } else {
                return 4;
            }
        } catch (ClassCastException unused) {
            return -3;
        }
    }

    public float d(float f10) {
        return f10 * e();
    }

    public float e() {
        float f10 = this.f28945b;
        if (f10 == -1.0f) {
            return 12.0f;
        }
        return f10;
    }

    public int f() {
        int i10 = this.f28946c;
        if (i10 == -1) {
            i10 = 0;
        }
        if (this.f28948e != null) {
            return i10;
        }
        int i11 = this.f28944a;
        if (i11 != 3 && i11 != 4) {
            return i10 & (-4);
        }
        return i10;
    }

    public sj.a g() {
        return this.f28947d;
    }

    public int h() {
        return this.f28944a;
    }

    public String i() {
        String[][] s10;
        int h10 = h();
        if (h10 != 0) {
            if (h10 != 1) {
                if (h10 != 2) {
                    if (h10 != 3) {
                        if (h10 != 4) {
                            com.lowagie.text.pdf.c cVar = this.f28948e;
                            String str = "unknown";
                            if (cVar != null) {
                                for (String[] strArr : cVar.s()) {
                                    if ("0".equals(strArr[2])) {
                                        return strArr[3];
                                    }
                                    if ("1033".equals(strArr[2])) {
                                        str = strArr[3];
                                    }
                                    if ("".equals(strArr[2])) {
                                        str = strArr[3];
                                    }
                                }
                            }
                            return str;
                        }
                        return "ZapfDingbats";
                    }
                    return "Symbol";
                }
                return "Times-Roman";
            }
            return "Helvetica";
        }
        return "Courier";
    }

    public float k() {
        return this.f28945b;
    }

    public int l() {
        return this.f28946c;
    }

    public boolean m() {
        if (this.f28944a == -1 && this.f28945b == -1.0f && this.f28946c == -1 && this.f28947d == null && this.f28948e == null) {
            return true;
        }
        return false;
    }

    public boolean n() {
        int i10 = this.f28946c;
        if (i10 == -1 || (i10 & 8) != 8) {
            return false;
        }
        return true;
    }

    public boolean o() {
        int i10 = this.f28946c;
        if (i10 == -1 || (i10 & 4) != 4) {
            return false;
        }
        return true;
    }

    public void p(float f10) {
        this.f28945b = f10;
    }

    public void q(int i10) {
        this.f28946c = i10;
    }

    public l(int i10, float f10, int i11, sj.a aVar) {
        this.f28948e = null;
        this.f28944a = i10;
        this.f28945b = f10;
        this.f28946c = i11;
        this.f28947d = aVar;
    }

    public l(com.lowagie.text.pdf.c cVar, float f10, int i10, sj.a aVar) {
        this.f28944a = -1;
        this.f28948e = cVar;
        this.f28945b = f10;
        this.f28946c = i10;
        this.f28947d = aVar;
    }

    public l(com.lowagie.text.pdf.c cVar) {
        this(cVar, -1.0f, -1, (sj.a) null);
    }

    public l(int i10, float f10, int i11) {
        this(i10, f10, i11, (sj.a) null);
    }

    public l(int i10, float f10) {
        this(i10, f10, -1, (sj.a) null);
    }

    public l() {
        this(-1, -1.0f, -1, (sj.a) null);
    }
}
