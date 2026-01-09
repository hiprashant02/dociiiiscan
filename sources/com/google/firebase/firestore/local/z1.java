package com.google.firebase.firestore.local;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.DatabaseUtils;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteStatement;
import android.text.TextUtils;
import com.google.firebase.firestore.local.b1;
import com.google.firebase.firestore.local.p;
import com.google.firebase.firestore.proto.Target;
import com.google.firebase.firestore.util.Logger;
import com.google.protobuf.InvalidProtocolBufferException;
import com.ironsource.b9;
import java.util.ArrayList;
import java.util.List;
/* compiled from: SQLiteSchema.java */
/* loaded from: classes2.dex */
public class z1 {

    /* renamed from: a */
    private final SQLiteDatabase f19084a;

    /* renamed from: b */
    private final g f19085b;

    public z1(SQLiteDatabase sQLiteDatabase, g gVar) {
        this.f19084a = sQLiteDatabase;
        this.f19085b = gVar;
    }

    private void A() {
        N(new String[]{"document_overlays"}, new s1(this));
    }

    private void B() {
        N(new String[]{"mutation_queues", "mutations", "document_mutations"}, new j1(this));
    }

    private void C() {
        N(new String[]{"remote_documents"}, new u1(this));
    }

    private void D() {
        N(new String[]{"targets", "target_globals", "target_documents"}, new h1(this));
    }

    private void E() {
        N(new String[]{"collection_parents"}, new k1(this));
        l1 l1Var = new l1(new p.a(), this.f19084a.compileStatement("INSERT OR REPLACE INTO collection_parents (collection_id, parent) VALUES (?, ?)"));
        new b1.d(this.f19084a, "SELECT path FROM remote_documents").e(new m1(l1Var));
        new b1.d(this.f19084a, "SELECT path FROM document_mutations").e(new n1(l1Var));
    }

    private void F() {
        new b1.d(this.f19084a, "SELECT target_id, target_proto FROM targets").e(new x1(this));
    }

    private void G() {
        if (m0("targets")) {
            this.f19084a.execSQL("DROP TABLE targets");
        }
        if (m0("target_globals")) {
            this.f19084a.execSQL("DROP TABLE target_globals");
        }
        if (m0("target_documents")) {
            this.f19084a.execSQL("DROP TABLE target_documents");
        }
    }

    private void H() {
        b1.d b10 = new b1.d(this.f19084a, "SELECT path FROM remote_documents WHERE path_length IS NULL LIMIT ?").b(100);
        SQLiteStatement compileStatement = this.f19084a.compileStatement("UPDATE remote_documents SET path_length = ? WHERE path = ?");
        boolean[] zArr = new boolean[1];
        do {
            zArr[0] = false;
            b10.e(new o1(zArr, compileStatement));
        } while (zArr[0]);
    }

    private void I() {
        this.f19084a.execSQL("UPDATE remote_documents SET read_time_seconds = 0, read_time_nanos = 0 WHERE read_time_seconds IS NULL");
    }

