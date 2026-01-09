package gl;
/* compiled from: PrimitiveArraysSerializers.kt */
/* loaded from: classes5.dex */
public final class o2 extends v1<xj.x, xj.y, n2> {

    /* renamed from: c  reason: collision with root package name */
    public static final o2 f43925c = new o2();

    private o2() {
        super(dl.a.E(xj.x.f54875b));
    }

    @Override // gl.a
    public /* bridge */ /* synthetic */ int e(Object obj) {
        return v(((xj.y) obj).q());
    }

    @Override // gl.a
    public /* bridge */ /* synthetic */ Object k(Object obj) {
        return y(((xj.y) obj).q());
    }

    @Override // gl.v1
    public /* bridge */ /* synthetic */ xj.y r() {
        return xj.y.a(w());
    }

    @Override // gl.v1
    public /* bridge */ /* synthetic */ void u(fl.d dVar, xj.y yVar, int i10) {
        z(dVar, yVar.q(), i10);
    }

    protected int v(int[] collectionSize) {
        kotlin.jvm.internal.r.g(collectionSize, "$this$collectionSize");
        return xj.y.k(collectionSize);
    }

    protected int[] w() {
        return xj.y.b(0);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // gl.u, gl.a
    /* renamed from: x */
    public void h(fl.c decoder, int i10, n2 builder, boolean z10) {
        kotlin.jvm.internal.r.g(decoder, "decoder");
        kotlin.jvm.internal.r.g(builder, "builder");
        builder.e(xj.x.b(decoder.B(getDescriptor(), i10).g()));
    }

    protected n2 y(int[] toBuilder) {
        kotlin.jvm.internal.r.g(toBuilder, "$this$toBuilder");
        return new n2(toBuilder, null);
    }

    protected void z(fl.d encoder, int[] content, int i10) {
        kotlin.jvm.internal.r.g(encoder, "encoder");
        kotlin.jvm.internal.r.g(content, "content");
        for (int i11 = 0; i11 < i10; i11++) {
            encoder.t(getDescriptor(), i11).C(xj.y.i(content, i11));
        }
    }
}
