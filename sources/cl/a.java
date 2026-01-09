package cl;

import el.j;
import gl.o1;
import java.lang.annotation.Annotation;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.jvm.internal.r;
import kotlin.jvm.internal.s;
import xj.e0;
/* compiled from: ContextualSerializer.kt */
/* loaded from: classes5.dex */
public final class a<T> implements c<T> {

    /* renamed from: a  reason: collision with root package name */
    private final pk.c<T> f8151a;

    /* renamed from: b  reason: collision with root package name */
    private final c<T> f8152b;

    /* renamed from: c  reason: collision with root package name */
    private final List<c<?>> f8153c;

    /* renamed from: d  reason: collision with root package name */
    private final el.f f8154d;

    /* compiled from: ContextualSerializer.kt */
    /* renamed from: cl.a$a  reason: collision with other inner class name */
    /* loaded from: classes5.dex */
    static final class C0140a extends s implements jk.l<el.a, e0> {

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ a<T> f8155e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0140a(a<T> aVar) {
            super(1);
            this.f8155e = aVar;
        }

        public final void a(el.a buildSerialDescriptor) {
            List<Annotation> list;
            el.f descriptor;
            r.g(buildSerialDescriptor, "$this$buildSerialDescriptor");
            c cVar = ((a) this.f8155e).f8152b;
            if (cVar != null && (descriptor = cVar.getDescriptor()) != null) {
                list = descriptor.getAnnotations();
            } else {
                list = null;
            }
            if (list == null) {
                list = yj.r.j();
            }
            buildSerialDescriptor.h(list);
        }

        @Override // jk.l
        public /* bridge */ /* synthetic */ e0 invoke(el.a aVar) {
            a(aVar);
            return e0.f54843a;
        }
    }

    public a(pk.c<T> serializableClass, c<T> cVar, c<?>[] typeArgumentsSerializers) {
        List<c<?>> c10;
        r.g(serializableClass, "serializableClass");
        r.g(typeArgumentsSerializers, "typeArgumentsSerializers");
        this.f8151a = serializableClass;
        this.f8152b = cVar;
        c10 = yj.l.c(typeArgumentsSerializers);
        this.f8153c = c10;
        this.f8154d = el.b.c(el.i.c("kotlinx.serialization.ContextualSerializer", j.a.f42176a, new el.f[0], new C0140a(this)), serializableClass);
    }

    private final c<T> b(il.c cVar) {
        c<T> b10 = cVar.b(this.f8151a, this.f8153c);
        if (b10 == null && (b10 = this.f8152b) == null) {
            o1.d(this.f8151a);
            throw new KotlinNothingValueException();
        }
        return b10;
    }

    @Override // cl.b
    public T deserialize(fl.e decoder) {
        r.g(decoder, "decoder");
        return (T) decoder.o(b(decoder.a()));
    }

    @Override // cl.c, cl.i, cl.b
    public el.f getDescriptor() {
        return this.f8154d;
    }

    @Override // cl.i
    public void serialize(fl.f encoder, T value) {
        r.g(encoder, "encoder");
        r.g(value, "value");
        encoder.B(b(encoder.a()), value);
    }
}
