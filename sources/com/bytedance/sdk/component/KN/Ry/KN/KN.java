package com.bytedance.sdk.component.KN.Ry.KN;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.text.TextUtils;
import com.microsoft.identity.common.java.AuthenticationConstants;
import java.util.LinkedList;
import java.util.List;
/* loaded from: classes.dex */
public class KN implements QlQ {
    private Context Ry;

    public KN(Context context) {
        this.Ry = context;
    }

    public static String tU() {
        return "CREATE TABLE IF NOT EXISTS trackurl (_id INTEGER PRIMARY KEY AUTOINCREMENT,id TEXT UNIQUE,url TEXT ,replaceholder INTEGER default 0, retry INTEGER default 0)";
    }

    @Override // com.bytedance.sdk.component.KN.Ry.KN.QlQ
    public List<LbE> Ry() {
        LinkedList linkedList = new LinkedList();
        Cursor Ry = com.bytedance.sdk.component.KN.Ry.Ry.Ry.zJ.Ry(this.Ry, "trackurl", null, null, null, null, null, null);
        if (Ry != null) {
            while (Ry.moveToNext()) {
                try {
                    try {
                        String string = Ry.getString(Ry.getColumnIndex("id"));
                        String string2 = Ry.getString(Ry.getColumnIndex("url"));
                        boolean z10 = Ry.getInt(Ry.getColumnIndex("replaceholder")) > 0;
                        int i10 = Ry.getInt(Ry.getColumnIndex("retry"));
                        int i11 = Ry.getInt(Ry.getColumnIndex("url_type"));
                        String string3 = Ry.getString(Ry.getColumnIndex("ad_id"));
                        String string4 = Ry.getString(Ry.getColumnIndex(AuthenticationConstants.OAuth2.ERROR_CODE));
                        String string5 = Ry.getString(Ry.getColumnIndex("error_msg"));
                        LbE lbE = new LbE(string, string2, z10, i11, string3);
                        lbE.Ry(i10);
                        if (!TextUtils.isEmpty(string4)) {
                            lbE.Ry(string4);
                        }
                        if (!TextUtils.isEmpty(string5)) {
                            lbE.tU(string5);
                        }
                        linkedList.add(lbE);
                    } catch (Throwable unused) {
                    }
                } finally {
                    Ry.close();
                }
            }
        }
        return linkedList;
    }

    @Override // com.bytedance.sdk.component.KN.Ry.KN.QlQ
    public void zJ(LbE lbE) {
        com.bytedance.sdk.component.KN.Ry.Ry.Ry.zJ.Ry(this.Ry, "trackurl", "id=?", new String[]{lbE.Ry()});
    }

    @Override // com.bytedance.sdk.component.KN.Ry.KN.QlQ
    public void tU(LbE lbE) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("id", lbE.Ry());
        contentValues.put("url", lbE.tU());
        contentValues.put("replaceholder", Integer.valueOf(lbE.zJ() ? 1 : 0));
        contentValues.put("retry", Integer.valueOf(lbE.LbE()));
        contentValues.put(AuthenticationConstants.OAuth2.ERROR_CODE, lbE.ISU());
        contentValues.put("error_msg", lbE.QM());
        contentValues.put("url_type", Integer.valueOf(lbE.QlQ()));
        contentValues.put("ad_id", lbE.KN());
        com.bytedance.sdk.component.KN.Ry.Ry.Ry.zJ.Ry(this.Ry, "trackurl", contentValues, "id=?", new String[]{lbE.Ry()});
    }

    @Override // com.bytedance.sdk.component.KN.Ry.KN.QlQ
    public LbE Ry(String str) {
        Cursor Ry = com.bytedance.sdk.component.KN.Ry.Ry.Ry.zJ.Ry(this.Ry, "trackurl", null, "id=?", new String[]{str}, null, null, null);
        if (Ry != null && Ry.moveToFirst()) {
            try {
                String string = Ry.getString(Ry.getColumnIndex("id"));
                String string2 = Ry.getString(Ry.getColumnIndex("url"));
                boolean z10 = Ry.getInt(Ry.getColumnIndex("replaceholder")) > 0;
                int i10 = Ry.getInt(Ry.getColumnIndex("retry"));
                int i11 = Ry.getInt(Ry.getColumnIndex("url_type"));
                String string3 = Ry.getString(Ry.getColumnIndex("ad_id"));
                String string4 = Ry.getString(Ry.getColumnIndex(AuthenticationConstants.OAuth2.ERROR_CODE));
                String string5 = Ry.getString(Ry.getColumnIndex("error_msg"));
                LbE lbE = new LbE(string, string2, z10, i11, string3);
                lbE.Ry(i10);
                if (!TextUtils.isEmpty(string4)) {
                    lbE.Ry(string4);
                }
                if (!TextUtils.isEmpty(string5)) {
                    lbE.tU(string5);
                }
                return lbE;
            } catch (Throwable th2) {
                try {
                    th2.getMessage();
                    Ry.close();
                    Ry = null;
                } finally {
                    Ry.close();
                }
            }
        }
        if (Ry != null) {
        }
        return null;
    }

    @Override // com.bytedance.sdk.component.KN.Ry.KN.QlQ
    public void Ry(LbE lbE) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("id", lbE.Ry());
        contentValues.put("url", lbE.tU());
        contentValues.put("replaceholder", Integer.valueOf(lbE.zJ() ? 1 : 0));
        contentValues.put("retry", Integer.valueOf(lbE.LbE()));
        contentValues.put("url_type", Integer.valueOf(lbE.QlQ()));
        contentValues.put("ad_id", lbE.KN());
        contentValues.put(AuthenticationConstants.OAuth2.ERROR_CODE, lbE.ISU());
        contentValues.put("error_msg", lbE.QM());
        com.bytedance.sdk.component.KN.Ry.Ry.Ry.zJ.Ry(this.Ry, "trackurl", contentValues);
    }
}
