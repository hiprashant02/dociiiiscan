package com.google.firebase.firestore.local;

import android.database.Cursor;
import android.database.sqlite.SQLiteStatement;
import com.google.firebase.firestore.local.b1;
import com.google.protobuf.InvalidProtocolBufferException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
/* compiled from: SQLiteMutationQueue.java */
/* loaded from: classes2.dex */
public final class z0 implements u {

    /* renamed from: a */
    private final b1 f19076a;

    /* renamed from: b */
    private final g f19077b;

    /* renamed from: c */
    private final IndexManager f19078c;

    /* renamed from: d */
    private final String f19079d;

    /* renamed from: e */
    private int f19080e;

    /* renamed from: f */
    private com.google.protobuf.k f19081f;

    /* compiled from: SQLiteMutationQueue.java */
    /* loaded from: classes2.dex */
    public static class a implements xc.h<Cursor> {

        /* renamed from: a */
        private final ArrayList<com.google.protobuf.k> f19082a = new ArrayList<>();

        /* renamed from: b */
        private boolean f19083b = true;

        a(byte[] bArr) {
            c(bArr);
        }

        private void c(byte[] bArr) {
            this.f19082a.add(com.google.protobuf.k.copyFrom(bArr));
        }

        @Override // xc.h
        /* renamed from: a */
        public void accept(Cursor cursor) {
            byte[] blob = cursor.getBlob(0);
            c(blob);
            if (blob.length < 1000000) {
                this.f19083b = false;
            }
        }

        int d() {
            return this.f19082a.size();
        }

        com.google.protobuf.k e() {
            return com.google.protobuf.k.copyFrom(this.f19082a);
        }
    }

    public z0(b1 b1Var, g gVar, qc.j jVar, IndexManager indexManager) {
        String str;
        this.f19076a = b1Var;
        this.f19077b = gVar;
        if (jVar.b()) {
            str = jVar.a();
        } else {
            str = "";
        }
        this.f19079d = str;
        this.f19081f = com.google.firebase.firestore.remote.z.f19293v;
        this.f19078c = indexManager;
    }

    public /* synthetic */ uc.g A(int i10, Cursor cursor) {
        return s(i10, cursor.getBlob(0));
    }

    public static /* synthetic */ void B(List list, Cursor cursor) {
        list.add(d.b(cursor.getString(0)));
    }

    public /* synthetic */ void C(Cursor cursor) {
        this.f19081f = com.google.protobuf.k.copyFrom(cursor.getBlob(0));
    }

