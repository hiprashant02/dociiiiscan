package n9;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Arrays;
/* compiled from: TextBuffer.java */
/* loaded from: classes2.dex */
public final class f {

    /* renamed from: l  reason: collision with root package name */
    static final char[] f49203l = new char[0];

    /* renamed from: a  reason: collision with root package name */
    private final a f49204a;

    /* renamed from: b  reason: collision with root package name */
    private char[] f49205b;

    /* renamed from: c  reason: collision with root package name */
    private int f49206c;

    /* renamed from: d  reason: collision with root package name */
    private int f49207d;

    /* renamed from: e  reason: collision with root package name */
    private ArrayList<char[]> f49208e;

    /* renamed from: f  reason: collision with root package name */
    private boolean f49209f;

    /* renamed from: g  reason: collision with root package name */
    private int f49210g;

    /* renamed from: h  reason: collision with root package name */
    private char[] f49211h;

    /* renamed from: i  reason: collision with root package name */
    private int f49212i;

    /* renamed from: j  reason: collision with root package name */
    private String f49213j;

    /* renamed from: k  reason: collision with root package name */
    private char[] f49214k;

    public f(a aVar) {
        this.f49204a = aVar;
    }

    private char[] b(int i10) {
        a aVar = this.f49204a;
        if (aVar != null) {
            return aVar.d(2, i10);
        }
        return new char[Math.max(i10, 1000)];
    }

    private char[] c(int i10) {
        return new char[i10];
    }

