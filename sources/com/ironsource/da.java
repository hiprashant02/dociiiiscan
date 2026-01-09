package com.ironsource;

import android.content.ContentValues;
import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.os.SystemClock;
import android.provider.BaseColumns;
/* loaded from: classes4.dex */
public class da extends SQLiteOpenHelper implements uf {

    /* renamed from: f  reason: collision with root package name */
    private static da f23967f = null;

    /* renamed from: g  reason: collision with root package name */
    private static final String f23968g = " TEXT";

    /* renamed from: h  reason: collision with root package name */
    private static final String f23969h = " INTEGER";

    /* renamed from: i  reason: collision with root package name */
    private static final String f23970i = ",";

    /* renamed from: a  reason: collision with root package name */
    private final ea f23971a;

    /* renamed from: b  reason: collision with root package name */
    private final int f23972b;

    /* renamed from: c  reason: collision with root package name */
    private final int f23973c;

    /* renamed from: d  reason: collision with root package name */
    private final String f23974d;

    /* renamed from: e  reason: collision with root package name */
    private final String f23975e;

    /* loaded from: classes4.dex */
    static abstract class a implements BaseColumns {

        /* renamed from: a  reason: collision with root package name */
        public static final String f23976a = "events";

        /* renamed from: b  reason: collision with root package name */
        public static final int f23977b = 4;

        /* renamed from: c  reason: collision with root package name */
        public static final String f23978c = "eventid";

        /* renamed from: d  reason: collision with root package name */
        public static final String f23979d = "timestamp";

        /* renamed from: e  reason: collision with root package name */
        public static final String f23980e = "type";

        /* renamed from: f  reason: collision with root package name */
        public static final String f23981f = "data";

        a() {
        }
    }

    public da(Context context, String str, int i10) {
        super(context, str, (SQLiteDatabase.CursorFactory) null, i10);
        this.f23971a = new ea();
        this.f23972b = 4;
        this.f23973c = 400;
        this.f23974d = "DROP TABLE IF EXISTS events";
        this.f23975e = "CREATE TABLE events (_id INTEGER PRIMARY KEY,eventid INTEGER,timestamp INTEGER,type TEXT,data TEXT )";
    }

