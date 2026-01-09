package com.google.firebase.firestore.local;

import android.database.Cursor;
import java.util.HashSet;
import java.util.Set;
/* compiled from: SQLiteOverlayMigrationManager.java */
/* loaded from: classes2.dex */
public class a1 implements tc.v {

    /* renamed from: a */
    private final b1 f18841a;

    public a1(b1 b1Var) {
        this.f18841a = b1Var;
    }

    private void d() {
        this.f18841a.k("build overlays", new tc.d0(this));
    }

    private Set<String> e() {
        HashSet hashSet = new HashSet();
        this.f18841a.C("SELECT DISTINCT uid FROM mutation_queues").e(new tc.f0(hashSet));
        return hashSet;
    }

    public /* synthetic */ void g() {
        if (!f()) {
            return;
        }
        Set<String> e10 = e();
        a0 g10 = this.f18841a.g();
        for (String str : e10) {
            qc.j jVar = new qc.j(str);
            b1 b1Var = this.f18841a;
            u d10 = b1Var.d(jVar, b1Var.c(jVar));
            HashSet hashSet = new HashSet();
            for (uc.g gVar : d10.i()) {
                hashSet.addAll(gVar.d());
            }
            new f(g10, d10, this.f18841a.b(jVar), this.f18841a.c(jVar)).m(hashSet);
        }
        j();
    }

    public static /* synthetic */ void h(Set set, Cursor cursor) {
        set.add(cursor.getString(0));
    }

    public static /* synthetic */ void i(Boolean[] boolArr, Cursor cursor) {
        try {
            if (w.f19064b.equals(cursor.getString(0))) {
                boolArr[0] = Boolean.TRUE;
            }
        } catch (IllegalArgumentException e10) {
            throw xc.b.a("SQLitePersistence.DataMigration failed to parse: %s", e10);
        }
    }

    private void j() {
        this.f18841a.t("DELETE FROM data_migrations WHERE migration_name = ?", w.f19064b);
    }

    boolean f() {
        Boolean[] boolArr = {Boolean.FALSE};
        this.f18841a.C("SELECT migration_name FROM data_migrations").e(new tc.e0(boolArr));
        return boolArr[0].booleanValue();
    }

    @Override // tc.v
    public void run() {
        d();
    }
}
