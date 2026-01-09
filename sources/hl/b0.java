package hl;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: TreeJsonDecoder.kt */
/* loaded from: classes5.dex */
public final class b0 extends c {

    /* renamed from: f  reason: collision with root package name */
    private final kotlinx.serialization.json.x f44558f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b0(kotlinx.serialization.json.a json, kotlinx.serialization.json.x value) {
        super(json, value, null);
        kotlin.jvm.internal.r.g(json, "json");
        kotlin.jvm.internal.r.g(value, "value");
        this.f44558f = value;
        X("primitive");
    }

    @Override // fl.c
    public int E(el.f descriptor) {
        kotlin.jvm.internal.r.g(descriptor, "descriptor");
        return 0;
    }

    @Override // hl.c
    protected kotlinx.serialization.json.h e0(String tag) {
        boolean z10;
        kotlin.jvm.internal.r.g(tag, "tag");
        if (tag == "primitive") {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            return s0();
        }
        throw new IllegalArgumentException("This input can only handle primitives with 'primitive' tag".toString());
    }

    @Override // hl.c
    /* renamed from: u0 */
    public kotlinx.serialization.json.x s0() {
        return this.f44558f;
    }
}
