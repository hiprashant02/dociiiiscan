package com.google.firebase.firestore.local;

import android.database.Cursor;
import android.text.TextUtils;
import com.google.firebase.firestore.core.CompositeFilter;
import com.google.firebase.firestore.core.FieldFilter;
import com.google.firebase.firestore.core.OrderBy;
import com.google.firebase.firestore.local.IndexManager;
import com.google.firebase.firestore.local.b1;
import com.google.firebase.firestore.local.p;
import com.google.firebase.firestore.model.FieldIndex;
import com.google.firebase.firestore.util.Logger;
import com.google.firestore.admin.v1.Index;
import com.google.firestore.v1.Value;
import com.google.protobuf.InvalidProtocolBufferException;
import com.microsoft.identity.client.internal.MsalUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.Queue;
import java.util.SortedSet;
import java.util.TreeSet;
/* compiled from: SQLiteIndexManager.java */
/* loaded from: classes2.dex */
public final class l0 implements IndexManager {

    /* renamed from: k */
    private static final String f18989k = "l0";

    /* renamed from: l */
    private static final byte[] f18990l = new byte[0];

    /* renamed from: a */
    private final b1 f18991a;

    /* renamed from: b */
    private final g f18992b;

    /* renamed from: c */
    private final String f18993c;

    /* renamed from: d */
    private final Map<com.google.firebase.firestore.core.k0, List<com.google.firebase.firestore.core.k0>> f18994d = new HashMap();

    /* renamed from: e */
    private final p.a f18995e = new p.a();

    /* renamed from: f */
    private final Map<String, Map<Integer, FieldIndex>> f18996f = new HashMap();

    /* renamed from: g */
    private final Queue<FieldIndex> f18997g = new PriorityQueue(10, new d0());

    /* renamed from: h */
    private boolean f18998h = false;

    /* renamed from: i */
    private int f18999i = -1;

    /* renamed from: j */
    private long f19000j = -1;

    public l0(b1 b1Var, g gVar, qc.j jVar) {
        String str;
        this.f18991a = b1Var;
        this.f18992b = gVar;
        if (jVar.b()) {
            str = jVar.a();
        } else {
            str = "";
        }
        this.f18993c = str;
    }

    private Object[] A(com.google.firebase.firestore.core.k0 k0Var, int i10, List<Value> list, Object[] objArr, String str, Object[] objArr2, String str2, Object[] objArr3) {
        int i11;
        StringBuilder sb2;
        if (list != null) {
            i11 = list.size();
        } else {
            i11 = 1;
        }
        int max = Math.max(objArr.length, objArr2.length) * i11;
        StringBuilder sb3 = new StringBuilder();
        sb3.append("SELECT document_key, directional_value FROM index_entries ");
        sb3.append("WHERE index_id = ? AND uid = ? ");
        sb3.append("AND array_value = ? ");
        sb3.append("AND directional_value ");
        sb3.append(str);
        sb3.append(" ? ");
        sb3.append("AND directional_value ");
        sb3.append(str2);
        sb3.append(" ? ");
        StringBuilder x10 = xc.w.x(sb3, max, " UNION ");
        if (objArr3 != null) {
            StringBuilder sb4 = new StringBuilder("SELECT document_key, directional_value FROM (");
            sb4.append((CharSequence) x10);
            sb4.append(") WHERE directional_value NOT IN (");
            sb4.append((CharSequence) xc.w.x(MsalUtils.QUERY_STRING_SYMBOL, objArr3.length, ", "));
            sb4.append(")");
            sb2 = sb4;
        } else {
            sb2 = x10;
        }
        Object[] z10 = z(max, i10, list, objArr, objArr2, objArr3);
        ArrayList arrayList = new ArrayList();
        arrayList.add(sb2.toString());
        arrayList.addAll(Arrays.asList(z10));
        return arrayList.toArray();
    }

    private Object[] B(List<sc.d> list) {
        Object[] objArr = new Object[list.size()];
        for (int i10 = 0; i10 < list.size(); i10++) {
            objArr[i10] = list.get(i10).c();
        }
        return objArr;
    }

