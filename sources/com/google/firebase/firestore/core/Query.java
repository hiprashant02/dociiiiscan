package com.google.firebase.firestore.core;

import com.google.firebase.firestore.core.OrderBy;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
/* loaded from: classes2.dex */
public final class Query {

    /* renamed from: k  reason: collision with root package name */
    private static final OrderBy f18661k;

    /* renamed from: l  reason: collision with root package name */
    private static final OrderBy f18662l;

    /* renamed from: a  reason: collision with root package name */
    private final List<OrderBy> f18663a;

    /* renamed from: b  reason: collision with root package name */
    private List<OrderBy> f18664b;

    /* renamed from: c  reason: collision with root package name */
    private k0 f18665c;

    /* renamed from: d  reason: collision with root package name */
    private final List<o> f18666d;

    /* renamed from: e  reason: collision with root package name */
    private final com.google.firebase.firestore.model.r f18667e;

    /* renamed from: f  reason: collision with root package name */
    private final String f18668f;

    /* renamed from: g  reason: collision with root package name */
    private final long f18669g;

    /* renamed from: h  reason: collision with root package name */
    private final LimitType f18670h;

    /* renamed from: i  reason: collision with root package name */
    private final i f18671i;

    /* renamed from: j  reason: collision with root package name */
    private final i f18672j;

    /* loaded from: classes2.dex */
    public enum LimitType {
        LIMIT_TO_FIRST,
        LIMIT_TO_LAST
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public static class a implements Comparator<com.google.firebase.firestore.model.h> {

        /* renamed from: a  reason: collision with root package name */
        private final List<OrderBy> f18673a;

        a(List<OrderBy> list) {
            boolean z10;
            loop0: while (true) {
                z10 = false;
                for (OrderBy orderBy : list) {
                    z10 = (z10 || orderBy.c().equals(com.google.firebase.firestore.model.p.f19121b)) ? true : z10;
                }
            }
            if (z10) {
                this.f18673a = list;
                return;
            }
            throw new IllegalArgumentException("QueryComparator needs to have a key ordering");
        }

        @Override // java.util.Comparator
        /* renamed from: a */
        public int compare(com.google.firebase.firestore.model.h hVar, com.google.firebase.firestore.model.h hVar2) {
            for (OrderBy orderBy : this.f18673a) {
                int a10 = orderBy.a(hVar, hVar2);
                if (a10 != 0) {
                    return a10;
                }
            }
            return 0;
        }
    }

    static {
        OrderBy.Direction direction = OrderBy.Direction.ASCENDING;
        com.google.firebase.firestore.model.p pVar = com.google.firebase.firestore.model.p.f19121b;
        f18661k = OrderBy.d(direction, pVar);
        f18662l = OrderBy.d(OrderBy.Direction.DESCENDING, pVar);
    }

    public Query(com.google.firebase.firestore.model.r rVar, String str, List<o> list, List<OrderBy> list2, long j10, LimitType limitType, i iVar, i iVar2) {
        this.f18667e = rVar;
        this.f18668f = str;
        this.f18663a = list2;
        this.f18666d = list;
        this.f18669g = j10;
        this.f18670h = limitType;
        this.f18671i = iVar;
        this.f18672j = iVar2;
    }

    public static Query b(com.google.firebase.firestore.model.r rVar) {
        return new Query(rVar, null);
    }

    private boolean u(com.google.firebase.firestore.model.h hVar) {
        i iVar = this.f18671i;
        if (iVar != null && !iVar.f(k(), hVar)) {
            return false;
        }
        i iVar2 = this.f18672j;
        if (iVar2 != null && !iVar2.e(k(), hVar)) {
            return false;
        }
        return true;
    }

    private boolean v(com.google.firebase.firestore.model.h hVar) {
        for (o oVar : this.f18666d) {
            if (!oVar.e(hVar)) {
                return false;
            }
        }
        return true;
    }

    private boolean w(com.google.firebase.firestore.model.h hVar) {
        for (OrderBy orderBy : k()) {
            if (!orderBy.c().equals(com.google.firebase.firestore.model.p.f19121b) && hVar.l(orderBy.f18660b) == null) {
                return false;
            }
        }
        return true;
    }

    private boolean x(com.google.firebase.firestore.model.h hVar) {
        com.google.firebase.firestore.model.r k10 = hVar.getKey().k();
        if (this.f18668f != null) {
            if (!hVar.getKey().l(this.f18668f) || !this.f18667e.i(k10)) {
                return false;
            }
            return true;
        } else if (com.google.firebase.firestore.model.k.m(this.f18667e)) {
            return this.f18667e.equals(k10);
        } else {
            if (!this.f18667e.i(k10) || this.f18667e.j() != k10.j() - 1) {
                return false;
            }
            return true;
        }
    }

    public Query a(com.google.firebase.firestore.model.r rVar) {
        return new Query(rVar, null, this.f18666d, this.f18663a, this.f18669g, this.f18670h, this.f18671i, this.f18672j);
    }

    public Comparator<com.google.firebase.firestore.model.h> c() {
        return new a(k());
    }

    public String d() {
        return this.f18668f;
    }

