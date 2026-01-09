package kotlinx.serialization.json;

import java.util.LinkedHashMap;
import java.util.Map;
/* compiled from: JsonElementBuilders.kt */
/* loaded from: classes5.dex */
public final class v {

    /* renamed from: a  reason: collision with root package name */
    private final Map<String, h> f48196a = new LinkedHashMap();

    public final u a() {
        return new u(this.f48196a);
    }

    public final h b(String key, h element) {
        kotlin.jvm.internal.r.g(key, "key");
        kotlin.jvm.internal.r.g(element, "element");
        return this.f48196a.put(key, element);
    }
}
