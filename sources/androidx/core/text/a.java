package androidx.core.text;

import android.text.SpannableStringBuilder;
import java.util.Locale;
/* compiled from: BidiFormatter.java */
/* loaded from: classes.dex */
public final class a {

    /* renamed from: d  reason: collision with root package name */
    static final t f4742d;

    /* renamed from: e  reason: collision with root package name */
    private static final String f4743e;

    /* renamed from: f  reason: collision with root package name */
    private static final String f4744f;

    /* renamed from: g  reason: collision with root package name */
    static final a f4745g;

    /* renamed from: h  reason: collision with root package name */
    static final a f4746h;

    /* renamed from: a  reason: collision with root package name */
    private final boolean f4747a;

    /* renamed from: b  reason: collision with root package name */
    private final int f4748b;

    /* renamed from: c  reason: collision with root package name */
    private final t f4749c;

    /* compiled from: BidiFormatter.java */
    /* renamed from: androidx.core.text.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static final class C0056a {

        /* renamed from: a  reason: collision with root package name */
        private boolean f4750a;

        /* renamed from: b  reason: collision with root package name */
        private int f4751b;

        /* renamed from: c  reason: collision with root package name */
        private t f4752c;

        public C0056a() {
            c(a.e(Locale.getDefault()));
        }

        private static a b(boolean z10) {
            if (z10) {
                return a.f4746h;
            }
            return a.f4745g;
        }

        private void c(boolean z10) {
            this.f4750a = z10;
            this.f4752c = a.f4742d;
            this.f4751b = 2;
        }

