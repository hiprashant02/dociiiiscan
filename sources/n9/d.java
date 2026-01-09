package n9;

import com.fasterxml.jackson.core.JsonGenerator;
import com.microsoft.identity.common.java.authscheme.TokenAuthenticationScheme;
import java.io.Serializable;
/* compiled from: DefaultPrettyPrinter.java */
/* loaded from: classes2.dex */
public class d implements com.fasterxml.jackson.core.f, Serializable {

    /* renamed from: f  reason: collision with root package name */
    public static final k9.g f49193f = new k9.g(TokenAuthenticationScheme.SCHEME_DELIMITER);

    /* renamed from: a  reason: collision with root package name */
    protected b f49194a;

    /* renamed from: b  reason: collision with root package name */
    protected b f49195b;

    /* renamed from: c  reason: collision with root package name */
    protected final com.fasterxml.jackson.core.g f49196c;

    /* renamed from: d  reason: collision with root package name */
    protected boolean f49197d;

    /* renamed from: e  reason: collision with root package name */
    protected transient int f49198e;

    /* compiled from: DefaultPrettyPrinter.java */
    /* loaded from: classes2.dex */
    public static class a extends c {

        /* renamed from: b  reason: collision with root package name */
        public static final a f49199b = new a();

        @Override // n9.d.c, n9.d.b
        public void a(JsonGenerator jsonGenerator, int i10) {
            jsonGenerator.i0(' ');
        }

        @Override // n9.d.c, n9.d.b
        public boolean isInline() {
            return true;
        }
    }

    /* compiled from: DefaultPrettyPrinter.java */
    /* loaded from: classes2.dex */
    public interface b {
        void a(JsonGenerator jsonGenerator, int i10);

        boolean isInline();
    }

    public d() {
        this(f49193f);
    }

    @Override // com.fasterxml.jackson.core.f
    public void a(JsonGenerator jsonGenerator) {
        jsonGenerator.i0('{');
        if (!this.f49195b.isInline()) {
            this.f49198e++;
        }
    }

    @Override // com.fasterxml.jackson.core.f
    public void b(JsonGenerator jsonGenerator) {
        com.fasterxml.jackson.core.g gVar = this.f49196c;
        if (gVar != null) {
            jsonGenerator.o0(gVar);
        }
    }

    @Override // com.fasterxml.jackson.core.f
    public void c(JsonGenerator jsonGenerator) {
        jsonGenerator.i0(',');
        this.f49194a.a(jsonGenerator, this.f49198e);
    }

    @Override // com.fasterxml.jackson.core.f
    public void d(JsonGenerator jsonGenerator) {
        this.f49195b.a(jsonGenerator, this.f49198e);
    }

    @Override // com.fasterxml.jackson.core.f
    public void e(JsonGenerator jsonGenerator) {
        this.f49194a.a(jsonGenerator, this.f49198e);
    }

    @Override // com.fasterxml.jackson.core.f
    public void f(JsonGenerator jsonGenerator) {
        jsonGenerator.i0(',');
        this.f49195b.a(jsonGenerator, this.f49198e);
    }

    @Override // com.fasterxml.jackson.core.f
    public void g(JsonGenerator jsonGenerator, int i10) {
        if (!this.f49194a.isInline()) {
            this.f49198e--;
        }
        if (i10 > 0) {
            this.f49194a.a(jsonGenerator, this.f49198e);
        } else {
            jsonGenerator.i0(' ');
        }
        jsonGenerator.i0(']');
    }

    @Override // com.fasterxml.jackson.core.f
    public void h(JsonGenerator jsonGenerator) {
        if (this.f49197d) {
            jsonGenerator.q0(" : ");
        } else {
            jsonGenerator.i0(':');
        }
    }

    @Override // com.fasterxml.jackson.core.f
    public void i(JsonGenerator jsonGenerator, int i10) {
        if (!this.f49195b.isInline()) {
            this.f49198e--;
        }
        if (i10 > 0) {
            this.f49195b.a(jsonGenerator, this.f49198e);
        } else {
            jsonGenerator.i0(' ');
        }
        jsonGenerator.i0('}');
    }

    @Override // com.fasterxml.jackson.core.f
    public void j(JsonGenerator jsonGenerator) {
        if (!this.f49194a.isInline()) {
            this.f49198e++;
        }
        jsonGenerator.i0('[');
    }

    public d(com.fasterxml.jackson.core.g gVar) {
        this.f49194a = a.f49199b;
        this.f49195b = n9.c.f49189f;
        this.f49197d = true;
        this.f49196c = gVar;
    }

    /* compiled from: DefaultPrettyPrinter.java */
    /* loaded from: classes2.dex */
    public static class c implements b, Serializable {

        /* renamed from: a  reason: collision with root package name */
        public static final c f49200a = new c();

        @Override // n9.d.b
        public boolean isInline() {
            return true;
        }

        @Override // n9.d.b
        public void a(JsonGenerator jsonGenerator, int i10) {
        }
    }
}
