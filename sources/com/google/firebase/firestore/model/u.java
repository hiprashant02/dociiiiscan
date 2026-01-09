package com.google.firebase.firestore.model;

import com.google.firebase.firestore.core.FieldFilter;
import com.google.firebase.firestore.core.OrderBy;
import com.google.firebase.firestore.core.k0;
import com.google.firebase.firestore.model.FieldIndex;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
/* compiled from: TargetIndexMatcher.java */
/* loaded from: classes2.dex */
public class u {

    /* renamed from: a  reason: collision with root package name */
    private final String f19128a;

    /* renamed from: b  reason: collision with root package name */
    private FieldFilter f19129b;

    /* renamed from: c  reason: collision with root package name */
    private final List<FieldFilter> f19130c;

    /* renamed from: d  reason: collision with root package name */
    private final List<OrderBy> f19131d;

    public u(k0 k0Var) {
        String f10;
        boolean z10;
        if (k0Var.d() != null) {
            f10 = k0Var.d();
        } else {
            f10 = k0Var.n().f();
        }
        this.f19128a = f10;
        this.f19131d = k0Var.m();
        this.f19129b = null;
        this.f19130c = new ArrayList();
        Iterator<com.google.firebase.firestore.core.o> it2 = k0Var.h().iterator();
        while (it2.hasNext()) {
            FieldFilter fieldFilter = (FieldFilter) it2.next();
            if (fieldFilter.j()) {
                FieldFilter fieldFilter2 = this.f19129b;
                if (fieldFilter2 != null && !fieldFilter2.g().equals(fieldFilter.g())) {
                    z10 = false;
                } else {
                    z10 = true;
                }
                xc.b.d(z10, "Only a single inequality is supported", new Object[0]);
                this.f19129b = fieldFilter;
            } else {
                this.f19130c.add(fieldFilter);
            }
        }
    }

    private boolean a(FieldIndex.Segment segment) {
        for (FieldFilter fieldFilter : this.f19130c) {
            if (b(fieldFilter, segment)) {
                return true;
            }
        }
        return false;
    }

    private boolean b(FieldFilter fieldFilter, FieldIndex.Segment segment) {
        boolean z10;
        if (fieldFilter == null || !fieldFilter.g().equals(segment.c())) {
            return false;
        }
        if (!fieldFilter.h().equals(FieldFilter.Operator.ARRAY_CONTAINS) && !fieldFilter.h().equals(FieldFilter.Operator.ARRAY_CONTAINS_ANY)) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (segment.d().equals(FieldIndex.Segment.Kind.CONTAINS) != z10) {
            return false;
        }
        return true;
    }

    private boolean c(OrderBy orderBy, FieldIndex.Segment segment) {
        if (!orderBy.c().equals(segment.c())) {
            return false;
        }
        if ((!segment.d().equals(FieldIndex.Segment.Kind.ASCENDING) || !orderBy.b().equals(OrderBy.Direction.ASCENDING)) && (!segment.d().equals(FieldIndex.Segment.Kind.DESCENDING) || !orderBy.b().equals(OrderBy.Direction.DESCENDING))) {
            return false;
        }
        return true;
    }

    public boolean d(FieldIndex fieldIndex) {
        xc.b.d(fieldIndex.d().equals(this.f19128a), "Collection IDs do not match", new Object[0]);
        FieldIndex.Segment c10 = fieldIndex.c();
        if (c10 != null && !a(c10)) {
            return false;
        }
        Iterator<OrderBy> it2 = this.f19131d.iterator();
        List<FieldIndex.Segment> e10 = fieldIndex.e();
        int i10 = 0;
        while (i10 < e10.size() && a(e10.get(i10))) {
            i10++;
        }
        if (i10 == e10.size()) {
            return true;
        }
        if (this.f19129b != null) {
            FieldIndex.Segment segment = e10.get(i10);
            if (!b(this.f19129b, segment) || !c(it2.next(), segment)) {
                return false;
            }
            i10++;
        }
        while (i10 < e10.size()) {
            FieldIndex.Segment segment2 = e10.get(i10);
            if (!it2.hasNext() || !c(it2.next(), segment2)) {
                return false;
            }
            i10++;
        }
        return true;
    }
}
