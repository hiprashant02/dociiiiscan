package com.eclipsesource.json;

import java.io.Reader;
import java.io.StringReader;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: JsonParser.java */
/* loaded from: classes2.dex */
public class e {

    /* renamed from: a  reason: collision with root package name */
    private final Reader f15888a;

    /* renamed from: b  reason: collision with root package name */
    private final char[] f15889b;

    /* renamed from: c  reason: collision with root package name */
    private int f15890c;

    /* renamed from: d  reason: collision with root package name */
    private int f15891d;

    /* renamed from: e  reason: collision with root package name */
    private int f15892e;

    /* renamed from: f  reason: collision with root package name */
    private int f15893f;

    /* renamed from: g  reason: collision with root package name */
    private int f15894g;

    /* renamed from: h  reason: collision with root package name */
    private int f15895h;

    /* renamed from: i  reason: collision with root package name */
    private StringBuilder f15896i;

    /* renamed from: j  reason: collision with root package name */
    private int f15897j;

    /* JADX INFO: Access modifiers changed from: package-private */
    public e(String str) {
        this(new StringReader(str), Math.max(10, Math.min(1024, str.length())));
    }

    private void A() {
        while (g()) {
            j();
        }
    }

    private void B() {
        if (this.f15896i == null) {
            this.f15896i = new StringBuilder();
        }
        this.f15897j = this.f15891d - 1;
    }

    private String a() {
        int i10;
        String str;
        if (this.f15895h == -1) {
            i10 = this.f15891d;
        } else {
            i10 = this.f15891d - 1;
        }
        if (this.f15896i.length() > 0) {
            StringBuilder sb2 = this.f15896i;
            char[] cArr = this.f15889b;
            int i11 = this.f15897j;
            sb2.append(cArr, i11, i10 - i11);
            str = this.f15896i.toString();
            this.f15896i.setLength(0);
        } else {
            char[] cArr2 = this.f15889b;
            int i12 = this.f15897j;
            str = new String(cArr2, i12, i10 - i12);
        }
        this.f15897j = -1;
        return str;
    }

    private ParseException b(String str) {
        int i10 = this.f15890c + this.f15891d;
        int i11 = i10 - this.f15894g;
        if (!e()) {
            i10--;
        }
        return new ParseException(str, i10, this.f15893f, i11 - 1);
    }

    private ParseException c(String str) {
        if (e()) {
            return b("Unexpected end of input");
        }
        return b("Expected " + str);
    }

    private boolean d() {
        int i10 = this.f15895h;
        if (i10 >= 48 && i10 <= 57) {
            return true;
        }
        return false;
    }

    private boolean e() {
        if (this.f15895h == -1) {
            return true;
        }
        return false;
    }

    private boolean f() {
        int i10 = this.f15895h;
        if ((i10 >= 48 && i10 <= 57) || ((i10 >= 97 && i10 <= 102) || (i10 >= 65 && i10 <= 70))) {
            return true;
        }
        return false;
    }

    private boolean g() {
        int i10 = this.f15895h;
        if (i10 != 32 && i10 != 9 && i10 != 10 && i10 != 13) {
            return false;
        }
        return true;
    }

    private void i() {
        int i10;
        if (this.f15895h == -1) {
            i10 = this.f15891d;
        } else {
            i10 = this.f15891d - 1;
        }
        StringBuilder sb2 = this.f15896i;
        char[] cArr = this.f15889b;
        int i11 = this.f15897j;
        sb2.append(cArr, i11, i10 - i11);
        this.f15897j = -1;
    }

    private void j() {
        if (!e()) {
            int i10 = this.f15891d;
            int i11 = this.f15892e;
            if (i10 == i11) {
                int i12 = this.f15897j;
                if (i12 != -1) {
                    this.f15896i.append(this.f15889b, i12, i11 - i12);
                    this.f15897j = 0;
                }
                this.f15890c += this.f15892e;
                Reader reader = this.f15888a;
                char[] cArr = this.f15889b;
                int read = reader.read(cArr, 0, cArr.length);
                this.f15892e = read;
                this.f15891d = 0;
                if (read == -1) {
                    this.f15895h = -1;
                    return;
                }
            }
            if (this.f15895h == 10) {
                this.f15893f++;
                this.f15894g = this.f15890c + this.f15891d;
            }
            char[] cArr2 = this.f15889b;
            int i13 = this.f15891d;
            this.f15891d = i13 + 1;
            this.f15895h = cArr2[i13];
            return;
        }
        throw b("Unexpected end of input");
    }

    private a k() {
        j();
        a aVar = new a();
        A();
        if (l(']')) {
            return aVar;
        }
        do {
            A();
            aVar.x(z());
            A();
        } while (l(','));
        if (l(']')) {
            return aVar;
        }
        throw c("',' or ']'");
    }