    private ContentValues a(zb zbVar, String str) {
        if (zbVar != null) {
            ContentValues contentValues = new ContentValues(4);
            contentValues.put("eventid", Integer.valueOf(zbVar.c()));
            contentValues.put(a.f23979d, Long.valueOf(zbVar.d()));
            contentValues.put("type", str);
            contentValues.put("data", zbVar.a());
            return contentValues;
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0032, code lost:
        if (r5.isOpen() != false) goto L13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0034, code lost:
        r5.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0017, code lost:
        if (r5.isOpen() != false) goto L13;
     */
    @Override // com.ironsource.uf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public synchronized void b(java.lang.String r5) {
        /*
            r4 = this;
            monitor-enter(r4)
            java.lang.String r0 = "type = ?"
            r1 = 1
            java.lang.String[] r2 = new java.lang.String[r1]     // Catch: java.lang.Throwable -> L46
            r3 = 0
            r2[r3] = r5     // Catch: java.lang.Throwable -> L46
            android.database.sqlite.SQLiteDatabase r5 = r4.a(r1)     // Catch: java.lang.Throwable -> L1c
            java.lang.String r1 = "events"
            r5.delete(r1, r0, r2)     // Catch: java.lang.Throwable -> L1a
            boolean r0 = r5.isOpen()     // Catch: java.lang.Throwable -> L46
            if (r0 == 0) goto L37
            goto L34
        L1a:
            r0 = move-exception
            goto L1e
        L1c:
            r0 = move-exception
            r5 = 0
        L1e:
            com.ironsource.o9 r1 = com.ironsource.o9.d()     // Catch: java.lang.Throwable -> L39
            r1.a(r0)     // Catch: java.lang.Throwable -> L39
            java.lang.String r1 = "IronSource"
            java.lang.String r2 = "Exception while clearing events: "
            android.util.Log.e(r1, r2, r0)     // Catch: java.lang.Throwable -> L39
            if (r5 == 0) goto L37
            boolean r0 = r5.isOpen()     // Catch: java.lang.Throwable -> L46
            if (r0 == 0) goto L37
        L34:
            r5.close()     // Catch: java.lang.Throwable -> L46
        L37:
            monitor-exit(r4)
            return
        L39:
            r0 = move-exception
            if (r5 == 0) goto L45
            boolean r1 = r5.isOpen()     // Catch: java.lang.Throwable -> L46
            if (r1 == 0) goto L45
            r5.close()     // Catch: java.lang.Throwable -> L46
        L45:
            throw r0     // Catch: java.lang.Throwable -> L46
        L46:
            r5 = move-exception
            monitor-exit(r4)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.da.b(java.lang.String):void");
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL("CREATE TABLE events (_id INTEGER PRIMARY KEY,eventid INTEGER,timestamp INTEGER,type TEXT,data TEXT )");
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i10, int i11) {
        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS events");
        onCreate(sQLiteDatabase);
    }

    private synchronized SQLiteDatabase a(boolean z10) {
        int i10 = 0;
        while (true) {
            try {
                if (z10) {
                    return this.f23971a.a(true, this);
                }
                return this.f23971a.a(false, this);
            } catch (Throwable th2) {
                o9.d().a(th2);
                i10++;
                if (i10 >= 4) {
                    throw th2;
                }
                SystemClock.sleep(i10 * 400);
            }
        }
    }

    public static synchronized da a(Context context, String str, int i10) {
        da daVar;
        synchronized (da.class) {
            if (f23967f == null) {
                f23967f = new da(context, str, i10);
            }
            daVar = f23967f;
        }
        return daVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0074, code lost:
        if (r11.isOpen() != false) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x009a, code lost:
        if (r11.isOpen() != false) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x009c, code lost:
        r11.close();
     */
    @Override // com.ironsource.uf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public synchronized java.util.ArrayList<com.ironsource.zb> a(java.lang.String r13) {
        /*
            r12 = this;
            monitor-enter(r12)
            java.util.ArrayList r0 = new java.util.ArrayList     // Catch: java.lang.Throwable -> Lb9
            r0.<init>()     // Catch: java.lang.Throwable -> Lb9
            r1 = 0
            r2 = 0
            android.database.sqlite.SQLiteDatabase r11 = r12.a(r1)     // Catch: java.lang.Throwable -> L79
            java.lang.String r6 = "type = ?"
            r3 = 1
            java.lang.String[] r7 = new java.lang.String[r3]     // Catch: java.lang.Throwable -> L77
            r7[r1] = r13     // Catch: java.lang.Throwable -> L77
            java.lang.String r10 = "timestamp ASC"
            java.lang.String r4 = "events"
            r5 = 0
            r8 = 0
            r9 = 0
            r3 = r11
            android.database.Cursor r2 = r3.query(r4, r5, r6, r7, r8, r9, r10)     // Catch: java.lang.Throwable -> L77
            int r13 = r2.getCount()     // Catch: java.lang.Throwable -> L77
            if (r13 <= 0) goto L67
            r2.moveToFirst()     // Catch: java.lang.Throwable -> L77
        L2a:
            boolean r13 = r2.isAfterLast()     // Catch: java.lang.Throwable -> L77
            if (r13 != 0) goto L64
            java.lang.String r13 = "eventid"
            int r13 = r2.getColumnIndex(r13)     // Catch: java.lang.Throwable -> L77
            if (r13 >= 0) goto L39
            goto L2a
        L39:
            int r13 = r2.getInt(r13)     // Catch: java.lang.Throwable -> L77
            java.lang.String r1 = "timestamp"
            int r1 = r2.getColumnIndex(r1)     // Catch: java.lang.Throwable -> L77
            if (r1 >= 0) goto L47
            goto L2a
        L47:
            long r3 = r2.getLong(r1)     // Catch: java.lang.Throwable -> L77
            java.lang.String r1 = "data"
            int r1 = r2.getColumnIndex(r1)     // Catch: java.lang.Throwable -> L77
            if (r1 >= 0) goto L54
            goto L2a
        L54:
            java.lang.String r1 = r2.getString(r1)     // Catch: java.lang.Throwable -> L77
            com.ironsource.zb r5 = new com.ironsource.zb     // Catch: java.lang.Throwable -> L77
            r5.<init>(r13, r3, r1)     // Catch: java.lang.Throwable -> L77
            r0.add(r5)     // Catch: java.lang.Throwable -> L77
            r2.moveToNext()     // Catch: java.lang.Throwable -> L77
            goto L2a
        L64:
            r2.close()     // Catch: java.lang.Throwable -> L77
        L67:
            boolean r13 = r2.isClosed()     // Catch: java.lang.Throwable -> Lb9
            if (r13 != 0) goto L70
            r2.close()     // Catch: java.lang.Throwable -> Lb9
        L70:
            boolean r13 = r11.isOpen()     // Catch: java.lang.Throwable -> Lb9
            if (r13 == 0) goto L9f
            goto L9c
        L77:
            r13 = move-exception
            goto L7b
        L79:
            r13 = move-exception
            r11 = r2
        L7b:
            com.ironsource.o9 r1 = com.ironsource.o9.d()     // Catch: java.lang.Throwable -> La1
            r1.a(r13)     // Catch: java.lang.Throwable -> La1
            java.lang.String r1 = "IronSource"
            java.lang.String r3 = "Exception while loading events: "
            android.util.Log.e(r1, r3, r13)     // Catch: java.lang.Throwable -> La1
            if (r2 == 0) goto L94
            boolean r13 = r2.isClosed()     // Catch: java.lang.Throwable -> Lb9
            if (r13 != 0) goto L94
            r2.close()     // Catch: java.lang.Throwable -> Lb9
        L94:
            if (r11 == 0) goto L9f
            boolean r13 = r11.isOpen()     // Catch: java.lang.Throwable -> Lb9
            if (r13 == 0) goto L9f
        L9c:
            r11.close()     // Catch: java.lang.Throwable -> Lb9
        L9f:
            monitor-exit(r12)
            return r0
        La1:
            r13 = move-exception
            if (r2 == 0) goto Lad
            boolean r0 = r2.isClosed()     // Catch: java.lang.Throwable -> Lb9
            if (r0 != 0) goto Lad
            r2.close()     // Catch: java.lang.Throwable -> Lb9
        Lad:
            if (r11 == 0) goto Lb8
            boolean r0 = r11.isOpen()     // Catch: java.lang.Throwable -> Lb9
            if (r0 == 0) goto Lb8
            r11.close()     // Catch: java.lang.Throwable -> Lb9
        Lb8:
            throw r13     // Catch: java.lang.Throwable -> Lb9
        Lb9:
            r13 = move-exception
            monitor-exit(r12)
            throw r13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.da.a(java.lang.String):java.util.ArrayList");
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0034, code lost:
        if (r0.isOpen() != false) goto L30;
     */
    @Override // com.ironsource.uf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public synchronized void a(java.util.List<com.ironsource.zb> r5, java.lang.String r6) {
        /*
            r4 = this;
            monitor-enter(r4)
            if (r5 == 0) goto L67
            boolean r0 = r5.isEmpty()     // Catch: java.lang.Throwable -> L64
            if (r0 == 0) goto La
            goto L67
        La:
            r0 = 1
            r1 = 0
            android.database.sqlite.SQLiteDatabase r0 = r4.a(r0)     // Catch: java.lang.Throwable -> L3a
            java.util.Iterator r5 = r5.iterator()     // Catch: java.lang.Throwable -> L37
        L14:
            boolean r2 = r5.hasNext()     // Catch: java.lang.Throwable -> L37
            if (r2 == 0) goto L2e
            java.lang.Object r2 = r5.next()     // Catch: java.lang.Throwable -> L37
            com.ironsource.zb r2 = (com.ironsource.zb) r2     // Catch: java.lang.Throwable -> L37
            android.content.ContentValues r2 = r4.a(r2, r6)     // Catch: java.lang.Throwable -> L37
            if (r0 == 0) goto L14
            if (r2 == 0) goto L14
            java.lang.String r3 = "events"
            r0.insert(r3, r1, r2)     // Catch: java.lang.Throwable -> L37
            goto L14
        L2e:
            if (r0 == 0) goto L55
            boolean r5 = r0.isOpen()     // Catch: java.lang.Throwable -> L64
            if (r5 == 0) goto L55
            goto L52
        L37:
            r5 = move-exception
            r1 = r0
            goto L3b
        L3a:
            r5 = move-exception
        L3b:
            com.ironsource.o9 r6 = com.ironsource.o9.d()     // Catch: java.lang.Throwable -> L57
            r6.a(r5)     // Catch: java.lang.Throwable -> L57
            java.lang.String r6 = "IronSource"
            java.lang.String r0 = "Exception while saving events: "
            android.util.Log.e(r6, r0, r5)     // Catch: java.lang.Throwable -> L57
            if (r1 == 0) goto L55
            boolean r5 = r1.isOpen()     // Catch: java.lang.Throwable -> L64
            if (r5 == 0) goto L55
            r0 = r1
        L52:
            r0.close()     // Catch: java.lang.Throwable -> L64
        L55:
            monitor-exit(r4)
            return
        L57:
            r5 = move-exception
            if (r1 == 0) goto L63
            boolean r6 = r1.isOpen()     // Catch: java.lang.Throwable -> L64
            if (r6 == 0) goto L63
            r1.close()     // Catch: java.lang.Throwable -> L64
        L63:
            throw r5     // Catch: java.lang.Throwable -> L64
        L64:
            r5 = move-exception
            monitor-exit(r4)
            throw r5
        L67:
            monitor-exit(r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.da.a(java.util.List, java.lang.String):void");
    }
}
