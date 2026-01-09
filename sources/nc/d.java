package nc;

import com.google.firebase.encoders.EncodingException;
import java.io.IOException;
import java.io.StringWriter;
import java.io.Writer;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import lc.f;
/* compiled from: JsonDataEncoderBuilder.java */
/* loaded from: classes2.dex */
public final class d implements mc.b<d> {

    /* renamed from: e */
    private static final lc.c<Object> f49241e = new nc.a();

    /* renamed from: f */
    private static final lc.e<String> f49242f = new nc.b();

    /* renamed from: g */
    private static final lc.e<Boolean> f49243g = new c();

    /* renamed from: h */
    private static final b f49244h = new b(null);

    /* renamed from: a */
    private final Map<Class<?>, lc.c<?>> f49245a = new HashMap();

    /* renamed from: b */
    private final Map<Class<?>, lc.e<?>> f49246b = new HashMap();

    /* renamed from: c */
    private lc.c<Object> f49247c = f49241e;

    /* renamed from: d */
    private boolean f49248d = false;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: JsonDataEncoderBuilder.java */
    /* loaded from: classes2.dex */
    public class a implements lc.a {
        a() {
            d.this = r1;
        }

        @Override // lc.a
        public void a(Object obj, Writer writer) {
            e eVar = new e(writer, d.this.f49245a, d.this.f49246b, d.this.f49247c, d.this.f49248d);
            eVar.c(obj, false);
            eVar.l();
        }

        @Override // lc.a
        public String encode(Object obj) {
            StringWriter stringWriter = new StringWriter();
            try {
                a(obj, stringWriter);
            } catch (IOException unused) {
            }
            return stringWriter.toString();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: JsonDataEncoderBuilder.java */
    /* loaded from: classes2.dex */
    public static final class b implements lc.e<Date> {

        /* renamed from: a */
        private static final DateFormat f49250a;

        static {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'", Locale.US);
            f49250a = simpleDateFormat;
            simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
        }

        private b() {
        }

        /* synthetic */ b(a aVar) {
            this();
        }

        @Override // lc.e
        /* renamed from: a */
        public void encode(Date date, f fVar) {
            fVar.add(f49250a.format(date));
        }
    }

    public d() {
        o(String.class, f49242f);
        o(Boolean.class, f49243g);
        o(Date.class, f49244h);
    }

    public static /* synthetic */ void k(Object obj, lc.d dVar) {
        throw new EncodingException("Couldn't find encoder for type " + obj.getClass().getCanonicalName());
    }

    public static /* synthetic */ void m(Boolean bool, f fVar) {
        fVar.add(bool.booleanValue());
    }

    public lc.a h() {
        return new a();
    }

    public d i(mc.a aVar) {
        aVar.configure(this);
        return this;
    }

    public d j(boolean z10) {
        this.f49248d = z10;
        return this;
    }

    @Override // mc.b
    /* renamed from: n */
    public <T> d registerEncoder(Class<T> cls, lc.c<? super T> cVar) {
        this.f49245a.put(cls, cVar);
        this.f49246b.remove(cls);
        return this;
    }

    public <T> d o(Class<T> cls, lc.e<? super T> eVar) {
        this.f49246b.put(cls, eVar);
        this.f49245a.remove(cls);
        return this;
    }
}