    private boolean l(char c10) {
        if (this.f15895h != c10) {
            return false;
        }
        j();
        return true;
    }

    private boolean m() {
        if (!d()) {
            return false;
        }
        j();
        return true;
    }

    private void n() {
        j();
        int i10 = this.f15895h;
        if (i10 != 34 && i10 != 47 && i10 != 92) {
            if (i10 != 98) {
                if (i10 != 102) {
                    if (i10 != 110) {
                        if (i10 != 114) {
                            if (i10 != 116) {
                                if (i10 == 117) {
                                    char[] cArr = new char[4];
                                    for (int i11 = 0; i11 < 4; i11++) {
                                        j();
                                        if (f()) {
                                            cArr[i11] = (char) this.f15895h;
                                        } else {
                                            throw c("hexadecimal digit");
                                        }
                                    }
                                    this.f15896i.append((char) Integer.parseInt(String.valueOf(cArr), 16));
                                } else {
                                    throw c("valid escape sequence");
                                }
                            } else {
                                this.f15896i.append('\t');
                            }
                        } else {
                            this.f15896i.append('\r');
                        }
                    } else {
                        this.f15896i.append('\n');
                    }
                } else {
                    this.f15896i.append('\f');
                }
            } else {
                this.f15896i.append('\b');
            }
        } else {
            this.f15896i.append((char) i10);
        }
        j();
    }

    private boolean o() {
        if (!l('e') && !l('E')) {
            return false;
        }
        if (!l('+')) {
            l('-');
        }
        if (m()) {
            do {
            } while (m());
            return true;
        }
        throw c("digit");
    }

    private g p() {
        j();
        v('a');
        v('l');
        v('s');
        v('e');
        return g.f15900b;
    }

    private boolean q() {
        if (!l('.')) {
            return false;
        }
        if (m()) {
            do {
            } while (m());
            return true;
        }
        throw c("digit");
    }

    private String r() {
        if (this.f15895h == 34) {
            return x();
        }
        throw c("name");
    }

    private g s() {
        j();
        v('u');
        v('l');
        v('l');
        return g.f15901c;
    }

    private g t() {
        B();
        l('-');
        int i10 = this.f15895h;
        if (m()) {
            if (i10 != 48) {
                do {
                } while (m());
                q();
                o();
                return new c(a());
            }
            q();
            o();
            return new c(a());
        }
        throw c("digit");
    }

    private d u() {
        j();
        d dVar = new d();
        A();
        if (l('}')) {
            return dVar;
        }
        do {
            A();
            String r10 = r();
            A();
            if (l(':')) {
                A();
                dVar.x(r10, z());
                A();
            } else {
                throw c("':'");
            }
        } while (l(','));
        if (l('}')) {
            return dVar;
        }
        throw c("',' or '}'");
    }

    private void v(char c10) {
        if (l(c10)) {
            return;
        }
        throw c("'" + c10 + "'");
    }

    private g w() {
        return new f(x());
    }

    private String x() {
        j();
        B();
        while (true) {
            int i10 = this.f15895h;
            if (i10 != 34) {
                if (i10 == 92) {
                    i();
                    n();
                    B();
                } else if (i10 >= 32) {
                    j();
                } else {
                    throw c("valid string character");
                }
            } else {
                String a10 = a();
                j();
                return a10;
            }
        }
    }

    private g y() {
        j();
        v('r');
        v('u');
        v('e');
        return g.f15899a;
    }

    private g z() {
        int i10 = this.f15895h;
        if (i10 != 34) {
            if (i10 != 45) {
                if (i10 != 91) {
                    if (i10 != 102) {
                        if (i10 != 110) {
                            if (i10 != 116) {
                                if (i10 != 123) {
                                    switch (i10) {
                                        case 48:
                                        case 49:
                                        case 50:
                                        case 51:
                                        case 52:
                                        case 53:
                                        case 54:
                                        case 55:
                                        case 56:
                                        case 57:
                                            break;
                                        default:
                                            throw c("value");
                                    }
                                } else {
                                    return u();
                                }
                            } else {
                                return y();
                            }
                        } else {
                            return s();
                        }
                    } else {
                        return p();
                    }
                } else {
                    return k();
                }
            }
            return t();
        }
        return w();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public g h() {
        j();
        A();
        g z10 = z();
        A();
        if (e()) {
            return z10;
        }
        throw b("Unexpected character");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public e(Reader reader) {
        this(reader, 1024);
    }

    e(Reader reader, int i10) {
        this.f15888a = reader;
        this.f15889b = new char[i10];
        this.f15893f = 1;
        this.f15897j = -1;
    }
}
