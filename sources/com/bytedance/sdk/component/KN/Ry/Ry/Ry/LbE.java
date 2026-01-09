package com.bytedance.sdk.component.KN.Ry.Ry.Ry;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import com.bytedance.sdk.component.KN.Ry.jC;
import java.util.ArrayList;
import java.util.Iterator;
/* loaded from: classes.dex */
public class LbE extends SQLiteOpenHelper {
    final Context Ry;

    public LbE(Context context) {
        super(context, "ttadlog.db", (SQLiteDatabase.CursorFactory) null, 1);
        this.Ry = context;
    }

    private void Ry(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL(com.bytedance.sdk.component.KN.Ry.Ry.Ry.Ry.Ry.tU(jC.ISU().LbE().tU()));
        sQLiteDatabase.execSQL(com.bytedance.sdk.component.KN.Ry.Ry.Ry.Ry.LbE.zJ(jC.ISU().LbE().Ry()));
        sQLiteDatabase.execSQL(com.bytedance.sdk.component.KN.Ry.Ry.Ry.Ry.ISU.zJ(jC.ISU().LbE().LbE()));
        sQLiteDatabase.execSQL(com.bytedance.sdk.component.KN.Ry.Ry.Ry.Ry.KN.Ry(jC.ISU().LbE().QlQ()));
        sQLiteDatabase.execSQL(com.bytedance.sdk.component.KN.Ry.KN.KN.tU());
    }

    private void tU(SQLiteDatabase sQLiteDatabase) {
        ArrayList<String> zJ = zJ(sQLiteDatabase);
        if (zJ != null && zJ.size() > 0) {
            Iterator<String> it2 = zJ.iterator();
            while (it2.hasNext()) {
                sQLiteDatabase.execSQL(String.format("DROP TABLE IF EXISTS %s ;", it2.next()));
            }
        }
    }

    private ArrayList<String> zJ(SQLiteDatabase sQLiteDatabase) {
        ArrayList<String> arrayList = new ArrayList<>();
        try {
            Cursor rawQuery = sQLiteDatabase.rawQuery("select name from sqlite_master where type='table' order by name", null);
            if (rawQuery != null) {
                while (rawQuery.moveToNext()) {
                    String string = rawQuery.getString(0);
                    if (!string.equals("android_metadata") && !string.equals("sqlite_sequence")) {
                        arrayList.add(string);
                    }
                }
                rawQuery.close();
            }
        } catch (Exception unused) {
        }
        return arrayList;
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) {
        try {
            Ry(sQLiteDatabase);
        } catch (Throwable unused) {
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i10, int i11) {
        try {
            if (i10 > i11) {
                tU(sQLiteDatabase);
                Ry(sQLiteDatabase);
                return;
            }
            Ry(sQLiteDatabase);
        } catch (Throwable unused) {
        }
    }
}
