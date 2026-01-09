package hl;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
/* compiled from: createMapForCache.kt */
/* loaded from: classes5.dex */
public final class u {
    public static final <K, V> Map<K, V> a(int i10) {
        return new ConcurrentHashMap(i10);
    }
}
