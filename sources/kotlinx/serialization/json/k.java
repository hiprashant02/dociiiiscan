package kotlinx.serialization.json;

import el.d;
import xj.e0;
/* compiled from: JsonElementSerializers.kt */
/* loaded from: classes5.dex */
public final class k implements cl.c<h> {

    /* renamed from: a  reason: collision with root package name */
    public static final k f48174a = new k();

    /* renamed from: b  reason: collision with root package name */
    private static final el.f f48175b = el.i.c("kotlinx.serialization.json.JsonElement", d.b.f42145a, new el.f[0], a.f48176e);

    /* compiled from: JsonElementSerializers.kt */
    /* loaded from: classes5.dex */
    static final class a extends kotlin.jvm.internal.s implements jk.l<el.a, e0> {

        /* renamed from: e  reason: collision with root package name */
        public static final a f48176e = new a();

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: JsonElementSerializers.kt */
        /* renamed from: kotlinx.serialization.json.k$a$a  reason: collision with other inner class name */
        /* loaded from: classes5.dex */
        public static final class C0616a extends kotlin.jvm.internal.s implements jk.a<el.f> {

            /* renamed from: e  reason: collision with root package name */
            public static final C0616a f48177e = new C0616a();

            C0616a() {
                super(0);
            }

            @Override // jk.a
            /* renamed from: b */
            public final el.f invoke() {
                return y.f48203a.getDescriptor();
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: JsonElementSerializers.kt */
        /* loaded from: classes5.dex */
        public static final class b extends kotlin.jvm.internal.s implements jk.a<el.f> {

            /* renamed from: e  reason: collision with root package name */
            public static final b f48178e = new b();

            b() {
                super(0);
            }

            @Override // jk.a
            /* renamed from: b */
            public final el.f invoke() {
                return t.f48191a.getDescriptor();
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: JsonElementSerializers.kt */
        /* loaded from: classes5.dex */
        public static final class c extends kotlin.jvm.internal.s implements jk.a<el.f> {

            /* renamed from: e  reason: collision with root package name */
            public static final c f48179e = new c();

            c() {
                super(0);
            }

            @Override // jk.a
            /* renamed from: b */
            public final el.f invoke() {
                return q.f48185a.getDescriptor();
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: JsonElementSerializers.kt */
        /* loaded from: classes5.dex */
        public static final class d extends kotlin.jvm.internal.s implements jk.a<el.f> {

            /* renamed from: e  reason: collision with root package name */
            public static final d f48180e = new d();

            d() {
                super(0);
            }

            @Override // jk.a
            /* renamed from: b */
            public final el.f invoke() {
                return w.f48197a.getDescriptor();
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: JsonElementSerializers.kt */
        /* loaded from: classes5.dex */
        public static final class e extends kotlin.jvm.internal.s implements jk.a<el.f> {

            /* renamed from: e  reason: collision with root package name */
            public static final e f48181e = new e();

            e() {
                super(0);
            }

            @Override // jk.a
            /* renamed from: b */
            public final el.f invoke() {
                return kotlinx.serialization.json.c.f48143a.getDescriptor();
            }
        }

        a() {
            super(1);
        }

        public final void a(el.a buildSerialDescriptor) {
            el.f f10;
            el.f f11;
            el.f f12;
            el.f f13;
            el.f f14;
            kotlin.jvm.internal.r.g(buildSerialDescriptor, "$this$buildSerialDescriptor");
            f10 = l.f(C0616a.f48177e);
            el.a.b(buildSerialDescriptor, "JsonPrimitive", f10, null, false, 12, null);
            f11 = l.f(b.f48178e);
            el.a.b(buildSerialDescriptor, "JsonNull", f11, null, false, 12, null);
            f12 = l.f(c.f48179e);
            el.a.b(buildSerialDescriptor, "JsonLiteral", f12, null, false, 12, null);
            f13 = l.f(d.f48180e);
            el.a.b(buildSerialDescriptor, "JsonObject", f13, null, false, 12, null);
            f14 = l.f(e.f48181e);
            el.a.b(buildSerialDescriptor, "JsonArray", f14, null, false, 12, null);
        }

        @Override // jk.l
        public /* bridge */ /* synthetic */ e0 invoke(el.a aVar) {
            a(aVar);
            return e0.f54843a;
        }
    }

    private k() {
    }

    @Override // cl.b
    /* renamed from: a */
    public h deserialize(fl.e decoder) {
        kotlin.jvm.internal.r.g(decoder, "decoder");
        return l.d(decoder).f();
    }

    @Override // cl.i
    /* renamed from: b */
    public void serialize(fl.f encoder, h value) {
        kotlin.jvm.internal.r.g(encoder, "encoder");
        kotlin.jvm.internal.r.g(value, "value");
        l.h(encoder);
        if (value instanceof x) {
            encoder.B(y.f48203a, value);
        } else if (value instanceof u) {
            encoder.B(w.f48197a, value);
        } else if (value instanceof b) {
            encoder.B(c.f48143a, value);
        }
    }

    @Override // cl.c, cl.i, cl.b
    public el.f getDescriptor() {
        return f48175b;
    }
}
