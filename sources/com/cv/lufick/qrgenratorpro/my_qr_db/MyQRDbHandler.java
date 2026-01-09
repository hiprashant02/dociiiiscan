package com.cv.lufick.qrgenratorpro.my_qr_db;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import com.cv.lufick.common.helper.c;
import com.cv.lufick.common.helper.w4;
import com.cv.lufick.qrgenratorpro.my_qr_db.QRContract;
import com.microsoft.identity.common.java.authscheme.TokenAuthenticationScheme;
import java.util.ArrayList;
import java.util.Iterator;
/* loaded from: classes2.dex */
public class MyQRDbHandler extends SQLiteOpenHelper {
    private static MyQRDbHandler myQRDbHandler;

    public MyQRDbHandler(Context context, String str, SQLiteDatabase.CursorFactory cursorFactory, int i10) {
        super(context, str, cursorFactory, i10);
    }

    private SQLiteDatabase getDatabase() {
        return getWritableDatabase();
    }

    public static synchronized MyQRDbHandler getInstance() {
        synchronized (MyQRDbHandler.class) {
            synchronized (MyQRDbHandler.class) {
                if (myQRDbHandler == null) {
                    myQRDbHandler = new MyQRDbHandler(c.d(), QRContract.TABLE_NAME, null, 7);
                }
            }
            return myQRDbHandler;
        }
        return myQRDbHandler;
    }

    private MyQRData getQRModel(Cursor cursor) {
        MyQRData myQRData = new MyQRData();
        myQRData.setQrNo(cursor.getLong(cursor.getColumnIndex(QRContract.Columns._ID)));
        myQRData.setQrTypeTitle(cursor.getString(cursor.getColumnIndex(QRContract.Columns.QR_TYPE_TITLE)));
        myQRData.setQrContent(cursor.getString(cursor.getColumnIndex(QRContract.Columns.QR_CONTENT)));
        myQRData.setQrImagePath(cursor.getString(cursor.getColumnIndex(QRContract.Columns.QR_IMAGE_PATH)));
        myQRData.setImgCreatedTime(cursor.getLong(cursor.getColumnIndex(QRContract.Columns.QR_CREATED_TIME)));
        myQRData.setQRName(cursor.getString(cursor.getColumnIndex(QRContract.Columns.QR_NAME)));
        myQRData.setQrTrashedDate(cursor.getString(cursor.getColumnIndex(QRContract.Columns.QR_TRASHED_DATE)));
        myQRData.setIsQrTrashed(cursor.getInt(cursor.getColumnIndex(QRContract.Columns.QR_IS_TRASHED)));
        return myQRData;
    }

    public long addMyQR(MyQRData myQRData) {
        ContentValues contentValues = new ContentValues();
        contentValues.put(QRContract.Columns.QR_TYPE_TITLE, myQRData.getQrTypeTitle());
        contentValues.put(QRContract.Columns.QR_CONTENT, myQRData.getQrContent());
        contentValues.put(QRContract.Columns.QR_IMAGE_PATH, myQRData.getQrImagePath());
        contentValues.put(QRContract.Columns.QR_CREATED_TIME, Long.valueOf(myQRData.getImgCreatedTime()));
        long insert = getDatabase().insert(QRContract.TABLE_NAME, null, contentValues);
        getDatabase().close();
        return insert;
    }

    public boolean checkIfFilePathExist(String str) {
        return getDatabase().rawQuery("SELECT * FROM MyQRCodes WHERE QR_IMAGE_PATH=?", new String[]{str}).moveToFirst();
    }

    public void createColumnIfNotExit(SQLiteDatabase sQLiteDatabase, String str, String str2, String str3) {
        if (!existsRenameColumnInTable(sQLiteDatabase, str, str2)) {
            sQLiteDatabase.execSQL("ALTER TABLE " + str + " ADD COLUMN " + str2 + TokenAuthenticationScheme.SCHEME_DELIMITER + str3);
        }
    }

    public int deleteMyQR(long j10) {
        int delete = getDatabase().delete(QRContract.TABLE_NAME, "_id=?", new String[]{String.valueOf(j10)});
        getDatabase().close();
        return delete;
    }

