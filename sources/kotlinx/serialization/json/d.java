package kotlinx.serialization.json;
/* compiled from: Json.kt */
/* loaded from: classes5.dex */
public final class d {

    /* renamed from: a  reason: collision with root package name */
    private boolean f48148a;

    /* renamed from: b  reason: collision with root package name */
    private boolean f48149b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f48150c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f48151d;

    /* renamed from: e  reason: collision with root package name */
    private boolean f48152e;

    /* renamed from: f  reason: collision with root package name */
    private boolean f48153f;

    /* renamed from: g  reason: collision with root package name */
    private String f48154g;

    /* renamed from: h  reason: collision with root package name */
    private boolean f48155h;

    /* renamed from: i  reason: collision with root package name */
    private boolean f48156i;

    /* renamed from: j  reason: collision with root package name */
    private String f48157j;

    /* renamed from: k  reason: collision with root package name */
    private boolean f48158k;

    /* renamed from: l  reason: collision with root package name */
    private boolean f48159l;

    /* renamed from: m  reason: collision with root package name */
    private il.c f48160m;

    public d(a json) {
        kotlin.jvm.internal.r.g(json, "json");
        this.f48148a = json.e().e();
        this.f48149b = json.e().f();
        this.f48150c = json.e().g();
        this.f48151d = json.e().l();
        this.f48152e = json.e().b();
        this.f48153f = json.e().h();
        this.f48154g = json.e().i();
        this.f48155h = json.e().d();
        this.f48156i = json.e().k();
        this.f48157j = json.e().c();
        this.f48158k = json.e().a();
        this.f48159l = json.e().j();
        this.f48160m = json.a();
    }

    public final f a() {
        if (this.f48156i && !kotlin.jvm.internal.r.b(this.f48157j, "type")) {
            throw new IllegalArgumentException("Class discriminator should not be specified when array polymorphism is specified".toString());
        }
        if (!this.f48153f) {
            if (!kotlin.jvm.internal.r.b(this.f48154g, "    ")) {
                throw new IllegalArgumentException("Indent should not be specified when default printing mode is used".toString());
            }
        } else if (!kotlin.jvm.internal.r.b(this.f48154g, "    ")) {
            String str = this.f48154g;
            boolean z10 = false;
            int i10 = 0;
            while (true) {
                boolean z11 = true;
                if (i10 < str.length()) {
                    char charAt = str.charAt(i10);
                    if (charAt != ' ' && charAt != '\t' && charAt != '\r' && charAt != '\n') {
                        z11 = false;
                    }
                    if (!z11) {
                        break;
                    }
                    i10++;
                } else {
                    z10 = true;
                    break;
                }
            }
            if (!z10) {
                throw new IllegalArgumentException(("Only whitespace, tab, newline and carriage return are allowed as pretty print symbols. Had " + this.f48154g).toString());
            }
        }
        return new f(this.f48148a, this.f48150c, this.f48151d, this.f48152e, this.f48153f, this.f48149b, this.f48154g, this.f48155h, this.f48156i, this.f48157j, this.f48158k, this.f48159l);
    }

    public final il.c b() {
        return this.f48160m;
    }

    public final void c(boolean z10) {
        this.f48152e = z10;
    }

    public final void d(boolean z10) {
        this.f48148a = z10;
    }

    public final void e(boolean z10) {
        this.f48149b = z10;
    }

    public final void f(boolean z10) {
        this.f48150c = z10;
    }
}
