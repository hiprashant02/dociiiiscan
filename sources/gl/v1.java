package gl;

import gl.t1;
import java.util.Iterator;
/* compiled from: CollectionSerializers.kt */
/* loaded from: classes5.dex */
public abstract class v1<Element, Array, Builder extends t1<Array>> extends u<Element, Array, Builder> {

    /* renamed from: b  reason: collision with root package name */
    private final el.f f43973b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v1(cl.c<Element> primitiveSerializer) {
        super(primitiveSerializer, null);
        kotlin.jvm.internal.r.g(primitiveSerializer, "primitiveSerializer");
        this.f43973b = new u1(primitiveSerializer.getDescriptor());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // gl.a
    public final Iterator<Element> d(Array array) {
        throw new IllegalStateException("This method lead to boxing and must not be used, use writeContents instead".toString());
    }

    @Override // gl.a, cl.b
    public final Array deserialize(fl.e decoder) {
        kotlin.jvm.internal.r.g(decoder, "decoder");
        return f(decoder, null);
    }

    @Override // gl.u, cl.c, cl.i, cl.b
    public final el.f getDescriptor() {
        return this.f43973b;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // gl.a
    /* renamed from: o */
    public final Builder a() {
        return (Builder) k(r());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // gl.a
    /* renamed from: p */
    public final int b(Builder builder) {
        kotlin.jvm.internal.r.g(builder, "<this>");
        return builder.d();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // gl.a
    /* renamed from: q */
    public final void c(Builder builder, int i10) {
        kotlin.jvm.internal.r.g(builder, "<this>");
        builder.b(i10);
    }

    protected abstract Array r();

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // gl.u
    /* renamed from: s */
    public final void n(Builder builder, int i10, Element element) {
        kotlin.jvm.internal.r.g(builder, "<this>");
        throw new IllegalStateException("This method lead to boxing and must not be used, use Builder.append instead".toString());
    }

    @Override // gl.u, cl.i
    public final void serialize(fl.f encoder, Array array) {
        kotlin.jvm.internal.r.g(encoder, "encoder");
        int e10 = e(array);
        el.f fVar = this.f43973b;
        fl.d D = encoder.D(fVar, e10);
        u(D, array, e10);
        D.b(fVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // gl.a
    /* renamed from: t */
    public final Array l(Builder builder) {
        kotlin.jvm.internal.r.g(builder, "<this>");
        return (Array) builder.a();
    }

    protected abstract void u(fl.d dVar, Array array, int i10);
}