    public boolean existsRenameColumnInTable(SQLiteDatabase sQLiteDatabase, String str, String str2) {
        boolean z10 = false;
        Cursor cursor = null;
        try {
            cursor = sQLiteDatabase.rawQuery("SELECT * FROM " + str, null);
            if (cursor.getColumnIndex(str2) != -1) {
                z10 = true;
            }
            try {
                cursor.close();
            } catch (Exception unused) {
            }
            return z10;
        } catch (Exception unused2) {
            if (cursor != null) {
                try {
                    cursor.close();
                } catch (Exception unused3) {
                }
            }
            return false;
        } catch (Throwable th2) {
            if (cursor != null) {
                try {
                    cursor.close();
                } catch (Exception unused4) {
                }
            }
            throw th2;
        }
    }

    public ArrayList<MyQRData> getAllMyQR(int i10) {
        SQLiteDatabase readableDatabase = getReadableDatabase();
        ArrayList<MyQRData> arrayList = new ArrayList<>();
        Cursor rawQuery = readableDatabase.rawQuery("SELECT * FROM MyQRCodes WHERE QR_IS_TRASHED= " + i10, null);
        if (rawQuery.moveToFirst()) {
            do {
                arrayList.add(getQRModel(rawQuery));
            } while (rawQuery.moveToNext());
            return arrayList;
        }
        return arrayList;
    }

    public ArrayList<MyQRData> getMyQRSearchModel(ArrayList<MyQRData> arrayList, String str) {
        ArrayList<MyQRData> arrayList2 = new ArrayList<>();
        String[] E1 = w4.E1(str);
        Iterator<MyQRData> it2 = arrayList.iterator();
        while (it2.hasNext()) {
            MyQRData next = it2.next();
            if (E1 != null && E1.length > 0) {
                int length = E1.length;
                int i10 = 0;
                while (true) {
                    if (i10 < length) {
                        if (w4.s(next.getQrContent(), E1[i10])) {
                            arrayList2.add(next);
                            break;
                        }
                        i10++;
                    }
                }
            } else {
                arrayList2.add(next);
            }
        }
        return arrayList2;
    }

    public ArrayList<MyQRData> getTrashedQRDataForSearchEngine(String str) {
        return getMyQRSearchModel(getInstance().getAllMyQR(1), str);
    }

    public synchronized void moveToTrashMYQR(long j10) {
        ContentValues contentValues = new ContentValues();
        contentValues.put(QRContract.Columns.QR_IS_TRASHED, (Integer) 1);
        contentValues.put(QRContract.Columns.QR_TRASHED_DATE, w4.T());
        SQLiteDatabase database = getDatabase();
        database.update(QRContract.TABLE_NAME, contentValues, "_id=" + j10, null);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS MyQRCodes (_id INTEGER PRIMARY KEY NOT NULL, QR_TYPE_TITLE TEXT NOT NULL, QR_CONTENT TEXT, QR_IMAGE_PATH TEXT, QR_CREATED_TIME TEXT, QR_IS_TRASHED INTEGER DEFAULT 0, QR_TRASHED_DATE TEXT, QR_NAME TEXT) ;");
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i10, int i11) {
        createColumnIfNotExit(sQLiteDatabase, QRContract.TABLE_NAME, QRContract.Columns.QR_NAME, "TEXT");
        createColumnIfNotExit(sQLiteDatabase, QRContract.TABLE_NAME, QRContract.Columns.QR_TRASHED_DATE, "TEXT");
        createColumnIfNotExit(sQLiteDatabase, QRContract.TABLE_NAME, QRContract.Columns.QR_IS_TRASHED, "INTEGER DEFAULT 0");
    }

    public synchronized void renameMYQR(long j10, String str) {
        ContentValues contentValues = new ContentValues();
        contentValues.put(QRContract.Columns.QR_NAME, str);
        SQLiteDatabase database = getDatabase();
        database.update(QRContract.TABLE_NAME, contentValues, "_id=" + j10, null);
    }

    public synchronized void unTrashAllQR() {
        ContentValues contentValues = new ContentValues();
        contentValues.put(QRContract.Columns.QR_IS_TRASHED, (Integer) 0);
        getDatabase().update(QRContract.TABLE_NAME, contentValues, "QR_IS_TRASHED = '1' ", null);
    }

    public synchronized void unTrashQR(long j10) {
        ContentValues contentValues = new ContentValues();
        contentValues.put(QRContract.Columns.QR_IS_TRASHED, (Integer) 0);
        SQLiteDatabase database = getDatabase();
        database.update(QRContract.TABLE_NAME, contentValues, "_id = " + j10, null);
    }
}
