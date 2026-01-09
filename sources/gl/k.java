package gl;
/* compiled from: PrimitiveArraysSerializers.kt */
/* loaded from: classes5.dex */
public final class k extends v1<Byte, byte[], j> {

    /* renamed from: c  reason: collision with root package name */
    public static final k f43904c = new k();

    private k() {
        super(dl.a.u(kotlin.jvm.internal.d.f48043a));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // gl.a
    /* renamed from: v */
    public int e(byte[] bArr) {
        kotlin.jvm.internal.r.g(bArr, "<this>");
        return bArr.length;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // gl.v1
    /* renamed from: w */
    public byte[] r() {
        return new byte[0];
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // gl.u, gl.a
    /* renamed from: x */
    public void h(fl.c decoder, int i10, j builder, boolean z10) {
        kotlin.jvm.internal.r.g(decoder, "decoder");
        kotlin.jvm.internal.r.g(builder, "builder");
        builder.e(decoder.l(getDescriptor(), i10));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // gl.a
    /* renamed from: y */
    public j k(byte[] bArr) {
        kotlin.jvm.internal.r.g(bArr, "<this>");
        return new j(bArr);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // gl.v1
    /* renamed from: z */
    public void u(fl.d encoder, byte[] content, int i10) {
        kotlin.jvm.internal.r.g(encoder, "encoder");
        kotlin.jvm.internal.r.g(content, "content");
        for (int i11 = 0; i11 < i10; i11++) {
            encoder.j(getDescriptor(), i11, content[i11]);
        }
    }
}
