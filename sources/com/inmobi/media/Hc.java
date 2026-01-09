package com.inmobi.media;

import java.util.HashMap;
import java.util.LinkedHashMap;
/* loaded from: classes4.dex */
public final class Hc {

    /* renamed from: a  reason: collision with root package name */
    public final byte f21543a;

    /* renamed from: b  reason: collision with root package name */
    public HashMap f21544b = new LinkedHashMap();

    public Hc(byte b10) {
        this.f21543a = b10;
    }

    public final Object a(String key, Class classType) {
        kotlin.jvm.internal.r.g(key, "key");
        kotlin.jvm.internal.r.g(classType, "classType");
        Object obj = this.f21544b.get(key);
        if (classType.isInstance(obj)) {
            return classType.cast(obj);
        }
        return null;
    }
}
