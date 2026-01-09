package com.google.firebase.firestore.core;

import android.text.TextUtils;
import com.microsoft.identity.common.java.eststelemetry.SchemaConstants;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
/* loaded from: classes2.dex */
public class CompositeFilter extends o {

    /* renamed from: a */
    private final List<o> f18648a;

    /* renamed from: b */
    private final Operator f18649b;

    /* renamed from: c */
    private List<FieldFilter> f18650c;

    /* loaded from: classes2.dex */
    public enum Operator {
        AND("and"),
        OR("or");
        
        private final String text;

        Operator(String str) {
            this.text = str;
        }

        @Override // java.lang.Enum
        public String toString() {
            return this.text;
        }
    }

    public CompositeFilter(List<o> list, Operator operator) {
        this.f18648a = new ArrayList(list);
        this.f18649b = operator;
    }

    private FieldFilter g(xc.k<FieldFilter, Boolean> kVar) {
        for (FieldFilter fieldFilter : d()) {
            if (kVar.apply(fieldFilter).booleanValue()) {
                return fieldFilter;
            }
        }
        return null;
    }

    public static /* synthetic */ Boolean m(FieldFilter fieldFilter) {
        return Boolean.valueOf(fieldFilter.j());
    }

    @Override // com.google.firebase.firestore.core.o
    public String a() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f18649b.toString() + "(");
        sb2.append(TextUtils.join(SchemaConstants.SEPARATOR_COMMA, this.f18648a));
        sb2.append(")");
        return sb2.toString();
    }

    @Override // com.google.firebase.firestore.core.o
    public List<o> b() {
        return Collections.unmodifiableList(this.f18648a);
    }

    @Override // com.google.firebase.firestore.core.o
    public com.google.firebase.firestore.model.p c() {
        FieldFilter g10 = g(new k());
        if (g10 != null) {
            return g10.g();
        }
        return null;
    }

    @Override // com.google.firebase.firestore.core.o
    public List<FieldFilter> d() {
        List<FieldFilter> list = this.f18650c;
        if (list != null) {
            return Collections.unmodifiableList(list);
        }
        this.f18650c = new ArrayList();
        for (o oVar : this.f18648a) {
            this.f18650c.addAll(oVar.d());
        }
        return Collections.unmodifiableList(this.f18650c);
    }

    @Override // com.google.firebase.firestore.core.o
    public boolean e(com.google.firebase.firestore.model.h hVar) {
        if (i()) {
            for (o oVar : this.f18648a) {
                if (!oVar.e(hVar)) {
                    return false;
                }
            }
            return true;
        }
        for (o oVar2 : this.f18648a) {
            if (oVar2.e(hVar)) {
                return true;
            }
        }
        return false;
    }

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof CompositeFilter)) {
            return false;
        }
        CompositeFilter compositeFilter = (CompositeFilter) obj;
        if (this.f18649b != compositeFilter.f18649b || !this.f18648a.equals(compositeFilter.f18648a)) {
            return false;
        }
        return true;
    }

    public Operator h() {
        return this.f18649b;
    }

    public int hashCode() {
        return ((1147 + this.f18649b.hashCode()) * 31) + this.f18648a.hashCode();
    }

    public boolean i() {
        if (this.f18649b == Operator.AND) {
            return true;
        }
        return false;
    }

    public boolean j() {
        if (this.f18649b == Operator.OR) {
            return true;
        }
        return false;
    }

    public boolean k() {
        for (o oVar : this.f18648a) {
            if (oVar instanceof CompositeFilter) {
                return false;
            }
        }
        return true;
    }

    public boolean l() {
        if (k() && i()) {
            return true;
        }
        return false;
    }

    public CompositeFilter n(List<o> list) {
        ArrayList arrayList = new ArrayList(this.f18648a);
        arrayList.addAll(list);
        return new CompositeFilter(arrayList, this.f18649b);
    }

    public String toString() {
        return a();
    }
}
