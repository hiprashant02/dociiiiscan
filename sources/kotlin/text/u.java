package kotlin.text;

import java.util.Comparator;
import kotlin.jvm.internal.j0;
/* compiled from: StringsJVM.kt */
/* loaded from: classes5.dex */
public class u extends t {
    public static boolean A(String str, int i10, String other, int i11, int i12, boolean z10) {
        kotlin.jvm.internal.r.g(str, "<this>");
        kotlin.jvm.internal.r.g(other, "other");
        if (!z10) {
            return str.regionMatches(i10, other, i11, i12);
        }
        return str.regionMatches(z10, i10, other, i11, i12);
    }

    public static /* synthetic */ boolean B(String str, int i10, String str2, int i11, int i12, boolean z10, int i13, Object obj) {
        boolean A;
        if ((i13 & 16) != 0) {
            z10 = false;
        }
        A = A(str, i10, str2, i11, i12, z10);
        return A;
    }

    public static String C(CharSequence charSequence, int i10) {
        boolean z10;
        kotlin.jvm.internal.r.g(charSequence, "<this>");
        int i11 = 1;
        if (i10 >= 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            if (i10 == 0) {
                return "";
            }
            if (i10 != 1) {
                int length = charSequence.length();
                if (length == 0) {
                    return "";
                }
                if (length != 1) {
                    StringBuilder sb2 = new StringBuilder(charSequence.length() * i10);
                    if (1 <= i10) {
                        while (true) {
                            sb2.append(charSequence);
                            if (i11 == i10) {
                                break;
                            }
                            i11++;
                        }
                    }
                    String sb3 = sb2.toString();
                    kotlin.jvm.internal.r.d(sb3);
                    return sb3;
                }
                char charAt = charSequence.charAt(0);
                char[] cArr = new char[i10];
                for (int i12 = 0; i12 < i10; i12++) {
                    cArr[i12] = charAt;
                }
                return new String(cArr);
            }
            return charSequence.toString();
        }
        throw new IllegalArgumentException(("Count 'n' must be non-negative, but was " + i10 + '.').toString());
    }

    public static final String D(String str, char c10, char c11, boolean z10) {
        kotlin.jvm.internal.r.g(str, "<this>");
        if (!z10) {
            String replace = str.replace(c10, c11);
            kotlin.jvm.internal.r.f(replace, "replace(...)");
            return replace;
        }
        StringBuilder sb2 = new StringBuilder(str.length());
        for (int i10 = 0; i10 < str.length(); i10++) {
            char charAt = str.charAt(i10);
            if (d.d(charAt, c10, z10)) {
                charAt = c11;
            }
            sb2.append(charAt);
        }
        return sb2.toString();
    }

    public static final String E(String str, String oldValue, String newValue, boolean z10) {
        int b10;
        kotlin.jvm.internal.r.g(str, "<this>");
        kotlin.jvm.internal.r.g(oldValue, "oldValue");
        kotlin.jvm.internal.r.g(newValue, "newValue");
        int i10 = 0;
        int W = x.W(str, oldValue, 0, z10);
        if (W < 0) {
            return str;
        }
        int length = oldValue.length();
        b10 = ok.g.b(length, 1);
        int length2 = (str.length() - length) + newValue.length();
        if (length2 >= 0) {
            StringBuilder sb2 = new StringBuilder(length2);
            do {
                sb2.append((CharSequence) str, i10, W);
                sb2.append(newValue);
                i10 = W + length;
                if (W >= str.length()) {
                    break;
                }
                W = x.W(str, oldValue, W + b10, z10);
            } while (W > 0);
            sb2.append((CharSequence) str, i10, str.length());
            String sb3 = sb2.toString();
            kotlin.jvm.internal.r.f(sb3, "toString(...)");
            return sb3;
        }
        throw new OutOfMemoryError();
    }

    public static /* synthetic */ String F(String str, char c10, char c11, boolean z10, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            z10 = false;
        }
        return D(str, c10, c11, z10);
    }

    public static /* synthetic */ String G(String str, String str2, String str3, boolean z10, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            z10 = false;
        }
        return E(str, str2, str3, z10);
    }

    public static boolean H(String str, String prefix, int i10, boolean z10) {
        boolean A;
        kotlin.jvm.internal.r.g(str, "<this>");
        kotlin.jvm.internal.r.g(prefix, "prefix");
        if (z10) {
            A = A(str, i10, prefix, 0, prefix.length(), z10);
            return A;
        }
        return str.startsWith(prefix, i10);
    }

    public static boolean I(String str, String prefix, boolean z10) {
        boolean A;
        kotlin.jvm.internal.r.g(str, "<this>");
        kotlin.jvm.internal.r.g(prefix, "prefix");
        if (z10) {
            A = A(str, 0, prefix, 0, prefix.length(), z10);
            return A;
        }
        return str.startsWith(prefix);
    }

    public static /* synthetic */ boolean J(String str, String str2, int i10, boolean z10, int i11, Object obj) {
        boolean H;
        if ((i11 & 4) != 0) {
            z10 = false;
        }
        H = H(str, str2, i10, z10);
        return H;
    }

    public static /* synthetic */ boolean K(String str, String str2, boolean z10, int i10, Object obj) {
        boolean I;
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        I = I(str, str2, z10);
        return I;
    }

    public static String t(char[] cArr) {
        kotlin.jvm.internal.r.g(cArr, "<this>");
        return new String(cArr);
    }

    public static String u(char[] cArr, int i10, int i11) {
        kotlin.jvm.internal.r.g(cArr, "<this>");
        yj.c.f55355a.a(i10, i11, cArr.length);
        return new String(cArr, i10, i11 - i10);
    }

    public static final boolean v(String str, String suffix, boolean z10) {
        boolean A;
        kotlin.jvm.internal.r.g(str, "<this>");
        kotlin.jvm.internal.r.g(suffix, "suffix");
        if (z10) {
            A = A(str, str.length() - suffix.length(), suffix, 0, suffix.length(), true);
            return A;
        }
        return str.endsWith(suffix);
    }

    public static /* synthetic */ boolean w(String str, String str2, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        return v(str, str2, z10);
    }

    public static boolean x(String str, String str2, boolean z10) {
        if (str == null) {
            if (str2 == null) {
                return true;
            }
            return false;
        } else if (!z10) {
            return str.equals(str2);
        } else {
            return str.equalsIgnoreCase(str2);
        }
    }

    public static /* synthetic */ boolean y(String str, String str2, boolean z10, int i10, Object obj) {
        boolean x10;
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        x10 = x(str, str2, z10);
        return x10;
    }

    public static Comparator<String> z(j0 j0Var) {
        kotlin.jvm.internal.r.g(j0Var, "<this>");
        Comparator<String> CASE_INSENSITIVE_ORDER = String.CASE_INSENSITIVE_ORDER;
        kotlin.jvm.internal.r.f(CASE_INSENSITIVE_ORDER, "CASE_INSENSITIVE_ORDER");
        return CASE_INSENSITIVE_ORDER;
    }
}
