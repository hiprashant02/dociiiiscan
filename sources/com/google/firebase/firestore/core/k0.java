package com.google.firebase.firestore.core;

import android.util.Pair;
import com.google.firebase.firestore.core.FieldFilter;
import com.google.firebase.firestore.core.OrderBy;
import com.google.firebase.firestore.model.FieldIndex;
import com.google.firestore.v1.Value;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
/* compiled from: Target.java */
/* loaded from: classes2.dex */
public final class k0 {

    /* renamed from: a  reason: collision with root package name */
    private String f18747a;

    /* renamed from: b  reason: collision with root package name */
    private final List<OrderBy> f18748b;

    /* renamed from: c  reason: collision with root package name */
    private final List<o> f18749c;

    /* renamed from: d  reason: collision with root package name */
    private final com.google.firebase.firestore.model.r f18750d;

    /* renamed from: e  reason: collision with root package name */
    private final String f18751e;

    /* renamed from: f  reason: collision with root package name */
    private final long f18752f;

    /* renamed from: g  reason: collision with root package name */
    private final i f18753g;

    /* renamed from: h  reason: collision with root package name */
    private final i f18754h;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Target.java */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f18755a;

        static {
            int[] iArr = new int[FieldFilter.Operator.values().length];
            f18755a = iArr;
            try {
                iArr[FieldFilter.Operator.ARRAY_CONTAINS_ANY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f18755a[FieldFilter.Operator.ARRAY_CONTAINS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f18755a[FieldFilter.Operator.EQUAL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f18755a[FieldFilter.Operator.IN.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f18755a[FieldFilter.Operator.NOT_IN.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f18755a[FieldFilter.Operator.NOT_EQUAL.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f18755a[FieldFilter.Operator.LESS_THAN.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f18755a[FieldFilter.Operator.LESS_THAN_OR_EQUAL.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f18755a[FieldFilter.Operator.GREATER_THAN_OR_EQUAL.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f18755a[FieldFilter.Operator.GREATER_THAN.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
        }
    }

    public k0(com.google.firebase.firestore.model.r rVar, String str, List<o> list, List<OrderBy> list2, long j10, i iVar, i iVar2) {
        this.f18750d = rVar;
        this.f18751e = str;
        this.f18748b = list2;
        this.f18749c = list;
        this.f18752f = j10;
        this.f18753g = iVar;
        this.f18754h = iVar2;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    private Pair<Value, Boolean> b(FieldIndex.Segment segment, i iVar) {
        Value value = com.google.firebase.firestore.model.v.f19134c;
        Iterator<FieldFilter> it2 = g(segment.c()).iterator();
        boolean z10 = true;
        while (true) {
            int i10 = 0;
            boolean z11 = false;
            if (it2.hasNext()) {
                FieldFilter next = it2.next();
                Value value2 = com.google.firebase.firestore.model.v.f19134c;
                switch (a.f18755a[next.h().ordinal()]) {
                    case 3:
                    case 4:
                    case 9:
                        value2 = next.i();
                        z11 = true;
                        break;
                    case 5:
                    case 6:
                    default:
                        z11 = true;
                        break;
                    case 7:
                    case 8:
                        value2 = com.google.firebase.firestore.model.v.r(next.i().y());
                        z11 = true;
                        break;
                    case 10:
                        value2 = next.i();
                        break;
                }
                if (com.google.firebase.firestore.model.v.C(value, z10, value2, z11) < 0) {
                    z10 = z11;
                    value = value2;
                }
            } else {
                if (iVar != null) {
                    while (true) {
                        if (i10 < this.f18748b.size()) {
                            if (this.f18748b.get(i10).c().equals(segment.c())) {
                                Value value3 = iVar.b().get(i10);
                                if (com.google.firebase.firestore.model.v.C(value, z10, value3, iVar.c()) < 0) {
                                    z10 = iVar.c();
                                    value = value3;
                                }
                            } else {
                                i10++;
                            }
                        }
                    }
                }
                return new Pair<>(value, Boolean.valueOf(z10));
            }
        }
    }

    private Pair<Value, Boolean> e(FieldIndex.Segment segment, i iVar) {
        Value value = com.google.firebase.firestore.model.v.f19136e;
        Iterator<FieldFilter> it2 = g(segment.c()).iterator();
        boolean z10 = true;
        while (true) {
            int i10 = 0;
            r5 = false;
            boolean z11 = false;
            if (it2.hasNext()) {
                FieldFilter next = it2.next();
                Value value2 = com.google.firebase.firestore.model.v.f19136e;
                switch (a.f18755a[next.h().ordinal()]) {
                    case 3:
                    case 4:
                    case 8:
                        value2 = next.i();
                    case 5:
                    case 6:
                    default:
                        z11 = true;
                        break;
                    case 7:
                        value2 = next.i();
                        break;
                    case 9:
                    case 10:
                        value2 = com.google.firebase.firestore.model.v.s(next.i().y());
                        break;
                }
                if (com.google.firebase.firestore.model.v.H(value, z10, value2, z11) > 0) {
                    z10 = z11;
                    value = value2;
                }
            } else {
                if (iVar != null) {
                    while (true) {
                        if (i10 < this.f18748b.size()) {
                            if (this.f18748b.get(i10).c().equals(segment.c())) {
                                Value value3 = iVar.b().get(i10);
                                if (com.google.firebase.firestore.model.v.H(value, z10, value3, iVar.c()) > 0) {
                                    z10 = iVar.c();
                                    value = value3;
                                }
                            } else {
                                i10++;
                            }
                        }
                    }
                }
                return new Pair<>(value, Boolean.valueOf(z10));
            }
        }
    }

    private List<FieldFilter> g(com.google.firebase.firestore.model.p pVar) {
        ArrayList arrayList = new ArrayList();
        for (o oVar : this.f18749c) {
            if (oVar instanceof FieldFilter) {
                FieldFilter fieldFilter = (FieldFilter) oVar;
                if (fieldFilter.g().equals(pVar)) {
                    arrayList.add(fieldFilter);
                }
            }
        }
        return arrayList;
    }

    public List<Value> a(FieldIndex fieldIndex) {
        FieldIndex.Segment c10 = fieldIndex.c();
        if (c10 == null) {
            return null;
        }
        for (FieldFilter fieldFilter : g(c10.c())) {
            int i10 = a.f18755a[fieldFilter.h().ordinal()];
            if (i10 != 1) {
                if (i10 == 2) {
                    return Collections.singletonList(fieldFilter.i());
                }
            } else {
                return fieldFilter.i().n().a();
            }
        }
        return null;
    }

    public String c() {
        String str;
        String str2;
        String str3 = this.f18747a;
        if (str3 != null) {
            return str3;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(n().c());
        if (this.f18751e != null) {
            sb2.append("|cg:");
            sb2.append(this.f18751e);
        }
        sb2.append("|f:");
        for (o oVar : h()) {
            sb2.append(oVar.a());
        }
        sb2.append("|ob:");
        for (OrderBy orderBy : m()) {
            sb2.append(orderBy.c().c());
            if (orderBy.b().equals(OrderBy.Direction.ASCENDING)) {
                str2 = "asc";
            } else {
                str2 = "desc";
            }
            sb2.append(str2);
        }
        if (r()) {
            sb2.append("|l:");
            sb2.append(j());
        }
        String str4 = "b:";
        if (this.f18753g != null) {
            sb2.append("|lb:");
            if (this.f18753g.c()) {
                str = "b:";
            } else {
                str = "a:";
            }
            sb2.append(str);
            sb2.append(this.f18753g.d());
        }
        if (this.f18754h != null) {
            sb2.append("|ub:");
            if (this.f18754h.c()) {
                str4 = "a:";
            }
            sb2.append(str4);
            sb2.append(this.f18754h.d());
        }
        String sb3 = sb2.toString();
        this.f18747a = sb3;
        return sb3;
    }

    public String d() {
        return this.f18751e;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || k0.class != obj.getClass()) {
            return false;
        }
        k0 k0Var = (k0) obj;
        String str = this.f18751e;
        if (str == null ? k0Var.f18751e != null : !str.equals(k0Var.f18751e)) {
            return false;
        }
        if (this.f18752f != k0Var.f18752f || !this.f18748b.equals(k0Var.f18748b) || !this.f18749c.equals(k0Var.f18749c) || !this.f18750d.equals(k0Var.f18750d)) {
            return false;
        }
        i iVar = this.f18753g;
        if (iVar == null ? k0Var.f18753g != null : !iVar.equals(k0Var.f18753g)) {
            return false;
        }
        i iVar2 = this.f18754h;
        i iVar3 = k0Var.f18754h;
        if (iVar2 != null) {
            return iVar2.equals(iVar3);
        }
        if (iVar3 == null) {
            return true;
        }
        return false;
    }

    public i f() {
        return this.f18754h;
    }

    public List<o> h() {
        return this.f18749c;
    }

    public int hashCode() {
        int i10;
        int i11;
        int hashCode = this.f18748b.hashCode() * 31;
        String str = this.f18751e;
        int i12 = 0;
        if (str != null) {
            i10 = str.hashCode();
        } else {
            i10 = 0;
        }
        long j10 = this.f18752f;
        int hashCode2 = (((((((hashCode + i10) * 31) + this.f18749c.hashCode()) * 31) + this.f18750d.hashCode()) * 31) + ((int) (j10 ^ (j10 >>> 32)))) * 31;
        i iVar = this.f18753g;
        if (iVar != null) {
            i11 = iVar.hashCode();
        } else {
            i11 = 0;
        }
        int i13 = (hashCode2 + i11) * 31;
        i iVar2 = this.f18754h;
        if (iVar2 != null) {
            i12 = iVar2.hashCode();
        }
        return i13 + i12;
    }

    public OrderBy.Direction i() {
        List<OrderBy> list = this.f18748b;
        return list.get(list.size() - 1).b();
    }

    public long j() {
        return this.f18752f;
    }

    public i k(FieldIndex fieldIndex) {
        Pair<Value, Boolean> e10;
        ArrayList arrayList = new ArrayList();
        boolean z10 = true;
        for (FieldIndex.Segment segment : fieldIndex.e()) {
            if (segment.d().equals(FieldIndex.Segment.Kind.ASCENDING)) {
                e10 = b(segment, this.f18753g);
            } else {
                e10 = e(segment, this.f18753g);
            }
            arrayList.add((Value) e10.first);
            z10 &= ((Boolean) e10.second).booleanValue();
        }
        return new i(arrayList, z10);
    }

    public Collection<Value> l(FieldIndex fieldIndex) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (FieldIndex.Segment segment : fieldIndex.e()) {
            for (FieldFilter fieldFilter : g(segment.c())) {
                int i10 = a.f18755a[fieldFilter.h().ordinal()];
                if (i10 != 3 && i10 != 4) {
                    if (i10 == 5 || i10 == 6) {
                        linkedHashMap.put(segment.c(), fieldFilter.i());
                        return linkedHashMap.values();
                    }
                } else {
                    linkedHashMap.put(segment.c(), fieldFilter.i());
                }
            }
        }
        return null;
    }

    public List<OrderBy> m() {
        return this.f18748b;
    }

    public com.google.firebase.firestore.model.r n() {
        return this.f18750d;
    }

    public int o() {
        HashSet hashSet = new HashSet();
        int i10 = 0;
        for (o oVar : this.f18749c) {
            for (FieldFilter fieldFilter : oVar.d()) {
                if (!fieldFilter.g().p()) {
                    if (!fieldFilter.h().equals(FieldFilter.Operator.ARRAY_CONTAINS) && !fieldFilter.h().equals(FieldFilter.Operator.ARRAY_CONTAINS_ANY)) {
                        hashSet.add(fieldFilter.g());
                    } else {
                        i10 = 1;
                    }
                }
            }
        }
        for (OrderBy orderBy : this.f18748b) {
            if (!orderBy.c().p()) {
                hashSet.add(orderBy.c());
            }
        }
        return hashSet.size() + i10;
    }

    public i p() {
        return this.f18753g;
    }

    public i q(FieldIndex fieldIndex) {
        Pair<Value, Boolean> b10;
        ArrayList arrayList = new ArrayList();
        boolean z10 = true;
        for (FieldIndex.Segment segment : fieldIndex.e()) {
            if (segment.d().equals(FieldIndex.Segment.Kind.ASCENDING)) {
                b10 = e(segment, this.f18754h);
            } else {
                b10 = b(segment, this.f18754h);
            }
            arrayList.add((Value) b10.first);
            z10 &= ((Boolean) b10.second).booleanValue();
        }
        return new i(arrayList, z10);
    }

    public boolean r() {
        if (this.f18752f != -1) {
            return true;
        }
        return false;
    }

    public boolean s() {
        if (com.google.firebase.firestore.model.k.m(this.f18750d) && this.f18751e == null && this.f18749c.isEmpty()) {
            return true;
        }
        return false;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Query(");
        sb2.append(this.f18750d.c());
        if (this.f18751e != null) {
            sb2.append(" collectionGroup=");
            sb2.append(this.f18751e);
        }
        if (!this.f18749c.isEmpty()) {
            sb2.append(" where ");
            for (int i10 = 0; i10 < this.f18749c.size(); i10++) {
                if (i10 > 0) {
                    sb2.append(" and ");
                }
                sb2.append(this.f18749c.get(i10));
            }
        }
        if (!this.f18748b.isEmpty()) {
            sb2.append(" order by ");
            for (int i11 = 0; i11 < this.f18748b.size(); i11++) {
                if (i11 > 0) {
                    sb2.append(", ");
                }
                sb2.append(this.f18748b.get(i11));
            }
        }
        sb2.append(")");
        return sb2.toString();
    }
}