    private SortedSet<sc.e> C(com.google.firebase.firestore.model.k kVar, FieldIndex fieldIndex) {
        TreeSet treeSet = new TreeSet();
        this.f18991a.C("SELECT array_value, directional_value FROM index_entries WHERE index_id = ? AND document_key = ? AND uid = ?").b(Integer.valueOf(fieldIndex.f()), kVar.toString(), this.f18993c).e(new i0(treeSet, fieldIndex, kVar));
        return treeSet;
    }

    private FieldIndex D(com.google.firebase.firestore.core.k0 k0Var) {
        String f10;
        xc.b.d(this.f18998h, "IndexManager not started", new Object[0]);
        com.google.firebase.firestore.model.u uVar = new com.google.firebase.firestore.model.u(k0Var);
        if (k0Var.d() != null) {
            f10 = k0Var.d();
        } else {
            f10 = k0Var.n().f();
        }
        Collection<FieldIndex> E = E(f10);
        FieldIndex fieldIndex = null;
        if (E.isEmpty()) {
            return null;
        }
        for (FieldIndex fieldIndex2 : E) {
            if (uVar.d(fieldIndex2) && (fieldIndex == null || fieldIndex2.h().size() > fieldIndex.h().size())) {
                fieldIndex = fieldIndex2;
            }
        }
        return fieldIndex;
    }

    private FieldIndex.a F(Collection<FieldIndex> collection) {
        xc.b.d(!collection.isEmpty(), "Found empty index group when looking for least recent index offset.", new Object[0]);
        Iterator<FieldIndex> it2 = collection.iterator();
        FieldIndex.a c10 = it2.next().g().c();
        int g10 = c10.g();
        while (it2.hasNext()) {
            FieldIndex.a c11 = it2.next().g().c();
            if (c11.compareTo(c10) < 0) {
                c10 = c11;
            }
            g10 = Math.max(c11.g(), g10);
        }
        return FieldIndex.a.c(c10.h(), c10.f(), g10);
    }

    private List<com.google.firebase.firestore.core.k0> G(com.google.firebase.firestore.core.k0 k0Var) {
        if (this.f18994d.containsKey(k0Var)) {
            return this.f18994d.get(k0Var);
        }
        ArrayList arrayList = new ArrayList();
        if (k0Var.h().isEmpty()) {
            arrayList.add(k0Var);
        } else {
            for (com.google.firebase.firestore.core.o oVar : xc.m.h(new CompositeFilter(k0Var.h(), CompositeFilter.Operator.AND))) {
                arrayList.add(new com.google.firebase.firestore.core.k0(k0Var.n(), k0Var.d(), oVar.b(), k0Var.m(), k0Var.j(), k0Var.p(), k0Var.f()));
            }
        }
        this.f18994d.put(k0Var, arrayList);
        return arrayList;
    }

    private boolean H(com.google.firebase.firestore.core.k0 k0Var, com.google.firebase.firestore.model.p pVar) {
        for (com.google.firebase.firestore.core.o oVar : k0Var.h()) {
            if (oVar instanceof FieldFilter) {
                FieldFilter fieldFilter = (FieldFilter) oVar;
                if (fieldFilter.g().equals(pVar)) {
                    FieldFilter.Operator h10 = fieldFilter.h();
                    if (h10.equals(FieldFilter.Operator.IN) || h10.equals(FieldFilter.Operator.NOT_IN)) {
                        return true;
                    }
                } else {
                    continue;
                }
            }
        }
        return false;
    }

    public static /* synthetic */ void I(ArrayList arrayList, Cursor cursor) {
        arrayList.add(d.b(cursor.getString(0)));
    }

    public static /* synthetic */ void J(List list, Cursor cursor) {
        list.add(com.google.firebase.firestore.model.k.f(com.google.firebase.firestore.model.r.o(cursor.getString(0))));
    }

    public static /* synthetic */ void K(SortedSet sortedSet, FieldIndex fieldIndex, com.google.firebase.firestore.model.k kVar, Cursor cursor) {
        sortedSet.add(sc.e.b(fieldIndex.f(), kVar, cursor.getBlob(0), cursor.getBlob(1)));
    }

