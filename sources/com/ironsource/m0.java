package com.ironsource;

import java.util.HashMap;
/* loaded from: classes4.dex */
public final class m0 {

    /* renamed from: a  reason: collision with root package name */
    public static final m0 f25233a = new m0();

    /* renamed from: b  reason: collision with root package name */
    private static final HashMap<String, Long> f25234b = new HashMap<>();

    private m0() {
    }

    public final HashMap<String, Long> a() {
        return f25234b;
    }

    public final long b(String instance) {
        kotlin.jvm.internal.r.g(instance, "instance");
        Long l10 = f25234b.get(instance);
        if (l10 != null) {
            return System.currentTimeMillis() - l10.longValue();
        }
        return -1L;
    }

    public final long c(String instance) {
        kotlin.jvm.internal.r.g(instance, "instance");
        Long l10 = f25234b.get(instance);
        if (l10 != null) {
            return l10.longValue();
        }
        return -1L;
    }

    public final boolean a(String instance) {
        kotlin.jvm.internal.r.g(instance, "instance");
        HashMap<String, Long> hashMap = f25234b;
        if (hashMap.get(instance) != null) {
            hashMap.remove(instance);
            return true;
        }
        return false;
    }

    public final boolean a(String instance, long j10) {
        kotlin.jvm.internal.r.g(instance, "instance");
        if (!(instance.length() == 0)) {
            HashMap<String, Long> hashMap = f25234b;
            if (!hashMap.containsKey(instance)) {
                hashMap.put(instance, Long.valueOf(j10));
                return true;
            }
        }
        return false;
    }
}
