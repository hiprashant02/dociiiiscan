package xc;

import com.google.firebase.firestore.core.CompositeFilter;
import com.google.firebase.firestore.core.FieldFilter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
/* compiled from: LogicUtils.java */
/* loaded from: classes2.dex */
public class m {
    protected static com.google.firebase.firestore.core.o a(com.google.firebase.firestore.core.o oVar) {
        f(oVar);
        if (l(oVar)) {
            return oVar;
        }
        CompositeFilter compositeFilter = (CompositeFilter) oVar;
        List<com.google.firebase.firestore.core.o> b10 = compositeFilter.b();
        if (b10.size() == 1) {
            return a(b10.get(0));
        }
        if (compositeFilter.k()) {
            return compositeFilter;
        }
        ArrayList<com.google.firebase.firestore.core.o> arrayList = new ArrayList();
        for (com.google.firebase.firestore.core.o oVar2 : b10) {
            arrayList.add(a(oVar2));
        }
        ArrayList arrayList2 = new ArrayList();
        for (com.google.firebase.firestore.core.o oVar3 : arrayList) {
            if (oVar3 instanceof FieldFilter) {
                arrayList2.add(oVar3);
            } else if (oVar3 instanceof CompositeFilter) {
                CompositeFilter compositeFilter2 = (CompositeFilter) oVar3;
                if (compositeFilter2.h().equals(compositeFilter.h())) {
                    arrayList2.addAll(compositeFilter2.b());
                } else {
                    arrayList2.add(compositeFilter2);
                }
            }
        }
        if (arrayList2.size() == 1) {
            return (com.google.firebase.firestore.core.o) arrayList2.get(0);
        }
        return new CompositeFilter(arrayList2, compositeFilter.h());
    }

    private static com.google.firebase.firestore.core.o b(CompositeFilter compositeFilter, CompositeFilter compositeFilter2) {
        boolean z10;
        CompositeFilter compositeFilter3;
        if (!compositeFilter.b().isEmpty() && !compositeFilter2.b().isEmpty()) {
            z10 = true;
        } else {
            z10 = false;
        }
        b.d(z10, "Found an empty composite filter", new Object[0]);
        if (compositeFilter.i() && compositeFilter2.i()) {
            return compositeFilter.n(compositeFilter2.b());
        }
        if (compositeFilter.j()) {
            compositeFilter3 = compositeFilter;
        } else {
            compositeFilter3 = compositeFilter2;
        }
        if (compositeFilter.j()) {
            compositeFilter = compositeFilter2;
        }
        ArrayList arrayList = new ArrayList();
        for (com.google.firebase.firestore.core.o oVar : compositeFilter3.b()) {
            arrayList.add(e(oVar, compositeFilter));
        }
        return new CompositeFilter(arrayList, CompositeFilter.Operator.OR);
    }

    private static com.google.firebase.firestore.core.o c(FieldFilter fieldFilter, CompositeFilter compositeFilter) {
        if (compositeFilter.i()) {
            return compositeFilter.n(Collections.singletonList(fieldFilter));
        }
        ArrayList arrayList = new ArrayList();
        for (com.google.firebase.firestore.core.o oVar : compositeFilter.b()) {
            arrayList.add(e(fieldFilter, oVar));
        }
        return new CompositeFilter(arrayList, CompositeFilter.Operator.OR);
    }

    private static com.google.firebase.firestore.core.o d(FieldFilter fieldFilter, FieldFilter fieldFilter2) {
        return new CompositeFilter(Arrays.asList(fieldFilter, fieldFilter2), CompositeFilter.Operator.AND);
    }