    public static /* synthetic */ int L(FieldIndex fieldIndex, FieldIndex fieldIndex2) {
        int compare = Long.compare(fieldIndex.g().d(), fieldIndex2.g().d());
        if (compare == 0) {
            return fieldIndex.d().compareTo(fieldIndex2.d());
        }
        return compare;
    }

    public static /* synthetic */ void M(Map map, Cursor cursor) {
        map.put(Integer.valueOf(cursor.getInt(0)), FieldIndex.b.b(cursor.getLong(1), new com.google.firebase.firestore.model.t(new com.google.firebase.m(cursor.getLong(2), cursor.getInt(3))), com.google.firebase.firestore.model.k.f(d.b(cursor.getString(4))), cursor.getInt(5)));
    }

    public /* synthetic */ void N(Map map, Cursor cursor) {
        FieldIndex.b bVar;
        try {
            int i10 = cursor.getInt(0);
            String string = cursor.getString(1);
            List<FieldIndex.Segment> b10 = this.f18992b.b(Index.d(cursor.getBlob(2)));
            if (map.containsKey(Integer.valueOf(i10))) {
                bVar = (FieldIndex.b) map.get(Integer.valueOf(i10));
            } else {
                bVar = FieldIndex.f19088a;
            }
            Q(FieldIndex.b(i10, string, b10, bVar));
        } catch (InvalidProtocolBufferException e10) {
            throw xc.b.a("Failed to decode index: " + e10, new Object[0]);
        }
    }

    private void Q(FieldIndex fieldIndex) {
        Map<Integer, FieldIndex> map = this.f18996f.get(fieldIndex.d());
        if (map == null) {
            map = new HashMap<>();
            this.f18996f.put(fieldIndex.d(), map);
        }
        FieldIndex fieldIndex2 = map.get(Integer.valueOf(fieldIndex.f()));
        if (fieldIndex2 != null) {
            this.f18997g.remove(fieldIndex2);
        }
        map.put(Integer.valueOf(fieldIndex.f()), fieldIndex);
        this.f18997g.add(fieldIndex);
        this.f18999i = Math.max(this.f18999i, fieldIndex.f());
        this.f19000j = Math.max(this.f19000j, fieldIndex.g().d());
    }

    private void R(com.google.firebase.firestore.model.h hVar, SortedSet<sc.e> sortedSet, SortedSet<sc.e> sortedSet2) {
        Logger.a(f18989k, "Updating index entries for document '%s'", hVar.getKey());
        xc.w.q(sortedSet, sortedSet2, new f0(this, hVar), new g0(this, hVar));
    }

    /* renamed from: r */
    public void O(com.google.firebase.firestore.model.h hVar, sc.e eVar) {
        this.f18991a.t("INSERT INTO index_entries (index_id, uid, array_value, directional_value, document_key) VALUES(?, ?, ?, ?, ?)", Integer.valueOf(eVar.f()), this.f18993c, eVar.c(), eVar.d(), hVar.getKey().toString());
    }

    private SortedSet<sc.e> s(com.google.firebase.firestore.model.h hVar, FieldIndex fieldIndex) {
        TreeSet treeSet = new TreeSet();
        byte[] v10 = v(fieldIndex, hVar);
        if (v10 == null) {
            return treeSet;
        }
        FieldIndex.Segment c10 = fieldIndex.c();
        if (c10 != null) {
            Value l10 = hVar.l(c10.c());
            if (com.google.firebase.firestore.model.v.t(l10)) {
                for (Value value : l10.n().a()) {
                    treeSet.add(sc.e.b(fieldIndex.f(), hVar.getKey(), w(value), v10));
                }
            }
        } else {
            treeSet.add(sc.e.b(fieldIndex.f(), hVar.getKey(), new byte[0], v10));
        }
        return treeSet;
    }

