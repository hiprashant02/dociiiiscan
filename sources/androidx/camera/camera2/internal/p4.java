package androidx.camera.camera2.internal;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.params.StreamConfigurationMap;
import android.media.CamcorderProfile;
import android.media.MediaRecorder;
import android.os.Build;
import android.util.Pair;
import android.util.Range;
import android.util.Rational;
import android.util.Size;
import androidx.camera.camera2.internal.compat.CameraAccessExceptionCompat;
import androidx.camera.core.impl.SurfaceConfig;
import androidx.camera.core.impl.f2;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: SupportedSurfaceCombination.java */
/* loaded from: classes.dex */
public final class p4 {

    /* renamed from: i  reason: collision with root package name */
    private final String f2429i;

    /* renamed from: j  reason: collision with root package name */
    private final f f2430j;

    /* renamed from: k  reason: collision with root package name */
    private final q.c0 f2431k;

    /* renamed from: l  reason: collision with root package name */
    private final t.f f2432l;

    /* renamed from: m  reason: collision with root package name */
    private final int f2433m;

    /* renamed from: n  reason: collision with root package name */
    private boolean f2434n;

    /* renamed from: o  reason: collision with root package name */
    private boolean f2435o;

    /* renamed from: p  reason: collision with root package name */
    private boolean f2436p;

    /* renamed from: q  reason: collision with root package name */
    private boolean f2437q;

    /* renamed from: r  reason: collision with root package name */
    private boolean f2438r;

    /* renamed from: s  reason: collision with root package name */
    private boolean f2439s;

    /* renamed from: t  reason: collision with root package name */
    androidx.camera.core.impl.h2 f2440t;

    /* renamed from: v  reason: collision with root package name */
    private final g3 f2442v;

    /* renamed from: y  reason: collision with root package name */
    private final i3 f2445y;

    /* renamed from: a  reason: collision with root package name */
    private final List<androidx.camera.core.impl.g2> f2421a = new ArrayList();

    /* renamed from: b  reason: collision with root package name */
    private final List<androidx.camera.core.impl.g2> f2422b = new ArrayList();

    /* renamed from: c  reason: collision with root package name */
    private final List<androidx.camera.core.impl.g2> f2423c = new ArrayList();

    /* renamed from: d  reason: collision with root package name */
    private final List<androidx.camera.core.impl.g2> f2424d = new ArrayList();

    /* renamed from: e  reason: collision with root package name */
    private final Map<b, List<androidx.camera.core.impl.g2>> f2425e = new HashMap();

    /* renamed from: f  reason: collision with root package name */
    private final List<androidx.camera.core.impl.g2> f2426f = new ArrayList();

    /* renamed from: g  reason: collision with root package name */
    private final List<androidx.camera.core.impl.g2> f2427g = new ArrayList();

    /* renamed from: h  reason: collision with root package name */
    private final List<androidx.camera.core.impl.g2> f2428h = new ArrayList();

    /* renamed from: u  reason: collision with root package name */
    List<Integer> f2441u = new ArrayList();

    /* renamed from: w  reason: collision with root package name */
    private final t.y f2443w = new t.y();

