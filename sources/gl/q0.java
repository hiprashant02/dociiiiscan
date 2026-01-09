package gl;
/* compiled from: PrimitiveArraysSerializers.kt */
/* loaded from: classes5.dex */
public final class q0 extends v1<Integer, int[], p0> {

    /* renamed from: c  reason: collision with root package name */
    public static final q0 f43933c = new q0();

    private q0() {
        super(dl.a.y(kotlin.jvm.internal.q.f48070a));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // gl.a
    /* renamed from: v */
    public int e(int[] iArr) {
        kotlin.jvm.internal.r.g(iArr, "<this>");
        return iArr.length;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // gl.v1
    /* renamed from: w */
    public int[] r() {
        return new int[0];
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // gl.u, gl.a
    /* renamed from: x */
    public void h(fl.c decoder, int i10, p0 builder, boolean z10) {
        kotlin.jvm.internal.r.g(decoder, "decoder");
        kotlin.jvm.internal.r.g(builder, "builder");
        builder.e(decoder.y(getDescriptor(), i10));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // gl.a
    /* renamed from: y */
    public p0 k(int[] iArr) {
        kotlin.jvm.internal.r.g(iArr, "<this>");
        return new p0(iArr);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // gl.v1
    /* renamed from: z */
    public void u(fl.d encoder, int[] content, int i10) {
        kotlin.jvm.internal.r.g(encoder, "encoder");
        kotlin.jvm.internal.r.g(content, "content");
        for (int i11 = 0; i11 < i10; i11++) {
            encoder.i(getDescriptor(), i11, content[i11]);
        }
    }
}
