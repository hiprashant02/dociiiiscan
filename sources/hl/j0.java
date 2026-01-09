package hl;

import java.util.List;
/* compiled from: TreeJsonDecoder.kt */
/* loaded from: classes5.dex */
final class j0 extends f0 {

    /* renamed from: k  reason: collision with root package name */
    private final kotlinx.serialization.json.u f44590k;

    /* renamed from: l  reason: collision with root package name */
    private final List<String> f44591l;

    /* renamed from: m  reason: collision with root package name */
    private final int f44592m;

    /* renamed from: n  reason: collision with root package name */
    private int f44593n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j0(kotlinx.serialization.json.a json, kotlinx.serialization.json.u value) {
        super(json, value, null, null, 12, null);
        List<String> i02;
        kotlin.jvm.internal.r.g(json, "json");
        kotlin.jvm.internal.r.g(value, "value");
        this.f44590k = value;
        i02 = yj.z.i0(s0().keySet());
        this.f44591l = i02;
        this.f44592m = i02.size() * 2;
        this.f44593n = -1;
    }

    @Override // hl.f0, fl.c
    public int E(el.f descriptor) {
        kotlin.jvm.internal.r.g(descriptor, "descriptor");
        int i10 = this.f44593n;
        if (i10 < this.f44592m - 1) {
            int i11 = i10 + 1;
            this.f44593n = i11;
            return i11;
        }
        return -1;
    }

    @Override // hl.f0, gl.f1
    protected String a0(el.f desc, int i10) {
        kotlin.jvm.internal.r.g(desc, "desc");
        return this.f44591l.get(i10 / 2);
    }

    @Override // hl.f0, hl.c, fl.c
    public void b(el.f descriptor) {
        kotlin.jvm.internal.r.g(descriptor, "descriptor");
    }

    @Override // hl.f0, hl.c
    protected kotlinx.serialization.json.h e0(String tag) {
        Object h10;
        kotlin.jvm.internal.r.g(tag, "tag");
        if (this.f44593n % 2 != 0) {
            h10 = yj.m0.h(s0(), tag);
            return (kotlinx.serialization.json.h) h10;
        }
        return kotlinx.serialization.json.j.c(tag);
    }

    @Override // hl.f0, hl.c
    /* renamed from: w0 */
    public kotlinx.serialization.json.u s0() {
        return this.f44590k;
    }
}
