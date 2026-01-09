package com.bytedance.sdk.openadsdk.LbE.Ry;

import android.content.ContentValues;
import android.database.Cursor;
import android.net.Uri;
/* loaded from: classes.dex */
public class QlQ implements com.bytedance.sdk.openadsdk.multipro.Ry {
    private final com.bytedance.sdk.component.KN.Ry.tU.tU.tU Ry;

    public QlQ(com.bytedance.sdk.component.KN.Ry.tU.tU.tU tUVar) {
        this.Ry = tUVar;
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.Ry
    public String Ry() {
        com.bytedance.sdk.component.KN.Ry.tU.tU.tU tUVar = this.Ry;
        if (tUVar != null) {
            return tUVar.zJ();
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.Ry
    public String Ry(Uri uri) {
        com.bytedance.sdk.component.KN.Ry.tU.tU.tU tUVar = this.Ry;
        if (tUVar != null) {
            return tUVar.Ry(uri);
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.Ry
    public Cursor Ry(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        com.bytedance.sdk.component.KN.Ry.tU.tU.tU tUVar = this.Ry;
        if (tUVar != null) {
            return tUVar.Ry(uri, strArr, str, strArr2, str2);
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.Ry
    public Uri Ry(Uri uri, ContentValues contentValues) {
        com.bytedance.sdk.component.KN.Ry.tU.tU.tU tUVar = this.Ry;
        if (tUVar != null) {
            return tUVar.Ry(uri, contentValues);
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.Ry
    public int Ry(Uri uri, String str, String[] strArr) {
        com.bytedance.sdk.component.KN.Ry.tU.tU.tU tUVar = this.Ry;
        if (tUVar != null) {
            return tUVar.Ry(uri, str, strArr);
        }
        return 0;
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.Ry
    public int Ry(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        com.bytedance.sdk.component.KN.Ry.tU.tU.tU tUVar = this.Ry;
        if (tUVar != null) {
            return tUVar.Ry(uri, contentValues, str, strArr);
        }
        return 0;
    }
}