    /* renamed from: t */
    public void P(com.google.firebase.firestore.model.h hVar, sc.e eVar) {
        this.f18991a.t("DELETE FROM index_entries WHERE index_id = ? AND uid = ? AND array_value = ? AND directional_value = ? AND document_key = ?", Integer.valueOf(eVar.f()), this.f18993c, eVar.c(), eVar.d(), hVar.getKey().toString());
    }

    private Object[] u(FieldIndex fieldIndex, com.google.firebase.firestore.core.k0 k0Var, com.google.firebase.firestore.core.i iVar) {
        return x(fieldIndex, k0Var, iVar.b());
    }

    private byte[] v(FieldIndex fieldIndex, com.google.firebase.firestore.model.h hVar) {
        sc.d dVar = new sc.d();
        for (FieldIndex.Segment segment : fieldIndex.e()) {
            Value l10 = hVar.l(segment.c());
            if (l10 == null) {
                return null;
            }
            sc.c.f52371a.e(l10, dVar.b(segment.d()));
        }
        return dVar.c();
    }

    private byte[] w(Value value) {
        sc.d dVar = new sc.d();
        sc.c.f52371a.e(value, dVar.b(FieldIndex.Segment.Kind.ASCENDING));
        return dVar.c();
    }

    private Object[] x(FieldIndex fieldIndex, com.google.firebase.firestore.core.k0 k0Var, Collection<Value> collection) {
        if (collection == null) {
            return null;
        }
        List<sc.d> arrayList = new ArrayList<>();
        arrayList.add(new sc.d());
        Iterator<Value> it2 = collection.iterator();
        for (FieldIndex.Segment segment : fieldIndex.e()) {
            Value next = it2.next();
            for (sc.d dVar : arrayList) {
                if (H(k0Var, segment.c()) && com.google.firebase.firestore.model.v.t(next)) {
                    arrayList = y(arrayList, segment, next);
                } else {
                    sc.c.f52371a.e(next, dVar.b(segment.d()));
                }
            }
        }
        return B(arrayList);
    }

    private List<sc.d> y(List<sc.d> list, FieldIndex.Segment segment, Value value) {
        ArrayList<sc.d> arrayList = new ArrayList(list);
        ArrayList arrayList2 = new ArrayList();
        for (Value value2 : value.n().a()) {
            for (sc.d dVar : arrayList) {
                sc.d dVar2 = new sc.d();
                dVar2.d(dVar.c());
                sc.c.f52371a.e(value2, dVar2.b(segment.d()));
                arrayList2.add(dVar2);
            }
        }
        return arrayList2;
    }

    private Object[] z(int i10, int i11, List<Value> list, Object[] objArr, Object[] objArr2, Object[] objArr3) {
        int i12;
        int i13;
        byte[] bArr;
        if (list != null) {
            i12 = list.size();
        } else {
            i12 = 1;
        }
        int i14 = i10 / i12;
        int i15 = i10 * 5;
        int i16 = 0;
        if (objArr3 != null) {
            i13 = objArr3.length;
        } else {
            i13 = 0;
        }
        Object[] objArr4 = new Object[i15 + i13];
        int i17 = 0;
        int i18 = 0;
        while (i17 < i10) {
            int i19 = i18 + 1;
            objArr4[i18] = Integer.valueOf(i11);
            int i20 = i19 + 1;
            objArr4[i19] = this.f18993c;
            int i21 = i20 + 1;
            if (list != null) {
                bArr = w(list.get(i17 / i14));
            } else {
                bArr = f18990l;
            }
            objArr4[i20] = bArr;
            int i22 = i21 + 1;
            int i23 = i17 % i14;
            objArr4[i21] = objArr[i23];
            objArr4[i22] = objArr2[i23];
            i17++;
            i18 = i22 + 1;
        }
        if (objArr3 != null) {
            int length = objArr3.length;
            while (i16 < length) {
                objArr4[i18] = objArr3[i16];
                i16++;
                i18++;
            }
        }
        return objArr4;
    }

    public Collection<FieldIndex> E(String str) {
        xc.b.d(this.f18998h, "IndexManager not started", new Object[0]);
        Map<Integer, FieldIndex> map = this.f18996f.get(str);
        if (map == null) {
            return Collections.emptyList();
        }
        return map.values();
    }