    private void D() {
        ArrayList arrayList = new ArrayList();
        this.f19076a.C("SELECT uid FROM mutation_queues").e(new v0(arrayList));
        this.f19080e = 0;
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            this.f19076a.C("SELECT MAX(batch_id) FROM mutations WHERE uid = ?").b((String) it2.next()).e(new w0(this));
        }
        this.f19080e++;
    }

    private void E() {
        this.f19076a.t("INSERT OR REPLACE INTO mutation_queues (uid, last_acknowledged_batch_id, last_stream_token) VALUES (?, ?, ?)", this.f19079d, -1, this.f19081f.toByteArray());
    }

    private uc.g s(int i10, byte[] bArr) {
        try {
            if (bArr.length < 1000000) {
                return this.f19077b.e(vc.a.j(bArr));
            }
            a aVar = new a(bArr);
            while (aVar.f19083b) {
                this.f19076a.C("SELECT SUBSTR(mutations, ?, ?) FROM mutations WHERE uid = ? AND batch_id = ?").b(Integer.valueOf((aVar.d() * 1000000) + 1), 1000000, this.f19079d, Integer.valueOf(i10)).c(aVar);
            }
            return this.f19077b.e(vc.a.i(aVar.e()));
        } catch (InvalidProtocolBufferException e10) {
            throw xc.b.a("MutationBatch failed to parse: %s", e10);
        }
    }

    public /* synthetic */ void u(List list, Cursor cursor) {
        list.add(s(cursor.getInt(0), cursor.getBlob(1)));
    }

    public /* synthetic */ void v(Set set, List list, Cursor cursor) {
        int i10 = cursor.getInt(0);
        if (!set.contains(Integer.valueOf(i10))) {
            set.add(Integer.valueOf(i10));
            list.add(s(i10, cursor.getBlob(1)));
        }
    }

    public static /* synthetic */ int w(uc.g gVar, uc.g gVar2) {
        return xc.w.k(gVar.c(), gVar2.c());
    }

    public /* synthetic */ uc.g x(Cursor cursor) {
        return s(cursor.getInt(0), cursor.getBlob(1));
    }

    public static /* synthetic */ void y(List list, Cursor cursor) {
        list.add(cursor.getString(0));
    }

    public /* synthetic */ void z(Cursor cursor) {
        this.f19080e = Math.max(this.f19080e, cursor.getInt(0));
    }

    @Override // com.google.firebase.firestore.local.u
    public void a() {
        if (!t()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        this.f19076a.C("SELECT path FROM document_mutations WHERE uid = ?").b(this.f19079d).e(new y0(arrayList));
        xc.b.d(arrayList.isEmpty(), "Document leak -- detected dangling mutation references when queue is empty. Dangling keys: %s", arrayList);
    }

    @Override // com.google.firebase.firestore.local.u
    public List<uc.g> b(Iterable<com.google.firebase.firestore.model.k> iterable) {
        ArrayList arrayList = new ArrayList();
        for (com.google.firebase.firestore.model.k kVar : iterable) {
            arrayList.add(d.c(kVar.k()));
        }
        b1.b bVar = new b1.b(this.f19076a, "SELECT DISTINCT dm.batch_id, SUBSTR(m.mutations, 1, ?) FROM document_mutations dm, mutations m WHERE dm.uid = ? AND dm.path IN (", Arrays.asList(1000000, this.f19079d), arrayList, ") AND dm.uid = m.uid AND dm.batch_id = m.batch_id ORDER BY dm.batch_id");
        ArrayList arrayList2 = new ArrayList();
        HashSet hashSet = new HashSet();
        while (bVar.d()) {
            bVar.e().e(new t0(this, hashSet, arrayList2));
        }
        if (bVar.c() > 1) {
            Collections.sort(arrayList2, new u0());
        }
        return arrayList2;
    }

    @Override // com.google.firebase.firestore.local.u
    public uc.g c(int i10) {
        return (uc.g) this.f19076a.C("SELECT batch_id, SUBSTR(mutations, 1, ?) FROM mutations WHERE uid = ? AND batch_id >= ? ORDER BY batch_id ASC LIMIT 1").b(1000000, this.f19079d, Integer.valueOf(i10 + 1)).d(new q0(this));
    }

    @Override // com.google.firebase.firestore.local.u
    public uc.g d(int i10) {
        return (uc.g) this.f19076a.C("SELECT SUBSTR(mutations, 1, ?) FROM mutations WHERE uid = ? AND batch_id = ?").b(1000000, this.f19079d, Integer.valueOf(i10)).d(new x0(this, i10));
    }

    @Override // com.google.firebase.firestore.local.u
    public void e(uc.g gVar) {
        boolean z10;
        SQLiteStatement B = this.f19076a.B("DELETE FROM mutations WHERE uid = ? AND batch_id = ?");
        SQLiteStatement B2 = this.f19076a.B("DELETE FROM document_mutations WHERE uid = ? AND path = ? AND batch_id = ?");
        int c10 = gVar.c();
        if (this.f19076a.s(B, this.f19079d, Integer.valueOf(c10)) != 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        xc.b.d(z10, "Mutation batch (%s, %d) did not exist", this.f19079d, Integer.valueOf(gVar.c()));
        for (uc.f fVar : gVar.e()) {
            com.google.firebase.firestore.model.k f10 = fVar.f();
            this.f19076a.s(B2, this.f19079d, d.c(f10.k()), Integer.valueOf(c10));
            this.f19076a.f().k(f10);
        }
    }

    @Override // com.google.firebase.firestore.local.u
    public com.google.protobuf.k f() {
        return this.f19081f;
    }

    @Override // com.google.firebase.firestore.local.u
    public void g(com.google.protobuf.k kVar) {
        this.f19081f = (com.google.protobuf.k) xc.n.b(kVar);
        E();
    }

    @Override // com.google.firebase.firestore.local.u
    public void h(uc.g gVar, com.google.protobuf.k kVar) {
        this.f19081f = (com.google.protobuf.k) xc.n.b(kVar);
        E();
    }

    @Override // com.google.firebase.firestore.local.u
    public List<uc.g> i() {
        ArrayList arrayList = new ArrayList();
        this.f19076a.C("SELECT batch_id, SUBSTR(mutations, 1, ?) FROM mutations WHERE uid = ? ORDER BY batch_id ASC").b(1000000, this.f19079d).e(new r0(this, arrayList));
        return arrayList;
    }

    @Override // com.google.firebase.firestore.local.u
    public void start() {
        D();
        if (this.f19076a.C("SELECT last_stream_token FROM mutation_queues WHERE uid = ?").b(this.f19079d).c(new s0(this)) == 0) {
            E();
        }
    }

    public boolean t() {
        return this.f19076a.C("SELECT batch_id FROM mutations WHERE uid = ? LIMIT 1").b(this.f19079d).f();
    }
}