    protected static com.google.firebase.firestore.core.o e(com.google.firebase.firestore.core.o oVar, com.google.firebase.firestore.core.o oVar2) {
        com.google.firebase.firestore.core.o b10;
        f(oVar);
        f(oVar2);
        boolean z10 = oVar instanceof FieldFilter;
        if (z10 && (oVar2 instanceof FieldFilter)) {
            b10 = d((FieldFilter) oVar, (FieldFilter) oVar2);
        } else if (z10 && (oVar2 instanceof CompositeFilter)) {
            b10 = c((FieldFilter) oVar, (CompositeFilter) oVar2);
        } else if ((oVar instanceof CompositeFilter) && (oVar2 instanceof FieldFilter)) {
            b10 = c((FieldFilter) oVar2, (CompositeFilter) oVar);
        } else {
            b10 = b((CompositeFilter) oVar, (CompositeFilter) oVar2);
        }
        return a(b10);
    }

    private static void f(com.google.firebase.firestore.core.o oVar) {
        boolean z10;
        if (!(oVar instanceof FieldFilter) && !(oVar instanceof CompositeFilter)) {
            z10 = false;
        } else {
            z10 = true;
        }
        b.d(z10, "Only field filters and composite filters are accepted.", new Object[0]);
    }

    protected static com.google.firebase.firestore.core.o g(com.google.firebase.firestore.core.o oVar) {
        boolean z10;
        f(oVar);
        if (oVar instanceof FieldFilter) {
            return oVar;
        }
        CompositeFilter compositeFilter = (CompositeFilter) oVar;
        if (compositeFilter.b().size() == 1) {
            return g(oVar.b().get(0));
        }
        ArrayList arrayList = new ArrayList();
        for (com.google.firebase.firestore.core.o oVar2 : compositeFilter.b()) {
            arrayList.add(g(oVar2));
        }
        com.google.firebase.firestore.core.o a10 = a(new CompositeFilter(arrayList, compositeFilter.h()));
        if (j(a10)) {
            return a10;
        }
        b.d(a10 instanceof CompositeFilter, "field filters are already in DNF form.", new Object[0]);
        CompositeFilter compositeFilter2 = (CompositeFilter) a10;
        b.d(compositeFilter2.i(), "Disjunction of filters all of which are already in DNF form is itself in DNF form.", new Object[0]);
        if (compositeFilter2.b().size() > 1) {
            z10 = true;
        } else {
            z10 = false;
        }
        b.d(z10, "Single-filter composite filters are already in DNF form.", new Object[0]);
        com.google.firebase.firestore.core.o oVar3 = compositeFilter2.b().get(0);
        for (int i10 = 1; i10 < compositeFilter2.b().size(); i10++) {
            oVar3 = e(oVar3, compositeFilter2.b().get(i10));
        }
        return oVar3;
    }

    public static List<com.google.firebase.firestore.core.o> h(CompositeFilter compositeFilter) {
        if (compositeFilter.b().isEmpty()) {
            return Collections.emptyList();
        }
        com.google.firebase.firestore.core.o g10 = g(compositeFilter);
        b.d(j(g10), "computeDistributedNormalForm did not result in disjunctive normal form", new Object[0]);
        if (!l(g10) && !k(g10)) {
            return g10.b();
        }
        return Collections.singletonList(g10);
    }

    private static boolean i(com.google.firebase.firestore.core.o oVar) {
        if (oVar instanceof CompositeFilter) {
            CompositeFilter compositeFilter = (CompositeFilter) oVar;
            if (compositeFilter.j()) {
                for (com.google.firebase.firestore.core.o oVar2 : compositeFilter.b()) {
                    if (!l(oVar2) && !k(oVar2)) {
                        return false;
                    }
                }
                return true;
            }
        }
        return false;
    }

    private static boolean j(com.google.firebase.firestore.core.o oVar) {
        if (!l(oVar) && !k(oVar) && !i(oVar)) {
            return false;
        }
        return true;
    }

    private static boolean k(com.google.firebase.firestore.core.o oVar) {
        if ((oVar instanceof CompositeFilter) && ((CompositeFilter) oVar).l()) {
            return true;
        }
        return false;
    }

    private static boolean l(com.google.firebase.firestore.core.o oVar) {
        return oVar instanceof FieldFilter;
    }
}