    @Override // com.google.firebase.firestore.local.IndexManager
    public void a(com.google.firebase.database.collection.b<com.google.firebase.firestore.model.k, com.google.firebase.firestore.model.h> bVar) {
        xc.b.d(this.f18998h, "IndexManager not started", new Object[0]);
        Iterator<Map.Entry<com.google.firebase.firestore.model.k, com.google.firebase.firestore.model.h>> it2 = bVar.iterator();
        while (it2.hasNext()) {
            Map.Entry<com.google.firebase.firestore.model.k, com.google.firebase.firestore.model.h> next = it2.next();
            for (FieldIndex fieldIndex : E(next.getKey().h())) {
                SortedSet<sc.e> C = C(next.getKey(), fieldIndex);
                SortedSet<sc.e> s10 = s(next.getValue(), fieldIndex);
                if (!C.equals(s10)) {
                    R(next.getValue(), C, s10);
                }
            }
        }
    }

    @Override // com.google.firebase.firestore.local.IndexManager
    public String b() {
        xc.b.d(this.f18998h, "IndexManager not started", new Object[0]);
        FieldIndex peek = this.f18997g.peek();
        if (peek != null) {
            return peek.d();
        }
        return null;
    }

    @Override // com.google.firebase.firestore.local.IndexManager
    public FieldIndex.a c(com.google.firebase.firestore.core.k0 k0Var) {
        ArrayList arrayList = new ArrayList();
        for (com.google.firebase.firestore.core.k0 k0Var2 : G(k0Var)) {
            FieldIndex D = D(k0Var2);
            if (D != null) {
                arrayList.add(D);
            }
        }
        return F(arrayList);
    }

    @Override // com.google.firebase.firestore.local.IndexManager
    public FieldIndex.a d(String str) {
        Collection<FieldIndex> E = E(str);
        xc.b.d(!E.isEmpty(), "minOffset was called for collection without indexes", new Object[0]);
        return F(E);
    }

