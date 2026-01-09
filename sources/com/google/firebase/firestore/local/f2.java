package com.google.firebase.firestore.local;

import android.database.Cursor;
import android.database.sqlite.SQLiteStatement;
import android.util.SparseArray;
import com.google.firebase.firestore.proto.Target;
import com.google.protobuf.InvalidProtocolBufferException;
import java.util.Iterator;
/* compiled from: SQLiteTargetCache.java */
/* loaded from: classes2.dex */
public final class f2 implements g2 {

    /* renamed from: a */
    private final b1 f18911a;

    /* renamed from: b */
    private final g f18912b;

    /* renamed from: c */
    private int f18913c;

    /* renamed from: d */
    private long f18914d;

    /* renamed from: e */
    private com.google.firebase.firestore.model.t f18915e = com.google.firebase.firestore.model.t.f19126b;

    /* renamed from: f */
    private long f18916f;

    /* compiled from: SQLiteTargetCache.java */
    /* loaded from: classes2.dex */
    public static class b {

        /* renamed from: a */
        com.google.firebase.database.collection.d<com.google.firebase.firestore.model.k> f18917a;

        private b() {
            this.f18917a = com.google.firebase.firestore.model.k.d();
        }
    }

    /* compiled from: SQLiteTargetCache.java */
    /* loaded from: classes2.dex */
    public static class c {

        /* renamed from: a */
        h2 f18918a;

        private c() {
        }
    }

    public f2(b1 b1Var, g gVar) {
        this.f18911a = b1Var;
        this.f18912b = gVar;
    }

    private void A(h2 h2Var) {
        int g10 = h2Var.g();
        String c10 = h2Var.f().c();
        com.google.firebase.m b10 = h2Var.e().b();
        this.f18911a.t("INSERT OR REPLACE INTO targets (target_id, canonical_id, snapshot_version_seconds, snapshot_version_nanos, resume_token, last_listen_sequence_number, target_proto) VALUES (?, ?, ?, ?, ?, ?, ?)", Integer.valueOf(g10), c10, Long.valueOf(b10.f()), Integer.valueOf(b10.e()), h2Var.c().toByteArray(), Long.valueOf(h2Var.d()), this.f18912b.m(h2Var).toByteArray());
    }

    private boolean C(h2 h2Var) {
        boolean z10;
        if (h2Var.g() > this.f18913c) {
            this.f18913c = h2Var.g();
            z10 = true;
        } else {
            z10 = false;
        }
        if (h2Var.d() > this.f18914d) {
            this.f18914d = h2Var.d();
            return true;
        }
        return z10;
    }

    private void D() {
        this.f18911a.t("UPDATE target_globals SET highest_target_id = ?, highest_listen_sequence_number = ?, last_remote_snapshot_version_seconds = ?, last_remote_snapshot_version_nanos = ?, target_count = ?", Integer.valueOf(this.f18913c), Long.valueOf(this.f18914d), Long.valueOf(this.f18915e.b().f()), Integer.valueOf(this.f18915e.b().e()), Long.valueOf(this.f18916f));
    }

    private h2 o(byte[] bArr) {
        try {
            return this.f18912b.g(Target.u(bArr));
        } catch (InvalidProtocolBufferException e10) {
            throw xc.b.a("TargetData failed to parse: %s", e10);
        }
    }

    public /* synthetic */ void s(xc.h hVar, Cursor cursor) {
        hVar.accept(o(cursor.getBlob(0)));
    }

    public static /* synthetic */ void t(b bVar, Cursor cursor) {
        bVar.f18917a = bVar.f18917a.c(com.google.firebase.firestore.model.k.f(d.b(cursor.getString(0))));
    }

    public /* synthetic */ void u(com.google.firebase.firestore.core.k0 k0Var, c cVar, Cursor cursor) {
        h2 o10 = o(cursor.getBlob(0));
        if (k0Var.equals(o10.f())) {
            cVar.f18918a = o10;
        }
    }

    public /* synthetic */ void v(SparseArray sparseArray, int[] iArr, Cursor cursor) {
        int i10 = cursor.getInt(0);
        if (sparseArray.get(i10) == null) {
            z(i10);
            iArr[0] = iArr[0] + 1;
        }
    }

