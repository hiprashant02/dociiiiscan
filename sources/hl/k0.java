package hl;

import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
/* compiled from: TreeJsonEncoder.kt */
/* loaded from: classes5.dex */
final class k0 extends g0 {

    /* renamed from: g  reason: collision with root package name */
    private String f44596g;

    /* renamed from: h  reason: collision with root package name */
    private boolean f44597h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k0(kotlinx.serialization.json.a json, jk.l<? super kotlinx.serialization.json.h, xj.e0> nodeConsumer) {
        super(json, nodeConsumer);
        kotlin.jvm.internal.r.g(json, "json");
        kotlin.jvm.internal.r.g(nodeConsumer, "nodeConsumer");
        this.f44597h = true;
    }

    @Override // hl.g0, hl.d
    public kotlinx.serialization.json.h r0() {
        return new kotlinx.serialization.json.u(t0());
    }

    @Override // hl.g0, hl.d
    public void s0(String key, kotlinx.serialization.json.h element) {
        kotlin.jvm.internal.r.g(key, "key");
        kotlin.jvm.internal.r.g(element, "element");
        if (this.f44597h) {
            if (element instanceof kotlinx.serialization.json.x) {
                this.f44596g = ((kotlinx.serialization.json.x) element).a();
                this.f44597h = false;
                return;
            } else if (!(element instanceof kotlinx.serialization.json.u)) {
                if (element instanceof kotlinx.serialization.json.b) {
                    throw y.d(kotlinx.serialization.json.c.f48143a.getDescriptor());
                }
                throw new NoWhenBranchMatchedException();
            } else {
                throw y.d(kotlinx.serialization.json.w.f48197a.getDescriptor());
            }
        }
        Map<String, kotlinx.serialization.json.h> t02 = t0();
        String str = this.f44596g;
        if (str == null) {
            kotlin.jvm.internal.r.x("tag");
            str = null;
        }
        t02.put(str, element);
        this.f44597h = true;
    }
}
