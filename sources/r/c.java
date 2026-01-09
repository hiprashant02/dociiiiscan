package r;

import android.hardware.camera2.params.DynamicRangeProfiles;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import okhttp3.internal.ws.RealWebSocket;
/* compiled from: DynamicRangeConversions.java */
/* loaded from: classes.dex */
public final class c {

    /* renamed from: a  reason: collision with root package name */
    private static final Map<Long, androidx.camera.core.b0> f51248a;

    /* renamed from: b  reason: collision with root package name */
    private static final Map<androidx.camera.core.b0, List<Long>> f51249b;

    static {
        HashMap hashMap = new HashMap();
        f51248a = hashMap;
        HashMap hashMap2 = new HashMap();
        f51249b = hashMap2;
        androidx.camera.core.b0 b0Var = androidx.camera.core.b0.f2715d;
        hashMap.put(1L, b0Var);
        hashMap2.put(b0Var, Collections.singletonList(1L));
        hashMap.put(2L, androidx.camera.core.b0.f2717f);
        hashMap2.put((androidx.camera.core.b0) hashMap.get(2L), Collections.singletonList(2L));
        androidx.camera.core.b0 b0Var2 = androidx.camera.core.b0.f2718g;
        hashMap.put(4L, b0Var2);
        hashMap2.put(b0Var2, Collections.singletonList(4L));
        androidx.camera.core.b0 b0Var3 = androidx.camera.core.b0.f2719h;
        hashMap.put(8L, b0Var3);
        hashMap2.put(b0Var3, Collections.singletonList(8L));
        List<Long> asList = Arrays.asList(64L, 128L, 16L, 32L);
        for (Long l10 : asList) {
            f51248a.put(l10, androidx.camera.core.b0.f2720i);
        }
        f51249b.put(androidx.camera.core.b0.f2720i, asList);
        List<Long> asList2 = Arrays.asList(Long.valueOf((long) RealWebSocket.DEFAULT_MINIMUM_DEFLATE_SIZE), 2048L, 256L, 512L);
        for (Long l11 : asList2) {
            f51248a.put(l11, androidx.camera.core.b0.f2721j);
        }
        f51249b.put(androidx.camera.core.b0.f2721j, asList2);
    }

    public static Long a(androidx.camera.core.b0 b0Var, DynamicRangeProfiles dynamicRangeProfiles) {
        Set supportedProfiles;
        List<Long> list = f51249b.get(b0Var);
        if (list != null) {
            supportedProfiles = dynamicRangeProfiles.getSupportedProfiles();
            for (Long l10 : list) {
                if (supportedProfiles.contains(l10)) {
                    return l10;
                }
            }
            return null;
        }
        return null;
    }

    public static androidx.camera.core.b0 b(long j10) {
        return f51248a.get(Long.valueOf(j10));
    }
}
