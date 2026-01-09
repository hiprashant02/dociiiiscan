package hl;

import java.util.ArrayList;
import kotlin.KotlinNothingValueException;
/* compiled from: AbstractJsonLexer.kt */
/* loaded from: classes5.dex */
public abstract class a {

    /* renamed from: a  reason: collision with root package name */
    protected int f44550a;

    /* renamed from: c  reason: collision with root package name */
    private String f44552c;

    /* renamed from: b  reason: collision with root package name */
    public final a0 f44551b = new a0();

    /* renamed from: d  reason: collision with root package name */
    private StringBuilder f44553d = new StringBuilder();

    private final int B(CharSequence charSequence, int i10) {
        boolean z10;
        boolean z11;
        char charAt = charSequence.charAt(i10);
        boolean z12 = true;
        if ('0' <= charAt && charAt < ':') {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            return charAt - '0';
        }
        char c10 = 'a';
        if ('a' <= charAt && charAt < 'g') {
            z11 = true;
        } else {
            z11 = false;
        }
        if (!z11) {
            c10 = 'A';
            if ('A' > charAt || charAt >= 'G') {
                z12 = false;
            }
            if (!z12) {
                y(this, "Invalid toHexChar char '" + charAt + "' in unicode escape", 0, null, 6, null);
                throw new KotlinNothingValueException();
            }
        }
        return (charAt - c10) + 10;
    }

    private final String K() {
        String str = this.f44552c;
        kotlin.jvm.internal.r.d(str);
        this.f44552c = null;
        return str;
    }

    private final boolean O() {
        if (C().charAt(this.f44550a - 1) != '\"') {
            return true;
        }
        return false;
    }

    private final int b(int i10) {
        int G = G(i10);
        if (G != -1) {
            int i11 = G + 1;
            char charAt = C().charAt(G);
            if (charAt == 'u') {
                return d(C(), i11);
            }
            char b10 = b.b(charAt);
            if (b10 != 0) {
                this.f44553d.append(b10);
                return i11;
            }
            y(this, "Invalid escaped char '" + charAt + '\'', 0, null, 6, null);
            throw new KotlinNothingValueException();
        }
        y(this, "Expected escape sequence to continue, got EOF", 0, null, 6, null);
        throw new KotlinNothingValueException();
    }

    private final int c(int i10, int i11) {
        e(i10, i11);
        return b(i11 + 1);
    }

    private final int d(CharSequence charSequence, int i10) {
        int i11 = i10 + 4;
        if (i11 >= charSequence.length()) {
            this.f44550a = i10;
            v();
            if (this.f44550a + 4 < charSequence.length()) {
                return d(charSequence, this.f44550a);
            }
            y(this, "Unexpected EOF during unicode escape", 0, null, 6, null);
            throw new KotlinNothingValueException();
        }
        this.f44553d.append((char) ((B(charSequence, i10) << 12) + (B(charSequence, i10 + 1) << 8) + (B(charSequence, i10 + 2) << 4) + B(charSequence, i10 + 3)));
        return i11;
    }

    private final boolean h(int i10) {
        int G = G(i10);
        if (G < C().length() && G != -1) {
            int i11 = G + 1;
            int charAt = C().charAt(G) | ' ';
            if (charAt != 102) {
                if (charAt == 116) {
                    j("rue", i11);
                    return true;
                }
                y(this, "Expected valid boolean literal prefix, but had '" + s() + '\'', 0, null, 6, null);
                throw new KotlinNothingValueException();
            }
            j("alse", i11);
            return false;
        }
        y(this, "EOF", 0, null, 6, null);
        throw new KotlinNothingValueException();
    }

    private final void j(String str, int i10) {
        if (C().length() - i10 >= str.length()) {
            int length = str.length();
            for (int i11 = 0; i11 < length; i11++) {
                if (str.charAt(i11) != (C().charAt(i10 + i11) | ' ')) {
                    y(this, "Expected valid boolean literal prefix, but had '" + s() + '\'', 0, null, 6, null);
                    throw new KotlinNothingValueException();
                }
            }
            this.f44550a = i10 + str.length();
            return;
        }
        y(this, "Unexpected end of boolean literal", 0, null, 6, null);
        throw new KotlinNothingValueException();
    }