    private void J() {
        boolean z10;
        Long l10 = (Long) new b1.d(this.f19084a, "SELECT highest_listen_sequence_number FROM target_globals LIMIT 1").d(new y1());
        if (l10 != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        xc.b.d(z10, "Missing highest sequence number", new Object[0]);
        long longValue = l10.longValue();
        SQLiteStatement compileStatement = this.f19084a.compileStatement("INSERT INTO target_documents (target_id, path, sequence_number) VALUES (0, ?, ?)");
        b1.d b10 = new b1.d(this.f19084a, "SELECT RD.path FROM remote_documents AS RD WHERE NOT EXISTS (SELECT TD.path FROM target_documents AS TD WHERE RD.path = TD.path AND TD.target_id = 0) LIMIT ?").b(100);
        boolean[] zArr = new boolean[1];
        do {
            zArr[0] = false;
            b10.e(new i1(zArr, compileStatement, longValue));
        } while (zArr[0]);
    }

    private void K() {
        boolean z10;
        if (DatabaseUtils.queryNumEntries(this.f19084a, "target_globals") == 1) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (!z10) {
            this.f19084a.execSQL("INSERT INTO target_globals (highest_target_id, highest_listen_sequence_number, last_remote_snapshot_version_seconds, last_remote_snapshot_version_nanos) VALUES (?, ?, ?, ?)", new String[]{"0", "0", "0", "0"});
        }
    }

    private boolean M() {
        boolean z10;
        boolean l02 = l0("remote_documents", "read_time_seconds");
        boolean l03 = l0("remote_documents", "read_time_nanos");
        if (l02 == l03) {
            z10 = true;
        } else {
            z10 = false;
        }
        xc.b.d(z10, "Table contained just one of read_time_seconds or read_time_nanos", new Object[0]);
        if (l02 && l03) {
            return true;
        }
        return false;
    }

    private void N(String[] strArr, Runnable runnable) {
        String str;
        String str2 = b9.i.f23666d + TextUtils.join(", ", strArr) + b9.i.f23668e;
        boolean z10 = false;
        for (int i10 = 0; i10 < strArr.length; i10++) {
            String str3 = strArr[i10];
            boolean m02 = m0(str3);
            if (i10 == 0) {
                z10 = m02;
            } else if (m02 != z10) {
                String str4 = "Expected all of " + str2 + " to either exist or not, but ";
                if (z10) {
                    str = str4 + strArr[0] + " exists and " + str3 + " does not";
                } else {
                    str = str4 + strArr[0] + " does not exist and " + str3 + " does";
                }
                throw new IllegalStateException(str);
            }
        }
        if (!z10) {
            runnable.run();
            return;
        }
        Logger.a("SQLiteSchema", "Skipping migration because all of " + str2 + " already exist", new Object[0]);
    }

    public /* synthetic */ void O() {
        this.f19084a.execSQL("CREATE TABLE bundles (bundle_id TEXT PRIMARY KEY, create_time_seconds INTEGER, create_time_nanos INTEGER, schema_version INTEGER, total_documents INTEGER, total_bytes INTEGER)");
        this.f19084a.execSQL("CREATE TABLE named_queries (name TEXT PRIMARY KEY, read_time_seconds INTEGER, read_time_nanos INTEGER, bundled_query_proto BLOB)");
    }

    public /* synthetic */ void P() {
        this.f19084a.execSQL("CREATE TABLE data_migrations (migration_name TEXT, PRIMARY KEY (migration_name))");
    }

    public /* synthetic */ void Q() {
        this.f19084a.execSQL("CREATE TABLE index_configuration (index_id INTEGER, collection_group TEXT, index_proto BLOB, PRIMARY KEY (index_id))");
        this.f19084a.execSQL("CREATE TABLE index_state (index_id INTEGER, uid TEXT, sequence_number INTEGER, read_time_seconds INTEGER, read_time_nanos INTEGER, document_key TEXT, largest_batch_id INTEGER, PRIMARY KEY (index_id, uid))");
        this.f19084a.execSQL("CREATE TABLE index_entries (index_id INTEGER, uid TEXT, array_value BLOB, directional_value BLOB, document_key TEXT, PRIMARY KEY (index_id, uid, array_value, directional_value, document_key))");
        this.f19084a.execSQL("CREATE INDEX read_time ON remote_documents(read_time_seconds, read_time_nanos)");
    }

    public /* synthetic */ void R() {
        this.f19084a.execSQL("CREATE TABLE document_overlays (uid TEXT, collection_path TEXT, document_id TEXT, collection_group TEXT, largest_batch_id INTEGER, overlay_mutation BLOB, PRIMARY KEY (uid, collection_path, document_id))");
        this.f19084a.execSQL("CREATE INDEX batch_id_overlay ON document_overlays (uid, largest_batch_id)");
        this.f19084a.execSQL("CREATE INDEX collection_group_overlay ON document_overlays (uid, collection_group)");
    }

    public /* synthetic */ void S() {
        this.f19084a.execSQL("CREATE TABLE mutation_queues (uid TEXT PRIMARY KEY, last_acknowledged_batch_id INTEGER, last_stream_token BLOB)");
        this.f19084a.execSQL("CREATE TABLE mutations (uid TEXT, batch_id INTEGER, mutations BLOB, PRIMARY KEY (uid, batch_id))");
        this.f19084a.execSQL("CREATE TABLE document_mutations (uid TEXT, path TEXT, batch_id INTEGER, PRIMARY KEY (uid, path, batch_id))");
    }

    public /* synthetic */ void T() {
        this.f19084a.execSQL("CREATE TABLE remote_documents (path TEXT PRIMARY KEY, contents BLOB)");
    }

    public /* synthetic */ void U() {
        this.f19084a.execSQL("CREATE TABLE targets (target_id INTEGER PRIMARY KEY, canonical_id TEXT, snapshot_version_seconds INTEGER, snapshot_version_nanos INTEGER, resume_token BLOB, last_listen_sequence_number INTEGER,target_proto BLOB)");
        this.f19084a.execSQL("CREATE INDEX query_targets ON targets (canonical_id, target_id)");
        this.f19084a.execSQL("CREATE TABLE target_globals (highest_target_id INTEGER, highest_listen_sequence_number INTEGER, last_remote_snapshot_version_seconds INTEGER, last_remote_snapshot_version_nanos INTEGER)");
        this.f19084a.execSQL("CREATE TABLE target_documents (target_id INTEGER, path TEXT, PRIMARY KEY (target_id, path))");
        this.f19084a.execSQL("CREATE INDEX document_targets ON target_documents (path, target_id)");
    }

    public static /* synthetic */ void V(p.a aVar, SQLiteStatement sQLiteStatement, com.google.firebase.firestore.model.r rVar) {
        if (aVar.a(rVar)) {
            String f10 = rVar.f();
            sQLiteStatement.clearBindings();
            sQLiteStatement.bindString(1, f10);
            sQLiteStatement.bindString(2, d.c(rVar.l()));
            sQLiteStatement.execute();
        }
    }

    public static /* synthetic */ void W(xc.h hVar, Cursor cursor) {
        hVar.accept(d.b(cursor.getString(0)).l());
    }

    public static /* synthetic */ void X(xc.h hVar, Cursor cursor) {
        hVar.accept(d.b(cursor.getString(0)).l());
    }

    public /* synthetic */ void Y() {
        this.f19084a.execSQL("CREATE TABLE collection_parents (collection_id TEXT, parent TEXT, PRIMARY KEY(collection_id, parent))");
    }

    public /* synthetic */ void Z(Cursor cursor) {
        int i10 = cursor.getInt(0);
        try {
            this.f19084a.execSQL("UPDATE targets SET target_proto = ? WHERE target_id = ?", new Object[]{Target.u(cursor.getBlob(1)).toBuilder().b().build().toByteArray(), Integer.valueOf(i10)});
        } catch (InvalidProtocolBufferException unused) {
            throw xc.b.a("Failed to decode Query data for target %s", Integer.valueOf(i10));
        }
    }

    public static /* synthetic */ void a0(boolean[] zArr, SQLiteStatement sQLiteStatement, Cursor cursor) {
        boolean z10 = true;
        zArr[0] = true;
        String string = cursor.getString(0);
        com.google.firebase.firestore.model.r b10 = d.b(string);
        sQLiteStatement.clearBindings();
        sQLiteStatement.bindLong(1, b10.j());
        sQLiteStatement.bindString(2, string);
        if (sQLiteStatement.executeUpdateDelete() == -1) {
            z10 = false;
        }
        xc.b.d(z10, "Failed to update document path", new Object[0]);
    }

    public static /* synthetic */ Long b0(Cursor cursor) {
        return Long.valueOf(cursor.getLong(0));
    }

    public static /* synthetic */ void c0(boolean[] zArr, SQLiteStatement sQLiteStatement, long j10, Cursor cursor) {
        boolean z10 = true;
        zArr[0] = true;
        sQLiteStatement.clearBindings();
        sQLiteStatement.bindString(1, cursor.getString(0));
        sQLiteStatement.bindLong(2, j10);
        if (sQLiteStatement.executeInsert() == -1) {
            z10 = false;
        }
        xc.b.d(z10, "Failed to insert a sentinel row", new Object[0]);
    }

    public /* synthetic */ void d0(String str, Cursor cursor) {
        h0(str, cursor.getInt(0));
    }

    public /* synthetic */ void e0(Cursor cursor) {
        String string = cursor.getString(0);
        new b1.d(this.f19084a, "SELECT batch_id FROM mutations WHERE uid = ? AND batch_id <= ?").b(string, Long.valueOf(cursor.getLong(1))).e(new p1(this, string));
    }

    public /* synthetic */ void f0(Cursor cursor) {
        int i10 = cursor.getInt(0);
        try {
            this.f19084a.execSQL("UPDATE targets SET canonical_id  = ? WHERE target_id = ?", new Object[]{this.f19085b.g(Target.u(cursor.getBlob(1))).f().c(), Integer.valueOf(i10)});
        } catch (InvalidProtocolBufferException unused) {
            throw xc.b.a("Failed to decode Query data for target %s", Integer.valueOf(i10));
        }
    }

    private void g0() {
        new b1.d(this.f19084a, "SELECT uid, last_acknowledged_batch_id FROM mutation_queues").e(new v1(this));
    }

    private void h0(String str, int i10) {
        boolean z10;
        SQLiteStatement compileStatement = this.f19084a.compileStatement("DELETE FROM mutations WHERE uid = ? AND batch_id = ?");
        compileStatement.bindString(1, str);
        compileStatement.bindLong(2, i10);
        if (compileStatement.executeUpdateDelete() != 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        xc.b.d(z10, "Mutation batch (%s, %d) did not exist", str, Integer.valueOf(i10));
        this.f19084a.execSQL("DELETE FROM document_mutations WHERE uid = ? AND batch_id = ?", new Object[]{str, Integer.valueOf(i10)});
    }

    private void i0() {
        new b1.d(this.f19084a, "SELECT target_id, target_proto FROM targets").e(new q1(this));
    }

    private boolean l0(String str, String str2) {
        if (L(str).indexOf(str2) != -1) {
            return true;
        }
        return false;
    }

    private boolean m0(String str) {
        return !new b1.d(this.f19084a, "SELECT 1=1 FROM sqlite_master WHERE tbl_name = ?").b(str).f();
    }

    private void s() {
        if (!l0("remote_documents", "path_length")) {
            this.f19084a.execSQL("ALTER TABLE remote_documents ADD COLUMN path_length INTEGER");
        }
    }

    private void t(String str) {
        this.f19084a.execSQL("INSERT OR IGNORE INTO data_migrations (migration_name) VALUES (?)", new String[]{str});
    }

    private void u() {
        this.f19084a.execSQL("ALTER TABLE remote_documents ADD COLUMN read_time_seconds INTEGER");
        this.f19084a.execSQL("ALTER TABLE remote_documents ADD COLUMN read_time_nanos INTEGER");
    }

    private void v() {
        if (!l0("target_documents", "sequence_number")) {
            this.f19084a.execSQL("ALTER TABLE target_documents ADD COLUMN sequence_number INTEGER");
        }
    }

    private void w() {
        if (!l0("target_globals", "target_count")) {
            this.f19084a.execSQL("ALTER TABLE target_globals ADD COLUMN target_count INTEGER");
        }
        long queryNumEntries = DatabaseUtils.queryNumEntries(this.f19084a, "targets");
        ContentValues contentValues = new ContentValues();
        contentValues.put("target_count", Long.valueOf(queryNumEntries));
        this.f19084a.update("target_globals", contentValues, null, null);
    }

    private void x() {
        N(new String[]{"bundles", "named_queries"}, new w1(this));
    }

    private void y() {
        N(new String[]{"data_migrations"}, new r1(this));
    }

    private void z() {
        N(new String[]{"index_configuration", "index_state", "index_entries"}, new t1(this));
    }

    List<String> L(String str) {
        ArrayList arrayList = new ArrayList();
        Cursor cursor = null;
        try {
            SQLiteDatabase sQLiteDatabase = this.f19084a;
            cursor = sQLiteDatabase.rawQuery("PRAGMA table_info(" + str + ")", null);
            int columnIndex = cursor.getColumnIndex("name");
            while (cursor.moveToNext()) {
                arrayList.add(cursor.getString(columnIndex));
            }
            cursor.close();
            return arrayList;
        } catch (Throwable th2) {
            if (cursor != null) {
                cursor.close();
            }
            throw th2;
        }
    }

    public void j0(int i10) {
        k0(i10, 16);
    }

    void k0(int i10, int i11) {
        long currentTimeMillis = System.currentTimeMillis();
        if (i10 < 1 && i11 >= 1) {
            B();
            D();
            C();
        }
        if (i10 < 3 && i11 >= 3 && i10 != 0) {
            G();
            D();
        }
        if (i10 < 4 && i11 >= 4) {
            K();
            w();
        }
        if (i10 < 5 && i11 >= 5) {
            v();
        }
        if (i10 < 6 && i11 >= 6) {
            g0();
        }
        if (i10 < 7 && i11 >= 7) {
            J();
        }
        if (i10 < 8 && i11 >= 8) {
            E();
        }
        if (i10 < 9 && i11 >= 9) {
            if (!M()) {
                u();
            } else {
                F();
            }
        }
        if (i10 == 9 && i11 >= 10) {
            F();
        }
        if (i10 < 11 && i11 >= 11) {
            i0();
        }
        if (i10 < 12 && i11 >= 12) {
            x();
        }
        if (i10 < 13 && i11 >= 13) {
            s();
            H();
        }
        if (i10 < 14 && i11 >= 14) {
            A();
            y();
            t(w.f19064b);
        }
        if (i10 < 15 && i11 >= 15) {
            I();
        }
        if (i10 < 16 && i11 >= 16) {
            z();
        }
        Logger.a("SQLiteSchema", "Migration from version %s to %s took %s milliseconds", Integer.valueOf(i10), Integer.valueOf(i11), Long.valueOf(System.currentTimeMillis() - currentTimeMillis));
    }
}
