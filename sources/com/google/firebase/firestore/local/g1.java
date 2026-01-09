package com.google.firebase.firestore.local;

import android.database.Cursor;
import com.google.firebase.firestore.local.b1;
import com.google.firebase.firestore.model.FieldIndex;
import com.google.firebase.firestore.model.MutableDocument;
import com.google.firebase.firestore.proto.MaybeDocument;
import com.google.protobuf.InvalidProtocolBufferException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
/* compiled from: SQLiteRemoteDocumentCache.java */
/* loaded from: classes2.dex */
public final class g1 implements a0 {

    /* renamed from: a */
    private final b1 f18924a;

    /* renamed from: b */
    private final g f18925b;

    /* renamed from: c */
    private IndexManager f18926c;

    public g1(b1 b1Var, g gVar) {
        this.f18924a = b1Var;
        this.f18925b = gVar;
    }

    private MutableDocument j(byte[] bArr, int i10, int i11) {
        try {
            return this.f18925b.c(MaybeDocument.m(bArr)).w(new com.google.firebase.firestore.model.t(new com.google.firebase.m(i10, i11)));
        } catch (InvalidProtocolBufferException e10) {
            throw xc.b.a("MaybeDocument failed to parse: %s", e10);
        }
    }

    private Map<com.google.firebase.firestore.model.k, MutableDocument> k(List<com.google.firebase.firestore.model.r> list, FieldIndex.a aVar, int i10) {
        com.google.firebase.m b10 = aVar.h().b();
        com.google.firebase.firestore.model.k f10 = aVar.f();
        StringBuilder x10 = xc.w.x("SELECT contents, read_time_seconds, read_time_nanos, path FROM remote_documents WHERE path >= ? AND path < ? AND path_length = ? AND (read_time_seconds > ? OR ( read_time_seconds = ? AND read_time_nanos > ?) OR ( read_time_seconds = ? AND read_time_nanos = ? and path > ?)) ", list.size(), " UNION ");
        x10.append("ORDER BY read_time_seconds, read_time_nanos, path LIMIT ?");
        Object[] objArr = new Object[(list.size() * 9) + 1];
        int i11 = 0;
        for (com.google.firebase.firestore.model.r rVar : list) {
            String c10 = d.c(rVar);
            int i12 = i11 + 1;
            objArr[i11] = c10;
            int i13 = i12 + 1;
            objArr[i12] = d.f(c10);
            int i14 = i13 + 1;
            objArr[i13] = Integer.valueOf(rVar.j() + 1);
            int i15 = i14 + 1;
            objArr[i14] = Long.valueOf(b10.f());
            int i16 = i15 + 1;
            objArr[i15] = Long.valueOf(b10.f());
            int i17 = i16 + 1;
            objArr[i16] = Integer.valueOf(b10.e());
            int i18 = i17 + 1;
            objArr[i17] = Long.valueOf(b10.f());
            int i19 = i18 + 1;
            objArr[i18] = Integer.valueOf(b10.e());
            objArr[i19] = d.c(f10.k());
            i11 = i19 + 1;
        }
        objArr[i11] = Integer.valueOf(i10);
        xc.g gVar = new xc.g();
        HashMap hashMap = new HashMap();
        this.f18924a.C(x10.toString()).b(objArr).e(new d1(this, gVar, hashMap));
        gVar.b();
        return hashMap;
    }

