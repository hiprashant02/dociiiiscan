package pa;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteDatabaseLockedException;
import android.os.SystemClock;
import android.util.Base64;
import com.box.androidsdk.content.models.BoxEvent;
import com.cv.lufick.qrgenratorpro.my_qr_db.QRContract;
import com.google.android.datatransport.Priority;
import com.google.android.datatransport.runtime.firebase.transport.LogEventDropped;
import com.google.android.datatransport.runtime.synchronization.SynchronizationException;
import ia.i;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import javax.mail.Part;
import ka.a;
import qa.a;
/* compiled from: SQLiteEventStore.java */
/* loaded from: classes2.dex */
public class m0 implements pa.d, qa.a, pa.c {

    /* renamed from: f */
    private static final ga.b f50133f = ga.b.b("proto");

    /* renamed from: a */
    private final t0 f50134a;

    /* renamed from: b */
    private final ra.a f50135b;

    /* renamed from: c */
    private final ra.a f50136c;

    /* renamed from: d */
    private final e f50137d;

    /* renamed from: e */
    private final vj.a<String> f50138e;

    /* compiled from: SQLiteEventStore.java */
    /* loaded from: classes2.dex */
    public interface b<T, U> {
        U apply(T t10);
    }

    /* compiled from: SQLiteEventStore.java */
    /* loaded from: classes2.dex */
    public static class c {

        /* renamed from: a */
        final String f50139a;

        /* renamed from: b */
        final String f50140b;

        private c(String str, String str2) {
            this.f50139a = str;
            this.f50140b = str2;
        }
    }

    /* compiled from: SQLiteEventStore.java */
    /* loaded from: classes2.dex */
    public interface d<T> {
        T a();
    }

    public m0(ra.a aVar, ra.a aVar2, e eVar, t0 t0Var, vj.a<String> aVar3) {
        this.f50134a = t0Var;
        this.f50135b = aVar;
        this.f50136c = aVar2;
        this.f50137d = eVar;
        this.f50138e = aVar3;
    }

    public static /* synthetic */ SQLiteDatabase A1(Throwable th2) {
        throw new SynchronizationException("Timed out while trying to open db.", th2);
    }

    public static /* synthetic */ Long B1(Cursor cursor) {
        if (cursor.moveToNext()) {
            return Long.valueOf(cursor.getLong(0));
        }
        return 0L;
    }

    public static /* synthetic */ ka.e C1(long j10, Cursor cursor) {
        cursor.moveToNext();
        return ka.e.c().c(cursor.getLong(0)).b(j10).a();
    }

    public static /* synthetic */ ka.e D1(long j10, SQLiteDatabase sQLiteDatabase) {
        return (ka.e) d2(sQLiteDatabase.rawQuery("SELECT last_metrics_upload_ms FROM global_log_event_state LIMIT 1", new String[0]), new d0(j10));
    }

    public static /* synthetic */ Long E1(Cursor cursor) {
        if (!cursor.moveToNext()) {
            return null;
        }
        return Long.valueOf(cursor.getLong(0));
    }

    public /* synthetic */ Boolean F1(ia.o oVar, SQLiteDatabase sQLiteDatabase) {
        Long s12 = s1(sQLiteDatabase, oVar);
        if (s12 == null) {
            return Boolean.FALSE;
        }
        return (Boolean) d2(b1().rawQuery("SELECT 1 FROM events WHERE context_id = ? LIMIT 1", new String[]{s12.toString()}), new z());
    }

    public static /* synthetic */ List G1(SQLiteDatabase sQLiteDatabase) {
        return (List) d2(sQLiteDatabase.rawQuery("SELECT distinct t._id, t.backend_name, t.priority, t.extras FROM transport_contexts AS t, events AS e WHERE e.context_id = t._id", new String[0]), new k0());
    }

    public static /* synthetic */ List H1(Cursor cursor) {
        ArrayList arrayList = new ArrayList();
        while (cursor.moveToNext()) {
            arrayList.add(ia.o.a().b(cursor.getString(1)).d(sa.a.b(cursor.getInt(2))).c(X1(cursor.getString(3))).a());
        }
        return arrayList;
    }

