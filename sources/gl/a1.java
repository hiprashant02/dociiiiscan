package gl;
/* compiled from: PrimitiveArraysSerializers.kt */
/* loaded from: classes5.dex */
public final class a1 extends v1<Long, long[], z0> {

    /* renamed from: c  reason: collision with root package name */
    public static final a1 f43827c = new a1();

    private a1() {
        super(dl.a.z(kotlin.jvm.internal.t.f48071a));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // gl.a
    /* renamed from: v */
    public int e(long[] jArr) {
        kotlin.jvm.internal.r.g(jArr, "<this>");
        return jArr.length;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // gl.v1
    /* renamed from: w */
    public long[] r() {
        return new long[0];
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // gl.u, gl.a
    /* renamed from: x */
    public void h(fl.c decoder, int i10, z0 builder, boolean z10) {
        kotlin.jvm.internal.r.g(decoder, "decoder");
        kotlin.jvm.internal.r.g(builder, "builder");
        builder.e(decoder.H(getDescriptor(), i10));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // gl.a
    /* renamed from: y */
    public z0 k(long[] jArr) {
        kotlin.jvm.internal.r.g(jArr, "<this>");
        return new z0(jArr);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // gl.v1
    /* renamed from: z */
    public void u(fl.d encoder, long[] content, int i10) {
        kotlin.jvm.internal.r.g(encoder, "encoder");
        kotlin.jvm.internal.r.g(content, "content");
        for (int i11 = 0; i11 < i10; i11++) {
            encoder.F(getDescriptor(), i11, content[i11]);
        }
    }
}
