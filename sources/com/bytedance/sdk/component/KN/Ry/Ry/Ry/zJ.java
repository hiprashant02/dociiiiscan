package com.bytedance.sdk.component.KN.Ry.Ry.Ry;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import java.util.List;
/* loaded from: classes.dex */
public class zJ {
    public static void Ry(Context context, String str, ContentValues contentValues) {
        if (contentValues != null && !TextUtils.isEmpty(str)) {
            try {
                Ry.Ry(context).Ry().Ry(str, (String) null, contentValues);
            } catch (Throwable unused) {
            }
        }
    }

    public static void Ry(Context context, String str, List<com.bytedance.sdk.component.KN.Ry.LbE.Ry> list) {
        if (list != null && !TextUtils.isEmpty(str)) {
            try {
                Ry.Ry(context).Ry().Ry(str, (String) null, list);
            } catch (Throwable unused) {
            }
        }
    }

    public static int Ry(Context context, String str, String str2, String[] strArr) {
        if (TextUtils.isEmpty(str)) {
            return 0;
        }
        try {
            return Ry.Ry(context).Ry().Ry(str, str2, strArr);
        } catch (Throwable unused) {
            return 0;
        }
    }

    public static int Ry(Context context, String str, ContentValues contentValues, String str2, String[] strArr) {
        if (contentValues != null && !TextUtils.isEmpty(str)) {
            try {
                return Ry.Ry(context).Ry().Ry(str, contentValues, str2, strArr);
            } catch (Throwable unused) {
            }
        }
        return 0;
    }

    public static Cursor Ry(Context context, String str, String[] strArr, String str2, String[] strArr2, String str3, String str4, String str5) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            return Ry.Ry(context).Ry().Ry(str, strArr, str2, strArr2, null, null, str5);
        } catch (Throwable unused) {
            return null;
        }
    }

    public static void Ry(Context context, String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            Ry.Ry(context).Ry().Ry(Uri.decode(str));
        } catch (Throwable unused) {
        }
    }
}
