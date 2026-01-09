package hl;

import kotlin.KotlinNothingValueException;
/* compiled from: StringJsonLexer.kt */
/* loaded from: classes5.dex */
public final class s0 extends a {

    /* renamed from: e  reason: collision with root package name */
    private final String f44636e;

    public s0(String source) {
        kotlin.jvm.internal.r.g(source, "source");
        this.f44636e = source;
    }

    @Override // hl.a
    public int G(int i10) {
        if (i10 >= C().length()) {
            return -1;
        }
        return i10;
    }

    @Override // hl.a
    public int I() {
        char charAt;
        int i10 = this.f44550a;
        if (i10 == -1) {
            return i10;
        }
        while (i10 < C().length() && ((charAt = C().charAt(i10)) == ' ' || charAt == '\n' || charAt == '\r' || charAt == '\t')) {
            i10++;
        }
        this.f44550a = i10;
        return i10;
    }

    @Override // hl.a
    public boolean L() {
        int I = I();
        if (I == C().length() || I == -1 || C().charAt(I) != ',') {
            return false;
        }
        this.f44550a++;
        return true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // hl.a
    /* renamed from: P */
    public String C() {
        return this.f44636e;
    }

    @Override // hl.a
    public boolean f() {
        int i10 = this.f44550a;
        if (i10 == -1) {
            return false;
        }
        while (i10 < C().length()) {
            char charAt = C().charAt(i10);
            if (charAt != ' ' && charAt != '\n' && charAt != '\r' && charAt != '\t') {
                this.f44550a = i10;
                return D(charAt);
            }
            i10++;
        }
        this.f44550a = i10;
        return false;
    }

    @Override // hl.a
    public String k() {
        int Z;
        o('\"');
        int i10 = this.f44550a;
        Z = kotlin.text.x.Z(C(), '\"', i10, false, 4, null);
        if (Z != -1) {
            for (int i11 = i10; i11 < Z; i11++) {
                if (C().charAt(i11) == '\\') {
                    return r(C(), this.f44550a, i11);
                }
            }
            this.f44550a = Z + 1;
            String substring = C().substring(i10, Z);
            kotlin.jvm.internal.r.f(substring, "this as java.lang.String…ing(startIndex, endIndex)");
            return substring;
        }
        z((byte) 1);
        throw new KotlinNothingValueException();
    }

    @Override // hl.a
    public String l(String keyToMatch, boolean z10) {
        String t10;
        String t11;
        kotlin.jvm.internal.r.g(keyToMatch, "keyToMatch");
        int i10 = this.f44550a;
        try {
            if (m() != 6) {
                return null;
            }
            if (z10) {
                t10 = k();
            } else {
                t10 = t();
            }
            if (!kotlin.jvm.internal.r.b(t10, keyToMatch)) {
                return null;
            }
            if (m() != 5) {
                return null;
            }
            if (z10) {
                t11 = q();
            } else {
                t11 = t();
            }
            return t11;
        } finally {
            this.f44550a = i10;
        }
    }

    @Override // hl.a
    public byte m() {
        byte a10;
        String C = C();
        do {
            int i10 = this.f44550a;
            if (i10 != -1 && i10 < C.length()) {
                int i11 = this.f44550a;
                this.f44550a = i11 + 1;
                a10 = b.a(C.charAt(i11));
            } else {
                return (byte) 10;
            }
        } while (a10 == 3);
        return a10;
    }

    @Override // hl.a
    public void o(char c10) {
        if (this.f44550a == -1) {
            N(c10);
        }
        String C = C();
        while (this.f44550a < C.length()) {
            int i10 = this.f44550a;
            this.f44550a = i10 + 1;
            char charAt = C.charAt(i10);
            if (charAt != ' ' && charAt != '\n' && charAt != '\r' && charAt != '\t') {
                if (charAt == c10) {
                    return;
                }
                N(c10);
            }
        }
        N(c10);
    }
}
