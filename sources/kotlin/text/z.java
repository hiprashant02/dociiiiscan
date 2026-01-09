package kotlin.text;

import java.util.NoSuchElementException;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: _Strings.kt */
/* loaded from: classes5.dex */
public class z extends y {
    public static String V0(String str, int i10) {
        boolean z10;
        int d10;
        kotlin.jvm.internal.r.g(str, "<this>");
        if (i10 >= 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            d10 = ok.g.d(i10, str.length());
            String substring = str.substring(d10);
            kotlin.jvm.internal.r.f(substring, "substring(...)");
            return substring;
        }
        throw new IllegalArgumentException(("Requested character count " + i10 + " is less than zero.").toString());
    }

    public static char W0(CharSequence charSequence) {
        boolean z10;
        int U;
        kotlin.jvm.internal.r.g(charSequence, "<this>");
        if (charSequence.length() == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (!z10) {
            U = x.U(charSequence);
            return charSequence.charAt(U);
        }
        throw new NoSuchElementException("Char sequence is empty.");
    }

    public static CharSequence X0(CharSequence charSequence) {
        kotlin.jvm.internal.r.g(charSequence, "<this>");
        return new StringBuilder(charSequence).reverse();
    }

    public static char Y0(CharSequence charSequence) {
        kotlin.jvm.internal.r.g(charSequence, "<this>");
        int length = charSequence.length();
        if (length != 0) {
            if (length == 1) {
                return charSequence.charAt(0);
            }
            throw new IllegalArgumentException("Char sequence has more than one element.");
        }
        throw new NoSuchElementException("Char sequence is empty.");
    }

    public static String Z0(String str, int i10) {
        boolean z10;
        int d10;
        kotlin.jvm.internal.r.g(str, "<this>");
        if (i10 >= 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            d10 = ok.g.d(i10, str.length());
            String substring = str.substring(0, d10);
            kotlin.jvm.internal.r.f(substring, "substring(...)");
            return substring;
        }
        throw new IllegalArgumentException(("Requested character count " + i10 + " is less than zero.").toString());
    }
}
