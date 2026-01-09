package hl;
/* compiled from: JsonElementMarker.kt */
/* loaded from: classes5.dex */
public final class x {

    /* renamed from: a  reason: collision with root package name */
    private final gl.c0 f44643a;

    /* renamed from: b  reason: collision with root package name */
    private boolean f44644b;

    /* compiled from: JsonElementMarker.kt */
    /* loaded from: classes5.dex */
    /* synthetic */ class a extends kotlin.jvm.internal.o implements jk.p<el.f, Integer, Boolean> {
        a(Object obj) {
            super(2, obj, x.class, "readIfAbsent", "readIfAbsent(Lkotlinx/serialization/descriptors/SerialDescriptor;I)Z", 0);
        }

        public final Boolean a(el.f p02, int i10) {
            kotlin.jvm.internal.r.g(p02, "p0");
            return Boolean.valueOf(((x) this.receiver).e(p02, i10));
        }

        @Override // jk.p
        public /* bridge */ /* synthetic */ Boolean invoke(el.f fVar, Integer num) {
            return a(fVar, num.intValue());
        }
    }

    public x(el.f descriptor) {
        kotlin.jvm.internal.r.g(descriptor, "descriptor");
        this.f44643a = new gl.c0(descriptor, new a(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean e(el.f fVar, int i10) {
        boolean z10;
        if (!fVar.j(i10) && fVar.h(i10).b()) {
            z10 = true;
        } else {
            z10 = false;
        }
        this.f44644b = z10;
        return z10;
    }

    public final boolean b() {
        return this.f44644b;
    }

    public final void c(int i10) {
        this.f44643a.a(i10);
    }

    public final int d() {
        return this.f44643a.d();
    }
}
