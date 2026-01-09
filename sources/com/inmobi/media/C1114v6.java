package com.inmobi.media;

import com.inmobi.commons.utils.json.Constructor;
import java.util.List;
/* renamed from: com.inmobi.media.v6  reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1114v6 extends AbstractC1091tb {

    /* renamed from: b  reason: collision with root package name */
    public final Class f23049b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1114v6(Constructor<List<Object>> constructor, Class<Object> valueClass) {
        super(constructor);
        kotlin.jvm.internal.r.g(constructor, "constructor");
        kotlin.jvm.internal.r.g(valueClass, "valueClass");
        this.f23049b = valueClass;
    }

    public final List<Object> b() {
        return (List) a().construct();
    }

    public final Class<Object> c() {
        return this.f23049b;
    }
}
