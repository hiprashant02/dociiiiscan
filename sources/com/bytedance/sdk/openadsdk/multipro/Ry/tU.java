package com.bytedance.sdk.openadsdk.multipro.Ry;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.core.FtF;
import com.bytedance.sdk.openadsdk.core.QlQ;
/* loaded from: classes.dex */
public class tU implements com.bytedance.sdk.openadsdk.multipro.Ry {
    private static final Object tU = new Object();
    private Context Ry;

    private boolean tU(Uri uri) {
        return uri == null || TextUtils.isEmpty(uri.getPath());
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.Ry
    public String Ry() {
        return "t_db";
    }

    private Context tU() {
        Context context = this.Ry;
        return context == null ? FtF.Ry() : context;
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.Ry
    public Cursor Ry(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        synchronized (tU) {
            if (tU(uri)) {
                return null;
            }
            String[] split = uri.getPath().split("/");
            if (split != null && split.length >= 4) {
                String str3 = split[2];
                String str4 = split[3];
                if ("ttopensdk.db".equals(str3)) {
                    return QlQ.Ry(tU()).Ry().Ry(str4, strArr, str, strArr2, null, null, str2);
                }
                return null;
            }
            return null;
        }
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.Ry
    public String Ry(Uri uri) {
        synchronized (tU) {
            if (tU(uri)) {
                return null;
            }
            String[] split = uri.getPath().split("/");
            if (split != null && split.length >= 5) {
                String str = split[2];
                String str2 = split[4];
                if ("ttopensdk.db".equals(str)) {
                    if ("execSQL".equals(str2)) {
                        String queryParameter = uri.getQueryParameter("sql");
                        if (!TextUtils.isEmpty(queryParameter)) {
                            QlQ.Ry(tU()).Ry().Ry(Uri.decode(queryParameter));
                        }
                    } else if ("transactionBegin".equals(str2)) {
                        QlQ.Ry(tU()).Ry().tU();
                    } else if ("transactionSetSuccess".equals(str2)) {
                        QlQ.Ry(tU()).Ry().zJ();
                    } else if ("transactionEnd".equals(str2)) {
                        QlQ.Ry(tU()).Ry().LbE();
                    }
                }
                return null;
            }
            return null;
        }
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.Ry
    public Uri Ry(Uri uri, ContentValues contentValues) {
        synchronized (tU) {
            if (tU(uri)) {
                return null;
            }
            String[] split = uri.getPath().split("/");
            if (split != null && split.length >= 4) {
                String str = split[2];
                String str2 = split[3];
                if ("ttopensdk.db".equals(str)) {
                    QlQ.Ry(tU()).Ry().Ry(str2, (String) null, contentValues);
                }
                return null;
            }
            return null;
        }
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.Ry
    public int Ry(Uri uri, String str, String[] strArr) {
        synchronized (tU) {
            if (tU(uri)) {
                return 0;
            }
            String[] split = uri.getPath().split("/");
            if (split != null && split.length >= 4) {
                String str2 = split[2];
                String str3 = split[3];
                if ("ttopensdk.db".equals(str2)) {
                    return QlQ.Ry(tU()).Ry().Ry(str3, str, strArr);
                }
                return 0;
            }
            return 0;
        }
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.Ry
    public int Ry(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        synchronized (tU) {
            if (tU(uri)) {
                return 0;
            }
            String[] split = uri.getPath().split("/");
            if (split != null && split.length >= 4) {
                String str2 = split[2];
                String str3 = split[3];
                if ("ttopensdk.db".equals(str2)) {
                    return QlQ.Ry(tU()).Ry().Ry(str3, contentValues, str, strArr);
                }
                return 0;
            }
            return 0;
        }
    }
}