    @Override // com.google.firebase.firestore.local.IndexManager
    public IndexManager.IndexType e(com.google.firebase.firestore.core.k0 k0Var) {
        IndexManager.IndexType indexType = IndexManager.IndexType.FULL;
        List<com.google.firebase.firestore.core.k0> G = G(k0Var);
        Iterator<com.google.firebase.firestore.core.k0> it2 = G.iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            com.google.firebase.firestore.core.k0 next = it2.next();
            FieldIndex D = D(next);
            if (D == null) {
                indexType = IndexManager.IndexType.NONE;
                break;
            } else if (D.h().size() < next.o()) {
                indexType = IndexManager.IndexType.PARTIAL;
            }
        }
        if (k0Var.r() && G.size() > 1 && indexType == IndexManager.IndexType.FULL) {
            return IndexManager.IndexType.PARTIAL;
        }
        return indexType;
    }

    @Override // com.google.firebase.firestore.local.IndexManager
    public void f(com.google.firebase.firestore.model.r rVar) {
        boolean z10;
        xc.b.d(this.f18998h, "IndexManager not started", new Object[0]);
        if (rVar.j() % 2 == 1) {
            z10 = true;
        } else {
            z10 = false;
        }
        xc.b.d(z10, "Expected a collection path.", new Object[0]);
        if (this.f18995e.a(rVar)) {
            this.f18991a.t("INSERT OR REPLACE INTO collection_parents (collection_id, parent) VALUES (?, ?)", rVar.f(), d.c(rVar.l()));
        }
    }

    @Override // com.google.firebase.firestore.local.IndexManager
    public List<com.google.firebase.firestore.model.k> g(com.google.firebase.firestore.core.k0 k0Var) {
        String str;
        boolean z10;
        String str2;
        String str3;
        xc.b.d(this.f18998h, "IndexManager not started", new Object[0]);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (com.google.firebase.firestore.core.k0 k0Var2 : G(k0Var)) {
            FieldIndex D = D(k0Var2);
            if (D == null) {
                return null;
            }
            List<Value> a10 = k0Var2.a(D);
            Collection<Value> l10 = k0Var2.l(D);
            com.google.firebase.firestore.core.i k10 = k0Var2.k(D);
            com.google.firebase.firestore.core.i q10 = k0Var2.q(D);
            if (Logger.c()) {
                Logger.a(f18989k, "Using index '%s' to execute '%s' (Arrays: %s, Lower bound: %s, Upper bound: %s)", D, k0Var2, a10, k10, q10);
            }
            Object[] u10 = u(D, k0Var2, k10);
            if (k10.c()) {
                str2 = ">=";
            } else {
                str2 = ">";
            }
            String str4 = str2;
            Object[] u11 = u(D, k0Var2, q10);
            if (q10.c()) {
                str3 = "<=";
            } else {
                str3 = "<";
            }
            Object[] A = A(k0Var2, D.f(), a10, u10, str4, u11, str3, x(D, k0Var2, l10));
            arrayList.add(String.valueOf(A[0]));
            arrayList2.addAll(Arrays.asList(A).subList(1, A.length));
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(TextUtils.join(" UNION ", arrayList));
        sb2.append("ORDER BY directional_value, document_key ");
        if (k0Var.i().equals(OrderBy.Direction.ASCENDING)) {
            str = "asc ";
        } else {
            str = "desc ";
        }
        sb2.append(str);
        String str5 = "SELECT DISTINCT document_key FROM (" + sb2.toString() + ")";
        if (k0Var.r()) {
            str5 = str5 + " LIMIT " + k0Var.j();
        }
        if (arrayList2.size() < 1000) {
            z10 = true;
        } else {
            z10 = false;
        }
        xc.b.d(z10, "Cannot perform query with more than 999 bind elements", new Object[0]);
        b1.d b10 = this.f18991a.C(str5).b(arrayList2.toArray());
        ArrayList arrayList3 = new ArrayList();
        b10.e(new e0(arrayList3));
        Logger.a(f18989k, "Index scan returned %s documents", Integer.valueOf(arrayList3.size()));
        return arrayList3;
    }

    @Override // com.google.firebase.firestore.local.IndexManager
    public void h(String str, FieldIndex.a aVar) {
        xc.b.d(this.f18998h, "IndexManager not started", new Object[0]);
        this.f19000j++;
        for (FieldIndex fieldIndex : E(str)) {
            FieldIndex b10 = FieldIndex.b(fieldIndex.f(), fieldIndex.d(), fieldIndex.h(), FieldIndex.b.a(this.f19000j, aVar));
            this.f18991a.t("REPLACE INTO index_state (index_id, uid,  sequence_number, read_time_seconds, read_time_nanos, document_key, largest_batch_id) VALUES(?, ?, ?, ?, ?, ?, ?)", Integer.valueOf(fieldIndex.f()), this.f18993c, Long.valueOf(this.f19000j), Long.valueOf(aVar.h().b().f()), Integer.valueOf(aVar.h().b().e()), d.c(aVar.f().k()), Integer.valueOf(aVar.g()));
            Q(b10);
        }
    }

    @Override // com.google.firebase.firestore.local.IndexManager
    public List<com.google.firebase.firestore.model.r> i(String str) {
        xc.b.d(this.f18998h, "IndexManager not started", new Object[0]);
        ArrayList arrayList = new ArrayList();
        this.f18991a.C("SELECT parent FROM collection_parents WHERE collection_id = ?").b(str).e(new h0(arrayList));
        return arrayList;
    }

    @Override // com.google.firebase.firestore.local.IndexManager
    public void start() {
        HashMap hashMap = new HashMap();
        this.f18991a.C("SELECT index_id, sequence_number, read_time_seconds, read_time_nanos, document_key, largest_batch_id FROM index_state WHERE uid = ?").b(this.f18993c).e(new j0(hashMap));
        this.f18991a.C("SELECT index_id, collection_group, index_proto FROM index_configuration").e(new k0(this, hashMap));
        this.f18998h = true;
    }
}
