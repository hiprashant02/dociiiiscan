package bj;

import com.microsoft.identity.common.java.cache.CacheKeyValueDelegate;
import com.zendesk.logger.Logger;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.StringTokenizer;
/* compiled from: LocaleUtil.java */
/* loaded from: classes5.dex */
public class d {

    /* renamed from: a  reason: collision with root package name */
    private static final String f7713a = "d";

    /* renamed from: b  reason: collision with root package name */
    private static final List<String> f7714b = Arrays.asList("he", "yi", "id");

    private static Locale a(String str, String str2) {
        try {
            Constructor declaredConstructor = Locale.class.getDeclaredConstructor(Boolean.TYPE, String.class, String.class);
            declaredConstructor.setAccessible(true);
            return (Locale) declaredConstructor.newInstance(Boolean.TRUE, str, str2);
        } catch (Exception e10) {
            Logger.d(f7713a, "Unable to create ISO-6390-Alpha3 per reflection", e10, new Object[0]);
            return null;
        }
    }

    private static Locale b(String str, String str2) {
        try {
            Method declaredMethod = Locale.class.getDeclaredMethod("createConstant", String.class, String.class);
            declaredMethod.setAccessible(true);
            return (Locale) declaredMethod.invoke(null, str, str2);
        } catch (Exception e10) {
            Logger.d(f7713a, "Unable to create ISO-6390-Alpha3 per reflection", e10, new Object[0]);
            return null;
        }
    }

    public static Locale c(String str) {
        boolean z10;
        String str2;
        Locale locale;
        String str3 = f7713a;
        Logger.b(str3, "Assuming Locale.getDefault()", new Object[0]);
        Locale locale2 = Locale.getDefault();
        if (g.b(str)) {
            StringTokenizer stringTokenizer = new StringTokenizer(str, CacheKeyValueDelegate.CACHE_VALUE_SEPARATOR);
            int countTokens = stringTokenizer.countTokens();
            int i10 = 2;
            if (countTokens != 1 && countTokens != 2) {
                z10 = false;
            } else {
                z10 = true;
            }
            if (z10) {
                if (countTokens != 1) {
                    i10 = 5;
                }
                if (i10 != str.length()) {
                    Logger.b(str3, "number of tokens is correct but the length of the locale string does not match the expected length", new Object[0]);
                    return locale2;
                }
                String nextToken = stringTokenizer.nextToken();
                if (stringTokenizer.hasMoreTokens()) {
                    str2 = stringTokenizer.nextToken();
                } else {
                    str2 = "";
                }
                String upperCase = str2.toUpperCase(Locale.US);
                if (f7714b.contains(nextToken)) {
                    Logger.b(str3, "New ISO-6390-Alpha3 locale detected trying to create new locale per reflection", new Object[0]);
                    locale = b(nextToken, upperCase);
                    if (locale == null) {
                        locale = a(nextToken, upperCase);
                    }
                    if (locale == null) {
                        locale = new Locale(nextToken, upperCase);
                    }
                } else {
                    locale = new Locale(nextToken, upperCase);
                }
                return locale;
            }
            Logger.k(str3, "Unexpected number of tokens, must be at least one and at most two", new Object[0]);
            return locale2;
        }
        return locale2;
    }

    public static String d(Locale locale) {
        if (locale != null) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(locale.getLanguage());
            if (g.b(locale.getCountry())) {
                sb2.append(CacheKeyValueDelegate.CACHE_VALUE_SEPARATOR);
                sb2.append(locale.getCountry().toLowerCase(Locale.US));
            }
            return sb2.toString();
        }
        return null;
    }
}
