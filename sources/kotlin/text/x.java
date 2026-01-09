package kotlin.text;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
/* compiled from: Strings.kt */
/* loaded from: classes5.dex */
public class x extends u {

    /* compiled from: Sequences.kt */
    /* loaded from: classes5.dex */
    public static final class a implements qk.d<String> {

        /* renamed from: a */
        final /* synthetic */ CharSequence f48109a;

        public a(CharSequence charSequence) {
            this.f48109a = charSequence;
        }

        @Override // qk.d
        public Iterator<String> iterator() {
            return new g(this.f48109a);
        }
    }

    private static final List<String> A0(CharSequence charSequence, String str, boolean z10, int i10) {
        List<String> d10;
        boolean z11;
        x0(i10);
        int i11 = 0;
        int W = W(charSequence, str, 0, z10);
        if (W == -1 || i10 == 1) {
            d10 = yj.q.d(charSequence.toString());
            return d10;
        }
        if (i10 > 0) {
            z11 = true;
        } else {
            z11 = false;
        }
        int i12 = 10;
        if (z11) {
            i12 = ok.g.d(i10, 10);
        }
        ArrayList arrayList = new ArrayList(i12);
        do {
            arrayList.add(charSequence.subSequence(i11, W).toString());
            i11 = str.length() + W;
            if (z11 && arrayList.size() == i10 - 1) {
                break;
            }
            W = W(charSequence, str, i11, z10);
        } while (W != -1);
        arrayList.add(charSequence.subSequence(i11, charSequence.length()).toString());
        return arrayList;
    }

