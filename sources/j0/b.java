package j0;

import android.graphics.Rect;
import android.graphics.RectF;
import android.util.Pair;
import android.util.Rational;
import android.util.Size;
import androidx.camera.core.impl.CameraInternal;
import androidx.camera.core.impl.g1;
import androidx.camera.core.impl.p2;
import androidx.camera.core.impl.w;
import androidx.camera.core.impl.x0;
import androidx.camera.core.n1;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
/* compiled from: ResolutionsMerger.java */
/* loaded from: classes.dex */
public class b {

    /* renamed from: h  reason: collision with root package name */
    private static final double f46779h = Math.sqrt(2.3703703703703702d);

    /* renamed from: a  reason: collision with root package name */
    private final Size f46780a;

    /* renamed from: b  reason: collision with root package name */
    private final Rational f46781b;

    /* renamed from: c  reason: collision with root package name */
    private final Rational f46782c;

    /* renamed from: d  reason: collision with root package name */
    private final Set<p2<?>> f46783d;

    /* renamed from: e  reason: collision with root package name */
    private final a0.i f46784e;

    /* renamed from: f  reason: collision with root package name */
    private final w f46785f;

    /* renamed from: g  reason: collision with root package name */
    private final Map<p2<?>, List<Size>> f46786g;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ResolutionsMerger.java */
    /* loaded from: classes.dex */
    public static class a implements Comparator<Rational> {

        /* renamed from: a  reason: collision with root package name */
        private final Rational f46787a;

        /* renamed from: b  reason: collision with root package name */
        private final boolean f46788b;

        a(Rational rational, boolean z10) {
            this.f46787a = rational;
            this.f46788b = z10;
        }