    public /* synthetic */ List I1(ia.o oVar, SQLiteDatabase sQLiteDatabase) {
        Priority[] values;
        List<k> V1 = V1(sQLiteDatabase, oVar, this.f50137d.d());
        for (Priority priority : Priority.values()) {
            if (priority != oVar.d()) {
                int d10 = this.f50137d.d() - V1.size();
                if (d10 <= 0) {
                    break;
                }
                V1.addAll(V1(sQLiteDatabase, oVar.f(priority), d10));
            }
        }
        return v1(V1, W1(sQLiteDatabase, V1));
    }

    public /* synthetic */ ka.a J1(Map map, a.C0610a c0610a, Cursor cursor) {
        while (cursor.moveToNext()) {
            String string = cursor.getString(0);
            LogEventDropped.Reason T0 = T0(cursor.getInt(1));
            long j10 = cursor.getLong(2);
            if (!map.containsKey(string)) {
                map.put(string, new ArrayList());
            }
            ((List) map.get(string)).add(LogEventDropped.c().c(T0).b(j10).a());
        }
        Y1(c0610a, map);
        c0610a.e(m1());
        c0610a.d(e1());
        c0610a.c(this.f50138e.get());
        return c0610a.b();
    }

    public /* synthetic */ ka.a K1(String str, Map map, a.C0610a c0610a, SQLiteDatabase sQLiteDatabase) {
        return (ka.a) d2(sQLiteDatabase.rawQuery(str, new String[0]), new b0(this, map, c0610a));
    }

    public /* synthetic */ Object L1(List list, ia.o oVar, Cursor cursor) {
        while (cursor.moveToNext()) {
            boolean z10 = false;
            long j10 = cursor.getLong(0);
            if (cursor.getInt(7) != 0) {
                z10 = true;
            }
            i.a k10 = ia.i.a().j(cursor.getString(1)).i(cursor.getLong(2)).k(cursor.getLong(3));
            if (z10) {
                k10.h(new ia.h(b2(cursor.getString(4)), cursor.getBlob(5)));
            } else {
                k10.h(new ia.h(b2(cursor.getString(4)), Z1(j10)));
            }
            if (!cursor.isNull(6)) {
                k10.g(Integer.valueOf(cursor.getInt(6)));
            }
            list.add(k.a(j10, oVar, k10.d()));
        }
        return null;
    }

    public static /* synthetic */ Object M1(Map map, Cursor cursor) {
        while (cursor.moveToNext()) {
            long j10 = cursor.getLong(0);
            Set set = (Set) map.get(Long.valueOf(j10));
            if (set == null) {
                set = new HashSet();
                map.put(Long.valueOf(j10), set);
            }
            set.add(new c(cursor.getString(1), cursor.getString(2)));
        }
        return null;
    }

