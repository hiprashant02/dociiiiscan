package qb;

import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
/* compiled from: com.google.android.play:app-update@@2.1.0 */
/* loaded from: classes3.dex */
public final class n {

    /* renamed from: a  reason: collision with root package name */
    private static final Set f51030a = new HashSet(Arrays.asList("app_update", "review"));

    /* renamed from: b  reason: collision with root package name */
    private static final Set f51031b = new HashSet(Arrays.asList("native", "unity"));

    /* renamed from: c  reason: collision with root package name */
    private static final Map f51032c = new HashMap();

    /* renamed from: d  reason: collision with root package name */
    private static final p f51033d = new p("PlayCoreVersion");

    public static synchronized Map a(String str) {
        Map map;
        synchronized (n.class) {
            Map map2 = f51032c;
            if (!map2.containsKey("app_update")) {
                HashMap hashMap = new HashMap();
                hashMap.put("java", 11004);
                map2.put("app_update", hashMap);
            }
            map = (Map) map2.get("app_update");
        }
        return map;
    }
}
