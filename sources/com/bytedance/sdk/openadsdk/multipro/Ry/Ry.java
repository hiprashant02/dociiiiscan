package com.bytedance.sdk.openadsdk.multipro.Ry;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.sdk.component.KN.Ry.KN;
import com.bytedance.sdk.openadsdk.core.FtF;
import com.bytedance.sdk.openadsdk.core.QlQ;
import com.bytedance.sdk.openadsdk.multipro.LbE;
import com.bytedance.sdk.openadsdk.utils.xD;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
/* loaded from: classes.dex */
public class Ry {
    public static KN Ry;
    private static final ConcurrentHashMap<String, Object> tU = new ConcurrentHashMap<>();

    public static KN Ry(Context context) {
        if (context == null) {
            try {
                FtF.Ry();
            } catch (Throwable unused) {
                xD.jC("binder error");
            }
        }
        if (Ry == null) {
            if (com.bytedance.sdk.openadsdk.multipro.tU.zJ()) {
                Ry = KN.Ry.Ry(com.bytedance.sdk.openadsdk.multipro.aidl.Ry.Ry().Ry(5));
            } else {
                Ry = com.bytedance.sdk.openadsdk.multipro.aidl.Ry.KN.tU();
            }
        }
        return Ry;
    }

    private static String Ry() {
        return LbE.tU + "/t_db/ttopensdk.db/";
    }

    public static void Ry(Context context, String str, ContentValues contentValues) {
        if (contentValues == null || TextUtils.isEmpty(str)) {
            return;
        }
        synchronized (Ry(str)) {
            if (!com.bytedance.sdk.openadsdk.multipro.tU.zJ()) {
                QlQ.Ry(context).Ry().Ry(str, (String) null, contentValues);
                return;
            }
            KN Ry2 = Ry(context);
            if (Ry2 != null) {
                Ry2.Ry(Uri.parse(Ry() + str), contentValues);
            }
        }
    }

    public static int Ry(Context context, String str, String str2, String[] strArr) {
        if (TextUtils.isEmpty(str)) {
            return 0;
        }
        synchronized (Ry(str)) {
            if (!com.bytedance.sdk.openadsdk.multipro.tU.zJ()) {
                return QlQ.Ry(context).Ry().Ry(str, str2, strArr);
            }
            KN Ry2 = Ry(context);
            if (Ry2 != null) {
                return Ry2.Ry(Uri.parse(Ry() + str), str2, strArr);
            }
            return 0;
        }
    }

    public static int Ry(Context context, String str, ContentValues contentValues, String str2, String[] strArr) {
        if (contentValues != null && !TextUtils.isEmpty(str)) {
            synchronized (Ry(str)) {
                if (!com.bytedance.sdk.openadsdk.multipro.tU.zJ()) {
                    return QlQ.Ry(context).Ry().Ry(str, contentValues, str2, strArr);
                }
                KN Ry2 = Ry(context);
                if (Ry2 != null) {
                    return Ry2.Ry(Uri.parse(Ry() + str), contentValues, str2, strArr);
                }
            }
        }
        return 0;
    }

    public static Map<String, List<String>> Ry(Context context, String str, String[] strArr, String str2, String[] strArr2, String str3, String str4, String str5) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        synchronized (Ry(str)) {
            if (!com.bytedance.sdk.openadsdk.multipro.tU.zJ()) {
                return Ry(QlQ.Ry(context).Ry().Ry(str, strArr, str2, strArr2, str3, str4, str5));
            }
            KN Ry2 = Ry(context);
            if (Ry2 != null) {
                return Ry2.Ry(Uri.parse(Ry() + str), strArr, str2, strArr2, str5);
            }
            return null;
        }
    }

    public static Map<String, List<String>> Ry(Cursor cursor) {
        HashMap hashMap = new HashMap();
        if (cursor != null) {
            try {
                String[] columnNames = cursor.getColumnNames();
                while (cursor.getCount() > 0 && cursor.moveToNext()) {
                    for (String str : columnNames) {
                        if (!hashMap.containsKey(str)) {
                            hashMap.put(str, new LinkedList());
                        }
                        ((List) hashMap.get(str)).add(cursor.getString(cursor.getColumnIndex(str)));
                    }
                }
            } catch (Throwable unused) {
            }
            cursor.close();
        }
        return hashMap;
    }

    private static Object Ry(String str) {
        Object obj;
        ConcurrentHashMap<String, Object> concurrentHashMap = tU;
        Object obj2 = concurrentHashMap.get(str);
        if (obj2 == null) {
            synchronized (Ry.class) {
                obj = concurrentHashMap.get(str);
                if (obj == null) {
                    obj = new Object();
                    concurrentHashMap.put(str, obj);
                }
            }
            return obj;
        }
        return obj2;
    }
}
