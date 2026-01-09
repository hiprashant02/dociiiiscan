package gl;

import fl.c;
import kotlinx.serialization.SerializationException;
/* compiled from: Tuples.kt */
/* loaded from: classes5.dex */
public final class i2<A, B, C> implements cl.c<xj.t<? extends A, ? extends B, ? extends C>> {

    /* renamed from: a  reason: collision with root package name */
    private final cl.c<A> f43890a;

    /* renamed from: b  reason: collision with root package name */
    private final cl.c<B> f43891b;

    /* renamed from: c  reason: collision with root package name */
    private final cl.c<C> f43892c;

    /* renamed from: d  reason: collision with root package name */
    private final el.f f43893d;

    /* compiled from: Tuples.kt */
    /* loaded from: classes5.dex */
    static final class a extends kotlin.jvm.internal.s implements jk.l<el.a, xj.e0> {

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ i2<A, B, C> f43894e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(i2<A, B, C> i2Var) {
            super(1);
            this.f43894e = i2Var;
        }

        public final void a(el.a buildClassSerialDescriptor) {
            kotlin.jvm.internal.r.g(buildClassSerialDescriptor, "$this$buildClassSerialDescriptor");
            el.a.b(buildClassSerialDescriptor, "first", ((i2) this.f43894e).f43890a.getDescriptor(), null, false, 12, null);
            el.a.b(buildClassSerialDescriptor, "second", ((i2) this.f43894e).f43891b.getDescriptor(), null, false, 12, null);
            el.a.b(buildClassSerialDescriptor, "third", ((i2) this.f43894e).f43892c.getDescriptor(), null, false, 12, null);
        }

        @Override // jk.l
        public /* bridge */ /* synthetic */ xj.e0 invoke(el.a aVar) {
            a(aVar);
            return xj.e0.f54843a;
        }
    }

    public i2(cl.c<A> aSerializer, cl.c<B> bSerializer, cl.c<C> cSerializer) {
        kotlin.jvm.internal.r.g(aSerializer, "aSerializer");
        kotlin.jvm.internal.r.g(bSerializer, "bSerializer");
        kotlin.jvm.internal.r.g(cSerializer, "cSerializer");
        this.f43890a = aSerializer;
        this.f43891b = bSerializer;
        this.f43892c = cSerializer;
        this.f43893d = el.i.b("kotlin.Triple", new el.f[0], new a(this));
    }

    private final xj.t<A, B, C> d(fl.c cVar) {
        Object c10 = c.a.c(cVar, getDescriptor(), 0, this.f43890a, null, 8, null);
        Object c11 = c.a.c(cVar, getDescriptor(), 1, this.f43891b, null, 8, null);
        Object c12 = c.a.c(cVar, getDescriptor(), 2, this.f43892c, null, 8, null);
        cVar.b(getDescriptor());
        return new xj.t<>(c10, c11, c12);
    }

    private final xj.t<A, B, C> e(fl.c cVar) {
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        Object obj5;
        Object obj6;
        obj = j2.f43903a;
        obj2 = j2.f43903a;
        obj3 = j2.f43903a;
        while (true) {
            int E = cVar.E(getDescriptor());
            if (E != -1) {
                if (E != 0) {
                    if (E != 1) {
                        if (E == 2) {
                            obj3 = c.a.c(cVar, getDescriptor(), 2, this.f43892c, null, 8, null);
                        } else {
                            throw new SerializationException("Unexpected index " + E);
                        }
                    } else {
                        obj2 = c.a.c(cVar, getDescriptor(), 1, this.f43891b, null, 8, null);
                    }
                } else {
                    obj = c.a.c(cVar, getDescriptor(), 0, this.f43890a, null, 8, null);
                }
            } else {
                cVar.b(getDescriptor());
                obj4 = j2.f43903a;
                if (obj != obj4) {
                    obj5 = j2.f43903a;
                    if (obj2 != obj5) {
                        obj6 = j2.f43903a;
                        if (obj3 != obj6) {
                            return new xj.t<>(obj, obj2, obj3);
                        }
                        throw new SerializationException("Element 'third' is missing");
                    }
                    throw new SerializationException("Element 'second' is missing");
                }
                throw new SerializationException("Element 'first' is missing");
            }
        }
    }

    @Override // cl.b
    /* renamed from: f */
    public xj.t<A, B, C> deserialize(fl.e decoder) {
        kotlin.jvm.internal.r.g(decoder, "decoder");
        fl.c c10 = decoder.c(getDescriptor());
        if (c10.n()) {
            return d(c10);
        }
        return e(c10);
    }

    @Override // cl.i
    /* renamed from: g */
    public void serialize(fl.f encoder, xj.t<? extends A, ? extends B, ? extends C> value) {
        kotlin.jvm.internal.r.g(encoder, "encoder");
        kotlin.jvm.internal.r.g(value, "value");
        fl.d c10 = encoder.c(getDescriptor());
        c10.z(getDescriptor(), 0, this.f43890a, value.d());
        c10.z(getDescriptor(), 1, this.f43891b, value.e());
        c10.z(getDescriptor(), 2, this.f43892c, value.f());
        c10.b(getDescriptor());
    }

    @Override // cl.c, cl.i, cl.b
    public el.f getDescriptor() {
        return this.f43893d;
    }
}
