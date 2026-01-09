package com.bytedance.sdk.openadsdk.multipro.LbE;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.net.Uri;
import com.bytedance.sdk.openadsdk.core.FtF;
import java.util.Map;
/* loaded from: classes.dex */
public class zJ implements com.bytedance.sdk.openadsdk.multipro.Ry {
    private Context Ry;

    private Context tU() {
        Context context = this.Ry;
        if (context == null) {
            return FtF.Ry();
        }
        return context;
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.Ry
    public String Ry() {
        return "t_sp";
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.Ry
    public Cursor Ry(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        Map<String, ?> zJ;
        if (!uri.getPath().split("/")[2].equals("get_all") || (zJ = tU.zJ(tU(), uri.getQueryParameter("sp_file_name"))) == null) {
            return null;
        }
        MatrixCursor matrixCursor = new MatrixCursor(new String[]{"cursor_name", "cursor_type", "cursor_value"});
        for (String str3 : zJ.keySet()) {
            Object[] objArr = new Object[3];
            objArr[0] = str3;
            Object obj = zJ.get(str3);
            objArr[2] = obj;
            if (obj instanceof Boolean) {
                objArr[1] = "boolean";
            } else if (obj instanceof String) {
                objArr[1] = "string";
            } else if (obj instanceof Integer) {
                objArr[1] = "int";
            } else if (obj instanceof Long) {
                objArr[1] = "long";
            } else if (obj instanceof Float) {
                objArr[1] = "float";
            }
            matrixCursor.addRow(objArr);
        }
        return matrixCursor;
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.Ry
    public String Ry(Uri uri) {
        String[] split = uri.getPath().split("/");
        String str = split[2];
        String str2 = split[3];
        if (str.equals("contain")) {
            return String.valueOf(tU.Ry(FtF.Ry(), uri.getQueryParameter("sp_file_name"), str2));
        }
        return tU.Ry(tU(), uri.getQueryParameter("sp_file_name"), str2, str);
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.Ry
    public Uri Ry(Uri uri, ContentValues contentValues) {
        if (contentValues == null) {
            return null;
        }
        String str = uri.getPath().split("/")[3];
        Object obj = contentValues.get("value");
        if (obj != null) {
            tU.Ry(tU(), uri.getQueryParameter("sp_file_name"), str, obj);
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.Ry
    public int Ry(Uri uri, String str, String[] strArr) {
        String[] split = uri.getPath().split("/");
        if (split[2].equals("clean")) {
            tU.tU(tU(), uri.getQueryParameter("sp_file_name"));
            return 0;
        }
        String str2 = split[3];
        if (tU.Ry(tU(), uri.getQueryParameter("sp_file_name"), str2)) {
            tU.tU(tU(), uri.getQueryParameter("sp_file_name"), str2);
        }
        return 0;
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.Ry
    public int Ry(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        if (contentValues == null) {
            return 0;
        }
        Ry(uri, contentValues);
        return 0;
    }
}
