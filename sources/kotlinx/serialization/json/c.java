package kotlinx.serialization.json;

import java.lang.annotation.Annotation;
import java.util.List;
/* compiled from: JsonElementSerializers.kt */
/* loaded from: classes5.dex */
public final class c implements cl.c<b> {

    /* renamed from: a  reason: collision with root package name */
    public static final c f48143a = new c();

    /* renamed from: b  reason: collision with root package name */
    private static final el.f f48144b = a.f48145b;

    /* compiled from: JsonElementSerializers.kt */
    /* loaded from: classes5.dex */
    private static final class a implements el.f {

        /* renamed from: b  reason: collision with root package name */
        public static final a f48145b = new a();

        /* renamed from: c  reason: collision with root package name */
        private static final String f48146c = "kotlinx.serialization.json.JsonArray";

        /* renamed from: a  reason: collision with root package name */
        private final /* synthetic */ el.f f48147a = dl.a.h(k.f48174a).getDescriptor();

        private a() {
        }

        @Override // el.f
        public boolean b() {
            return this.f48147a.b();
        }

        @Override // el.f
        public int c(String name) {
            kotlin.jvm.internal.r.g(name, "name");
            return this.f48147a.c(name);
        }

        @Override // el.f
        public el.j d() {
            return this.f48147a.d();
        }

        @Override // el.f
        public int e() {
            return this.f48147a.e();
        }

        @Override // el.f
        public String f(int i10) {
            return this.f48147a.f(i10);
        }

        @Override // el.f
        public List<Annotation> g(int i10) {
            return this.f48147a.g(i10);
        }

        @Override // el.f
        public List<Annotation> getAnnotations() {
            return this.f48147a.getAnnotations();
        }

        @Override // el.f
        public el.f h(int i10) {
            return this.f48147a.h(i10);
        }

        @Override // el.f
        public String i() {
            return f48146c;
        }

        @Override // el.f
        public boolean isInline() {
            return this.f48147a.isInline();
        }

        @Override // el.f
        public boolean j(int i10) {
            return this.f48147a.j(i10);
        }
    }

    private c() {
    }

    @Override // cl.b
    /* renamed from: a */
    public b deserialize(fl.e decoder) {
        kotlin.jvm.internal.r.g(decoder, "decoder");
        l.g(decoder);
        return new b((List) dl.a.h(k.f48174a).deserialize(decoder));
    }

    @Override // cl.i
    /* renamed from: b */
    public void serialize(fl.f encoder, b value) {
        kotlin.jvm.internal.r.g(encoder, "encoder");
        kotlin.jvm.internal.r.g(value, "value");
        l.h(encoder);
        dl.a.h(k.f48174a).serialize(encoder, value);
    }

    @Override // cl.c, cl.i, cl.b
    public el.f getDescriptor() {
        return f48144b;
    }
}