    public /* synthetic */ Long N1(ia.i iVar, ia.o oVar, SQLiteDatabase sQLiteDatabase) {
        boolean z10;
        byte[] bArr;
        if (u1()) {
            f(1L, LogEventDropped.Reason.CACHE_FULL, iVar.j());
            return -1L;
        }
        long Z0 = Z0(sQLiteDatabase, oVar);
        int e10 = this.f50137d.e();
        byte[] a10 = iVar.e().a();
        if (a10.length <= e10) {
            z10 = true;
        } else {
            z10 = false;
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("context_id", Long.valueOf(Z0));
        contentValues.put("transport_name", iVar.j());
        contentValues.put("timestamp_ms", Long.valueOf(iVar.f()));
        contentValues.put("uptime_ms", Long.valueOf(iVar.k()));
        contentValues.put("payload_encoding", iVar.e().b().a());
        contentValues.put("code", iVar.d());
        contentValues.put("num_attempts", (Integer) 0);
        contentValues.put(Part.INLINE, Boolean.valueOf(z10));
        if (z10) {
            bArr = a10;
        } else {
            bArr = new byte[0];
        }
        contentValues.put("payload", bArr);
        long insert = sQLiteDatabase.insert("events", null, contentValues);
        if (!z10) {
            int ceil = (int) Math.ceil(a10.length / e10);
            for (int i10 = 1; i10 <= ceil; i10++) {
                byte[] copyOfRange = Arrays.copyOfRange(a10, (i10 - 1) * e10, Math.min(i10 * e10, a10.length));
                ContentValues contentValues2 = new ContentValues();
                contentValues2.put(BoxEvent.FIELD_EVENT_ID, Long.valueOf(insert));
                contentValues2.put("sequence_num", Integer.valueOf(i10));
                contentValues2.put("bytes", copyOfRange);
                sQLiteDatabase.insert("event_payloads", null, contentValues2);
            }
        }
        for (Map.Entry<String, String> entry : iVar.i().entrySet()) {
            ContentValues contentValues3 = new ContentValues();
            contentValues3.put(BoxEvent.FIELD_EVENT_ID, Long.valueOf(insert));
            contentValues3.put("name", entry.getKey());
            contentValues3.put("value", entry.getValue());
            sQLiteDatabase.insert("event_metadata", null, contentValues3);
        }
        return Long.valueOf(insert);
    }

    public static /* synthetic */ byte[] O1(Cursor cursor) {
        ArrayList arrayList = new ArrayList();
        int i10 = 0;
        while (cursor.moveToNext()) {
            byte[] blob = cursor.getBlob(0);
            arrayList.add(blob);
            i10 += blob.length;
        }
        byte[] bArr = new byte[i10];
        int i11 = 0;
        for (int i12 = 0; i12 < arrayList.size(); i12++) {
            byte[] bArr2 = (byte[]) arrayList.get(i12);
            System.arraycopy(bArr2, 0, bArr, i11, bArr2.length);
            i11 += bArr2.length;
        }
        return bArr;
    }

    public /* synthetic */ Object P1(Cursor cursor) {
        while (cursor.moveToNext()) {
            int i10 = cursor.getInt(0);
            f(i10, LogEventDropped.Reason.MAX_RETRIES_REACHED, cursor.getString(1));
        }
        return null;
    }

    public /* synthetic */ Object Q1(String str, String str2, SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.compileStatement(str).execute();
        d2(sQLiteDatabase.rawQuery(str2, null), new x(this));
        sQLiteDatabase.compileStatement("DELETE FROM events WHERE num_attempts >= 16").execute();
        return null;
    }

    public static /* synthetic */ Boolean R1(Cursor cursor) {
        boolean z10;
        if (cursor.getCount() > 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        return Boolean.valueOf(z10);
    }

    public static /* synthetic */ Object S1(String str, LogEventDropped.Reason reason, long j10, SQLiteDatabase sQLiteDatabase) {
        if (!((Boolean) d2(sQLiteDatabase.rawQuery("SELECT 1 FROM log_event_dropped WHERE log_source = ? AND reason = ?", new String[]{str, Integer.toString(reason.getNumber())}), new v())).booleanValue()) {
            ContentValues contentValues = new ContentValues();
            contentValues.put("log_source", str);
            contentValues.put("reason", Integer.valueOf(reason.getNumber()));
            contentValues.put("events_dropped_count", Long.valueOf(j10));
            sQLiteDatabase.insert("log_event_dropped", null, contentValues);
        } else {
            sQLiteDatabase.execSQL("UPDATE log_event_dropped SET events_dropped_count = events_dropped_count + " + j10 + " WHERE log_source = ? AND reason = ?", new String[]{str, Integer.toString(reason.getNumber())});
        }
        return null;
    }

    private LogEventDropped.Reason T0(int i10) {
        LogEventDropped.Reason reason = LogEventDropped.Reason.REASON_UNKNOWN;
        if (i10 == reason.getNumber()) {
            return reason;
        }
        LogEventDropped.Reason reason2 = LogEventDropped.Reason.MESSAGE_TOO_OLD;
        if (i10 == reason2.getNumber()) {
            return reason2;
        }
        LogEventDropped.Reason reason3 = LogEventDropped.Reason.CACHE_FULL;
        if (i10 == reason3.getNumber()) {
            return reason3;
        }
        LogEventDropped.Reason reason4 = LogEventDropped.Reason.PAYLOAD_TOO_BIG;
        if (i10 == reason4.getNumber()) {
            return reason4;
        }
        LogEventDropped.Reason reason5 = LogEventDropped.Reason.MAX_RETRIES_REACHED;
        if (i10 == reason5.getNumber()) {
            return reason5;
        }
        LogEventDropped.Reason reason6 = LogEventDropped.Reason.INVALID_PAYLOD;
        if (i10 == reason6.getNumber()) {
            return reason6;
        }
        LogEventDropped.Reason reason7 = LogEventDropped.Reason.SERVER_ERROR;
        if (i10 == reason7.getNumber()) {
            return reason7;
        }
        la.a.b("SQLiteEventStore", "%n is not valid. No matched LogEventDropped-Reason found. Treated it as REASON_UNKNOWN", Integer.valueOf(i10));
        return reason;
    }

    public static /* synthetic */ Object T1(long j10, ia.o oVar, SQLiteDatabase sQLiteDatabase) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("next_request_ms", Long.valueOf(j10));
        if (sQLiteDatabase.update("transport_contexts", contentValues, "backend_name = ? and priority = ?", new String[]{oVar.b(), String.valueOf(sa.a.a(oVar.d()))}) < 1) {
            contentValues.put("backend_name", oVar.b());
            contentValues.put("priority", Integer.valueOf(sa.a.a(oVar.d())));
            sQLiteDatabase.insert("transport_contexts", null, contentValues);
        }
        return null;
    }

    public /* synthetic */ Object U1(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.compileStatement("DELETE FROM log_event_dropped").execute();
        sQLiteDatabase.compileStatement("UPDATE global_log_event_state SET last_metrics_upload_ms=" + this.f50135b.a()).execute();
        return null;
    }

    private List<k> V1(SQLiteDatabase sQLiteDatabase, ia.o oVar, int i10) {
        ArrayList arrayList = new ArrayList();
        Long s12 = s1(sQLiteDatabase, oVar);
        if (s12 == null) {
            return arrayList;
        }
        d2(sQLiteDatabase.query("events", new String[]{QRContract.Columns._ID, "transport_name", "timestamp_ms", "uptime_ms", "payload_encoding", "payload", "code", Part.INLINE}, "context_id = ?", new String[]{s12.toString()}, null, null, null, String.valueOf(i10)), new y(this, arrayList, oVar));
        return arrayList;
    }

    private Map<Long, Set<c>> W1(SQLiteDatabase sQLiteDatabase, List<k> list) {
        HashMap hashMap = new HashMap();
        StringBuilder sb2 = new StringBuilder("event_id IN (");
        for (int i10 = 0; i10 < list.size(); i10++) {
            sb2.append(list.get(i10).c());
            if (i10 < list.size() - 1) {
                sb2.append(',');
            }
        }
        sb2.append(')');
        d2(sQLiteDatabase.query("event_metadata", new String[]{BoxEvent.FIELD_EVENT_ID, "name", "value"}, sb2.toString(), null, null, null, null), new t(hashMap));
        return hashMap;
    }

    private void X0(SQLiteDatabase sQLiteDatabase) {
        a2(new g0(sQLiteDatabase), new h0());
    }

    private static byte[] X1(String str) {
        if (str == null) {
            return null;
        }
        return Base64.decode(str, 0);
    }

    private void Y1(a.C0610a c0610a, Map<String, List<LogEventDropped>> map) {
        for (Map.Entry<String, List<LogEventDropped>> entry : map.entrySet()) {
            c0610a.a(ka.c.c().c(entry.getKey()).b(entry.getValue()).a());
        }
    }

    private long Z0(SQLiteDatabase sQLiteDatabase, ia.o oVar) {
        Long s12 = s1(sQLiteDatabase, oVar);
        if (s12 != null) {
            return s12.longValue();
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("backend_name", oVar.b());
        contentValues.put("priority", Integer.valueOf(sa.a.a(oVar.d())));
        contentValues.put("next_request_ms", (Integer) 0);
        if (oVar.c() != null) {
            contentValues.put("extras", Base64.encodeToString(oVar.c(), 0));
        }
        return sQLiteDatabase.insert("transport_contexts", null, contentValues);
    }

    private byte[] Z1(long j10) {
        return (byte[]) d2(b1().query("event_payloads", new String[]{"bytes"}, "event_id = ?", new String[]{String.valueOf(j10)}, null, null, "sequence_num"), new a0());
    }

    private <T> T a2(d<T> dVar, b<Throwable, T> bVar) {
        long a10 = this.f50136c.a();
        while (true) {
            try {
                return dVar.a();
            } catch (SQLiteDatabaseLockedException e10) {
                if (this.f50136c.a() >= this.f50137d.b() + a10) {
                    return bVar.apply(e10);
                }
                SystemClock.sleep(50L);
            }
        }
    }

    private static ga.b b2(String str) {
        if (str == null) {
            return f50133f;
        }
        return ga.b.b(str);
    }

    private static String c2(Iterable<k> iterable) {
        StringBuilder sb2 = new StringBuilder("(");
        Iterator<k> it2 = iterable.iterator();
        while (it2.hasNext()) {
            sb2.append(it2.next().c());
            if (it2.hasNext()) {
                sb2.append(',');
            }
        }
        sb2.append(')');
        return sb2.toString();
    }

    static <T> T d2(Cursor cursor, b<Cursor, T> bVar) {
        try {
            return bVar.apply(cursor);
        } finally {
            cursor.close();
        }
    }

    private ka.b e1() {
        return ka.b.b().b(ka.d.c().b(a1()).c(e.f50117a.f()).a()).a();
    }

    private long f1() {
        return b1().compileStatement("PRAGMA page_count").simpleQueryForLong();
    }

    private long k1() {
        return b1().compileStatement("PRAGMA page_size").simpleQueryForLong();
    }

    private ka.e m1() {
        return (ka.e) t1(new c0(this.f50135b.a()));
    }

    private Long s1(SQLiteDatabase sQLiteDatabase, ia.o oVar) {
        StringBuilder sb2 = new StringBuilder("backend_name = ? and priority = ?");
        ArrayList arrayList = new ArrayList(Arrays.asList(oVar.b(), String.valueOf(sa.a.a(oVar.d()))));
        if (oVar.c() != null) {
            sb2.append(" and extras = ?");
            arrayList.add(Base64.encodeToString(oVar.c(), 0));
        } else {
            sb2.append(" and extras is null");
        }
        return (Long) d2(sQLiteDatabase.query("transport_contexts", new String[]{QRContract.Columns._ID}, sb2.toString(), (String[]) arrayList.toArray(new String[0]), null, null, null), new s());
    }

    private boolean u1() {
        if (f1() * k1() >= this.f50137d.f()) {
            return true;
        }
        return false;
    }

    private List<k> v1(List<k> list, Map<Long, Set<c>> map) {
        ListIterator<k> listIterator = list.listIterator();
        while (listIterator.hasNext()) {
            k next = listIterator.next();
            if (map.containsKey(Long.valueOf(next.c()))) {
                i.a l10 = next.b().l();
                for (c cVar : map.get(Long.valueOf(next.c()))) {
                    l10.c(cVar.f50139a, cVar.f50140b);
                }
                listIterator.set(k.a(next.c(), next.d(), l10.d()));
            }
        }
        return list;
    }

    public /* synthetic */ Object w1(Cursor cursor) {
        while (cursor.moveToNext()) {
            int i10 = cursor.getInt(0);
            f(i10, LogEventDropped.Reason.MESSAGE_TOO_OLD, cursor.getString(1));
        }
        return null;
    }

    public /* synthetic */ Integer x1(long j10, SQLiteDatabase sQLiteDatabase) {
        String[] strArr = {String.valueOf(j10)};
        d2(sQLiteDatabase.rawQuery("SELECT COUNT(*), transport_name FROM events WHERE timestamp_ms < ? GROUP BY transport_name", strArr), new r(this));
        return Integer.valueOf(sQLiteDatabase.delete("events", "timestamp_ms < ?", strArr));
    }

    public static /* synthetic */ Object y1(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.beginTransaction();
        return null;
    }

    public static /* synthetic */ Object z1(Throwable th2) {
        throw new SynchronizationException("Timed out while trying to acquire the lock.", th2);
    }

    @Override // pa.d
    public int C() {
        return ((Integer) t1(new j0(this, this.f50135b.a() - this.f50137d.c()))).intValue();
    }

    @Override // pa.d
    public void D(Iterable<k> iterable) {
        if (!iterable.iterator().hasNext()) {
            return;
        }
        b1().compileStatement("DELETE FROM events WHERE _id in " + c2(iterable)).execute();
    }

    @Override // pa.d
    public boolean E0(ia.o oVar) {
        return ((Boolean) t1(new l0(this, oVar))).booleanValue();
    }

    @Override // pa.d
    public k K(ia.o oVar, ia.i iVar) {
        la.a.c("SQLiteEventStore", "Storing event with priority=%s, name=%s for destination %s", oVar.d(), iVar.j(), oVar.b());
        long longValue = ((Long) t1(new i0(this, iVar, oVar))).longValue();
        if (longValue < 1) {
            return null;
        }
        return k.a(longValue, oVar, iVar);
    }

    @Override // pa.d
    public Iterable<ia.o> L() {
        return (Iterable) t1(new l());
    }

    @Override // pa.d
    public Iterable<k> X(ia.o oVar) {
        return (Iterable) t1(new p(this, oVar));
    }

    long a1() {
        return f1() * k1();
    }

    @Override // pa.c
    public void b() {
        t1(new o(this));
    }

    SQLiteDatabase b1() {
        t0 t0Var = this.f50134a;
        Objects.requireNonNull(t0Var);
        return (SQLiteDatabase) a2(new w(t0Var), new e0());
    }

    @Override // qa.a
    public <T> T c(a.InterfaceC0681a<T> interfaceC0681a) {
        SQLiteDatabase b12 = b1();
        X0(b12);
        try {
            T execute = interfaceC0681a.execute();
            b12.setTransactionSuccessful();
            return execute;
        } finally {
            b12.endTransaction();
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f50134a.close();
    }

    @Override // pa.c
    public ka.a d() {
        return (ka.a) t1(new u(this, "SELECT log_source, reason, events_dropped_count FROM log_event_dropped", new HashMap(), ka.a.e()));
    }

    @Override // pa.d
    public void d0(Iterable<k> iterable) {
        if (!iterable.iterator().hasNext()) {
            return;
        }
        t1(new q(this, "UPDATE events SET num_attempts = num_attempts + 1 WHERE _id in " + c2(iterable), "SELECT COUNT(*), transport_name FROM events WHERE num_attempts >= 16 GROUP BY transport_name"));
    }

    @Override // pa.c
    public void f(long j10, LogEventDropped.Reason reason, String str) {
        t1(new m(str, reason, j10));
    }

    @Override // pa.d
    public void k0(ia.o oVar, long j10) {
        t1(new n(j10, oVar));
    }

    <T> T t1(b<SQLiteDatabase, T> bVar) {
        SQLiteDatabase b12 = b1();
        b12.beginTransaction();
        try {
            T apply = bVar.apply(b12);
            b12.setTransactionSuccessful();
            return apply;
        } finally {
            b12.endTransaction();
        }
    }

    @Override // pa.d
    public long w0(ia.o oVar) {
        return ((Long) d2(b1().rawQuery("SELECT next_request_ms FROM transport_contexts WHERE backend_name = ? and priority = ?", new String[]{oVar.b(), String.valueOf(sa.a.a(oVar.d()))}), new f0())).longValue();
    }
}
