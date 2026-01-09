package com.bytedance.sdk.openadsdk.multipro;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
/* loaded from: classes.dex */
public class QlQ implements Ry {
    private static volatile QlQ Ry;
    private static WeakReference<Context> tU;
    private static final List<Ry> zJ;

    static {
        List<Ry> synchronizedList = Collections.synchronizedList(new ArrayList());
        zJ = synchronizedList;
        synchronizedList.add(new com.bytedance.sdk.openadsdk.multipro.LbE.zJ());
        synchronizedList.add(new com.bytedance.sdk.openadsdk.multipro.Ry.tU());
        synchronizedList.add(new com.bytedance.sdk.openadsdk.multipro.zJ.Ry());
        synchronizedList.add(new com.bytedance.sdk.openadsdk.LbE.Ry.QlQ(new com.bytedance.sdk.component.KN.Ry.tU.tU.tU()));
        Iterator<Ry> it2 = synchronizedList.iterator();
        while (it2.hasNext()) {
            it2.next();
        }
    }

    private QlQ() {
    }

    private Ry tU(Uri uri) {
        if (uri == null || !zJ(uri)) {
            return null;
        }
        String[] split = uri.getPath().split("/");
        if (split.length < 2) {
            return null;
        }
        String str = split[1];
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        for (Ry ry : zJ) {
            if (str.equals(ry.Ry())) {
                return ry;
            }
        }
        return null;
    }

    private boolean zJ(Uri uri) {
        return true;
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.Ry
    public String Ry() {
        return "";
    }

    public static QlQ Ry(Context context) {
        if (context != null) {
            tU = new WeakReference<>(context.getApplicationContext());
        }
        if (Ry == null) {
            synchronized (QlQ.class) {
                if (Ry == null) {
                    Ry = new QlQ();
                }
            }
        }
        return Ry;
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.Ry
    public Cursor Ry(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        try {
            Ry tU2 = tU(uri);
            if (tU2 != null) {
                return tU2.Ry(uri, strArr, str, strArr2, str2);
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.Ry
    public String Ry(Uri uri) {
        try {
            Ry tU2 = tU(uri);
            if (tU2 != null) {
                return tU2.Ry(uri);
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.Ry
    public Uri Ry(Uri uri, ContentValues contentValues) {
        try {
            Ry tU2 = tU(uri);
            if (tU2 != null) {
                return tU2.Ry(uri, contentValues);
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.Ry
    public int Ry(Uri uri, String str, String[] strArr) {
        try {
            Ry tU2 = tU(uri);
            if (tU2 != null) {
                return tU2.Ry(uri, str, strArr);
            }
            return 0;
        } catch (Throwable unused) {
            return 0;
        }
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.Ry
    public int Ry(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        try {
            Ry tU2 = tU(uri);
            if (tU2 != null) {
                return tU2.Ry(uri, contentValues, str, strArr);
            }
            return 0;
        } catch (Throwable unused) {
            return 0;
        }
    }
}
