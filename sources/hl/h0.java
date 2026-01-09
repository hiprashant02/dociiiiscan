package hl;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: TreeJsonDecoder.kt */
/* loaded from: classes5.dex */
public final class h0 extends c {

    /* renamed from: f  reason: collision with root package name */
    private final kotlinx.serialization.json.b f44579f;

    /* renamed from: g  reason: collision with root package name */
    private final int f44580g;

    /* renamed from: h  reason: collision with root package name */
    private int f44581h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h0(kotlinx.serialization.json.a json, kotlinx.serialization.json.b value) {
        super(json, value, null);
        kotlin.jvm.internal.r.g(json, "json");
        kotlin.jvm.internal.r.g(value, "value");
        this.f44579f = value;
        this.f44580g = s0().size();
        this.f44581h = -1;
    }

    @Override // fl.c
    public int E(el.f descriptor) {
        kotlin.jvm.internal.r.g(descriptor, "descriptor");
        int i10 = this.f44581h;
        if (i10 < this.f44580g - 1) {
            int i11 = i10 + 1;
            this.f44581h = i11;
            return i11;
        }
        return -1;
    }

    @Override // gl.f1
    protected String a0(el.f desc, int i10) {
        kotlin.jvm.internal.r.g(desc, "desc");
        return String.valueOf(i10);
    }

    @Override // hl.c
    protected kotlinx.serialization.json.h e0(String tag) {
        kotlin.jvm.internal.r.g(tag, "tag");
        return s0().get(Integer.parseInt(tag));
    }

    @Override // hl.c
    /* renamed from: u0 */
    public kotlinx.serialization.json.b s0() {
        return this.f44579f;
    }
}
