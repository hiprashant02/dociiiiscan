package org.apache.harmony.awt.internal.nls;

import java.security.AccessController;
import java.security.PrivilegedAction;
import java.util.Locale;
import java.util.MissingResourceException;
import java.util.ResourceBundle;
/* loaded from: classes5.dex */
public class Messages {
    private static ResourceBundle bundle;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: org.apache.harmony.awt.internal.nls.Messages$1  reason: invalid class name */
    /* loaded from: classes5.dex */
    public class AnonymousClass1 implements PrivilegedAction<Object> {
        private final /* synthetic */ ClassLoader val$loader;
        private final /* synthetic */ Locale val$locale;
        private final /* synthetic */ String val$resource;

        AnonymousClass1(String str, Locale locale, ClassLoader classLoader) {
            this.val$resource = str;
            this.val$locale = locale;
            this.val$loader = classLoader;
        }

        @Override // java.security.PrivilegedAction
        public Object run() {
            String str = this.val$resource;
            Locale locale = this.val$locale;
            ClassLoader classLoader = this.val$loader;
            if (classLoader == null) {
                classLoader = ClassLoader.getSystemClassLoader();
            }
            return ResourceBundle.getBundle(str, locale, classLoader);
        }
    }

    static {
        try {
            bundle = setLocale(Locale.getDefault(), "org.apache.harmony.awt.internal.nls.messages");
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    public static String format(String str, Object[] objArr) {
        int length;
        StringBuilder sb2 = new StringBuilder(str.length() + (objArr.length * 20));
        int length2 = objArr.length;
        String[] strArr = new String[length2];
        int i10 = 0;
        for (int i11 = 0; i11 < objArr.length; i11++) {
            Object obj = objArr[i11];
            if (obj == null) {
                strArr[i11] = "<null>";
            } else {
                strArr[i11] = obj.toString();
            }
        }
        while (true) {
            int indexOf = str.indexOf(123, i10);
            if (indexOf < 0) {
                break;
            }
            if (indexOf != 0) {
                int i12 = indexOf - 1;
                if (str.charAt(i12) == '\\') {
                    if (indexOf != 1) {
                        sb2.append(str.substring(i10, i12));
                    }
                    sb2.append('{');
                    length = indexOf + 1;
                    i10 = length;
                }
            }
            if (indexOf > str.length() - 3) {
                sb2.append(str.substring(i10, str.length()));
                length = str.length();
            } else {
                int i13 = indexOf + 1;
                byte digit = (byte) Character.digit(str.charAt(i13), 10);
                if (digit >= 0 && str.charAt(indexOf + 2) == '}') {
                    sb2.append(str.substring(i10, indexOf));
                    if (digit >= length2) {
                        sb2.append("<missing argument>");
                    } else {
                        sb2.append(strArr[digit]);
                    }
                    length = indexOf + 3;
                } else {
                    sb2.append(str.substring(i10, i13));
                    i10 = i13;
                }
            }
            i10 = length;
        }
        if (i10 < str.length()) {
            sb2.append(str.substring(i10, str.length()));
        }
        return sb2.toString();
    }

    public static String getString(String str) {
        ResourceBundle resourceBundle = bundle;
        if (resourceBundle == null) {
            return str;
        }
        try {
            return resourceBundle.getString(str);
        } catch (MissingResourceException unused) {
            return "Missing message: " + str;
        }
    }

    public static ResourceBundle setLocale(Locale locale, String str) {
        try {
            return (ResourceBundle) AccessController.doPrivileged(new AnonymousClass1(str, locale, null));
        } catch (MissingResourceException unused) {
            return null;
        }
    }

    public static String getString(String str, Object obj) {
        return getString(str, new Object[]{obj});
    }

    public static String getString(String str, int i10) {
        return getString(str, new Object[]{Integer.toString(i10)});
    }

    public static String getString(String str, char c10) {
        return getString(str, new Object[]{String.valueOf(c10)});
    }

    public static String getString(String str, Object obj, Object obj2) {
        return getString(str, new Object[]{obj, obj2});
    }

    public static String getString(String str, Object[] objArr) {
        ResourceBundle resourceBundle = bundle;
        if (resourceBundle != null) {
            try {
                str = resourceBundle.getString(str);
            } catch (MissingResourceException unused) {
            }
        }
        return format(str, objArr);
    }
}
