package kotlinx.serialization.json;

import java.lang.annotation.Annotation;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.j0;
/* compiled from: JsonElementSerializers.kt */
/* loaded from: classes5.dex */
public final class w implements cl.c<u> {

    /* renamed from: a  reason: collision with root package name */
    public static final w f48197a = new w();

    /* renamed from: b  reason: collision with root package name */
    private static final el.f f48198b = a.f48199b;

    /* compiled from: JsonElementSerializers.kt */
    /* loaded from: classes5.dex */
    private static final class a implements el.f {

        /* renamed from: b  reason: collision with root package name */
        public static final a f48199b = new a();

        /* renamed from: c  reason: collision with root package name */
        private static final String f48200c = "kotlinx.serialization.json.JsonObject";

        /* renamed from: a  reason: collision with root package name */
        private final /* synthetic */ el.f f48201a = dl.a.k(dl.a.B(j0.f48060a), k.f48174a).getDescriptor();

        private a() {
        }

        @Override // el.f
        public boolean b() {
            return this.f48201a.b();
        }

        @Override // el.f
        public int c(String name) {
            kotlin.jvm.internal.r.g(name, "name");
            return this.f48201a.c(name);
        }

        @Override // el.f
        public el.j d() {
            return this.f48201a.d();
        }

        @Override // el.f
        public int e() {
            return this.f48201a.e();
        }

        @Override // el.f
        public String f(int i10) {
            return this.f48201a.f(i10);
        }

        @Override // el.f
        public List<Annotation> g(int i10) {
            return this.f48201a.g(i10);
        }

        @Override // el.f
        public List<Annotation> getAnnotations() {
            return this.f48201a.getAnnotations();
        }

        @Override // el.f
        public el.f h(int i10) {
            return this.f48201a.h(i10);
        }

        @Override // el.f
        public String i() {
            return f48200c;
        }

        @Override // el.f
        public boolean isInline() {
            return this.f48201a.isInline();
        }

        @Override // el.f
        public boolean j(int i10) {
            return this.f48201a.j(i10);
        }
    }

    private w() {
    }

    @Override // cl.b
    /* renamed from: a */
    public u deserialize(fl.e decoder) {
        kotlin.jvm.internal.r.g(decoder, "decoder");
        l.g(decoder);
        return new u((Map) dl.a.k(dl.a.B(j0.f48060a), k.f48174a).deserialize(decoder));
    }

    @Override // cl.i
    /* renamed from: b */
    public void serialize(fl.f encoder, u value) {
        kotlin.jvm.internal.r.g(encoder, "encoder");
        kotlin.jvm.internal.r.g(value, "value");
        l.h(encoder);
        dl.a.k(dl.a.B(j0.f48060a), k.f48174a).serialize(encoder, value);
    }

    @Override // cl.c, cl.i, cl.b
    public el.f getDescriptor() {
        return f48198b;
    }
}
