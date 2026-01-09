package androidx.camera.camera2.internal;

import android.hardware.camera2.CameraCharacteristics;
import android.os.Build;
import androidx.camera.camera2.internal.p4;
import androidx.camera.core.impl.Config;
import androidx.camera.core.impl.DeferrableSurface;
import androidx.camera.core.impl.SessionConfig;
import androidx.camera.core.impl.SurfaceConfig;
import androidx.camera.core.impl.UseCaseConfigFactory;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
/* compiled from: StreamUseCaseUtil.java */
/* loaded from: classes.dex */
public final class n4 {

    /* renamed from: a  reason: collision with root package name */
    public static final Config.a<Long> f2397a = Config.a.a("camera2.streamSpec.streamUseCase", Long.TYPE);

    /* renamed from: b  reason: collision with root package name */
    private static final Map<Long, Set<UseCaseConfigFactory.CaptureType>> f2398b;

    /* renamed from: c  reason: collision with root package name */
    private static final Map<Long, Set<UseCaseConfigFactory.CaptureType>> f2399c;

    static {
        HashMap hashMap = new HashMap();
        f2398b = hashMap;
        HashMap hashMap2 = new HashMap();
        f2399c = hashMap2;
        if (Build.VERSION.SDK_INT >= 33) {
            HashSet hashSet = new HashSet();
            UseCaseConfigFactory.CaptureType captureType = UseCaseConfigFactory.CaptureType.PREVIEW;
            hashSet.add(captureType);
            UseCaseConfigFactory.CaptureType captureType2 = UseCaseConfigFactory.CaptureType.METERING_REPEATING;
            hashSet.add(captureType2);
            hashMap.put(4L, hashSet);
            HashSet hashSet2 = new HashSet();
            hashSet2.add(captureType);
            hashSet2.add(captureType2);
            hashSet2.add(UseCaseConfigFactory.CaptureType.IMAGE_ANALYSIS);
            hashMap.put(1L, hashSet2);
            HashSet hashSet3 = new HashSet();
            UseCaseConfigFactory.CaptureType captureType3 = UseCaseConfigFactory.CaptureType.IMAGE_CAPTURE;
            hashSet3.add(captureType3);
            hashMap.put(2L, hashSet3);
            HashSet hashSet4 = new HashSet();
            UseCaseConfigFactory.CaptureType captureType4 = UseCaseConfigFactory.CaptureType.VIDEO_CAPTURE;
            hashSet4.add(captureType4);
            hashMap.put(3L, hashSet4);
            HashSet hashSet5 = new HashSet();
            hashSet5.add(captureType);
            hashSet5.add(captureType3);
            hashSet5.add(captureType4);
            hashMap2.put(4L, hashSet5);
            HashSet hashSet6 = new HashSet();
            hashSet6.add(captureType);
            hashSet6.add(captureType4);
            hashMap2.put(3L, hashSet6);
        }
    }

    public static boolean a(Map<Integer, androidx.camera.core.impl.a> map, Map<Integer, androidx.camera.core.impl.p2<?>> map2, List<SurfaceConfig> list) {
        List<UseCaseConfigFactory.CaptureType> emptyList;
        UseCaseConfigFactory.CaptureType captureType;
        for (int i10 = 0; i10 < list.size(); i10++) {
            long f10 = list.get(i10).f();
            if (map.containsKey(Integer.valueOf(i10))) {
                androidx.camera.core.impl.a aVar = map.get(Integer.valueOf(i10));
                if (aVar.b().size() == 1) {
                    captureType = aVar.b().get(0);
                } else {
                    captureType = UseCaseConfigFactory.CaptureType.STREAM_SHARING;
                }
                if (!g(captureType, f10, aVar.b())) {
                    return false;
                }
            } else if (map2.containsKey(Integer.valueOf(i10))) {
                androidx.camera.core.impl.p2<?> p2Var = map2.get(Integer.valueOf(i10));
                UseCaseConfigFactory.CaptureType N = p2Var.N();
                if (p2Var.N() == UseCaseConfigFactory.CaptureType.STREAM_SHARING) {
                    emptyList = ((j0.j) p2Var).Y();
                } else {
                    emptyList = Collections.emptyList();
                }
                if (!g(N, f10, emptyList)) {
                    return false;
                }
            } else {
                throw new AssertionError("SurfaceConfig does not map to any use case");
            }
        }
        return true;
    }

