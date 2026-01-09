package ih;

import android.content.Context;
import android.text.TextUtils;
import java.lang.reflect.Field;
import java.util.ArrayList;
/* compiled from: GenericsUtil.java */
/* loaded from: classes2.dex */
public class a {
    public static String[] a(Context context) {
        Class f10 = f(context.getPackageName());
        if (f10 != null) {
            return b(context, f10.getFields());
        }
        return new String[0];
    }

    private static String[] b(Context context, Field[] fieldArr) {
        ArrayList arrayList = new ArrayList();
        for (Field field : fieldArr) {
            if (field.getName().contains("define_font_")) {
                arrayList.add(e(context, field.getName()));
            }
        }
        return (String[]) arrayList.toArray(new String[0]);
    }

    public static String[] c(Context context) {
        Class f10 = f(context.getPackageName());
        if (f10 != null) {
            return d(context, f10.getFields());
        }
        return new String[0];
    }

    private static String[] d(Context context, Field[] fieldArr) {
        ArrayList arrayList = new ArrayList();
        for (Field field : fieldArr) {
            if (field.getName().contains("define_processor_")) {
                arrayList.add(e(context, field.getName()));
            }
        }
        return (String[]) arrayList.toArray(new String[0]);
    }

    private static String e(Context context, String str) {
        int identifier = context.getResources().getIdentifier(str, "string", context.getPackageName());
        if (identifier == 0) {
            return "";
        }
        return context.getString(identifier);
    }

    private static Class f(String str) {
        do {
            try {
                return Class.forName(str + ".R$string");
            } catch (ClassNotFoundException unused) {
                if (str.contains(".")) {
                    str = str.substring(0, str.lastIndexOf(46));
                } else {
                    str = "";
                }
                if (TextUtils.isEmpty(str)) {
                    return null;
                }
            }
        } while (TextUtils.isEmpty(str));
        return null;
    }
}
