package hl;

import java.util.LinkedHashMap;
import java.util.Map;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: TreeJsonEncoder.kt */
/* loaded from: classes5.dex */
public class g0 extends d {

    /* renamed from: f  reason: collision with root package name */
    private final Map<String, kotlinx.serialization.json.h> f44578f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g0(kotlinx.serialization.json.a json, jk.l<? super kotlinx.serialization.json.h, xj.e0> nodeConsumer) {
        super(json, nodeConsumer, null);
        kotlin.jvm.internal.r.g(json, "json");
        kotlin.jvm.internal.r.g(nodeConsumer, "nodeConsumer");
        this.f44578f = new LinkedHashMap();
    }

    @Override // gl.h2, fl.d
    public <T> void k(el.f descriptor, int i10, cl.i<? super T> serializer, T t10) {
        kotlin.jvm.internal.r.g(descriptor, "descriptor");
        kotlin.jvm.internal.r.g(serializer, "serializer");
        if (t10 != null || this.f44565d.f()) {
            super.k(descriptor, i10, serializer, t10);
        }
    }

    @Override // hl.d
    public kotlinx.serialization.json.h r0() {
        return new kotlinx.serialization.json.u(this.f44578f);
    }

    @Override // hl.d
    public void s0(String key, kotlinx.serialization.json.h element) {
        kotlin.jvm.internal.r.g(key, "key");
        kotlin.jvm.internal.r.g(element, "element");
        this.f44578f.put(key, element);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final Map<String, kotlinx.serialization.json.h> t0() {
        return this.f44578f;
    }
}
