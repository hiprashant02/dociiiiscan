package q8;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.JsonParseException;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonToken;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
/* compiled from: StoneSerializers.java */
/* loaded from: classes2.dex */
public final class d {

    /* compiled from: StoneSerializers.java */
    /* loaded from: classes2.dex */
    private static final class a extends q8.c<Boolean> {

        /* renamed from: b  reason: collision with root package name */
        public static final a f50975b = new a();

        private a() {
        }

        @Override // q8.c
        /* renamed from: p */
        public Boolean a(JsonParser jsonParser) {
            Boolean valueOf = Boolean.valueOf(jsonParser.k());
            jsonParser.c0();
            return valueOf;
        }

        @Override // q8.c
        /* renamed from: q */
        public void k(Boolean bool, JsonGenerator jsonGenerator) {
            jsonGenerator.q(bool.booleanValue());
        }
    }

    /* compiled from: StoneSerializers.java */
    /* loaded from: classes2.dex */
    private static final class b extends q8.c<Date> {

        /* renamed from: b  reason: collision with root package name */
        public static final b f50976b = new b();

        private b() {
        }

        @Override // q8.c
        /* renamed from: p */
        public Date a(JsonParser jsonParser) {
            String i10 = q8.c.i(jsonParser);
            jsonParser.c0();
            try {
                return q8.g.b(i10);
            } catch (ParseException e10) {
                throw new JsonParseException(jsonParser, "Malformed timestamp: '" + i10 + "'", e10);
            }
        }

        @Override // q8.c
        /* renamed from: q */
        public void k(Date date, JsonGenerator jsonGenerator) {
            jsonGenerator.G0(q8.g.a(date));
        }
    }

    /* compiled from: StoneSerializers.java */
    /* loaded from: classes2.dex */
    private static final class c extends q8.c<Double> {

        /* renamed from: b  reason: collision with root package name */
        public static final c f50977b = new c();

        private c() {
        }

        @Override // q8.c
        /* renamed from: p */
        public Double a(JsonParser jsonParser) {
            Double valueOf = Double.valueOf(jsonParser.u());
            jsonParser.c0();
            return valueOf;
        }

        @Override // q8.c
        /* renamed from: q */
        public void k(Double d10, JsonGenerator jsonGenerator) {
            jsonGenerator.v(d10.doubleValue());
        }
    }

    /* compiled from: StoneSerializers.java */
    /* renamed from: q8.d$d  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    private static final class C0680d<T> extends q8.c<List<T>> {

        /* renamed from: b  reason: collision with root package name */
        private final q8.c<T> f50978b;

        public C0680d(q8.c<T> cVar) {
            this.f50978b = cVar;
        }

        @Override // q8.c
        /* renamed from: p */
        public List<T> a(JsonParser jsonParser) {
            q8.c.g(jsonParser);
            ArrayList arrayList = new ArrayList();
            while (jsonParser.s() != JsonToken.END_ARRAY) {
                arrayList.add(this.f50978b.a(jsonParser));
            }
            q8.c.d(jsonParser);
            return arrayList;
        }