    public /* synthetic */ void n(byte[] bArr, int i10, int i11, Map map) {
        MutableDocument j10 = j(bArr, i10, i11);
        synchronized (map) {
            map.put(j10.getKey(), j10);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v2, types: [java.util.concurrent.Executor] */
    /* renamed from: o */
    public void m(xc.g gVar, Map<com.google.firebase.firestore.model.k, MutableDocument> map, Cursor cursor) {
        byte[] blob = cursor.getBlob(0);
        int i10 = cursor.getInt(1);
        int i11 = cursor.getInt(2);
        xc.g gVar2 = gVar;
        if (cursor.isLast()) {
            gVar2 = xc.i.f54717b;
        }
        gVar2.execute(new f1(this, blob, i10, i11, map));
    }

    @Override // com.google.firebase.firestore.local.a0
    public MutableDocument a(com.google.firebase.firestore.model.k kVar) {
        return b(Collections.singletonList(kVar)).get(kVar);
    }

    @Override // com.google.firebase.firestore.local.a0
    public Map<com.google.firebase.firestore.model.k, MutableDocument> b(Iterable<com.google.firebase.firestore.model.k> iterable) {
        HashMap hashMap = new HashMap();
        ArrayList arrayList = new ArrayList();
        for (com.google.firebase.firestore.model.k kVar : iterable) {
            arrayList.add(d.c(kVar.k()));
            hashMap.put(kVar, MutableDocument.r(kVar));
        }
        b1.b bVar = new b1.b(this.f18924a, "SELECT contents, read_time_seconds, read_time_nanos FROM remote_documents WHERE path IN (", arrayList, ") ORDER BY path");
        xc.g gVar = new xc.g();
        while (bVar.d()) {
            bVar.e().e(new e1(this, gVar, hashMap));
        }
        gVar.b();
        return hashMap;
    }

    @Override // com.google.firebase.firestore.local.a0
    public void c(IndexManager indexManager) {
        this.f18926c = indexManager;
    }

    @Override // com.google.firebase.firestore.local.a0
    public Map<com.google.firebase.firestore.model.k, MutableDocument> d(String str, FieldIndex.a aVar, int i10) {
        List<com.google.firebase.firestore.model.r> i11 = this.f18926c.i(str);
        ArrayList arrayList = new ArrayList(i11.size());
        for (com.google.firebase.firestore.model.r rVar : i11) {
            arrayList.add(rVar.b(str));
        }
        if (arrayList.isEmpty()) {
            return Collections.emptyMap();
        }
        if (arrayList.size() * 9 < 900) {
            return k(arrayList, aVar, i10);
        }
        HashMap hashMap = new HashMap();
        int i12 = 0;
        while (i12 < arrayList.size()) {
            int i13 = i12 + 100;
            hashMap.putAll(k(arrayList.subList(i12, Math.min(arrayList.size(), i13)), aVar, i10));
            i12 = i13;
        }
        return xc.w.s(hashMap, i10, FieldIndex.a.f19091b);
    }

    @Override // com.google.firebase.firestore.local.a0
    public Map<com.google.firebase.firestore.model.k, MutableDocument> e(com.google.firebase.firestore.model.r rVar, FieldIndex.a aVar) {
        return k(Collections.singletonList(rVar), aVar, Integer.MAX_VALUE);
    }

    @Override // com.google.firebase.firestore.local.a0
    public void f(MutableDocument mutableDocument, com.google.firebase.firestore.model.t tVar) {
        xc.b.d(!tVar.equals(com.google.firebase.firestore.model.t.f19126b), "Cannot add document to the RemoteDocumentCache with a read time of zero", new Object[0]);
        com.google.firebase.firestore.model.k key = mutableDocument.getKey();
        com.google.firebase.m b10 = tVar.b();
        this.f18924a.t("INSERT OR REPLACE INTO remote_documents (path, path_length, read_time_seconds, read_time_nanos, contents) VALUES (?, ?, ?, ?, ?)", d.c(key.k()), Integer.valueOf(key.k().j()), Long.valueOf(b10.f()), Integer.valueOf(b10.e()), this.f18925b.j(mutableDocument).toByteArray());
        this.f18926c.f(mutableDocument.getKey().i());
    }

    @Override // com.google.firebase.firestore.local.a0
    public void removeAll(Collection<com.google.firebase.firestore.model.k> collection) {
        if (collection.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        com.google.firebase.database.collection.b<com.google.firebase.firestore.model.k, com.google.firebase.firestore.model.h> a10 = com.google.firebase.firestore.model.i.a();
        for (com.google.firebase.firestore.model.k kVar : collection) {
            arrayList.add(d.c(kVar.k()));
            a10 = a10.f(kVar, MutableDocument.s(kVar, com.google.firebase.firestore.model.t.f19126b));
        }
        b1.b bVar = new b1.b(this.f18924a, "DELETE FROM remote_documents WHERE path IN (", arrayList, ")");
        while (bVar.d()) {
            bVar.a();
        }
        this.f18926c.a(a10);
    }
}
