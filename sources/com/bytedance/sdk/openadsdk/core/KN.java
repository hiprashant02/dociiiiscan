package com.bytedance.sdk.openadsdk.core;

import android.content.ContentValues;
import android.content.Context;
import android.database.AbstractCursor;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import java.util.ArrayList;
import java.util.Iterator;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class KN {
    private static final Object zJ = new Object();
    private zJ Ry;
    private Context tU;

    /* loaded from: classes.dex */
    private class tU extends AbstractCursor {
        private tU() {
        }

        @Override // android.database.AbstractCursor, android.database.Cursor
        public String[] getColumnNames() {
            return new String[0];
        }

        @Override // android.database.AbstractCursor, android.database.Cursor
        public int getCount() {
            return 0;
        }

        @Override // android.database.AbstractCursor, android.database.Cursor
        public double getDouble(int i10) {
            return 0.0d;
        }

        @Override // android.database.AbstractCursor, android.database.Cursor
        public float getFloat(int i10) {
            return 0.0f;
        }

        @Override // android.database.AbstractCursor, android.database.Cursor
        public int getInt(int i10) {
            return 0;
        }

        @Override // android.database.AbstractCursor, android.database.Cursor
        public long getLong(int i10) {
            return 0L;
        }

        @Override // android.database.AbstractCursor, android.database.Cursor
        public short getShort(int i10) {
            return (short) 0;
        }

        @Override // android.database.AbstractCursor, android.database.Cursor
        public String getString(int i10) {
            return null;
        }

        @Override // android.database.AbstractCursor, android.database.Cursor
        public boolean isNull(int i10) {
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public KN(Context context) {
        Context applicationContext;
        try {
            if (context == null) {
                applicationContext = FtF.Ry();
            } else {
                applicationContext = context.getApplicationContext();
            }
            this.tU = applicationContext;
            if (this.Ry == null) {
                this.Ry = new zJ();
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Context zJ() {
        Context context = this.tU;
        if (context == null) {
            return FtF.Ry();
        }
        return context;
    }

    /* loaded from: classes.dex */
    public class zJ {
        private SQLiteDatabase tU = null;

        public zJ() {
        }

        private synchronized boolean KN() {
            SQLiteDatabase sQLiteDatabase = this.tU;
            if (sQLiteDatabase != null) {
                if (sQLiteDatabase.inTransaction()) {
                    return true;
                }
            }
            return false;
        }

        private synchronized void QlQ() {
            try {
                synchronized (KN.zJ) {
                    SQLiteDatabase sQLiteDatabase = this.tU;
                    if (sQLiteDatabase == null || !sQLiteDatabase.isOpen()) {
                        KN kn2 = KN.this;
                        SQLiteDatabase writableDatabase = new Ry(kn2.zJ()).getWritableDatabase();
                        this.tU = writableDatabase;
                        writableDatabase.setLockingEnabled(false);
                    }
                }
            } catch (Throwable th2) {
                com.bytedance.sdk.component.utils.AC.Ry("DBHelper", th2.getMessage());
                if (!KN()) {
                    return;
                }
                throw th2;
            }
        }

        public synchronized void LbE() {
            QlQ();
            SQLiteDatabase sQLiteDatabase = this.tU;
            if (sQLiteDatabase == null) {
                return;
            }
            sQLiteDatabase.endTransaction();
        }

        public SQLiteDatabase Ry() {
            QlQ();
            return this.tU;
        }

        public synchronized void tU() {
            QlQ();
            SQLiteDatabase sQLiteDatabase = this.tU;
            if (sQLiteDatabase == null) {
                return;
            }
            sQLiteDatabase.beginTransaction();
        }

        public synchronized void zJ() {
            QlQ();
            SQLiteDatabase sQLiteDatabase = this.tU;
            if (sQLiteDatabase == null) {
                return;
            }
            sQLiteDatabase.setTransactionSuccessful();
        }

        public synchronized void Ry(String str) {
            try {
                QlQ();
                this.tU.execSQL(str);
            } catch (Throwable th2) {
                if (KN()) {
                    throw th2;
                }
            }
        }

        public synchronized Cursor Ry(String str, String[] strArr, String str2, String[] strArr2, String str3, String str4, String str5) {
            Cursor cursor;
            try {
                QlQ();
                cursor = this.tU.query(str, strArr, str2, strArr2, str3, str4, str5);
            } catch (Throwable th2) {
                com.bytedance.sdk.component.utils.AC.Ry("DBHelper", th2.getMessage());
                tU tUVar = new tU();
                if (KN()) {
                    throw th2;
                }
                cursor = tUVar;
            }
            return cursor;
        }

        public synchronized int Ry(String str, ContentValues contentValues, String str2, String[] strArr) {
            int i10;
            try {
                QlQ();
                i10 = this.tU.update(str, contentValues, str2, strArr);
            } catch (Exception e10) {
                com.bytedance.sdk.component.utils.AC.Ry("DBHelper", e10.getMessage());
                if (KN()) {
                    throw e10;
                }
                i10 = 0;
            }
            return i10;
        }

        public synchronized long Ry(String str, String str2, ContentValues contentValues) {
            long j10;
            try {
                QlQ();
                j10 = this.tU.replace(str, str2, contentValues);
            } catch (Exception e10) {
                com.bytedance.sdk.component.utils.AC.Ry("DBHelper", e10.getMessage());
                if (KN()) {
                    throw e10;
                }
                j10 = -1;
            }
            return j10;
        }

        public synchronized int Ry(String str, String str2, String[] strArr) {
            int i10;
            try {
                QlQ();
                i10 = this.tU.delete(str, str2, strArr);
            } catch (Exception e10) {
                com.bytedance.sdk.component.utils.AC.Ry("DBHelper", e10.getMessage());
                if (KN()) {
                    throw e10;
                }
                i10 = 0;
            }
            return i10;
        }
    }

    public zJ Ry() {
        return this.Ry;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public class Ry extends SQLiteOpenHelper {
        final Context Ry;

        public Ry(Context context) {
            super(context, "ttopensdk.db", (SQLiteDatabase.CursorFactory) null, 11);
            this.Ry = context;
        }

        /* JADX WARN: Code restructure failed: missing block: B:13:0x002d, code lost:
            if (r1 != null) goto L23;
         */
        /* JADX WARN: Code restructure failed: missing block: B:19:0x0037, code lost:
            if (r1 != null) goto L23;
         */
        /* JADX WARN: Code restructure failed: missing block: B:20:0x0039, code lost:
            r1.close();
         */
        /* JADX WARN: Code restructure failed: missing block: B:21:0x003c, code lost:
            return r0;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        private java.util.ArrayList<java.lang.String> LbE(android.database.sqlite.SQLiteDatabase r4) {
            /*
                r3 = this;
                java.util.ArrayList r0 = new java.util.ArrayList
                r0.<init>()
                r1 = 0
                java.lang.String r2 = "select name from sqlite_master where type='table' order by name"
                android.database.Cursor r1 = r4.rawQuery(r2, r1)     // Catch: java.lang.Throwable -> L30 java.lang.Exception -> L37
                if (r1 == 0) goto L2d
            Le:
                boolean r4 = r1.moveToNext()     // Catch: java.lang.Throwable -> L30 java.lang.Exception -> L37
                if (r4 == 0) goto L2d
                r4 = 0
                java.lang.String r4 = r1.getString(r4)     // Catch: java.lang.Throwable -> L30 java.lang.Exception -> L37
                java.lang.String r2 = "android_metadata"
                boolean r2 = r4.equals(r2)     // Catch: java.lang.Throwable -> L30 java.lang.Exception -> L37
                if (r2 != 0) goto Le
                java.lang.String r2 = "sqlite_sequence"
                boolean r2 = r4.equals(r2)     // Catch: java.lang.Throwable -> L30 java.lang.Exception -> L37
                if (r2 != 0) goto Le
                r0.add(r4)     // Catch: java.lang.Throwable -> L30 java.lang.Exception -> L37
                goto Le
            L2d:
                if (r1 == 0) goto L3c
                goto L39
            L30:
                r4 = move-exception
                if (r1 == 0) goto L36
                r1.close()
            L36:
                throw r4
            L37:
                if (r1 == 0) goto L3c
            L39:
                r1.close()
            L3c:
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.KN.Ry.LbE(android.database.sqlite.SQLiteDatabase):java.util.ArrayList");
        }

        private void Ry(SQLiteDatabase sQLiteDatabase, Context context) {
            sQLiteDatabase.execSQL(com.bytedance.sdk.openadsdk.LbE.LbE.Ry());
            sQLiteDatabase.execSQL(com.bytedance.sdk.openadsdk.LbE.QM.zJ());
            sQLiteDatabase.execSQL(com.bytedance.sdk.openadsdk.LbE.fzd.Ry());
            sQLiteDatabase.execSQL(com.bytedance.sdk.openadsdk.LbE.yN.Ry());
            sQLiteDatabase.execSQL(com.bytedance.sdk.openadsdk.pIU.tU.Ry());
            sQLiteDatabase.execSQL(com.bytedance.sdk.openadsdk.LbE.pjf.zJ());
            sQLiteDatabase.execSQL(com.bytedance.sdk.component.adexpress.Ry.tU.tU.zJ());
            sQLiteDatabase.execSQL(com.bytedance.sdk.openadsdk.core.jOT.Ry.zJ.zJ());
            sQLiteDatabase.execSQL(com.bytedance.sdk.openadsdk.LbE.kj.Ry());
        }

        private void tU(SQLiteDatabase sQLiteDatabase) {
            sQLiteDatabase.execSQL(com.bytedance.sdk.openadsdk.core.jOT.Ry.zJ.LbE());
        }

        private void zJ(SQLiteDatabase sQLiteDatabase) {
            ArrayList<String> LbE = LbE(sQLiteDatabase);
            if (LbE != null && LbE.size() > 0) {
                Iterator<String> it2 = LbE.iterator();
                while (it2.hasNext()) {
                    sQLiteDatabase.execSQL(String.format("DROP TABLE IF EXISTS %s ;", it2.next()));
                }
            }
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onCreate(SQLiteDatabase sQLiteDatabase) {
            try {
                Ry(sQLiteDatabase, this.Ry);
            } catch (Throwable th2) {
                com.bytedance.sdk.component.utils.AC.Ry("DBHelper", th2.getMessage());
            }
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onDowngrade(SQLiteDatabase sQLiteDatabase, int i10, int i11) {
            if (i10 > i11) {
                try {
                    zJ(sQLiteDatabase);
                    Ry(sQLiteDatabase, KN.this.tU);
                } catch (Throwable th2) {
                    com.bytedance.sdk.component.utils.AC.tU(th2.getMessage());
                }
            }
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i10, int i11) {
            if (i10 > i11) {
                try {
                    zJ(sQLiteDatabase);
                } catch (Throwable unused) {
                }
            }
            Ry(sQLiteDatabase, KN.this.tU);
            switch (i10) {
                case 1:
                    Ry(sQLiteDatabase);
                    break;
                case 2:
                    sQLiteDatabase.execSQL("DROP TABLE IF EXISTS 'ad_video_info';");
                    Ry(sQLiteDatabase);
                    break;
                case 3:
                    sQLiteDatabase.execSQL(com.bytedance.sdk.openadsdk.LbE.fzd.Ry());
                    Ry(sQLiteDatabase);
                    break;
                case 4:
                    sQLiteDatabase.execSQL(com.bytedance.sdk.component.adexpress.Ry.tU.tU.zJ());
                    Ry(sQLiteDatabase);
                    break;
                case 5:
                    sQLiteDatabase.execSQL(com.bytedance.sdk.openadsdk.LbE.yN.Ry());
                    Ry(sQLiteDatabase);
                    break;
                case 6:
                    Ry(sQLiteDatabase);
                    break;
            }
            if (i10 < 11) {
                try {
                    tU(sQLiteDatabase);
                    com.bytedance.sdk.openadsdk.pIU.tU.Ry(sQLiteDatabase);
                } catch (Throwable th2) {
                    com.bytedance.sdk.component.utils.AC.Ry("DBHelper", th2.getMessage());
                }
            }
        }

        private void Ry(SQLiteDatabase sQLiteDatabase) {
            sQLiteDatabase.execSQL(com.bytedance.sdk.openadsdk.LbE.LbE.tU());
            sQLiteDatabase.execSQL(com.bytedance.sdk.openadsdk.LbE.QM.LbE());
            sQLiteDatabase.execSQL(com.bytedance.sdk.openadsdk.LbE.fzd.tU());
            sQLiteDatabase.execSQL(com.bytedance.sdk.openadsdk.LbE.yN.tU());
        }
    }
}