        @Override // q8.c
        /* renamed from: q */
        public void k(List<T> list, JsonGenerator jsonGenerator) {
            jsonGenerator.B0(list.size());
            for (T t10 : list) {
                this.f50978b.k(t10, jsonGenerator);
            }
            jsonGenerator.r();
        }
    }

    /* compiled from: StoneSerializers.java */
    /* loaded from: classes2.dex */
    private static final class e extends q8.c<Long> {

        /* renamed from: b  reason: collision with root package name */
        public static final e f50979b = new e();

        private e() {
        }

        @Override // q8.c
        /* renamed from: p */
        public Long a(JsonParser jsonParser) {
            Long valueOf = Long.valueOf(jsonParser.x());
            jsonParser.c0();
            return valueOf;
        }

        @Override // q8.c
        /* renamed from: q */
        public void k(Long l10, JsonGenerator jsonGenerator) {
            jsonGenerator.y(l10.longValue());
        }
    }

    /* compiled from: StoneSerializers.java */
    /* loaded from: classes2.dex */
    private static final class f<T> extends q8.c<T> {

        /* renamed from: b  reason: collision with root package name */
        private final q8.c<T> f50980b;

        public f(q8.c<T> cVar) {
            this.f50980b = cVar;
        }

        @Override // q8.c
        public T a(JsonParser jsonParser) {
            if (jsonParser.s() == JsonToken.VALUE_NULL) {
                jsonParser.c0();
                return null;
            }
            return this.f50980b.a(jsonParser);
        }

        @Override // q8.c
        public void k(T t10, JsonGenerator jsonGenerator) {
            if (t10 == null) {
                jsonGenerator.u();
            } else {
                this.f50980b.k(t10, jsonGenerator);
            }
        }
    }

    /* compiled from: StoneSerializers.java */
    /* loaded from: classes2.dex */
    private static final class g<T> extends q8.e<T> {

        /* renamed from: b  reason: collision with root package name */
        private final q8.e<T> f50981b;

        public g(q8.e<T> eVar) {
            this.f50981b = eVar;
        }

        @Override // q8.e, q8.c
        public T a(JsonParser jsonParser) {
            if (jsonParser.s() == JsonToken.VALUE_NULL) {
                jsonParser.c0();
                return null;
            }
            return this.f50981b.a(jsonParser);
        }

        @Override // q8.e, q8.c
        public void k(T t10, JsonGenerator jsonGenerator) {
            if (t10 == null) {
                jsonGenerator.u();
            } else {
                this.f50981b.k(t10, jsonGenerator);
            }
        }

        @Override // q8.e
        public T s(JsonParser jsonParser, boolean z10) {
            if (jsonParser.s() == JsonToken.VALUE_NULL) {
                jsonParser.c0();
                return null;
            }
            return this.f50981b.s(jsonParser, z10);
        }

        @Override // q8.e
        public void t(T t10, JsonGenerator jsonGenerator, boolean z10) {
            if (t10 == null) {
                jsonGenerator.u();
            } else {
                this.f50981b.t(t10, jsonGenerator, z10);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: StoneSerializers.java */
    /* loaded from: classes2.dex */
    public static final class h extends q8.c<String> {

        /* renamed from: b  reason: collision with root package name */
        public static final h f50982b = new h();

        private h() {
        }

        @Override // q8.c
        /* renamed from: p */
        public String a(JsonParser jsonParser) {
            String i10 = q8.c.i(jsonParser);
            jsonParser.c0();
            return i10;
        }

        @Override // q8.c
        /* renamed from: q */
        public void k(String str, JsonGenerator jsonGenerator) {
            jsonGenerator.G0(str);
        }
    }

    /* compiled from: StoneSerializers.java */
    /* loaded from: classes2.dex */
    private static final class i extends q8.c<Void> {

        /* renamed from: b  reason: collision with root package name */
        public static final i f50983b = new i();

        private i() {
        }

        @Override // q8.c
        /* renamed from: p */
        public Void a(JsonParser jsonParser) {
            q8.c.o(jsonParser);
            return null;
        }

        @Override // q8.c
        /* renamed from: q */
        public void k(Void r12, JsonGenerator jsonGenerator) {
            jsonGenerator.u();
        }
    }

    public static q8.c<Boolean> a() {
        return a.f50975b;
    }

    public static q8.c<Double> b() {
        return c.f50977b;
    }

    public static <T> q8.c<List<T>> c(q8.c<T> cVar) {
        return new C0680d(cVar);
    }

    public static <T> q8.c<T> d(q8.c<T> cVar) {
        return new f(cVar);
    }

    public static <T> q8.e<T> e(q8.e<T> eVar) {
        return new g(eVar);
    }

    public static q8.c<String> f() {
        return h.f50982b;
    }

    public static q8.c<Date> g() {
        return b.f50976b;
    }

    public static q8.c<Long> h() {
        return e.f50979b;
    }

    public static q8.c<Long> i() {
        return e.f50979b;
    }

    public static q8.c<Void> j() {
        return i.f50983b;
    }
}
