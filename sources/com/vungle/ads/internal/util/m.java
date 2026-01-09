package com.vungle.ads.internal.util;

import yj.m0;
/* compiled from: JsonUtil.kt */
/* loaded from: classes5.dex */
public final class m {
    public static final m INSTANCE = new m();

    private m() {
    }

    public final String getContentStringValue(kotlinx.serialization.json.u json, String key) {
        Object h10;
        kotlin.jvm.internal.r.g(json, "json");
        kotlin.jvm.internal.r.g(key, "key");
        try {
            h10 = m0.h(json, key);
            return kotlinx.serialization.json.j.l((kotlinx.serialization.json.h) h10).a();
        } catch (Exception unused) {
            return null;
        }
    }
}
