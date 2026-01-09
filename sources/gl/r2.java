package gl;
/* compiled from: PrimitiveArraysSerializers.kt */
/* loaded from: classes5.dex */
public final class r2 extends v1<xj.z, xj.a0, q2> {

    /* renamed from: c  reason: collision with root package name */
    public static final r2 f43956c = new r2();

    private r2() {
        super(dl.a.F(xj.z.f54880b));
    }

    @Override // gl.a
    public /* bridge */ /* synthetic */ int e(Object obj) {
        return v(((xj.a0) obj).q());
    }

    @Override // gl.a
    public /* bridge */ /* synthetic */ Object k(Object obj) {
        return y(((xj.a0) obj).q());
    }

    @Override // gl.v1
    public /* bridge */ /* synthetic */ xj.a0 r() {
        return xj.a0.a(w());
    }

    @Override // gl.v1
    public /* bridge */ /* synthetic */ void u(fl.d dVar, xj.a0 a0Var, int i10) {
        z(dVar, a0Var.q(), i10);
    }

    protected int v(long[] collectionSize) {
        kotlin.jvm.internal.r.g(collectionSize, "$this$collectionSize");
        return xj.a0.k(collectionSize);
    }

    protected long[] w() {
        return xj.a0.b(0);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // gl.u, gl.a
    /* renamed from: x */
    public void h(fl.c decoder, int i10, q2 builder, boolean z10) {
        kotlin.jvm.internal.r.g(decoder, "decoder");
        kotlin.jvm.internal.r.g(builder, "builder");
        builder.e(xj.z.b(decoder.B(getDescriptor(), i10).j()));
    }

    protected q2 y(long[] toBuilder) {
        kotlin.jvm.internal.r.g(toBuilder, "$this$toBuilder");
        return new q2(toBuilder, null);
    }

    protected void z(fl.d encoder, long[] content, int i10) {
        kotlin.jvm.internal.r.g(encoder, "encoder");
        kotlin.jvm.internal.r.g(content, "content");
        for (int i11 = 0; i11 < i10; i11++) {
            encoder.t(getDescriptor(), i11).o(xj.a0.i(content, i11));
        }
    }
}
