package com.inmobi.media;

import android.content.Context;
import java.util.concurrent.ConcurrentHashMap;
/* renamed from: com.inmobi.media.d6  reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC0850d6 {
    public static C0865e6 a(Context context, String fileKey) {
        ConcurrentHashMap concurrentHashMap;
        ConcurrentHashMap concurrentHashMap2;
        kotlin.jvm.internal.r.g(context, "context");
        kotlin.jvm.internal.r.g(fileKey, "fileKey");
        kotlin.jvm.internal.r.g(fileKey, "fileKey");
        String str = "com.im.keyValueStore." + fileKey;
        concurrentHashMap = C0865e6.f22431b;
        C0865e6 c0865e6 = (C0865e6) concurrentHashMap.get(str);
        if (c0865e6 == null) {
            C0865e6 c0865e62 = new C0865e6(context, str);
            concurrentHashMap2 = C0865e6.f22431b;
            C0865e6 c0865e63 = (C0865e6) concurrentHashMap2.putIfAbsent(str, c0865e62);
            if (c0865e63 != null) {
                return c0865e63;
            }
            return c0865e62;
        }
        return c0865e6;
    }
}
