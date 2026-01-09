package gl;
/* compiled from: PrimitiveArraysSerializers.kt */
/* loaded from: classes5.dex */
public final class u2 extends v1<xj.c0, xj.d0, t2> {

    /* renamed from: c  reason: collision with root package name */
    public static final u2 f43971c = new u2();

    private u2() {
        super(dl.a.G(xj.c0.f54834b));
    }

    @Override // gl.a
    public /* bridge */ /* synthetic */ int e(Object obj) {
        return v(((xj.d0) obj).q());
    }

    @Override // gl.a
    public /* bridge */ /* synthetic */ Object k(Object obj) {
        return y(((xj.d0) obj).q());
    }

    @Override // gl.v1
    public /* bridge */ /* synthetic */ xj.d0 r() {
        return xj.d0.a(w());
    }

    @Override // gl.v1
    public /* bridge */ /* synthetic */ void u(fl.d dVar, xj.d0 d0Var, int i10) {
        z(dVar, d0Var.q(), i10);
    }

    protected int v(short[] collectionSize) {
        kotlin.jvm.internal.r.g(collectionSize, "$this$collectionSize");
        return xj.d0.k(collectionSize);
    }

    protected short[] w() {
        return xj.d0.b(0);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // gl.u, gl.a
    /* renamed from: x */
    public void h(fl.c decoder, int i10, t2 builder, boolean z10) {
        kotlin.jvm.internal.r.g(decoder, "decoder");
        kotlin.jvm.internal.r.g(builder, "builder");
        builder.e(xj.c0.b(decoder.B(getDescriptor(), i10).p()));
    }

    protected t2 y(short[] toBuilder) {
        kotlin.jvm.internal.r.g(toBuilder, "$this$toBuilder");
        return new t2(toBuilder, null);
    }

    protected void z(fl.d encoder, short[] content, int i10) {
        kotlin.jvm.internal.r.g(encoder, "encoder");
        kotlin.jvm.internal.r.g(content, "content");
        for (int i11 = 0; i11 < i10; i11++) {
            encoder.t(getDescriptor(), i11).q(xj.d0.i(content, i11));
        }
    }
}