    private static boolean b(Set<Long> set, Set<Long> set2) {
        for (Long l10 : set2) {
            if (!set.contains(l10)) {
                return false;
            }
        }
        return true;
    }

    public static boolean c(q.c0 c0Var, List<SurfaceConfig> list) {
        CameraCharacteristics.Key key;
        if (Build.VERSION.SDK_INT >= 33) {
            key = CameraCharacteristics.SCALER_AVAILABLE_STREAM_USE_CASES;
            long[] jArr = (long[]) c0Var.a(key);
            if (jArr == null || jArr.length == 0) {
                return false;
            }
            HashSet hashSet = new HashSet();
            for (long j10 : jArr) {
                hashSet.add(Long.valueOf(j10));
            }
            for (SurfaceConfig surfaceConfig : list) {
                if (!hashSet.contains(Long.valueOf(surfaceConfig.f()))) {
                    return false;
                }
            }
            return true;
        }
        return false;
    }

    public static boolean d(List<androidx.camera.core.impl.a> list, List<androidx.camera.core.impl.p2<?>> list2) {
        for (androidx.camera.core.impl.a aVar : list) {
            if (j(aVar.e(), aVar.b().get(0))) {
                return true;
            }
        }
        for (androidx.camera.core.impl.p2<?> p2Var : list2) {
            if (j(p2Var, p2Var.N())) {
                return true;
            }
        }
        return false;
    }

    public static p.a e(androidx.camera.core.impl.p2<?> p2Var) {
        androidx.camera.core.impl.h1 c02 = androidx.camera.core.impl.h1.c0();
        Config.a<?> aVar = p.a.K;
        if (p2Var.b(aVar)) {
            c02.r(aVar, (Long) p2Var.a(aVar));
        }
        Config.a<?> aVar2 = androidx.camera.core.impl.p2.D;
        if (p2Var.b(aVar2)) {
            c02.r(aVar2, (Boolean) p2Var.a(aVar2));
        }
        Config.a<?> aVar3 = androidx.camera.core.impl.v0.J;
        if (p2Var.b(aVar3)) {
            c02.r(aVar3, (Integer) p2Var.a(aVar3));
        }
        Config.a<?> aVar4 = androidx.camera.core.impl.w0.f3122l;
        if (p2Var.b(aVar4)) {
            c02.r(aVar4, (Integer) p2Var.a(aVar4));
        }
        return new p.a(c02);
    }

    private static Config f(Config config, long j10) {
        Config.a<Long> aVar = f2397a;
        if (config.b(aVar) && ((Long) config.a(aVar)).longValue() == j10) {
            return null;
        }
        androidx.camera.core.impl.h1 d02 = androidx.camera.core.impl.h1.d0(config);
        d02.r(aVar, Long.valueOf(j10));
        return new p.a(d02);
    }

    private static boolean g(UseCaseConfigFactory.CaptureType captureType, long j10, List<UseCaseConfigFactory.CaptureType> list) {
        if (Build.VERSION.SDK_INT < 33) {
            return false;
        }
        if (captureType == UseCaseConfigFactory.CaptureType.STREAM_SHARING) {
            Map<Long, Set<UseCaseConfigFactory.CaptureType>> map = f2399c;
            if (!map.containsKey(Long.valueOf(j10))) {
                return false;
            }
            Set<UseCaseConfigFactory.CaptureType> set = map.get(Long.valueOf(j10));
            if (list.size() != set.size()) {
                return false;
            }
            for (UseCaseConfigFactory.CaptureType captureType2 : list) {
                if (!set.contains(captureType2)) {
                    return false;
                }
            }
            return true;
        }
        Map<Long, Set<UseCaseConfigFactory.CaptureType>> map2 = f2398b;
        if (!map2.containsKey(Long.valueOf(j10)) || !map2.get(Long.valueOf(j10)).contains(captureType)) {
            return false;
        }
        return true;
    }