        public a a() {
            if (this.f4751b == 2 && this.f4752c == a.f4742d) {
                return b(this.f4750a);
            }
            return new a(this.f4750a, this.f4751b, this.f4752c);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: BidiFormatter.java */
    /* loaded from: classes.dex */
    public static class b {

        /* renamed from: f  reason: collision with root package name */
        private static final byte[] f4753f = new byte[1792];

        /* renamed from: a  reason: collision with root package name */
        private final CharSequence f4754a;

        /* renamed from: b  reason: collision with root package name */
        private final boolean f4755b;

        /* renamed from: c  reason: collision with root package name */
        private final int f4756c;

        /* renamed from: d  reason: collision with root package name */
        private int f4757d;

        /* renamed from: e  reason: collision with root package name */
        private char f4758e;

        static {
            for (int i10 = 0; i10 < 1792; i10++) {
                f4753f[i10] = Character.getDirectionality(i10);
            }
        }

        b(CharSequence charSequence, boolean z10) {
            this.f4754a = charSequence;
            this.f4755b = z10;
            this.f4756c = charSequence.length();
        }

        private static byte c(char c10) {
            if (c10 < 1792) {
                return f4753f[c10];
            }
            return Character.getDirectionality(c10);
        }

        private byte f() {
            char charAt;
            int i10 = this.f4757d;
            do {
                int i11 = this.f4757d;
                if (i11 <= 0) {
                    break;
                }
                CharSequence charSequence = this.f4754a;
                int i12 = i11 - 1;
                this.f4757d = i12;
                charAt = charSequence.charAt(i12);
                this.f4758e = charAt;
                if (charAt == '&') {
                    return (byte) 12;
                }
            } while (charAt != ';');
            this.f4757d = i10;
            this.f4758e = ';';
            return (byte) 13;
        }

        private byte g() {
            char charAt;
            do {
                int i10 = this.f4757d;
                if (i10 < this.f4756c) {
                    CharSequence charSequence = this.f4754a;
                    this.f4757d = i10 + 1;
                    charAt = charSequence.charAt(i10);
                    this.f4758e = charAt;
                } else {
                    return (byte) 12;
                }
            } while (charAt != ';');
            return (byte) 12;
        }

        private byte h() {
            char charAt;
            int i10 = this.f4757d;
            while (true) {
                int i11 = this.f4757d;
                if (i11 <= 0) {
                    break;
                }
                CharSequence charSequence = this.f4754a;
                int i12 = i11 - 1;
                this.f4757d = i12;
                char charAt2 = charSequence.charAt(i12);
                this.f4758e = charAt2;
                if (charAt2 == '<') {
                    return (byte) 12;
                }
                if (charAt2 == '>') {
                    break;
                } else if (charAt2 == '\"' || charAt2 == '\'') {
                    do {
                        int i13 = this.f4757d;
                        if (i13 > 0) {
                            CharSequence charSequence2 = this.f4754a;
                            int i14 = i13 - 1;
                            this.f4757d = i14;
                            charAt = charSequence2.charAt(i14);
                            this.f4758e = charAt;
                        }
                    } while (charAt != charAt2);
                }
            }
            this.f4757d = i10;
            this.f4758e = '>';
            return (byte) 13;
        }

        private byte i() {
            char charAt;
            int i10 = this.f4757d;
            while (true) {
                int i11 = this.f4757d;
                if (i11 < this.f4756c) {
                    CharSequence charSequence = this.f4754a;
                    this.f4757d = i11 + 1;
                    char charAt2 = charSequence.charAt(i11);
                    this.f4758e = charAt2;
                    if (charAt2 == '>') {
                        return (byte) 12;
                    }
                    if (charAt2 == '\"' || charAt2 == '\'') {
                        do {
                            int i12 = this.f4757d;
                            if (i12 < this.f4756c) {
                                CharSequence charSequence2 = this.f4754a;
                                this.f4757d = i12 + 1;
                                charAt = charSequence2.charAt(i12);
                                this.f4758e = charAt;
                            }
                        } while (charAt != charAt2);
                    }
                } else {
                    this.f4757d = i10;
                    this.f4758e = '<';
                    return (byte) 13;
                }
            }
        }

        byte a() {
            char charAt = this.f4754a.charAt(this.f4757d - 1);
            this.f4758e = charAt;
            if (Character.isLowSurrogate(charAt)) {
                int codePointBefore = Character.codePointBefore(this.f4754a, this.f4757d);
                this.f4757d -= Character.charCount(codePointBefore);
                return Character.getDirectionality(codePointBefore);
            }
            this.f4757d--;
            byte c10 = c(this.f4758e);
            if (this.f4755b) {
                char c11 = this.f4758e;
                if (c11 == '>') {
                    return h();
                }
                if (c11 == ';') {
                    return f();
                }
                return c10;
            }
            return c10;
        }

        byte b() {
            char charAt = this.f4754a.charAt(this.f4757d);
            this.f4758e = charAt;
            if (Character.isHighSurrogate(charAt)) {
                int codePointAt = Character.codePointAt(this.f4754a, this.f4757d);
                this.f4757d += Character.charCount(codePointAt);
                return Character.getDirectionality(codePointAt);
            }
            this.f4757d++;
            byte c10 = c(this.f4758e);
            if (this.f4755b) {
                char c11 = this.f4758e;
                if (c11 == '<') {
                    return i();
                }
                if (c11 == '&') {
                    return g();
                }
                return c10;
            }
            return c10;
        }

        int d() {
            this.f4757d = 0;
            int i10 = 0;
            int i11 = 0;
            int i12 = 0;
            while (this.f4757d < this.f4756c && i10 == 0) {
                byte b10 = b();
                if (b10 != 0) {
                    if (b10 != 1 && b10 != 2) {
                        if (b10 != 9) {
                            switch (b10) {
                                case 14:
                                case 15:
                                    i12++;
                                    i11 = -1;
                                    break;
                                case 16:
                                case 17:
                                    i12++;
                                    i11 = 1;
                                    break;
                                case 18:
                                    i12--;
                                    i11 = 0;
                                    break;
                            }
                        }
                    } else if (i12 == 0) {
                        return 1;
                    }
                } else if (i12 == 0) {
                    return -1;
                }
                i10 = i12;
            }
            if (i10 == 0) {
                return 0;
            }
            if (i11 != 0) {
                return i11;
            }
            while (this.f4757d > 0) {
                switch (a()) {
                    case 14:
                    case 15:
                        if (i10 == i12) {
                            return -1;
                        }
                        break;
                    case 16:
                    case 17:
                        if (i10 == i12) {
                            return 1;
                        }
                        break;
                    case 18:
                        i12++;
                        continue;
                }
                i12--;
            }
            return 0;
        }

        int e() {
            this.f4757d = this.f4756c;
            int i10 = 0;
            while (true) {
                int i11 = i10;
                while (this.f4757d > 0) {
                    byte a10 = a();
                    if (a10 != 0) {
                        if (a10 != 1 && a10 != 2) {
                            if (a10 != 9) {
                                switch (a10) {
                                    case 14:
                                    case 15:
                                        if (i11 == i10) {
                                            return -1;
                                        }
                                        i10--;
                                        break;
                                    case 16:
                                    case 17:
                                        if (i11 == i10) {
                                            return 1;
                                        }
                                        i10--;
                                        break;
                                    case 18:
                                        i10++;
                                        break;
                                    default:
                                        if (i11 != 0) {
                                            break;
                                        } else {
                                            break;
                                        }
                                }
                            } else {
                                continue;
                            }
                        } else if (i10 == 0) {
                            return 1;
                        } else {
                            if (i11 == 0) {
                                break;
                            }
                        }
                    } else if (i10 == 0) {
                        return -1;
                    } else {
                        if (i11 == 0) {
                            break;
                        }
                    }
                }
                return 0;
            }
        }
    }

    static {
        t tVar = u.f4774c;
        f4742d = tVar;
        f4743e = Character.toString((char) 8206);
        f4744f = Character.toString((char) 8207);
        f4745g = new a(false, 2, tVar);
        f4746h = new a(true, 2, tVar);
    }

    a(boolean z10, int i10, t tVar) {
        this.f4747a = z10;
        this.f4748b = i10;
        this.f4749c = tVar;
    }

    private static int a(CharSequence charSequence) {
        return new b(charSequence, false).d();
    }

    private static int b(CharSequence charSequence) {
        return new b(charSequence, false).e();
    }

    public static a c() {
        return new C0056a().a();
    }

    static boolean e(Locale locale) {
        if (v.a(locale) == 1) {
            return true;
        }
        return false;
    }

    private String f(CharSequence charSequence, t tVar) {
        boolean a10 = tVar.a(charSequence, 0, charSequence.length());
        if (!this.f4747a && (a10 || b(charSequence) == 1)) {
            return f4743e;
        }
        if (this.f4747a) {
            if (!a10 || b(charSequence) == -1) {
                return f4744f;
            }
            return "";
        }
        return "";
    }

    private String g(CharSequence charSequence, t tVar) {
        boolean a10 = tVar.a(charSequence, 0, charSequence.length());
        if (!this.f4747a && (a10 || a(charSequence) == 1)) {
            return f4743e;
        }
        if (this.f4747a) {
            if (!a10 || a(charSequence) == -1) {
                return f4744f;
            }
            return "";
        }
        return "";
    }

    public boolean d() {
        if ((this.f4748b & 2) != 0) {
            return true;
        }
        return false;
    }

    public CharSequence h(CharSequence charSequence) {
        return i(charSequence, this.f4749c, true);
    }

    public CharSequence i(CharSequence charSequence, t tVar, boolean z10) {
        t tVar2;
        char c10;
        t tVar3;
        if (charSequence == null) {
            return null;
        }
        boolean a10 = tVar.a(charSequence, 0, charSequence.length());
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (d() && z10) {
            if (a10) {
                tVar3 = u.f4773b;
            } else {
                tVar3 = u.f4772a;
            }
            spannableStringBuilder.append((CharSequence) g(charSequence, tVar3));
        }
        if (a10 != this.f4747a) {
            if (a10) {
                c10 = 8235;
            } else {
                c10 = 8234;
            }
            spannableStringBuilder.append(c10);
            spannableStringBuilder.append(charSequence);
            spannableStringBuilder.append((char) 8236);
        } else {
            spannableStringBuilder.append(charSequence);
        }
        if (z10) {
            if (a10) {
                tVar2 = u.f4773b;
            } else {
                tVar2 = u.f4772a;
            }
            spannableStringBuilder.append((CharSequence) f(charSequence, tVar2));
        }
        return spannableStringBuilder;
    }

    public String j(String str) {
        return k(str, this.f4749c, true);
    }

    public String k(String str, t tVar, boolean z10) {
        if (str == null) {
            return null;
        }
        return i(str, tVar, z10).toString();
    }
}
