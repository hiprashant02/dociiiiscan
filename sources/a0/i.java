package a0;

import android.util.Pair;
import android.util.Rational;
import android.util.Size;
import androidx.camera.core.impl.p2;
import androidx.camera.core.impl.w;
import androidx.camera.core.impl.x0;
import androidx.camera.core.n1;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import y.a;
/* compiled from: SupportedOutputSizesSorter.java */
/* loaded from: classes.dex */
public class i {

    /* renamed from: a  reason: collision with root package name */
    private final w f25a;

    /* renamed from: b  reason: collision with root package name */
    private final int f26b;

    /* renamed from: c  reason: collision with root package name */
    private final int f27c;

    /* renamed from: d  reason: collision with root package name */
    private final Rational f28d;

    /* renamed from: e  reason: collision with root package name */
    private final j f29e;

    public i(w wVar, Size size) {
        Rational i10;
        this.f25a = wVar;
        this.f26b = wVar.a();
        this.f27c = wVar.d();
        if (size != null) {
            i10 = h(size);
        } else {
            i10 = i(wVar);
        }
        this.f28d = i10;
        this.f29e = new j(wVar, i10);
    }

    private static LinkedHashMap<Rational, List<Size>> a(List<Size> list, i0.a aVar, Rational rational) {
        return b(o(list), aVar, rational);
    }

    private static LinkedHashMap<Rational, List<Size>> b(Map<Rational, List<Size>> map, i0.a aVar, Rational rational) {
        boolean z10 = true;
        if (rational != null && rational.getNumerator() < rational.getDenominator()) {
            z10 = false;
        }
        Rational n10 = n(aVar.b(), z10);
        if (aVar.a() == 0) {
            Rational n11 = n(aVar.b(), z10);
            Iterator it2 = new ArrayList(map.keySet()).iterator();
            while (it2.hasNext()) {
                Rational rational2 = (Rational) it2.next();
                if (!rational2.equals(n11)) {
                    map.remove(rational2);
                }
            }
        }
        ArrayList<Rational> arrayList = new ArrayList(map.keySet());
        Collections.sort(arrayList, new a.C0747a(n10, rational));
        LinkedHashMap<Rational, List<Size>> linkedHashMap = new LinkedHashMap<>();
        for (Rational rational3 : arrayList) {
            linkedHashMap.put(rational3, map.get(rational3));
        }
        return linkedHashMap;
    }

    private List<Size> c(List<Size> list, i0.c cVar, int i10) {
        if (cVar.a() == 1) {
            ArrayList arrayList = new ArrayList();
            arrayList.addAll(list);
            arrayList.addAll(this.f25a.e(i10));
            Collections.sort(arrayList, new y.c(true));
            return arrayList;
        }
        return list;
    }

    private static void d(LinkedHashMap<Rational, List<Size>> linkedHashMap, Size size) {
        int b10 = e0.c.b(size);
        for (Rational rational : linkedHashMap.keySet()) {
            List<Size> list = linkedHashMap.get(rational);
            ArrayList arrayList = new ArrayList();
            for (Size size2 : list) {
                if (e0.c.b(size2) <= b10) {
                    arrayList.add(size2);
                }
            }
            list.clear();
            list.addAll(arrayList);
        }
    }

    private static List<Size> e(List<Size> list, i0.b bVar, int i10, int i11, int i12) {
        if (bVar == null) {
            return list;
        }
        int b10 = y.b.b(i10);
        boolean z10 = true;
        if (i12 != 1) {
            z10 = false;
        }
        List<Size> a10 = bVar.a(new ArrayList(list), y.b.a(b10, i11, z10));
        if (list.containsAll(a10)) {
            return a10;
        }
        throw new IllegalArgumentException("The returned sizes list of the resolution filter must be a subset of the provided sizes list.");
    }

    private static void f(LinkedHashMap<Rational, List<Size>> linkedHashMap, i0.d dVar) {
        if (dVar == null) {
            return;
        }
        for (Rational rational : linkedHashMap.keySet()) {
            g(linkedHashMap.get(rational), dVar);
        }
    }

    private static void g(List<Size> list, i0.d dVar) {
        if (list.isEmpty()) {
            return;
        }
        Integer valueOf = Integer.valueOf(dVar.b());
        if (dVar.equals(i0.d.f44733c)) {
            return;
        }
        Size a10 = dVar.a();
        int intValue = valueOf.intValue();
        if (intValue != 0) {
            if (intValue != 1) {
                if (intValue != 2) {
                    if (intValue != 3) {
                        if (intValue == 4) {
                            r(list, a10, false);
                            return;
                        }
                        return;
                    }
                    r(list, a10, true);
                    return;
                }
                q(list, a10, false);
                return;
            }
            q(list, a10, true);
            return;
        }
        s(list, a10);
    }

    private Rational h(Size size) {
        return new Rational(size.getWidth(), size.getHeight());
    }

