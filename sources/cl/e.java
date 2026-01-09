package cl;

import el.d;
import el.j;
import java.lang.annotation.Annotation;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.internal.j0;
import kotlin.jvm.internal.r;
import kotlin.jvm.internal.s;
import xj.e0;
/* compiled from: PolymorphicSerializer.kt */
/* loaded from: classes5.dex */
public final class e<T> extends gl.b<T> {

    /* renamed from: a  reason: collision with root package name */
    private final pk.c<T> f8156a;

    /* renamed from: b  reason: collision with root package name */
    private List<? extends Annotation> f8157b;

    /* renamed from: c  reason: collision with root package name */
    private final xj.j f8158c;

    /* compiled from: PolymorphicSerializer.kt */
    /* loaded from: classes5.dex */
    static final class a extends s implements jk.a<el.f> {

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ e<T> f8159e;

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: PolymorphicSerializer.kt */
        /* renamed from: cl.e$a$a  reason: collision with other inner class name */
        /* loaded from: classes5.dex */
        public static final class C0141a extends s implements jk.l<el.a, e0> {

            /* renamed from: e  reason: collision with root package name */
            final /* synthetic */ e<T> f8160e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0141a(e<T> eVar) {
                super(1);
                this.f8160e = eVar;
            }

            public final void a(el.a buildSerialDescriptor) {
                r.g(buildSerialDescriptor, "$this$buildSerialDescriptor");
                el.a.b(buildSerialDescriptor, "type", dl.a.B(j0.f48060a).getDescriptor(), null, false, 12, null);
                el.a.b(buildSerialDescriptor, "value", el.i.d("kotlinx.serialization.Polymorphic<" + this.f8160e.e().e() + '>', j.a.f42176a, new el.f[0], null, 8, null), null, false, 12, null);
                buildSerialDescriptor.h(((e) this.f8160e).f8157b);
            }

            @Override // jk.l
            public /* bridge */ /* synthetic */ e0 invoke(el.a aVar) {
                a(aVar);
                return e0.f54843a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(e<T> eVar) {
            super(0);
            this.f8159e = eVar;
        }

        @Override // jk.a
        /* renamed from: b */
        public final el.f invoke() {
            return el.b.c(el.i.c("kotlinx.serialization.Polymorphic", d.a.f42144a, new el.f[0], new C0141a(this.f8159e)), this.f8159e.e());
        }
    }

    public e(pk.c<T> baseClass) {
        List<? extends Annotation> j10;
        xj.j b10;
        r.g(baseClass, "baseClass");
        this.f8156a = baseClass;
        j10 = yj.r.j();
        this.f8157b = j10;
        b10 = xj.l.b(LazyThreadSafetyMode.PUBLICATION, new a(this));
        this.f8158c = b10;
    }

    @Override // gl.b
    public pk.c<T> e() {
        return this.f8156a;
    }

    @Override // cl.c, cl.i, cl.b
    public el.f getDescriptor() {
        return (el.f) this.f8158c.getValue();
    }

    public String toString() {
        return "kotlinx.serialization.PolymorphicSerializer(baseClass: " + e() + ')';
    }
}