    public static boolean h(q.c0 c0Var) {
        CameraCharacteristics.Key key;
        if (Build.VERSION.SDK_INT >= 33) {
            key = CameraCharacteristics.SCALER_AVAILABLE_STREAM_USE_CASES;
            long[] jArr = (long[]) c0Var.a(key);
            if (jArr == null || jArr.length == 0) {
                return false;
            }
            return true;
        }
        return false;
    }

    private static boolean i(List<androidx.camera.core.impl.a> list, List<androidx.camera.core.impl.p2<?>> list2, Set<Long> set) {
        boolean z10;
        boolean z11;
        HashSet hashSet = new HashSet();
        Iterator<androidx.camera.core.impl.a> it2 = list.iterator();
        if (it2.hasNext()) {
            androidx.camera.core.impl.a next = it2.next();
            Config e10 = next.e();
            Config.a<Long> aVar = p.a.K;
            if (!e10.b(aVar) || ((Long) next.e().a(aVar)).longValue() == 0) {
                z11 = true;
                z10 = false;
            } else {
                z10 = true;
                z11 = false;
            }
        } else {
            z10 = false;
            z11 = false;
        }
        for (androidx.camera.core.impl.p2<?> p2Var : list2) {
            Config.a<?> aVar2 = p.a.K;
            if (!p2Var.b(aVar2)) {
                if (z10) {
                    o();
                }
            } else {
                long longValue = ((Long) p2Var.a(aVar2)).longValue();
                if (longValue == 0) {
                    if (z10) {
                        o();
                    }
                } else {
                    if (z11) {
                        o();
                    }
                    hashSet.add(Long.valueOf(longValue));
                    z10 = true;
                }
            }
            z11 = true;
        }
        if (!z11 && b(set, hashSet)) {
            return true;
        }
        return false;
    }

    private static boolean j(Config config, UseCaseConfigFactory.CaptureType captureType) {
        if (((Boolean) config.g(androidx.camera.core.impl.p2.D, Boolean.FALSE)).booleanValue()) {
            return false;
        }
        Config.a<Integer> aVar = androidx.camera.core.impl.v0.J;
        if (!config.b(aVar) || c5.b(captureType, ((Integer) config.a(aVar)).intValue()) != 5) {
            return false;
        }
        return true;
    }