    private Rational i(w wVar) {
        List<Size> g10 = wVar.g(256);
        if (g10.isEmpty()) {
            return null;
        }
        Size size = (Size) Collections.max(g10, new y.c());
        return new Rational(size.getWidth(), size.getHeight());
    }

    private List<Size> j(List<Pair<Integer, Size[]>> list, int i10) {
        List<Size> l10 = l(list, i10);
        if (l10 == null) {
            l10 = this.f25a.g(i10);
        }
        ArrayList arrayList = new ArrayList(l10);
        Collections.sort(arrayList, new y.c(true));
        if (arrayList.isEmpty()) {
            n1.l("SupportedOutputSizesCollector", "The retrieved supported resolutions from camera info internal is empty. Format is " + i10 + ".");
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static List<Rational> k(List<Size> list) {
        boolean z10;
        ArrayList arrayList = new ArrayList();
        arrayList.add(y.a.f54957a);
        arrayList.add(y.a.f54959c);
        for (Size size : list) {
            Rational rational = new Rational(size.getWidth(), size.getHeight());
            if (!arrayList.contains(rational)) {
                Iterator it2 = arrayList.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        if (y.a.a(size, (Rational) it2.next())) {
                            z10 = true;
                            break;
                        }
                    } else {
                        z10 = false;
                        break;
                    }
                }
                if (!z10) {
                    arrayList.add(rational);
                }
            }
        }
        return arrayList;
    }

    private List<Size> l(List<Pair<Integer, Size[]>> list, int i10) {
        Size[] sizeArr;
        if (list != null) {
            for (Pair<Integer, Size[]> pair : list) {
                if (((Integer) pair.first).intValue() == i10) {
                    sizeArr = (Size[]) pair.second;
                    break;
                }
            }
        }
        sizeArr = null;
        if (sizeArr == null) {
            return null;
        }
        return Arrays.asList(sizeArr);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Rational n(int i10, boolean z10) {
        if (i10 != -1) {
            if (i10 != 0) {
                if (i10 != 1) {
                    n1.c("SupportedOutputSizesCollector", "Undefined target aspect ratio: " + i10);
                } else if (z10) {
                    return y.a.f54959c;
                } else {
                    return y.a.f54960d;
                }
            } else if (z10) {
                return y.a.f54957a;
            } else {
                return y.a.f54958b;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Map<Rational, List<Size>> o(List<Size> list) {
        HashMap hashMap = new HashMap();
        for (Rational rational : k(list)) {
            hashMap.put(rational, new ArrayList());
        }
        for (Size size : list) {
            for (Rational rational2 : hashMap.keySet()) {
                if (y.a.a(size, rational2)) {
                    ((List) hashMap.get(rational2)).add(size);
                }
            }
        }
        return hashMap;
    }

    public static List<Size> p(i0.c cVar, List<Size> list, Size size, int i10, Rational rational, int i11, int i12) {
        LinkedHashMap<Rational, List<Size>> a10 = a(list, cVar.b(), rational);
        if (size != null) {
            d(a10, size);
        }
        f(a10, cVar.d());
        ArrayList arrayList = new ArrayList();
        for (List<Size> list2 : a10.values()) {
            for (Size size2 : list2) {
                if (!arrayList.contains(size2)) {
                    arrayList.add(size2);
                }
            }
        }
        return e(arrayList, cVar.c(), i10, i11, i12);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void q(List<Size> list, Size size, boolean z10) {
        ArrayList arrayList = new ArrayList();
        for (int size2 = list.size() - 1; size2 >= 0; size2--) {
            Size size3 = list.get(size2);
            if (size3.getWidth() >= size.getWidth() && size3.getHeight() >= size.getHeight()) {
                break;
            }
            arrayList.add(0, size3);
        }
        list.removeAll(arrayList);
        Collections.reverse(list);
        if (z10) {
            list.addAll(arrayList);
        }
    }

    private static void r(List<Size> list, Size size, boolean z10) {
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < list.size(); i10++) {
            Size size2 = list.get(i10);
            if (size2.getWidth() <= size.getWidth() && size2.getHeight() <= size.getHeight()) {
                break;
            }
            arrayList.add(0, size2);
        }
        list.removeAll(arrayList);
        if (z10) {
            list.addAll(arrayList);
        }
    }

    private static void s(List<Size> list, Size size) {
        boolean contains = list.contains(size);
        list.clear();
        if (contains) {
            list.add(size);
        }
    }

    public List<Size> m(p2<?> p2Var) {
        x0 x0Var = (x0) p2Var;
        List<Size> H = x0Var.H(null);
        if (H != null) {
            return H;
        }
        i0.c P = x0Var.P(null);
        List<Size> j10 = j(x0Var.k(null), p2Var.n());
        if (P == null) {
            return this.f29e.f(j10, p2Var);
        }
        Size i10 = ((x0) p2Var).i(null);
        int E = x0Var.E(0);
        if (!p2Var.T(false)) {
            j10 = c(j10, P, p2Var.n());
        }
        return p(x0Var.l(), j10, i10, E, this.f28d, this.f26b, this.f27c);
    }
}
