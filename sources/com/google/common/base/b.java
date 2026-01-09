package com.google.common.base;
/* compiled from: CharMatcher.java */
/* loaded from: classes3.dex */
public abstract class b implements p<Character> {

    /* compiled from: CharMatcher.java */
    /* loaded from: classes3.dex */
    static abstract class a extends b {
        a() {
        }
    }

    /* compiled from: CharMatcher.java */
    /* renamed from: com.google.common.base.b$b  reason: collision with other inner class name */
    /* loaded from: classes3.dex */
    private static final class C0344b extends a {

        /* renamed from: a  reason: collision with root package name */
        private final char f18154a;

        /* renamed from: b  reason: collision with root package name */
        private final char f18155b;

        C0344b(char c10, char c11) {
            boolean z10;
            if (c11 >= c10) {
                z10 = true;
            } else {
                z10 = false;
            }
            o.d(z10);
            this.f18154a = c10;
            this.f18155b = c11;
        }

        @Override // com.google.common.base.b
        public boolean e(char c10) {
            if (this.f18154a <= c10 && c10 <= this.f18155b) {
                return true;
            }
            return false;
        }

        public String toString() {
            return "CharMatcher.inRange('" + b.g(this.f18154a) + "', '" + b.g(this.f18155b) + "')";
        }
    }

    /* compiled from: CharMatcher.java */
    /* loaded from: classes3.dex */
    private static final class c extends a {

        /* renamed from: a  reason: collision with root package name */
        private final char f18156a;

        c(char c10) {
            this.f18156a = c10;
        }

        @Override // com.google.common.base.b
        public boolean e(char c10) {
            if (c10 == this.f18156a) {
                return true;
            }
            return false;
        }

        public String toString() {
            return "CharMatcher.is('" + b.g(this.f18156a) + "')";
        }
    }

    /* compiled from: CharMatcher.java */
    /* loaded from: classes3.dex */
    static abstract class d extends a {

        /* renamed from: a  reason: collision with root package name */
        private final String f18157a;

        d(String str) {
            this.f18157a = (String) o.n(str);
        }

        public final String toString() {
            return this.f18157a;
        }
    }

    /* compiled from: CharMatcher.java */
    /* loaded from: classes3.dex */
    private static final class e extends d {

        /* renamed from: b  reason: collision with root package name */
        static final b f18158b = new e();

        private e() {
            super("CharMatcher.none()");
        }

        @Override // com.google.common.base.b
        public int c(CharSequence charSequence, int i10) {
            o.q(i10, charSequence.length());
            return -1;
        }

        @Override // com.google.common.base.b
        public boolean e(char c10) {
            return false;
        }
    }

    /* compiled from: CharMatcher.java */
    /* loaded from: classes3.dex */
    static final class f extends d {

        /* renamed from: b  reason: collision with root package name */
        static final int f18159b = Integer.numberOfLeadingZeros(31);

        /* renamed from: c  reason: collision with root package name */
        static final b f18160c = new f();

        f() {
            super("CharMatcher.whitespace()");
        }

        @Override // com.google.common.base.b
        public boolean e(char c10) {
            if ("\u2002\u3000\r\u0085\u200a\u2005\u2000\u3000\u2029\u000b\u3000\u2008\u2003\u205f\u3000\u1680\t \u2006\u2001  \f\u2009\u3000\u2004\u3000\u3000\u2028\n \u3000".charAt((48906 * c10) >>> f18159b) == c10) {
                return true;
            }
            return false;
        }
    }

    protected b() {
    }

    public static b b(char c10, char c11) {
        return new C0344b(c10, c11);
    }

    public static b d(char c10) {
        return new c(c10);
    }

    public static b f() {
        return e.f18158b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String g(char c10) {
        char[] cArr = {'\\', 'u', 0, 0, 0, 0};
        for (int i10 = 0; i10 < 4; i10++) {
            cArr[5 - i10] = "0123456789ABCDEF".charAt(c10 & 15);
            c10 = (char) (c10 >> 4);
        }
        return String.copyValueOf(cArr);
    }

    public static b h() {
        return f.f18160c;
    }

    public int c(CharSequence charSequence, int i10) {
        int length = charSequence.length();
        o.q(i10, length);
        while (i10 < length) {
            if (e(charSequence.charAt(i10))) {
                return i10;
            }
            i10++;
        }
        return -1;
    }

    public abstract boolean e(char c10);
}
