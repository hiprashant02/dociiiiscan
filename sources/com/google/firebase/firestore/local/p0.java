package com.google.firebase.firestore.local;

import android.database.Cursor;
import android.util.SparseArray;
import com.google.firebase.firestore.local.l;
import java.util.ArrayList;
import java.util.List;
/* compiled from: SQLiteLruReferenceDelegate.java */
/* loaded from: classes2.dex */
public class p0 implements y, tc.r {

    /* renamed from: a */
    private final b1 f19018a;

    /* renamed from: b */
    private com.google.firebase.firestore.core.c0 f19019b;

    /* renamed from: c */
    private long f19020c = -1;

    /* renamed from: d */
    private final l f19021d;

    /* renamed from: e */
    private z f19022e;

    public p0(b1 b1Var, l.b bVar) {
        this.f19018a = b1Var;
        this.f19021d = new l(this, bVar);
    }

    private void A(com.google.firebase.firestore.model.k kVar) {
        this.f19018a.t("INSERT OR REPLACE INTO target_documents (target_id, path, sequence_number) VALUES (0, ?, ?)", d.c(kVar.k()), Long.valueOf(c()));
    }

    private boolean t(com.google.firebase.firestore.model.k kVar) {
        if (this.f19022e.c(kVar)) {
            return true;
        }
        return x(kVar);
    }

    public static /* synthetic */ void u(xc.h hVar, Cursor cursor) {
        hVar.accept(Long.valueOf(cursor.getLong(0)));
    }

    public static /* synthetic */ Long v(Cursor cursor) {
        return Long.valueOf(cursor.getLong(0));
    }

    public /* synthetic */ void w(int[] iArr, List list, Cursor cursor) {
        com.google.firebase.firestore.model.k f10 = com.google.firebase.firestore.model.k.f(d.b(cursor.getString(0)));
        if (!t(f10)) {
            iArr[0] = iArr[0] + 1;
            list.add(f10);
            y(f10);
        }
    }

    private boolean x(com.google.firebase.firestore.model.k kVar) {
        return !this.f19018a.C("SELECT 1 FROM document_mutations WHERE path = ?").b(d.c(kVar.k())).f();
    }

    private void y(com.google.firebase.firestore.model.k kVar) {
        this.f19018a.t("DELETE FROM target_documents WHERE path = ? AND target_id = 0", d.c(kVar.k()));
    }

    @Override // tc.r
    public long a() {
        return this.f19018a.u();
    }

    @Override // tc.r
    public l b() {
        return this.f19021d;
    }

    @Override // com.google.firebase.firestore.local.y
    public long c() {
        boolean z10;
        if (this.f19020c != -1) {
            z10 = true;
        } else {
            z10 = false;
        }
        xc.b.d(z10, "Attempting to get a sequence number outside of a transaction", new Object[0]);
        return this.f19020c;
    }

    @Override // tc.r
    public void d(xc.h<Long> hVar) {
        this.f19018a.C("select sequence_number from target_documents group by path having COUNT(*) = 1 AND target_id = 0").e(new o0(hVar));
    }

    @Override // tc.r
    public int e(long j10) {
        int[] iArr = new int[1];
        ArrayList arrayList = new ArrayList();
        while (true) {
            for (boolean z10 = true; z10; z10 = false) {
                if (this.f19018a.C("select path from target_documents group by path having COUNT(*) = 1 AND target_id = 0 AND sequence_number <= ? LIMIT ?").b(Long.valueOf(j10), 100).e(new n0(this, iArr, arrayList)) == 100) {
                    break;
                }
            }
            this.f19018a.g().removeAll(arrayList);
            return iArr[0];
        }
    }

    @Override // tc.r
    public int f(long j10, SparseArray<?> sparseArray) {
        return this.f19018a.h().y(j10, sparseArray);
    }

    @Override // com.google.firebase.firestore.local.y
    public void g(com.google.firebase.firestore.model.k kVar) {
        A(kVar);
    }

    @Override // com.google.firebase.firestore.local.y
    public void h() {
        boolean z10;
        if (this.f19020c != -1) {
            z10 = true;
        } else {
            z10 = false;
        }
        xc.b.d(z10, "Committing a transaction without having started one", new Object[0]);
        this.f19020c = -1L;
    }

    @Override // tc.r
    public void i(xc.h<h2> hVar) {
        this.f19018a.h().p(hVar);
    }

    @Override // com.google.firebase.firestore.local.y
    public void j() {
        boolean z10;
        if (this.f19020c == -1) {
            z10 = true;
        } else {
            z10 = false;
        }
        xc.b.d(z10, "Starting a transaction without committing the previous one", new Object[0]);
        this.f19020c = this.f19019b.a();
    }

    @Override // com.google.firebase.firestore.local.y
    public void k(com.google.firebase.firestore.model.k kVar) {
        A(kVar);
    }

    @Override // com.google.firebase.firestore.local.y
    public void l(h2 h2Var) {
        this.f19018a.h().a(h2Var.j(c()));
    }

    @Override // tc.r
    public long m() {
        return this.f19018a.h().r() + ((Long) this.f19018a.C("SELECT COUNT(*) FROM (SELECT sequence_number FROM target_documents GROUP BY path HAVING COUNT(*) = 1 AND target_id = 0)").d(new m0())).longValue();
    }

    @Override // com.google.firebase.firestore.local.y
    public void n(z zVar) {
        this.f19022e = zVar;
    }

    @Override // com.google.firebase.firestore.local.y
    public void o(com.google.firebase.firestore.model.k kVar) {
        A(kVar);
    }

    @Override // com.google.firebase.firestore.local.y
    public void p(com.google.firebase.firestore.model.k kVar) {
        A(kVar);
    }

    public void z(long j10) {
        this.f19019b = new com.google.firebase.firestore.core.c0(j10);
    }
}
