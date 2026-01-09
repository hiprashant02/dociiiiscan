package hl;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: TreeJsonEncoder.kt */
/* loaded from: classes5.dex */
public final class c0 extends d {

    /* renamed from: f  reason: collision with root package name */
    private kotlinx.serialization.json.h f44562f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c0(kotlinx.serialization.json.a json, jk.l<? super kotlinx.serialization.json.h, xj.e0> nodeConsumer) {
        super(json, nodeConsumer, null);
        kotlin.jvm.internal.r.g(json, "json");
        kotlin.jvm.internal.r.g(nodeConsumer, "nodeConsumer");
        Z("primitive");
    }

    @Override // hl.d
    public kotlinx.serialization.json.h r0() {
        kotlinx.serialization.json.h hVar = this.f44562f;
        if (hVar != null) {
            return hVar;
        }
        throw new IllegalArgumentException("Primitive element has not been recorded. Is call to .encodeXxx is missing in serializer?".toString());
    }

    @Override // hl.d
    public void s0(String key, kotlinx.serialization.json.h element) {
        boolean z10;
        kotlin.jvm.internal.r.g(key, "key");
        kotlin.jvm.internal.r.g(element, "element");
        boolean z11 = true;
        if (key == "primitive") {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            if (this.f44562f != null) {
                z11 = false;
            }
            if (z11) {
                this.f44562f = element;
                return;
            }
            throw new IllegalArgumentException("Primitive element was already recorded. Does call to .encodeXxx happen more than once?".toString());
        }
        throw new IllegalArgumentException("This output can only consume primitives with 'primitive' tag".toString());
    }
}
