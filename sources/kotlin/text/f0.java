package kotlin.text;

import java.util.Locale;
/* compiled from: _OneToManyTitlecaseMappings.kt */
/* loaded from: classes5.dex */
public final class f0 {
    public static final String a(char c10) {
        String valueOf = String.valueOf(c10);
        kotlin.jvm.internal.r.e(valueOf, "null cannot be cast to non-null type java.lang.String");
        Locale locale = Locale.ROOT;
        String upperCase = valueOf.toUpperCase(locale);
        kotlin.jvm.internal.r.f(upperCase, "toUpperCase(...)");
        if (upperCase.length() > 1) {
            if (c10 != 329) {
                char charAt = upperCase.charAt(0);
                kotlin.jvm.internal.r.e(upperCase, "null cannot be cast to non-null type java.lang.String");
                String substring = upperCase.substring(1);
                kotlin.jvm.internal.r.f(substring, "substring(...)");
                kotlin.jvm.internal.r.e(substring, "null cannot be cast to non-null type java.lang.String");
                String lowerCase = substring.toLowerCase(locale);
                kotlin.jvm.internal.r.f(lowerCase, "toLowerCase(...)");
                return charAt + lowerCase;
            }
            return upperCase;
        }
        return String.valueOf(Character.toTitleCase(c10));
    }
}
