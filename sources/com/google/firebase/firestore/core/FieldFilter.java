package com.google.firebase.firestore.core;

import com.google.firestore.v1.Value;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
/* loaded from: classes2.dex */
public class FieldFilter extends o {

    /* renamed from: a  reason: collision with root package name */
    private final Operator f18653a;

    /* renamed from: b  reason: collision with root package name */
    private final Value f18654b;

    /* renamed from: c  reason: collision with root package name */
    private final com.google.firebase.firestore.model.p f18655c;

    /* loaded from: classes2.dex */
    public enum Operator {
        LESS_THAN("<"),
        LESS_THAN_OR_EQUAL("<="),
        EQUAL("=="),
        NOT_EQUAL("!="),
        GREATER_THAN(">"),
        GREATER_THAN_OR_EQUAL(">="),
        ARRAY_CONTAINS("array_contains"),
        ARRAY_CONTAINS_ANY("array_contains_any"),
        IN("in"),
        NOT_IN("not_in");
        
        private final String text;

        Operator(String str) {
            this.text = str;
        }

        @Override // java.lang.Enum
        public String toString() {
            return this.text;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f18656a;

        static {
            int[] iArr = new int[Operator.values().length];
            f18656a = iArr;
            try {
                iArr[Operator.LESS_THAN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f18656a[Operator.LESS_THAN_OR_EQUAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f18656a[Operator.EQUAL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f18656a[Operator.NOT_EQUAL.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f18656a[Operator.GREATER_THAN.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f18656a[Operator.GREATER_THAN_OR_EQUAL.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public FieldFilter(com.google.firebase.firestore.model.p pVar, Operator operator, Value value) {
        this.f18655c = pVar;
        this.f18653a = operator;
        this.f18654b = value;
    }

    public static FieldFilter f(com.google.firebase.firestore.model.p pVar, Operator operator, Value value) {
        boolean z10;
        if (pVar.p()) {
            if (operator == Operator.IN) {
                return new a0(pVar, value);
            }
            if (operator == Operator.NOT_IN) {
                return new b0(pVar, value);
            }
            if (operator != Operator.ARRAY_CONTAINS && operator != Operator.ARRAY_CONTAINS_ANY) {
                z10 = true;
            } else {
                z10 = false;
            }
            xc.b.d(z10, operator.toString() + "queries don't make sense on document keys", new Object[0]);
            return new z(pVar, operator, value);
        } else if (operator == Operator.ARRAY_CONTAINS) {
            return new f(pVar, value);
        } else {
            if (operator == Operator.IN) {
                return new y(pVar, value);
            }
            if (operator == Operator.ARRAY_CONTAINS_ANY) {
                return new e(pVar, value);
            }
            if (operator == Operator.NOT_IN) {
                return new f0(pVar, value);
            }
            return new FieldFilter(pVar, operator, value);
        }
    }

    @Override // com.google.firebase.firestore.core.o
    public String a() {
        return g().c() + h().toString() + com.google.firebase.firestore.model.v.b(i());
    }

    @Override // com.google.firebase.firestore.core.o
    public List<o> b() {
        return Collections.singletonList(this);
    }

    @Override // com.google.firebase.firestore.core.o
    public com.google.firebase.firestore.model.p c() {
        if (j()) {
            return g();
        }
        return null;
    }

    @Override // com.google.firebase.firestore.core.o
    public List<FieldFilter> d() {
        return Collections.singletonList(this);
    }

    @Override // com.google.firebase.firestore.core.o
    public boolean e(com.google.firebase.firestore.model.h hVar) {
        Value l10 = hVar.l(this.f18655c);
        if (this.f18653a == Operator.NOT_EQUAL) {
            if (l10 != null && k(com.google.firebase.firestore.model.v.i(l10, this.f18654b))) {
                return true;
            }
            return false;
        } else if (l10 != null && com.google.firebase.firestore.model.v.G(l10) == com.google.firebase.firestore.model.v.G(this.f18654b) && k(com.google.firebase.firestore.model.v.i(l10, this.f18654b))) {
            return true;
        } else {
            return false;
        }
    }

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof FieldFilter)) {
            return false;
        }
        FieldFilter fieldFilter = (FieldFilter) obj;
        if (this.f18653a != fieldFilter.f18653a || !this.f18655c.equals(fieldFilter.f18655c) || !this.f18654b.equals(fieldFilter.f18654b)) {
            return false;
        }
        return true;
    }

    public com.google.firebase.firestore.model.p g() {
        return this.f18655c;
    }

    public Operator h() {
        return this.f18653a;
    }

    public int hashCode() {
        return ((((1147 + this.f18653a.hashCode()) * 31) + this.f18655c.hashCode()) * 31) + this.f18654b.hashCode();
    }

    public Value i() {
        return this.f18654b;
    }

    public boolean j() {
        return Arrays.asList(Operator.LESS_THAN, Operator.LESS_THAN_OR_EQUAL, Operator.GREATER_THAN, Operator.GREATER_THAN_OR_EQUAL, Operator.NOT_EQUAL, Operator.NOT_IN).contains(this.f18653a);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public boolean k(int i10) {
        switch (a.f18656a[this.f18653a.ordinal()]) {
            case 1:
                if (i10 >= 0) {
                    return false;
                }
                return true;
            case 2:
                if (i10 > 0) {
                    return false;
                }
                return true;
            case 3:
                if (i10 != 0) {
                    return false;
                }
                return true;
            case 4:
                if (i10 == 0) {
                    return false;
                }
                return true;
            case 5:
                if (i10 <= 0) {
                    return false;
                }
                return true;
            case 6:
                if (i10 < 0) {
                    return false;
                }
                return true;
            default:
                throw xc.b.a("Unknown FieldFilter operator: %s", this.f18653a);
        }
    }

    public String toString() {
        return a();
    }
}
