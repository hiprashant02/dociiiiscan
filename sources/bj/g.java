package bj;

import com.microsoft.identity.common.java.eststelemetry.SchemaConstants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
/* compiled from: StringUtils.java */
/* loaded from: classes5.dex */
public class g {

    /* renamed from: a  reason: collision with root package name */
    private static Map<Character, String> f7717a;

    /* renamed from: b  reason: collision with root package name */
    public static final String f7718b;

    static {
        HashMap hashMap = new HashMap();
        f7717a = hashMap;
        hashMap.put('\'', "\\'");
        f7717a.put('\"', "\\\"");
        f7717a.put('\\', "\\\\");
        f7717a.put('/', "\\/");
        f7717a.put('\b', "\\b");
        f7717a.put('\n', "\\n");
        f7717a.put('\t', "\\t");
        f7717a.put('\f', "\\f");
        f7717a.put('\r', "\\r");
        f7718b = System.getProperty("line.separator");
    }

    public static List<String> a(String str) {
        if (b(str)) {
            String[] split = str.split(SchemaConstants.SEPARATOR_COMMA);
            ArrayList arrayList = new ArrayList();
            for (String str2 : split) {
                if (b(str2)) {
                    arrayList.add(str2);
                }
            }
            return a.l(arrayList);
        }
        return a.l(new ArrayList(0));
    }

    public static boolean b(String str) {
        if (str != null && str.trim().length() > 0) {
            return true;
        }
        return false;
    }

    public static boolean c(String... strArr) {
        if (strArr == null || strArr.length == 0) {
            return false;
        }
        for (String str : strArr) {
            if (d(str)) {
                return false;
            }
        }
        return true;
    }

    public static boolean d(String str) {
        return !b(str);
    }

    public static boolean e(String str) {
        if (d(str)) {
            return false;
        }
        int length = str.length();
        for (int i10 = 0; i10 < length; i10++) {
            if (!Character.isDigit(str.charAt(i10))) {
                return false;
            }
        }
        return true;
    }

    public static String f(List<String> list) {
        if (list != null) {
            StringBuilder sb2 = new StringBuilder();
            for (int i10 = 0; i10 < list.size(); i10++) {
                if (b(list.get(i10))) {
                    sb2.append(list.get(i10));
                    if (i10 < list.size() - 1) {
                        sb2.append(SchemaConstants.SEPARATOR_COMMA);
                    }
                }
            }
            return sb2.toString();
        }
        return null;
    }

    public static String g(String... strArr) {
        List asList;
        if (strArr == null) {
            asList = null;
        } else {
            asList = Arrays.asList(strArr);
        }
        return f(asList);
    }

    public static String h(List<? extends Number> list) {
        ArrayList arrayList;
        if (list != null) {
            arrayList = new ArrayList();
            for (Number number : list) {
                if (number != null) {
                    arrayList.add(number.toString());
                }
            }
        } else {
            arrayList = null;
        }
        return f(arrayList);
    }
}
