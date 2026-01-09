package com.bytedance.sdk.component.KN.Ry.Ry.Ry;

import android.content.ContentValues;
import android.content.Context;
import android.database.AbstractCursor;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.text.TextUtils;
import com.bytedance.sdk.component.KN.Ry.jC;
import java.util.List;
import org.json.JSONObject;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class tU {
    private C0193tU Ry;
    private Context tU;

    /* loaded from: classes.dex */
    private class Ry extends AbstractCursor {
        private Ry() {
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
    public tU(Context context) {
        try {
            this.tU = context.getApplicationContext();
            if (this.Ry == null) {
                this.Ry = new C0193tU();
            }
        } catch (Throwable unused) {
        }
    }

    public C0193tU Ry() {
        return this.Ry;
    }

    /* renamed from: com.bytedance.sdk.component.KN.Ry.Ry.Ry.tU$tU  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public class C0193tU {
        private volatile SQLiteDatabase tU = null;

        public C0193tU() {
        }

        private void Ry() {
            try {
                if (this.tU != null && this.tU.isOpen()) {
                    return;
                }
                synchronized (this) {
                    if (this.tU == null || !this.tU.isOpen()) {
                        this.tU = jC.ISU().LbE().Ry(jC.ISU().KN());
                        this.tU.setLockingEnabled(false);
                    }
                }
            } catch (Throwable th2) {
                if (tU()) {
                    throw th2;
                }
            }
        }

        private boolean tU() {
            SQLiteDatabase sQLiteDatabase = this.tU;
            if (sQLiteDatabase != null && sQLiteDatabase.inTransaction()) {
                return true;
            }
            return false;
        }

        public void Ry(String str) {
            try {
                Ry();
                this.tU.execSQL(str);
            } catch (Throwable th2) {
                if (tU()) {
                    throw th2;
                }
            }
        }

        public Cursor Ry(String str, String[] strArr, String str2, String[] strArr2, String str3, String str4, String str5) {
            try {
                Ry();
                return this.tU.query(str, strArr, str2, strArr2, str3, str4, str5);
            } catch (Throwable th2) {
                Ry ry = new Ry();
                if (tU()) {
                    throw th2;
                }
                return ry;
            }
        }

        public int Ry(String str, ContentValues contentValues, String str2, String[] strArr) {
            try {
                Ry();
                return this.tU.update(str, contentValues, str2, strArr);
            } catch (Exception e10) {
                if (tU()) {
                    throw e10;
                }
                return 0;
            }
        }

        public long Ry(String str, String str2, ContentValues contentValues) {
            try {
                Ry();
                return this.tU.insert(str, str2, contentValues);
            } catch (Exception e10) {
                if (tU()) {
                    throw e10;
                }
                return -1L;
            }
        }

        public synchronized void Ry(String str, String str2, List<com.bytedance.sdk.component.KN.Ry.LbE.Ry> list) {
            JSONObject ISU;
            try {
                Ry();
                this.tU.beginTransaction();
                ContentValues contentValues = new ContentValues();
                for (int i10 = 0; i10 < list.size(); i10++) {
                    com.bytedance.sdk.component.KN.Ry.LbE.Ry ry = list.get(i10);
                    if (ry != null && (ISU = ry.ISU()) != null) {
                        contentValues.put("id", ry.zJ());
                        String tU = jC.ISU().pjf().tU(ISU.toString());
                        if (!TextUtils.isEmpty(tU)) {
                            contentValues.put("value", tU);
                            contentValues.put("gen_time", Long.valueOf(System.currentTimeMillis()));
                            contentValues.put("retry", (Integer) 0);
                            contentValues.put("encrypt", (Integer) 1);
                            if (com.bytedance.sdk.component.KN.Ry.zJ.Ry.LbE() && ry.BOt() > 0 && (ry.LbE() == 0 || ry.LbE() == 3)) {
                                contentValues.put("channel", Integer.valueOf(ry.BOt()));
                            }
                            this.tU.insert(str, str2, contentValues);
                        }
                        contentValues.clear();
                    }
                }
                this.tU.setTransactionSuccessful();
                list.size();
                if (this.tU != null) {
                    this.tU.endTransaction();
                }
            } catch (Exception e10) {
                list.size();
                if (!tU()) {
                    if (this.tU != null) {
                        this.tU.endTransaction();
                    }
                } else {
                    throw e10;
                }
            }
        }

        public int Ry(String str, String str2, String[] strArr) {
            try {
                Ry();
                return this.tU.delete(str, str2, strArr);
            } catch (Exception e10) {
                if (tU()) {
                    throw e10;
                }
                return 0;
            }
        }
    }
}
