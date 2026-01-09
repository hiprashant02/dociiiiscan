package androidx.camera.core.impl;

import java.util.HashMap;
import java.util.Map;
/* compiled from: ExtendedCameraConfigProviderStore.java */
/* loaded from: classes.dex */
public final class q0 {

    /* renamed from: a  reason: collision with root package name */
    private static final Object f3028a = new Object();

    /* renamed from: b  reason: collision with root package name */
    private static final Map<Object, s> f3029b = new HashMap();

    public static s a(Object obj) {
        s sVar;
        synchronized (f3028a) {
            sVar = f3029b.get(obj);
        }
        if (sVar == null) {
            return s.f3037a;
        }
        return sVar;
    }
}
