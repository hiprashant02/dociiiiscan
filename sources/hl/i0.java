package hl;

import java.util.ArrayList;
/* compiled from: TreeJsonEncoder.kt */
/* loaded from: classes5.dex */
final class i0 extends d {

    /* renamed from: f  reason: collision with root package name */
    private final ArrayList<kotlinx.serialization.json.h> f44586f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i0(kotlinx.serialization.json.a json, jk.l<? super kotlinx.serialization.json.h, xj.e0> nodeConsumer) {
        super(json, nodeConsumer, null);
        kotlin.jvm.internal.r.g(json, "json");
        kotlin.jvm.internal.r.g(nodeConsumer, "nodeConsumer");
        this.f44586f = new ArrayList<>();
    }

    @Override // gl.g1
    protected String b0(el.f descriptor, int i10) {
        kotlin.jvm.internal.r.g(descriptor, "descriptor");
        return String.valueOf(i10);
    }

    @Override // hl.d
    public kotlinx.serialization.json.h r0() {
        return new kotlinx.serialization.json.b(this.f44586f);
    }

    @Override // hl.d
    public void s0(String key, kotlinx.serialization.json.h element) {
        kotlin.jvm.internal.r.g(key, "key");
        kotlin.jvm.internal.r.g(element, "element");
        this.f44586f.add(Integer.parseInt(key), element);
    }
}
