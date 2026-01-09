package gl;

import el.k;
import java.lang.annotation.Annotation;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlinx.serialization.SerializationException;
/* compiled from: ObjectSerializer.kt */
/* loaded from: classes5.dex */
public final class j1<T> implements cl.c<T> {

    /* renamed from: a  reason: collision with root package name */
    private final T f43897a;

    /* renamed from: b  reason: collision with root package name */
    private List<? extends Annotation> f43898b;

    /* renamed from: c  reason: collision with root package name */
    private final xj.j f43899c;

    /* compiled from: ObjectSerializer.kt */
    /* loaded from: classes5.dex */
    static final class a extends kotlin.jvm.internal.s implements jk.a<el.f> {

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ String f43900e;

        /* renamed from: f  reason: collision with root package name */
        final /* synthetic */ j1<T> f43901f;

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: ObjectSerializer.kt */
        /* renamed from: gl.j1$a$a  reason: collision with other inner class name */
        /* loaded from: classes5.dex */
        public static final class C0555a extends kotlin.jvm.internal.s implements jk.l<el.a, xj.e0> {

            /* renamed from: e  reason: collision with root package name */
            final /* synthetic */ j1<T> f43902e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0555a(j1<T> j1Var) {
                super(1);
                this.f43902e = j1Var;
            }

            public final void a(el.a buildSerialDescriptor) {
                kotlin.jvm.internal.r.g(buildSerialDescriptor, "$this$buildSerialDescriptor");
                buildSerialDescriptor.h(((j1) this.f43902e).f43898b);
            }

            @Override // jk.l
            public /* bridge */ /* synthetic */ xj.e0 invoke(el.a aVar) {
                a(aVar);
                return xj.e0.f54843a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(String str, j1<T> j1Var) {
            super(0);
            this.f43900e = str;
            this.f43901f = j1Var;
        }

        @Override // jk.a
        /* renamed from: b */
        public final el.f invoke() {
            return el.i.c(this.f43900e, k.d.f42181a, new el.f[0], new C0555a(this.f43901f));
        }
    }

    public j1(String serialName, T objectInstance) {
        List<? extends Annotation> j10;
        xj.j b10;
        kotlin.jvm.internal.r.g(serialName, "serialName");
        kotlin.jvm.internal.r.g(objectInstance, "objectInstance");
        this.f43897a = objectInstance;
        j10 = yj.r.j();
        this.f43898b = j10;
        b10 = xj.l.b(LazyThreadSafetyMode.PUBLICATION, new a(serialName, this));
        this.f43899c = b10;
    }

    @Override // cl.b
    public T deserialize(fl.e decoder) {
        kotlin.jvm.internal.r.g(decoder, "decoder");
        el.f descriptor = getDescriptor();
        fl.c c10 = decoder.c(descriptor);
        int E = c10.E(getDescriptor());
        if (E == -1) {
            xj.e0 e0Var = xj.e0.f54843a;
            c10.b(descriptor);
            return this.f43897a;
        }
        throw new SerializationException("Unexpected index " + E);
    }

    @Override // cl.c, cl.i, cl.b
    public el.f getDescriptor() {
        return (el.f) this.f43899c.getValue();
    }

    @Override // cl.i
    public void serialize(fl.f encoder, T value) {
        kotlin.jvm.internal.r.g(encoder, "encoder");
        kotlin.jvm.internal.r.g(value, "value");
        encoder.c(getDescriptor()).b(getDescriptor());
    }
}
