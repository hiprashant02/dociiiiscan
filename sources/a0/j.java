package a0;

import android.util.Rational;
import android.util.Size;
import androidx.camera.core.impl.p2;
import androidx.camera.core.impl.w;
import androidx.camera.core.impl.x0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import y.a;
/* compiled from: SupportedOutputSizesSorterLegacy.java */
/* loaded from: classes.dex */
class j {

    /* renamed from: a  reason: collision with root package name */
    private final int f30a;

    /* renamed from: b  reason: collision with root package name */
    private final int f31b;

    /* renamed from: c  reason: collision with root package name */
    private final Rational f32c;

    /* renamed from: d  reason: collision with root package name */
    private final boolean f33d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public j(w wVar, Rational rational) {
        this.f30a = wVar.a();
        this.f31b = wVar.d();
        this.f32c = rational;
        boolean z10 = true;
        if (rational != null && rational.getNumerator() < rational.getDenominator()) {
            z10 = false;
        }
        this.f33d = z10;
    }

    private static Size a(Size size, int i10, int i11, int i12) {
        if (size != null && e(i10, i11, i12)) {
            return new Size(size.getHeight(), size.getWidth());
        }
        return size;
    }

    private static Rational b(Size size, List<Size> list) {
        if (size == null) {
            return null;
        }
        for (Rational rational : i.k(list)) {
            if (y.a.a(size, rational)) {
                return rational;
            }
        }
        return new Rational(size.getWidth(), size.getHeight());
    }

    private Rational c(x0 x0Var, List<Size> list) {
        if (x0Var.z()) {
            return i.n(x0Var.C(), this.f33d);
        }
        Size d10 = d(x0Var);
        if (d10 != null) {
            return b(d10, list);
        }
        return null;
    }

    private Size d(x0 x0Var) {
        return a(x0Var.M(null), x0Var.E(0), this.f31b, this.f30a);
    }

    private static boolean e(int i10, int i11, int i12) {
        boolean z10;
        int b10 = y.b.b(i10);
        if (1 == i11) {
            z10 = true;
        } else {
            z10 = false;
        }
        int a10 = y.b.a(b10, i12, z10);
        if (a10 != 90 && a10 != 270) {
            return false;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public List<Size> f(List<Size> list, p2<?> p2Var) {
        if (list.isEmpty()) {
            return list;
        }
        ArrayList<Size> arrayList = new ArrayList(list);
        Collections.sort(arrayList, new y.c(true));
        ArrayList arrayList2 = new ArrayList();
        x0 x0Var = (x0) p2Var;
        Size i10 = x0Var.i(null);
        Size size = (Size) arrayList.get(0);
        if (i10 == null || e0.c.b(size) < e0.c.b(i10)) {
            i10 = size;
        }
        Size d10 = d(x0Var);
        Size size2 = e0.c.f41746c;
        int b10 = e0.c.b(size2);
        if (e0.c.b(i10) < b10) {
            size2 = e0.c.f41744a;
        } else if (d10 != null && e0.c.b(d10) < b10) {
            size2 = d10;
        }
        for (Size size3 : arrayList) {
            if (e0.c.b(size3) <= e0.c.b(i10) && e0.c.b(size3) >= e0.c.b(size2) && !arrayList2.contains(size3)) {
                arrayList2.add(size3);
            }
        }
        if (!arrayList2.isEmpty()) {
            Rational c10 = c(x0Var, arrayList2);
            if (d10 == null) {
                d10 = x0Var.I(null);
            }
            ArrayList arrayList3 = new ArrayList();
            new HashMap();
            if (c10 == null) {
                arrayList3.addAll(arrayList2);
                if (d10 != null) {
                    i.q(arrayList3, d10, true);
                }
            } else {
                Map<Rational, List<Size>> o10 = i.o(arrayList2);
                if (d10 != null) {
                    for (Rational rational : o10.keySet()) {
                        i.q(o10.get(rational), d10, true);
                    }
                }
                ArrayList<Rational> arrayList4 = new ArrayList(o10.keySet());
                Collections.sort(arrayList4, new a.C0747a(c10, this.f32c));
                for (Rational rational2 : arrayList4) {
                    for (Size size4 : o10.get(rational2)) {
                        if (!arrayList3.contains(size4)) {
                            arrayList3.add(size4);
                        }
                    }
                }
            }
            return arrayList3;
        }
        throw new IllegalArgumentException("All supported output sizes are filtered out according to current resolution selection settings. \nminSize = " + size2 + "\nmaxSize = " + i10 + "\ninitial size list: " + arrayList);
    }
}
