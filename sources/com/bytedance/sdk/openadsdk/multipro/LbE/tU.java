package com.bytedance.sdk.openadsdk.multipro.LbE;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.bytedance.sdk.component.tU;
import com.bytedance.sdk.component.utils.AC;
import com.bytedance.sdk.openadsdk.core.QM;
import java.lang.ref.SoftReference;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class tU {
    private static SoftReference<ConcurrentHashMap<String, Map<String, Object>>> Ry;

    public static SharedPreferences Ry(Context context, String str) {
        if (context == null) {
            return null;
        }
        try {
            return context.getSharedPreferences(Ry(str), 0);
        } catch (Throwable th2) {
            AC.Ry("SPMultiHelperImpl", "getSharedPreferences error ", th2.getMessage());
            return null;
        }
    }

    private static void tU(String str) {
        Map<String, Object> map;
        SoftReference<ConcurrentHashMap<String, Map<String, Object>>> softReference = Ry;
        if (softReference == null || softReference.get() == null || (map = Ry.get().get(Ry(str))) == null) {
            return;
        }
        map.clear();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Map<String, ?> zJ(Context context, String str) {
        SharedPreferences Ry2 = Ry(context, str);
        if (Ry2 == null) {
            return null;
        }
        return Ry2.getAll();
    }

    private static String Ry(String str) {
        return TextUtils.isEmpty(str) ? "sphelper_ttopenadsdk" : str;
    }

    private static Object Ry(String str, String str2) {
        ConcurrentHashMap<String, Map<String, Object>> concurrentHashMap;
        Map<String, Object> map;
        SoftReference<ConcurrentHashMap<String, Map<String, Object>>> softReference = Ry;
        if (softReference == null || (concurrentHashMap = softReference.get()) == null || (map = concurrentHashMap.get(Ry(str))) == null) {
            return null;
        }
        return map.get(str2);
    }

    private static Object tU(Context context, String str, String str2, String str3) {
        String Ry2 = Ry(str);
        if (Ry(context, Ry2, str2)) {
            if (str3.equalsIgnoreCase("string")) {
                return Ry.Ry(context, Ry2, str2, (String) null);
            }
            if (str3.equalsIgnoreCase("boolean")) {
                return Boolean.valueOf(Ry.Ry(context, Ry2, str2, false));
            }
            if (str3.equalsIgnoreCase("int")) {
                return Integer.valueOf(Ry.Ry(context, Ry2, str2, 0));
            }
            if (str3.equalsIgnoreCase("long")) {
                return Long.valueOf(Ry.Ry(context, Ry2, str2, 0L));
            }
            if (str3.equalsIgnoreCase("float")) {
                return Float.valueOf(Ry.Ry(context, Ry2, str2, 0.0f));
            }
            if (str3.equalsIgnoreCase("string_set")) {
                return Ry.Ry(context, Ry2, str2, (String) null);
            }
            return null;
        }
        return null;
    }

    private static void Ry(String str, String str2, Object obj) {
        SoftReference<ConcurrentHashMap<String, Map<String, Object>>> softReference = Ry;
        if (softReference == null || softReference.get() == null) {
            Ry = new SoftReference<>(new ConcurrentHashMap());
        }
        String Ry2 = Ry(str);
        ConcurrentHashMap<String, Map<String, Object>> concurrentHashMap = Ry.get();
        if (concurrentHashMap.get(Ry2) == null) {
            concurrentHashMap.put(Ry2, new HashMap());
        }
        concurrentHashMap.get(Ry2).put(str2, obj);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static synchronized <T> void Ry(Context context, String str, String str2, T t10) {
        synchronized (tU.class) {
            String Ry2 = Ry.Ry(str, str2);
            if (QM.ISU(Ry2)) {
                com.bytedance.sdk.component.tU Ry3 = com.bytedance.sdk.component.tU.Ry(context, Ry2);
                if (t10.equals(Ry(Ry2, str2))) {
                    return;
                }
                tU.zJ tU = Ry3.tU();
                Ry(tU, str2, (Object) t10);
                tU.apply();
                Ry(Ry2, str2, t10);
                return;
            }
            SharedPreferences Ry4 = Ry(context, Ry2);
            if (Ry4 == null) {
                return;
            }
            if (t10.equals(Ry(Ry2, str2))) {
                return;
            }
            SharedPreferences.Editor edit = Ry4.edit();
            Ry(edit, str2, t10);
            edit.apply();
            Ry(Ry2, str2, t10);
        }
    }

    public static void tU(Context context, String str, String str2) {
        try {
            String Ry2 = Ry.Ry(str, str2);
            if (QM.ISU(Ry2)) {
                com.bytedance.sdk.component.tU.Ry(context, Ry2).tU().remove(str2).apply();
                return;
            }
            SharedPreferences Ry3 = Ry(context, Ry2);
            if (Ry3 == null) {
                return;
            }
            SharedPreferences.Editor edit = Ry3.edit();
            edit.remove(str2);
            edit.apply();
            SoftReference<ConcurrentHashMap<String, Map<String, Object>>> softReference = Ry;
            if (softReference == null || softReference.get() == null) {
                return;
            }
            Map<String, Object> map = Ry.get().get(Ry(Ry2));
            if (map != null && map.size() != 0) {
                map.remove(str2);
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void tU(Context context, String str) {
        if (QM.ISU(str)) {
            com.bytedance.sdk.component.tU.Ry(context, str).tU().clear().apply();
            tU(str);
            return;
        }
        SharedPreferences Ry2 = Ry(context, str);
        if (Ry2 == null) {
            return;
        }
        SharedPreferences.Editor edit = Ry2.edit();
        edit.clear();
        edit.apply();
        tU(str);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public static <T> void Ry(SharedPreferences.Editor editor, String str, T t10) {
        if (t10 instanceof Integer) {
            editor.putInt(str, ((Integer) t10).intValue());
        }
        if (t10 instanceof Long) {
            editor.putLong(str, ((Long) t10).longValue());
        }
        if (t10 instanceof Float) {
            editor.putFloat(str, ((Float) t10).floatValue());
        }
        if (t10 instanceof Boolean) {
            editor.putBoolean(str, ((Boolean) t10).booleanValue());
        }
        if (t10 instanceof String) {
            editor.putString(str, (String) t10);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public static <T> void Ry(tU.zJ zJVar, String str, T t10) {
        if (t10 instanceof Integer) {
            zJVar.putInt(str, ((Integer) t10).intValue());
        }
        if (t10 instanceof Long) {
            zJVar.putLong(str, ((Long) t10).longValue());
        }
        if (t10 instanceof Float) {
            zJVar.putFloat(str, ((Float) t10).floatValue());
        }
        if (t10 instanceof Boolean) {
            zJVar.putBoolean(str, ((Boolean) t10).booleanValue());
        }
        if (t10 instanceof String) {
            zJVar.putString(str, (String) t10);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static String Ry(Context context, String str, String str2, String str3) {
        Object Ry2 = Ry(str, str2);
        if (Ry2 != null) {
            return String.valueOf(Ry2);
        }
        Object tU = tU(context, str, str2, str3);
        Ry(str, str2, tU);
        return String.valueOf(tU);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean Ry(Context context, String str, String str2) {
        String Ry2 = Ry.Ry(str, str2);
        if (QM.ISU(Ry2)) {
            return com.bytedance.sdk.component.tU.Ry(context, Ry2).Ry(str2);
        }
        SharedPreferences Ry3 = Ry(context, Ry2);
        return Ry3 != null && Ry3.contains(str2);
    }
}