        @Override // java.util.Comparator
        /* renamed from: a */
        public int compare(Rational rational, Rational rational2) {
            float c10 = b.c(rational, this.f46787a);
            float c11 = b.c(rational2, this.f46787a);
            if (this.f46788b) {
                return Float.compare(c11, c10);
            }
            return Float.compare(c10, c11);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public b(CameraInternal cameraInternal, Set<p2<?>> set) {
        this(y.m.m(cameraInternal.e().d()), cameraInternal.j(), set);
    }

    private static boolean A(Collection<Size> collection, Size size) {
        for (Size size2 : collection) {
            if (!y(size2, size)) {
                return true;
            }
        }
        return false;
    }

    private boolean B(Rational rational, Size size) {
        if (!this.f46781b.equals(rational) && !y.a.a(size, rational)) {
            return b(this.f46781b.floatValue(), rational.floatValue(), N(size).floatValue());
        }
        return false;
    }

    private boolean C(Size size, Size size2) {
        return B(N(size), size2);
    }

    private boolean D() {
        for (Size size : l()) {
            if (!y.a.a(size, this.f46782c)) {
                return true;
            }
        }
        return false;
    }

    private static List<Size> E(List<Size> list) {
        if (list.isEmpty()) {
            return list;
        }
        return new ArrayList(new LinkedHashSet(list));
    }

    static Rect F(Rect rect) {
        return new Rect(rect.top, rect.left, rect.bottom, rect.right);
    }

    private List<Size> G(List<Size> list, boolean z10) {
        Map<Rational, List<Size>> x10 = x(list);
        ArrayList arrayList = new ArrayList(x10.keySet());
        K(arrayList);
        ArrayList arrayList2 = new ArrayList();
        for (Rational rational : arrayList) {
            if (!rational.equals(y.a.f54959c) && !rational.equals(y.a.f54957a)) {
                List<Size> list2 = x10.get(rational);
                Objects.requireNonNull(list2);
                arrayList2.addAll(I(rational, list2, z10));
            }
        }
        return arrayList2;
    }

    private List<Size> H(List<Size> list) {
        ArrayList arrayList = new ArrayList();
        if (D()) {
            arrayList.addAll(I(this.f46781b, list, false));
        }
        arrayList.addAll(I(this.f46782c, list, false));
        arrayList.addAll(G(list, false));
        if (arrayList.isEmpty()) {
            n1.l("ResolutionsMerger", "Failed to find a parent resolution that does not result in double-cropping, this might due to camera not supporting 4:3 and 16:9resolutions or a strict ResolutionSelector settings. Starting resolution selection process with resolutions that might have a smaller FOV.");
            arrayList.addAll(G(list, true));
        }
        n1.a("ResolutionsMerger", "Parent resolutions: " + arrayList);
        return arrayList;
    }

    private List<Size> I(Rational rational, List<Size> list, boolean z10) {
        List<Size> g10 = g(rational, list);
        L(g10);
        HashSet hashSet = new HashSet(g10);
        for (p2<?> p2Var : this.f46783d) {
            List<Size> v10 = v(p2Var);
            if (!z10) {
                v10 = d(rational, v10);
            }
            if (v10.isEmpty()) {
                return new ArrayList();
            }
            g10 = f(v10, g10);
            hashSet.retainAll(p(v10, g10));
        }
        ArrayList arrayList = new ArrayList();
        for (Size size : g10) {
            if (!hashSet.contains(size)) {
                arrayList.add(size);
            }
        }
        return arrayList;
    }

    private boolean J() {
        boolean z10;
        i0.c P;
        Iterator<p2<?>> it2 = this.f46783d.iterator();
        while (true) {
            z10 = false;
            if (!it2.hasNext()) {
                break;
            }
            p2<?> next = it2.next();
            if (!next.T(false) && (next instanceof x0) && (P = ((x0) next).P(null)) != null) {
                z10 = true;
                if (P.a() == 1) {
                    break;
                }
            }
        }
        return z10;
    }

    private void K(List<Rational> list) {
        Collections.sort(list, new a(M(this.f46780a), true));
    }

    static void L(List<Size> list) {
        Collections.sort(list, new y.c(true));
    }

    private static Rational M(Size size) {
        return new Rational(size.getWidth(), size.getHeight());
    }

    private static Rational N(Size size) {
        Rational rational = y.a.f54957a;
        if (y.a.a(size, rational)) {
            return rational;
        }
        Rational rational2 = y.a.f54959c;
        if (y.a.a(size, rational2)) {
            return rational2;
        }
        return M(size);
    }

    private boolean b(float f10, float f11, float f12) {
        int i10;
        int i11 = (f10 > f11 ? 1 : (f10 == f11 ? 0 : -1));
        if (i11 == 0 || f11 == f12) {
            return false;
        }
        if (i11 > 0) {
            if (f11 >= f12) {
                return false;
            }
            return true;
        } else if (i10 <= 0) {
            return false;
        } else {
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static float c(Rational rational, Rational rational2) {
        float floatValue = rational.floatValue();
        float floatValue2 = rational2.floatValue();
        if (floatValue > floatValue2) {
            return floatValue2 / floatValue;
        }
        return floatValue / floatValue2;
    }

    private List<Size> d(Rational rational, List<Size> list) {
        ArrayList arrayList = new ArrayList();
        for (Size size : list) {
            if (!B(rational, size)) {
                arrayList.add(size);
            }
        }
        return arrayList;
    }

    private static List<Size> e(List<Size> list) {
        Rational rational;
        HashMap hashMap = new HashMap();
        ArrayList arrayList = new ArrayList();
        for (Size size : list) {
            Iterator it2 = hashMap.keySet().iterator();
            while (true) {
                if (it2.hasNext()) {
                    rational = (Rational) it2.next();
                    if (y.a.a(size, rational)) {
                        break;
                    }
                } else {
                    rational = null;
                    break;
                }
            }
            if (rational != null) {
                Size size2 = (Size) hashMap.get(rational);
                Objects.requireNonNull(size2);
                if (size.getHeight() <= size2.getHeight()) {
                    if (size.getWidth() <= size2.getWidth()) {
                        if (size.getWidth() == size2.getWidth() && size.getHeight() == size2.getHeight()) {
                        }
                    }
                }
            } else {
                rational = M(size);
            }
            arrayList.add(size);
            hashMap.put(rational, size);
        }
        return arrayList;
    }

    static List<Size> f(Collection<Size> collection, List<Size> list) {
        if (!collection.isEmpty() && !list.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            for (Size size : list) {
                if (A(collection, size)) {
                    arrayList.add(size);
                }
            }
            return arrayList;
        }
        return new ArrayList();
    }

    static List<Size> g(Rational rational, List<Size> list) {
        ArrayList arrayList = new ArrayList();
        for (Size size : list) {
            if (y.a.a(size, rational)) {
                arrayList.add(size);
            }
        }
        return arrayList;
    }

    private static Rational h(Size size) {
        if (size.getWidth() / size.getHeight() > f46779h) {
            return y.a.f54959c;
        }
        return y.a.f54957a;
    }

    private List<Size> i() {
        return this.f46785f.e(34);
    }

    private List<Size> j() {
        return this.f46785f.g(34);
    }

    private static Rect k(Rational rational, Size size) {
        RectF rectF;
        RectF rectF2;
        int width = size.getWidth();
        int height = size.getHeight();
        Rational M = M(size);
        if (rational.floatValue() == M.floatValue()) {
            rectF2 = new RectF(0.0f, 0.0f, width, height);
        } else {
            if (rational.floatValue() > M.floatValue()) {
                float f10 = width;
                float floatValue = f10 / rational.floatValue();
                float f11 = (height - floatValue) / 2.0f;
                rectF = new RectF(0.0f, f11, f10, floatValue + f11);
            } else {
                float f12 = height;
                float floatValue2 = rational.floatValue() * f12;
                float f13 = (width - floatValue2) / 2.0f;
                rectF = new RectF(f13, 0.0f, floatValue2 + f13, f12);
            }
            rectF2 = rectF;
        }
        Rect rect = new Rect();
        rectF2.round(rect);
        return rect;
    }

    private Set<Size> l() {
        HashSet hashSet = new HashSet();
        for (p2<?> p2Var : this.f46783d) {
            hashSet.addAll(v(p2Var));
        }
        return hashSet;
    }

    static Rect m(Size size, Size size2) {
        return k(M(size2), size);
    }

    private static Rational n(Rational rational) {
        Rational rational2 = y.a.f54957a;
        if (rational.equals(rational2)) {
            return y.a.f54959c;
        }
        if (rational.equals(y.a.f54959c)) {
            return rational2;
        }
        throw new IllegalArgumentException("Invalid sensor aspect-ratio: " + rational);
    }

    static List<Size> p(Collection<Size> collection, List<Size> list) {
        if (!collection.isEmpty() && !list.isEmpty()) {
            List<Size> E = E(list);
            ArrayList arrayList = new ArrayList();
            for (Size size : E) {
                if (z(collection, size)) {
                    arrayList.add(size);
                }
            }
            if (!arrayList.isEmpty()) {
                arrayList.remove(arrayList.size() - 1);
            }
            return arrayList;
        }
        return new ArrayList();
    }

    private Pair<Rect, Size> t(Rect rect, p2<?> p2Var, boolean z10) {
        Size q10;
        if (z10) {
            q10 = r(y.m.m(rect), p2Var);
        } else {
            Size m10 = y.m.m(rect);
            q10 = q(m10, p2Var);
            rect = m(m10, q10);
        }
        return new Pair<>(rect, q10);
    }

    private static Rational u(Size size) {
        Rational h10 = h(size);
        n1.a("ResolutionsMerger", "The closer aspect ratio to the sensor size (" + size + ") is " + h10 + ".");
        return h10;
    }

    private List<Size> v(p2<?> p2Var) {
        if (this.f46783d.contains(p2Var)) {
            if (this.f46786g.containsKey(p2Var)) {
                List<Size> list = this.f46786g.get(p2Var);
                Objects.requireNonNull(list);
                return list;
            }
            List<Size> e10 = e(this.f46784e.m(p2Var));
            this.f46786g.put(p2Var, e10);
            return e10;
        }
        throw new IllegalArgumentException("Invalid child config: " + p2Var);
    }

    private static List<Size> w(List<Pair<Integer, Size[]>> list) {
        for (Pair<Integer, Size[]> pair : list) {
            if (((Integer) pair.first).equals(34)) {
                return Arrays.asList((Size[]) pair.second);
            }
        }
        return new ArrayList();
    }

    private Map<Rational, List<Size>> x(List<Size> list) {
        List list2;
        HashMap hashMap = new HashMap();
        Rational rational = y.a.f54957a;
        hashMap.put(rational, new ArrayList());
        Rational rational2 = y.a.f54959c;
        hashMap.put(rational2, new ArrayList());
        ArrayList arrayList = new ArrayList();
        arrayList.add(rational);
        arrayList.add(rational2);
        for (Size size : list) {
            if (size.getHeight() > 0) {
                Iterator it2 = arrayList.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        Rational rational3 = (Rational) it2.next();
                        if (y.a.a(size, rational3)) {
                            list2 = (List) hashMap.get(rational3);
                            break;
                        }
                    } else {
                        list2 = null;
                        break;
                    }
                }
                if (list2 == null) {
                    list2 = new ArrayList();
                    Rational M = M(size);
                    arrayList.add(M);
                    hashMap.put(M, list2);
                }
                list2.add(size);
            }
        }
        return hashMap;
    }

    static boolean y(Size size, Size size2) {
        if (size.getHeight() <= size2.getHeight() && size.getWidth() <= size2.getWidth()) {
            return false;
        }
        return true;
    }

    private static boolean z(Collection<Size> collection, Size size) {
        for (Size size2 : collection) {
            if (y(size2, size)) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public List<Size> o(g1 g1Var) {
        List<Size> j10 = j();
        if (J()) {
            ArrayList arrayList = new ArrayList(j10);
            arrayList.addAll(i());
            j10 = arrayList;
        }
        List list = (List) g1Var.g(x0.f3131u, null);
        if (list != null) {
            j10 = w(list);
        }
        return H(j10);
    }

    Size q(Size size, p2<?> p2Var) {
        List<Size> v10 = v(p2Var);
        for (Size size2 : v10) {
            if (!C(size, size2) && !y(size2, size)) {
                return size2;
            }
        }
        for (Size size3 : v10) {
            if (!y(size3, size)) {
                return size3;
            }
        }
        return size;
    }

    Size r(Size size, p2<?> p2Var) {
        for (Size size2 : v(p2Var)) {
            Size m10 = y.m.m(m(size2, size));
            if (!y(m10, size)) {
                return m10;
            }
        }
        return size;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Pair<Rect, Size> s(p2<?> p2Var, Rect rect, int i10, boolean z10) {
        boolean z11;
        if (y.m.i(i10)) {
            rect = F(rect);
            z11 = true;
        } else {
            z11 = false;
        }
        Pair<Rect, Size> t10 = t(rect, p2Var, z10);
        Rect rect2 = (Rect) t10.first;
        Size size = (Size) t10.second;
        if (z11) {
            size = y.m.n(size);
            rect2 = F(rect2);
        }
        return new Pair<>(rect2, size);
    }

    private b(Size size, w wVar, Set<p2<?>> set) {
        this(size, wVar, set, new a0.i(wVar, size));
    }

    b(Size size, w wVar, Set<p2<?>> set, a0.i iVar) {
        this.f46786g = new HashMap();
        this.f46780a = size;
        Rational u10 = u(size);
        this.f46781b = u10;
        this.f46782c = n(u10);
        this.f46785f = wVar;
        this.f46783d = set;
        this.f46784e = iVar;
    }
}