    public static /* synthetic */ List B0(CharSequence charSequence, char[] cArr, boolean z10, int i10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            z10 = false;
        }
        if ((i11 & 4) != 0) {
            i10 = 0;
        }
        return y0(charSequence, cArr, z10, i10);
    }

    public static /* synthetic */ List C0(CharSequence charSequence, String[] strArr, boolean z10, int i10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            z10 = false;
        }
        if ((i11 & 4) != 0) {
            i10 = 0;
        }
        return z0(charSequence, strArr, z10, i10);
    }

    public static final boolean D0(CharSequence charSequence, char c10, boolean z10) {
        kotlin.jvm.internal.r.g(charSequence, "<this>");
        if (charSequence.length() <= 0 || !d.d(charSequence.charAt(0), c10, z10)) {
            return false;
        }
        return true;
    }

    public static final boolean E0(CharSequence charSequence, CharSequence prefix, boolean z10) {
        boolean K;
        kotlin.jvm.internal.r.g(charSequence, "<this>");
        kotlin.jvm.internal.r.g(prefix, "prefix");
        if (!z10 && (charSequence instanceof String) && (prefix instanceof String)) {
            K = u.K((String) charSequence, (String) prefix, false, 2, null);
            return K;
        }
        return s0(charSequence, 0, prefix, 0, prefix.length(), z10);
    }

    public static /* synthetic */ boolean F0(CharSequence charSequence, char c10, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        return D0(charSequence, c10, z10);
    }

    public static /* synthetic */ boolean G0(CharSequence charSequence, CharSequence charSequence2, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        return E0(charSequence, charSequence2, z10);
    }

    public static final String H0(CharSequence charSequence, ok.d range) {
        kotlin.jvm.internal.r.g(charSequence, "<this>");
        kotlin.jvm.internal.r.g(range, "range");
        return charSequence.subSequence(range.j().intValue(), range.i().intValue() + 1).toString();
    }

    public static final String I0(String str, char c10, String missingDelimiterValue) {
        int Z;
        kotlin.jvm.internal.r.g(str, "<this>");
        kotlin.jvm.internal.r.g(missingDelimiterValue, "missingDelimiterValue");
        Z = Z(str, c10, 0, false, 6, null);
        if (Z != -1) {
            String substring = str.substring(Z + 1, str.length());
            kotlin.jvm.internal.r.f(substring, "substring(...)");
            return substring;
        }
        return missingDelimiterValue;
    }

    public static final String J0(String str, String delimiter, String missingDelimiterValue) {
        int a02;
        kotlin.jvm.internal.r.g(str, "<this>");
        kotlin.jvm.internal.r.g(delimiter, "delimiter");
        kotlin.jvm.internal.r.g(missingDelimiterValue, "missingDelimiterValue");
        a02 = a0(str, delimiter, 0, false, 6, null);
        if (a02 != -1) {
            String substring = str.substring(a02 + delimiter.length(), str.length());
            kotlin.jvm.internal.r.f(substring, "substring(...)");
            return substring;
        }
        return missingDelimiterValue;
    }

    public static /* synthetic */ String K0(String str, char c10, String str2, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str2 = str;
        }
        return I0(str, c10, str2);
    }

    public static /* synthetic */ String L0(String str, String str2, String str3, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str3 = str;
        }
        return J0(str, str2, str3);
    }

    public static final String M0(String str, char c10, String missingDelimiterValue) {
        int f02;
        kotlin.jvm.internal.r.g(str, "<this>");
        kotlin.jvm.internal.r.g(missingDelimiterValue, "missingDelimiterValue");
        f02 = f0(str, c10, 0, false, 6, null);
        if (f02 != -1) {
            String substring = str.substring(f02 + 1, str.length());
            kotlin.jvm.internal.r.f(substring, "substring(...)");
            return substring;
        }
        return missingDelimiterValue;
    }

    public static final boolean N(CharSequence charSequence, char c10, boolean z10) {
        int Z;
        kotlin.jvm.internal.r.g(charSequence, "<this>");
        Z = Z(charSequence, c10, 0, z10, 2, null);
        if (Z >= 0) {
            return true;
        }
        return false;
    }

    public static final String N0(String str, String delimiter, String missingDelimiterValue) {
        int g02;
        kotlin.jvm.internal.r.g(str, "<this>");
        kotlin.jvm.internal.r.g(delimiter, "delimiter");
        kotlin.jvm.internal.r.g(missingDelimiterValue, "missingDelimiterValue");
        g02 = g0(str, delimiter, 0, false, 6, null);
        if (g02 != -1) {
            String substring = str.substring(g02 + delimiter.length(), str.length());
            kotlin.jvm.internal.r.f(substring, "substring(...)");
            return substring;
        }
        return missingDelimiterValue;
    }

    public static boolean O(CharSequence charSequence, CharSequence other, boolean z10) {
        int a02;
        kotlin.jvm.internal.r.g(charSequence, "<this>");
        kotlin.jvm.internal.r.g(other, "other");
        if (other instanceof String) {
            a02 = a0(charSequence, (String) other, 0, z10, 2, null);
            if (a02 >= 0) {
                return true;
            }
        } else if (Y(charSequence, other, 0, charSequence.length(), z10, false, 16, null) >= 0) {
            return true;
        }
        return false;
    }

    public static /* synthetic */ String O0(String str, char c10, String str2, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str2 = str;
        }
        return M0(str, c10, str2);
    }

    public static /* synthetic */ boolean P(CharSequence charSequence, char c10, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        return N(charSequence, c10, z10);
    }

    public static /* synthetic */ String P0(String str, String str2, String str3, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str3 = str;
        }
        return N0(str, str2, str3);
    }

    public static /* synthetic */ boolean Q(CharSequence charSequence, CharSequence charSequence2, boolean z10, int i10, Object obj) {
        boolean O;
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        O = O(charSequence, charSequence2, z10);
        return O;
    }

    public static final String Q0(String str, char c10, String missingDelimiterValue) {
        int Z;
        kotlin.jvm.internal.r.g(str, "<this>");
        kotlin.jvm.internal.r.g(missingDelimiterValue, "missingDelimiterValue");
        Z = Z(str, c10, 0, false, 6, null);
        if (Z != -1) {
            String substring = str.substring(0, Z);
            kotlin.jvm.internal.r.f(substring, "substring(...)");
            return substring;
        }
        return missingDelimiterValue;
    }

    public static final boolean R(CharSequence charSequence, CharSequence suffix, boolean z10) {
        boolean w10;
        kotlin.jvm.internal.r.g(charSequence, "<this>");
        kotlin.jvm.internal.r.g(suffix, "suffix");
        if (!z10 && (charSequence instanceof String) && (suffix instanceof String)) {
            w10 = u.w((String) charSequence, (String) suffix, false, 2, null);
            return w10;
        }
        return s0(charSequence, charSequence.length() - suffix.length(), suffix, 0, suffix.length(), z10);
    }

    public static final String R0(String str, String delimiter, String missingDelimiterValue) {
        int a02;
        kotlin.jvm.internal.r.g(str, "<this>");
        kotlin.jvm.internal.r.g(delimiter, "delimiter");
        kotlin.jvm.internal.r.g(missingDelimiterValue, "missingDelimiterValue");
        a02 = a0(str, delimiter, 0, false, 6, null);
        if (a02 != -1) {
            String substring = str.substring(0, a02);
            kotlin.jvm.internal.r.f(substring, "substring(...)");
            return substring;
        }
        return missingDelimiterValue;
    }

    public static /* synthetic */ boolean S(CharSequence charSequence, CharSequence charSequence2, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        return R(charSequence, charSequence2, z10);
    }

    public static /* synthetic */ String S0(String str, char c10, String str2, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str2 = str;
        }
        return Q0(str, c10, str2);
    }

    private static final xj.o<Integer, String> T(CharSequence charSequence, Collection<String> collection, int i10, boolean z10, boolean z11) {
        int U;
        int d10;
        ok.b h10;
        Object obj;
        Object obj2;
        boolean A;
        int b10;
        Object Y;
        if (!z10 && collection.size() == 1) {
            Y = yj.z.Y(collection);
            String str = (String) Y;
            int a02 = !z11 ? a0(charSequence, str, i10, false, 4, null) : g0(charSequence, str, i10, false, 4, null);
            if (a02 < 0) {
                return null;
            }
            return xj.u.a(Integer.valueOf(a02), str);
        }
        if (!z11) {
            b10 = ok.g.b(i10, 0);
            h10 = new ok.d(b10, charSequence.length());
        } else {
            U = U(charSequence);
            d10 = ok.g.d(i10, U);
            h10 = ok.g.h(d10, 0);
        }
        if (charSequence instanceof String) {
            int b11 = h10.b();
            int c10 = h10.c();
            int d11 = h10.d();
            if ((d11 > 0 && b11 <= c10) || (d11 < 0 && c10 <= b11)) {
                while (true) {
                    Iterator<T> it2 = collection.iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            obj2 = it2.next();
                            String str2 = (String) obj2;
                            A = u.A(str2, 0, (String) charSequence, b11, str2.length(), z10);
                            if (A) {
                                break;
                            }
                        } else {
                            obj2 = null;
                            break;
                        }
                    }
                    String str3 = (String) obj2;
                    if (str3 != null) {
                        return xj.u.a(Integer.valueOf(b11), str3);
                    }
                    if (b11 == c10) {
                        break;
                    }
                    b11 += d11;
                }
            }
        } else {
            int b12 = h10.b();
            int c11 = h10.c();
            int d12 = h10.d();
            if ((d12 > 0 && b12 <= c11) || (d12 < 0 && c11 <= b12)) {
                while (true) {
                    Iterator<T> it3 = collection.iterator();
                    while (true) {
                        if (it3.hasNext()) {
                            obj = it3.next();
                            String str4 = (String) obj;
                            if (s0(str4, 0, charSequence, b12, str4.length(), z10)) {
                                break;
                            }
                        } else {
                            obj = null;
                            break;
                        }
                    }
                    String str5 = (String) obj;
                    if (str5 != null) {
                        return xj.u.a(Integer.valueOf(b12), str5);
                    }
                    if (b12 == c11) {
                        break;
                    }
                    b12 += d12;
                }
            }
        }
        return null;
    }

    public static /* synthetic */ String T0(String str, String str2, String str3, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str3 = str;
        }
        return R0(str, str2, str3);
    }

    public static int U(CharSequence charSequence) {
        kotlin.jvm.internal.r.g(charSequence, "<this>");
        return charSequence.length() - 1;
    }

    public static CharSequence U0(CharSequence charSequence) {
        int i10;
        kotlin.jvm.internal.r.g(charSequence, "<this>");
        int length = charSequence.length() - 1;
        int i11 = 0;
        boolean z10 = false;
        while (i11 <= length) {
            if (!z10) {
                i10 = i11;
            } else {
                i10 = length;
            }
            boolean c10 = c.c(charSequence.charAt(i10));
            if (!z10) {
                if (!c10) {
                    z10 = true;
                } else {
                    i11++;
                }
            } else if (!c10) {
                break;
            } else {
                length--;
            }
        }
        return charSequence.subSequence(i11, length + 1);
    }

    public static final int V(CharSequence charSequence, char c10, int i10, boolean z10) {
        kotlin.jvm.internal.r.g(charSequence, "<this>");
        if (!z10 && (charSequence instanceof String)) {
            return ((String) charSequence).indexOf(c10, i10);
        }
        return b0(charSequence, new char[]{c10}, i10, z10);
    }

    public static final int W(CharSequence charSequence, String string, int i10, boolean z10) {
        kotlin.jvm.internal.r.g(charSequence, "<this>");
        kotlin.jvm.internal.r.g(string, "string");
        if (!z10 && (charSequence instanceof String)) {
            return ((String) charSequence).indexOf(string, i10);
        }
        return Y(charSequence, string, i10, charSequence.length(), z10, false, 16, null);
    }

    private static final int X(CharSequence charSequence, CharSequence charSequence2, int i10, int i11, boolean z10, boolean z11) {
        int U;
        int d10;
        int b10;
        ok.b h10;
        boolean A;
        int b11;
        int d11;
        if (!z11) {
            b11 = ok.g.b(i10, 0);
            d11 = ok.g.d(i11, charSequence.length());
            h10 = new ok.d(b11, d11);
        } else {
            U = U(charSequence);
            d10 = ok.g.d(i10, U);
            b10 = ok.g.b(i11, 0);
            h10 = ok.g.h(d10, b10);
        }
        if ((charSequence instanceof String) && (charSequence2 instanceof String)) {
            int b12 = h10.b();
            int c10 = h10.c();
            int d12 = h10.d();
            if ((d12 <= 0 || b12 > c10) && (d12 >= 0 || c10 > b12)) {
                return -1;
            }
            while (true) {
                String str = (String) charSequence2;
                A = u.A(str, 0, (String) charSequence, b12, str.length(), z10);
                if (A) {
                    return b12;
                }
                if (b12 != c10) {
                    b12 += d12;
                } else {
                    return -1;
                }
            }
        } else {
            int b13 = h10.b();
            int c11 = h10.c();
            int d13 = h10.d();
            if ((d13 > 0 && b13 <= c11) || (d13 < 0 && c11 <= b13)) {
                while (!s0(charSequence2, 0, charSequence, b13, charSequence2.length(), z10)) {
                    if (b13 != c11) {
                        b13 += d13;
                    } else {
                        return -1;
                    }
                }
                return b13;
            }
            return -1;
        }
    }

    static /* synthetic */ int Y(CharSequence charSequence, CharSequence charSequence2, int i10, int i11, boolean z10, boolean z11, int i12, Object obj) {
        if ((i12 & 16) != 0) {
            z11 = false;
        }
        return X(charSequence, charSequence2, i10, i11, z10, z11);
    }

    public static /* synthetic */ int Z(CharSequence charSequence, char c10, int i10, boolean z10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            i10 = 0;
        }
        if ((i11 & 4) != 0) {
            z10 = false;
        }
        return V(charSequence, c10, i10, z10);
    }

    public static /* synthetic */ int a0(CharSequence charSequence, String str, int i10, boolean z10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            i10 = 0;
        }
        if ((i11 & 4) != 0) {
            z10 = false;
        }
        return W(charSequence, str, i10, z10);
    }

    public static final int b0(CharSequence charSequence, char[] chars, int i10, boolean z10) {
        int b10;
        int U;
        boolean z11;
        char I;
        kotlin.jvm.internal.r.g(charSequence, "<this>");
        kotlin.jvm.internal.r.g(chars, "chars");
        if (z10 || chars.length != 1 || !(charSequence instanceof String)) {
            b10 = ok.g.b(i10, 0);
            U = U(charSequence);
            if (b10 > U) {
                return -1;
            }
            while (true) {
                char charAt = charSequence.charAt(b10);
                int length = chars.length;
                int i11 = 0;
                while (true) {
                    if (i11 < length) {
                        if (d.d(chars[i11], charAt, z10)) {
                            z11 = true;
                            break;
                        }
                        i11++;
                    } else {
                        z11 = false;
                        break;
                    }
                }
                if (z11) {
                    return b10;
                }
                if (b10 != U) {
                    b10++;
                } else {
                    return -1;
                }
            }
        } else {
            I = yj.n.I(chars);
            return ((String) charSequence).indexOf(I, i10);
        }
    }

    public static boolean c0(CharSequence charSequence) {
        kotlin.jvm.internal.r.g(charSequence, "<this>");
        for (int i10 = 0; i10 < charSequence.length(); i10++) {
            if (!c.c(charSequence.charAt(i10))) {
                return false;
            }
        }
        return true;
    }

    public static final int d0(CharSequence charSequence, char c10, int i10, boolean z10) {
        kotlin.jvm.internal.r.g(charSequence, "<this>");
        if (!z10 && (charSequence instanceof String)) {
            return ((String) charSequence).lastIndexOf(c10, i10);
        }
        return h0(charSequence, new char[]{c10}, i10, z10);
    }

    public static final int e0(CharSequence charSequence, String string, int i10, boolean z10) {
        kotlin.jvm.internal.r.g(charSequence, "<this>");
        kotlin.jvm.internal.r.g(string, "string");
        if (!z10 && (charSequence instanceof String)) {
            return ((String) charSequence).lastIndexOf(string, i10);
        }
        return X(charSequence, string, i10, 0, z10, true);
    }

    public static /* synthetic */ int f0(CharSequence charSequence, char c10, int i10, boolean z10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            i10 = U(charSequence);
        }
        if ((i11 & 4) != 0) {
            z10 = false;
        }
        return d0(charSequence, c10, i10, z10);
    }

    public static /* synthetic */ int g0(CharSequence charSequence, String str, int i10, boolean z10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            i10 = U(charSequence);
        }
        if ((i11 & 4) != 0) {
            z10 = false;
        }
        return e0(charSequence, str, i10, z10);
    }

    public static final int h0(CharSequence charSequence, char[] chars, int i10, boolean z10) {
        int U;
        int d10;
        char I;
        kotlin.jvm.internal.r.g(charSequence, "<this>");
        kotlin.jvm.internal.r.g(chars, "chars");
        if (z10 || chars.length != 1 || !(charSequence instanceof String)) {
            U = U(charSequence);
            for (d10 = ok.g.d(i10, U); -1 < d10; d10--) {
                char charAt = charSequence.charAt(d10);
                int length = chars.length;
                boolean z11 = false;
                int i11 = 0;
                while (true) {
                    if (i11 >= length) {
                        break;
                    } else if (d.d(chars[i11], charAt, z10)) {
                        z11 = true;
                        break;
                    } else {
                        i11++;
                    }
                }
                if (z11) {
                    return d10;
                }
            }
            return -1;
        }
        I = yj.n.I(chars);
        return ((String) charSequence).lastIndexOf(I, i10);
    }

    public static final qk.d<String> i0(CharSequence charSequence) {
        kotlin.jvm.internal.r.g(charSequence, "<this>");
        return new a(charSequence);
    }

    public static final List<String> j0(CharSequence charSequence) {
        List<String> k10;
        kotlin.jvm.internal.r.g(charSequence, "<this>");
        k10 = qk.l.k(i0(charSequence));
        return k10;
    }

    public static final CharSequence k0(CharSequence charSequence, int i10, char c10) {
        kotlin.jvm.internal.r.g(charSequence, "<this>");
        if (i10 >= 0) {
            if (i10 <= charSequence.length()) {
                return charSequence.subSequence(0, charSequence.length());
            }
            StringBuilder sb2 = new StringBuilder(i10);
            int length = i10 - charSequence.length();
            int i11 = 1;
            if (1 <= length) {
                while (true) {
                    sb2.append(c10);
                    if (i11 == length) {
                        break;
                    }
                    i11++;
                }
            }
            sb2.append(charSequence);
            return sb2;
        }
        throw new IllegalArgumentException("Desired length " + i10 + " is less than zero.");
    }

    public static String l0(String str, int i10, char c10) {
        kotlin.jvm.internal.r.g(str, "<this>");
        return k0(str, i10, c10).toString();
    }

    private static final qk.d<ok.d> m0(CharSequence charSequence, char[] cArr, int i10, boolean z10, int i11) {
        x0(i11);
        return new f(charSequence, i10, i11, new v(cArr, z10));
    }

    private static final qk.d<ok.d> n0(CharSequence charSequence, String[] strArr, int i10, boolean z10, int i11) {
        List c10;
        x0(i11);
        c10 = yj.l.c(strArr);
        return new f(charSequence, i10, i11, new w(c10, z10));
    }

    static /* synthetic */ qk.d o0(CharSequence charSequence, char[] cArr, int i10, boolean z10, int i11, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            i10 = 0;
        }
        if ((i12 & 4) != 0) {
            z10 = false;
        }
        if ((i12 & 8) != 0) {
            i11 = 0;
        }
        return m0(charSequence, cArr, i10, z10, i11);
    }

    static /* synthetic */ qk.d p0(CharSequence charSequence, String[] strArr, int i10, boolean z10, int i11, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            i10 = 0;
        }
        if ((i12 & 4) != 0) {
            z10 = false;
        }
        if ((i12 & 8) != 0) {
            i11 = 0;
        }
        return n0(charSequence, strArr, i10, z10, i11);
    }

    public static final xj.o q0(char[] cArr, boolean z10, CharSequence DelimitedRangesSequence, int i10) {
        kotlin.jvm.internal.r.g(DelimitedRangesSequence, "$this$DelimitedRangesSequence");
        int b02 = b0(DelimitedRangesSequence, cArr, i10, z10);
        if (b02 < 0) {
            return null;
        }
        return xj.u.a(Integer.valueOf(b02), 1);
    }

    public static final xj.o r0(List list, boolean z10, CharSequence DelimitedRangesSequence, int i10) {
        kotlin.jvm.internal.r.g(DelimitedRangesSequence, "$this$DelimitedRangesSequence");
        xj.o<Integer, String> T = T(DelimitedRangesSequence, list, i10, z10, false);
        if (T != null) {
            return xj.u.a(T.c(), Integer.valueOf(T.d().length()));
        }
        return null;
    }

    public static final boolean s0(CharSequence charSequence, int i10, CharSequence other, int i11, int i12, boolean z10) {
        kotlin.jvm.internal.r.g(charSequence, "<this>");
        kotlin.jvm.internal.r.g(other, "other");
        if (i11 < 0 || i10 < 0 || i10 > charSequence.length() - i12 || i11 > other.length() - i12) {
            return false;
        }
        for (int i13 = 0; i13 < i12; i13++) {
            if (!d.d(charSequence.charAt(i10 + i13), other.charAt(i11 + i13), z10)) {
                return false;
            }
        }
        return true;
    }

    public static String t0(String str, CharSequence prefix) {
        kotlin.jvm.internal.r.g(str, "<this>");
        kotlin.jvm.internal.r.g(prefix, "prefix");
        if (G0(str, prefix, false, 2, null)) {
            String substring = str.substring(prefix.length());
            kotlin.jvm.internal.r.f(substring, "substring(...)");
            return substring;
        }
        return str;
    }

    public static String u0(String str, CharSequence suffix) {
        kotlin.jvm.internal.r.g(str, "<this>");
        kotlin.jvm.internal.r.g(suffix, "suffix");
        if (S(str, suffix, false, 2, null)) {
            String substring = str.substring(0, str.length() - suffix.length());
            kotlin.jvm.internal.r.f(substring, "substring(...)");
            return substring;
        }
        return str;
    }

    public static String v0(String str, CharSequence delimiter) {
        kotlin.jvm.internal.r.g(str, "<this>");
        kotlin.jvm.internal.r.g(delimiter, "delimiter");
        return w0(str, delimiter, delimiter);
    }

    public static final String w0(String str, CharSequence prefix, CharSequence suffix) {
        kotlin.jvm.internal.r.g(str, "<this>");
        kotlin.jvm.internal.r.g(prefix, "prefix");
        kotlin.jvm.internal.r.g(suffix, "suffix");
        if (str.length() >= prefix.length() + suffix.length() && G0(str, prefix, false, 2, null) && S(str, suffix, false, 2, null)) {
            String substring = str.substring(prefix.length(), str.length() - suffix.length());
            kotlin.jvm.internal.r.f(substring, "substring(...)");
            return substring;
        }
        return str;
    }

    public static final void x0(int i10) {
        boolean z10;
        if (i10 >= 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            return;
        }
        throw new IllegalArgumentException(("Limit must be non-negative, but was " + i10).toString());
    }

    public static final List<String> y0(CharSequence charSequence, char[] delimiters, boolean z10, int i10) {
        Iterable<ok.d> e10;
        int t10;
        kotlin.jvm.internal.r.g(charSequence, "<this>");
        kotlin.jvm.internal.r.g(delimiters, "delimiters");
        if (delimiters.length != 1) {
            e10 = qk.l.e(o0(charSequence, delimiters, 0, z10, i10, 2, null));
            t10 = yj.s.t(e10, 10);
            ArrayList arrayList = new ArrayList(t10);
            for (ok.d dVar : e10) {
                arrayList.add(H0(charSequence, dVar));
            }
            return arrayList;
        }
        return A0(charSequence, String.valueOf(delimiters[0]), z10, i10);
    }

    public static final List<String> z0(CharSequence charSequence, String[] delimiters, boolean z10, int i10) {
        Iterable<ok.d> e10;
        int t10;
        kotlin.jvm.internal.r.g(charSequence, "<this>");
        kotlin.jvm.internal.r.g(delimiters, "delimiters");
        boolean z11 = true;
        if (delimiters.length == 1) {
            String str = delimiters[0];
            if (str.length() != 0) {
                z11 = false;
            }
            if (!z11) {
                return A0(charSequence, str, z10, i10);
            }
        }
        e10 = qk.l.e(p0(charSequence, delimiters, 0, z10, i10, 2, null));
        t10 = yj.s.t(e10, 10);
        ArrayList arrayList = new ArrayList(t10);
        for (ok.d dVar : e10) {
            arrayList.add(H0(charSequence, dVar));
        }
        return arrayList;
    }
}
