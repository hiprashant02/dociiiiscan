package gl;

import gl.i0;
/* compiled from: InlineClassDescriptor.kt */
/* loaded from: classes5.dex */
public final class o0 {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: InlineClassDescriptor.kt */
    /* loaded from: classes5.dex */
    public static final class a<T> implements i0<T> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ cl.c<T> f43923a;

        a(cl.c<T> cVar) {
            this.f43923a = cVar;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // gl.i0
        public cl.c<?>[] childSerializers() {
            return new cl.c[]{this.f43923a};
        }

        @Override // cl.b
        public T deserialize(fl.e decoder) {
            kotlin.jvm.internal.r.g(decoder, "decoder");
            throw new IllegalStateException("unsupported".toString());
        }

        @Override // cl.c, cl.i, cl.b
        public el.f getDescriptor() {
            throw new IllegalStateException("unsupported".toString());
        }

        @Override // cl.i
        public void serialize(fl.f encoder, T t10) {
            kotlin.jvm.internal.r.g(encoder, "encoder");
            throw new IllegalStateException("unsupported".toString());
        }

        @Override // gl.i0
        public cl.c<?>[] typeParametersSerializers() {
            return i0.a.a(this);
        }
    }

    public static final <T> el.f a(String name, cl.c<T> primitiveSerializer) {
        kotlin.jvm.internal.r.g(name, "name");
        kotlin.jvm.internal.r.g(primitiveSerializer, "primitiveSerializer");
        return new n0(name, new a(primitiveSerializer));
    }
}
