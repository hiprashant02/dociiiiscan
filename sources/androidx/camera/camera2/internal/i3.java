package androidx.camera.camera2.internal;

import android.hardware.camera2.CameraCharacteristics;
import android.os.Build;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: DynamicRangeResolver.java */
/* loaded from: classes.dex */
public final class i3 {

    /* renamed from: a  reason: collision with root package name */
    private final q.c0 f2319a;

    /* renamed from: b  reason: collision with root package name */
    private final r.f f2320b;

    /* renamed from: c  reason: collision with root package name */
    private final boolean f2321c;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DynamicRangeResolver.java */
    /* loaded from: classes.dex */
    public static final class a {
        static androidx.camera.core.b0 a(q.c0 c0Var) {
            CameraCharacteristics.Key key;
            key = CameraCharacteristics.REQUEST_RECOMMENDED_TEN_BIT_DYNAMIC_RANGE_PROFILE;
            Long l10 = (Long) c0Var.a(key);
            if (l10 != null) {
                return r.c.b(l10.longValue());
            }
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public i3(q.c0 c0Var) {
        this.f2319a = c0Var;
        this.f2320b = r.f.a(c0Var);
        int[] iArr = (int[]) c0Var.a(CameraCharacteristics.REQUEST_AVAILABLE_CAPABILITIES);
        boolean z10 = false;
        if (iArr != null) {
            int length = iArr.length;
            int i10 = 0;
            while (true) {
                if (i10 >= length) {
                    break;
                } else if (iArr[i10] == 18) {
                    z10 = true;
                    break;
                } else {
                    i10++;
                }
            }
        }
        this.f2321c = z10;
    }

    private static boolean a(androidx.camera.core.b0 b0Var, androidx.camera.core.b0 b0Var2) {
        androidx.core.util.i.j(b0Var2.e(), "Fully specified range is not actually fully specified.");
        if (b0Var.b() == 2 && b0Var2.b() == 1) {
            return false;
        }
        if (b0Var.b() != 2 && b0Var.b() != 0 && b0Var.b() != b0Var2.b()) {
            return false;
        }
        if (b0Var.a() == 0 || b0Var.a() == b0Var2.a()) {
            return true;
        }
        return false;
    }

    private static boolean b(androidx.camera.core.b0 b0Var, androidx.camera.core.b0 b0Var2, Set<androidx.camera.core.b0> set) {
        if (!set.contains(b0Var2)) {
            androidx.camera.core.n1.a("DynamicRangeResolver", String.format("Candidate Dynamic range is not within constraints.\nDynamic range to resolve:\n  %s\nCandidate dynamic range:\n  %s", b0Var, b0Var2));
            return false;
        }
        return a(b0Var, b0Var2);
    }

    private static androidx.camera.core.b0 c(androidx.camera.core.b0 b0Var, Collection<androidx.camera.core.b0> collection, Set<androidx.camera.core.b0> set) {
        if (b0Var.b() == 1) {
            return null;
        }
        for (androidx.camera.core.b0 b0Var2 : collection) {
            androidx.core.util.i.h(b0Var2, "Fully specified DynamicRange cannot be null.");
            int b10 = b0Var2.b();
            androidx.core.util.i.j(b0Var2.e(), "Fully specified DynamicRange must have fully defined encoding.");
            if (b10 != 1 && b(b0Var, b0Var2, set)) {
                return b0Var2;
            }
        }
        return null;
    }

    private static boolean e(androidx.camera.core.b0 b0Var) {
        return Objects.equals(b0Var, androidx.camera.core.b0.f2714c);
    }

    private static boolean f(androidx.camera.core.b0 b0Var) {
        if (b0Var.b() != 2 && ((b0Var.b() == 0 || b0Var.a() != 0) && (b0Var.b() != 0 || b0Var.a() == 0))) {
            return false;
        }
        return true;
    }

    private androidx.camera.core.b0 h(androidx.camera.core.b0 b0Var, Set<androidx.camera.core.b0> set, Set<androidx.camera.core.b0> set2, Set<androidx.camera.core.b0> set3, String str) {
        androidx.camera.core.b0 b0Var2;
        String str2;
        if (b0Var.e()) {
            if (!set.contains(b0Var)) {
                return null;
            }
            return b0Var;
        }
        int b10 = b0Var.b();
        int a10 = b0Var.a();
        if (b10 == 1 && a10 == 0) {
            androidx.camera.core.b0 b0Var3 = androidx.camera.core.b0.f2715d;
            if (!set.contains(b0Var3)) {
                return null;
            }
            return b0Var3;
        }
        androidx.camera.core.b0 c10 = c(b0Var, set2, set);
        if (c10 != null) {
            androidx.camera.core.n1.a("DynamicRangeResolver", String.format("Resolved dynamic range for use case %s from existing attached surface.\n%s\n->\n%s", str, b0Var, c10));
            return c10;
        }
        androidx.camera.core.b0 c11 = c(b0Var, set3, set);
        if (c11 != null) {
            androidx.camera.core.n1.a("DynamicRangeResolver", String.format("Resolved dynamic range for use case %s from concurrently bound use case.\n%s\n->\n%s", str, b0Var, c11));
            return c11;
        }
        androidx.camera.core.b0 b0Var4 = androidx.camera.core.b0.f2715d;
        if (b(b0Var, b0Var4, set)) {
            androidx.camera.core.n1.a("DynamicRangeResolver", String.format("Resolved dynamic range for use case %s to no compatible HDR dynamic ranges.\n%s\n->\n%s", str, b0Var, b0Var4));
            return b0Var4;
        }
        if (b10 == 2 && (a10 == 10 || a10 == 0)) {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            if (Build.VERSION.SDK_INT >= 33) {
                b0Var2 = a.a(this.f2319a);
                if (b0Var2 != null) {
                    linkedHashSet.add(b0Var2);
                }
            } else {
                b0Var2 = null;
            }
            linkedHashSet.add(androidx.camera.core.b0.f2717f);
            androidx.camera.core.b0 c12 = c(b0Var, linkedHashSet, set);
            if (c12 != null) {
                Object[] objArr = new Object[4];
                objArr[0] = str;
                if (c12.equals(b0Var2)) {
                    str2 = "recommended";
                } else {
                    str2 = "required";
                }
                objArr[1] = str2;
                objArr[2] = b0Var;
                objArr[3] = c12;
                androidx.camera.core.n1.a("DynamicRangeResolver", String.format("Resolved dynamic range for use case %s from %s 10-bit supported dynamic range.\n%s\n->\n%s", objArr));
                return c12;
            }
        }
        for (androidx.camera.core.b0 b0Var5 : set) {
            androidx.core.util.i.j(b0Var5.e(), "Candidate dynamic range must be fully specified.");
            if (!b0Var5.equals(androidx.camera.core.b0.f2715d) && a(b0Var, b0Var5)) {
                androidx.camera.core.n1.a("DynamicRangeResolver", String.format("Resolved dynamic range for use case %s from validated dynamic range constraints or supported HDR dynamic ranges.\n%s\n->\n%s", str, b0Var, b0Var5));
                return b0Var5;
            }
        }
        return null;
    }

    private androidx.camera.core.b0 i(Set<androidx.camera.core.b0> set, Set<androidx.camera.core.b0> set2, Set<androidx.camera.core.b0> set3, androidx.camera.core.impl.p2<?> p2Var, Set<androidx.camera.core.b0> set4) {
        androidx.camera.core.b0 G = p2Var.G();
        androidx.camera.core.b0 h10 = h(G, set4, set2, set3, p2Var.Q());
        if (h10 != null) {
            j(set4, h10, this.f2320b);
            return h10;
        }
        throw new IllegalArgumentException(String.format("Unable to resolve supported dynamic range. The dynamic range may not be supported on the device or may not be allowed concurrently with other attached use cases.\nUse case:\n  %s\nRequested dynamic range:\n  %s\nSupported dynamic ranges:\n  %s\nConstrained set of concurrent dynamic ranges:\n  %s", p2Var.Q(), G, TextUtils.join("\n  ", set), TextUtils.join("\n  ", set4)));
    }

    private static void j(Set<androidx.camera.core.b0> set, androidx.camera.core.b0 b0Var, r.f fVar) {
        androidx.core.util.i.j(!set.isEmpty(), "Cannot update already-empty constraints.");
        Set<androidx.camera.core.b0> b10 = fVar.b(b0Var);
        if (!b10.isEmpty()) {
            HashSet hashSet = new HashSet(set);
            set.retainAll(b10);
            if (set.isEmpty()) {
                throw new IllegalArgumentException(String.format("Constraints of dynamic range cannot be combined with existing constraints.\nDynamic range:\n  %s\nConstraints:\n  %s\nExisting constraints:\n  %s", b0Var, TextUtils.join("\n  ", b10), TextUtils.join("\n  ", hashSet)));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean d() {
        return this.f2321c;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Map<androidx.camera.core.impl.p2<?>, androidx.camera.core.b0> g(List<androidx.camera.core.impl.a> list, List<androidx.camera.core.impl.p2<?>> list2, List<Integer> list3) {
        LinkedHashSet<androidx.camera.core.b0> linkedHashSet = new LinkedHashSet();
        for (androidx.camera.core.impl.a aVar : list) {
            linkedHashSet.add(aVar.c());
        }
        Set<androidx.camera.core.b0> c10 = this.f2320b.c();
        HashSet hashSet = new HashSet(c10);
        for (androidx.camera.core.b0 b0Var : linkedHashSet) {
            j(hashSet, b0Var, this.f2320b);
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        for (Integer num : list3) {
            androidx.camera.core.impl.p2<?> p2Var = list2.get(num.intValue());
            androidx.camera.core.b0 G = p2Var.G();
            if (e(G)) {
                arrayList3.add(p2Var);
            } else if (f(G)) {
                arrayList2.add(p2Var);
            } else {
                arrayList.add(p2Var);
            }
        }
        HashMap hashMap = new HashMap();
        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
        ArrayList<androidx.camera.core.impl.p2<?>> arrayList4 = new ArrayList();
        arrayList4.addAll(arrayList);
        arrayList4.addAll(arrayList2);
        arrayList4.addAll(arrayList3);
        for (androidx.camera.core.impl.p2<?> p2Var2 : arrayList4) {
            androidx.camera.core.b0 i10 = i(c10, linkedHashSet, linkedHashSet2, p2Var2, hashSet);
            hashMap.put(p2Var2, i10);
            if (!linkedHashSet.contains(i10)) {
                linkedHashSet2.add(i10);
            }
        }
        return hashMap;
    }
}
