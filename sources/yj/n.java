package yj;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Set;
/* compiled from: _Arrays.kt */
/* loaded from: classes5.dex */
public class n extends l {
    public static final int A(byte[] bArr, byte b10) {
        kotlin.jvm.internal.r.g(bArr, "<this>");
        int length = bArr.length;
        for (int i10 = 0; i10 < length; i10++) {
            if (b10 == bArr[i10]) {
                return i10;
            }
        }
        return -1;
    }

    public static final int B(int[] iArr, int i10) {
        kotlin.jvm.internal.r.g(iArr, "<this>");
        int length = iArr.length;
        for (int i11 = 0; i11 < length; i11++) {
            if (i10 == iArr[i11]) {
                return i11;
            }
        }
        return -1;
    }

    public static final int C(long[] jArr, long j10) {
        kotlin.jvm.internal.r.g(jArr, "<this>");
        int length = jArr.length;
        for (int i10 = 0; i10 < length; i10++) {
            if (j10 == jArr[i10]) {
                return i10;
            }
        }
        return -1;
    }

    public static <T> int D(T[] tArr, T t10) {
        kotlin.jvm.internal.r.g(tArr, "<this>");
        int i10 = 0;
        if (t10 == null) {
            int length = tArr.length;
            while (i10 < length) {
                if (tArr[i10] == null) {
                    return i10;
                }
                i10++;
            }
            return -1;
        }
        int length2 = tArr.length;
        while (i10 < length2) {
            if (kotlin.jvm.internal.r.b(t10, tArr[i10])) {
                return i10;
            }
            i10++;
        }
        return -1;
    }

    public static final int E(short[] sArr, short s10) {
        kotlin.jvm.internal.r.g(sArr, "<this>");
        int length = sArr.length;
        for (int i10 = 0; i10 < length; i10++) {
            if (s10 == sArr[i10]) {
                return i10;
            }
        }
        return -1;
    }

    public static final <T, A extends Appendable> A F(T[] tArr, A buffer, CharSequence separator, CharSequence prefix, CharSequence postfix, int i10, CharSequence truncated, jk.l<? super T, ? extends CharSequence> lVar) {
        kotlin.jvm.internal.r.g(tArr, "<this>");
        kotlin.jvm.internal.r.g(buffer, "buffer");
        kotlin.jvm.internal.r.g(separator, "separator");
        kotlin.jvm.internal.r.g(prefix, "prefix");
        kotlin.jvm.internal.r.g(postfix, "postfix");
        kotlin.jvm.internal.r.g(truncated, "truncated");
        buffer.append(prefix);
        int i11 = 0;
        for (T t10 : tArr) {
            i11++;
            if (i11 > 1) {
                buffer.append(separator);
            }
            if (i10 >= 0 && i11 > i10) {
                break;
            }
            kotlin.text.k.a(buffer, t10, lVar);
        }
        if (i10 >= 0 && i11 > i10) {
            buffer.append(truncated);
        }
        buffer.append(postfix);
        return buffer;
    }

    public static final <T> String G(T[] tArr, CharSequence separator, CharSequence prefix, CharSequence postfix, int i10, CharSequence truncated, jk.l<? super T, ? extends CharSequence> lVar) {
        kotlin.jvm.internal.r.g(tArr, "<this>");
        kotlin.jvm.internal.r.g(separator, "separator");
        kotlin.jvm.internal.r.g(prefix, "prefix");
        kotlin.jvm.internal.r.g(postfix, "postfix");
        kotlin.jvm.internal.r.g(truncated, "truncated");
        return ((StringBuilder) F(tArr, new StringBuilder(), separator, prefix, postfix, i10, truncated, lVar)).toString();
    }

    public static /* synthetic */ String H(Object[] objArr, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i10, CharSequence charSequence4, jk.l lVar, int i11, Object obj) {
        CharSequence charSequence5;
        if ((i11 & 1) != 0) {
            charSequence = ", ";
        }
        CharSequence charSequence6 = "";
        if ((i11 & 2) != 0) {
            charSequence5 = "";
        } else {
            charSequence5 = charSequence2;
        }
        if ((i11 & 4) == 0) {
            charSequence6 = charSequence3;
        }
        if ((i11 & 8) != 0) {
            i10 = -1;
        }
        int i12 = i10;
        if ((i11 & 16) != 0) {
            charSequence4 = "...";
        }
        CharSequence charSequence7 = charSequence4;
        if ((i11 & 32) != 0) {
            lVar = null;
        }
        return G(objArr, charSequence, charSequence5, charSequence6, i12, charSequence7, lVar);
    }