    public /* synthetic */ void w(Cursor cursor) {
        this.f18913c = cursor.getInt(0);
        this.f18914d = cursor.getInt(1);
        this.f18915e = new com.google.firebase.firestore.model.t(new com.google.firebase.m(cursor.getLong(2), cursor.getInt(3)));
        this.f18916f = cursor.getLong(4);
    }

    private void z(int i10) {
        x(i10);
        this.f18911a.t("DELETE FROM targets WHERE target_id = ?", Integer.valueOf(i10));
        this.f18916f--;
    }

    public void B() {
        boolean z10 = true;
        if (this.f18911a.C("SELECT highest_target_id, highest_listen_sequence_number, last_remote_snapshot_version_seconds, last_remote_snapshot_version_nanos, target_count FROM target_globals LIMIT 1").c(new a2(this)) != 1) {
            z10 = false;
        }
        xc.b.d(z10, "Missing target_globals entry", new Object[0]);
    }

    @Override // com.google.firebase.firestore.local.g2
    public void a(h2 h2Var) {
        A(h2Var);
        if (C(h2Var)) {
            D();
        }
    }

    @Override // com.google.firebase.firestore.local.g2
    public void b(com.google.firebase.firestore.model.t tVar) {
        this.f18915e = tVar;
        D();
    }

    @Override // com.google.firebase.firestore.local.g2
    public void c(com.google.firebase.database.collection.d<com.google.firebase.firestore.model.k> dVar, int i10) {
        SQLiteStatement B = this.f18911a.B("DELETE FROM target_documents WHERE target_id = ? AND path = ?");
        p0 f10 = this.f18911a.f();
        Iterator<com.google.firebase.firestore.model.k> it2 = dVar.iterator();
        while (it2.hasNext()) {
            com.google.firebase.firestore.model.k next = it2.next();
            this.f18911a.s(B, Integer.valueOf(i10), d.c(next.k()));
            f10.p(next);
        }
    }

    @Override // com.google.firebase.firestore.local.g2
    public void d(h2 h2Var) {
        A(h2Var);
        C(h2Var);
        this.f18916f++;
        D();
    }

    @Override // com.google.firebase.firestore.local.g2
    public h2 e(com.google.firebase.firestore.core.k0 k0Var) {
        String c10 = k0Var.c();
        c cVar = new c();
        this.f18911a.C("SELECT target_proto FROM targets WHERE canonical_id = ?").b(c10).e(new b2(this, k0Var, cVar));
        return cVar.f18918a;
    }

    @Override // com.google.firebase.firestore.local.g2
    public int f() {
        return this.f18913c;
    }

    @Override // com.google.firebase.firestore.local.g2
    public com.google.firebase.database.collection.d<com.google.firebase.firestore.model.k> g(int i10) {
        b bVar = new b();
        this.f18911a.C("SELECT path FROM target_documents WHERE target_id = ?").b(Integer.valueOf(i10)).e(new c2(bVar));
        return bVar.f18917a;
    }

    @Override // com.google.firebase.firestore.local.g2
    public com.google.firebase.firestore.model.t h() {
        return this.f18915e;
    }

    @Override // com.google.firebase.firestore.local.g2
    public void i(com.google.firebase.database.collection.d<com.google.firebase.firestore.model.k> dVar, int i10) {
        SQLiteStatement B = this.f18911a.B("INSERT OR IGNORE INTO target_documents (target_id, path) VALUES (?, ?)");
        p0 f10 = this.f18911a.f();
        Iterator<com.google.firebase.firestore.model.k> it2 = dVar.iterator();
        while (it2.hasNext()) {
            com.google.firebase.firestore.model.k next = it2.next();
            this.f18911a.s(B, Integer.valueOf(i10), d.c(next.k()));
            f10.o(next);
        }
    }

    public void p(xc.h<h2> hVar) {
        this.f18911a.C("SELECT target_proto FROM targets").e(new e2(this, hVar));
    }

    public long q() {
        return this.f18914d;
    }

    public long r() {
        return this.f18916f;
    }

    public void x(int i10) {
        this.f18911a.t("DELETE FROM target_documents WHERE target_id = ?", Integer.valueOf(i10));
    }

    public int y(long j10, SparseArray<?> sparseArray) {
        int[] iArr = new int[1];
        this.f18911a.C("SELECT target_id FROM targets WHERE last_listen_sequence_number <= ?").b(Long.valueOf(j10)).e(new d2(this, sparseArray, iArr));
        D();
        return iArr[0];
    }
}