    private void d() {
        this.f49209f = false;
        this.f49208e.clear();
        this.f49210g = 0;
        this.f49212i = 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x002a, code lost:
        if (r3 > 262144) goto L6;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void j(int r3) {
        /*
            r2 = this;
            java.util.ArrayList<char[]> r3 = r2.f49208e
            if (r3 != 0) goto Lb
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            r2.f49208e = r3
        Lb:
            char[] r3 = r2.f49211h
            r0 = 1
            r2.f49209f = r0
            java.util.ArrayList<char[]> r0 = r2.f49208e
            r0.add(r3)
            int r0 = r2.f49210g
            int r1 = r3.length
            int r0 = r0 + r1
            r2.f49210g = r0
            r0 = 0
            r2.f49212i = r0
            int r3 = r3.length
            int r0 = r3 >> 1
            int r3 = r3 + r0
            r0 = 1000(0x3e8, float:1.401E-42)
            if (r3 >= r0) goto L28
        L26:
            r3 = r0
            goto L2d
        L28:
            r0 = 262144(0x40000, float:3.67342E-40)
            if (r3 <= r0) goto L2d
            goto L26
        L2d:
            char[] r3 = r2.c(r3)
            r2.f49211h = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: n9.f.j(int):void");
    }

    private char[] v() {
        int i10;
        String str = this.f49213j;
        if (str != null) {
            return str.toCharArray();
        }
        int i11 = this.f49206c;
        if (i11 >= 0) {
            int i12 = this.f49207d;
            if (i12 < 1) {
                return f49203l;
            }
            if (i11 == 0) {
                return Arrays.copyOf(this.f49205b, i12);
            }
            return Arrays.copyOfRange(this.f49205b, i11, i12 + i11);
        }
        int y10 = y();
        if (y10 < 1) {
            return f49203l;
        }
        char[] c10 = c(y10);
        ArrayList<char[]> arrayList = this.f49208e;
        if (arrayList != null) {
            int size = arrayList.size();
            i10 = 0;
            for (int i13 = 0; i13 < size; i13++) {
                char[] cArr = this.f49208e.get(i13);
                int length = cArr.length;
                System.arraycopy(cArr, 0, c10, i10, length);
                i10 += length;
            }
        } else {
            i10 = 0;
        }
        System.arraycopy(this.f49211h, 0, c10, i10, this.f49212i);
        return c10;
    }

    private void z(int i10) {
        int i11 = this.f49207d;
        this.f49207d = 0;
        char[] cArr = this.f49205b;
        this.f49205b = null;
        int i12 = this.f49206c;
        this.f49206c = -1;
        int i13 = i10 + i11;
        char[] cArr2 = this.f49211h;
        if (cArr2 == null || i13 > cArr2.length) {
            this.f49211h = b(i13);
        }
        if (i11 > 0) {
            System.arraycopy(cArr, i12, this.f49211h, 0, i11);
        }
        this.f49210g = 0;
        this.f49212i = i11;
    }

    public void a(char[] cArr, int i10, int i11) {
        if (this.f49206c >= 0) {
            z(i11);
        }
        this.f49213j = null;
        this.f49214k = null;
        char[] cArr2 = this.f49211h;
        int length = cArr2.length;
        int i12 = this.f49212i;
        int i13 = length - i12;
        if (i13 >= i11) {
            System.arraycopy(cArr, i10, cArr2, i12, i11);
            this.f49212i += i11;
            return;
        }
        if (i13 > 0) {
            System.arraycopy(cArr, i10, cArr2, i12, i13);
            i10 += i13;
            i11 -= i13;
        }
        do {
            j(i11);
            int min = Math.min(this.f49211h.length, i11);
            System.arraycopy(cArr, i10, this.f49211h, 0, min);
            this.f49212i += min;
            i10 += min;
            i11 -= min;
        } while (i11 > 0);
    }

    public char[] e() {
        char[] cArr = this.f49214k;
        if (cArr == null) {
            char[] v10 = v();
            this.f49214k = v10;
            return v10;
        }
        return cArr;
    }

    public BigDecimal f() {
        char[] cArr;
        char[] cArr2;
        char[] cArr3 = this.f49214k;
        if (cArr3 != null) {
            return k9.e.d(cArr3);
        }
        int i10 = this.f49206c;
        if (i10 >= 0 && (cArr2 = this.f49205b) != null) {
            return k9.e.e(cArr2, i10, this.f49207d);
        }
        if (this.f49210g == 0 && (cArr = this.f49211h) != null) {
            return k9.e.e(cArr, 0, this.f49212i);
        }
        return k9.e.d(e());
    }

    public double g() {
        return k9.e.f(h());
    }

    public String h() {
        if (this.f49213j == null) {
            char[] cArr = this.f49214k;
            if (cArr != null) {
                this.f49213j = new String(cArr);
            } else {
                int i10 = this.f49206c;
                String str = "";
                if (i10 >= 0) {
                    int i11 = this.f49207d;
                    if (i11 < 1) {
                        this.f49213j = "";
                        return "";
                    }
                    this.f49213j = new String(this.f49205b, i10, i11);
                } else {
                    int i12 = this.f49210g;
                    int i13 = this.f49212i;
                    if (i12 == 0) {
                        if (i13 != 0) {
                            str = new String(this.f49211h, 0, i13);
                        }
                        this.f49213j = str;
                    } else {
                        StringBuilder sb2 = new StringBuilder(i12 + i13);
                        ArrayList<char[]> arrayList = this.f49208e;
                        if (arrayList != null) {
                            int size = arrayList.size();
                            for (int i14 = 0; i14 < size; i14++) {
                                char[] cArr2 = this.f49208e.get(i14);
                                sb2.append(cArr2, 0, cArr2.length);
                            }
                        }
                        sb2.append(this.f49211h, 0, this.f49212i);
                        this.f49213j = sb2.toString();
                    }
                }
            }
        }
        return this.f49213j;
    }

    public char[] i() {
        this.f49206c = -1;
        this.f49212i = 0;
        this.f49207d = 0;
        this.f49205b = null;
        this.f49213j = null;
        this.f49214k = null;
        if (this.f49209f) {
            d();
        }
        char[] cArr = this.f49211h;
        if (cArr == null) {
            char[] b10 = b(0);
            this.f49211h = b10;
            return b10;
        }
        return cArr;
    }

    public char[] k() {
        char[] cArr = this.f49211h;
        int length = cArr.length;
        int i10 = (length >> 1) + length;
        if (i10 > 262144) {
            i10 = (length >> 2) + length;
        }
        char[] copyOf = Arrays.copyOf(cArr, i10);
        this.f49211h = copyOf;
        return copyOf;
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x002b, code lost:
        if (r0 > 262144) goto L6;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public char[] l() {
        /*
            r2 = this;
            java.util.ArrayList<char[]> r0 = r2.f49208e
            if (r0 != 0) goto Lb
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r2.f49208e = r0
        Lb:
            r0 = 1
            r2.f49209f = r0
            java.util.ArrayList<char[]> r0 = r2.f49208e
            char[] r1 = r2.f49211h
            r0.add(r1)
            char[] r0 = r2.f49211h
            int r0 = r0.length
            int r1 = r2.f49210g
            int r1 = r1 + r0
            r2.f49210g = r1
            r1 = 0
            r2.f49212i = r1
            int r1 = r0 >> 1
            int r0 = r0 + r1
            r1 = 1000(0x3e8, float:1.401E-42)
            if (r0 >= r1) goto L29
        L27:
            r0 = r1
            goto L2e
        L29:
            r1 = 262144(0x40000, float:3.67342E-40)
            if (r0 <= r1) goto L2e
            goto L27
        L2e:
            char[] r0 = r2.c(r0)
            r2.f49211h = r0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: n9.f.l():char[]");
    }

    public char[] m() {
        if (this.f49206c >= 0) {
            z(1);
        } else {
            char[] cArr = this.f49211h;
            if (cArr == null) {
                this.f49211h = b(0);
            } else if (this.f49212i >= cArr.length) {
                j(1);
            }
        }
        return this.f49211h;
    }

    public int n() {
        return this.f49212i;
    }

    public char[] o() {
        if (this.f49206c >= 0) {
            return this.f49205b;
        }
        char[] cArr = this.f49214k;
        if (cArr != null) {
            return cArr;
        }
        String str = this.f49213j;
        if (str != null) {
            char[] charArray = str.toCharArray();
            this.f49214k = charArray;
            return charArray;
        } else if (!this.f49209f) {
            char[] cArr2 = this.f49211h;
            if (cArr2 == null) {
                return f49203l;
            }
            return cArr2;
        } else {
            return e();
        }
    }

    public int p() {
        int i10 = this.f49206c;
        if (i10 < 0) {
            return 0;
        }
        return i10;
    }

    public void q() {
        if (this.f49204a == null) {
            s();
        } else if (this.f49211h != null) {
            s();
            char[] cArr = this.f49211h;
            this.f49211h = null;
            this.f49204a.j(2, cArr);
        }
    }

    public void r(char[] cArr, int i10, int i11) {
        this.f49205b = null;
        this.f49206c = -1;
        this.f49207d = 0;
        this.f49213j = null;
        this.f49214k = null;
        if (this.f49209f) {
            d();
        } else if (this.f49211h == null) {
            this.f49211h = b(i11);
        }
        this.f49210g = 0;
        this.f49212i = 0;
        a(cArr, i10, i11);
    }

    public void s() {
        this.f49206c = -1;
        this.f49212i = 0;
        this.f49207d = 0;
        this.f49205b = null;
        this.f49213j = null;
        this.f49214k = null;
        if (this.f49209f) {
            d();
        }
    }

    public void t(char[] cArr, int i10, int i11) {
        this.f49213j = null;
        this.f49214k = null;
        this.f49205b = cArr;
        this.f49206c = i10;
        this.f49207d = i11;
        if (this.f49209f) {
            d();
        }
    }

    public String toString() {
        return h();
    }

    public void u(String str) {
        this.f49205b = null;
        this.f49206c = -1;
        this.f49207d = 0;
        this.f49213j = str;
        this.f49214k = null;
        if (this.f49209f) {
            d();
        }
        this.f49212i = 0;
    }

    public String w(int i10) {
        String str;
        this.f49212i = i10;
        if (this.f49210g > 0) {
            return h();
        }
        if (i10 == 0) {
            str = "";
        } else {
            str = new String(this.f49211h, 0, i10);
        }
        this.f49213j = str;
        return str;
    }

    public void x(int i10) {
        this.f49212i = i10;
    }

    public int y() {
        if (this.f49206c >= 0) {
            return this.f49207d;
        }
        char[] cArr = this.f49214k;
        if (cArr != null) {
            return cArr.length;
        }
        String str = this.f49213j;
        if (str != null) {
            return str.length();
        }
        return this.f49210g + this.f49212i;
    }
}
