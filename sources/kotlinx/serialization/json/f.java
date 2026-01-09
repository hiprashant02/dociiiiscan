package kotlinx.serialization.json;
/* compiled from: JsonConfiguration.kt */
/* loaded from: classes5.dex */
public final class f {

    /* renamed from: a  reason: collision with root package name */
    private final boolean f48161a;

    /* renamed from: b  reason: collision with root package name */
    private final boolean f48162b;

    /* renamed from: c  reason: collision with root package name */
    private final boolean f48163c;

    /* renamed from: d  reason: collision with root package name */
    private final boolean f48164d;

    /* renamed from: e  reason: collision with root package name */
    private final boolean f48165e;

    /* renamed from: f  reason: collision with root package name */
    private final boolean f48166f;

    /* renamed from: g  reason: collision with root package name */
    private final String f48167g;

    /* renamed from: h  reason: collision with root package name */
    private final boolean f48168h;

    /* renamed from: i  reason: collision with root package name */
    private final boolean f48169i;

    /* renamed from: j  reason: collision with root package name */
    private final String f48170j;

    /* renamed from: k  reason: collision with root package name */
    private final boolean f48171k;

    /* renamed from: l  reason: collision with root package name */
    private final boolean f48172l;

    public f(boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, String prettyPrintIndent, boolean z16, boolean z17, String classDiscriminator, boolean z18, boolean z19) {
        kotlin.jvm.internal.r.g(prettyPrintIndent, "prettyPrintIndent");
        kotlin.jvm.internal.r.g(classDiscriminator, "classDiscriminator");
        this.f48161a = z10;
        this.f48162b = z11;
        this.f48163c = z12;
        this.f48164d = z13;
        this.f48165e = z14;
        this.f48166f = z15;
        this.f48167g = prettyPrintIndent;
        this.f48168h = z16;
        this.f48169i = z17;
        this.f48170j = classDiscriminator;
        this.f48171k = z18;
        this.f48172l = z19;
    }

    public final boolean a() {
        return this.f48171k;
    }

    public final boolean b() {
        return this.f48164d;
    }

    public final String c() {
        return this.f48170j;
    }

    public final boolean d() {
        return this.f48168h;
    }

    public final boolean e() {
        return this.f48161a;
    }

    public final boolean f() {
        return this.f48166f;
    }

    public final boolean g() {
        return this.f48162b;
    }

    public final boolean h() {
        return this.f48165e;
    }

    public final String i() {
        return this.f48167g;
    }

    public final boolean j() {
        return this.f48172l;
    }

    public final boolean k() {
        return this.f48169i;
    }

    public final boolean l() {
        return this.f48163c;
    }

    public String toString() {
        return "JsonConfiguration(encodeDefaults=" + this.f48161a + ", ignoreUnknownKeys=" + this.f48162b + ", isLenient=" + this.f48163c + ", allowStructuredMapKeys=" + this.f48164d + ", prettyPrint=" + this.f48165e + ", explicitNulls=" + this.f48166f + ", prettyPrintIndent='" + this.f48167g + "', coerceInputValues=" + this.f48168h + ", useArrayPolymorphism=" + this.f48169i + ", classDiscriminator='" + this.f48170j + "', allowSpecialFloatingPointValues=" + this.f48171k + ')';
    }

    public /* synthetic */ f(boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, String str, boolean z16, boolean z17, String str2, boolean z18, boolean z19, int i10, kotlin.jvm.internal.j jVar) {
        this((i10 & 1) != 0 ? false : z10, (i10 & 2) != 0 ? false : z11, (i10 & 4) != 0 ? false : z12, (i10 & 8) != 0 ? false : z13, (i10 & 16) != 0 ? false : z14, (i10 & 32) != 0 ? true : z15, (i10 & 64) != 0 ? "    " : str, (i10 & 128) != 0 ? false : z16, (i10 & 256) != 0 ? false : z17, (i10 & 512) != 0 ? "type" : str2, (i10 & 1024) == 0 ? z18 : false, (i10 & 2048) == 0 ? z19 : true);
    }
}
