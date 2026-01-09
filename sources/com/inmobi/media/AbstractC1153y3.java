package com.inmobi.media;

import com.inmobi.commons.core.configs.Config;
import java.util.HashMap;
/* renamed from: com.inmobi.media.y3  reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC1153y3 {

    /* renamed from: a  reason: collision with root package name */
    public static final HashMap f23119a = new HashMap();

    public static Config a(String str, String type) {
        kotlin.jvm.internal.r.g(type, "type");
        String b10 = b(str, type);
        HashMap hashMap = f23119a;
        Object obj = hashMap.get(b10);
        if (obj == null) {
            Config.Companion.getClass();
            obj = C2.a(type, str);
            hashMap.put(b10, obj);
        }
        return (Config) obj;
    }

    public static String b(String str, String type) {
        kotlin.jvm.internal.r.g(type, "type");
        return str + '-' + type;
    }
}