    public static boolean k(q.c0 c0Var, List<androidx.camera.core.impl.a> list, Map<androidx.camera.core.impl.p2<?>, androidx.camera.core.impl.f2> map, Map<androidx.camera.core.impl.a, androidx.camera.core.impl.f2> map2) {
        CameraCharacteristics.Key key;
        if (Build.VERSION.SDK_INT < 33) {
            return false;
        }
        ArrayList<androidx.camera.core.impl.p2> arrayList = new ArrayList(map.keySet());
        for (androidx.camera.core.impl.a aVar : list) {
            androidx.core.util.i.g(aVar.e());
        }
        for (androidx.camera.core.impl.p2 p2Var : arrayList) {
            androidx.core.util.i.g(((androidx.camera.core.impl.f2) androidx.core.util.i.g(map.get(p2Var))).d());
        }
        key = CameraCharacteristics.SCALER_AVAILABLE_STREAM_USE_CASES;
        long[] jArr = (long[]) c0Var.a(key);
        if (jArr != null && jArr.length != 0) {
            HashSet hashSet = new HashSet();
            for (long j10 : jArr) {
                hashSet.add(Long.valueOf(j10));
            }
            if (i(list, arrayList, hashSet)) {
                for (androidx.camera.core.impl.a aVar2 : list) {
                    Config e10 = aVar2.e();
                    Config f10 = f(e10, ((Long) e10.a(p.a.K)).longValue());
                    if (f10 != null) {
                        map2.put(aVar2, aVar2.i(f10));
                    }
                }
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    androidx.camera.core.impl.p2<?> p2Var2 = (androidx.camera.core.impl.p2) it2.next();
                    androidx.camera.core.impl.f2 f2Var = map.get(p2Var2);
                    Config d10 = f2Var.d();
                    Config f11 = f(d10, ((Long) d10.a(p.a.K)).longValue());
                    if (f11 != null) {
                        map.put(p2Var2, f2Var.g().d(f11).a());
                    }
                }
                return true;
            }
        }
        return false;
    }

    public static void l(Map<androidx.camera.core.impl.p2<?>, androidx.camera.core.impl.f2> map, Map<androidx.camera.core.impl.a, androidx.camera.core.impl.f2> map2, Map<Integer, androidx.camera.core.impl.a> map3, Map<Integer, androidx.camera.core.impl.p2<?>> map4, List<SurfaceConfig> list) {
        for (int i10 = 0; i10 < list.size(); i10++) {
            long f10 = list.get(i10).f();
            if (map3.containsKey(Integer.valueOf(i10))) {
                androidx.camera.core.impl.a aVar = map3.get(Integer.valueOf(i10));
                Config f11 = f(aVar.e(), f10);
                if (f11 != null) {
                    map2.put(aVar, aVar.i(f11));
                }
            } else if (map4.containsKey(Integer.valueOf(i10))) {
                androidx.camera.core.impl.p2<?> p2Var = map4.get(Integer.valueOf(i10));
                androidx.camera.core.impl.f2 f2Var = map.get(p2Var);
                Config f12 = f(f2Var.d(), f10);
                if (f12 != null) {
                    map.put(p2Var, f2Var.g().d(f12).a());
                }
            } else {
                throw new AssertionError("SurfaceConfig does not map to any use case");
            }
        }
    }

    public static void m(Collection<SessionConfig> collection, Collection<androidx.camera.core.impl.p2<?>> collection2, Map<DeferrableSurface, Long> map) {
        boolean z10;
        ArrayList arrayList = new ArrayList(collection2);
        Iterator<SessionConfig> it2 = collection.iterator();
        while (true) {
            if (it2.hasNext()) {
                SessionConfig next = it2.next();
                Config f10 = next.f();
                Config.a<Long> aVar = f2397a;
                if (f10.b(aVar) && next.o().size() != 1) {
                    androidx.camera.core.n1.c("StreamUseCaseUtil", String.format("SessionConfig has stream use case but also contains %d surfaces, abort populateSurfaceToStreamUseCaseMapping().", Integer.valueOf(next.o().size())));
                    return;
                } else if (next.f().b(aVar)) {
                    z10 = true;
                    break;
                }
            } else {
                z10 = false;
                break;
            }
        }
        if (z10) {
            int i10 = 0;
            for (SessionConfig sessionConfig : collection) {
                if (((androidx.camera.core.impl.p2) arrayList.get(i10)).N() == UseCaseConfigFactory.CaptureType.METERING_REPEATING) {
                    androidx.core.util.i.j(!sessionConfig.o().isEmpty(), "MeteringRepeating should contain a surface");
                    map.put(sessionConfig.o().get(0), 1L);
                } else {
                    Config f11 = sessionConfig.f();
                    Config.a<Long> aVar2 = f2397a;
                    if (f11.b(aVar2) && !sessionConfig.o().isEmpty()) {
                        map.put(sessionConfig.o().get(0), (Long) sessionConfig.f().a(aVar2));
                    }
                }
                i10++;
            }
        }
    }

    public static boolean n(p4.b bVar) {
        if (bVar.a() == 0 && bVar.b() == 8) {
            return true;
        }
        return false;
    }

    private static void o() {
        throw new IllegalArgumentException("Either all use cases must have non-default stream use case assigned or none should have it");
    }
}
