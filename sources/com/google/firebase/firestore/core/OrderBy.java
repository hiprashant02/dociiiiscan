package com.google.firebase.firestore.core;

import com.google.firestore.v1.Value;
import com.microsoft.identity.common.java.cache.CacheKeyValueDelegate;
/* loaded from: classes2.dex */
public class OrderBy {

    /* renamed from: a  reason: collision with root package name */
    private final Direction f18659a;

    /* renamed from: b  reason: collision with root package name */
    final com.google.firebase.firestore.model.p f18660b;

    /* loaded from: classes2.dex */
    public enum Direction {
        ASCENDING(1),
        DESCENDING(-1);
        
        private final int comparisonModifier;

        Direction(int i10) {
            this.comparisonModifier = i10;
        }

        int getComparisonModifier() {
            return this.comparisonModifier;
        }
    }

    private OrderBy(Direction direction, com.google.firebase.firestore.model.p pVar) {
        this.f18659a = direction;
        this.f18660b = pVar;
    }

    public static OrderBy d(Direction direction, com.google.firebase.firestore.model.p pVar) {
        return new OrderBy(direction, pVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int a(com.google.firebase.firestore.model.h hVar, com.google.firebase.firestore.model.h hVar2) {
        boolean z10;
        int comparisonModifier;
        int i10;
        if (this.f18660b.equals(com.google.firebase.firestore.model.p.f19121b)) {
            comparisonModifier = this.f18659a.getComparisonModifier();
            i10 = hVar.getKey().compareTo(hVar2.getKey());
        } else {
            Value l10 = hVar.l(this.f18660b);
            Value l11 = hVar2.l(this.f18660b);
            if (l10 != null && l11 != null) {
                z10 = true;
            } else {
                z10 = false;
            }
            xc.b.d(z10, "Trying to compare documents on fields that don't exist.", new Object[0]);
            comparisonModifier = this.f18659a.getComparisonModifier();
            i10 = com.google.firebase.firestore.model.v.i(l10, l11);
        }
        return comparisonModifier * i10;
    }

    public Direction b() {
        return this.f18659a;
    }

    public com.google.firebase.firestore.model.p c() {
        return this.f18660b;
    }

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof OrderBy)) {
            return false;
        }
        OrderBy orderBy = (OrderBy) obj;
        if (this.f18659a != orderBy.f18659a || !this.f18660b.equals(orderBy.f18660b)) {
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((899 + this.f18659a.hashCode()) * 31) + this.f18660b.hashCode();
    }

    public String toString() {
        String str;
        StringBuilder sb2 = new StringBuilder();
        if (this.f18659a == Direction.ASCENDING) {
            str = "";
        } else {
            str = CacheKeyValueDelegate.CACHE_VALUE_SEPARATOR;
        }
        sb2.append(str);
        sb2.append(this.f18660b.c());
        return sb2.toString();
    }
}
