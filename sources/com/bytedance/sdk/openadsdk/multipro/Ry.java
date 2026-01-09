package com.bytedance.sdk.openadsdk.multipro;

import android.content.ContentValues;
import android.database.Cursor;
import android.net.Uri;
/* loaded from: classes.dex */
public interface Ry {
    int Ry(Uri uri, ContentValues contentValues, String str, String[] strArr);

    int Ry(Uri uri, String str, String[] strArr);

    Cursor Ry(Uri uri, String[] strArr, String str, String[] strArr2, String str2);

    Uri Ry(Uri uri, ContentValues contentValues);

    String Ry();

    String Ry(Uri uri);
}
