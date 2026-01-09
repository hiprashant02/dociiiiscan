package gl;
/* compiled from: PrimitiveArraysSerializers.kt */
/* loaded from: classes5.dex */
public final class d2 extends v1<Short, short[], c2> {

    /* renamed from: c  reason: collision with root package name */
    public static final d2 f43854c = new d2();

    private d2() {
        super(dl.a.A(kotlin.jvm.internal.i0.f48059a));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // gl.a
    /* renamed from: v */
    public int e(short[] sArr) {
        kotlin.jvm.internal.r.g(sArr, "<this>");
        return sArr.length;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // gl.v1
    /* renamed from: w */
    public short[] r() {
        return new short[0];
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // gl.u, gl.a
    /* renamed from: x */
    public void h(fl.c decoder, int i10, c2 builder, boolean z10) {
        kotlin.jvm.internal.r.g(decoder, "decoder");
        kotlin.jvm.internal.r.g(builder, "builder");
        builder.e(decoder.s(getDescriptor(), i10));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // gl.a
    /* renamed from: y */
    public c2 k(short[] sArr) {
        kotlin.jvm.internal.r.g(sArr, "<this>");
        return new c2(sArr);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // gl.v1
    /* renamed from: z */
    public void u(fl.d encoder, short[] content, int i10) {
        kotlin.jvm.internal.r.g(encoder, "encoder");
        kotlin.jvm.internal.r.g(content, "content");
        for (int i11 = 0; i11 < i10; i11++) {
            encoder.s(getDescriptor(), i11, content[i11]);
        }
    }
}
