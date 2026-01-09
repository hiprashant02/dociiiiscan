package com.google.firebase.firestore.core;

import com.google.firebase.firestore.core.OrderBy;
import com.google.firestore.v1.Value;
import com.microsoft.identity.common.java.eststelemetry.SchemaConstants;
import java.util.List;
/* compiled from: Bound.java */
/* loaded from: classes2.dex */
public final class i {

    /* renamed from: a  reason: collision with root package name */
    private final boolean f18712a;

    /* renamed from: b  reason: collision with root package name */
    private final List<Value> f18713b;

    public i(List<Value> list, boolean z10) {
        this.f18713b = list;
        this.f18712a = z10;
    }

    private int a(List<OrderBy> list, com.google.firebase.firestore.model.h hVar) {
        boolean z10;
        boolean z11;
        int i10;
        if (this.f18713b.size() <= list.size()) {
            z10 = true;
        } else {
            z10 = false;
        }
        xc.b.d(z10, "Bound has more components than query's orderBy", new Object[0]);
        int i11 = 0;
        for (int i12 = 0; i12 < this.f18713b.size(); i12++) {
            OrderBy orderBy = list.get(i12);
            Value value = this.f18713b.get(i12);
            if (orderBy.f18660b.equals(com.google.firebase.firestore.model.p.f19121b)) {
                xc.b.d(com.google.firebase.firestore.model.v.B(value), "Bound has a non-key value where the key path is being used %s", value);
                i10 = com.google.firebase.firestore.model.k.e(value.v()).compareTo(hVar.getKey());
            } else {
                Value l10 = hVar.l(orderBy.c());
                if (l10 != null) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                xc.b.d(z11, "Field should exist since document matched the orderBy already.", new Object[0]);
                i10 = com.google.firebase.firestore.model.v.i(value, l10);
            }
            if (orderBy.b().equals(OrderBy.Direction.DESCENDING)) {
                i10 *= -1;
            }
            i11 = i10;
            if (i11 != 0) {
                break;
            }
        }
        return i11;
    }

    public List<Value> b() {
        return this.f18713b;
    }

    public boolean c() {
        return this.f18712a;
    }

    public String d() {
        StringBuilder sb2 = new StringBuilder();
        boolean z10 = true;
        for (Value value : this.f18713b) {
            if (!z10) {
                sb2.append(SchemaConstants.SEPARATOR_COMMA);
            }
            sb2.append(com.google.firebase.firestore.model.v.b(value));
            z10 = false;
        }
        return sb2.toString();
    }

    public boolean e(List<OrderBy> list, com.google.firebase.firestore.model.h hVar) {
        int a10 = a(list, hVar);
        if (this.f18712a) {
            if (a10 >= 0) {
                return true;
            }
        } else if (a10 > 0) {
            return true;
        }
        return false;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || i.class != obj.getClass()) {
            return false;
        }
        i iVar = (i) obj;
        if (this.f18712a == iVar.f18712a && this.f18713b.equals(iVar.f18713b)) {
            return true;
        }
        return false;
    }

    public boolean f(List<OrderBy> list, com.google.firebase.firestore.model.h hVar) {
        int a10 = a(list, hVar);
        if (this.f18712a) {
            if (a10 <= 0) {
                return true;
            }
        } else if (a10 < 0) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return ((this.f18712a ? 1 : 0) * 31) + this.f18713b.hashCode();
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Bound(inclusive=");
        sb2.append(this.f18712a);
        sb2.append(", position=");
        for (int i10 = 0; i10 < this.f18713b.size(); i10++) {
            if (i10 > 0) {
                sb2.append(" and ");
            }
            sb2.append(com.google.firebase.firestore.model.v.b(this.f18713b.get(i10)));
        }
        sb2.append(")");
        return sb2.toString();
    }
}
