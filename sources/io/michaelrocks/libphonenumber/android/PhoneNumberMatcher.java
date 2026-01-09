package io.michaelrocks.libphonenumber.android;

import com.ironsource.b9;
import com.microsoft.identity.common.java.eststelemetry.SchemaConstants;
import io.michaelrocks.libphonenumber.android.PhoneNumberUtil;
import io.michaelrocks.libphonenumber.android.Phonenumber$PhoneNumber;
import java.util.Iterator;
import java.util.regex.Pattern;
/* loaded from: classes5.dex */
final class PhoneNumberMatcher implements Iterator<Object> {

    /* renamed from: a  reason: collision with root package name */
    private static final Pattern f46604a;

    /* renamed from: f  reason: collision with root package name */
    private static final Pattern f46609f;

    /* renamed from: h  reason: collision with root package name */
    private static final Pattern f46611h;

    /* renamed from: b  reason: collision with root package name */
    private static final Pattern f46605b = Pattern.compile("\\d{1,5}-+\\d{1,5}\\s{0,4}\\(\\d{1,4}");

    /* renamed from: c  reason: collision with root package name */
    private static final Pattern f46606c = Pattern.compile("(?:(?:[0-3]?\\d/[01]?\\d)|(?:[01]?\\d/[0-3]?\\d))/(?:[12]\\d)?\\d{2}");

    /* renamed from: d  reason: collision with root package name */
    private static final Pattern f46607d = Pattern.compile("[12]\\d{3}[-/]?[01]\\d[-/]?[0-3]\\d +[0-2]\\d$");

    /* renamed from: e  reason: collision with root package name */
    private static final Pattern f46608e = Pattern.compile(":[0-5]\\d");

    /* renamed from: g  reason: collision with root package name */
    private static final Pattern[] f46610g = {Pattern.compile("/+(.*)"), Pattern.compile("(\\([^(]*)"), Pattern.compile("(?:\\p{Z}-|-\\p{Z})\\p{Z}*(.+)"), Pattern.compile("[‒-―－]\\p{Z}*(.+)"), Pattern.compile("\\.+\\p{Z}*([^.]+)"), Pattern.compile("\\p{Z}+(\\P{Z}+)")};

    /* loaded from: classes5.dex */
    private enum State {
        NOT_READY,
        READY,
        DONE
    }

    static {
        String str = "[^(\\[（［)\\]）］" + b9.i.f23668e;
        f46609f = Pattern.compile("(?:[(\\[（［])?(?:" + str + "+[)\\]）］])?" + str + "+(?:[(\\[（［" + b9.i.f23668e + str + "+[)\\]）］])" + d(0, 3) + str + "*");
        String d10 = d(0, 2);
        String d11 = d(0, 4);
        String d12 = d(0, 20);
        String str2 = "[-x‐-―−ー－-／  \u00ad\u200b\u2060\u3000()（）［］.\\[\\]/~⁓∼～]" + d11;
        String str3 = "\\p{Nd}" + d(1, 20);
        String str4 = b9.i.f23666d + ("(\\[（［+＋") + b9.i.f23668e;
        f46611h = Pattern.compile(str4);
        f46604a = Pattern.compile("(?:" + str4 + str2 + ")" + d10 + str3 + "(?:" + str2 + str3 + ")" + d12 + "(?:" + PhoneNumberUtil.A + ")?", 66);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean a(Phonenumber$PhoneNumber phonenumber$PhoneNumber, String str) {
        int indexOf;
        boolean z10;
        int indexOf2 = str.indexOf(47);
        if (indexOf2 < 0 || (indexOf = str.indexOf(47, indexOf2 + 1)) < 0) {
            return false;
        }
        if (phonenumber$PhoneNumber.d() != Phonenumber$PhoneNumber.CountryCodeSource.FROM_NUMBER_WITH_PLUS_SIGN && phonenumber$PhoneNumber.d() != Phonenumber$PhoneNumber.CountryCodeSource.FROM_NUMBER_WITHOUT_PLUS_SIGN) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (!z10 || !PhoneNumberUtil.Y(str.substring(0, indexOf2)).equals(Integer.toString(phonenumber$PhoneNumber.c()))) {
            return true;
        }
        return str.substring(indexOf + 1).contains("/");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean b(Phonenumber$PhoneNumber phonenumber$PhoneNumber, String str, PhoneNumberUtil phoneNumberUtil) {
        int i10 = 0;
        while (i10 < str.length() - 1) {
            char charAt = str.charAt(i10);
            if (charAt == 'x' || charAt == 'X') {
                int i11 = i10 + 1;
                char charAt2 = str.charAt(i11);
                if (charAt2 != 'x' && charAt2 != 'X') {
                    if (!PhoneNumberUtil.Y(str.substring(i10)).equals(phonenumber$PhoneNumber.e())) {
                        return false;
                    }
                } else if (phoneNumberUtil.H(phonenumber$PhoneNumber, str.substring(i11)) != PhoneNumberUtil.MatchType.NSN_MATCH) {
                    return false;
                } else {
                    i10 = i11;
                }
            }
            i10++;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean c(Phonenumber$PhoneNumber phonenumber$PhoneNumber, PhoneNumberUtil phoneNumberUtil) {
        k w10;
        if (phonenumber$PhoneNumber.d() != Phonenumber$PhoneNumber.CountryCodeSource.FROM_DEFAULT_COUNTRY || (w10 = phoneNumberUtil.w(phoneNumberUtil.B(phonenumber$PhoneNumber.c()))) == null) {
            return true;
        }
        j c10 = phoneNumberUtil.c(w10.y(), phoneNumberUtil.y(phonenumber$PhoneNumber));
        if (c10 == null || c10.c().length() <= 0 || c10.d() || PhoneNumberUtil.q(c10.c())) {
            return true;
        }
        return phoneNumberUtil.U(new StringBuilder(PhoneNumberUtil.Y(phonenumber$PhoneNumber.i())), w10, null);
    }

    private static String d(int i10, int i11) {
        if (i10 >= 0 && i11 > 0 && i11 >= i10) {
            return "{" + i10 + SchemaConstants.SEPARATOR_COMMA + i11 + "}";
        }
        throw new IllegalArgumentException();
    }
}
