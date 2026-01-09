package gl;
/* compiled from: PrimitiveArraysSerializers.kt */
/* loaded from: classes5.dex */
public final class l2 extends v1<xj.v, xj.w, k2> {

    /* renamed from: c  reason: collision with root package name */
    public static final l2 f43914c = new l2();

    private l2() {
        super(dl.a.D(xj.v.f54870b));
    }

    @Override // gl.a
    public /* bridge */ /* synthetic */ int e(Object obj) {
        return v(((xj.w) obj).q());
    }

    @Override // gl.a
    public /* bridge */ /* synthetic */ Object k(Object obj) {
        return y(((xj.w) obj).q());
    }

    @Override // gl.v1
    public /* bridge */ /* synthetic */ xj.w r() {
        return xj.w.a(w());
    }

    @Override // gl.v1
    public /* bridge */ /* synthetic */ void u(fl.d dVar, xj.w wVar, int i10) {
        z(dVar, wVar.q(), i10);
    }

    protected int v(byte[] collectionSize) {
        kotlin.jvm.internal.r.g(collectionSize, "$this$collectionSize");
        return xj.w.k(collectionSize);
    }

    protected byte[] w() {
        return xj.w.b(0);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // gl.u, gl.a
    /* renamed from: x */
    public void h(fl.c decoder, int i10, k2 builder, boolean z10) {
        kotlin.jvm.internal.r.g(decoder, "decoder");
        kotlin.jvm.internal.r.g(builder, "builder");
        builder.e(xj.v.b(decoder.B(getDescriptor(), i10).F()));
    }

    protected k2 y(byte[] toBuilder) {
        kotlin.jvm.internal.r.g(toBuilder, "$this$toBuilder");
        return new k2(toBuilder, null);
    }

    protected void z(fl.d encoder, byte[] content, int i10) {
        kotlin.jvm.internal.r.g(encoder, "encoder");
        kotlin.jvm.internal.r.g(content, "content");
        for (int i11 = 0; i11 < i10; i11++) {
            encoder.t(getDescriptor(), i11).h(xj.w.i(content, i11));
        }
    }
}