    public static char I(char[] cArr) {
        kotlin.jvm.internal.r.g(cArr, "<this>");
        int length = cArr.length;
        if (length != 0) {
            if (length == 1) {
                return cArr[0];
            }
            throw new IllegalArgumentException("Array has more than one element.");
        }
        throw new NoSuchElementException("Array is empty.");
    }

    public static <T> T J(T[] tArr) {
        kotlin.jvm.internal.r.g(tArr, "<this>");
        if (tArr.length == 1) {
            return tArr[0];
        }
        return null;
    }

    public static final <T, C extends Collection<? super T>> C K(T[] tArr, C destination) {
        kotlin.jvm.internal.r.g(tArr, "<this>");
        kotlin.jvm.internal.r.g(destination, "destination");
        for (T t10 : tArr) {
            destination.add(t10);
        }
        return destination;
    }

    public static <T> List<T> L(T[] tArr) {
        List<T> j10;
        List<T> d10;
        List<T> M;
        kotlin.jvm.internal.r.g(tArr, "<this>");
        int length = tArr.length;
        if (length == 0) {
            j10 = r.j();
            return j10;
        } else if (length != 1) {
            M = M(tArr);
            return M;
        } else {
            d10 = q.d(tArr[0]);
            return d10;
        }
    }

    public static <T> List<T> M(T[] tArr) {
        kotlin.jvm.internal.r.g(tArr, "<this>");
        return new ArrayList(r.g(tArr));
    }

    public static final <T> Set<T> N(T[] tArr) {
        Set<T> d10;
        Set<T> c10;
        int d11;
        kotlin.jvm.internal.r.g(tArr, "<this>");
        int length = tArr.length;
        if (length == 0) {
            d10 = r0.d();
            return d10;
        } else if (length != 1) {
            d11 = l0.d(tArr.length);
            return (Set) K(tArr, new LinkedHashSet(d11));
        } else {
            c10 = q0.c(tArr[0]);
            return c10;
        }
    }

    public static <T> Iterable<e0<T>> O(T[] tArr) {
        kotlin.jvm.internal.r.g(tArr, "<this>");
        return new f0(new m(tArr));
    }

    public static final Iterator P(Object[] objArr) {
        return kotlin.jvm.internal.b.a(objArr);
    }

    public static boolean q(byte[] bArr, byte b10) {
        kotlin.jvm.internal.r.g(bArr, "<this>");
        if (A(bArr, b10) >= 0) {
            return true;
        }
        return false;
    }

    public static boolean r(int[] iArr, int i10) {
        kotlin.jvm.internal.r.g(iArr, "<this>");
        if (B(iArr, i10) >= 0) {
            return true;
        }
        return false;
    }

    public static boolean s(long[] jArr, long j10) {
        kotlin.jvm.internal.r.g(jArr, "<this>");
        if (C(jArr, j10) >= 0) {
            return true;
        }
        return false;
    }

    public static final <T> boolean t(T[] tArr, T t10) {
        int D;
        kotlin.jvm.internal.r.g(tArr, "<this>");
        D = D(tArr, t10);
        if (D >= 0) {
            return true;
        }
        return false;
    }

    public static boolean u(short[] sArr, short s10) {
        kotlin.jvm.internal.r.g(sArr, "<this>");
        if (E(sArr, s10) >= 0) {
            return true;
        }
        return false;
    }

    public static <T> List<T> v(T[] tArr) {
        kotlin.jvm.internal.r.g(tArr, "<this>");
        return (List) w(tArr, new ArrayList());
    }

    public static final <C extends Collection<? super T>, T> C w(T[] tArr, C destination) {
        kotlin.jvm.internal.r.g(tArr, "<this>");
        kotlin.jvm.internal.r.g(destination, "destination");
        for (T t10 : tArr) {
            if (t10 != null) {
                destination.add(t10);
            }
        }
        return destination;
    }

    public static int x(long[] jArr) {
        kotlin.jvm.internal.r.g(jArr, "<this>");
        return jArr.length - 1;
    }

    public static <T> int y(T[] tArr) {
        kotlin.jvm.internal.r.g(tArr, "<this>");
        return tArr.length - 1;
    }

    public static <T> T z(T[] tArr, int i10) {
        kotlin.jvm.internal.r.g(tArr, "<this>");
        boolean z10 = false;
        if (i10 >= 0 && i10 < tArr.length) {
            z10 = true;
        }
        if (z10) {
            return tArr[i10];
        }
        return null;
    }
}
