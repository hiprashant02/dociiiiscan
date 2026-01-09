package com.google.firebase.firestore.local;

import android.database.Cursor;
import com.google.firebase.firestore.local.b1;
import com.google.firestore.v1.Write;
import com.google.protobuf.InvalidProtocolBufferException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.SortedSet;
/* compiled from: SQLiteDocumentOverlayCache.java */
/* loaded from: classes2.dex */
public class c0 implements tc.b {

    /* renamed from: a */
    private final b1 f18873a;

    /* renamed from: b */
    private final g f18874b;

    /* renamed from: c */
    private final String f18875c;

    public c0(b1 b1Var, g gVar, qc.j jVar) {
        String str;
        this.f18873a = b1Var;
        this.f18874b = gVar;
        if (jVar.b()) {
            str = jVar.a();
        } else {
            str = "";
        }
        this.f18875c = str;
    }

    private uc.k m(byte[] bArr, int i10) {
        try {
            return uc.k.a(i10, this.f18874b.d(Write.y(bArr)));
        } catch (InvalidProtocolBufferException e10) {
            throw xc.b.a("Overlay failed to parse: %s", e10);
        }
    }

    public /* synthetic */ uc.k n(Cursor cursor) {
        return m(cursor.getBlob(0), cursor.getInt(1));
    }

    public /* synthetic */ void p(int[] iArr, String[] strArr, String[] strArr2, xc.g gVar, Map map, Cursor cursor) {
        iArr[0] = cursor.getInt(1);
        strArr[0] = cursor.getString(2);
        strArr2[0] = cursor.getString(3);
        s(gVar, map, cursor);
    }

    public /* synthetic */ void r(byte[] bArr, int i10, Map map) {
        uc.k m10 = m(bArr, i10);
        synchronized (map) {
            map.put(m10.b(), m10);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.util.concurrent.Executor] */
    /* renamed from: t */
    public void s(xc.g gVar, Map<com.google.firebase.firestore.model.k, uc.k> map, Cursor cursor) {
        byte[] blob = cursor.getBlob(0);
        int i10 = cursor.getInt(1);
        xc.g gVar2 = gVar;
        if (cursor.isLast()) {
            gVar2 = xc.i.f54717b;
        }
        gVar2.execute(new tc.a0(this, blob, i10, map));
    }

    private void u(Map<com.google.firebase.firestore.model.k, uc.k> map, xc.g gVar, com.google.firebase.firestore.model.r rVar, List<Object> list) {
        if (list.isEmpty()) {
            return;
        }
        b1.b bVar = new b1.b(this.f18873a, "SELECT overlay_mutation, largest_batch_id FROM document_overlays WHERE uid = ? AND collection_path = ? AND document_id IN (", Arrays.asList(this.f18875c, d.c(rVar)), list, ")");
        while (bVar.d()) {
            bVar.e().e(new tc.y(this, gVar, map));
        }
    }

    private void v(int i10, com.google.firebase.firestore.model.k kVar, uc.f fVar) {
        this.f18873a.t("INSERT OR REPLACE INTO document_overlays (uid, collection_group, collection_path, document_id, largest_batch_id, overlay_mutation) VALUES (?, ?, ?, ?, ?, ?)", this.f18875c, kVar.h(), d.c(kVar.k().l()), kVar.k().f(), Integer.valueOf(i10), this.f18874b.k(fVar).toByteArray());
    }

    @Override // tc.b
    public Map<com.google.firebase.firestore.model.k, uc.k> a(com.google.firebase.firestore.model.r rVar, int i10) {
        HashMap hashMap = new HashMap();
        xc.g gVar = new xc.g();
        this.f18873a.C("SELECT overlay_mutation, largest_batch_id FROM document_overlays WHERE uid = ? AND collection_path = ? AND largest_batch_id > ?").b(this.f18875c, d.c(rVar), Integer.valueOf(i10)).e(new tc.z(this, gVar, hashMap));
        gVar.b();
        return hashMap;
    }

    @Override // tc.b
    public void b(int i10) {
        this.f18873a.t("DELETE FROM document_overlays WHERE uid = ? AND largest_batch_id = ?", this.f18875c, Integer.valueOf(i10));
    }

    @Override // tc.b
    public void c(int i10, Map<com.google.firebase.firestore.model.k, uc.f> map) {
        for (Map.Entry<com.google.firebase.firestore.model.k, uc.f> entry : map.entrySet()) {
            com.google.firebase.firestore.model.k key = entry.getKey();
            v(i10, key, (uc.f) xc.n.d(entry.getValue(), "null value for key: %s", key));
        }
    }

    @Override // tc.b
    public Map<com.google.firebase.firestore.model.k, uc.k> d(SortedSet<com.google.firebase.firestore.model.k> sortedSet) {
        boolean z10;
        if (sortedSet.comparator() == null) {
            z10 = true;
        } else {
            z10 = false;
        }
        xc.b.d(z10, "getOverlays() requires natural order", new Object[0]);
        HashMap hashMap = new HashMap();
        xc.g gVar = new xc.g();
        com.google.firebase.firestore.model.r rVar = com.google.firebase.firestore.model.r.f19125b;
        ArrayList arrayList = new ArrayList();
        for (com.google.firebase.firestore.model.k kVar : sortedSet) {
            if (!rVar.equals(kVar.i())) {
                u(hashMap, gVar, rVar, arrayList);
                rVar = kVar.i();
                arrayList.clear();
            }
            arrayList.add(kVar.j());
        }
        u(hashMap, gVar, rVar, arrayList);
        gVar.b();
        return hashMap;
    }

    @Override // tc.b
    public uc.k e(com.google.firebase.firestore.model.k kVar) {
        return (uc.k) this.f18873a.C("SELECT overlay_mutation, largest_batch_id FROM document_overlays WHERE uid = ? AND collection_path = ? AND document_id = ?").b(this.f18875c, d.c(kVar.k().l()), kVar.k().f()).d(new tc.x(this));
    }

    @Override // tc.b
    public Map<com.google.firebase.firestore.model.k, uc.k> f(String str, int i10, int i11) {
        HashMap hashMap = new HashMap();
        String[] strArr = new String[1];
        String[] strArr2 = new String[1];
        int[] iArr = new int[1];
        xc.g gVar = new xc.g();
        this.f18873a.C("SELECT overlay_mutation, largest_batch_id, collection_path, document_id  FROM document_overlays WHERE uid = ? AND collection_group = ? AND largest_batch_id > ? ORDER BY largest_batch_id, collection_path, document_id LIMIT ?").b(this.f18875c, str, Integer.valueOf(i10), Integer.valueOf(i11)).e(new tc.b0(this, iArr, strArr, strArr2, gVar, hashMap));
        if (strArr[0] == null) {
            return hashMap;
        }
        b1.d C = this.f18873a.C("SELECT overlay_mutation, largest_batch_id FROM document_overlays WHERE uid = ? AND collection_group = ? AND (collection_path > ? OR (collection_path = ? AND document_id > ?)) AND largest_batch_id = ?");
        String str2 = strArr[0];
        C.b(this.f18875c, str, str2, str2, strArr2[0], Integer.valueOf(iArr[0])).e(new tc.c0(this, gVar, hashMap));
        gVar.b();
        return hashMap;
    }
}