    /* renamed from: x  reason: collision with root package name */
    private final t.u f2444x = new t.u();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SupportedSurfaceCombination.java */
    /* loaded from: classes.dex */
    public static class a {
        static Size[] a(StreamConfigurationMap streamConfigurationMap, int i10) {
            return streamConfigurationMap.getHighResolutionOutputSizes(i10);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SupportedSurfaceCombination.java */
    /* loaded from: classes.dex */
    public static abstract class b {
        static b e(int i10, int i11, boolean z10, boolean z11) {
            return new e(i10, i11, z10, z11);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public abstract int a();

        /* JADX INFO: Access modifiers changed from: package-private */
        public abstract int b();

        /* JADX INFO: Access modifiers changed from: package-private */
        public abstract boolean c();

        /* JADX INFO: Access modifiers changed from: package-private */
        public abstract boolean d();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public p4(Context context, String str, q.r0 r0Var, f fVar) {
        int i10;
        this.f2434n = false;
        this.f2435o = false;
        this.f2436p = false;
        this.f2437q = false;
        this.f2438r = false;
        this.f2439s = false;
        String str2 = (String) androidx.core.util.i.g(str);
        this.f2429i = str2;
        this.f2430j = (f) androidx.core.util.i.g(fVar);
        this.f2432l = new t.f();
        this.f2442v = g3.c(context);
        try {
            q.c0 c10 = r0Var.c(str2);
            this.f2431k = c10;
            Integer num = (Integer) c10.a(CameraCharacteristics.INFO_SUPPORTED_HARDWARE_LEVEL);
            if (num != null) {
                i10 = num.intValue();
            } else {
                i10 = 2;
            }
            this.f2433m = i10;
            int[] iArr = (int[]) c10.a(CameraCharacteristics.REQUEST_AVAILABLE_CAPABILITIES);
            if (iArr != null) {
                for (int i11 : iArr) {
                    if (i11 == 3) {
                        this.f2434n = true;
                    } else if (i11 == 6) {
                        this.f2435o = true;
                    } else if (Build.VERSION.SDK_INT >= 31 && i11 == 16) {
                        this.f2438r = true;
                    }
                }
            }
            i3 i3Var = new i3(this.f2431k);
            this.f2445y = i3Var;
            k();
            if (this.f2438r) {
                n();
            }
            boolean hasSystemFeature = context.getPackageManager().hasSystemFeature("android.hardware.camera.concurrent");
            this.f2436p = hasSystemFeature;
            if (hasSystemFeature) {
                h();
            }
            if (i3Var.d()) {
                g();
            }
            if (J()) {
                m();
            }
            boolean h10 = n4.h(this.f2431k);
            this.f2437q = h10;
            if (h10) {
                j();
            }
            boolean a10 = h5.a(this.f2431k);
            this.f2439s = a10;
            if (a10) {
                i();
            }
            l();
            b();
        } catch (CameraAccessExceptionCompat e10) {
            throw q2.a(e10);
        }
    }

    private List<androidx.camera.core.impl.g2> B(b bVar) {
        List<androidx.camera.core.impl.g2> list;
        if (this.f2425e.containsKey(bVar)) {
            return this.f2425e.get(bVar);
        }
        List<androidx.camera.core.impl.g2> arrayList = new ArrayList<>();
        if (bVar.d()) {
            if (bVar.a() == 0) {
                arrayList.addAll(this.f2427g);
            }
        } else if (bVar.b() == 8) {
            int a10 = bVar.a();
            if (a10 != 1) {
                if (a10 != 2) {
                    if (bVar.c()) {
                        list = this.f2424d;
                    } else {
                        list = this.f2421a;
                    }
                    arrayList.addAll(list);
                } else {
                    arrayList.addAll(this.f2422b);
                    arrayList.addAll(this.f2421a);
                }
            } else {
                arrayList = this.f2423c;
            }
        } else if (bVar.b() == 10 && bVar.a() == 0) {
            arrayList.addAll(this.f2426f);
        }
        this.f2425e.put(bVar, arrayList);
        return arrayList;
    }

    private Pair<List<SurfaceConfig>, Integer> C(int i10, List<androidx.camera.core.impl.a> list, List<Size> list2, List<androidx.camera.core.impl.p2<?>> list3, List<Integer> list4, int i11, Map<Integer, androidx.camera.core.impl.a> map, Map<Integer, androidx.camera.core.impl.p2<?>> map2) {
        ArrayList arrayList = new ArrayList();
        for (androidx.camera.core.impl.a aVar : list) {
            arrayList.add(aVar.g());
            if (map != null) {
                map.put(Integer.valueOf(arrayList.size() - 1), aVar);
            }
        }
        for (int i12 = 0; i12 < list2.size(); i12++) {
            Size size = list2.get(i12);
            androidx.camera.core.impl.p2<?> p2Var = list3.get(list4.get(i12).intValue());
            int n10 = p2Var.n();
            arrayList.add(SurfaceConfig.h(i10, n10, size, F(n10)));
            if (map2 != null) {
                map2.put(Integer.valueOf(arrayList.size() - 1), p2Var);
            }
            i11 = E(i11, p2Var.n(), size);
        }
        return new Pair<>(arrayList, Integer.valueOf(i11));
    }

    private Range<Integer> D(List<androidx.camera.core.impl.a> list, List<androidx.camera.core.impl.p2<?>> list2, List<Integer> list3) {
        Range<Integer> range = null;
        for (androidx.camera.core.impl.a aVar : list) {
            range = G(aVar.h(), range);
        }
        for (Integer num : list3) {
            range = G(list2.get(num.intValue()).y(null), range);
        }
        return range;
    }

    private int E(int i10, int i11, Size size) {
        return Math.min(i10, q(this.f2431k, i11, size));
    }

    private Range<Integer> G(Range<Integer> range, Range<Integer> range2) {
        if (range2 != null) {
            if (range != null) {
                try {
                    return range2.intersect(range);
                } catch (IllegalArgumentException unused) {
                }
            }
            return range2;
        }
        return range;
    }

    private static List<Integer> H(List<androidx.camera.core.impl.p2<?>> list) {
        ArrayList arrayList = new ArrayList();
        ArrayList<Integer> arrayList2 = new ArrayList();
        for (androidx.camera.core.impl.p2<?> p2Var : list) {
            int B = p2Var.B(0);
            if (!arrayList2.contains(Integer.valueOf(B))) {
                arrayList2.add(Integer.valueOf(B));
            }
        }
        Collections.sort(arrayList2);
        Collections.reverse(arrayList2);
        for (Integer num : arrayList2) {
            int intValue = num.intValue();
            for (androidx.camera.core.impl.p2<?> p2Var2 : list) {
                if (intValue == p2Var2.B(0)) {
                    arrayList.add(Integer.valueOf(list.indexOf(p2Var2)));
                }
            }
        }
        return arrayList;
    }

    private static boolean I(List<androidx.camera.core.impl.a> list, Map<androidx.camera.core.impl.p2<?>, List<Size>> map) {
        for (androidx.camera.core.impl.a aVar : list) {
            if (aVar.d() == 4101) {
                return true;
            }
        }
        for (androidx.camera.core.impl.p2<?> p2Var : map.keySet()) {
            if (p2Var.n() == 4101) {
                return true;
            }
        }
        return false;
    }

    private boolean J() {
        int[] b10 = this.f2431k.b().b();
        if (b10 == null) {
            return false;
        }
        for (int i10 : b10) {
            if (i10 == 4101) {
                return true;
            }
        }
        return false;
    }

    private boolean K(b bVar, List<androidx.camera.core.impl.a> list, Map<androidx.camera.core.impl.p2<?>, List<Size>> map) {
        boolean z10;
        ArrayList arrayList = new ArrayList();
        for (androidx.camera.core.impl.a aVar : list) {
            arrayList.add(aVar.g());
        }
        y.c cVar = new y.c();
        for (androidx.camera.core.impl.p2<?> p2Var : map.keySet()) {
            List<Size> list2 = map.get(p2Var);
            if (list2 != null && !list2.isEmpty()) {
                z10 = true;
            } else {
                z10 = false;
            }
            androidx.core.util.i.b(z10, "No available output size is found for " + p2Var + ".");
            int n10 = p2Var.n();
            arrayList.add(SurfaceConfig.h(bVar.a(), n10, (Size) Collections.min(list2, cVar), F(n10)));
        }
        return c(bVar, arrayList);
    }

    private void L() {
        this.f2442v.g();
        if (this.f2440t == null) {
            l();
            return;
        }
        this.f2440t = androidx.camera.core.impl.h2.a(this.f2440t.b(), this.f2440t.j(), this.f2442v.f(), this.f2440t.h(), this.f2440t.f(), this.f2440t.d(), this.f2440t.l());
    }

    private void N(Map<Integer, Size> map, int i10) {
        Size r10 = r(this.f2431k.b().d(), i10, true);
        if (r10 != null) {
            map.put(Integer.valueOf(i10), r10);
        }
    }

    private void O(Map<Integer, Size> map, Size size, int i10) {
        if (!this.f2436p) {
            return;
        }
        Size r10 = r(this.f2431k.b().d(), i10, false);
        Integer valueOf = Integer.valueOf(i10);
        if (r10 != null) {
            size = (Size) Collections.min(Arrays.asList(size, r10), new y.c());
        }
        map.put(valueOf, size);
    }

    private void P(Map<Integer, Size> map, int i10) {
        CameraCharacteristics.Key key;
        if (Build.VERSION.SDK_INT >= 31 && this.f2438r) {
            q.c0 c0Var = this.f2431k;
            key = CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP_MAXIMUM_RESOLUTION;
            StreamConfigurationMap streamConfigurationMap = (StreamConfigurationMap) c0Var.a(key);
            if (streamConfigurationMap == null) {
                return;
            }
            map.put(Integer.valueOf(i10), r(streamConfigurationMap, i10, true));
        }
    }

    private static Range<Integer> d(Range<Integer> range, Range<Integer> range2, Range<Integer> range3) {
        double v10 = v(range2.intersect(range));
        double v11 = v(range3.intersect(range));
        double v12 = v11 / v(range3);
        double v13 = v10 / v(range2);
        int i10 = (v11 > v10 ? 1 : (v11 == v10 ? 0 : -1));
        if (i10 > 0) {
            if (v12 >= 0.5d || v12 >= v13) {
                return range3;
            }
        } else if (i10 == 0) {
            int i11 = (v12 > v13 ? 1 : (v12 == v13 ? 0 : -1));
            if (i11 > 0) {
                return range3;
            }
            if (i11 == 0 && range3.getLower().intValue() > range2.getLower().intValue()) {
                return range3;
            }
        } else if (v13 < 0.5d && v12 > v13) {
            return range3;
        }
        return range2;
    }

    private b e(int i10, Map<androidx.camera.core.impl.p2<?>, androidx.camera.core.b0> map, boolean z10, boolean z11) {
        int z12 = z(map);
        if (i10 != 0 && z11) {
            throw new IllegalArgumentException(String.format("Camera device id is %s. Ultra HDR is not currently supported in %s camera mode.", this.f2429i, androidx.camera.core.impl.x.a(i10)));
        }
        if (i10 != 0 && z12 == 10) {
            throw new IllegalArgumentException(String.format("Camera device id is %s. 10 bit dynamic range is not currently supported in %s camera mode.", this.f2429i, androidx.camera.core.impl.x.a(i10)));
        }
        return b.e(i10, z12, z10, z11);
    }

    private Map<androidx.camera.core.impl.p2<?>, List<Size>> f(Map<androidx.camera.core.impl.p2<?>, List<Size>> map, b bVar, Range<Integer> range) {
        int i10;
        HashMap hashMap = new HashMap();
        for (androidx.camera.core.impl.p2<?> p2Var : map.keySet()) {
            ArrayList arrayList = new ArrayList();
            HashMap hashMap2 = new HashMap();
            for (Size size : map.get(p2Var)) {
                int n10 = p2Var.n();
                SurfaceConfig.ConfigSize c10 = SurfaceConfig.h(bVar.a(), n10, size, F(n10)).c();
                if (range != null) {
                    i10 = q(this.f2431k, n10, size);
                } else {
                    i10 = Integer.MAX_VALUE;
                }
                Set set = (Set) hashMap2.get(c10);
                if (set == null) {
                    set = new HashSet();
                    hashMap2.put(c10, set);
                }
                if (!set.contains(Integer.valueOf(i10))) {
                    arrayList.add(size);
                    set.add(Integer.valueOf(i10));
                }
            }
            hashMap.put(p2Var, arrayList);
        }
        return hashMap;
    }

    private void g() {
        this.f2426f.addAll(b4.b());
    }

    private void h() {
        this.f2423c.addAll(b4.d());
    }

    private void i() {
        if (Build.VERSION.SDK_INT >= 33) {
            this.f2424d.addAll(b4.i());
        }
    }

    private void j() {
        if (Build.VERSION.SDK_INT >= 33) {
            this.f2428h.addAll(b4.k());
        }
    }

    private void k() {
        this.f2421a.addAll(b4.a(this.f2433m, this.f2434n, this.f2435o));
        this.f2421a.addAll(this.f2432l.a(this.f2429i));
    }

    private void l() {
        this.f2440t = androidx.camera.core.impl.h2.a(e0.c.f41746c, new HashMap(), this.f2442v.f(), new HashMap(), w(), new HashMap(), new HashMap());
    }

    private void m() {
        this.f2427g.addAll(b4.l());
    }

    private void n() {
        this.f2422b.addAll(b4.m());
    }

    private List<List<Size>> o(List<List<Size>> list) {
        int i10 = 1;
        for (List<Size> list2 : list) {
            i10 *= list2.size();
        }
        if (i10 != 0) {
            ArrayList arrayList = new ArrayList();
            for (int i11 = 0; i11 < i10; i11++) {
                arrayList.add(new ArrayList());
            }
            int size = i10 / list.get(0).size();
            int i12 = i10;
            for (int i13 = 0; i13 < list.size(); i13++) {
                List<Size> list3 = list.get(i13);
                for (int i14 = 0; i14 < i10; i14++) {
                    ((List) arrayList.get(i14)).add(list3.get((i14 % i12) / size));
                }
                if (i13 < list.size() - 1) {
                    i12 = size;
                    size /= list.get(i13 + 1).size();
                }
            }
            return arrayList;
        }
        throw new IllegalArgumentException("Failed to find supported resolutions.");
    }

    private Range<Integer> p(Range<Integer> range, int i10) {
        if (range != null) {
            Range<Integer> range2 = androidx.camera.core.impl.f2.f2931a;
            if (!range.equals(range2)) {
                Range<Integer>[] rangeArr = (Range[]) this.f2431k.a(CameraCharacteristics.CONTROL_AE_AVAILABLE_TARGET_FPS_RANGES);
                if (rangeArr == null) {
                    return range2;
                }
                Range<Integer> range3 = new Range<>(Integer.valueOf(Math.min(range.getLower().intValue(), i10)), Integer.valueOf(Math.min(range.getUpper().intValue(), i10)));
                int i11 = 0;
                for (Range<Integer> range4 : rangeArr) {
                    if (i10 >= range4.getLower().intValue()) {
                        if (range2.equals(androidx.camera.core.impl.f2.f2931a)) {
                            range2 = range4;
                        }
                        if (range4.equals(range3)) {
                            return range4;
                        }
                        try {
                            int v10 = v(range4.intersect(range3));
                            if (i11 == 0) {
                                i11 = v10;
                            } else {
                                if (v10 >= i11) {
                                    range2 = d(range3, range2, range4);
                                    i11 = v(range3.intersect(range2));
                                }
                                range4 = range2;
                            }
                        } catch (IllegalArgumentException unused) {
                            if (i11 == 0) {
                                if (u(range4, range3) >= u(range2, range3)) {
                                    if (u(range4, range3) == u(range2, range3)) {
                                        if (range4.getLower().intValue() <= range2.getUpper().intValue() && v(range4) >= v(range2)) {
                                        }
                                    }
                                }
                            }
                        }
                        range2 = range4;
                    }
                }
                return range2;
            }
        }
        return androidx.camera.core.impl.f2.f2931a;
    }

    static int q(q.c0 c0Var, int i10, Size size) {
        try {
            return (int) (1.0E9d / ((StreamConfigurationMap) c0Var.a(CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP)).getOutputMinFrameDuration(i10, size));
        } catch (Exception unused) {
            return 0;
        }
    }

    private Size r(StreamConfigurationMap streamConfigurationMap, int i10, boolean z10) {
        Size[] outputSizes;
        Size[] a10;
        if (i10 == 34) {
            outputSizes = streamConfigurationMap.getOutputSizes(SurfaceTexture.class);
        } else {
            outputSizes = streamConfigurationMap.getOutputSizes(i10);
        }
        if (outputSizes != null && outputSizes.length != 0) {
            y.c cVar = new y.c();
            Size size = (Size) Collections.max(Arrays.asList(outputSizes), cVar);
            Size size2 = e0.c.f41744a;
            if (z10 && (a10 = a.a(streamConfigurationMap, i10)) != null && a10.length > 0) {
                size2 = (Size) Collections.max(Arrays.asList(a10), cVar);
            }
            return (Size) Collections.max(Arrays.asList(size, size2), cVar);
        }
        return null;
    }

    private int s(List<androidx.camera.core.impl.a> list) {
        int i10 = Integer.MAX_VALUE;
        for (androidx.camera.core.impl.a aVar : list) {
            i10 = E(i10, aVar.d(), aVar.f());
        }
        return i10;
    }

    private static int u(Range<Integer> range, Range<Integer> range2) {
        boolean z10;
        if (!range.contains((Range<Integer>) range2.getUpper()) && !range.contains((Range<Integer>) range2.getLower())) {
            z10 = true;
        } else {
            z10 = false;
        }
        androidx.core.util.i.j(z10, "Ranges must not intersect");
        if (range.getLower().intValue() > range2.getUpper().intValue()) {
            return range.getLower().intValue() - range2.getUpper().intValue();
        }
        return range2.getLower().intValue() - range.getUpper().intValue();
    }

    private static int v(Range<Integer> range) {
        return (range.getUpper().intValue() - range.getLower().intValue()) + 1;
    }

    private Size w() {
        CamcorderProfile camcorderProfile;
        try {
            int parseInt = Integer.parseInt(this.f2429i);
            if (this.f2430j.b(parseInt, 1)) {
                camcorderProfile = this.f2430j.a(parseInt, 1);
            } else {
                camcorderProfile = null;
            }
            if (camcorderProfile != null) {
                return new Size(camcorderProfile.videoFrameWidth, camcorderProfile.videoFrameHeight);
            }
            return x(parseInt);
        } catch (NumberFormatException unused) {
            return y();
        }
    }

    private Size x(int i10) {
        CamcorderProfile camcorderProfile;
        Size size = e0.c.f41747d;
        if (this.f2430j.b(i10, 10)) {
            camcorderProfile = this.f2430j.a(i10, 10);
        } else if (this.f2430j.b(i10, 8)) {
            camcorderProfile = this.f2430j.a(i10, 8);
        } else if (this.f2430j.b(i10, 12)) {
            camcorderProfile = this.f2430j.a(i10, 12);
        } else if (this.f2430j.b(i10, 6)) {
            camcorderProfile = this.f2430j.a(i10, 6);
        } else if (this.f2430j.b(i10, 5)) {
            camcorderProfile = this.f2430j.a(i10, 5);
        } else if (this.f2430j.b(i10, 4)) {
            camcorderProfile = this.f2430j.a(i10, 4);
        } else {
            camcorderProfile = null;
        }
        if (camcorderProfile != null) {
            return new Size(camcorderProfile.videoFrameWidth, camcorderProfile.videoFrameHeight);
        }
        return size;
    }

    private Size y() {
        Size[] outputSizes = this.f2431k.b().d().getOutputSizes(MediaRecorder.class);
        if (outputSizes == null) {
            return e0.c.f41747d;
        }
        Arrays.sort(outputSizes, new y.c(true));
        for (Size size : outputSizes) {
            int width = size.getWidth();
            Size size2 = e0.c.f41749f;
            if (width <= size2.getWidth() && size.getHeight() <= size2.getHeight()) {
                return size;
            }
        }
        return e0.c.f41747d;
    }

    private static int z(Map<androidx.camera.core.impl.p2<?>, androidx.camera.core.b0> map) {
        for (androidx.camera.core.b0 b0Var : map.values()) {
            if (b0Var.a() == 10) {
                return 10;
            }
        }
        return 8;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Pair<Map<androidx.camera.core.impl.p2<?>, androidx.camera.core.impl.f2>, Map<androidx.camera.core.impl.a, androidx.camera.core.impl.f2>> A(int i10, List<androidx.camera.core.impl.a> list, Map<androidx.camera.core.impl.p2<?>, List<Size>> map, boolean z10, boolean z11) {
        HashMap hashMap;
        HashMap hashMap2;
        HashMap hashMap3;
        Range<Integer> range;
        List<Integer> list2;
        Map<androidx.camera.core.impl.p2<?>, androidx.camera.core.b0> map2;
        int i11;
        String str;
        String str2;
        HashMap hashMap4;
        List<SurfaceConfig> list3;
        String str3;
        String str4;
        HashMap hashMap5;
        HashMap hashMap6;
        List<Size> list4;
        List<Size> list5;
        HashMap hashMap7;
        boolean z12;
        int i12;
        int i13;
        String str5;
        L();
        ArrayList arrayList = new ArrayList(map.keySet());
        List<Integer> H = H(arrayList);
        Map<androidx.camera.core.impl.p2<?>, androidx.camera.core.b0> g10 = this.f2445y.g(list, arrayList, H);
        b e10 = e(i10, g10, z10, I(list, map));
        boolean K = K(e10, list, map);
        String str6 = ".  May be attempting to bind too many use cases. Existing surfaces: ";
        String str7 = " New configs: ";
        String str8 = "No supported surface combination is found for camera device - Id : ";
        if (K) {
            Range<Integer> D = D(list, arrayList, H);
            Map<androidx.camera.core.impl.p2<?>, List<Size>> f10 = f(map, e10, D);
            ArrayList arrayList2 = new ArrayList();
            for (Integer num : H) {
                androidx.camera.core.impl.p2<?> p2Var = arrayList.get(num.intValue());
                arrayList2.add(a(f10.get(p2Var), p2Var.n()));
            }
            List<List<Size>> o10 = o(arrayList2);
            HashMap hashMap8 = new HashMap();
            HashMap hashMap9 = new HashMap();
            HashMap hashMap10 = new HashMap();
            HashMap hashMap11 = new HashMap();
            boolean d10 = n4.d(list, arrayList);
            int s10 = s(list);
            HashMap hashMap12 = hashMap11;
            Range<Integer> range2 = null;
            if (this.f2437q && !d10) {
                Iterator<List<Size>> it2 = o10.iterator();
                List<SurfaceConfig> list6 = null;
                while (true) {
                    if (it2.hasNext()) {
                        HashMap hashMap13 = hashMap12;
                        HashMap hashMap14 = hashMap10;
                        hashMap2 = hashMap9;
                        hashMap3 = hashMap8;
                        map2 = g10;
                        Range<Integer> range3 = D;
                        List<Integer> list7 = H;
                        range = range3;
                        str = str8;
                        int i14 = s10;
                        i11 = s10;
                        str2 = str7;
                        list2 = H;
                        str5 = str6;
                        list6 = t(e10, (List) C(i10, list, it2.next(), arrayList, list7, i14, hashMap14, hashMap13).first);
                        hashMap = hashMap14;
                        hashMap4 = hashMap13;
                        if (list6 != null && !n4.a(hashMap, hashMap4, list6)) {
                            list6 = null;
                        }
                        if (list6 != null) {
                            if (n4.c(this.f2431k, list6)) {
                                break;
                            }
                            list6 = null;
                        }
                        hashMap.clear();
                        hashMap4.clear();
                        hashMap12 = hashMap4;
                        hashMap10 = hashMap;
                        str6 = str5;
                        str8 = str;
                        str7 = str2;
                        g10 = map2;
                        hashMap9 = hashMap2;
                        hashMap8 = hashMap3;
                        D = range;
                        s10 = i11;
                        H = list2;
                    } else {
                        hashMap2 = hashMap9;
                        hashMap3 = hashMap8;
                        range = D;
                        list2 = H;
                        map2 = g10;
                        i11 = s10;
                        str = str8;
                        str2 = str7;
                        str5 = str6;
                        hashMap4 = hashMap12;
                        hashMap = hashMap10;
                        break;
                    }
                }
                if (list6 == null && !K) {
                    throw new IllegalArgumentException(str + this.f2429i + str5 + list + str2 + arrayList);
                }
                list3 = list6;
            } else {
                hashMap = hashMap10;
                hashMap2 = hashMap9;
                hashMap3 = hashMap8;
                range = D;
                list2 = H;
                map2 = g10;
                i11 = s10;
                str = "No supported surface combination is found for camera device - Id : ";
                str2 = " New configs: ";
                hashMap4 = hashMap12;
                list3 = null;
            }
            Iterator<List<Size>> it3 = o10.iterator();
            boolean z13 = false;
            int i15 = Integer.MAX_VALUE;
            int i16 = Integer.MAX_VALUE;
            boolean z14 = false;
            boolean z15 = false;
            List<Size> list8 = null;
            List<Size> list9 = null;
            while (true) {
                if (it3.hasNext()) {
                    List<Size> next = it3.next();
                    int i17 = i15;
                    int i18 = i16;
                    str4 = str2;
                    hashMap5 = hashMap4;
                    str3 = str;
                    hashMap6 = hashMap;
                    Pair<List<SurfaceConfig>, Integer> C = C(i10, list, next, arrayList, list2, i11, null, null);
                    List<SurfaceConfig> list10 = (List) C.first;
                    i16 = ((Integer) C.second).intValue();
                    int i19 = i11;
                    if (range != null && i19 > i16 && i16 < range.getLower().intValue()) {
                        z12 = false;
                    } else {
                        z12 = true;
                    }
                    if (!z14 && c(e10, list10)) {
                        i12 = i18;
                        i13 = Integer.MAX_VALUE;
                        if (i12 == Integer.MAX_VALUE || i12 < i16) {
                            i12 = i16;
                            list8 = next;
                        }
                        if (z12) {
                            if (z15) {
                                list5 = list9;
                                list4 = next;
                                i15 = i17;
                                break;
                            }
                            i12 = i16;
                            z14 = true;
                            list8 = next;
                        }
                    } else {
                        i12 = i18;
                        i13 = Integer.MAX_VALUE;
                    }
                    if (list3 != null && !z15 && t(e10, list10) != null) {
                        if (i17 == i13 || i17 < i16) {
                            i15 = i16;
                            list9 = next;
                        } else {
                            i15 = i17;
                        }
                        if (z12) {
                            i15 = i16;
                            if (z14) {
                                i16 = i12;
                                list4 = list8;
                                list5 = next;
                                break;
                            }
                            z15 = true;
                            list9 = next;
                        } else {
                            continue;
                        }
                    } else {
                        i15 = i17;
                    }
                    i11 = i19;
                    i16 = i12;
                    hashMap = hashMap6;
                    hashMap4 = hashMap5;
                    str = str3;
                    str2 = str4;
                } else {
                    str3 = str;
                    str4 = str2;
                    hashMap5 = hashMap4;
                    hashMap6 = hashMap;
                    list4 = list8;
                    list5 = list9;
                    break;
                }
            }
            if (list4 != null) {
                if (range != null) {
                    range2 = p(range, i16);
                }
                Range<Integer> range4 = range2;
                Iterator<androidx.camera.core.impl.p2<?>> it4 = arrayList.iterator();
                while (it4.hasNext()) {
                    androidx.camera.core.impl.p2<?> next2 = it4.next();
                    List<Integer> list11 = list2;
                    Map<androidx.camera.core.impl.p2<?>, androidx.camera.core.b0> map3 = map2;
                    Iterator<androidx.camera.core.impl.p2<?>> it5 = it4;
                    f2.a f11 = androidx.camera.core.impl.f2.a(list4.get(list11.indexOf(Integer.valueOf(arrayList.indexOf(next2))))).b((androidx.camera.core.b0) androidx.core.util.i.g(map3.get(next2))).d(n4.e(next2)).f(z11);
                    if (range4 != null) {
                        f11.c(range4);
                    }
                    hashMap2.put(next2, f11.a());
                    it4 = it5;
                    list2 = list11;
                    map2 = map3;
                    range4 = range4;
                }
                HashMap hashMap15 = hashMap2;
                if (list3 != null && i16 == i15 && list4.size() == list5.size()) {
                    int i20 = 0;
                    while (true) {
                        if (i20 >= list4.size()) {
                            break;
                        } else if (!list4.get(i20).equals(list5.get(i20))) {
                            z13 = true;
                            break;
                        } else {
                            i20++;
                        }
                    }
                    if (!z13) {
                        hashMap7 = hashMap3;
                        if (!n4.k(this.f2431k, list, hashMap15, hashMap7)) {
                            n4.l(hashMap15, hashMap7, hashMap6, hashMap5, list3);
                        }
                        return new Pair<>(hashMap15, hashMap7);
                    }
                }
                hashMap7 = hashMap3;
                return new Pair<>(hashMap15, hashMap7);
            }
            throw new IllegalArgumentException(str3 + this.f2429i + " and Hardware level: " + this.f2433m + ". May be the specified resolution is too large and not supported. Existing surfaces: " + list + str4 + arrayList);
        }
        throw new IllegalArgumentException("No supported surface combination is found for camera device - Id : " + this.f2429i + ".  May be attempting to bind too many use cases. Existing surfaces: " + list + " New configs: " + arrayList);
    }

    androidx.camera.core.impl.h2 F(int i10) {
        if (!this.f2441u.contains(Integer.valueOf(i10))) {
            O(this.f2440t.j(), e0.c.f41748e, i10);
            O(this.f2440t.h(), e0.c.f41750g, i10);
            N(this.f2440t.d(), i10);
            P(this.f2440t.l(), i10);
            this.f2441u.add(Integer.valueOf(i10));
        }
        return this.f2440t;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public SurfaceConfig M(int i10, int i11, Size size) {
        return SurfaceConfig.h(i10, i11, size, F(i11));
    }

    List<Size> a(List<Size> list, int i10) {
        Rational rational;
        int a10 = this.f2443w.a(this.f2429i, this.f2431k);
        if (a10 != 0) {
            if (a10 != 1) {
                if (a10 != 2) {
                    rational = null;
                } else {
                    Size c10 = F(256).c(256);
                    rational = new Rational(c10.getWidth(), c10.getHeight());
                }
            } else {
                rational = y.a.f54959c;
            }
        } else {
            rational = y.a.f54957a;
        }
        if (rational != null) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            for (Size size : list) {
                if (y.a.a(size, rational)) {
                    arrayList.add(size);
                } else {
                    arrayList2.add(size);
                }
            }
            arrayList2.addAll(0, arrayList);
            list = arrayList2;
        }
        return this.f2444x.a(SurfaceConfig.e(i10), list);
    }

    boolean c(b bVar, List<SurfaceConfig> list) {
        boolean z10 = false;
        for (androidx.camera.core.impl.g2 g2Var : B(bVar)) {
            if (g2Var.d(list) != null) {
                z10 = true;
                continue;
            } else {
                z10 = false;
                continue;
            }
            if (z10) {
                break;
            }
        }
        return z10;
    }

    List<SurfaceConfig> t(b bVar, List<SurfaceConfig> list) {
        if (!n4.n(bVar)) {
            return null;
        }
        for (androidx.camera.core.impl.g2 g2Var : this.f2428h) {
            List<SurfaceConfig> d10 = g2Var.d(list);
            if (d10 != null) {
                return d10;
            }
        }
        return null;
    }

    private void b() {
    }
}
