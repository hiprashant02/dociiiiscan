package com.inmobi.media;

import android.content.Context;
import java.util.concurrent.ConcurrentHashMap;
/* renamed from: com.inmobi.media.z5  reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC1169z5 {

    /* renamed from: a  reason: collision with root package name */
    public static C0865e6 f23155a;

    public static final C0865e6 a() {
        C0865e6 c0865e6;
        if (f23155a == null) {
            Context d10 = Kb.d();
            if (d10 != null) {
                ConcurrentHashMap concurrentHashMap = C0865e6.f22431b;
                c0865e6 = AbstractC0850d6.a(d10, "CrashSession-store");
            } else {
                c0865e6 = null;
            }
            f23155a = c0865e6;
        }
        return f23155a;
    }

    public static final long a(AbstractC0967l3 crashType) {
        kotlin.jvm.internal.r.g(crashType, "crashType");
        C0865e6 a10 = a();
        if (a10 != null) {
            String key = crashType.f22655b;
            kotlin.jvm.internal.r.g(key, "key");
            return a10.f22432a.getLong(key, 0L);
        }
        return 0L;
    }
}
