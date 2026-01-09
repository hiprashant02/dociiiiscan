package com.cv.lufick.common.db;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import androidx.annotation.Keep;
import com.cv.lufick.common.model.l;
import java.util.ArrayList;
import java.util.HashSet;
import n6.b;
/* loaded from: classes2.dex */
public class BackUpDatabase extends SQLiteOpenHelper {

    /* renamed from: a  reason: collision with root package name */
    Context f13240a;

    public BackUpDatabase(Context context) {
        super(context, "BackupDb", (SQLiteDatabase.CursorFactory) null, 27);
        this.f13240a = context;
    }

    public synchronized int b(l lVar) {
        SQLiteDatabase writableDatabase;
        String f10;
        writableDatabase = getWritableDatabase();
        f10 = lVar.f();
        return writableDatabase.delete(f10, lVar.c() + "=?", new String[]{lVar.d()});
    }

    public synchronized ArrayList<l> c(HashSet<String> hashSet) {
        return b.b(getWritableDatabase(), hashSet);
    }

    public synchronized ArrayList<String> d() {
        return b.c(getWritableDatabase());
    }

    public synchronized ArrayList<String> f(String str) {
        return b.d(getWritableDatabase(), str);
    }

    @Keep
    public synchronized void flushChanges() {
        SQLiteDatabase writableDatabase = getWritableDatabase();
        if (writableDatabase != null) {
            writableDatabase.close();
        }
        getWritableDatabase();
    }

    public synchronized boolean k(String str) {
        return d().contains(str);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onOpen(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.disableWriteAheadLogging();
        super.onOpen(sQLiteDatabase);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) {
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onDowngrade(SQLiteDatabase sQLiteDatabase, int i10, int i11) {
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i10, int i11) {
    }
}