    private final String u(int i10, int i11) {
        e(i10, i11);
        String sb2 = this.f44553d.toString();
        kotlin.jvm.internal.r.f(sb2, "escapedString.toString()");
        this.f44553d.setLength(0);
        return sb2;
    }

    public static /* synthetic */ Void y(a aVar, String str, int i10, String str2, int i11, Object obj) {
        if (obj == null) {
            if ((i11 & 2) != 0) {
                i10 = aVar.f44550a;
            }
            if ((i11 & 4) != 0) {
                str2 = "";
            }
            return aVar.x(str, i10, str2);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: fail");
    }

    public final void A(String key) {
        int g02;
        kotlin.jvm.internal.r.g(key, "key");
        g02 = kotlin.text.x.g0(J(0, this.f44550a), key, 0, false, 6, null);
        x("Encountered an unknown key '" + key + '\'', g02, "Use 'ignoreUnknownKeys = true' in 'Json {}' builder to ignore unknown keys.");
        throw new KotlinNothingValueException();
    }

    protected abstract CharSequence C();

    /* JADX INFO: Access modifiers changed from: protected */
    public final boolean D(char c10) {
        boolean z10;
        boolean z11;
        boolean z12 = false;
        if (c10 == '}' || c10 == ']') {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10 || c10 == ':') {
            z11 = true;
        } else {
            z11 = false;
        }
        if (z11 || c10 == ',') {
            z12 = true;
        }
        return !z12;
    }

    public final byte E() {
        CharSequence C = C();
        int i10 = this.f44550a;
        while (true) {
            int G = G(i10);
            if (G != -1) {
                char charAt = C.charAt(G);
                if (charAt != ' ' && charAt != '\n' && charAt != '\r' && charAt != '\t') {
                    this.f44550a = G;
                    return b.a(charAt);
                }
                i10 = G + 1;
            } else {
                this.f44550a = G;
                return (byte) 10;
            }
        }
    }

    public final String F(boolean z10) {
        String q10;
        byte E = E();
        if (z10) {
            if (E != 1 && E != 0) {
                return null;
            }
            q10 = s();
        } else if (E != 1) {
            return null;
        } else {
            q10 = q();
        }
        this.f44552c = q10;
        return q10;
    }

    public abstract int G(int i10);

    public final void H(boolean z10) {
        Object T;
        Object T2;
        ArrayList arrayList = new ArrayList();
        byte E = E();
        if (E != 8 && E != 6) {
            s();
            return;
        }
        while (true) {
            byte E2 = E();
            boolean z11 = true;
            if (E2 == 1) {
                if (z10) {
                    s();
                } else {
                    k();
                }
            } else {
                if (E2 != 8 && E2 != 6) {
                    z11 = false;
                }
                if (z11) {
                    arrayList.add(Byte.valueOf(E2));
                } else if (E2 == 9) {
                    T2 = yj.z.T(arrayList);
                    if (((Number) T2).byteValue() == 8) {
                        yj.w.C(arrayList);
                    } else {
                        int i10 = this.f44550a;
                        throw y.f(i10, "found ] instead of } at path: " + this.f44551b, C());
                    }
                } else if (E2 == 7) {
                    T = yj.z.T(arrayList);
                    if (((Number) T).byteValue() == 6) {
                        yj.w.C(arrayList);
                    } else {
                        int i11 = this.f44550a;
                        throw y.f(i11, "found } instead of ] at path: " + this.f44551b, C());
                    }
                } else if (E2 == 10) {
                    y(this, "Unexpected end of input due to malformed JSON during ignoring unknown keys", 0, null, 6, null);
                    throw new KotlinNothingValueException();
                }
                m();
                if (arrayList.size() == 0) {
                    return;
                }
            }
        }
    }

    public abstract int I();

    public String J(int i10, int i11) {
        return C().subSequence(i10, i11).toString();
    }

    public abstract boolean L();

    public final boolean M() {
        int G = G(I());
        int length = C().length() - G;
        if (length < 4 || G == -1) {
            return true;
        }
        for (int i10 = 0; i10 < 4; i10++) {
            if ("null".charAt(i10) != C().charAt(G + i10)) {
                return true;
            }
        }
        if (length > 4 && b.a(C().charAt(G + 4)) == 0) {
            return true;
        }
        this.f44550a = G + 4;
        return false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void N(char c10) {
        int i10 = this.f44550a - 1;
        this.f44550a = i10;
        if (i10 >= 0 && c10 == '\"' && kotlin.jvm.internal.r.b(s(), "null")) {
            x("Expected string literal but 'null' literal was found", this.f44550a - 4, "Use 'coerceInputValues = true' in 'Json {}` builder to coerce nulls to default values.");
            throw new KotlinNothingValueException();
        } else {
            z(b.a(c10));
            throw new KotlinNothingValueException();
        }
    }

    protected void e(int i10, int i11) {
        this.f44553d.append(C(), i10, i11);
    }

    public abstract boolean f();

    public final boolean g() {
        return h(I());
    }

    public final boolean i() {
        boolean z10;
        int I = I();
        if (I != C().length()) {
            if (C().charAt(I) == '\"') {
                I++;
                z10 = true;
            } else {
                z10 = false;
            }
            boolean h10 = h(I);
            if (z10) {
                if (this.f44550a != C().length()) {
                    if (C().charAt(this.f44550a) == '\"') {
                        this.f44550a++;
                    } else {
                        y(this, "Expected closing quotation mark", 0, null, 6, null);
                        throw new KotlinNothingValueException();
                    }
                } else {
                    y(this, "EOF", 0, null, 6, null);
                    throw new KotlinNothingValueException();
                }
            }
            return h10;
        }
        y(this, "EOF", 0, null, 6, null);
        throw new KotlinNothingValueException();
    }

    public abstract String k();

    public abstract String l(String str, boolean z10);

    public abstract byte m();

    public final byte n(byte b10) {
        byte m10 = m();
        if (m10 == b10) {
            return m10;
        }
        z(b10);
        throw new KotlinNothingValueException();
    }

    public abstract void o(char c10);

    public final long p() {
        boolean z10;
        boolean z11;
        int G = G(I());
        if (G < C().length() && G != -1) {
            if (C().charAt(G) == '\"') {
                G++;
                if (G != C().length()) {
                    z10 = true;
                } else {
                    y(this, "EOF", 0, null, 6, null);
                    throw new KotlinNothingValueException();
                }
            } else {
                z10 = false;
            }
            int i10 = G;
            long j10 = 0;
            boolean z12 = true;
            boolean z13 = false;
            while (z12) {
                char charAt = C().charAt(i10);
                if (charAt == '-') {
                    if (i10 == G) {
                        i10++;
                        z13 = true;
                    } else {
                        y(this, "Unexpected symbol '-' in numeric literal", 0, null, 6, null);
                        throw new KotlinNothingValueException();
                    }
                } else if (b.a(charAt) != 0) {
                    break;
                } else {
                    i10++;
                    if (i10 != C().length()) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    int i11 = charAt - '0';
                    if (i11 >= 0 && i11 < 10) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    if (z11) {
                        j10 = (j10 * 10) - i11;
                        if (j10 > 0) {
                            y(this, "Numeric value overflow", 0, null, 6, null);
                            throw new KotlinNothingValueException();
                        }
                    } else {
                        y(this, "Unexpected symbol '" + charAt + "' in numeric literal", 0, null, 6, null);
                        throw new KotlinNothingValueException();
                    }
                }
            }
            if (G != i10 && (!z13 || G != i10 - 1)) {
                if (z10) {
                    if (z12) {
                        if (C().charAt(i10) == '\"') {
                            i10++;
                        } else {
                            y(this, "Expected closing quotation mark", 0, null, 6, null);
                            throw new KotlinNothingValueException();
                        }
                    } else {
                        y(this, "EOF", 0, null, 6, null);
                        throw new KotlinNothingValueException();
                    }
                }
                this.f44550a = i10;
                if (!z13) {
                    if (j10 != Long.MIN_VALUE) {
                        return -j10;
                    }
                    y(this, "Numeric value overflow", 0, null, 6, null);
                    throw new KotlinNothingValueException();
                }
                return j10;
            }
            y(this, "Expected numeric literal", 0, null, 6, null);
            throw new KotlinNothingValueException();
        }
        y(this, "EOF", 0, null, 6, null);
        throw new KotlinNothingValueException();
    }

    public final String q() {
        if (this.f44552c != null) {
            return K();
        }
        return k();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final String r(CharSequence source, int i10, int i11) {
        String u10;
        int G;
        kotlin.jvm.internal.r.g(source, "source");
        char charAt = source.charAt(i11);
        boolean z10 = false;
        while (charAt != '\"') {
            if (charAt == '\\') {
                G = G(c(i10, i11));
                if (G == -1) {
                    y(this, "EOF", G, null, 4, null);
                    throw new KotlinNothingValueException();
                }
            } else {
                i11++;
                if (i11 >= source.length()) {
                    e(i10, i11);
                    G = G(i11);
                    if (G == -1) {
                        y(this, "EOF", G, null, 4, null);
                        throw new KotlinNothingValueException();
                    }
                } else {
                    continue;
                    charAt = source.charAt(i11);
                }
            }
            z10 = true;
            i10 = G;
            i11 = i10;
            charAt = source.charAt(i11);
        }
        if (!z10) {
            u10 = J(i10, i11);
        } else {
            u10 = u(i10, i11);
        }
        this.f44550a = i11 + 1;
        return u10;
    }

    public final String s() {
        String u10;
        if (this.f44552c != null) {
            return K();
        }
        int I = I();
        if (I < C().length() && I != -1) {
            byte a10 = b.a(C().charAt(I));
            if (a10 == 1) {
                return q();
            }
            if (a10 == 0) {
                boolean z10 = false;
                while (b.a(C().charAt(I)) == 0) {
                    I++;
                    if (I >= C().length()) {
                        e(this.f44550a, I);
                        int G = G(I);
                        if (G == -1) {
                            this.f44550a = I;
                            return u(0, 0);
                        }
                        I = G;
                        z10 = true;
                    }
                }
                if (!z10) {
                    u10 = J(this.f44550a, I);
                } else {
                    u10 = u(this.f44550a, I);
                }
                this.f44550a = I;
                return u10;
            }
            y(this, "Expected beginning of the string, but got " + C().charAt(I), 0, null, 6, null);
            throw new KotlinNothingValueException();
        }
        y(this, "EOF", I, null, 4, null);
        throw new KotlinNothingValueException();
    }

    public final String t() {
        String s10 = s();
        if (kotlin.jvm.internal.r.b(s10, "null") && O()) {
            y(this, "Unexpected 'null' value instead of string literal", 0, null, 6, null);
            throw new KotlinNothingValueException();
        }
        return s10;
    }

    public String toString() {
        return "JsonReader(source='" + ((Object) C()) + "', currentPosition=" + this.f44550a + ')';
    }

    public final void w() {
        if (m() == 10) {
            return;
        }
        y(this, "Expected EOF after parsing, but had " + C().charAt(this.f44550a - 1) + " instead", 0, null, 6, null);
        throw new KotlinNothingValueException();
    }

    public final Void x(String message, int i10, String hint) {
        boolean z10;
        String str;
        kotlin.jvm.internal.r.g(message, "message");
        kotlin.jvm.internal.r.g(hint, "hint");
        if (hint.length() == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            str = "";
        } else {
            str = '\n' + hint;
        }
        throw y.f(i10, message + " at path: " + this.f44551b.a() + str, C());
    }

    public final Void z(byte b10) {
        String str;
        String str2;
        if (b10 == 1) {
            str = "quotation mark '\"'";
        } else if (b10 == 4) {
            str = "comma ','";
        } else if (b10 == 5) {
            str = "colon ':'";
        } else if (b10 == 6) {
            str = "start of the object '{'";
        } else if (b10 == 7) {
            str = "end of the object '}'";
        } else if (b10 == 8) {
            str = "start of the array '['";
        } else if (b10 == 9) {
            str = "end of the array ']'";
        } else {
            str = "valid token";
        }
        if (this.f44550a != C().length() && this.f44550a > 0) {
            str2 = String.valueOf(C().charAt(this.f44550a - 1));
        } else {
            str2 = "EOF";
        }
        y(this, "Expected " + str + ", but had '" + str2 + "' instead", this.f44550a - 1, null, 4, null);
        throw new KotlinNothingValueException();
    }

    public void v() {
    }
}