    public i e() {
        return this.f18672j;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || Query.class != obj.getClass()) {
            return false;
        }
        Query query = (Query) obj;
        if (this.f18670h != query.f18670h) {
            return false;
        }
        return y().equals(query.y());
    }

    public List<OrderBy> f() {
        return this.f18663a;
    }

    public List<o> g() {
        return this.f18666d;
    }

    public com.google.firebase.firestore.model.p h() {
        if (this.f18663a.isEmpty()) {
            return null;
        }
        return this.f18663a.get(0).c();
    }

    public int hashCode() {
        return (y().hashCode() * 31) + this.f18670h.hashCode();
    }

    public long i() {
        return this.f18669g;
    }

    public LimitType j() {
        return this.f18670h;
    }

    public List<OrderBy> k() {
        OrderBy.Direction direction;
        OrderBy orderBy;
        if (this.f18664b == null) {
            com.google.firebase.firestore.model.p o10 = o();
            com.google.firebase.firestore.model.p h10 = h();
            boolean z10 = false;
            if (o10 != null && h10 == null) {
                if (o10.p()) {
                    this.f18664b = Collections.singletonList(f18661k);
                } else {
                    this.f18664b = Arrays.asList(OrderBy.d(OrderBy.Direction.ASCENDING, o10), f18661k);
                }
            } else {
                ArrayList arrayList = new ArrayList();
                for (OrderBy orderBy2 : this.f18663a) {
                    arrayList.add(orderBy2);
                    if (orderBy2.c().equals(com.google.firebase.firestore.model.p.f19121b)) {
                        z10 = true;
                    }
                }
                if (!z10) {
                    if (this.f18663a.size() > 0) {
                        List<OrderBy> list = this.f18663a;
                        direction = list.get(list.size() - 1).b();
                    } else {
                        direction = OrderBy.Direction.ASCENDING;
                    }
                    if (direction.equals(OrderBy.Direction.ASCENDING)) {
                        orderBy = f18661k;
                    } else {
                        orderBy = f18662l;
                    }
                    arrayList.add(orderBy);
                }
                this.f18664b = arrayList;
            }
        }
        return this.f18664b;
    }

    public com.google.firebase.firestore.model.r l() {
        return this.f18667e;
    }

    public i m() {
        return this.f18671i;
    }

    public boolean n() {
        if (this.f18669g != -1) {
            return true;
        }
        return false;
    }

    public com.google.firebase.firestore.model.p o() {
        for (o oVar : this.f18666d) {
            com.google.firebase.firestore.model.p c10 = oVar.c();
            if (c10 != null) {
                return c10;
            }
        }
        return null;
    }

    public boolean p() {
        if (this.f18668f != null) {
            return true;
        }
        return false;
    }

    public boolean q() {
        if (com.google.firebase.firestore.model.k.m(this.f18667e) && this.f18668f == null && this.f18666d.isEmpty()) {
            return true;
        }
        return false;
    }

    public Query r(long j10) {
        return new Query(this.f18667e, this.f18668f, this.f18666d, this.f18663a, j10, LimitType.LIMIT_TO_FIRST, this.f18671i, this.f18672j);
    }

    public boolean s(com.google.firebase.firestore.model.h hVar) {
        if (hVar.j() && x(hVar) && w(hVar) && v(hVar) && u(hVar)) {
            return true;
        }
        return false;
    }

    public boolean t() {
        if (this.f18666d.isEmpty() && this.f18669g == -1 && this.f18671i == null && this.f18672j == null) {
            if (f().isEmpty()) {
                return true;
            }
            if (f().size() == 1 && h().p()) {
                return true;
            }
        }
        return false;
    }

    public String toString() {
        return "Query(target=" + y().toString() + ";limitType=" + this.f18670h.toString() + ")";
    }

    public k0 y() {
        i iVar;
        if (this.f18665c == null) {
            if (this.f18670h == LimitType.LIMIT_TO_FIRST) {
                this.f18665c = new k0(l(), d(), g(), k(), this.f18669g, m(), e());
            } else {
                ArrayList arrayList = new ArrayList();
                for (OrderBy orderBy : k()) {
                    OrderBy.Direction b10 = orderBy.b();
                    OrderBy.Direction direction = OrderBy.Direction.DESCENDING;
                    if (b10 == direction) {
                        direction = OrderBy.Direction.ASCENDING;
                    }
                    arrayList.add(OrderBy.d(direction, orderBy.c()));
                }
                i iVar2 = this.f18672j;
                i iVar3 = null;
                if (iVar2 != null) {
                    iVar = new i(iVar2.b(), this.f18672j.c());
                } else {
                    iVar = null;
                }
                i iVar4 = this.f18671i;
                if (iVar4 != null) {
                    iVar3 = new i(iVar4.b(), this.f18671i.c());
                }
                this.f18665c = new k0(l(), d(), g(), arrayList, this.f18669g, iVar, iVar3);
            }
        }
        return this.f18665c;
    }

    public Query(com.google.firebase.firestore.model.r rVar, String str) {
        this(rVar, str, Collections.emptyList(), Collections.emptyList(), -1L, LimitType.LIMIT_TO_FIRST, null, null);
    }
}
